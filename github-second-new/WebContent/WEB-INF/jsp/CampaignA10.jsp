<%@ page contentType="text/html;charset=Windows-31J"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<title>契約書改定案内</title>
	<link rel="stylesheet" href="css/base.structure.css">
	<link rel="stylesheet" href="css/base.component.css">
	<link rel="stylesheet" href="css/mod_parts.css">
	<link rel="stylesheet" href="css/system.css">
	<script src="js/tracking.js"></script>
	<script src="js/jquery-1.7.2.min.js"></script>
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_Campaign.js"></script>
	<!-- google analytics tool js-->
	<script language="JavaScript" src="js/CommonFunction.js"></script>
	<!-- google analytics tool js-->
	<script language="JavaScript" src="js/CampaignLinkClick.js"></script>
</head>
<style>
.tebleA table{
border-collapse:collapse;
border:1px solid #87CEFA;
}
.tebleA tr{border:1px solid #87CEFA;}
.tebleA td{
border:0px;}

.tebleB table{
border-collapse:collapse;
border:0px;
}
.tebleB tr{border:0px}
.tebleB td{border:0px;}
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
<!--  -->
	<%=htmlBody %>

                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        
</body>
</html>