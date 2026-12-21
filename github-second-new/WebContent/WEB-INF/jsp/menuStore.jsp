<%
/**
*
* File Name: menuStore.jsp (menuStore)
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
<%
	String isUser = (String) request.getSession().getAttribute("isUser");
	if (isUser == null) {
		
		isUser = "";
		
	}
%>
<bean:define id="userAppliIDMap" name="USER_APP_INFO_KEY" property="appliIDs"/>
<link href="css/UsersStandardCommon.css" rel="stylesheet" type="text/css">
<link href="css/CostSheetG.css" rel="stylesheet" type="text/css">
<link href="css/style.css" rel="stylesheet" type="text/css">
<bean:define id="storeFlg" name="storeFlg" scope="session" type="String"/>

<script language="JavaScript">

function vfunOpenMenu(vstrMenuName) {
  	
		switch(vstrMenuName) {
		
			case '1':

				vfunClearMenu("a");

				document.getElementById("a").innerHTML = '<ul class="openRoot"><li><img src="images/arrow_down.gif" width="8" height="10" ><a name="1" href="javascript:vfunCloseMenu(\'1\')">各種変更</a></li></ul>';

				document.getElementById("a1").innerHTML = '<ul class="closeSubMenu"><li><img src="images/arrow_right.gif" width="8" height="10" ><a href="javascript:vfunOpenMenu(\'2\')">ご担当者</a></li></ul>';
				document.getElementById("a2").innerHTML = '<ul class="closeSubMenu"><li><img src="images/arrow_right.gif" width="8" height="10" ><a href="./ChangeYourPasswordView.html" target="main">パスワード</a></li></ul>';
				document.getElementById("a3").innerHTML = '<ul class="closeSubMenu"><li><img src="images/arrow_right.gif" width="8" height="10" ><a href="./MainteMailView.html" target="main">メールアドレス変更</a></li></ul>';

				break;

			case '2':

				vfunClearMenu("a1");

				document.getElementById("a1").innerHTML = '<ul class="openSubMenu"><li><img src="images/arrow_down.gif" width="8" height="10" ><a href="javascript:vfunCloseMenu(\'2\')">ご担当者</a></li></ul>';

				document.getElementById("a11").innerHTML = '<ul class="subMenu2"><li><img src="images/arrow_right.gif" width="8" height="10" ><a href="./MainteYourEmployeesSelectView.html" target="main">照　会</a></li></ul>';
				document.getElementById("a12").innerHTML = '<ul class="subMenu2"><li><img src="images/arrow_right.gif" width="8" height="10" ><a href="./MainteYourEmployeesSelectView_upd.html" target="main">変　更</a></li></ul>';
				document.getElementById("a13").innerHTML = '<ul class="subMenu2"><li><img src="images/arrow_right.gif" width="8" height="10" ><a href="./MainteYourOneEmployeeBusters.html" target="main">追　加</a></li></ul>';
				document.getElementById("a14").innerHTML = '<ul class="subMenu2"><li><img src="images/arrow_right.gif" width="8" height="10" ><a href="./MainteYourEmployeesSelectView_delet.html" target="main">削　除</a></li></ul>';
				document.getElementById("a15").innerHTML = '<ul class="subMenu2"><li><img src="images/arrow_right.gif" width="8" height="10" ><a href="./MainteYourEmployeesSelectView_clear.html" target="main">パスワード初期化</a></li></ul>';

				break;
			}
}

function vfunClearMenu(vstrMenuSpanName) {
	document.getElementById(vstrMenuSpanName).innerHTML = '';
}

function vfunCloseMenu(vstrMenuName) {

	switch(vstrMenuName) {
		
	   case '1':
	   /**document.getElementById("a").innerHTML = '<ul class="closeRoot"><li><img src="images/arrow_right.gif" width="8" height="10" ><a name="1" href="javascript:vfunOpenMenu(\'1\')">各種変更</a></li></ul>';
	   document.getElementById("a1").innerHTML = '';
	   document.getElementById("a2").innerHTML = '';
	   document.getElementById("a3").innerHTML = '';

	   document.getElementById("a11").innerHTML = '';
	   document.getElementById("a12").innerHTML = '';
	   document.getElementById("a13").innerHTML = '';
	   document.getElementById("a14").innerHTML = '';
	   document.getElementById("a15").innerHTML = ''; */

	   document.frmMenu.action = "index.do";
	   document.frmMenu.submit();

	   break;

	   case '2':

	   document.getElementById("a1").innerHTML = '<ul class="closeSubMenu"><li><img src="images/arrow_right.gif" width="8" height="10" ><a href="javascript:vfunOpenMenu(\'2\')">ご担当者</a></li></ul>';
	   

	   document.getElementById("a11").innerHTML = '';
	   document.getElementById("a12").innerHTML = '';
	   document.getElementById("a13").innerHTML = '';
	   document.getElementById("a14").innerHTML = '';
	   document.getElementById("a15").innerHTML = '';  
	
	  document.frmMenu.action = "index.do";
	  document.frmMenu.submit();

	  break;

	}

}
function goLogin() {

	document.frmMenu.target = "_top";
	document.frmMenu.action = "./top.html";
	document.frmMenu.submit();

}

var storeflag = <%=storeFlg%> ;
if (storeflag == 1){
	window.history.forward(1);
}

function redisplay(msg) {
	alert(msg);
}

function doLogout(){
	
	<% if ("1".equals(isUser)) { %>
		location.href= "staffMember.do?mode=LOGOUT";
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
</script>
<form name="frmMenu" method="post" action="">

	<table width="100%" class="GEFSLeftNavi2" cellspacing="1" border="0">
		<tr width="100%" height="100%" align="left" valign="top">
			<td width="100%" height="100%" align="left" valign="top">
			
			<input type="hidden" name="RequestFlag" value="" />
			<div id="nav2">
			 <ul class="openRoot"><li><img src="images/arrow_down.gif" width="8" height="10" >取扱店選択</li></ul>
			 <ul class="closeRoot"><li><img src="images/arrow_down.gif" width="8" height="10" ><a href="javascript:doLogout()" >ログアウト</a></li></ul>
			</div>
		</td>
	</tr>
	</table>
</form>
