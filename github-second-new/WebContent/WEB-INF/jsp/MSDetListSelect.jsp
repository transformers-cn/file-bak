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
		<bean:define id="Shimeicd" name="Shimeicd" type="String" scope="request" />
		<center>携帯照会一覧画面</center>
		<center>明細選択</center>
			<hr color="#0000FF" />
			<bean:define id="sosinymd" name="MSDetListSelectForm" property="sosinymd" type="String" />
			<%=DateUtil.getYMD(sosinymd) %><br/>
			<logic:iterate id="item" name="timeList">
				<bean:define id="shimeicd" name="item" property="ankShimeicd" type="String"/>
				<bean:define id="sosinhms" name="item" property="ankSosinhms" type="String" />
				<bean:define id="seirino" name="item" property="ankSeirino" type="String" />
				<bean:define id="mosymd" name="item" property="ankMosymd" type="String" />
					<html:form action="/m/msDetails.do" method="post" >
						<html:hidden property="seirino" value="<%=seirino%>"/>
						<html:hidden property="mosymd" value="<%=mosymd%>"/>
						・<%=DateUtil.getTime(sosinhms) %> &nbsp;&nbsp;&nbsp;&nbsp;<html:submit><bean:write name="item" property="disAnkSeirino"/></html:submit><br/>
				  		<bean:write name="item" property="knjTsuchi"/><br/>
					</html:form>				

			</logic:iterate>
			<br/>
			<center>
				<html:form action="/m/msRefListSelect.do" method="post" >
						<html:hidden property="shimeicd" value="<%=Shimeicd %>"/>
						<html:submit>照会日選択</html:submit>
				</html:form>				
				<br/>
				<html:form action="/m/msLogin.do?mode=INI" method="post" >
					<html:submit>ログアウト</html:submit>
				</html:form>
				<br/>
			</center>
			<br/>
			<hr color="#0000FF" />
			<center><%=SystemConstant.COMPANY_NAME%></center>

	</body>
</html>
