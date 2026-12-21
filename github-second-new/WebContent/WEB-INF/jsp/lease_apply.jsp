<%
//Classification: GE Confidential
/**
*
* File Name: lease_apply.jsp (申込情報変更)jsp
*　　　　 
* Created: 2013/12/11
* Original Author: Sunjiayang(DHC)
*
* Classification: GE Confidential
* 
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/12/11		SunJiaYang		新規作成
*	2.0		2014/02/14		Jiangmq			S0130038 受付日、承認番号、ステータス、取組条件追加表示
*	3.0		2014/04/02		Jiangmq			GEA3-SECOND No.30:最終引落日の選択が既契約の最終支払日を超えても選択できてしまう。最終支払日を超えた引落日の選択はできないようにした方が良いと思われます
*	4.0		2014/04/10		SunJiaYang		GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します
*	5.0		2014/04/10		SunJiaYang		S0140034　デジ契約、約款テキスト対応
*	6.0     2014/05/28		SunJiaYang		GEA3_SECOND No.27:申込コメント・納品予定日を追加します
*	7.0		2014/07/22		SunJiaYang		GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ）
*   8.0		2014/07/30		SunJiaYang		GEA3_SECOND No.26:ローンDC＆個人事業主DC
**/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ page import="jp.co.gesc.base.constant.SystemConstant"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>

<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">

<bean:define id="CommonForm" name="SampleRequestForm" />
<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- <title>営業支援-簡単変更 | SMFLキャピタル SECOND PLUS</title> -->
<title>営業支援-簡単変更 | 三井住友ファイナンス＆リース SECOND PLUS</title>
<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
<link rel="stylesheet" href="css/base.structure.css">
<link rel="stylesheet" href="css/base.component.css">
<link rel="stylesheet" href="css/mod_parts.css">
<link rel="stylesheet" href="css/gesecond-add.css">
<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 -->
<link rel="stylesheet" href="css/system.css">

<!--[if IE]>
<link rel="stylesheet" href="css/ie.css">
<![endif]-->

<script src="js/tracking.js"></script>
<script language="JavaScript" src="js/CommonFunction.js"></script>
<script src="js/jquery-1.7.2.min.js"></script>
<script src="js/jquery.ah-placeholder.js"></script>
<script src="js/ui2.js"></script>

<script language="JavaScript" src="js/lease_apply.js"></script>
<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 Start -->
<SCRIPT language="JavaScript" src="js/utils.js"></SCRIPT>
<SCRIPT language="JavaScript" src="js/calendar.js"></SCRIPT>
<SCRIPT language="JavaScript" src="js/calendar-setup.js"></SCRIPT>
<SCRIPT language="JavaScript" src="js/calendar-en.js"></SCRIPT>
<SCRIPT language="JavaScript" src="js/tooltips.js"></SCRIPT>
<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 End -->
<SCRIPT LANGUAGE="JavaScript">
$(document).ready(function(){
	
	//google analytics tool 20140627
	
	$(".googleEventBtn-left1").click(function(){
		sendEvents("geEventCommon","「必要」ボタンを押下,契約者控え出力");
	});
	$(".googleEventBtn-left2").click(function(){
		sendEvents("geEventCommon","「不要」ボタンを押下,契約者控え出力");
	});
	$(".googleEventBtn-left3").click(function(){
		sendEvents("geEventCommon","「表示なし」ボタンを押下,月額リース料の表示");
	});
	$(".googleEventBtn-left4").click(function(){
		sendEvents("geEventCommon","「表示する」ボタンを押下,月額リース料の表示");
	});
	$(".googleEventBtn-left5").click(function(){
		sendEvents("geEventCommon","「必要」ボタンを押下,グレードアップの解約書類を出力");
	});
	$(".googleEventBtn-left6").click(function(){
		sendEvents("geEventCommon","「不要」ボタンを押下,グレードアップの解約書類を出力");
	});	
	//google analytics tool 20140627
	
	
	//Add By SunJiaYang For S0140034 デジ契約、約款テキスト対応 2014/06/12
	setInterval(vague_blue,1000); //文言を点滅表示します

	//$( '#gesecond-proforma, #gesecond-output' ).hide();
	$( '#gesecond-proformaBtn' ).click( function(){
			$( '#gesecond-proforma' ).slideToggle( 500 );
		} );
	$( '#gesecond-outputBtn' ).click( function(){
	
			// 申込データが変更されたかの判定
			if(isAppDataChanged(data) == true)
			{
				alert("申込が変更されています。再審査が必要となりますので、変更ボタンをクリックしてください。");
				return;
			}

			$( '#gesecond-output' ).slideToggle( 500 );
			
			// スクロールダウンする
			$('html,body').animate({ scrollTop: $('#gesecond-output').offset().top-40 }, 'slow');
		
			<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 Start -->	
			var divHeight =document.getElementById("gesecond-output").style.height;          
 			if(divHeight!="1px"){
				var divHeight = document.getElementById("gesecond-output").offsetHeight;
				deletesize(divHeight);
			}
			<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 End -->
		} );

	var data= <%=(String)request.getSession().getAttribute("lease_apply_data_original") %>;
	
	//変更内容を確認onclick
	
	$('#contentConfirm').click(function(){
		
		//エラー表示を削除
		$("p.gesecond-error").remove();
		$(".gesecond-error").removeClass("gesecond-error");
		
		//金額欄にカンマ削除
		$('.gesecond-text-money').each(function(){
			$(this).val(numCommaDel($(this).val()));
		});
		
		//物件情報をチェックする
		bukkenFunction.validation();
		
		//リース期間をチェックする。
		var rlt = leaseFunction.validation();
		if (!rlt) {
			return;
		}
		
		//Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 Start
		if($("#dateOfnouhin").val() == "YYYY/MM/DD"){
			$("#dateOfnouhin").val("");
		}
		//Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 End
		
		//エラーの際の処理
		if($("p.gesecond-error").size() > 0){
			//金額欄にカンマ追加
			$('.gesecond-text-money').each(function(){
				$(this).val(numCommaSet($(this).val()));
			});
			$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
			return;
		} else {
				if(document.forms["SampleRequestForm"].elements["risukikanFlg"].value == '1'){
					//リース期間
					var selectLeasePeriod = $('#selectLeasePeriod');
					selectLeasePeriod.addClass("gesecond-error").parent().append('<p class="gesecond-error">他のリース期間を選択してください、この選択肢を使えません。</p>');
				} else {
					// 申込データが変更されたかの判定
					if(isAppDataChanged(data) == false)
					{
						alert("申込内容が変更されていません。変更がある場合は上記物件情報・リース条件等を修正後、「変更」ボタンをクリックしてください。");
						return;
					}	
					
					//google analytics 対応 20140408 start
					sendEvents("geMoChangeEvent","「変更」ボタン押下,整理番号" + document.forms["SampleRequestForm"].elements["ankseirino"].value);
					//google analytics 対応 20140408 end
							
					// Add by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/10 Start
					//削除され後の物件のフラグをセートする
					$('div.bukenDiv').each(function(index,element){
						$(this).find('#bukkenSakujyoHidden').val('1');
					});
					// Add by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/10 End
					//「物件単価」のクリア
					bukkenFunction.resetPrice();
					document.forms["SampleRequestForm"].elements["mode"].value = 'Moushihenkou';
			     	document.forms["SampleRequestForm"].submit();
					loadingWrapper();
				}
			}
	
		});
		
		$('#printButton').click(function() {
			//エラー表示を削除
			$("p.gesecond-error").remove();
			$("body *").removeClass("gesecond-error");
			
			// 申込データが変更されたかの判定
			if(isAppDataChanged(data) == true)
			{
				alert("申込が変更されています。再審査が必要となりますので、変更ボタンをクリックしてください。");
				return;
			}

			//Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/25 Start
			var applicantCls = document.forms["SampleRequestForm"].elements["mousikomi.applicantcls"].value;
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
			var kaiyakuChkFlg = document.forms["SampleRequestForm"].elements["kaiyakuChkFlg"].value;
			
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
				var kaiyakuFlg = document.forms["SampleRequestForm"].elements["mousikomi.kaiyakuFlg"].value;
				if (document.getElementById("radioNeedGradeupY").checked && (kaiyakuFlg == null || kaiyakuFlg == '')) {
					$("#kaiyakuFuyo").append('<p class="gesecond-error" align="left">解約の対象契約が選択されていません。</p>');
				}
				//既契約の最終引落月チェック
				if (kaiyakuFlg == '1' && document.getElementById("hikiOtoshimonth_id").value == '') {
				  $("#hikiOtoshimonth_id").addClass("gesecond-error").parent().append('<p class="gesecond-error" id="hikiOtoshimonth_p_id" style="align:left;padding-left: 145px">既契約の最終引落月を選択してください。</p>');
				  $("#hikiOtoshimonth_id").focus();
				}
				
				// 解約損害金が０の場合、解約不可
				if ( kaiyakuFlg == '1' && document.getElementById("hikiOtoshimonth_id").value !== ''){
					var songaikin_now = document.forms["SampleRequestForm"].elements["gu_kaiyakukin1"].value;
					songaikin_now = songaikin_now.substr(0,(parseInt(songaikin_now.length)-1));
					songaikin_now = songaikin_now.replace(/[,]/g,""); 
					//alert(songaikin_now);
					if( songaikin_now < 1 )
					{
		
						alert("解約損害金がゼロです、解約書類は出力できません。");
						return;
					}
				}
				
			}
			
			// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 start
			var showSecomEmFlg = document.forms["SampleRequestForm"].elements["showSecomEmFlg"].value;
			if(showSecomEmFlg == "1"){
				var valRadioEM=$("input[name='radioEM']:checked").val();
				if (valRadioEM == null) {
					$("#secomEm").append('<p class="gesecond-error">EM特約有無を選択してください。</p>');
				} else {
					document.forms["SampleRequestForm"].elements["mousikomi.secomEmFlg"].value = valRadioEM;
				}
			} else {
				document.forms["SampleRequestForm"].elements["mousikomi.secomEmFlg"].value = "0";
			}
			// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 end
	
			//エラーの際の処理
			if($("p.gesecond-error").size() > 0){
					$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
					return false;
			}
			if (document.SampleRequestForm.radioNeedReceiptY.checked) {
				document.forms["SampleRequestForm"].elements["mousikomi.pdfdistinguish"].value = "1";
			} else {
				document.forms["SampleRequestForm"].elements["mousikomi.pdfdistinguish"].value = "0";
			}
			if (document.SampleRequestForm.radioBlankMoneyY.checked) {
				document.forms["SampleRequestForm"].elements["mousikomi.noMoneyFlg"].value = "1";
			} else {
				document.forms["SampleRequestForm"].elements["mousikomi.noMoneyFlg"].value = "0";
			}
			//Add by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ） 2014/07/22 Start
			if (document.SampleRequestForm.radioStoreControlY.checked) {
				document.forms["SampleRequestForm"].elements["mousikomi.pdfstoreFlg"].value = "1";
			} else {
				document.forms["SampleRequestForm"].elements["mousikomi.pdfstoreFlg"].value = "0";
			}
			if (document.SampleRequestForm.radioKabaPageY.checked) {
				document.forms["SampleRequestForm"].elements["mousikomi.pdfcoverFlg"].value = "1";
			} else {
				document.forms["SampleRequestForm"].elements["mousikomi.pdfcoverFlg"].value = "0";
			}
			//Add by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ） 2014/07/22 End
			//google analytics 対応 20140408 start
			if (googleGUFlg == "0") {
				sendEvents("gePdfEvent","「デジタル契約書出力」,整理番号" + document.forms["SampleRequestForm"].elements["ankseirino"].value);
			}else if(googleGUFlg == "1") {
				sendEvents("geGuPdfEvent","「GUデジタル契約書出力」,整理番号" + document.forms["SampleRequestForm"].elements["ankseirino"].value +
							 ",既契約番号" + document.forms["SampleRequestForm"].elements["mousikomi.gu_ankkeino"].value);
			}
			//google analytics 対応 20140408 end
			
			document.SampleRequestForm.action = "SampleRequest.do?mode=PRT";
			document.SampleRequestForm.target = "_blank";
			document.SampleRequestForm.submit();
			document.SampleRequestForm.target = "_self";
		});
		
		//Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 Start
		if(navigator.userAgent.indexOf("MSIE 8.0")>0 || navigator.userAgent.indexOf("MSIE 9.0")>0){
			ChangeColor();
			ChangToHolder();
			$("#dateOfnouhin").focusin(function() {
				if($(this).val() == "YYYY/MM/DD"){
					$(this).val("");
					ChangeColor();
				}
			});
			
			$("#dateOfnouhin").focusout(function() {
				if($(this).val() == ""){
					ChangToHolder();
				}
			});
		} else {
			$("#dateOfnouhin").attr('placeholder', 'YYYY/MM/DD');
		}
		//Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 End

	} );
	// Add By SunJiaYang For S0140034 デジ契約、約款テキスト対応 2014/06/12 Start
	function vague_blue() {
		$('#caution').attr("COLOR","#12A1F4");
		setTimeout(vague_red,500);
	}
	
	function vague_red() {
		$('#caution').attr("COLOR","RED");
	}
	// Add By SunJiaYang For S0140034 デジ契約、約款テキスト対応 2014/06/12 End
	
	// Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 Start
	function ChangeColor(){
		if($("#dateOfnouhin").val() != "YYYY/MM/DD"){
			$("#dateOfnouhin").attr("style","color:black");
		} else {
			$("#dateOfnouhin").attr("style","color:#b2b2b2");
		}
	}
	
	function ChangToHolder(){
		if($("#dateOfnouhin").val() == ""){
			$("#dateOfnouhin").val("YYYY/MM/DD");
			$("#dateOfnouhin").attr("style","color:#b2b2b2");
		}
	}
	
	function changesize(){
	    var ua = navigator.userAgent.toLowerCase();
 	    if(ua.match(/ipad/i) == "ipad"){
			var inHeight = document.documentElement.scrollHeight+'px';
			window.parent.jQuery().colorbox.resize({innerWidth:'980px', innerHeight:inHeight});
		}
	}
	
	function deletesize(str){
		var ua = navigator.userAgent.toLowerCase();
 	    if(ua.match(/ipad/i) == "ipad"){
			var inHeight = parseInt(document.documentElement.scrollHeight)-parseInt(str);
			inHeight = inHeight.toString()+'px';
			window.parent.jQuery().colorbox.resize({innerWidth:'980px', innerHeight:inHeight});
		}
	}	
	//Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 End
	
</SCRIPT>

<!--[if lt IE 9]>
<script src="js/html5.js"></script>
<![endif]-->

	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	
</head>
<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 -->
<body id="gesecond-lease-application-01" style="z-index:10" onresize="changesize();">

	<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
	<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
	<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
	<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
	<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
	<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->

