<%
//Classification: GE Confidential
/**
*
* File Name: A028.jsp (ＷＥＢ申込(物件情報・条件入力)jsp)
*　　　　 
* Created: 2008/7/18
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 23:05:09 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.3 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/18		TengXiaoJun		新規作成
*	2.0		2009/9/21		CHENXF		電話申込（物件情報・条件入力）
*	3.0		2010/04/08		HUDONG			ITO対応（WEB申込－企業情報入力）
*	4.0		2010/04/27		HUDONG			ITO対応（WEB申込－物件情報入力）
*	5.0		2010/04/15		JiangYun		電話申込（物件情報入力-受付日時項目追加対応）
*	6.0		2010/05/25		HUDONG			ITO対応（WEB申込－20100525変更）
*	7.0		2010/06/15		HUDONG			ITO対応（WEBサービス－実装UNT002）
*	8.0		2012/04/10		HUDONG			S0120006 SECOND改善 GW前対応分(Phase1)
*	9.0		2012/06/22		HUDONG			TDB引用
*	10.0	2012/08/27		LIYUN			GEA_SECOND改善
*   11.0    2012/09/28		YANGGUANG		GEA_SECOND改善
*   12.0    2013/01/25		SUNJIAYANG		サーバのチェックメッセジー内容表示位置調整
*	13.0	2014/04/02		SunJiaYang		GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します
*	14.0	2014/05/28		SunJiaYang		GEA3_SECOND No.27:申込コメント・納品予定日を追加します
*	14.1	2017/01/05		DongZhengang	項目「法人番号」と項目「ダンズナンバー」を追加します
**/
%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ page import="jp.co.gesc.base.constant.SystemConstant"%>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@ taglib uri = "/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- <title>審査申込 物件情報入力 | SMFLキャピタル SECOND PLUS</title> -->
<title>審査申込 物件情報入力 | 三井住友ファイナンス＆リース SECOND PLUS</title>
<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->

<link rel="stylesheet" href="css/base.structure.css">
<link rel="stylesheet" href="css/base.component.css">
<link rel="stylesheet" href="css/mod_parts.css">
<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 -->
<link rel="stylesheet" href="css/system.css">

<!--[if IE]>
<link rel="stylesheet" href="css/ie.css">
<![endif]-->

<script src="js/tracking.js"></script>
<script src="js/jquery-1.7.2.min.js"></script>
<script src="js/jquery.ah-placeholder.js"></script>
<script src="js/ui.js"></script>
<script language="JavaScript" src="js/A028.js"></script>
<SCRIPT language="JavaScript" src="js/CommonFunction.js"></SCRIPT>
<SCRIPT language="VbScript" src="js/CheckStringData.vbs"></SCRIPT>
<SCRIPT language="JavaScript" src="js/ClientErrorMessage.js"></SCRIPT>

<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 Start -->
<SCRIPT language="JavaScript" src="js/utils.js"></SCRIPT>
<SCRIPT language="JavaScript" src="js/calendar.js"></SCRIPT>
<SCRIPT language="JavaScript" src="js/calendar-setup.js"></SCRIPT>
<SCRIPT language="JavaScript" src="js/calendar-en.js"></SCRIPT>
<SCRIPT language="JavaScript" src="js/tooltips.js"></SCRIPT>
<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 End -->

<script src="js/A028_validation.js"></script>

<!--[if lt IE 9]>
<script src="js/html5.js"></script>
<![endif]-->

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
	
	function popUpAddrList() {
		var url = "A027_02.do?mode=SELINI&ankZip1=" + $("#postCd1").val() + "&ankZip2=" + $("#postCd2").val();
		popUpWindow(url,1200,800,0,0,0,1,0,0);
	}
	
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
	//Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 End
</script>

	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->
</head>
<body id="web-application-03">
		<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
		<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
		<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
		<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
		<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
		<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->

<div id="mainpage" style="display: block;">
<html:form action="/A028.do">

<bean:define id="CommonForm" name="A026Form"/>
<bean:define name="CommonForm" property="a027vo01.menuItem" id="menuItem"/>
<bean:define name="CommonForm" property="a027vo01.menuValue" id="menuValue"/>
<bean:define name="CommonForm" property="a027vo01.menuCount" id="MenuCount"/>
<bean:define name="CommonForm" property="a027vo01.menuKbn" id="menuKbn"/>
<bean:define name="CommonForm" property="a027vo01.hinNemOption1" id="hinNemOption1"/>
<bean:define name="CommonForm" property="a027vo01.hinNemOption2" id="hinNemOption2"/>
<bean:define name="CommonForm" property="a027vo01.hinNemOption3" id="hinNemOption3"/>

