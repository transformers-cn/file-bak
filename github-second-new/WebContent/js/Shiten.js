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

//住所検索
$("#shitensearch").click(function () {
	//エラー表示を削除
	$("p.gesecond-error").remove();
	$("body *").removeClass("gesecond-error");
	
		//支店/営業所名
		var searchShiten = document.forms["ShitenForm"].elements["a006VO.searchShiten"].value;
		var flag = "0";

		//エラーの際の処理
		if($("p.gesecond-error").size() > 0){
			$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
			return false;
			
		} else {
			$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
			$('#loading-wrapper').height($("body").height());
			$('#loading-wrapper').width($("body").width());
			document.forms["ShitenForm"].elements["mode"].value = "SEL";
			document.forms["ShitenForm"].submit();
		}
});

//自動住所検索
$(".searchShitenChange").change(function () {
	//エラー表示を削除
	$("p.gesecond-error").remove();
	$("body *").removeClass("gesecond-error");
	
		//支店/営業所名
		var searchShiten = document.forms["ShitenForm"].elements["a006VO.searchShiten"].value;
		var flag = "0";

		//エラーの際の処理
		if($("p.gesecond-error").size() > 0){
			$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
			return false;
			
		} else {
			$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
			$('#loading-wrapper').height($("body").height());
			$('#loading-wrapper').width($("body").width());
			document.forms["ShitenForm"].elements["mode"].value = "SEL";
			document.forms["ShitenForm"].submit();
		
		}
});
 	
$('#checkRadio').click(function(){
		var selectId = $(":radio:checked").val();
		if(!selectId){
			alert("検索した支店/営業所情報を選択してください。");
		} else {
			var selectedTr = $('#data' + selectId);
			var searchShiten = $('#data' + selectId + ' input[name="knjjiGyosyonamn"]').val();
			var ankStrcd = $('#data' + selectId + ' input[name="ankStrcd"]').val();
		    window.opener.setSearchShitenAddr(searchShiten,ankStrcd);
			window.close();
		}
		
});

$(".historyclose").click(function () {
	var ua = navigator.userAgent.toLowerCase();
	if (ua.match(/ipad/i) == "ipad") {
		window.parent.resetJushoArea();
	} else {
		window.close();
	}
	return true;
});

});/*end script*/
