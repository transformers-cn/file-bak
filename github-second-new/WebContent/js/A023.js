/**
*
* File Name: A023.js (パスワード変更js)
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
 * 機能説明	： A023Actionを呼び出す。
 **********************************************************************/
function doSubmit(flg) {
	if(checkProperty()){
		if (flg == 'UPD') {
			document.A023Form.mode.value = flg;
			document.forms["A023Form"].submit();
		} else {
			checkSubmitFlg = false;
		}
	}else{
			document.forms["A023Form"].reset();
	}
}

/**********************************************************************
 * 関数名	：checkProperty()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： パスワードチェック。
 **********************************************************************/

function checkProperty() {
		// 前回のエラーメッセージをクリアする。
		delErrMsgUpRows();
		var ankUserPwd = document.forms["A023Form"].elements["a023vo.oldPwd"].value;
		if (!checkCharAlphabetAndNumerical(ankUserPwd)) {
			document.getElementById("V_Errorinfo").innerHTML = getMessageByID("MSG006");
			return false;
		
		}
		
		if (ankUserPwd == null || ankUserPwd == "") {
		
			document.getElementById("V_Errorinfo").innerHTML = getMessageByID("MSG007");
			
			return false;
		
		}
		
		var ankUserPwd2 = document.forms["A023Form"].elements["a023vo.newPwd"].value;
		
		if (!checkCharAlphabetAndNumerical(ankUserPwd2)) {
		
			document.getElementById("V_Errorinfo").innerHTML = getMessageByID("MSG009");
			
			return false;
		
		}
		
		if (ankUserPwd2 == null || ankUserPwd2 == "") {
		
			document.getElementById("V_Errorinfo").innerHTML = getMessageByID("MSG010");
			
			return false;
		
		}
		
		if (!isEnglishNumber(ankUserPwd2)) {
		
			document.getElementById("V_Errorinfo").innerHTML = getMessageByID("MSG012");
			
			
			return false;
			
		}
		
		if (ankUserPwd2.length < 8 || ankUserPwd2.length > 12) {
			
			document.getElementById("V_Errorinfo").innerHTML = getMessageByID("MSG013");
			
			return false;
			
		}
		
		var ankUserPwd3 = document.forms["A023Form"].elements["a023vo.newPwdR"].value;
		
		if (ankUserPwd3 == null || ankUserPwd3 == "") {
			document.getElementById("V_Errorinfo").innerHTML = getMessageByID("MSG021");
			
			return false;
		
		}
		if (!checkCharAlphabetAndNumerical(ankUserPwd3)) {
		
			document.getElementById("V_Errorinfo").innerHTML = getMessageByID("MSG015");
			
			return false;
		
		}
		
		if (ankUserPwd2 != ankUserPwd3) {
		
			document.getElementById("V_Errorinfo").innerHTML = getMessageByID("MSG016");
			
			return false;
		
		}
		return true;	
	}
/**********************************************************************
 * 関数名	：isEnglishNumber()
 * 引数		：なし
 * 戻り値	：true チェックOK  false チェックNG
 * 機能説明	：画面項目をバリデーションチェックする。
 **********************************************************************/	
	
	function isEnglishNumber(name) {
	
		var flgNumber = false;
		var flgEnglish = false;	
		for(i = 0; i < name.length; i++) {  
		
			if(name.charAt(i) >= "0" && name.charAt(i) <= "9") {
			
				flgNumber = true;
				
			}
			
			if((name.charCodeAt(i) >= 65 && name.charCodeAt(i) <= 90) || (name.charCodeAt(i) >= 97 && name.charCodeAt(i) <= 122)) {
			
				flgEnglish = true;
				
			}
			
				
		}
			
		if (flgNumber == true && flgEnglish == true) {
			
			return true;
			
		} else {
		
			return false;
			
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