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

	//既存のパスワードを利用する
	$('input:radio[name="sedA004VO.useInitPwd"]').click(handle_useInitPwd_click);
					
	$(".formValidate").click(function () {
		//エラー表示を削除
		$("p.gesecond-error").remove();
		$("body *").removeClass("gesecond-error");


		/* ============================== バリデーションルール class ============================== */
		
		//入力必須 chkrequired
		
		//メアド chkmail
		//メアド確認 chkmailCheck
			
		//初期パスワード chkpassInitial
		//新パスワード chkpassUsers
		//新パスワード確認 chkpassUsersCheck
		
		
		/* ============================== 入力チェック ============================== */
		
		
		//.validate のついている要素を検証
		 $(":text,textarea,:password").filter(".validate").each(function(){
				//全角文字チェック
				$(this).filter(".chkzenkaku").each(function(){
				if (!ChkZenkakuAll($(this).val()) || $(this).val()=="")
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">全角で入力してください。</p>');
				})
		
				//メアド 
				$(this).filter(".chkmail").each(function(){
					if($(this).val()=="") {
						$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">入力して下さい。</p>');
					}
					else if(!checkMail($(this).val())){
						$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">正しく入力してください。</p>');
					}
				})
				
				
				//メアド確認 
				$(this).filter(".chkmailCheck").each(function(){
					if($(this).val()=="") {
						$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">入力して下さい。</p>');
					}
					else if(!checkMail($(this).val())){
						$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">正しく入力してください。</p>');
					}			
					else if($(this).val() != $("#mailFstInput").val()){
						$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">メールアドレスが一致しません。</p>');
						$("#mailFstInput").addClass("gesecond-error").parent().append('<p class="gesecond-error"></p>');
					}
				})

				//メアド2 
				$(this).filter(".chkmail2").each(function(){
					if(!checkMail($(this).val())){
						$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">正しく入力してください。</p>');
					}
				})
				
				
				//メアド確認2
				$(this).filter(".chkmailCheck2").each(function(){	
					if(!checkMail($(this).val())){
						$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">正しく入力してください。</p>');
					}			
					else if($(this).val() != $("#mailFstInput2").val()){
						$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">メールアドレスが一致しません。</p>');
						$("#mailFstInput2").addClass("gesecond-error").parent().append('<p class="gesecond-error"></p>');
					}
				})
				
				
				//初期パスワード
				$(this).filter(".chkpassInitial").each(function(){
				var ANKUSERID = document.forms["A004Form"].elements["sedA004VO.ankUserId"].value;
					if(!$(this).val()){
						$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">入力して下さい。</p>');
						
					}
					// 20170411 Add by ShanYi for パスワードチェックロジック変更 Start
					else if(!$(this).val().match(/^[a-zA-Z0-9]+$/)){
						$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">初期パスワードは半角英数字を入力して下さい。</p>');
						document.forms["A004Form"].elements["sedA004VO.ankUserPwd"].value = "";
					}
					else if(!$(this).val().match(/^[a-zA-Z0-9]{8,12}$/)){
						$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">8文字以上、12文字以内で入力して下さい。</p>');
						document.forms["A004Form"].elements["sedA004VO.ankUserPwd"].value = "";
					}
					else if(($(this).val().match(/^[a-zA-z\s]+$/)) || ($(this).val().match(/^\d+$/))){
						$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">半角英数字の組み合わせで入力して下さい。</p>');
						document.forms["A004Form"].elements["sedA004VO.ankUserPwd"].value = "";
					}
					// 20170411 Add by ShanYi for パスワードチェックロジック変更 End
					
					//change check on server side
					//else if($(this).val() != ANKUSERID && $("#secongPlus").val() != "1"){
					//	$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">初期パスワードの内容が正しくありません。</p>');
					//}
				})
				
				//Add by SunJiaYang for アカウント管理の簡素化 2014/11/20 Start
				//特権ユーザー初期パスワード
				$(this).filter(".chkprivilegepassInitial").each(function(){
				var ANKEMAIL = document.forms["A004Form"].elements["sedA004VO.ankEmail"].value;
					if(!$(this).val()){
						$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">入力して下さい。</p>');
						
					}
				})
				//Add by SunJiaYang for アカウント管理の簡素化 2014/11/20 End
				
				//Second+
				//新パスワード
				$(this).filter(".chkpassUsers").each(function(){
					if(!$(this).val()){
						$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">入力して下さい。</p>');
					}
					// 20170411 mod by ShanYi for パスワードチェックロジック変更 Start
					//else if((!$(this).val().match(/^[a-zA-Z0-9@ _ -.]+$/)) || ($(this).val() == $("#passInitial").val())){
					else if($(this).val() == $("#passInitial").val()){
						$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">新パスワードは初期パスワードと異なる半角英数字を設定して下さい。</p>');
						document.forms["A004Form"].elements["sedA004VO.ankUserPwd2"].value = "";
						document.forms["A004Form"].elements["sedA004VO.ankUserPwd3"].value = "";
					}
					else if(!$(this).val().match(/^[a-zA-Z0-9]+$/)){
						$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">新パスワードは半角英数字を設定して下さい。</p>');
						document.forms["A004Form"].elements["sedA004VO.ankUserPwd2"].value = "";
						document.forms["A004Form"].elements["sedA004VO.ankUserPwd3"].value = "";
					}
					//else if(!$(this).val().match(/^[a-zA-Z0-9@ _ -.]{8,50}$/)){
					else if(!$(this).val().match(/^[a-zA-Z0-9]{8,12}$/)){
						$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">8文字以上、12文字以内で設定して下さい。</p>');
						document.forms["A004Form"].elements["sedA004VO.ankUserPwd2"].value = "";
						document.forms["A004Form"].elements["sedA004VO.ankUserPwd3"].value = "";
					}
					else if(($(this).val().match(/^[a-zA-z\s]+$/)) || ($(this).val().match(/^\d+$/))){
						$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">半角英数字の組み合わせで設定して下さい。</p>');
						document.forms["A004Form"].elements["sedA004VO.ankUserPwd2"].value = "";
						document.forms["A004Form"].elements["sedA004VO.ankUserPwd3"].value = "";
					}
					// 20170411 mod by ShanYi for パスワードチェックロジック変更 End
				})
				
				if ($('input:radio[name="sedA004VO.useInitPwd"]:checked').val() == "2") {		
					//新パスワード確認
					$(this).filter(".chkpassUsersCheck").each(function(){
						if(!$(this).val()){
							$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">入力して下さい。</p>');
						}
						// 20170411 mod by ShanYi for パスワードチェックロジック変更 Start
//						else if((!$(this).val().match(/^[a-zA-Z0-9@ _ -.]+$/)) || ($(this).val() == $("#passInitial").val())){
//							$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">新パスワードは初期パスワードと異なる半角英数字を設定して下さい。</p>');
//						}
//						else if(!$(this).val().match(/^[a-zA-Z0-9@ _ -.]{8,50}$/)){
//							$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">8文字以上、50文字以内で設定して下さい。</p>');
//						}
//						else if(($(this).val().match(/^[a-zA-z\s]+$/)) || ($(this).val().match(/^\d+$/))){
//							$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">半角英数字の組み合わせで設定して下さい。</p>');
//						}
						else if($(this).val() != $("#passFstInput").val()){
							$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">パスワードが一致しません。</p>');
							$("#passFstInput").addClass("gesecond-error").parent().append('<p class="gesecond-error"></p>');
							document.forms["A004Form"].elements["sedA004VO.ankUserPwd3"].value = "";
						}
						// 20170411 mod by ShanYi for パスワードチェックロジック変更 End
					})
				}


	});/*:text,textarea filter*/
		
		
				//エラーの際の処理
			if($("p.gesecond-error").size() > 0){
					
					$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
					// 20170411 mod by ShanYi for パスワードチェックロジック変更 Start
					//document.forms["A004Form"].elements["sedA004VO.ankUserPwd"].value = "";
					//document.forms["A004Form"].elements["sedA004VO.ankUserPwd2"].value = "";
					//document.forms["A004Form"].elements["sedA004VO.ankUserPwd3"].value = "";
					// 20170411 mod by ShanYi for パスワードチェックロジック変更 End
					return false;
			}
			//エラーが無い際にform[name="_dummy_"]をサブミット
			else {
				loadingWrapper();
				$(window).unload(function(){
				$("#loading").remove();
			});
				
			}		
	});/*end formValidate click function*/

	//Second+
	if ($("#login_is_email").val() == "1") {
		if ($("#mailCount").val() <= "1") {
			$(".second_li_part2").hide();
		} 
		$(".second_li_part1").hide();
		$(".second_li_part1 .validate").removeClass("validate");
		$("#mailScndInput").val($("#mailFstInput").val());
		
		handle_useInitPwd_click();
	} else {
		$(".second_li_part2").hide();
	}
	
	});/*end script*/

function handle_useInitPwd_click() {
	////既存のパスワードを利用する
	if ($('input:radio[name="sedA004VO.useInitPwd"]:checked').val() == "1") {
		$('#label_Pwd2').html("パスワード");
		$('.li_UserPwd3').hide();
	//新しいパスワードを設定する
	} else {
		$('#label_Pwd2').html("新パスワード");
		$('.li_UserPwd3').show();
	}
}