<bean:define name="CommonForm" property="a027vo01.su1" id="su1"/>
<bean:define name="CommonForm" property="a027vo01.su2" id="su2"/>
<bean:define name="CommonForm" property="a027vo01.su3" id="su3"/>
<bean:define name="CommonForm" property="a027vo01.ketTak" id="ketTak"/>

<!-- 【WEB申込】（申込担当） -->
<html:hidden name="CommonForm" property="a026vo01.userId"/>
<html:hidden name="CommonForm" property="a026vo01.userName"/>
<html:hidden name="CommonForm" property="a026vo01.storeCode"/>
<html:hidden name="CommonForm" property="a026vo01.storeName"/>
<html:hidden name="CommonForm" property="a026vo01.userMail"/>
<!-- ADD BY CuiShunlin FOR WEB申込＋メール送信 START 2012/9/11-->
<html:hidden name="CommonForm" property="a026vo01.userMail2"/>
<html:hidden name="CommonForm" property="a026vo01.userMailInit"/>
<html:hidden name="CommonForm" property="a026vo01.userMail2Init"/>
<html:hidden name="CommonForm" property="a026vo01.storeUserId"/>
<!-- ADD BY CuiShunlin FOR WEB申込＋メール送信 END 2012/9/11-->
<html:hidden name="CommonForm" property="a026vo01.canPress"/>
<html:hidden name="CommonForm" property="a026vo01.canUseMdfy"/>
<html:hidden name="CommonForm" property="a026vo01.canUseShiharai"/>
<html:hidden name="CommonForm" property="a026vo01.canUseMousikomi"/>
<html:hidden name="CommonForm" property="a026vo01.canUseWebMousikomi"/>
<html:hidden name="CommonForm" property="a026vo01.webRequest"/>
<!-- ADD BY CHENXF FOR 電話申込（物件情報入力） START 2009/9/21-->
<html:hidden name="CommonForm" property="a026vo01.ankUkehou"/>
<html:hidden name="CommonForm" property="a026vo01.storeUserName"/>
<!-- ADD BY CHENXF FOR 電話申込（物件情報入力） END 2009/9/21-->
<!-- ADD BY JIANGYUN FOR 電話申込（企業情報入力） START 2010/4/15-->
<html:hidden name="CommonForm" property="a026vo01.ukeYear"/>
<html:hidden name="CommonForm" property="a026vo01.ukeMonth"/>
<html:hidden name="CommonForm" property="a026vo01.ukeDay"/>
<html:hidden name="CommonForm" property="a026vo01.ukeHour"/>
<html:hidden name="CommonForm" property="a026vo01.ukeMinute"/>
<!-- ADD BY JIANGYUN FOR 電話申込（企業情報入力） END 2010/4/15-->
<html:hidden name="CommonForm" property="a026vo01.ankyoshinoFlag"/>
<html:hidden name="CommonForm" property="a026vo01.resetFlag"/>
<html:hidden name="CommonForm" property="a026vo01.ankJudgeResultNotice"/>
<html:hidden name="CommonForm" property="a026vo01.ankJudgeResultNotice2"/>
<html:hidden name="CommonForm" property="a026vo01.ankContractOutputFlg"/>
<!-- 【WEB申込 企業情報入力】 -->
<html:hidden name="CommonForm" property="a027vo01.stateSelect"/>
<html:hidden name="CommonForm" property="a027vo01.ankwebmouniu"/>
<html:hidden name="CommonForm" property="a027vo01.hojin"/>
<html:hidden name="CommonForm" property="a027vo01.denwa1"/>
<html:hidden name="CommonForm" property="a027vo01.denwa2"/>
<html:hidden name="CommonForm" property="a027vo01.denwa3"/>
<html:hidden name="CommonForm" property="a027vo01.ankKeiTelNoForTDB"/>
<html:hidden name="CommonForm" property="a027vo01.hojinName"/>
<html:hidden name="CommonForm" property="a027vo01.tdbcd"/>
<html:hidden name="CommonForm" property="a027vo01.tdbcdHidden"/>
<html:hidden name="CommonForm" property="a027vo01.isAlertNoFind" styleId="isAlertNoFind"/>
<html:hidden name="CommonForm" property="a027vo01.isPopWIn" styleId="isPopWIn" />
<html:hidden name="CommonForm" property="a027vo01.kokno"/>
<html:hidden name="CommonForm" property="a027vo01.applicantNo"/>
<html:hidden name="CommonForm" property="a027vo01.sumCd"/>
<html:hidden name="CommonForm" property="a027vo01.citationFlg"/>
<html:hidden name="CommonForm" property="a027vo01.typeSelectName"/>
<html:hidden name="CommonForm" property="a027vo01.typeSelect"/>
<html:hidden name="CommonForm" property="a027vo01.stateSelectName"/>
<html:hidden name="CommonForm" property="a027vo01.stateSelect"/>
<html:hidden name="CommonForm" property="a027vo01.canPress"/>
<html:hidden name="CommonForm" property="a027vo01.hiKoKbn"/>
<html:hidden name="CommonForm" property="a027vo01.hiKoKbnHidden"/>
<html:hidden name="CommonForm" property="a027vo01.hoKoZgKbn"/>
<html:hidden name="CommonForm" property="a027vo01.hoKoZgKbnHidden"/>
<html:hidden name="CommonForm" property="a027vo01.keiNam_N"/>
<html:hidden name="CommonForm" property="a027vo01.keiNam"/>
<html:hidden name="CommonForm" property="a027vo01.keiTelNo"/>
<html:hidden name="CommonForm" property="a027vo01.keiTelNo1"/>
<html:hidden name="CommonForm" property="a027vo01.keiTelNo2"/>
<html:hidden name="CommonForm" property="a027vo01.keiTelNo3"/>
<html:hidden name="CommonForm" property="a027vo01.zipNo"/>
<html:hidden name="CommonForm" property="a027vo01.zipNo1"/>
<html:hidden name="CommonForm" property="a027vo01.zipNo2"/>
<!-- ADD BY HUDONG 20100408 FOR ITO START -->
<html:hidden name="CommonForm" property="a027vo01.shikucd"/>
<!-- ADD BY HUDONG 20100408 FOR ITO END -->
<!-- Del by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 Start -->
<!-- ADD BY HUDONG 20100427 FOR ITO START -->
<!--<html:hidden name="CommonForm" property="a027vo01.sechishikucd" styleId="sechishikucd"/>-->
<!-- ADD BY HUDONG 20100427 FOR ITO START -->
<!-- Del by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 End -->
<html:hidden name="CommonForm" property="a027vo01.keiJuSho_N"/>
<html:hidden name="CommonForm" property="a027vo01.keiJuSho_N1"/>
<html:hidden name="CommonForm" property="a027vo01.keiJuSho_N2"/>
<html:hidden name="CommonForm" property="a027vo01.keiJuSho_N3"/>
<html:hidden name="CommonForm" property="a027vo01.keiJuSho"/>
<html:hidden name="CommonForm" property="a027vo01.keiJuSho1"/>
<html:hidden name="CommonForm" property="a027vo01.keiJuSho2"/>
<html:hidden name="CommonForm" property="a027vo01.keiJuSho3"/>
<html:hidden name="CommonForm" property="a027vo01.setSuDate"/>
<html:hidden name="CommonForm" property="a027vo01.setSuYmd"/>
<html:hidden name="CommonForm" property="a027vo01.setSuYmd_Year"/>
<html:hidden name="CommonForm" property="a027vo01.setSuYmd_Month"/>
<html:hidden name="CommonForm" property="a027vo01.shiHonKinDisp"/>
<html:hidden name="CommonForm" property="a027vo01.shiHonKin"/>
<html:hidden name="CommonForm" property="a027vo01.nenShoDisp"/>
<html:hidden name="CommonForm" property="a027vo01.nenSho"/>
<html:hidden name="CommonForm" property="a027vo01.daiNam_N"/>
<html:hidden name="CommonForm" property="a027vo01.daiNam_N1"/>
<html:hidden name="CommonForm" property="a027vo01.daiNam_N2"/>
<html:hidden name="CommonForm" property="a027vo01.daiNam"/>
<html:hidden name="CommonForm" property="a027vo01.daiNam1"/>
<html:hidden name="CommonForm" property="a027vo01.daiNam2"/>
<html:hidden name="CommonForm" property="a027vo01.strTanCd"/>
<html:hidden name="CommonForm" property="a027vo01.steTanNm"/>
<!-- ADD BY HUDONG 20100615 FOR ITO START -->
<html:hidden name="CommonForm" property="a027vo01.acc_cd"/>
<!-- ADD BY HUDONG 20100615 FOR ITO END -->
<!-- ADD BY HUDONG FOR TDB引用 START 2012/6/22 -->
<html:hidden name="CommonForm" property="a027vo01.syoZaiTiiSitaNa"/>
<!-- ADD BY HUDONG FOR TDB引用 END 2012/6/22 -->
<html:hidden name="CommonForm" property="a027vo01.priceRadio"/>
<html:hidden name="CommonForm" property="a027vo01.priceRadioValue"/>
<!-- Add by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 start -->
<html:hidden name="CommonForm" property="bukenDiv" styleId="bukenDiv"/>
<html:hidden name="CommonForm" property="postCd1" styleId="postCd1"/>
<html:hidden name="CommonForm" property="postCd2" styleId="postCd2"/>
<!-- Add by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 end -->
<html:hidden name="CommonForm" property="mode"/>
<!-- ADD BY DongZhengang FOR AMLプロセス 20170105 START -->
<html:hidden name="CommonForm" property="a027vo01.corporateNumber"/>
<html:hidden name="CommonForm" property="a027vo01.dunsNo"/>
<html:hidden name="CommonForm" property="a027vo01.isInputTelFromTSRSearch"/>
<html:hidden name="CommonForm" property="a027vo01.hojinNameSearch"/>
<html:hidden name="CommonForm" property="a027vo01.knjtkk1"/>
<html:hidden name="CommonForm" property="a027vo01.denwa1Search"/>
<html:hidden name="CommonForm" property="a027vo01.denwa2Search"/>
<html:hidden name="CommonForm" property="a027vo01.denwa3Search"/>
<!-- ADD BY DongZhengang FOR AMLプロセス 20170105 END -->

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
	document.forms["A026Form"].elements["classification01"].selectedIndex = 0;
	document.forms["A026Form"].elements["BrandName01"].length = 1;
	document.forms["A026Form"].elements["BrandName01"].options[0] = null;
	document.forms["A026Form"].elements["freeInput01"].value="";
	document.forms["A026Form"].elements["quantity01"].value = "";
	document.forms["A026Form"].elements["formKind01"].value = "";
	document.getElementById("hinNam1InpShow").className = "gesecond-form-definition-A01 gesecond-free-input-area";
}

