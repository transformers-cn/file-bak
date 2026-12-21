/**
*
* File Name: GlobalError.js (担当者変更詳細js)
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
function showDetails() {
		document.getElementById("showDetailsLinkDiv").style.display = 'none';
		document.getElementById("hideDetailsLinkDiv").style.display = 'inline';
		document.getElementById("stackTraceDiv").style.display = 'inline';
}

function hideDetails() {
	document.getElementById("showDetailsLinkDiv").style.display = 'inline';
	document.getElementById("hideDetailsLinkDiv").style.display = 'none';
	document.getElementById("stackTraceDiv").style.display = 'none';
}
	
function loadInitForm(path) {
	form.action = path;
	form.submit();
}