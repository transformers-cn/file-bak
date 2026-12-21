<%
	 /**
	 * File Name: Campaign002.jsp (料率特別対応申込完了画面)
	 *　　　　 
	 * Created: 2015/11/17
	 * Original Author: shanyi
	 *
	 * Classification: GE Confidential
	 * 
	 *-----------------------------------------------------------
	 *　Version      When            Who            Why
	 *-----------------------------------------------------------
	 *	1.0			2015/11/17		shanyi	 	新規作成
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
		<title>料率相談フォーム</title>
		<link rel="stylesheet" href="css/base.structure.css">
		<link rel="stylesheet" href="css/base.component.css">
		<link rel="stylesheet" href="css/mod_parts.css">
		<link rel="stylesheet" href="css/system.css">
		<script src="js/tracking.js"></script>
	</head>
	<body style="width:100%;">
		<form id="form1" action="Campaign.do">
			<% String SearchKey = (String)request.getAttribute("SearchKey"); %>
			<input type="hidden" name="SearchKey" value=<%= SearchKey%>>
			<input type="hidden" name="Forward" value="002">
			
			<table style="margin:0 auto;">
				<tr>
					<td style="height:150px;"></td>
				</tr>
				<tr>
					<td style="height:30px;"><span style="margin-left:30px;">料率相談フォーム利用のご連絡ありがとうございます。</span></td>
				</tr>
				<tr>
					<td style="height:30px;"><span style="margin-left:30px;">担当セールスからご連絡させて頂きますので、少々お待ちください。</span></td>
				</tr>
				<tr>
					<td style="height:200px; text-align:center;"><input class="gesecond-button-type-01 googleEventBtn" type="submit" value="続ける"></td>
				</tr>
			</table>
		<form>
	</body>
</html>
