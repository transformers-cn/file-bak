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
$(".searchAddress02").click(function () {
	//エラー表示を削除
	$("p.gesecond-error").remove();
	$("body *").removeClass("gesecond-error");
	
		var zipNumVal01 = document.getElementById("zipNumVal01").value;
		var zipNumVal02 = document.getElementById("zipNumVal02").value;
		//都道府県
		var stateObj = document.forms["A027_02Form"].elements["a027vo01.knjtkk1"].value;
		//市区町村
		var cityObj = document.forms["A027_02Form"].elements["a027vo01.knjskk1"].value;
		//番地、マンション・ビル名
		var addr3 = document.forms["A027_02Form"].elements["a027vo01.keiJuSho_N3"].value;
		var flag = "0";

		// 郵便番号の前３桁が【数字】以外 又は 入力した内容は3桁不足の場合
		if(zipNumVal01 !== "" && (!zipNumVal01.match(/^[0-9]+$/) || zipNumVal01.length !== 3)) {
		
			$("#zipNumVal01").addClass("gesecond-error").parent().append('<p class="gesecond-error">郵便番号前３桁に半角数字で入力してください。</p>');
			
		}
		
		// 郵便番号の後４桁が【数字】以外 又は 入力した内容は4桁不足の場合
		if (zipNumVal02 !== "" && (!zipNumVal02.match(/^[0-9]+$/) || zipNumVal02.length !== 4)) {
		
			$("#zipNumVal02").addClass("gesecond-error").parent().append('<p class="gesecond-error">郵便番号後４桁に半角数字で入力してください。</p>');
			
		}
		
		if(zipNumVal02.length !== 0){
			if(zipNumVal02.match(/^[0-9]+$/) && zipNumVal02.length == 4){
				if(zipNumVal01.length == 0){
					$("#zipNumVal01").addClass("gesecond-error").parent().append('<p class="gesecond-error">郵便番号前３桁に半角数字で入力してください。</p>');
				}
			}
		}
		
		var zipCodeAll = zipNumVal01 + zipNumVal02;
		
		if(stateObj !== ""){
			if(cityObj == "" && zipCodeAll == ""){
				$("#selectMunicipality").addClass("gesecond-error").parent().append('<p class="gesecond-error">市区町村を入力してください。</p>');
				flag="1";
			}
		}

		// 番地、マンション・ビル名を入力する場合、都道府県又は市区町村を入力しない場合
		
		if (!ChkZenkakuAll(addr3)) {
			$("#buildingName").addClass("gesecond-error").parent().append('<p class="gesecond-error">全角で入力してください。</p>');
		} else if (addr3 !== "" && (stateObj == "" || cityObj == "")){
			if(stateObj == ""){
				$("#selectPrefectural").addClass("gesecond-error").parent().append('<p class="gesecond-error">都道府県と市区町村を指定してください。</p>');
			} else if(cityObj == ""){
				if(flag == "0"){
					$("#selectMunicipality").addClass("gesecond-error").parent().append('<p class="gesecond-error">市区町村を入力してください。</p>');
				}
			}
			
		} else if (zipCodeAll == "" && stateObj == "" && cityObj == ""){
			alert("検索条件を選択してください。");
			return false;
		}

		//エラーの際の処理
		if($("p.gesecond-error").size() > 0){
			$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
			return false;
			
		} else {
	
			$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
			$('#loading-wrapper').height($("body").height());
			$('#loading-wrapper').width($("body").width());
			document.forms["A027_02Form"].elements["mode"].value = "SEL";
			document.forms["A027_02Form"].submit();
		
		}
});
//自動住所検索
$(".searchAddressChange").change(function () {
	//エラー表示を削除
	$("p.gesecond-error").remove();
	$("body *").removeClass("gesecond-error");
	
		var zipNumVal01 = document.getElementById("zipNumVal01").value;
		var zipNumVal02 = document.getElementById("zipNumVal02").value;
		//都道府県
		var stateObj = document.forms["A027_02Form"].elements["a027vo01.knjtkk1"].value;
		//市区町村
		var cityObj = document.forms["A027_02Form"].elements["a027vo01.knjskk1"].value;
		//番地、マンション・ビル名
		var addr3 = document.forms["A027_02Form"].elements["a027vo01.keiJuSho_N3"].value;
		var flag = "0";

		// 郵便番号の前３桁が【数字】以外 又は 入力した内容は3桁不足の場合
		if(zipNumVal01 !== "" && (!zipNumVal01.match(/^[0-9]+$/) || zipNumVal01.length !== 3)) {
		
			$("#zipNumVal01").addClass("gesecond-error").parent().append('<p class="gesecond-error">郵便番号前３桁に半角数字で入力してください。</p>');
			
		}
		
		// 郵便番号の後４桁が【数字】以外 又は 入力した内容は4桁不足の場合
		if (zipNumVal02 !== "" && (!zipNumVal02.match(/^[0-9]+$/) || zipNumVal02.length !== 4)) {
		
			$("#zipNumVal02").addClass("gesecond-error").parent().append('<p class="gesecond-error">郵便番号後４桁に半角数字で入力してください。</p>');
			
		}
		
		if(zipNumVal02.length !== 0){
			if(zipNumVal02.match(/^[0-9]+$/) && zipNumVal02.length == 4){
				if(zipNumVal01.length == 0){
					$("#zipNumVal01").addClass("gesecond-error").parent().append('<p class="gesecond-error">郵便番号前３桁に半角数字で入力してください。</p>');
				}
			}
		}
		
		var zipCodeAll = zipNumVal01 + zipNumVal02;
		
		if(stateObj !== ""){
			if(cityObj == "" && zipCodeAll == ""){
				$("#selectMunicipality").addClass("gesecond-error").parent().append('<p class="gesecond-error">市区町村を入力してください。</p>');
				flag="1";
			}
		}

		// 番地、マンション・ビル名を入力する場合、都道府県又は市区町村を入力しない場合
		
		if (!ChkZenkakuAll(addr3)) {
			$("#buildingName").addClass("gesecond-error").parent().append('<p class="gesecond-error">全角で入力してください。</p>');
		} else if (addr3 !== "" && (stateObj == "" || cityObj == "")){
			if(stateObj == ""){
				$("#selectPrefectural").addClass("gesecond-error").parent().append('<p class="gesecond-error">都道府県と市区町村を指定してください。</p>');
			} else if(cityObj == ""){
				if(flag == "0"){
					$("#selectMunicipality").addClass("gesecond-error").parent().append('<p class="gesecond-error">市区町村を入力してください。</p>');
				}
			}
			
		} else if (zipCodeAll == "" && stateObj == "" && cityObj == ""){
			alert("検索条件を選択してください。");
			return false;
		}

		//エラーの際の処理
		if($("p.gesecond-error").size() > 0){
			$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
			return false;
			
		} else {
	
			$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
			$('#loading-wrapper').height($("body").height());
			$('#loading-wrapper').width($("body").width());
			document.forms["A027_02Form"].elements["mode"].value = "SEL";
			document.forms["A027_02Form"].submit();
		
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
