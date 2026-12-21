/**
*
* File Name: A014.js (担当者照会js)
*　　　　 
* Created: 2008/7/8
* Original Author: Sun Yao(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/06/05 07:29:49 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/8		Sun Yao		新規作成
**/

/**********************************************************************
 * 関数名	：doSubmit()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： A014Actionを呼び出す。
 **********************************************************************/
function doSubmit(flg) {
	if (checkSubmit()) {
		if (flg == 'SEL' && checkAllValidation()) {
			document.forms["A014Form"].elements["mode"].value = flg;
			document.forms["A014"].submit();
		} else {
			checkSubmitFlg = false;
		}
	}
}

/**********************************************************************
 * 関数名	：checkAllValidation()
 * 引数		：なし
 * 戻り値	：true チェックOK  false チェックNG
 * 機能説明	：画面項目をバリデーションチェックする。
 **********************************************************************/
function checkAllValidation() {
	//エラー
	var firstErrPosition;
	
	//TODO チェックの処理を行います。
	
	
	return true;
}