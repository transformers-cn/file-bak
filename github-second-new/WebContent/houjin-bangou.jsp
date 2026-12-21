<%
/**
*
* File Name: houjin-bangou.jsp (国税庁法人番号サイトを自動遷移)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2019/11/25		ShanYi			新規作成
**/
%>
<%@ page language="java" contentType="text/html; charset=Windows-31J" pageEncoding="Windows-31J"%>
<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=Windows-31J">
	<title></title>
	<script src="js/tracking.js"></script>
	<script type="text/javascript">
		function gotoHoujinBangouSide() {
			window.location.href= "https://www.houjin-bangou.nta.go.jp/";
		}
	</script>
</head>
<body onload="gotoHoujinBangouSide();">
</body>
</html>