/**
*
* File Name: A025_validation.js (お問い合わせ窓口)
*　　　　 
* Created: 2012/8/22
* Original Author: WangGuangHui(DHC)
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
*	1.0		2012/8/22		WangGuangHui		新規作成
**/

/**********************************************************************
 * 関数名	：doSubmit()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： A025Actionを呼び出す。
 **********************************************************************/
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
	
	//件 名	contactSubject
	
	//内 容 contactContent
	
	/* ============================== 入力チェック ============================== */
		
	//.validate のついている要素を検証
	 $(":text,textarea,:password").filter(".validate").each(function(){

			// 件 名チェック
			$(this).filter(".contactSubject").each(function(){
				// 件 名
				var knjHyoDai = $(this).val();
				knjHyoDai = knjHyoDai.replace(/(^\s*)|(\s*$)/g, "");
				if (knjHyoDai == null || knjHyoDai == "") {
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">入力してください。</p>');
				} else if(knjHyoDai.replace(/[^\x00-\xff]/g,"**").length > 100) {
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">全角50文字以内で入力してください。</p>');
				}
			}) 
			
	
			
			// 内 容チェック
			$(this).filter(".contactContent").each(function(){
				// 内 容
				var knjNaiYo = $(this).val();
				knjNaiYo = knjNaiYo.replace(/(^\s*)|(\s*$)/g, "");
				if (knjNaiYo == null || knjNaiYo == "") {
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">入力してください。</p>');
				} else if(knjNaiYo.replace(/[^\x00-\xff]/g,"**").length > 2000){
					$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">全角1000文字以内で入力してください。</p>');
				}
			})														   
	
});/*:text,textarea filter*/

		//セレクトボックスのチェック
		$("select").filter(".validate").each(function(){
		$(this).filter(".chkselect").each(function(){		
			if( 0 == $(this).val()){
				$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">選択してください。</p>');
			}
		})
		})
	
		//エラーの際の処理
		if($("p.gesecond-error").size() > 0){
				$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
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

});/*end script*/
