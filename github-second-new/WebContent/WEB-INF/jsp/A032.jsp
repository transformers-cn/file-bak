<%
//Classification: GE Confidential
/**
*
* File Name: A032.jsp (ＷＥＢ申込(申込情報変更確認)jsp)
*　　　　 
* Created: 2012/9/15
* Original Author: CuiShunlin(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:45:59 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/9/15		CuiShunlin		新規作成
*   2.0     2013/11/18      LIQIANG         審査結果一覧（既存申込改修)
*   3.0     2013/11/25      JIANGHAORAN     GU_OPTION
*	4.0     2014/06/02		SunJiaYang		GEA3_SECOND No.27:申込コメント・納品予定日を追加します
*   5.0		2014/07/30		SunJiaYang		GEA3_SECOND No.26:ローンDC＆個人事業主DC
*	6.0		2015/01/06		SunJiaYang		ITO案件管理画面→SECONDの契約書出力画面遷移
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
	<bean:define id="CommonForm" name="A031Form" />
	<logic:equal name="CommonForm" property="mode" value="CHK">
	    <!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 		<title>申込情報変更確認 | SMFLキャピタル SECOND PLUS</title> -->
		<title>申込情報変更確認 | 三井住友ファイナンス＆リース SECOND PLUS</title>
		<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
	</logic:equal>
	<logic:equal name="CommonForm" property="mode" value="REF">
	    <!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 		<title>申込内容詳細照会 | SMFLキャピタル SECOND PLUS</title> -->
		<title>申込内容詳細照会 | 三井住友ファイナンス＆リース SECOND PLUS</title>
		<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
	</logic:equal>
	<!--Add By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 Start -->
	<logic:equal name="CommonForm" property="mode" value="ITOclick">
	    <!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 		<title>申込内容詳細照会 | SMFLキャピタル SECOND PLUS</title> -->
		<title>申込内容詳細照会 | 三井住友ファイナンス＆リース SECOND PLUS</title>
		<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
	</logic:equal>
	<!--Add By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 End -->			
	<link rel="stylesheet" href="css/base.structure.css">
	<link rel="stylesheet" href="css/base.component.css">
	<link rel="stylesheet" href="css/mod_parts.css">
	<!--[if IE]>
	<link rel="stylesheet" href="css/ie.css">
	<![endif]-->

	<script src="js/tracking.js"></script>
	<script src="js/jquery-1.7.2.min.js"></script>
	<!-- +localScript -->
	<script src="js/inputSelector.js"></script>
	<!-- +/localScript -->
	
	<script src="js/jquery.ah-placeholder.js"></script>
	
	<script src="js/ui.js"></script>
	<script language="JavaScript" src="js/CommonFunction.js"></script>
	<script language="JavaScript" src="js/A032.js"></script>
	<!--[if lt IE 9]>
	<script src="js/html5.js"></script>
	<![endif]-->
	
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->
	
</head>

<body id="web-application-04">
		<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
		<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
		<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
		<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
		<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
		<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->


<% 
String SanyoAgent = "";
if (request.getSession().getAttribute("SanyoAgent") != null) {
	SanyoAgent = (String)request.getSession().getAttribute("SanyoAgent");
}
%>
<!--Mod By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 Start -->
<logic:notEqual name="CommonForm" property="mode" value="ITOclick">
	<jsp:include page="IncludeHeaderNew.jsp"></jsp:include>
</logic:notEqual>
<!--Mod By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 End -->
	<!-- [[[ GESECOND-MAIN-AREA ]]] -->
	<div id="gesecond-main-area" class="gesecond-structure">
		<div class="gesecond-structure-content">
		<html:form action="/A031.do">
			<html:hidden name="CommonForm" property="mode" styleId="formMode"/>
		    <!-- ADD BY JIANGHAORAN 20131125 FOR GU_OPTION START -->
			<html:hidden name="CommonForm" property="monthAmtFlg" />
		    <!-- ADD BY JIANGHAORAN 20131125 FOR GU_OPTION END -->
			<html:hidden name="CommonForm" property="functionType" styleId="hiddenFunctionType"/>
			<html:hidden name="CommonForm" property="mousikomi.aplNo" />
			<html:hidden name="CommonForm" property="mousikomi.judgeFlag" styleId="hiddenJudgeFlag"/>
			<html:hidden name="CommonForm" property="mousikomi.styleno" />
			<html:hidden name="CommonForm" property="mousikomi.styleNm" />
			<html:hidden name="CommonForm" property="mousikomi.applicantKanjiNm" />
			<html:hidden name="CommonForm" property="mousikomi.applicantKanaNm" />
			<html:hidden name="CommonForm" property="mousikomi.phoneNo" />
			<html:hidden name="CommonForm" property="mousikomi.postalCd" />
			<html:hidden name="CommonForm" property="mousikomi.municipalityKanjiNm" />
			<html:hidden name="CommonForm" property="mousikomi.municipalityKanaNm" />
			<html:hidden name="CommonForm" property="mousikomi.recordVersion" />
			<html:hidden name="CommonForm" property="enableUpdate"/>
			<html:hidden name="CommonForm" property="enableOutput"/>
			
			<!-- 契約書出力用hidden項目 Start -->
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
			<html:hidden name="CommonForm" property="mousikomi.yakusyokuKana" />
			<html:hidden name="CommonForm" property="mousikomi.yakusyokuKanzi" />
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
			<html:hidden name="CommonForm" property="mousikomi.priceRadio" />
			<html:hidden name="CommonForm" property="mousikomi.inputMoney" />
			<html:hidden name="CommonForm" property="mousikomi.gu_moushikananam" />
			<html:hidden name="CommonForm" property="mousikomi.aplAmt" />
			<!-- 契約書出力用hidden項目 End -->
		    <!-- ADD BY LIQIANG 20131118 FOR 審査結果一覧（既存申込改修) START -->
		    <html:hidden name="CommonForm" property="mousikomi.webMouNo" />
			<!-- ADD BY LIQIANG 20131118 FOR 審査結果一覧（既存申込改修) END -->
			
			<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/29 Start-->
			<html:hidden name="CommonForm" property="mousikomi.nouDt" />
			<html:hidden name="CommonForm" property="mousikomi.busCmt" />
			<html:hidden name="CommonForm" property="mousikomi.itoSalesVersion" />
			<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/29 End-->
			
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
			
		<div id="gesecond-main-area-header">
			<header id="gesecond-heading-lvl01">
				<h1>
				<logic:equal name="CommonForm" property="mode" value="CHK">
				<img src="images/h1_ttl_032.png" alt="申込情報変更確認" />
				</logic:equal>
				<logic:equal name="CommonForm" property="mode" value="REF">
				<img src="images/h1_ttl_032_2.png" alt="申込内容詳細照会" />
				</logic:equal>
				<!--Add By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 Start -->
				<logic:equal name="CommonForm" property="mode" value="ITOclick">
				<img src="images/h1_ttl_032_2.png" alt="申込内容詳細照会" />
				</logic:equal>
				<!--Add By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 End -->
				</h1>
			</header>
		</div><!-- / #gesecond-main-area-header -->
		<p class="gesecond-normal">申込内容にお間違いがないか確認してください</p>
		<jsp:include page="showErrorMessage.jsp"></jsp:include>
		<header class="gesecond-heading-lvl02">
			<logic:equal name="CommonForm" property="mode" value="CHK">
			<FONT COLOR="#ff0000" size=2pt>※企業情報の変更については、SECOND PLUSから受付できません。変更される場合は弊社担当者へお問合せください。</FONT>
			</logic:equal>
			<h2>企業情報</h2>
		</header>
		
		<div class="gesecond-basic-panel-A01">
		<div class="gesecond-basic-panel-A01-content">
		<div class="gesecond-basic-panel-A01-content-inner">
		
			<ul class="gesecond-form-data-list-A02 gesecond-form-data-title-133">
				<li class="gesecond-full-length">
					<dl class="gesecond-form-definition-A01">
					<dt class="gesecond-form-data-title">取引種類</dt>
					<dd class="gesecond-form-data-contents">
						<span class="gesecond-form-data"><bean:write name="CommonForm" property="mousikomi.styleNm" /></span>
					</dd>
					</dl>
				</li>
			<!-- Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/22 Start -->
			<!-- 法人の場合 -->
			<logic:equal name="CommonForm" property="mousikomi.applicantcls" value="3">	
				<li class="gesecond-full-length">
					<div class="gesecond-form-column">
					<dl class="gesecond-form-definition-A01">
						<dt class="gesecond-form-data-title">契約法人名</dt>
					<dd class="gesecond-form-data-contents">
					<div class="gesecond-data-field-group">
					<div class="gesecond-data-field gesecond-width-310">
						<span class="gesecond-form-data"><bean:write name="CommonForm" property="mousikomi.applicantKanjiNm" /></span>
					</div><!-- / .gesecond-data-field -->
					</div><!-- / .gesecond-data-field-group -->
					</dd>
					</dl>
					</div>
					<div class="gesecond-form-column">
					<dl class="gesecond-form-definition-A01">
					<dt class="gesecond-form-data-title-A031">（法人名ｶﾅ）</dt>
					<dd class="gesecond-form-data-contents">
					<div class="gesecond-data-field-group">
					<div class="gesecond-data-field gesecond-width-350">
						<span class="gesecond-form-data"><bean:write name="CommonForm" property="mousikomi.applicantKanaNm" /></span>
					</div>
					</div>
					</dd>
					</dl>
					</div>
				</li>
			</logic:equal>
			<!-- 個人の場合 -->
			<logic:notEqual name="CommonForm" property="mousikomi.applicantcls" value="3">
				<li class="gesecond-full-length">
					<div class="gesecond-form-column">
					<dl class="gesecond-form-definition-A01">
						<dt class="gesecond-form-data-title">契約者名</dt>
					<dd class="gesecond-form-data-contents">
					<div class="gesecond-data-field-group">
					<div class="gesecond-data-field gesecond-width-310">
						<span class="gesecond-form-data"><bean:write name="CommonForm" property="mousikomi.syakukinmuKanzi" /></span>
					</div><!-- / .gesecond-data-field -->
					</div><!-- / .gesecond-data-field-group -->
					</dd>
					</dl>
					</div>
					<div class="gesecond-form-column">
					<dl class="gesecond-form-definition-A01">
					<dt class="gesecond-form-data-title-A031" style="width:80px;">（契約者名ｶﾅ）</dt>
					<dd class="gesecond-form-data-contents">
					<div class="gesecond-data-field-group">
					<div class="gesecond-data-field gesecond-width-350">
						<span class="gesecond-form-data"><bean:write name="CommonForm" property="mousikomi.syakukinmuKana" /></span>
					</div>
					</div>
					</dd>
					</dl>
					</div>
				</li>
			</logic:notEqual>
			<!-- Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/22 End -->
			<li>
				<dl class="gesecond-form-definition-A01">
				<dt class="gesecond-form-data-title">代表電話番号</dt>
				<dd class="gesecond-form-data-contents">
				<!-- Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/22 Start -->
				<!-- 法人の場合 -->
				<logic:equal name="CommonForm" property="mousikomi.applicantcls" value="3">
					<span class="gesecond-form-data"><bean:write name="CommonForm" property="mousikomi.phoneNo" /></span>
				</logic:equal>
				<!-- 個人の場合 -->
				<logic:notEqual name="CommonForm" property="mousikomi.applicantcls" value="3">
					<span class="gesecond-form-data"><bean:write name="CommonForm" property="mousikomi.syakukinmuTel" /></span>
				</logic:notEqual>
				<!-- Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/22 End -->
				</dd>
				</dl>
			</li>
			
			<li>
				<dl class="gesecond-form-definition-A01">
				<dt class="gesecond-form-data-title">郵便番号</dt>
				<dd class="gesecond-form-data-contents">
				<!-- Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/22 Start -->
				<!-- 法人の場合 -->
				<logic:equal name="CommonForm" property="mousikomi.applicantcls" value="3">
					<span class="gesecond-form-data"><bean:write name="CommonForm" property="mousikomi.postalCd" /></span>
				</logic:equal>
				<!-- 個人の場合 -->
				<logic:notEqual name="CommonForm" property="mousikomi.applicantcls" value="3">
					<span class="gesecond-form-data"><bean:write name="CommonForm" property="mousikomi.syakukinmuPostNo" /></span>
				</logic:notEqual>
				<!-- Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/22 End -->
				</dd>
				</dl>
			</li>
			<li class="gesecond-full-length">
				<div class="gesecond-form-column">
				<dl class="gesecond-form-definition-A01">
					<dt class="gesecond-form-data-title">住所</dt>
				<dd class="gesecond-form-data-contents">
				<div class="gesecond-data-field-group">
				<div class="gesecond-data-field gesecond-width-310">
				<!-- Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/22 Start -->
				<!-- 法人の場合 -->
				<logic:equal name="CommonForm" property="mousikomi.applicantcls" value="3">
					<span class="gesecond-form-data">　<bean:write name="CommonForm" property="mousikomi.municipalityKanjiNm" /></span>
				</logic:equal>
				<!-- 個人の場合 -->
				<logic:notEqual name="CommonForm" property="mousikomi.applicantcls" value="3">
					<span class="gesecond-form-data"><bean:write name="CommonForm" property="mousikomi.syakukinmuAddressKanzi" />　<bean:write name="CommonForm" property="mousikomi.syakukinmuAddressKanziIka" /></span>
				</logic:notEqual>
				<!-- Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/22 End -->
				</div><!-- / .gesecond-data-field -->
				</div><!-- / .gesecond-data-field-group -->
				</dd>
				</dl>
				</div>
				<div class="gesecond-form-column">
				<dl class="gesecond-form-definition-A01">
				<dt class="gesecond-form-data-title-A031">（フリガナ）</dt>
				<dd class="gesecond-form-data-contents">
				<div class="gesecond-data-field-group">
				<div class="gesecond-data-field gesecond-width-350">
				<!-- Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/22 Start -->
				<!-- 法人の場合 -->
				<logic:equal name="CommonForm" property="mousikomi.applicantcls" value="3">
					<span class="gesecond-form-data"><bean:write name="CommonForm" property="mousikomi.municipalityKanaNm" /></span>
				</logic:equal>
				<!-- 個人の場合 -->
				<logic:notEqual name="CommonForm" property="mousikomi.applicantcls" value="3">
					<span class="gesecond-form-data"><bean:write name="CommonForm" property="mousikomi.syakukinmuAddressKana" />　<bean:write name="CommonForm" property="mousikomi.syakukinmuAddressKanaIka" /></span>
				</logic:notEqual>
				<!-- Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/22 End -->
				</div>
				</div>
				</dd>
				</dl>
				</div>
			</li>
			
			</ul>
		
		<!-- / .gesecond-basic-panel-A01-content-inner --></div>
		<!-- / .gesecond-basic-panel-A01-content --></div>
		<!-- / .gesecond-basic-panel-A01 --></div>


		<header class="gesecond-heading-lvl02">
		<h2>物件情報</h2>
		</header>
		<div class="gesecond-basic-panel-A01">
		<div class="gesecond-basic-panel-A01-content">
		<div class="gesecond-basic-panel-A01-content-inner">
		<ul class="gesecond-form-data-list-A02 gesecond-form-data-title-133 gesecond-housing-info-unit">
		<!-- 物件 -->
			<logic:iterate id="item" name="CommonForm" property="mousikomi.bukkenList" indexId="index">
			<logic:present name="item">
				<bean:define id="bukkenIndex">mousikomi.bukkenList[<%=index%>]</bean:define>
				<input type="hidden" id="hiddenPrice" name='<%=bukkenIndex%>.price' value='<bean:write name="item" property="price"/>'/>
				<input type="hidden" id="hiddenhHinKbn" name='<%=bukkenIndex%>.hinKbn' value='<bean:write name="item" property="hinKbn"/>'/>
				<input type="hidden" id="hiddenhHinKbnNm" name='<%=bukkenIndex%>.hinKbnNm' value='<bean:write name="item" property="hinKbnNm"/>'/>
				<input type="hidden" id="hiddenHinCd" name='<%=bukkenIndex%>.hinCd' value='<bean:write name="item" property="hinCd"/>'/>
				<input type="hidden" id="hiddenHinNm" name='<%=bukkenIndex%>.hinNm' value='<bean:write name="item" property="hinNm"/>'/>
				<input type="hidden" id="freeInputText" name='<%=bukkenIndex%>.freeInput' value='<bean:write name="item" property="freeInput"/>'/>
				<input type="hidden" name='<%=bukkenIndex%>.mousikomiSumiHinKbn' value='<bean:write name="item" property="mousikomiSumiHinKbn"/>'/>
				<input type="hidden" name='<%=bukkenIndex%>.mousikomiSumiHinCd' value='<bean:write name="item" property="mousikomiSumiHinCd"/>'/>
				<input type="hidden" name='<%=bukkenIndex%>.mousikomiSumiHinNm' value='<bean:write name="item" property="mousikomiSumiHinNm"/>'/>

				<input type="hidden" id="makerNmText" name='<%=bukkenIndex%>.makerNm' value='<bean:write name="item" property="makerNm"/>'/>
				<input type="hidden" id="kataText" name='<%=bukkenIndex%>.kata' value='<bean:write name="item" property="kata"/>'/>
				<input type="hidden" id="manufacturingNoText" name='<%=bukkenIndex%>.manufacturingNo' value='<bean:write name="item" property="manufacturingNo"/>'/>
				<input type="hidden" id="hinNumText" name='<%=bukkenIndex%>.hinNum' value='<bean:write name="item" property="hinNum"/>'/>
				<input type="hidden" id="hiddenSechiKbn" name='<%=bukkenIndex%>.sechiKbn' value='<bean:write name="item" property="sechiKbn"/>'/>
				<input type="hidden" id="hiddenSechiKbnNm" name='<%=bukkenIndex%>.sechiKbnNm' value='<bean:write name="item" property="sechiKbnNm"/>'/>
				<input type="hidden" name='<%=bukkenIndex%>.sechishikucd' value='<bean:write name="item" property="sechishikucd"/>'/>
				<input type="hidden" id="sechizipNo1Text" name='<%=bukkenIndex%>.sechizipNo1' value='<bean:write name="item" property="sechizipNo1"/>'/>
				<input type="hidden" id="sechizipNo2Text" name='<%=bukkenIndex%>.sechizipNo2' value='<bean:write name="item" property="sechizipNo2"/>'/>
				<input type="hidden" name='<%=bukkenIndex%>.sechizipNo' value='<bean:write name="item" property="sechizipNo"/>'/>
				<input type="hidden" name='<%=bukkenIndex%>.sechiJuShoKanji' value='<bean:write name="item" property="sechiJuShoKanji"/>'/>
				<input type="hidden" id="sechiJuShoDetailText" name='<%=bukkenIndex%>.sechiJuShoDetail' value='<bean:write name="item" property="sechiJuShoDetail"/>'/>
			<li>
				<dl class="gesecond-form-definition-A01">
				<dt class="gesecond-form-data-title">商品区分</dt>
				<dd class="gesecond-form-data-contents">
				<span class="gesecond-form-data"><bean:write name="item" property="hinKbnNm"/>&nbsp;</span>
				</dd>
				</dl>
			</li>
			<li>
				<dl class="gesecond-form-definition-A01">
				<dt class="gesecond-form-data-title">商品名</dt>
				<dd class="gesecond-form-data-contents">
				<span class="gesecond-form-data">
					<logic:equal name="item" property="hinKbn" value="<%=SystemConstant.STRMSG_HINKBN_07 %>">
						<logic:equal name="item" property="hinCd" value="<%=SystemConstant.STRMSG_HINNAM1CMB_OTHER %>">
							<bean:write name="item" property="freeInput"/>
						</logic:equal>
						<logic:notEqual name="item" property="hinCd" value="<%=SystemConstant.STRMSG_HINNAM1CMB_OTHER %>">
							<bean:write name="item" property="hinNm"/>
						</logic:notEqual>
					</logic:equal>
					<logic:notEqual name="item" property="hinKbn" value="<%=SystemConstant.STRMSG_HINKBN_07 %>">
						<bean:write name="item" property="hinNm"/>
					</logic:notEqual>
				</span>
				</dd>
				</dl>
			</li>
			<li>
			<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
			<dt class="gesecond-form-data-title">メーカー[任意]</dt>
			<dd class="gesecond-form-data-contents">
			<span class="gesecond-form-data"><bean:write name="item" property="makerNm"/>&nbsp;</span>
			</dd>
			</dl>
			</li>
			<li>
				<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
				<dt class="gesecond-form-data-title">型式[任意]</dt>
				<dd class="gesecond-form-data-contents">
				<span class="gesecond-form-data"><bean:write name="item" property="kata"/>&nbsp;</span>
				</dd>
				</dl>
			</li>
			<li >
				<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
				<dt class="gesecond-form-data-title">製造番号[任意]</dt>
				<dd class="gesecond-form-data-contents">
				<span class="gesecond-form-data"><bean:write name="item" property="manufacturingNo"/>&nbsp;</span>
				</dd>
				</dl>
			</li>
			<li >
				<dl class="gesecond-form-definition-A01">
				<dt class="gesecond-form-data-title">数量</dt>
				<dd class="gesecond-form-data-contents">
				<span class="gesecond-form-data"><bean:write name="item" property="hinNum"/>&nbsp;</span>
				</dd>
				</dl>
			</li>
			<bean:define id="bottomCss">
				<logic:equal name="item" property="sechiKbn" value="">
					gesecond-full-length1
				</logic:equal>
				<logic:equal name="item" property="sechiKbn" value="<%=SystemConstant.STRMSG_SECHIJUSHO_SAME %>">
					gesecond-full-length1
				</logic:equal>
				<logic:equal name="item" property="sechiKbn" value="<%=SystemConstant.STRMSG_SECHIJUSHO_DIFF %>">
					gesecond-full-length
				</logic:equal>
				<!-- Add by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/08/26 Start -->
				<logic:equal name="item" property="sechiKbn" value="<%=SystemConstant.STRMSG_SECHIJUSHO_JIEYI %>">
					gesecond-full-length1
				</logic:equal>
				<!-- Add by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/08/26 End -->
			</bean:define>
			<li class="<%=bottomCss %>">
				<dl class="gesecond-form-definition-A01">
				<dt class="gesecond-form-data-title">設置場所</dt>
				<dd class="gesecond-form-data-contents">
				<span class="gesecond-form-data"><bean:write name="item" property="sechiKbnNm"/>&nbsp;</span>
				</dd>
				</dl>
			</li>
			<logic:equal name="item" property="sechiKbn" value="<%=SystemConstant.STRMSG_SECHIJUSHO_DIFF %>">
				<li class="gesecond-full-length">
				<dl class="gesecond-form-definition-A01">
				<dt class="gesecond-form-data-title">郵便番号</dt>
				<dd class="gesecond-form-data-contents">
				<span class="gesecond-form-data">
					<bean:write name="item" property="sechizipNo1"/>-<bean:write name="item" property="sechizipNo2"/>
				</span>
				</dd>
				</dl>
				</li>
				
				<li class="gesecond-full-length1">
				<dl class="gesecond-form-definition-A01">
				<dt class="gesecond-form-data-title">住所</dt>
				<dd class="gesecond-form-data-contents">
					<div class="gesecond-data-field-group">
						<div class="gesecond-data-field gesecond-width-310">
						<span class="gesecond-form-data">
						<bean:write name="item" property="sechiJuShoKanji"/> <bean:write name="item" property="sechiJuShoDetail"/>
						</span>
						<!-- / .gesecond-data-field --></div>
					<!-- / .gesecond-data-field-group --></div>
				</dd>
				</dl>
				</li>
			</logic:equal>
			</logic:present>
			</logic:iterate>
			<html:hidden name="CommonForm" property="mousikomi.ketTak" />
			<html:hidden name="CommonForm" property="mousikomi.knTak" />
			<html:hidden name="CommonForm" property="mousikomi.leaseKikan" />
			<html:hidden name="CommonForm" property="mousikomi.collecttimes" />
			<html:hidden name="CommonForm" property="mousikomi.deductBalance" />
			
			<logic:equal name="CommonForm" property="mousikomi.styleno" value="<%=SystemConstant.STYLENO_LEASE %>">
				<li class="gesecond-form-definition-A01">
				<dl class="gesecond-form-definition-A01">
				<dt class="gesecond-form-data-title">月額リース料</dt>
				<dd class="gesecond-form-data-contents">
				<span class="gesecond-form-data">
				<logic:notEqual name="CommonForm" property="mousikomi.ketTak" value="0">			
					<span class='moneySapn'><bean:write name="CommonForm" property="mousikomi.ketTak"/></span>					
					円（税抜）
				</logic:notEqual>
				</span>
				</dd>
				</dl>
				</li>
				
				<li class="gesecond-form-definition-A01">
				<dl class="gesecond-form-definition-A01">
				<dt class="gesecond-form-data-title">物件価格合計</dt>
				<dd class="gesecond-form-data-contents">
				<span class="gesecond-form-data">
					<logic:equal name="CommonForm" property="mousikomi.ketTak" value="0">
						<logic:notEqual name="CommonForm" property="mousikomi.knTak" value="0">				
							<span class='moneySapn'><bean:write name="CommonForm" property="mousikomi.knTak"/></span>
							円（税抜）
						</logic:notEqual>
					</logic:equal>	
				</span>
				</dd>
				</dl>
				</li>
				<!-- Mod By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/29 -->
				<li class="gesecond-full-length1">
					<dl class="gesecond-form-definition-A01">
					<dt class="gesecond-form-data-title">リース期間</dt>
					<dd class="gesecond-form-data-contents">
					<span class="gesecond-form-data"><bean:write name="CommonForm" property="mousikomi.leaseKikan"/>ヶ月</span>
					</dd>
					</dl>
				</li>
			</logic:equal>
			<logic:equal name="CommonForm" property="mousikomi.styleno" value="<%=SystemConstant.STYLENO_lOAN %>">
				<!-- Mod By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/06/02 -->
				<li class="gesecond-full-length">
				<dl class="gesecond-form-definition-A01">
				<dt class="gesecond-form-data-title">支払回数</dt>
				<dd class="gesecond-form-data-contents">
				<span class="gesecond-form-data"><bean:write name="CommonForm" property="mousikomi.collecttimes"/>回</span>
				</dd>
				</dl>
				</li>
				<!-- Mod By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/06/02 -->
				<li class="gesecond-full-length1">
				<dl class="gesecond-form-definition-A01">
				<dt class="gesecond-form-data-title">物件価格合計</dt>
				<dd class="gesecond-form-data-contents">
				<span class="gesecond-form-data">
				<logic:notEmpty name="CommonForm" property="mousikomi.deductBalance">
					<logic:notEqual name="CommonForm" property="mousikomi.deductBalance" value="0">
						<span class='moneySapn'><bean:write name="CommonForm" property="mousikomi.deductBalance"/></span>
						円（税込み）
					</logic:notEqual>
				</logic:notEmpty>
				</span>
				</dd>
				</dl>
				</li>
			</logic:equal>
			<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/29 Start-->
			<li class="gesecond-full-length1">
				<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
					<dt class="gesecond-form-data-title">納品予定日[任意]</dt>
					<dd class="gesecond-form-data-contents">
						<span class="gesecond-form-data"><bean:write name="CommonForm" property="mousikomi.nouDt"/></span>
					</dd>
				</dl>
			</li>
			<li class="gesecond-full-length">
				<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
						<dt class="gesecond-form-data-title">コメント[任意]</dt>
						<dd class="gesecond-form-data-contents">
							<span class="gesecond-form-data"><bean:write name="CommonForm" property="mousikomi.busCmt"/></span>
						</dd>
				</dl>
			</li>
			<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/29 End-->
		</ul>
		<!-- / .gesecond-basic-panel-A01-content-inner --></div>
		<!-- / .gesecond-basic-panel-A01-content --></div>
	<!-- / .gesecond-basic-panel-A01 --></div>

	<div class="gesecond-form-footer-A01">
	<logic:equal name="CommonForm" property="mode" value="CHK">
		<div class="gesecond-form-footer-left">
			<input type="button" class="geEventCommon" id='cancelButton' style="color:#D3D3D3;" value="戻る"  />
		</div><!-- / .gesecond-form-footer-left -->
	
		<div class="gesecond-form-footer-right">
			<input type="button" id='updateButton' value="変更依頼"/>
		</div><!-- / .gesecond-form-footer-right -->
	</logic:equal>
	<logic:equal name="CommonForm" property="mode" value="REF">
		<%if ("1".equals(SanyoAgent)) { %>
			<div class="gesecond-form-footer-left">
				<input type="button" value="戻る" id='goBackButton' style="color:#D3D3D3;"/>
			</div><!-- / .gesecond-form-footer-left -->
		<%} else {%>
			<div class="gesecond-form-footer-left1">
				<input type="button" value="戻る" id='goBackButton' style="color:#D3D3D3;"/>
			</div><!-- / .gesecond-form-footer-left -->
		<%} %>
		
		<logic:equal name="CommonForm" property="enableOutput" value="1">
		<%if ("1".equals(SanyoAgent)) { %>
			<div class="gesecond-form-footer-right">
				<input type="button" value="契約書出力" id="outPutButton"/>
			</div><!-- / .gesecond-form-footer-center -->
		<%} else {%>
			<div class="gesecond-form-footer-center1">
				<input type="button" value="契約書出力" id="outPutButton"/>
			</div><!-- / .gesecond-form-footer-center -->
		<%} %>
		</logic:equal>
		<logic:equal name="CommonForm" property="enableOutput" value="0">
		<%if ("1".equals(SanyoAgent)) { %>
			<div class="gesecond-form-footer-right-gray">
				<input type="button" value="契約書出力" />
			</div><!-- / .gesecond-form-footer-center -->
		<%} else {%>
			<div class="gesecond-form-footer-center-gray">
				<input type="button" value="契約書出力" />
			</div><!-- / .gesecond-form-footer-center -->
		<%} %>
		</logic:equal>
		
		<logic:equal name="CommonForm" property="enableUpdate" value="1">
			<div class="gesecond-form-footer-right1">
				<input type="button" value="変更" id='goUpdateButton'/>
			</div><!-- / .gesecond-form-footer-right -->
		</logic:equal>
		<logic:equal name="CommonForm" property="enableUpdate" value="0">
			<div class="gesecond-form-footer-right-gray">
				<input type="button" value="変更"/>
			</div><!-- / .gesecond-form-footer-right -->
		</logic:equal>		
	</logic:equal>
	<!--Add By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 Start -->
	<logic:equal name="CommonForm" property="mode" value="ITOclick">
		<logic:equal name="CommonForm" property="enableOutput" value="1">
			<div class="gesecond-form-footer-center">
				<input type="button" value="契約書出力" id="outPutButton"/>
			</div><!-- / .gesecond-form-footer-center -->
		</logic:equal>
		<logic:equal name="CommonForm" property="enableOutput" value="0">
			<div class="gesecond-form-footer-center-gray">
				<input type="button" value="契約書出力" />
			</div><!-- / .gesecond-form-footer-center -->
		</logic:equal>
	</logic:equal>
	<!--Add By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 End -->
	</div><!-- / .gesecond-form-footer-A01 -->
	
	<logic:notEmpty name="CommonForm" property="checkMessage">
	<bean:define id="checkMessage" name="CommonForm" property="checkMessage"/>
		<script language="JavaScript">
			$(function(){
				alert('<%=checkMessage%>');
			});
		</script>
	</logic:notEmpty>

</html:form>
<!-- /gesecond-structure-content --></div>
<!-- /gesecond-structure --></div>
<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->

<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
<!--Mod By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 Start -->
<logic:notEqual name="CommonForm" property="mode" value="ITOclick">
	<jsp:include page="IncludeFooterNew.jsp"></jsp:include>
</logic:notEqual>
<!--Mod By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 End -->
</body>
</html>