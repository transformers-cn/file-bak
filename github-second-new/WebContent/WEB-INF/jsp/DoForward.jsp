<%
/**
*
* File Name: A003.jsp (同意文言)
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
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<bean:define id="currentPage" name="currentPage" scope="session" type="String"/>
<form name="frmMenu" method="post">

</form>
<table align="left">
	<tr>
		<% if ("A008L".equals(currentPage)) {%>
		<td> <font size="2" color = "blue">支払日別情報を検索しています．．．。</font></td>
		<%} else if ("A006".equals(currentPage)) {%>
		<td> <font size="2" color = "blue">契約内容一覧照会を遷移しています．．．。</font></td>
		<%} else if ("A007".equals(currentPage)) {%>
		<td> <font size="2" color = "blue">申込内容一覧照会を遷移しています．．．。</font></td>
		<%} %>
		
	</tr>
</table>

<script language="JavaScript">
	
window.onload = function() {
	var currentPage = '<%=currentPage%>';

	if (currentPage == "A008L") {

		document.forms[0].action = "A008.do?mode=SEL";
		
	} else if (currentPage == "A006") {

		document.forms[0].action = "A006.do?mode=INI";

	} else if (currentPage == "A007") {

		document.forms[0].action = "A007.do?mode=INI";
		
	} else if (currentPage == "C002L") {

		document.forms[0].action = "C002.do?mode=BACK";
		
	}

	document.forms[0].submit();
}	
</script>
