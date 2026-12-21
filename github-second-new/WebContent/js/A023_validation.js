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
	
	
	//初期パスワード chkpassInitial
	//新パスワード chkpassUsers
	//新パスワード確認 chkpassUsersCheck
	
	
	/* ============================== 入力チェック ============================== */
	
	
	//.validate のついている要素を検証
	 $(":text,textarea,:password").filter(".validate").each(function(){
			//初期パスワード
			$(this).filter(".chkpassInitial").each(function(){
			var ANKUSERID = document.forms["A023Form"].elements["a023vo.uiPwd"].value;
				if(!$(this).val()){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">入力して下さい。</p>');
					
				}
			// DEL BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 STRAT
				//else if($(this).val() != ANKUSERID){
				//	$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">初期パスワードの内容が正しくありません。</p>');
				//	document.forms["A023Form"].elements["a023vo.oldPwd"].value = "";
				//}
			// DEL BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 STRAT
			})
			//Mod by SunJiaYang for アカウント管理の簡素化 2014/11/20 Start
			//新パスワード
			$(this).filter(".chkpassUsers").each(function(){
				if(!$(this).val()){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">入力して下さい。</p>');
					document.forms["A023Form"].elements["a023vo.newPwd"].value = "";
					document.forms["A023Form"].elements["a023vo.newPwdR"].value = "";
				}
				// 20170411 mod by ShanYi for パスワードチェックロジック変更　Start
				//else if((!$(this).val().match(/^[a-zA-Z0-9@ _ -.]+$/)) || ($(this).val() == $("#passInitial").val())){
				else if($(this).val() == $("#passInitial").val()){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">新パスワードは現在のパスワードと異なる半角英数字を設定して下さい。</p>');
					document.forms["A023Form"].elements["a023vo.newPwd"].value = "";
					document.forms["A023Form"].elements["a023vo.newPwdR"].value = "";
				}
				else if(!$(this).val().match(/^[a-zA-Z0-9]+$/)){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">新パスワードは半角英数字を設定して下さい。</p>');
					document.forms["A023Form"].elements["a023vo.newPwd"].value = "";
					document.forms["A023Form"].elements["a023vo.newPwdR"].value = "";
				}
				//else if(!$(this).val().match(/^[a-zA-Z0-9@ _ -.]{8,50}$/)){
				else if(!$(this).val().match(/^[a-zA-Z0-9]{8,12}$/)){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">8文字以上、12文字以内で設定して下さい。</p>');
					document.forms["A023Form"].elements["a023vo.newPwd"].value = "";
					document.forms["A023Form"].elements["a023vo.newPwdR"].value = "";
				}
				// 20170411 mod by ShanYi for パスワードチェックロジック変更　End
				else if(($(this).val().match(/^[a-zA-z\s]+$/)) || ($(this).val().match(/^\d+$/))){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">半角英数字の組み合わせで設定して下さい。</p>');
					document.forms["A023Form"].elements["a023vo.newPwd"].value = "";
					document.forms["A023Form"].elements["a023vo.newPwdR"].value = "";
				}
			})
			//Mod by SunJiaYang for アカウント管理の簡素化 2014/11/20 End
			
			
			//新パスワード確認
			$(this).filter(".chkpassUsersCheck").each(function(){
				if(!$(this).val()){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">入力して下さい。</p>');
				}
				else if($(this).val() != $("#passFstInput").val()){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">パスワードが一致しません。</p>');
					$("#passFstInput").addClass("gesecond-error").parent().append('<p class="gesecond-error"></p>');
					document.forms["A023Form"].elements["a023vo.newPwdR"].value = "";
				}
				
			})


});/*:text,textarea filter*/
	
	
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
			$('form').submit();
			}, 1000);
	
			$(window).unload(function(){
			$("#loading").remove();
		});
			
		}		
});/*end formValidate click function*/

});/*end script*/
