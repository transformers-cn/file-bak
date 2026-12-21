import { Component, EventEmitter, inject, Input, OnInit, Output, signal } from '@angular/core';
import { finalize, Subscription, timer } from 'rxjs';
import { NgClass } from "@angular/common";
import { HoverEffect } from '../../common/hover-effect';
import { CommonEvent } from '../../common/common-event';
import { GoogleAnalyticsService } from '../../service/google-analytics-service';
import { ApiService } from '../../service/api.service';
import { HeaderStore } from './header.store';
import { Router } from '@angular/router';
import { GlobalStore } from '../../store/global.store';

@Component({
  selector: 'app-include-header-new-store',
  standalone: true,
  imports: [ HoverEffect, NgClass],
  providers : [HeaderStore],
  templateUrl: './include-header-new-store.html',
  styleUrl: './include-header-new-store.scss'
})
export class IncludeHeaderNewStore implements OnInit{
  constructor(private readonly comEvent: CommonEvent, private readonly apiService: ApiService, private router: Router, private readonly googleEvent: GoogleAnalyticsService){}
  readonly store = inject(HeaderStore);
  readonly globalStore = inject(GlobalStore);

  // 「メニュー」 : 開く/閉じる
  menuFlg: boolean = false;
  toggleMenu(event: MouseEvent, menuWrap: HTMLElement) {
    if (!menuWrap.contains(event.target as HTMLElement) || this.menuFlg === true) {
      this.menuFlg = false;
    } else {
      this.menuFlg = true;
    }
    
  }

  bussFlg: boolean = false;
  cssID: boolean = false;

  ngOnInit(): void {

    // bussFlg初期化
    // 営業支援表示フラグ
    // 社外：ＷＥＢ申込利用、申込内容一覧照会、契約内容一覧照会も表示できる場合、営業支援を表示できる
    // 社内：申込電話受付区分=1の場合、営業支援を表示できる
    if (this.store.sanyoAgent() === '0' && this.store.canUseWebmousikomi() === '1' && this.store.canUseMousikomi() === '1' && this.store.canUseShiharai() === '1') {
      // 社外の場合
	    this.bussFlg = true;
    } else if (this.store.sanyoAgent() === '1' && this.store.canUseTELMousikomi() === '1') {
      // 社内の場合
      this.bussFlg = true;
    }
    // cssID初期化
    // cssIDは、true：グレイを表示。
    if (this.store.canUseTELMousikomi() === '1') {
	    this.cssID = false;
    } else if (this.store.canUseTELMousikomi() === '0') {
	    this.cssID = true;
    } else {
	    if (this.store.canUseWebmousikomi() === '1' || this.store.canUseWebmousikomi() === '2') {
		    this.cssID = false;
	    } else {
		    this.cssID = true;
	    }
    }

  }

  // メニューをクリックして表示。
  get menuClass() {
    if (this.store.canUseMousikomi() !== '1' && this.store.ankHikiuke() === '9') {
      if (this.cssID) {
        if (this.bussFlg) {
          return 'global-submenu3';
        } else {
          return 'global-submenu2';
        }
      } else {
        if (!this.bussFlg) {
          return 'global-submenu4';
        } else {
          return '';
        }
      }
    } else {
      if (this.cssID) {
        if (this.bussFlg) {
          return 'global-submenu5';
        } else {
          return 'global-submenu3';
        }
      } else {
        if (!this.bussFlg) {
          return 'global-submenu6';
        } else {
          return '';
        }
      }
    }
  }


  // HOME
  gohome(): void {
    this.store.home();
    this.googleEvent.sendEvents("geEventCommon","「HOME」ボタン押下"); 
  }

  // 画面へ遷移
  openWin(flag: string): void {
    this.store.openWin(flag);
  }  

  // ログアウト
  logout(): void {
    this.store.logout();
    this.googleEvent.sendEvents("geEventCommon","「ログアウト」ボタン押下");
  }

}
