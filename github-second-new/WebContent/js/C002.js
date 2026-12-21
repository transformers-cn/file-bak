/**
*
* File Name: C002.js (ストアコード入力)
*　　　　 
* Created: 2009/9/17
* Original Author: WANGZHEN(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:59:55 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2009/9/17		WANGZHEN(DHC)		新規作成
*	2.0		2012/04/10		HUDONG(DHC)			IME全角・半角対応
*	3.0		2012/9/06		WangGuangHui	    GEA_SECOND改善
**/

/**********************************************************************
 * 関数名	：doSubmit()
 * 引数		：アクションID
 * 戻り値	：なし 
 * 機能説明	： C002Actionを呼び出す。
 **********************************************************************/
function doSubmit(flg) {
	$("#userid").removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
	if (checkSubmit()) {
		//入力し直す際エラー表示をリセット
		$("#userid").focus(function () {
			$("#userid").removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
		});	
		//　「サービス開始」イベントのクライアント側チェック
		if (flg == 'BEGIN') {
			var ankStrcd = document.forms[0].elements["c002vo.ankStrcd"].value;
				if (ankStrcd.length != 6) {
				//document.getElementById("errorinfo").innerHTML = getMessageByID("MSG020");
				$("#userid").addClass("gesecond-error").parent().append('<p class="gesecond-error">6桁で入力してください。</p>');
				checkSubmitFlg = false;
				return;
			}
		}
	
		
		//　サービス開始、初期画面に戻る、ｽﾄｱ検索画面に遷移
		if (flg == 'BEGIN' || flg == 'BACK' || flg == 'SEL') {
			document.forms[0].elements["mode"].value = flg;
			loadingWrapper();
			document.forms[0].submit();
		} else {
			checkSubmitFlg = false;
		}
	}
}

/**********************************************************************
 * 関数名	：lowContent()
 * 引数		：項目名称
 * 戻り値	：なし 
 * 機能説明	： 英語半角小文字が大文字に切り替え
 **********************************************************************/
function lowContent(obj) {
	obj.value = convertToCapitalLetter(obj.value);
}