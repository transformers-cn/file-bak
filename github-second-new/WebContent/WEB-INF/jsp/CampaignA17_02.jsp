<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ page errorPage="/WEB-INF/jsp/GlobalError.jsp"%>

<!DOCTYPE html>
<html lang="ja">
	<head>
		<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
		<title>SECOND PLUS導入キャンペーン</title>
		<link rel="stylesheet" href="css/base.structure.css">
		<link rel="stylesheet" href="css/base.component.css">
		<link rel="stylesheet" href="css/mod_parts.css">
		<link rel="stylesheet" href="css/system.css">
		<script src="js/tracking.js"></script>
		<script src="js/jquery-1.7.2.min.js"></script>
	</head>
	<body style="background: #FFF;">
		<form action="Campaign.do">
			<%
				String htmlBody = "";
				if(null != request.getAttribute("htmlBody")){
					htmlBody = (String)request.getAttribute("htmlBody");
				}
			 %>
			<% String SearchKey = (String)request.getAttribute("SearchKey"); %>
			<input type="hidden" name="SearchKey" value=<%= SearchKey%>>
			<input type="hidden" name="Forward" value="A17">
			<table align="center" style="margin:0 auto; letter-spacing: 2px; margin-top:15%;">
				<tr>
					<td align="left" valign="top">
						<table align="center"><tr><td align="left" valign="top">エントリー完了</td></tr></table>
					</td>
				</tr>
				<tr>
					<td align="left" valign="top">
						<table align="center"><tr><td align="left" valign="top">お手続きありがとうございました</td></tr></table>
					</td>
				</tr>
				<tr>
					<td style="height:90px; text-align:center;"><input class="gesecond-button-type-01" type="submit" value="戻る"></td>
				</tr>
			</table>
		<form>
	</body>
</html>
