<%
//Classification: GE Confidential
/**
*
* File Name: A034.jsp (オプション情報)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/10/15		Jiangmq			新規作成
*	2.0		2013/07/02		Jiangmq			S0140019　PDF出力画面の固定文言変更
*	3.0		2014/04/02		Jiangmq			GEA3-SECOND No.30:最終引落日の選択が既契約の最終支払日を超えても選択できてしまう。最終支払日を超えた引落日の選択はできないようにした方が良いと思われます
*	3.0		2014/06/11		SunJiaYang		S0140034　デジ契約、約款テキスト対応
*	5.0		2014/07/22		SunJiaYang		GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ）
*   6.0		2014/07/29		SunJiaYang		GEA3_SECOND No.26:ローンDC＆個人事業主DC
*	7.0		2015/01/06		SunJiaYang		ITO案件管理画面→SECONDの契約書出力画面遷移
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
<!-- 	<title>オプション情報 | SMFLキャピタル SECOND PLUS</title> -->
	<title>オプション情報 | 三井住友ファイナンス＆リース SECOND PLUS</title>
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
	
	<link rel="stylesheet" href="css/base.structure.css">
	<link rel="stylesheet" href="css/base.component.css">
	<link rel="stylesheet" href="css/mod_parts.css">
	<!--解約情報を追加 2013/12/14 by JiangHaoRan Start-->
	<link rel="stylesheet" href="css/gesecond-add.css">
	<!--解約情報を追加 2013/12/14 by JiangHaoRan End-->
	<!--[if IE]>
	<link rel="stylesheet" href="css/ie.css">
	<![endif]-->

	<script src="js/tracking.js"></script>
	<script src="js/jquery-1.7.2.min.js"></script>
	
	<script src="js/jquery.ah-placeholder.js"></script>
	
	<script src="js/ui.js"></script>
	<script language="JavaScript" src="js/A034.js"></script>
	<script language="JavaScript" src="js/CommonFunction.js"></script>
	<!--[if lt IE 9]>
	<script src="js/html5.js"></script>
	<![endif]-->
	
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->
<!-- Add By SunJiaYang For S0140034 デジ契約、約款テキスト対応 2014/06/12 Start-->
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
	
		setInterval(vague_blue,1000); //文言を点滅表示します
	} );
	
	function vague_blue() {
		$('#caution').attr("COLOR","#12A1F4");
		setTimeout(vague_red,500);
	}
	
	function vague_red() {
		$('#caution').attr("COLOR","RED");
	}
	
	</SCRIPT>
<!-- Add By SunJiaYang For S0140034 デジ契約、約款テキスト対応 2014/06/12 End-->
</head>

<!--解約情報を追加 2013/12/14 by JiangHaoRan Start-->
<body id="gesecond-lease-application-01">
	<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
	<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
	<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
	<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
	<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
	<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
	<!--Add By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 Start -->
	<% 
	String mode = "";
	if (request.getSession().getAttribute("mode") != null) {
		mode = (String)request.getSession().getAttribute("mode");
	}
	%>
	<!--Add By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 End -->
<div id="mainpage" style="display: block;">
<!--解約情報を追加 2013/12/14 by JiangHaoRan End-->
<!--Mod By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 Start -->
<%if(!"ITOclick".equals(mode)) {%>
	<jsp:include page="IncludeHeaderNew.jsp"></jsp:include>
<%}%>
<!--Mod By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 End -->
	<!-- [[[ GESECOND-MAIN-AREA ]]] -->
	<div id="gesecond-main-area" class="gesecond-structure">
		<div class="gesecond-structure-content">
		<html:form action="/KeiyakuSyoPdfOutPut.do" styleId="A034Form">
			<bean:define id="CommonForm" name="A031Form" />
			<html:hidden name="CommonForm" property="mode" styleId="mode"/>
			<!--解約情報を追加 2013/12/14 by JiangHaoRan Start-->
			<html:hidden name="CommonForm" property="mousikomi.applicantKanaNm" />
			<html:hidden name="CommonForm" property="mousikomi.kaiyakuFlg" />
			<html:hidden name="CommonForm" property="kaiyakuChkFlg" />
			<html:hidden name="CommonForm" property="mousikomi.noMoneyFlg" />
			<!--解約情報を追加 2013/12/14 by JiangHaoRan End-->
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
			<html:hidden name="CommonForm" property="mousikomi.gu_moushikananam" />
			<html:hidden name="CommonForm" property="mousikomi.aplAmt" />
			
			<!--解約情報を追加 2013/12/14 by JiangHaoRan Start-->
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
			<html:hidden name="CommonForm" property="mousikomi.gu_ankkeino1" />
			<html:hidden name="CommonForm" property="hikiOtoshimonth01" />
			<html:hidden name="CommonForm" property="hikiOtoshimonth02" />
			<html:hidden name="CommonForm" property="month1" />
			<html:hidden name="CommonForm" property="month2" />
			<html:hidden name="CommonForm" property="mousikomi.applicantKanjiNm" />
			
			<!--修正必要-->
			<html:hidden name="CommonForm" property="gu_allfees" value="0"/>
			<html:hidden name="CommonForm" property="gu_kintax" value="0"/>
			<html:hidden name="CommonForm" property="gu_kaiyakukin" value="0"/>
			<!--解約情報を追加 2013/12/14 by JiangHaoRan End-->
			<!-- ADD 2014/04/02 Jiangmq For GEA3-SECOND No.30 -->
			<html:hidden name="CommonForm" property="optionDelValue" styleId="optionDelValue"/>
			
			<!-- 20160523 add by shanyi for セコムグループ EM特約デジ契対応 start-->
			<html:hidden name="CommonForm" property="showSecomEmFlg" />
			<html:hidden name="CommonForm" property="mousikomi.secomEmFlg" />
			<!-- 20160523 add by shanyi for セコムグループ EM特約デジ契対応 end-->
			<!-- 契約書出力用hidden項目 End -->
			<div id="gesecond-main-area-header">
				<header id="gesecond-heading-lvl01">
					<h1><img src="images/contract_ttl_03.PNG" alt="オプション情報" /></h1>
				</header>
			</div><!-- / #gesecond-main-area-header -->
		
			<header class="gesecond-heading-lvl02">
				<h2>契約書出力オプション情報入力</h2>
			</header>
			<!--解約情報を追加 2013/12/14 by JiangHaoRan Start-->
			<div class="gesecond-basic-panel-A01">
			<div class="gesecond-basic-panel-A01-content">
			<div class="gesecond-basic-panel-A01-content-inner">
			<!--解約情報を追加 2013/12/14 by JiangHaoRan End-->
			<ul class="gesecond-form-data-list-A01">
			<!-- Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/22 Start -->
			<!-- 法人の場合 -->
			<logic:equal name="CommonForm" property="mousikomi.applicantcls" value="3">
				<li>
				<dl class="gesecond-form-definition-A01">
				<dt class="gesecond-form-data-title" style="width: 150px;">契約法人名</dt>
				<dd class="gesecond-form-data-contents">
				<span class="gesecond-form-data" style="width:420px">
				<bean:write name="CommonForm" property="mousikomi.applicantKanjiNm" />
				</span>
				</dd>
				</dl>
				</li>
				<li>
				<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
				<dt class="gesecond-form-data-title" style="width: 150px;">役職名[任意]</dt>
				<dd class="gesecond-form-data-contents">
				<span class="gesecond-form-data"><html:text name="CommonForm" property="mousikomi.yakusyokuKana" styleClass="gesecond-text validate" size="30"  maxlength="10" styleId="yakusyokuKana" ></html:text></span>
				</dd>
				</dl>
				</li>
				
				<li>
				<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
				<dt class="gesecond-form-data-title" style="width: 150px;">代表者名[任意]</dt>
				<dd class="gesecond-form-data-contents">
				<span class="gesecond-form-data"><html:text name="CommonForm" property="mousikomi.yakusyokuKanzi" styleClass="gesecond-text validate" size="30"  maxlength="9" styleId="yakusyokuKanzi" ></html:text></span>
				</dd>
				</dl>
				</li>
			</logic:equal>
			<!-- 個人の場合 -->
			<logic:notEqual name="CommonForm" property="mousikomi.applicantcls" value="3">
				<li>
				<dl class="gesecond-form-definition-A01">
				<dt class="gesecond-form-data-title" style="width: 150px;">契約者名</dt>
				<dd class="gesecond-form-data-contents">
				<span class="gesecond-form-data" style="width:420px">
				<bean:write name="CommonForm" property="mousikomi.syakukinmuKanzi" />
				</span>
				</dd>
				</dl>
				</li>
			</logic:notEqual>
			<!-- Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/22 End -->
			<li>
			<dl class="gesecond-form-definition-A01 gesecond-multiColumn">
			<dt class="gesecond-form-data-title" style="width: 150px;">契約者控え出力</dt>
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
			<!--解約情報を追加 2013/12/14 by JiangHaoRan Start-->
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
					<input type="radio" class="gesecond-radio" name="radioNeedGradeup" value="radioNeedGradeup" id="radioNeedGradeupY" style="opacity: 0;" onclick="showKaikei(this.checked)" checked="checked">
					<span class="gesecond-outer"><span class="gesecond-inner gesecond-chara2">必要</span></span></label>
					<!-- / .gesecond-ui-corner-left --></div>
				    <div class="gesecond-ui-corner-right googleEventBtn-left6" style="height:65px;">
				    <label for="radioNeedGradeupN">
					<input type="radio" class="gesecond-radio" name="radioNeedGradeup" value="radioNeedGradeup" id="radioNeedGradeupN" style="opacity: 0;" onclick="showKaikei(false)">
					<span class="gesecond-outer"><span class="gesecond-inner gesecond-chara2">不要</span></span></label>
					<!-- / .gesecond-ui-corner-right --></div>
				</logic:equal>
				<logic:notEqual name="CommonForm" property="mode" value="KAIYAKU">
					<div class="gesecond-ui-corner-left googleEventBtn-left5" style="height:65px;">
				    <label for="radioNeedGradeupY">
					<input type="radio" class="gesecond-radio" name="radioNeedGradeup" value="radioNeedGradeup" id="radioNeedGradeupY" style="opacity: 0;" onclick="showKaikei(this.checked)">
					<span class="gesecond-outer"><span class="gesecond-inner gesecond-chara2">必要</span></span></label>
					<!-- / .gesecond-ui-corner-left --></div>
				    <div class="gesecond-ui-corner-right googleEventBtn-left6" style="height:65px;">
				    <label for="radioNeedGradeupN" class="gesecond-checked">
					<input type="radio" class="gesecond-radio" name="radioNeedGradeup" value="radioNeedGradeup" id="radioNeedGradeupN" style="opacity: 0;" onclick="showKaikei(false)" checked="checked" >
					<span class="gesecond-outer"><span class="gesecond-inner gesecond-chara2">不要</span></span></label>
					<!-- / .gesecond-ui-corner-right --></div>
				</logic:notEqual>
				<!-- / .gesecond-radio-group --></div>
				<logic:equal name="A031Form" property="mode" value="KAIYAKU">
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
				</div>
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
			<!-- ADD 2014/04/02 Jiangmq For GEA3-SECOND No.30 Start -->
			<html:hidden name="item" property="ankkanym_DB" styleId="ankkanym_DB"/>
			<html:hidden name="item" property="ankShihabi" styleId="ankShihabi"/>
			<!-- ADD 2014/04/02 Jiangmq For GEA3-SECOND No.30 End -->
			<header class="gesecond-heading-lvl02" id="kaiyaku_header">
			<h2>契約情報詳細</h2>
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
																<html:hidden name="item" property="numGetgak"/>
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
																<tr>
																	<th class="gesecond-address">ステータス</th>
																	<td colspan="5" class="gesecond-address"><bean:write name="itemSub" property="anksts_b" /></td>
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
				<div class="gesecond-form-footer-left1" style="width: 270px; margin-left: 205px;">
					<input value="戻る" id="goBackButton" class="googleEventBtn" style="color:#D3D3D3;" type="button">
				</div><!-- / .gesecond-form-footer-left -->
				<!-- MOD 2013/07/02 Jiangmq S0140019　PDF出力画面の固定文言変更 Start -->
				<div class="gesecond-form-footer-right1"  style="width: 340px;">
					<input type="button" value="PDF出力" id="printButton" onclick="printKeiyakusyo();"/></BR></BR></BR>
					<!-- Mod by sunjiayang for UATで応急対応 2014/08/05 Start -->
					<font color="red" style='font-size:11px;float:left;text-align:left;'>※プリンター出力の際には、A4用紙に片面印刷にてお願いします。</font><br/>
					<!-- Mod by sunjiayang for UATで応急対応 2014/08/05 End -->
					<font style="font-size:11px;float:left;margin-top:7px;">デジタルプリント契約書をダウンロードするまでに数十秒かかる場</font><br>
  					<font style="font-size:11px;float:left;margin-top:7px;">合があります。何卒ご容赦ください。</font><br/>
  					<!-- Add by sunjiayang for S0140034　デジ契約、約款テキスト対応 2014/06/11 Start -->
  					<font color="red" style="font-size:11px;float:left;margin-top:7px;text-align:left;width:600px;" id="caution">※契約書が印字されましたら、文字の欠落などがないかを必ずご確認下さい。</font>
  					<!-- Add by sunjiayang for S0140034　デジ契約、約款テキスト対応 2014/06/11 End -->
				</div><!-- / .gesecond-form-footer-right -->
				<!-- MOD 2013/07/02 Jiangmq S0140019　PDF出力画面の固定文言変更 End -->
			</div><!-- / .gesecond-form-footer-A01 -->
		</html:form>
		</div><!-- /gesecond-structure-content -->
	</div><!-- / #gesecond-main-area .gesecond-structure -->
	<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->

	<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
	<!--Mod By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 Start -->
	<%if(!"ITOclick".equals(mode)) {%>
	<jsp:include page="IncludeFooterNew.jsp"></jsp:include>
	<%} %>
	<!--Mod By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 End -->
</div>
<script type="text/javascript">
	document.onreadystatechange = function(){
		if (document.readyState=="interactive") {
			$('#mainpage').css({'display':'none'});
			$('#kaiyakuArea').css({'display':'none'});
		}
		if(document.readyState=="complete") {
	        $('#mainpage').css({'display':'block'});
	        $('#kaiyakuArea').css({'display':'none'});
        }
	};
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
		$('#kaiyakuArea').css({'display':'block'});
	}
	function resetKeiyakuArea(){
		$('#mainpage').css({'display':'block'});
		$('#kaiyakuArea').css({'display':'none'});
	}
	function removeRoading(){
		$("#loading-wrapper").remove();
	}
</script>
<div id="kaiyakuArea" style="display: none; width:100%; height: 800px;">
<%
//userAgentをセッションにセットする。
String ipad = "";
if(request.getHeader("user-agent").indexOf("iPad")>=0){
	ipad = "ipad";
}
request.getSession().setAttribute("userAgent",ipad);
String userAgent = session.getAttribute("userAgent") == null ? "" : (String)session.getAttribute("userAgent");
if ("ipad".equals(userAgent)) {
%>
<iframe id="kaiyakuAreaFrame" name="kaiyakuAreaFrame" src="" frameborder="0" width="100%" height="100%" scrolling="no">
</iframe>
<%} %>
</div>
</body>
</html>