<div id="jushoArea" style="display: none; width:100%; height: 892px;">
	<%
		String userAgent = session.getAttribute("userAgent") == null ? "" : (String)session.getAttribute("userAgent");
		if ("ipad".equals(userAgent)) {
	%>
			<iframe id="jushoAreaFrame" name="jushoAreaFrame" src="" frameborder="0" width="100%" height="100%" scrolling="no">
			</iframe>
	<%} %>
</div>
<div id="kaiyakuArea" style="display: none; width:100%; height: 800px;">
	<%
		if ("ipad".equals(userAgent)) {
	%>
		<iframe id="kaiyakuAreaFrame" name="kaiyakuAreaFrame" src="" frameborder="0" width="100%" height="100%" scrolling="yes">
		</iframe>
	<%} %>
</div>

<% 
// ログインフラグ変数を取得する
String SanyoAgent = "";
if ((String)request.getSession().getAttribute("SanyoAgent") != null) {
	SanyoAgent = (String)request.getSession().getAttribute("SanyoAgent");
}
%>
<!-- [[[ GESECOND-MAIN-AREA ]]] -->
<div id="mainpage" style="display: block;">
<html:form action="/SampleRequest.do" styleId="SampleRequestForm">
	
	<html:hidden name="CommonForm" property="mode" styleId="mode"/>
	<!-- 契約書出力用hidden項目 Start -->
	<html:hidden name="CommonForm" property="mousikomi.partners_cd" />
	<html:hidden name="CommonForm" property="mousikomi.noMoneyFlg" />
	<html:hidden name="CommonForm" property="mousikomi.saledeptCd" />
	<html:hidden name="CommonForm" property="mousikomi.saledeptNm" />
	<html:hidden name="CommonForm" property="mousikomi.syoninBango" />
	<html:hidden name="CommonForm" property="mousikomi.version" />
	<html:hidden name="CommonForm" property="mousikomi.tinsyakuPostNo" />
	<html:hidden name="CommonForm" property="mousikomi.tinsyakuAddressKana" />
	<html:hidden name="CommonForm" property="mousikomi.tinsyakuAddressKanaIka" />
	<html:hidden name="CommonForm" property="mousikomi.tinsyakuAddressKanzi" />
	<html:hidden name="CommonForm" property="mousikomi.tinsyakuAddressKanziIka" />
	<html:hidden name="CommonForm" property="mousikomi.tinsyakuZyogoKana" />
	<html:hidden name="CommonForm" property="mousikomi.tinsyakuMosikomiKana" />
	<html:hidden name="CommonForm" property="mousikomi.tinsyakuZyogoKanzi" />
	<html:hidden name="CommonForm" property="mousikomi.tinsyakuMosikomiKanzi" />
	<html:hidden name="CommonForm" property="mousikomi.tinsyakuTel" />
	<html:hidden name="CommonForm" property="mousikomi.tinsyakuMail" />
	<html:hidden name="CommonForm" property="mousikomi.guarantorCls" />
	<html:hidden name="CommonForm" property="mousikomi.hosyo1PostNo" />
	<html:hidden name="CommonForm" property="mousikomi.hosyo1AddressKanzi" />
	<html:hidden name="CommonForm" property="mousikomi.hosyo1AddressKanziIka" />
	<html:hidden name="CommonForm" property="mousikomi.hosyo1AddressKana" />
	<html:hidden name="CommonForm" property="mousikomi.hosyo1AddressKanaIka" />
	<html:hidden name="CommonForm" property="mousikomi.hosyo1Tel" />
	<html:hidden name="CommonForm" property="mousikomi.hosyo2PostNo" />
	<html:hidden name="CommonForm" property="mousikomi.hosyo2AddressKanzi" />
	<html:hidden name="CommonForm" property="mousikomi.hosyo2AddressKanziIka" />
	<html:hidden name="CommonForm" property="mousikomi.hosyo2AddressKana" />
	<html:hidden name="CommonForm" property="mousikomi.hosyo2AddressKanaIka" />
	<html:hidden name="CommonForm" property="mousikomi.hosyo2Tel" />
	<html:hidden name="CommonForm" property="mousikomi.buken1Nm" />
	<html:hidden name="CommonForm" property="mousikomi.buken1MakerNm" />
	<html:hidden name="CommonForm" property="mousikomi.buken1Katasiki" />
	<html:hidden name="CommonForm" property="mousikomi.buken1Daisu" />
	<html:hidden name="CommonForm" property="mousikomi.buken1MakeBango" />
	<html:hidden name="CommonForm" property="mousikomi.buken1Kubun" />
	<html:hidden name="CommonForm" property="mousikomi.buken1PostNo" />
	<html:hidden name="CommonForm" property="mousikomi.buken1instalationmunicipalityKanjiNm" />
	<html:hidden name="CommonForm" property="mousikomi.buken1AddressIka" />
	<html:hidden name="CommonForm" property="mousikomi.buken2Nm" />
	<html:hidden name="CommonForm" property="mousikomi.buken2MakerNm" />
	<html:hidden name="CommonForm" property="mousikomi.buken2Katasiki" />
	<html:hidden name="CommonForm" property="mousikomi.buken2Daisu" />
	<html:hidden name="CommonForm" property="mousikomi.buken2MakeBango" />
	<html:hidden name="CommonForm" property="mousikomi.buken2Kubun" />
	<html:hidden name="CommonForm" property="mousikomi.buken2PostNo" />
	<html:hidden name="CommonForm" property="mousikomi.buken2instalationmunicipalityKanjiNm" />
	<html:hidden name="CommonForm" property="mousikomi.buken2AddressIka" />
	<html:hidden name="CommonForm" property="mousikomi.buken3Nm" />
	<html:hidden name="CommonForm" property="mousikomi.buken3MakerNm" />
	<html:hidden name="CommonForm" property="mousikomi.buken3Katasiki" />
	<html:hidden name="CommonForm" property="mousikomi.buken3Daisu" />
	<html:hidden name="CommonForm" property="mousikomi.buken3MakeBango" />
	<html:hidden name="CommonForm" property="mousikomi.buken3Kubun" />
	<html:hidden name="CommonForm" property="mousikomi.buken3PostNo" />
	<html:hidden name="CommonForm" property="mousikomi.buken3instalationmunicipalityKanjiNm" />
	<html:hidden name="CommonForm" property="mousikomi.buken3AddressIka" />
	<html:hidden name="CommonForm" property="mousikomi.buken4Nm" />
	<html:hidden name="CommonForm" property="mousikomi.buken4MakerNm" />
	<html:hidden name="CommonForm" property="mousikomi.buken4Katasiki" />
	<html:hidden name="CommonForm" property="mousikomi.buken4Daisu" />
	<html:hidden name="CommonForm" property="mousikomi.buken4MakeBango" />
	<html:hidden name="CommonForm" property="mousikomi.buken4Kubun" />
	<html:hidden name="CommonForm" property="mousikomi.buken4PostNo" />
	<html:hidden name="CommonForm" property="mousikomi.buken4instalationmunicipalityKanjiNm" />
	<html:hidden name="CommonForm" property="mousikomi.buken4AddressIka" />
	<html:hidden name="CommonForm" property="mousikomi.buken5Nm" />
	<html:hidden name="CommonForm" property="mousikomi.buken5MakerNm" />
	<html:hidden name="CommonForm" property="mousikomi.buken5Katasiki" />
	<html:hidden name="CommonForm" property="mousikomi.buken5Daisu" />
	<html:hidden name="CommonForm" property="mousikomi.buken5MakeBango" />
	<html:hidden name="CommonForm" property="mousikomi.buken5Kubun" />
	<html:hidden name="CommonForm" property="mousikomi.buken5PostNo" />
	<html:hidden name="CommonForm" property="mousikomi.buken5instalationmunicipalityKanjiNm" />
	<html:hidden name="CommonForm" property="mousikomi.buken5AddressIka" />
	<html:hidden name="CommonForm" property="mousikomi.keiyakuZyoukenLeaseMonth" />
	<html:hidden name="CommonForm" property="mousikomi.keiyakuZyoukenLeaseTime" />
	<html:hidden name="CommonForm" property="mousikomi.keiyakuZyoukenLeaseTotal" />
	<html:hidden name="CommonForm" property="mousikomi.keiyakuZyoukenReLeaseTotal" />
	<html:hidden name="CommonForm" property="mousikomi.storeNm" />
	<html:hidden name="CommonForm" property="mousikomi.storeTantouNm" />
	<html:hidden name="CommonForm" property="mousikomi.storeCd" />
	<html:hidden name="CommonForm" property="mousikomi.postCd" />
	<html:hidden name="CommonForm" property="mousikomi.address" />
	<html:hidden name="CommonForm" property="mousikomi.addressIka" />
	<html:hidden name="CommonForm" property="mousikomi.telphone" />
	<html:hidden name="CommonForm" property="mousikomi.corporatedesignationbacls" />
	<html:hidden name="CommonForm" property="mousikomi.aplNo" />
	<html:hidden name="CommonForm" property="mousikomi.pdfdistinguish" />
	<!-- Add by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ） 2014/07/22 Start -->
	<html:hidden name="CommonForm" property="mousikomi.pdfstoreFlg" />
	<html:hidden name="CommonForm" property="mousikomi.pdfcoverFlg" />
	<!-- Add by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ） 2014/07/22 End -->
	<!-- Add by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/07/30 Start -->
	<html:hidden name="CommonForm" property="mousikomi.applicantcls" />
	<html:hidden name="CommonForm" property="mousikomi.tinsyakuAddressCD" />
	<html:hidden name="CommonForm" property="mousikomi.tinsyakuAddressKanzi_shiku" />
	<html:hidden name="CommonForm" property="mousikomi.tinsyakuAddressKana_shiku" />
	<html:hidden name="CommonForm" property="mousikomi.syakukinmuKanzi" />
	<html:hidden name="CommonForm" property="mousikomi.syakukinmuKana" />
	<html:hidden name="CommonForm" property="mousikomi.syakukinmuPostNo" />
	<html:hidden name="CommonForm" property="mousikomi.syakukinmuAddressKanziIka" />
	<html:hidden name="CommonForm" property="mousikomi.syakukinmuAddressKanaIka" />
	<html:hidden name="CommonForm" property="mousikomi.syakukinmuAddressCD" />
	<html:hidden name="CommonForm" property="mousikomi.syakukinmuAddressKanzi" />
	<html:hidden name="CommonForm" property="mousikomi.syakukinmuAddressKana" />
	<html:hidden name="CommonForm" property="mousikomi.syakukinmuTel" />
	<!-- Add by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/07/30 End -->
	<html:hidden name="CommonForm" property="mousikomi.applicantKanjiNm" />
	<html:hidden name="CommonForm" property="mousikomi.judgeFlag" />
	<html:hidden name="CommonForm" property="mousikomi.aplAmt" />
	
	<!-- 物件情報用hidden項目 Start -->
	<html:hidden name="CommonForm" property="functionType" styleId="hiddenFunctionType"/>
	<html:hidden name="CommonForm" property="mousikomi.styleNm" />
	<html:hidden name="CommonForm" property="mousikomi.applicantKanaNm" />
	<html:hidden name="CommonForm" property="mousikomi.phoneNo" />
	<html:hidden name="CommonForm" property="mousikomi.postalCd" />
	<html:hidden name="CommonForm" property="mousikomi.municipalityKanjiNm" />
	<html:hidden name="CommonForm" property="mousikomi.municipalityKanaNm" />
	<html:hidden name="CommonForm" property="mousikomi.recordVersion" />
	<html:hidden name="CommonForm" property="enableUpdate"/>
	<html:hidden name="CommonForm" property="enableOutput"/>
	<html:hidden name="CommonForm" property="bukenDiv" styleId="bukenDiv"/>
	<html:hidden name="CommonForm" property="postCd1" styleId="postCd1"/>
	<html:hidden name="CommonForm" property="postCd2" styleId="postCd2"/>
	<html:hidden name="CommonForm" property="risukikanFlg"/>
	<!-- 物件情報用hidden項目 End -->
	
	<!--解約情報を追加 2013/12/14 by JiangHaoRan Start-->
	<html:hidden name="CommonForm" property="partnersCd" />
	<html:hidden name="CommonForm" property="mousikomi.kaiyakuFlg" />
	<html:hidden name="CommonForm" property="kaiyakuChkFlg" />
	<!--解約情報を追加 2013/12/14 by JiangHaoRan End-->
	
	<!-- リース条件用hidden項目 Start -->
	<html:hidden name="CommonForm" property="mousikomi.styleno" />
	<!-- リース条件用hidden項目 End -->
	<!-- 解約書情報用hidden項目 Start -->
	<html:hidden name="CommonForm" property="mousikomi.gu_knjjusho" />
	<html:hidden name="CommonForm" property="mousikomi.gu_knjkeinam" />
	<html:hidden name="CommonForm" property="mousikomi.gu_finaldate" />
	<html:hidden name="CommonForm" property="mousikomi.gu_finalmonth" />
	<html:hidden name="CommonForm" property="mousikomi.gu_ankkeiymd" />
	<html:hidden name="CommonForm" property="mousikomi.gu_numgetgak" />
	<html:hidden name="CommonForm" property="mousikomi.gu_numkeicnt" />
	<html:hidden name="CommonForm" property="mousikomi.gu_cnt_amt" />
	<html:hidden name="CommonForm" property="mousikomi.gu_ankkeino" />
	<html:hidden name="CommonForm" property="mousikomi.gu_knjhinnam" />
	<html:hidden name="CommonForm" property="mousikomi.gu_kaiyakukin" />
	<html:hidden name="CommonForm" property="mousikomi.gu_allfees" />
	<html:hidden name="CommonForm" property="mousikomi.gu_kintax" />
	<html:hidden name="CommonForm" property="mousikomi.gu_kintax" />
	<html:hidden name="CommonForm" property="mousikomi.gu_moushikananam" />
	<html:hidden name="CommonForm" property="mousikomi.gu_ankkeino1" />
	<html:hidden name="CommonForm" property="hikiOtoshimonth01" />
	<html:hidden name="CommonForm" property="hikiOtoshimonth02" />
	<!--修正必要-->
	<html:hidden name="CommonForm" property="gu_allfees" value="0"/>
	<html:hidden name="CommonForm" property="gu_kintax" value="0"/>
	<html:hidden name="CommonForm" property="gu_kaiyakukin" value="0"/>
	<!-- 20160523 add by shanyi for セコムグループ EM特約デジ契対応 start-->
	<html:hidden name="CommonForm" property="showSecomEmFlg" />
	<html:hidden name="CommonForm" property="mousikomi.secomEmFlg" />
	<!-- 20160523 add by shanyi for セコムグループ EM特約デジ契対応 end-->
	<!-- 契約書出力用hidden項目 End -->
	<!-- ADD 2014/04/02 Jiangmq For GEA3-SECOND No.30 -->
	<html:hidden name="CommonForm" property="optionDelValue" styleId="optionDelValue"/>
	
	<html:hidden name="CommonForm" property="ankseirino"/>
	<html:hidden name="CommonForm" property="tokenid"/>
	
	<div id="gesecond-main-area" class="gesecond-structure">
	<div class="gesecond-structure-content">
	<header class="gesecond-heading-lvl02 gesecond-modal">
	<h2>ストア情報</h2>
	</header>

	<div class="gesecond-basic-panel-A01">
	<div class="gesecond-basic-panel-A01-content">
	<div class="gesecond-basic-panel-A01-content-inner">


	<ul class="gesecond-form-data-list-A01">
		<li class="gesecond-devided2">
		<div class="gesecond-form-layout-block">
		<div class="gesecond-form-column inputed-column">
		<dl class="gesecond-form-definition-A01">
			<dt class="gesecond-form-data-title">アカウント名</dt>
			<dd class="gesecond-form-data-contents">
				<span class="gesecond-form-data" title="アカウント名"> 
					<bean:write name="CommonForm" property="tantouInfo.userName" /> 
				</span>
			</dd>
		</dl>
		<!-- / .gesecond-form-column --></div>
		<div class="gesecond-form-column inputed-column">
		<dl class="gesecond-form-definition-A01">
			<dt class="gesecond-form-data-title"><label
				for="personnelSearchVal">案件担当者名</label>
			</dt>
			<dd class="gesecond-form-data-contents">
				<span class="gesecond-form-data" title="案件担当者名" style="width:374px;"> 
				<bean:write name="CommonForm" property="mousikomi.storeTantouNm" />
				</span>
			</dd>
		</dl>
		<!-- / .gesecond-form-column --></div>
		<!-- / .gesecond-layout-block --></div>
		</li>


		<li>
		<dl class="gesecond-form-definition-A01">
			<dt class="gesecond-form-data-title">メールアドレス</dt>
				<dd class="gesecond-form-data-contents">
				<div class="gesecond-form-layout-block">
				<div class="gesecond-form-column">
					<span class="gesecond-form-data" title="メールアドレス1"> 
						<bean:write name="CommonForm" property="tantouInfo.userMail" /> 
					</span> <!-- / .gesecond-form-column --></div>
				<div class="gesecond-form-column">
					<small class="gesecond-form-note-A03">※お申込確認メールをこちらにお送りいたします。</small> 
				<!-- / .gesecond-form-column --></div>
				<!-- / .gesecond-layout-block --></div>
				</dd>
			<dd class="gesecond-form-data-contents">
			<div class="gesecond-form-layout-block">
			<div class="gesecond-form-column">
				<span class="gesecond-form-data" title="メールアドレス2">
					<bean:write name="CommonForm" property="tantouInfo.userMail2" /> 
				</span> <!-- / .gesecond-form-column --></div>
			<div class="gesecond-form-column">
				<small class="gesecond-form-note-A03">※お申込確認メールをこちらにお送りいたします。</small> 
			<!-- / .gesecond-form-column --></div>
			<!-- / .gesecond-layout-block --></div>
			</dd>
		</dl>
		</li>
	</ul>

	<!-- / .gesecond-basic-panel-A01-content-inner --></div>
	<!-- / .gesecond-basic-panel-A01-content --></div>
	<!-- / .gesecond-basic-panel-A01 --></div>

	<!-- ADD 2014/02/14 Jiangmq For S0130038 受付日、承認番号、ステータス、取組条件追加表示 Start -->
	<header class="gesecond-heading-lvl02">
	<h2>審査結果</h2>
	</header>

	<div class="gesecond-basic-panel-A01">
	<div class="gesecond-basic-panel-A01-content">
	<div class="gesecond-basic-panel-A01-content-inner">

	<ul class="gesecond-form-data-list-A01">
		<li class="gesecond-devided2">
		<div class="gesecond-form-layout-block">
		<div class="gesecond-form-column">
		<dl class="gesecond-form-definition-A01">
			<dt class="gesecond-form-data-title">ステータス</dt>
			<dd class="gesecond-form-data-contents">
				<span class="gesecond-form-data" title="ステータス">
					<bean:write name="CommonForm" property="mousikomi.anksts" />
				</span>
			</dd>
		</dl>
		<!-- / .gesecond-form-column --></div>
		<div class="gesecond-form-column">
		<dl class="gesecond-form-definition-A01">
			<dt class="gesecond-form-data-title">取組条件</dt>
			<dd class="gesecond-form-data-contents">
				<span class="gesecond-form-data" title="取組条件" style="width:374px;"> 
					<strong class="gesecond-strong"><bean:write name="CommonForm" property="mousikomi.torikumicondition" /></strong>
				</span>
			</dd>
		</dl>
		<!-- / .gesecond-form-column --></div>
		<!-- / .gesecond-form-layout-block --></div>
		</li>
		<li class="gesecond-devided2">
		<div class="gesecond-form-layout-block">
		<div class="gesecond-form-column">
		<dl class="gesecond-form-definition-A01">
			<dt class="gesecond-form-data-title">受付日</dt>
			<dd class="gesecond-form-data-contents">
				<span class="gesecond-form-data" title="受付日">
					<bean:write name="CommonForm" property="mousikomi.ankmosymd" />
				</span>
			</dd>
		</dl>
		<!-- / .gesecond-form-column --></div>
		<div class="gesecond-form-column">
		<dl class="gesecond-form-definition-A01">
			<dt class="gesecond-form-data-title">承認番号</dt>
			<dd class="gesecond-form-data-contents">
				<span class="gesecond-form-data" title="承認番号" style="width:374px;"> 
					<bean:write name="CommonForm" property="mousikomi.aplNo" />
				</span>
			</dd>
		</dl>
		<!-- / .gesecond-form-column --></div>
		<!-- / .gesecond-form-layout-block --></div>
		</li>
	</ul>
	<!-- / .gesecond-basic-panel-A01-content-inner --></div>
	<!-- / .gesecond-basic-panel-A01-content --></div>
	<!-- / .gesecond-basic-panel-A01 --></div>
	<!-- ADD 2014/02/14 Jiangmq For S0130038 受付日、承認番号、ステータス、取組条件追加表示 End -->

	<header class="gesecond-heading-lvl02">
	<h2>企業情報</h2>
	</header>

	<div class="gesecond-basic-panel-A01">
	<div class="gesecond-basic-panel-A01-content">
	<div class="gesecond-basic-panel-A01-content-inner">

	<ul class="gesecond-form-data-list-A01">
		<li>
		<dl class="gesecond-form-definition-A01">
			<dt class="gesecond-form-data-title">
				<label for="contractCompanyName">取引種類</label>
			</dt>
			<dd class="gesecond-form-data-contents">
			<div class="gesecond-data-field-group">
			<div class="gesecond-data-field"><span
				class="gesecond-form-data" title="取引種類"> 
				<bean:write name="CommonForm" property="mousikomi.styleNm" /> </span> 
				<!-- / .gesecond-data-field --></div>
			<!-- / .gesecond-data-field-group --></div>
			</dd>
		</dl>
		</li>
		<!-- Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/22 Start -->	
		<!-- 法人の場合 -->
		<logic:equal name="CommonForm" property="mousikomi.applicantcls" value="3">
			<li>
			<dl class="gesecond-form-definition-A01">
				<dt class="gesecond-form-data-title">
					<label for="contractCompanyName">契約法人名</label>
				</dt>
				<dd class="gesecond-form-data-contents">
				<div class="gesecond-data-field-group">
				<div class="gesecond-data-field"><span
					class="gesecond-form-data" title="契約法人名"> 
					<bean:write name="CommonForm" property="mousikomi.applicantKanjiNm" />
					</span> 
					<!-- / .gesecond-data-field --></div>
				<!-- / .gesecond-data-field-group --></div>
				</dd>
			</dl>
			</li>
		</logic:equal>
		<!-- 個人の場合 -->
		<logic:notEqual name="CommonForm" property="mousikomi.applicantcls" value="3">
			<li>
			<dl class="gesecond-form-definition-A01">
				<dt class="gesecond-form-data-title">
					<label for="contractCompanyName">契約者名</label>
				</dt>
				<dd class="gesecond-form-data-contents">
				<div class="gesecond-data-field-group">
				<div class="gesecond-data-field"><span
					class="gesecond-form-data" title="契約法人名"> 
					<bean:write name="CommonForm" property="mousikomi.syakukinmuKanzi" />
					</span> 
					<!-- / .gesecond-data-field --></div>
				<!-- / .gesecond-data-field-group --></div>
				</dd>
			</dl>
			</li>
		</logic:notEqual>
		<!-- Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/22 End -->
		<li class="gesecond-devided2">
		<div class="gesecond-form-layout-block">
		<div class="gesecond-form-column">
		<dl class="gesecond-form-definition-A01">
			<dt class="gesecond-form-data-title">郵便番号</dt>
			<dd class="gesecond-form-data-contents">
				<span class="gesecond-form-data" title="郵便番号">
				<!-- Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/22 Start -->
				<!-- 法人の場合 -->
				<logic:equal name="CommonForm" property="mousikomi.applicantcls" value="3">
					<bean:write name="CommonForm" property="mousikomi.postalCd" />
				</logic:equal>
				<!-- 個人の場合 -->
				<logic:notEqual name="CommonForm" property="mousikomi.applicantcls" value="3">
					<bean:write name="CommonForm" property="mousikomi.syakukinmuPostNo" />
				</logic:notEqual>
				<!-- Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/22 End -->
				</span>
			</dd>
		</dl>
		<!-- / .gesecond-form-column --></div>
		<div class="gesecond-form-column">
		<dl class="gesecond-form-definition-A01">
			<dt class="gesecond-form-data-title">電話番号</dt>
			<dd class="gesecond-form-data-contents">
				<span class="gesecond-form-data" title="電話番号" style="width:374px;"> 
				<!-- Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/22 Start -->
				<!-- 法人の場合 -->
				<logic:equal name="CommonForm" property="mousikomi.applicantcls" value="3">
					<bean:write name="CommonForm" property="mousikomi.phoneNo" />
				</logic:equal>
				<!-- 個人の場合 -->
				<logic:notEqual name="CommonForm" property="mousikomi.applicantcls" value="3">
					<bean:write name="CommonForm" property="mousikomi.syakukinmuTel" />
				</logic:notEqual>
				<!-- Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/22 End -->
				</span>
			</dd>
		</dl>
		<!-- / .gesecond-form-column --></div>
		<!-- / .gesecond-form-layout-block --></div>
		</li>


		<li>
		<dl class="gesecond-form-definition-A01">
			<dt class="gesecond-form-data-title">住所</dt>
			<dd class="gesecond-form-data-contents">
				<span class="gesecond-form-data" title="住所"> 
				<!-- Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/22 Start -->
				<!-- 法人の場合 -->
				<logic:equal name="CommonForm" property="mousikomi.applicantcls" value="3">
					<bean:write name="CommonForm" property="mousikomi.municipalityKanjiNm" /><br/>
					<bean:write name="CommonForm" property="mousikomi.municipalityKanaNm" />
				</logic:equal>
				<!-- 個人の場合 -->
				<logic:notEqual name="CommonForm" property="mousikomi.applicantcls" value="3">
					<bean:write name="CommonForm" property="mousikomi.syakukinmuAddressKanzi" />　<bean:write name="CommonForm" property="mousikomi.syakukinmuAddressKanziIka" /><br/>
					<bean:write name="CommonForm" property="mousikomi.syakukinmuAddressKana" />　<bean:write name="CommonForm" property="mousikomi.syakukinmuAddressKanaIka" />
				</logic:notEqual>
				<!-- Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/22 End -->
					
				</span>
			</dd>
		</dl>
		</li>
	</ul>
	<!-- / .gesecond-basic-panel-A01-content-inner --></div>
	<!-- / .gesecond-basic-panel-A01-content --></div>
	<!-- / .gesecond-basic-panel-A01 --></div>

	<logic:iterate id="item" name="CommonForm" property="mousikomi.bukkenList" indexId="index">
	<logic:present name="item">
	<bean:define id="bukkenIndex">mousikomi.bukkenList[<%=index%>]</bean:define>
	<div class="bukenDiv" id="<%=bukkenIndex%>" name="<%=index%>">
	<header class="gesecond-heading-lvl02">
		<h2>物件情報&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
		&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
		<FONT COLOR="#ff0000" size=2pt>※商品名のリスト内に契約予定商品が無い場合は、当社営業担当までお問い合わせください。</FONT>
		</h2>
	</header>			
	<div class="gesecond-basic-panel-A01 gesecond-housing-info-panel">
		<a id="gesecond-hide-panel-button-01" class="gesecond-hide-panel-button refSpanDisabeld">
			<span>この物件情報を消去</span>
		</a>
		<div class="gesecond-basic-panel-A01-content">
			<div class="gesecond-basic-panel-A01-content-inner">
				<input type="hidden" id="hiddenPrice" name='<%=bukkenIndex%>.price' value='<bean:write name="item" property="price"/>'/>
				<!-- Add by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/10 Start -->
				<input type="hidden" id="bukkenSakujyoHidden" name='<%=bukkenIndex%>.bukkenSakujyoHidden'/>
				<!-- Add by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/10 End -->
				<ul class="gesecond-form-data-list-A03 gesecond-form-data-title-123">
					<li>
						<div class="gesecond-form-layout-block">
							<div class="gesecond-form-column">
						
							<dl class="gesecond-form-definition-A01">
								<dt class="gesecond-form-data-title">
									<label>商品区分</label>
								</dt>
								<dd class="gesecond-form-data-contents">
									<select id='hinKbnSelect' class='gesecond-select gesecond-select-300 validate refDisabeld' title="商品区分">
										<logic:empty name="item" property="mousikomiSumiHinCd">
											<logic:iterate id="hinKbnOption" name="CommonForm" property="newHinKbnCollectionSelect">
												<option value='<bean:write name="hinKbnOption" property="ankCode2"/>'><bean:write name="hinKbnOption" property="knjCodeName" /></option>
											</logic:iterate>
										</logic:empty>
										<logic:notEmpty name="item" property="mousikomiSumiHinCd">
											<logic:iterate id="hinKbnOption" name="CommonForm" property="hinKbnCollectionSelect">
												<option value='<bean:write name="hinKbnOption" property="ankCode2"/>'><bean:write name="hinKbnOption" property="knjCodeName" /></option>
											</logic:iterate>
										</logic:notEmpty>
									</select>
									<input type="hidden" id="hiddenhHinKbn" name='<%=bukkenIndex%>.hinKbn' value='<bean:write name="item" property="hinKbn"/>'/>
									<input type="hidden" id="hiddenhHinKbnNm" name='<%=bukkenIndex%>.hinKbnNm' value='<bean:write name="item" property="hinKbnNm"/>'/>
								</dd>
							</dl>
						<!-- / .gesecond-form-column --></div>
						<div class="gesecond-form-column  gesecond-float-right">
							<dl class="gesecond-form-definition-A01">
								<dt class="gesecond-form-data-title"><label>商品名</label></dt>
								<dd class="gesecond-form-data-contents">
									<select id='hinCdSelect' class='gesecond-select gesecond-select-300 validate refDisabeld' title="商品名">
										<option value="" name="blank"></option>
										<logic:iterate id="hinNameOption" name="CommonForm" property="hinNameCollectionSelect">
											<option value='<bean:write name="hinNameOption" property="ankCode2"/>' name='<bean:write name="hinNameOption" property="ankCode3"/>'><bean:write name="hinNameOption" property="knjCodeName" /></option>
										</logic:iterate>
										<option value="<bean:write name="item" property="mousikomiSumiHinCd"/>" name="<bean:write name="item" property="mousikomiSumiHinKbn"/>"><bean:write name="item" property="mousikomiSumiHinNm"/></option>
									</select>
									<input type="hidden" id="hiddenHinCd" name='<%=bukkenIndex%>.hinCd' value='<bean:write name="item" property="hinCd"/>'/>
									<input type="hidden" id="hiddenHinNm" name='<%=bukkenIndex%>.hinNm' value='<bean:write name="item" property="hinNm"/>'/>
									<input type="hidden" name='<%=bukkenIndex%>.mousikomiSumiHinKbn' value='<bean:write name="item" property="mousikomiSumiHinKbn"/>'/>
									<input type="hidden" name='<%=bukkenIndex%>.mousikomiSumiHinCd' value='<bean:write name="item" property="mousikomiSumiHinCd"/>'/>
									<input type="hidden" name='<%=bukkenIndex%>.mousikomiSumiHinNm' value='<bean:write name="item" property="mousikomiSumiHinNm"/>'/>
									<input type="hidden" name='<%=bukkenIndex%>.durableyears' value='<bean:write name="item" property="durableyears"/>'/>
								</dd>
							</dl>
							<dl class="gesecond-form-definition-A01 gesecond-free-input-area">
								<dt class="gesecond-form-data-title">
									<label>商品名入力</label>
								</dt>
								<dd class="gesecond-form-data-contents">
									<input type="text" id="freeInputText" name='<%=bukkenIndex%>.freeInput' class='gesecond-text gesecond-input-193 validate refDisabeld'
									value='<bean:write name="item" property="freeInput"/>' title="商品名の自由入力欄"/>
								</dd>
							</dl>
						<!-- / .gesecond-form-column --></div>
					<!-- / .gesecond-layout-block --></div>
				</li>
				<li>
				<div class="gesecond-form-layout-block">
					<div class="gesecond-form-column">
						<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
						<dt class="gesecond-form-data-title"><label>メーカー[任意]</label></dt>
						<dd class="gesecond-form-data-contents">
							<input type="text" id="makerNmText" name='<%=bukkenIndex%>.makerNm' class='gesecond-text gesecond-input-298 validate refDisabeld'
									value='<bean:write name="item" property="makerNm"/>' title="メーカー入力欄" maxlength="12"/>
						</dd>
						</dl>
					<!-- / .gesecond-form-column --></div>
					<div class="gesecond-form-column gesecond-float-right">
						<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
							<dt class="gesecond-form-data-title"><label>型式[任意]</label></dt>
							<dd class="gesecond-form-data-contents">
								<input type="text" id="kataText" name='<%=bukkenIndex%>.kata' class='gesecond-text gesecond-input-145 validate refDisabeld'
									value='<bean:write name="item" property="kata"/>' title="型式入力欄" onfocus="removeErrorMsg(this);" maxlength="15"/>
								<font style="font-size: 70%">※英数字またはカナのみ入力可能です。</font>
							</dd>
						</dl>
					<!-- / .gesecond-form-column --></div>
				<!-- / .gesecond-layout-block --></div>
				</li>
				<li>	
					<div class="gesecond-form-layout-block">
						<div class="gesecond-form-column">
							<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
							<dt class="gesecond-form-data-title"><label>製造番号[任意]</label></dt>
							<dd class="gesecond-form-data-contents">
								<input type="text" id="manufacturingNoText" name='<%=bukkenIndex%>.manufacturingNo' class='gesecond-text gesecond-input-298 validate refDisabeld'
									value='<bean:write name="item" property="manufacturingNo"/>' title="製造番号入力欄" maxlength="15"/>
							</dd>
							</dl>
						<!-- / .gesecond-form-column --></div>
					<!-- / .gesecond-layout-block --></div>
				</li>
				<li class="gesecond-full-length">
					<div class="gesecond-form-layout-block">
						<div class="gesecond-form-column">
							<dl class="gesecond-form-definition-A01">
							<dt class="gesecond-form-data-title">
								<label>数量</label>
							</dt>
							<dd class="gesecond-form-data-contents">
								<input type="text" id="hinNumText" name='<%=bukkenIndex%>.hinNum' class='gesecond-ime-mode gesecond-text gesecond-input-193 validate refDisabeld'
									value='<bean:write name="item" property="hinNum"/>' title="数量入力欄" maxlength="3"/>
							</dd>
						</dl>
						</div>
					</div>								
				</li>
				<li>
					<div class="gesecond-form-layout-block">
						<div class="gesecond-form-column">
							<dl class="gesecond-form-definition-A01">
								<dt class="gesecond-form-data-title">設置場所</dt>
								<dd class="gesecond-form-data-contents">
								<div class="gesecond-radio-group">
									<!-- Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/08/26 Start -->
									<logic:equal name="item" property="sechiKbn" value="<%=SystemConstant.STRMSG_SECHIJUSHO_JIEYI %>">
										<span class="gesecond-form-data">自営店（勤務先）所在地と同じ</span>
									</logic:equal>
									<logic:notEqual name="item" property="sechiKbn" value="<%=SystemConstant.STRMSG_SECHIJUSHO_JIEYI %>">
										<div class="gesecond-ui-corner-left">
									    <label for="radioSameAdress<%=index%>">
									    	<input type="radio" id='radioSameAdress<%=index%>' name='RadioSechiKbn<%=index%>' value='1' class='gesecond-radio validate refRadioDisabeld'/>
											<span class="gesecond-outer" title="設置場所"><span class="gesecond-inner">お客様住所と同じ</span></span>
										</label>
										<!-- / .gesecond-ui-corner-left --></div>
									    <div class="gesecond-ui-corner-right">
									    <label for="radioOtherAdress<%=index%>">
											<input type="radio" id="radioOtherAdress<%=index%>" name='RadioSechiKbn<%=index%>' value='3' class='gesecond-radio validate refRadioDisabeld'/>
											<span class="gesecond-outer" title="設置場所"><span class="gesecond-inner">その他</span></span>
										</label>
										<!-- / .gesecond-ui-corner-right --></div>
									</logic:notEqual>
									<!-- Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/08/26 End -->
								<input type="hidden" id="hiddenSechiKbn" name='<%=bukkenIndex%>.sechiKbn' value='<bean:write name="item" property="sechiKbn"/>'/>
								<input type="hidden" id="hiddenSechiKbnNm" name='<%=bukkenIndex%>.sechiKbnNm' value='<bean:write name="item" property="sechiKbnNm"/>'/>
								<!-- / .gesecond-radio-group --></div>
								</dd>
							</dl>
						<!-- / .gesecond-form-column --></div>
					<!-- / .gesecond-layout-block --></div>
				</li>
			</ul>
			<ul class="gesecond-form-data-list-A01 gesecond-form-data-title-113" id="otherAddress" style='display: none'>
				<li>
				<dl class="gesecond-form-definition-A02">
				<dt class="gesecond-form-data-title">住所</dt>
				<dd class="gesecond-form-data-contents">
				<!-- 20151124 Mod by ShanYi for 住所検索のボタンの位置を移動 start -->
				<%--
				<div class="gesecond-data-field-group gesecond-zip-number-search">
				<div class="gesecond-data-field">
				<span class="gesecond-button-wrapper gesecond-button-width-149" title="住所検索">
					<input class="gesecond-button searchAddress validate refButtonDisabeld" type="button" value="住所検索" id="searchAddressButton">
				</span>
				<small class="gesecond-form-note-A04">※必ず住所検索を行なって下さい。</small>
				<input type="hidden" name='<%=bukkenIndex%>.sechishikucd' id='hiddenSechishikucd' value='<bean:write name="item" property="sechishikucd"/>'/>
				<!-- / .gesecond-data-field --></div>
				<!-- / .gesecond-data-field-group --></div>
				 --%>
				<!-- 20151124 Mod by ShanYi for 住所検索のボタンの位置を移動 end -->
				
				<div class="gesecond-data-field-group gesecond-with-border-top gesecond-zip-number">
				<div class="gesecond-data-field">
				<dl class="gesecond-form-definition-B01">
				<dt><label>郵便番号</label></dt>
				<dd>
					<!-- 20151124 Mod by ShanYi for 住所検索のボタンの位置を移動 start -->
					<div>
					<input type="text" id="sechizipNo1Text" name='<%=bukkenIndex%>.sechizipNo1' style="ime-mode: disabled;" class='gesecond-text gesecond-input-70 validate refDisabeld' title="郵便番号入力欄1"
							maxlength='3' value='<bean:write name="item" property="sechizipNo1"/>' onkeyup="chkPostNo(this);" onchange="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/>
					<span class="gesecond-hyphen">-</span>
					<input type="text" id="sechizipNo2Text" name='<%=bukkenIndex%>.sechizipNo2' style="ime-mode: disabled;" class='gesecond-text gesecond-input-70 validate refDisabeld' title="郵便番号入力欄2"
							maxlength='4' value='<bean:write name="item" property="sechizipNo2"/>' onchange="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/>
					<span class="gesecond-button-wrapper gesecond-button-width-149" title="住所検索">
						<input class="gesecond-button searchAddress validate refButtonDisabeld" type="button" value="住所検索" id="searchAddressButton">
					</span>
					<small class="gesecond-form-note-A01">※必ず住所検索を行なって下さい。</small>
					<input type="hidden" name='<%=bukkenIndex%>.sechishikucd' id='hiddenSechishikucd' value='<bean:write name="item" property="sechishikucd"/>'/>
					<!-- <small class="gesecond-form-note-A01">※郵便番号を入力してから住所検索を行うことも可能です。</small> -->
					<input type="hidden" id='hiddenSechizipNo' name='<%=bukkenIndex%>.sechizipNo' value=''/>
					</div>
					<!-- 20151124 Mod by ShanYi for 住所検索のボタンの位置を移動 end -->
				</dd>
				</dl>
				<!-- / .gesecond-data-field gesecond-with-border-top --></div>
				<!-- / .gesecond-data-field-group --></div>				
				<div class="gesecond-data-field-group gesecond-address-detail">
				<div class="gesecond-data-field">
				
				<dl class="gesecond-form-definition-B01 with-kana">
				<dt>都道府県市区</dt>
				<dd>
					<span class="gesecond-form-data" title="都道府県市区" id='spanSechiJuShoKanji'><bean:write name="item" property="sechiJuShoKanji"/></span>
					<input type="hidden" name='<%=bukkenIndex%>.sechiJuShoKanji' value='<bean:write name="item" property="sechiJuShoKanji"/>' id='hiddenSechiJuShoKanji'/>
				</dd>
				</dl>
				<!-- / .gesecond-data-field --></div>
				<div class="gesecond-data-field gesecond-float-right">
				<dl class="gesecond-form-definition-B01 with-kana">
				<dt class="gesecond-text-right"><label>以下住所</label></dt>
				<dd>
				<input type="text" id="sechiJuShoDetailText"  maxlength="30" name='<%=bukkenIndex%>.sechiJuShoDetail' class='gesecond-text gesecond-input-375 gesecond-company-address validate refDisabeld'
					value='<bean:write name="item" property="sechiJuShoDetail"/>' title="以下住所入力欄"/>
					<input type="hidden" id="sechiJuShoDetailHid" name='<%=bukkenIndex%>.sechiJuShoDetailHidden' class='gesecond-text gesecond-input-375 gesecond-company-address 'value='<bean:write name="item" property="sechiJuShoDetailHidden"/>'/>
				</dd>
				</dl>
				<!-- / .gesecond-data-field gesecond-float-right --></div>
				<!-- / .gesecond-data-field-group gesecond-with-border-top --></div>					
				</dd>
				</dl>
				</li>				
			</ul>
		</div><!-- / .gesecond-basic-panel-A01-content-inner -->
		</div><!-- / .gesecond-basic-panel-A01-content -->
	</div><!-- / .gesecond-basic-panel-A01 -->
	</div>
