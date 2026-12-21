<%
/**
*
* File Name: staffMemberMenu.jsp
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
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<link href="css/UsersStandardCommon.css" rel="stylesheet" type="text/css">
<link href="css/CostSheetG.css" rel="stylesheet" type="text/css">
<link href="css/style.css" rel="stylesheet" type="text/css">
<bean:define id="userAppliIDMap" name="USER_APP_INFO_KEY" property="appliIDs"/>

<form name="frmMenu" method="post" action="">
	<table width="100%" class="GEFSLeftNavi2" cellspacing="1" border="0">
		<tr>
			<td align="left" >
			   <div id = "nav2" >
					<ul class="closeRoot"><li><img src="images/arrow_down.gif" width="8" height="10" ><html:link href="javascript:doLogOut1()">STAFF ログアウト</html:link></li></ul>
					<ul class="openRoot"><li>&nbsp;<a>ストアコード入力</a></li></ul>
				</div>
			</td>
		</tr>
	</table>
</form>	
<script language="JavaScript">
function doLogOut1(){
	//window.closeAllSubWin();
	//window.location.href= "staffMember.do?mode=LOGOUT";
	
	document.forms[0].action = "staffMember.do?mode=LOGOUT";
	document.forms[0].submit();	
}
</script>