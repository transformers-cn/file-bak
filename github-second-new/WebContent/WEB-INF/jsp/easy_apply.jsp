<%
//Classification: GE Confidential
/**
*
* File Name: easy_apply.jsp (申込新規画面jsp)
*　　　　 
* Created: 2013/12/13
* Original Author: SunJiaYang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/12/13		SunJiaYang		新規作成
*	2.0		2014/03/18		SunJiaYang		GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します
*	3.0     2014/05/28		SunJiaYang		GEA3_SECOND No.27:申込コメント・納品予定日を追加します
**/
%>

<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ page import="jp.co.gesc.base.constant.SystemConstant,jp.co.gesc.second.valueobject.A026VO01,jp.co.gesc.second.web.form.SampleRequestForm"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>

<!DOCTYPE html>
	<html lang="ja">
	<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 	<title>営業支援-簡単契約 | SMFLキャピタル SECOND PLUS</title> -->
	<title>営業支援-簡単契約 | 三井住友ファイナンス＆リース SECOND PLUS</title>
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
	<script src="js/jquery-1.7.2.min.js"></script>
	
	<!-- +localScript -->
	<script src="js/changeInputSelector.js"></script>
	<!-- +/localScript -->
	<script src="js/jquery.ah-placeholder.js"></script>
	<script src="js/ui.js"></script>
	<script src="js/CommonFunction.js"></script>
	<script language="JavaScript" src="js/easy_apply.js"></script>
	
	<script src="js/easy_apply_validation.js"></script>
	<!--[if lt IE 9]>
	<script src="js/html5.js"></script>
	<![endif]-->
	<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 Start -->	
	<SCRIPT language="JavaScript" src="js/utils.js"></SCRIPT>
	<SCRIPT language="JavaScript" src="js/calendar.js"></SCRIPT>
	<SCRIPT language="JavaScript" src="js/calendar-setup.js"></SCRIPT>
	<SCRIPT language="JavaScript" src="js/calendar-en.js"></SCRIPT>
	<SCRIPT language="JavaScript" src="js/tooltips.js"></SCRIPT>
	<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 End -->
	<script language="JavaScript">
		$(document).ready(function(){
			$(".takmoney").val(numCommaSet($(".takmoney").val()));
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
		});
		window.onload = changeTori;
		var refresh = "";
		var successflg = "";
	<%
	
	String successflg = (String)request.getAttribute("successflg");
	if(successflg != null){
		%>
		window.onload = closeWindow;
		<%
	}
	%>
	
		
		function popUpAddrList() {
			document.forms["SampleRequestForm"].elements["kigyouInfo.isPopWIn"].value="";
			var url = "A027_02.do?mode=SELINI&ankZip1=" + $("#postCd1").val() + "&ankZip2=" + $("#postCd2").val();
			popUpWindow(url,1200,800,0,0,0,1,0,0);
		}
		
		function closeWindow(){
			window.parent.reloadAppStatus();
			window.parent.jQuery().colorbox.close();
		}
		
		function changeTori(){
			//Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28
			changesize();
			
			if (document.forms["SampleRequestForm"].elements["kigyouInfo.typeSelect"].value == 1) {
				$( '.gesecond-switch-content' ).hide();
				$( '.gesecond-switch-content._dummy_01-1').show();
			} 
			if (document.forms["SampleRequestForm"].elements["kigyouInfo.typeSelect"].value == 2) {
				$( '.gesecond-switch-content' ).hide();
				$( '.gesecond-switch-content._dummy_01-2').show();
			}
		}
		
		// 登録済担当者検索画面で担当者を選択して、ユーザーID、メールなど情報をセットする。
		function setMailAdress(userId, userName, userMail, userMail2, ankJudgeResultNotice){
			document.forms["SampleRequestForm"].elements["tantouInfo.resetFlag"].value = "1";
			
			$('#personnelSearchVal').val(userName);
			$('input[name="tantouInfo.storeUserId"]').val(userId);
			//ログインユーザーのメール１を保存する
			$('input[name="tantouInfo.userMail"]').data('orignalData', $('input[name="tantouInfo.userMail"]').val());
			//担当者のメール１をセットする
			$('input[name="tantouInfo.userMail"]').val(userMail)
			//ログインユーザーのメール２を保存する
			$('input[name="tantouInfo.userMail2"]').data('orignalData', $('input[name="tantouInfo.userMail2"]').val());
			//担当者のメール２をセットする
			$('input[name="tantouInfo.userMail2"]').val(userMail2);
			if (ankJudgeResultNotice == "1") {
			    $('.gesecond-form-note-A003').hide();
				$('.gesecond-form-note-A03').show();
				$('#showKanryoInfo').show();
			} else {
				$('.gesecond-form-note-A03').hide();
				$('.gesecond-form-note-A003').show();
				$('#showKanryoInfo').hide();
				//"9"は、"0"、"1"以外の区分です、無意味です。
				ankJudgeResultNotice = "0";
			}
			//審査結果メール通知可能フラグ担当者を保存する
			$('input[name="tantouInfo.ankJudgeResultNotice2"]').data('orignalData', $('input[name="tantouInfo.ankJudgeResultNotice2"]').val());
			//審査結果メール通知可能フラグ担当者をセットする
			$('input[name="tantouInfo.ankJudgeResultNotice2"]').val(ankJudgeResultNotice);
			
			displayStoreUserMail();
			$('#personnelSearchVal').attr('readonly', true).attr('tabindex','-1').addClass("gesecond-disabled");
			$('#tantou').val('リセット').data('reset', 'Y');
		}
		//住所検索iFrame
		function setJushoArea(){
			$('#mainpage').css({'display':'none'});
			$('#jushoArea').css({'display':'block'});
		}
		function resetJushoArea(){
			$('#mainpage').css({'display':'block'});
			$('#jushoArea').css({'display':'none'});
		}
		<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 Start-->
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
		<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 End-->
	</script>	

	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->

	</head>
	<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 -->	
	<body id="gesecond-lease-application-01" style="z-index:10" onresize="changesize();">
		<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
		<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
		<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
		<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
		<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
		<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
	
	<div id="mainpage" style="display: block;">
	<!-- [[[ GESECOND-MAIN-AREA ]]] -->
	<html:form action="/SampleRequest.do" styleId="SampleRequestForm">
	<bean:define id="CommonForm" name="SampleRequestForm" />
	
	<!-- 【WEB申込】（申込担当） -->
	<html:hidden name="CommonForm" property="tantouInfo.userId"/>
	<html:hidden name="CommonForm" property="tantouInfo.userName"/>
	<html:hidden name="CommonForm" property="tantouInfo.storeCode"/>
	<html:hidden name="CommonForm" property="tantouInfo.storeName"/>
	<html:hidden name="CommonForm" property="tantouInfo.userMail"/>
	<html:hidden name="CommonForm" property="tantouInfo.userMail2"/>
	<html:hidden name="CommonForm" property="tantouInfo.userMailInit"/>
	<html:hidden name="CommonForm" property="tantouInfo.userMail2Init"/>
	<html:hidden name="CommonForm" property="tantouInfo.storeUserId"/>
	
	<html:hidden name="CommonForm" property="tantouInfo.canPress"/>
	<html:hidden name="CommonForm" property="tantouInfo.canUseMdfy"/>
	<html:hidden name="CommonForm" property="tantouInfo.canUseShiharai"/>
	<html:hidden name="CommonForm" property="tantouInfo.canUseMousikomi"/>
	<html:hidden name="CommonForm" property="tantouInfo.canUseWebMousikomi"/>
	<html:hidden name="CommonForm" property="tantouInfo.webRequest"/>
	<html:hidden name="CommonForm" property="tantouInfo.ankUkehou"/>
	<html:hidden name="CommonForm" property="tantouInfo.resetFlag"/>
	<html:hidden name="CommonForm" property="tantouInfo.ankJudgeResultNotice"/>
	<html:hidden name="CommonForm" property="tantouInfo.ankJudgeResultNotice2"/>
	<html:hidden name="CommonForm" property="tantouInfo.ankContractOutputFlg"/>
	<!-- 【WEB申込 企業情報入力】 -->
	<html:hidden name="CommonForm" property="kigyouInfo.stateSelect" value="3"/><!-- ＧＥＡ２の申込形態作成するとき、全部は３で設定 -->
	<html:hidden name="CommonForm" property="kigyouInfo.ankwebmouniu" value="5"/><!-- ＧＥＡ２の申込作成するとき、全部は5で設定 -->
	<html:hidden name="CommonForm" property="kigyouInfo.hojin"/>
	<html:hidden name="CommonForm" property="kigyouInfo.denwa1"/>
	<html:hidden name="CommonForm" property="kigyouInfo.denwa2"/>
	<html:hidden name="CommonForm" property="kigyouInfo.denwa3"/>
	<html:hidden name="CommonForm" property="kigyouInfo.ankKeiTelNoForTDB"/>
	<html:hidden name="CommonForm" property="kigyouInfo.hojinName"/>
	<html:hidden name="CommonForm" property="kigyouInfo.tdbcd"/>
	<html:hidden name="CommonForm" property="kigyouInfo.tdbcdHidden"/>
	<html:hidden name="CommonForm" property="kigyouInfo.isAlertNoFind" styleId="isAlertNoFind"/>
	<html:hidden name="CommonForm" property="kigyouInfo.isPopWIn" styleId="isPopWIn" />
	<html:hidden name="CommonForm" property="kigyouInfo.applicantNo"/>
	<html:hidden name="CommonForm" property="kigyouInfo.sumCd"/>
	<html:hidden name="CommonForm" property="kigyouInfo.citationFlg"/>
	<html:hidden name="CommonForm" property="kigyouInfo.typeSelectName"/>
	<html:hidden name="CommonForm" property="kigyouInfo.typeSelect"/>
	<html:hidden name="CommonForm" property="kigyouInfo.stateSelectName"/>
	<html:hidden name="CommonForm" property="kigyouInfo.canPress"/>
	<html:hidden name="CommonForm" property="kigyouInfo.hiKoKbn"/>
	<html:hidden name="CommonForm" property="kigyouInfo.hiKoKbnHidden"/>
	<html:hidden name="CommonForm" property="kigyouInfo.hoKoZgKbn"/>
	<html:hidden name="CommonForm" property="kigyouInfo.hoKoZgKbnHidden"/>
	<html:hidden name="CommonForm" property="kigyouInfo.keiNam_N"/>
	<html:hidden name="CommonForm" property="kigyouInfo.keiNam"/>
	<html:hidden name="CommonForm" property="kigyouInfo.keiTelNo"/>
	<html:hidden name="CommonForm" property="kigyouInfo.keiTelNo1"/>
	<html:hidden name="CommonForm" property="kigyouInfo.keiTelNo2"/>
	<html:hidden name="CommonForm" property="kigyouInfo.keiTelNo3"/>
	<html:hidden name="CommonForm" property="kigyouInfo.zipNo"/>
	<html:hidden name="CommonForm" property="kigyouInfo.zipNo1"/>
	<html:hidden name="CommonForm" property="kigyouInfo.zipNo2"/>
	<html:hidden name="CommonForm" property="kigyouInfo.shikucd"/>
