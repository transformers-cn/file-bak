//Classification: GE Confidential
/**
*
* File Name: A027.js (ＷＥＢ申込(企業情報入力)js)
*　　　　 
* Created: 2008/7/9
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:58:32 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.4 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/9		TengXiaoJun		新規作成
*	2.0		2009/9/16		HuDong			電話申込（共通改修）
*	3.0		2010/04/13		HuDong			ITO対応（WEB申込－企業情報入力）
*	4.0		2010/05/25		HuDong			ITO対応（WEB申込－20100525変更）
*	5.0		2010/06/15		HuDong			ITO対応（WEBサービス－実装UNT002）
*	6.0		2010/07/07		HuDong			ITO対応（WEBサービス異常処理(UNT002)）
	7.0		2012/06/22		HuDong			TDB引用
**/

/**********************************************************************
 * 関数名	：clearKokno()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： 「既契約引用」から貰った顧客番号をクリアする
 **********************************************************************/
function clearKokno() {
	document.forms["A026Form"].elements["a027vo01.kokno"].value = "";
}

/**********************************************************************
 * 関数名	：inyouEnabled()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： A027.jspを呼び出す。
 **********************************************************************/
function inyouEnabled() {
	//if (document.forms["A026Form"].elements["a026vo01.canUseShiharai"].value == "1") {
	//	if(document.forms["A026Form"].elements["a027vo01.stateSelect"][0].checked){
	//		document.forms["A026Form"].keiyakuInyou.disabled = true;
	//	}else if(!document.forms["A026Form"].elements["a027vo01.stateSelect"][0].checked && !document.forms["A026Form"].elements["a027vo01.stateSelect"][1].checked && !document.forms["A026Form"].elements["a027vo01.stateSelect"][2].checked){
	//		document.forms["A026Form"].keiyakuInyou.disabled = true;
	//	}else{
	//		document.forms["A026Form"].keiyakuInyou.disabled = false;
	//	}
	//}
}

/**********************************************************************
 * 関数名	：clearJuSho()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： 郵便番号の入力値は変更されたら、
 * 				住所（漢字、カナ）と市区ｺｰﾄﾞをｸﾘｱする
 **********************************************************************/
function clearJuSho() {
	/* 住所 */
	document.forms["A026Form"].elements["a027vo01.keiJuSho_N1"].value="";
	document.forms["A026Form"].elements["a027vo01.keiJuSho_N2"].value="";
	document.forms["A026Form"].elements["a027vo01.keiJuSho_N3"].value="";
	/* 住所(フリカナ)*/
	document.forms["A026Form"].elements["a027vo01.keiJuSho1"].value="";
	document.forms["A026Form"].elements["a027vo01.keiJuSho2"].value="";
	document.forms["A026Form"].elements["a027vo01.keiJuSho3"].value="";
	
	/* 市区コード*/	
	document.forms["A026Form"].elements["a027vo01.shikucd"].value="";
}

/**********************************************************************
 * 関数名	：alertNoFind()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： A027.jspを呼び出す。
 **********************************************************************/
 function alertNoFind() {
	alert(getMessageByID("MSG029"));
}

/**********************************************************************
 * 関数名	：alertCustomNoFind()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： WEBサービスから取引先情報が取得できない
 **********************************************************************/
 function alertCustomNoFind() {
	alert(getMessageByID("MSG038"));
}

/**********************************************************************
 * 関数名	：grdUpEnabled()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： A027.jspを呼び出す。
 **********************************************************************/
var typeSelectCnt = 0;
function grdUpEnabled() {

	//MOD BY CHENXF FOR 電話申込対応 START 2009/9/25
	//電話申込の場合は、ビジネスローンが表示しないため、画面制御がしない
	if (typeof(document.forms["A026Form"].elements["a027vo01.typeSelect"][1]) == "object") {
		typeSelectCnt = 0;
		//ビジネスローンが選ばれた場合は、
		if (document.forms["A026Form"].elements["a027vo01.typeSelect"][1].checked) {		
			//グレードアップが選択不可とする
			document.forms["A026Form"].elements["a027vo01.stateSelect"][2].disabled = true;
			//前回より、グレードアップがすでに選択された場合は
			if (document.forms["A026Form"].elements["a027vo01.stateSelect"][2].checked) {
				//既契約引用をチェックされた場合。
				if (document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][2].checked) {
					if (confirm("お申込形態が変更されました。画面入力内容をクリアしてよろしいですか？")) {
						//グレードアップが選択不可のため、新規に切り替える
						typeSelectCnt = 1;
						document.forms["A026Form"].elements["a027vo01.stateSelect"][0].checked = true;
						document.forms["A026Form"].elements["a027vo01.stateSelect"][0].onClick= checkedMoushiKomi();
						document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][0].checked = false;
						document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][1].checked = false;
						document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][2].checked = false;
						document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][0].disabled = false;
						document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][1].disabled = false;
						document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][2].disabled = true;
						
						document.getElementById("initShow").style.display = "";
						document.getElementById("level2").style.display = "none";
					}else{
						document.forms["A026Form"].elements["a027vo01.typeSelect"][0].checked = true;
						document.forms["A026Form"].elements["a027vo01.stateSelect"][2].disabled = false;
					}
				} else if (document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][1].checked) {
					//帝国データバンク引用をチェックされた以外の場合。
					document.forms["A026Form"].elements["a027vo01.stateSelect"][0].checked = true;
					document.forms["A026Form"].elements["a027vo01.stateSelect"][0].onClick= checkedMoushiKomi();
					document.getElementById("initShow").style.display = "none";
				} else {
					//上記の以外の場合。
					document.forms["A026Form"].elements["a027vo01.stateSelect"][0].checked = true;
					document.forms["A026Form"].elements["a027vo01.stateSelect"][0].onClick= checkedMoushiKomi();
					document.getElementById("initShow").style.display = "";
				}
				
			}
			
		} else {
			//ビジネスローンの以外場合は、グレードアップが選択可とする
			document.forms["A026Form"].elements["a027vo01.stateSelect"][2].disabled = false;
		}
	}
	//MOD BY CHENXF FOR 電話申込対応 END 2009/9/25
}

/**********************************************************************
 * 関数名	：zgKbnEnabled()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： A027.jspを呼び出す。
 **********************************************************************/	
function zgKbnEnabled() {

	if (document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][1].checked) {
		return;
	}
	if (document.forms["A026Form"].elements["a027vo01.hiKoKbn"].value == 'ZZ') {
		// コード固定で、法人呼称前後区分を使えなくする
		document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][0].checked = false;
		document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][1].checked = false;
		document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][0].disabled = true;
		document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][1].disabled = true;
	} else {
		if(document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][0].disabled){
			document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][0].checked = true;
		}
		document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][0].disabled = false;
		document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][1].disabled = false;
	}
}

/**********************************************************************
 * 関数名	：chkPostNo()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： A027.jspを呼び出す。
 **********************************************************************/
function chkPostNo() {
	var str;

	str = document.forms["A026Form"].elements["a027vo01.zipNo1"].value;
	if (((event.keyCode >= 96) && (event.keyCode <= 105)) ||
		((event.keyCode >= 48) && (event.keyCode <= 57))) {
		if (str.length == 3) {
			document.forms["A026Form"].elements["a027vo01.zipNo2"].focus();
			document.forms["A026Form"].elements["a027vo01.zipNo2"].select();
		}
	}
}	

/**********************************************************************
 * 関数名	：popUpAddrList()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： A027.jspを呼び出す。
 **********************************************************************/
function popUpAddrList() {
	window.open('/second/do/WebApplication?ActionType=showPopupAddrList&Zip1=&Zip2=', 'addrList', "width=600,height=400,scrollbars=no,resizable=no,dependent=yes");
}

/**********************************************************************
 * 関数名	：popUpContract()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： A027.jspを呼び出す。
 **********************************************************************/
 function popUpContract() {
 	popUpWindow("A006.do?mode=SELINI&flag=1","1000","680",0,0,0,1,0,0,window.screenTop,window.screenLeft);
}	

/**********************************************************************
 * 関数名	：setSearchAddr()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： A027.jspを呼び出す。
 **********************************************************************/
function setSearchAddr(addrValue1, addrValue2, addrValue4, addrValue5,shikucd) {
	/* 住所 */
	document.forms["A026Form"].elements["a027vo01.keiJuSho_N1"].value=String(addrValue1);
	document.forms["A026Form"].elements["a027vo01.keiJuSho_N2"].value=String(addrValue2);
	document.forms["A026Form"].elements["a027vo01.keiJuSho_N3"].value="";
	/* 住所(フリカナ)*/
	document.forms["A026Form"].elements["a027vo01.keiJuSho1"].value=String(addrValue4);
	document.forms["A026Form"].elements["a027vo01.keiJuSho2"].value=String(addrValue5);
	document.forms["A026Form"].elements["a027vo01.keiJuSho3"].value="";
	
	/* 市区コード*/	
	document.forms["A026Form"].elements["a027vo01.shikucd"].value=String(shikucd);
	
	// ADD BY HUDONG FOR 「漢字・カナ」住所入力の対応 START
	document.getElementById('fix').scrollIntoView(true);
	
	// 住所なし
	if (document.forms["A026Form"].elements["a027vo01.isAlertNoFind"].value == '1') {
		moveCursorToEnd(document.forms["A026Form"].elements["a027vo01.zipNo1"]);
	} else {
		moveCursorToEnd(document.forms["A026Form"].elements["a027vo01.keiJuSho_N2"]);
	}
	// ADD BY HUDONG FOR 「漢字・カナ」住所入力の対応 END
}

/**********************************************************************
 * 関数名	：screenEnabled()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： A027.jspを呼び出す。
 **********************************************************************/
function screenEnabled(){
	grdUpEnabled();
	inyouEnabled();
	zgKbnEnabled();
	// ADD BY HUDONG FOR 「漢字・カナ」住所入力の対応 START
	// 住所検索の実行後
	if (document.forms["A026Form"].elements["mode"].value == 'SEL') {
		document.getElementById('fix').scrollIntoView(true);
		// 住所なし
		if (document.forms["A026Form"].elements["a027vo01.isAlertNoFind"].value == '1') {
			moveCursorToEnd(document.forms["A026Form"].elements["a027vo01.zipNo1"]);
		} else {
			moveCursorToEnd(document.forms["A026Form"].elements["a027vo01.keiJuSho_N2"]);
		}		
	}
	// ADD BY HUDONG FOR 「漢字・カナ」住所入力の対応 END
}

/**********************************************************************
 * 関数名	：setContract()
 * 引数		：なし 
 * 戻り値	：なし 
 * 機能説明	： A006.jspを呼び出す。
 **********************************************************************/
