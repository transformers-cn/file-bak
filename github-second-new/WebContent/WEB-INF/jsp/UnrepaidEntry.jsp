<!-- Classification: GE Confidential -->
<?xml version="1.0" encoding="Windows-31J"?>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<%@ page contentType="text/html; charset=Windows-31J" %>
<%@ page import = "jp.co.gesc.base.constant.SystemConstant" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ page import="jp.co.gesc.base.util.NumberUtil" %>
<html:html>
	<head>
		<title><%=SystemConstant.COMPANY_NAME%>　残債ローン</title>
		<meta http-equiv="Content-Type" content="text/html; charset=Windows-31J" />
		<script src="js/tracking.js"></script>
	</head>
	<body bgcolor="#FFFFFF" text="#000000">
		<bean:define id="AutoForm" name="LoanCalculateForm"/>
		<bean:define id="paymentCount" name="AutoForm" property="paymentCount" type="String" />
		<bean:define id="bonusPaymentCount" name="AutoForm" property="bonusPaymentCount" type="String" />
		<bean:define id="totalLoan" name="AutoForm" property="totalLoan" type="String" />
		<bean:define id="bonusLoan" name="AutoForm" property="bonusLoan" type="String" />
		<center>残債ﾛｰﾝ(申込書記入例)</center>
		<hr color="#0000FF"/>
		<font color="#0000FF">◆差引残高</font><br/>
		<bean:write name="AutoForm" property="formatTotalLoan"/>円<br/>
		<font color="#0000FF">(内訳)毎月返済分</font><br/>
		<%=NumberUtil.formatNumber(Integer.toString(NumberUtil.toInt(totalLoan) - NumberUtil.toInt(bonusLoan)),"###,###") %>円<br/>
		<logic:equal name="AutoForm" property="bonusOption" value="2">
			<font color="#0000FF">(内訳)ﾎﾞｰﾅｽ月加算返済分</font><br/>
			<bean:write name="AutoForm" property="formatBonusLoan"/>円<br/>
		</logic:equal>
		<font color="#0000FF">◆実質年率</font><br/>
		<bean:write name="AutoForm" property="formatAnnualRate"/>%<br/>
		<font color="#0000FF">◆分割払手数料</font><br/>
		<bean:write name="AutoForm" property="formatHandlingCharge"/>円<br/>
		<font color="#0000FF">◆分割支払金合計</font><br/>
		<bean:write name="AutoForm" property="formatTotalPayment"/>円<br/>
		<font color="#0000FF">◆支払期間</font><br/>
		自 <bean:write name="AutoForm" property="formatPaymentStartDate"/><br/>
		至 <bean:write name="AutoForm" property="formatPaymentEndDate"/><br/>
		<font color="#0000FF">◆支払回数</font><br/>
		<bean:write name="AutoForm" property="formatPaymentCount"/>回<br/>
		<font color="#0000FF">◆</font>分割支払金<br/>
		<font color="#0000FF">(毎月分)</font><br/>
		<bean:write name="AutoForm" property="formatMonthlyPayment"/>円×<%= Integer.parseInt(paymentCount)-1 %>回<br/>
		<bean:write name="AutoForm" property="formatLastPayment"/>円(最終回)<br/>
		<logic:equal name="AutoForm" property="bonusOption" value="2">
			<font color="#0000FF">(ﾎﾞｰﾅｽ月加算)</font><br/>
			<bean:write name="AutoForm" property="formatBonusMonthlyPayment"/>円×<%= Integer.parseInt(bonusPaymentCount)-1 %>回<br/>
			<bean:write name="AutoForm" property="formatBonusLastPayment"/>円(最終回)<br/>
			<font color="#0000FF">(ﾎﾞｰﾅｽ月加算支払年月)</font><br/>
			<bean:write name="AutoForm" property="formatBonusStartDate"/><br/>
			<font color="#0000FF">(ﾎﾞｰﾅｽ月の組み合わせ)</font><br/>
			<bean:write name="AutoForm" property="formatBonusMonthCombination"/><br/>
		</logic:equal>
		<hr color="#0000FF"/>
		<font color="#0000FF">▲</font><html:link href="zansaiLoan.do?mode=INI">残債ﾛｰﾝﾄｯﾌﾟ</html:link><br/>
		<br/>
		<center><%=SystemConstant.COMPANY_NAME%></center>
	</body>
</html:html>
