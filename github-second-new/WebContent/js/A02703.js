jQuery(function($) {

$("#loading").remove();

//検索
$("#A02703kensaku").click(function () {
	submitBefore();
});

//表示
$("#selectSearchResults").change(function () {	
	submitBefore();
});


function searchCheck () {
	$("p.gesecond-error").remove();
	$("body *").removeClass("gesecond-error");

	//「申込者名カナ」・「電話番号」の検索条件は未指定
	if ($("#id_search_hojin").val() == "" && $("#id_search_denwa1").val() == "" && $("#id_search_denwa2").val() == "" && $("#id_search_denwa3").val() == "") {
		$("#id_search_denwa1").addClass("gesecond-error").parent().append('<p class="gesecond-error">「申込者名カナ」・「電話番号」の検索条件を一つ以上指定してください。</p>');
		$("#id_search_hojin,#id_search_denwa2,#id_search_denwa3").addClass("gesecond-error");
	} else {
		//申込者名カナが半角カナで入力しないの場合
		if (!$("#id_search_hojin").val().match(/^[ !#$&()*+,-./0123456789:;=?@ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz|｡｢｣､･ｦｧｨｩｪｫｬｭｮｯｰｱｲｳｴｵｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾅﾆﾇﾈﾉﾊﾋﾌﾍﾎﾏﾐﾑﾒﾓﾔﾕﾖﾗﾘﾙﾚﾛﾜﾝﾞﾟ]*$/)) {
			$("#id_search_hojin").addClass("gesecond-error").parent().append('<p class="gesecond-error">申込者名カナは半角カナで入力してください。</p>');
		}
		
		//電話番号(市外局番)は数字以外の場合
		if (!$("#id_search_denwa1").val().match(/^[0-9]*$/)) {
			$("#id_search_denwa1").addClass("gesecond-error").parent().append('<p class="gesecond-error">電話番号(市外局番)は半角数字で入力ください。</p>');
		}
		
		//電話番号(市内局番)は数字以外の場合
		if (!$("#id_search_denwa2").val().match(/^[0-9]*$/)) {
			$("#id_search_denwa2").addClass("gesecond-error").parent().append('<p class="gesecond-error">電話番号(市内局番)は半角数字で入力ください。</p>');
		}
		
		//電話番号(加入者番号)は数字以外の場合
		if (!$("#id_search_denwa3").val().match(/^[0-9]*$/)) {
			$("#id_search_denwa3").addClass("gesecond-error").parent().append('<p class="gesecond-error">電話番号(加入者番号)は半角数字で入力ください。</p>');
		}
		
		//電話番号の桁数＞14
		if (($("#id_search_denwa1").val() + $("#id_search_denwa2").val() + $("#id_search_denwa3").val()).length > 14) {
			$("#id_search_denwa1,#id_search_denwa2,#id_search_denwa3").addClass("gesecond-error").parent().append('<p class="gesecond-error">電話番号は14桁以内で入力ください。</p>');
		}
	}
}
function submitBefore() {
	searchCheck();

	//エラーの際の処理
	if($("p.gesecond-error").size() > 0){
		return false;
		
	} else {
		$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
		$('#loading-wrapper').height($("body").height());
		$('#loading-wrapper').width($("body").width());
		$("#searchmode").val("SEL");
		$("#A02703Form").submit();
	}
}

$(".historyclose").click(function () {
	var ua = navigator.userAgent.toLowerCase();
	if (ua.match(/ipad/i) == "ipad") {
		window.parent.resetMouxikomiArea();
	} else {
		window.close();
	}
	return true;
});

});