function setContract(_acc_cd,_sumCd) {
	// MOD BY HUDONG 20100615 FOR ITO START
	document.forms["A026Form"].elements["a027vo01.acc_cd"].value = _acc_cd;
	document.forms["A026Form"].elements["a027vo01.sumCd"].value = _sumCd;
	// MOD BY HUDONG 20100615 FOR ITO END
	document.forms["A026Form"].elements["a027vo01.citationFlg"].value = 0;
	doSubmit("CPY");
}

/**********************************************************************
 * 関数名	：showAddr()
 * 引数		：なし 
 * 戻り値	：なし 
 * 機能説明	： A027.jspを呼び出す。
 **********************************************************************/
function showAddr() {	
	document.forms["A026Form"].elements["mode"].value = 'SEL';
	document.forms["A026Form"].submit();	
}

/**********************************************************************
 * 関数名	：popUpAddrList()
 * 引数		：なし 
 * 戻り値	：なし 
 * 機能説明	： A027.jspを呼び出す。
 **********************************************************************/
function popUpAddrList() {
	document.forms["A026Form"].elements["a027vo01.isPopWIn"].value="";
	var url = "A027_02.do?mode=SELINI&ankZip1=" + document.forms["A026Form"].elements["a027vo01.zipNo1"].value + "&ankZip2=" + document.forms["A026Form"].elements["a027vo01.zipNo2"].value;		
	popUpWindow(url,1200,800,0,0,0,1,0,0);
}	
		
/**********************************************************************
 * 関数名	：doSubmit()
 * 引数		：flg
 * 戻り値	：なし 
 * 機能説明	： A027.jspを呼び出す。
 **********************************************************************/
 var errChar = "";
function doSubmit(flg) {
	
	//アップロードボタンを押す
	if (flg == 'NEX') {
	//MOD BY HUDONG 20120710 START
	if (document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][0].checked
		|| document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][1].checked
		|| document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][2].checked) {
		if (!isFullSizeChar(getAddr())) {			
			document.forms["A026Form"].elements["a027vo01.addrErrMsg"].value = "ERR017";		
			document.forms["A026Form"].elements["a027vo01.addrErrChar"].value = errChar;			
		}
		document.forms["A026Form"].elements["a027vo01.tdbcdHidden"].value = document.forms["A026Form"].elements["a027vo01.tdbcd"].value;
		document.forms["A026Form"].elements["mode"].value = flg;
		document.forms["A026Form"].submit();	
	}
	//MOD BY HUDONG 20120710 END
	} 
	
	if (flg == 'CPY') {		
		document.forms["A026Form"].elements["mode"].value = flg;
		document.forms["A026Form"].submit();	
	}		
}

/**********************************************************************
 * 関数名	：btnAlertSubmit()
 * 引数		：flag
 * 戻り値	：なし 
 * 機能説明	： A027.jspを呼び出す。
 **********************************************************************/
function btnAlertSubmit(flag){
	if(window.confirm(getMessageByID("MSG028"))){
		// MOD BY HUDONG FOR 電話申込（共通改修） START
		//document.forms["A026Form"].action = "APPEND.do";
		// WEB申込の場合
		if (document.forms["A026Form"].elements["a026vo01.ankUkehou"].value == '6') {
			document.forms["A026Form"].action = "overMosikomi.do";
		// 電話申込の場合
		} else {
			document.forms["A026Form"].action = "overMosikomiTEL.do";
		}
		document.forms["A026Form"].submit();
		//window.close();
		// MOD BY HUDONG FOR 電話申込（共通改修） END
	}
}

/**********************************************************************
 * 関数名	：getAddr()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： doSubmitを呼び出す。
 **********************************************************************/
 function getAddr() {
 	var addr = "";
 	addr += document.forms["A026Form"].elements["a027vo01.keiJuSho1"].value;
 	addr += document.forms["A026Form"].elements["a027vo01.keiJuSho2"].value;
 	addr += document.forms["A026Form"].elements["a027vo01.keiJuSho3"].value; 	
 	return addr;
 }

/********************************************************************************/
/*関数名	：isFullSizeChar(StrVariable)
/*用途	：全角文字の
/*
/*引数	：StrVariable,　文字列
/*戻値	：true / fasle  全角文字/非全角文字
/*備考	：
/*
/********************************************************************************/
function isFullSizeChar(StrVariable) {
	for(i = 0; i < StrVariable.length; i++) {
		if (!fullSizeCharCheck(StrVariable.charAt(i))) { 
			errChar = StrVariable.charAt(i);
			return false;
		}
	}
	//戻る値
	return true;
}

/**************************************************************/
/*関数名	：fullSizeCharCheck(charA)
/*用途	：単一全角文字
/*
/*引数	：charA,　単一文字
/*戻値	：true / fasle  全角文字/非全角文字
/*
/*備考	：
/***************************************************************/
function fullSizeCharCheck(charA) {
	var low = 0;
	var high = DbDictionary.length;
	var mid =  Math.floor(high / 2);
	var tempChar;

	tempChar =  charA.charCodeAt(0);
			
	//全角文字は対応の半角文字があれば転換する
	while(low <= high && mid < DbDictionary.length) {
		if( tempChar < DbDictionary[mid][0]) {
			high = mid - 1;
			mid =  Math.floor((low + high) / 2);
		}
		else if( tempChar > DbDictionary[mid][0]) {
			low = mid + 1;
			mid =  Math.floor((low + high) / 2);
		}
		else {
			return true;
		}
	}
	
	//「ガギグゲゴザジズゼゾダヂヅデドバビブベボパピプペポヴ」の時
	//「ｶﾞｷﾞｸﾞｹﾞｺﾞｻﾞｼﾞｽﾞｾﾞｿﾞﾀﾞﾁﾞﾂﾞﾃﾞﾄﾞﾊﾞﾋﾞﾌﾞﾍﾞﾎﾞﾊﾟﾋﾟﾌﾟﾍﾟﾎﾟｳﾞ」に転換する
	low = 0;
	high = DbDictionary2.length;
	mid = Math.floor(high / 2);
	tempChar =  charA.charCodeAt(0);
	while(low <= high && mid < DbDictionary2.length) {
		if( tempChar < DbDictionary2[mid][0]) {
			high = mid - 1;
			mid =  Math.floor((low + high) / 2);
		}
		else if( tempChar > DbDictionary2[mid][0]) {
			low = mid + 1;
			mid =  Math.floor((low + high) / 2);
		}
		else {
			return true;
		}
	}
	
	return false;
}

window.onunload = function(){
	closeSubWin();
}

