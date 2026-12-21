<%@ page contentType="text/html;charset=Windows-31J"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<title>定期保険の保険料推移SMFLC</title>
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
	<style type="text/css">
            span{
                box-shadow: 2px 4px 6px #000;
            }
    </style>
</head>
<body>
	 <%
		String htmlBody = "";
		if(null != request.getAttribute("htmlBody")){
			htmlBody = (String)request.getAttribute("htmlBody");
		}
	 %>
	<input type="hidden" value="<%=(String)request.getAttribute("SearchKey")%>" class="SearchKey" id="SearchKey"/>
	<input type="hidden" value="<%=(String)request.getAttribute("Forward")%>" class="Forward" id="Forward"/>
	<%=htmlBody %>
</body>
</html>