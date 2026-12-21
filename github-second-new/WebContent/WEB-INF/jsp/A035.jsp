<%
/**
*
* File Name: Top_page_store.jsp
*　　　　 
* Created: 2016/08/23
* Original Author: YinDedong
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/08/23		YinDedong		FX注文書対応新規作成
**/
%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<bean:define id="CanUseWebMousikomi" name="CanUseWebMousikomi" scope="session" type="String"/>
<bean:define id="CanUseMousikomi" name="CanUseMousikomi" scope="session" type="String"/>
<bean:define id="CanUseShiharai" name="CanUseShiharai" scope="session" type="String"/>
<bean:define id="CanUsePay" name="CanUsePay" scope="session" type="String"/>
<!DOCTYPE html>
<html lang="ja">
	<head>
		<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
		<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
		<title>トップページ | 三井住友ファイナンス＆リース SECOND PLUS</title>
		<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
		
		<link rel="stylesheet" href="css/base.structure.css">
		<link rel="stylesheet" href="css/base.component.css">
		<link rel="stylesheet" href="js/bootstrap/css/bootstrap.css">
		
		<!--[if IE]>
			<link rel="stylesheet" href="./css/ie.css">
		<![endif]-->
		<script src="js/tracking.js"></script>
		<script src="js/jquery-1.7.2.min.js"></script>
		<script src="js/jquery.ah-placeholder.js"></script>
		<script src="js/ui.js"></script>
		
		<!--[if lt IE 9]>
			<script src="js/html5.js"></script>
		<![endif]-->
		<bean:define id="ALERT" name="ALERT" scope="request" type="String"/>
	
		<script language="JavaScript" type="text/JavaScript">
			//navigate to preAPP form, if ok
			<%
				//only for login 
				String isToPreApp = request.getSession().getAttribute("gupDisplayFlg") == null ? "0" : (String) request.getSession().getAttribute("gupDisplayFlg");
				request.getSession().setAttribute("gupDisplayFlg","0");
				String displayManryoLink = request.getSession().getAttribute("ManryoLinkDisplayFlg") == null ? "0" : (String) request.getSession().getAttribute("ManryoLinkDisplayFlg");
			%>
			var isToPreApp = '<%=isToPreApp%>';
			if ("1" == isToPreApp) {
				window.location = "PreApp.do";
			}
			
			window.onload = function() {
				<%
				if (ALERT != null && ALERT != "") {
				%>
					alert("<%=ALERT%>"); 
				<%
				}
				%>
			};
		</script>
		
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<script src="js/bootstrap/js/bootstrap.js" type="text/javascript"></script>
	<script src="js/top_page_store.js" type="text/javascript"></script>
	
	</head>
	<body id="gesecond-top-page">
	
		<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140404 -->
		<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
		<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
		<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
		<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
		<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140404 -->
	
		<% 
			 String IS02 = "";
			if (session.getAttribute("IS02") != null) {
				IS02 = (String)session.getAttribute("IS02");
			}
			String CanUseTELMousikomiNew = "";
			if (request.getSession().getAttribute("CanUseTELMousikomi") != null) {
				CanUseTELMousikomiNew = (String)request.getSession().getAttribute("CanUseTELMousikomi");
			}
			
			//add by sunjiayang for S0130002 本店集計　2013/06/05 start
			String DisplayFlg = "";
			if(request.getSession().getAttribute("displayFlg") != null){
				DisplayFlg = (String)request.getSession().getAttribute("displayFlg");
			}
			//add by sunjiayang for S0130002 本店集計　2013/06/05 end
			//add by Jiangmq for GEA2_SECOND　2014/01/07 Start
			String SanyoAgent = "";
			if (request.getSession().getAttribute("SanyoAgent") != null) {
				SanyoAgent = (String)request.getSession().getAttribute("SanyoAgent");
			}
			String secondRkbn = "";
			if (request.getSession().getAttribute("SecondRKbn") != null) {
				secondRkbn = (String)request.getSession().getAttribute("SecondRKbn");
			}
			//add by Jiangmq for GEA2_SECOND　2014/01/07 End
			//add by sunjiayang for GEA3-SECOND No.39:本店集計仕様変更　2014/08/13 start
			String AnkHikiuke = "";
			if(request.getSession().getAttribute("ankHikiuke") != null){
				AnkHikiuke = (String)request.getSession().getAttribute("ankHikiuke");
			}
			//add by sunjiayang for GEA3-SECOND No.39:本店集計仕様変更　2014/08/13 end 
		%>
		<jsp:include page="IncludeHeaderA035.jsp"></jsp:include>
		<form name="frmMenu" method="post" action="">
			<div id="gesecond-main-area" class="gesecond-structure gesecond-top-page">
				<div class="gesecond-structure-content">
				
					<div id="gesecond-top-main-text">
						<p><em><img src="images/top_main_impressed_txt_01.png" alt="ご提供できるのは金融サービスだけではありません。"></em></p>
						<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 						<p><img src="images/top_main_impressed_txt_02.png" alt="SMFLキャピタルは、金融サービスだけでなく、ソリューションの提供を通じて、パートナーの皆様の成長をお手伝いします。SECOND PLUSへようこそ。"></p> -->
						<p><img src="images/top_main_impressed_txt_02.png" alt="三井住友ファイナンス＆リースは、金融サービスだけでなく、ソリューションの提供を通じて、パートナーの皆様の成長をお手伝いします。SECOND PLUSへようこそ。"></p>
					    <!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
					<!-- / #gesecond-top-main-text --></div>
					<div id="gesecond-top-main-menu" style="left:45%;width:640px;top:240px;">
						<ul  id="gesecond-top-main-menu-list">
						<li id="gesecond-top-main-menu-06">
							<a href="A036.do?mode=INI">
								<img class="googleEventBtn-Top-ImgPage" style="max-width:none;WIDTH: 160px" src="images/top_main_menu_06.png" alt="注文請処理">
							</a>
						</li>
						</ul>
					<!-- / #gesecond-top-main-menu --></div>
					<div class="gesecond-news-area" style="padding-top: 420px;">
						<% if (!"".equals(IS02)) {%>
						<header class="gesecond-action-heading-lvl01">
							<h1>お知らせ</h1>
						</header>
						<TEXTAREA ID=txtInfor style="font-family:Meiryo,MS PGothic;font-size:87.5%;BORDER-BOTTOM:1px solid #C0C0C0;BORDER-LEFT:1px solid #C0C0C0;BORDER-RIGHT:1px solid #C0C0C0;BORDER-TOP:1px solid #C0C0C0;resize:none;height:47px;width:948px;" readOnly="true" tabindex="-1" ROWS="15" COLS="110"><%=IS02%></TEXTAREA>										
						<% }%>
					</div><!-- / .gesecond-news-area -->
				<!-- /gesecond-structure-content --></div>
			<!-- /gesecond-structure --></div>
			<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
		</form>
		<div <%=!"".equals(IS02) ? "style=\"padding-top: 120px;\"":""%>>
		<jsp:include page="IncludeFooterA035.jsp"></jsp:include>
		</div>
	</body>
</html>
