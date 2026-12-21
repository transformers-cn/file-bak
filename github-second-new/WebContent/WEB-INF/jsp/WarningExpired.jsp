
<%
	 /**
	 *
	 * File Name: WarningExpired.jsp (有効期限が切れました警告)
	 *　　　　 
	 * Created: 2013/4/26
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
	 *	1.0			2013/4/26		SunJiaYang	 	新規作成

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
	<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible"
		content="IE=EmulateIE8">
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 	<title>有効期限が切れました警告 | SMFLキャピタル SECOND PLUS</title> -->
	<title>有効期限が切れました警告 | 三井住友ファイナンス＆リース SECOND PLUS</title>
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
	<link rel="stylesheet" href="css/base.structure.css">
	<link rel="stylesheet" href="css/base.component.css">
	<link rel="stylesheet" href="css/mod_parts.css">
	<script src="js/tracking.js"></script>
	<script language="JavaScript">
		function TurnToSend(){
			window.location.href= "SendPasswordResetL.do";
		}
	</script>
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
		<div>
			<div style='margin-top:150px;color:red;padding-left:150px;font-size:15px;'>
				<ul>
					<li>この画面は有効期限が切れているためご利用いただけません。</li>
					<li>パスワードの再設定が必要な場合は、お手数ですが再度、「パスワード再設定依頼」よりお手続きをお願いします。</li>
				</ul>
			</div>
		</div>
	</div>
	<div class="gesecond-form-footer-A01">
		<div style="margin-top:100px;padding-left:250px;">
			<input type="button"  value="パスワード再設定依頼" onclick="TurnToSend();"></input>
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
						<!-- <li><a href="http://www.smfl.co.jp/" target="_blank"><img src="images/new_window_icon.png" alt="新しいウィンドウで開きます"  class="gesecond-new-window-icon" />三井住友ファイナンス＆リース株式会社</a></li>-->
						<li><a href="<%=SystemConstant.PRIVACY_INFROMATION_URL%>" target="_blank"><img src="images/new_window_icon.png" alt="新しいウィンドウで開きます"  class="gesecond-new-window-icon" />個人情報保護方針</a></li>
					</ul>
				</nav>
				<div id="gesecond-footer-copy-area" style="padding-top: 0px;">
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
</html>

