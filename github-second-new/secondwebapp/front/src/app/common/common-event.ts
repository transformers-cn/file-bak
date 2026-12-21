import { inject, Injectable} from '@angular/core';
import { Router } from '@angular/router';
import { GoogleAnalyticsService } from '../service/google-analytics-service';
import { GlobalStore } from '../store/global.store';

@Injectable({
    providedIn: 'root'
})
export class CommonEvent {
  constructor(private readonly router: Router, private readonly googleEvent: GoogleAnalyticsService){}
  readonly globalStore = inject(GlobalStore);

  // 画面へ遷移
  openWin(flag: string): void {
    if (flag === 'web') {
      this.googleEvent.sendEvents("geEventCommon","「審査申込」ボタン押下");
      // WEB申込
      this.router.navigate([`/${flag}`],{queryParams:{ ankUkehou:'6', sinkiFlg:'0'}});
    } else if (flag === 'tel') {
      this.googleEvent.sendEvents("geEventCommon","「審査申込」ボタン押下");
      // 電話申込
      this.router.navigate([`/${flag}`],{queryParams:{ ankUkehou:'0', sinkiFlg:'0'}});
    } else if (flag === 'A006') {
      this.googleEvent.sendEvents("geEventCommon","「契約照会」ボタン押下");
      // 契約内容一覧照会
      this.router.navigate([`/${flag}`]);
      // document.forms[0].action = "A006L.do?mode=INI";
    } else if (flag === 'apply') {
      this.googleEvent.sendEvents("geEventCommon","「申込照会・契約手続」ボタン押下");
      // 申込内容一覧照会
      this.router.navigate([`/${flag}`]);
      // document.forms[0].action = "A007.do?mode=INI";
    } else if (flag === 'payment') {
      this.googleEvent.sendEvents("geEventCommon","「入金予定実績照会」ボタン押下");
      // 支払予定実績照会
      this.router.navigate([`/${flag}`]);
      // document.forms[0].action = "B008.do?mode=SEL";
    } else if (flag === 'inquiry') {
      // お問い合わせ
      this.router.navigate([`/${flag}`]);
      // document.forms[0].action = "A025.do?mode=INI";
    } else if (flag === 'C002') {
      this.googleEvent.sendEvents("geEventCommon","「header・サプライヤコード入力」ボタン押下");
      // ストアコード入力
      // SignalStore(root)をクリアする。
      this.globalStore.clearInputStoreData();
      // サプライヤコード入力(C002)画面へ遷移する。
      this.router.navigate([`/${flag}`]);
      // document.forms[0].action = "C002.do?mode=BACK";
    } else if (flag === 'password') {
      this.googleEvent.sendEvents("geEventCommon","「header・パスワード変更」ボタン押下");
      // 
      this.router.navigate([`/${flag}`],{queryParams:{ ceType:'5'}});
    } else if (flag === 'mail') {
      this.googleEvent.sendEvents("geEventCommon","「header・メールアドレス変更」ボタン押下");
      // 
      this.router.navigate([`/${flag}`],{queryParams:{ ceType:'6'}});
    } else if (flag === 'C003') {
      this.googleEvent.sendEvents("geEventCommon","「header・取扱店選択」ボタン押下");
      // 
      this.router.navigate([`/${flag}`]);
      // document.forms[0].action = "store.do?mode=&stoFlg=RESET";
    } else if (flag === 'store_a014') {
      this.googleEvent.sendEvents("geEventCommon","「利用責任者アカウント管理」ボタン押下");
      // 
      this.router.navigate([`/${flag}`],{queryParams:{ stateFlag:'14', clickCount:'1', ceType:'0'}});
    } else if (flag === 'assist') {
      this.googleEvent.sendEvents("geEventCommon","「営業支援」ボタン押下");
      // 営業支援画面
      this.router.navigate([`/${flag}`]);
      // document.forms[0].action = "assist.do?mode=";
    } else if (flag === 'honten_contract') {
      this.googleEvent.sendEvents("geEventCommon","「契約照会」ボタン押下");
      // 本店集計の支店/営業所検索用
      this.router.navigate([`/${flag}`]);
      // document.forms[0].action = "SearchShiten.do?mode=INI";
    } else if (flag === 'honten_payment') {
      this.googleEvent.sendEvents("geEventCommon","「入金予定実績照会」ボタン押下");
      // 本店集計の入金予定実績照会用
      this.router.navigate([`/${flag}`]);
      // document.forms[0].action = "B008.do?mode=SEL&hontenFlag=1";
    } else if (flag === 'PreApp') {
      // 
      this.router.navigate([`/${flag}`]);
      // document.forms[0].action = "PreApp.do";
    } else if (flag === 'busyo') {
      // 部署変更
      this.router.navigate([`/${flag}`]);
      // document.forms[0].action = "A022.do?mode=SELINI";
    } else if (flag === 'store_a018') {
      this.googleEvent.sendEvents("geEventCommon","「アカウント管理」ボタン押下");
      // 
      this.router.navigate([`/${flag}`]);
      // document.forms[0].action = "A018.do?mode=SELINI";
    } else if (flag === 'C004') {
      // 
      this.router.navigate([`/${flag}`]);
    } else if (flag === 'C005') {
      // 
      this.router.navigate([`/${flag}`]);
    }else if (flag === 'C006') {
      // 
      this.router.navigate([`/${flag}`]);
    } else if (flag === 'Top_page_store') {
      // 
      this.router.navigate([`/${flag}`]);
    } else if (flag === 'A035') {
      // 
      this.router.navigate([`/${flag}`]);
    } 
    // loadingWrapper();
		// document.forms[0].submit();

  }
  
}
