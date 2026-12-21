<%
/**
*
* File Name: GlobalLayout1.jsp (GlobalLayout1)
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
* $Revision: 1.3 $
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
		
		<link rel="stylesheet" href="css/base.structure.css">
		<link rel="stylesheet" href="css/base.component.css">
		<link rel="stylesheet" href="css/mod_parts.css">
		<!--[if IE]>
		<link rel="stylesheet" href="css/ie.css">
		<![endif]-->
		
		<script src="js/jquery-1.7.2.min.js"></script>
		<script src="js/jquery.ah-placeholder.js"></script>
		<script src="js/ui.js"></script>
		<script src="/js/validation.js"></script>
		<!--[if lt IE 9]>
		<script src="js/html5.js"></script>
		<![endif]-->	
	</head>
	<tiles:importAttribute name="currentPage" scope="session"/>
	<tiles:importAttribute name="title" scope="request"/>
	<bean:define id="ALERT" name="ALERT" scope="request" type="String"/>
	<body leftmargin="0" topmargin="0" rightmargin="0" bottommargin="0" <%= ALERT %>>
	
		<table align="center" width="100%" height="100%">
			<tr>	
			    <td colspan="2" align="center" height="70px">
				    <!-- Header Info Start -->
					<!--  Time and Login Info Start  ---->
					<tiles:insert attribute='header'/>
			        <!-- Header Info End  -->
		        </td>	
			</tr>
			<tr>
				<td width="67">					
				</td>
				<td align="left">
					<tiles:insert attribute='validation'/>
				</td>
			</tr>
			<tr>
				<td colspan="2" width="100%" height="100%" align="center" valign="top">					
				    <tiles:insert attribute='body'/>
			    </td>			
			</tr>
			<tr>
				<td colspan="2" align="center" height="100px">
				<!-- Footer Info Start -->
					<tiles:insert attribute='footer'/>
	            <!-- Footer Info End -->
	            </td>
			</tr>
		</table>
		
	</body>
</html>
