<%
/**
*
* File Name: Store.jsp (取扱店選択)
*　　　　 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/06/05 06:10:54 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15		WangJiaQiang		新規作成
*	2.0		2010/04/08		WangAi				GEA_SECOND改善
*	3.0		2013/06/05		SunJiaYang			S0130002 本店集計
*	4.0		2014/04/07		ZengCheng			GEA3 Google Analytics 機能追加
**/
%>

<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>

<!DOCTYPE html>
<html lang="ja">
	<head>
		<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
		<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 		<title>取扱店選択 | SMFLキャピタル SECOND PLUS</title> -->
		<title>取扱店選択 | 三井住友ファイナンス＆リース SECOND PLUS</title>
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
		<script language=JavaScript src="js/CommonFunction.js"></script>
		<!--[if lt IE 9]>
		<script src="js/html5.js"></script>
		<![endif]-->
	    	
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	
	<script type="text/javascript">
	$(document).ready(function(){
		var selStoreID;
		
		$(".googleEventBtn-C003-Select").click(function(){
		
			selStoreID = $(this).attr("onclick").split("\",\"")[1];
			sendEvents( "geEventCommon" ,"「" + $(this).text() + "」ボタンを押下,ストアコード" + selStoreID.substr(0,6));

		});
	});
	
	</script>
	<!-- 20180326 add by ShanYi for SECOND階層管理の件 Start -->
	<% 
		String hontenBtnShow = "1";
		if (null != request.getAttribute("hontenBtnShow")) {
			hontenBtnShow = (String)request.getAttribute("hontenBtnShow");
		}
	%>
	<!-- 20180326 add by ShanYi for SECOND階層管理の件 End -->
	<!-- google analytics tool js-->
	
	</head>
	<body id="web-application-07">
		<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140407 -->
		<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
		<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
		<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
		<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
		<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140407 -->
		
		<!-- [[[ GESECOND-HEADER-AREA ]]] -->
		<div id="gesecond-global-header-area" class="gesecond-structure">
			<div class="gesecond-structure-content">
				<header>
					<div id="gesecond-global-header">
						<h1 id="gesecond-header-site-identity">
						    <!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 							<span id="gesecond-ge-capital-logo"><img src="images/header_logo_ge_capital.png" alt="SMFLキャピタル" /></span> -->
							<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
							<span id="gesecond-second-logo"><img src="images/header_logo_second.png" alt="SECOND PLUS Toral Service Site" /></span>
						</h1>
						<h1 id="gesecond-header-account-name">
						</h1>
						<div class="c003-margin-top-10px">
							<h3 class="gesecond-select-action-area-A01">
								<dl class="gesecond-form-definition-A01">
									<dd class="gesecond-form-data-contents">
										<span class="gesecond-button-wrapper gesecond-button-width-122-g">
											<input class="gesecond-button-gray" type="button" value="取扱店選択" style='font-size:11px'  disabled="disabled"> 
										</span>
										<span class="gesecond-button-wrapper gesecond-button-width-122">
											&nbsp;<input class="gesecond-button formValidate" type="button" value="ログアウト" onclick="javascript:doLogOut1();" style='font-size:11px'>
										</span>
									</dd>
								</dl>
							</h3>
						</div>
					<!-- / #gesecond-global-header --></div>
				</header>
			<!-- /gesecond-structure-content --></div>
		<!-- /gesecond-structure --></div>
		<!-- /[[[ GESECOND-HEADER-AREA ]]] -->
		<!-- [[[ GESECOND-MAIN-AREA ]]] -->
		<html:form action = "store.do">
			<!-- add by sunjiayang for S0130002 本店集計　2013/06/05 「userStoreCode」を追加する -->
			<bean:define id="userStoreCode" name="userStoreCode" scope="session" type="String"/>
			<bean:define id="SearchCommonForm" name="C003Form"/>
			<html:hidden name="C003Form" property="stoFlg" />
			<bean:define id="searchTask" type="java.lang.String" value="/store.do" />
			<div id="gesecond-main-area" class="gesecond-structure">
				<div class="gesecond-structure-content">
					<div id="gesecond-main-area-header">
						<header id="gesecond-heading-lvl01">
						<h1><span class="gesecond-simple-ttl"><img src="images/store_chose_b.png" alt="取扱店選択" /></span></h1>
						</header>
					<!-- / #gesecond-main-area-header --></div>
					<bean:define id="pageNum" name="SearchCommonForm" property="page" type="String" />
					<logic:present name="SearchCommonForm" property="mode">
						<bean:define id="minPageNum" name="SearchCommonForm" property="minPageNum" type="String" />
						<bean:define id="maxPageNum" name="SearchCommonForm" property="maxPageNum" type="String" />
						<div class="gesecond-search-result-nav-area-A01">
							<div class="gesecond-pagination-aera">
								<%@ include file="IncludeSearchHeader.jspf"%>
							<!-- / .gesecond-pagination --></div>
						<!-- / .gesecond-search-result-nav-area-A01 --></div>
						<div style="padding-left: 100px;">
							<div class="gesecond-basic-panel-A03">
								<div class="gesecond-basic-panel-A03-content">
									<div class="gesecond-basic-panel-A03-content-inner">
									<table id="gesecond-resulttable">
										<caption>
											<details><summary>取扱店選択</summary></details>
										</caption>
										<thead>
											<tr>
												<th class="gesecond-resulttable-head-02" scope="col"><p>取扱店コード</p></th>
												<th class="gesecond-resulttable-head-01" scope="col"><p>取扱店名</p></th>
												<td class="gesecond-resulttable-head-01"></td>
											</tr>
										</thead>
										<tbody>
											<logic:iterate id="item" name="SearchCommonForm" property="pageList.pageList" indexId="line">
								         		<bean:define id="maxRows" name="SearchCommonForm" property="maxRows" type="String" />
												<logic:present name="item">
													<td>
														<bean:write name="item" property="ankStrCd" />
													</td>
										            <td>
										            	<bean:write name="item" property="knjStrNamN" />
										            </td> 
													<td>
														<logic:equal name="SearchCommonForm" property="stoFlg" value="RESET">
															<span class="gesecond-pseudo-radioimg googleEventBtn-C003-Select" onclick='doSubmit("stroeChoose2","<bean:write name="item" property="ankStrCd" />");'>選択<input type="button"/></span>
														</logic:equal>
														<logic:notEqual name="SearchCommonForm" property="stoFlg" value="RESET">
															<span class="gesecond-pseudo-radioimg googleEventBtn-C003-Select" onclick='doSubmit("stroeChoose","<bean:write name="item" property="ankStrCd" />");'>選択<input type="button"/></span>
														</logic:notEqual>
													</td>
										         	<tr>
									         	</logic:present>
											</logic:iterate>
										</tbody>
									</table>
									<!-- / .gesecond-basic-panel-A03-content-inner --></div>
								<!-- / .gesecond-basic-panel-A03-content --></div>
							<!-- / .gesecond-basic-panel-A03 --></div>
						<!-- / style="padding-left: 100px;" --></div>
						<div class="gesecond-search-result-nav-area-A01">
							<div class="gesecond-pagination-aera">
								<%@ include file="IncludeSearchFooter.jspf"%>
							<!-- / .gesecond-pagination --></div>
						<!-- / .gesecond-search-result-nav-area-A01 --></div>
					</logic:present>
					<!-- 20180326 add by ShanYi for SECOND階層管理の件 Start -->
					<% if(!"0".equals(hontenBtnShow)){%>
					<!-- 20180326 add by ShanYi for SECOND階層管理の件 End -->
					<!-- add by sunjiayang for S0130002 本店集計　2013/06/05 start -->
					<div class="gesecond-form-footer-honten">
						<div class="gesecond-form-footer-honten-center">
							<input type="button" value="本店集計へ" id="selecthonten" onclick='doSubmit("stroeChoose3","<bean:write name="userStoreCode" scope="session" />");'/>
						</div>
					</div>
					<!-- add by sunjiayang for S0130002 本店集計　2013/06/05 end -->
					<!-- 20180326 add by ShanYi for SECOND階層管理の件 Start -->
					<%} %>
					<!-- 20180326 add by ShanYi for SECOND階層管理の件 End -->
					<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
				<!-- /gesecond-structure-content --></div>
			<!-- / #gesecond-main-area .gesecond-structure --></div>
		</html:form>
		<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
		<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
			<jsp:include page="IncludeFooterNew7.jsp"></jsp:include>
		<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->
	</body>
	<script language="JavaScript">
		function doSubmit(flg,storeCd) {
			if (flg == 'stroeChoose') {
				document.C003Form.action = "store.do?mode=REF&&ankStrCd="+storeCd;
			}else if(flg == 'stroeChoose2'){
				document.C003Form.action = "store.do?mode=REF&stoFlg=RESET&StoreChanged=1&ankStrCd="+storeCd;
			// add by sunjiayang for S0130002 本店集計　2013/06/05 start
			}else if(flg == 'stroeChoose3'){
				document.C003Form.action = "store.do?mode=REF&displayFlg=HONTENSYUKE&ankStrCd="+storeCd;
			}
			// add by sunjiayang for S0130002 本店集計　2013/06/05 end
			loadingWrapper();
			document.forms["C003Form"].submit();
		
			$(window).unload(function(){
			$("#loading").remove();
			});
		}
	</script>
	<script language="JavaScript">
		function doLogOut1(){	
			document.forms[0].action = "staffMember.do?mode=LOGOUT";
			loadingWrapper();
			document.forms[0].submit();	
		
			$(window).unload(function(){
			$("#loading").remove();
			});
		}
		
		function doself1(){	
			document.forms[0].action = "login.do";
			loadingWrapper();
			document.forms[0].submit();	
		
			$(window).unload(function(){
			$("#loading").remove();
			});
		}
	</script>
</html>