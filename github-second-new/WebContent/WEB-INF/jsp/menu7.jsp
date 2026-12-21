<%
/**
*
* File Name: menu7.jsp (menu7)
*　　　　 
* Created: 2009/11/27
* Original Author: HUDONG(DHC)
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
*	1.0		2009/11/27		HUDONG		新規作成
**/
%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<table border="0" align="center" width="100%" height="100%" CellPadding="0" CellSpacing="0">
	<tr vAlign="top">
		<td class="f12">
			<B><font color="red" ><span id="login_error_message">
			<logic:notEmpty name="errors">
				<logic:iterate id="error" name="errors">
					<bean:write name="error"/>
				</logic:iterate>
			</logic:notEmpty>
			</span></font></B>
		</td>
	</tr>
	<tr vAlign="top">
		<td>
			<b><font size= 2  color="red">
      		<span id ="errorinfo">
      		</span></font></b>
		</td>
	</tr>
</table>