function sakujyou02(){
	document.forms["A026Form"].elements["classification02"].selectedIndex = 0;
	document.forms["A026Form"].elements["BrandName02"].length = 1;
	document.forms["A026Form"].elements["BrandName02"].options[0] = null;
	document.forms["A026Form"].elements["freeInput02"].value="";
	document.forms["A026Form"].elements["quantity02"].value = "";
	document.forms["A026Form"].elements["formKind02"].value = "";
	document.getElementById("hinNam2InpShow").className = "gesecond-form-definition-A01 gesecond-free-input-area";
}

function sakujyou03(){
	document.forms["A026Form"].elements["classification03"].selectedIndex = 0;
	document.forms["A026Form"].elements["BrandName03"].length = 1;
	document.forms["A026Form"].elements["BrandName03"].options[0] = null;
	document.forms["A026Form"].elements["freeInput03"].value="";
	document.forms["A026Form"].elements["quantity03"].value = "";
	document.forms["A026Form"].elements["formKind03"].value = "";
	document.getElementById("hinNam3InpShow").className = "gesecond-form-definition-A01 gesecond-free-input-area";
}
</script>
<script type="text/javascript">
	$(document).ready(function(){
		var ua = navigator.userAgent.toLowerCase();
		s = ua.match(/firefox/i);
	    if (s == "firefox") {
			$('#zipNumVal01').bind('keyup', 	
				function () {
					var str;
					str = $("#zipNumVal01").val();
					if (str.length == 3) {
						$("#zipNumVal02").focus();
						$("#zipNumVal02").select();
					}
			});
		}
	});
