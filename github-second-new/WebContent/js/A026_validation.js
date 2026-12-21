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
				
	$(".formValidate").click(function () {
		//エラー表示を削除
		$("p.gesecond-error").remove();
		$("body *").removeClass("gesecond-error");
		
		//全角文字 chkzenkaku
		//ラジオ chkradio
		
		/* ============================== 入力チェック ============================== */	
		//.validate のついている要素を検証
		 $(":text,textarea").filter(".validate").each(function(){
			//全角文字チェック
			$(this).filter(".chkzenkaku").each(function(){
				//2016/08/05 add by LiuChong for AutoComplete Start
				var personnelSearchValStr = $(this).val();
				if (personnelSearchValStr == "氏名（フルネーム）") {
					personnelSearchValStr = "";
				}
				if ((personnelSearchValStr=="")) {
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">案件担当者名を入力してください。</p>');
				} else if (((personnelSearchValStr !== "") && !ChkZenkakuAll(personnelSearchValStr))) {
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">全角で入力してください。</p>');
				} else if(personnelSearchValStr.length > 12) {
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">全角12文字以内で入力してください。</p>');
				}
				//2016/08/05 add by LiuChong for AutoComplete End
			})
		});
	
		//日付フォーマットチェック 
		var dateYear = document.forms["A026Form"].elements["a026vo01.ukeYear"].value;
		var dateMon = document.forms["A026Form"].elements["a026vo01.ukeMonth"].value;
		var dateDay = document.forms["A026Form"].elements["a026vo01.ukeDay"].value;
		var dateHour = document.forms["A026Form"].elements["a026vo01.ukeHour"].value;
		var dateMin = document.forms["A026Form"].elements["a026vo01.ukeMinute"].value;

		//日付半角数字判定
		if (( (dateYear=="") || dateYear !== "" && !dateYear.match(/^[0-9]+$/) )
			||( (dateMon=="") || dateMon !== "" && !dateMon.match(/^[0-9]+$/) )
			||( (dateDay=="") || dateDay !== "" && !dateDay.match(/^[0-9]+$/) )
			||( (dateHour=="") || dateHour !== "" && !dateHour.match(/^[0-9]+$/) )
			||( (dateMin=="") || dateMin !== "" && !dateMin.match(/^[0-9]+$/) )
			) {
			$("#dateVal01,#dateVal02,#dateVal03,#dateVal04,#dateVal05").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力してください。</p>');
		}
	
		//ラジオボタンのチェック
		$(":radio").filter(".validate").each(function(){
			$(this).filter(".chkradio").each(function(){
				if($(":radio[name="+$(this).attr("name")+"]:checked").size() == 0){
					$(this).addClass("gesecond-error").parent().parent().append('<p class="gesecond-error">選択してください。</p>');
				}
			})
		})
	
		//エラーの際の処理
		if($("p.gesecond-error").size() > 0){
			$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
			return false;
		}
		else {
			loadingWrapper();
	
			$(window).unload(function(){
				$("#loading").remove();
			});
		}
	});

	//登録済担当者検索ボタンのクリックイベント
	$(".personnelSearch").click(function () {
		//リセットする場合
		if ('Y' == $(this).data('reset')) {
			
			if ($('input[name="a026vo01.ankJudgeResultNotice"]').val() == "1") {
				$('.gesecond-form-note-A03').show();
				$('.gesecond-form-note-A003').hide();
				$('#showKanryoInfo').show();
			} else {
				$('.gesecond-form-note-A03').hide();
				$('.gesecond-form-note-A003').show();
				$('#showKanryoInfo').hide();
			}
			$('input[name="a026vo01.ankJudgeResultNotice2"]').val('');
			$('#personnelSearchVal').attr('readonly', false).attr('tabindex','0').removeClass("gesecond-disabled");
			//担当者名をクリア
			$('#personnelSearchVal').val('');
			//担当者IDをクリア
			$('input[name="a026vo01.storeUserId"]').val('');
			
			//ログインユーザーのメール１をリセットする
			$('input[name="a026vo01.userMail"]').val(document.forms["A026Form"].elements["a026vo01.userMailInit"].value);
			//ログインユーザーのメール２をリセットする
			$('input[name="a026vo01.userMail2"]').val(document.forms["A026Form"].elements["a026vo01.userMail2Init"].value);

			displayStoreUserMail();
			$('input.gesecond-button').val('登録済担当者検索').data('reset', 'N');
			
		//担当者検索場合
		} else {
			$("p.gesecond-error").remove();
			
			var personnelSearchVal = document.getElementById("personnelSearchVal").value;
			//半角数字判定
			//2016/08/05 add by LiuChong for AutoComplete Start
			if(personnelSearchVal == "氏名（フルネーム）"){
				personnelSearchVal = "";
			}
			if (personnelSearchVal !== "" && !ChkZenkakuAll(personnelSearchVal)){
				$("#personnelSearchVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">全角で入力してください。</p>');
			} else if(personnelSearchVal.length > 12) {
				$("#personnelSearchVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">全角12文字以内で入力してください。</p>');
			} else {
				var userName = personnelSearchVal;
				popUpWindow(encodeURI(encodeURI("A026_02.do?mode=SEL&storeUserName=" + userName)),"1000","680",0,0,0,1,0,0,window.screenTop,window.screenLeft);
			}
			//2016/08/05 add by LiuChong for AutoComplete End
		}
	});
	displayStoreUserMail();

});
// 登録済担当者検索画面で担当者を選択して、ユーザーID、メールなど情報をセットする。
function setMailAdress(userId, userName, userMail, userMail2, ankJudgeResultNotice){
	document.forms["A026Form"].elements["a026vo01.resetFlag"].value = "1";
	
	$('#personnelSearchVal').val(userName);
	$('input[name="a026vo01.storeUserId"]').val(userId);
	//ログインユーザーのメール１を保存する
	$('input[name="a026vo01.userMail"]').data('orignalData', $('input[name="a026vo01.userMail"]').val());
	//担当者のメール１をセットする
	$('input[name="a026vo01.userMail"]').val(userMail)
	//ログインユーザーのメール２を保存する
	$('input[name="a026vo01.userMail2"]').data('orignalData', $('input[name="a026vo01.userMail2"]').val());
	//担当者のメール２をセットする
	$('input[name="a026vo01.userMail2"]').val(userMail2);
	if (ankJudgeResultNotice == "1") {
	    $('.gesecond-form-note-A003').hide();
		$('.gesecond-form-note-A03').show();
		$('#showKanryoInfo').show();
	} else {
		$('.gesecond-form-note-A03').hide();
		$('.gesecond-form-note-A003').show();
		$('#showKanryoInfo').hide();
		//"9"は、"0"、"1"以外の区分です、無意味です。
		ankJudgeResultNotice = "0";
	}
	//審査結果メール通知可能フラグ担当者を保存する
	$('input[name="a026vo01.ankJudgeResultNotice2"]').data('orignalData', $('input[name="a026vo01.ankJudgeResultNotice2"]').val());
	//審査結果メール通知可能フラグ担当者をセットする
	$('input[name="a026vo01.ankJudgeResultNotice2"]').val(ankJudgeResultNotice);
	
	displayStoreUserMail();
	$('#personnelSearchVal').attr('readonly', true).attr('tabindex','-1').addClass("gesecond-disabled");
	$('input.gesecond-button').val('リセット').data('reset', 'Y');
}
//メールアドレースhiddenパラメータにより画面表示を設定する
function displayStoreUserMail(){
	var userMail = $('input[name="a026vo01.userMail"]').val();
	var userMail2 = $('input[name="a026vo01.userMail2"]').val();
	
	$('dd#userMail span').text(userMail);
	$('dd#userMail2 span').text(userMail2);

	if (userMail2 && trimSpace(userMail2) != '') {
		$('dd#userMail2').show();
	} else {
		$('dd#userMail2').hide();
	}
}