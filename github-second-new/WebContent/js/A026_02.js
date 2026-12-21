//Classification: GE Confidential
/**
*
* File Name: A026.js (ＷＥＢ申込(登録済担当者検索)js)
*　　　　 
* Created: 2012/9/8
* Original Author: CuiShunlin(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:58:52 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.3 $
* $Author: CuiShunlin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/9/8		CuiShunlin		新規作成
**/
$(function(){
	$('#kensaku').click(function(){
		$("p.gesecond-error").remove();
		$('input[name="storeUserName"]').removeClass('gesecond-error');
		if (checkZenkaku($('input[name="storeUserName"]'))) {
			$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
			$("#loading-wrapper").height($("body").height());
			setTimeout(function(){
				document.forms["A026_02Form"].elements["mode"].value = "SEL";
				document.forms["A026_02Form"].submit();
			}, 1000);
	
			$(window).unload(function(){
				$("#loading-wrapper").remove();
			});
		}
	});
	$('#show').change(function(){
		$("p.gesecond-error").remove();
		$('input[name="storeUserName"]').removeClass('gesecond-error');
		if (checkZenkaku($('input[name="storeUserName"]'))) {
			$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
			$("#loading-wrapper").height($("body").height());
			setTimeout(function(){
				document.forms["A026_02Form"].elements["mode"].value = "SEL";
				document.forms["A026_02Form"].submit();
			}, 1000);
	
			$(window).unload(function(){
				$("#loading-wrapper").remove();
			});
		}
	});
	$('#selectAndClose').click(function(){
		var selectId = $(":radio:checked").val();
		if(!selectId){
			alert("検索した担当者情報を選択してください。");
		} else {
			var selectedTr = $('#data' + selectId);
			var userId = $('#data' + selectId + ' input[name="userId"]').val();
			var userName = $('#data' + selectId + ' input[name="userName"]').val();
			var userMail = $('#data' + selectId + ' input[name="userMail"]').val();
			var userMail2 = $('#data' + selectId + ' input[name="userMail2"]').val();
			var ankJudgeResultNotice = $('#data' + selectId + ' input[name="ankJudgeResultNotice"]').val();
		    window.opener.setMailAdress(userId, userName, userMail, userMail2, ankJudgeResultNotice);
			window.close();
		}
		
	});
	//入力し直す際エラー表示をリセット
	$("input[name='storeUserName']").focus(function () {
		$(this).removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
	
	});
	if ($('div.gesecond-search-result-nav-area-A01').length == 0) {
		$('div.gesecond-basic-panel-A02').attr('class', 'gesecond-basic-panel-A01');
	}
});
function checkZenkaku(oneElement){
	var elementValue = oneElement.val();
	if(elementValue != "" && !ChkZenkakuAll(elementValue)) {
		oneElement.addClass("gesecond-error").after('<p class="gesecond-error">全角で入力してください。</p>');
		return false;
	} else if(elementValue.length > 12) {
		oneElement.addClass("gesecond-error").after('<p class="gesecond-error">全角12文字以内で入力してください。</p>');
		return false;
	} else {
		return true;
	}
}