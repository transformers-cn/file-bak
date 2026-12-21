//Classification: GE Confidential
/**
*
* File Name: A034.js (オプション情報)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/10/15			Jiangmq		新規作成
*	2.0		2014/03/19			Jiangmq		GEA3_SECOND No.15:想定残高（後）=0の場合、該当の既契約は、ＧＵ対象外です
*	3.0		2014/04/02			Jiangmq		GEA3_SECOND No.30:最終引落日の選択が既契約の最終支払日を超えても選択できてしまう。最終支払日を超えた引落日の選択はできないようにした方が良いと思われます。
*	4.0		2014/07/22			SunJiaYang	GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ）
**/
jQuery(function($) {

	//入力し直す際エラー表示をリセット
	$(".validate").focus(function () {
		$(this).removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
	
	});

	//オプションの戻るボタンonclick
	$('#goBackButton').click(function(){
		loadingWrapper();
		var aplNo = document.forms["A034Form"].elements["mousikomi.aplNo"].value;
		document.forms["A034Form"].action = "A031.do?mode=REF&aplNo="+aplNo;
		document.forms["A034Form"].submit();
	});
	
	// 再選択ボタン
	$(".selectAgain").click(function () {
		if (document.A031Form.radioNeedReceiptY.checked) {
			document.forms["A034Form"].elements["mousikomi.pdfdistinguish"].value = "1";
		} else {
			document.forms["A034Form"].elements["mousikomi.pdfdistinguish"].value = "0";
		}
		if (document.A031Form.radioNeedGradeupY.checked) {
			document.forms["A034Form"].elements["mousikomi.noMoneyFlg"].value = "1";
		} else {
			document.forms["A034Form"].elements["mousikomi.noMoneyFlg"].value = "0";
		}
		//Add by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ） 2014/07/22 Start
		if (document.A031Form.radioStoreControlY.checked) {
			document.forms["A034Form"].elements["mousikomi.pdfstoreFlg"].value = "1";
		} else {
			document.forms["A034Form"].elements["mousikomi.pdfstoreFlg"].value = "0";
		}
		if (document.A031Form.radioKabaPageY.checked) {
			document.forms["A034Form"].elements["mousikomi.pdfcoverFlg"].value = "1";
		} else {
			document.forms["A034Form"].elements["mousikomi.pdfcoverFlg"].value = "0";
		}
		//Add by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ） 2014/07/22 End
		var ua = navigator.userAgent.toLowerCase();
		var applicantKanaNM = document.forms["A034Form"].elements["mousikomi.gu_moushikananam"].value;
		var aplAmt = document.forms["A034Form"].elements["mousikomi.aplAmt"].value;
		// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/10/06 Start
		var syakukinmuKana = document.forms["A034Form"].elements["mousikomi.syakukinmuKana"].value;
   		if (ua.match(/ipad/i) == "ipad") {
   			var src = encodeURI(encodeURI("A006.do?applicantKanaNM=" + applicantKanaNM + "&aplAmt=" + aplAmt + "&syakukinmuKana=" + syakukinmuKana));
   			window.frames["kaiyakuAreaFrame"].location = src ;
			loadingWrapper();
   		} else {
			popUpWindow(encodeURI(encodeURI("A006.do?applicantKanaNM=" + applicantKanaNM + "&aplAmt=" + aplAmt + "&syakukinmuKana=" + syakukinmuKana)),"1000","680",0,0,0,1,0,0,window.screenTop,window.screenLeft);
		}
		// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/10/06 End
	});
	
	// ADD 2014/04/02 jiangmq For GEA3-SECOND No.30 Start
	if ($("#mode").val() == "KAIYAKU" && $("#hikiOtoshimonth_id")) {
		if ($("#optionDelValue").val() != null && $("#optionDelValue").val() != "") {
			var arryOptionDelValue = $("#optionDelValue").val().split(',');
			for (i =0; i < arryOptionDelValue.length; i ++) {
				$("#hikiOtoshimonth_id option[value=" + arryOptionDelValue[i] + "]").remove();
			}
		}
	}
	// ADD 2014/04/02 jiangmq For GEA3-SECOND No.30 End
});

