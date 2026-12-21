/**
*
* File Name: Campaign005.js (料率特別対応申込履歴)
*　　　　 
* Created: 2015/11/17
* Original Author: shanyi
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2015/11/17		shanyi		新規作成
**/


$(function(){
	//サービスのご利用期間チェック削除 start
//	if(null != $('#flag').val() && "1"==$('#flag').val()){
//		alert('本サービスのご利用期間は終了しました');
//	}
	//サービスのご利用期間チェック削除 end
	$("#id_AplNo").val("");
	$('#id_talkState').val("");
	
	//エラーメッセージを削除する。
	$('#id_AplNo').focus(function(){
		$('#id_AplNo').removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
	})

	//送信btn onclick
	$('#commitUN1M053Form').click(function(){
		//エラー表示を削除
		$("p.gesecond-error").remove();
		$(".gesecond-error").removeClass("gesecond-error");

		var submitFlg = true;
		//check 承認番号
		var aplNoVal = $('#id_AplNo').val();
		if(aplNoVal==""){
			$('#id_AplNo').addClass("gesecond-error").parent().append('<p class="gesecond-error" style="font-size:12px;">承認番号を入力してください。</p>');
			submitFlg = false;
		} else if(aplNoVal.length != 10 || !aplNoVal.match(/^[0-9]+$/)){
			$('#id_AplNo').addClass("gesecond-error").parent().append('<p class="gesecond-error" style="font-size:12px;">承認番号は10桁半角数字で入力してください。</p>');
			submitFlg = false;
		}
			
		if(submitFlg){
			if (confirm("送信します、よろしいですか？")) {
				$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
				document.forms["UN1M053Form"].submit();
			}
		}
	});
});
