<%
/**
*
* File Name: A001.jsp (A001)
*　　　　 
* Created: 2009/11/27
* Original Author: HUDONG(DHC)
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
*	1.0		2009/11/27		HUDONG		新規作成
*	2.0		2010/03/05		JiangYun	ITO対応
*	3.0		2010/08/11		SunPeng 	ITO対応
*	4.0		2012/05/28		Hudong 	    SECOND 大阪クリスタル移転に伴う住所変更
*	5.0		2012/08/01		WangAi		GEA_SECOND改善
*	6.0		2013/04/15		SunJiaYang	ユーザＩＤ,PASSを忘れた場合にメール通知
*	7.0		2013/12/28		Jiangmq		GEA2_SECOND
*	8.0		2014/05/23		SunJiaYang	当社社名表記の訂正
*	9.0		2014/05/23		SunJiaYang	アカウント管理の簡素化
**/

%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<%@page import="jp.co.gesc.second.web.form.A002Form"%>
<%@ page import = "jp.co.gesc.base.constant.SystemConstant" %>

<!DOCTYPE html>
<html lang="ja">
	<head>
		<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
		<meta name="google-site-verification" content="QKrzR5C3qTqWHakiDNClQQzT6QDwLlVNQT41LPEgre4" />
		<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 		<meta name="description" content= -->
<!-- 		"SECOND PLUSのログインページです。 -->
<!-- 		SMFLキャピタルが提供しているメーカー・販売会社様向けの -->
<!-- 		小口リース・クレジットの販売支援ポータルで、Web申込みを簡単に行えます。"/> -->
<!-- 		<title>ログイン | SMFLキャピタル SECOND PLUS</title> -->
		<meta name="description" content=
		"SECOND PLUSのログインページです。
		三井住友ファイナンス＆リースが提供しているメーカー・販売会社様向けの
		小口リース・クレジットの販売支援ポータルで、Web申込みを簡単に行えます。"/>
		<title>ログイン | 三井住友ファイナンス＆リース SECOND PLUS</title>
		<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
	
		<link rel="stylesheet" href="css/base.structure.css">
		<link rel="stylesheet" href="css/base.component.css">
		<!--[if IE]>
			<link rel="stylesheet" href="css/ie.css">
		<![endif]-->
		<!-- Zhang Jingnan 2018.04.13 Start セコプラログインページでのスマセコPR. -->
		<style>
			.smartsecond-button-d {
				float:left;
				height: 44px;
				width: 150px;
			  	border: none;
			  	text-align: center;
			  	font-size: 87.5%;
			  	line-height:19px;
			  	background: url(images/smartsecond-button-d.png) no-repeat left top;
			  	color: #fff;
			  	font-family: "Meiryo", "MS PGothic", "Hiragino Kaku Gothic Pro", sans-serif;
			  	cursor: pointer;
			}
		</style>
		<!-- Zhang Jingnan 2018.04.13 End セコプラログインページでのスマセコPR. -->
		<script src="js/tracking.js"></script>
		<script src="js/jquery-1.7.2.min.js"></script>
		<script src="js/jquery.ah-placeholder.js"></script>
		<script src="js/ui.js"></script>
		<script src="js/validation.js"></script>
		
		<!--[if lt IE 9]>
		<script src="js/html5.js"></script>
		<![endif]-->
		
		<!--<script language="JavaScript" src="js/A001.js"></script>-->
		
		<bean:define id="ALERT" name="ALERT" scope="request" type="String"/>
	
		<%String alertmsg = ALERT;%>
		
		<%
			String strCookie_userID = "";
			if (null == request.getAttribute("errors")) {
				Cookie cookies[] = request.getCookies();
				if (cookies != null) {
					for (int i=0;i< cookies.length; i++) {
						if ("storeUserId".equals(cookies[i].getName())) {
							if (!"".equals(cookies[i].getValue())) {
								strCookie_userID = cookies[i].getValue();
							}
						}
					}
				}		
			}
			String IS01 = "";
			if (session.getAttribute("IS01") != null) {
				IS01 = (String)session.getAttribute("IS01");
			}
		%>
		
		<script language="JavaScript" type="text/JavaScript">
			var test_flag = false;
		 	//  window.dhtmlHistory.create();
			
			// var historyListener = function(newLocation, historyData) {
			// test_flag = true;
			// document.all["userId"].value = "";
			// document.all["userPwd"].value = "";
			// };
			window.onload = function() {
				// dhtmlHistory.initialize();
				// dhtmlHistory.addListener(historyListener);
				<%
				if (ALERT != null && ALERT != "") {
				%>
					alert("<%=ALERT%>"); 
				<%
				}
				%>
			};
		</script>
	
		<%
			String userid = request.getParameter("userid");
			
			if (userid != null) {
				userid = userid.replaceAll(" ", "+");
			}
			
			String storecd = request.getParameter("storecd");
			
			if (storecd != null) {
				storecd = storecd.replaceAll(" ", "+");
			}
			
			String seirino = request.getParameter("seirino");
			
			if (seirino != null) {
				seirino = seirino.replaceAll(" ", "+");
			}
			
			String mosymd = request.getParameter("mosymd");
			
			if (mosymd != null) {
				mosymd = mosymd.replaceAll(" ", "+");
			}
			
			String moshms = request.getParameter("moshms");
			
			if (moshms != null) {
				moshms = moshms.replaceAll(" ", "+");
			}
			
			String mode = request.getParameter("mode");
		%>
		
		<script language="JavaScript">
			function redisplay(msg) {
		
				if (test_flag == false){	
					document.forms[0].elements["userId"].disabled = true;
					document.forms[0].elements["userPwd"].disabled = true;		
					alert(msg);
					test_flag = true;
					document.forms[0].action = "store.do";
					
					document.forms[0].submit();	
				}
			}
		</script>

	</head>
	<body id="gesecond-log-in">
	
		<!-- [[[ GESECOND-MAIN-AREA ]]] -->
		<div id="gesecond-login-action-area2" class="gesecond-structure">
			<div class="gesecond-structure-content">
					<header>
					    <!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 						<h1 style="height:55px;"><img src="images/login_main_logo_01.png" alt="SMFLキャピタル SECOND PLUS"/></h1> -->
						<h1 style="height:55px;"><img src="images/login_main_logo_01.png" alt="三井住友ファイナンス＆リース SECOND PLUS"/></h1>
						<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
					</header>
					<div class="gesecond-news-area" style="margin-left:-66px; margin-top:6px;">
						<table style="">
							<tr style="text-align:left;">
								<td rowspan="3" valign="middle" style="width:75px; padding:0 6px 0 30px;">
									<img src="images/iphone.png" style="width:100%;"/>
								</td>
								<!-- 2018/11/22 mod by gaoyangyang for 社名変更 Start -->
