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
		<title><%=SystemConstant.COMPANY_NAME%>　残債ローン</title>
		<script src="js/tracking.js"></script>
	</head>
	<body bgcolor="#FFFFFF" text="#000000">
		<html:form action="/m/zansaiLoan.do" >
			<bean:define id="AutoForm" name="LoanCalculateForm"/>
			<center>残債ﾛｰﾝ</center>
			<hr color="#0000FF"/>
			<logic:notEmpty name="errors">
				<font color="#0033FF">
					<logic:iterate id="error" name="errors">
				 		<bean:write name="error" /><br/>
					</logic:iterate>
				</font>
			</logic:notEmpty>
			以下の項目を入力してください｡<br/>
			<br/>
			<font color="#0000FF">◆</font>実質年率<br/>
			<input type="text" name="annualRate" istyle="4" size="6" maxlength="5"  value='<bean:write name="AutoForm" property="annualRate"/>'> %<br/>
			<font color="#0000FF">◆</font>お借入金額<br/>
			<input type="text" name="totalLoan" istyle="4" format="8N" mode = "numeric" size="10" maxlength="8"  value='<bean:write name="AutoForm" property="totalLoan"/>'> 円<br/>
			<font color="#0000FF">◆</font>お支払回数<br/>
			<input type="text" name="paymentCount" istyle="4" format="3N" mode = "numeric" size="4" maxlength="3"  value='<bean:write name="AutoForm" property="paymentCount"/>'> 回<br/>
			<font color="#0000FF">◆</font>お支払開始予定月<br/>
			<html:select name="AutoForm" property="paymentStartDate">
				<html:optionsCollection name="AutoForm" property="paymentStartMonthList" label="elementName" value="elementID"/>
			</html:select><br/>
			<font color="#0000FF">◆</font>ﾎﾞｰﾅｽ併用<br/>
			<html:radio name="AutoForm" property="bonusOption" value="1" />無<br/>
			<html:radio name="AutoForm" property="bonusOption" value="2" />有<br/>
			<font color="#0000FF">◆</font>ﾎﾞｰﾅｽ加算分の借入金額<br/>
			<input type="text" name="bonusLoan" istyle="4" format="8N" mode = "numeric" size="10" maxlength="8"  value='<bean:write name="AutoForm" property="bonusLoan"/>'> 円<br/>
			<font color="#0000FF">◆</font>ﾎﾞｰﾅｽ月加算開始月<br/>
			<html:select name="AutoForm" property="bonusStartDate">
				<html:optionsCollection name="AutoForm" property="bonusStartMonthList" label="elementName" value="elementID"/>
			</html:select><br/>
			<br/>
			<center>
				<html:hidden name="AutoForm" property="mode" value="CALCULATE"/>
				<html:submit value="計算" />
			</center>
			<br/>
			<hr color="#0000FF"/>
			<center><%=SystemConstant.COMPANY_NAME%></center>
		</html:form>
	</body>
</html:html>