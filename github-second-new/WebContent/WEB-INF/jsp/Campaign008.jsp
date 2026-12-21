<%
	 /**
	 * File Name: Campaign008.jsp (「SECOND（セコンド）」のご紹介)
	 * 
	 *-----------------------------------------------------------
	 *　Version      When            Who            Why
	 *-----------------------------------------------------------
	 *	1.0		 2016/01/14			shanyi	 	新規作成
	 **/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ page import="jp.co.gesc.base.constant.SystemConstant"%>
<%@ page import="jp.co.gesc.base.constant.SystemConstantMessage;"%>
<!DOCTYPE html>
<html lang="ja">
	<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<title>「デジタルプリント契約書」のご紹介</title>
	<link rel="stylesheet" href="css/base.structure.css">
	
	<script src="js/tracking.js"></script>
	<script src="js/jquery-1.7.2.min.js"></script>
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_Campaign.js"></script>
	<!-- google analytics tool js-->

	<script language="JavaScript" src="js/CampaignLinkClick.js"></script>
	<script language="JavaScript">
		$(function(){
			//$('#bodyContent8').innerHTML=$('#htmlBody8').val();
		});
	</script>
	</head>
	<body>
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
		<input type="hidden" value="<%=(String)request.getAttribute("SearchKey")%>" class="SearchKey"/>
		<input type="hidden" value="<%=(String)request.getAttribute("Forward")%>" class="Forward"/>
		<input type="hidden" value="<%=second_login_url%>" class="second_login_url"/>
		<input type="hidden" value="<%=htmlBody%>" id="htmlBody8"/>
		<div id="bodyContent8"></div>
	</body>
</html>
