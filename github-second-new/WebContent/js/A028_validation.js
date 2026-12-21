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
			
			if (document.forms["A026Form"].elements["a027vo01.typeSelect"].value == 1){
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

			//エラーの際の処理
			if($("p.gesecond-error").size() > 0){
					$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
					return false;
			}
			
			//エラーが無い際にformをサブミット
			else {
				if (document.forms["A026Form"].elements["a027vo01.typeSelect"].value == 1) {
					if (document.forms["A026Form"].elements["a027vo01.priceRadio"][0].checked) {
						// 月額リース料（税抜）
					    if (document.forms["A026Form"].elements["a027vo01.inputMoney"] != null 
					    	|| typeof(document.forms["A026Form"].elements["a027vo01.inputMoney"]) != 'undefined') {
					    	ketTak = document.forms["A026Form"].elements["a027vo01.inputMoney"].value;
					    	document.forms["A026Form"].elements["a027vo01.inputMoney"].value = numCommaDel(ketTak);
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
						if (document.forms["A026Form"].elements["a027vo01.inputMoney"] != null || typeof(document.forms["A026Form"].elements["a027vo01.inputMoney"]) != 'undefined') {
							knTak = document.forms["A026Form"].elements["a027vo01.inputMoney"].value;
							document.forms["A026Form"].elements["a027vo01.inputMoney"].value = numCommaDel(knTak);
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
				} else if (document.forms["A026Form"].elements["a027vo01.typeSelect"].value == 2) {
					// 物件価格合計（税抜）
					if (document.forms["A026Form"].elements["a027vo01.knTak"] != null || typeof(document.forms["A026Form"].elements["a027vo01.knTak"]) != 'undefined') {
						knTak = document.forms["A026Form"].elements["a027vo01.knTak"].value;
						document.forms["A026Form"].elements["a027vo01.knTak"].value = numCommaDel(knTak);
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
				document.forms["A026Form"].elements["mode"].value = 'NEX';
				loadingWrapper();
				document.forms["A026Form"].submit();
		
				$(window).unload(function(){
				$("#loading").remove();
			});
				
			}
		
		
	});/*end formValidate click function*/

	/* ============================== その他個別バリデーション ============================== */
// Del by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 Start	
	//住所検索
//	$(".searchAddress").click(function () {
//	
//		//郵便番号検索
//		var zipNumVal01 = document.getElementById("zipNumVal01").value;
//		var zipNumVal02 = document.getElementById("zipNumVal02").value;
//		
//		//エラー表示を削除
//		$("p.gesecond-error").remove();
//		$("body *").removeClass("gesecond-error");
//		
//		//郵便番号の前半角数字判定
//		//郵便番号の前3桁チェック
//		//郵便番号の前3桁は3桁以外
//		if ((zipNumVal01 == "" && zipNumVal02 != "") || (zipNumVal01 != "" && (!zipNumVal01.match(/^[0-9]+$/) || ($("#zipNumVal01").val().length != 3)))) {
//			$("#zipNumVal01,#zipNumVal02").addClass("gesecond-error").parent().append('<p class="gesecond-error">郵便番号前３桁に半角数字で入力してください。</p>');
//		} 
//		//郵便番号の後半角数字判定
//	 	//郵便番号の後4桁チェック
//		//郵便番号の後4桁は4桁以外
//		if (zipNumVal02 != "" && (!zipNumVal02.match(/^[0-9]+$/) || ($("#zipNumVal02").val().length != 4))) {
//			$("#zipNumVal01,#zipNumVal02").addClass("gesecond-error").parent().append('<p class="gesecond-error">郵便番号後４桁に半角数字で入力してください。</p>');
//		}
//		
//		//エラーの際の処理
//		if($("p.gesecond-error").size() > 0){
//				$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
//				return false;
//		}
//
//		var ua = navigator.userAgent.toLowerCase();
//		//IE、FIREFOX、CHROMEの場合
//		if (ua.match(/firefox/i) == "firefox" || ua.match(/msie/i) == "msie" || ua.match(/chrome/i) == "chrome") {
//			if (zipNumVal01 == "" && zipNumVal02 == "") {
//				popUpAddrList();
//			} else {
//				$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
//				$('#loading-wrapper').height($("body").height());
//				$('#loading-wrapper').width($("body").width());
//				setTimeout(function(){
//					document.forms["A026Form"].elements["mode"].value = 'SEL';
//					document.forms["A026Form"].submit();
//				}, 1000);
//				$(window).unload(function(){
//					$("#loading").remove();
//				});
//			}
//		}
//		//iPadの場合
//		else if (ua.match(/ipad/i) == "ipad") {
//			var src;
//			var zipno1 = document.forms["A026Form"].elements["a027vo01.sechizipNo1"].value;
//			var zipno2 = document.forms["A026Form"].elements["a027vo01.sechizipNo2"].value;
//			if (zipno1 == "" && zipno2 == "") {
//				src = "A027_02.do?mode=SELINI";
//			} else if (zipno1 != "") {
//				src = "A027_02.do?mode=SELINI&ankZip1=" + zipno1 + "&ankZip2=" + zipno2;
//			}
//			window.frames["jushoAreaFrame"].location = src + "&random=" +Math.random();
//			window.frames["jushoAreaFrame"].document.forms["A027_02Form"].elements["a027vo01.zipNo1"].value = zipno1;
//			window.frames["jushoAreaFrame"].document.forms["A027_02Form"].elements["a027vo01.zipNo2"].value = zipno2;
//			window.frames["jushoAreaFrame"].document.getElementById("selectPrefectural").value = "";
//			window.frames["jushoAreaFrame"].document.getElementById("selectMunicipality").value = "";
//			window.frames["jushoAreaFrame"].document.getElementById("buildingName").value = "";
//		}
//		//SAFARIの場合
//		else {
//			popUpAddrList();
//		}
//	});
// Del by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 End	
});/*end script*/
