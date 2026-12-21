import { afterNextRender, computed, inject } from '@angular/core';
import { patchState, signalStore, withComputed, withMethods, withState } from '@ngrx/signals';
import { firstValueFrom, timer } from 'rxjs';
import { LoginResponse, LoginResponseDto } from '../../model';
import { InternalLoginService } from '../../service/internalLogin.service';
import { HttpErrorResponse, HttpHeaders } from '@angular/common/http';
import { Router } from '@angular/router';
import { GlobalStore } from '../../store/global.store';

export const InternalLoginStore = signalStore (
    { providedIn: 'root' },
    
    // withState({
    //     user: null as LoginResponseDto | null,
    //     csrfToken: null as string | null
    // }),

    withMethods((store, globalStore = inject(GlobalStore), api = inject(InternalLoginService), router = inject(Router)) => ({

            // 社員ログイン
            async toInternalLogin(): Promise<void> {
            try {
                const resultResponse = await firstValueFrom(api.toInternalLogin())
                if (resultResponse.data.nextPage === 'success') {
                    // ログインデータを設定
                    globalStore.setGlobalStoreLoginData(resultResponse.data.loginResponseDto);
                    router.navigate(['C002']);
                } else if (resultResponse.data.nextPage === 'GlobalError') {
                    // GlobalError共通エラー画面へ遷移
                    router.navigate(['GlobalError']);
                }
            } catch {
                // GlobalError共通エラー画面へ遷移
                router.navigate(['GlobalError']);
            }
        },

        // ITOログイン
        async toExternalSystemLogin(mode: string, ankseirino: string, splHonhanCd: string, splBuegyCd: string): Promise<void> {
            try {
                const resultResponse = await firstValueFrom(api.toExternalSystemLogin(mode, ankseirino, splHonhanCd, splBuegyCd))
                if (resultResponse.data.nextPage === 'failure') {
                    // ログインデータを設定
                    globalStore.setGlobalStoreLoginData(resultResponse.data.loginResponseDto);
                    router.navigate(['C002'], {queryParams: {errorCode:resultResponse.data.businessMessages![0].code}});
                } else if (resultResponse.data.nextPage === 'A035') {
                    // ログインデータを設定
                    globalStore.setGlobalStoreLoginData(resultResponse.data.loginResponseDto);
                    // A035注文請処理画面へ遷移
                    router.navigate(['A035']);
                } else if (resultResponse.data.nextPage === 'confirm') {
                    // ログインデータを設定
                    globalStore.setGlobalStoreLoginData(resultResponse.data.loginResponseDto);
                    // A032ＷＥＢ申込(申込情報変更確認)画面へ遷移
                    router.navigate(['A032']);
                } else if (resultResponse.data.nextPage === 'GlobalError') {
                    // GlobalError共通エラー画面へ遷移
                    router.navigate(['GlobalError']);
                } else if (resultResponse.data.nextPage === 'dbUnable') {
                    // 閉塞処理（WebServiceEnd）画面へ遷移
                    router.navigate(['GlobalLayout1']);
                }
            } catch {
                // GlobalError共通エラー画面へ遷移
                router.navigate(['GlobalError']);
            }
        },

    }))
);

