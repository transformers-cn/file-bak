<%@ page import = "jp.co.gesc.base.exception.*, org.springframework.dao.DataAccessException, org.springframework.transaction.TransactionException,jp.co.gesc.base.util.StringUtil" %>
<%@ page import = "jp.co.gesc.base.constant.SystemConstant" %>
<%@ page import = "jp.co.gesc.base.exception.UrlForbiddenException" %>
<%@ page isErrorPage="true" %>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>
<%!
org.apache.commons.logging.Log logger = org.apache.commons.logging.LogFactory.getLog(this.getClass());
%>
<%
	Exception e = null;
	if (request.getAttribute("javax.servlet.error.exception") != null) {
		e = (Exception)request.getAttribute("javax.servlet.error.exception");
	} else if (request.getAttribute("javax.servlet.jsp.jspException") != null) {
		e = (Exception)request.getAttribute("javax.servlet.jsp.jspException");
	} else if (request.getAttribute("org.apache.struts.action.EXCEPTION") != null) {
		e = (Exception)request.getAttribute("org.apache.struts.action.EXCEPTION");
	}
%>
<!DOCTYPE html>
	<html lang="ja">
	<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<title><%=SystemConstant.COMPANY_NAME%>　エラーページ</title>
	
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
	<script src="/js/validation.js"></script>
	<!--[if lt IE 9]>
	<script src="js/html5.js"></script>
	<![endif]-->	

</head>
	<body id="web-application-05">
	<!-- [[[ GESECOND-HEADER-AREA ]]] -->
	   <%
    	if("1".equals((String)request.getSession().getAttribute("isFromMS"))) {
     %>
      <%
     } else {
      %>    
     		<jsp:include page="IncludeHeaderNew2.jsp"></jsp:include>
      <%} %> 
	<!-- [[[ GESECOND-HEADER-AREA ]]] -->
	<form name="form" method="post" action="">
	<!-- /[[[ GESECOND-HEADER-AREA ]]] -->
	<!-- [[[ GESECOND-MAIN-AREA ]]] -->
	<div id="gesecond-main-area" class="gesecond-structure">
		<div class="gesecond-structure-content">
		<%
			if ("ERR01".equals((String)request.getAttribute("errorCode"))){
				logger.fatal("セッションがタイムアウトのエラーが発生しました。", e);
		%>
			<div id="gesecond-complete-message-area-B08">
					<p class="gesecond-complete-message-B08">タイムアウトが発生しました。
					</p>
					<p class="gesecond-complete-message-B08">ブラウザを閉じて、もう一度ログインをやり直してください。
					</p>
			</div>
		<!-- 2018/07 add by ShanYi for SECOM注文書ダウンロード start -->
		<% } else if ("SECOM_ERR".equals((String)request.getAttribute("errorCode"))){ %>
				<logic:notEmpty name="errors">
						<logic:iterate id="error" name="errors">
							<div id="gesecond-complete-message-area-B08">
								<p class="gesecond-complete-message-B08" style="border-color: #cc0000"><bean:write name="error"/></p>
							</div>
						</logic:iterate>
				</logic:notEmpty>
		<!-- 2018/07 add by ShanYi for SECOM注文書ダウンロード end -->
		<%
			} else if (e instanceof LocalRuntimeException) {
				LocalRuntimeException localex = (LocalRuntimeException)e;
				logger.fatal("システムエラー(" + localex.getErrorID() + ")が発生しました。", e);
		%>
			<div id="gesecond-complete-message-area-B07">
					<p class="gesecond-complete-message-B01">システムエラー
					</p>
					<p class="gesecond-complete-message-B08">エラーコード:&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<%= localex.getErrorID() %>
					</p>
					<p class="gesecond-complete-message-B08">エラーメッセージ:&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<%= localex.getErrorMessage() %>
					</p>
					<p class="gesecond-complete-message-B08">発生日時:&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<%= localex.getErrorTime()%>
					</p>
					<p class="gesecond-complete-message-B08">
					<%
						String isUser = (String) request.getSession().getAttribute("isUser");
						if (isUser == null) {
							isUser = "";
						}
					%>
					<% if ("1".equals(isUser)) { %>	
						<input class="gesecond-button-type-04" type="button" value=" メニュー画面へ " onClick="JavaScript:loadInitForm('gohomeview.do?mode=')">
					<% } else { %>
						<input class="gesecond-button-type-04" type="button" value=" メニュー画面へ " onClick="JavaScript:loadInitForm('gohome.do?mode=')">
					<%} %>
					</p>
			</div>
		<!--Add by sunjiayang for URLでアクセスされません 2014/06/23 Start-->
		<% } else if (e instanceof UrlForbiddenException){
					e.printStackTrace();
				logger.fatal("本機能はURLでアクセスされません。", e);
		%>

			<div id="gesecond-complete-message-area-B08">
						
						<p class="gesecond-complete-message-B08">本機能はURLでアクセスされません。
						</p>
						<p class="gesecond-complete-message-B08"> 下記のボタンをクリックして、メニュー画面へ遷移してください。
						</p>
						<p class="gesecond-complete-message-B08">
						<%
							String isUser = (String) request.getSession().getAttribute("isUser");
							if (isUser == null) {
								isUser = "";
							}
						%>
						<% if ("1".equals(isUser)) { %>	
							<input class="gesecond-button-type-04" type="button" value=" メニュー画面へ " onClick="JavaScript:loadInitForm('gohomeview.do?mode=')">
						<% } else { %>
							<input class="gesecond-button-type-04" type="button" value=" メニュー画面へ " onClick="JavaScript:loadInitForm('gohome.do?mode=')">
						<%} %>
						</p>
					<!-- / #gesecond-complete-message-area --></div>		
		<!--Add by sunjiayang for URLでアクセスされません 2014/06/23 End-->		
		<!--Add By SunJiaYang for ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/16 Start-->
		<% } else if (e instanceof ITODataNotExistException){
					e.printStackTrace();
				logger.fatal("この案件を存在しません。", e);
		%>

			<div id="gesecond-complete-message-area-B08">
						
						<p class="gesecond-complete-message-B08" style="border-color: #cc0000">この案件を存在しませんので、ご確認お願いします。
						</p>
					<!-- / #gesecond-complete-message-area --></div>
		<!--Add By SunJiaYang for ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/16 End-->	
		<%
			} else {
				e.printStackTrace();
				logger.fatal("想定外エラーが発生しました。", e);
		%>

			<div id="gesecond-complete-message-area-B08">
						
						<p class="gesecond-complete-message-B08">想定外のエラーが発生しました。
						</p>
						<p class="gesecond-complete-message-B08"> ブラウザを閉じて、もう一度ログインしてください。
						</p>	
					<!-- / #gesecond-complete-message-area --></div>	
		<%
			}
		%>						
			<!-- /gesecond-structure-content --></div>
	<!-- / #gesecond-main-area .gesecond-structure --></div>
	<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->	
				<!-- Footer Info Start -->
		<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
			<!--Add By SunJiaYang for ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/16 Start-->
			<% if (e instanceof ITODataNotExistException){}else{%>
			<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
			<jsp:include page="IncludeFooterNew7.jsp"></jsp:include>
			<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
			<%}%>
			<!--Add By SunJiaYang for ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/16 End-->
		</form>
	            <!-- Footer Info End -->
			
	
	</body>	
<script language="javascript"src="js/GlobalError.js">
</script>
</html>