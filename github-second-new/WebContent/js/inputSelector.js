jQuery(function($) {	

	/* ============================== WEB申込２ ============================== */
	
	//ページロード時の処理
	$(window).load(function () {
		
		//企業情報入力パネル初期化
		$('#gesecond-company-info-input-area').css({'display':'none'});
		
		//検索引用エリア　非表示
		hideQuotationArea();
		
		//お申込形態選択パネル 非表示
		$('#input-method-select-area').css({'display':'none'});
		//企業情報の入力選択方法選択ラジオボタン　非表示
		$('.gesecond-quotation-radio-group-01,.gesecond-quotation-radio-group-02').css({'display':'none'});
		
		keepScreen();
		
		if ($(".teikokuQuotation").val() == "引用") {
			$(".teikokuQuotation").unbind("click",resetTeikokuQuotation);
			$(".teikokuQuotation").bind("click",InyouTeikokuQuotation);
		} else {
			$(".teikokuQuotation").unbind("click",InyouTeikokuQuotation);
			$(".teikokuQuotation").bind("click",resetTeikokuQuotation);
		}
	});

	function keepScreen () {
		//取引種類
		if ($("#radioLease").attr("checked") == "checked") {
			$("#radioLease").parent().addClass("gesecond-checked");
			$("#radioLoan").parent().removeClass("gesecond-checked");
		} else if ($("#radioLoan").attr("checked") == "checked") {
			$("#radioLoan").parent().addClass("gesecond-checked");
			$("#radioLease").parent().removeClass("gesecond-checked");
			
			$("#radioGeGroup02").parent().addClass("gesecond-disabled");
		}
		
		//申込形態
		if ($("#radioNewGroup").attr("checked") == "checked") {
			$("#radioNewGroup").parent().addClass("gesecond-checked");
			$("#radioGeGroup01").parent().removeClass("gesecond-checked");
			$("#radioGeGroup02").parent().removeClass("gesecond-checked");
			
			//入力方法選択パネル表示
			$('#input-method-select-area').slideDown();
			//取引種類ラジオボタン１表示（２は非表示）
			$('.gesecond-quotation-radio-group-01').css({'display':'block'});
			$('.gesecond-quotation-radio-group-02').css({'display':'none'});
		}
		else if ($("#radioGeGroup01").attr("checked") == "checked") {
			$("#radioNewGroup").parent().removeClass("gesecond-checked");
			$("#radioGeGroup01").parent().addClass("gesecond-checked");
			$("#radioGeGroup02").parent().removeClass("gesecond-checked");
			
			//入力方法選択パネル表示
			$('#input-method-select-area').slideDown();
			//取引種類ラジオボタン１表示（２は非表示）
			$('.gesecond-quotation-radio-group-01').css({'display':'none'});
			$('.gesecond-quotation-radio-group-02').css({'display':'block'});
		}
		else if ($("#radioGeGroup02").attr("checked") == "checked") {
			$("#radioNewGroup").parent().removeClass("gesecond-checked");
			$("#radioGeGroup01").parent().removeClass("gesecond-checked");
			$("#radioGeGroup02").parent().addClass("gesecond-checked");
			
			//入力方法選択パネル表示
			$('#input-method-select-area').slideDown();
			//取引種類ラジオボタン１表示（２は非表示）
			$('.gesecond-quotation-radio-group-01').css({'display':'none'});
			$('.gesecond-quotation-radio-group-02').css({'display':'block'});
		}
		//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
		$("#radioHoujinKensaku01").parent().removeClass("gesecond-checked");
		$('.houjin-Kensaku-area').css({'display':'none'});
		//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END
		//入力方法
		if ($("#radioNewAll").attr("checked") == "checked") {
			$("#radioNewAll").parent().addClass("gesecond-checked");
			$("#radioTeikokuQuotation01").parent().removeClass("gesecond-checked");
			$("#radioTeikokuQuotation02").parent().removeClass("gesecond-checked");
			$("#radioHhistory01").parent().removeClass("gesecond-checked");
			$("#radioHhistory02").parent().removeClass("gesecond-checked");
			//企業情報入力パネル表示
			$('#gesecond-company-info-input-area').slideDown();
			//企業呼称セレクトボックス・前表記・後表記インプット　入力可能に
			$('.gesecond-select-company-name').removeAttr("disabled").closest("label").removeClass("gesecond-disabled");
			//以下住所 入力エリアを入力可能に
			$('.gesecond-company-address').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
			//住所カナ 入力エリア　表示	
			$('.gesecond-company-address-kana').css({'display':'block'});
			//電話番号から住所を検索ボタン　表示
			$('.searchFromTel').css({'display':'block'});
			//郵便番号検索・郵便番号入力エリア　表示
			$('.gesecond-zip-number,.gesecond-zip-number-search').css({'display':'block'});
			$('.gesecond-zip-number input').addClass("validate");
			
			//契約法人名 入力エリア　を入力可能に
			$('#contractCompanyName').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
			//契約法人名(フリガナ) 入力エリア　を入力可能に
			$('#contractCompanyNameKana').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
			//企業情報入力パネル表示監視変数変更
			inputState = 1;
		}
		else if ($("#radioTeikokuQuotation01").attr("checked") == "checked" || $("#radioTeikokuQuotation02").attr("checked") == "checked") {
			if ($("#radioNewGroup").attr("checked") == "checked") {
				$("#radioNewAll").parent().removeClass("gesecond-checked");
				$("#radioTeikokuQuotation01").parent().addClass("gesecond-checked");
				$("#radioTeikokuQuotation02").parent().removeClass("gesecond-checked");
				$("#radioHhistory01").parent().removeClass("gesecond-checked");
				$("#radioHhistory02").parent().removeClass("gesecond-checked");
				$("#radioHhistory03").parent().removeClass("gesecond-checked");
			} else if ($("#radioGeGroup01").attr("checked") == "checked" || $("#radioGeGroup02").attr("checked") == "checked") {
				$("#radioNewAll").parent().removeClass("gesecond-checked");
				$("#radioTeikokuQuotation01").parent().removeClass("gesecond-checked");
				$("#radioTeikokuQuotation02").parent().addClass("gesecond-checked");
				$("#radioHhistory01").parent().removeClass("gesecond-checked");
				$("#radioHhistory02").parent().removeClass("gesecond-checked");
				$("#radioHhistory03").parent().removeClass("gesecond-checked");
			}
			
			//番地のコメントが表示
			$('#gesecond-banchi-Comment').css({'display':'block'});
			//TDB引用のコメントが表示
			$('#gesecond-tdb-info').css({'display':'block'});
		
			//既契約検索引用エリア　非表示
			$('.gesecond-history-quotation-area').css({'display':'none'});
			//帝国データバンク検索引用エリア　表示
			$('.teikoku-quotation-area').css({'display':'block'});
			if($("#errFlag").val() == "0"){
				if ($("#contractCompanyName").val() == "") {
					$(".teikokuQuotation").val("引用");
				} else {
					$(".teikokuQuotation").val("リセット");
				}
				if ($("#selectCompanyName").val() == 0) {
					$(".teikokuQuotation").val("引用");
				}
				//サーバー端チェックして、エラーがない場合
				if ($(".teikokuQuotation").val() == "引用") {
					$('#teikokuQuotationVal').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
					if ($("#alertTDBmsg").val() == 1) {
						$("#teikokuQuotationVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">選択された企業は引用できません、<br/>TDB企業サーチ画面の「TDB会社情報」欄に、【<img src="images/button_compInfo.gif" alt="">（会社情報）】がある場合のみ引用いただけます。</p>');
					} else if($("#alertTDBmsg").val() == 2) {
						$("#teikokuQuotationVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">選択された企業は個人事業者様ですので、<br/>個人情報の利用・収集・提供に関する承諾書を取得頂き、FAXにてお申込みをお願いいたします。</p>');
					}
					//企業情報入力パネル非表示
					$('#gesecond-company-info-input-area').slideUp();
				} else {
					$("#teikokuQuotationVal").attr("readonly","readonly").attr('tabindex','-1');
					$("#teikokuQuotationVal").addClass("gesecond-disabled");
					//企業情報入力パネル表示
					$('#gesecond-company-info-input-area').slideDown();
				}
			}else{
				//サーバー端チェックして、エラーがある場合
				$("#teikokuQuotationVal").attr("readonly","readonly").attr('tabindex','-1');
				$("#teikokuQuotationVal").addClass("gesecond-disabled");
				$("#span_teikokuQuotation").html('<input type="button" id="tdbResetId" value="リセット" class="teikokuQuotation gesecond-button"/>');
				$('#gesecond-company-info-input-area').slideDown();
			}

			//企業情報入力パネル初期化＆入力制限
			restrictCompanyInfoPanel();
			
			//企業情報入力パネル表示監視変数変更
			inputState = 0;
		}
		else if ($("#radioHhistory01").attr("checked") == "checked") {
			$("#radioNewAll").parent().removeClass("gesecond-checked");
			$("#radioTeikokuQuotation01").parent().removeClass("gesecond-checked");
			$("#radioTeikokuQuotation02").parent().removeClass("gesecond-checked");
			$("#radioHhistory01").parent().addClass("gesecond-checked");
			$("#radioHhistory02").parent().removeClass("gesecond-checked");
			$("#radioHhistory03").parent().removeClass("gesecond-checked");
			//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
			$("#radioHoujinKensaku01").parent().removeClass("gesecond-checked");
			$('.houjin-Kensaku-area').css({'display':'none'});
			//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END
			//帝国データバンク検索引用エリア　非表示
			$('.teikoku-quotation-area').css({'display':'none'});
			//既契約検索引用エリア　表示
			$('.gesecond-history-quotation-area').css({'display':'block'});
			$('.gesecond-contractor-name').text('契約者名ｶﾅ');
			$("#contractorNameVal").attr("maxlength", 30);
			$("#contractorNameVal").bind("blur",mosikomisyaKana);
			if (($("#mode").val() == "CPY" || $("#mode").val() == "SEL" || $("#mode").val() == "INI") && refresh != "7") {
				if ($("#radioHhistory01").parent().hasClass("gesecond-checked")
					&& $("#selectCompanyName").val() == "0" 
					&& $("#contractCompanyName").val() == ""
					&& $("#contractCompanyNameKana").val() == ""
					&& $("#mainTelVal01").val() == ""
					&& $("#mainTelVal02").val() == ""
					&& $("#mainTelVal03").val() == ""
					&& $("#P_keiJuSho_N1").val() == ""
					&& $("#P_keiJuSho1").val() == ""
					&& $("#keiJuSho_N2").val() == ""
					&& $("#keiJuSho2").val() == "") {
				} else {
					//企業情報入力パネル表示
					$('#gesecond-company-info-input-area').slideDown();
					//契約法人名
					$('#contractCompanyName').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
					//契約法人名(フリガナ) 入力エリア　disableにしinputにclass gesecond-disabledを付与
					$('#contractCompanyNameKana').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
					//電話番号 入力エリア　disableにしinputにclass gesecond-disabledを付与
					$('#mainTelVal01').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
					$('#mainTelVal02').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
					$('#mainTelVal03').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
					//郵便番号検索・郵便番号入力エリア　非表示
					//$('.gesecond-zip-number-search,.gesecond-zip-number').css({'display':'none'});
					// 郵便番号検索・郵便番号入力メッセージ　非表示
					$('small#gesecond-zip-message1,small#gesecond-zip-message2,small#gesecond-zip-message3').css({'display':'none'});
					$("#gesecond-company-info-input-area p.gesecond-error").remove();
					$("#gesecond-company-info-input-area *").removeClass("gesecond-error");
					$(".chkzenkaku").blur();
					$(".chkzenkakukana").blur();
				}
			} else {
					//企業情報入力パネル表示
					$('#gesecond-company-info-input-area').slideDown();
					//契約法人名
					$('#contractCompanyName').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
					//契約法人名(フリガナ) 入力エリア　disableにしinputにclass gesecond-disabledを付与
					$('#contractCompanyNameKana').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
					//電話番号 入力エリア　disableにしinputにclass gesecond-disabledを付与
					$('#mainTelVal01').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
					$('#mainTelVal02').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
					$('#mainTelVal03').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");

					// 郵便番号検索・郵便番号入力メッセージ　非表示
					$('small#gesecond-zip-message1,small#gesecond-zip-message2,small#gesecond-zip-message3').css({'display':'none'});
					$(".chkzenkaku").blur();
					$(".chkzenkakukana").blur();
			}
			
			//企業情報入力パネル表示監視変数変更
			inputState = 1;
		}
		else if ($("#radioHhistory02").attr("checked") == "checked" || $("#radioHhistory03").attr("checked") == "checked") {
			$("#radioNewAll").parent().removeClass("gesecond-checked");
			$("#radioTeikokuQuotation01").parent().removeClass("gesecond-checked");
			$("#radioTeikokuQuotation02").parent().removeClass("gesecond-checked");
			$("#radioHhistory01").parent().removeClass("gesecond-checked");
			if ($("#radioNewGroup").parent().hasClass("gesecond-checked")) {
				$("#radioHhistory02").parent().addClass("gesecond-checked");
			} else {
				$("#radioHhistory03").parent().addClass("gesecond-checked");
			}
			//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
			$("#radioHoujinKensaku01").parent().removeClass("gesecond-checked");
			$('.houjin-Kensaku-area').css({'display':'none'});
			//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END
			//帝国データバンク検索引用エリア　非表示
			$('.teikoku-quotation-area').css({'display':'none'});
			//既契約検索引用エリア　表示
			$('.gesecond-history-quotation-area').css({'display':'block'});
			$('.gesecond-contractor-name').text('申込者名ｶﾅ');
			$("#contractorNameVal").attr("maxlength", 60);
			$("#contractorNameVal").bind("blur",mosikomisyaKana);
			if ($("#mode").val() == "INI" || $("#mode").val() == "NEX" || $("#mode").val() == "BAK") {
				if (($("#radioHhistory02").parent().hasClass("gesecond-checked") || $("#radioHhistory03").parent().hasClass("gesecond-checked"))
					&& $("#selectCompanyName").val() == "0" 
					&& $("#contractCompanyName").val() == ""
					&& $("#contractCompanyNameKana").val() == ""
					&& $("#mainTelVal01").val() == ""
					&& $("#mainTelVal02").val() == ""
					&& $("#mainTelVal03").val() == ""
					&& $("#P_keiJuSho_N1").val() == ""
					&& $("#P_keiJuSho1").val() == ""
					&& $("#keiJuSho_N2").val() == ""
					&& $("#keiJuSho2").val() == "") {
				} else {
					//企業情報入力パネル表示
					$('#gesecond-company-info-input-area').slideDown();
					//契約法人名
					$('#contractCompanyName').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
					//契約法人名(フリガナ) 入力エリア　disableにしinputにclass gesecond-disabledを付与
					$('#contractCompanyNameKana').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
					//電話番号 入力エリア　disableにしinputにclass gesecond-disabledを付与
					$('#mainTelVal01').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
					$('#mainTelVal02').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
					$('#mainTelVal03').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
					//郵便番号検索・郵便番号入力エリア　非表示
					//$('.gesecond-zip-number-search,.gesecond-zip-number').css({'display':'none'});
					// 郵便番号検索・郵便番号入力メッセージ　非表示
					$('small#gesecond-zip-message1,small#gesecond-zip-message2,small#gesecond-zip-message3').css({'display':'none'});
					$(".chkzenkaku").blur();
					$(".chkzenkakukana").blur();
				}
			} else {
					//企業情報入力パネル表示
					$('#gesecond-company-info-input-area').slideDown();
					//契約法人名
					$('#contractCompanyName').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
					//契約法人名(フリガナ) 入力エリア　disableにしinputにclass gesecond-disabledを付与
					$('#contractCompanyNameKana').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
					//電話番号 入力エリア　disableにしinputにclass gesecond-disabledを付与
					$('#mainTelVal01').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
					$('#mainTelVal02').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
					$('#mainTelVal03').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");

					// 郵便番号検索・郵便番号入力メッセージ　非表示
					$('small#gesecond-zip-message1,small#gesecond-zip-message2,small#gesecond-zip-message3').css({'display':'none'});
					$("#gesecond-company-info-input-area p.gesecond-error").remove();
					$("#gesecond-company-info-input-area *").removeClass("gesecond-error");
					$(".chkzenkaku").blur();
					$(".chkzenkakukana").blur();
			}
			
			
			//企業情報入力パネル表示監視変数変更
			inputState = 0;

		//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
		} else if ($("#radioHoujinKensaku01").attr("checked") == "checked") {

			if ($("#radioNewGroup").attr("checked") == "checked") {
				$("#radioNewAll").parent().removeClass("gesecond-checked");
				$("#radioTeikokuQuotation02").parent().removeClass("gesecond-checked");
				$("#radioHhistory01").parent().removeClass("gesecond-checked");
				$("#radioHhistory02").parent().removeClass("gesecond-checked");
				$("#radioHhistory03").parent().removeClass("gesecond-checked");
				//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
				$("#radioHoujinKensaku01").parent().addClass("gesecond-checked");
				$('.teikoku-quotation-area').css({'display':'none'});
				$('.houjin-Kensaku-area').css({'display':'block'});
				//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END
			} 
			if ($("#mode").val() == "INI" || $("#mode").val() == "NEX" || $("#mode").val() == "BAK") {
				if (($("#radioHoujinKensaku01").parent().hasClass("gesecond-checked"))
					&& $("#selectCompanyName").val() == "0" 
					&& $("#contractCompanyName").val() == ""
					&& $("#contractCompanyNameKana").val() == ""
					&& $("#mainTelVal01").val() == ""
					&& $("#mainTelVal02").val() == ""
					&& $("#mainTelVal03").val() == ""
					&& $("#P_keiJuSho_N1").val() == ""
					&& $("#P_keiJuSho1").val() == ""
					&& $("#keiJuSho_N2").val() == ""
					&& $("#keiJuSho2").val() == "") {
				} else {
					//企業情報入力パネル表示
					restrictHojinCompanyInfoPanel();
					// 郵便番号検索・郵便番号入力メッセージ　非表示
					//$('small#gesecond-zip-message1,small#gesecond-zip-message2,small#gesecond-zip-message3').css({'display':'none'});
					$(".chkzenkaku").blur();
					$(".chkzenkakukana").blur();
				}
			} else {
					//企業情報入力パネル表示
					restrictHojinCompanyInfoPanel();

					// 郵便番号検索・郵便番号入力メッセージ　非表示
					$('small#gesecond-zip-message1,small#gesecond-zip-message2,small#gesecond-zip-message3').css({'display':'inline'});
					$("#gesecond-company-info-input-area p.gesecond-error").remove();
					$("#gesecond-company-info-input-area *").removeClass("gesecond-error");
					$(".chkzenkaku").blur();
					$(".chkzenkakukana").blur();
			}
			//企業情報入力パネル表示監視変数変更
			inputState = 0;
		}
		//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END

		//表記
		if ($("#radioCompanyNotation01").attr("checked") == "checked") {
			$("#radioCompanyNotation01").parent().addClass("gesecond-checked");
			$("#radioCompanyNotation02").parent().removeClass("gesecond-checked");
			$("#radioCompanyNotation01").parent().removeClass("gesecond-disabled");
		}
		else if ($("#radioCompanyNotation02").attr("checked") == "checked") {
			$("#radioCompanyNotation02").parent().addClass("gesecond-checked");
			$("#radioCompanyNotation01").parent().removeClass("gesecond-checked");
			$("#radioCompanyNotation02").parent().removeClass("gesecond-disabled");
		}
	
	}

	//企業情報入力パネル初期化function
	function initCompanyInfoPanel() {
		//企業情報入力パネル 非表示
		$('#gesecond-company-info-input-area').slideUp();
		//値をリセット
		$('#gesecond-company-info-input-area input[type="text"]').val('');
		//企業情報入力パネル初期化＆入力制限
		restrictCompanyInfoPanel();
		$("#gesecond-company-info-input-area p.gesecond-error").remove();
		$("#gesecond-company-info-input-area *").removeClass("gesecond-error");
	};
	
	
	//企業情報入力パネル入力制限function
	function restrictCompanyInfoPanel() {
		//企業呼称セレクトボックス・前表記・後表記インプットを　disableにしlabalに.gesecond-disabledをつける
		$('select.gesecond-select-company-name').attr("disabled", "disabled").closest("label").addClass("gesecond-disabled");
		$('input.gesecond-select-company-name').attr("readonly", "readonly").attr('tabindex','-1').closest("label").addClass("gesecond-disabled");
		
		//契約法人名 入力エリア　disableにしinputにclass gesecond-disabledを付与
		$('#contractCompanyName').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
		//契約法人名(フリガナ) 入力エリア　disableにしinputにclass gesecond-disabledを付与
		$('#contractCompanyNameKana').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");

		//郵便番号検索・郵便番号入力エリア　非表示
		$('.gesecond-zip-number-search,.gesecond-zip-number').css({'display':'none'});
	
		//以下住所 入力エリア　disableにしinputにclass gesecond-disabledを付与
		$('.gesecond-company-address').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
		//住所カナ 入力エリア　非表示
		$('.gesecond-company-address-kana').css({'display':'none'});
		$(".chkzenkaku").blur();
		$(".chkzenkakukana").blur();
	};
	

	//検索引用エリア　非表示function
	function hideQuotationArea() {
		//帝国データバンク検索引用エリア　非表示
		$('li.teikoku-quotation-area').css({'display':'none'});
		//既契約検索引用エリア　非表示
		$('li.gesecond-history-quotation-area').css({'display':'none'});
		//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
		//法人情報引用エリア　非表示
		$('.houjin-Kensaku-area').css({'display':'none'});
		//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END
	};
	
	
	//入力方法 ラジオボタングループ リセットfunction
	function resetQuotationRadioGroup() {
		//class　gesecond-checkedを削除
		$('.gesecond-quotation-radio-group-01 label,.gesecond-quotation-radio-group-02 label').removeClass("gesecond-checked");
		//チェックを解除
		$('.gesecond-quotation-radio-group-01 input:radio,.gesecond-quotation-radio-group-02 input:radio').attr("checked",false);
		$('#mainTelVal01').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
		$('#mainTelVal02').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
		$('#mainTelVal03').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
		$('#keiJuSho2').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
	};
	

	/*===============================================================================================================*/
	
	
	
	// 企業情報入力パネル監視用変数 0は非表示状態　1は表示状態
	inputState = 0;


	
	//===新たにご契約のお客様 （新規）チェック時
	$('label.gesecond-input-new-group').click(function() {
			// 画面APL値クリア
			aplClear();
			//チェックされていたら何も実行しない
			if ($(this).hasClass("gesecond-checked") || $(this).hasClass("gesecond-disabled")) {
     			return false;
     		}										   
			// 企業情報入力パネルが非表示だったらパネルを表示
			else if (inputState == 0) {
				//お申込形態選択パネル表示
				$('#input-method-select-area').slideDown();
				//取引種類ラジオボタン１表示（２は非表示）
				$('.gesecond-quotation-radio-group-01').css({'display':'block'});
				$('.gesecond-quotation-radio-group-02').css({'display':'none'});
				
				//「契約者名」ラベルを「契約者名」設定（「申込者名ｶﾅ」になっていた場合の対応）
				$('.gesecond-contractor-name').text('契約者名ｶﾅ');
				$("#contractorNameVal").attr("maxlength", 30);
				$("#contractorNameVal").bind("blur",mosikomisyaKana);
				
				if ($("#radioTeikokuQuotation02").parent().hasClass("gesecond-checked")) {
					//取引種類 ラジオボタングループ　リセット
					resetQuotationRadioGroup();
					$("#radioTeikokuQuotation01").parent().addClass("gesecond-checked");
				}
				else if ($("#radioHhistory03").parent().hasClass("gesecond-checked")) {
					//取引種類 ラジオボタングループ　リセット
					resetQuotationRadioGroup();
					$("#radioHhistory02").parent().addClass("gesecond-checked");
					$('.gesecond-contractor-name').text('申込者名ｶﾅ');
					$("#contractorNameVal").attr("maxlength", 60);
					$("#contractorNameVal").bind("blur",mosikomisyaKana);

					$('#mainTelVal01').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
					$('#mainTelVal02').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
					$('#mainTelVal03').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
				}
				//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
				else if ($("#radioHoujinKensaku01").parent().hasClass("gesecond-checked")) {
					//取引種類 ラジオボタングループ　リセット
					resetQuotationRadioGroup();
					$("#radioHoujinKensaku01").parent().addClass("gesecond-checked");
					if( ""!=$("#dunsNo").val()){
						//代表電話番号
						if("1"==$('#isInputTelFromTSRSearch').val()){
							$('#mainTelVal01').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
							$('#mainTelVal02').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
							$('#mainTelVal03').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
						} else if(""==$('#isInputTelFromTSRSearch').val()){
							$('#mainTelVal01').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
							$('#mainTelVal02').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
							$('#mainTelVal03').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
						}
						$('#keiJuSho2').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
					} else {
						$('#keiJuSho2').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
					}

				}
				//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END
				else {
					//取引種類 ラジオボタングループ　リセット
					resetQuotationRadioGroup();
					//検索引用エリア　非表示
					hideQuotationArea();
					//企業情報入力パネル 非表示 リセット
					initCompanyInfoPanel();
				}

				//ラベルのクラスをgesecond-checkedに変更
				$(this).parent().parent().parent().parent().parent().each(function() {
					$('label',this).removeClass('gesecond-checked');
				});
				$(this).addClass('gesecond-checked');
				
				return false;
			}
			// 企業情報入力パネルが表示中だったらconfirmで実行可否を選択
			else if (inputState == 1) {
				var answer = confirm("お申込形態が変更されました。画面入力内容をクリアしてよろしいですか？");
				//OKの場合実行
				if (answer){
					$("#teikokuQuotationVal").removeAttr("readonly").removeAttr("tabindex");
					$("#teikokuQuotationVal").removeClass("gesecond-disabled");
					$("#span_teikokuQuotation").html('<input class="teikokuQuotation gesecond-button" id="tdbInYouId" type="button" value="引用">');
					$(".teikokuQuotation").unbind("click",resetTeikokuQuotation);
					$(".teikokuQuotation").bind("click",InyouTeikokuQuotation);
					$("#radioCompanyNotation01").parent().addClass("gesecond-disabled");
					$("#radioCompanyNotation02").parent().addClass("gesecond-disabled");
					$("#radioCompanyNotation01").parent().removeClass("gesecond-checked");
					$("#radioCompanyNotation02").parent().removeClass("gesecond-checked");
					resetAllInPage();
					//お申込形態選択パネル表示
					$('#input-method-select-area').slideDown();
					//取引種類ラジオボタン１表示（２は非表示）
					$('.gesecond-quotation-radio-group-01').css({'display':'block'});
					$('.gesecond-quotation-radio-group-02').css({'display':'none'});
					
					//取引種類 ラジオボタングループ　リセット
					resetQuotationRadioGroup();
					//検索引用エリア　非表示
					hideQuotationArea();
					//企業情報入力パネル 非表示 リセット
					initCompanyInfoPanel();
					//ラベルのクラスをgesecond-checkedに変更
					$(this).parent().parent().parent().parent().parent().each(function() {
					$('label',this).removeClass('gesecond-checked');
					});
					$(this).addClass('gesecond-checked');
					inputState = 0;
					
					$("p.gesecond-error").remove();
					$("body *").removeClass("gesecond-error");
					return false;
				}
				//キャンセルの場合実行しない
				else{
					return false;
				}
     		}
	});
	
	
	
	//===すでに契約のあるお客様 （当社契約先増設or当社契約先入替）チェック時
	$('.gesecond-input-ge-group').click(function() {
		// ADD BY ShanYi FOR AMLプロセス 20170204 start
		$("#ankwebmouniuHidden").val("0");
		// ADD BY ShanYi FOR AMLプロセス 20170204 end
			// 画面APL値クリア
			aplClear();
			if ($(this).hasClass("gesecond-checked") || $(this).hasClass("gesecond-disabled")) {
     			return false;
     		}
     		else if ($("#radioTeikokuQuotation02").parent().hasClass("gesecond-checked") || $("#radioHhistory01").parent().hasClass("gesecond-checked") || $("#radioHhistory03").parent().hasClass("gesecond-checked")) {
     			if ($("#radioHhistory03").parent().hasClass("gesecond-checked")) {
     				$('.gesecond-contractor-name').text('申込者名ｶﾅ');
     				$("#contractorNameVal").attr("maxlength", 60);
					$("#contractorNameVal").bind("blur",mosikomisyaKana);
     			}
     			if ($(this).attr("for") == "radioGeGroup01") {
     				removeLabelCheckedClassForMosiKomi();
     				$(this).addClass("gesecond-checked");
     			}
     			else if ($(this).attr("for") == "radioGeGroup02") {
     				removeLabelCheckedClassForMosiKomi();
     				$(this).addClass("gesecond-checked");
     			}

     			return false;
     		}								 
			// 企業情報入力パネルが非表示だったらパネルを表示
			else if (inputState == 0) {								 
				//お申込形態選択パネル表示
				$('#input-method-select-area').slideDown();
				//取引種類ラジオボタン２表示（１は非表示）
				$('.gesecond-quotation-radio-group-02').css({'display':'block'});
				$('.gesecond-quotation-radio-group-01').css({'display':'none'});
		
				//「契約者名」ラベルを「契約者名」設定（「申込者名ｶﾅ」になっていた場合の対応）
				$('.gesecond-contractor-name').text('契約者名ｶﾅ');
				$("#contractorNameVal").attr("maxlength", 30);
				$("#contractorNameVal").bind("blur",mosikomisyaKana);
				
				if ($("#radioTeikokuQuotation01").parent().hasClass("gesecond-checked")) {
					//取引種類 ラジオボタングループ　リセット
					resetQuotationRadioGroup();
					$("#radioTeikokuQuotation02").parent().addClass("gesecond-checked");
				}
				else if ($("#radioHhistory02").parent().hasClass("gesecond-checked")) {
					//取引種類 ラジオボタングループ　リセット
					resetQuotationRadioGroup();
					$("#radioHhistory03").parent().addClass("gesecond-checked");
					$('.gesecond-contractor-name').text('申込者名ｶﾅ');
					$("#contractorNameVal").attr("maxlength", 60);
					$("#contractorNameVal").bind("blur",mosikomisyaKana);
					$('#mainTelVal01').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
					$('#mainTelVal02').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
					$('#mainTelVal03').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
				}
				else {
					//取引種類 ラジオボタングループ　リセット
					resetQuotationRadioGroup();
				
					//検索引用エリア　非表示
					hideQuotationArea();
					
					//企業情報入力パネル 非表示 リセット
					initCompanyInfoPanel();
				}
				
				//ラベルのクラスをgesecond-checkedに変更
				$(this).parent().parent().parent().parent().parent().each(function() {
					$('label',this).removeClass('gesecond-checked');
				});
				$(this).addClass('gesecond-checked');

				
				return false;
			}
			// 企業情報入力パネルが表示中だったらconfirmで実行可否を選択
			else if (inputState == 1) {
				var answer = confirm("お申込形態が変更されました。画面入力内容をクリアしてよろしいですか？");
				//OKの場合実行
				if (answer){
					$("#teikokuQuotationVal").removeAttr("readonly").removeAttr("tabindex");
					$("#teikokuQuotationVal").removeClass("gesecond-disabled");
					$("#span_teikokuQuotation").html('<input class="teikokuQuotation gesecond-button" id="tdbInYouId" type="button" value="引用">');
					$(".teikokuQuotation").unbind("click",resetTeikokuQuotation);
					$(".teikokuQuotation").bind("click",InyouTeikokuQuotation);
					$("#radioCompanyNotation01").parent().addClass("gesecond-disabled");
					$("#radioCompanyNotation02").parent().addClass("gesecond-disabled");
					$("#radioCompanyNotation01").parent().removeClass("gesecond-checked");
					$("#radioCompanyNotation02").parent().removeClass("gesecond-checked");
					resetAllInPage();
					//お申込形態選択パネル表示
					$('#input-method-select-area').slideDown();
					//取引種類ラジオボタン２表示（１は非表示）
					$('.gesecond-quotation-radio-group-02').css({'display':'block'});
					$('.gesecond-quotation-radio-group-01').css({'display':'none'});
	
		
					//取引種類 ラジオボタングループ　リセット
					resetQuotationRadioGroup();
					//検索引用エリア　非表示
					hideQuotationArea();
		
					initCompanyInfoPanel();
					
					//ラベルのクラスをgesecond-checkedに変更
					$(this).parent().parent().parent().parent().parent().each(function() {
					$('label',this).removeClass('gesecond-checked');
					});
					$(this).addClass('gesecond-checked');
					//「契約者名」ラベルを「契約者名」設定（「申込者名ｶﾅ」になっていた場合の対応）
					$('.gesecond-contractor-name').text('契約者名ｶﾅ');
					$("#contractorNameVal").attr("maxlength", 30);
					$("#contractorNameVal").bind("blur",mosikomisyaKana);

					// 企業情報入力パネル表示状態フラグ
					inputState = 0;
					$("p.gesecond-error").remove();
					$("body *").removeClass("gesecond-error");
					return false;
				}
				//キャンセルの場合実行しない
				else{
					return false;
				}
     		}
			
	});
	
	/*===============================================================================================================*/
	//===帝国データバンク引用 チェック時
	$('.gesecond-teikoku-quotation').click(function() {
			// 画面APL値クリア
			aplClear();
			if ($(this).hasClass("gesecond-checked")) {
     			return false;
     		} 
			else if ($("#selectCompanyName").val() != "0" 
     			|| $("#contractCompanyName").val() != ""
     			|| $("#contractCompanyNameKana").val() != ""
     			|| $("#mainTelVal01").val() != ""
     			|| $("#mainTelVal02").val() != ""
     			|| $("#mainTelVal03").val() != ""
     			|| $("#zipNumVal01").val() != ""
     			|| $("#zipNumVal02").val() != ""
     			|| $("#keiJuSho_N1").val() != ""
     			|| $("#keiJuSho_N2").val() != ""
     			|| $("#keiJuSho_N3").val() != ""
     			|| $("#keiJuSho1").val() != ""
     			|| $("#keiJuSho2").val() != ""
     			|| $("#keiJuSho3").val() != ""
     			|| $("#teikokuSearchVal").val() != ""
     			|| $("#teikokuQuotationVal").val() != ""
     			|| $("#radioCompanyNotation02").parent().hasClass("gesecond-checked")
     			|| $("#contractorNameVal").val() != ""
     			|| $("#contractorTelVal01").val() != ""
     			|| $("#contractorTelVal02").val() != ""
     			|| $("#contractorTelVal03").val() != "") {
				if (confirm("入力方法が変更されました。画面入力内容をクリアしてよろしいですか？")) {
					$("#teikokuQuotationVal").removeAttr("readonly").removeAttr("tabindex");
					$("#teikokuQuotationVal").removeClass("gesecond-disabled");
					$("#span_teikokuQuotation").html('<input class="teikokuQuotation gesecond-button" id="tdbInYouId" type="button" value="引用">');
					$(".teikokuQuotation").unbind("click",resetTeikokuQuotation);
					$(".teikokuQuotation").bind("click",InyouTeikokuQuotation);
					$("#radioCompanyNotation01").parent().addClass("gesecond-disabled");
					$("#radioCompanyNotation02").parent().addClass("gesecond-disabled");
					$("#radioCompanyNotation01").parent().removeClass("gesecond-checked");
					$("#radioCompanyNotation02").parent().removeClass("gesecond-checked");
					resetAllInPage();
				
					resetQuotationRadioGroup();
					
					$("#" + $(this).attr("for")).parent().addClass("gesecond-checked");
				
					//既契約検索引用エリア　非表示
					$('.gesecond-history-quotation-area').css({'display':'none'});
					//帝国データバンク検索引用エリア　表示
					$('.teikoku-quotation-area').css({'display':'block'});
					
					//企業情報入力パネル非表示
					$('#gesecond-company-info-input-area').slideUp();
					//企業情報入力パネル初期化＆入力制限
					restrictCompanyInfoPanel();
					$("#gesecond-company-info-input-area p.gesecond-error").remove();
					$("#gesecond-company-info-input-area *").removeClass("gesecond-error");
					//企業情報入力パネル表示監視変数変更
					inputState = 0;
					$("p.gesecond-error").remove();
					$("body *").removeClass("gesecond-error");
				}
     		}
     		else {
				resetQuotationRadioGroup();
				
				$("#" + $(this).attr("for")).parent().addClass("gesecond-checked");
			
				//既契約検索引用エリア　非表示
				$('.gesecond-history-quotation-area').css({'display':'none'});
				//帝国データバンク検索引用エリア　表示
				$('.teikoku-quotation-area').css({'display':'block'});
				
				//企業情報入力パネル非表示
				$('#gesecond-company-info-input-area').slideUp();
				//企業情報入力パネル初期化＆入力制限
				restrictCompanyInfoPanel();
				$("#gesecond-company-info-input-area p.gesecond-error").remove();
				$("#gesecond-company-info-input-area *").removeClass("gesecond-error");
				//企業情報入力パネル表示監視変数変更
				inputState = 0;
				$("p.gesecond-error").remove();
				$("body *").removeClass("gesecond-error");
				//番地のコメントが表示
				$('#gesecond-banchi-Comment').css({'display':'block'});
				//TDB引用のコメントが表示
				$('#gesecond-tdb-info').css({'display':'block'});
			}
			return false;
	});
	
	
	
	
	//===既契約引用 チェック時
	$('.gesecond-input-history01').click(function() {
			// 画面APL値クリア
			aplClear();
			//番地のコメントが非表示
			$('#gesecond-banchi-Comment').css({'display':'none'});
			//TDB引用のコメントが非表示
			$('#gesecond-tdb-info').css({'display':'none'});
			if ($(this).hasClass("gesecond-checked")) {
     			return false;
     		} 
			else if ($("#selectCompanyName").val() != "0" 
     			|| $("#contractCompanyName").val() != ""
     			|| $("#contractCompanyNameKana").val() != ""
     			|| $("#mainTelVal01").val() != ""
     			|| $("#mainTelVal02").val() != ""
     			|| $("#mainTelVal03").val() != ""
     			|| $("#zipNumVal01").val() != ""
     			|| $("#zipNumVal02").val() != ""
     			|| $("#keiJuSho_N1").val() != ""
     			|| $("#keiJuSho_N2").val() != ""
     			|| $("#keiJuSho_N3").val() != ""
     			|| $("#keiJuSho1").val() != ""
     			|| $("#keiJuSho2").val() != ""
     			|| $("#keiJuSho3").val() != ""
     			|| $("#teikokuSearchVal").val() != ""
     			|| $("#teikokuQuotationVal").val() != ""
     			|| $("#radioCompanyNotation02").parent().hasClass("gesecond-checked")
     			|| $("#contractorNameVal").val() != ""
     			|| $("#contractorTelVal01").val() != ""
     			|| $("#contractorTelVal02").val() != ""
     			|| $("#contractorTelVal03").val() != ""

         		//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
     			|| $("#hojinNameVal").val() != ""
     			|| $("#selectPrefectural").val() != ""
     			|| $("#houjinJyouhouTelVal01").val() != ""
     			|| $("#houjinJyouhouTelVal02").val() != ""
     			|| $("#houjinJyouhouTelVal03").val() != "") {
				//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END

     			if (confirm("入力方法が変更されました。画面入力内容をクリアしてよろしいですか？")) {
					$("#teikokuQuotationVal").removeAttr("readonly").removeAttr("tabindex");
					$("#teikokuQuotationVal").removeClass("gesecond-disabled");
					$("#span_teikokuQuotation").html('<input class="teikokuQuotation gesecond-button" id="tdbInYouId" type="button" value="引用">');
					$(".teikokuQuotation").unbind("click",resetTeikokuQuotation);
					$(".teikokuQuotation").bind("click",InyouTeikokuQuotation);
					$("#radioCompanyNotation01").parent().addClass("gesecond-disabled");
					$("#radioCompanyNotation02").parent().addClass("gesecond-disabled");
					$("#radioCompanyNotation01").parent().removeClass("gesecond-checked");
					$("#radioCompanyNotation02").parent().removeClass("gesecond-checked");
     				resetAllInPage();
     			
	     			resetQuotationRadioGroup();
	     			
	     			$("#radioHhistory01").parent().addClass("gesecond-checked");
	     		
					//帝国データバンク検索引用エリア　非表示
					$('.teikoku-quotation-area').css({'display':'none'});
					//既契約検索引用エリア　表示
					$('.gesecond-history-quotation-area').css({'display':'block'});
					
					//企業情報入力パネル表示
					$('#gesecond-company-info-input-area').slideUp();
					
					//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
					$('.houjin-Kensaku-area').css({'display':'none'});
					//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END
					
					//企業情報入力パネル表示監視変数変更
					inputState = 1;
					$("p.gesecond-error").remove();
					$("body *").removeClass("gesecond-error");
					$('.gesecond-contractor-name').text('契約者名ｶﾅ');
					$("#contractorNameVal").attr("maxlength", 30);
					$("#contractorNameVal").bind("blur",mosikomisyaKana);
				}
			}
			else {
     			resetQuotationRadioGroup();
     			
     			$("#radioHhistory01").parent().addClass("gesecond-checked");
     		
				//帝国データバンク検索引用エリア　非表示
				$('.teikoku-quotation-area').css({'display':'none'});
				//既契約検索引用エリア　表示
				$('.gesecond-history-quotation-area').css({'display':'block'});
				
				//企業情報入力パネル表示
				$('#gesecond-company-info-input-area').slideUp();
				
				//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
				$('.houjin-Kensaku-area').css({'display':'none'});
				//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END
				
				//企業情報入力パネル表示監視変数変更
				inputState = 1;
				$("p.gesecond-error").remove();
				$("body *").removeClass("gesecond-error");
				$('.gesecond-contractor-name').text('契約者名ｶﾅ');
				$("#contractorNameVal").attr("maxlength", 30);
				$("#contractorNameVal").bind("blur",mosikomisyaKana);
			}
			return false;
	});
	
	//===申込履歴 チェック時
	$('.gesecond-input-history02').click(function() {
		// ADD BY ShanYi FOR AMLプロセス 20170204 start
		$("#ankwebmouniuHidden").val("0");
		// ADD BY ShanYi FOR AMLプロセス 20170204 end
			// 画面APL値クリア
			aplClear();
			//番地のコメントが非表示
			$('#gesecond-banchi-Comment').css({'display':'none'});
			//TDB引用のコメントが非表示
			$('#gesecond-tdb-info').css({'display':'none'});
			if ($(this).hasClass("gesecond-checked")) {
     			return false;
     		} 
			else if ($("#selectCompanyName").val() != "0" 
     			|| $("#contractCompanyName").val() != ""
     			|| $("#contractCompanyNameKana").val() != ""
     			|| $("#mainTelVal01").val() != ""
     			|| $("#mainTelVal02").val() != ""
     			|| $("#mainTelVal03").val() != ""
     			|| $("#zipNumVal01").val() != ""
     			|| $("#zipNumVal02").val() != ""
     			|| $("#keiJuSho_N1").val() != ""
     			|| $("#keiJuSho_N2").val() != ""
     			|| $("#keiJuSho_N3").val() != ""
     			|| $("#keiJuSho1").val() != ""
     			|| $("#keiJuSho2").val() != ""
     			|| $("#keiJuSho3").val() != ""
     			|| $("#teikokuSearchVal").val() != ""
     			|| $("#teikokuQuotationVal").val() != ""
     			|| $("#radioCompanyNotation02").parent().hasClass("gesecond-checked")
     			|| $("#contractorNameVal").val() != ""
     			|| $("#contractorTelVal01").val() != ""
     			|| $("#contractorTelVal02").val() != ""
     			|| $("#contractorTelVal03").val() != ""

             	//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
     			|| $("#hojinNameVal").val() != ""
     			|| $("#selectPrefectural").val() != ""
     			|| $("#houjinJyouhouTelVal01").val() != ""
     			|| $("#houjinJyouhouTelVal02").val() != ""
     			|| $("#houjinJyouhouTelVal03").val() != "") {
				//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END

     			if (confirm("入力方法が変更されました。画面入力内容をクリアしてよろしいですか？")) {
					$("#teikokuQuotationVal").removeAttr("readonly").removeAttr("tabindex");
					$("#teikokuQuotationVal").removeClass("gesecond-disabled");
					$("#span_teikokuQuotation").html('<input class="teikokuQuotation gesecond-button" id="tdbInYouId" type="button" value="引用">');
					$(".teikokuQuotation").unbind("click",resetTeikokuQuotation);
					$(".teikokuQuotation").bind("click",InyouTeikokuQuotation);
					$("#radioCompanyNotation01").parent().addClass("gesecond-disabled");
					$("#radioCompanyNotation02").parent().addClass("gesecond-disabled");
					$("#radioCompanyNotation01").parent().removeClass("gesecond-checked");
					$("#radioCompanyNotation02").parent().removeClass("gesecond-checked");
     				resetAllInPage();
     			
	     			resetQuotationRadioGroup();
	     			
	     			$("#" + $(this).attr("for")).parent().addClass("gesecond-checked");
	     		
					//帝国データバンク検索引用エリア　非表示
					$('.teikoku-quotation-area').css({'display':'none'});
					//既契約検索引用エリア　表示
					$('.gesecond-history-quotation-area').css({'display':'block'});
					
					//企業情報入力パネル表示
					$('#gesecond-company-info-input-area').slideUp();
					
					//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
					$('.houjin-Kensaku-area').css({'display':'none'});
					//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END
					
					//企業情報入力パネル表示監視変数変更
					inputState = 0;
					$("p.gesecond-error").remove();
					$("body *").removeClass("gesecond-error");
					$('.gesecond-contractor-name').text('申込者名ｶﾅ');
					$("#contractorNameVal").attr("maxlength", 60);
					
					$("#contractorNameVal").bind("blur",mosikomisyaKana);
				}
			}
			else {
     			resetQuotationRadioGroup();
     			
     			$("#" + $(this).attr("for")).parent().addClass("gesecond-checked");
     		
				//帝国データバンク検索引用エリア　非表示
				$('.teikoku-quotation-area').css({'display':'none'});
				//既契約検索引用エリア　表示
				$('.gesecond-history-quotation-area').css({'display':'block'});
				
				//企業情報入力パネル表示
				$('#gesecond-company-info-input-area').slideUp();
				
				//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
				$('.houjin-Kensaku-area').css({'display':'none'});
				//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END
				
				//企業情報入力パネル表示監視変数変更
				inputState = 0;
				$("p.gesecond-error").remove();
				$("body *").removeClass("gesecond-error");
				$('.gesecond-contractor-name').text('申込者名ｶﾅ');
				$("#contractorNameVal").attr("maxlength", 60);
				$("#contractorNameVal").bind("blur",mosikomisyaKana);
			}
			return false;
	});
	
	
	//===全項目を新規入力 チェック時
	$('.gesecond-input-new-all').click(function() {
			aplClear();
			//番地のコメントが非表示
			$('#gesecond-banchi-Comment').css({'display':'none'});
			//TDB引用のコメントが非表示
			$('#gesecond-tdb-info').css({'display':'none'});
			if ($(this).hasClass("gesecond-checked")) {
     			return false;
     		}
     		else if ($("#selectCompanyName").val() != "0" 
     			|| $("#contractCompanyName").val() != ""
     			|| $("#contractCompanyNameKana").val() != ""
     			|| $("#mainTelVal01").val() != ""
     			|| $("#mainTelVal02").val() != ""
     			|| $("#mainTelVal03").val() != ""
     			|| $("#zipNumVal01").val() != ""
     			|| $("#zipNumVal02").val() != ""
     			|| $("#keiJuSho_N1").val() != ""
     			|| $("#keiJuSho_N2").val() != ""
     			|| $("#keiJuSho_N3").val() != ""
     			|| $("#keiJuSho1").val() != ""
     			|| $("#keiJuSho2").val() != ""
     			|| $("#keiJuSho3").val() != ""
     			|| $("#teikokuSearchVal").val() != ""
     			|| $("#teikokuQuotationVal").val() != ""
     			|| $("#radioCompanyNotation02").parent().hasClass("gesecond-checked")
     			|| $("#contractorNameVal").val() != ""
     			|| $("#contractorTelVal01").val() != ""
     			|| $("#contractorTelVal02").val() != ""
     			|| $("#contractorTelVal03").val() != "") {
     			if (confirm("入力方法が変更されました。画面入力内容をクリアしてよろしいですか？")) {
					$("#teikokuQuotationVal").removeAttr("readonly").removeAttr("tabindex");
					$("#teikokuQuotationVal").removeClass("gesecond-disabled");
					$("#span_teikokuQuotation").html('<input class="teikokuQuotation gesecond-button" id="tdbInYouId" type="button" value="引用">');
					$(".teikokuQuotation").unbind("click",resetTeikokuQuotation);
					$(".teikokuQuotation").bind("click",InyouTeikokuQuotation);
					$("#radioCompanyNotation01").parent().addClass("gesecond-disabled");
					$("#radioCompanyNotation02").parent().addClass("gesecond-disabled");
					$("#radioCompanyNotation01").parent().removeClass("gesecond-checked");
					$("#radioCompanyNotation02").parent().removeClass("gesecond-checked");
     				resetAllInPage();
		     		resetQuotationRadioGroup();
		     		
		     		$("#radioNewAll").parent().addClass("gesecond-checked");
		     		
					//検索引用エリア　非表示
					hideQuotationArea();
					//企業情報入力パネル表示
					$('#gesecond-company-info-input-area').slideDown();
					
					//企業呼称セレクトボックス・前表記・後表記インプット　入力可能に
					$('.gesecond-select-company-name').removeAttr("disabled").closest("label").removeClass("gesecond-disabled");
					//以下住所 入力エリアを入力可能に
					$('.gesecond-company-address').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
					//契約法人名 入力エリア　を入力可能に
					$('#contractCompanyName').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
					//契約法人名(フリガナ) 入力エリア　を入力可能に
					$('#contractCompanyNameKana').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
					//住所カナ 入力エリア　表示	
					$('.gesecond-company-address-kana').css({'display':'block'});				
					//住所メッセージ　表示
					$('small#gesecond-zip-message1,small#gesecond-zip-message2,small#gesecond-zip-message3').css({'display':'inline'});
					//電話番号から住所を検索ボタン　表示
					$('.searchFromTel').css({'display':'block'});
					//郵便番号検索・郵便番号入力エリア　表示
					$('.gesecond-zip-number,.gesecond-zip-number-search').css({'display':'block'});
					$('.gesecond-zip-number input').addClass("validate");
					
					//企業情報入力パネル表示監視変数変更
					inputState = 1;
					$("p.gesecond-error").remove();
					$("body *").removeClass("gesecond-error");
				}
			}
			else {
	     		resetQuotationRadioGroup();
	     		
	     		$("#radioNewAll").parent().addClass("gesecond-checked");
	     		
				//検索引用エリア　非表示
				hideQuotationArea();
				//企業情報入力パネル表示
				$('#gesecond-company-info-input-area').slideDown();
				
				//企業呼称セレクトボックス・前表記・後表記インプット　入力可能に
				$('.gesecond-select-company-name').removeAttr("disabled").closest("label").removeClass("gesecond-disabled");
				//以下住所 入力エリアを入力可能に
				$('.gesecond-company-address').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
				//契約法人名 入力エリア　を入力可能に
				$('#contractCompanyName').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
				//契約法人名(フリガナ) 入力エリア　を入力可能に
				$('#contractCompanyNameKana').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
				//住所カナ 入力エリア　表示	
				$('.gesecond-company-address-kana').css({'display':'block'});
				//住所メッセージ　表示
				$('small#gesecond-zip-message1,small#gesecond-zip-message2,small#gesecond-zip-message3').css({'display':'inline'});
				//電話番号から住所を検索ボタン　表示
				$('.searchFromTel').css({'display':'block'});
				//郵便番号検索・郵便番号入力エリア　表示
				$('.gesecond-zip-number,.gesecond-zip-number-search').css({'display':'block'});
				$('.gesecond-zip-number input').addClass("validate");
				
				//企業情報入力パネル表示監視変数変更
				inputState = 1;
				$("p.gesecond-error").remove();
				$("body *").removeClass("gesecond-error");
			}
			return false;
	
	});

	//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
	//===法人検索 チェック時
	$('.gesecond-input-radioHoujinKensaku01').click(function() {
			// 画面APL値クリア
			aplClear();
			//番地のコメントが非表示
			$('#gesecond-banchi-Comment').css({'display':'none'});
			//TDB引用のコメントが非表示
			$('#gesecond-tdb-info').css({'display':'none'});
			if ($(this).hasClass("gesecond-checked")) {
     			return false;
     		} 
			else if ($("#selectCompanyName").val() != "0" 
     			|| $("#contractCompanyName").val() != ""
     			|| $("#contractCompanyNameKana").val() != ""
     			|| $("#mainTelVal01").val() != ""
     			|| $("#mainTelVal02").val() != ""
     			|| $("#mainTelVal03").val() != ""
     			|| $("#zipNumVal01").val() != ""
     			|| $("#zipNumVal02").val() != ""
     			|| $("#keiJuSho_N1").val() != ""
     			|| $("#keiJuSho_N2").val() != ""
     			|| $("#keiJuSho_N3").val() != ""
     			|| $("#keiJuSho1").val() != ""
     			|| $("#keiJuSho2").val() != ""
     			|| $("#keiJuSho3").val() != ""
     			|| $("#teikokuSearchVal").val() != ""
     			|| $("#teikokuQuotationVal").val() != ""
     			|| $("#radioCompanyNotation02").parent().hasClass("gesecond-checked")
     			|| $("#contractorNameVal").val() != ""
     			|| $("#contractorTelVal01").val() != ""
     			|| $("#contractorTelVal02").val() != ""
     			|| $("#contractorTelVal03").val() != ""
     			|| $("#hojinNameVal").val() != ""
     			|| $("#selectPrefectural").val() != ""
     			|| $("#houjinJyouhouTelVal01").val() != ""
     			|| $("#houjinJyouhouTelVal02").val() != ""
     			|| $("#houjinJyouhouTelVal03").val() != "") {
     			if (confirm("入力方法が変更されました。画面入力内容をクリアしてよろしいですか？")) {
					$("#teikokuQuotationVal").removeAttr("readonly").removeAttr("tabindex");
					$("#teikokuQuotationVal").removeClass("gesecond-disabled");
					$("#span_teikokuQuotation").html('<input class="teikokuQuotation gesecond-button" id="tdbInYouId" type="button" value="引用">');
					$(".teikokuQuotation").unbind("click",resetTeikokuQuotation);
					$(".teikokuQuotation").bind("click",InyouTeikokuQuotation);
					$("#radioCompanyNotation01").parent().addClass("gesecond-disabled");
					$("#radioCompanyNotation02").parent().addClass("gesecond-disabled");
					$("#radioCompanyNotation01").parent().removeClass("gesecond-checked");
					$("#radioCompanyNotation02").parent().removeClass("gesecond-checked");
     				resetAllInPage();
     			
	     			resetQuotationRadioGroup();
	     			
	     			$("#" + $(this).attr("for")).parent().addClass("gesecond-checked");
	     			$('.houjin-Kensaku-area').css({'display':'block'});
					//帝国データバンク検索引用エリア　非表示
					$('.teikoku-quotation-area').css({'display':'none'});
					//既契約検索引用エリア　表示
					$('.gesecond-history-quotation-area').css({'display':'none'});
					
					//企業情報入力パネル表示
					$('#gesecond-company-info-input-area').slideUp();
					
					//企業情報入力パネル表示監視変数変更
					inputState = 0;
					$("p.gesecond-error").remove();
					$("body *").removeClass("gesecond-error");
					$("#contractorNameVal").attr("maxlength", 60);
				}
			}
			else {
     			resetQuotationRadioGroup();
     			
     			$("#" + $(this).attr("for")).parent().addClass("gesecond-checked");
     			$('.houjin-Kensaku-area').css({'display':'block'});
				//帝国データバンク検索引用エリア　非表示
				$('.teikoku-quotation-area').css({'display':'none'});
				//既契約検索引用エリア　表示
				$('.gesecond-history-quotation-area').css({'display':'none'});
				
				//企業情報入力パネル表示
				$('#gesecond-company-info-input-area').slideUp();
				
				//企業情報入力パネル表示監視変数変更
				inputState = 0;
				$("p.gesecond-error").remove();
				$("body *").removeClass("gesecond-error");
			}
			return false;
	});
	//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END

	$("label.gesecond-a027-label-typeSelect").click(
		function () {
			var AnkyoshinoFlag = $("#ankyoshinoFlag").val();
			if ($(this).hasClass("gesecond-checked") || $(this).hasClass("gesecond-disabled")) {
     			return false;
     		}
			
			//リースの場合
			if ($(this).attr("for") == "radioLease") {
				$("#gesecond-radio-error-msg p.gesecond-error").remove();
				$("#radioNewGroup").parent().removeClass("gesecond-disabled");
				$("#radioGeGroup01").parent().removeClass("gesecond-disabled");
				$("#radioGeGroup02").parent().removeClass("gesecond-disabled");
				$("#radioLoan").parent().removeClass("gesecond-checked");
				$(this).addClass("gesecond-checked");

				if(AnkyoshinoFlag=="2"||AnkyoshinoFlag=="3"){
					$("#radioNewGroup").parent().removeClass("gesecond-checked");
					$("#radioGeGroup01").parent().removeClass("gesecond-checked");
					$("#radioGeGroup02").parent().removeClass("gesecond-checked");
					$('#input-method-select-area').css({'display':'none'});
					$('#gesecond-company-info-input-area').css({'display':'none'});
					$("#radioNewGroup").parent().addClass("gesecond-disabled");
					$("#radioGeGroup01").parent().addClass("gesecond-disabled");
					$("#radioGeGroup02").parent().addClass("gesecond-disabled");
					
					if(AnkyoshinoFlag=="2"){
						$("#gesecond-radio-error-msg").append('<p class="gesecond-error" style="font-size:80%;">リースのお取扱ができません。お手数ですが、再度ビジネスローンからお申込みをお願いします。</p>');
					} else if(AnkyoshinoFlag=="3"){
						$("#gesecond-radio-error-msg").append('<p class="gesecond-error" style="font-size:80%;">リース及びビジネスローンのお取扱ができません。お手数ですが、SECOND PLUSお問い合わせ窓口までご連絡ください。</p>');
				    }
				}
			}
			//ビジネスローンの場合
			else if ($(this).attr("for") == "radioLoan") {
				if($('#radioGeGroup02').parent().hasClass("gesecond-checked")) {
					if ($('#radioHhistory01').parent().hasClass("gesecond-checked")) {
						if (confirm("お申込形態が変更されました。画面入力内容をクリアしてよろしいですか？")) {
							$("#teikokuQuotationVal").removeAttr("readonly").removeAttr("tabindex");
							$("#teikokuQuotationVal").removeClass("gesecond-disabled");
							$("#span_teikokuQuotation").html('<input class="teikokuQuotation gesecond-button" id="tdbInYouId" type="button" value="引用">');
							$(".teikokuQuotation").unbind("click",resetTeikokuQuotation);
							$(".teikokuQuotation").bind("click",InyouTeikokuQuotation);
							$("#radioCompanyNotation01").parent().addClass("gesecond-disabled");
							$("#radioCompanyNotation02").parent().addClass("gesecond-disabled");
							$("#radioCompanyNotation01").parent().removeClass("gesecond-checked");
							$("#radioCompanyNotation02").parent().removeClass("gesecond-checked");
							resetAllInPage();
							//取引種類 ラジオボタングループ　リセット
							resetQuotationRadioGroup();
							//検索引用エリア　非表示
							hideQuotationArea();
							//企業情報入力パネル 非表示 リセット
							initCompanyInfoPanel();
							
							$("#radioLease").parent().removeClass("gesecond-checked");
							$(this).addClass("gesecond-checked");
							removeLabelCheckedClassForMosiKomi();
							$("#radioGeGroup02").parent().addClass("gesecond-disabled");
							$("#radioNewGroup").parent().addClass("gesecond-checked");
							
							//お申込形態選択パネル表示
							$('#input-method-select-area').slideDown();
							//取引種類ラジオボタン１表示（２は非表示）
							$('.gesecond-quotation-radio-group-01').css({'display':'block'});
							$('.gesecond-quotation-radio-group-02').css({'display':'none'});
							
							$("p.gesecond-error").remove();
							$("body *").removeClass("gesecond-error");
							inputState = 0;
						}
					} else {
						
						//取引種類 ラジオボタングループ　リセット
						$("#radioLease").parent().removeClass("gesecond-checked");
						$(this).addClass("gesecond-checked");
						removeLabelCheckedClassForMosiKomi();
						$("#radioGeGroup02").parent().addClass("gesecond-disabled");
						$("#radioNewGroup").parent().addClass("gesecond-checked");
						//お申込形態選択パネル表示
						$('#input-method-select-area').slideDown();
						//取引種類ラジオボタン１表示（２は非表示）
						$('.gesecond-quotation-radio-group-01').css({'display':'block'});
						$('.gesecond-quotation-radio-group-02').css({'display':'none'});
						
						if ($("#radioTeikokuQuotation02").parent().hasClass("gesecond-checked")) {
							$("#radioTeikokuQuotation02").parent().removeClass("gesecond-checked");
							$("#radioTeikokuQuotation01").parent().addClass("gesecond-checked");
							//帝国データバンク検索引用エリア　表示
							$('.teikoku-quotation-area').css({'display':'block'});
							$('.gesecond-contractor-name').text('契約者名ｶﾅ');
							$("#contractorNameVal").attr("maxlength", 30);
							$("#contractorNameVal").bind("blur",mosikomisyaKana);
						}
						else if ($("#radioHhistory03").parent().hasClass("gesecond-checked")) {
							$("#radioHhistory03").parent().removeClass("gesecond-checked");
							$("#radioHhistory02").parent().addClass("gesecond-checked");
							$('.gesecond-contractor-name').text('申込者名ｶﾅ');
							$("#contractorNameVal").attr("maxlength", 60);
							$("#contractorNameVal").bind("blur",mosikomisyaKana);
						}
						
						//企業情報入力パネル表示監視変数変更
						inputState = 0;
					}
				} else {
					$("#radioLease").parent().removeClass("gesecond-checked");
					$("#gesecond-radio-error-msg p.gesecond-error").remove();
					$("#radioNewGroup").parent().removeClass("gesecond-disabled");
					$("#radioGeGroup01").parent().removeClass("gesecond-disabled");
					$("#radioGeGroup02").parent().removeClass("gesecond-disabled");
					$(this).addClass("gesecond-checked");

					// ビジネスローンが禁止の場合
					if(AnkyoshinoFlag=="1"||AnkyoshinoFlag=="3"){
						$("#radioNewGroup").parent().removeClass("gesecond-checked");
						$("#radioGeGroup01").parent().removeClass("gesecond-checked");
						$("#radioGeGroup02").parent().removeClass("gesecond-checked");
						$('#input-method-select-area').css({'display':'none'});
						$('#gesecond-company-info-input-area').css({'display':'none'});
						$("#radioNewGroup").parent().addClass("gesecond-disabled");
						$("#radioGeGroup01").parent().addClass("gesecond-disabled");
						$("#radioGeGroup02").parent().addClass("gesecond-disabled");
						
						if(AnkyoshinoFlag=="1"){
							$("#gesecond-radio-error-msg").append('<p class="gesecond-error" style="font-size:80%;">ビジネスローンのお取扱ができません。お手数ですが、再度リースからお申し込みをお願いします。</p>');
						}else if(AnkyoshinoFlag=="3"){
							$("#gesecond-radio-error-msg").append('<p class="gesecond-error" style="font-size:80%;">リース及びビジネスローンのお取扱ができません。お手数ですが、SECOND PLUSお問い合わせ窓口までご連絡ください。</p>');
						}
					} else {
						$("#radioGeGroup02").parent().addClass("gesecond-disabled");
					}	
				}
			}
			return false;
		}
	);
	
	function removeLabelCheckedClassForMosiKomi () {
		$("#radioNewGroup").parent().removeClass("gesecond-checked");
		$("#radioGeGroup01").parent().removeClass("gesecond-checked");
		$("#radioGeGroup02").parent().removeClass("gesecond-checked");
	}
	
	function resetAllInPage () {
		$("#selectCompanyName").val("0");
		$("#contractCompanyName").val("");
		$("#contractCompanyNameKana").val("");
		$("#ankKeiTelNoForTDB").val("");
		$("#mainTelVal01").val("");
		$("#mainTelVal02").val("");
		$("#mainTelVal03").val("");
		$("#zipNumVal01").val("");
		$("#zipNumVal02").val("");
		$("#keiJuSho_N1").val("");
		$("#keiJuSho_N2").val("");
		$("#keiJuSho_N3").val("");
		$("#P_keiJuSho_N1").html("");
		$("#keiJuSho1").val("");
		$("#keiJuSho2").val("");
		$("#keiJuSho3").val("");
		$("#P_keiJuSho1").html("");
		$("#teikokuSearchVal").val("");
     	$("#teikokuQuotationVal").val("");
     	$("#radioCompanyNotation02").parent().removeClass("gesecond-checked");
     	$("#radioCompanyNotation01").parent().addClass("gesecond-checked");
     	$("#contractorNameVal").val("");
     	$("#contractorTelVal01").val("");
     	$("#contractorTelVal02").val("");
     	$("#contractorTelVal03").val("");

     	//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
		$("#hojinNameVal").val("");
     	$("#selectPrefectural").val("");
     	$("#houjinJyouhouTelVal01").val("");
     	$("#houjinJyouhouTelVal02").val("");
     	$("#houjinJyouhouTelVal03").val("");
     	//$("#ankwebmouniuHidden").val("0");
     	//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END
	}
	
	$(".searchAddressForA027").click(function () {
		$("p.gesecond-error").remove();
		$("body *").removeClass("gesecond-error");
		var returnFlg = true;
		if (($("#zipNumVal01").val() == "" && $("#zipNumVal02").val() != "") || ($("#zipNumVal01").val() != "" && (!$("#zipNumVal01").val().match(/^[0-9]+$/) || ($("#zipNumVal01").val().length != 3)))) {
			$("#zipNumVal01").addClass("gesecond-error").parent().append('<p class="gesecond-error">郵便番号前３桁に半角数字で入力してください。</p>');
			returnFlg = false;
		}
		
		if ($("#zipNumVal02").val() != "" && (!$("#zipNumVal02").val().match(/^[0-9]+$/) || ($("#zipNumVal02").val().length != 4))) {
			$("#zipNumVal01").addClass("gesecond-error").parent().append('<p class="gesecond-error">郵便番号後４桁に半角数字で入力してください。</p>');
			returnFlg = false;
		}
		if (returnFlg) {
			$("#mode").val("SEL");
			//取引種類:リース、ビジネスローン
			if ($("#radioLoan").parent().hasClass("gesecond-checked")) {
				$("#radioLease").attr("checked","");
				$("#radioLoan").attr("checked","checked");
			} else {
				$("#radioLoan").attr("checked","");
				$("#radioLease").attr("checked","checked");
			}
			
			//申込形態:新規、当社契約先増設、当社契約先入替
			if ($("#radioNewGroup").parent().hasClass("gesecond-checked")) {
				$("#radioGeGroup02").attr("checked","");
				$("#radioGeGroup01").attr("checked","");
				$("#radioNewGroup").attr("checked","checked");
			}
			else if ($("#radioGeGroup01").parent().hasClass("gesecond-checked")) {
				$("#radioNewGroup").attr("checked","");
				$("#radioGeGroup02").attr("checked","");
				$("#radioGeGroup01").attr("checked","checked");
			}
			else if ($("#radioGeGroup02").parent().hasClass("gesecond-checked")) {
				$("#radioNewGroup").attr("checked","");
				$("#radioGeGroup01").attr("checked","");
				$("#radioGeGroup02").attr("checked","checked");
			}
			
			//入力方法:全項目を新規入力、帝国データバンク引用、既契約引用、申込履歴引用
			if ($("#radioNewAll").parent().hasClass("gesecond-checked")) {
				$("#radioHhistory01").removeAttr("checked");
				$("#radioTeikokuQuotation02").removeAttr("checked");
				$("#radioTeikokuQuotation01").removeAttr("checked");
				$("#radioNewAll").attr("checked","checked");
				$("#radioHhistory02").removeAttr("checked");
				$("#radioHhistory03").removeAttr("checked");

				//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
				$("#radioHoujinKensaku01").removeAttr("checked");
				//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END
			}
			else if ($("#radioTeikokuQuotation01").parent().hasClass("gesecond-checked")) {
				$("#radioNewAll").removeAttr("checked");
				$("#radioTeikokuQuotation02").removeAttr("checked","");
				$("#radioHhistory01").removeAttr("checked","");
				$("#radioHhistory02").removeAttr("checked","");
				$("#radioHhistory03").removeAttr("checked","");
				$("#radioTeikokuQuotation01").attr("checked","checked");

				//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
				$("#radioHoujinKensaku01").removeAttr("checked");
				//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END
			}
			else if ($("#radioTeikokuQuotation02").parent().hasClass("gesecond-checked")) {
				$("#radioNewAll").removeAttr("checked");
				$("#radioTeikokuQuotation01").removeAttr("checked");
				$("#radioHhistory01").removeAttr("checked");
				$("#radioTeikokuQuotation02").attr("checked","checked");
				$("#radioHhistory02").removeAttr("checked");
				$("#radioHhistory03").removeAttr("checked");
			
				//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
				$("#radioHoujinKensaku01").removeAttr("checked");
				//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END
			}
			else if ($("#radioHhistory01").parent().hasClass("gesecond-checked")) {
				$("#radioTeikokuQuotation02").removeAttr("checked");
				$("#radioTeikokuQuotation01").removeAttr("checked");
				$("#radioNewAll").removeAttr("checked");
				$("#radioHhistory01").attr("checked","checked");
				$("#radioHhistory02").removeAttr("checked");
				$("#radioHhistory03").removeAttr("checked");

				//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
				$("#radioHoujinKensaku01").removeAttr("checked");
				//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END
			}
			else if ($("#radioHhistory02").parent().hasClass("gesecond-checked")) {
				$("#radioTeikokuQuotation02").removeAttr("checked");
				$("#radioTeikokuQuotation01").removeAttr("checked");
				$("#radioNewAll").removeAttr("checked");
				$("#radioHhistory02").attr("checked","checked");
				$("#radioHhistory01").removeAttr("checked");
				$("#radioHhistory03").removeAttr("checked");

				//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
				$("#radioHoujinKensaku01").removeAttr("checked");
				//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END
			}
			else if ($("#radioHhistory03").parent().hasClass("gesecond-checked")) {
				$("#radioTeikokuQuotation02").removeAttr("checked");
				$("#radioTeikokuQuotation01").removeAttr("checked");
				$("#radioNewAll").removeAttr("checked");
				$("#radioHhistory03").attr("checked","checked");
				$("#radioHhistory01").removeAttr("checked");
				$("#radioHhistory02").removeAttr("checked");

				//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
				$("#radioHoujinKensaku01").removeAttr("checked");
				//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END
			}
			//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
			else if ($("#radioHoujinKensaku01").parent().hasClass("gesecond-checked")) {
				$("#radioHhistory01").removeAttr("checked");
				$("#radioHhistory02").removeAttr("checked");
				$("#radioHhistory03").removeAttr("checked");
				$("#radioHoujinKensaku01").attr("checked","checked");
			}
			//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END

			//表記:前表記、後表記
			if ($("#radioCompanyNotation01").parent().hasClass("gesecond-checked")) {
				$("#radioCompanyNotation02").attr("checked","");
				$("#radioCompanyNotation01").attr("checked","checked");
			}
			else if ($("#radioCompanyNotation02").parent().hasClass("gesecond-checked")) {
				$("#radioCompanyNotation01").attr("checked","");
				$("#radioCompanyNotation02").attr("checked","checked");
			}
			
			var ua = navigator.userAgent.toLowerCase();
			//IE、FIREFOX、CHROMEの場合
			if (ua.match(/firefox/i) == "firefox" || ua.match(/msie/i) == "msie" || ua.match(/chrome/i) == "chrome") {
				if ($("#zipNumVal01").val() == "" && $("#zipNumVal02").val() == "") {
					popUpAddrList();
				} else {
					$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
					$('#loading-wrapper').height($("body").height());
					$('#loading-wrapper').width($("body").width());
					setTimeout(function(){
						$("#mode").val("SEL");
						$("#A027Form").submit();
					}, 1000);
					$(window).unload(function(){
						$("#loading").remove();
					});
				}
			}
			//iPadの場合
			else if (ua.match(/ipad/i) == "ipad") {
				var src;
				var zipno1 = document.forms["A026Form"].elements["a027vo01.zipNo1"].value;
				var zipno2 = document.forms["A026Form"].elements["a027vo01.zipNo2"].value;
				if (zipno1 == "" && zipno2 == "") {
					src = "A027_02.do?mode=SELINI";
				} else if (zipno1 != "") {
					src = "A027_02.do?mode=SELINI&ankZip1=" + zipno1 + "&ankZip2=" + zipno2;
				}
				window.frames["jushoAreaFrame"].location = src + "&random=" +Math.random();
				window.frames["jushoAreaFrame"].document.forms["A027_02Form"].elements["a027vo01.zipNo1"].value = zipno1;
				window.frames["jushoAreaFrame"].document.forms["A027_02Form"].elements["a027vo01.zipNo2"].value = zipno2;
				window.frames["jushoAreaFrame"].document.getElementById("selectPrefectural").value = "";
				window.frames["jushoAreaFrame"].document.getElementById("selectMunicipality").value = "";
				window.frames["jushoAreaFrame"].document.getElementById("buildingName").value = "";
			}
			//SAFARIの場合
			else {
				popUpAddrList();
			}
		}
	});
	
	function jquerySubmit() {
		//取引種類:リース、ビジネスローン
		if ($("#radioLoan").parent().hasClass("gesecond-checked")) {
			$("#radioLease").attr("checked","");
			$("#radioLoan").attr("checked","checked");
		} else {
			$("#radioLoan").attr("checked","");
			$("#radioLease").attr("checked","checked");
		}
		
		//申込形態:新規、当社契約先増設、当社契約先入替
		if ($("#radioNewGroup").parent().hasClass("gesecond-checked")) {
			$("#radioGeGroup02").attr("checked","");
			$("#radioGeGroup01").attr("checked","");
			$("#radioNewGroup").attr("checked","checked");
		}
		else if ($("#radioGeGroup01").parent().hasClass("gesecond-checked")) {
			$("#radioNewGroup").attr("checked","");
			$("#radioGeGroup02").attr("checked","");
			$("#radioGeGroup01").attr("checked","checked");
		}
		else if ($("#radioGeGroup02").parent().hasClass("gesecond-checked")) {
			$("#radioNewGroup").attr("checked","");
			$("#radioGeGroup01").attr("checked","");
			$("#radioGeGroup02").attr("checked","checked");
		}
		
		//入力方法:全項目を新規入力、帝国データバンク引用、既契約引用、申込履歴引用
		if ($("#radioNewAll").parent().hasClass("gesecond-checked")) {
			$("#radioHhistory01").removeAttr("checked");
			$("#radioTeikokuQuotation02").removeAttr("checked");
			$("#radioTeikokuQuotation01").removeAttr("checked");
			$("#radioNewAll").attr("checked","checked");
			$("#radioHhistory02").removeAttr("checked");
			$("#radioHhistory03").removeAttr("checked");
		}
		else if ($("#radioTeikokuQuotation01").parent().hasClass("gesecond-checked")) {
			$("#radioNewAll").removeAttr("checked");
			$("#radioTeikokuQuotation02").removeAttr("checked","");
			$("#radioHhistory01").removeAttr("checked","");
			$("#radioHhistory02").removeAttr("checked","");
			$("#radioHhistory03").removeAttr("checked","");
			$("#radioTeikokuQuotation01").attr("checked","checked");
		}
		else if ($("#radioTeikokuQuotation02").parent().hasClass("gesecond-checked")) {
			$("#radioNewAll").removeAttr("checked");
			$("#radioTeikokuQuotation01").removeAttr("checked");
			$("#radioHhistory01").removeAttr("checked");
			$("#radioTeikokuQuotation02").attr("checked","checked");
			$("#radioHhistory02").removeAttr("checked");
			$("#radioHhistory03").removeAttr("checked");
		
		}
		else if ($("#radioHhistory01").parent().hasClass("gesecond-checked")) {
			$("#radioTeikokuQuotation02").removeAttr("checked");
			$("#radioTeikokuQuotation01").removeAttr("checked");
			$("#radioNewAll").removeAttr("checked");
			$("#radioHhistory01").attr("checked","checked");
			$("#radioHhistory02").removeAttr("checked");
			$("#radioHhistory03").removeAttr("checked");

			//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
			$("#radioHoujinKensaku01").removeAttr("checked");
			//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END
		}
		else if ($("#radioHhistory02").parent().hasClass("gesecond-checked")) {
			$("#radioTeikokuQuotation02").removeAttr("checked");
			$("#radioTeikokuQuotation01").removeAttr("checked");
			$("#radioNewAll").removeAttr("checked");
			$("#radioHhistory02").attr("checked","checked");
			$("#radioHhistory01").removeAttr("checked");
			$("#radioHhistory03").removeAttr("checked");

			//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
			$("#radioHoujinKensaku01").removeAttr("checked");
			//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END
		}
		else if ($("#radioHhistory03").parent().hasClass("gesecond-checked")) {
			$("#radioTeikokuQuotation02").removeAttr("checked");
			$("#radioTeikokuQuotation01").removeAttr("checked");
			$("#radioNewAll").removeAttr("checked");
			$("#radioHhistory03").attr("checked","checked");
			$("#radioHhistory01").removeAttr("checked");
			$("#radioHhistory02").removeAttr("checked");

			//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
			$("#radioHoujinKensaku01").removeAttr("checked");
			//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END
		}
		//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
		else if ($("#radioHoujinKensaku01").parent().hasClass("gesecond-checked")) {
			$("#radioHhistory01").removeAttr("checked");
			$("#radioHhistory02").removeAttr("checked");
			$("#radioHhistory03").removeAttr("checked");
			$("#radioHoujinKensaku01").attr("checked","checked");
		}
		//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END

		//表記:前表記、後表記
		if ($("#radioCompanyNotation01").parent().hasClass("gesecond-checked")) {
			$("#radioCompanyNotation02").removeAttr("checked");
			$("#radioCompanyNotation01").attr("checked","checked");
		}
		else if ($("#radioCompanyNotation02").parent().hasClass("gesecond-checked")) {
			$("#radioCompanyNotation01").removeAttr("checked");
			$("#radioCompanyNotation02").attr("checked","checked");
		}
		
		$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
		$('#loading-wrapper').height($("body").height());
		$('#loading-wrapper').width($("body").width());
		setTimeout(function(){
			$("#A027Form").submit();
		}, 1000);
	
		$(window).unload(function(){
			$("#loading").remove();
		});
	}
	

	//帝国データバンク「検索」時
	$(".teikokuSearch").click(function () {
		//エラー表示を削除
		$(".teikoku-quotation-area-01 p.gesecond-error").remove();
		$("body *").removeClass("gesecond-error");
		
		var ua = navigator.userAgent.toLowerCase();
		s = ua.match(/firefox/i);
	    if (s == "firefox") {
			document.TDBSearchForm.target = "_blank";
			document.TDBSearchForm.action = "http://www.tdb.co.jp/service/u/1900.jsp?kw=" + $("#teikokuSearchVal").val() + "";
			document.TDBSearchForm.submit();
			document.TDBSearchForm.target = "_self";
	    }
	    else {
	    	window.open("http://www.tdb.co.jp/service/u/1900.jsp?kw=" + $("#teikokuSearchVal").val() + "");
	    }
	    return true;
	});
	
	//帝国データバンク「検索」リンクのクリックする。
	$("#tdbLinkId").click(function () {
		//エラー表示を削除
		$(".teikoku-quotation-area-01 p.gesecond-error").remove();
		$("body *").removeClass("gesecond-error");
		
		var tdbUrl = "http://www.tdb.co.jp/service/u/1900.jsp?kw=" + $("#teikokuSearchVal").val() + "";
	    document.getElementById("tdbLinkId").href = tdbUrl;
	    return true;
	});
	
	//帝国データバンク「引用」時
	function InyouTeikokuQuotation () {
		$(".teikoku-quotation-area-02 p.gesecond-error").remove();
		$("body *").removeClass("gesecond-error");
		
		//企業コードの全角スペースと半角スペースを削除する。
		var tdbcd = $("#teikokuQuotationVal").val();
		if(tdbcd != ""){
			$("#teikokuQuotationVal").val(tdbcd.replace(/( |[\s　])/g, ""));
		}
		$("#mode").val("TDBINYOU");
		jquerySubmit();
	}
	//帝国データバンク「リセット」時
	function resetTeikokuQuotation () {
		$("#teikokuQuotationVal").removeAttr("readonly").removeAttr("tabindex");
		$("#teikokuQuotationVal").removeClass("gesecond-disabled");
		$("p.gesecond-error").remove();
		$("body *").removeClass("gesecond-error");
		$("#span_teikokuQuotation").html('<input class="teikokuQuotation gesecond-button" id="tdbInYouId" type="button" value="引用">');
		//企業情報入力パネル非表示
		$('#gesecond-company-info-input-area').slideUp();		
		$(".teikokuQuotation").bind("click",InyouTeikokuQuotation);
		$(".teikokuQuotation").unbind("click",resetTeikokuQuotation);
		$("#radioCompanyNotation01").parent().addClass("gesecond-disabled");
		$("#radioCompanyNotation02").parent().addClass("gesecond-disabled");
		$("#radioCompanyNotation01").parent().removeClass("gesecond-checked");
		$("#radioCompanyNotation02").parent().removeClass("gesecond-checked");
		$("#errFlag").val("0");
		resetAllInPage ();
	}
	
	//既契約引用「検索」時
	$(".keiyakuSearch").click(function () {
		aplClear();
		//エラー表示を削除
		$("p.gesecond-error").remove();
		$("body *").removeClass("gesecond-error");
		
		//契約者名
		var contractorNameVal = $("#contractorNameVal").val();
		
		//電話番号
		var contractorTelVal01 = $("#contractorTelVal01").val();
		var contractorTelVal02 = $("#contractorTelVal02").val();
		var contractorTelVal03 = $("#contractorTelVal03").val();
		
		if ($("#radioHhistory01").parent().hasClass("gesecond-checked")) {
			//契約者名ｶﾅの半角ｶﾅチェック
			if (contractorNameVal != "" && !contractorNameVal.match(/^[ !#$&()*+,-./0123456789:;=?@ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz|｡｢｣､･ｦｧｨｩｪｫｬｭｮｯｰｱｲｳｴｵｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾅﾆﾇﾈﾉﾊﾋﾌﾍﾎﾏﾐﾑﾒﾓﾔﾕﾖﾗﾘﾙﾚﾛﾜﾝﾞﾟ]*$/)) {
				$("#contractorNameVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角カナで入力してください。</p>');
			}
			//電話番号　半角数字判定 (入力がある場合のみバリデート)
			if ( (contractorTelVal01=="") &&  (contractorTelVal02=="") &&  (contractorTelVal03=="")) {
				
			} else if (
				  (contractorTelVal01 != "" && !contractorTelVal01.match(/^[0-9]+$/))
				||(contractorTelVal02 != "" && !contractorTelVal02.match(/^[0-9]+$/))
				||(contractorTelVal03 != "" && !contractorTelVal03.match(/^[0-9]+$/))
				) {
				$("#contractorTelVal01,#contractorTelVal02,#contractorTelVal03").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力してください。</p>');
			}
		} else if ($("#radioHhistory02").parent().hasClass("gesecond-checked") || $("#radioHhistory03").parent().hasClass("gesecond-checked")) {
			//「申込者名ｶﾅ」・「電話番号」の検索条件は未指定
			if (contractorNameVal == "" && contractorTelVal01 == "" && contractorTelVal02 == "" && contractorTelVal03 == "") {
				$("#contractorTelVal01").addClass("gesecond-error").parent().append('<p class="gesecond-error">「申込者名ｶﾅ」・「電話番号」の検索条件を一つ以上指定してください。</p>');
				$("#contractorNameVal,#contractorTelVal02,#contractorTelVal03").addClass("gesecond-error");
			} else {
				//申込者名ｶﾅが半角カナで入力しないの場合
				if (!contractorNameVal.match(/^[ !#$&()*+,-./0123456789:;=?@ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz|｡｢｣､･ｦｧｨｩｪｫｬｭｮｯｰｱｲｳｴｵｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾅﾆﾇﾈﾉﾊﾋﾌﾍﾎﾏﾐﾑﾒﾓﾔﾕﾖﾗﾘﾙﾚﾛﾜﾝﾞﾟ]*$/)) {
					$("#contractorNameVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角カナで入力してください。</p>');
				}
				
				//電話番号(市外局番)は数字以外の場合
				if (!contractorTelVal01.match(/^[0-9]*$/)) {
					$("#contractorTelVal01").addClass("gesecond-error").parent().append('<p class="gesecond-error">市外局番は半角数字で入力ください。</p>');
				}
				
				//電話番号(市内局番)は数字以外の場合
				if (!contractorTelVal02.match(/^[0-9]*$/)) {
					$("#contractorTelVal02").addClass("gesecond-error").parent().append('<p class="gesecond-error">市内局番は半角数字で入力ください。</p>');
				}
				
				//電話番号(加入者番号)は数字以外の場合
				if (!contractorTelVal03.match(/^[0-9]*$/)) {
					$("#contractorTelVal03").addClass("gesecond-error").parent().append('<p class="gesecond-error">加入者番号は半角数字で入力ください。</p>');
				}
				
				//電話番号の桁数＞14
				if ((contractorTelVal01 + contractorTelVal02 + contractorTelVal03).length > 14) {
					$("#contractorTelVal01,#contractorTelVal02,#contractorTelVal03").addClass("gesecond-error").parent().append('<p class="gesecond-error">14桁以内で入力ください。</p>');
				}
			}
		}
		
		if($(".gesecond-history-quotation-area p.gesecond-error").size() > 0){
			return false;
		}
		else {
			$("#hojinHidden").val(fnConvertForSearch($("#contractorNameVal").val()));
			$("#mode").val("SEARCH");
			
			//取引種類:リース、ビジネスローン
			if ($("#radioLoan").parent().hasClass("gesecond-checked")) {
				$("#radioLease").attr("checked","");
				$("#radioLoan").attr("checked","checked");
			} else {
				$("#radioLoan").attr("checked","");
				$("#radioLease").attr("checked","checked");
			}
			
			//申込形態:新規、当社契約先増設、当社契約先入替
			if ($("#radioNewGroup").parent().hasClass("gesecond-checked")) {
				$("#radioGeGroup02").attr("checked","");
				$("#radioGeGroup01").attr("checked","");
				$("#radioNewGroup").attr("checked","checked");
			}
			else if ($("#radioGeGroup01").parent().hasClass("gesecond-checked")) {
				$("#radioNewGroup").attr("checked","");
				$("#radioGeGroup02").attr("checked","");
				$("#radioGeGroup01").attr("checked","checked");
			}
			else if ($("#radioGeGroup02").parent().hasClass("gesecond-checked")) {
				$("#radioNewGroup").attr("checked","");
				$("#radioGeGroup01").attr("checked","");
				$("#radioGeGroup02").attr("checked","checked");
			}
			
			//入力方法:全項目を新規入力、帝国データバンク引用、既契約引用、申込履歴引用
			if ($("#radioNewAll").parent().hasClass("gesecond-checked")) {
				$("#radioHhistory01").removeAttr("checked");
				$("#radioTeikokuQuotation02").removeAttr("checked");
				$("#radioTeikokuQuotation01").removeAttr("checked");
				$("#radioNewAll").attr("checked","checked");
				$("#radioHhistory02").removeAttr("checked");
				$("#radioHhistory03").removeAttr("checked");
			}
			else if ($("#radioTeikokuQuotation01").parent().hasClass("gesecond-checked")) {
				$("#radioNewAll").removeAttr("checked");
				$("#radioTeikokuQuotation02").removeAttr("checked","");
				$("#radioHhistory01").removeAttr("checked","");
				$("#radioHhistory02").removeAttr("checked","");
				$("#radioHhistory03").removeAttr("checked","");
				$("#radioTeikokuQuotation01").attr("checked","checked");
			}
			else if ($("#radioTeikokuQuotation02").parent().hasClass("gesecond-checked")) {
				$("#radioNewAll").removeAttr("checked");
				$("#radioTeikokuQuotation01").removeAttr("checked");
				$("#radioHhistory01").removeAttr("checked");
				$("#radioTeikokuQuotation02").attr("checked","checked");
				$("#radioHhistory02").removeAttr("checked");
				$("#radioHhistory03").removeAttr("checked");
			
			}
			else if ($("#radioHhistory01").parent().hasClass("gesecond-checked")) {
				$("#radioTeikokuQuotation02").removeAttr("checked");
				$("#radioTeikokuQuotation01").removeAttr("checked");
				$("#radioNewAll").removeAttr("checked");
				$("#radioHhistory01").attr("checked","checked");
				$("#radioHhistory02").removeAttr("checked");
				$("#radioHhistory03").removeAttr("checked");
			}
			else if ($("#radioHhistory02").parent().hasClass("gesecond-checked")) {
				$("#radioTeikokuQuotation02").removeAttr("checked");
				$("#radioTeikokuQuotation01").removeAttr("checked");
				$("#radioNewAll").removeAttr("checked");
				$("#radioHhistory02").attr("checked","checked");
				$("#radioHhistory01").removeAttr("checked");
				$("#radioHhistory03").removeAttr("checked");
			}
			else if ($("#radioHhistory03").parent().hasClass("gesecond-checked")) {
				$("#radioTeikokuQuotation02").removeAttr("checked");
				$("#radioTeikokuQuotation01").removeAttr("checked");
				$("#radioNewAll").removeAttr("checked");
				$("#radioHhistory03").attr("checked","checked");
				$("#radioHhistory01").removeAttr("checked");
				$("#radioHhistory02").removeAttr("checked");
			}
			//表記:前表記、後表記
			if ($("#radioCompanyNotation01").parent().hasClass("gesecond-checked")) {
				$("#radioCompanyNotation02").removeAttr("checked");
				$("#radioCompanyNotation01").attr("checked","checked");
			}
			else if ($("#radioCompanyNotation02").parent().hasClass("gesecond-checked")) {
				$("#radioCompanyNotation01").removeAttr("checked");
				$("#radioCompanyNotation02").attr("checked","checked");
			}
	    	var search_hojin = $("#hojinHidden").val();
	    	var search_denwa = $("#contractorTelVal01").val() + "&search_denwa2=" + $("#contractorTelVal02").val() + "&search_denwa3=" + $("#contractorTelVal03").val();
	    	if ($("#radioHhistory01").parent().hasClass("gesecond-checked")) {
	    		var ua = navigator.userAgent.toLowerCase();
	    		if (ua.match(/ipad/i) == "ipad") {
	    			$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
					$('#loading-wrapper').height($("body").height());
					$('#loading-wrapper').width($("body").width());
					setTimeout(function(){
		    			var src = "A006.do?mode=SELINI&flag=1&search_hojin=&search_denwa1=";
		    			var hojin = document.forms["A026Form"].elements["a027vo01.hojin"].value;
		    			var denwa1 = document.forms["A026Form"].elements["a027vo01.denwa1"].value;
		    			var denwa2 = document.forms["A026Form"].elements["a027vo01.denwa2"].value;
		    			var denwa3 = document.forms["A026Form"].elements["a027vo01.denwa3"].value;
		    			src = "A006.do?mode=SELINI&flag=1&search_hojin="+hojin+"&search_denwa1="+denwa1+"&search_denwa2="+denwa2+"&search_denwa3="+denwa3;
		    			window.frames["keiyakuAreaFrame"].location = src ;
	    			}, 1000);
	    			
	    		} else {
	    			popUpWindow(encodeURI(encodeURI("A006.do?mode=SELINI&flag=1&search_hojin="+search_hojin+"&search_denwa1="+search_denwa)),"1200","800",0,0,0,1,0,0);
	    		}
	    	}
	    	else {
	    		var ua = navigator.userAgent.toLowerCase();
	    		if (ua.match(/ipad/i) == "ipad") {
	    			$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
					$('#loading-wrapper').height($("body").height());
					$('#loading-wrapper').width($("body").width());
					setTimeout(function(){
		    			var src = "A027_03.do?mode=SELINI&flag=1&search_hojin="+search_hojin+"&search_denwa1="+search_denwa;
		    			window.frames["mouxikomiAreaFrame"].location = src ;
	    			}, 1000);
	    		} else {
	    			popUpWindow(encodeURI(encodeURI("A027_03.do?mode=SELINI&flag=1&search_hojin="+search_hojin+"&search_denwa1="+search_denwa)),"1200","800",0,0,0,1,0,0);
	    		}
	    	}
		}
	});
	
	function  fnConvertForSearch(srcStr){
	    var specialWords = ",.･:;";
	    var beforeWords = "ｱｲｳｴｵｹﾂﾔﾕﾖｰ";
	    var afterWords = "ｱｲｳｴｵｹﾂﾔﾕﾖ-";
	    
	    /* 企業名(ｶ */
	    var beforechg = srcStr
	    
	   //対象文字列首尾のスペースを取捨てる、全角の英数字を半角の英数字に転換する
	   beforechg = changeZenkakuToHankaku(fnTrimSpace(beforechg.toUpperCase()));
	
	    // 特殊文字削除"',.･:;"の削除
	    beforechg = delSpecialWords(beforechg, specialWords);
	
	    // 変換しなければならない文字列を指定文字列に変換する
	    beforechg = replaceWord(beforechg, beforeWords, afterWords);
	
	    return  beforechg ;
	}
	
	/*******************************************************************************
	 * 関数名 ：delSpecialWords() 
	 * 引数 ：word(入力文字列) 
	 *      ：specialwords(特殊文字列) 
	 * 戻り値 ：ret(特殊文字列を削除した文字列) 
	 * 機能説明 ：特殊文字列を削除するファンクション
	 ******************************************************************************/
	function delSpecialWords(word, specialwords) {
	    var ret = word;
	    for ( var i = 0; i < word.length; i++) {
	        var c = word.charAt(i);
	        len1 = specialwords.indexOf(c);
	        if (len1 > -1) {
	            ret = ret.replace(c, "");
	        }
	    }
	    return ret;
	}
	
	 
	/*******************************************************************************
	 * 関数名 ：jqueryReplaceWord() 
	 * 引数 ：word(入力文字列) 
	 *      ：beforeWord(変換しなければならない文字列)
	 *      ：afterWord(指定文字列) 戻り値 ：ret (英語全角大文字を小文字に変換した文字列) 
	 * 機能説明：変換しなければならない文字列を指定文字列に変換する
	 ******************************************************************************/
	function jqueryReplaceWord(word, beforeWord, afterWord) {
	    for ( var i = 0; i < word.length; i++) {
	        var c = word.charAt(i);
	        len1 = beforeWord.indexOf(c);
	        if (len1 > -1) {
	            word = word.replace(c, afterWord.charAt(len1));
	        }
	    }
	    return word;
	}
	
	function mosikomisyaKana () {
		$("#contractorNameVal").val(DoubleByteToByte($("#contractorNameVal").val()));
		onblurSmallKana($("#contractorNameVal").get(0));
		spaceReplaceHan($("#contractorNameVal").get(0));
	}
	
	function aplClear() {
		// 取引先コードクリア
		$("#acc_cd").val("");
		// ITO取引先コード
		$("#applicantNo").val("");	
		// 本社コード
		$("#sumCd").val("");
		// 契約照会の新規審査申込のフラグ
		$("#sinkiFlg").val("");
		// errFlagをクリア
		$("#errFlag").val("0");
		
	}
	
	//「ご担当者様情報確認へ」時
	$(".preButton").click(function () {
		//$("#A027Form").attr("action","A026.do?mode=INI&viewFlag=1&a026vo01.ankUkehou=" + $("#ankUkehou").val());
		$("#sinkiFlg").val("");
		$("#mode").val("BACK");
		jquerySubmit();
	});
	
	//「物件情報入力へ」時
	$(".nexButton").click(function () {
		if (validateForm()) {
			$("#mode").val("NEX");
			jquerySubmit();
		}
	});
	
	function validateForm () {
		if ($("#radioNewGroup").parent().hasClass("gesecond-disabled")
		    && $("#radioGeGroup01").parent().hasClass("gesecond-disabled")
		    && $("#radioGeGroup02").parent().hasClass("gesecond-disabled")) {
			return false;
		}
		if (!$("#radioNewGroup").parent().hasClass("gesecond-checked") 
			&& !$("#radioGeGroup01").parent().hasClass("gesecond-checked")
			&& !$("#radioGeGroup02").parent().hasClass("gesecond-checked")) {
			alert("お申込形態を選択してください。");
			return false;
		}
		else if ($("#radioNewAll").parent().hasClass("gesecond-checked")
		 || $("#radioTeikokuQuotation01").parent().hasClass("gesecond-checked")
		 || $("#radioTeikokuQuotation02").parent().hasClass("gesecond-checked")
		 || $("#radioHhistory01").parent().hasClass("gesecond-checked")
		 || $("#radioHhistory02").parent().hasClass("gesecond-checked")
		 || $("#radioHhistory03").parent().hasClass("gesecond-checked")

		 //ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
		 || $("#radioHoujinKensaku01").parent().hasClass("gesecond-checked")) {
		 //ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END

		 	var validateFlg = true;
			//エラー表示を削除
			$("p.gesecond-error").remove();
			$("body *").removeClass("gesecond-error");
		 	if (($("#radioTeikokuQuotation01").parent().hasClass("gesecond-checked")
		 		|| $("#radioTeikokuQuotation02").parent().hasClass("gesecond-checked")) && $(".teikokuQuotation").val() == "引用") {
				$("#teikokuQuotationVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">「企業コード」を入力し、帝国データバンクからお客様情報を取得してください。</p>');
				validateFlg = false;
		 	}
		 	// ADD BY ShanYi FOR AMLプロセス 20170204 start
		 	else if($("#radioHoujinKensaku01").parent().hasClass("gesecond-checked") && $("#ankwebmouniuHidden").val() == "0"){
		 		$("#houjinJyouhouTelVal01").parent().parent().append('<p class="gesecond-error">法人情報検索からお客様情報を取得してください。</p>');
		 		validateFlg = false;
		 	}
		 	// ADD BY ShanYi FOR AMLプロセス 20170204 end
		 	else {
				//法人呼称チェック
				//必須入力
				if($("#selectCompanyName").val() == 0 && $("#ankwebmouniuHidden").val() != "6"){
					$("#selectCompanyName").addClass("gesecond-error").parent().parent().parent().append('<p class="gesecond-error">法人呼称を選択してください。</p>');
					validateFlg = false;
				}
				
				//契約法人名チェック
				//必須入力
				if($("#contractCompanyName").val() == ""){
					$("#contractCompanyName").addClass("gesecond-error").parent().append('<p class="gesecond-error">契約法人名は必須入力項目です。</p>');
					validateFlg = false;
				}
				//全角のみ
				else if (!ChkZenkakuAll($("#contractCompanyName").val())){
					$("#contractCompanyName").addClass("gesecond-error").parent().append('<p class="gesecond-error">全角で入力してください。</p>');
					validateFlg = false;
				}
				//全角30文字以内
				else if ($("#contractCompanyName").val().length > 30){
					$("#contractCompanyName").addClass("gesecond-error").parent().append('<p class="gesecond-error">全角30文字以内で入力ください。</p>');
					validateFlg = false;
				}
				
				//契約法人名(フリガナ)チェック
				//必須入力
				if($("#contractCompanyNameKana").val() == ""){
					$("#contractCompanyNameKana").addClass("gesecond-error").parent().append('<p class="gesecond-error">契約法人名（フリガナ）は必須入力項目です。</p>');
					validateFlg = false;
				}
				//半角カナのみ
				else if (!$("#contractCompanyNameKana").val().match(/^[ !#$&()*+,-./0123456789:;=?@ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz|｡｢｣､･ｦｧｨｩｪｫｬｭｮｯｰｱｲｳｴｵｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾅﾆﾇﾈﾉﾊﾋﾌﾍﾎﾏﾐﾑﾒﾓﾔﾕﾖﾗﾘﾙﾚﾛﾜﾝﾞﾟ]*$/)){
					$("#contractCompanyNameKana").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角カナで入力してください。</p>');
					validateFlg = false;
				}
				//半角30文字以内
				else if ($("#contractCompanyNameKana").val().length > 30) {
					$("#contractCompanyNameKana").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角30文字以内で入力ください。</p>');
					validateFlg = false;
				}
				
				//代表電話番号チェック
				//市外局番必須入力
				// 20170405 mod by shanyi for AMLプロセスに電話番号必須入力メッセージ 修正 start
				if($("#mainTelVal01").val() == "" || $("#mainTelVal02").val() == "" || $("#mainTelVal03").val() == ""){
					$("#mainTelVal01").parent().append('<p class="gesecond-error">電話番号は必須入力項目です。</p>');
					if($("#mainTelVal01").val() == ""){
						$("#mainTelVal01").addClass("gesecond-error");
					}
					if($("#mainTelVal02").val() == ""){
						$("#mainTelVal02").addClass("gesecond-error");
					}
					if($("#mainTelVal03").val() == ""){
						$("#mainTelVal03").addClass("gesecond-error");
					}
					validateFlg = false;
				}
				if ($("#mainTelVal01").val() == "" && ($("#ankKeiTelNoForTDB").val() == "" || $("#mainTelVal02").val() != "" || $("#mainTelVal03").val() != "")) {
					//$("#mainTelVal01").addClass("gesecond-error").parent().append('<p class="gesecond-error">市外局番は必須入力項目です。</p>');
					validateFlg = false;
				}
				// 220170405 mod by shanyi for AMLプロセスに電話番号必須入力メッセージ 修正 end
				//市外局番半角数字
				else if ($("#mainTelVal01").val() != "" && !$("#mainTelVal01").val().match(/^[0-9]+$/)) {
					$("#mainTelVal01").addClass("gesecond-error").parent().append('<p class="gesecond-error">市外局番は半角数字で入力ください。</p>');
					validateFlg = false;
				}
				//市外局番２桁以上
				else if ($("#mainTelVal01").val()!= "" && $("#mainTelVal01").val().length < 2) {
					$("#mainTelVal01").addClass("gesecond-error").parent().append('<p class="gesecond-error">市外局番には２桁以上の数字を入力して下さい。</p>');
					validateFlg = false;
				}
				
				//市内局番
				//市内局番必須入力
				if ($("#mainTelVal02").val() == "" && ($("#ankKeiTelNoForTDB").val() == "" || $("#mainTelVal01").val() != "" || $("#mainTelVal03").val() != "")) {
					// 20170405 mod by shanyi for AMLプロセスに電話番号必須入力メッセージ 修正 start
					//$("#mainTelVal02").addClass("gesecond-error").parent().append('<p class="gesecond-error">市内局番は必須入力項目です。</p>');
					// 20170405 mod by shanyi for AMLプロセスに電話番号必須入力メッセージ 修正 end
					validateFlg = false;
				}
				//市内局番半角数字
				else if ($("#mainTelVal02").val() != "" && !$("#mainTelVal02").val().match(/^[0-9]+$/)) {
					$("#mainTelVal02").addClass("gesecond-error").parent().append('<p class="gesecond-error">市内局番は半角数字で入力ください。</p>');
					validateFlg = false;
				}
				//市内局番１～４桁
				else if ($("#mainTelVal02").val() != "" && $("#mainTelVal02").val().length > 4) {
					$("#mainTelVal02").addClass("gesecond-error").parent().append('<p class="gesecond-error">市内局番には１～４桁の数字を入力して下さい。</p>');
					validateFlg = false;
				}
				
				//加入者番号
				//加入者番号必須入力
				if ($("#mainTelVal03").val() == "" && ($("#ankKeiTelNoForTDB").val() == "" || $("#mainTelVal01").val() != "" || $("#mainTelVal02").val() != "")) {
					// 20170405 mod by shanyi for AMLプロセスに電話番号必須入力メッセージ 修正 start
					//$("#mainTelVal03").addClass("gesecond-error").parent().append('<p class="gesecond-error">加入者番号は必須入力項目です。</p>');
					// 20170405 mod by shanyi for AMLプロセスに電話番号必須入力メッセージ 修正 end
					validateFlg = false;
				}
				//加入者番号半角数字
				else if ($("#mainTelVal03").val() != "" && !$("#mainTelVal03").val().match(/^[0-9]+$/)) {
					$("#mainTelVal03").addClass("gesecond-error").parent().append('<p class="gesecond-error">加入者番号は半角数字で入力ください。</p>');
					validateFlg = false;
				}
				//加入者番号≠４桁
				else if ($("#mainTelVal03").val() != "" && $("#mainTelVal03").val().length != 4) {
					$("#mainTelVal03").addClass("gesecond-error").parent().append('<p class="gesecond-error">加入者番号には４桁の数字を入力して下さい。</p>');
					validateFlg = false;
				}
				
				//市外局番が0120の場合
				if ($("#mainTelVal01").val() == "0120") {
					$("#mainTelVal01").addClass("gesecond-error").parent().append('<p class="gesecond-error">フリーダイヤルの番号を入力することはできません。</p>');
					validateFlg = false;
				}
				
				//郵便番号の前3桁チェック
				//郵便番号の前3桁必須入力
				if ($("#zipNumVal01").val() == "") {
					$("#zipNumVal01").addClass("gesecond-error").parent().append('<p class="gesecond-error">郵便番号の前３桁は必須入力項目です。不明な場合は住所検索を行ってください。</p>');
					validateFlg = false;
				}
				//郵便番号の前3桁は3桁以外
				else if (!$("#zipNumVal01").val().match(/^[0-9]+$/) || $("#zipNumVal01").val().length != 3) {
					$("#zipNumVal01").addClass("gesecond-error").parent().append('<p class="gesecond-error">郵便番号前３桁に半角数字で入力してください。不明な場合は住所検索を行ってください。</p>');
					validateFlg = false;
				}
				
				//郵便番号の後4桁チェック
				//郵便番号の後4桁必須入力
				if ($("#zipNumVal02").val() == "") {
					$("#zipNumVal02").addClass("gesecond-error").parent().append('<p class="gesecond-error">郵便番号の後４桁は必須入力項目です。不明な場合は住所検索を行ってください。</p>');
					validateFlg = false;
				}
				//郵便番号の後4桁は4桁以外
				else if (!$("#zipNumVal02").val().match(/^[0-9]+$/) || $("#zipNumVal02").val().length != 4) {
					$("#zipNumVal02").addClass("gesecond-error").parent().append('<p class="gesecond-error">郵便番号後４桁に半角数字で入力してください。不明な場合は住所検索を行ってください。</p>');
					validateFlg = false;
				}
				
				if (!$("#keiJuSho_N2").hasClass("gesecond-disabled")) {
					//以下住所
					//必須入力
					if ($("#keiJuSho_N2").val() == "") {
						$("#keiJuSho_N2").addClass("gesecond-error").parent().append('<p class="gesecond-error">以下住所は必須入力項目です。</p>');
						validateFlg = false;
					}
					//全角のみ
					else if (!ChkZenkakuAll($("#keiJuSho_N2").val())) {
						$("#keiJuSho_N2").addClass("gesecond-error").parent().append('<p class="gesecond-error">全角で入力してください。</p>');
						validateFlg = false;
					}
					//30以外文字
					else if ($("#keiJuSho_N2").val().length > 30) {
						$("#keiJuSho_N2").addClass("gesecond-error").parent().append('<p class="gesecond-error">全角30文字以内で入力ください。</p>');
						validateFlg = false;
					}
				}
				
				if (!($("#radioTeikokuQuotation01").parent().hasClass("gesecond-checked") || $("#radioTeikokuQuotation02").parent().hasClass("gesecond-checked"))) {
					//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
					if ($('.gesecond-company-address-kana').css('display') != "none"){
					//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END
						//以下住所(フリガナ)チェック
						if ($("#keiJuSho2").val() == "") {
							$("#keiJuSho2").addClass("gesecond-error").parent().append('<p class="gesecond-error">以下住所（フリガナ）は必須入力項目です。</p>');
							validateFlg = false;
						}
						//半角カナのみ
						else if (!$("#keiJuSho2").val().match(/^[ !#$&()*+,-./0123456789:;=?@ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz|｡｢｣､･ｦｧｨｩｪｫｬｭｮｯｰｱｲｳｴｵｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾅﾆﾇﾈﾉﾊﾋﾌﾍﾎﾏﾐﾑﾒﾓﾔﾕﾖﾗﾘﾙﾚﾛﾜﾝﾞﾟ]+$/)) {
							$("#keiJuSho2").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角カナで入力してください。</p>');
							validateFlg = false;
						}
						//25以外文字
						else if ($("#keiJuSho2").val().length > 25) {
							$("#keiJuSho2").addClass("gesecond-error").parent().append('<p class="gesecond-error">25桁以内で入力ください。</p>');
							validateFlg = false;
						}
					}
				//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
				}
				//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END
		 	}
			
			return validateFlg;
		 } else {
		 	alert("企業情報の入力方法を選択してください。");
		 	return false;
		 }
	}
	
	//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
	//　リセットボタン押下時
	$(".reSet").click(function () {
		$("#selectPrefectural").val("");
		$("#hojinNameVal").val("");
		$("#houjinJyouhouTelVal01").val("");
		$("#houjinJyouhouTelVal02").val("");
		$("#houjinJyouhouTelVal03").val("");
		$('#gesecond-company-info-input-area').slideUp();
		$("#contractCompanyName").val("");
		$("#ankwebmouniuHidden").val("0");
		$("#radioHoujinKensaku01").parent().addClass("gesecond-checked");
		$("#radioHoujinKensaku01").attr('checked','checked');
		//エラー表示を削除
		$(".houjin-Kensaku-area p.gesecond-error").remove();
		$(".houjin-Kensaku-area *").removeClass("gesecond-error");
	    return true;
	});

	//法人情報「検索」時
	$(".houjinSearch").click(function () {
		//エラー表示を削除
		$(".houjin-Kensaku-area p.gesecond-error").remove();
		$(".houjin-Kensaku-area *").removeClass("gesecond-error");
		
		//法人名
		var hojinName = $("#hojinNameVal").val();
		//都道府県
		var knjtkk1 = $("#selectPrefectural").val();
		//電話番号
		var denwa1 = $("#houjinJyouhouTelVal01").val();
		var denwa2 = $("#houjinJyouhouTelVal02").val();
		var denwa3 = $("#houjinJyouhouTelVal03").val();
		var search_denwa = denwa1 + "&search_denwa2=" + denwa2 + "&search_denwa3=" + denwa3;
		
		//電話番号　半角数字と桁数の判定 (入力がある場合のみバリデート)
		if (denwa1 != "" && !denwa1.match(/^[0-9]+$/)){
			$("#houjinJyouhouTelVal01").addClass("gesecond-error").parent().parent().append('<p class="gesecond-error">市外局番は半角数字で入力ください。</p>');
		}
		if (denwa2 != "" && !denwa2.match(/^[0-9]+$/)){
			$("#houjinJyouhouTelVal02").addClass("gesecond-error").parent().parent().append('<p class="gesecond-error">市内局番は半角数字で入力ください。</p>');
		}
		if (denwa3 != "" && !denwa3.match(/^[0-9]+$/)){
			$("#houjinJyouhouTelVal03").addClass("gesecond-error").parent().parent().append('<p class="gesecond-error">加入者番号は半角数字で入力ください。</p>');
		}
		if((denwa1+denwa2+denwa3).length>0 && (denwa1=="" || denwa2=="" || denwa3=="")){
			$("#houjinJyouhouTelVal01").parent().parent().append('<p class="gesecond-error">フル桁入力されていません。</p>');
			if(denwa1 == ""){
				$("#houjinJyouhouTelVal01").addClass("gesecond-error");
			}
			if(denwa2 == ""){
				$("#houjinJyouhouTelVal02").addClass("gesecond-error");
			}
			if(denwa3 == ""){
				$("#houjinJyouhouTelVal03").addClass("gesecond-error");
			}
		}
		//電話番号の桁数＞14
		if ((denwa1+denwa2+denwa3).length > 14) {
			$("#houjinJyouhouTelVal01,#houjinJyouhouTelVal02,#houjinJyouhouTelVal03").addClass("gesecond-error").parent().parent().append('<p class="gesecond-error">14桁以内で入力ください。</p>');
		}
		
		// 20170406 add by shanyi for AMLプロセス 法人名or電話番号どちらかを必須　start
		if((denwa1+denwa2+denwa3).length==0 && $.trim($("#hojinNameVal").val())==""){
			$("#hojinNameVal,#houjinJyouhouTelVal01,#houjinJyouhouTelVal02,#houjinJyouhouTelVal03").addClass("gesecond-error");
			$("#dl_houjinTelSearch").parent().append('<p class="gesecond-error" style="font-size:87.5%;margin-top:8px;">法人名、または電話番号のどちらかを入力して下さい。</p>');
		}
		// 20170406 add by shanyi for AMLプロセス 法人名or電話番号どちらかを必須　end

		if($(".houjin-Kensaku-area p.gesecond-error").size() > 0){
			return false;
		}
		
		popUpWindow(encodeURI(encodeURI("A027_04.do?mode=SELINI&flag=1&search_hojinName="+hojinName+"&search_knjtkk1="+knjtkk1+"&search_denwa1="+denwa1+"&search_denwa2="+denwa2+"&search_denwa3="+denwa3)),"1200","800",0,0,0,1,0,0);
	});
	
	

	//企業情報入力パネル入力制限function
	function restrictHojinCompanyInfoPanel() {
		// 法人番号
		//var corporateNumber = $("#corporateNumber").val();
		//DUNS NO
		var dunsNo = $("#dunsNo").val();
		$('#gesecond-company-info-input-area').slideDown();
		// opera法人番号引用の場合
		if("6"==$("#ankwebmouniuHidden").val()){
			//住所検索ボタン
			$('.gesecond-button-width-142').css({'display':'none'});
			//住所カナ 入力エリア
			$('.gesecond-company-address-kana').css({'display':'none'});
			$('#keiJuSho2').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
			$('#keiJuSho_N2').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
			//契約法人名
			$('#contractCompanyName').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
			//郵便番号
			$('#zipNumVal01').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
			$('#zipNumVal02').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
			//メッセージ
			$('small#gesecond-zip-message1,small#gesecond-zip-message2,small#gesecond-zip-message3').css({'display':'none'});
			//郵便番号
			$('.gesecond-zip-number-search,.gesecond-zip-number').css({'display':'block'});
			//法人呼称
			$('select.gesecond-select-company-name').attr("disabled", "disabled").closest("label").addClass("gesecond-disabled");
			$('input.gesecond-select-company-name').attr("readonly", "readonly").attr('tabindex','-1').closest("label").addClass("gesecond-disabled");
			//・前表記・後表記
			if ($("#radioCompanyNotation01").attr("checked") == "checked") {
				$("#radioCompanyNotation01").parent().addClass("gesecond-checked");
				$("#radioCompanyNotation02").parent().removeClass("gesecond-checked");
				$("#radioCompanyNotation01").parent().removeClass("gesecond-disabled");
			} else if ($("#radioCompanyNotation02").attr("checked") == "checked") {
				$("#radioCompanyNotation02").parent().addClass("gesecond-checked");
				$("#radioCompanyNotation01").parent().removeClass("gesecond-checked");
				$("#radioCompanyNotation02").parent().removeClass("gesecond-disabled");
			}
			if (""!=dunsNo && null!=dunsNo && "null"!=dunsNo){
				//法人名ｶﾅ
				$('#contractCompanyNameKana').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
				//代表電話番号
				if("1"==$('#isInputTelFromTSRSearch').val()){
					$('#mainTelVal01').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
					$('#mainTelVal02').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
					$('#mainTelVal03').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
				} else if(""==$('#isInputTelFromTSRSearch').val()){
					$('#mainTelVal01').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
					$('#mainTelVal02').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
					$('#mainTelVal03').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
				}
			} else {
				//法人名ｶﾅ
				$('#contractCompanyNameKana').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
				//代表電話番号
				$('#mainTelVal01').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
				$('#mainTelVal02').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
				$('#mainTelVal03').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
			}
		} else {
			$('.gesecond-company-address-kana').css({'display':'block'});
			$('.searchAddressForA027').css({'display':'inline'});
			$('.gesecond-button-width-142').css({'display':'inline'});
			$('.gesecond-select-company-name').removeAttr("disabled").closest("label").removeClass("gesecond-disabled");
			$('#contractCompanyName').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
			$('#contractCompanyNameKana').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
			$('#mainTelVal01').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
			$('#mainTelVal02').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
			$('#mainTelVal03').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
			$('#zipNumVal01').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
			$('#zipNumVal02').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
			$('#keiJuSho2').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
			$('#keiJuSho_N2').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
			$('small#gesecond-zip-message1,small#gesecond-zip-message2,small#gesecond-zip-message3').css({'display':'inline'});
			$('.gesecond-zip-number-search,.gesecond-zip-number').css({'display':'block'});
		}
	};
	//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END
});
