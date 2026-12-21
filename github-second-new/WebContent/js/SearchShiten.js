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
function doSubmit(flg) {
	if (checkSubmit()) {
		if ((flg == 'DWN' || flg == 'SEL' || flg == 'HONTEN')) { 
			document.forms["SearchShitenForm"].elements["mode"].value = flg;
			if (typeof(document.forms["SearchShitenForm"].elements["a006VO.knjSkkanji"]) != 'undefined' && 
				typeof(document.forms["SearchShitenForm"].elements["knjSkkanji"]) != 'undefined') {
				document.forms["SearchShitenForm"].elements["a006VO.knjSkkanji"].value = fnTrimSpace( document.forms["SearchShitenForm"].elements["knjSkkanji"].value );			
			}
			if (typeof(document.forms["SearchShitenForm"].elements["a006VO.kensakuKeiyakusyaName"]) != 'undefined' && 
				typeof(document.forms["SearchShitenForm"].elements["kensakuKeiyakusyaName"]) != 'undefined') {
				document.forms["SearchShitenForm"].elements["a006VO.kensakuKeiyakusyaName"].value = 
					fnConvertForSearch( document.forms["SearchShitenForm"].elements["kensakuKeiyakusyaName"].value );
			}						
			if (flg == 'DWN') {
				checkSubmitFlg = false;
			}			
			if(flg == 'HONTEN'){
				document.forms["SearchShitenForm"].action = "A006.do?mode=DWN&hontenFlag=1";
			}
			document.forms["SearchShitenForm"].submit();
		} else if (flg == 'SEL2') {
			document.forms["SearchShitenForm"].elements["mode"].value = 'SEL';
			document.forms["SearchShitenForm"].elements["a006VO.knjKenkeinam"].value = 
			fnConvertForSearch( document.forms["SearchShitenForm"].elements["knjKenkeinam"].value );
			
			document.forms["SearchShitenForm"].elements["a006VO.ankKentelno"].value = document.forms["SearchShitenForm"].elements["ankKentelno"].value;
			document.forms["SearchShitenForm"].submit();			
		} 		
	}
}

/**********************************************************************
 * 関数名	：fnConvertForSearch()
 * 引数		：srcStr
 * 戻り値	：String
 * 機能説明	：清音処理する。
 **********************************************************************/