//**UNICODE中に半角文字と全角文字の対照テーブル　ONE　*/
var BDictionary = new Array( new Array( 0x0020,0x3000),          //         :  　
						new Array( 0x0021,0xff01 ),          //      !  :  ！
						new Array( 0x0022,0x2033 ),         //      "  :  ″
						new Array( 0x0023,0xff03 ),          //      #  :  ＃
						new Array( 0x0024,0xff04 ),          //      $  :  ＄
						new Array( 0x0025,0xff05 ),          //      %  :  ％
						new Array( 0x0026,0xff06 ),          //      &  :  ＆
						new Array( 0x0027,0x2019 ),         //      '  :  ’
						new Array( 0x0028,0xff08 ),          //      (  :  （
						new Array( 0x0029,0xff09 ),          //      )  :  ）
						new Array( 0x002a,0xff0a ),          //      *  :  ＊
						new Array( 0x002b,0xff0b ),          //      +  :  ＋
						new Array( 0x002c,0xff0c ),          //      ,  :  ，
						new Array( 0x002d,0xff0d ),          //      -  :  －
						new Array( 0x002e,0xff0e ),          //      .  :  ．
						new Array( 0x002f,0xff0f ),           //      /  :  ／
						new Array( 0x0030,0xff10 ),          //      0  :  ０
						new Array( 0x0031,0xff11 ),          //      1  :  １
						new Array( 0x0032,0xff12 ),          //      2  :  ２
						new Array( 0x0033,0xff13 ),          //      3  :  ３
						new Array( 0x0034,0xff14 ),          //      4  :  ４
						new Array( 0x0035,0xff15 ),          //      5  :  ５
						new Array( 0x0036,0xff16 ),          //      6  :  ６
						new Array( 0x0037,0xff17 ),          //      7  :  ７
						new Array( 0x0038,0xff18 ),          //      8  :  ８
						new Array( 0x0039,0xff19 ),          //      9  :  ９
						new Array( 0x003a,0xff1a ),          //      :  :  ：
						new Array( 0x003b,0xff1b ),          //      ;  :  ；
						new Array( 0x003c,0xff1c ),          //      <  :  ＜
						new Array( 0x003d,0xff1d ),          //      =  :  ＝
						new Array( 0x003e,0xff1e ),          //      >  :  ＞
						new Array( 0x003f,0xff1f ),           //      ?  :  ？
						new Array( 0x0040,0xff20 ),          //      @  :  ＠
						new Array( 0x0041,0xff21 ),          //      A  :  Ａ
						new Array( 0x0042,0xff22 ),          //      B  :  Ｂ
						new Array( 0x0043,0xff23 ),          //      C  :  Ｃ
						new Array( 0x0044,0xff24 ),          //      D  :  Ｄ
						new Array( 0x0045,0xff25 ),          //      E  :  Ｅ
						new Array( 0x0046,0xff26 ),          //      F  :  Ｆ
						new Array( 0x0047,0xff27 ),          //      G  :  Ｇ
						new Array( 0x0048,0xff28 ),          //      H  :  Ｈ
						new Array( 0x0049,0xff29 ),          //      I  :  Ｉ
						new Array( 0x004a,0xff2a ),          //      J  :  Ｊ
						new Array( 0x004b,0xff2b ),          //      K  :  Ｋ
						new Array( 0x004c,0xff2c ),          //      L  :  Ｌ
						new Array( 0x004d,0xff2d ),          //      M  :  Ｍ
						new Array( 0x004e,0xff2e ),          //      N  :  Ｎ
						new Array( 0x004f,0xff2f ),           //      O  :  Ｏ
						new Array( 0x0050,0xff30 ),          //      P  :  Ｐ
						new Array( 0x0051,0xff31 ),          //      Q  :  Ｑ
						new Array( 0x0052,0xff32 ),          //      R  :  Ｒ
						new Array( 0x0053,0xff33 ),          //      S  :  Ｓ
						new Array( 0x0054,0xff34 ),          //      T  :  Ｔ
						new Array( 0x0055,0xff35 ),          //      U  :  Ｕ
						new Array( 0x0056,0xff36 ),          //      V  :  Ｖ
						new Array( 0x0057,0xff37 ),          //      W  :  Ｗ
						new Array( 0x0058,0xff38 ),          //      X  :  Ｘ
						new Array( 0x0059,0xff39 ),          //      Y  :  Ｙ
						new Array( 0x005a,0xff3a ),          //      Z  :  Ｚ
						new Array( 0x005b,0xff3b ),          //      [  :  ［
						new Array( 0x005c,0xff3c ),          //      \  :  ＼
						new Array( 0x005d,0xff3d ),          //      ]  :  ］
						new Array( 0x005e,0xff3e ),          //      ^  :  ＾
						new Array( 0x005f,0xff3f ),          //      _  :  ＿
						new Array( 0x0060,0xff40 ),          //      `  :  ｀
						new Array( 0x0061,0xff41 ),          //      a  :  ａ
						new Array( 0x0062,0xff42 ),          //      b  :  ｂ
						new Array( 0x0063,0xff43 ),          //      c  :  ｃ
						new Array( 0x0064,0xff44 ),          //      d  :  ｄ
						new Array( 0x0065,0xff45 ),          //      e  :  ｅ
						new Array( 0x0066,0xff46 ),          //      f  :  ｆ
						new Array( 0x0067,0xff47 ),          //      g  :  ｇ
						new Array( 0x0068,0xff48 ),          //      h  :  ｈ
						new Array( 0x0069,0xff49 ),          //      i  :  ｉ
						new Array( 0x006a,0xff4a ),          //      j  :  ｊ
						new Array( 0x006b,0xff4b ),          //      k  :  ｋ
						new Array( 0x006c,0xff4c ),          //      l  :  ｌ
						new Array( 0x006d,0xff4d ),          //      m  :  ｍ
						new Array( 0x006e,0xff4e ),          //      n  :  ｎ
						new Array( 0x006f,0xff4f ),          //      o  :  ｏ
						new Array( 0x0070,0xff50 ),          //      p  :  ｐ
						new Array( 0x0071,0xff51 ),          //      q  :  ｑ
						new Array( 0x0072,0xff52 ),          //      r  :  ｒ
						new Array( 0x0073,0xff53 ),          //      s  :  ｓ
						new Array( 0x0074,0xff54 ),          //      t  :  ｔ
						new Array( 0x0075,0xff55 ),          //      u  :  ｕ
						new Array( 0x0076,0xff56 ),          //      v  :  ｖ
						new Array( 0x0077,0xff57 ),          //      w  :  ｗ
						new Array( 0x0078,0xff58 ),          //      x  :  ｘ
						new Array( 0x0079,0xff59 ),          //      y  :  ｙ
						new Array( 0x007a,0xff5a ),          //      z  :  ｚ
						new Array( 0x007b,0xff5b ),          //      {  :  ｛
						new Array( 0x007c,0xff5c ),          //      |  :  ｜
						new Array( 0x007d,0xff5d ),          //      }  :  ｝
						new Array( 0x007e,0xff5e ),          //      ~  :  ～
						new Array( 0xff61,0x3002 ),          //      ｡  :  。
						new Array( 0xff62,0x300c ),          //      ｢  :  「
						new Array( 0xff63,0x300d ),          //      ｣  :  」
						new Array( 0xff64,0x3001 ),          //      ､  :  、
						new Array( 0xff65,0x30fb ),          //      ･  :  ・
						new Array( 0xff66,0x30f2 ),          //      ｦ  :  ヲ
						new Array( 0xff67,0x30a1 ),          //      ｧ  :  ァ
						new Array( 0xff68,0x30a3 ),          //      ｨ  :  ィ
						new Array( 0xff69,0x30a5 ),          //      ｩ  :  ゥ
						new Array( 0xff6a,0x30a7 ),          //      ｪ  :  ェ
						new Array( 0xff6b,0x30a9 ),          //      ｫ  :  ォ
						new Array( 0xff6c,0x30e3 ),          //      ｬ  :  ャ
						new Array( 0xff6d,0x30e5 ),          //      ｭ  :  ュ
						new Array( 0xff6e,0x30e7 ),          //      ｮ  :  ョ
						new Array( 0xff6f,0x30c3 ),          //      ｯ  :  ッ
						new Array( 0xff70,0x30fc ),          //      ｰ  :  ー
						new Array( 0xff71,0x30a2 ),          //      ｱ  :  ア
						new Array( 0xff72,0x30a4 ),          //      ｲ  :  イ
						new Array( 0xff73,0x30a6 ),          //      ｳ  :  ウ
						new Array( 0xff74,0x30a8 ),          //      ｴ  :  エ
						new Array( 0xff75,0x30aa ),          //      ｵ  :  オ
						new Array( 0xff76,0x30ab ),          //      ｶ  :  カ
						new Array( 0xff77,0x30ad ),          //      ｷ  :  キ
						new Array( 0xff78,0x30af ),          //      ｸ  :  ク
						new Array( 0xff79,0x30b1 ),          //      ｹ  :  ケ
						new Array( 0xff7a,0x30b3 ),          //      ｺ  :  コ
						new Array( 0xff7b,0x30b5 ),          //      ｻ  :  サ
						new Array( 0xff7c,0x30b7 ),          //      ｼ  :  シ
						new Array( 0xff7d,0x30b9 ),          //      ｽ  :  ス
						new Array( 0xff7e,0x30bb ),          //      ｾ  :  セ
						new Array( 0xff7f,0x30bd ),          //      ｿ  :  ソ
						new Array( 0xff80,0x30bf ),          //      ﾀ  :  タ
						new Array( 0xff81,0x30c1 ),          //      ﾁ  :  チ
						new Array( 0xff82,0x30c4 ),          //      ﾂ  :  ツ
						new Array( 0xff83,0x30c6 ),          //      ﾃ  :  テ
						new Array( 0xff84,0x30c8 ),          //      ﾄ  :  ト
						new Array( 0xff85,0x30ca ),          //      ﾅ  :  ナ
						new Array( 0xff86,0x30cb ),          //      ﾆ  :  ニ
						new Array( 0xff87,0x30cc ),          //      ﾇ  :  ヌ
						new Array( 0xff88,0x30cd ),          //      ﾈ  :  ネ
						new Array( 0xff89,0x30ce ),          //      ﾉ  :  ノ
						new Array( 0xff8a,0x30cf ),          //      ﾊ  :  ハ
						new Array( 0xff8b,0x30d2 ),          //      ﾋ  :  ヒ
						new Array( 0xff8c,0x30d5 ),          //      ﾌ  :  フ
						new Array( 0xff8d,0x30d8 ),          //      ﾍ  :  ヘ
						new Array( 0xff8e,0x30db ),          //      ﾎ  :  ホ
						new Array( 0xff8f,0x30de ),          //      ﾏ  :  マ
						new Array( 0xff90,0x30df ),          //      ﾐ  :  ミ
						new Array( 0xff91,0x30e0 ),          //      ﾑ  :  ム
						new Array( 0xff92,0x30e1 ),          //      ﾒ  :  メ
						new Array( 0xff93,0x30e2 ),          //      ﾓ  :  モ
						new Array( 0xff94,0x30e4 ),          //      ﾔ  :  ヤ
						new Array( 0xff95,0x30e6 ),          //      ﾕ  :  ユ
						new Array( 0xff96,0x30e8 ),          //      ﾖ  :  ヨ
						new Array( 0xff97,0x30e9 ),          //      ﾗ  :  ラ
						new Array( 0xff98,0x30ea ),          //      ﾘ  :  リ
						new Array( 0xff99,0x30eb ),          //      ﾙ  :  ル
						new Array( 0xff9a,0x30ec ),          //      ﾚ  :  レ
						new Array( 0xff9b,0x30ed ),          //      ﾛ  :  ロ
						new Array( 0xff9c,0x30ef ),          //      ﾜ  :  ワ
						new Array( 0xff9d,0x30f3 ),          //      ﾝ  :  ン
						new Array( 0xff9e,0x309b ),          //      ﾞ  :  ゛
						new Array( 0xff9f,0x309c ) );        //      ﾟ  :  ゜
				     
