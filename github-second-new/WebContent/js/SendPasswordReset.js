/**
*
* File Name: SendPasswordReset.js (パスワード再設定依頼作成画面)
*　　　　 
* Created: 2013/4/23
* Original Author: SunJiaYang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date:  $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.0 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/4/23		SunJiaYang		新規作成
*	4.0		2014/6/27		Jiangmq		 	GEA3 No.36 security対応でタスク  Midium:パスワード変更画面でメッセージを合併します
**/
jQuery(function($) {
	$("#loading").remove();

	//入力し直す際エラー表示をリセット
	//$(".validate").focus(function () {
	//	$(this).removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
	
	//});
	
	//入力し直す際エラー表示をリセット
	//$(".validate").focus(function () {
	//	$(this).removeClass("gesecond-error").parent().parent().find("p.gesecond-error").remove();
	
	//});
		
	//Mod 2014/06/27 By Jiangmq For GEA3 No.36 Start
	//入力し直す際エラー表示をリセット
	$(".validate").focus(function () {
		$("p.gesecond-error").remove();
	
	});
	//Mod 2014/06/27 By Jiangmq For GEA3 No.36 End
	
	// 20170411 Add by ShanYi for 従来SECOND初期パスワード送信対応 Start
	if("0" == $("#ankUserPwd").val()){
		//エラーメッセージ表示
		$("#errorMsg").text("初期ログインができていません。");
	}
	// 20170411 Add by ShanYi for 従来SECOND初期パスワード送信対応 End
	$(".formValidate").click(function () {
		//エラー表示を削除
		$("p.gesecond-error").remove();
		$("body *").removeClass("gesecond-error");
		// 20170411 Add by ShanYi for 従来SECOND初期パスワード送信対応 Start
		$("#errorMsg").text("");
		// 20170411 Add by ShanYi for 従来SECOND初期パスワード送信対応 End
 		$(":text,textarea,:password").filter(".validate").each(function(){
			//メール second+
			$(this).filter(".chkmail").each(function(){
				if($(this).val()=="") {
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error" style="padding-left:210px;font-size:14px;">入力して下さい。</p>');
				}
				else if(!checkMail($(this).val())){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error" style="padding-left:210px;font-size:14px;">正しく入力してください。</p>');
				}
			})
			//second+
			//ユーザーID
			$(this).filter(".chkuser").each(function(){
				if($(this).val()=="") {
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error" style="padding-left:210px;font-size:14px;">入力して下さい。</p>');
				}
				else if(!checkMail($(this).val()) && $(this).val().indexOf("@") >= 0){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error" style="padding-left:210px;font-size:14px;">正しく入力してください。</p>');
				}
			})
		});
			//エラーの際の処理
		if($("p.gesecond-error").size() > 0){
				
				$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
				
				return false;
		}
		else {
			$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
			$('#loading-wrapper').height($("body").height());
			setTimeout(function(){
			document.forms["SendPasswordResetForm"].submit();
			}, 1000);
	
			$(window).unload(function(){
			$("#loading").remove();
		});
		}
		
	});
});
