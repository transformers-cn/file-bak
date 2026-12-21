<%
	 /**
	 * File Name: Campaign012_02.jsp 
	 *-----------------------------------------------------------
	 *　Version      When            Who            Why
	 *-----------------------------------------------------------
	 *	1.0			2016/01/28		shanyi	 	新規作成
	 **/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<!DOCTYPE html>
<html lang="ja">
	<head>
		<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
		<title>キャンペーンのご案内</title>
		<link rel="stylesheet" href="css/base.structure.css">
		<link rel="stylesheet" href="css/base.component.css">
		<link rel="stylesheet" href="css/mod_parts.css">
		<link rel="stylesheet" href="css/system.css">
		<script src="js/tracking.js"></script>
		<script src="js/jquery-1.7.2.min.js"></script>
		<script language="JavaScript">
			$(function(){
				//$('#bodyContent012_2').innerHTML=$('#htmlBody012_2').val();
			});
		</script>
	</head>
	<body>
		<form id="form1" action="Campaign.do">
			<%
				String htmlBody = "";
				if(null != request.getAttribute("htmlBody")){
					htmlBody = (String)request.getAttribute("htmlBody");
				}
			 %>
			<input type="hidden" name="SearchKey" value="<%= (String)request.getAttribute("SearchKey")%>">
			<input type="hidden" name="Forward" value="012">
			<input type="hidden" value="<%=htmlBody%>" id="htmlBody012_2"/>
			<div id="bodyContent012_2"></div>
		<form>
	</body>
</html>
