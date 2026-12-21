/**
*
* File Name: Campaign009.js
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/01/18		shanyi		新規作成
**/


$(function(){
	if(null != $('#flag').val() && "1"==$('#flag').val()){
		alert('本サービスのご利用期間は終了しました');
	}
	
	$('#id_AplNo').focus(function(){
		$('#id_AplNo').removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
	})
	$('#id_storeContactNm').focus(function(){
		$('#id_storeContactNm').removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
	})
	$('#id_talkDetail').focus(function(){
		$('#id_talkDetail').removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
	})
	
	//送信btn onclick
	$('#commitUN1M053Form_012').click(function(){
		//エラー表示を削除
		$("p.gesecond-error").remove();
		$(".gesecond-error").removeClass("gesecond-error");

		var submitFlg = true;
		
		//check 承認番号 and  ご担当者様お名前
		var aplNoVal = $('#id_AplNo').val();
		var storeContactNmVal = $('#id_storeContactNm').val();
		
		if(aplNoVal=="" && storeContactNmVal==""){
			$('#id_AplNo').addClass("gesecond-error").parent().append('<p class="gesecond-error" style="font-size:12px;">承認番号/仮承認番号とご担当者様お名前のいずれかを入力してください。</p>');
			$('#id_storeContactNm').addClass("gesecond-error").parent().append('<p class="gesecond-error" style="font-size:12px;">承認番号/仮承認番号とご担当者様お名前のいずれかを入力してください。</p>');
			submitFlg = false;
		} 
		
		if(aplNoVal != "" && (aplNoVal.length != 10 || !aplNoVal.match(/^[0-9]+$/))){
			$('#id_AplNo').addClass("gesecond-error").parent().append('<p class="gesecond-error" style="font-size:12px;">承認番号/仮承認番号は10桁半角数字で入力してください。</p>');
			submitFlg = false;
		}
		if(storeContactNmVal != "" && (storeContactNmVal.length > 15 || !ChkZenkakuAll(storeContactNmVal))){
			$('#id_storeContactNm').addClass("gesecond-error").parent().append('<p class="gesecond-error" style="font-size:12px;">ご担当者様お名前は全角15文字以内で入力ください。</p>');
			submitFlg = false;
		}
		
		//check お問合せ内容
		var detailVal = $('#id_talkDetail').val();
		if(detailVal.length>1000){
			$('#id_talkDetail').addClass("gesecond-error").parent().append('<p class="gesecond-error" style="font-size:12px;">お問合せ内容は1000文字以内で入力してください。</p>');
			submitFlg = false;
		}
		
		if(submitFlg){
			if (confirm("送信します、よろしいですか？")) {
				$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
				$('#loading-wrapper').height(document.body.scrollHeight);
				$('#loading-wrapper').width(document.body.scrollWidth);
				document.forms["UN1M053Form"].submit();
			}
		}
	});
});

