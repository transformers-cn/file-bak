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
	
		var userId = document.getElementById("userId").value;
		if(userId !== "" && userId !== "3桁の半角数字で入力してください" && userId.length !== 3){
			$("#userId").addClass("gesecond-error").parent().append('<p class="gesecond-error">『数字３桁』で入力してください。桁数が不足しています。</p>');
		}else if ( userId !== "" && userId !== "3桁の半角数字で入力してください" && !userId.match(/^[0-9]+$/) ) {
			$("#userId").addClass("gesecond-error").parent().append('<p class="gesecond-error">『数字３桁』で入力してください。</p>');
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
			setTimeout(function(){
								
			document.A014Form.mode.value = 'SEL';
			document.forms["A014Form"].submit();
			
			}, 1000);
	
			$(window).unload(function(){
			$("#loading").remove();
		});
			
		}
	
	
});/*end formValidate click function*/

});


});/*end script*/