function printKeiyakusyo() {

	//エラー表示を削除
	$("p.gesecond-error").remove();
	$("body *").removeClass("gesecond-error");
	//Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/25 Start
	var applicantCls = document.forms["A034Form"].elements["mousikomi.applicantcls"].value;
	//法人の場合
	if(applicantCls == '3'){
		var yakusyokuKana = document.getElementById("yakusyokuKana").value;
		//役職名10桁以内
		if (yakusyokuKana.length > 10) {
			$("#yakusyokuKana").addClass("gesecond-error").parent().append('<p class="gesecond-error" align="left">役職名は10桁以内で入力ください。</p>');
		}
		var yakusyokuKanzi = document.getElementById("yakusyokuKanzi").value;
		//代表者名9桁以内
		if (yakusyokuKanzi.length > 9) {
			$("#yakusyokuKanzi").addClass("gesecond-error").parent().append('<p class="gesecond-error" align="left">代表者名は9桁以内で入力ください。</p>');
		}
	}
	//Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/25 End	
	//GU機能利用できるフラグ
	var kaiyakuChkFlg = document.forms["A034Form"].elements["kaiyakuChkFlg"].value;

	//google analytics 対応 20140408 start
	//GU選択かどうか判断フラグ
	var googleGUFlg = "0";
	//google analytics 対応 20140408 end

	if (kaiyakuChkFlg == '1') {
		//google analytics 対応 20140408 start
		//GUで出力かどうか
		if (document.getElementById("radioNeedGradeupY").checked){
			googleGUFlg = "1";
		}
		//google analytics 対応 20140408 end
	
		//解約対象選択しているかどうか。
		var kaiyakuFlg = document.forms["A034Form"].elements["mousikomi.kaiyakuFlg"].value;
		if (document.getElementById("radioNeedGradeupY").checked && (kaiyakuFlg == null || kaiyakuFlg == '')) {
			$("#kaiyakuFuyo").append('<p class="gesecond-error" align="left">解約の対象契約が選択されていません。</p>');
		} 
		//既契約の最終引落月チェック
		if (kaiyakuFlg == '1' && document.getElementById("hikiOtoshimonth_id").value == '') {
			$("#hikiOtoshimonth_id").addClass("gesecond-error").parent().append('<p class="gesecond-error" id="hikiOtoshimonth_p_id" style="align:left;padding-left: 145px">既契約の最終引落月を選択してください。</p>');
			$("#hikiOtoshimonth_id").focus();
		}
		
		// 解約損害金が０の場合、解約不可
		if ( kaiyakuFlg == '1' &&  document.getElementById("hikiOtoshimonth_id").value !== ''){
			var songaikin_now = document.forms["A034Form"].elements["gu_kaiyakukin1"].value;
			songaikin_now = songaikin_now.substr(0,(parseInt(songaikin_now.length)-1));
			songaikin_now = songaikin_now.replace(/[,]/g,""); 
			//alert(songaikin_now);
			if(songaikin_now < 1 )
			{
		
				alert("解約損害金がゼロです、解約書類は出力できません。");
				return;
			}
		}
	}
	

	// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 start
	var showSecomEmFlg = document.forms["A034Form"].elements["showSecomEmFlg"].value;
	if(showSecomEmFlg == "1"){
		var valRadioEM=$("input[name='radioEM']:checked").val();
		if (valRadioEM == null) {
			$("#secomEm").append('<p class="gesecond-error">EM特約有無を選択してください。</p>');
		} else {
			document.forms["A034Form"].elements["mousikomi.secomEmFlg"].value = valRadioEM;
		}
		
	} else {
		document.forms["A034Form"].elements["mousikomi.secomEmFlg"].value = "0";
	}
	// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 end
	
	//エラーの際の処理
	if($("p.gesecond-error").size() > 0){
			$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
			return false;
	}
	if (document.A031Form.radioNeedReceiptY.checked) {
		document.forms["A034Form"].elements["mousikomi.pdfdistinguish"].value = "1";
	} else {
		document.forms["A034Form"].elements["mousikomi.pdfdistinguish"].value = "0";
	}
	if (document.A031Form.radioBlankMoneyY.checked) {
		document.forms["A034Form"].elements["mousikomi.noMoneyFlg"].value = "1";
	} else {
		document.forms["A034Form"].elements["mousikomi.noMoneyFlg"].value = "0";
	}
	//Add by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ） 2014/07/22 Start
	if (document.A031Form.radioStoreControlY.checked) {
		document.forms["A034Form"].elements["mousikomi.pdfstoreFlg"].value = "1";
	} else {
		document.forms["A034Form"].elements["mousikomi.pdfstoreFlg"].value = "0";
	}
	if (document.A031Form.radioKabaPageY.checked) {
		document.forms["A034Form"].elements["mousikomi.pdfcoverFlg"].value = "1";
	} else {
		document.forms["A034Form"].elements["mousikomi.pdfcoverFlg"].value = "0";
	}
	//Add by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ） 2014/07/22 End
	//google analytics 対応 20140408 start
	if (googleGUFlg == "0") {
		sendEvents("gePdfEvent","「デジタル契約書出力」,整理番号" + document.forms["A034Form"].elements["mousikomi.syoninBango"].value);
	}else if(googleGUFlg == "1") {
		sendEvents("geGuPdfEvent","「GUデジタル契約書出力」,整理番号" + document.forms["A034Form"].elements["mousikomi.syoninBango"].value +
					 ",既契約番号" + document.forms["A034Form"].elements["mousikomi.gu_ankkeino"].value);
	}
	//google analytics 対応 20140408 end

	document.A031Form.action = "KeiyakuSyoPdfOutPut.do?mode=PRT";
	document.A031Form.target = "_blank";
	document.A031Form.submit();
	document.A031Form.target = "_self";
}

