<!-- Classification: GE Confidential -->
<?xml version="1.0" encoding="Windows-31J"?>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd"> 
<%@ page contentType="text/html; charset=Windows-31J" %>
<%@ page import = "jp.co.gesc.base.constant.SystemConstant" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>


<html>
	<head>
		<title><%=SystemConstant.COMPANY_NAME%>　携帯照会ログイン</title>
		<meta http-equiv="Content-Type" content="text/html; charset=Windows-31J" />
		<script src="js/tracking.js"></script>
	</head>
	<body bgcolor="#FFFFFF" text="#000000">
		<html:form action="/m/msLogin.do" method="post" >
		<bean:define id="Login" name="MSLoginForm"/>
		<logic:notEmpty name="detailsList">
			<bean:define id="shimeicd" name="detailsList" property="shimeicd" type="String"/>
			<bean:define id="seirino" name="detailsList" property="seirino" type="String" />		
			<bean:define id="mosymd" name="detailsList" property="mosymd" type="String" />
			<%
				if (shimeicd != null) {
					shimeicd = shimeicd.replaceAll(" ", "+");
				}else{
					shimeicd = "";
				}
				if (seirino != null) {
					seirino = seirino.replaceAll(" ", "+");
				}else{
					seirino = "";
				}
				if (mosymd != null) {
					mosymd = mosymd.replaceAll(" ", "+");
				}else{
					mosymd = "";
				}
			 %>	
			<html:hidden name="Login" property="shimeicd" value="<%=shimeicd %>"/>
			<html:hidden name="Login" property="seirino" value="<%=seirino %>"/>
			<html:hidden name="Login" property="mosymd" value="<%=mosymd %>"/>
			<html:hidden name="Login" property="mode" value="MDETA"/>
		</logic:notEmpty>
		<center>携帯照会ログイン</center>
		<hr color="#0000FF" />
		<logic:notEmpty name="errors">
				<font color="#0033FF">
					<logic:iterate id="error" name="errors">
				 		<bean:write name="error" /><br/>
					</logic:iterate>
				</font>
		</logic:notEmpty>
		<font>ユーザID：</font><br/>
		<input type="text" name="userId"　istyle="4" format="6N" mode = "numeric" style="height:26px;width:180px;" maxlength="9"  value='<bean:write name="Login" property="userId"/>'><br/>
		<font>パスワード：</font><br/>
		<input type="password" name="userPwd"　istyle="4" format="8x" mode = "alphabet" style="height:26px;width:180px;" maxlength="8"  value='<bean:write name="Login" property="userPwd"/>'><br/>
		<logic:empty name="detailsList">
			<html:hidden name="Login" property="mode" value="MSREF"/>
		</logic:empty>
		<center><html:submit value="ログイン" /></center>
		<br/>
		<hr color="#0000FF" />
		<center><%=SystemConstant.COMPANY_NAME%></center>
		</html:form>
	</body>
</html>