<!-- 								<td colspan="2" style="font-size:90%; padding-top:10px; letter-spacing:-0.5px;"> -->
<!-- 									SECOND PLUSのiPhone/ iPadアプリ『<a href="https://www.smflc.co.jp/service/digital/smart-second.html" target="_blank" style="font-weight:bold;">SMART SECOND</a>』のご案内 -->
<!-- 								</td> -->
								<td colspan="2" style="font-size:90%; padding-top:10px; letter-spacing:-0.5px;">
									SECOND PLUSのiPhone/ iPadアプリ『<a href="https://www.smfl.co.jp/strength/digital.html#anc-03" target="_blank" style="font-weight:bold;">SMART SECOND</a>』のご案内
								</td>
								<!-- 2018/11/22 mod by gaoyangyang for 社名変更 Start -->
							</tr>
							<tr style="text-align:left;">
								<td valign="top" style="font-size: 80%; line-height:22px;">
									●&emsp;審査申込/審査結果照会がお手元で完結<br/>
									●&emsp;FAXに変わるセキュアで確実な書類画像送信機能を搭載<br/>
									●&emsp;ご利用には法人単位のお申込と諸条件がございます
								</td>
								<td rowspan="2" valign="top" align="center">
									<div style="margin:7px 0 0 -10px;">
										<div style="width:90px; height:90px;"><img src="images/qrcode.png" style="width:100%;"/></div>
										<div style="line-height:18px;"><span style="font-size:60%;">ダウンロード用QRコード</span></div>
									</div>
								</td>
							</tr>
							<tr>
								<td colspan="2" valign="bottom">
									<div style="height:44px; padding-bottom:16px; padding-left:2px;">
								        <!-- 2018/11/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 										<button class="smartsecond-button-d" onclick="window.open('https://dm.smflc.co.jp/smartsecond_contactform')">SMART SECOND<br/>お問合せ/お申込</button> -->
										<button class="smartsecond-button-d" onclick="window.open('https://dm.smfl.jp/smartsecond_contactform')">SMART SECOND<br/>お問合せ/お申込</button>
										<!-- 2018/11/16 mod by gaoyangyang for 社名変更 End -->
										<div style="width:150px; float:left; margin-left:16px;">
											<a href="https://itunes.apple.com/jp/app/smart-second/id1288454040?mt=8" target="_blank"><img src="images/appStoreDownload.png" style="width:100%;"></a>
										</div>
									</div>
								</td>
								
							</tr>
						</table>
					</div>
			</div><!-- /gesecond-structure-content -->
		</div><!-- / #gesecond-login-action-area .gesecond-structure -->
		<div type="hidden" class="err-message">			
			<jsp:include page="showErrorMessage.jsp"></jsp:include>
		</div>				
		<div id="gesecond-login-action-area" class="gesecond-structure">
			<div class="gesecond-structure-content">
				<html:form  action="/login.do">
					<input type="hidden" name="userid" value = <%= userid%>>
					<input type="hidden" name="storecd" value = <%= storecd%>>
					<input type="hidden" name="seirino" value = <%= seirino%>>
					<input type="hidden" name="mosymd" value = <%= mosymd%>>
					<input type="hidden" name="moshms" value = <%= moshms%>>
					<input type="hidden" name="mode2" value = <%= mode%>>
					<input type="hidden" id="saveUserIDFlg" name="saveUserIDFlg" value = "0">
					<input type="hidden" name="actType" value="login">
					<div class="gesecond-login-panel-A01">
						<div class="gesecond-login-panel-A01-content">
							<div class="gesecond-login-panel-A01-content-inner">
								<ul class="gesecond-form-data-list-A01">
									<li id="gesecond-user-id">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title"><label for="userId">ユーザーID</label></dt>
											<dd class="gesecond-form-data-contents">
												<!-- Mod by SunJiaYang for アカウント管理の簡素化 2014/11/10 -->
												<html:text name = "A002Form" property="userId" maxlength="50" value = "<%=strCookie_userID%>" styleClass="validate gesecond-text gesecond-input-313 chkrequired " styleId="cookieUserId"></html:text>
											</dd>
										</dl>
									</li>
									<li id="gesecond-pass">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title"><label for="loginPassword">パスワード</label></dt>
											<dd class="gesecond-form-data-contents">
												<html:password name = "A002Form" property="userPwd" maxlength="50" styleClass="validate gesecond-text gesecond-input-313 chkrequired"></html:password>
											</dd>
										</dl>
									</li>
								</ul>
								<div class="gesecond-login-cheked-area">
								    <label id="userIDcheckBox" for="omitCheck">
									    <html:checkbox name = "A002Form" property="saveUserID" value="true" styleClass="gesecond-checkbox" styleId="omitCheck"/>
										<span>次回からIDの入力を省略</span>
								    </label>
									<small>※共用パソコンではチェックを外してください。
									<!--  ADD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 20130509-->
									<a href="./SendPasswordResetL.do" target="_blank" style='font-size:10px;'>パスワード紛失・有効期限切れ等の場合はこちら</a>
									</small>
								</div><!-- / .login-cheked-area -->
							</div><!-- / .gesecond-login-panel-A01-content-inner -->
						</div><!-- / .gesecond-login-panel-A01-content -->
					</div><!-- / .gesecond-login-panel-A01 -->
					<div id="login-action">
						<span class="gesecond-button-wrapper"><input type="button" name="search" onclick="return login();" value="ログイン" class="gesecond-button-login formValidate"></span>
					</div>
				</html:form>
			</div><!-- /gesecond-structure-content -->
		</div><!-- / #gesecond-login-action-area .gesecond-structure -->
		<!-- /[[[ GESECOND-MAIN-AREA ]]] -->
		
		<div id="gesecond-login-main-area" class="gesecond-structure">
			<div class="gesecond-structure-content">
				<div class="gesecond-content-wrapper">
						<div class="gesecond-news-area">
							<header class="gesecond-login-heading-lvl01">
								<h1>お知らせ</h1>
							</header>
							<% if(!"".equals(IS01)) { %>
							<!-- 2018/09/28 mod by ShanYi for お知らせにLinkを追加 Start -->
							<%-- <TEXTAREA ID=txtInfor readOnly="true" style="font-family:Meiryo,MS PGothic;font-size:87.5%;BORDER-BOTTOM:1px solid #C0C0C0;BORDER-LEFT:1px solid #C0C0C0;BORDER-RIGHT:1px solid #C0C0C0;BORDER-TOP:1px solid #C0C0C0;resize:none;height:195px;width:700px; overflow-y:scroll; "  COLS="98"><%=IS01%></TEXTAREA> --%>
							<div id="txtInfor" style="line-height:22px;padding:2px;font-family:Meiryo,MS PGothic;font-size:87.5%;BORDER-BOTTOM:1px solid #C0C0C0;BORDER-LEFT:1px solid #C0C0C0;BORDER-RIGHT:1px solid #C0C0C0;BORDER-TOP:1px solid #C0C0C0;resize:none;height:195px;width:700px; overflow-y:scroll; "><%=IS01%></div>
							<!-- 2018/09/28 mod by ShanYi for お知らせにLinkを追加 End -->
							<% } else {%>
								<dd>&nbsp;</dd>
								<dd>&nbsp;</dd>
								<dd>&nbsp;</dd>
								<dd>&nbsp;</dd>
								<dd>&nbsp;</dd>
								<dd>&nbsp;</dd>
								<dd>&nbsp;</dd>
								<dd>&nbsp;</dd>
								<dd>&nbsp;</dd>
							<% } %>	
						</div><!-- / .gesecond-news-area -->
						<div class="gesecond-contact-area">
							<header class="gesecond-login-heading-lvl01">
								<h1>お問合せ窓口</h1>
							</header>
							<div class="gesecond-contact-info-block">
								<div class="gesecond-contact-info-block-content">
									<div class="gesecond-contact-info">
									<%-- 2019.11.05 mod by ShanYi for オフィス移転の対応 start --%>
										<p>〒542－0081<br />
										大阪府大阪市中央区<br />
										南船場3-10-19</p>
									<%-- 2019.11.05 mod by ShanYi for オフィス移転の対応 end --%>
									</div><!-- / .gesecond-contact-info -->
									<div class="gesecond-contact-info">
									<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
									<!-- Mod by SunJiaYang for 当社社名表記の訂正 2014/05/23 Start-->
