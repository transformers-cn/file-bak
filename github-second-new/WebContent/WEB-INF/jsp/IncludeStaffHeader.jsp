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
* Last Check In $Date: 2009/07/29 01:59:49 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.3 $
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
	<tr align="right">
		<td colspan="2">
			<font size="3" color="#8A8A8A">|</font>
			<html:link href="#" onclick="doMenu()" style="color: blue; text-decoration: underline; font-size:13px">メニュー</html:link>
			<font size="3" color="#8A8A8A"> |</font>
			<html:link href="#" onclick="doLogout()" style="color: blue; text-decoration: underline; font-size:13px">ログアウト</html:link>
			<font size="3" color="#8A8A8A"> |</font>
		</td>
	</tr>
</table>
<script language="javascript">
function doLogout(){

	<% if ("1".equals(isUser)) { %>
		location.href= "index.do?actType=logout"
		//window.close();
		//window.opener.closeAllSubWin();
		//window.opener.close();
		
	<% } else { %>
	
		if(window.opener != null) {
			//window.close();
			window.opener.location.href= "index.do?actType=logout";
			//window.opener.closeAllSubWin();
		} else {
			location.href= "index.do?actType=logout";
		}
	
	<% } %>
	
}
function doMenu(){
	window.close();
}
</script>