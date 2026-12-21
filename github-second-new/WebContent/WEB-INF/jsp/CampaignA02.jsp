<%@ page contentType="text/html;charset=Windows-31J"%>
<!DOCTYPE html>
<html>
<head>

	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<title>賃貸借処理（オフバランス）について</title>
	<meta name="robots" content="noindex,nofollow">
	<meta name="robots" content="noarchive">
	<link rel="stylesheet" href="css/base.structure.css">
	<script src="js/tracking.js"></script>
	<script src="js/jquery-1.7.2.min.js"></script>
	<script language="JavaScript" src="js/CampaignLinkClick.js"></script>
	<script language="javascript">
		$(function(){
			//$('#bodyContentA02').innerHTML=$('#htmlBodyA02').val();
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
	<input type="hidden" value="<%=htmlBody%>" id="htmlBody902"/>
	<div id="bodyContentA02"></div>
</body>
</html>