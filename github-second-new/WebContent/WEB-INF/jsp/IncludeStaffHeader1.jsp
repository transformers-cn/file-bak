<%
/**
*
* File Name: IncludeStaffHeader1.jsp（社員ログイン）
*　　　　 
* Created: 2008/7/15
* Original Author: Will(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 23:02:29 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.3 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15			Will		新規作成
*	2.0		2009/10/20			HUDONG		電話申込（メニュー）
**/
%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %> 
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>

<%
	// ADD BY HUDONG FOR 電話申込（メニュー） START
	// ｽﾄｱｺｰﾄﾞ入力ｱﾝｶｰ利用可能フラグ
	String CanUseStoreInput="";
	// セッションに持っている"C002ForwardTo"の値は"C004"の場合に
	if (session.getAttribute("C002ForwardTo")!= null && "C004".equals((String)session.getAttribute("C002ForwardTo"))) {
		CanUseStoreInput = "1";
	}	
	// ADD BY HUDONG FOR 電話申込（メニュー） END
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
		<td  colspan="2">
			<!-- ADD BY HUDONG FOR 電話申込（メニュー） START -->
			<%if ("1".equals(CanUseStoreInput)) { %>
				<font size="3" color="#8A8A8A">|</font>
				<a href="./C002.do?mode=BACK" style="color: blue; text-decoration: underline; font-size:13px" >ストアコード入力</a>
				<!-- ADD BY HUDONG FOR 電話申込（メニュー） END -->
				<font size="3" color="#8A8A8A">|</font>
				<html:link href="#" onclick="doLogout()" style="color: blue; text-decoration: underline; font-size:13px">ログアウト</html:link>
				<font size="3" color="#8A8A8A">|</font>
			<%} %>
		</td>
	</tr>
</table>
<script language="javascript">
function doLogout(){
	//window.closeAllSubWin();
	window.location.href= "staffMember.do?mode=LOGOUT";	
}
</script>