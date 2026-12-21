<%@ page contentType="text/html;charset=Windows-31J"%>
<!DOCTYPE html>
<html lang="ja">
<!--<![endif]-->
<head prefix="og: http://ogp.me/ns# fb: http://ogp.me/ns/fb# article: http://ogp.me/ns/article#">
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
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
<title>SECOND　PLUSに関するアンケート</title>
<meta name="description" content="SMFLキャピタル株式会社は、リース / オートリース / 割賦販売をはじめとし、車両管理、生命保険、ビジネスローン、法人向けローン(融資)など、お客様に合わせた様々なビジネスソリューションをご提供しています。">
<meta name="format-detection" content="telephone=no">
<meta name="viewport" content="width=device-width,initial-scale=1.0, minimum-scale=1.0">
<link rel="shortcut icon" href="/favicon.ico" type="image/vnd.microsoft.icon">
<link rel="icon" href="http://www.smflc.co.jp/favicon.ico" type="image/vnd.microsoft.icon">
<link rel="stylesheet" href="css/campaignSMFLC/notosansjapanese.css">
<link href="https://fonts.googleapis.com/css?family=Montserrat:400,700" rel="stylesheet" type="text/css">
<link href="https://fonts.googleapis.com/css?family=Libre+Baskerville:400,700" rel="stylesheet" type="text/css">
<link rel="stylesheet" type="text/css" href="css/campaignSMFLC/reset.css">
<link rel="stylesheet" type="text/css" href="css/campaignSMFLC/common.css">
<link rel="stylesheet" type="text/css" href="css/campaignSMFLC/print.css">
<!-- [CONTENT CSS] -->
<link rel="stylesheet" type="text/css" href="css/campaignSMFLC/top.css">
<link rel="stylesheet" type="text/css" href="css/campaignSMFLC/newsletter.css">
<!-- /[CONTENT CSS] -->
<link rel="stylesheet" type="text/css" href="css/campaignSMFLC/style.css">

<script type="text/javascript" src="js/campaignSMFLC/jquery.min.js"></script>
<script>window.jQuery || document.write('<script src="js/campaignSMFLC/jquery.min.js"><\/script>')</script>
<script type="text/javascript" src="js/campaignSMFLC/velocity.min.js"></script>
<script type="text/javascript" src="js/campaignSMFLC/plugin.js"></script>
<script type="text/javascript" src="js/campaignSMFLC/common.js"></script>
<script type="text/javascript" src="js/campaignSMFLC/html5shiv.min.js"></script>
<script type="text/javascript" src="js/campaignSMFLC/jquery.backgroundSize.js"></script>

<!-- [CONTENT JS] -->
<script type="text/javascript" src="js/campaignSMFLC/ga.js"></script>
</head>


<body onload="agree()">
	<%	
		String htmlBody = "";
		if(null != request.getAttribute("htmlBody")){
			htmlBody = (String)request.getAttribute("htmlBody");
		}
	 %>
	<input type="hidden" value="<%=(String)request.getAttribute("SearchKey")%>" class="SearchKey"/>
	<input type="hidden" value="<%=(String)request.getAttribute("Forward")%>" class="Forward"/>
	<%=htmlBody %>
<script language="JavaScript">
	function agree() {
		if(document.getElementById("agree").checked){
			document.getElementById("url").style.backgroundColor= "rgb(12,65,154)";
			document.getElementById("url").disabled = false;
		}else{
			document.getElementById("url").style.backgroundColor= "rgb(217,217,217)";
			document.getElementById("url").disabled = true;
		}
		return true;
	} 
</script>
</body>
</html>