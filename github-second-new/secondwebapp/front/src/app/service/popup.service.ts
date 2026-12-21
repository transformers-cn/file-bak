import { inject, Injectable } from "@angular/core";
import { AuthStore } from "../store/auth.store";
import { Router } from "@angular/router";

export interface PopupConfig {
    url: string,
    data?: any,
    windowName?: string,
    width?: number,
    height?: number,
}

@Injectable({ providedIn: 'root' })
export class PopupService {

    private cleanupCurrent: (() => void) | null = null;
    private openWindows: Window[] = [];
    private authStore = inject(AuthStore);
    private readonly router = inject(Router);

    async open(config: PopupConfig): Promise<any> {
        const {
            url,
            data = null,
            windowName = 'appPopupWindow',
            width = 1200,
            height = 800
        } = config;

        this.openWindows.forEach(w => {
            if (w && !w.closed) w.close;
        });
        this.openWindows = [];

        if (this.cleanupCurrent) {
            this.cleanupCurrent();
            this.cleanupCurrent = null;
        }

        const screenW = window.screen.availWidth;
        const screenH = window.screen.availHeight;
        const left = Math.round((screenW - width) / 2);
        const top = Math.round((screenH - height) / 2);

        const encodedData = encodeURIComponent(JSON.stringify(data));
        const fullUrl = `${url}${url.includes('?') ? '&' : '?'}popupData=${encodedData}`;
        const features = `width=${width},height=${height},left=${left},top=${top},resizable=yes,scrollbars=yes`;

        // POP呼び出し時、トークンチェック必要がある
        // csrfTokenとJWTTokenは同じものではありません（JWTTokenのチェックはcanActivateに設定はずです）
        const token = this.authStore.csrfToken();
        if (!token) {
            const url = this.router.createUrlTree(['/GlobalError']).toString();
            this.router.navigateByUrl(url);
            return;
        }

        const popup = window.open(fullUrl, windowName, features);
        if (popup) {
            this.openWindows.push(popup);
        }

        return new Promise<any>((resolve) => {
            let settled = false;
            const finish = (value: any) => {
                if (settled) return;
                settled = true;
                window.removeEventListener('message', messageHandler);
                clearInterval(timer);
                // this.currentPopup = null;
                this.cleanupCurrent = null;
                resolve(value);
            }

            const messageHandler = (event: MessageEvent) => {
                if (event.origin !== window.location.origin) return;
                if (event.data && event.data.type === 'POPUP_RESULT') {
                    finish(event.data.payload);
                }
            };

            window.addEventListener('message', messageHandler);

            const timer = setInterval(() => {
                if (!popup || popup.closed) {
                    finish(null);
                }
            }, 500);

            this.cleanupCurrent = () => finish(null);
        });
    }

    sendResult(payload: any): void {
        if (window.opener && !window.opener.closed) {
            window.opener.postMessage(
                {type: 'POPUP_RESULT', payload},
                window.location.origin
            );
        }
        window.close();
    }

    getInputData<T = any>(): T | null {
        const params = new URLSearchParams(window.location.search);
        const raw = params.get('popupData');
        if (!raw) return null;
        try {
            return JSON.parse(decodeURIComponent(raw)) as T;
        } catch (error) {
            return null;
        }
    }
}