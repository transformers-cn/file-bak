<%
/**
*
* File Name: GlobalLayout2.jsp (GlobalLayout2)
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
<%@ page import = "jp.co.gesc.base.constant.SystemConstant" %>
<%@ page errorPage = "/WEB-INF/jsp/GlobalError.jsp" %>
<%@ taglib uri = "/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=Windows-31J">
		<title><%=SystemConstant.COMPANY_NAME%>　<tiles:getAsString name="title"/></title>
		<link href="css/Prototype.css" rel="stylesheet" type="text/css">
		<script src="js/tracking.js"></script>
		<SCRIPT language=JavaScript src="js/CommonFunction.js"></SCRIPT>
		<SCRIPT language=VbScript src="js/CheckStringData.vbs"></SCRIPT>
		<SCRIPT language=JavaScript src="js/ClientErrorMessage.js"></SCRIPT>
	</head>
	<tiles:importAttribute name="currentPage" scope="session"/>
	<tiles:importAttribute name="title" scope="request"/>
	<body>
		<table width="100%" height="100%" align="left" valign="top">
			<tr>
				<td align="left" valign="top">
					<tiles:insert attribute='validation'/>
					<tiles:insert attribute='body'/>
				</td>
			</tr>			
		</table>		
	</body>
</html>
