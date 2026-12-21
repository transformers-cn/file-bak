<%@page import="com.ibm.ws.webservices.xml.wassysapp.systemApp"%>
<%
/**
*
* File Name: gup_maintenance.jsp (GUP管理画面SSOID認証)
*　　　　 
* Created: 2015/07/31
* Original Author: Tomy Chen
*
* Classification: GE Confidential
*
**/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ page errorPage="/WEB-INF/jsp/GlobalError.jsp"%>
<%@ page import="jp.co.gesc.base.util.StringUtil"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%
	String ssoUserId = "";

	ssoUserId = StringUtil.nullToBlank(request.getHeader("SM_USER"));
	// Code for DEV
	String envType = (String)application.getAttribute("envType");
	if(StringUtil.isNotBlank(envType)){
		if("DEV".equalsIgnoreCase(envType) || "STG".equalsIgnoreCase(envType)){
			System.out.println("envType: " + envType);
			ssoUserId="212437822";
		}
	}
%>
<html:form action="GUPMaintenance.do" method="post">
<bean:define id="CommonForm" name="C001Form" />
	<input type="hidden" name="actType" value="login">
	<html:hidden name="CommonForm" property="ssoId" value="<%=ssoUserId %>"/>	
</html:form>
<script language="JavaScript" src="js/C001.js"></script>
<script language="JavaScript">
		validCheck();
</script>