</script>
<!-- [[[ GESECOND-HEADER-AREA ]]] -->
<jsp:include page="IncludeHeaderNew.jsp"></jsp:include>
<!-- /[[[ GESECOND-HEADER-AREA ]]] -->

<!-- [[[ GESECOND-MAIN-AREA ]]] -->
<div id="gesecond-main-area" class="gesecond-structure">
	<div class="gesecond-structure-content">
		<div id="gesecond-main-area-header">
			<header id="gesecond-heading-lvl01">
				<h1><img src="images/h1_ttl_01.png" alt="審査申込" /></h1>
			</header>
			<div id="gesecond-topic-path-A01" class="gesecond-step-03">
				<ul>
					<li id="gesecond-step-text-01">ご担当者様情報確認</li>
					<li id="gesecond-step-text-02">企業情報入力</li>
					<li id="gesecond-step-text-03"><em>物件情報入力</em></li>
					<li id="gesecond-step-text-04">入力内容確認</li>
					<li id="gesecond-step-text-05">申込完了</li>
				</ul>
			<!-- / #gesecond-step-03 --></div>
		<!-- / #gesecond-main-area-header --></div>
		<jsp:include page="showErrorMessage.jsp"></jsp:include>
		<!-- MOD BY SUNJIAYANG 2014/03/18 FOR GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します START -->	
		<logic:iterate id="item" name="CommonForm" property="a027vo01.bukkenList" indexId="index">
		<logic:present name="item">
		<bean:define id="bukkenIndex">a027vo01.bukkenList[<%=index%>]</bean:define>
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
						<ul class="gesecond-form-data-list-A03 gesecond-form-data-title-123">
							<li>
								<div class="gesecond-form-layout-block">
									<div class="gesecond-form-column">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title">
												<label for="classification01">商品区分</label>
											</dt>
											<dd class="gesecond-form-data-contents">
												<html:select name="CommonForm" property="a027vo01.hinKbn1" styleClass="gesecond-select gesecond-select-300 hinKbnchkselect validate" styleId="classification" style="width:320px;">
													<option value=""></option>
													<logic:iterate id="hinKbnOption" name="CommonForm" property="a027vo01.hinKbn">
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
												<html:select name="CommonForm" property="a027vo01.hinNam1Cmb" styleClass="gesecond-select gesecond-select-300 hinNamchkselect validate" styleId="BrandName" >
													<option value="" name="blank"></option>
													<logic:iterate id="hinNameOption" name="CommonForm" property="a027vo01.hinNam">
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
												</dl>
											<!-- / .gesecond-data-field --></div>
										
											<div class="gesecond-data-field gesecond-float-right">
												<dl class="gesecond-form-definition-B01 with-kana">
													<dt class="gesecond-text-right">
														<label id="ressDetails01" for="addressDetails">以下住所</label>
													</dt>
													<dd>
														<input type="text" id='addressDetails' name='<%=bukkenIndex%>.sechiJuShoDetail' class='gesecond-text gesecond-input-375 gesecond-company-address chkrequired validate' value='<bean:write name="item" property="sechiJuShoDetail"/>' maxlength="30" onblur="javascript:this.value = ByteToDoubleByte(this.value);"/>
														<input type="hidden" id="sechiJuShoDetailHid" name='<%=bukkenIndex%>.sechiJuShoDetailHidden' class='gesecond-text gesecond-input-375 gesecond-company-address 'value='<bean:write name="item" property="sechiJuShoDetailHidden"/>'/>
													</dd>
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
					<ul class="gesecond-form-data-list-A03 gesecond-form-data-title-123">
						<li>
							<div class="gesecond-form-layout-block">
								<div class="gesecond-form-column">
									<dl class="gesecond-form-definition-A01">
										<dt class="gesecond-form-data-title">
											<label for="classification01">商品区分</label>
										</dt>
										<dd class="gesecond-form-data-contents">
											<html:select name="CommonForm" property="a027vo01.hinKbn1" styleClass="gesecond-select gesecond-select-300 hinKbnchkselect validate" styleId="classification" style="width:320px;">
													<option value=""></option>
													<logic:iterate id="hinKbnOption" name="CommonForm" property="a027vo01.hinKbn">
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
											<html:select name="CommonForm" property="a027vo01.hinNam1Cmb" styleClass="gesecond-select gesecond-select-300 hinNamchkselect validate" styleId="BrandName" >
												<option value="" name="blank"></option>
												<logic:iterate id="hinNameOption" name="CommonForm" property="a027vo01.hinNam">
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
													<html:radio name="CommonForm" property="a027vo01.sechiKbn" value="<%=SystemConstant.STRMSG_SECHIJUSHO_SAME %>" styleClass="gesecond-radio" styleId="radioSameAdress"></html:radio>
													<span class="gesecond-outer">
														<span class="gesecond-inner">お客様住所と同じ</span>
													</span>
											</label>
										<!-- / .gesecond-ui-corner-left --></div>
									    <div class="gesecond-ui-corner-right">
										    <label id="otherAdress" for="radioOtherAdress">
												<html:radio name="CommonForm" property="a027vo01.sechiKbn" value="<%=SystemConstant.STRMSG_SECHIJUSHO_DIFF %>" styleClass="gesecond-radio show-gesecond-other-address-info01" styleId="radioOtherAdress"></html:radio>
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
											</dl>
										<!-- / .gesecond-data-field --></div>
									
										<div class="gesecond-data-field gesecond-float-right">
											<dl class="gesecond-form-definition-B01 with-kana">
												<dt class="gesecond-text-right">
													<label id="ressDetails01" for="addressDetails">以下住所</label>
												</dt>
												<dd>
													<!--<html:text name="CommonForm" property="a027vo01.sechiJuSho_N2" styleClass="gesecond-text gesecond-input-375 gesecond-company-address chkrequired validate" styleId="addressDetails" maxlength="30" onblur="javascript:this.value = ByteToDoubleByte(this.value);"></html:text>-->
													<input type="text" id="addressDetails" name='newBukenDiv.sechiJuShoDetail' class='gesecond-text gesecond-input-375 gesecond-company-address chkrequired validate' title="以下住所入力欄" value='' maxlength="30" onblur="javascript:this.value = ByteToDoubleByte(this.value);"/>
													<input type="hidden" id="sechiJuShoDetailHid" name='newBukenDiv.sechiJuShoDetailHidden' class='gesecond-text gesecond-input-375 gesecond-company-address ' value=''/>
												</dd>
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
		<div id="gesecond-housing-info-area-footer">
			<a class="gesecond-blue-button" id="addBukenDiv" style="margin-right: 4px">
				<span>物件を追加</span>
			</a>
		<!-- / #gesecond-housing-info-area-footer --></div>
		<logic:equal name="CommonForm" property="a027vo01.typeSelect" value="1">
			<header class="gesecond-heading-lvl02">
				<h2>リース条件を入力してください</h2>
			</header>
			<div class="gesecond-basic-panel-A01">
				<div class="gesecond-basic-panel-A01-content">
					<div class="gesecond-basic-panel-A01-content-inner">
						<ul class="gesecond-form-data-list-A01 gesecond-form-data-title-113">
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
															<html:radio styleClass="gesecond-radio" name="CommonForm" property="a027vo01.priceRadio" value="1" onclick="radioMonthlyCheck();" styleId="radioMonthly" />
															<span class="gesecond-outer">
																<span class="gesecond-inner">月額リース料</span>
															</span>
														</label>
													<!-- / .gesecond-ui-corner-left --></div>
												    <div class="gesecond-ui-corner-right">
													    <label id="radiototal" for="radioTotal">
															<html:radio styleClass="gesecond-radio" name="CommonForm" property="a027vo01.priceRadio" value="2" onclick="radioTotalCheck();" styleId="radioTotal" />
															<span class="gesecond-outer">
																<span class="gesecond-inner">物件価格合計</span>
															</span>
														</label>
													<!-- / .gesecond-ui-corner-right --></div>
												<!-- / .gesecond-radio-group --></div>
											<!-- / .gesecond-data-field --></div>
											<div id="ketTakorknTak" class="gesecond-data-field">
												<%--
												<%
													if (ketTak != null && ketTak.toString().trim().equals("0")) {
												%>
														<input type="text" class="gesecond-ime-mode gesecond-text gesecond-text-money gesecond-input-243 ketTakchkmoney validate" id="amountMoney1" value="" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);">
														<html:hidden name="CommonForm" property="a027vo01.ketTak" styleClass="gesecond-ime-mode gesecond-text-moneyDumy" styleId="amountMoney1Dumy" value=""/>
												<%
													} else {
												%>
														<input type="text" class="gesecond-ime-mode gesecond-text gesecond-text-money gesecond-input-243 ketTakchkmoney validate" id="amountMoney1" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);">
														<html:hidden name="CommonForm" property="a027vo01.ketTak" styleClass="gesecond-ime-mode gesecond-text-moneyDumy" styleId="amountMoney1Dumy"/>
												<%
													}
												%>
														<input type="text" class="gesecond-ime-mode gesecond-text gesecond-text-money gesecond-input-243 knTakchkmoney validate" id="amountMoney2" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);">
														<html:hidden name="CommonForm" property="a027vo01.knTak" styleClass="gesecond-ime-mode gesecond-text-moneyDumy" styleId="amountMoney2Dumy"/>
												--%>
												<html:text name="CommonForm" styleId="takText" property="a027vo01.inputMoney" 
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
										<select class="gesecond-select gesecond-select-138 Leasechkselect validate" id="selectLeasePeriod" onChange="javascript:seleclChange(this.selectedIndex);">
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
										<html:hidden name="CommonForm" property="a027vo01.kiKan"/>
										<span class="gesecond-form-unit-A01">ヶ月</span>
										<logic:notEmpty name="errorsSTRMSG_KAISU">
											<logic:iterate id="errorSTRMSG_KAISU" name="errorsSTRMSG_KAISU">
												<p class="gesecond-error"><bean:write name="errorSTRMSG_KAISU"/></p>
											</logic:iterate>
										</logic:notEmpty>
									</dd>
								</dl>
							</li>
						</ul>
					<!-- / .gesecond-basic-panel-A01-content-inner --></div>
				<!-- / .gesecond-basic-panel-A01-content --></div>
			<!-- / .gesecond-basic-panel-A01 --></div>
		</logic:equal>
		<logic:equal name="CommonForm" property="a027vo01.typeSelect" value="2">
			<header class="gesecond-heading-lvl02">
				<h2>ローン条件を入力してください</h2>
			</header>
			<div class="gesecond-basic-panel-A01">
				<div class="gesecond-basic-panel-A01-content">
					<div class="gesecond-basic-panel-A01-content-inner">
						<ul class="gesecond-form-data-list-A01 gesecond-form-data-title-113">
							<li>
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">
										<label for="timesOfPayment">支払回数</label>
									</dt>
									<dd class="gesecond-form-data-contents">
										<html:text name="CommonForm" property="a027vo01.kiKan" styleClass="gesecond-ime-mode gesecond-text gesecond-input-243 kiKanchknumonly validate" styleId="timesOfPayment" size="10" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/>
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
										<html:hidden name="CommonForm" property="a027vo01.knTak" styleClass="gesecond-ime-mode gesecond-text-moneyDumy" styleId="amountMoneyTotalDumy"/>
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
									<html:text name="CommonForm" property="a027vo01.nouDt" styleClass="gesecond-text gesecond-input-91 validate" styleId="dateOfnouhin" maxlength="10" size="11" onchange="javascript:this.value = ChkFormatDate(this.value);ChangeColor();" style="color:black;"/>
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
									<html:text styleId="cmtOfbus" name="CommonForm" property="a027vo01.busCmt"  styleClass="gesecond-text validate" size="20" maxlength="20" onblur="javascript:this.value = ByteToDoubleByte(this.value);"/>
								</dd>
							</dl>
						</li>
					</ul>
				<!-- / .gesecond-basic-panel-A01-content-inner --></div>
			<!-- / .gesecond-basic-panel-A01-content --></div>
		<!-- / .gesecond-basic-panel-A01 --></div>
