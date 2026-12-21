import { Injectable, Inject, DOCUMENT } from '@angular/core';

declare let gtag: Function;

@Injectable({
    providedIn: 'root'
})
export class GoogleAnalyticsService {

    constructor(@Inject(DOCUMENT) private doc: Document){}
    /**
   * GAイベントトラッキング
   * @param eventCategory イベントカテゴリ
   * @param eventLabel  イベントラベル
   */
  sendEvents(eventCategory: string,eventLabel: string) {
    //社内社外区分
    let inoutflgEl = this.doc.getElementById('GAssostoreFlg');
    let inoutflg = inoutflgEl ? (inoutflgEl as HTMLInputElement).value : ''; //セッションから取得して、画面に追加必要
    
    //社内場合集計しない
    if(inoutflg === '0') {
      //eventCategory: geEventCommon ; geGuPdfEvent ; gePdfEvent ; geViewEventMo ; geViewEventKei ; geReqCgEvent
      //ストアのID
      let ankstrcdEl = this.doc.getElementById('GAstoreId');
      let ankstrcd = ankstrcdEl ? (ankstrcdEl as HTMLInputElement).value : '';
      
      //ユーザのID
      let ankuserId = this.getUserName();
      
      //日付と時間
      let hiduke = this.getEventTimes();
      
      //区切り文字
      let kugiriMj = "||";
      
      //1 geEventCommon ; 2 geGuPdfEvent ; 3 gePdfEvent ; 4 geViewEventMo ; 5 geViewEventKei ; 6 geMoChangeEvent ; 7 geEventNewMo ; 8 geLoginEvent ; 9 geLogoutEvent
      if(eventCategory == "geLoginEvent"){
        gtag('send', 'event', ankstrcd, eventLabel + kugiriMj + eventCategory  + kugiriMj + this.getBrowserType() + kugiriMj + this.getTerminalType() + kugiriMj + hiduke, ankuserId, {
          'page' : "ログインページ",
          'title': ankuserId + "||" + "ログインページ"
        });
      
      }else{
        gtag('send', 'event', ankstrcd, eventLabel + kugiriMj + eventCategory  + kugiriMj + this.getBrowserType() + kugiriMj + this.getTerminalType() + kugiriMj + hiduke, ankuserId, {
          'page' : document.title,
          'title': ankuserId + "||" + document.title
        });
      }
    }

  }

    //ユーザネーム取得
    getUserName(){
        //社内社外区分
        let inoutflgEl = this.doc.getElementById('GAssostoreFlg');
        let inoutflg = inoutflgEl ? (inoutflgEl as HTMLInputElement).value : ''; //セッションから取得して、画面に追加必要
        //ユーザのID
        let ankuserId: any = '';
        let ankuserIdEl: any = '';
        if(inoutflg == '0'){
            //社外ユーザ
            ankuserIdEl = this.doc.getElementById('GAstoreUserId');
            ankuserId = ankuserIdEl ? (ankuserIdEl as HTMLInputElement).value : ''; //セッションから取得して、画面に追加必要
        }else if(inoutflg == '1'){
            //社内ユーザ
            ankuserIdEl = this.doc.getElementById('GAssoUserId');
            ankuserId = ankuserIdEl ? (ankuserIdEl as HTMLInputElement).value : ''; //セッションから取得して、画面に追加必要
        }else {
            ankuserId = 'none';
        }
        return ankuserId ;
    }

    //日付取得
    getEventTimes(): string {
        let dObj = new Date();

        let hidukeM = "0" + (dObj.getMonth() + 1);
        hidukeM = hidukeM.slice(-2);
        
        let hidukeD = "0" + dObj.getDate();
        hidukeD = hidukeD.slice(-2);
        
        let hidukeH = "0" + dObj.getHours();
        hidukeH = hidukeH.slice(-2);
        
        let hidukeMn = "0" + dObj.getMinutes();
        hidukeMn = hidukeMn.slice(-2);
        
        let hidukeScd = "0" + dObj.getSeconds();
        hidukeScd = hidukeScd.slice(-2);
        
        let hiduke = dObj.getFullYear() + hidukeM + hidukeD  + " " +  hidukeH + ":" + hidukeMn + ":" + hidukeScd;
        
        return hiduke;
	
    }

    //browser種別取得
    getBrowserType(){
        const ua = (window.navigator?.userAgent || '').toLowerCase();
        const Sys: Record<string, string | null> = {};
        let browerVersion = '';
        
        const msie = ua.match(/msie ([\d.]+)/);
        const firefox = ua.match(/firefox\/([\d.]+)/);
        const chrome = ua.match(/chrome\/([\d.]+)/);
        const opera = ua.match(/opera.([\d.]+)/);
        const safari = ua.match(/version\/([\d.]+).*safari/);

        Sys['ie'] = msie ? msie[1] : null;
        Sys['firefox'] = firefox ? firefox[1] : null;
        Sys['chrome'] = chrome ? chrome[1] : null;
        Sys['opera'] = opera ? opera[1] : null;
        Sys['safari'] = safari ? safari[1] : null;
        
        if(Sys['ie']) browerVersion = 'IE';
        if(Sys['firefox']) browerVersion = 'Firefox';
        if(Sys['chrome']) browerVersion = 'Chrome';
        if(Sys['opera']) browerVersion = 'Opera';
        if(Sys['safari']) browerVersion = 'Safari';
        
        return browerVersion;
    }

    //IPAD or PC 判断
    getTerminalType(){
        const ua = (window.navigator?.userAgent || '').toLowerCase();
        let terminalType: string = '';
        
        const bIsIpad = !!ua.match(/ipad/i);
            
        if (bIsIpad) {
            terminalType = "IPad";
        } else {
            terminalType = "PC";
        } 
        
        return terminalType;
	
    }





}