<!-- 										<p>SMFLキャピタル株式会社<br /> -->
<!-- 										ＳＥＣＯＮＤ　ＰＬＵＳ係 </p> -->
										<p>三井住友ファイナンス＆リース株式会社<br />
										ＳＥＣＯＮＤ　ＰＬＵＳ係 </p>
									<!-- Mod by SunJiaYang for 当社社名表記の訂正 2014/05/23 End-->
									<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
									</div><!-- / .gesecond-contact-info -->
									<div class="gesecond-contact-info">
										<ul>
										<%-- 2019.11.05 mod by ShanYi for オフィス移転の対応 start --%>
										  <li>TEL：06-6282-6213</li>
										  <li>FAX：06-6282-6043</li>
										<%-- 2019.11.05 mod by ShanYi for オフィス移転の対応 end --%>
										</ul>
									</div><!-- / .gesecond-contact-info -->
								</div><!-- / .gesecond-contact-info-block-content -->
							</div><!-- / .gesecond-contact-info-block -->
						</div><!-- / .gesecond-contact-area -->
				</div><!-- / .gesecond-content-wrapper -->
				<div class="gesecond-note-group-A01">
					<div class="gesecond-note-group-A01-content">
						<ul class="gesecond-note-list-A01">
							<li>※システム稼働時間は、月―土曜日の8:00~24:00です。</li>
							<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 							<li>※このシステムで取り扱われている情報は、御社とSMFLキャピタル株式会社との契約に基づく利用方法及び範囲に限り、利用可能です。</li> -->
							<li>※このシステムで取り扱われている情報は、御社と三井住友ファイナンス＆リース株式会社との契約に基づく利用方法及び範囲に限り、利用可能です。</li>
							<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
							<!-- MOD 2013/12/28 By Jiangmq For GEA2_SECOND -->
							<li>※ブラウザ環境は<B>InternetExplorer8</B>以上, <B>Google Chrome</B> ver22以上, <b>Firefox</b> ver16以上のみ動作確認をしております。Internet Explorer８のダウンロードは<a href="http://windows.microsoft.com/ja-JP/internet-explorer/downloads/ie-8" target="_blank"><B>Microsoftのサイト</B></a>から実行してください。</li>
							<li>※ウェブブラウザの設定でポップアップブロックが有効になっていると、一部項目の入力時にシステムがうまく動作しないことがあります。ウェブブラウザの設定で</br><B>ポップアップブロックを無効</B>にしてからご利用ください。</li>
							<li>※ウェブブラウザの設定でJavaScriptを無効にしている場合、正しく表示されなかったり機能しない場合があります。ウェブブラウザの設定で<B>JavaScriptを有効</B>にしてからご利用ください。</li>
						</ul>
					</div><!-- / .gesecond-note-groupA01-content -->
				</div><!-- / .gesecond-note-groupA01 -->
			</div><!-- /gesecond-structure-content -->
		</div><!-- / #gesecond-login-main-area .gesecond-structure -->
		<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
		
		<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
		<div id="gesecond-footer-area" class="gesecond-structure">
			<div class="gesecond-structure-content">
				<div id="gesecond-footer-bottom-area">
					<nav id="gesecond-site-nav">
					<!-- comment -->
						<ul class="gesecond-footer-utility">
						    <!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<%-- 							<li><a href="<%=SystemConstant.COMPANY_DOMAIN_URL%>" target="_blank"><img src="images/new_window_icon.png" alt="新しいウィンドウで開きます" class="gesecond-new-window-icon" />SMFLキャピタル株式会社</a></li> --%>
							<li><a href="<%=SystemConstant.COMPANY_DOMAIN_URL%>" target="_blank"><img src="images/new_window_icon.png" alt="新しいウィンドウで開きます" class="gesecond-new-window-icon" />三井住友ファイナンス＆リース株式会社</a></li>
							<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
							<!--  <li><a href="http://www.smfl.co.jp/" target="_blank"><img src="images/new_window_icon.png" alt="新しいウィンドウで開きます"  class="gesecond-new-window-icon" />三井住友ファイナンス＆リース株式会社</a></li>-->
							<li><a href="<%=SystemConstant.PRIVACY_INFROMATION_URL%>" target="_blank"><img src="images/new_window_icon.png" alt="新しいウィンドウで開きます"  class="gesecond-new-window-icon" />個人情報保護方針</a></li>
							<%-- 2019.11.18 add by ShanYi for Cookieポリシーリンク追加 start --%>
							<li><a href="<%=SystemConstant.COOKIE_POLICY_URL%>" target="_blank"><img src="images/new_window_icon.png" alt="新しいウィンドウで開きます"  class="gesecond-new-window-icon" />クッキー（Cookie）ポリシー</a></li>
							<%-- 2019.11.18 add by ShanYi for Cookieポリシーリンク追加 end --%>
						</ul>
					</nav>
					<div id="gesecond-footer-copy-area" style="padding-top:0px;">
					    <!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 						<p id="gesecond-footer-copy"><small>&#169; 2016 SMFL Capital Company, Limited</small></p> -->
						<p id="gesecond-footer-copy"><small>&#169; 2019 Sumitomo Mitsui Finance and Leasing Co., Ltd.</small></p>
						<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
					</div><!-- /gesecond-footer-copy-area -->
				</div><!-- / #gesecond-footer-bottom-area -->
			</div><!-- /gesecond-structure-content -->
		</div><!-- /gesecond-structure -->
		<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->

	</body>
</html>

<script language="JavaScript">
	document.getElementById("cookieUserId").focus();

	setUserIDFromCookie();

	function setUserIDFromCookie() {
		if (document.getElementById("cookieUserId").value != '') {
			$("#userIDcheckBox").addClass('gesecond-checked');
		} else {
			$("#userIDcheckBox").removeClass('gesecond-checked');
		}
	}

	function login() {
		if ($("#userIDcheckBox").hasClass("gesecond-checked")) {
			document.getElementById("saveUserIDFlg").value = "1";
     	} else {
			// ユーザ入力したuserIdをCookieに格納しない。
			document.getElementById("saveUserIDFlg").value = "0";
		}

		return true;
	} 
</script>
