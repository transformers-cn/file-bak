<%
/**
*
* File Name: Top_page_store.jsp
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
*	2.0		2013/06/05		SunJiaYang		S0130002 本店集計
*	3.0		2014/4/7		ZengCheng		GEA3 google analytics機能追加
*	4.0		2014/8/13		SunJiaYang		GEA3-SECOND No.39:本店集計仕様変更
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
		<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 		<title>トップページ | SMFLキャピタル SECOND PLUS</title> -->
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
	<!--	
	<script type="text/javascript">
	$(document).ready(function(){
		$(".googleEventBtn-Top-ImgPage").click(function(){

			sendEvents( "geEventCommon" ,"「" + $(this).attr("alt") + "」ボタンを押下");

		});
	});
	
	</script>
	-->
	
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
			// 20170117 add by ShanYi for SECOND PLUSユーザ異動対応 start
			String loginFromA022 = "";
			if(null != request.getSession().getAttribute("loginFromA022")){
				loginFromA022 = request.getSession().getAttribute("loginFromA022").toString();
			}
			// 20170117 add by ShanYi for SECOND PLUSユーザ異動対応 end
		%>
		<jsp:include page="IncludeHeaderNewStore.jsp"></jsp:include>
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
					<div id="gesecond-top-main-menu">
						<ul id="gesecond-top-main-menu-list">
						<!-- add by sunjiayang for S0130002 本店集計　2013/06/05 「本店集計の権限フラグを削除する」-->
						<%if(!"HONTENSYUKE".equals(DisplayFlg)) { %>
							<%if ("1".equals(CanUseTELMousikomiNew)) { %>	
								<li id="gesecond-top-main-menu-01"><a href="javascript:openWIn('tel');"><img class="googleEventBtn-Top-ImgPage" src="images/top_main_menu_01.png" alt="審査申込"></a></li>
							<%} else if("0".equals(CanUseTELMousikomiNew)) { %>
								<%--
								<li id="gesecond-top-main-menu-01">
									<a>
										<img src="images/top_main_menu_store_01.png" alt="審査申込">
									</a>
								</li>
								--%>
							<%} else { %>
								<li id="gesecond-top-main-menu-01">
									<%if ("1".equals(CanUseWebMousikomi)) { %>
										<a href="javascript:openWIn('web');">
											<img class="googleEventBtn-Top-ImgPage" src="images/top_main_menu_01.png" alt="審査申込">
										</a>
									<%} else if ("2".equals(CanUseWebMousikomi)) { %>
										<a>
											<img class="googleEventBtn-Top-ImgPage" src="images/top_main_menu_store_01.png" alt="審査申込">
										</a>
									<%} %>	

								</li>
							<% } %>
							<li id="gesecond-top-main-menu-02">
								<%if ("1".equals(CanUseMousikomi)) { %>	
									<a href="javascript:openWIn('apply');">
										<img class="googleEventBtn-Top-ImgPage" src="images/top_main_menu_02.png" alt="申込照会・契約手続">
									</a>
								<%} else { %>
									<!-- Mod by sunjiayang for GEA3-SECOND No.39:本店集計仕様変更 2014/08/13 Start-->
									<%if(!"9".equals(AnkHikiuke)){ %>
									<a><img class="googleEventBtn-Top-ImgPage" src="images/top_main_menu_store_02.png" alt="申込照会・契約手続"></a>
									<% }%>
									<!-- Mod by sunjiayang for GEA3-SECOND No.39:本店集計仕様変更 2014/08/13 End-->
								<%} %>
							</li>
							<li id="gesecond-top-main-menu-03">
								<%if ("1".equals(CanUseShiharai)) {%>
								<a href="javascript:openWIn('contract');">
									<img class="googleEventBtn-Top-ImgPage" src="images/top_main_menu_03.png" alt="契約照会">
								</a>
								<%} else { %>
									<a><img class="googleEventBtn-Top-ImgPage" src="images/top_main_menu_store_03.png" alt="契約照会"></a>
								<%} %>
							</li>
							<li id="gesecond-top-main-menu-04">
								<%if ("1".equals(CanUsePay)) { %>
								<a href="javascript:openWIn('payment');">
									<img class="googleEventBtn-Top-ImgPage" src="images/top_main_menu_04.png" alt="入金予定実績照会">
								</a>
								<%} else { %>
									<a><img class="googleEventBtn-Top-ImgPage" src="images/top_main_menu_store_04.png" alt="入金予定実績照会"></a>
								<%} %>
							</li>
							<!--add by Jiangmq for GEA2_SECOND　2014/01/07 Start-->
							<!-- 社外：ＷＥＢ申込利用、申込内容一覧照会、契約内容一覧照会も表示できる場合、営業支援を表示できる -->
							<!-- 社内：申込電話受付区分=1の場合、営業支援を表示できる -->
							<%// 社外の場合
							if ("0".equals(SanyoAgent) && "1".equals(CanUseWebMousikomi) && "1".equals(CanUseMousikomi) && "1".equals(CanUseShiharai) && !"2".equals(secondRkbn)) { %>
								<li id="gesecond-top-main-menu-05">
									<% if ("1".equals(displayManryoLink)) {
									%>
										<div id="business-assist-div" data-html=true data-toggle="popover" data-placement="top" data-content="満了予定契約一覧は<br><a id='gup-link' href='javascript:openWIn(&quot;PreApp&quot;);'>こちら</a>" trigger: "focus" data-animation=true data-delay: {show: 500, hide: 100} ></div>
									<%
									}
									%>
									<a href="javascript:openWIn('assist');">
										<img id="business-assist-img" class="googleEventBtn-Top-ImgPage" src="images/top_main_menu_05.png" alt="営業支援">
									</a>
								</li>
							<%}//社内の場合 
							else if ("1".equals(SanyoAgent) && "1".equals(CanUseTELMousikomiNew)) { %>
								<li id="gesecond-top-main-menu-05">
									<% if ("1".equals(displayManryoLink)) {
									%>
										<div id="business-assist-div" data-html=true data-toggle="popover" data-placement="top" data-content="満了予定契約一覧は<br><a id='gup-link' href='javascript:openWIn(&quot;PreApp&quot;);'>こちら</a>" trigger: "focus" data-animation=true data-delay: {show: 500, hide: 100} ></div>
									<%
									}
									%>
									<a href="javascript:openWIn('assist');">
										<img id="business-assist-img" class="googleEventBtn-Top-ImgPage" src="images/top_main_menu_05.png" alt="営業支援">
									</a>
								</li>
							<%} %>
							<!--add by Jiangmq for GEA2_SECOND　2014/01/07 End-->
							<!--add by sunjiayang for S0130002 本店集計　2013/06/05 start-->
							<%} else {%>
								<li id="gesecond-top-main-menu-03">
									<a href="javascript:openWIn('honten_contract');">
										<img class="googleEventBtn-Top-ImgPage" src="images/top_main_menu_03.png" alt="契約照会">
									</a>
								</li>
								<!-- Del by SunJiaYang for 本店集計（契約照会のみ版）の修正 2014/12/08 Start -->
								<!-- 
								<li id="gesecond-top-main-menu-04">
									<a href="javascript:openWIn('honten_payment');">
										<img class="googleEventBtn-Top-ImgPage" src="images/top_main_menu_04.png" alt="入金予定実績照会">
									</a>
								</li>
								 -->
								 <!-- Del by SunJiaYang for 本店集計（契約照会のみ版）の修正 2014/12/08 End -->
							<% } %>
							<!--add by sunjiayang for S0130002 本店集計　2013/06/05 end-->
						</ul>
					<!-- / #gesecond-top-main-menu --></div>
					<div class="gesecond-news-area" style="padding-top: 420px;">
					<!-- 20170117 add by ShanYi for SECOND PLUSユーザ異動対応 start -->
					<%if("1".equals(loginFromA022)){ %>
						<div style="font-size:87.5%; text-align:left;width:910px;margin:0 auto;margin-left:100px;margin-bottom:-21px;">・利用権限、パスワード、パスワード有効期限等の情報は異動前のものを引き継いでおります。</div>
					<%
						//異動セッションフラグクリア
						request.getSession().removeAttribute("loginFromA022");
					} %>
					<!-- 20170117 add by ShanYi for SECOND PLUSユーザ異動対応 end -->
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
		<jsp:include page="IncludeFooterNewStore.jsp"></jsp:include>
		</div>
	</body>
</html>
