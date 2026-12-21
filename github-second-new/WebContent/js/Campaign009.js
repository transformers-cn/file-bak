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
	//サービスのご利用期間チェック削除 start
//	if(null != $('#flag').val() && "1"==$('#flag').val()){
//		alert('本サービスのご利用期間は終了しました');
//	}
	//サービスのご利用期間チェック削除 end
	
	$('#id_AplNo').focus(function(){
		$('#id_AplNo').removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
	})
	$('#id_storeContactNm').focus(function(){
		$('#id_storeContactNm').removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
	})
	$('#id_talkContent').focus(function(){
		$('#id_talkContent').removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
	})
	$('#id_talkDetail').focus(function(){
		$('#id_talkDetail').removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
	})
	$('#id_talkState').focus(function(){
		$('#id_talkState').removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
	})
	
	//送信btn onclick
	$('#commitUN1M053Form_009').click(function(){
		//エラー表示を削除
		$("p.gesecond-error").remove();
		$(".gesecond-error").removeClass("gesecond-error");

		var submitFlg = true;
		
		//check 受付no and  担当者名
		var aplNoVal = $('#id_AplNo').val();
		var storeContactNmVal = $('#id_storeContactNm').val();
		
		if(aplNoVal=="" && storeContactNmVal==""){
			$('#id_AplNo').addClass("gesecond-error").parent().append('<p class="gesecond-error" style="font-size:12px;">受付noとご担当者様お名前のいずれかを入力してください。</p>');
			$('#id_storeContactNm').addClass("gesecond-error").parent().append('<p class="gesecond-error" style="font-size:12px;">受付noとご担当者様お名前のいずれかを入力してください。</p>');
			submitFlg = false;
		} 
		
		if(aplNoVal != "" && (aplNoVal.length != 10 || !aplNoVal.match(/^[0-9]+$/))){
			$('#id_AplNo').addClass("gesecond-error").parent().append('<p class="gesecond-error" style="font-size:12px;">受付noは10桁半角数字で入力してください。</p>');
			submitFlg = false;
		}
		if(storeContactNmVal != "" && (storeContactNmVal.length > 15 || !ChkZenkakuAll(storeContactNmVal))){
			$('#id_storeContactNm').addClass("gesecond-error").parent().append('<p class="gesecond-error" style="font-size:12px;">ご担当者様お名前は全角15文字以内で入力ください。</p>');
			submitFlg = false;
		}
		
		//check  ご相談内容
		var contentVal = $('#id_talkContent').val();
		if(contentVal == ""){
			$('#id_talkContent').addClass("gesecond-error").parent().append('<p class="gesecond-error" style="font-size:12px;">ご相談内容を入力してください。</p>');
			submitFlg = false;
		} else if(contentVal.length>50){
			$('#id_talkContent').addClass("gesecond-error").parent().append('<p class="gesecond-error" style="font-size:12px;">ご相談内容は50文字以内で入力してください。</p>');
			submitFlg = false;
		}
		
		//check ご相談内容詳細
		var detailVal = $('#id_talkDetail').val();
		/*if("" == detailVal){
			$('#id_talkDetail').addClass("gesecond-error").parent().append('<p class="gesecond-error" style="font-size:12px;">ご相談内容詳細を入力してください。</p>');
			submitFlg = false;
		} else */if(detailVal.length>1000){
			$('#id_talkDetail').addClass("gesecond-error").parent().append('<p class="gesecond-error" style="font-size:12px;">ご相談内容詳細は1000文字以内で入力してください。</p>');
			submitFlg = false;
		}
		
		//check ご相談案件の商談状況
		/*var stateVal = $('#id_talkState').val();
		if("" == stateVal){
			$('#id_talkState').addClass("gesecond-error").parent().append('<p class="gesecond-error" style="font-size:12px;">ご相談案件の商談状況を選択してください。</p>');
			submitFlg = false;
		}*/
	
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


/*//エラーメッセージを削除する。
function removeErrorMsg(obj){
	$(".validate").focus(function () {
		$(this).removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
	});
}*/
