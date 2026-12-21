//Classification: GE Confidential
/**
*
* File Name: A030.js (ＷＥＢ申込の完了js)
*　　　　 
* Created: 2008/7/28
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:59:24 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.3 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/28		TengXiaoJun		新規作成
*	2.0		2009/9/16		HuDong			電話申込（共通改修）
**/

/**********************************************************************
 * 関数名	：btnAlertSubmit()
 * 引数		：flag
 * 戻り値	：なし 
 * 機能説明	： submit処理function. 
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

function warningToBack() {

	if (event.keyCode == 8)
	{
		event.returnValue=false;
		
	}
}

function document.onkeydown() 
{  
 if (event.keyCode!=9 && event.keyCode!=13)
 { 
   event.keyCode=0; 
   event.returnValue=false; 
 } 
} 