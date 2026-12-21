<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
 "http://www.w3.org/TR/html4/loose.dtd">
 
<html lang="ja">
	<head>
		<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
		<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 		<title>アカウント選択 | SMFLキャピタル SECOND PLUS</title> -->
		<title>アカウント選択 | 三井住友ファイナンス＆リース SECOND PLUS</title>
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
		
		$(".googleEventBtn-ACCOUNT-Select").click(function(){
		
			selStoreID = $(this).attr("onclick").split("\",\"")[0];
			sendEvents( "geEventCommon" ,"「" + $(this).text() + "」ボタンを押下,ストアコード" + selStoreID.substr(0,6));

		});
	});
	
	</script>
	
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
			<div id="gesecond-main-area" class="gesecond-structure">
				<div class="gesecond-structure-content">
					<div id="gesecond-main-area-header" style="text-align: center; ">
						<span  style="margin: 0px auto;padding: 20px 6px; text-align:center; font-size: 125%; width:200px;height:70px;display: block;color: #fff;background: url(images/background_rectangle.png) no-repeat left top;">アカウント選択</span>
					<!-- / #gesecond-main-area-header --></div>
						<div class="gesecond-search-result-nav-area-A01">
							<div class="gesecond-pagination-aera">
								<%-- <%@ include file="IncludeSearchHeader.jspf"%> --%>
							<!-- / .gesecond-pagination --></div>
						<!-- / .gesecond-search-result-nav-area-A01 --></div>
						<div style="padding-left: 100px;">
							<div class="gesecond-basic-panel-A03">
								<div class="gesecond-basic-panel-A03-content">
									<div class="gesecond-basic-panel-A03-content-inner">
									<table id="gesecond-resulttable">
										<caption>
											<details><summary>アカウント選択</summary></details>
										</caption>
										<thead>
											<tr>
												<th class="gesecond-resulttable-head-02" scope="col"><p>ユーザー名</p></th>
												<th class="gesecond-resulttable-head-01" scope="col"><p>取扱店名</p></th>
												<td class="gesecond-resulttable-head-01"></td>
											</tr>
										</thead>
									<tbody>
								
								<logic:iterate id="item" name="accList">
										<tr>
											<td><bean:write name="item" property="knjUserName"/></td>
											<td><bean:write name="item" property="knjStrNamN"/></td>
											<td>
												<span class="gesecond-pseudo-radioimg googleEventBtn-ACCOUNT-Select" onclick='doSubmit("<bean:write name="item" property="ankStrCd" />","<bean:write name="item" property="ankUserId" />");'>選択<input type="button"/></span>
											</td>
										</tr>
								</logic:iterate>
									</tbody>
								</table>
									<!-- / .gesecond-basic-panel-A03-content-inner --></div>
								<!-- / .gesecond-basic-panel-A03-content --></div>
							<!-- / .gesecond-basic-panel-A03 --></div>
						<!-- / style="padding-left: 100px;" --></div>
						<div class="gesecond-search-result-nav-area-A01">
							<div class="gesecond-pagination-aera">
								<%-- <%@ include file="IncludeSearchFooter.jspf"%> --%>
							<!-- / .gesecond-pagination --></div>
						<!-- / .gesecond-search-result-nav-area-A01 --></div>
					<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
				<!-- /gesecond-structure-content --></div>
			<!-- / #gesecond-main-area .gesecond-structure --></div>
		<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
		<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
			<%-- <jsp:include page="IncludeFooterNew7.jsp"></jsp:include> --%>
		<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->
		
		<html:form  action="/login.do">
			<input type="hidden" name="userId"  id="userId"  value = ''>
			<html:hidden property="storecd"/>
			<html:hidden property="seirino"/>
			<html:hidden property="mosymd"/>
			<html:hidden property="moshms"/>
			<html:hidden property="mode2"/>
			<html:hidden property="saveUserIDFlg"/>
			<input type="hidden" name="actType" value="login">
			<input type="hidden" name="accSelect" value="1">
		</html:form>	
	</body>
	<script language="JavaScript">
		function doSubmit(storeCd,userId) {
			$("#userId").val(userId);
			
			loadingWrapper();
			document.forms[0].submit();	
		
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