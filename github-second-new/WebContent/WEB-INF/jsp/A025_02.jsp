<%
/**
*
* File Name: suA025.jsp (お問い合わせ窓口)
*　　　　 
* Created: 2012/8/21
* Original Author: WangGuangHui(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date:  $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.0 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/8/21		  WangGuangHui	   新規作成
*	2.0		2012/8/21		  WangGuangHui	   GEA_SECOND改善
**/
%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>
<!DOCTYPE html>
<bean:define id="mes" name="mes" scope="request" type="String"/>
<html:form action="/A025.do">
<html:hidden name="A025Form" property="mode"/>
<html lang="ja">
	<head>
		<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
		<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 		<title>お問い合わせ | SMFLキャピタル SECOND PLUS</title> -->
		<title>お問い合わせ | 三井住友ファイナンス＆リース SECOND PLUS</title>
		<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
		<link rel="stylesheet" href="css/base.structure.css">
		<link rel="stylesheet" href="css/base.component.css">
		<link rel="stylesheet" href="css/mod_parts.css">	
		<!--[if IE]>
		<link rel="stylesheet" href="css/ie.css">
		<![endif]-->	
		<script src="js/tracking.js"></script>
		<script src="js/jquery-1.7.2.min.js"></script>
		<script src="js/jquery.ah-placeholder.js"></script>
		<script src="js/ui.js"></script>
		<script src="js/A025_validation.js"></script>	
		<script src="js/CommonFunction.js"></script>	
		<!--[if lt IE 9]>
		<script src="js/html5.js"></script>
		<![endif]-->
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->
	
	</head>
	<body id="gesecond-contact-us">
		<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
		<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
		<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
		<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
		<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
		<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
		<!-- [[[ GESECOND-HEADER-AREA ]]] -->
		<jsp:include page="IncludeHeaderNew.jsp"></jsp:include>	
		<!-- /[[[ GESECOND-HEADER-AREA ]]] -->
		<!-- [[[ GESECOND-MAIN-AREA ]]] -->
			<div id="gesecond-main-area" class="gesecond-structure">
				<div class="gesecond-structure-content">
						<div id="gesecond-main-area-header">
							<header id="gesecond-heading-lvl01">
								<h1><img src="images/contact_ttl.png" alt="お問い合わせ" /></h1>
							</header>
						<!-- / #gesecond-main-area-header --></div><br/><br/><br/>
							<div class="gesecond-form-footer-A01">
								<p class="gesecond-error" style="font-size:125%;line-height:1.5;font-weight: bold;">&nbsp;<%= mes %></p>
							</div><br/><br/><br/> 
						<div class="gesecond-form-footer-A01">
							<div class="gesecond-form-footer-center">
								<html:button style="font-size: 13px" styleClass="formValidate googleEventBtn" property="textfieldNameS" onclick="doSubmit();">戻　  る</html:button>
							<!-- / .gesecond-form-footer-center --></div>	
						<!-- / .gesecond-form-footer-A01 --></div>	
				<!-- /gesecond-structure-content --></div>
			<!-- / #gesecond-main-area .gesecond-structure --></div>
		<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
	</body>
<script language="JavaScript">
function doSubmit() {
	document.forms["A025Form"].action = "A025.do?mode=INI";
	document.forms["A025Form"].submit();
}
</script>
</html>
</html:form>