/**	UNICODE中に半角文字と全角文字の対照テーブル　TWO　*/
var DbDictionary = new Array( new Array( 0x2019,0x0027 ),          //      ’  :  '
						new Array( 0x2033,0x0022 ),          //      ″  :  "
						new Array( 0x3000,0x0020 ),          //      　  :
						new Array( 0x3001,0xff64 ),          //      、  :  ､
						new Array( 0x3002,0xff61 ),          //      。  :  ｡
						new Array( 0x300c,0xff62 ),          //      「  :  ｢
						new Array( 0x300d,0xff63 ),          //      」  :  ｣
						new Array( 0x309b,0xff9e ),          //      ゛  :  ﾞ
						new Array( 0x309c,0xff9f ),          //      ゜  :  ﾟ
						new Array( 0x30a1,0xff67 ),          //      ァ  :  ｧ
						new Array( 0x30a2,0xff71 ),          //      ア  :  ｱ
						new Array( 0x30a3,0xff68 ),          //      ィ  :  ｨ
						new Array( 0x30a4,0xff72 ),          //      イ  :  ｲ
						new Array( 0x30a5,0xff69 ),          //      ゥ  :  ｩ
						new Array( 0x30a6,0xff73 ),          //      ウ  :  ｳ
						new Array( 0x30a7,0xff6a ),          //      ェ  :  ｪ
						new Array( 0x30a8,0xff74 ),          //      エ  :  ｴ
						new Array( 0x30a9,0xff6b ),          //      ォ  :  ｫ
						new Array( 0x30aa,0xff75 ),          //      オ  :  ｵ
						new Array( 0x30ab,0xff76 ),          //      カ  :  ｶ
						new Array( 0x30ad,0xff77 ),          //      キ  :  ｷ
						new Array( 0x30af,0xff78 ),          //      ク  :  ｸ
						new Array( 0x30b1,0xff79 ),          //      ケ  :  ｹ
						new Array( 0x30b3,0xff7a ),          //      コ  :  ｺ
						new Array( 0x30b5,0xff7b ),          //      サ  :  ｻ
						new Array( 0x30b7,0xff7c ),          //      シ  :  ｼ
						new Array( 0x30b9,0xff7d ),          //      ス  :  ｽ
						new Array( 0x30bb,0xff7e ),          //      セ  :  ｾ
						new Array( 0x30bd,0xff7f ),          //      ソ  :  ｿ
						new Array( 0x30bf,0xff80 ),          //      タ  :  ﾀ
						new Array( 0x30c1,0xff81 ),          //      チ  :  ﾁ
						new Array( 0x30c3,0xff6f ),          //      ッ  :  ｯ
						new Array( 0x30c4,0xff82 ),          //      ツ  :  ﾂ
						new Array( 0x30c6,0xff83 ),          //      テ  :  ﾃ
						new Array( 0x30c8,0xff84 ),          //      ト  :  ﾄ
						new Array( 0x30ca,0xff85 ),          //      ナ  :  ﾅ
						new Array( 0x30cb,0xff86 ),          //      ニ  :  ﾆ
						new Array( 0x30cc,0xff87 ),          //      ヌ  :  ﾇ
						new Array( 0x30cd,0xff88 ),          //      ネ  :  ﾈ
						new Array( 0x30ce,0xff89 ),          //      ノ  :  ﾉ
						new Array( 0x30cf,0xff8a ),          //      ハ  :  ﾊ
						new Array( 0x30d2,0xff8b ),          //      ヒ  :  ﾋ
						new Array( 0x30d5,0xff8c ),          //      フ  :  ﾌ
						new Array( 0x30d8,0xff8d ),          //      ヘ  :  ﾍ
						new Array( 0x30db,0xff8e ),          //      ホ  :  ﾎ
						new Array( 0x30de,0xff8f ),          //      マ  :  ﾏ
						new Array( 0x30df,0xff90 ),          //      ミ  :  ﾐ
						new Array( 0x30e0,0xff91 ),          //      ム  :  ﾑ
						new Array( 0x30e1,0xff92 ),          //      メ  :  ﾒ
						new Array( 0x30e2,0xff93 ),          //      モ  :  ﾓ
						new Array( 0x30e3,0xff6c ),          //      ャ  :  ｬ
						new Array( 0x30e4,0xff94 ),          //      ヤ  :  ﾔ
						new Array( 0x30e5,0xff6d ),          //      ュ  :  ｭ
						new Array( 0x30e6,0xff95 ),          //      ユ  :  ﾕ
						new Array( 0x30e7,0xff6e ),          //      ョ  :  ｮ
						new Array( 0x30e8,0xff96 ),          //      ヨ  :  ﾖ
						new Array( 0x30e9,0xff97 ),          //      ラ  :  ﾗ
						new Array( 0x30ea,0xff98 ),          //      リ  :  ﾘ
						new Array( 0x30eb,0xff99 ),          //      ル  :  ﾙ
						new Array( 0x30ec,0xff9a ),          //      レ  :  ﾚ
						new Array( 0x30ed,0xff9b ),          //      ロ  :  ﾛ
						new Array( 0x30ef,0xff9c ),          //      ワ  :  ﾜ
						new Array( 0x30f2,0xff66 ),          //      ヲ  :  ｦ
						new Array( 0x30f3,0xff9d ),          //      ン  :  ﾝ
						new Array( 0x30fb,0xff65 ),          //      ・  :  ･
						new Array( 0x30fc,0xff70 ),          //      ー  :  ｰ
						new Array( 0xff01,0x0021 ),          //      ！  :  !
						new Array( 0xff03,0x0023 ),          //      ＃  :  #
						new Array( 0xff04,0x0024 ),          //      ＄  :  $
						new Array( 0xff05,0x0025 ),          //      ％  :  %
						new Array( 0xff06,0x0026 ),          //      ＆  :  &
						new Array( 0xff08,0x0028 ),          //      （  :  (
						new Array( 0xff09,0x0029 ),          //      ）  :  )
						new Array( 0xff0a,0x002a ),          //      ＊  :  *
						new Array( 0xff0b,0x002b ),          //      ＋  :  +
						new Array( 0xff0c,0x002c ),          //      ，  :  ,
						new Array( 0xff0d,0x002d ),          //      －  :  -
						new Array( 0xff0e,0x002e ),          //      ．  :  .
						new Array( 0xff0f,0x002f ),          //      ／  :  /
						new Array( 0xff10,0x0030 ),          //      ０  :  0
						new Array( 0xff11,0x0031 ),          //      １  :  1
						new Array( 0xff12,0x0032 ),          //      ２  :  2
						new Array( 0xff13,0x0033 ),          //      ３  :  3
						new Array( 0xff14,0x0034 ),          //      ４  :  4
						new Array( 0xff15,0x0035 ),          //      ５  :  5
						new Array( 0xff16,0x0036 ),          //      ６  :  6
						new Array( 0xff17,0x0037 ),          //      ７  :  7
						new Array( 0xff18,0x0038 ),          //      ８  :  8
						new Array( 0xff19,0x0039 ),          //      ９  :  9
						new Array( 0xff1a,0x003a ),          //      ：  :  :
						new Array( 0xff1b,0x003b ),          //      ；  :  ;
						new Array( 0xff1c,0x003c ),          //      ＜  :  <
						new Array( 0xff1d,0x003d ),          //      ＝  :  =
						new Array( 0xff1e,0x003e ),          //      ＞  :  >
						new Array( 0xff1f,0x003f ),          //      ？  :  ?
						new Array( 0xff20,0x0040 ),          //      ＠  :  @
						new Array( 0xff21,0x0041 ),          //      Ａ  :  A
						new Array( 0xff22,0x0042 ),          //      Ｂ  :  B
						new Array( 0xff23,0x0043 ),          //      Ｃ  :  C
						new Array( 0xff24,0x0044 ),          //      Ｄ  :  D
						new Array( 0xff25,0x0045 ),          //      Ｅ  :  E
						new Array( 0xff26,0x0046 ),          //      Ｆ  :  F
						new Array( 0xff27,0x0047 ),          //      Ｇ  :  G
						new Array( 0xff28,0x0048 ),          //      Ｈ  :  H
						new Array( 0xff29,0x0049 ),          //      Ｉ  :  I
						new Array( 0xff2a,0x004a ),          //      Ｊ  :  J
						new Array( 0xff2b,0x004b ),          //      Ｋ  :  K
						new Array( 0xff2c,0x004c ),          //      Ｌ  :  L
						new Array( 0xff2d,0x004d ),          //      Ｍ  :  M
						new Array( 0xff2e,0x004e ),          //      Ｎ  :  N
						new Array( 0xff2f,0x004f ),          //      Ｏ  :  O
						new Array( 0xff30,0x0050 ),          //      Ｐ  :  P
						new Array( 0xff31,0x0051 ),          //      Ｑ  :  Q
						new Array( 0xff32,0x0052 ),          //      Ｒ  :  R
						new Array( 0xff33,0x0053 ),          //      Ｓ  :  S
						new Array( 0xff34,0x0054 ),          //      Ｔ  :  T
						new Array( 0xff35,0x0055 ),          //      Ｕ  :  U
						new Array( 0xff36,0x0056 ),          //      Ｖ  :  V
						new Array( 0xff37,0x0057 ),          //      Ｗ  :  W
						new Array( 0xff38,0x0058 ),          //      Ｘ  :  X
						new Array( 0xff39,0x0059 ),          //      Ｙ  :  Y
						new Array( 0xff3a,0x005a ),          //      Ｚ  :  Z
						new Array( 0xff3b,0x005b ),          //      ［  :  [
						new Array( 0xff3c,0x005c ),          //      ＼  :  \
						new Array( 0xff3d,0x005d ),          //      ］  :  ]
						new Array( 0xff3e,0x005e ),          //      ＾  :  ^
						new Array( 0xff3f,0x005f ),          //      ＿  :  _
						new Array( 0xff40,0x0060 ),          //      ｀  :  `
						new Array( 0xff41,0x0061 ),          //      ａ  :  a
						new Array( 0xff42,0x0062 ),          //      ｂ  :  b
						new Array( 0xff43,0x0063 ),          //      ｃ  :  c
						new Array( 0xff44,0x0064 ),          //      ｄ  :  d
						new Array( 0xff45,0x0065 ),          //      ｅ  :  e
						new Array( 0xff46,0x0066 ),          //      ｆ  :  f
						new Array( 0xff47,0x0067 ),          //      ｇ  :  g
						new Array( 0xff48,0x0068 ),          //      ｈ  :  h
						new Array( 0xff49,0x0069 ),          //      ｉ  :  i
						new Array( 0xff4a,0x006a ),          //      ｊ  :  j
						new Array( 0xff4b,0x006b ),          //      ｋ  :  k
						new Array( 0xff4c,0x006c ),          //      ｌ  :  l
						new Array( 0xff4d,0x006d ),          //      ｍ  :  m
						new Array( 0xff4e,0x006e ),          //      ｎ  :  n
						new Array( 0xff4f,0x006f ),          //      ｏ  :  o
						new Array( 0xff50,0x0070 ),          //      ｐ  :  p
						new Array( 0xff51,0x0071 ),          //      ｑ  :  q
						new Array( 0xff52,0x0072 ),          //      ｒ  :  r
						new Array( 0xff53,0x0073 ),          //      ｓ  :  s
						new Array( 0xff54,0x0074 ),          //      ｔ  :  t
						new Array( 0xff55,0x0075 ),          //      ｕ  :  u
						new Array( 0xff56,0x0076 ),          //      ｖ  :  v
						new Array( 0xff57,0x0077 ),          //      ｗ  :  w
						new Array( 0xff58,0x0078 ),          //      ｘ  :  x
						new Array( 0xff59,0x0079 ),          //      ｙ  :  y
						new Array( 0xff5a,0x007a ),          //      ｚ  :  z
						new Array( 0xff5b,0x007b ),          //      ｛  :  {
						new Array( 0xff5c,0x007c ),          //      ｜  :  |
						new Array( 0xff5d,0x007d ),        //      ｝  :  }
						new Array( 0xff5e,0x007e ) );        //      ～  :  ~
				
