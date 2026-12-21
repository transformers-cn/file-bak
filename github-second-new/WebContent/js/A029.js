//Classification: GE Confidential
/**
*
* File Name: A029.js (ＷＥＢ申込(申込内容確認) js)
*　　　　 
* Created: 2008/7/18
* Original Author: TengXiaoJun(DHC)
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
*	1.0		2008/7/18		TengXiaoJun		新規作成
*	2.0		2012/09/24		LIYUN			GEA_SECOND改善
**/
jQuery(function($) {

	$("#loading").remove();
	
	//入力し直す際エラー表示をリセット
	$(".validate").focus(function () {
		$(this).removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
	
	});
	
	//入力し直す際エラー表示をリセット
	$(".validate").focus(function () {
		$(this).removeClass("gesecond-error").parent().parent().find("p.gesecond-error").remove();
	
	});

});

/**********************************************************************
 * 関数名	：btnSubmit()
 * 引数		：flag
 * 戻り値	：なし 
 * 機能説明	： submit処理function. 
 **********************************************************************/
function btnSubmit(flag) {

	//エラー表示を削除
	$("p.gesecond-error").remove();
	$("body *").removeClass("gesecond-error");

	//次へボタンを押す
	if (flag == 'UPD') {
		if (document.forms["A026Form"].elements["a026vo01.ankUkehou"].value != ankUkehou) {
			if ($("#knjMouCmt").val() !== "" && !ChkZenkakuAll($("#knjMouCmt").val())) {
				$("#knjMouCmt").addClass("gesecond-error").parent().append('<p class="gesecond-error">全角で入力してください。</p>');
			} else if ($("#knjMouCmt").val().length > 20) {
				$("#knjMouCmt").addClass("gesecond-error").parent().append('<p class="gesecond-error">全角20文字以内で入力ください。</p>');
			}
		}
		
		//エラーの際の処理
		if($("p.gesecond-error").size() > 0){
			$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
			return false;
		}
		if (document.forms["A026Form"].elements["a026vo01.ankUkehou"].value != '6') {
			if (document.A026Form.ankFaxRenkbnFlg != null 
				&& document.A026Form.ankFaxRenkbnFlg.checked){
				document.A026Form.ankFaxRenkbnflgHidden.value = '0';
			}
		}
		
		//google analytics トラッキング 20140424
		sendEvents( "geEventNewMo" ,"「申込完了」ボタンを押下");
		//google analytics トラッキング 20140424
		
		document.forms["A026Form"].elements["mode"].value = flag;
		loadingWrapper();
		document.forms["A026Form"].submit();
	}
	//戻るボタンを押す
	if (flag == 'BAK') {
	
		//google analytics トラッキング 20140424
		sendEvents( "geEventCommon" ,"「物件情報入力へ」ボタンを押下");
		//google analytics トラッキング 20140424
	
		document.forms["A026Form"].elements["mode"].value = flag;
		loadingWrapper();
		document.forms["A026Form"].submit();
	}
}