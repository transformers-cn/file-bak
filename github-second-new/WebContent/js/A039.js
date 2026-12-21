/**
* File Name: A039.js (セコム注文書承認・ダウンロード)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2018/07/06		  ShanYi		新規作成
**/

$(function() {
	$("#loading-wrapper").remove();
	$("#passCode").val("");

	$(window).unload(function(){
		$("#loading").remove();
	});
	
	
	$("#loginBtn").click(function () {
		//エラー表示を削除
		$("p.gesecond-error").remove();
		$("body *").removeClass("gesecond-error");
		
		// パスコード
		var passCode = $("#passCode").val();
		if("" == passCode){
			$("#passCode").addClass("gesecond-error").parent().append('<p class="gesecond-error">パスワードを入力してください。</p>');
			return;
		}
		loadingWrapper();
		
		document.forms["A039Form"].submit();
		
	});
	
	//承認ボタンをクリック
	$("#SYN_btn").click(function () {
		loadingWrapper();
		document.forms["A039Form"].action = "ChumonSyoDownload.do?mode=SYN";
		document.forms["A039Form"].submit();
	});
	
	//承認取消しボタンをクリック
	$("#SYNCAL_btn").click(function () {
		loadingWrapper();
		document.forms["A039Form"].action = "ChumonSyoDownload.do?mode=SYNCAL";
		document.forms["A039Form"].submit();
	});
	//PDFダウンロードボタンをクリック
	$("#PDF_btn").click(function () {
		document.forms["A039Form"].action = "ChumonSyoDownload.do?mode=PDF";
		document.forms["A039Form"].submit();
	});
	
});

/**************************************************************/
/*メソッド      ：loadingWrapper(strValue)
/*用途  ：データ送信中画面ロック
/*
/*引数  ：
/*戻値  ：
/***************************************************************/
function loadingWrapper(){
    $("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
	$('#loading-wrapper').height($("body").height());
		setTimeout(function(){
	}, 1000);
}