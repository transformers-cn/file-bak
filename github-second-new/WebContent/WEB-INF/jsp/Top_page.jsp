<%
/**
*
* File Name: Top_page.jsp
*　　　　 
* Created: 2012/09/03
* Original Author: WangYuanShen(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2012/09/03 06:10:54 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.0 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/09/03		WangYuanShen	新規作成
**/
%>
<%@ page contentType="text/html;charset=Windows-31J" %>

<!DOCTYPE html>
<html lang="ja">
	<head>
		<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
		<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 		<title>トップページ | SMFLキャピタル SECOND PLUS</title> -->
		<title>トップページ | 三井住友ファイナンス＆リース SECOND PLUS</title>
		<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
		
		<link rel="stylesheet" href="css/base.structure.css">
		<link rel="stylesheet" href="css/base.component.css">
		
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

	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->

	</head>
	<body id="gesecond-top-page">
		<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
		<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
		<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
		<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
		<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
		<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
		<jsp:include page="IncludeHeaderNew.jsp"></jsp:include>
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
					<% 
						String CanUseTELMousikomiNew = "";
						if (request.getSession().getAttribute("CanUseTELMousikomi") != null) {
							CanUseTELMousikomiNew = (String)request.getSession().getAttribute("CanUseTELMousikomi");
						}
					%>
					<div id="gesecond-top-main-menu">
						<ul id="gesecond-top-main-menu-list">
							<%if ("1".equals(CanUseTELMousikomiNew)) { %>	
								<li id="gesecond-top-main-menu-01"><a href="javascript:openWIn('tel');"><img src="images/top_main_menu_01.png" alt="審査申込"></a></li>
							<%} else { %>
								<li id="gesecond-top-main-menu-01"><a href="javascript:openWIn('web');"><img src="images/top_main_menu_01.png" alt="審査申込"></a></li>
							<% } %>
							<li id="gesecond-top-main-menu-02"><a href="javascript:openWIn('apply');"><img src="images/top_main_menu_02.png" alt="申込照会・契約手続"></a></li>
							<li id="gesecond-top-main-menu-03"><a href="javascript:openWIn('contract');"><img src="images/top_main_menu_03.png" alt="契約照会"></a></li>
							<li id="gesecond-top-main-menu-04"><a href="javascript:openWIn('payment');"><img src="images/top_main_menu_04.png" alt="入金予定実績照会"></a></li>
							<li id="gesecond-top-main-menu-05"><a href="javascript:openWIn('assist');"><img src="images/top_main_menu_05.png" alt="営業支援"></a></li>
						</ul>
					<!-- / #gesecond-top-main-menu --></div>
		
				<!-- /gesecond-structure-content --></div>
			<!-- /gesecond-structure --></div>
		
			<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
		</form>
		<jsp:include page="IncludeFooterNew2.jsp"></jsp:include>		
	</body>
</html>