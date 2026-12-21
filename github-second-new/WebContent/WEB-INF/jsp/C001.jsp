
<%
/**
*
* File Name: C001.jsp (ŽÐˆõƒƒOƒCƒ“)
*@@@@ 
* Created: 2008/7/15
* Original Author: Will(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/12/22 07:39:40 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.5 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*@Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15			Will		V‹Kì¬
*	2.0		2009/10/09			HUDONG		SBK:0006100054‘Î‰ž
*	3.0		2010/06/01			JIANGYUN	SSO‘Î‰ž
*	4.0		2015/01/06			SunJiaYang	ITOˆÄŒŠÇ—‰æ–Ê¨SECOND‚ÌŒ_–ñ‘o—Í‰æ–Ê‘JˆÚ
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
	
	ssoUserId = StringUtil.nullToBlank(
			request.getHeader("SM_USER"));
	// Code for DEV
	String envType = (String)application.getAttribute("envType");
	if(StringUtil.isNotBlank(envType)){
		if("DEV".equalsIgnoreCase(envType) || "STG".equalsIgnoreCase(envType)){
			System.out.println("envType: " + envType);
			//ssoUserId="321001712";
		}
	}
	// Mod By SunJiaYang For ITOˆÄŒŠÇ—‰æ–Ê¨SECOND‚ÌŒ_–ñ‘o—Í‰æ–Ê‘JˆÚ 2015/01/06 Start
	String mode = "";
	if (request.getSession().getAttribute("mode") != null) {
		mode = request.getSession().getAttribute("mode").toString();
	}
	// Mod By SunJiaYang For ITOˆÄŒŠÇ—‰æ–Ê¨SECOND‚ÌŒ_–ñ‘o—Í‰æ–Ê‘JˆÚ 2015/01/06 End
%>
<html:form action="C001.do" method="post">
<bean:define id="CommonForm" name="C001Form" />
	<input type="hidden" name="actType" value="login">
	<html:hidden name="CommonForm" property="ssoId" value="<%=ssoUserId %>"/>	
	<!-- Mod By SunJiaYang For ITOˆÄŒŠÇ—‰æ–Ê¨SECOND‚ÌŒ_–ñ‘o—Í‰æ–Ê‘JˆÚ 2015/01/06-->
	<input type="hidden" name="mode" value="<%=mode %>">

</html:form>
<script language="JavaScript" src="js/C001.js"></script>
<script language="JavaScript">

		validCheck();
</script>
