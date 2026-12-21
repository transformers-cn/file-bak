<%
/**
*
* File Name: logout.jsp
*　　　　 
* Created: 2011/01/05
* Original Author: HUDONG(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/06/05 06:10:54 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2011/01/05			HUDONG		新規作成
*	2.0		2011/06/01			HUDONG		SBK[0008200006]対応
*	3.0		2012/09/20			LIYUN		GEA_SECOND改善
**/
%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@page import="jp.co.gesc.base.constant.SystemConstantMessage;"%>
<%
	//String root_host_sso = "";
	//root_host_sso = SystemConstantMessage.getPropertyString("ROOT_HOST_SSO");
%>
<html>
<!--[if IE]>
<link rel="stylesheet" href="css/ie.css">
<![endif]-->
<script src="js/tracking.js"></script>
<script src="js/jquery-1.7.2.min.js"></script>
<script src="js/jquery.ah-placeholder.js"></script>
	<head>
		<title>Logoff Page</title>
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
		<script language="javascript">
			function gotoSSO(){
			   	var bro=$.browser;
				if(bro.msie) {
					window.close();
				} else if (confirm("タブは表示中のWebページにより閉じられようとしています。\nこのタブを閉じますか？")) {
					window.opener=null;
					window.open('','_self');
					window.close();
				}
			
			/*
				var tempUrl = window.location.href;
				var tempIndex1 = tempUrl.indexOf("://");
				var tempIndex2 = tempUrl.indexOf("/",tempIndex1 + 3);
				var tempIndex3 = tempUrl.indexOf("/",tempIndex2 + 1);
				var url = tempUrl.substring(0,tempIndex3);
				url = "root_host_sso" + url + "/view.jsp";
				window.location.href = url;
			*/
			}
			
		</script>
	</head>
	<body onload="gotoSSO();"></body>
</html>