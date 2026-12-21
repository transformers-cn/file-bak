<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@ taglib uri = "/WEB-INF/struts-tiles.tld" prefix="tiles" %>

<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
<title>登録済担当者検索</title>

<link rel="stylesheet" href="css/base.structure.css">
<link rel="stylesheet" href="css/base.component.css">
<link rel="stylesheet" href="css/mod_parts.css">
<!--[if IE]>
<link rel="stylesheet" href="css/ie.css">
<![endif]-->

<script src="js/tracking.js"></script>
<script src="js/jquery-1.7.2.min.js"></script>
<script src="js/jquery.ah-placeholder.js"></script>
<script src="js/A026_02.js"></script>
<script src="js/ui.js"></script>
<!--[if lt IE 9]>
<script src="js/html5.js"></script>
<![endif]-->
<SCRIPT language="JavaScript" src="js/CommonFunction.js"></SCRIPT>

	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->
	
</head>

<body id='web-application-07'>

	<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
	<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
	<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
	<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
	<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
	<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->

	<html:form  action="/A026_02.do" styleClass="gesecond-form">
		<bean:define id="SearchCommonForm" name="A026_02Form" />
		<bean:define id="searchTask" type="java.lang.String" value="/A026_02.do" />
		<bean:define id="pageNum" name="SearchCommonForm" property="page" type="String" />
		<bean:define id="maxRows" name="SearchCommonForm" property="maxRows" type="Integer" />
		
		<html:hidden name="SearchCommonForm" property="mode" styleId="searchmode"/>
		<jsp:include page="IncludeHeaderNew3.jsp"></jsp:include>
	
		<!-- [[[ GESECOND-MAIN-AREA ]]] -->
		<div id="gesecond-main-area" class="gesecond-structure">
		<div class="gesecond-structure-content">
			<div id="gesecond-main-area-header">
				<header id="gesecond-heading-lvl01">
					<h1><span class="gesecond-simple-ttl"><img src="images/storeUser_search_ttl_01.png" alt="登録済担当者検索" /></span></h1>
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
									<label for="storeUserName">案件担当者名</label>
								</dt>
								<dd class="gesecond-form-data-contents">
									<html:text styleClass="gesecond-ime-mode-on gesecond-text gesecond-input-193 validate chkzenkaku" name='SearchCommonForm' property="storeUserName" maxlength="12"/>
								</dd>
							</dl>
						</li>
					</ul>
				<!-- / .gesecond-action-area-L --></div>
			
				<div style="float: right;padding-top: 5px;">
				<span class="gesecond-button-wrapper gesecond-button-width-142">
					<input id="kensaku" class="gesecond-button googleEventBtn" type="button" value="検索">
				</span>
				<!-- / .gesecond-action-area-R --></div>
			<!-- / .gesecond-search-block-A01 --></div>
			<!-- / .gesecond-basic-panel-A02-content-inner --></div>
			<!-- / .gesecond-basic-panel-A02-content --></div>
			<!-- / .gesecond-basic-panel-A02 --></div>
	
	<logic:present name="SearchCommonForm" property="mode">
	<logic:notEqual name="SearchCommonForm" property="itemsCount" value="0">
	<bean:define id="pageCountNum" name="SearchCommonForm" property="pageCountNum"/>
	<bean:define id="minPageNum" name="SearchCommonForm" property="minPageNum" type="String" />
	<bean:define id="maxPageNum" name="SearchCommonForm" property="maxPageNum" type="String" />
		<div class="gesecond-search-result-nav-area-A01">
			<div class="gesecond-select-action-area-A01">
				<dl class="gesecond-form-definition-A01">
					<dt class="gesecond-form-data-title gesecond-normal">
						<label for="selectSearchResults">検索結果<span>
						<bean:write name="SearchCommonForm" property="itemsCount"/></span>件</label>
					</dt>
					<dd class="gesecond-form-data-contents">
						<html:select styleClass="gesecond-select gesecond-select-89" styleId="show" name="SearchCommonForm" property="maxRows">
							<option value="10" <%= (10==maxRows.intValue())?"selected":"" %> >
								10件ずつ
							</option>
							<option value="20" <%= (20==maxRows.intValue())?"selected":"" %> >
								20件ずつ
							</option>
						</html:select>
					</dd>
				</dl>
			</div><!-- / .gesecond-select-action-area-A01 -->
			<div class="gesecond-pagination-aera">
				<%@ include file="IncludeSearchHeader.jspf"%>
			</div><!-- / .gesecond-pagination -->
		</div><!-- / .gesecond-search-result-nav-area-A01 -->
		
		<div class="gesecond-basic-panel-A01">
		<div class="gesecond-basic-panel-A01-content">
		<div class="gesecond-basic-panel-A01-content-inner">
			<table id="gesecond-resulttable">
				<caption>
					<details><summary>担当者名・メールアドレス　検索結果</summary></details>
				</caption>
			<thead>
			<tr>
				<td class="gesecond-resulttable-head-01"></td>
				<th class="gesecond-resulttable-head-02" scope="col"><p>ご担当者名</p></th>
				<th class="gesecond-resulttable-head-02" scope="col"><p>メールアドレス１</p></th>
				<th class="gesecond-resulttable-head-02" scope="col"><p>メールアドレス２</p></th>
			</tr>
			</thead>
			<tbody>
				<logic:iterate id="item" name="SearchCommonForm" property="pageList.pageList" indexId="index">
					<logic:present name="item">
						<tr id="<%= "data" + index%>">
							<td>
								<label>
									<span class="gesecond-pseudo-radioimg">
										選択<input type="radio" name="mailAddress" value="<%= index%>">
										<html:hidden name="item" property="userId"/>
										<html:hidden name="item" property="ankJudgeResultNotice"/>
									</span>
								</label>
							</td>
							<td>
								<bean:write name="item" property="userName"/>
								<html:hidden name="item" property="userName"/>
							</td>
							<td>
								<bean:write name="item" property="userMail"/>
								<html:hidden name="item" property="userMail"/>
							</td>
							<td>
								<bean:write name="item" property="userMail2"/>
								<html:hidden name="item" property="userMail2"/>
							</td>
						</tr>
					</logic:present>
				</logic:iterate>
			</tbody>
			</table>
		</div><!-- / .gesecond-basic-panel-A01-content-inner -->
		</div><!-- / .gesecond-basic-panel-A01-content -->
		</div><!-- / .gesecond-basic-panel-A01 -->
	
		<div class="gesecond-search-result-nav-area-A01">
			<div class="gesecond-pagination-aera">
			<%@ include file="IncludeSearchFooter.jspf"%>
			<!-- / .gesecond-pagination --></div>
		<!-- / .gesecond-search-result-nav-area-A01 --></div>
		
		<div class="gesecond-form-footer-A01">
			<div class="gesecond-form-footer-center">
				<input type="button" class="googleEventBtn"  value="確定して閉じる" id="selectAndClose"/>
			<!-- / .gesecond-form-footer-center --></div>
		<!-- / .gesecond-form-footer-A01 --></div>
	</logic:notEqual>
	</logic:present>
	
	<noscript>
		<p id="noscript">
			当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。
		</p>
	</noscript>
	<!-- /gesecond-structure-content --></div>
	<!-- / #gesecond-main-area .gesecond-structure --></div>
	<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
	
	<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
	<div id="gesecond-footer-area" class="gesecond-structure">
		<div class="gesecond-structure-content">
			<div id="gesecond-footer-bottom-area">
				<div id="gesecond-footer-copy-area" style="padding-top:0px;">
				    <!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 					<p id="gesecond-footer-copy"><small>&#169; 2016 SMFL Capital Company, Limited</small></p> -->
					<p id="gesecond-footer-copy"><small>&#169; 2019 Sumitomo Mitsui Finance and Leasing Co., Ltd.</small></p>
					<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
				<!-- /gesecond-footer-copy-area --></div>
			<!-- / #gesecond-footer-bottom-area --></div>
		<!-- /gesecond-structure-content --></div>
	<!-- /gesecond-structure --></div>
	<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->
	</html:form>
</body>
</html>
