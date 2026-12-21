<%@ page contentType="text/html;charset=Windows-31J"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<title>ニュースレター</title>

    <script src="js/tracking.js"></script>
	<script src="js/jquery-1.7.2.min.js"></script>
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_Campaign.js"></script>
	<!-- google analytics tool js-->
	<script language="JavaScript" src="js/CampaignLinkClick.js"></script>
	<script language="javascript">
		$(function(){
			//$("#bodyContent4").innerHTML = $("#htmlBody4").val();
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
	<input type="hidden" value="<%=htmlBody%>" id="htmlBody4"/>
	
	<div id="bodyContent4"></div>
	
</body>
</html>