</logic:present>
</logic:iterate>
<div id="newBukenDiv" style="display: none">
<header class="gesecond-heading-lvl02">
	<h2>物件情報&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
	&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
	<FONT COLOR="#ff0000" size=2pt>※商品名のリスト内に契約予定商品が無い場合は、当社営業担当までお問い合わせください。</FONT>
	</h2>
</header>
<div class="gesecond-basic-panel-A01 gesecond-housing-info-panel">
	<a id="gesecond-hide-panel-button-01" class="gesecond-hide-panel-button refSpanDisabeld">
		<span>この物件情報を消去</span>
	</a>
	<div class="gesecond-basic-panel-A01-content">
		<div class="gesecond-basic-panel-A01-content-inner">
			<input type="hidden" id="hiddenPrice" name='newBukenDiv.price' value=''/>
			<!-- Add by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/10 Start -->
			<input type="hidden" id="bukkenSakujyoHidden" name='newBukenDiv.bukkenSakujyoHidden'/>
			<!-- Add by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/10 End -->
			<ul class="gesecond-form-data-list-A03 gesecond-form-data-title-123">
				<li>
					<div class="gesecond-form-layout-block">
						<div class="gesecond-form-column">
						
							<dl class="gesecond-form-definition-A01">
								<dt class="gesecond-form-data-title">
									<label>商品区分</label>
								</dt>
								<dd class="gesecond-form-data-contents">
									<select id='hinKbnSelect' class='gesecond-select gesecond-select-300 validate' title="商品区分">
										<option value="" name="blank"></option>
										<logic:iterate id="hinKbnOption" name="CommonForm" property="newHinKbnCollectionSelect">
											<option value='<bean:write name="hinKbnOption" property="ankCode2"/>'><bean:write name="hinKbnOption" property="knjCodeName" /></option>
										</logic:iterate>
									</select>
									<input type="hidden" id="hiddenhHinKbn" name='newBukenDiv.hinKbn' value=''/>
									<input type="hidden" id="hiddenhHinKbnNm" name='newBukenDiv.hinKbnNm' value=''/>
								</dd>
							</dl>
						</div><!-- / .gesecond-form-column -->
						<div class="gesecond-form-column  gesecond-float-right">
							<dl class="gesecond-form-definition-A01">
								<dt class="gesecond-form-data-title"><label>商品名</label></dt>
								<dd class="gesecond-form-data-contents">
									<select id='hinCdSelect' class='gesecond-select gesecond-select-300 validate' title="商品名">
										<option value="" name="blank"></option>
										<logic:iterate id="hinNameOption" name="CommonForm" property="hinNameCollectionSelect">
											<option value='<bean:write name="hinNameOption" property="ankCode2"/>' name='<bean:write name="hinNameOption" property="ankCode3"/>'><bean:write name="hinNameOption" property="knjCodeName" /></option>
										</logic:iterate>
									</select>
									<input type="hidden" id="hiddenHinCd" name='newBukenDiv.hinCd' value=''/>
									<input type="hidden" id="hiddenHinNm" name='newBukenDiv.hinNm' value=''/>
								</dd>
							</dl>
							<dl class="gesecond-form-definition-A01 gesecond-free-input-area">
								<dt class="gesecond-form-data-title">
									<label>商品名入力</label>
								</dt>
								<dd class="gesecond-form-data-contents">
									<input type="text" id="freeInputText" name='newBukenDiv.freeInput' class='gesecond-text gesecond-input-193 validate'
									value='' title="商品名の自由入力欄"/>
								</dd>
							</dl>
						<!-- / .gesecond-form-column --></div>
					<!-- / .gesecond-layout-block --></div>
				</li>
				<li>
				<div class="gesecond-form-layout-block">
					<div class="gesecond-form-column">
						<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
						<dt class="gesecond-form-data-title"><label>メーカー[任意]</label></dt>
						<dd class="gesecond-form-data-contents">
							<input type="text" id='makerNmText' name='newBukenDiv.makerNm' class='gesecond-text gesecond-input-298 validate'
									value='' maxlength="12" title="メーカー入力欄"/>
						</dd>
						</dl>
					<!-- / .gesecond-form-column --></div>
					<div class="gesecond-form-column gesecond-float-right">
						<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
							<dt class="gesecond-form-data-title"><label>型式[任意]</label></dt>
							<dd class="gesecond-form-data-contents">
								<input type="text" id="kataText" name='newBukenDiv.kata' class='gesecond-text gesecond-input-145 validate'
									value='' title="型式入力欄" onfocus="removeErrorMsg(this);" maxlength="15" />
								<font style="font-size: 70%">※英数字またはカナのみ入力可能です。</font>
							</dd>
						</dl>
					<!-- / .gesecond-form-column --></div>
				<!-- / .gesecond-layout-block --></div>
				</li>
				<li>	
					<div class="gesecond-form-layout-block">
						<div class="gesecond-form-column">
							<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
							<dt class="gesecond-form-data-title"><label>製造番号[任意]</label></dt>
							<dd class="gesecond-form-data-contents">
								<input type="text" id="manufacturingNoText" name='newBukenDiv.manufacturingNo' class='gesecond-text gesecond-input-298 validate'
									value='' title="製造番号入力欄" maxlength="15"/>
							</dd>
							</dl>
						<!-- / .gesecond-form-column --></div>
					<!-- / .gesecond-layout-block --></div>
				</li>
				<li class="gesecond-full-length">
					<div class="gesecond-form-layout-block">
						<div class="gesecond-form-column">
							<dl class="gesecond-form-definition-A01">
							<dt class="gesecond-form-data-title">
								<label>数量</label>
							</dt>
							<dd class="gesecond-form-data-contents">
								<input type="text" id="hinNumText" name='newBukenDiv.hinNum' class='gesecond-ime-mode gesecond-text gesecond-input-193 validate'
									value='' title="数量入力欄" maxlength="3"/>
							</dd>
						</dl>
						</div>
					</div>								
				</li>									
				<li>
					<div class="gesecond-form-layout-block">
						<div class="gesecond-form-column">
							<dl class="gesecond-form-definition-A01">
								<dt class="gesecond-form-data-title">設置場所</dt>
								<dd class="gesecond-form-data-contents">
								<div class="gesecond-radio-group">
									<div class="gesecond-ui-corner-left">
								    <label for="radioSameAdress">
								    	<input type="radio" id='radioSameAdress' name='RadioSechiKbn' value='1' class='gesecond-radio validate '/>
										<span class="gesecond-outer" title="設置場所"><span class="gesecond-inner">お客様住所と同じ</span></span>
									</label>
									<!-- / .gesecond-ui-corner-left --></div>
								    <div class="gesecond-ui-corner-right">
								    <label for="radioOtherAdress">
										<input type="radio" id="radioOtherAdress" name='RadioSechiKbn' value='3' class='gesecond-radio validate'/>
										<span class="gesecond-outer" title="設置場所"><span class="gesecond-inner">その他</span></span>
									</label>
									<!-- / .gesecond-ui-corner-right --></div>
								<input type="hidden" id="hiddenSechiKbn" name='newBukenDiv.sechiKbn' value='1'/>
								<input type="hidden" id="hiddenSechiKbnNm" name='newBukenDiv.sechiKbnNm' value=''/>
								<!-- / .gesecond-radio-group --></div>
								</dd>
							</dl>
						<!-- / .gesecond-form-column --></div>
					<!-- / .gesecond-layout-block --></div>
						</li>
					</ul>

					<ul class="gesecond-form-data-list-A01 gesecond-form-data-title-113" id="otherAddress" style='display: none'>
						<li>
						<dl class="gesecond-form-definition-A02">
						<dt class="gesecond-form-data-title">住所</dt>
						<dd class="gesecond-form-data-contents">
						<!-- 20151124 Mod by ShanYi for 住所検索のボタンの位置を移動 start -->
						<%--
						<div class="gesecond-data-field-group gesecond-zip-number-search">
						<div class="gesecond-data-field">
						<span class="gesecond-button-wrapper gesecond-button-width-149" title="住所検索">
							<input class="gesecond-button searchAddress validate" type="button" value="住所検索" id="searchAddressButton" >
						</span>
						<small class="gesecond-form-note-A04">※必ず住所検索を行なって下さい。</small>
						<input id='hiddenSechishikucd' type="hidden" name='newBukenDiv.sechishikucd' value=''/>
						<!-- / .gesecond-data-field --></div>
						<!-- / .gesecond-data-field-group --></div>
						 --%>
						<!-- 20151124 Mod by ShanYi for 住所検索のボタンの位置を移動 end -->
						
						<div class="gesecond-data-field-group gesecond-with-border-top gesecond-zip-number">
						<div class="gesecond-data-field">
						<dl class="gesecond-form-definition-B01">
						<dt><label>郵便番号</label></dt>
						<dd>
							<!-- 20151124 Mod by ShanYi for 住所検索のボタンの位置を移動 start -->
							<div>
							<input type="text" id="sechizipNo1Text" name='newBukenDiv.sechizipNo1' style="ime-mode: disabled;" class='gesecond-text gesecond-input-70 validate'
								maxlength='3' title="郵便番号入力欄1" value='' onkeyup="chkPostNo(this);" onchange="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/>
							<span class="gesecond-hyphen">-</span>
							<input type="text" id="sechizipNo2Text" name='newBukenDiv.sechizipNo2' style="ime-mode: disabled;" class='gesecond-text gesecond-input-70 validate'
								maxlength='4' title="郵便番号入力欄2" value='' onchange="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/>
							<span class="gesecond-button-wrapper gesecond-button-width-149" title="住所検索">
								<input class="gesecond-button searchAddress validate" type="button" value="住所検索" id="searchAddressButton" >
							</span>
							<small class="gesecond-form-note-A04">※必ず住所検索を行なって下さい。</small>
							<input id='hiddenSechishikucd' type="hidden" name='newBukenDiv.sechishikucd' value=''/>
							<!-- <small class="gesecond-form-note-A01">※郵便番号を入力してから住所検索を行うことも可能です。</small> -->
							<input type="hidden" id='hiddenSechizipNo' name='newBukenDiv.sechizipNo' value=''/>
							</div>
							<!-- 20151124 Mod by ShanYi for 住所検索のボタンの位置を移動 end -->
						</dd>
						</dl>
						<!-- / .gesecond-data-field gesecond-with-border-top --></div>
						<!-- / .gesecond-data-field-group --></div>				
						<div class="gesecond-data-field-group gesecond-address-detail">
						<div class="gesecond-data-field">
						
						<dl class="gesecond-form-definition-B01 with-kana">
						<dt>都道府県市区</dt>
						<dd>
							<span class="gesecond-form-data" title="都道府県市区" id='spanSechiJuShoKanji'></span>
							<input type="hidden" name='newBukenDiv.sechiJuShoKanji' value='' id='hiddenSechiJuShoKanji'/>
						</dd>
						</dl>
						<!-- / .gesecond-data-field --></div>
						<div class="gesecond-data-field gesecond-float-right">
						<dl class="gesecond-form-definition-B01 with-kana">
						<dt class="gesecond-text-right"><label>以下住所</label></dt>
						<dd>
						<input type="text" id="sechiJuShoDetailText" name='newBukenDiv.sechiJuShoDetail' class='gesecond-text gesecond-input-375 gesecond-company-address validate'
							title="以下住所入力欄" value='' maxlength="30"/>
							<input type="hidden" id="sechiJuShoDetailHid" name='newBukenDiv.sechiJuShoDetailHidden' class='gesecond-text gesecond-input-375 gesecond-company-address ' value=''/>
						</dd>
						</dl>
						<!-- / .gesecond-data-field gesecond-float-right --></div>
						<!-- / .gesecond-data-field-group gesecond-with-border-top --></div>					
						</dd>
						</dl>
						</li>				
					</ul>
		</div><!-- / .gesecond-basic-panel-A01-content-inner -->
		</div><!-- / .gesecond-basic-panel-A01-content -->
	</div><!-- / .gesecond-basic-panel-A01 -->
	</div>

	<div class="gesecond-switch-content _dummy_01-1">
	<tr>&nbsp;</tr>
	<div id="gesecond-housing-info-area-footer">
		<a class="gesecond-blue-button refSpanDisabeld googleEventBtn" id="addBukenDiv" style="margin-right: 4px"><span>物件を追加</span></a>
	</div><!-- / #gesecond-housing-info-area-footer -->
	<logic:equal name="CommonForm" property="mousikomi.styleno" value="<%=SystemConstant.STYLENO_LEASE %>">
	<header class="gesecond-heading-lvl02">
		<h2>リース条件を入力してください</h2>
	</header>
	<div class="gesecond-basic-panel-A01 gesecond-housing-info-panel">
	<div class="gesecond-basic-panel-A01-content">
	<div class="gesecond-basic-panel-A01-content-inner">
	<ul class="gesecond-form-data-list-A01">
	<li>
		<dl class="gesecond-form-definition-A01">
			<dt class="gesecond-form-data-title">
				<label for="amountMoney">金額</label>
			</dt>
			<dd class="gesecond-form-data-contents">
				<div class="gesecond-data-field-group">
					<div class="gesecond-data-field">
						<div class="gesecond-radio-group">
							<div class="gesecond-ui-corner-left">
								<logic:equal name="CommonForm" property="mousikomi.priceRadio" value="1">
									<label id="radiomonthly" class="gesecond-checked" for="radioMonthly">
										<html:radio styleClass="gesecond-radio refRadioDisabeld" name="CommonForm" property="mousikomi.priceRadio" value="1" onclick="radioMonthlyCheck();" styleId="radioMonthly" />
										<span class="gesecond-outer">
											<span class="gesecond-inner">月額リース料</span>
										</span>
									</label>
								</logic:equal>
							    <logic:notEqual name="CommonForm" property="mousikomi.priceRadio" value="1">
									<label id="radiomonthly" for="radioMonthly">
										<html:radio styleClass="gesecond-radio refRadioDisabeld" name="CommonForm" property="mousikomi.priceRadio" value="1" onclick="radioMonthlyCheck();" styleId="radioMonthly" />
										<span class="gesecond-outer">
											<span class="gesecond-inner">月額リース料</span>
										</span>
									</label>
								</logic:notEqual>
							<!-- / .gesecond-ui-corner-left --></div>
						    <div class="gesecond-ui-corner-right">
						    	<logic:equal name="CommonForm" property="mousikomi.priceRadio" value="2">
						    		<label id="radiototal" class="gesecond-checked" for="radioTotal">
										<html:radio styleClass="gesecond-radio refRadioDisabeld" name="CommonForm" property="mousikomi.priceRadio" value="2" onclick="radioTotalCheck();" styleId="radioTotal" />
										<span class="gesecond-outer">
											<span class="gesecond-inner">物件価格合計</span>
										</span>
									</label>
						    	</logic:equal>
						    	<logic:notEqual name="CommonForm" property="mousikomi.priceRadio" value="2">
						    		<label id="radiototal" for="radioTotal">
										<html:radio styleClass="gesecond-radio refRadioDisabeld" name="CommonForm" property="mousikomi.priceRadio" value="2" onclick="radioTotalCheck();" styleId="radioTotal" />
										<span class="gesecond-outer">
											<span class="gesecond-inner">物件価格合計</span>
										</span>
									</label>
						    	</logic:notEqual>
							    
							<!-- / .gesecond-ui-corner-right --></div>
						<!-- / .gesecond-radio-group --></div>
					<!-- / .gesecond-data-field --></div>
					<div id="ketTakorknTak" class="gesecond-data-field">
						<html:text name="CommonForm" styleId="takText" property="mousikomi.inputMoney" onfocus="removeErrorMsg(this)"
							styleClass="gesecond-ime-mode gesecond-text gesecond-text-money gesecond-input-243 validate refDisabeld" title="物件価格合計入力欄" maxlength="10"/>
						<span class="gesecond-form-unit-A01">円（税抜）</span>
					<!-- / .gesecond-data-field --></div>
				<!-- / .gesecond-data-field-group --></div>
			</dd>
		</dl>
	</li>
	<li>
		<dl class="gesecond-form-definition-A01">
			<dt class="gesecond-form-data-title">
				<label for="selectLeasePeriod">リース期間</label>
			</dt>
			<dd class="gesecond-form-data-contents">
			<select class="gesecond-select gesecond-select-138 validate refDisabeld" id="selectLeasePeriod" title="リース期間"  onfocus="removeErrorMsg(this)">
				<option value=""></option>
				<option value="12">12</option>
				<option value="24">24</option>
				<option value="36">36</option>
				<option value="48">48</option>
				<option value="60">60</option>
				<option value="72">72</option>
				<option value="84">84</option>
				<option value="96">96</option>
				<option value="108">108</option>
			</select>
			<html:hidden name="CommonForm" property="mousikomi.leaseKikan" styleId="leaseKikan"/>
			<span class="gesecond-form-unit-A01" style='width: 55px'>ヶ月</span>
			</dd>
		</dl>
	</li>
	</ul>
	</div><!-- / .gesecond-basic-panel-A01-content-inner -->
	</div><!-- / .gesecond-basic-panel-A01-content -->
	</div><!-- / .gesecond-basic-panel-A01 -->
	</logic:equal>
	<logic:equal name="CommonForm" property="mousikomi.styleno" value="<%=SystemConstant.STYLENO_lOAN %>">
	<header class="gesecond-heading-lvl02">
		<h2>ローン条件を入力してください</h2>
	</header>
	<div class="gesecond-basic-panel-A01">
		<div class="gesecond-basic-panel-A01-content">
			<div class="gesecond-basic-panel-A01-content-inner">
				<ul class="gesecond-form-data-list-A01">
					<li>
						<div class="gesecond-form-layout-block">
						<div class="gesecond-form-column">
						<dl class="gesecond-form-definition-A01">
							<dt class="gesecond-form-data-title">
								<label for="collecttimesText">支払回数</label>
							</dt>
							<dd class="gesecond-form-data-contents">
								<div class="gesecond-data-field-group">
								<div class="gesecond-data-field">
								<html:text name="CommonForm" styleId="collecttimesText" property="mousikomi.collecttimes"
									styleClass="gesecond-text gesecond-input-243 validate refDisabeld" maxlength="3" title="支払回数入力欄"/>
								<span class="gesecond-form-unit-A01">回</span>
								</div>
								</div>
							</dd>
						</dl>
						</div>
						</div>
					</li>
					
					<li>
						<div class="gesecond-form-layout-block">
						<div class="gesecond-form-column">
						<dl class="gesecond-form-definition-A01">
							<dt class="gesecond-form-data-title">
							<label for="deductBalanceText">物件価格合計</label>
							</dt>
							<dd class="gesecond-form-data-contents">
								<html:text name="CommonForm" styleId="deductBalanceText" property="mousikomi.deductBalance"
									styleClass="gesecond-ime-mode gesecond-text gesecond-text-money gesecond-input-243 validate refDisabeld" maxlength="20" title="物件価格合計入力欄"/>
								<span class="gesecond-form-unit-A01">円（税込み）</span>
							</dd>
						</dl>
						</div>
						</div>
					</li>
				</ul>
			<!-- / .gesecond-basic-panel-A01-content-inner --></div>
		<!-- / .gesecond-basic-panel-A01-content --></div>
	<!-- / .gesecond-basic-panel-A01 --></div>
	</logic:equal>
	
