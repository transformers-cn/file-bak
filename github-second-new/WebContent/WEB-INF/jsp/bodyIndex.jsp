<%
/**
*
* File Name: bodyIndex.jsp (index.jsp)
*　　　　 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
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
*	1.0		2008/7/15		WangJiaQiang		新規作成
**/
%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %> 
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>
<%
	String IS02 = "";
	if (session.getAttribute("IS02") != null) {
		IS02 = (String)session.getAttribute("IS02");
	}
%>
<table  cellspacing="1" border="0">
	<tr>
		<td align="center">
			<img src="./images/second_ani.png" width="319" height="325">
		</td>
	</tr>
	<tr><td>&nbsp;</td></tr>
	<% if(!"".equals(IS02)) { %>
	<tr>
		<td align="center">
			<TEXTAREA ID=txtInfor style="font-size:10.5pt;font-weight:bolder;BORDER-BOTTOM:1px solid #C0C0C0;BORDER-LEFT:1px solid #C0C0C0;BORDER-RIGHT:1px solid #C0C0C0;BORDER-TOP:1px solid #C0C0C0;" readOnly="true" ROWS="15" COLS="110"><%=IS02%></TEXTAREA>
		</td>
	</tr>
	<% } %>
</table>

