<%
/**
*
* File Name: IpCheckRst.jsp (IncludeHeader)
*　　　　 
* Created: 2016/09/23
* Original Author: YinDedong
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/09/23		YinDedong		FX注文書対応_IPチェツク新規作成
**/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=Windows-31J">
<title>IPチェック用画面</title>
<link rel="stylesheet" href="css/mod_parts.css">
<script src="js/tracking.js"></script>
<script src="js/jquery-1.7.2.min.js"></script>
<script type="text/javascript">
</script>
<style>
div {
	margin-top:20px;
	position: absolute;
	left: 40%;
	top: 40%;
}
h2{
top:20%;
left:38%;
position: absolute;
}
</style>
</head>

<body style="background-color:#ffffff">
	<h2>正常にログインできました。</h2>
	<div>
		<input class="gesecond-button-type-01" type="button" id="chkBtn" value="戻る" onclick="javascript:history.back();"/>
	</div>
</body>
</html>