<!-- Del by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 Start -->
<!--<html:hidden name="CommonForm" property="kigyouInfo.sechishikucd" styleId="sechishikucd"/>-->
<!-- Del by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 End -->
	<html:hidden name="CommonForm" property="kigyouInfo.keiJuSho_N"/>
	<html:hidden name="CommonForm" property="kigyouInfo.keiJuSho_N3"/>
	<html:hidden name="CommonForm" property="kigyouInfo.keiJuSho"/>
	<html:hidden name="CommonForm" property="kigyouInfo.keiJuSho2"/>
	<html:hidden name="CommonForm" property="kigyouInfo.keiJuSho3"/>
	<html:hidden name="CommonForm" property="kigyouInfo.daiNam_N"/>
	<html:hidden name="CommonForm" property="kigyouInfo.daiNam_N1"/>
	<html:hidden name="CommonForm" property="kigyouInfo.daiNam_N2"/>
	<html:hidden name="CommonForm" property="kigyouInfo.daiNam"/>
	<html:hidden name="CommonForm" property="kigyouInfo.daiNam1"/>
	<html:hidden name="CommonForm" property="kigyouInfo.daiNam2"/>
	<html:hidden name="CommonForm" property="kigyouInfo.strTanCd"/>
	<html:hidden name="CommonForm" property="kigyouInfo.steTanNm"/>
	<html:hidden name="CommonForm" property="kigyouInfo.acc_cd"/>
	<html:hidden name="CommonForm" property="kigyouInfo.syoZaiTiiSitaNa"/>
	<html:hidden name="CommonForm" property="kigyouInfo.priceRadio"/>
	<html:hidden name="CommonForm" property="kigyouInfo.priceRadioValue"/>
	
	<bean:define name="CommonForm" property="kigyouInfo.menuItem" id="menuItem"/>
	<bean:define name="CommonForm" property="kigyouInfo.menuValue" id="menuValue"/>
	<bean:define name="CommonForm" property="kigyouInfo.menuCount" id="MenuCount"/>
	<bean:define name="CommonForm" property="kigyouInfo.menuKbn" id="menuKbn"/>
	<bean:define name="CommonForm" property="kigyouInfo.hinNemOption1" id="hinNemOption1"/>
	<bean:define name="CommonForm" property="kigyouInfo.hinNemOption2" id="hinNemOption2"/>
	<bean:define name="CommonForm" property="kigyouInfo.hinNemOption3" id="hinNemOption3"/>
	
	<bean:define name="CommonForm" property="kigyouInfo.su1" id="su1"/>
	<bean:define name="CommonForm" property="kigyouInfo.su2" id="su2"/>
	<bean:define name="CommonForm" property="kigyouInfo.su3" id="su3"/>
	<bean:define name="CommonForm" property="kigyouInfo.ketTak" id="ketTak"/>
	<!-- Add by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 start -->
	<html:hidden name="CommonForm" property="bukenDiv" styleId="bukenDiv"/>
	<html:hidden name="CommonForm" property="postCd1" styleId="postCd1"/>
	<html:hidden name="CommonForm" property="postCd2" styleId="postCd2"/>
	<!-- Add by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 end -->
	<html:hidden name="CommonForm" property="mode"/>
	
	<script language="JavaScript">
		/** 表示メニュー. */
		menuItem = [<%= menuItem %>];
		/** メニュー値. */
		menuValue = [<%= menuValue %>];
		/** 各メニュー数. */
		itemNum = [<%= MenuCount %>];
		/** メニュー区分. */
		menuKbn = [<%= menuKbn %>];
		
	function sakujyou01(){
		document.forms["SampleRequestForm"].elements["classification01"].selectedIndex = 0;
		document.forms["SampleRequestForm"].elements["BrandName01"].length = 1;
		document.forms["SampleRequestForm"].elements["BrandName01"].options[0] = null;
		document.forms["SampleRequestForm"].elements["freeInput01"].value="";
		document.forms["SampleRequestForm"].elements["quantity01"].value = "";
		document.forms["SampleRequestForm"].elements["formKind01"].value = "";
		document.getElementById("hinNam1InpShow").className = "gesecond-form-definition-A01 gesecond-free-input-area";
	}
	
	function sakujyou02(){
		document.forms["SampleRequestForm"].elements["classification02"].selectedIndex = 0;
		document.forms["SampleRequestForm"].elements["BrandName02"].length = 1;
		document.forms["SampleRequestForm"].elements["BrandName02"].options[0] = null;
		document.forms["SampleRequestForm"].elements["freeInput02"].value="";
		document.forms["SampleRequestForm"].elements["quantity02"].value = "";
		document.forms["SampleRequestForm"].elements["formKind02"].value = "";
		document.getElementById("hinNam2InpShow").className = "gesecond-form-definition-A01 gesecond-free-input-area";
	}
	
	function sakujyou03(){
		document.forms["SampleRequestForm"].elements["classification03"].selectedIndex = 0;
		document.forms["SampleRequestForm"].elements["BrandName03"].length = 1;
		document.forms["SampleRequestForm"].elements["BrandName03"].options[0] = null;
		document.forms["SampleRequestForm"].elements["freeInput03"].value="";
		document.forms["SampleRequestForm"].elements["quantity03"].value = "";
		document.forms["SampleRequestForm"].elements["formKind03"].value = "";
		document.getElementById("hinNam3InpShow").className = "gesecond-form-definition-A01 gesecond-free-input-area";
	}
	</script>
	
	<%
	String ankJudgeResultNotice = "";
	String ankJudgeResultNotice2 = "";
	SampleRequestForm samplerequestForm = (SampleRequestForm)CommonForm;
	A026VO01 a026 = samplerequestForm.getTantouInfo();
	if (a026.getAnkJudgeResultNotice() != null && !"".equals(a026.getAnkJudgeResultNotice())) {
		ankJudgeResultNotice = a026.getAnkJudgeResultNotice();
	}
	if (a026.getAnkJudgeResultNotice2() != null && !"".equals(a026.getAnkJudgeResultNotice2())) {
		ankJudgeResultNotice2 = a026.getAnkJudgeResultNotice2();
	}
	%>
	<div id="gesecond-main-area" class="gesecond-structure">
	<div class="gesecond-structure-content">
		<header class="gesecond-heading-lvl02 gesecond-modal">
		<h2>ストア情報</h2>
		</header>
		<jsp:include page="showErrorMessage.jsp"></jsp:include>
		<!-- WEB申込の場合 -->
		<logic:equal name="CommonForm" property="tantouInfo.ankUkehou" value="<%=SystemConstant.ANKUKEHOU_WEB %>">		
			<div class="gesecond-basic-panel-A01">
			<div class="gesecond-basic-panel-A01-content">
			<div class="gesecond-basic-panel-A01-content-inner">
			
			
			<ul class="gesecond-form-data-list-A01">
			<li>
			<div class="gesecond-form-layout-block">
			<div class="gesecond-form-column">
			<dl class="gesecond-form-definition-A01">
			<dt class="gesecond-form-data-title">アカウント名</dt>
			<dd class="gesecond-form-data-contents gesecond-width-300">
			<span class="gesecond-form-data"><bean:write name="CommonForm" property="tantouInfo.userName"/></span>
			</dd>
			</dl>
			<!-- / .gesecond-form-column --></div>
			<div class="gesecond-form-column gesecond-float-right">
			<dl class="gesecond-form-definition-A01">
			<dt class="gesecond-form-data-title">案件担当者名</dt>
			<dd class="gesecond-form-data-contents">
			<html:text name="CommonForm" property="tantouInfo.storeUserName" maxlength="12" styleId="personnelSearchVal" styleClass="gesecond-ime-mode-on gesecond-text gesecond-input-193 validate chkzenkaku chkzenkaku"/>
			<span class="gesecond-button-wrapper gesecond-button-width-142">
			<input type="button" class="gesecond-button personnelSearch googleEventBtn" id="tantou" value="検索" >
			</span>
			<logic:notEmpty name="errorsEIGYOUSERNAME">
			<logic:iterate id="errorEIGYOUSERNAME" name="errorsEIGYOUSERNAME">
			<p class="gesecond-error"><bean:write name="errorEIGYOUSERNAME"/></p>
			</logic:iterate>
			</logic:notEmpty>
			</dd>
			</dl>
			<!-- / .gesecond-form-column --></div>
			<!-- / .gesecond-layout-block --></div>
			</li>
			
			<li>
			<dl class="gesecond-form-definition-A01">
			<dt class="gesecond-form-data-title">メールアドレス</dt>
			<dd class="gesecond-form-data-contents" id='userMail'>
			<div class="gesecond-form-layout-block">
			<div class="gesecond-form-column" style="min-width: 180px">
			<span class="gesecond-form-data"><bean:write name="CommonForm" property="tantouInfo.userMail"/></span>
			<!-- / .gesecond-form-column --></div>	
			<div class="gesecond-form-column">
			<!-- //MOD 2013/4/11 Jiangmq 審査結果メール通知可能フラグ（1:可/"",0:不可） -->
			<small class="gesecond-form-note-A003" style="display:<%=(!"1".equals(ankJudgeResultNotice2))?("1".equals(ankJudgeResultNotice)?"none":""):("1".equals(ankJudgeResultNotice2)?"none":"")%>">
				※お申込確認メールをこちらにお送りいたします。
			</small>
			<!-- / .gesecond-form-column --></div>	
			<div class="gesecond-form-column">
			<!-- //MOD 2013/4/11 Jiangmq 審査結果メール通知可能フラグ（1:可/"",0:不可） -->
			<small class="gesecond-form-note-A03" style="display:<%=(!"1".equals(ankJudgeResultNotice2))?("1".equals(ankJudgeResultNotice)?"":"none"):("1".equals(ankJudgeResultNotice2)?"":"none")%>">
				※お申込み確認及び審査結果メールをこちらにお送りいたします。
			</small>
			<!-- / .gesecond-form-column --></div>
			<!-- / .gesecond-layout-block --></div>
			</dd>
			
			<dd class="gesecond-form-data-contents gesecond-with-border-top" id='userMail2'>
			<div class="gesecond-form-layout-block">
			<div class="gesecond-form-column" style="width: 180px">
			<span class="gesecond-form-data"><bean:write name="CommonForm" property="tantouInfo.userMail2"/></span>
			<!-- / .gesecond-form-column --></div>	
			<div class="gesecond-form-column">
			<!-- //MOD 2013/4/11 Jiangmq 審査結果メール通知可能フラグ（1:可/"",0:不可） -->
			<small class="gesecond-form-note-A003" style="display:<%=(!"1".equals(ankJudgeResultNotice2))?("1".equals(ankJudgeResultNotice)?"none":""):("1".equals(ankJudgeResultNotice2)?"none":"")%>">
				※お申込確認メールをこちらにお送りいたします。
			</small>
			<!-- / .gesecond-form-column --></div>
			<div class="gesecond-form-column">
			<!-- //MOD 2013/4/11 Jiangmq 審査結果メール通知可能フラグ（1:可/"",0:不可） -->
			<small class="gesecond-form-note-A03" style="display:<%=(!"1".equals(ankJudgeResultNotice2))?("1".equals(ankJudgeResultNotice)?"":"none"):("1".equals(ankJudgeResultNotice2)?"":"none")%>">
				※お申込み確認及び審査結果メールをこちらにお送りいたします。
			</small>
			<!-- / .gesecond-form-column --></div>
			<!-- / .gesecond-layout-block --></div>
			</dd>
			</dl>
			</li>
			</ul>
			
			<!-- / .gesecond-basic-panel-A01-content-inner --></div>
			<!-- / .gesecond-basic-panel-A01-content --></div>
			<!-- / .gesecond-basic-panel-A01 --></div>
			<html:hidden name="CommonForm" property="tantouInfo.ukeYear" />
			<html:hidden name="CommonForm" property="tantouInfo.ukeMonth" />
			<html:hidden name="CommonForm" property="tantouInfo.ukeDay"  />
			<html:hidden name="CommonForm" property="tantouInfo.ukeHour" />
			<html:hidden name="CommonForm" property="tantouInfo.ukeMinute" />	
		</logic:equal>	
		<logic:notEqual name="CommonForm" property="tantouInfo.ankUkehou" value="<%=SystemConstant.ANKUKEHOU_WEB %>">
			<div class="gesecond-basic-panel-A01">
			<div class="gesecond-basic-panel-A01-content">
			<div class="gesecond-basic-panel-A01-content-inner">
			
			<ul class="gesecond-form-data-list-A01">
			<li>
			<div class="gesecond-form-layout-block">
			<div class="gesecond-form-column">
			<dl class="gesecond-form-definition-A01">
			<dt class="gesecond-form-data-title">弊社担当者</dt>
			<dd class="gesecond-form-data-contents gesecond-width-300">
			<span class="gesecond-form-data"><bean:write name="CommonForm" property="tantouInfo.userName"/></span>
			</dd>
			</dl>
			<!-- / .gesecond-form-column --></div>
			<div class="gesecond-form-column gesecond-float-right">
			<dl class="gesecond-form-definition-A01">
			<dt class="gesecond-form-data-title">お取扱店担当者</dt>
			<dd class="gesecond-form-data-contents">
			<html:text name="CommonForm" property="tantouInfo.storeUserName" maxlength="12" styleId="personnelSearchVal" styleClass="gesecond-ime-mode-on gesecond-text gesecond-input-193 validate chkzenkaku chkzenkaku"/>
			<logic:notEmpty name="errorsTORIASUKAIUSERNAME">
			<logic:iterate id="errorTORIASUKAIUSERNAME" name="errorsTORIASUKAIUSERNAME">
			<p class="gesecond-error"><bean:write name="errorTORIASUKAIUSERNAME"/></p>
			</logic:iterate>
			</logic:notEmpty>
			<dd class="gesecond-form-data-contents gesecond-width-100">
			<span class="gesecond-form-data">&nbsp;</span>
			</dd>
			</dl>
			<!-- / .gesecond-form-column --></div>
			<!-- / .gesecond-layout-block --></div>
			</li>
			
			<li>
			<dl class="gesecond-form-definition-A01">
			<dt class="gesecond-form-data-title">受付方法</dt>
			<dd class="gesecond-form-data-contents">
			<div class="gesecond-radio-group">
			<div class="gesecond-ui-corner-left">
			    <html:radio name="CommonForm" property="ankUkehou" onclick="setUkehou();" value="<%=SystemConstant.ANKUKEHOU_TEL%>" styleId="stateSelect_7" styleClass="gesecond-radio">
					<label id="gesecond-checked-radio1" for="stateSelect_7">
						<span class="gesecond-outer"><span class="gesecond-inner"><%=SystemConstant.ANKUKEHOU_NAME_TEL%></span></span>
					</label>
				</html:radio>
			<!-- / .gesecond-ui-corner-left --></div>
			<div class="gesecond-ui-corner-center">
				<html:radio name="CommonForm" property="ankUkehou" onclick="setUkehou();" value="<%=SystemConstant.ANKUKEHOU_MAIL%>" styleId="stateSelect_8" styleClass="gesecond-radio">
					<label id="gesecond-checked-radio2" for="stateSelect_8">
						<span class="gesecond-outer"><span class="gesecond-inner"><%=SystemConstant.ANKUKEHOU_NAME_MAIL%></span></span>
					</label>
				</html:radio>
			<!-- / .gesecond-ui-corner-center --></div>
			<div class="gesecond-ui-corner-right">
				<html:radio name="CommonForm" property="ankUkehou" onclick="setUkehou();" value="<%=SystemConstant.ANKUKEHOU_FAX%>" styleId="stateSelect_9" styleClass="gesecond-radio">
					<label id="gesecond-checked-radio3" for="stateSelect_9">
						<span class="gesecond-outer"><span class="gesecond-inner"><%=SystemConstant.ANKUKEHOU_NAME_FAX%></span></span>
					</label>
				</html:radio>
			<!-- / .gesecond-ui-corner-right --></div>
			<!-- / .gesecond-radio-group --></div>
			</dd>
			</dl>
			</li>
			<li>
			<dl class="gesecond-form-definition-A01">
			<dt class="gesecond-form-data-title">申込受付時間</dt>
			<dd class="gesecond-form-data-contents">
			<div class="gesecond-data-field-group">
			<div class="gesecond-data-field">
			<html:text name="CommonForm" property="tantouInfo.ukeYear" styleClass="gesecond-ime-mode gesecond-text gesecond-input-70 validate" size="4" maxlength="4" onkeyup="javascript:chkTime(this)" onblur="javascript:this.value = addZeroForMonthAndDay(this.value);javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);" styleId="dateVal01"></html:text>
			<span class="gesecond-hyphen">/</span>
			<html:text name="CommonForm" property="tantouInfo.ukeMonth" styleClass="gesecond-ime-mode gesecond-text gesecond-input-70 validate" size="3" maxlength="2" onkeyup="javascript:chkTime(this)" onblur="javascript:this.value = addZeroForMonthAndDay(this.value);javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);" styleId="dateVal02"></html:text>
			<span class="gesecond-hyphen">/</span>
			<html:text name="CommonForm" property="tantouInfo.ukeDay" styleClass="gesecond-ime-mode gesecond-text gesecond-input-70 validate" size="3"  maxlength="2" onkeyup="javascript:chkTime(this)" onblur="javascript:this.value = addZeroForMonthAndDay(this.value);javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);" styleId="dateVal03"></html:text>
			<span class="gesecond-hyphen"> </span>
			<html:text name="CommonForm" property="tantouInfo.ukeHour" styleClass="gesecond-ime-mode gesecond-text gesecond-input-70 validate" size="3"  maxlength="2" onkeyup="javascript:chkTime(this)" onblur="javascript:this.value = addZeroForMonthAndDay(this.value);javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);" styleId="dateVal04"></html:text>
			<span class="gesecond-hyphen">:</span>
			<html:text name="CommonForm" property="tantouInfo.ukeMinute" styleClass="gesecond-ime-mode gesecond-text gesecond-input-70 validate" size="3"  maxlength="2" onblur="javascript:this.value = addZeroForMonthAndDay(this.value);javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);" styleId="dateVal05"></html:text>
			
			</div>
			<!-- / .gesecond-data-field-group --></div>
			<logic:notEmpty name="errorsUKETUKEYMDHHMM">
			<logic:iterate id="errorUKETUKEYMDHHMM" name="errorsUKETUKEYMDHHMM">
			<p class="gesecond-error"><bean:write name="errorUKETUKEYMDHHMM"/></p>
			</logic:iterate>
			</logic:notEmpty>
			</dd>
			</dl>
			
			</li>
			</ul>
			
			<!-- / .gesecond-basic-panel-A01-content-inner --></div>
			<!-- / .gesecond-basic-panel-A01-content --></div>
			<!-- / .gesecond-basic-panel-A01 --></div>
	
		</logic:notEqual>
	
		<header class="gesecond-heading-lvl02">
		<h2>申込形態</h2>
		</header>
		
		<div class="gesecond-basic-panel-A01">
		<div class="gesecond-basic-panel-A01-content">
		<div class="gesecond-basic-panel-A01-content-inner">
		<ul class="gesecond-form-data-list-A01">
		<li>
		<dl class="gesecond-form-definition-A01">
		<dt class="gesecond-form-data-title">取引種類</dt>
		<dd class="gesecond-form-data-contents">
		<div class="gesecond-radio-group">
		<logic:equal name="CommonForm" property="tantouInfo.ankUkehou" value="<%=SystemConstant.ANKUKEHOU_WEB %>">
			<logic:equal name="CommonForm" property="kigyouInfo.typeSelect" value="1">
				<div class="gesecond-ui-corner-left">
			    <label class="gesecond-checked" for="radioLease">
				<input type="radio" class="gesecond-radio" name="_dummy_01" value="_dummy_01-1" checked="checked" id="radioLease" onclick="toriChange()"/>
				<span class="gesecond-outer"><span class="gesecond-inner">リース</span></span></label>
				<!-- / .gesecond-ui-corner-left --></div>
				    <div class="gesecond-ui-corner-right">
				    <label for="radioLoan">
					<input type="radio" class="gesecond-radio" name="_dummy_01" value="_dummy_01-2" id="radioLoan" onclick="toriChange()"/>
					<span class="gesecond-outer"><span class="gesecond-inner">ビジネスローン</span></span></label>
					<!-- / .gesecond-ui-corner-right --></div>
			</logic:equal>
			<logic:equal name="CommonForm" property="kigyouInfo.typeSelect" value="2">
				<div class="gesecond-ui-corner-left">
			    <label for="radioLease">
				<input type="radio" class="gesecond-radio" name="_dummy_01" value="_dummy_01-1" id="radioLease" onclick="toriChange()"/>
				<span class="gesecond-outer"><span class="gesecond-inner">リース</span></span></label>
				<!-- / .gesecond-ui-corner-left --></div>
				    <div class="gesecond-ui-corner-right">
				    <label class="gesecond-checked" for="radioLoan">
					<input type="radio" class="gesecond-radio" name="_dummy_01" value="_dummy_01-2" checked="checked" id="radioLoan" onclick="toriChange()"/>
					<span class="gesecond-outer"><span class="gesecond-inner">ビジネスローン</span></span></label>
					<!-- / .gesecond-ui-corner-right --></div>
			</logic:equal>
		</logic:equal>
		<logic:notEqual name="CommonForm" property="tantouInfo.ankUkehou" value="<%=SystemConstant.ANKUKEHOU_WEB %>">
				<div class="gesecond-ui-btn-single">
			    <label class="gesecond-checked" for="radioLease">
				<input type="radio" class="gesecond-radio" name="_dummy_01" value="_dummy_01-1" checked="checked" id="radioLease" onclick="toriChange()"/>
				<span class="gesecond-outer"><span class="gesecond-inner">リース</span></span></label>
				<!-- / .gesecond-ui-btn-single --></div>
		</logic:notEqual>
		<!-- / .gesecond-radio-group --></div>
		</dd>
		</dl>
		</li>
		</ul>
		<!-- / .gesecond-basic-panel-A01-content-inner --></div>
		<!-- / .gesecond-basic-panel-A01-content --></div>
		<!-- / .gesecond-basic-panel-A01 --></div>
	
	
	
		<header class="gesecond-heading-lvl02">
		<h2>企業情報</h2>
		</header>
		
		<div class="gesecond-basic-panel-A01">
		<div class="gesecond-basic-panel-A01-content">
		<div class="gesecond-basic-panel-A01-content-inner">
		
		<ul class="gesecond-form-data-list-A01">
		<li>
		<dl class="gesecond-form-definition-A01">
		<dt class="gesecond-form-data-title"><label for="contractCompanyName">契約法人名</label></dt>
		<dd class="gesecond-form-data-contents">
		<div class="gesecond-data-field-group">
		<div class="gesecond-data-field">
		<span class="gesecond-form-data" title="契約法人名">
			<bean:write name="CommonForm" property="kigyouInfo.keiNam_N" />
		</span>
		<!-- / .gesecond-data-field --></div>
		<!-- / .gesecond-data-field-group --></div>
		</dd>
		</dl>
		</li>
		
		<li class="gesecond-devided2">
		<div class="gesecond-form-layout-block">
		<div class="gesecond-form-column">
		<dl class="gesecond-form-definition-A01">
		<dt class="gesecond-form-data-title">郵便番号</dt>
		<dd class="gesecond-form-data-contents">
		<span class="gesecond-form-data" title="メールアドレス">
			<bean:write name="CommonForm" property="kigyouInfo.zipNo1" />-<bean:write name="CommonForm" property="kigyouInfo.zipNo2" />
		</span>
		</dd>
		</dl>
		<!-- / .gesecond-form-column --></div>
		<div class="gesecond-form-column">
		<dl class="gesecond-form-definition-A01">
		<dt class="gesecond-form-data-title">電話番号</dt>
		<dd class="gesecond-form-data-contents">
		<span class="gesecond-form-data" title="メールアドレス">
			<bean:write name="CommonForm" property="kigyouInfo.keiTelNo1" />-<bean:write name="CommonForm" property="kigyouInfo.keiTelNo2" />-<bean:write name="CommonForm" property="kigyouInfo.keiTelNo3" />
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
		<span class="gesecond-form-data">
		<bean:write name="CommonForm" property="kigyouInfo.keiJuSho_N1" /><bean:write name="CommonForm" property="kigyouInfo.keiJuSho_N2" /><br>
		<bean:write name="CommonForm" property="kigyouInfo.keiJuSho1" /><bean:write name="CommonForm" property="kigyouInfo.keiJuSho2" /></span>
		</dd>
		</dl>
		</li>
		</ul>
	
		<!-- / .gesecond-basic-panel-A01-content-inner --></div>
		<!-- / .gesecond-basic-panel-A01-content --></div>
		<!-- / .gesecond-basic-panel-A01 --></div>
		
