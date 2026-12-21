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
		<title><%=SystemConstant.COMPANY_NAME%>　リフォーム</title>
		<script src="js/tracking.js"></script>
	</head>
	<body bgcolor="#FFFFFF" text="#000000">
		<html:form action="/m/reformLoan.do" >
			<bean:define id="AutoForm" name="LoanCalculateForm"/>
			<center>ﾘﾌｫｰﾑ</center>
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
			<input type="text" name="annualRate" istyle="4" size="6" maxlength="5" value='<bean:write name="AutoForm" property="annualRate"/>'> %<br/>
			<font color="#0000FF">◆</font>お借入金額<br/>
			<input type="text" name="totalLoan" istyle="4" format="8N" mode = "numeric" size="10" maxlength="8"  value='<bean:write name="AutoForm" property="totalLoan"/>'> 円<br/>
			<font color="#0000FF">◆</font>お支払回数<br/>
			<html:select name="AutoForm" property="paymentCount">
				<html:option value="6" >6</html:option>
				<html:option value="12" >12</html:option>
				<html:option value="18" >18</html:option>
				<html:option value="24" >24</html:option>
				<html:option value="30" >30</html:option>
				<html:option value="36" >36</html:option>
				<html:option value="42" >42</html:option>
				<html:option value="48" >48</html:option>
				<html:option value="54" >54</html:option>
				<html:option value="60" >60</html:option>
				<html:option value="66" >66</html:option>
				<html:option value="72" >72</html:option>
				<html:option value="78" >78</html:option>
				<html:option value="84" >84</html:option>
				<html:option value="90" >90</html:option>
				<html:option value="96" >96</html:option>
				<html:option value="102" >102</html:option>
				<html:option value="108" >108</html:option>
				<html:option value="114" >114</html:option>
				<html:option value="120" >120</html:option>
			</html:select> 回<br/>
			<font color="#0000FF">◆</font>ﾎﾞｰﾅｽ併用<br/>
			<html:radio name="AutoForm" property="bonusOption" value="1" />無<br/>
			<html:radio name="AutoForm" property="bonusOption" value="2" />有<br/>
			<font color="#0000FF">◆</font>ﾎﾞｰﾅｽ月加算額<br/>
			<input type="text" name="bonusMonthlyPayment" istyle="4" format="8N" mode = "numeric" size="10" maxlength="8"  value='<bean:write name="AutoForm" property="bonusMonthlyPayment"/>'> 円<br/>
			<br/>
			<center>
				<html:hidden name="AutoForm" property="mode" value="CALCULATE"/>
				<html:submit value="計算" />
			</center>
			<br/>
			<hr color="#0000FF"/>
		</html:form>
		<center><%=SystemConstant.COMPANY_NAME%></center>
	</body>
</html:html>
