<%
//Classification: GE Confidential
/**
 *
 * File Name: Shiten.jsp (支店/営業所検索子画面)
 *　　　　 
 * Created: 2013/6/6
 * Original Author: SunJiaYang(DHC)
 *
 * Classification: GE Confidential
 * 
 *　Version      When            Who            Why
 *-----------------------------------------------------------
 *	1.0		2013/6/6		SunJiaYang		新規作成
 *	2.0		2015/1/8		SunJiaYang		SECOND 本店集計 課題対応
 **/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ page import="jp.co.gesc.base.constant.SystemConstant"%>
<%@ page import="jp.co.gesc.base.constant.SystemConstantMessage;"%>
<%@ page errorPage="/WEB-INF/jsp/GlobalError.jsp"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>

<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="Windows-31J" http-equiv="X-UA-Compatible"
	content="IE=EmulateIE8">
<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- <title>支店/営業所検索 | SMFLキャピタル SECOND PLUS</title> -->
<title>支店/営業所検索 | 三井住友ファイナンス＆リース SECOND PLUS</title>
<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->

<link rel="stylesheet" href="css/base.structure.css">
<link rel="stylesheet" href="css/base.component.css">
<link rel="stylesheet" href="css/mod_parts.css">
<!--[if IE]>
<link rel="stylesheet" href="css/ie.css">
<![endif]-->
<script src="js/tracking.js"></script>
<script src="js/jquery-1.7.2.min.js"></script>
<script src="js/jquery.ah-placeholder.js"></script>
<script src="js/ui.js"></script>
<script src="js/Shiten.js"></script>
<!--[if lt IE 9]>
<script src="js/html5.js"></script>
<![endif]-->

	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->
</head>
<% 
String onload = (String)request.getAttribute("ONLOAD");
String countFlg = (String)request.getAttribute("countFlg");
onload += ";window.doChange();";
String userAgent = session.getAttribute("userAgent") == null ? "" : (String)session.getAttribute("userAgent");

if ("ipad".equals(userAgent)) {
	if (!"".equals(countFlg)) {
		//検索結果が一件以外の場合
		onload += ";window.parent.setJushoArea();";
	}
}
%>
<SCRIPT LANGUAGE="JavaScript"> 
	function doChange() {
		<%if("".equals(countFlg) || countFlg == null){%>	
			$('#web-application-07 .gesecond-form-footer-A01').css("padding-top","17px");
		<%}else{%>
			$('#web-application-07 .gesecond-form-footer-A01').css("padding-top","3px");
		<%}%>
	}
	
	//Add By SunJiaYang For 本店集計の修正 2014/12/12 Start
	function searchShitenOnchange () {
		document.forms["ShitenForm"].elements["a006VO.ankStrcd"].value="";
	}
	//Add By SunJiaYang For 本店集計の修正 2014/12/12 End	
</SCRIPT>
<body id="web-application-07"  onload='<%=onload %>'>
	<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
	<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
	<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
	<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
	<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
	<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->

