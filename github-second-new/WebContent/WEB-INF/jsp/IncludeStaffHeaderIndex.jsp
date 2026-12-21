<%
/**
*
* File Name: IncludeStaffHeader.jsp
*　　　　 
* Created: 2008/7/15
* Original Author: Will(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/06/05 06:10:54 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15			Will		新規作成
**/
%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %> 
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>

<%
	String isUser = (String) request.getSession().getAttribute("isUser");
	if (isUser == null) {
		
		isUser = "";
		
	}
%>
<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td align="left" valign="top">
			<img src="images/top1_GE_icon.jpg">
		</td>
	<td align="right"><img src="images/top2_Second.jpg"  ></td>
	</tr>
	<tr>
		<td colspan="2"><hr></td>
	</tr>
</table>
<script language="javascript">
function doLogout(){
	
	<% if ("1".equals(isUser)) { %>
		
		window.close();
		window.opener.close();
		
	<% } else { %>
	
		if(window.opener != null) {
			window.close();
			window.opener.location.href= "staffs.do";
		}else{
			location.href= "staffs.do";
		}
	
	<% } %>
	
}
</script>