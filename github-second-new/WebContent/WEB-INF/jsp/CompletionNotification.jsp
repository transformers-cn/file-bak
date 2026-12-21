
<%
	 /**
	 *
	 * File Name: CompletionNotification.jsp (パスワード再設定完了通知)
	 *　　　　 
	 * Created: 2013/4/15
	 * Original Author: SunJiaYang(DHC)
	 *
	 * Classification: GE Confidential
	 * 
	 *-----------------------------------------------------------
	 * [VSS HISTORY]
	 * Last Check In $Date:  $
	 * Last Modify $Modtime: $
	 * $Workfile: $
	 * $Revision:  $
	 * $Author: dhconadmin $
	 *-----------------------------------------------------------
	 *　Version      When            Who            Why
	 *-----------------------------------------------------------
	 *	1.0			2013/4/15		SunJiaYang	 	新規作成

	 **/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ page import="jp.co.gesc.base.constant.SystemConstant"%>
<%@ page errorPage="/WEB-INF/jsp/GlobalError.jsp"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>

<!DOCTYPE html>
<html lang="ja">
<html:form action="/C002.do?mode=test2">
	<input type="hidden" name="mode" value="INI">
	<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible"
		content="IE=EmulateIE8">
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 	<title>パスワード再設定完了 | SMFLキャピタル SECOND PLUS</title> -->
	<title>パスワード再設定完了 | 三井住友ファイナンス＆リース SECOND PLUS</title>
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
	<link rel="stylesheet" href="css/base.structure.css">
	<link rel="stylesheet" href="css/base.component.css">
	<link rel="stylesheet" href="css/mod_parts.css">
	<script src="js/tracking.js"></script>
	</head>
	<body id="gesecond-contact-us">
	<!-- [[[ GESECOND-HEADER-AREA ]]] -->
	<div id="gesecond-global-header-area" class="gesecond-structure">
		<div class="gesecond-structure-content"><header>
			<div id="gesecond-global-header">
			<!-- 2018/10/24 mod by gaoyangyang for 社名変更 Start -->
<!-- 			<h1 id="gesecond-header-site-identity"><span -->
<!-- 				id="gesecond-ge-capital-logo"><img -->
<!-- 				src="images/header_logo_ge_capital.png" alt="三井住友ファイナンス＆リース" /></span> <span -->
<!-- 				id="gesecond-second-logo"><img -->
<!-- 				src="images/header_logo_second.png" alt="SECOND PLUS Toral Service Site" /></span> -->
<!-- 			</h1> -->
			<h1 id="gesecond-header-site-identity"><span
				id="gesecond-ge-capital-logo"></span> <span
				id="gesecond-second-logo"><img
				src="images/header_logo_second.png" alt="SECOND PLUS Toral Service Site" /></span>
			</h1>
			<!-- 2018/10/24 mod by gaoyangyang for 社名変更 End -->
			<h1 id="gesecond-header-account-name"></h1>
			</div>
		</header></div>
	</div>
	<!-- [[[ GESECOND-MAIN-AREA ]]] -->
	<div style="padding-left:150px;">
		<div style="height:30px;"></div>
		<div>
			<div style='margin-top:15px;color:#1E4191;padding-left:20px;font-size:15px;'>
				<ul>
					<li>パスワード再設定のご案内メールをお送りしました。</li>
					<li style='margin-top:-5px;'>メールに手順を記載しておりますので、ご確認頂き、パスワードの再設定をお願いいたします。</li>
					<!-- 20150921 ShanYi パスワード再設定メールの 時間延長（：一律3時間） とする  start -->
			   <!-- <li style='margin-top:-5px;'>※パスワード再設定手続きの有効期間はご案内メール送信後2時間となっております。</li> -->
					<li style='margin-top:-5px;'>※パスワード再設定手続きの有効期間はご案内メール送信後3時間となっております。</li>
					<!-- 20150921 ShanYi パスワード再設定メールの 時間延長（：一律3時間） とする  end -->
					<li style='margin-top:-5px;'>　有効期限切れの場合は、再度パスワード再設定のリクエストを頂く必要がございます。</li>
				</ul>
			</div>
		</div>
	</div>
	<div style="margin-top:250px;"></div>
	<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
	<div id="gesecond-footer-area" class="gesecond-structure">
		<div class="gesecond-structure-content">
			<div id="gesecond-footer-bottom-area">
				<nav id="gesecond-site-nav">
				<!-- comment -->
					<ul class="gesecond-footer-utility">
					    <!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<%-- 						<li><a href="<%=SystemConstant.COMPANY_DOMAIN_URL%>" target="_blank"><img src="images/new_window_icon.png" alt="新しいウィンドウで開きます" class="gesecond-new-window-icon" />SMFLキャピタル株式会社</a></li> --%>
						<li><a href="<%=SystemConstant.COMPANY_DOMAIN_URL%>" target="_blank"><img src="images/new_window_icon.png" alt="新しいウィンドウで開きます" class="gesecond-new-window-icon" />三井住友ファイナンス＆リース株式会社</a></li>
						<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
						<!-- <li><a href="http://www.smfl.co.jp/" target="_blank"><img src="images/new_window_icon.png" alt="新しいウィンドウで開きます"  class="gesecond-new-window-icon" /> 三井住友ファイナンス＆リース株式会社</a></li> -->
						<li><a href="<%=SystemConstant.PRIVACY_INFROMATION_URL%>" target="_blank"><img src="images/new_window_icon.png" alt="新しいウィンドウで開きます"  class="gesecond-new-window-icon" />個人情報保護方針</a></li>
					</ul>
				</nav>
				<div id="gesecond-footer-copy-area" style="padding-top:0px;">
				    <!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 					<p id="gesecond-footer-copy"><small>&#169; 2016 SMFL Capital Company, Limited</small></p> -->
					<p id="gesecond-footer-copy"><small>&#169; 2019 Sumitomo Mitsui Finance and Leasing Co., Ltd.</small></p>
					<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
				</div><!-- /gesecond-footer-copy-area -->
			</div><!-- / #gesecond-footer-bottom-area -->
		</div><!-- /gesecond-structure-content -->
	</div><!-- /gesecond-structure -->
	<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->
	</body>
</html:form>
</html>
