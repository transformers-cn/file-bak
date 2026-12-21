<%@ page contentType="text/html;charset=Windows-31J"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<title>Grade up簡素化</title>
	<link rel="stylesheet" href="css/base.structure.css">
	<script src="js/tracking.js"></script>
	<script src="js/jquery-1.7.2.min.js"></script>
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_Campaign.js"></script>
	<!-- google analytics tool js-->
</head>
<body style="background: #FFF;">
	<%
		String htmlBody = "";
		if(null != request.getAttribute("htmlBody")){
			htmlBody = (String)request.getAttribute("htmlBody");
		}
	 %>
	<input type="hidden" value="<%=(String)request.getAttribute("SearchKey")%>" class="SearchKey"/>
	<input type="hidden" value="<%=(String)request.getAttribute("Forward")%>" class="Forward"/>
	<%=htmlBody %>
</body>
</html>