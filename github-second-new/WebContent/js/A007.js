/**********************************************************************
 *Below is the comment for classification
 *Classification: GE Confidential
 **********************************************************************/
 
 
/**********************************************************************
 * 関数名	：doSubmit()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： SED001LActionを呼び出す。
 **********************************************************************/

jQuery(function($) {
$(".notikomiSearch").click(function () {
	//エラー表示を削除
	$(".gesecond-history-quotation-area p.gesecond-error").remove();
	//契約者名
	var contractorNameVal = $("#contractorNameVal").val();
	var contractorNameVal1 = $("#contractorNameVal1").val();


	
	//契約者名　全角カナ判定 (入力がある場合のみバリデート)
	if (contractorNameVal=="" || contractorNameVal=="半角カナで入力してください。") {
	}else if(contractorNameVal.length>60){
		$("#contractorNameVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角60文字以内で入力ください。</p>');
	} else if ( contractorNameVal !== "" && !contractorNameVal.match(/^[ !#$&()*+,-./0123456789:;=?@ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz|｡｢｣､･ｦｧｨｩｪｫｬｭｮｯｰｱｲｳｴｵｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾅﾆﾇﾈﾉﾊﾋﾌﾍﾎﾏﾐﾑﾒﾓﾔﾕﾖﾗﾘﾙﾚﾛﾜﾝﾞﾟ]*$/)) {
	$("#contractorNameVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角カナで入力してください。</p>');	
	}
	if (contractorNameVal1=="" || contractorNameVal1=="全角カナで入力してください") {
	}else if( contractorNameVal1.length>60){
		$("#contractorNameVal1").addClass("gesecond-error").parent().append('<p class="gesecond-error">全角30文字以内で入力ください。</p>');
	} else if ( contractorNameVal1 !== "" && !ChkZenkakuAll(contractorNameVal1)) {
	$("#contractorNameVal1").addClass("gesecond-error").parent().append('<p class="gesecond-error">全角で入力してください。</p>');	
	}
	if($(".gesecond-history-quotation-area p.gesecond-error").size() > 0){
		$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
		return false;
		}
		else {
		//エラーが無い際にform[name="_dummy_"]をサブミット
			$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
			$('#loading-wrapper').height($("body").height());
			$('#loading-wrapper').width($("body").width());
			setTimeout(function(){
			$('form[name="_dummy_"]').submit();
			}, 1000);
	
			$(window).unload(function(){
			$("#loading").remove();
		});
			document.forms["A007Form"].elements["mode"].value = 'SEL';
			document.forms["A007Form"].submit();
				if (document.forms["A007Form"].elements["knjStatus"].value == null || document.forms["A007Form"].elements["knjStatus"].value == "") {
					document.forms["A007Form"].elements["knjStatus"].value = "0";
				}
				if (document.forms["A007Form"].elements["requestMonth"].value == null || document.forms["A007Form"].elements["requestMonth"].value == "") {
					document.forms["A007Form"].elements["requestMonth"].value = "0";
				}
				
				if ($("#selectSearchResults").val() == null || $("#selectSearchResults").val() == "") {
					$("#selectSearchResults").val("10");
				}
				
		}
		
		
});
$(".notikomishow").change(function () {
	//エラー表示を削除
	$(".gesecond-history-quotation-area p.gesecond-error").remove();
	//契約者名
	var contractorNameVal = $("#contractorNameVal").val();
	var contractorNameVal1 = $("#contractorNameVal1").val();
	


	
	
	//契約者名　全角カナ判定 (入力がある場合のみバリデート)
	if (contractorNameVal=="" || contractorNameVal=="半角カナで入力してください。") {
	}else if(contractorNameVal.length>60){
		$("#contractorNameVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角60文字以内で入力ください。</p>');
	} else if ( contractorNameVal !== "" && !contractorNameVal.match(/^[ !#$&()*+,-./0123456789:;=?@ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz|｡｢｣､･ｦｧｨｩｪｫｬｭｮｯｰｱｲｳｴｵｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾅﾆﾇﾈﾉﾊﾋﾌﾍﾎﾏﾐﾑﾒﾓﾔﾕﾖﾗﾘﾙﾚﾛﾜﾝﾞﾟ]*$/)) {
	$("#contractorNameVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角カナで入力してください。</p>');	
	}
	if (contractorNameVal1=="" || contractorNameVal1=="全角カナで入力してください") {
	}else if(contractorNameVal1.length>60){
		$("#contractorNameVal1").addClass("gesecond-error").parent().append('<p class="gesecond-error">全角30文字以内で入力ください。</p>');
	} else if ( contractorNameVal1 !== "" && !ChkZenkakuAll(contractorNameVal1)) {
	$("#contractorNameVal1").addClass("gesecond-error").parent().append('<p class="gesecond-error">全角で入力してください。</p>');	
	}
	
	if($(".gesecond-history-quotation-area p.gesecond-error").size() > 0){
		$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
		return false;
		}
		else {
			$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
				$('#loading-wrapper').height($("body").height());
				$('#loading-wrapper').width($("body").width());
				setTimeout(function(){
				$('form[name="_dummy_"]').submit();
				}, 1000);
		
				$(window).unload(function(){
				$("#loading").remove();
			});
				document.forms["A007Form"].elements["mode"].value = 'SEL';
				document.forms["A007Form"].submit();
				if (document.forms["A007Form"].elements["knjStatus"].value == null || document.forms["A007Form"].elements["knjStatus"].value == "") {
					document.forms["A007Form"].elements["knjStatus"].value = "0";
				}
				if (document.forms["A007Form"].elements["requestMonth"].value == null || document.forms["A007Form"].elements["requestMonth"].value == "") {
					document.forms["A007Form"].elements["requestMonth"].value = "0";
				}
				
				if ($("#selectSearchResults").val() == null || $("#selectSearchResults").val() == "") {
					$("#selectSearchResults").val("10");
				}
			
			function redisplay(msg) {
					
					alert(msg);
			}
		}	
		
});
$(".notikomixin").click(function () { 

            $("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
			$('#loading-wrapper').height($("body").height());
			$('#loading-wrapper').width($("body").width());
			setTimeout(function(){
				$('form[name="_dummy_"]').submit();
			}, 1000);
	
			$(window).unload(function(){
				$("#loading").remove();
			});
		
});


//グーグルアナリティクス 詳しく見るボタン　トラキング
	$(".googleEventBtn-A007-detail").click(function(){
	
		if($(this).text() == '詳しく見る'){
		
			$(this).parents(".gesecond-toggle-panel").find(".gesecond-form-column").each(function(){
				if($(this).find(".gesecond-form-data-title").text() == "承認番号"){
					
					if( $(this).find(".gesecond-form-data").text() == "" ){
						sendEvents( "geEventCommon" ,"「詳しく見る」ボタンを押下");
					}else{
						sendEvents( "geViewEventMo" ,"「詳しく見る」ボタンを押下,整理番号" + $(this).find(".gesecond-form-data").text());
					}
					
				}
			});
		
		}	
	});

//グーグルアナリティクス PDFボタン　トラキング
	$(".googleEventBtn-A007-PDF").click(function(){
		var tempStr = $(this).attr("onclick").split("aplNo=")[1];

		sendEvents( "geEventCommon" ,"「" + $(this).attr("value") + "」ボタンを押下,整理番号" + tempStr.substr(0,10));	
	});

//グーグルアナリティクス 申し込み変更ボタン　トラキング
	$(".googleEventBtn-A007-mosikomi").click(function(){
		var tempStr = $(this).attr("onclick").split("&")[1];

		sendEvents( "geEventCommon" ,"「" + $(this).attr("value") + "」ボタンを押下,整理番号" + tempStr.split("=")[1]);	
	});


});



