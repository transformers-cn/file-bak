<%@ page contentType="text/html;charset=Windows-31J"%>
<!DOCTYPE html>
<html>
<head>

	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<meta name="robots" content="noindex,nofollow">
	<meta name="robots" content="noarchive">
	<title>社名変更に伴う契約書改定のご案内</title>
	<link rel="stylesheet" href="css/base.structure.css">
	
	<script src="js/tracking.js"></script>
	<script src="js/jquery-1.7.2.min.js"></script>
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_Campaign.js"></script>
	<!-- google analytics tool js-->

	<script language="JavaScript" src="js/CampaignLinkClick.js"></script>
	<script language="javascript">
		$(function(){
			//$('#bodyContent301').innerHTML=$('#htmlBody301').val();
		});
	</script>
</head>
<body>
	<%
		String htmlBody = "";
		if(null != request.getAttribute("htmlBody")){
			htmlBody = (String)request.getAttribute("htmlBody");
		}
	 %>
	<input type="hidden" value="<%=(String)request.getAttribute("SearchKey")%>" class="SearchKey"/>
	<input type="hidden" value="<%=(String)request.getAttribute("Forward")%>" class="Forward"/>
	<input type="hidden" value="<%=htmlBody%>" id="htmlBody301"/>
	<div id="bodyContent301"></div>
</body>
</html>