/**	UNICODE中に半角文字と全角文字の対照テーブル　THREE　*/
var DbDictionary2 = new Array( new Array( 0x30ac,0xff76,0xff9e ),		//      ガ  :  ｶﾞ
						new Array( 0x30ae,0xff77,0xff9e ),		//      ギ  :  ｷﾞ
						new Array( 0x30b0,0xff78,0xff9e ),		//      グ  :  ｸﾞ
						new Array( 0x30b2,0xff79,0xff9e ),		//      ゲ  :  ｹﾞ
						new Array( 0x30b4,0xff7a,0xff9e ),		//      ゴ  :  ｺﾞ
						new Array( 0x30b6,0xff7b,0xff9e ),		//      ザ  :  ｻﾞ
						new Array( 0x30b8,0xff7c,0xff9e ),		//      ジ  :  ｼﾞ
						new Array( 0x30ba,0xff7d,0xff9e ),		//      ズ  :  ｽﾞ
						new Array( 0x30bc,0xff7e,0xff9e ),		//      ゼ  :  ｾﾞ
						new Array( 0x30be,0xff7f,0xff9e ),		//      ゾ  :  ｿﾞ
						new Array( 0x30c0,0xff80,0xff9e ),		//      ダ  :  ﾀﾞ
						new Array( 0x30c2,0xff81,0xff9e ),		//      ヂ  :  ﾁﾞ
						new Array( 0x30c5,0xff82,0xff9e ),		//      ヅ  :  ﾂﾞ
						new Array( 0x30c7,0xff83,0xff9e ),		//      デ  :  ﾃﾞ
						new Array( 0x30c9,0xff84,0xff9e ),		//      ド  :  ﾄﾞ
						new Array( 0x30d0,0xff8a,0xff9e ),		//      バ  :  ﾊﾞ
						new Array( 0x30d1,0xff8a,0xff9f ),		//      パ  :  ﾊﾟ
						new Array( 0x30d3,0xff8b,0xff9e ),		//      ビ  :  ﾋﾞ
						new Array( 0x30d4,0xff8b,0xff9f ),		//      ピ  :  ﾋﾟ
						new Array( 0x30d6,0xff8c,0xff9e ),		//      ブ  :  ﾌﾞ
						new Array( 0x30d7,0xff8c,0xff9f ),		//      プ  :  ﾌﾟ
						new Array( 0x30d9,0xff8d,0xff9e ),		//      ベ  :  ﾍﾞ
						new Array( 0x30da,0xff8d,0xff9f ),		//      ペ  :  ﾍﾟ
						new Array( 0x30dc,0xff8e,0xff9e ),		//      ボ  :  ﾎﾞ
						new Array( 0x30dd,0xff8e,0xff9f ),		//      ポ  :  ﾎﾟ
						new Array( 0x30f4,0xff73,0xff9e ) );		//      ヴ  :  ｳﾞ
						
/**********************************************************************
 * 関数名	：doLoad()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： 画面の初期表示時、表示項目を設定する。
 **********************************************************************/
var hojin = "";
var denwa = "";
var hojinName = "";
var tdbcd = "";
var hiKoKbn = "";
var hoKoZgKbn1 = true;
var hoKoZgKbn2 = false;
var keiNam_N = "";
var keiNam = "";
var keiTelNo1 = "";
var keiTelNo2 = "";
var keiTelNo3 = "";
var zipNo1 = "";
var zipNo2 = "";
var keiJuSho_N1 = "";
var keiJuSho_N2 = "";
var keiJuSho_N3 = "";
var keiJuSho1 = "";
var keiJuSho2 = "";
var keiJuSho3 = "";
var setSuYmd = "";
var setSuYmd_Year = "";
var setSuYmd_Month = "";
var shiHonKin = "";
var nenSho = "";
var daiNam_N1 = "";
var daiNam_N2 = "";
var daiNam1 = "";
var daiNam2 = "";

var selected1 = "";
var selected2 = "";
var beforeSelected1 = "";
var beforeSelected2 = "";
var sameSelected1 = "";
var sameSelected2 = "";
var clickCnt = 0;
var checkCnt = 0;
function doLoad(){
	document.getElementById("level1").style.display = "none";
	document.getElementById("level2").style.display = "none";
	document.getElementById("initShow").style.display = "none";
	hojinName = document.forms["A026Form"].elements["a027vo01.hojinName"].value;
	tdbcd = document.forms["A026Form"].elements["a027vo01.tdbcd"].value;
	hojin = document.forms["A026Form"].elements["a027vo01.hojin"].value;
	denwa = document.forms["A026Form"].elements["a027vo01.denwa"].value;
	hiKoKbn = document.forms["A026Form"].elements["a027vo01.hiKoKbn"].value;
	hoKoZgKbn1 = document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][0].checked;
	hoKoZgKbn2 = document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][1].checked;
	keiNam_N = document.forms["A026Form"].elements["a027vo01.keiNam_N"].value;
	keiNam = document.forms["A026Form"].elements["a027vo01.keiNam"].value;
	keiTelNo1 = document.forms["A026Form"].elements["a027vo01.keiTelNo1"].value;
	keiTelNo2 = document.forms["A026Form"].elements["a027vo01.keiTelNo2"].value;
	keiTelNo3 = document.forms["A026Form"].elements["a027vo01.keiTelNo3"].value;
	zipNo1 = document.forms["A026Form"].elements["a027vo01.zipNo1"].value;
	zipNo2 = document.forms["A026Form"].elements["a027vo01.zipNo2"].value;
	keiJuSho_N1 = document.forms["A026Form"].elements["a027vo01.keiJuSho_N1"].value;
	keiJuSho_N2 = document.forms["A026Form"].elements["a027vo01.keiJuSho_N2"].value;
	keiJuSho_N3 = document.forms["A026Form"].elements["a027vo01.keiJuSho_N3"].value;
	keiJuSho1 = document.forms["A026Form"].elements["a027vo01.keiJuSho1"].value;
	keiJuSho2 = document.forms["A026Form"].elements["a027vo01.keiJuSho2"].value;
	keiJuSho3 = document.forms["A026Form"].elements["a027vo01.keiJuSho3"].value;
	setSuYmd = document.forms["A026Form"].elements["a027vo01.setSuYmd"].value;
	setSuYmd_Year = document.forms["A026Form"].elements["a027vo01.setSuYmd_Year"].value;
	setSuYmd_Month = document.forms["A026Form"].elements["a027vo01.setSuYmd_Month"].value;
	shiHonKin = document.forms["A026Form"].elements["a027vo01.shiHonKin"].value;
	nenSho = document.forms["A026Form"].elements["a027vo01.nenSho"].value;
	daiNam_N1 = document.forms["A026Form"].elements["a027vo01.daiNam_N1"].value;
	daiNam_N2 = document.forms["A026Form"].elements["a027vo01.daiNam_N2"].value;
	daiNam1 = document.forms["A026Form"].elements["a027vo01.daiNam1"].value;
	daiNam2 = document.forms["A026Form"].elements["a027vo01.daiNam2"].value;
}

/**********************************************************************
 * 関数名	：checkedMoushiKomi()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： 申込形態を選択する時、入力方法が選択できることになる。
 **********************************************************************/
var isMoushiKomiChecked = false;
function checkedMoushiKomi(){
	checkCnt++;
	var selectId;
	var stateSelectObj = document.forms["A026Form"].elements["a027vo01.stateSelect"];
	if(stateSelectObj[0].checked){
		selectId = "0";
	}else if(stateSelectObj[1].checked){
		selectId = "1";
	}else if(stateSelectObj[2].checked){
		selectId = "2";
	}
	if(selected1 != selectId){
		beforeSelected1 =selected1;
		sameSelected1 = "";
	}else{
		sameSelected1 = selected1;
	}
	selected1 = selectId;

	if(stateSelectObj[0].checked){
		//「新規」を選択した場合
		//「全項目を新規入力」
		document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][0].disabled = false;
		//「帝国データバンク引用」
		document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][1].disabled = false;
		//「既契約引用」
		document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][2].disabled = true;
		isMoushiKomiChecked = true;
	}	
	if(stateSelectObj[1].checked){
		//「当社契約先増設」を選択した場合
		//「全項目を新規入力」
		document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][0].disabled = true;
		//「帝国データバンク引用」
		document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][1].disabled = false;
		//「既契約引用」
		document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][2].disabled = false;
		isMoushiKomiChecked = true;
	}
	if(stateSelectObj[2].checked){
		//「当社契約先入替」を選択した場合
		//「全項目を新規入力」
		document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][0].disabled = true;
		//「帝国データバンク引用」
		document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][1].disabled = false;
		//「既契約引用」
		document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][2].disabled = false;
		isMoushiKomiChecked = true;
	}
	
	//キャンセルの場合、元状態に保存。
	if (typeSelectCnt == 0){
		if(!checkChange("1")){
			
			if(stateSelectObj[0].checked){
				//「新規」を選択した場合
				//「全項目を新規入力」
				document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][0].disabled = false;
				//「帝国データバンク引用」
				document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][1].disabled = false;
				//「既契約引用」
				document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][2].disabled = true;
				isMoushiKomiChecked = true;
			}	
			if(stateSelectObj[1].checked){
				//「当社契約先増設」を選択した場合
				//「全項目を新規入力」
				document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][0].disabled = true;
				//「帝国データバンク引用」
				document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][1].disabled = false;
				//「既契約引用」
				document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][2].disabled = false;
				isMoushiKomiChecked = true;
			}
			if(stateSelectObj[2].checked){
				//「当社契約先入替」を選択した場合
				//「全項目を新規入力」
				document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][0].disabled = true;
				//「帝国データバンク引用」
				document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][1].disabled = false;
				//「既契約引用」
				document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][2].disabled = false;
				isMoushiKomiChecked = true;
			}
			return;
		}
	}else{
		selected2 = "";
		typeSelectCnt = 0;
	}
	
	
	document.getElementById("level1").style.display = "";
	if(selected2 == "" ){
		if(selectId=="0"){
			document.getElementById("initShow").style.display ="";
		}else{
			document.getElementById("initShow").style.display ="none";
		}
	}
	
}

/**********************************************************************
 * 関数名	：checkedNyuryoku(flag)
 * 引数		：帝国データバンク引用時、呼称（前・後）をチェックかどうかフラグ
 * 戻り値	：なし 
 * 機能説明	： 入力方法を選択する時、表示項目を設定する。
 **********************************************************************/
function checkedNyuryoku(flag){
	typeSelectCnt = 0;
	clickCnt++;
	var nyuryokuSelectObj = document.forms["A026Form"].elements["a027vo01.ankwebmouniu"];
	if(nyuryokuSelectObj[0].checked){
		selectId = "0";
	}else if(nyuryokuSelectObj[1].checked){
		selectId = "1";
	}else if(nyuryokuSelectObj[2].checked){
		selectId = "2";
	}
	
	if(selected2 != selectId){
		beforeSelected2 =selected2;
		sameSelected2 = "";
	}else{
		sameSelected2 = selected2;
	}
	selected2 = selectId;

	document.getElementById("initShow").style.display = "none";
	
	if(isMoushiKomiChecked){
		if(!checkChange("2")){
			return;
		}
		document.getElementById("level2").style.display = "";
		if(nyuryokuSelectObj[0].checked){
			//「全項目を新規入力」を選択した場合
			document.getElementById("level3").style.display = "none";
			document.getElementById("level4").style.display = "none";
			document.getElementById("level5").style.display = "";
			displayOrHide(true);
		}
		if(nyuryokuSelectObj[1].checked){
			//「帝国データバンク引用」を選択した場合
			document.getElementById("level3").style.display = "";
			document.getElementById("level4").style.display = "none";
			document.getElementById("level5").style.display = "";
			displayOrHide(false);
			if(flag){
				document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][0].checked = false;
				document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][1].checked = false;
			}
		}
		if(nyuryokuSelectObj[2].checked){
			//「既契約引用」を選択した場合
			document.getElementById("level3").style.display = "none";
			document.getElementById("level4").style.display = "";
			if(sameSelected2 == ""){
				document.getElementById("level5").style.display = "none";
			}
			displayOrHide(true);
		}
	}
}