<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 End -->
		<div class="gesecond-form-footer-A01">
			<div class="gesecond-form-footer-left">
				<html:button styleClass="finish googleEventBtn" style="color:#D3D3D3;" property="finish" onclick="javascript:btnSubmit('BAK');" value="企業情報入力へ"></html:button>
			<!-- / .gesecond-form-footer-left --></div>
		
			<div class="gesecond-form-footer-right">
				<html:button styleClass="formValidate googleEventBtn" property="next" value="入力内容確認へ"></html:button>
			<!-- / .gesecond-form-footer-right --></div>
		<!-- / .gesecond-form-footer-A01 --></div>
	<!-- /gesecond-structure-content --></div>
<!-- /gesecond-structure --></div>
<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->

<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
<jsp:include page="IncludeFooterNew.jsp"></jsp:include>
<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->

<!-- MOD BY HUDONG 20100408 FOR ITO START -->
<!-- <logic:equal name="CommonForm" property="a027vo01.isPopWIn" value="1">
		<script language="JavaScript">
		$(document).ready(function(){
		    var bro=$.browser;
		    if(bro.msie) {
		    	popUpAddrList();
		    }
		});
			
		</script>
	</logic:equal>
-->
<!-- MOD BY HUDONG 20100408 FOR ITO END -->
<script language="JavaScript">
	// Mod by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 start
	<%String refresh = (String)request.getAttribute("refresh");
	  if(refresh != null){
			if(Integer.parseInt(refresh) == 2){
			%>
				window.onload = popUpAddrList;
			<%
			} else if (Integer.parseInt(refresh) == 1) { %>
				setSearchAddrForOne('<%=(String)request.getAttribute("addsechizipNo1")%>', '<%=(String)request.getAttribute("addsechizipNo2")%>', <%=(String)request.getAttribute("addrValue1")%>, <%=(String)request.getAttribute("addrValue2")%>, <%=(String)request.getAttribute("addrValue4")%>, <%=(String)request.getAttribute("addrValue5")%>, <%=(String)request.getAttribute("shikucd")%>, document.forms['A026Form'].elements['bukenDiv'].value);
			<%}
	  }%>	
	//addressRadioCheck();
	// Mod by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 end
	
	if (document.forms["A026Form"].elements["a027vo01.typeSelect"].value == 1) {
		priceRadioCheck();
		onSelect();
	}
	
	// Del by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 start
	//function addressRadioCheck() {
	//	if (document.forms["A026Form"].elements["a027vo01.sechiKbn"][0].checked) {
	//		document.getElementById("sameAdress").className = "gesecond-checked";
	//		document.getElementById("otherAdress").className = "";
	//	} else {
	//		document.getElementById("otherAdress").className = "gesecond-checked";
	//		document.getElementById("sameAdress").className = "";
	//	}
	//}
	// Del by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 end
	
	function priceRadioCheck() {
		if (document.forms["A026Form"].elements["a027vo01.priceRadioValue"].value == 2) {
			document.forms["A026Form"].elements["a027vo01.priceRadio"][1].checked =true;
		} else {
			document.forms["A026Form"].elements["a027vo01.priceRadio"][0].checked =true;
			document.forms["A026Form"].elements["a027vo01.priceRadioValue"].value = 1;
		}
		
		if (document.forms["A026Form"].elements["a027vo01.priceRadio"][1].checked) {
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
		var selectvalue = document.forms["A026Form"].elements["a027vo01.kiKan"].value;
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
			document.forms["A026Form"].elements["a027vo01.priceRadio"][0].checked =true;
			document.forms["A026Form"].elements["a027vo01.priceRadio"][1].checked =false;
			//document.forms["A026Form"].elements["a027vo01.knTak"].value = "";
			//document.forms["A026Form"].elements["a027vo01.ketTak"].value = $("#amountMoney2").val().replace(",","");
			document.forms["A026Form"].elements["a027vo01.priceRadioValue"].value = 1;
		}
	}
	
	function radioTotalCheck(){
		$("#amountMoney1").removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
		if(totalClick == 0){
			totalClick++;
			monthClick = 0;
			$("#amountMoney2").val($("#amountMoney1").val());
			document.forms["A026Form"].elements["a027vo01.priceRadio"][0].checked =false;
			document.forms["A026Form"].elements["a027vo01.priceRadio"][1].checked =true;
			//document.forms["A026Form"].elements["a027vo01.ketTak"].value = "";
			//document.forms["A026Form"].elements["a027vo01.knTak"].value = $("#amountMoney1").val().replace(",","");
			document.forms["A026Form"].elements["a027vo01.priceRadioValue"].value = 2;
		}
	}
	
	function seleclChange(row){
		document.forms["A026Form"].elements["a027vo01.kiKan"].value = document.getElementById("selectLeasePeriod").options[row].value;
	}
	
	function kensaku() {
		if (document.getElementById("sameAdress").className == 'gesecond-checked') {
			document.forms["A026Form"].elements["a027vo01.sechiKbn"][0].checked = true;
     	} else {
			// ユーザ入力したuserIdをCookieに格納しない。
			document.forms["A026Form"].elements["a027vo01.sechiKbn"][1].checked = true;
		}
		return true;
	}
	
</script>
</html:form>
</div>
<div id="jushoArea" style="display: none; width:100%; height: 892px;">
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
	function setJushoArea(){
		$('#mainpage').css({'display':'none'});
		$('#jushoArea').css({'display':'block'});
	}
	function resetJushoArea(){
		$('#mainpage').css({'display':'block'});
		$('#jushoArea').css({'display':'none'});
	}
</script>
<%} %>
</body>
</html>