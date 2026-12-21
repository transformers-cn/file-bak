<%
/**
*
* File Name: GlobalLayoutWeb1.jsp (GlobalLayoutWeb1)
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
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>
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
	<bean:define id="ALERT" name="ALERT" scope="request" type="String"/>
	<body leftmargin="0" topmargin="0" rightmargin="0" bottommargin="0" <%= ALERT %>>
	
		<table align="center" width="100%" height="100%">
			<tr>	
			    <td colspan="2" align="center" height="50px">
				    <!-- Header Info Start -->
					<!--  Time and Login Info Start  ---->
					<tiles:insert attribute='header'/>
			        <!-- Header Info End  -->
		        </td>	
			</tr>
			<tr>
				<td width="100%" height="100%" valign="top">
					<table width="100%" height="100%" align="center" valign="top">
						<tr align="left" valign="top">
							<td>
								<tiles:insert attribute='validation'/>
							</td>
						</tr>
						<tr align="center" valign="top">
							<td>
								<tiles:insert attribute='body'/>
							</td>
						</tr>
					</table>									    
			    </td>			
			</tr>
			<tr>
				<td colspan="2" align="center" height="50px">
				<!-- Footer Info Start -->
					<tiles:insert attribute='footer'/>
	            <!-- Footer Info End -->
	            </td>
			</tr>
		</table>
		
	</body>
</html>
