<%@ page contentType="text/html;charset=Windows-31J"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<title>リース契約書のよくある不備内容と防止対策</title>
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
	<script language="JavaScript">
	function goto201Page(){
		var strSearchKey = document.getElementById("SearchKey").value;
		var strForward = document.getElementById("Forward").value;
		var strsecond_login_url = document.getElementById("second_login_url").value;
		var url = strsecond_login_url+"Campaign.do?SearchKey="+strSearchKey+"&Forward=201";
		//var url = "http://3.243.220.171:9080/second/Campaign.do?SearchKey=123456789&Forward=201";//テスト用ＵＲＬ
		window.open(url);
		//alert(url);
	}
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
	<input type="hidden" value="<%=(String)request.getAttribute("SearchKey")%>" class="SearchKey" id="SearchKey"/>
	<input type="hidden" value="<%=(String)request.getAttribute("Forward")%>" class="Forward" id="Forward"/>
	<input type="hidden" value="<%=second_login_url%>" class="second_login_url" id="second_login_url"/>
<!--  -->
	<%=htmlBody %>


</body>
</html>