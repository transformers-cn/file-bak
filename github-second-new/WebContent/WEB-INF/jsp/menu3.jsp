<%
/**
*
* File Name: menu3.jsp (menu3)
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
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<link href="css/UsersStandardCommon.css" rel="stylesheet" type="text/css">
<link href="css/CostSheetG.css" rel="stylesheet" type="text/css">
<link href="css/style.css" rel="stylesheet" type="text/css">
<bean:define id="userAppliIDMap" name="USER_APP_INFO_KEY" property="appliIDs"/>

	<table width="100%" class="GEFSLeftNavi2" cellspacing="1" border="0">
		<tr width="100%" height="100%" align="left" valign="top">
			<td width="100%" height="100%" align="left" valign="top">
				
				<div id="nav2">
				
				<ul class="closeRoot"><li><img src="images/arrow_down.gif" width="8" height="10" ><a href="index.do">ログアウト</a></li></ul>
				<ul class="openRoot"><li>個人情報取扱について</li></ul>
				
				</div>
			</td>
		</tr>
	</table>
	

