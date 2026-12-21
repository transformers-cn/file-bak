<%
/**
*
* File Name: showErrorMessage.jsp
*　　　　 
* Created: 2012/10/15
* Original Author: WangJiaQiang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2012/10/15$
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.0 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/10/15		WangYuanShen		新規作成
**/
%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>
<logic:notEmpty name="errors">
	<logic:iterate id="error" name="errors">
		<p class="gesecond-error" style="font-size:87.5%;line-height:1.5;font-weight: bold;">&nbsp;<bean:write name="error"/></p>
	</logic:iterate>
</logic:notEmpty>
