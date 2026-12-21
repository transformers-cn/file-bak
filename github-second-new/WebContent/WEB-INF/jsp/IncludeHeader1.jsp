<%
/**
*
* File Name: IncludeHeader1.jsp (IncludeHeader1)
*　　　　 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 23:03:17 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.3 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15		WangJiaQiang		新規作成
*	2.0		2009/9/15		WANGZHEN			電話申込（メニュー）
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
<bean:define id="SanyoAgent" name="SanyoAgent" scope="session" type="String"/>
<%
	String isUser = (String) request.getSession().getAttribute("isUser");
	if (isUser == null) {
		
		isUser = "";
		
	}
	// ADD BY WANGZHEN FOR 電話申込（メニュー） START
	// ｽﾄｱｺｰﾄﾞ入力ｱﾝｶｰ利用可能フラグ
	String CanUseStoreInput="";
	if (request.getSession().getAttribute("CanUseStoreInput")!= null) {
		CanUseStoreInput = (String)request.getSession().getAttribute("CanUseStoreInput");
	}	
	// ADD BY WANGZHEN FOR 電話申込（メニュー） END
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

</script>
