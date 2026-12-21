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
	
	//メアド1 chkmail
	//メアド1確認 chkmailCheck
	//メアド2 chkmail2
	//メアド確認2 chkmailCheck2
	
	/* ============================== 入力チェック ============================== */
	
	
	//.validate のついている要素を検証
	 $(":text,textarea,:password").filter(".validate").each(function(){
	 
			//メアド1 
			$(this).filter(".chkmail").each(function(){
				if($(this).val()=="") {
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">入力して下さい。</p>');
					document.forms["A024Form"].elements["a024vo.mailAdd"].value = "";
					document.forms["A024Form"].elements["a024vo.mailAddR"].value = "";
				}
				else if(!checkMail($(this).val())){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">正しく入力してください。</p>');
					document.forms["A024Form"].elements["a024vo.mailAdd"].value = "";
					document.forms["A024Form"].elements["a024vo.mailAddR"].value = "";
				}
			})
			
			
			//メアド確認1 
			$(this).filter(".chkmailCheck").each(function(){
				if($(this).val()=="") {
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">入力して下さい。</p>');
				}
				else if(!checkMail($(this).val())){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">正しく入力してください。</p>');
					document.forms["A024Form"].elements["a024vo.mailAddR"].value = "";
				}			
				else if($(this).val() != $("#mailInitial").val()){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">メールアドレスが一致しません。</p>');
					$("#mailInitial").addClass("gesecond-error").parent().append('<p class="gesecond-error"></p>');
					document.forms["A024Form"].elements["a024vo.mailAddR"].value = "";
				}
			})

			//メアド2 
			$(this).filter(".chkmail2").each(function(){
				if(!checkMail($(this).val())){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">正しく入力してください。</p>');
					document.forms["A024Form"].elements["a024vo.mailExtra"].value = "";
					document.forms["A024Form"].elements["a024vo.mailExtraR"].value = "";
				}
			})
			
			
			//メアド確認2
			$(this).filter(".chkmailCheck2").each(function(){	
				if (!checkMail($(this).val())){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">正しく入力してください。</p>');
					document.forms["A024Form"].elements["a024vo.mailExtraR"].value = "";
				} else if ($(this).val() != $("#mailInitial2").val()){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">メールアドレスが一致しません。</p>');
					$("#mailInitial2").addClass("gesecond-error").parent().append('<p class="gesecond-error"></p>');
					document.forms["A024Form"].elements["a024vo.mailExtraR"].value = "";
				}
			})

});/*:text,textarea filter*/
	
	
			//エラーの際の処理
		if($("p.gesecond-error").size() > 0){
				
				$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
				return false;
		}
		//エラーが無い際にform[name="_dummy_"]をサブミット
		else {
			$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
			$('#loading-wrapper').height($("body").height());
			setTimeout(function(){
			document.A024Form.mode.value = 'UPD';
			document.forms["A024Form"].submit();
			}, 1000);
	
			$(window).unload(function(){
			$("#loading").remove();
		});
			
		}		
});/*end formValidate click function*/

});/*end script*/
