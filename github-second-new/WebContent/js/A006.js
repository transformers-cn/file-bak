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
		if ((flg == 'DWN' || flg == 'SEL')) { 
			document.forms["A006Form"].elements["mode"].value = flg;
		    // MOD BY HUDONG FOR SBK[0006100057] START
			//document.forms["A006Form"].elements["a006VO.knjSkkanji"].value = fnTrimSpace( document.forms["A006Form"].elements["a006VO.knjSkkanji"].value );
			//document.forms["A006Form"].elements["a006VO.kensakuKeiyakusyaName"].value = 
			//fnConvertForSearch( document.forms["A006Form"].elements["a006VO.kensakuKeiyakusyaName"].value );
			if (typeof(document.forms["A006Form"].elements["a006VO.knjSkkanji"]) != 'undefined' && 
				typeof(document.forms["A006Form"].elements["knjSkkanji"]) != 'undefined') {
				document.forms["A006Form"].elements["a006VO.knjSkkanji"].value = fnTrimSpace( document.forms["A006Form"].elements["knjSkkanji"].value );			
			}
			if (typeof(document.forms["A006Form"].elements["a006VO.kensakuKeiyakusyaName"]) != 'undefined' && 
				typeof(document.forms["A006Form"].elements["kensakuKeiyakusyaName"]) != 'undefined') {
				document.forms["A006Form"].elements["a006VO.kensakuKeiyakusyaName"].value = 
					fnConvertForSearch( document.forms["A006Form"].elements["kensakuKeiyakusyaName"].value );
			}						
		    // MOD BY HUDONG FOR SBK[0006100057] END
			
			if (flg == 'DWN') {
				checkSubmitFlg = false;
				// Add by Sunjiayang For GEA3-SECOND No.6 2014/08/22 Start
				if(document.forms["A006Form"].elements["itemsCount"].value >= 1500) {
					alert("出力にお時間が掛かる場合がございます。しばらくお待ち下さい。");				
				}
				// Add by Sunjiayang For GEA3-SECOND No.6 2014/08/22 End
			}			
			document.forms["A006Form"].submit();
		} else if (flg == 'SEL2') {
			document.forms["A006Form"].elements["mode"].value = 'SEL';
		    // MOD BY HUDONG FOR SBK[0006100057] START
			//document.forms["A006Form"].elements["a006VO.knjKenkeinam"].value = 
			//fnConvertForSearch( document.forms["A006Form"].elements["a006VO.knjKenkeinam"].value );
			document.forms["A006Form"].elements["a006VO.knjKenkeinam"].value = 
			fnConvertForSearch( document.forms["A006Form"].elements["knjKenkeinam"].value );
			
			document.forms["A006Form"].elements["a006VO.ankKentelno"].value = document.forms["A006Form"].elements["ankKentelno"].value;
		    // MOD BY HUDONG FOR SBK[0006100057] END
			document.forms["A006Form"].submit();			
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
    // DEL BY HUDONG 20110118 START
    // MOD BY HUDONG FOR SBK[0006100057] START
    // 清音処理を行う
    //beforechg = convertSeionICR030(beforechg);
    // MOD BY HUDONG FOR SBK[0006100057] END
    // DEL BY HUDONG 20110118 END
    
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
function citation(_kokno,_sumCd,keiyakuId) {

	//google analytics 20140422 追加
	var googleKyNo = $("#" + keiyakuId).text();
	sendEvents( "geEventCommon" ,"「引用」ボタンを押下,契約番号" + googleKyNo);
	//google analytics 20140422 追加

	var ua = navigator.userAgent.toLowerCase();
	if (ua.match(/ipad/i) == "ipad") {
		window.parent.setContract(_kokno,_sumCd);
		window.parent.resetKeiyakuArea();
	} else {
		window.opener.setContract(_kokno,_sumCd);
		window.close();
	}
}
/**********************************************************************
 * 関数名	：selKaiyaku()
 * 引数		：ankkeieigcd
 * 引数		：ankkeino
 * 引数		：ankkenno
 * 引数		：ankgkbn
 * 引数		：ankkokno
 * 戻り値	：なし 
 * 機能説明	：選択クリック処理.
 **********************************************************************/
function selKaiyaku(ankkeieigcd,ankkeino,ankgkbn,keiyakuId) {

	//google analytics 20140422 追加
	var googleKyNo = $("#" + keiyakuId).text();
	sendEvents( "geEventCommon" ,"「選択」ボタンを押下,契約番号" + googleKyNo);
	//google analytics 20140422 追加

	var ua = navigator.userAgent.toLowerCase();
	var knjKenkeinamFlg = document.forms["A006Form"].elements["knjKenkeinamFlg"].value;
	if (ua.match(/ipad/i) == "ipad") {
		window.parent.setKaiyaku(ankkeieigcd,ankkeino,ankgkbn,knjKenkeinamFlg);
		window.parent.resetKeiyakuArea();
	} else {
		window.opener.setKaiyaku(ankkeieigcd,ankkeino,ankgkbn,knjKenkeinamFlg);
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

function sinkiMosikomi(mosikomiFlg,typeSelect,ankKokno,sumCd,keiyakuId) {
	
	//google analytics 20140422 追加
	var googleKyNo = $("#" + keiyakuId).text() ;
	sendEvents( "geEventCommon" ,"「新規審査申込」ボタンを押下,契約番号" + googleKyNo);
	//google analytics 20140422 追加
	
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

// ADD BY JIANGHAORAN 20131125 FOR GU_OPTION START
function showCanntSelMsg(spanId,selBtnFlag,keiyakuId) {

	//google analytics 20140422 追加
	var googleKyNo = $("#" + keiyakuId).text() ;
	sendEvents( "geEventCommon" ,"「選択」ボタンを押下,契約番号" + googleKyNo);
	//google analytics 20140422 追加

	var msg_01 = "GU解約出来ない契約となります。詳細は確認番号["
	var msg_02 = "]にて当社営業担当へお問い合わせください。";
	document.getElementById(spanId).innerHTML = msg_01 + selBtnFlag + msg_02;
}
// ADD BY JIANGHAORAN 20131125 FOR GU_OPTION END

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
			document.forms["A006Form"].elements["a006VO.kensakuKeiyakusyaName"].value = 
					fnConvertForSearch( document.forms["A006Form"].elements["kensakuKeiyakusyaName"].value );
			document.forms["A006Form"].elements["mode"].value = 'SEL';
			document.forms["A006Form"].submit();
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
			document.forms["A006Form"].elements["a006VO.kensakuKeiyakusyaName"].value = 
					fnConvertForSearch( document.forms["A006Form"].elements["kensakuKeiyakusyaName"].value );
			document.forms["A006Form"].elements["mode"].value = 'SEL';
			document.forms["A006Form"].submit();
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
			document.forms["A006Form"].elements["mode"].value = 'SEL';
		    // MOD BY HUDONG FOR SBK[0006100057] START
			//document.forms["A006Form"].elements["a006VO.knjKenkeinam"].value = 
			//fnConvertForSearch( document.forms["A006Form"].elements["a006VO.knjKenkeinam"].value );
			document.forms["A006Form"].elements["a006VO.knjKenkeinam"].value = 
			fnConvertForSearch( document.forms["A006Form"].elements["knjKenkeinam"].value );
		    // MOD BY HUDONG FOR SBK[0006100057] END
			document.forms["A006Form"].submit();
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
			document.forms["A006Form"].elements["mode"].value = 'SEL';
		    // MOD BY HUDONG FOR SBK[0006100057] START
			//document.forms["A006Form"].elements["a006VO.knjKenkeinam"].value = 
			//fnConvertForSearch( document.forms["A006Form"].elements["a006VO.knjKenkeinam"].value );
			document.forms["A006Form"].elements["a006VO.knjKenkeinam"].value = 
			fnConvertForSearch( document.forms["A006Form"].elements["knjKenkeinam"].value );
		    // MOD BY HUDONG FOR SBK[0006100057] END
			document.forms["A006Form"].submit();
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


//グーグルアナリティクス 詳しく見るボタン　トラキング
	$(".googleEventBtn-A006-detail").click(function(){
	
		if($(this).text() == '詳しく見る'){
		
			$(this).parents(".gesecond-toggle-panel").find(".gesecond-form-column").each(function(){
				if($(this).find(".gesecond-form-data-title").text() == "契約番号"){
					
					if( $(this).find(".gesecond-form-data").text() == "" ){
						sendEvents( "geEventCommon" ,"「詳しく見る」ボタンを押下");
					}else{
						sendEvents( "geViewEventKei" ,"「詳しく見る」ボタンを押下,契約番号" + $(this).find(".gesecond-form-data").text());
					}
					
				}
			});
		
		}	
	});
