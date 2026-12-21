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

//電話番号　入力し直す際エラー表示をリセット
$(".telValidateGroup .validate").focus(function () {
	$(".telValidateGroup .validate").removeClass("gesecond-error");

});

				
$(".formValidate").click(function () {
	//エラー表示を削除
	$("p.gesecond-error").remove();
	$("body *").removeClass("gesecond-error");


	/* ============================== バリデーションルール class ============================== */
	

	//入力必須 chkrequired
	
	//全角文字 chkzenkaku
	
	//全角カナ chkzenkakukana
	
	//全角カナ（入力されている場合のみチェック）chkzenkakukanaNotrequired
	
	//数字のみ chknumonly
	
	//3桁数字のみ chknumonly3
	
	//金額 chkmoney
	
	//セレクト chkselect
	
	//ラジオ chkradio
	
	//メアド chkmail
	//メアド確認 chkmailCheck
		
	//初期パスワード chkpassInitial
	//新パスワード chkpassUsers
	//新パスワード確認 chkpassUsersCheck
	
	
	
	
	/* ============================== 入力チェック ============================== */
	


	
	//.validate のついている要素を検証
	 $(":text,textarea,:password").filter(".validate").each(function(){
														   
	
			//必須入力チェック
			$(this).filter(".chkrequired").each(function(){
				if($(this).val()=="") {
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">入力して下さい。</p>');
				}
			})
	
	
			//全角文字チェック
			$(this).filter(".chkzenkaku").each(function(){
			if (($(this).val()=="全角で入力して下さい") || ($(this).val()=="") || (($(this).val() !== "") &&(!$(this).val().match(/^(?:[^a-zA-Z0-9@\<\>\;\:\[\]\{\}\|\^\=\/\!\*\"\#\$\+\%\&\'\(\)\,\.\-\_\?\\\s]+)*$/)||!$(this).val().match(/^[^ -~｡-ﾟ]*$/))))
				$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">全角で入力してください。</p>');
			})
			
			//全角カナチェック
			$(this).filter(".chkzenkakukana").each(function(){
			if (($(this).val()=="") || (($(this).val() !== "") &&(!$(this).val().match(/^[ァ-ン]+$/)||!$(this).val().match(/^[^ -~｡-ﾟ]*$/))))
				$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">全角カナで入力してください。</p>');
			})
			
			
			//全角カナチェック 入力されている場合のみチェック
			$(this).filter(".chkzenkakukanaNotrequired").each(function(){											   
			if ( $(this).val()=="" || $(this).val()=="全角カナで入力してください") {
			
			} else if (!$(this).val().match(/^[ァ-ン]+$/) || !$(this).val().match(/^[^ -~｡-ﾟ]*$/) ) {
				$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">全角カナで入力してください。</p>');
			}
			})
			
			
			
			//半角数字チェック
			$(this).filter(".chknumonly").each(function(){
			if (($(this).val()=="") || (($(this).val() !== "") &&(!$(this).val().match(/^[0-9]+$/))))
				$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力してください。</p>');
			})
			
			
			
			//3桁半角数字チェック
			$(this).filter(".chknumonly3").each(function(){
			 if ( ($(this).val() == "3桁の半角数字で入力してください") ){
			}
			
			else　if ( (($(this).val() !== "") &&(!$(this).val().match(/^[0-9]+$/))) ){
				$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">3桁の半角数字で入力してください。</p>');
			}
			
			
			
			else if(($(this).val() !== "") && $(this).val().length != 3){
				$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">3桁の半角数字で入力してください。</p>');
			}
			})







			
			//金額チェック
			$(this).filter(".chkmoney").each(function(){
			if (($(this).val()=="") || (($(this).val() !== "") &&(!$(this).val().match(/^[,0-9]+$/))))
				$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力してください。</p>');
			})
	
//=============  Initial_registration ========================
			//メアド 
			$(this).filter(".chkmail").each(function(){
				if(!$(this).val()){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">入力して下さい。</p>');
				}
				else if(!$(this).val().match(/@.+\..+/g)){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">正しく入力してください。</p>');
				}
			})
			
			
			//メアド確認 
			$(this).filter(".chkmailCheck").each(function(){				
				if(!$(this).val()){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">入力して下さい。</p>');
				}
				else if($(this).val() != $("#mailFstInput").val()){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">メールアドレスが一致しません。</p>');
					$("#mailFstInput").addClass("gesecond-error").parent().append('<p class="gesecond-error"></p>');
				}
			})
			
			
			//新パスワード
			$(this).filter(".chkpassUsers").each(function(){
				if(!$(this).val()){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">入力して下さい。</p>');
				}
				else if((!$(this).val().match(/^[a-zA-Z0-9]+$/)) || ($(this).val() == $("#passInitial").val())){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">新パスワードは初期パスワードと異なる半角英数字を設定して下さい。</p>');
				}
				else if(!$(this).val().match(/^[a-zA-Z0-9]{8,12}$/)){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">8文字以上、12文字以内で設定して下さい。</p>');
				}
				else if(($(this).val().match(/^[a-zA-z\s]+$/)) || ($(this).val().match(/^\d+$/))){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">半角英数字の組み合わせで設定して下さい。</p>');
				}
			})
			
			
			//新パスワード確認
			$(this).filter(".chkpassUsersCheck").each(function(){
				if(!$(this).val()){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">入力して下さい。</p>');
				}
				else if($(this).val() != $("#passFstInput").val()){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">パスワードが一致しません。</p>');
					$("#passFstInput").addClass("gesecond-error").parent().append('<p class="gesecond-error"></p>');
				}
			})
//=============  /Initial_registration ========================	


});/*:text,textarea filter*/
	
	
			//ラジオボタンのチェック
			$(":radio").filter(".validate").each(function(){
			$(this).filter(".chkradio").each(function(){
				if($(":radio[name="+$(this).attr("name")+"]:checked").size() == 0){
					$(this).addClass("gesecond-error").parent().parent().append('<p class="gesecond-error">選択してください。</p>');
				}
			})
			})
			
			//セレクトボックスのチェック
			$("select").filter(".validate").each(function(){
			$(this).filter(".chkselect").each(function(){		
				if( 0 == $(this).val()){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">選択してください。</p>');
				}
			})
			})
			
			

		
		//WEB申込２の時のみの処理
		if( "web-application-02" == $("body").attr("id")) {
		//入力パネルの有無
		if (inputState == 0) {
		alert("入力が不十分です");
		}
			
		
		//代表電話番号入力チェック 
		var mainTelVal01 = document.getElementById("mainTelVal01").value;
		var mainTelVal02 = document.getElementById("mainTelVal02").value;
		var mainTelVal03 = document.getElementById("mainTelVal03").value;
		//電話番号　半角数字判定
	 	
		if (
		  ( (mainTelVal01=="") || mainTelVal01 !== "" && !mainTelVal01.match(/^[0-9]+$/) )
		||( (mainTelVal02=="") || mainTelVal02 !== "" && !mainTelVal02.match(/^[0-9]+$/) )
		||( (mainTelVal03=="") || mainTelVal03 !== "" && !mainTelVal03.match(/^[0-9]+$/) )
		) {
		$("#mainTelVal01,#mainTelVal02,#mainTelVal03").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力してください。</p>');
		}
		
		
		
		
		}


		//郵便番号検索
		if($(".gesecond-zip-number").size() > 0 && $(".gesecond-zip-number input.validate").size() > 0) {
		var zipNumVal01 = document.getElementById("zipNumVal01").value;
		var zipNumVal02 = document.getElementById("zipNumVal02").value;
		//電話番号　半角数字判定
	 		
		if ((zipNumVal01=="") && (zipNumVal02=="")) {
		
		}
	 	else if (
		  ( zipNumVal01 !== "" && !zipNumVal01.match(/^[0-9]+$/) )
		||( zipNumVal02 !== "" && !zipNumVal02.match(/^[0-9]+$/) )
		) {
		$("#zipNumVal01,#zipNumVal02").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力してください。</p>');
	 	}
		
		}



		//エラーの際の処理
		if($("p.gesecond-error").size() > 0){
				$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
				return false;
		}
		
		//エラーが無い際にformをサブミット
		else {
			$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
			$('#loading-wrapper').height($("body").height());
			$('#loading-wrapper').width($("body").width());
			setTimeout(function(){
								
			$('form').submit();
			
			}, 1000);
	
			$(window).unload(function(){
			$("#loading").remove();
		});
			
		}
	
	
});/*end formValidate click function*/




/* ============================== その他個別バリデーション ============================== */
//帝国データバンク「検索」時
$(".teikokuSearch").click(function () {
	//エラー表示を削除
	$(".teikoku-quotation-area-01 p.gesecond-error").remove();
	var teikokuSearchVal = document.getElementById("teikokuSearchVal").value;
	//全角判定
	if ((teikokuSearchVal=="全角（よみがなも可）") || (teikokuSearchVal=="") || ((teikokuSearchVal !== "") &&(!teikokuSearchVal.match(/^(?:[^a-zA-Z0-9@\<\>\;\:\[\]\{\}\|\^\=\/\!\*\"\#\$\+\%\&\'\(\)\,\.\-\_\?\\\s]+)*$/)||!teikokuSearchVal.match(/^[^ -~｡-ﾟ]*$/)))) {
	$("#teikokuSearchVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">全角で入力してください。</p>');
	}
	else {
		window.open("http://www.tdb.co.jp/service/u/1900.jsp?kw="+teikokuSearchVal+"");
		}
});


//帝国データバンク「引用」時
$(".teikokuQuotation").click(function () {
	//エラー表示を削除
	$(".teikoku-quotation-area-02 p.gesecond-error").remove();
	var teikokuQuotationVal = document.getElementById("teikokuQuotationVal").value;
	//半角数字判定
	if ( (teikokuQuotationVal=="") || teikokuQuotationVal !== "" && !teikokuQuotationVal.match(/^[0-9]+$/) ){
	$("#teikokuQuotationVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力してください。</p>');
	}
	else {
		alert("企業コードから引用処理を行います");
		}
});



//「履歴検索」時
$(".historySearch").click(function () {
	//エラー表示を削除
	$(".gesecond-history-quotation-area p.gesecond-error").remove();
	//契約者名
	var contractorNameVal = $("#contractorNameVal").val();
	
	
	//電話番号
	var contractorTelVal01 = document.getElementById("contractorTelVal01").value;
	var contractorTelVal02 = document.getElementById("contractorTelVal02").value;
	var contractorTelVal03 = document.getElementById("contractorTelVal03").value;
	
	//契約者名　全角カナ判定 (入力がある場合のみバリデート)
	if (contractorNameVal=="" || contractorNameVal=="全角カナで入力してください") {
		
	} else if ( contractorNameVal !== "" && !contractorNameVal.match(/^[\u30A0-\u30FF]+$/) ) {
	$("#contractorNameVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">全角カナで入力してください。</p>');	
	}
	
	
	//電話番号　半角数字判定 (入力がある場合のみバリデート)
	if ( (contractorTelVal01=="") &&  (contractorTelVal02=="") &&  (contractorTelVal03=="")) {
		
	} else if (
		  ( (contractorTelVal01=="") || contractorTelVal01 !== "" && !contractorTelVal01.match(/^[0-9]+$/) )
		||( (contractorTelVal02=="") || contractorTelVal02 !== "" && !contractorTelVal02.match(/^[0-9]+$/) )
		||( (contractorTelVal03=="") || contractorTelVal03 !== "" && !contractorTelVal03.match(/^[0-9]+$/) )
		) {
		$("#contractorTelVal01,#contractorTelVal02,#contractorTelVal03").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力してください。</p>');
	}
	
	
	//承認番号（10桁の半角数字判定 ）がある場合の処理
	if($(".chknocapsonly10").size() > 0) {
	//承認番号
	var recognitionNumVal = $(".chknocapsonly10").val();
	
	//10桁の半角数字判定 (入力がある場合のみバリデート)
	if (recognitionNumVal=="" || recognitionNumVal=="半角英数字10桁") {
	} else if( !recognitionNumVal.match(/^[a-zA-Z0-9]+$/) ) {
		$(".chknocapsonly10").addClass("gesecond-error").parent().append('<p class="gesecond-error">10桁の半角英数字で入力してください。</p>');
	} else if ( recognitionNumVal.length != 10) {
		$(".chknocapsonly10").addClass("gesecond-error").parent().append('<p class="gesecond-error">10桁の半角英数字で入力してください。</p>');
	}


	}
	
	if($(".gesecond-history-quotation-area p.gesecond-error").size() > 0){
		return false;
		}
		//エラーが無い場合処理を行う
		else {
		}
});


//電話番号から住所を検索
$(".searchFromTel").click(function () {
	//エラー表示を削除
	$("#gesecond-company-info-input-area .telValidateGroup p.gesecond-error").remove();
	
	//電話番号
	var mainTelVal01 = document.getElementById("mainTelVal01").value;
	var mainTelVal02 = document.getElementById("mainTelVal02").value;
	var mainTelVal03 = document.getElementById("mainTelVal03").value;
	
	
	//電話番号　半角数字判定
	 if (
		  ( (mainTelVal01=="") || mainTelVal01 !== "" && !mainTelVal01.match(/^[0-9]+$/) )
		||( (mainTelVal02=="") || mainTelVal01 !== "" && !mainTelVal02.match(/^[0-9]+$/) )
		||( (mainTelVal03=="") || mainTelVal01 !== "" && !mainTelVal03.match(/^[0-9]+$/) )
		) {
	$("#mainTelVal01,#mainTelVal02,#mainTelVal03").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力してください。</p>');
	}
	//エラーが無い場合処理を行う
	else {
		alert("電話番号から住所検索処理を行います");
		}
});


//住所検索
$(".searchAddress").click(function () {
	//エラー表示を削除
	$(".gesecond-zip-number p.gesecond-error").remove();
	
		var zipNumVal01 = document.getElementById("zipNumVal01").value;
		var zipNumVal02 = document.getElementById("zipNumVal02").value;
		//郵便番号　半角数字判定
	 
	 	if ((zipNumVal01=="") && (zipNumVal02=="")) {
		//エラーが無い場合処理を行う
		alert("住所検索検索処理を行います");
		}
	 else if (
		  ( zipNumVal01 !== "" && !zipNumVal01.match(/^[0-9]+$/) )
		||( zipNumVal02 !== "" && !zipNumVal02.match(/^[0-9]+$/) )
		) {
		$("#zipNumVal01,#zipNumVal02").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力してください。</p>');
	}
	//エラーが無い場合処理を行う
	else {
		alert("住所検索検索処理を行います");
		}
});


//住所検索
$(".searchAddress02").click(function () {
	//エラー表示を削除
	$(".zipValidateGroup p.gesecond-error").remove();
	
		var zipNumVal01 = document.getElementById("zipNumVal01").value;
		var zipNumVal02 = document.getElementById("zipNumVal02").value;
		//郵便番号　半角数字判定
	 
	 	if ((zipNumVal01=="") && (zipNumVal02=="")) {
		//エラーが無い場合処理を行う
		alert("検索検索処理を行います");
		}
	 else if (
		  ( zipNumVal01 !== "" && !zipNumVal01.match(/^[0-9]+$/) )
		||( zipNumVal02 !== "" && !zipNumVal02.match(/^[0-9]+$/) )
		) {
		$("#zipNumVal01,#zipNumVal02").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力してください。</p>');
	}
	//エラーが無い場合処理を行う
	else {
		alert("検索検索処理を行います");
		}
});





});/*end script*/
