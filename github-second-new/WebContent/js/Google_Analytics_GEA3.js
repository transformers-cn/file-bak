/**
* 
* File Name: Google_Analytics_GEA3.js (グーグルアナリティクス共通)
*　　　　 
* Created: 2014/4/2
* Original Author: Zeng Cheng(DHC)
*
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date:  $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision:  $
* $Author:  $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2014/4/2		Zeng Cheng		新規作成
*	
**/


(function(i,s,o,g,r,a,m){
	i['GoogleAnalyticsObject']=r;i[r]=i[r]||function(){
	(i[r].q=i[r].q||[]).push(arguments)},i[r].l=1*new Date();a=s.createElement(o),
	m=s.getElementsByTagName(o)[0];a.async=1;a.src=g;m.parentNode.insertBefore(a,m)
	})
	
(window,document,'script','//www.google-analytics.com/analytics.js','ga');

//SITとUATした用
// ga('create', 'UA-41515530-2', 'ge.com');

//本番した用
ga('create', 'UA-41515530-3', 'auto');			

$(function(){
	
	//ログイン時間取得
	var pagePath = document.URL;
	if(pagePath.indexOf("login.do") > 0){
	
		sendEvents("geLoginEvent","「ログイン」ボタンを押下");
		
	}

	//共通イベント送付
	$(".googleEventBtn").click(function(){
		if($(this).text() == ''){
			sendEvents("geEventCommon","「" + $(this).attr("value") + "」ボタンを押下");
		}else {
			sendEvents("geEventCommon","「" + $(this).text() + "」ボタンを押下");
		}
	});
	
	//ページ訪問登録
	// 2018/10/16 mod by gaoyangyang for 社名変更 Start
//	if ( document.title == "ログイン | SMFLキャピタル SECOND PLUS" || 
//			document.title == "パスワード再設定依頼作成 | SMFLキャピタル SECOND PLUS" ||
//			document.title == "パスワード再設定完了 | SMFLキャピタル SECOND PLUS" ||
//			document.title == "パスワード再設定 | SMFLキャピタル SECOND PLUS" ) {
	if ( document.title == "ログイン | 三井住友ファイナンス＆リース SECOND PLUS" || 
			document.title == "パスワード再設定依頼作成 | 三井住友ファイナンス＆リース SECOND PLUS" ||
			document.title == "パスワード再設定完了 | 三井住友ファイナンス＆リース SECOND PLUS" ||
			document.title == "パスワード再設定 | 三井住友ファイナンス＆リース SECOND PLUS" ) {
			
		ga('send', 'pageview',{
			'page' : document.title,
			'title': "NotLoggedIn" + "||" + "NotLoggedIn" + "||" + document.title
		});
		
	}else{
		ga('send', 'pageview',{
			'page' : document.title,
			'title': getUserName() + "||" + getGAStoreID() + "||" + document.title
		});
	}
});



function sendEvents(eventCategory,eventLabel){
	
	//社内社外区分
	var inoutflg = document.getElementById("GAssostoreFlg").value; //セッションから取得して、画面に追加必要
	
	//社内場合集計しない
	if(inoutflg == "0"){
	
	//eventCategory: geEventCommon ; geGuPdfEvent ; gePdfEvent ; geViewEventMo ; geViewEventKei ; geReqCgEvent
	
		//ストアのID
		var ankstrcd = document.getElementById("GAstoreId").value;
		
		//ユーザのID
		var ankuserId = getUserName();
		
		//日付と時間
		var hiduke = getEventTimes();
		
		//区切り文字
		kugiriMj = "||";
		
		//1 geEventCommon ; 2 geGuPdfEvent ; 3 gePdfEvent ; 4 geViewEventMo ; 5 geViewEventKei ; 6 geMoChangeEvent ; 7 geEventNewMo ; 8 geLoginEvent ; 9 geLogoutEvent
		if(eventCategory == "geLoginEvent"){
			ga('send', 'event', ankstrcd, eventLabel + kugiriMj + eventCategory  + kugiriMj + getBrowserType() + kugiriMj + getTerminalType() + kugiriMj + hiduke, ankuserId, {
				'page' : "ログインページ",
				'title': ankuserId + "||" + "ログインページ"
			});
		
		}else{
			ga('send', 'event', ankstrcd, eventLabel + kugiriMj + eventCategory  + kugiriMj + getBrowserType() + kugiriMj + getTerminalType() + kugiriMj + hiduke, ankuserId, {
				'page' : document.title,
				'title': ankuserId + "||" + document.title
			});
		}
	}

}

//ユーザネーム取得
function getUserName(){

	//社内社外区分
	var inoutflg = document.getElementById("GAssostoreFlg").value; //セッションから取得して、画面に追加必要
	
	//ユーザのID
	var ankuserId ;
	
	if(inoutflg == '0'){
		//社外ユーザ
		ankuserId = document.getElementById("GAstoreUserId").value; //セッションから取得して、画面に追加必要
	}else if(inoutflg == '1'){
		//社内ユーザ
		ankuserId = document.getElementById("GAssoUserId").value ; //セッションから取得して、画面に追加必要
	}else {
		ankuserId = 'none';
	}
	
	return ankuserId ;
	
}

//取扱店を取得
function getGAStoreID(){
	var toriStoreID = document.getElementById("GAstoreId").value;
	
	return toriStoreID;
}

//日付取得
function getEventTimes(){
	var dObj = new Date()
	
	var hidukeM = "0" + (dObj.getMonth() + 1);
	hidukeM = hidukeM.substr(-2);
	
	var hidukeD = "0" + dObj.getDate();
	hidukeD = hidukeD.substr(-2);
	
	var hidukeH = "0" + dObj.getHours();
	hidukeH = hidukeH.substr(-2);
	
	var hidukeMn = "0" + dObj.getMinutes();
	hidukeMn = hidukeMn.substr(-2);
	
	var hidukeScd = "0" + dObj.getSeconds();
	hidukeScd = hidukeScd.substr(-2);
	
	var hiduke = dObj.getFullYear() + hidukeM + hidukeD  + " " +  hidukeH + ":" + hidukeMn + ":" + hidukeScd;
	
	return hiduke;
	
}

//browser種別取得
function getBrowserType(){

	var Sys = {};
    var browerVersion = '';
    var ua = navigator.userAgent.toLowerCase();
    var s;
    (s = ua.match(/msie ([\d.]+)/)) ? Sys.ie = s[1] :
    (s = ua.match(/firefox\/([\d.]+)/)) ? Sys.firefox = s[1] :
    (s = ua.match(/chrome\/([\d.]+)/)) ? Sys.chrome = s[1] :
    (s = ua.match(/opera.([\d.]+)/)) ? Sys.opera = s[1] :
    (s = ua.match(/version\/([\d.]+).*safari/)) ? Sys.safari = s[1] : 0; 

    if(Sys.ie) browerVersion = 'IE';
    if(Sys.firefox) browerVersion = 'Firefox';
    if(Sys.chrome) browerVersion = 'Chrome';
    if(Sys.opera) browerVersion = 'Opera';
       if(Sys.safari) browerVersion = 'Safari';
    
	return browerVersion;
}

//IPAD or PC 判断
function getTerminalType(){
	
	var ua= navigator.userAgent.toLowerCase(); 
	var terminalType;
	
	var bIsIpad = ua.match(/ipad/i) == "ipad";
		
	if(bIsIpad){
		terminalType = "IPad";
	}else{
		terminalType = "PC";
	} 
	
	return terminalType;
	
}

