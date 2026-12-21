/**
*
* File Name: A017.js (担当者追加js)
*　　 
* Created: 2008/7/16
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
*	1.0		2008/7/16		Sun Yao		新規作成
**/

/**********************************************************************
 * 関数名	：doSubmit()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： A017Actionを呼び出す。
 **********************************************************************/
function doSubmit(flg) {
	if(checkProperty()){
		if (flg == 'SEL') {
			document.A017Form.mode.value = flg;
			document.forms["A017Form"].submit();
		} else {
			checkSubmitFlg = false;
		}
	}	
}

/**********************************************************************
 * 関数名	：checkProperty()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： メールアドレス。
 **********************************************************************/

function checkProperty() {		
		var userIDText = document.forms["A017Form"].elements["a017vo.userIdText"].value;
	
		if (userIDText.length != 3){
		
			document.getElementById("V_Errorinfo").innerHTML = getMessageByID("MSG022");
			
			return false;
		}
		if (!checkCharNumerical(userIDText)){
		
			document.getElementById("V_Errorinfo").innerHTML = getMessageByID("MSG034");
			
			return false;
		}
		
				
		return true;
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