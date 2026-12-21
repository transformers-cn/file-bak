<!-- Classification: GE Confidential -->
<?xml version="1.0" encoding="Windows-31J"?>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<%@ page contentType="text/html; charset=Windows-31J" %>
<%@ page import = "jp.co.gesc.base.constant.SystemConstant" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>

<html:html>
	<head>
	<meta http-equiv="Content-Type" content="text/html; charset=Windows-31J"/>
	<title><%=SystemConstant.COMPANY_NAME%>　オートローン</title>
	<script src="js/tracking.js"></script>
	</head>
	<body bgcolor="#FFFFFF" text="#000000">
		<center>ｵｰﾄﾛｰﾝ(申込書記入例)</center>
		<bean:define id="AutoForm" name="LoanCalculateForm"/>
		<bean:define id="paymentCount" name="AutoForm" property="paymentCount" type="String" />
		<hr color="#0000FF"/>
		<font color="#0000FF">◆差引残高</font><br/>
		<bean:write name="AutoForm" property="formatTotalLoan"/>円<br/>
		<font color="#0000FF">◆分割払手数料</font><br/>
		<bean:write name="AutoForm" property="formatHandlingCharge"/>円<br/>
		<font color="#0000FF">◆分割支払金合計</font><br/>
		<bean:write name="AutoForm" property="formatTotalPayment"/>円<br/>
		<font color="#0000FF">◆支払回数</font><br/>
		<bean:write name="AutoForm" property="formatPaymentCount"/>回<br/>
		<font color="#0000FF">◆第1回分割支払金</font><br/>
		<bean:write name="AutoForm" property="formatFirstPayment"/>円×1回<br/>
		<font color="#0000FF">◆第2回以降分割支払金</font><br/>		
		<bean:write name="AutoForm" property="formatMonthlyPayment"/>円×<%= Integer.parseInt(paymentCount)-1 %>回<br/>
		<logic:equal name="AutoForm" property="formatBonusOption" value="2">
			<font color="#0000FF">◆ﾎﾞｰﾅｽ月加算分割支払金</font><br/>
			<bean:write name="AutoForm" property="formatBonusMonthlyPayment"/>円×<bean:write name="AutoForm" property="formatBonusPaymentCount"/>回<br/>
		</logic:equal>
		<hr color="#0000FF"/>
		<font color="#0000FF">▲</font><html:link href="autoLoan.do?mode=INI">ｵｰﾄﾛｰﾝﾄｯﾌﾟ</html:link><br/>
		<br/>
		<center><%=SystemConstant.COMPANY_NAME%></center>
	</body>
</html:html>
