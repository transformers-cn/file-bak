<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ page errorPage="/WEB-INF/jsp/GlobalError.jsp"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>

<!DOCTYPE html>
<html lang="ja">
<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<title>注文書機能リリース案内</title>
	<link rel="stylesheet" href="css/base.structure.css">
	<link rel="stylesheet" href="css/base.component.css">
	<link rel="stylesheet" href="css/mod_parts.css">
	<link rel="stylesheet" href="css/system.css">
	<script src="js/tracking.js"></script>
	<script src="js/jquery-1.7.2.min.js"></script>
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_Campaign.js"></script>
	<!-- google analytics tool js-->
	<script language="JavaScript" src="js/CampaignLinkClick.js"></script>
	<%
		String second_login_url = "";
		if(null != request.getAttribute("second_login_url")){
			second_login_url = (String)request.getAttribute("second_login_url");
		}
		String htmlBody = "";
		if(null != request.getAttribute("htmlBody")){
			htmlBody = (String)request.getAttribute("htmlBody");
		}
	 %>
</head>
<body style="background: #FFF;">
	<input type="hidden" value="<%=(String)request.getAttribute("SearchKey")%>" class="SearchKey"/>
	<input type="hidden" value="<%=(String)request.getAttribute("Forward")%>" class="Forward"/>
	<input type="hidden" value="<%=second_login_url%>" class="second_login_url"/>
	<%=htmlBody %>
</body>
</html>