/**********************************************************************
 * 関数名	：displayOrHide()
 * 引数		：flag
 * 戻り値	：なし 
 * 機能説明	： 引数はtrue(false)の場合、下記の項目を表示(非表示)する。
 **********************************************************************/
function displayOrHide(flag){
	if(flag){
		//下記の項目を表示する。
		document.getElementById("keiNam_id").style.display = "";
		document.getElementById("zipNo_id").style.display = "";
		document.getElementById("keiJuSho_id").style.display = "";
		document.getElementById("setSuYmd_id").style.display = "";
		document.getElementById("shiHonKin_id").style.display = "";
		document.getElementById("nenSho_id").style.display = "";
		document.getElementById("daiNam_N_id").style.display = "";
		document.getElementById("daiNam_id").style.display = "";
		//下記の項目ableする。
		document.forms["A026Form"].elements["a027vo01.hiKoKbn"].disabled = false;
		document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][0].checked = hoKoZgKbn1;
		document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][1].checked = hoKoZgKbn2;
		document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][0].disabled = false;
		document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][1].disabled = false;
		document.forms["A026Form"].elements["a027vo01.keiNam_N"].readOnly = false;
		document.forms["A026Form"].elements["a027vo01.keiNam_N"].className = "imeOn";
		document.forms["A026Form"].elements["a027vo01.keiJuSho_N2"].readOnly = false;
		document.forms["A026Form"].elements["a027vo01.keiJuSho_N2"].className = "imeOn";
		document.forms["A026Form"].elements["a027vo01.keiJuSho_N2"].size = "35";
		document.forms["A026Form"].elements["a027vo01.keiJuSho_N3"].readOnly = false;
		document.forms["A026Form"].elements["a027vo01.keiJuSho_N3"].className = "imeOn";
		document.forms["A026Form"].elements["a027vo01.keiJuSho_N3"].size = "35";
		//必須イメージを表示する。
		document.getElementById("hiKoKbn_req").style.display = "";
		document.getElementById("hoKoZgKbn_req").style.display = "";
		document.getElementById("keiNam_N_req").style.display = "";
		document.getElementById("keiJuSho_N_req").style.display = "";
		document.getElementById("keiTelNo_req").style.display = "";
		document.getElementById("keiTelNo_any").style.display = "none";
	}else{
		//下記の項目を非表示する。
		document.getElementById("keiNam_id").style.display = "none";
		document.getElementById("zipNo_id").style.display = "none";
		document.getElementById("keiJuSho_id").style.display = "none";
		document.getElementById("setSuYmd_id").style.display = "none";
		document.getElementById("shiHonKin_id").style.display = "none";
		document.getElementById("nenSho_id").style.display = "none";
		document.getElementById("daiNam_N_id").style.display = "none";
		document.getElementById("daiNam_id").style.display = "none";
		//下記の項目disableする。
		document.forms["A026Form"].elements["a027vo01.hiKoKbn"].disabled = true;
		document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][0].disabled = true;
		document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][1].disabled = true;
		document.forms["A026Form"].elements["a027vo01.keiNam_N"].readOnly = true;
		document.forms["A026Form"].elements["a027vo01.keiNam_N"].className = "inputReadOnlyField";
		document.forms["A026Form"].elements["a027vo01.keiJuSho_N2"].readOnly = true;
		document.forms["A026Form"].elements["a027vo01.keiJuSho_N2"].className = "inputReadOnlyField";
		document.forms["A026Form"].elements["a027vo01.keiJuSho_N2"].size = "43";
		document.forms["A026Form"].elements["a027vo01.keiJuSho_N3"].readOnly = true;
		document.forms["A026Form"].elements["a027vo01.keiJuSho_N3"].className = "inputReadOnlyField";
		document.forms["A026Form"].elements["a027vo01.keiJuSho_N3"].size = "43";
		//必須イメージを非表示する。
		document.getElementById("hiKoKbn_req").style.display = "none";
		document.getElementById("hoKoZgKbn_req").style.display = "none";
		document.getElementById("keiNam_N_req").style.display = "none";
		document.getElementById("keiJuSho_N_req").style.display = "none";
		document.getElementById("keiTelNo_req").style.display = "none";
		document.getElementById("keiTelNo_any").style.display = "";
	}
}

/**********************************************************************
 * 関数名	：checkChange(flag)
 * 引数		：flag
 * 戻り値	：boolean
 * 機能説明	： 画面に、入力項目が変更かどうか判断する、true:変更、false:未変更
 **********************************************************************/
