/**
*
* File Name: A016.js (担当者変更詳細js)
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
 * 機能説明	： A016Actionを呼び出す。
 **********************************************************************/
function doSubmit(flg) {
		if (flg == 'UPD' || flg == 'INS') {
			if (document.A016Form.kiyaku.checked){
				document.A016Form.kiyakuHidden.value = '1';
			}else {
				document.A016Form.kiyakuHidden.value = '0';
			}
			if (document.A016Form.mosikomi.checked){
				document.A016Form.mosikomiHidden.value = '1';
			}else {
				document.A016Form.mosikomiHidden.value = '0';
			}
			if (document.A016Form.siharai.checked){
				document.A016Form.siharaiHidden.value = '1';
			}else {
				document.A016Form.siharaiHidden.value = '0';
			}
			if(document.A016Form.webMosi != null){
				if (document.A016Form.webMosi.checked){
					document.A016Form.webMosiHidden.value = '1';
				}else {
					document.A016Form.webMosiHidden.value = '0';
				}
			}
			if(document.A016Form.toriadukai != null){
				if (document.A016Form.toriadukai.checked){
					document.A016Form.toriadukaiHidden.value = '1';
				}else {
					document.A016Form.toriadukaiHidden.value = '0';
				}
			}
			document.A016Form.mode.value = flg;
			
			document.forms["A016Form"].submit();
		}
		if (flg == 'UPDINI'){
			document.A016Form.mode.value = flg;
			document.forms["A016Form"].submit();
		} 
		if (flg == 'DEL') {
			if (!confirm(displayErrMsg("MSG032"))){
				return;
			}else {
				document.A016Form.mode.value = flg;
				document.forms["A016Form"].submit();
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