<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 Start -->
	<header class="gesecond-heading-lvl02">
		<h2>納品予定日を入力してください</h2>
	</header>
	<div class="gesecond-basic-panel-A01">
		<div class="gesecond-basic-panel-A01-content">
			<div class="gesecond-basic-panel-A01-content-inner">
				<ul class="gesecond-form-data-list-A01">
					<li>
						<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
							<dt class="gesecond-form-data-title" style="width:120px;">
								<label for="dateOfnouhin">納品予定日[任意]</label>
							</dt>
							<dd class="gesecond-form-data-contents">
								<html:text name="CommonForm" property="mousikomi.nouDt" styleClass="gesecond-text gesecond-input-91 Dateselect validate refDisabeld" styleId="dateOfnouhin" maxlength="10" size="11" onchange="javascript:this.value = ChkFormatDate(this.value);ChangeColor();" style="color:black;"/>
								<img src="images/calendar.gif" id="imgOfnouhin" class="gesecond-form-data-img refImgDisabeld">
								<script language="javascript">
									Zapatec.Calendar.setup({
								        inputField        : "dateOfnouhin",
								        button            : "imgOfnouhin"
									});
								</script>	
							</dd>
						</dl>
					</li>
				</ul>
			<!-- / .gesecond-basic-panel-A01-content-inner --></div>
		<!-- / .gesecond-basic-panel-A01-content --></div>
	<!-- / .gesecond-basic-panel-A01 --></div>
	<header class="gesecond-heading-lvl02">
		<h2>コメントがありましたら入力してください</h2>
	</header>
	<div class="gesecond-basic-panel-A01">
		<div class="gesecond-basic-panel-A01-content">
			<div class="gesecond-basic-panel-A01-content-inner">
				<ul class="gesecond-form-data-list-A01">
					<li>
						<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
							<dt class="gesecond-form-data-title" style="width:120px;">
								<label for="cmtOfbus">コメント[任意]</label>
							</dt>
							<dd class="gesecond-form-data-contents">
								<html:text styleId="cmtOfbus" name="CommonForm" property="mousikomi.busCmt"  styleClass="gesecond-text Cmtinput validate refDisabeld" size="20" maxlength="20" onblur="javascript:this.value = ByteToDoubleByte(this.value);"/>
							</dd>
						</dl>
					</li>
				</ul>
			<!-- / .gesecond-basic-panel-A01-content-inner --></div>
		<!-- / .gesecond-basic-panel-A01-content --></div>
	<!-- / .gesecond-basic-panel-A01 --></div>
