<%
/**
*
* File Name: IncludeHeaderNew.jsp (IncludeHeader)
*　　　　 
* Created: 2012/8/13
* Original Author: WangYuanShen(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2012/08/13 06:10:54 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.0 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/8/13		WangYuanShen		新規作成
**/
%>

<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %> 
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>

<bean:define id="ankStoreFlag" name="ankStoreFlag" scope="session" type="String"/>
<bean:define id="UserName" name="UserName" scope="session" type="String"/>
<bean:define id="StoreName" name="StoreName" scope="session" type="String"/>
<bean:define id="SanyoAgent" name="SanyoAgent" scope="session" type="String"/>

<!-- [[[ GESECOND-HEADER-AREA ]]] -->
	<div id="gesecond-global-header-area" class="gesecond-structure">
		<div class="gesecond-structure-content">
			<header>
				<div id="gesecond-global-header">
					<h1 id="gesecond-header-site-identity">
					    <!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 						<span id="gesecond-ge-capital-logo"><img src="images/header_logo_ge_capital.png" alt="SMFLキャピタル" /></span> -->
						<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
						<span id="gesecond-second-logo"><img src="images/header_logo_second.png" alt="SECOND PLUS Toral Service Site" /></span>
					</h1>
					<!-- 20170315 mod by shanyi for 窓口担当者の場合でも名前表示するように start -->
					<h1 id="gesecond-header-account-name" style="width: 400px;">
						<%if("0".equals(SanyoAgent)){ %>
							<span><%= StoreName %>&nbsp;&nbsp;<%= UserName %></span>様
						<%} else { %>
							<span><%= StoreName %></span>様
						<%} %>
						<%-- 
						<%if ("1".equals(ankStoreFlag)) { %>
							<span><%= StoreName %></span>様
						<%} else { %>
							<span><%= StoreName %>&nbsp;&nbsp;<%= UserName %></span>様
						<%} %>
						 --%>
					<!-- 20170315 mod by shanyi for 窓口担当者の場合でも名前表示するように end -->
					</h1>
				<!-- / #gesecond-global-header --></div>
			</header>
		<!-- /gesecond-structure-content --></div>
	<!-- /gesecond-structure --></div>
<!-- /[[[ GESECOND-HEADER-AREA ]]] -->