function  fnConvertForSearch( srcStr )
{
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
/**********************************************************************
 * 関数名	：citation()
 * 引数		：_kokno
 * 戻り値	：なし 
 * 機能説明	：引用クリック処理.
 **********************************************************************/
function citation(_kokno,_sumCd) {
	var ua = navigator.userAgent.toLowerCase();
	if (ua.match(/ipad/i) == "ipad") {
		window.parent.setContract(_kokno,_sumCd);
		window.parent.resetKeiyakuArea();
	} else {
		window.opener.setContract(_kokno,_sumCd);
		window.close();
	}
}
/*******************************************************************************
 * 関数名 ：changeZenkakuToHankaku() 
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
 * 関数名 ：replaceWord() 
 * 引数 ：word(入力文字列) 
 *      ：beforeWord(変換しなければならない文字列)
 *      ：afterWord(指定文字列) 戻り値 ：ret (英語全角大文字を小文字に変換した文字列) 
 * 機能説明：変換しなければならない文字列を指定文字列に変換する
 ******************************************************************************/
function replaceWord(word, beforeWord, afterWord) {
    for ( var i = 0; i < word.length; i++) {
        var c = word.charAt(i);
        len1 = beforeWord.indexOf(c);
        if (len1 > -1) {
            word = word.replace(c, afterWord.charAt(len1));
        }
    }
    return word;
}

function sinkiMosikomi(mosikomiFlg,typeSelect,ankKokno,sumCd) {
	
	$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
	$('#loading-wrapper').height($("body").height());
	$('#loading-wrapper').width($("body").width());
	setTimeout(function(){
		$('#sinkiFlg').val("1");
		$('#ankUkehou').val(mosikomiFlg);
		$('#typeSelect').val(typeSelect);
		$('#acc_cd').val(ankKokno);
		$('#sumCd').val(sumCd);
		$('#A006Form').attr("action","A026.do?mode=INI");
		$('#A006Form').submit();
	}, 1000);

	$(window).unload(function(){
		$("#loading").remove();
	});
}

jQuery(function($) {
$(".historySearch").click(function () {
	//エラー表示を削除
	$(".gesecond-history-quotation-area p.gesecond-error").remove();
	//半角カナ
	var contractorNameVal = $("#contractorNameVal").val();
	
	var recognitionNumVal = $(".chknocapsonly10").val();

	
	//電話番号
	var contractorTelVal01 = document.getElementById("contractorTelVal01").value;
	var contractorTelVal02 = document.getElementById("contractorTelVal02").value;
	var contractorTelVal03 = document.getElementById("contractorTelVal03").value;
	
	//契約者名　半角カナ判定 (入力がある場合のみバリデート)
	if (contractorNameVal=="" || contractorNameVal=="半角カナで入力してください") {
	}else if(contractorNameVal.length>30){
		$("#contractorNameVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角30文字以内で入力ください。</p>');
	} else if ( contractorNameVal !== "" && !contractorNameVal.match(/^[ !#$&()*+,-./0123456789:;=?@ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz|｡｢｣､･ｦｧｨｩｪｫｬｭｮｯｰｱｲｳｴｵｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾅﾆﾇﾈﾉﾊﾋﾌﾍﾎﾏﾐﾑﾒﾓﾔﾕﾖﾗﾘﾙﾚﾛﾜﾝﾞﾟ]*$/) ) {
	$("#contractorNameVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角カナで入力してください。</p>');	
	}
	
	
	//電話番号　半角数字判定 (入力がある場合のみバリデート)
	if ( (contractorTelVal01=="") &&  (contractorTelVal02=="") &&  (contractorTelVal03=="")) {
		
	} else if ( (contractorTelVal01 !== "" && !contractorTelVal01.match(/^[0-9]+$/))
		||(contractorTelVal02 !== "" && !contractorTelVal02.match(/^[0-9]+$/))
		||(contractorTelVal03 !== "" && !contractorTelVal03.match(/^[0-9]+$/))
		) {
		$("#contractorTelVal01,#contractorTelVal02,#contractorTelVal03").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力してください。</p>');
	}
	
	
	//10桁の半角数字判定 (入力がある場合のみバリデート)
	if (recognitionNumVal=="" || recognitionNumVal=="半角数字10桁") {
	} else if( !recognitionNumVal.match(/^[0-9]+$/)) {
		$(".chknocapsonly10").addClass("gesecond-error").parent().append('<p class="gesecond-error">10桁の半角数字で入力してください。</p>');
	} else if ( recognitionNumVal.length != 10) {
		$(".chknocapsonly10").addClass("gesecond-error").parent().append('<p class="gesecond-error">10桁の半角数字で入力してください。</p>');
	}

	
	if($(".gesecond-history-quotation-area p.gesecond-error").size() > 0){
		return false;
		}
		else {
			document.forms["SearchShitenForm"].elements["a006VO.kensakuKeiyakusyaName"].value = 
					fnConvertForSearch( document.forms["SearchShitenForm"].elements["kensakuKeiyakusyaName"].value );
			document.forms["SearchShitenForm"].elements["mode"].value = 'SEL';
			document.forms["SearchShitenForm"].submit();
		}
		if($("p.gesecond-error").size() > 0){
				$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
				return false;
		}
		//エラーが無い際にform[name="_dummy_"]をサブミット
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
			
		}
		
});
$(".historySearchChange").change(function () {
	//エラー表示を削除
	$(".gesecond-history-quotation-area p.gesecond-error").remove();
	//契約者名
	var contractorNameVal = $("#contractorNameVal").val();
	
	var recognitionNumVal = $(".chknocapsonly10").val();

	
	//電話番号
	var contractorTelVal01 = document.getElementById("contractorTelVal01").value;
	var contractorTelVal02 = document.getElementById("contractorTelVal02").value;
	var contractorTelVal03 = document.getElementById("contractorTelVal03").value;
	
	//契約者名　半角カナ判定 (入力がある場合のみバリデート)
	if (contractorNameVal=="" || contractorNameVal=="半角カナで入力してください") {
	}else if(contractorNameVal.length>30){
		$("#contractorNameVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角30文字以内で入力ください。</p>');
	} else if ( contractorNameVal !== "" && !contractorNameVal.match(/^[ !#$&()*+,-./0123456789:;=?@ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz|｡｢｣､･ｦｧｨｩｪｫｬｭｮｯｰｱｲｳｴｵｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾅﾆﾇﾈﾉﾊﾋﾌﾍﾎﾏﾐﾑﾒﾓﾔﾕﾖﾗﾘﾙﾚﾛﾜﾝﾞﾟ]*$/) ) {
	$("#contractorNameVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角カナで入力してください。</p>');	
	}
	
	
	//電話番号　半角数字判定 (入力がある場合のみバリデート)
	if ( (contractorTelVal01=="") &&  (contractorTelVal02=="") &&  (contractorTelVal03=="")) {
		
	} else if ( (contractorTelVal01 !== "" && !contractorTelVal01.match(/^[0-9]+$/))
		||(contractorTelVal02 !== "" && !contractorTelVal02.match(/^[0-9]+$/))
		||(contractorTelVal03 !== "" && !contractorTelVal03.match(/^[0-9]+$/))
		) {
		$("#contractorTelVal01,#contractorTelVal02,#contractorTelVal03").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力してください。</p>');
	}
	
	
	//10桁の半角数字判定 (入力がある場合のみバリデート)
	if (recognitionNumVal=="" || recognitionNumVal=="半角数字10桁") {
	} else if( !recognitionNumVal.match(/^[0-9]+$/)) {
		$(".chknocapsonly10").addClass("gesecond-error").parent().append('<p class="gesecond-error">10桁の半角数字で入力してください。</p>');
	} else if ( recognitionNumVal.length != 10) {
		$(".chknocapsonly10").addClass("gesecond-error").parent().append('<p class="gesecond-error">10桁の半角数字で入力してください。</p>');
	}

	
	if($(".gesecond-history-quotation-area p.gesecond-error").size() > 0){
		return false;
		}
		else {
			document.forms["SearchShitenForm"].elements["a006VO.kensakuKeiyakusyaName"].value = 
					fnConvertForSearch( document.forms["SearchShitenForm"].elements["kensakuKeiyakusyaName"].value );
			document.forms["SearchShitenForm"].elements["mode"].value = 'SEL';
			document.forms["SearchShitenForm"].submit();
		}
		if($("p.gesecond-error").size() > 0){
				$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
				return false;
		}
		//エラーが無い際にform[name="_dummy_"]をサブミット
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
			
		}
		
});
$(".historyshow").click(function () {
	//エラー表示を削除
	$(".gesecond-history-quotation-area p.gesecond-error").remove();
	//契約者名
	var contractorNameVal = $("#contractorNameVal").val();
	
	var recognitionNumVal = $(".chknocapsonly10").val();

	
	//電話番号
	var contractorTelVal01 = document.getElementById("contractorTelVal01").value;
	var contractorTelVal02 = document.getElementById("contractorTelVal02").value;
	var contractorTelVal03 = document.getElementById("contractorTelVal03").value;
	
	//契約者名　半角カナ判定 (入力がある場合のみバリデート)
	if (contractorNameVal=="" || contractorNameVal=="半角カナで入力してください") {
	}else if(contractorNameVal.length>30){
		$("#contractorNameVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角30文字以内で入力ください。</p>');
	} else if ( contractorNameVal !== "" && !contractorNameVal.match(/^[ !#$&()*+,-./0123456789:;=?@ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz|｡｢｣､･ｦｧｨｩｪｫｬｭｮｯｰｱｲｳｴｵｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾅﾆﾇﾈﾉﾊﾋﾌﾍﾎﾏﾐﾑﾒﾓﾔﾕﾖﾗﾘﾙﾚﾛﾜﾝﾞﾟ]*$/) ) {
	$("#contractorNameVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角カナで入力してください。</p>');	
	}
	
	
	//電話番号　半角数字判定 (入力がある場合のみバリデート)
	if ( (contractorTelVal01=="") &&  (contractorTelVal02=="") &&  (contractorTelVal03=="")) {
		
	} else if ( (contractorTelVal01 !== "" && !contractorTelVal01.match(/^[0-9]+$/))
		||(contractorTelVal02 !== "" && !contractorTelVal02.match(/^[0-9]+$/))
		||(contractorTelVal03 !== "" && !contractorTelVal03.match(/^[0-9]+$/))
		) {
		$("#contractorTelVal01,#contractorTelVal02,#contractorTelVal03").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力してください。</p>');
	}
	
	
	//10桁の半角数字判定 (入力がある場合のみバリデート)
	if (recognitionNumVal=="" || recognitionNumVal=="半角数字10桁") {
	} else if( !recognitionNumVal.match(/^[0-9]+$/)) {
		$(".chknocapsonly10").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力ください。</p>');
	} else if ( recognitionNumVal.length != 10) {
		$(".chknocapsonly10").addClass("gesecond-error").parent().append('<p class="gesecond-error">10桁の半角数字で入力してください。</p>');
	}

	
	if($(".gesecond-history-quotation-area p.gesecond-error").size() > 0){
		return false;
		}
		else {
			document.forms["SearchShitenForm"].elements["mode"].value = 'SEL';
			document.forms["SearchShitenForm"].elements["a006VO.knjKenkeinam"].value = 
			fnConvertForSearch( document.forms["SearchShitenForm"].elements["knjKenkeinam"].value );
			document.forms["SearchShitenForm"].submit();
		}
		if($("p.gesecond-error").size() > 0){
				$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
				return false;
		}
		//エラーが無い際にform[name="_dummy_"]をサブミット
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
			
		}
		
});
$(".historyshowChange").change(function () {
	//エラー表示を削除
	$(".gesecond-history-quotation-area p.gesecond-error").remove();
	//契約者名
	var contractorNameVal = $("#contractorNameVal").val();
	
	var recognitionNumVal = $(".chknocapsonly10").val();

	
	//電話番号
	var contractorTelVal01 = document.getElementById("contractorTelVal01").value;
	var contractorTelVal02 = document.getElementById("contractorTelVal02").value;
	var contractorTelVal03 = document.getElementById("contractorTelVal03").value;
	
	//契約者名　半角カナ判定 (入力がある場合のみバリデート)
	if (contractorNameVal=="" || contractorNameVal=="半角カナで入力してください") {
	}else if(contractorNameVal.length>30){
		$("#contractorNameVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角30文字以内で入力ください。</p>');
	} else if ( contractorNameVal !== "" && !contractorNameVal.match(/^[ !#$&()*+,-./0123456789:;=?@ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz|｡｢｣､･ｦｧｨｩｪｫｬｭｮｯｰｱｲｳｴｵｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾅﾆﾇﾈﾉﾊﾋﾌﾍﾎﾏﾐﾑﾒﾓﾔﾕﾖﾗﾘﾙﾚﾛﾜﾝﾞﾟ]*$/) ) {
	$("#contractorNameVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角カナで入力してください。</p>');	
	}
	
	
	//電話番号　半角数字判定 (入力がある場合のみバリデート)
	if ( (contractorTelVal01=="") &&  (contractorTelVal02=="") &&  (contractorTelVal03=="")) {
		
	} else if ( (contractorTelVal01 !== "" && !contractorTelVal01.match(/^[0-9]+$/))
		||(contractorTelVal02 !== "" && !contractorTelVal02.match(/^[0-9]+$/))
		||(contractorTelVal03 !== "" && !contractorTelVal03.match(/^[0-9]+$/))
		) {
		$("#contractorTelVal01,#contractorTelVal02,#contractorTelVal03").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力してください。</p>');
	}
	
	
	//10桁の半角数字判定 (入力がある場合のみバリデート)
	if (recognitionNumVal=="" || recognitionNumVal=="半角数字10桁") {
	} else if( !recognitionNumVal.match(/^[0-9]+$/)) {
		$(".chknocapsonly10").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力ください。</p>');
	} else if ( recognitionNumVal.length != 10) {
		$(".chknocapsonly10").addClass("gesecond-error").parent().append('<p class="gesecond-error">10桁の半角数字で入力してください。</p>');
	}

	
	if($(".gesecond-history-quotation-area p.gesecond-error").size() > 0){
		return false;
		}
		else {
			document.forms["SearchShitenForm"].elements["mode"].value = 'SEL';
			document.forms["SearchShitenForm"].elements["a006VO.knjKenkeinam"].value = 
			fnConvertForSearch( document.forms["SearchShitenForm"].elements["knjKenkeinam"].value );
			document.forms["SearchShitenForm"].submit();
		}
		if($("p.gesecond-error").size() > 0){
				$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
				return false;
		}
		//エラーが無い際にform[name="_dummy_"]をサブミット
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
			
		}
		
});
$(".historyclose").click(function () {
	var ua = navigator.userAgent.toLowerCase();
	if (ua.match(/ipad/i) == "ipad") {
		window.parent.resetKeiyakuArea();
	} else {
		window.close();
	}
	return true;
});

});