<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 End -->
		
<!-- / .gesecond-switch-content --></div>
	<div class="gesecond-form-footer-A01">
	<div class="gesecond-form-footer-center">
	<%if ("1".equals(SanyoAgent)) { %>
			<logic:equal name="CommonForm" property="mousikomi.enableOutput" value="1">
				<span class="gesecond-button-wrapper">
					<!--解約情報を追加 2013/12/14 by JiangHaoRan Start-->
					<input type="button" id="gesecond-outputBtn" value="契約書出力" class="googleEventBtn"/>
					<!--解約情報を追加 2013/12/14 by JiangHaoRan End-->
				</span>
			</logic:equal>
	<% }else if ("0".equals(SanyoAgent)) { %>
		<logic:equal name="CommonForm" property="mousikomi.enableOutputForPdf" value="1">
			<logic:equal name="CommonForm" property="mousikomi.enableUpdate" value="0">
				<logic:equal name="CommonForm" property="mousikomi.enableOutput" value="1">
					<logic:equal name="CommonForm" property="mousikomi.enableUpdate" value="0">
						<span class="gesecond-button-wrapper">
							<!--解約情報を追加 2013/12/14 by JiangHaoRan Start-->
							<input type="button" id="gesecond-outputBtn" value="契約書出力" class="googleEventBtn"/>
							<!--解約情報を追加 2013/12/14 by JiangHaoRan End-->
						</span>
					</logic:equal>
				</logic:equal>
			</logic:equal>
			<logic:equal name="CommonForm" property="mousikomi.enableUpdate" value="1">
				<logic:equal name="CommonForm" property="mousikomi.enableOutput" value="1">
					<logic:equal name="CommonForm" property="mousikomi.enableUpdate" value="1">
						<span class="gesecond-button-wrapper">
							<input type="button" class="gesecond-chara2" id='contentConfirm' value="変更" />
						</span>
						<span class="gesecond-button-wrapper">
							<!--解約情報を追加 2013/12/14 by JiangHaoRan Start-->
							<input type="button" id="gesecond-outputBtn" value="契約書出力" class="googleEventBtn"/>
							<!--解約情報を追加 2013/12/14 by JiangHaoRan End-->
						</span>
					</logic:equal>
				</logic:equal>
				<logic:equal name="CommonForm" property="mousikomi.enableOutput" value="0">
					<logic:equal name="CommonForm" property="mousikomi.enableUpdate" value="1">
						<span class="gesecond-button-wrapper">
							<input type="button" class="gesecond-chara2" id='contentConfirm' value="変更" />
						</span>
					</logic:equal>
				</logic:equal>
			</logic:equal>
		</logic:equal>
	<% } %>
	<!-- / .gesecond-form-footer-center --></div>
	<!-- / .gesecond-form-footer-A01 --></div>
	<logic:present name="CommonForm" property="a006VO">	
	<div id="gesecond-output">
	</logic:present>
	<logic:notPresent name="CommonForm" property="a006VO">	
	<div id="gesecond-output" style="display:none;">
	</logic:notPresent>
	<header class="gesecond-heading-lvl02">
		<h2>契約書出力オプション</h2>
	</header>

	<div class="gesecond-basic-panel-A01">
	<div class="gesecond-basic-panel-A01-content">
	<div class="gesecond-basic-panel-A01-content-inner">
	<ul class="gesecond-form-data-list-A01">
	<!-- Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/22 Start -->	
		<!-- 法人の場合 -->
		<logic:equal name="CommonForm" property="mousikomi.applicantcls" value="3">
			<li>
			<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
			<div align="left">
			<dt class="gesecond-form-data-title" style="width: 150px;">役職名[任意]</dt>
			</div>
			<dd class="gesecond-form-data-contents">
			<span class="gesecond-form-data"><html:text name="CommonForm" property="mousikomi.yakusyokuKana" styleClass="gesecond-text validate" size="30"  maxlength="10" styleId="yakusyokuKana" ></html:text></span>
			</dd>
			</dl>
			</li>
			<li>
			<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
			<div align="left">
			<dt class="gesecond-form-data-title" style="width: 150px;">代表者名[任意]</dt>
			</div>
			<dd class="gesecond-form-data-contents"> 
			<span class="gesecond-form-data"><html:text name="CommonForm" property="mousikomi.yakusyokuKanzi" styleClass="gesecond-text validate" size="30"  maxlength="9" styleId="yakusyokuKanzi" ></html:text></span>
			</dd>
			</dl>
			</li>
		</logic:equal>
	<!-- Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/22 End -->
		<li>
		<dl class="gesecond-form-definition-A01 gesecond-multiColumn">
		<div align="left">
		<dt class="gesecond-form-data-title" style="width: 150px;">契約者控え出力</dt>
		</div>
		<dd class="gesecond-form-data-contents" style="padding-left:50px;">
		<div class="gesecond-radio-group">
			<logic:equal name="CommonForm" property="mousikomi.pdfdistinguish" value="1">
				<div class="gesecond-ui-corner-left googleEventBtn-left1">
				<label for="radioNeedReceiptY" class="gesecond-checked">
				<input type="radio" class="gesecond-radio" name="adioNeedReceipt" value="adioNeedReceipt" id="radioNeedReceiptY" style="opacity: 0;" checked="checked">
				<span class="gesecond-outer">
				<span class="gesecond-inner gesecond-chara2">必要</span></span></label>
				<!-- / .gesecond-ui-corner-left --></div>
				<div class="gesecond-ui-corner-right googleEventBtn-left2">
				<label for="radioNeedReceiptN">
				<input type="radio" class="gesecond-radio" name="adioNeedReceipt" value="adioNeedReceipt" id="radioNeedReceiptN" style="opacity: 0;">
				<span class="gesecond-outer">
				<span class="gesecond-inner gesecond-chara2">不要</span></span></label>
				<!-- / .gesecond-ui-corner-right --></div>
			</logic:equal>
			<logic:equal name="CommonForm" property="mousikomi.pdfdistinguish" value="0">
				<div class="gesecond-ui-corner-left googleEventBtn-left1">
				<label for="radioNeedReceiptY">
				<input type="radio" class="gesecond-radio" name="adioNeedReceipt" value="adioNeedReceipt" id="radioNeedReceiptY" style="opacity: 0;">
				<span class="gesecond-outer">
				<span class="gesecond-inner gesecond-chara2">必要</span></span></label>
				<!-- / .gesecond-ui-corner-left --></div>
				<div class="gesecond-ui-corner-right googleEventBtn-left2">
				<label for="radioNeedReceiptN" class="gesecond-checked">
				<input type="radio" class="gesecond-radio" name="adioNeedReceipt" value="adioNeedReceipt" id="radioNeedReceiptN" style="opacity: 0;" checked="checked">
				<span class="gesecond-outer">
				<span class="gesecond-inner gesecond-chara2">不要</span></span></label>
				<!-- / .gesecond-ui-corner-right --></div>
			</logic:equal>
			<logic:empty name="CommonForm" property="mousikomi.pdfdistinguish">
				<div class="gesecond-ui-corner-left googleEventBtn-left1">
				<label for="radioNeedReceiptY" class="gesecond-checked">
				<input type="radio" class="gesecond-radio" name="adioNeedReceipt" value="adioNeedReceipt" id="radioNeedReceiptY" style="opacity: 0;" checked="checked">
				<span class="gesecond-outer">
				<span class="gesecond-inner gesecond-chara2">必要</span></span></label>
				<!-- / .gesecond-ui-corner-left --></div>
				<div class="gesecond-ui-corner-right googleEventBtn-left2">
				<label for="radioNeedReceiptN">
				<input type="radio" class="gesecond-radio" name="adioNeedReceipt" value="adioNeedReceipt" id="radioNeedReceiptN" style="opacity: 0;">
				<span class="gesecond-outer">
				<span class="gesecond-inner gesecond-chara2">不要</span></span></label>
				<!-- / .gesecond-ui-corner-right --></div>
			</logic:empty>
			<!-- / .gesecond-radio-group --></div>
		<p style="color: red;padding-left:285px">契約者控えを出力し契約者へお渡しください。</p>
		</dd>
		</dl>
		</li>
		<!--Add by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ）2014/07/22 Start -->
		<li>
		<dl class="gesecond-form-definition-A01 gesecond-multiColumn">
		<dt class="gesecond-form-data-title" style="width: 150px;">取扱店様控え出力</dt>
		<dd class="gesecond-form-data-contents" style="padding-left:50px;">
			<div class="gesecond-radio-group">
			<logic:equal name="CommonForm" property="mousikomi.pdfstoreFlg" value="1">
				<div class="gesecond-ui-corner-left googleEventBtn-left1">
				<label for="radioStoreControlY" class="gesecond-checked">
				<input type="radio" class="gesecond-radio" name="adioStoreControl" value="adioStoreControl" id="radioStoreControlY" style="opacity: 0;" checked="checked">
				<span class="gesecond-outer">
				<span class="gesecond-inner gesecond-chara2">必要</span></span></label>
				<!-- / .gesecond-ui-corner-left --></div>
				<div class="gesecond-ui-corner-right googleEventBtn-left2">
				<label for="radioStoreControlN">
				<input type="radio" class="gesecond-radio" name="adioStoreControl" value="adioStoreControl" id="radioStoreControlN" style="opacity: 0;">
				<span class="gesecond-outer">
				<span class="gesecond-inner gesecond-chara2">不要</span></span></label>
				<!-- / .gesecond-ui-corner-right --></div>
			</logic:equal>
			<logic:equal name="CommonForm" property="mousikomi.pdfstoreFlg" value="0">
				<div class="gesecond-ui-corner-left googleEventBtn-left1">
				<label for="radioStoreControlY">
				<input type="radio" class="gesecond-radio" name="adioStoreControl" value="adioStoreControl" id="radioStoreControlY" style="opacity: 0;">
				<span class="gesecond-outer">
				<span class="gesecond-inner gesecond-chara2">必要</span></span></label>
				<!-- / .gesecond-ui-corner-left --></div>
				<div class="gesecond-ui-corner-right googleEventBtn-left2">
				<label for="radioStoreControlN" class="gesecond-checked">
				<input type="radio" class="gesecond-radio" name="adioStoreControl" value="adioStoreControl" id="radioStoreControlN" style="opacity: 0;" checked="checked">
				<span class="gesecond-outer">
				<span class="gesecond-inner gesecond-chara2">不要</span></span></label>
				<!-- / .gesecond-ui-corner-right --></div>
			</logic:equal>
			<logic:empty name="CommonForm" property="mousikomi.pdfstoreFlg">
				<div class="gesecond-ui-corner-left googleEventBtn-left1">
				<label for="radioStoreControlY">
				<input type="radio" class="gesecond-radio" name="adioStoreControl" value="adioStoreControl" id="radioStoreControlY" style="opacity: 0;">
				<span class="gesecond-outer">
				<span class="gesecond-inner gesecond-chara2">必要</span></span></label>
				<!-- / .gesecond-ui-corner-left --></div>
				<div class="gesecond-ui-corner-right googleEventBtn-left2">
				<label for="radioStoreControlN" class="gesecond-checked">
				<input type="radio" class="gesecond-radio" name="adioStoreControl" value="adioStoreControl" id="radioStoreControlN" style="opacity: 0;" checked="checked">
				<span class="gesecond-outer">
				<span class="gesecond-inner gesecond-chara2">不要</span></span></label>
				<!-- / .gesecond-ui-corner-right --></div>
			</logic:empty>
			<!-- / .gesecond-radio-group --></div>
		</dd>
		</dl>
		</li>
		
		<li>
		<dl class="gesecond-form-definition-A01 gesecond-multiColumn">
		<dt class="gesecond-form-data-title" style="width: 150px;">カバーページ</dt>
		<dd class="gesecond-form-data-contents" style="padding-left:50px;">
			<div class="gesecond-radio-group">
			<logic:equal name="CommonForm" property="mousikomi.pdfcoverFlg" value="1">
				<div class="gesecond-ui-corner-left googleEventBtn-left1">
				<label for="radioKabaPageY" class="gesecond-checked">
				<input type="radio" class="gesecond-radio" name="adioKabaPage" value="adioKabaPage" id="radioKabaPageY" style="opacity: 0;" checked="checked">
				<span class="gesecond-outer">
				<span class="gesecond-inner gesecond-chara2">必要</span></span></label>
				<!-- / .gesecond-ui-corner-left --></div>
				<div class="gesecond-ui-corner-right googleEventBtn-left2">
				<label for="radioKabaPageN">
				<input type="radio" class="gesecond-radio" name="adioKabaPage" value="adioKabaPage" id="radioKabaPageN" style="opacity: 0;">
				<span class="gesecond-outer">
				<span class="gesecond-inner gesecond-chara2">不要</span></span></label>
				<!-- / .gesecond-ui-corner-right --></div>
			</logic:equal>
			<logic:equal name="CommonForm" property="mousikomi.pdfcoverFlg" value="0">
				<div class="gesecond-ui-corner-left googleEventBtn-left1">
				<label for="radioKabaPageY">
				<input type="radio" class="gesecond-radio" name="adioKabaPage" value="adioKabaPage" id="radioKabaPageY" style="opacity: 0;">
				<span class="gesecond-outer">
				<span class="gesecond-inner gesecond-chara2">必要</span></span></label>
				<!-- / .gesecond-ui-corner-left --></div>
				<div class="gesecond-ui-corner-right googleEventBtn-left2">
				<label for="radioKabaPageN" class="gesecond-checked">
				<input type="radio" class="gesecond-radio" name="adioKabaPage" value="adioKabaPage" id="radioKabaPageN" style="opacity: 0;" checked="checked">
				<span class="gesecond-outer">
				<span class="gesecond-inner gesecond-chara2">不要</span></span></label>
				<!-- / .gesecond-ui-corner-right --></div>
			</logic:equal>
			<logic:empty name="CommonForm" property="mousikomi.pdfcoverFlg">
				<div class="gesecond-ui-corner-left googleEventBtn-left1">
				<label for="radioKabaPageY">
				<input type="radio" class="gesecond-radio" name="adioKabaPage" value="adioKabaPage" id="radioKabaPageY" style="opacity: 0;">
				<span class="gesecond-outer">
				<span class="gesecond-inner gesecond-chara2">必要</span></span></label>
				<!-- / .gesecond-ui-corner-left --></div>
				<div class="gesecond-ui-corner-right googleEventBtn-left2">
				<label for="radioKabaPageN" class="gesecond-checked">
				<input type="radio" class="gesecond-radio" name="adioKabaPage" value="adioKabaPage" id="radioKabaPageN" style="opacity: 0;" checked="checked">
				<span class="gesecond-outer">
				<span class="gesecond-inner gesecond-chara2">不要</span></span></label>
				<!-- / .gesecond-ui-corner-right --></div>
			</logic:empty>
			<!-- / .gesecond-radio-group --></div>
		</dd>
		</dl>
		</li>
		<!--Add by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ）2014/07/22 End -->
		<li>
		<dl class="gesecond-form-definition-A01 gesecond-multiColumn">
		<dt class="gesecond-form-data-title">月額リース料の表示</dt>
		<dd class="gesecond-form-data-contents" style="padding-left:50px;">
		<div class="gesecond-radio-group">
			<html:hidden name="CommonForm" property="monthAmtFlg" />
			<logic:equal name="CommonForm" property="monthAmtFlg" value="0">
				<div class="gesecond-ui-corner-left googleEventBtn-left3" style="height:65px;">
					<label for="radioBlankMoneyY" class="gesecond-checked">
					<input type="radio" class="gesecond-radio" name="radioBlankMoney" value="radioBlankMoney" id="radioBlankMoneyY" style="opacity: 0;" disabled="disabled" checked="checked">
					<span class="gesecond-outer"><span class="gesecond-inner gesecond-chara2">表示なし</span></span></label>
					<!-- / .gesecond-ui-corner-left --></div>
			    <div class="gesecond-ui-corner-right googleEventBtn-left4" style="height:65px;">
					<label for="radioBlankMoneyN" class="gesecond-disabled">
					<input type="radio" class="gesecond-radio" name="radioBlankMoney" value="radioBlankMoney" id="radioBlankMoneyN" style="opacity: 0;" disabled="disabled">
					<span class="gesecond-outer"><span class="gesecond-inner gesecond-chara2">表示する</span></span></label>
				<!-- / .gesecond-ui-corner-right --></div>
			</logic:equal>
			<logic:equal name="CommonForm" property="monthAmtFlg" value="1">
				<logic:equal name="CommonForm" property="mousikomi.noMoneyFlg" value="1">
					<div class="gesecond-ui-corner-left googleEventBtn-left3" style="height:65px;">
						<label for="radioBlankMoneyY" class="gesecond-checked">
						<input type="radio" class="gesecond-radio" name="radioBlankMoney" value="radioBlankMoney" id="radioBlankMoneyY" style="opacity: 0;" checked="checked">
						<span class="gesecond-outer"><span class="gesecond-inner gesecond-chara2">表示なし</span></span></label>
					<!-- / .gesecond-ui-corner-left --></div>
				    <div class="gesecond-ui-corner-right googleEventBtn-left4" style="height:65px;">
					    <label for="radioBlankMoneyN">
						<input type="radio" class="gesecond-radio" name="radioBlankMoney" value="radioBlankMoney" id="radioBlankMoneyN" style="opacity: 0;">
						<span class="gesecond-outer"><span class="gesecond-inner gesecond-chara2">表示する</span></span></label>
					<!-- / .gesecond-ui-corner-right --></div>
				</logic:equal>
				<logic:notEqual name="CommonForm" property="mousikomi.noMoneyFlg" value="1">
					<div class="gesecond-ui-corner-left googleEventBtn-left3" style="height:65px;">
			 			<label for="radioBlankMoneyY">
						<input type="radio" class="gesecond-radio" name="radioBlankMoney" value="radioBlankMoney" id="radioBlankMoneyY" style="opacity: 0;">
						<span class="gesecond-outer"><span class="gesecond-inner gesecond-chara2">表示なし</span></span></label>
					<!-- / .gesecond-ui-corner-left --></div>
				    <div class="gesecond-ui-corner-right googleEventBtn-left4" style="height:65px;">
					    <label for="radioBlankMoneyN" class="gesecond-checked">
						<input type="radio" class="gesecond-radio" name="radioBlankMoney" value="radioBlankMoney" id="radioBlankMoneyN" style="opacity: 0;" checked="checked">
						<span class="gesecond-outer"><span class="gesecond-inner gesecond-chara2">表示する</span></span></label>
					<!-- / .gesecond-ui-corner-right --></div>
				</logic:notEqual>
			</logic:equal>
		<!-- / .gesecond-radio-group --></div>
		<p style="color: red">「表示なし」を選択いただいた場合、月額リース料欄に手書きで金額をご記載いただけます。<br>リース料総額が審査申込金額より少額となる場合のみ記載可能です。<br>※増額の場合は再審査が必要となります。</p>
		</dd>
		</dl>
		</li>
		<logic:notEmpty name="CommonForm" property="kaiyakuChkFlg">
			<li>
			<dl class="gesecond-form-definition-A01 gesecond-multiColumn">
			<dt class="gesecond-form-data-title">グレードアップの解約書類を出力</dt>
			<dd class="gesecond-form-data-contents" style="padding-left:50px;" id="kaiyakuFuyo">
			<div class="gesecond-radio-group">
				<logic:equal name="CommonForm" property="mode" value="KAIYAKU">
					<div class="gesecond-ui-corner-left googleEventBtn-left5" style="height:65px;">
				    <label for="radioNeedGradeupY" class="gesecond-checked">
					<input type="radio" class="gesecond-radio" name="radioNeedGradeup" value="radioNeedGradeup" id="radioNeedGradeupY" style="opacity: 0;" onclick="showKaikei()" checked="checked">
					<span class="gesecond-outer"><span class="gesecond-inner gesecond-chara2">必要</span></span></label>
					<!-- / .gesecond-ui-corner-left --></div>
				    <div class="gesecond-ui-corner-right googleEventBtn-left6" style="height:65px;">
				    <label for="radioNeedGradeupN">
					<input type="radio" class="gesecond-radio" name="radioNeedGradeup" value="radioNeedGradeup" id="radioNeedGradeupN" style="opacity: 0;" onclick="showKaikei()">
					<span class="gesecond-outer"><span class="gesecond-inner gesecond-chara2">不要</span></span></label>
					<!-- / .gesecond-ui-corner-right --></div>
				</logic:equal>
				<logic:notEqual name="CommonForm" property="mode" value="KAIYAKU">
					<div class="gesecond-ui-corner-left googleEventBtn-left5" style="height:65px;">
				    <label for="radioNeedGradeupY">
					<input type="radio" class="gesecond-radio" name="radioNeedGradeup" value="radioNeedGradeup" id="radioNeedGradeupY" style="opacity: 0;" onclick="showKaikei()">
					<span class="gesecond-outer"><span class="gesecond-inner gesecond-chara2">必要</span></span></label>
					<!-- / .gesecond-ui-corner-left --></div>
				    <div class="gesecond-ui-corner-right googleEventBtn-left6" style="height:65px;">
				    <label for="radioNeedGradeupN" class="gesecond-checked">
					<input type="radio" class="gesecond-radio" name="radioNeedGradeup" value="radioNeedGradeup" id="radioNeedGradeupN" style="opacity: 0;" onclick="showKaikei()" checked="checked" >
					<span class="gesecond-outer"><span class="gesecond-inner gesecond-chara2">不要</span></span></label>
					<!-- / .gesecond-ui-corner-right --></div>
				</logic:notEqual>
			<!-- / .gesecond-radio-group --></div>
			<logic:equal name="CommonForm" property="mode" value="KAIYAKU">
			<p style="color: red;margin-bottom:0px;" id="kaiyaku_warning">10日までに出力される場合は当月/翌月、11日以降の場合は翌月/翌々月か<br>らの選択となります。最終引落月が変更となる場合は申入書の差替が必要<br>となります。</p>
			<div class="gesecond-data-field-group" id="saisentaku_div">
				<dl class="gesecond-form-definition-B01" id="saisentaku">
					<dt style="font-size: 100%;">既契約の最終引落月：
					<html:select property="hikiOtoshimonth" name="CommonForm" styleClass="gesecond-select gesecond-select-133" styleId="hikiOtoshimonth_id" onchange="calcKaiyaku()">
						<option value=""></option>
						<option value='<bean:write name="CommonForm" property="month1"/>'><bean:write name="CommonForm" property="hikiOtoshimonth01" /></option>
						<option value='<bean:write name="CommonForm" property="month2"/>'><bean:write name="CommonForm" property="hikiOtoshimonth02" /></option>
					</html:select>
					</dt>
					<dt style="font-size: 100%">GU既契約：<bean:write name="CommonForm" property="mousikomi.gu_ankkeino" /></dt>
					<dt style="font-size: 100%">支払方法：相殺</dt>
					<dt style="font-size: 100%">解約損害金（税抜）：<html:text name="CommonForm" property="gu_kaiyakukin1" style="border: #ffffff; border-style: solid; border-top-width: 0px; border-right-width: 0px; border-bottom-width: 1px; border-left-width: 0px;" readonly="true"/></dt>
				</dl>
			</div><!-- /.gesecond-data-field-group -->
			</logic:equal>
			</dd>
			</dl>
			</li>
		</logic:notEmpty>
		<!-- 20160523 add by shanyi for セコムグループ EM特約デジ契対応 start -->
		<logic:equal name="CommonForm" property="showSecomEmFlg" value="1">
			<li style="height:35px;">
				<dl>
					<dd style="font-size:87.5%;margin-left:0px;" id="secomEm">
						<div style="float:left;">
							<input type="radio" name="radioEM" value="1" id="radioEM_Y"/><label for="radioEM_Y">EM特約あり</label>
							<input type="radio" name="radioEM" value="0" id="radioEM_N"/><label for="radioEM_N">EM特約無し</label>&nbsp;&nbsp;&nbsp;&nbsp;
						</div>
					</dd>
				</dl>
			</li>
		</logic:equal>
		<!-- 20160523 add by shanyi for セコムグループ EM特約デジ契対応 end -->
		</ul>
		<!-- / .gesecond-basic-panel-A01-content-inner --></div>
		<!-- / .gesecond-basic-panel-A01-content --></div>
		<!-- / .gesecond-basic-panel-A01 --></div>
		
		<logic:present name="CommonForm" property="a006VO">	
		<bean:define name="CommonForm" property="a006VO" id ="item" />
		<!--税率区分-->
		<html:hidden name="item" property="taxkbn" />
		<header class="gesecond-heading-lvl02" id="kaiyaku_header">
		<h2>解約情報詳細</h2>
		</header>
		<div class="gesecond-basic-panel-A01" id="kaiyaku_meisai">
			<div class="gesecond-basic-panel-A01-content">
				<div class="gesecond-basic-panel-A01-content-inner">
					<div class="gesecond-action-block-A01">
						<div class="gesecond-action-area-L">
							<div class="gesecond-toggle-panel">												
								<ul class="gesecond-form-data-list-A01">
									<li>
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title">契約者名</dt>
											<dd class="gesecond-form-data-contents">
												<span class="gesecond-form-data"><strong class="gesecond-strong"><bean:write name="item" property="knjKeinam" /></strong></span>
											</dd>
										</dl>
									</li>
									<li class="gesecond-devided3">
										<div class="gesecond-form-layout-block">
											<div class="gesecond-form-column">
												<dl class="gesecond-form-definition-A01">
													<logic:equal name="item" property="knjSeido" value="クレ">
													<dt class="gesecond-form-data-title">支払総額</dt>
														<dd class="gesecond-form-data-contents">
															<span class="gesecond-form-data gesecond-text-right"><bean:write name="item" property="numKeikin" />円</span>
															<!--解約損害金計算用 -->
															<html:hidden name="item" property="numGetgak" value="0"/>
														</dd>
													</logic:equal>
													<logic:notEqual name="item" property="knjSeido" value="クレ">
													<dt class="gesecond-form-data-title">月額</dt>
														<dd class="gesecond-form-data-contents">
															<span class="gesecond-form-data gesecond-text-right"><bean:write name="item" property="numGetgak" />円</span>
															<!--解約損害金計算用 -->
															<html:hidden name="item" property="numGetgak" />
														</dd>
													</logic:notEqual>
												</dl>
												<!-- / .gesecond-form-column --></div>
										<div class="gesecond-form-column">
											<dl class="gesecond-form-definition-A01">
												<logic:equal name="item" property="knjSeido" value="クレ">
												<dt class="gesecond-form-data-title">回数</dt>
													<dd class="gesecond-form-data-contents">
														<span class="gesecond-form-data"><bean:write name="item" property="numKeicnt" /></span>
													</dd>
												</logic:equal>
												<logic:notEqual name="item" property="knjSeido" value="クレ">
													<dt class="gesecond-form-data-title">期間</dt>
													<dd class="gesecond-form-data-contents">
														<span class="gesecond-form-data"><bean:write name="item" property="numKeicnt" />ヶ月</span>
													</dd>
												</logic:notEqual>
											</dl>
											<!-- / .gesecond-form-column --></div>
										<div class="gesecond-form-column">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">支払完了</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="item" property="ankKanym" /></span>
												</dd>
											</dl>
								<!-- / .gesecond-form-column --></div>
								<!-- / .gesecond-form-layout-block --></div>
									</li>
								</ul>
								<ul class="gesecond-form-data-list-A01">
									<li class="gesecond-devided3">
										<div class="gesecond-form-layout-block">
											<div class="gesecond-form-column">
												<dl class="gesecond-form-definition-A01">
													<dt class="gesecond-form-data-title">想定残高</dt>
													<dd class="gesecond-form-data-contents">
														<span class="gesecond-form-data gesecond-text-right"><bean:write name="item" property="numSotzango" />円</span>
														<!--解約損害金計算用 -->
														<html:hidden name="item" property="numSotzangoDb"/>
													</dd>
												</dl>
											<!-- / .gesecond-form-column --></div>
										<div class="gesecond-form-column">
												<dl class="gesecond-form-definition-A01">
													<dt class="gesecond-form-data-title">契約番号</dt>
													<dd class="gesecond-form-data-contents">
														<span class="gesecond-form-data"><bean:write name="item" property="ankKeino" /></span>
													</dd>
												</dl>
										<!-- / .gesecond-form-column --></div>
										<div class="gesecond-form-column">
												<dl class="gesecond-form-definition-A01">
														<logic:equal name="item" property="knjSeido" value="クレ">
															<dt class="gesecond-form-data-title">制度</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data">ビジネスローン</span>
																</dd>
														</logic:equal>
														<logic:notEqual name="item" property="knjSeido" value="クレ">
															<dt class="gesecond-form-data-title">制度</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item" property="knjSeido" /></span>
																</dd>
														</logic:notEqual>
												</dl>
										<!-- / .gesecond-form-column --></div>
										<!-- / .gesecond-form-layout-block --></div>
									</li>
									<li class="gesecond-devided3">
										<div class="gesecond-form-layout-block">
											<div class="gesecond-form-column">
												<dl class="gesecond-form-definition-A01">
													<dt class="gesecond-form-data-title">ｽﾃｰﾀｽ</dt>
													<dd class="gesecond-form-data-contents">
														<span class="gesecond-form-data gesecond-text-right"><bean:write name="item" property="anksts_a" /></span>
													</dd>
												</dl>
											<!-- / .gesecond-form-column --></div>
										<!-- / .gesecond-form-layout-block --></div>
									</li>
									<logic:notEmpty name="item" property="itemSub">
									<li>
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title">物件情報</dt>
											<dd class="gesecond-form-data-contents">
												<ul class="gesecond-item-ul01">
													<logic:iterate id="itemSub" name="item" property="itemSub">
													<li>
														<table class="gesecond-item-table01">
															<thead>
															<tr>
																<th class="gesecond-itemNum">物件番号</th>
																<td class="gesecond-itemNum"><bean:write name="itemSub" property="ankbushucd" /></td>
															</tr>
															</thead>
															<tbody>
															<tr>
																<th class="gesecond-itemName">物件名</th>
																<td class="gesecond-itemName"><bean:write name="itemSub" property="knjbushukjnm" /></td>
																
																<th class="gesecond-unitNum">台数</th>
																<td colspan="3" class="gesecond-unitNum"><bean:write name="itemSub" property="numtaisuu" /></td>
															</tr>
															<tr>
																<th class="gesecond-maker">メーカー名</th>
																<td class="gesecond-maker"><bean:write name="itemSub" property="knjmekanm" /></td>
																
																<th class="gesecond-type">型式</th>
																<td class="gesecond-type"><bean:write name="itemSub" property="ankkata" /></td>
																
																<th class="gesecond-productNum">製造番号</th>
																<td class="gesecond-productNum"><bean:write name="itemSub" property="knjbushukjnm" /></td>
															</tr>
															<tr>
																<th class="gesecond-address">物件設置先</th>
																<td colspan="5" class="gesecond-address"><bean:write name="itemSub" property="knjsechijusho" /></td>
															</tr>
															</tbody>
														</table>
													</li>
													</logic:iterate>
												</ul>
											</dd>
										</dl>
									</li>
									</logic:notEmpty>
									<li class="gesecond-with-solid-border-bottom">
										<div class="gesecond-form-column">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">商品名</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data" style="width:369px;"><bean:write name="item" property="knjHinnam" /></span>
												</dd>
											</dl>
										</div>
										<div class="gesecond-form-column">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">承認番号</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="item" property="ankTyumonNo" /></span>
												</dd>
											</dl>
										</div>
									</li>
									<bean:define name="item" property="ankKohokbn" id ="ankKohokbnView" />
									<bean:define name="item" property="ankKeinamkbn" id ="ankKeinamkbnView" />
									<%if (("3".equals(ankKohokbnView) && "1".equals(ankKeinamkbnView)) || ("2".equals(ankKohokbnView) && "1".equals(ankKeinamkbnView))) { %>
									<%} else { %>
										<li class="gesecond-devided2">
											<div class="gesecond-form-layout-block">
												<div class="gesecond-form-column">
													<dl class="gesecond-form-definition-A01">
														<dt class="gesecond-form-data-title">郵便番号</dt>
														<dd class="gesecond-form-data-contents">
															<span class="gesecond-form-data"><bean:write name="item" property="ankZipno" /></span>
														</dd>
													</dl>
											<!-- / .gesecond-form-column --></div>
											<div class="gesecond-form-column">
													<dl class="gesecond-form-definition-A01">
														<dt class="gesecond-form-data-title">電話番号</dt>
														<dd class="gesecond-form-data-contents">
															<span class="gesecond-form-data"><bean:write name="item" property="ankTelno" /></span>
														</dd>
													</dl>
										<!-- / .gesecond-form-column --></div>
										<!-- / .gesecond-form-layout-block --></div>
								
										</li>
										<li>
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">住所</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="item" property="knjJusho" /></span>
												</dd>
											</dl>
										</li>
									<%} %>
								</ul>
							</div>
						</div>
						<div class="gesecond-action-area-R">
							<button type="button" class="gesecond-blue-button selectAgain googleEventBtn"><span>再選択</span></button>
						<!-- / .gesecond-action-area-R --></div>
					</div>
				</div>
			</div>
		</div>
		</logic:present>
		<!--解約情報を追加 2013/12/14 by JiangHaoRan End-->

	<div class="gesecond-form-footer-A01">
	<div class="gesecond-form-footer-center">
	<input type="button" value="PDFで契約書を出力※" class="gesecond-button-type-pdf" id="printButton"><br/><br/>
	<!-- Mod by sunjiayang for UATで応急対応 2014/08/05 Start -->
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 	<FONT COLOR="RED" size=2pt style="float:left;padding-left:145px;">※SMFLキャピタル指定の複写式契約書の出力（PDF）。 プリンター出力の際には、A4用紙に片面印刷にてお願いします。</FONT><br/> -->
	<FONT COLOR="RED" size=2pt style="float:left;padding-left:145px;">※三井住友ファイナンス＆リース指定の複写式契約書の出力（PDF）。 プリンター出力の際には、A4用紙に片面印刷にてお願いします。</FONT><br/>
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
	<!-- Mod by sunjiayang for UATで応急対応 2014/08/05 End -->
	<FONT style="float:left;padding-left:145px;margin-top:7px;" size=2pt>デジタルプリント契約書をダウンロードするまでに数十秒かかる場合があります。何卒ご容赦ください。</FONT><br/>
	<!-- Add by sunjiayang for S0140034　デジ契約、約款テキスト対応 2014/06/11 Start -->
	<FONT COLOR="RED" style="float:left;padding-left:145px;;margin-top:7px;" size=2pt id="caution">※契約書が印字されましたら、文字の欠落などがないかを必ずご確認下さい。</FONT>
	<!-- Add by sunjiayang for S0140034　デジ契約、約款テキスト対応 2014/06/11 End -->
	<!-- / .gesecond-form-footer-center --></div>
	<!-- / .gesecond-form-footer-A01 --></div>
	
	</div>
	</div>