function showKaikei(chked) {
	if (chked) {
		// 「既契約選択」画面を表示する
		var ua = navigator.userAgent.toLowerCase();
		var applicantKanaNM = document.forms["A034Form"].elements["mousikomi.gu_moushikananam"].value;
		var aplAmt = document.forms["A034Form"].elements["mousikomi.aplAmt"].value;
		// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/10/06 Start
		var syakukinmuKana = document.forms["A034Form"].elements["mousikomi.syakukinmuKana"].value;
   		if (ua.match(/ipad/i) == "ipad") {
   			var src = encodeURI(encodeURI("A006.do?applicantKanaNM=" + applicantKanaNM + "&aplAmt=" + aplAmt + "&syakukinmuKana=" + syakukinmuKana));
   			window.frames["kaiyakuAreaFrame"].location = src ;
			loadingWrapper();
   		} else {
			popUpWindow(encodeURI(encodeURI("A006.do?applicantKanaNM=" + applicantKanaNM + "&aplAmt=" + aplAmt + "&syakukinmuKana=" + syakukinmuKana)),"1000","680",0,0,0,1,0,0,window.screenTop,window.screenLeft);
		}
		// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/10/06 End
	} else {
		
		// 解約フラグを取得する
		var kaiyakuFlg = document.forms["A034Form"].elements["mousikomi.kaiyakuFlg"].value;
		
		if (kaiyakuFlg == '1') {
			// 「既契約の最終引落月」を表示しない
			// 「GU既契約」を表示しない
			// 「支払方法」を表示しない
			// 「解約損害金（税抜）」を表示しない
			//　メッセ―ジを表示しない
			document.getElementById("saisentaku_div").style.display="none";
			document.getElementById("hikiOtoshimonth_id").value="";
			document.getElementById("kaiyaku_warning").style.display="none";
			// 解約情報を表示しない
			document.getElementById("kaiyaku_header").style.display="none";
			document.getElementById("kaiyaku_meisai").style.display="none";
			// 「税率区分」をクリアする
			document.forms["A034Form"].elements["taxkbn"].value = "";
		}
		// 解約フラグをクリア
		document.forms["A034Form"].elements["mousikomi.kaiyakuFlg"].value = "";
	}
	
	if (document.A031Form.radioNeedReceiptY.checked) {
		document.forms["A034Form"].elements["mousikomi.pdfdistinguish"].value = "1";
	} else {
		document.forms["A034Form"].elements["mousikomi.pdfdistinguish"].value = "0";
	}
	if (document.A031Form.radioBlankMoneyY.checked) {
		document.forms["A034Form"].elements["mousikomi.noMoneyFlg"].value = "1";
	} else {
		document.forms["A034Form"].elements["mousikomi.noMoneyFlg"].value = "0";
	}
	//Add by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ） 2014/07/22 Start
	if (document.A031Form.radioStoreControlY.checked) {
		document.forms["A034Form"].elements["mousikomi.pdfstoreFlg"].value = "1";
	} else {
		document.forms["A034Form"].elements["mousikomi.pdfstoreFlg"].value = "0";
	}
	if (document.A031Form.radioKabaPageY.checked) {
		document.forms["A034Form"].elements["mousikomi.pdfcoverFlg"].value = "1";
	} else {
		document.forms["A034Form"].elements["mousikomi.pdfcoverFlg"].value = "0";
	}
	//Add by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ） 2014/07/22 End
}