<!-- MOD BY SUNJIAYANG 2014/03/18 FOR GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します START -->	
		<logic:iterate id="item" name="CommonForm" property="kigyouInfo.bukkenList" indexId="index">
		<logic:present name="item">
		<bean:define id="bukkenIndex">kigyouInfo.bukkenList[<%=index%>]</bean:define>
		<div class="bukenDiv" id="<%=bukkenIndex%>" name="<%=index%>">
			<header class="gesecond-heading-lvl02">
				<h2>物件情報を入力してください</h2>
			</header>
			<div class="gesecond-basic-panel-A01 gesecond-housing-info-panel" id="gesecond-housing-info-panel-01">
				<a id="gesecond-hide-panel-button-01" class="gesecond-hide-panel-button">
					<span>この物件情報を消去</span>
				</a>
				<div class="gesecond-basic-panel-A01-content">
					<div class="gesecond-basic-panel-A01-content-inner">
					<input type="hidden" id="hiddenPrice" name='<%=bukkenIndex%>.price' value='<bean:write name="item" property="price"/>'/>
					<input type="hidden" id="bukkenSakujyoHidden" name='<%=bukkenIndex%>.bukkenSakujyoHidden'/>
						<ul class="gesecond-form-data-list-A03 gesecond-form-data-title-113">
							<li>
								<div class="gesecond-form-layout-block">
									<div class="gesecond-form-column">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title">
												<label for="classification01">商品区分</label>
											</dt>
											<dd class="gesecond-form-data-contents">
												<html:select name="CommonForm" property="kigyouInfo.hinKbn1" styleClass="gesecond-select gesecond-select-335 hinKbnchkselect validate" styleId="classification" style="width:320px;">
													<option value=""></option>
													<!--<html:optionsCollection style="color: #000000;" name="CommonForm" property="kigyouInfo.hinKbn" label="knjCodeName" value="ankCode2"/>-->
													<logic:iterate id="hinKbnOption" name="CommonForm" property="kigyouInfo.hinKbn">
														<option value='<bean:write name="hinKbnOption" property="ankCode2"/>'><bean:write name="hinKbnOption" property="knjCodeName" /></option>
													</logic:iterate>
												</html:select>
												<input type="hidden" id="hiddenhHinKbn" name='<%=bukkenIndex%>.hinKbn' value='<bean:write name="item" property="hinKbn"/>'/>
												<input type="hidden" id="hiddenhHinKbnNm" name='<%=bukkenIndex%>.hinKbnNm' value='<bean:write name="item" property="hinKbnNm"/>'/>
											</dd>
										</dl>
									<!-- / .gesecond-form-column --></div>
									<div class="gesecond-form-column  gesecond-float-right">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title">
												<label for="BrandName01">商品名</label>
											</dt>
											<dd class="gesecond-form-data-contents">
												<html:select name="CommonForm" property="kigyouInfo.hinNam1Cmb" styleClass="gesecond-select gesecond-select-335 hinNamchkselect validate" styleId="BrandName" >
													<option value="" name="blank"></option>
													<logic:iterate id="hinNameOption" name="CommonForm" property="kigyouInfo.hinNam">
														<option value='<bean:write name="hinNameOption" property="ankCode2"/>' name='<bean:write name="hinNameOption" property="ankCode3"/>'><bean:write name="hinNameOption" property="knjCodeName" /></option>
													</logic:iterate>
												</html:select>
												<input type="hidden" id="hiddenHinCd" name='<%=bukkenIndex%>.hinCd' value='<bean:write name="item" property="hinCd"/>'/>
												<input type="hidden" id="hiddenHinNm" name='<%=bukkenIndex%>.hinNm' value='<bean:write name="item" property="hinNm"/>'/>
											</dd>
										</dl>
										
										<dl class="gesecond-form-definition-A01 gesecond-free-input-area" id="hinNam1InpShow">
											<dt class="gesecond-form-data-title">
												<label for="freeInput">商品名入力</label>
											</dt>
											<dd class="gesecond-form-data-contents">
												<!--<html:text name="item" property="freeInput" styleClass="gesecond-text gesecond-input-193 01freeinputcheck validate" styleId="freeInput"onblur="javascript:this.value = ByteToDoubleByte(this.value);"/>-->
												<input type="text" id='freeInput' name='<%=bukkenIndex%>.freeInput' class='gesecond-text gesecond-input-193 01freeinputcheck validate' value='<bean:write name="item" property="freeInput"/>'  onblur="javascript:this.value = ByteToDoubleByte(this.value);"/>
											</dd>
										</dl>
									<!-- / .gesecond-form-column --></div>
								<!-- / .gesecond-layout-block --></div>
							</li>
							
							<li>
								<div class="gesecond-form-layout-block">
									<div class="gesecond-form-column">
										<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
										<dt class="gesecond-form-data-title">
											<label for="Manufacturer01">メーカー[任意]</label>
										</dt>
										<dd class="gesecond-form-data-contents">
											<!--<html:text name="item" property="makerNm" styleClass="gesecond-text gesecond-input-298 validate" styleId="Manufacturer" title="メーカー入力欄" maxlength="12"/>-->
											<input type="text" id='Manufacturer' name='<%=bukkenIndex%>.makerNm' class='gesecond-text gesecond-input-298 validate' value='<bean:write name="item" property="makerNm"/>' maxlength="12" title="メーカー入力欄"/>
										</dd>
										</dl>
									<!-- / .gesecond-form-column --></div>
									<div class="gesecond-form-column gesecond-float-right">
										<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
										<dt class="gesecond-form-data-title">
											<label for="formKind01">型式[任意]</label>
										</dt>
										<dd class="gesecond-form-data-contents">
											<!--<html:text name="item" property="kata"  styleClass="gesecond-text gesecond-input-145 katacheck validate" styleId="formKind" maxlength="15" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/>-->
											<input type='text' name='<%=bukkenIndex%>.kata' class="gesecond-text gesecond-input-145 katacheck validate" value='<bean:write name="item" property="kata"/>' id="formKind" maxlength="15" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/>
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
										<dt class="gesecond-form-data-title">
											<label for="serialNumber01">製造番号[任意]</label>
										</dt>
										<dd class="gesecond-form-data-contents">
											<!--<html:text name='item' property="manufacturingNo" styleClass='gesecond-text gesecond-input-298 validate' styleId="serialNumber" title="製造番号入力欄" maxlength="15"/>-->
											<input type='text' name='<%=bukkenIndex%>.manufacturingNo' class="gesecond-text gesecond-input-298 validate" value='<bean:write name="item" property="manufacturingNo"/>' id="serialNumber" title="製造番号入力欄" maxlength="15"/>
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
												<label for="quantity01">数量</label>
											</dt>
											<dd class="gesecond-form-data-contents">
												<!--<html:text name="item" property="hinNum" styleClass="gesecond-ime-mode gesecond-text gesecond-input-193 chknumonly validate" styleId="quantity" maxlength="3" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/>-->
												<input type='text' name='<%=bukkenIndex%>.hinNum' class="gesecond-ime-mode gesecond-text gesecond-input-193 chknumonly validate" id="quantity" maxlength="3" value='<bean:write name="item" property="hinNum"/>' onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/>
											</dd>
										</dl>
									<!-- / .gesecond-form-column --></div>
								<!-- / .gesecond-layout-block --></div>
							</li>
							
							<li>
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">設置場所</dt>
									<dd class="gesecond-form-data-contents">
										<div class="gesecond-radio-group">
											<div class="gesecond-ui-corner-left">
											    <label for="radioSameAdress<%=index%>">
														<input type="radio" id='radioSameAdress<%=index%>' name='sechiKbnNm<%=index%>' value="<%=SystemConstant.STRMSG_SECHIJUSHO_SAME %>" class='gesecond-radio validate'/>
														<span class="gesecond-outer">
															<span class="gesecond-inner">お客様住所と同じ</span>
														</span>
												</label>
											<!-- / .gesecond-ui-corner-left --></div>
										    <div class="gesecond-ui-corner-right">
											    <label id="otherAdress<%=index%>" for="radioOtherAdress<%=index%>">
													<input type="radio" id="radioOtherAdress<%=index%>" name='sechiKbnNm<%=index%>' value="<%=SystemConstant.STRMSG_SECHIJUSHO_DIFF %>" class='gesecond-radio show-gesecond-other-address-info01 validate'/>
													<span class="gesecond-outer">
														<span class="gesecond-inner">その他</span>
													</span>
												</label>
											<!-- / .gesecond-ui-corner-right --></div>
											<input type="hidden" id="hiddenSechiKbn" name='<%=bukkenIndex%>.sechiKbn' value='<bean:write name="item" property="sechiKbn"/>'/>
											<input type="hidden" id="hiddenSechiKbnNm" name='<%=bukkenIndex%>.sechiKbnNm' value='<bean:write name="item" property="sechiKbnNm"/>'/>
										<!-- / .gesecond-radio-group --></div>
									</dd>
								</dl>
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
												<span class="gesecond-button-wrapper gesecond-button-width-149">
													<input class="gesecond-button searchAddress" type="button" id="jyuusyo" value="住所検索">
												</span>
												<small class="gesecond-form-note-A04">※必ず住所検索を行なって下さい。</small>
											<!-- / .gesecond-data-field --></div>
										<!-- / .gesecond-data-field-group --></div> --%>
										<!-- 20151124 Mod by ShanYi for 住所検索のボタンの位置を移動 end -->
									
										<div class="gesecond-data-field-group gesecond-with-border-top gesecond-zip-number01">
											<div class="gesecond-data-field">
												<dl class="gesecond-form-definition-B01">
													<dt>郵便番号</dt>
													<!-- 20151124 Mod by ShanYi for 住所検索のボタンの位置を移動 start -->
													<dd><div><input type='text' name='<%=bukkenIndex%>.sechizipNo1' style="ime-mode: disabled;" class="gesecond-ime-mode gesecond-text gesecond-input-70 validate" title="郵便番号入力欄1" id="zipNumVal01" maxlength="3" value='<bean:write name="item" property="sechizipNo1"/>' onkeyup="chkPostNo(this);" onchange="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/>
														<span class="gesecond-hyphen">-</span>
														<input type='text' name='<%=bukkenIndex%>.sechizipNo2' style="ime-mode: disabled;" class="gesecond-ime-mode gesecond-text gesecond-input-70 validate" title="郵便番号入力欄2" id="zipNumVal02" maxlength="4" value='<bean:write name="item" property="sechizipNo2"/>' onchange="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/>
														<span class="gesecond-button-wrapper gesecond-button-width-149">
															<input class="gesecond-button searchAddress" type="button" id="jyuusyo" value="住所検索">
														</span>
														<small class="gesecond-form-note-A01">※必ず住所検索を行なって下さい。</small>
														<!-- <small class="gesecond-form-note-A01">※郵便番号を入力してから住所検索を行うことも可能です。</small> -->
														<input type="hidden" name='<%=bukkenIndex%>.sechishikucd' id='hiddenSechishikucd' value='<bean:write name="item" property="sechishikucd"/>'/>
														</div>
													</dd>
													<!-- 20151124 Mod by ShanYi for 住所検索のボタンの位置を移動 end -->
												</dl>
											<!-- / .gesecond-data-field gesecond-with-border-top --></div>
										<!-- / .gesecond-data-field-group --></div>
									
										<div class="gesecond-data-field-group gesecond-address-detail">
											<div class="gesecond-data-field">
											
												<dl class="gesecond-form-definition-B01 with-kana">
													<dt>都道府県市区</dt>
													<dd>
														<span id="sechiJuSho_N1" class="gesecond-form-data">:<bean:write name="item" property="sechiJuShoKanji"/></span>
														<input type="hidden" name='<%=bukkenIndex%>.sechiJuShoKanji' value='<bean:write name="item" property="sechiJuShoKanji"/>' id='hiddenSechiJuShoKanji'/>
													</dd>
													<!-- 
													<dt class="gesecond-company-address-kana">フリガナ</dt>
													<dd class="gesecond-company-address-kana">
														<span id="sechiJuSho1" class="gesecond-form-data">:	</span>
														<html:hidden name="CommonForm" property="kigyouInfo.sechiJuSho1" styleId="sechiJuSho1_hide"></html:hidden>
													</dd>
													 -->
												</dl>
											<!-- / .gesecond-data-field --></div>
										
											<div class="gesecond-data-field gesecond-float-right">
												<dl class="gesecond-form-definition-B01 with-kana">
													<dt class="gesecond-text-right">
														<label id="ressDetails01" for="addressDetails">以下住所</label>
													</dt>
													<dd>
														<!--<html:text name="item" property="sechiJuShoDetail" styleClass="gesecond-text gesecond-input-375 gesecond-company-address chkrequired validate" styleId="addressDetails" maxlength="30" onblur="javascript:this.value = ByteToDoubleByte(this.value);"></html:text>-->
														<input type="text" id='addressDetails' name='<%=bukkenIndex%>.sechiJuShoDetail' class='gesecond-text gesecond-input-375 gesecond-company-address chkrequired validate' value='<bean:write name="item" property="sechiJuShoDetail"/>' maxlength="30" onblur="javascript:this.value = ByteToDoubleByte(this.value);"/>
														<input type="hidden" id="sechiJuShoDetailHid" name='<%=bukkenIndex%>.sechiJuShoDetailHidden' class='gesecond-text gesecond-input-375 gesecond-company-address 'value='<bean:write name="item" property="sechiJuShoDetailHidden"/>'/>
													</dd>
													<!-- 
													<dt class="gesecond-text-right gesecond-company-address-kana">
														<label for="addressDetailsKana">フリガナ</label>
													</dt>
													<dd  class="gesecond-company-address-kana">
														<html:text name="CommonForm" property="kigyouInfo.sechiJuSho2" styleClass="gesecond-text gesecond-input-375  chkzenkakukana" styleId="addressDetailsKana" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"></html:text>
													</dd>
													 -->
												</dl>
											<!-- / .gesecond-data-field gesecond-float-right --></div>
										<!-- / .gesecond-data-field-group gesecond-address-detail --></div>
										</dd>
									</dl>
								</li>
							</ul>
					<!-- / .gesecond-basic-panel-A01-content-inner --></div>
				<!-- / .gesecond-basic-panel-A01-content --></div>
			<!-- / .gesecond-basic-panel-A01 gesecond-housing-info-panel--></div>
	<!-- / #gesecond-housing-info-area --></div>
	</logic:present>
	</logic:iterate>
	<div id="newBukenDiv" style="display: none">
		<header class="gesecond-heading-lvl02">
			<h2>物件情報を入力してください</h2>
		</header>
		<div class="gesecond-basic-panel-A01 gesecond-housing-info-panel" id="gesecond-housing-info-panel-01">
			<a id="gesecond-hide-panel-button-01" class="gesecond-hide-panel-button">
				<span>この物件情報を消去</span>
			</a>
			<div class="gesecond-basic-panel-A01-content">
				<div class="gesecond-basic-panel-A01-content-inner">
				<input type="hidden" id="hiddenPrice" name='newBukenDiv.price' value=''/>
				<input type="hidden" id="bukkenSakujyoHidden" name='newBukenDiv.bukkenSakujyoHidden'/>
					<ul class="gesecond-form-data-list-A03 gesecond-form-data-title-113">
						<li>
							<div class="gesecond-form-layout-block">
								<div class="gesecond-form-column">
									<dl class="gesecond-form-definition-A01">
										<dt class="gesecond-form-data-title">
											<label for="classification01">商品区分</label>
										</dt>
										<dd class="gesecond-form-data-contents">
											<html:select name="CommonForm" property="kigyouInfo.hinKbn1" styleClass="gesecond-select gesecond-select-335 hinKbnchkselect validate" styleId="classification" style="width:320px;">
													<option value=""></option>
													<logic:iterate id="hinKbnOption" name="CommonForm" property="kigyouInfo.hinKbn">
														<option value='<bean:write name="hinKbnOption" property="ankCode2"/>'><bean:write name="hinKbnOption" property="knjCodeName" /></option>
													</logic:iterate>
											</html:select>
											<input type="hidden" id="hiddenhHinKbn" name='newBukenDiv.hinKbn' value=''/>
											<input type="hidden" id="hiddenhHinKbnNm" name='newBukenDiv.hinKbnNm' value=''/>
										</dd>
									</dl>
								<!-- / .gesecond-form-column --></div>
								<div class="gesecond-form-column  gesecond-float-right">
									<dl class="gesecond-form-definition-A01">
										<dt class="gesecond-form-data-title">
											<label for="BrandName01">商品名</label>
										</dt>
										<dd class="gesecond-form-data-contents">
											<html:select name="CommonForm" property="kigyouInfo.hinNam1Cmb" styleClass="gesecond-select gesecond-select-335 hinNamchkselect validate" styleId="BrandName" >
												<option value="" name="blank"></option>
												<logic:iterate id="hinNameOption" name="CommonForm" property="kigyouInfo.hinNam">
													<option value='<bean:write name="hinNameOption" property="ankCode2"/>' name='<bean:write name="hinNameOption" property="ankCode3"/>'><bean:write name="hinNameOption" property="knjCodeName" /></option>
												</logic:iterate>
											</html:select>
											<input type="hidden" id="hiddenHinCd" name='newBukenDiv.hinCd' value=''/>
											<input type="hidden" id="hiddenHinNm" name='newBukenDiv.hinNm' value=''/>
										</dd>
									</dl>
									
									<dl class="gesecond-form-definition-A01 gesecond-free-input-area" id="hinNam1InpShow">
										<dt class="gesecond-form-data-title">
											<label for="freeInput">商品名入力</label>
										</dt>
										<dd class="gesecond-form-data-contents">
											<!--<html:text name="CommonForm" property="kigyouInfo.hinNam1Inp" styleClass="gesecond-text gesecond-input-193 01freeinputcheck validate" styleId="freeInput"onblur="javascript:this.value = ByteToDoubleByte(this.value);"/>-->
											<input type="text" id="freeInput" name='newBukenDiv.freeInput' class='gesecond-text gesecond-input-193 01freeinputcheck validate' value='' onblur="javascript:this.value = ByteToDoubleByte(this.value);"/>
										</dd>
									</dl>
								<!-- / .gesecond-form-column --></div>
							<!-- / .gesecond-layout-block --></div>
						</li>
						
						<li>
							<div class="gesecond-form-layout-block">
								<div class="gesecond-form-column">
									<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
									<dt class="gesecond-form-data-title">
										<label for="Manufacturer01">メーカー[任意]</label>
									</dt>
									<dd class="gesecond-form-data-contents">
										<!--<html:text name="CommonForm" property="kigyouInfo.makerNm" styleClass="gesecond-text gesecond-input-298 validate" styleId="Manufacturer01" title="メーカー入力欄" maxlength="12"/>-->
										<input type="text" id='Manufacturer' name='newBukenDiv.makerNm' class='gesecond-text gesecond-input-298 validate' value='' maxlength="12" title="メーカー入力欄"/>
									</dd>
									</dl>
								<!-- / .gesecond-form-column --></div>
								<div class="gesecond-form-column gesecond-float-right">
									<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
									<dt class="gesecond-form-data-title">
										<label for="formKind01">型式[任意]</label>
									</dt>
									<dd class="gesecond-form-data-contents">
										<!--<html:text name="CommonForm" property="kigyouInfo.kata1"  styleClass="gesecond-text gesecond-input-145 katacheck validate" styleId="formKind01" maxlength="15" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/>-->
										<input type="text" id="formKind" name='newBukenDiv.kata' class='gesecond-text gesecond-input-145 katacheck validate' value='' title="型式入力欄" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);" maxlength="15" />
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
									<dt class="gesecond-form-data-title">
										<label for="serialNumber01">製造番号[任意]</label>
									</dt>
									<dd class="gesecond-form-data-contents">
										<!--<html:text name='CommonForm' property="kigyouInfo.manufacturingNo" styleClass='gesecond-text gesecond-input-298 validate' styleId="serialNumber01" title="製造番号入力欄" maxlength="15"/>-->
										<input type="text" id="serialNumber" name='newBukenDiv.manufacturingNo' class='gesecond-text gesecond-input-298 validate' value='' title="製造番号入力欄" maxlength="15"/>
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
											<label for="quantity01">数量</label>
										</dt>
										<dd class="gesecond-form-data-contents">
											<!--<html:text name="CommonForm" property="kigyouInfo.su1" styleClass="gesecond-ime-mode gesecond-text gesecond-input-193 chknumonly validate" styleId="quantity01" value="" maxlength="3" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/>-->
											<input type="text" id="quantity" name='newBukenDiv.hinNum' class='gesecond-ime-mode gesecond-text gesecond-input-193 chknumonly validate' value='' title="数量入力欄" maxlength="3" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/>
										</dd>
									</dl>
								<!-- / .gesecond-form-column --></div>
							<!-- / .gesecond-layout-block --></div>
						</li>
						
						<li>
							<dl class="gesecond-form-definition-A01">
								<dt class="gesecond-form-data-title">設置場所</dt>
								<dd class="gesecond-form-data-contents">
									<div class="gesecond-radio-group">
										<div class="gesecond-ui-corner-left">
										    <label for="radioSameAdress">
													<html:radio name="CommonForm" property="kigyouInfo.sechiKbn" value="<%=SystemConstant.STRMSG_SECHIJUSHO_SAME %>" styleClass="gesecond-radio" styleId="radioSameAdress"></html:radio>
													<span class="gesecond-outer">
														<span class="gesecond-inner">お客様住所と同じ</span>
													</span>
											</label>
										<!-- / .gesecond-ui-corner-left --></div>
									    <div class="gesecond-ui-corner-right">
										    <label id="otherAdress" for="radioOtherAdress">
												<html:radio name="CommonForm" property="kigyouInfo.sechiKbn" value="<%=SystemConstant.STRMSG_SECHIJUSHO_DIFF %>" styleClass="gesecond-radio show-gesecond-other-address-info01" styleId="radioOtherAdress"></html:radio>
												<span class="gesecond-outer">
													<span class="gesecond-inner">その他</span>
												</span>
											</label>
										<!-- / .gesecond-ui-corner-right --></div>
										<input type="hidden" id="hiddenSechiKbn" name='newBukenDiv.sechiKbn' value='1'/>
										<input type="hidden" id="hiddenSechiKbnNm" name='newBukenDiv.sechiKbnNm' value=''/>
									<!-- / .gesecond-radio-group --></div>
								</dd>
							</dl>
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
											<span class="gesecond-button-wrapper gesecond-button-width-149">
												<input class="gesecond-button searchAddress" type="button" id="jyuusyo" value="住所検索">
											</span>
											<small class="gesecond-form-note-A04">※必ず住所検索を行なって下さい。</small>
											<input id='hiddenSechishikucd' type="hidden" name='newBukenDiv.sechishikucd' value=''/>
										<!-- / .gesecond-data-field --></div>
									<!-- / .gesecond-data-field-group --></div> --%>
									<!-- 20151124 Mod by ShanYi for 住所検索のボタンの位置を移動 end -->
								
									<div class="gesecond-data-field-group gesecond-with-border-top gesecond-zip-number01">
										<div class="gesecond-data-field">
											<dl class="gesecond-form-definition-B01">
												<dt>郵便番号</dt>
												<!-- 20151124 Mod by ShanYi for 住所検索のボタンの位置を移動 start -->
												<dd><div><input type="text" id="zipNumVal01" name='newBukenDiv.sechizipNo1' style="ime-mode: disabled;" class='gesecond-ime-mode gesecond-text gesecond-input-70 validate' maxlength='3' title="郵便番号入力欄1" value='' onkeyup="chkPostNo(this);" onchange="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/>
													<span class="gesecond-hyphen">-</span>
													<input type="text" id="zipNumVal02" name='newBukenDiv.sechizipNo2' style="ime-mode: disabled;" class='gesecond-ime-mode gesecond-text gesecond-input-70 validate' maxlength='4' title="郵便番号入力欄2" value='' onchange="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/>
													<span class="gesecond-button-wrapper gesecond-button-width-149">
														<input class="gesecond-button searchAddress" type="button" id="jyuusyo" value="住所検索">
													</span>
													<small class="gesecond-form-note-A01">※必ず住所検索を行なって下さい。</small>
													<input id='hiddenSechishikucd' type="hidden" name='newBukenDiv.sechishikucd' value=''/>
													<!-- <small class="gesecond-form-note-A01">※郵便番号を入力してから住所検索を行うことも可能です。</small> -->
													<input type="hidden" id='hiddenSechizipNo' name='newBukenDiv.sechizipNo' value=''/>
													</div>
												</dd>
												<!-- 20151124 Mod by ShanYi for 住所検索のボタンの位置を移動 end -->
											</dl>
										<!-- / .gesecond-data-field gesecond-with-border-top --></div>
									<!-- / .gesecond-data-field-group --></div>
								
									<div class="gesecond-data-field-group gesecond-address-detail">
										<div class="gesecond-data-field">
										
											<dl class="gesecond-form-definition-B01 with-kana">
												<dt>都道府県市区</dt>
												<dd>
													<span id="sechiJuSho_N1" class="gesecond-form-data">:</span>
													<input type="hidden" name='newBukenDiv.sechiJuShoKanji' value='' id='hiddenSechiJuShoKanji'/>
												</dd>
												<!-- 
												<dt class="gesecond-company-address-kana">フリガナ</dt>
												<dd class="gesecond-company-address-kana">
													<span id="sechiJuSho1" class="gesecond-form-data">:	</span>
													<html:hidden name="CommonForm" property="kigyouInfo.sechiJuSho1" styleId="sechiJuSho1_hide"></html:hidden>
												</dd>
												 -->
											</dl>
										<!-- / .gesecond-data-field --></div>
									
										<div class="gesecond-data-field gesecond-float-right">
											<dl class="gesecond-form-definition-B01 with-kana">
												<dt class="gesecond-text-right">
													<label id="ressDetails01" for="addressDetails">以下住所</label>
												</dt>
												<dd>
													<!--<html:text name="CommonForm" property="kigyouInfo.sechiJuSho_N2" styleClass="gesecond-text gesecond-input-375 gesecond-company-address chkrequired validate" styleId="addressDetails" maxlength="30" onblur="javascript:this.value = ByteToDoubleByte(this.value);"></html:text>-->
													<input type="text" id="addressDetails" name='newBukenDiv.sechiJuShoDetail' class='gesecond-text gesecond-input-375 gesecond-company-address chkrequired validate' title="以下住所入力欄" value='' maxlength="30" onblur="javascript:this.value = ByteToDoubleByte(this.value);"/>
													<input type="hidden" id="sechiJuShoDetailHid" name='newBukenDiv.sechiJuShoDetailHidden' class='gesecond-text gesecond-input-375 gesecond-company-address ' value=''/>
												</dd>
												<!-- 
												<dt class="gesecond-text-right gesecond-company-address-kana">
													<label for="addressDetailsKana">フリガナ</label>
												</dt>
												<dd  class="gesecond-company-address-kana">
													<html:text name="CommonForm" property="kigyouInfo.sechiJuSho2" styleClass="gesecond-text gesecond-input-375  chkzenkakukana" styleId="addressDetailsKana" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"></html:text>
												</dd>
												 -->
											</dl>
										<!-- / .gesecond-data-field gesecond-float-right --></div>
									<!-- / .gesecond-data-field-group gesecond-address-detail --></div>
									</dd>
								</dl>
							</li>
						</ul>
				<!-- / .gesecond-basic-panel-A01-content-inner --></div>
			<!-- / .gesecond-basic-panel-A01-content --></div>
		<!-- / .gesecond-basic-panel-A01 gesecond-housing-info-panel--></div>
		</div>