<noscript>
<p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p>
</noscript>
<logic:notEqual name="CommonForm" property="mode" value="FAILURE">
	<logic:notEmpty name="CommonForm" property="checkMessage">
	<bean:define id="checkMessage" name="CommonForm" property="checkMessage"/>
		<script language="JavaScript">
			$(function(){
				var ankseirino = document.forms["SampleRequestForm"].elements["ankseirino"].value;
				var tokenid = document.forms["SampleRequestForm"].elements["tokenid"].value;
				if (confirm('<%=checkMessage%>')){
					bukkenFunction.resetPrice();
					//Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 Start
					if($("#dateOfnouhin").val() == "YYYY/MM/DD"){
						$("#dateOfnouhin").val("");
					}
					//Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 End
					document.SampleRequestForm.action = "SampleRequest.do?mode=KOUSHIN";
					loadingWrapper();
					document.SampleRequestForm.submit();
				} else {
					document.SampleRequestForm.action = "SampleRequest.do?mode=Change&ankseirino="+ankseirino+"&knjStatus=0&token="+tokenid;
					loadingWrapper();
					document.SampleRequestForm.submit();
				}
			});
		</script>
	</logic:notEmpty>
</logic:notEqual>
<logic:equal name="CommonForm" property="mode" value="FAILURE">
	<logic:notEmpty name="CommonForm" property="checkMessage">
	<bean:define id="checkMessage" name="CommonForm" property="checkMessage"/>
		<script language="JavaScript">
			$(function(){
				var ankseirino = document.forms["SampleRequestForm"].elements["ankseirino"].value;
				var tokenid = document.forms["SampleRequestForm"].elements["tokenid"].value;
				alert('<%=checkMessage%>');
				document.SampleRequestForm.action =  "SampleRequest.do?mode=Change&ankseirino="+ankseirino+"&knjStatus=0&token="+tokenid;
				loadingWrapper();
				document.SampleRequestForm.submit();
			});
		</script>
	</logic:notEmpty>