<html:form action="/Shiten.do" styleId="ShitenForm">
	<bean:define id="CommonForm" name="ShitenForm" />
	<html:hidden name="CommonForm" property="mode"/>
	<bean:define name="CommonForm" property="maxRows" id="maxRows"/>
	<bean:define name="CommonForm" property="pageCountNum" id="pageCountNum"/>
	<jsp:include page="IncludeHeaderNew3.jsp"></jsp:include>
	<div id="gesecond-main-area" class="gesecond-structure">
	<div class="gesecond-structure-content">
		<div id="gesecond-main-area-header">
			<header id="gesecond-heading-lvl01">
			<h1><span class="gesecond-simple-ttl"><img src="images/shitenName_search_ttl_01.png" alt="支店/営業所検索" /></span></h1>
			</header>
		</div>
		<header class="gesecond-heading-lvl02">
			<jsp:include page="showErrorMessage.jsp"></jsp:include>
		</header>
		
		<div class="gesecond-basic-panel-A02">
		<div class="gesecond-basic-panel-A02-content">
		<div class="gesecond-basic-panel-A02-content-inner">
		<div class="gesecond-action-block-A01 gesecond-search-block-A01">
			<div style="width: 687px;float: left;">
				<ul class="gesecond-form-data-list-A02">
					<li class="gesecond-full-length">
						<dl class="gesecond-form-definition-A02">
							<dt class='gesecond-form-data-title'>
								<label for="contractorNameVal">支店/営業所名</label>
							</dt>
							<dd class="gesecond-form-data-contents">
								<html:text styleClass="gesecond-ime-mode-on gesecond-text gesecond-input-193" name="CommonForm" property="a006VO.searchShiten" maxlength="35" style="width:340px;" styleClass="gesecond-text gesecond-input-70" styleId="searchShiten" onchange="searchShitenOnchange();"/>
							</dd>
						</dl>
					</li>
				</ul>
			</div>
			<div style="float: right;padding-top: 5px;">
			<span class="gesecond-button-wrapper gesecond-button-width-142">
				<input id="shitensearch" class="gesecond-button googleEventBtn" type="button" value="検索">
			</span>
			</div>
		<!-- /gesecond-action-block-A01 gesecond-search-block-A01 --></div>
		<!-- /gesecond-basic-panel-A02-content-inner --></div>
		<!-- /gesecond-basic-panel-A02-content --></div>
		<!-- /gesecond-basic-panel-A02 --></div>
	<bean:define id="SearchCommonForm" name="ShitenForm" /> 
	<bean:define id="searchTask" type="java.lang.String" value="/Shiten.do" />
	<bean:define id="pageNum" name="SearchCommonForm" property="page" type="String" />
	<bean:define id="maxRows" name="SearchCommonForm" property="maxRows" type="Integer" /> 
	<logic:present name="SearchCommonForm" property="mode">
	<logic:notEqual name="SearchCommonForm" property="itemsCount" value="0">
	<bean:define id="minPageNum" name="SearchCommonForm" property="minPageNum" type="String" />
	<bean:define id="maxPageNum" name="SearchCommonForm" property="maxPageNum" type="String" />
			<div class="gesecond-search-result-nav-area-A01">
			<div class="gesecond-select-action-area-A01">
			<dl class="gesecond-form-definition-A01">
				<dt class="gesecond-form-data-title gesecond-normal">
					<label for="selectSearchResults">検索結果 <span> 
					<bean:write name="SearchCommonForm" property="itemsCount" /> </span>件 </label>
				</dt>
				<dd class="gesecond-form-data-contents">
				<html:select styleClass="searchShitenChange gesecond-select gesecond-select-89" property="maxRows">
					<option value="10" <%="10".equals(String.valueOf(request.getParameter("maxRows"))) || "10".equals(String.valueOf(request.getAttribute("maxRows")))?"selected":"" %>>10件ずつ</option>
					<option value="20" <%="20".equals(String.valueOf(request.getParameter("maxRows"))) || "20".equals(String.valueOf(request.getAttribute("maxRows")))?"selected":"" %>>20件ずつ</option>
				</html:select></dd>
			</dl>
			<!-- / .gesecond-select-action-area-A01 --></div>
			<div class="gesecond-pagination-aera">
			<%@ include file="IncludeSearchHeader.jspf"%> <!-- / .gesecond-pagination --></div>
			<!-- / .gesecond-search-result-nav-area-A01 --></div>
			<div class="gesecond-basic-panel-A01">
			<div class="gesecond-basic-panel-A01-content">
			<div class="gesecond-basic-panel-A01-content-inner">
			<table id="gesecond-resulttable">
				<caption><details><summary>検索結果</summary></details></caption>
				<thead>
					<tr>
						<td class="gesecond-resulttable-head-01"></td>
						<!-- Mod By SunJiaYang For SECOND 本店集計 課題対応 2015/01/08 Start -->
						<th style="width:100px;" scope="col">
						<p>取扱店コード</p>
						</th>
						<th style="width:160px;" scope="col">
						<p>取扱店名</p>
						</th>
						<th style="width:60px;" scope="col">
						<p>営業所名</p>
						</th>
						<th style="width:70px;" scope="col">
						<p>郵便番号</p>
						</th>
						<th style="width:200px;" scope="col">
						<p>住所</p>
						</th>
						<!-- Mod By SunJiaYang For SECOND 本店集計 課題対応 2015/01/08 End -->
					</tr>
				</thead>
				<tbody>
					<logic:iterate id="item" name="SearchCommonForm" property="pageList.pageList" indexId="index">
						<logic:present name="item">
							<tr id="<%= "data" + index%>">
								<td>
									<label>
										<span class="gesecond-pseudo-radioimg">選択
											<input type="radio" name="shitenAddress" value="<%= index%>">
										</span>
									</label>
								</td>
								<!-- Mod By SunJiaYang For SECOND 本店集計 課題対応 2015/01/08 Start -->
								<html:hidden name="item" property="ankStrcd"/>
								<td><bean:write name="item" property="ankStrcd" /></td>
								<td><bean:write name="item" property="knjstrnamn" /></td>
								<!-- Mod By SunJiaYang For SECOND 本店集計 課題対応 2015/01/08 End -->
								<td>
									<bean:define id="ankHontencd"><bean:write name="item" property="ankHontencd" /></bean:define>
									<logic:notEmpty name="item" property="knjjiGyosyonamn">
										<!-- Mod By SunJiaYang For 本店集計の修正 2014/12/09 Start -->
										<logic:equal name="item" property="ankStrcd" value="<%=ankHontencd %>">
											本店
											<input type="hidden" name="knjjiGyosyonamn" value="本店">
										</logic:equal>
										
										<logic:notEqual name="item" property="ankStrcd" value="<%=ankHontencd %>">
											<bean:write name="item" property="knjjiGyosyonamn" />
											<html:hidden name="item" property="knjjiGyosyonamn"/>
										</logic:notEqual>
										
										<!-- Mod By SunJiaYang For 本店集計の修正 2014/12/09 End -->
									</logic:notEmpty>
									<logic:empty name="item" property="knjjiGyosyonamn">
										<!-- Mod By SunJiaYang For 本店集計の修正 2014/12/09 Start -->
										<logic:equal name="item" property="ankStrcd" value="<%=ankHontencd %>">
											本店
											<input type="hidden" name="knjjiGyosyonamn" value="本店">
										</logic:equal>
										
										<logic:notEqual name="item" property="ankStrcd" value="<%=ankHontencd %>">
											－－－
											<input type="hidden" name="knjjiGyosyonamn" value="－－－">
										</logic:notEqual>
										<!-- 
											該当の支店/営業所名がなし
										--> 
										<!-- Mod By SunJiaYang For 本店集計の修正 2014/12/09 End -->
									</logic:empty>
								</td>
								<td><bean:write name="item" property="ankZipno" /></td>
								<td><bean:write name="item" property="storeAddress" /></td>
							</tr>
						</logic:present>
					</logic:iterate>
				</tbody>
			</table>
			<!-- / .gesecond-basic-panel-A01-content-inner --></div>
			<!-- / .gesecond-basic-panel-A01-content --></div>
			<!-- / .gesecond-basic-panel-A01 --></div>
			<div class="gesecond-search-result-nav-area-A01">
			<div class="gesecond-pagination-aera">
				<%@ include file="IncludeSearchFooter.jspf"%> 
			<!-- / .gesecond-pagination --></div>
			<!-- / .gesecond-search-result-nav-area-A01 --></div>
			<div class="gesecond-form-footer-A01">
			<!-- Mod By SunJiaYang For SECOND 本店集計 課題対応 2015/01/08 Start -->
			<div class="gesecond-form-footer-left">
				<input type="button" value="確定" class="googleEventBtn" id="checkRadio" />
			<!-- / .gesecond-form-footer-left --></div>
			<div class="gesecond-form-footer-right">
				<input class="historyclose googleEventBtn" type="button" value="閉じる">
			<!-- / .gesecond-form-footer-right --></div>
			
			<!-- Mod By SunJiaYang For SECOND 本店集計 課題対応 2015/01/08 End -->
			<!-- / .gesecond-form-footer-A01 --></div>
		</logic:notEqual>
	</logic:present> <logic:equal name="SearchCommonForm" property="itemsCount" value="0">
		<div class="gesecond-search-result-nav-area-A01">
		<div class="gesecond-form-footer-A01">
		<div class="gesecond-form-footer-center">
			<input class="historyclose googleEventBtn" type="button" value="閉じる"></div>
		</div>
		<!-- / .gesecond-search-result-nav-area-A01 --></div>
	</logic:equal>
	<noscript>
	<p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p>
	</noscript>
	<!-- /gesecond-structure-content --></div>
	<!-- / #gesecond-main-area .gesecond-structure --></div>
	<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
	<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
	<div class="gesecond-search-result-nav-area-C01">
	<div id="gesecond-footer-area" class="gesecond-structure">
	<div class="gesecond-structure-content">
	<div id="gesecond-footer-bottom-area">
	<div id="gesecond-footer-copy-area" style="padding-top: 0px;">
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 	<p id="gesecond-footer-copy"><small>&#169; 2016 SMFL Capital Company, Limited</small></p> -->
	<p id="gesecond-footer-copy"><small>&#169; 2019 Sumitomo Mitsui Finance and Leasing Co., Ltd.</small></p>
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
	<!-- /gesecond-footer-copy-area --></div>
	<!-- / #gesecond-footer-bottom-area --></div>
	<!-- /gesecond-structure-content --></div>
	<!-- /gesecond-structure --></div>
</html:form>
</body>
</html>
