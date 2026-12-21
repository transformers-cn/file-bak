<!-- Classification: GE Confidential -->
<?xml version="1.0" encoding="Windows-31J"?>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<%@ page contentType="text/html; charset=Windows-31J"%>
<%@ page import = "jp.co.gesc.base.constant.SystemConstant" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>

<html>
	<head>
		<title><%=SystemConstant.COMPANY_NAME%>　ローン計算</title>
		<meta http-equiv="Content-Type" content="text/html; charset=Windows-31J" />
		<script src="js/tracking.js"></script>
	</head>
	<body bgcolor="#FFFFFF" text="#000000">
		<center>ﾛｰﾝ計算</center>
		<hr color="#0000FF" />
		<font color="#0000FF">◆</font><html:link href="autoLoan.do?mode=INI">ｵｰﾄﾛｰﾝ(ｱﾄﾞｵﾝ)</html:link><br/>
		<font color="#0000FF">◆</font><html:link href="reformLoan.do?mode=INI">ﾘﾌｫｰﾑ(ｱﾄﾞｵﾝ)</html:link><br/>
		<font color="#0000FF">◆</font><html:link href="zansaiLoan.do?mode=INI">残債</html:link><br/>
		<br/>
		<hr color="#0000FF" />
		<center><%=SystemConstant.COMPANY_NAME%></center>
	</body>
</html>