function setKaiyaku(ankkeieigcd,ankkeino,ankgkbn,knjKenkeinamFlg) {

	var applicantKanaNM = document.forms["A034Form"].elements["mousikomi.gu_moushikananam"].value;
	if (knjKenkeinamFlg == applicantKanaNM) {
		// 「既契約選択」画面を表示する
		document.forms["A031Form"].elements["mode"].value = 'KAIYAKU';
		document.forms["A031Form"].action = "A031.do?ankkeieigcd=" + ankkeieigcd + "&ankkeino=" + ankkeino + "&ankgkbn=" + ankgkbn;
		document.forms["A031Form"].submit();
		
		loadingWrapper();
	}
}

function calcKaiyaku() {

	$("#hikiOtoshimonth_id").removeClass("gesecond-error");
	$("#hikiOtoshimonth_p_id").remove();
	
	//想定残高
	var zandaka = document.forms["A034Form"].elements["numSotzangoDb"].value; 
	zandaka = zandaka.replace(/,/g,"");
	
	//月リース料
	var getsugaku = document.forms["A034Form"].elements["numGetgak"].value; 
	getsugaku = getsugaku.replace(/,/g,"");
	
	//税率
	var taxRate = document.forms["A034Form"].elements["taxkbn"].value; 

	//支払回数
	var months = document.forms["A034Form"].elements["hikiOtoshimonth"].value;
	
	if(months != '') {
		//解約金計算
		var kaiyakukin = zandaka - (getsugaku * months);
		if( kaiyakukin < 1 ){
			kaiyakukin = 0;
		}
		
		var kintax = round(taxRate * 100 * kaiyakukin / 100, 1);
		var allfees = round(parseInt(kintax) + parseInt(kaiyakukin), 1);
		kaiyakukin = round(parseInt(kaiyakukin) , 1);
		
		kaiyakukin = round( kaiyakukin, 1);
		
		var gu_kaiyakukin1 = addCommas(kaiyakukin) + '円';
	
		document.forms["A034Form"].elements["gu_allfees"].value = allfees;
		document.forms["A034Form"].elements["gu_kaiyakukin"].value = kaiyakukin;
		document.forms["A034Form"].elements["gu_kintax"].value = kintax;
		document.forms["A034Form"].elements["gu_kaiyakukin1"].value = gu_kaiyakukin1;
		
		//ADD 2014/03/18 Jiangmq For GEA3_SECOND No.15:想定残高（後）=0の場合、該当の既契約は、ＧＵ対象外です Start
		if (kaiyakukin == 0) {
			alert("解約時の残高が0円となりますのでPDFが出力できません。");
		}
		//ADD 2014/03/18 Jiangmq For GEA3_SECOND No.15:想定残高（後）=0の場合、該当の既契約は、ＧＵ対象外です End
	
	}else if( months == '' ){
		document.forms["A034Form"].elements["gu_allfees"].value = '';
		document.forms["A034Form"].elements["gu_kaiyakukin"].value = '';
		document.forms["A034Form"].elements["gu_kintax"].value = '';
		document.forms["A034Form"].elements["gu_kaiyakukin1"].value = '';
	}
	
}

function round(amt, num)
{

	amt =  Math.floor(parseFloat(amt));
	amt = Math.ceil(amt/num) * num;
	
	return amt

}

function addCommas(nStr) 
{ 
nStr += ''; 
x = nStr.split('.'); 
x1 = x[0]; 
x2 = x.length > 1 ? '.' + x[1] : ''; 
var rgx = /(\d+)(\d{3})/; 
while (rgx.test(x1)) { 
x1 = x1.replace(rgx, '$1' + ',' + '$2'); 
} 
return x1 + x2; 
}

window.onload=showPage;

function showPage() {
	var mode = document.forms["A031Form"].elements["mode"].value;
	if (mode == 'KAIYAKU') {
		$("#hikiOtoshimonth_id").focus();
	}
}