</logic:equal>
<script language="JavaScript">
	window.onload = showPage;
	function radioMonthlyCheck(){
		$("#takText").removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
	}
	
	function radioTotalCheck(){
		$("#takText").removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
	}
	
	
function showPage() {
	//Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28
	changesize();
	<%
	String refresh = (String)request.getAttribute("refresh");
	String successflg = (String)request.getAttribute("successflg");
	if(refresh != null){
		if(Integer.parseInt(refresh) == 2){
		%>
			popUpAddrListForOnload();
		<%
		}
		else if (Integer.parseInt(refresh) == 1) {%>
			setSearchAddrForOne('<%=(String)request.getAttribute("addsechizipNo1")%>', '<%=(String)request.getAttribute("addsechizipNo2")%>', <%=(String)request.getAttribute("addrValue1")%>, <%=(String)request.getAttribute("addrValue2")%>, <%=(String)request.getAttribute("addrValue4")%>, <%=(String)request.getAttribute("addrValue5")%>, <%=(String)request.getAttribute("shikucd")%>, document.forms['SampleRequestForm'].elements['bukenDiv'].value);
		<%}
	}
	if(successflg != null){
		%>
		closewindow();
		<%
	}
	%>
	var mode = document.forms["SampleRequestForm"].elements["mode"].value;
	if (mode == 'KAIYAKU') {
		$("#hikiOtoshimonth_id").focus();
	}
}

