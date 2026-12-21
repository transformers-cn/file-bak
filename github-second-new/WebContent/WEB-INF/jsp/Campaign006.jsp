<%@ page contentType="text/html;charset=Windows-31J"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<title>リースについてのQ&A</title>
	<link rel="stylesheet" href="css/base.structure.css">
	
	<script src="js/tracking.js"></script>
	<script src="js/jquery-1.7.2.min.js"></script>
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_Campaign.js"></script>
	<!-- google analytics tool js-->
	<script language="JavaScript" src="js/CampaignLinkClick.js"></script>
	<script language="JavaScript">
		$(function(){
			//$('#bodyContent6').innerHTML=$('#htmlBody6').val();
		});
	</script>
</head>
<style>
.td-style{
	border-top: none;
	border-bottom: none;
	border-left: none;
	border-right: rgb(154, 154, 154) 1px dashed;
}
.td-style-com{
	margin-left: 5px;
	width: 40px;
	margin-top: 0%;
	font-weight: bold;
}
</style>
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
	<input type="hidden" value="<%=htmlBody%>" id="htmlBody6"/>
	
	<div id="bodyContent6"></div>
</body>
</html>