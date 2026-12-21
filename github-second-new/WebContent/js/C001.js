/**
*
* File Name: C001.js  (社員ログイン)
*　　　　 
* Created: 2008/7/21
* Original Author: Will(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/10/09 04:20:20 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.3 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/21		Will		新規作成
*	2.0		2009/10/09		HUDONG		SBK:0006100054対応
*  	3.0		2010/06/02		JIANGYUN	SSOID対応(ITO)
**/

/**********************************************************************
 * 関数名	：validCheck()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： C001Actionを呼び出す。
 **********************************************************************/
function validCheck(){
//	if(document.C001Form.elements["userId"].value == "" || document.C001Form.elements["userPwd"].value == "") {
//		document.getElementById("errorinfo").innerHTML = getMessageByID("MSG018");
		
//	} else {

		document.C001Form.submit();
//	}
}

/**************************************************************
 * 関数名		：pressKeyboard()
 * 引数			：無し
 * 戻り値		：無し
 * 機能説明		：[ENTER]を押下した後、自動Submitを行う。
 **************************************************************/
document.onkeypress=function pressKeyboard() { 
	if(event.keyCode==13){
		validCheck();
	}
}