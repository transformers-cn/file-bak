import { Injectable, signal, computed, inject, PLATFORM_ID } from '@angular/core';
import { isPlatformBrowser } from '@angular/common';

export type OsType = 'windows' | 'macos' | 'linux' | 'ios' | 'android' | 'unknown';
export type BrowserType = 'chrome' | 'edge' | 'firefox' | 'safari' | 'unknown';

@Injectable({ providedIn: 'root' })
export class PlatformTitlebarService {
  private platformId = inject(PLATFORM_ID);

  readonly os = signal<OsType>('unknown');
  readonly browser = signal<BrowserType>('unknown');

  //  OS + browser title color
  readonly titlebarColor = computed(() => {
    const os = this.os();
    const browser = this.browser();

    // 可以先按浏览器区分，再按 OS 微调
    const map: Record<BrowserType, Partial<Record<OsType, string>>> = {
    //   chrome:  { windows: '#1f2937', macos: '#2d2d30', linux: '#202124', android: '#1f2937', ios: '#2d2d30' },
      chrome:  { windows: '#dbeafe', macos: '#2d2d30', linux: '#202124', android: '#1f2937', ios: '#2d2d30' },//windows: '#dbeafe'
      edge:    { windows: '#0f6cbd', macos: '#0f6cbd', linux: '#0f6cbd' },
      firefox: { windows: '#2b2a33', macos: '#2b2a33', linux: '#2b2a33' },
      safari:  { macos: '#f5f5f7', ios: '#f5f5f7' },
      unknown: { windows: '#333333', macos: '#333333', linux: '#333333', ios: '#333333', android: '#333333' },
    };

    return map[browser]?.[os] ?? map.unknown[os] ?? '#333333';
  });

  constructor() {
    if (isPlatformBrowser(this.platformId)) {
      this.detect();
    }
  }

  private detect(): void {
    const ua = navigator.userAgent;
    const platform = (navigator as any).userAgentData?.platform ?? navigator.platform ?? '';

    // check OS
    if (/iPad|iPhone|iPod/.test(ua) || (platform === 'MacIntel' && navigator.maxTouchPoints > 1)) {
      this.os.set('ios');
    } else if (/Android/.test(ua)) {
      this.os.set('android');
    } else if (/Win/.test(platform) || /Windows/.test(ua)) {
      this.os.set('windows');
    } else if (/Mac/.test(platform) || /Mac OS X/.test(ua)) {
      this.os.set('macos');
    } else if (/Linux/.test(platform) || /Linux/.test(ua)) {
      this.os.set('linux');
    }

    // check browser type
    const uaData = (navigator as any).userAgentData;
    if (uaData?.brands?.some((b: any) => /Edge/i.test(b.brand))) {
      this.browser.set('edge');
    } else if (/Edg\//.test(ua)) {
      this.browser.set('edge');
    } else if (/Firefox\//.test(ua)) {
      this.browser.set('firefox');
    } else if (/Chrome\//.test(ua) && !/Edg\//.test(ua)) {
      this.browser.set('chrome');
    } else if (/Safari\//.test(ua) && !/Chrome\//.test(ua)) {
      this.browser.set('safari');
    }
  }
}