<%
/**
* File Name: GATest2.jsp
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2017/07/18		ShanYi			新規作成
**/
%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<!DOCTYPE html>
<html lang="ja">
	<head>
		<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
		<title>テスト画面２</title>
	</head>
	<body>
		<%String mode = request.getParameter("mode"); %>
		<div style="margin-top:30px; margin-left:30px;">
			<%if("Y".equals(mode)){ %>
				<span style="font-size:18px;">Google_Analytics_GEA3.jsのsendEventsを利用しています。</span>
			<%} else if("N".equals(mode)){ %>
				<span style="font-size:18px;">Google_Analytics_GEA3.jsのsendEventsを利用していません。</span>
			<%} %>
			<br><br><br>
			<input type="button" value="戻る" onclick="window.location='GATest1.jsp'" style="font-size:16px; width:100px;" />
		</div>
	</body>
</html>
