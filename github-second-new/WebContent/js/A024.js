/**
*
* File Name: A024.js (メールアドレス変更js)
*　　　　 
* Created: 2008/7/18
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
*	1.0		2008/7/18		Sun Yao		新規作成
**/

/**********************************************************************
 * 関数名	：doSubmit()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： A024Actionを呼び出す。
 **********************************************************************/
function doSubmit(flg) {
	if(checkProperty()){
		if (flg == 'UPD') {
			document.A024Form.mode.value = flg;			
			document.forms["A024Form"].submit();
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
		var ankEmail = document.forms["A024Form"].elements["a024vo.mailAdd"].value;
		var ankEmail2 = document.forms["A024Form"].elements["a024vo.mailAddR"].value;
	
		if (ankEmail != ankEmail2){
		
			document.getElementById("V_Errorinfo").innerHTML = getMessageByID("MSG019");
			
			return false;
		} else if (ankEmail != "" && ankEmail == ankEmail2){
			if (!checkMail(ankEmail)){

				document.getElementById("V_Errorinfo").innerHTML = getMessageByID("MSG003");
				
				return false;
			}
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