<!-- MOD BY SUNJIAYANG 2014/03/18 FOR GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します END -->	
	<div class="gesecond-switch-content _dummy_01-1">
		<div id="gesecond-housing-info-area-footer">
			<a class="gesecond-blue-button" id="addBukenDiv" style="margin-right: 4px">
				<span>物件を追加</span>
			</a>
		<!-- / #gesecond-housing-info-area-footer --></div>
		<header class="gesecond-heading-lvl02">
			<h2>リース条件を入力してください</h2>
		</header>
			<div class="gesecond-basic-panel-A01">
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
													    <label id="radiomonthly" class="gesecond-checked" for="radioMonthly">
															<html:radio styleClass="gesecond-radio" name="CommonForm" property="kigyouInfo.priceRadio" value="1" onclick="radioMonthlyCheck();" styleId="radioMonthly" />
															<span class="gesecond-outer">
																<span class="gesecond-inner">月額リース料</span>
															</span>
														</label>
													<!-- / .gesecond-ui-corner-left --></div>
												    <div class="gesecond-ui-corner-right">
													    <label id="radiototal" for="radioTotal">
															<html:radio styleClass="gesecond-radio" name="CommonForm" property="kigyouInfo.priceRadio" value="2" onclick="radioTotalCheck();" styleId="radioTotal" />
															<span class="gesecond-outer">
																<span class="gesecond-inner">物件価格合計</span>
															</span>
														</label>
													<!-- / .gesecond-ui-corner-right --></div>
												<!-- / .gesecond-radio-group --></div>
											<!-- / .gesecond-data-field --></div>
											<div id="ketTakorknTak" class="gesecond-data-field">
												<html:text name="CommonForm" styleId="takText" property="kigyouInfo.inputMoney" 
													styleClass="gesecond-ime-mode gesecond-text gesecond-text-money gesecond-input-243 takmoney validate" maxlength="10" onfocus="javascript:this.value = numCommaDel(this.value)" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/>
												<span class="gesecond-form-unit-A01">円（税抜）</span>
												
												<logic:notEmpty name="errorsAmount">
													<logic:iterate id="errorAmount" name="errorsAmount">
														<p class="gesecond-error"><bean:write name="errorAmount"/></p>
													</logic:iterate>
												</logic:notEmpty>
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
										<select class="gesecond-select gesecond-select-138 Leasechkselect validate" id="selectLeasePeriod" onChange="javascript:selectChange(this.selectedIndex);">
											<option value="0"></option>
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
										<html:hidden name="CommonForm" property="kigyouInfo.kiKan"/>
										<span class="gesecond-form-unit-A01">ヶ月</span>
										<logic:notEmpty name="errorsSTRMSG_KAISU">
											<logic:iterate id="errorSTRMSG_KAISU" name="errorsSTRMSG_KAISU">
												<p class="gesecond-error"><bean:write name="errorSTRMSG_KAISU"/></p>
											</logic:iterate>
										</logic:notEmpty>
									</dd>
								</dl>
							</li>
							<html:hidden name="CommonForm" property="ankFaxRenkbnflgHidden" ></html:hidden>
							<logic:notEqual name="CommonForm" property="tantouInfo.ankUkehou" value="<%=SystemConstant.ANKUKEHOU_WEB %>">	
							<li class="gesecond-full-length">
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title-B01">申込コメント</dt>
									<dd class="gesecond-form-data-contents-B01" style="width:930px;">
										<span class="gesecond-form-data-A01"><html:text name="CommonForm" property="tantouInfo.knjMouCmt" styleClass="gesecond-text gesecond-input-243 validate" size="45" styleId="knjMouCmt" maxlength="20" onblur="javascript:this.value = ByteToDoubleByte(this.value);"/>（全角20桁）</span>
										<logic:notEmpty name="errorsMOUCMT">
												<logic:iterate id="errorMOUCMT" name="errorsMOUCMT">														
														<p class="gesecond-error"><bean:write name="errorMOUCMT"/></p>
												</logic:iterate>
										</logic:notEmpty>
										<logic:equal name="CommonForm" property="kigyouInfo.ankFaxRenkbnflg" value="1">
											<span class="gesecond-form-data-A02"><html:checkbox property="ankFaxRenkbnFlg" value="1"/>オートファックスを送信しない（審査結果FAXを送信しない場合はチェック）</span>
										</logic:equal>
									</dd>
								</dl>
							</li>
							</logic:notEqual>
						</ul>
					<!-- / .gesecond-basic-panel-A01-content-inner --></div>
				<!-- / .gesecond-basic-panel-A01-content --></div>
			<!-- / .gesecond-basic-panel-A01 --></div>
		<!-- / .gesecond-switch-content --></div>
		<div class="gesecond-switch-content _dummy_01-2">
		<header class="gesecond-heading-lvl02">
			<h2>ローン条件を入力してください</h2>
		</header>
			<div class="gesecond-basic-panel-A01">
				<div class="gesecond-basic-panel-A01-content">
					<div class="gesecond-basic-panel-A01-content-inner">
						<ul class="gesecond-form-data-list-A01">
							<li>
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">
										<label for="timesOfPayment">支払回数</label>
									</dt>
									<dd class="gesecond-form-data-contents">
										<html:text name="CommonForm" property="kigyouInfo.shiwarayi" styleClass="gesecond-ime-mode gesecond-text gesecond-input-243 kiKanchknumonly validate" styleId="timesOfPayment" size="10" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/>
										<span class="gesecond-form-unit-A01">回</span>
										<logic:notEmpty name="errorsSTRMSG_KAISU1">
											<logic:iterate id="errorSTRMSG_KAISU1" name="errorsSTRMSG_KAISU1">
												<p class="gesecond-error"><bean:write name="errorSTRMSG_KAISU1"/></p>
											</logic:iterate>
										</logic:notEmpty>
									</dd>
								</dl>
							</li>
							
							<li>
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">
									<label for="amountMoneyTotal">物件価格合計</label>
									</dt>
									<dd class="gesecond-form-data-contents">
										<input type="text" class="gesecond-ime-mode gesecond-text gesecond-text-money gesecond-input-243 knTakchkmoney validate" id="amountMoneyTotal" maxlength="10" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);" onfocus="javascript:this.value = numCommaDel(this.value)">
										<html:hidden name="CommonForm" property="kigyouInfo.knTak" styleClass="gesecond-ime-mode gesecond-text-moneyDumy" styleId="amountMoneyTotalDumy"/>
										<span class="gesecond-form-unit-A01">円（税込）</span>
										<logic:notEmpty name="errorsAmount">
											<logic:iterate id="errorAmount" name="errorsAmount">
												<p class="gesecond-error"><bean:write name="errorAmount"/></p>
											</logic:iterate>
										</logic:notEmpty>
									</dd>
								</dl>
							</li>
						</ul>
					<!-- / .gesecond-basic-panel-A01-content-inner --></div>
				<!-- / .gesecond-basic-panel-A01-content --></div>
			<!-- / .gesecond-basic-panel-A01 --></div>
			<!-- / .gesecond-switch-content --></div>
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
									<dd class="gesecond-form-data-contents gesecond-form-arbitrary">
										<html:text name="CommonForm" property="kigyouInfo.nouDt" styleClass="gesecond-text gesecond-input-91 Dateselect validate" styleId="dateOfnouhin" maxlength="10" size="11" onchange="javascript:this.value = ChkFormatDate(this.value);ChangeColor();" style="color:black;"/>
										<img src="images/calendar.gif" id="imgOfnouhin" class="gesecond-form-data-img">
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
										<html:text styleId="cmtOfbus" name="CommonForm" property="kigyouInfo.busCmt"  styleClass="gesecond-text Cmtinput validate" size="20" maxlength="20" onblur="javascript:this.value = ByteToDoubleByte(this.value);"/>
									</dd>
								</dl>
							</li>
						</ul>
					<!-- / .gesecond-basic-panel-A01-content-inner --></div>
				<!-- / .gesecond-basic-panel-A01-content --></div>
			<!-- / .gesecond-basic-panel-A01 --></div>
			<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 End -->
			
	<div class="gesecond-form-footer-A01">
	<div class="gesecond-form-footer-center">
	<input type="button" value="申込完了" class="formValidate" />
	<!-- / .gesecond-form-footer-center --></div>
	<!-- / .gesecond-form-footer-A01 --></div>
	<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
	<!-- /gesecond-structure-content --></div>
	<!-- / #gesecond-main-area .gesecond-structure --></div>
	<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
	
	<script language="JavaScript">
	// Mod by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 start
	<%String refresh = (String)request.getAttribute("refresh");
	  if(refresh != null){
			if(Integer.parseInt(refresh) == 2){
			%>
				window.onload = popUpAddrList;
			<%
			} else if (Integer.parseInt(refresh) == 1) { %>
				setSearchAddrForOne('<%=(String)request.getAttribute("addsechizipNo1")%>', '<%=(String)request.getAttribute("addsechizipNo2")%>', <%=(String)request.getAttribute("addrValue1")%>, <%=(String)request.getAttribute("addrValue2")%>, <%=(String)request.getAttribute("addrValue4")%>, <%=(String)request.getAttribute("addrValue5")%>, <%=(String)request.getAttribute("shikucd")%>, document.forms['SampleRequestForm'].elements['bukenDiv'].value);
			<%}
	  }%>	
	//addressRadioCheck();
	// Mod by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 end
	
	if (document.forms["SampleRequestForm"].elements["kigyouInfo.typeSelect"].value == 1) {
		priceRadioCheck();
		onSelect();
	}
	
	// Del by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 start
	//function addressRadioCheck() {
	//	if (document.forms["SampleRequestForm"].elements["kigyouInfo.sechiKbn"][0].checked) {
	//		document.getElementById("sameAdress").className = "gesecond-checked";
	//		document.getElementById("otherAdress").className = "";
	//	} else {
	//		document.getElementById("otherAdress").className = "gesecond-checked";
	//		document.getElementById("sameAdress").className = "";
	//	}
	//}
	// Del by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 start
	
	function priceRadioCheck() {
		if (document.forms["SampleRequestForm"].elements["kigyouInfo.priceRadioValue"].value == 2) {
			document.forms["SampleRequestForm"].elements["kigyouInfo.priceRadio"][1].checked =true;
		} else {
			document.forms["SampleRequestForm"].elements["kigyouInfo.priceRadio"][0].checked =true;
			document.forms["SampleRequestForm"].elements["kigyouInfo.priceRadioValue"].value = 1;
		}
		
		if (document.forms["SampleRequestForm"].elements["kigyouInfo.priceRadio"][1].checked) {
			document.getElementById("radiototal").className = "gesecond-checked";
			document.getElementById("radiomonthly").className = "";
			$("#amountMoney1").hide();
			$("#amountMoney2").show();
		} else {
			document.getElementById("radiomonthly").className = "gesecond-checked";
			document.getElementById("radiototal").className = "";
			$("#amountMoney1").show();
			$("#amountMoney2").hide();
		}
	}
	
	function onSelect(){
		var selectvalue = document.forms["SampleRequestForm"].elements["kigyouInfo.kiKan"].value;
		if(selectvalue != null && selectvalue != ""){
			row = selectvalue/12;
			document.getElementById("selectLeasePeriod").options[row].selected = "true";
		}
	}
	//クリックの次数
	var monthClick = 0,totalClick = 0;
	function radioMonthlyCheck(){
		$("#amountMoney2").removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
		if(monthClick == 0){
			monthClick++;
			totalClick = 0;
			$("#amountMoney1").val($("#amountMoney2").val());
			document.forms["SampleRequestForm"].elements["kigyouInfo.priceRadio"][0].checked =true;
			document.forms["SampleRequestForm"].elements["kigyouInfo.priceRadio"][1].checked =false;
			document.forms["SampleRequestForm"].elements["kigyouInfo.priceRadioValue"].value = 1;
		}
	}
	
	function radioTotalCheck(){
		$("#amountMoney1").removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
		if(totalClick == 0){
			totalClick++;
			monthClick = 0;
			$("#amountMoney2").val($("#amountMoney1").val());
			document.forms["SampleRequestForm"].elements["kigyouInfo.priceRadio"][0].checked =false;
			document.forms["SampleRequestForm"].elements["kigyouInfo.priceRadio"][1].checked =true;
			document.forms["SampleRequestForm"].elements["kigyouInfo.priceRadioValue"].value = 2;
		}
	}
	
	function selectChange(row){
		document.forms["SampleRequestForm"].elements["kigyouInfo.kiKan"].value = document.getElementById("selectLeasePeriod").options[row].value;
	}
	
	function kensaku() {
		if (document.getElementById("sameAdress").className == 'gesecond-checked') {
			document.forms["SampleRequestForm"].elements["kigyouInfo.sechiKbn"][0].checked = true;
     	} else {
			// ユーザ入力したuserIdをCookieに格納しない。
			document.forms["SampleRequestForm"].elements["kigyouInfo.sechiKbn"][1].checked = true;
		}
		return true;
	}
	</script>
	</html:form>
	</div>
	<div id="jushoArea" style="display: none; width:100%; height: 100%;">
	<%
	String userAgent = session.getAttribute("userAgent") == null ? "" : (String)session.getAttribute("userAgent");
	if ("ipad".equals(userAgent)) {
	%>
	<iframe id="jushoAreaFrame" name="jushoAreaFrame" src="" frameborder="0" width="100%" height="100%" scrolling="no">
	</iframe>
	<%} %>
	</div>
	<%
	if ("ipad".equals(userAgent)) {
	%>
	<script language="JavaScript">
		document.onreadystatechange = function(){
			if (document.readyState=="interactive") {
				$('#mainpage').css({'display':'none'});
				$('#jushoArea').css({'display':'none'});
			}
			if(document.readyState=="complete") {
		        $('#mainpage').css({'display':'block'});
				$('#jushoArea').css({'display':'none'});
	        }
		};
	</script>
	<%} %>
	
	<script language="JavaScript">
	var nowdate = new Date();
	var year = nowdate.getFullYear(); // 年 
	var sysMonth = addZeroForMonthAndDay(nowdate.getMonth() + 1); // 月
	var sysDay = addZeroForMonthAndDay(nowdate.getDate()); // 日
	var sysHour = addZeroForMonthAndDay(nowdate.getHours()); // 時
	var sysMin = addZeroForMonthAndDay(nowdate.getMinutes()); // 分
	
	var vyear=document.forms["SampleRequestForm"].elements["tantouInfo.ukeYear"].value;
	var vMonth=document.forms["SampleRequestForm"].elements["tantouInfo.ukeMonth"].value;
	var vDay=document.forms["SampleRequestForm"].elements["tantouInfo.ukeDay"].value;
	var vHour=document.forms["SampleRequestForm"].elements["tantouInfo.ukeHour"].value;
	var vMin=document.forms["SampleRequestForm"].elements["tantouInfo.ukeMinute"].value;
	
	if (vyear.length == 0) 
	{
		document.forms["SampleRequestForm"].elements["tantouInfo.ukeYear"].value = year;
	}
	
	if (document.forms["SampleRequestForm"].elements["tantouInfo.ankUkehou"].value != "6") {
		if (vMonth.length == 0) 
		{
			document.forms["SampleRequestForm"].elements["tantouInfo.ukeMonth"].value = sysMonth;
		}
		if (vDay.length == 0) 
		{
			document.forms["SampleRequestForm"].elements["tantouInfo.ukeDay"].value = sysDay;
		}
		if (vHour.length == 0) 
		{
			document.forms["SampleRequestForm"].elements["tantouInfo.ukeHour"].value = sysHour;
		}
		if (vMin.length == 0) 
		{
			document.forms["SampleRequestForm"].elements["tantouInfo.ukeMinute"].value = sysMin;
		}
		document.forms['SampleRequestForm'].elements["tantouInfo.ukeYear"].select();
		document.forms['SampleRequestForm'].elements["tantouInfo.ukeMonth"].select();
		document.forms['SampleRequestForm'].elements["tantouInfo.ukeDay"].select();
		document.forms["SampleRequestForm"].elements["tantouInfo.ukeHour"].select();
		document.forms["SampleRequestForm"].elements["tantouInfo.ukeMinute"].select();
	}
	
	document.forms["SampleRequestForm"].elements["tantouInfo.storeUserName"].focus();
	
	var objRadio = document.forms["SampleRequestForm"].elements["tantouInfo.ankUkehou"].value;
	if(objRadio != null) {
		if(objRadio == 1) {
			$("#gesecond-checked-radio2").addClass("gesecond-checked").parent();
		} else if(objRadio == 2) {
			$("#gesecond-checked-radio3").addClass("gesecond-checked").parent();
		} else {
			$("#gesecond-checked-radio1").addClass("gesecond-checked").parent();
		}
	}
	
	//リセットする場合
	if ('1' == document.forms["SampleRequestForm"].elements["tantouInfo.resetFlag"].value) {
		$('#personnelSearchVal').attr('readonly', true).attr('tabindex','-1').addClass("gesecond-disabled");
		$('input.gesecond-button').val('リセット').data('reset', 'Y');
	}

	</script>
	</body>
	</html>