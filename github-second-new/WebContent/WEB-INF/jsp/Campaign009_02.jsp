<%
	 /**
	 * File Name: Campaign005_02.jsp (料率特別対応申込完了画面)
	 *　　　　 
	 * Created: 2016/01/14
	 * Original Author: shanyi
	 *
	 * Classification: GE Confidential
	 * 
	 *-----------------------------------------------------------
	 *　Version      When            Who            Why
	 *-----------------------------------------------------------
	 *	1.0			2016/01/14		shanyi	 	新規作成
	 **/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ page errorPage="/WEB-INF/jsp/GlobalError.jsp"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>

<!DOCTYPE html>
<html lang="ja">
	<head>
		<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
		<title>問合せフォーム</title>
		<link rel="stylesheet" href="css/base.structure.css">
		<link rel="stylesheet" href="css/base.component.css">
		<link rel="stylesheet" href="css/mod_parts.css">
		<link rel="stylesheet" href="css/system.css">
		
		<script src="js/tracking.js"></script>
		<script src="js/jquery-1.7.2.min.js"></script>
		<script language="JavaScript">
			$(function(){
				//$('#bodyContent009_2').innerHTML=$('#htmlBody009_2').val();
			});
		</script>
	</head>
	<body style="width:100%;">
		<form id="form1" action="Campaign.do">
			<%
				String htmlBody = "";
				if(null != request.getAttribute("htmlBody")){
					htmlBody = (String)request.getAttribute("htmlBody");
				}
			 %>
		 
			<% String SearchKey = (String)request.getAttribute("SearchKey"); %>
			<input type="hidden" name="SearchKey" value=<%= SearchKey%>>
			<input type="hidden" name="Forward" value="009">
			
			<input type="hidden" value="<%=htmlBody%>" id="htmlBody009_2"/>
		
			<div id="bodyContent009_2"></div>
		<form>
	</body>
</html>
