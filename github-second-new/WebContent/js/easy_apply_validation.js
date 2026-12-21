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
		
		/* ============================== 入力チェック ============================== */
		
		//.validate のついている要素を検証
		 $(":text,textarea,:password").filter(".validate").each(function(){
		
				//全角文字チェック
				$(this).filter(".chkzenkaku").each(function(){
					if (($(this).val()=="") || (($(this).val() !== "") && !ChkZenkakuAll($(this).val()))) {
						$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">全角で入力してください。</p>');
					} else if($(this).val().length > 12) {
						$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">全角12文字以内で入力してください。</p>');
					}			
				})
		});/*:text,textarea filter*/
		
		// Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/06/02 Start
		//コメントテキストボックスのチェック
		var cmtOfbusObj = $('#cmtOfbus');
		if (cmtOfbusObj.val() !== "" && !ChkZenkakuAll(cmtOfbusObj.val())) {
			cmtOfbusObj.addClass("gesecond-error").parent().append('<p class="gesecond-error">全角で入力してください。</p>');
		} else if (cmtOfbusObj.val().length > 20) {
			cmtOfbusObj.addClass("gesecond-error").parent().append('<p class="gesecond-error">全角20文字以内で入力ください。</p>');
		}
		
		var dateOfnouhinObj = $('#dateOfnouhin');
		if(dateOfnouhinObj.val() == "YYYY/MM/DD"){
			dateOfnouhinObj.val("");
		}
		// Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/06/02 End
		
		// Add By SunJiaYang fro 納品予定日は当日以降で入力してください。 2014/11/11 Start
		if(dateOfnouhinObj.val() !="" && !ChkFutureDate(dateOfnouhinObj.val())){
			dateOfnouhinObj.addClass("gesecond-error").parent().append('<p class="gesecond-error">納品予定日は当日以降で入力してください。</p>');
		}
		
		$('#dateOfnouhin').focus(function () {
			$('#dateOfnouhin').removeClass("gesecond-error");
			$('#imgOfnouhin').removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
		});
		
		$('#imgOfnouhin').click(function () {
			$('#dateOfnouhin').removeClass("gesecond-error");
			$('#imgOfnouhin').removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
		});
		// Add By SunJiaYang fro 納品予定日は当日以降で入力してください。 2014/11/11 End
		
		// Add by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 Start
			//物件情報をチェックする
			bukkenFunction.validation();
		// Add by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 End		
			//日付フォーマットチェック 
			var dateYear = document.forms["SampleRequestForm"].elements["tantouInfo.ukeYear"].value;
			var dateMon = document.forms["SampleRequestForm"].elements["tantouInfo.ukeMonth"].value;
			var dateDay = document.forms["SampleRequestForm"].elements["tantouInfo.ukeDay"].value;
			var dateHour = document.forms["SampleRequestForm"].elements["tantouInfo.ukeHour"].value;
			var dateMin = document.forms["SampleRequestForm"].elements["tantouInfo.ukeMinute"].value;
	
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
			
			if (document.getElementById("radioLease").checked){
				//リース期間セレクトボックスのチェック
				$("select").filter(".validate").each(function(){
				$(this).filter(".Leasechkselect").each(function(){		
					if("0" == $(this).val()){
						$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">リース期間を選択してください。</p>');
					}
				})
				})
				
				$(":text").filter(".validate").each(function(){
				$(this).filter(".takmoney").each(function(){
					//月額リース料（税抜）か物件価格合計（税抜）のいずれか一方を入力しない場合
					if ($(this).val().length == 0){
						$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力してください。</p>');
					}else {
						//月額リース料の半角数字チェック
						if ($(this).val() != '' && !numCommaDel($(this).val()).match(/^[0-9]+$/)){
							$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力してください。</p>');
						//10桁以内
						} else if (numCommaDel($(this).val()).length > 10) {
							$(this).addClass("gesecond-error").parent().append('<p class="gesecond-error">10桁以内で入力ください。</p>');
						}
					}
				})
				})
			} else {
				//ビジネスローンをチェックする
				$(":text").filter(".validate").each(function(){
				$(this).filter(".kiKanchknumonly").each(function(){
					//支払回数
					var collecttimesText = $('#timesOfPayment');
					//支払回数が未入力の場合
					if (collecttimesText.val() == '' || collecttimesText.val() == '0') {
						collecttimesText.addClass("gesecond-error").parent().append('<p class="gesecond-error">支払回数は必須入力項目です。</p>');
					////支払回数の半角数字チェック
					} else if (!numCommaDel(collecttimesText.val()).match(/^[0-9]+$/)){
						collecttimesText.addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力してください。</p>');
					//3桁以内
					} else if (numCommaDel(collecttimesText.val()).length > 3) {
						collecttimesText.addClass("gesecond-error").parent().append('<p class="gesecond-error">3桁以内で入力ください。</p>');
					//108以上で入力された場合
					}else if(parseInt(numCommaDel(collecttimesText.val())) > 108){
						collecttimesText.addClass("gesecond-error").parent().append('<p class="gesecond-error">108回以下で入力してください。</p>');
					}
				})
				$(this).filter(".knTakchkmoney").each(function(){						
					//物件価格合計（税込）
					var deductBalanceText = $('#amountMoneyTotal');
					//物件価格合計（税込）が未入力の場合
					if (deductBalanceText.val() == '' || deductBalanceText.val() == '0') {
						deductBalanceText.addClass("gesecond-error").parent().append('<p class="gesecond-error">物件価格合計（税込）は必須入力項目です。</p>');
					//物件価格合計（税込）の半角数字チェック
					}else if (!numCommaDel(deductBalanceText.val()).match(/^[0-9]+$/)){
						deductBalanceText.addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力してください。</p>');
					//10桁以内
					} else if (numCommaDel(deductBalanceText.val()).length > 10) {
						deductBalanceText.addClass("gesecond-error").parent().append('<p class="gesecond-error">10桁以内で入力ください。</p>');
					}
				})
				})
			}
			
			//申込コメントのチェック
			if (document.forms["SampleRequestForm"].elements["tantouInfo.ankUkehou"].value != '6') {
				//申込コメントの全角チェック
				if ($("#knjMouCmt").val() !== "" && !ChkZenkakuAll($("#knjMouCmt").val())) {
					$("#knjMouCmt").addClass("gesecond-error").parent().append('<p class="gesecond-error">全角で入力してください。</p>');
				} else if ($("#knjMouCmt").val().length > 20) {
					$("#knjMouCmt").addClass("gesecond-error").parent().append('<p class="gesecond-error">全角20文字以内で入力ください。</p>');
				}
			}
		
			//エラーの際の処理
			if($("p.gesecond-error").size() > 0){
					$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
					return false;
			}
			
			//エラーが無い際にformをサブミット
			else {
				if (document.getElementById("radioLease").checked) {
					if (document.forms["SampleRequestForm"].elements["kigyouInfo.priceRadio"][0].checked) {
						// 月額リース料（税抜）
					    if (document.forms["SampleRequestForm"].elements["kigyouInfo.inputMoney"] != null 
					    	|| typeof(document.forms["SampleRequestForm"].elements["kigyouInfo.inputMoney"]) != 'undefined') {
					    	ketTak = document.forms["SampleRequestForm"].elements["kigyouInfo.inputMoney"].value;
					    	document.forms["SampleRequestForm"].elements["kigyouInfo.inputMoney"].value = numCommaDel(ketTak);
					    } else {
					    	ketTak = 0;
					    }
						if(numCommaDel(ketTak) > 150000 || numCommaDel(ketTak) < 2000) {
							strKetTakMessage = "月額リース料は　" + numCommaSet(ketTak) + "円でよろしいですか？";
							if (!confirm(strKetTakMessage)){
								$("#takText").focus();
								return;
							}
						}
					} else {
						// 物件価格合計（税抜）
						if (document.forms["SampleRequestForm"].elements["kigyouInfo.inputMoney"] != null || typeof(document.forms["SampleRequestForm"].elements["kigyouInfo.inputMoney"]) != 'undefined') {
							knTak = document.forms["SampleRequestForm"].elements["kigyouInfo.inputMoney"].value;
							document.forms["SampleRequestForm"].elements["kigyouInfo.inputMoney"].value = numCommaDel(knTak);
						} else {
							knTak = 0;
						}
						if(numCommaDel(knTak) < 100000 || numCommaDel(knTak) > 10000000) {
							strknTakMessage = "物件価格は　" + numCommaSet(knTak) + "円でよろしいですか？";
							if (!confirm(strknTakMessage)){
								$("#takText").focus();
								return;
							}
						}
					}
				} else if (document.getElementById("radioLoan").checked) {
					// 物件価格合計（税抜）
					if (document.forms["SampleRequestForm"].elements["kigyouInfo.knTak"] != null || typeof(document.forms["SampleRequestForm"].elements["kigyouInfo.knTak"]) != 'undefined') {
						knTak = document.forms["SampleRequestForm"].elements["kigyouInfo.knTak"].value;
						document.forms["SampleRequestForm"].elements["kigyouInfo.knTak"].value = numCommaDel(knTak);
					} else {
						knTak = 0;
					}
					if(numCommaDel(knTak) < 100000 || numCommaDel(knTak) > 10000000) {
						strknTakMessage = "物件価格は　" + numCommaSet(knTak) + "円でよろしいですか？";
						if (!confirm(strknTakMessage)){
							$("#amountMoneyTotal").focus();
							return;
						}
					}
				}
				//オートファックスを送信しない
				if (document.forms["SampleRequestForm"].elements["tantouInfo.ankUkehou"].value != '6') {
					if (document.SampleRequestForm.ankFaxRenkbnFlg != null 
						&& document.SampleRequestForm.ankFaxRenkbnFlg.checked){
						document.SampleRequestForm.ankFaxRenkbnflgHidden.value = '0';
					}
				}
				// Add by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/10 Start
				//削除され後の物件のフラグをセートする
				$('div.bukenDiv').each(function(index,element){
					$(this).find('#bukkenSakujyoHidden').val('1');
				});
				// Add by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/10 End
				
				//google analytics トラッキング 20140424
				sendEvents( "geEventNewMo" ,"「申込完了」ボタンを押下");
				//google analytics トラッキング 20140424
				
				document.forms["SampleRequestForm"].elements["mode"].value = 'MOUSHIKOMI';
				loadingWrapper();
				document.forms["SampleRequestForm"].submit();
		
				$(window).unload(function(){
				$("#loading").remove();
			});
				
			}
		
		
	});/*end formValidate click function*/

	/* ============================== その他個別バリデーション ============================== */
	
	//登録済担当者検索ボタンのクリックイベント
	$(".personnelSearch").click(function () {
		//リセットする場合
		if ('Y' == $(this).data('reset')) {
			
			if ($('input[name="tantouInfo.ankJudgeResultNotice"]').val() == "1") {
				$('.gesecond-form-note-A03').show();
				$('.gesecond-form-note-A003').hide();
				$('#showKanryoInfo').show();
			} else {
				$('.gesecond-form-note-A03').hide();
				$('.gesecond-form-note-A003').show();
				$('#showKanryoInfo').hide();
			}
			$('input[name="tantouInfo.ankJudgeResultNotice2"]').val('');
			$('#personnelSearchVal').attr('readonly', false).attr('tabindex','0').removeClass("gesecond-disabled");
			//担当者名をクリア
			$('#personnelSearchVal').val('');
			//担当者IDをクリア
			$('input[name="tantouInfo.storeUserId"]').val('');
			
			//ログインユーザーのメール１をリセットする
			$('input[name="tantouInfo.userMail"]').val(document.forms["SampleRequestForm"].elements["tantouInfo.userMailInit"].value);
			//ログインユーザーのメール２をリセットする
			$('input[name="tantouInfo.userMail2"]').val(document.forms["SampleRequestForm"].elements["tantouInfo.userMail2Init"].value);

			displayStoreUserMail();
			$('#tantou').val('登録済担当者検索').data('reset', 'N');
			
		//担当者検索場合
		} else {
			$("p.gesecond-error").remove();
			
			var personnelSearchVal = document.getElementById("personnelSearchVal").value;
			//半角数字判定
			if (personnelSearchVal !== "" && !ChkZenkakuAll(personnelSearchVal)){
				$("#personnelSearchVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">全角で入力してください。</p>');
			} else if(personnelSearchVal.length > 12) {
				$("#personnelSearchVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">全角12文字以内で入力してください。</p>');
			} else {
				var userName = $('#personnelSearchVal').val();
				popUpWindow(encodeURI(encodeURI("A026_02.do?mode=SEL&storeUserName=" + userName)),"1000","680",0,0,0,1,0,0,window.screenTop,window.screenLeft);
			}
		}
	});
	
	displayStoreUserMail();
});/*end script*/

function displayStoreUserMail(){
	var userMail = $('input[name="tantouInfo.userMail"]').val();
	var userMail2 = $('input[name="tantouInfo.userMail2"]').val();
	
	$('dd#userMail span').text(userMail);
	$('dd#userMail2 span').text(userMail2);

	if (userMail2 && trimSpace(userMail2) != '') {
		$('dd#userMail2').show();
	} else {
		$('dd#userMail2').hide();
	}
}

function toriChange(){
	if (document.getElementById("radioLease").checked) {
		document.forms["SampleRequestForm"].elements["kigyouInfo.typeSelect"].value = 1;
		document.forms["SampleRequestForm"].elements["kigyouInfo.typeSelectName"].value = 'リース';
	} 
	if (document.getElementById("radioLoan").checked) {
		document.forms["SampleRequestForm"].elements["kigyouInfo.typeSelect"].value = 2;
		document.forms["SampleRequestForm"].elements["kigyouInfo.typeSelectName"].value = 'ビジネスローン';
	}
}