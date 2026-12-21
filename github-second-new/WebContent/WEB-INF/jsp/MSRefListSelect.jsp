<!-- Classification: GE Confidential -->
<?xml version="1.0" encoding="Windows-31J"?>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd"> 
<%@ page contentType="text/html; charset=Windows-31J" %>
<%@ page import = "jp.co.gesc.base.constant.SystemConstant" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ page import="jp.co.gesc.base.util.DateUtil" %>

<html>
	<head>
		<title><%=SystemConstant.COMPANY_NAME%>　携帯照会一覧画面</title>
		<meta http-equiv="Content-Type" content="text/html; charset=Windows-31J" />
		<script src="js/tracking.js"></script>
	</head>
	<body bgcolor="#FFFFFF" text="#000000">
			<center>携帯照会一覧画面</center>
			<center>照会日選択</center>
			<hr color="#0000FF" />
			<logic:notEmpty name="errors">
				<font color="#0033FF">
					<logic:iterate id="error" name="errors">
				 		<bean:write name="error" /><br/>
					</logic:iterate>
				</font>
			</logic:notEmpty>
			<logic:notEmpty name="dateList">
				<logic:iterate id="item" name="dateList">
					<bean:define id="sosinymd" name="item" property="ankSosinymd" type="String" />
					<%String Shimeicd = (String)request.getAttribute("Shimeicd"); %>
					<html:form action="/m/msDetListSelect.do" method="post" >
						<html:hidden property="sosinymd" value="<%=sosinymd%>"/>
						<html:hidden property="shimeicd" value="<%=Shimeicd%>"/>
						・<%=DateUtil.getYMD(sosinymd) %>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<html:submit style="width:50px"><bean:write name="item" property="countNum"/>件</html:submit>
					</html:form>
					
				</logic:iterate>
			</logic:notEmpty>
			<br/>
			<center>
				<html:form action="/m/msLogin.do?mode=INI" method="post" >
					<html:submit>ログアウト</html:submit>
				</html:form>
				
			</center>
			<br/>
			<hr color="#0000FF" />
			<center><%=SystemConstant.COMPANY_NAME%></center>
	</body>
</html>
