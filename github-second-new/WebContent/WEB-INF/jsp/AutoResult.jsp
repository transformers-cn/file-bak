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
		<meta http-equiv="Cache-Control" content="no-cache" />
		<title><%=SystemConstant.COMPANY_NAME%>　オートローン</title>
		<script src="js/tracking.js"></script>
	</head>
	<body bgcolor="#FFFFFF" text="#000000">
		<html:form action="/m/autoLoan.do" method="get">
			<bean:define id="AutoForm" name="LoanCalculateForm"/>
			<bean:define id="formatBonusPaymentCount" name="AutoForm" property="formatBonusPaymentCount" type="String"/>
			<bean:define id="paymentCount" name="AutoForm" property="paymentCount" type="String" />
			<html:hidden name="AutoForm" property="totalLoan" />
			<html:hidden name="AutoForm" property="paymentCount"/>
			<html:hidden name="AutoForm" property="bonusOption" />
			<html:hidden name="AutoForm" property="firstPayment" />
			<html:hidden name="AutoForm" property="monthlyPayment" />
			<html:hidden name="AutoForm" property="bonusMonthlyPayment" />
			<html:hidden name="AutoForm" property="bonusPaymentCount" />
			<html:hidden name="AutoForm" property="handlingCharge" />
			<html:hidden name="AutoForm" property="totalPayment" />
			<center>ｵｰﾄﾛｰﾝ(計算結果)</center>
			<hr color="#0000FF" />
			<logic:notEmpty name="errors">
				<font color="#0033FF"> 
					<logic:iterate id="error" name="errors">
						<bean:write name="error" /><br/>
					</logic:iterate>
				</font>
			</logic:notEmpty>
			<font color="#0000FF">◆</font>分割支払金<br/>
			<font color="#0000FF">(初回)</font><br/>
			<bean:write name="AutoForm" property="formatFirstPayment"/>円<br/>
			<font color="#0000FF">(第2回目以降)</font><br/>
			<bean:write name="AutoForm" property="formatMonthlyPayment"/>円×<%= Integer.parseInt(paymentCount)-1 %>回<br/>
			<logic:equal name="AutoForm" property="formatBonusOption" value="2">
				<font color="#0000FF">(ﾎﾞｰﾅｽ月加算)</font><br/>
				<bean:write name="AutoForm" property="formatBonusMonthlyPayment"/>円×<%= formatBonusPaymentCount%>回<br/>
			</logic:equal>
			<br/>
			<font color="#0000FF">◆分割払手数料</font><br/>
			<bean:write name="AutoForm" property="formatHandlingCharge"/>円<br/>
			<font color="#0000FF">◆分割支払金合計</font><br/>
			<bean:write name="AutoForm" property="formatTotalPayment"/>円<br/>
			<br/>
			<logic:empty name="errors">
				<center>
					<html:hidden name="AutoForm" property="mode" value="SHOWENTRY"/>
					<html:submit property="calculate" value="申込書記入例" /><br/>
				</center>
			</logic:empty>
		</html:form>
		<br/>
		<html:form action="/m/autoLoan.do" method="get">
			<bean:define id="intAnnualRate" name="AutoForm" property="intAnnualRate" type="String" />
			<bean:define id="intTotalLoan" name="AutoForm" property="intTotalLoan" type="String" />
			<bean:define id="intBonusMonthlyPayment" name="AutoForm" property="intBonusMonthlyPayment" type="String" />
			<html:hidden name="AutoForm" property="mode" value="RINI"/>
			<html:hidden name="AutoForm" property="annualRate" value="<%=intAnnualRate %>"/>
			<html:hidden name="AutoForm" property="totalLoan" value="<%=intTotalLoan %>"/>
			<html:hidden name="AutoForm" property="paymentCount" />
			<html:hidden name="AutoForm" property="bonusOption" />
			<html:hidden name="AutoForm" property="bonusMonthlyPayment" value="<%=intBonusMonthlyPayment %>"/>
			<center>
				<html:submit value="条件を変更" />
			</center>
		</html:form>
		<hr color="#0000FF"/>
		<font color="#0000FF">▲</font><html:link href="autoLoan.do?mode=INI">ｵｰﾄﾛｰﾝﾄｯﾌﾟ</html:link><br/>
		<br/>
		<center><%=SystemConstant.COMPANY_NAME%></center>
	</body>
</html:html>
