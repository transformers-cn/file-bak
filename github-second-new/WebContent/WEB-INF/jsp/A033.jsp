<%
//Classification: GE Confidential
/**
*
* File Name: A032.jsp (ＷＥＢ申込(申込変更完了画面)jsp)
*　　　　 
* Created: 2012/9/15
* Original Author: CuiShunlin(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:45:59 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/9/15		CuiShunlin		新規作成
**/
%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ page import="jp.co.gesc.base.constant.SystemConstant"%>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@ taglib uri = "/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<!DOCTYPE html>
<html lang="ja">
<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 	<title>申込変更完了画面 | SMFLキャピタル SECOND PLUS</title> -->
	<title>申込変更完了画面 | 三井住友ファイナンス＆リース SECOND PLUS</title>
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
	
	<link rel="stylesheet" href="css/base.structure.css">
	<link rel="stylesheet" href="css/base.component.css">
	<link rel="stylesheet" href="css/mod_parts.css">
	<!--[if IE]>
	<link rel="stylesheet" href="css/ie.css">
	<![endif]-->

	<script src="js/tracking.js"></script>
	<script src="js/jquery-1.7.2.min.js"></script>
	<!-- +localScript -->
	<script src="js/inputSelector.js"></script>
	<!-- +/localScript -->
	
	<script src="js/jquery.ah-placeholder.js"></script>
	
	<script src="js/ui.js"></script>
	<script language="JavaScript" src="js/A033.js"></script>
	<script language="JavaScript" src="js/CommonFunction.js"></script>
	<!--[if lt IE 9]>
	<script src="js/html5.js"></script>
	<![endif]-->
	<style>
		div.gesecond-structure p.gesecond-complete-message a{ text-decoration:none;}
		div.gesecond-structure p.gesecond-complete-message a:hover{ text-decoration:underline;}
	</style>
	
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->
	
</head>

<body id="web-application-05">
	<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
	<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
	<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
	<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
	<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
	<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->

	<jsp:include page="IncludeHeaderNew.jsp"></jsp:include>
	
	<!-- [[[ GESECOND-MAIN-AREA ]]] -->
	<div id="gesecond-main-area" class="gesecond-structure">
		<div class="gesecond-structure-content">
		<html:form action="/A031.do">
			<bean:define id="CommonForm" name="A031Form" />
			<html:hidden name="CommonForm" property="mode" />
			<div id="gesecond-main-area-header">
				<header id="gesecond-heading-lvl01">
					<h1><img src="images/h1_ttl_033.png" alt="審査申込" /></h1>
				</header>
			</div><!-- / #gesecond-main-area-header -->
		
			<div id="gesecond-complete-message-area">
				<header>
				<h1>申込情報変更完了</h1>
				</header>
				<p class="gesecond-complete-message">
					申込情報変更の受付を完了しました。<br />
					申込のステータスは　<a id="goSview" style="cursor: pointer;"><b>申込内容・契約手続</b></a>　画面からご確認いただけます。
				</p>
				<p class="gesecond-complete-time">
					受付日時：<bean:write name="CommonForm" property="mousikomi.updateTime"/>
				</p>
			</div><!-- / #gesecond-complete-message-area -->
			<div class="gesecond-form-footer-A01">
				<div class="gesecond-form-footer-center2">
					<input type="button" class="googleEventBtn" id="goBackToList" value="申込照会へ" />
				</div><!-- / .gesecond-form-footer-center -->
			</div><!-- / .gesecond-form-footer-A01 -->
		</html:form>
		</div><!-- /gesecond-structure-content -->
	</div><!-- / #gesecond-main-area .gesecond-structure -->
	<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->

	<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
<jsp:include page="IncludeFooterNew.jsp"></jsp:include>
</body>
</html>