</script>
<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
<%
if ("ipad".equals(userAgent)) {
%>
<script language="JavaScript">
	document.onreadystatechange = function(){
		if (document.readyState=="interactive") {
			$('#mainpage').css({'display':'none'});
			$('#keiyakuArea').css({'display':'none'});
			$('#jushoArea').css({'display':'none'});
		}
		if(document.readyState=="complete") {
	        $('#mainpage').css({'display':'block'});
	        $('#keiyakuArea').css({'display':'none'});
			$('#jushoArea').css({'display':'none'});
        }
	};
	
	function setJushoArea(){
		$('#mainpage').css({'display':'none'});
		$('#jushoArea').css({'display':'block'});
		$('#keiyakuArea').css({'display':'none'});
	}
	
	function resetJushoArea(){
		$('#mainpage').css({'display':'block'});
		$('#jushoArea').css({'display':'none'});
		$('#keiyakuArea').css({'display':'none'});
	}
	
	//契約iFrame
	function setKeiyakuFrameHeight(){
		var iframe = document.getElementById("kaiyakuAreaFrame");
		var iframeHeight = iframe.contentWindow.document.documentElement.scrollHeight;
		if(iframeHeight != 0){
			document.getElementById("kaiyakuArea").style.height = iframeHeight+"px";
		}
	}
	function setKeiyakuArea(){
		$('#mainpage').css({'display':'none'});
		$('#jushoArea').css({'display':'none'});
		$('#kaiyakuArea').css({'display':'block'});
	}
	function resetKeiyakuArea(){
		$('#mainpage').css({'display':'block'});
		$('#jushoArea').css({'display':'none'});
		$('#kaiyakuArea').css({'display':'none'});
	}
	function removeRoading(){
		$("#loading-wrapper").remove();
	}
</script>
<%} %>
</html:form>
</div>
</body>
</html>
