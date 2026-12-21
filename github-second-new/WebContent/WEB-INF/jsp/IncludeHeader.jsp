<%
/**
*
* File Name: IncludeHeader.jsp (IncludeHeader)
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

<bean:define id="ankStoreFlag" name="ankStoreFlag" scope="session" type="String"/>
<bean:define id="StoreName" name="StoreName" scope="session" type="String"/>
<bean:define id="UserName" name="UserName" scope="session" type="String"/>
<bean:define id="storeFlg" name="storeFlg" scope="session" type="String"/>
<bean:define id="CanUseShiharai" name="CanUseShiharai" scope="session" type="String"/>
<bean:define id="CanUseMousikomi" name="CanUseMousikomi" scope="session" type="String"/>
<bean:define id="CanUsePay" name="CanUsePay" scope="session" type="String"/>
<%
String loginFrom = (String) request.getSession().getAttribute("loginFrom");
if (loginFrom == null) {
	
	loginFrom = "";
	
}
String isStoreFlg = (String) request.getSession().getAttribute("isStoreFlg");
if (isStoreFlg == null) {
	
	isStoreFlg = "";
	
}
String isUser = (String) request.getSession().getAttribute("isUser");
if (isUser == null) {
	
	isUser = "";
	
}
%>
<bean:define id="SanyoAgent" name="SanyoAgent" scope="session" type="String"/>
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
   		<td> </td>
		<td>
			<font size="3" color="#8A8A8A">|</font>
			<%if ("1".equals(CanUseShiharai)) {%>
				<logic:equal name="currentPage" value="A006">
					契約内容一覧照会
				</logic:equal>
				<logic:notEqual name="currentPage" value="A006">
					<a href="./A006L.do?mode=INI">契約内容一覧照会</a>
				</logic:notEqual>
			<%} else { %>
				<a href="javascript:alert('ご利用権限ないため使用できません')" >契約内容一覧照会</a>
			<%} %>	
			<font size="3" color="#8A8A8A">|</font>
			<%if ("1".equals(CanUseMousikomi)) { %>
				<logic:equal name="currentPage" value="A007">
					申込内容一覧照会
				</logic:equal>
				<logic:notEqual name="currentPage" value="A007">
					<a href="./A007L.do?mode=INI">申込内容一覧照会</a>
				</logic:notEqual>
			<%} else { %>
				<a href="javascript:alert('ご利用権限ないため使用できません')" >申込内容一覧照会</a>
			<%} %>
			<font size="3" color="#8A8A8A">|</font>
			<%if ("1".equals(CanUsePay)) { %>
				<logic:equal name="currentPage" value="A008L">
					支払予定実績照会
				</logic:equal>
				<logic:notEqual name="currentPage" value="A008L">
					<a href="./A008L.do">支払予定実績照会</a>
				</logic:notEqual>
			<%} else { %>
			<a href="javascript:alert('ご利用権限ないため使用できません')" >支払予定実績照会</a>
			<%} %>
			<font size="3" color="#8A8A8A">|</font>
			<a href="javascript:doMenu()">メニュー</a> 
			<%if ("1".equals(storeFlg)) { %>
			<font size="3" color="#8A8A8A">|</font >
			<a href="store.do?stoFlg=RESET&actType=appEnd">取扱店選択</a>
			<%} %>			
		</td>
   </tr>
</table>
<TABLE Width="100%" Border="0" CellSpacing="0" CellPadding="0">
	<TR>
		<TD> 
			<TABLE Width="100%" Border="0" CellSpacing="0" CellPadding="0">
			<TR>
				<TD> 
					<TABLE width="100%" border="0" cellspacing="0" cellpadding="0" background="<%=request.getContextPath() %>/images/line.gif">
						<TR> 
							<TD width="300"><IMG src="<%=request.getContextPath() %>/images/shopservice.gif" width="275" height="31" alt="お取扱店様向けサービス"></TD>
							<TD  align = "left">
								<!-- 20170315 mod by shanyi for 窓口担当者の場合でも名前表示するように start -->
								<%if("0".equals(SanyoAgent)){ %>
									<font size = 2><b> <%= StoreName %>&nbsp;&nbsp;<%= UserName %>&nbsp;様 </b></font>
								<%} else { %>
									<font size = 2><b> <%= StoreName %>&nbsp;&nbsp;様 </b></font>
								<%} %>
								<%-- 
								<%if ("1".equals(ankStoreFlag)) { %>
									<font size = 2><b> <%= StoreName %>&nbsp;&nbsp;様 </b></font>
								<%} else { %>
									<font size = 2><b> <%= StoreName %>&nbsp;&nbsp;<%= UserName %>&nbsp;様 </b></font>
								<%} %> --%> 
								<!-- 20170315 mod by shanyi for 窓口担当者の場合でも名前表示するように end -->
							</TD>
						</TR>
					</TABLE>
				</TD>
			</TR>
			</TABLE>
		</TD>
	</TR>
</TABLE>
<script language="javascript">

function doMenu(){
	window.location.href= "APPEND.do";
	window.close();
}

</script>



