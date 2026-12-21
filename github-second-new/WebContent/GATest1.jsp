<%
/**
* File Name: GATest1.jsp
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2017/07/18		ShanYi			新規作成
**/
%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<!DOCTYPE html>
<html lang="ja">
	<head>
		<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
		<title>テスト画面１</title>
		<script src="js/jquery-1.7.2.min.js"></script>
		<!-- google analytics tool js-->
		<script src="js/Google_Analytics_GEA3.js"></script>
		<script language="javascript">
			function openWIn(flag)
			{
				//Google Analytics有
				if (flag == "Y") {
					//google analytics 対応 20140408 start
					sendEvents("geEventCommon","Google Analytics Test");
					//google analytics 対応 20140408 end
					window.location="GATest2.jsp?mode=Y";
					//document.forms[0].action = "GATest.do?mode=Y";
					
				//Google Analytics無
				}else if (flag == "N") {
					window.location="GATest2.jsp?mode=N";
					//document.forms[0].action = "GATest.do?mode=N";
				}
				//loadingWrapper();
				//document.forms[0].submit();	
			}
		</script>
	</head>
	<body>
		<input type=hidden id="GAstoreUserId" value="">
		<input type=hidden id="GAssoUserId" value="">
		<input type=hidden id="GAssostoreFlg" value="0">	<!-- 1：社内、　0：社外 -->
		<input type=hidden id="GAstoreId" value="">
		
		<div style="margin-top:30px; margin-left:30px;">
			<input type="button" value="sendEvents有" style="font-size:16px;" onclick="javascript:openWIn('Y');"/>
			<br><br>
			<input type="button" value="sendEvents無" style="font-size:16px;" onclick="javascript:openWIn('N');"/>
		</div>
	</body>
</html>