function checkChange(flag){

	if(flag == "1"){
		//申込形態
		if(selected2 == "1"){
			return false;
		}else if(sameSelected1 == "" && ((beforeSelected1 =="0" && selected1 != "0") || (beforeSelected1 != "0" && selected1 == "0")) && selected2 != "" && checkCnt>1){
			if(!confirm("お申込形態が変更されました。画面入力内容をクリアしてよろしいですか？")){
				document.forms["A026Form"].elements["a027vo01.stateSelect"][beforeSelected1].checked = true;
				selected1 = beforeSelected1;
				return false;
			}
			if (existId("obj_valitation_error")) {
				document.getElementById("obj_valitation_error").style.display = "none";
			}
			
			
			document.getElementById("level2").style.display = "none";
			
			//入力方法を表示しない
			document.getElementById("level1").style.display ="none";
			
			document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][0].checked = false;
			document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][1].checked = false;
			document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][2].checked = false;
			selected2 = "";
			clickCnt = 0;
			
			//企業コードテキストボックスが入力不可になる。
			document.forms["A026Form"].elements["a027vo01.tdbcd"].disabled = false;
			//「引用」ボタンを表示しない。
			document.getElementById("tdbInYouId").style.display = "";
			//「リセット」ボタンを表示する。
			document.getElementById("tdbResetId").style.display = "none";
			
			//入力内容を初期化
			document.forms["A026Form"].elements["a027vo01.hojinName"].value ="";
			document.forms["A026Form"].elements["a027vo01.tdbcd"].value ="";
			document.forms["A026Form"].elements["a027vo01.tdbcdHidden"].value ="";
			document.forms["A026Form"].elements["a027vo01.hoKoZgKbnHidden"].value="";
			document.forms["A026Form"].elements["a027vo01.hojin"].value ="";
			document.forms["A026Form"].elements["a027vo01.denwa"].value ="";
			document.forms["A026Form"].elements["a027vo01.hiKoKbn"].value =hiKoKbn;
			document.forms["A026Form"].elements["a027vo01.hiKoKbnHidden"].value ="0";
			document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][0].checked = hoKoZgKbn1;
			document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][1].checked = hoKoZgKbn2;
			document.forms["A026Form"].elements["a027vo01.keiNam_N"].value ="";
			document.forms["A026Form"].elements["a027vo01.keiNam"].value ="";
			document.forms["A026Form"].elements["a027vo01.keiTelNo1"].value ="";
			document.forms["A026Form"].elements["a027vo01.keiTelNo2"].value ="";
			document.forms["A026Form"].elements["a027vo01.keiTelNo3"].value ="";
			document.forms["A026Form"].elements["a027vo01.zipNo1"].value ="";
			document.forms["A026Form"].elements["a027vo01.zipNo2"].value ="";
			document.forms["A026Form"].elements["a027vo01.keiJuSho_N1"].value ="";
			document.forms["A026Form"].elements["a027vo01.keiJuSho_N2"].value ="";
			document.forms["A026Form"].elements["a027vo01.keiJuSho_N3"].value ="";
			document.forms["A026Form"].elements["a027vo01.keiJuSho1"].value ="";
			document.forms["A026Form"].elements["a027vo01.keiJuSho2"].value ="";
			document.forms["A026Form"].elements["a027vo01.keiJuSho3"].value ="";
			document.forms["A026Form"].elements["a027vo01.setSuYmd"].value ="";
			document.forms["A026Form"].elements["a027vo01.setSuYmd_Year"].value ="";
			document.forms["A026Form"].elements["a027vo01.setSuYmd_Month"].value ="";
			document.forms["A026Form"].elements["a027vo01.shiHonKin"].value ="";
			document.forms["A026Form"].elements["a027vo01.nenSho"].value ="";
			document.forms["A026Form"].elements["a027vo01.daiNam_N1"].value ="";
			document.forms["A026Form"].elements["a027vo01.daiNam_N2"].value ="";
			document.forms["A026Form"].elements["a027vo01.daiNam1"].value ="";
			document.forms["A026Form"].elements["a027vo01.daiNam2"].value ="";
		}
	}else{
		//入力方法
		if(selected2 != "0" && beforeSelected2 == "0" && sameSelected2 =="" && clickCnt>1){
			if(document.forms["A026Form"].elements["a027vo01.hiKoKbn"].value!=hiKoKbn
			||(document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][0].checked!=hoKoZgKbn1
			&&document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][1].checked!=hoKoZgKbn2)
			||document.forms["A026Form"].elements["a027vo01.keiNam_N"].value!=keiNam_N
			||document.forms["A026Form"].elements["a027vo01.keiNam"].value!=keiNam
			||document.forms["A026Form"].elements["a027vo01.keiTelNo1"].value!=keiTelNo1
			||document.forms["A026Form"].elements["a027vo01.keiTelNo2"].value!=keiTelNo2
			||document.forms["A026Form"].elements["a027vo01.keiTelNo3"].value!=keiTelNo3
			||document.forms["A026Form"].elements["a027vo01.zipNo1"].value!=zipNo1
			||document.forms["A026Form"].elements["a027vo01.zipNo2"].value!=zipNo2
			||document.forms["A026Form"].elements["a027vo01.keiJuSho_N1"].value!=keiJuSho_N1
			||document.forms["A026Form"].elements["a027vo01.keiJuSho_N2"].value!=keiJuSho_N2
			||document.forms["A026Form"].elements["a027vo01.keiJuSho_N3"].value!=keiJuSho_N3
			||document.forms["A026Form"].elements["a027vo01.keiJuSho1"].value!=keiJuSho1
			||document.forms["A026Form"].elements["a027vo01.keiJuSho2"].value!=keiJuSho2
			||document.forms["A026Form"].elements["a027vo01.keiJuSho3"].value!=keiJuSho3
			||document.forms["A026Form"].elements["a027vo01.setSuYmd"].value!=setSuYmd
			||document.forms["A026Form"].elements["a027vo01.setSuYmd_Year"].value!=setSuYmd_Year
			||document.forms["A026Form"].elements["a027vo01.setSuYmd_Month"].value!=setSuYmd_Month
			||document.forms["A026Form"].elements["a027vo01.shiHonKin"].value!=shiHonKin
			||document.forms["A026Form"].elements["a027vo01.nenSho"].value!=nenSho
			||document.forms["A026Form"].elements["a027vo01.daiNam_N1"].value!=daiNam_N1
			||document.forms["A026Form"].elements["a027vo01.daiNam_N2"].value!=daiNam_N2
			||document.forms["A026Form"].elements["a027vo01.daiNam1"].value!=daiNam1
			||document.forms["A026Form"].elements["a027vo01.daiNam2"].value!=daiNam2){
				if(!confirm("入力方法が変更されました。画面入力内容をクリアしてよろしいですか？")){
					document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][beforeSelected2].checked = true;
					selected2 = beforeSelected2;
					return false;
				}
				if (existId("obj_valitation_error")) {
					document.getElementById("obj_valitation_error").style.display = "none";
				}
				//入力内容を初期化
				document.forms["A026Form"].elements["a027vo01.hojinName"].value ="";
				document.forms["A026Form"].elements["a027vo01.tdbcd"].value ="";
				document.forms["A026Form"].elements["a027vo01.tdbcdHidden"].value ="";
				document.forms["A026Form"].elements["a027vo01.hoKoZgKbnHidden"].value="";
				document.forms["A026Form"].elements["a027vo01.hojin"].value ="";
				document.forms["A026Form"].elements["a027vo01.denwa"].value ="";
				document.forms["A026Form"].elements["a027vo01.hiKoKbn"].value =hiKoKbn;
				document.forms["A026Form"].elements["a027vo01.hiKoKbnHidden"].value ="0";
				document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][0].checked = hoKoZgKbn1;
				document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][1].checked = hoKoZgKbn2;
				document.forms["A026Form"].elements["a027vo01.keiNam_N"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiNam"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiTelNo1"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiTelNo2"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiTelNo3"].value ="";
				document.forms["A026Form"].elements["a027vo01.zipNo1"].value ="";
				document.forms["A026Form"].elements["a027vo01.zipNo2"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiJuSho_N1"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiJuSho_N2"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiJuSho_N3"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiJuSho1"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiJuSho2"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiJuSho3"].value ="";
				document.forms["A026Form"].elements["a027vo01.setSuYmd"].value ="";
				document.forms["A026Form"].elements["a027vo01.setSuYmd_Year"].value ="";
				document.forms["A026Form"].elements["a027vo01.setSuYmd_Month"].value ="";
				document.forms["A026Form"].elements["a027vo01.shiHonKin"].value ="";
				document.forms["A026Form"].elements["a027vo01.nenSho"].value ="";
				document.forms["A026Form"].elements["a027vo01.daiNam_N1"].value ="";
				document.forms["A026Form"].elements["a027vo01.daiNam_N2"].value ="";
				document.forms["A026Form"].elements["a027vo01.daiNam1"].value ="";
				document.forms["A026Form"].elements["a027vo01.daiNam2"].value ="";
				
				//企業コードテキストボックスが入力不可になる。
				document.forms["A026Form"].elements["a027vo01.tdbcd"].disabled = false;
				//「引用」ボタンを表示しない。
				document.getElementById("tdbInYouId").style.display = "";
				//「リセット」ボタンを表示する。
				document.getElementById("tdbResetId").style.display = "none";
				
			}
		}else if(selected2 != "1" && beforeSelected2 == "1" && sameSelected2 =="" && clickCnt>1){
			if(document.forms["A026Form"].elements["a027vo01.hojinName"].value!=hojinName
			||document.forms["A026Form"].elements["a027vo01.tdbcd"].value!=tdbcd
			||document.forms["A026Form"].elements["a027vo01.hiKoKbn"].value!=hiKoKbn
			||(document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][0].checked!=hoKoZgKbn1
			&&document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][1].checked!=hoKoZgKbn2)
			||document.forms["A026Form"].elements["a027vo01.keiNam_N"].value!=keiNam_N
			||document.forms["A026Form"].elements["a027vo01.keiTelNo1"].value!=keiTelNo1
			||document.forms["A026Form"].elements["a027vo01.keiTelNo2"].value!=keiTelNo2
			||document.forms["A026Form"].elements["a027vo01.keiTelNo3"].value!=keiTelNo3
			||document.forms["A026Form"].elements["a027vo01.keiJuSho_N1"].value!=keiJuSho_N1
			||document.forms["A026Form"].elements["a027vo01.keiJuSho_N2"].value!=keiJuSho_N2
			||document.forms["A026Form"].elements["a027vo01.keiJuSho_N3"].value!=keiJuSho_N3
			){
				if(!confirm("入力方法が変更されました。画面入力内容をクリアしてよろしいですか？")){
					document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][beforeSelected2].checked = true;
					selected2 = beforeSelected2;
					return false;
				}
				if (existId("obj_valitation_error")) {
					document.getElementById("obj_valitation_error").style.display = "none";
				}
				//入力内容を初期化
				document.forms["A026Form"].elements["a027vo01.hojinName"].value ="";
				document.forms["A026Form"].elements["a027vo01.tdbcd"].value ="";
				document.forms["A026Form"].elements["a027vo01.tdbcdHidden"].value ="";
				document.forms["A026Form"].elements["a027vo01.hoKoZgKbnHidden"].value="";
				document.forms["A026Form"].elements["a027vo01.hojin"].value ="";
				document.forms["A026Form"].elements["a027vo01.denwa"].value ="";
				document.forms["A026Form"].elements["a027vo01.hiKoKbn"].value =hiKoKbn;
				document.forms["A026Form"].elements["a027vo01.hiKoKbnHidden"].value ="0";
				document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][0].checked = hoKoZgKbn1;
				document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][1].checked = hoKoZgKbn2;
				document.forms["A026Form"].elements["a027vo01.keiNam_N"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiNam"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiTelNo1"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiTelNo2"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiTelNo3"].value ="";
				document.forms["A026Form"].elements["a027vo01.zipNo1"].value ="";
				document.forms["A026Form"].elements["a027vo01.zipNo2"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiJuSho_N1"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiJuSho_N2"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiJuSho_N3"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiJuSho1"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiJuSho2"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiJuSho3"].value ="";
				document.forms["A026Form"].elements["a027vo01.setSuYmd"].value ="";
				document.forms["A026Form"].elements["a027vo01.setSuYmd_Year"].value ="";
				document.forms["A026Form"].elements["a027vo01.setSuYmd_Month"].value ="";
				document.forms["A026Form"].elements["a027vo01.shiHonKin"].value ="";
				document.forms["A026Form"].elements["a027vo01.nenSho"].value ="";
				document.forms["A026Form"].elements["a027vo01.daiNam_N1"].value ="";
				document.forms["A026Form"].elements["a027vo01.daiNam_N2"].value ="";
				document.forms["A026Form"].elements["a027vo01.daiNam1"].value ="";
				document.forms["A026Form"].elements["a027vo01.daiNam2"].value ="";
				
				//企業コードテキストボックスが入力不可になる。
				document.forms["A026Form"].elements["a027vo01.tdbcd"].disabled = false;
				//「引用」ボタンを表示しない。
				document.getElementById("tdbInYouId").style.display = "";
				//「リセット」ボタンを表示する。
				document.getElementById("tdbResetId").style.display = "none";
				
			}
		}else if(selected2 != "2" && beforeSelected2 == "2" && sameSelected2 =="" && clickCnt>1){
		
			if(document.forms["A026Form"].elements["a027vo01.hojin"].value!=hojin
			||document.forms["A026Form"].elements["a027vo01.denwa"].value!=denwa
			||document.forms["A026Form"].elements["a027vo01.hiKoKbn"].value!=hiKoKbn
			||(document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][0].checked!=hoKoZgKbn1
			&&document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][1].checked!=hoKoZgKbn2)
			||document.forms["A026Form"].elements["a027vo01.keiNam_N"].value!=keiNam_N
			||document.forms["A026Form"].elements["a027vo01.keiNam"].value!=keiNam
			||document.forms["A026Form"].elements["a027vo01.keiTelNo1"].value!=keiTelNo1
			||document.forms["A026Form"].elements["a027vo01.keiTelNo2"].value!=keiTelNo2
			||document.forms["A026Form"].elements["a027vo01.keiTelNo3"].value!=keiTelNo3
			||document.forms["A026Form"].elements["a027vo01.zipNo1"].value!=zipNo1
			||document.forms["A026Form"].elements["a027vo01.zipNo2"].value!=zipNo2
			||document.forms["A026Form"].elements["a027vo01.keiJuSho_N1"].value!=keiJuSho_N1
			||document.forms["A026Form"].elements["a027vo01.keiJuSho_N2"].value!=keiJuSho_N2
			||document.forms["A026Form"].elements["a027vo01.keiJuSho_N3"].value!=keiJuSho_N3
			||document.forms["A026Form"].elements["a027vo01.keiJuSho1"].value!=keiJuSho1
			||document.forms["A026Form"].elements["a027vo01.keiJuSho2"].value!=keiJuSho2
			||document.forms["A026Form"].elements["a027vo01.keiJuSho3"].value!=keiJuSho3
			||document.forms["A026Form"].elements["a027vo01.setSuYmd"].value!=setSuYmd
			||document.forms["A026Form"].elements["a027vo01.setSuYmd_Year"].value!=setSuYmd_Year
			||document.forms["A026Form"].elements["a027vo01.setSuYmd_Month"].value!=setSuYmd_Month
			||document.forms["A026Form"].elements["a027vo01.shiHonKin"].value!=shiHonKin
			||document.forms["A026Form"].elements["a027vo01.nenSho"].value!=nenSho
			||document.forms["A026Form"].elements["a027vo01.daiNam_N1"].value!=daiNam_N1
			||document.forms["A026Form"].elements["a027vo01.daiNam_N2"].value!=daiNam_N2
			||document.forms["A026Form"].elements["a027vo01.daiNam1"].value!=daiNam1
			||document.forms["A026Form"].elements["a027vo01.daiNam2"].value!=daiNam2
			){
				if(!confirm("入力方法が変更されました。画面入力内容をクリアしてよろしいですか？")){
					document.forms["A026Form"].elements["a027vo01.ankwebmouniu"][beforeSelected2].checked = true;
					selected2 = beforeSelected2;
					return false;
				}
				if (existId("obj_valitation_error")) {
					document.getElementById("obj_valitation_error").style.display = "none";
				}
				//入力内容を初期化
				document.forms["A026Form"].elements["a027vo01.hojinName"].value ="";
				document.forms["A026Form"].elements["a027vo01.tdbcd"].value ="";
				document.forms["A026Form"].elements["a027vo01.tdbcdHidden"].value ="";
				document.forms["A026Form"].elements["a027vo01.hoKoZgKbnHidden"].value="";
				document.forms["A026Form"].elements["a027vo01.hojin"].value ="";
				document.forms["A026Form"].elements["a027vo01.denwa"].value ="";
				document.forms["A026Form"].elements["a027vo01.hiKoKbn"].value =hiKoKbn;
				document.forms["A026Form"].elements["a027vo01.hiKoKbnHidden"].value ="0";
				document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][0].checked = hoKoZgKbn1;
				document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][1].checked = hoKoZgKbn2;
				document.forms["A026Form"].elements["a027vo01.keiNam_N"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiNam"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiTelNo1"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiTelNo2"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiTelNo3"].value ="";
				document.forms["A026Form"].elements["a027vo01.zipNo1"].value ="";
				document.forms["A026Form"].elements["a027vo01.zipNo2"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiJuSho_N1"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiJuSho_N2"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiJuSho_N3"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiJuSho1"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiJuSho2"].value ="";
				document.forms["A026Form"].elements["a027vo01.keiJuSho3"].value ="";
				document.forms["A026Form"].elements["a027vo01.setSuYmd"].value ="";
				document.forms["A026Form"].elements["a027vo01.setSuYmd_Year"].value ="";
				document.forms["A026Form"].elements["a027vo01.setSuYmd_Month"].value ="";
				document.forms["A026Form"].elements["a027vo01.shiHonKin"].value ="";
				document.forms["A026Form"].elements["a027vo01.nenSho"].value ="";
				document.forms["A026Form"].elements["a027vo01.daiNam_N1"].value ="";
				document.forms["A026Form"].elements["a027vo01.daiNam_N2"].value ="";
				document.forms["A026Form"].elements["a027vo01.daiNam1"].value ="";
				document.forms["A026Form"].elements["a027vo01.daiNam2"].value ="";
				
				//企業コードテキストボックスが入力不可になる。
				document.forms["A026Form"].elements["a027vo01.tdbcd"].disabled = false;
				//「引用」ボタンを表示しない。
				document.getElementById("tdbInYouId").style.display = "";
				//「リセット」ボタンを表示する。
				document.getElementById("tdbResetId").style.display = "none";
				
			}
		}
	}
	return true;
}

/**********************************************************************
 * 関数名	：doKensaku()
 * 引数		：なし
 * 戻り値	：なし
 * 機能説明	： 既契約引用の場合、入力条件より検索する。
 **********************************************************************/
function doKensaku(){
	document.forms["A026Form"].elements["a027vo01.hojinHidden"].value = 
			fnConvertForSearch( document.forms["A026Form"].elements["a027vo01.hojin"].value );
	document.forms["A026Form"].elements["mode"].value = "SEARCH";
	document.forms["A026Form"].submit();
}

/**********************************************************************
 * 関数名	：doKeepPageStatus()
 * 引数		：なし
 * 戻り値	：なし
 * 機能説明	： 既契約引用の場合、入力条件より検索する。
 **********************************************************************/
function doKeepPageStatus(){
	//電話申込の場合、お取引種類は選択できない。
	if(document.forms["A026Form"].elements["a027vo01.typeSelect"].type != "hidden"){
		if(document.forms["A026Form"].elements["a027vo01.typeSelect"][1].checked){
			document.forms["A026Form"].elements["a027vo01.stateSelect"][2].disabled = true;
		}
	}
	checkedMoushiKomi();
	checkedNyuryoku(false);
	document.getElementById("initShow").style.display = "none";
}

/**********************************************************************
 * 関数名	：doTDBSearch()
 * 引数		：なし
 * 戻り値	：なし
 * 機能説明	： 入力条件よりTDB企業を検索する。
 **********************************************************************/
function doTDBSearch(){
	var key = document.forms["A026Form"].elements["a027vo01.hojinName"].value;
	window.open("http://www.tdb.co.jp/service/u/1900.jsp?kw="+key+"");
}

/**********************************************************************
 * 関数名	：doTDBInYou()
 * 引数		：なし
 * 戻り値	：なし
 * 機能説明	： 入力企業コードよりTDB企業を引用する。
 **********************************************************************/
function doTDBInYou(){
	//企業コードの全角スペースと半角スペースを削除する。
	var tdbcd = document.forms["A026Form"].elements["a027vo01.tdbcd"].value;
	if(tdbcd != ""){
		document.forms["A026Form"].elements["a027vo01.tdbcd"].value = tdbcd.replace(/( |[\s　])/g, "");
	}
	document.forms["A026Form"].elements["mode"].value = "TDBINYOU";
	document.forms["A026Form"].submit();
}

/**********************************************************************
 * 関数名	：fnConvertForSearch()
 * 引数		：srcStr
 * 戻り値	：String
 * 機能説明	：清音処理する。
 **********************************************************************/
function  fnConvertForSearch(srcStr){
    var specialWords = ",.･:;";
    var beforeWords = "ｱｲｳｴｵｹﾂﾔﾕﾖｰ";
    var afterWords = "ｱｲｳｴｵｹﾂﾔﾕﾖ-";
    
    /* 企業名(ｶ */
    var beforechg = srcStr
    // DEL BY HUDONG 20110118 START
    // MOD BY HUDONG FOR SBK[0006100057] START
    // 清音処理を行う
    //beforechg = convertSeionICR030(beforechg);
    // MOD BY HUDONG FOR SBK[0006100057] END
    // DEL BY HUDONG 20110118 END
    
   //対象文字列首尾のスペースを取捨てる、全角の英数字を半角の英数字に転換する
    beforechg = changeZenkakuToHankaku(fnTrimSpace(beforechg.toUpperCase()));

    // 特殊文字削除"',.･:;"の削除
    beforechg = delSpecialWords(beforechg, specialWords);

    // 変換しなければならない文字列を指定文字列に変換する
    beforechg = replaceWord(beforechg, beforeWords, afterWords);

    return  beforechg ;
}

/*******************************************************************************
 * 関数名 ：changeZenkakuToHankaku() 
 * 引数 ：word(入力文字列) 
 *      ：specialwords(特殊文字列) 
 * 戻り値 ：ret(特殊文字列を削除した文字列) 
 * 機能説明 ：特殊文字列を削除するファンクション
 ******************************************************************************/
function delSpecialWords(word, specialwords) {
    var ret = word;
    for ( var i = 0; i < word.length; i++) {
        var c = word.charAt(i);
        len1 = specialwords.indexOf(c);
        if (len1 > -1) {
            ret = ret.replace(c, "");
        }
    }
    return ret;
}

/*******************************************************************************
 * 関数名 ：existId(id) 
 * 引数 ：id
 * 戻り値 ：boolean
 * 機能説明 ：画面のＩＤが存在するチェック。
 ******************************************************************************/
function existId(id){
	var s=document.getElementById(id);
	if(s){
		return true;
	}else{
		return false;
	}
}

/*******************************************************************************
 * 関数名 ：doTDBReset() 
 * 引数 ：なし
 * 戻り値 ：なし
 * 機能説明 ：企業コードが入力可になる。
 ******************************************************************************/
function doTDBReset(){
	//企業コードテキストボックスが入力可になる。
	document.forms["A026Form"].elements["a027vo01.tdbcd"].disabled = false;
	//「引用」ボタンを表示しない。
	document.getElementById("tdbInYouId").style.display = "";
	//「リセット」ボタンを表示する。
	document.getElementById("tdbResetId").style.display = "none";
	
	document.forms["A026Form"].elements["a027vo01.tdbcd"].value ="";
	document.forms["A026Form"].elements["a027vo01.tdbcdHidden"].value ="";
	document.forms["A026Form"].elements["a027vo01.hojin"].value ="";
	document.forms["A026Form"].elements["a027vo01.denwa"].value ="";
	document.forms["A026Form"].elements["a027vo01.hiKoKbn"].value ="0";
	document.forms["A026Form"].elements["a027vo01.hiKoKbnHidden"].value ="0";
	document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][0].checked = false;
	document.forms["A026Form"].elements["a027vo01.hoKoZgKbn"][1].checked = false;
	document.forms["A026Form"].elements["a027vo01.hoKoZgKbnHidden"].value="";
	document.forms["A026Form"].elements["a027vo01.keiNam_N"].value ="";
	document.forms["A026Form"].elements["a027vo01.keiNam"].value ="";
	document.forms["A026Form"].elements["a027vo01.keiTelNo1"].value ="";
	document.forms["A026Form"].elements["a027vo01.keiTelNo2"].value ="";
	document.forms["A026Form"].elements["a027vo01.keiTelNo3"].value ="";
	document.forms["A026Form"].elements["a027vo01.zipNo1"].value ="";
	document.forms["A026Form"].elements["a027vo01.zipNo2"].value ="";
	document.forms["A026Form"].elements["a027vo01.keiJuSho_N1"].value ="";
	document.forms["A026Form"].elements["a027vo01.keiJuSho_N2"].value ="";
	document.forms["A026Form"].elements["a027vo01.keiJuSho_N3"].value ="";
	document.forms["A026Form"].elements["a027vo01.keiJuSho1"].value ="";
	document.forms["A026Form"].elements["a027vo01.keiJuSho2"].value ="";
	document.forms["A026Form"].elements["a027vo01.keiJuSho3"].value ="";
	document.forms["A026Form"].elements["a027vo01.setSuYmd"].value ="";
	document.forms["A026Form"].elements["a027vo01.setSuYmd_Year"].value ="";
	document.forms["A026Form"].elements["a027vo01.setSuYmd_Month"].value ="";
	document.forms["A026Form"].elements["a027vo01.shiHonKin"].value ="";
	document.forms["A026Form"].elements["a027vo01.nenSho"].value ="";
	document.forms["A026Form"].elements["a027vo01.daiNam_N1"].value ="";
	document.forms["A026Form"].elements["a027vo01.daiNam_N2"].value ="";
	document.forms["A026Form"].elements["a027vo01.daiNam1"].value ="";
	document.forms["A026Form"].elements["a027vo01.daiNam2"].value ="";
}