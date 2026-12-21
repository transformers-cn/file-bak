
<%
	 /**
	 *
	 * File Name: SendPasswordReset.jsp (パスワード再設定依頼作成)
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
	 *	2.0			2014/5/23		SunJiaYang	 	当社社名表記の訂正
	 *	3.0			2014/6/26		Jiangmq		 	GEA3 No.13 アカウント関連のタイトル名修正
	 **/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ page import="jp.co.gesc.base.constant.SystemConstant"%>
<%@ page errorPage="/WEB-INF/jsp/GlobalError.jsp"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ page import="jp.co.gesc.base.constant.SystemConstantMessage;"%>

<!DOCTYPE html>
<html lang="ja">
<html:form action="/SendPasswordReset.do"  styleId="SendPasswordResetForm">
	<bean:define id="CommonForm" name="SendPasswordResetForm"/>
	<input type="hidden" name="mode" value="INI">
	<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible"
		content="IE=EmulateIE8">
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 	<title>パスワード再設定依頼作成 | SMFLキャピタル SECOND PLUS</title> -->
	<title>パスワード再設定依頼作成 | 三井住友ファイナンス＆リース SECOND PLUS</title>
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
	<link rel="stylesheet" href="css/base.structure.css">
	<link rel="stylesheet" href="css/base.component.css">
	<link rel="stylesheet" href="css/mod_parts.css">
	
	<script src="js/tracking.js"></script>
	<script src="js/jquery-1.7.2.min.js"></script>
	<script src="js/jquery.ah-placeholder.js"></script>
	<script src="js/ui.js"></script>
	<script src="js/SendPasswordReset.js"></script>
	<script src="js/CommonFunction.js"></script>
	
	</head>
	<body id="gesecond-contact-us">
	<!-- 20170411 Add by ShanYi for 従来SECOND初期パスワード送信対応 Start -->
	<% 
		String ankUserPwd = "";
		if(null != request.getAttribute("ankUserPwd")){
			ankUserPwd = request.getAttribute("ankUserPwd").toString();
		}
	%>
	<input type="hidden" id="ankUserPwd" value="<%=ankUserPwd %>" />
	<!-- 20170411 Add by ShanYi for 従来SECOND初期パスワード送信対応 End -->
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
	<!-- /[[[ GESECOND-HEADER-AREA ]]] -->
	<div style="padding-left:150px;">
		<div style="height:30px;"></div>
		<div>
			<div style="margin-top:15px;color:#1E4191;padding-left:20px;font-size:15px;font-family:Meiryo,MS PGothic;">
				<ul>
					<li>当ページは、SECOND PLUSご利用のお客様がパスワードを再設定する場合にご利用頂けます。</li>
					<li style="margin-top:-5px;">以下の項目を入力頂き、「次へ」ボタンをクリックしてください。</li>
					<br>
					<li style="margin-top:-5px;">下記に入力頂いたE-mailアドレスが、各アカウントの1つ目に登録されている情報と一致した場合に、</li>
					<li style="margin-top:-5px;">パスワードの再設定のリンクをお送りさせて頂きます。</li>
					<li style="margin-top:-5px;">※メール受信環境に制限がある場合にメールが届かない場合があります。</li>
				</ul>
			</div>
		</div>
		<div style="height:20px;"></div>
		<div style="padding-left:150px;">
			<div class="gesecond-basic-panel-A05">
				<!-- 20170411 Add by ShanYi for 従来SECOND初期パスワード送信対応 Start -->
				<span style="color: #cc0000; font-size:14px; margin-left:5px;" id="errorMsg"></span>
				<!-- 20170411 Add by ShanYi for 従来SECOND初期パスワード送信対応 End -->
				<div class="gesecond-basic-panel-A05-content">
					<div class="gesecond-basic-panel-A05-content-inner">
						<ul class="gesecond-form-data-list-A01" style="width:600px;">
							<li id="gesecond-user-id">
							<dl class="gesecond-form-definition-A01" style="padding-left:60px;width:600px;">
								<dt class="gesecond-form-data-title" style="width:150px;"><label for="userMail">ご登録E-mailアドレス</label></dt>
								<dd class="gesecond-form-data-contents"><img src="images/REQUIRE.gif" class="alignright" />&nbsp;</dd>
								<html:text name="CommonForm" style="width:300px" styleClass="chkmail gesecond-text validate gesecond-ime-mode" styleId="reseMail" maxlength="50" property="reseMail"></html:text>
								<logic:notEmpty name="errorsRESEMAIL">
									<logic:iterate id="errorRESEMAIL" name="errorsRESEMAIL">
										<p class="gesecond-error" style="padding-left:210px;font-size:14px;width:320px;"><bean:write name="errorRESEMAIL"/></p>
									</logic:iterate>
								</logic:notEmpty>
							</dl>
							</li>
							<li id="gesecond-pass">
							<dl class="gesecond-form-definition-A01" style="padding-left:60px;width:600px;">
								<dt class="gesecond-form-data-title" style="width:150px;"><label for="userId">ユーザーID</label></dt>
								<dd class="gesecond-form-data-contents"><img src="images/REQUIRE.gif" class="alignright" />&nbsp;</dd>
								<html:text name="CommonForm" style="width:300px" styleClass="chkuser gesecond-text validate" styleId="reseUser" maxlength="50" property="reseUser"></html:text>
								<logic:notEmpty name="errorsRESEUSER">
									<logic:iterate id="errorRESEUSER" name="errorsRESEUSER">
										<p class="gesecond-error" style="padding-left:210px;font-size:14px;width:320px;"><bean:write name="errorRESEUSER"/></p>
									</logic:iterate>
								</logic:notEmpty>
							</dl>
							</li>
						</ul>
					</div>
				</div>
			</div>
		</div>
		<div class="gesecond-form-footer-A01"  style="padding-left:10px;">
			<div class="gesecond-form-footer-center">
				<input class="formValidate" type="button" value="次へ">
			</div>
		</div>
		<div style="height:30px;"></div>
		<div>
			<div style="margin-top:15px;padding-left:150px;color:#1E4191;font-size:13px;font-family:Meiryo,MS PGothic;">
				<ul>
					<li>窓口担当者様で、IDまたはご登録されたE-mailアドレスを紛失された場合は、</li>
					<li style='margin-top:-5px;'>こちらより
						<a href="pdfOutPut.do?fileDir=<%=SystemConstantMessage.getPropertyString("SECOND_DOC")%>&fileName=<%=SystemConstantMessage.getPropertyString("FILE_SECOND_INITIALIZATION")%>" target="new">「初期化依頼書」</a>
						をダウンロード頂き、下記住所へご郵送くださいますようお願い申し上げます。
					</li>
					<li style="margin-top:-5px;">書類到着後、3営業日以内にユーザーIDと初期パスワードを初期化依頼書に記載頂きましたE-mailアドレス宛てにお送りさせて頂きます。</li>
					<br>
					<%-- 2019.11.05 mod by ShanYi for オフィス移転の対応 start --%>
					<li style="margin-top:-5px;">〒542－0081</li>
					<li style="margin-top:-5px;">大阪府大阪市中央区南船場3-10-19</li>
					<%-- 2019.11.05 mod by ShanYi for オフィス移転の対応 end --%>
					<!-- Mod by SunJiaYang for 当社社名表記の訂正 2014/05/23 Start-->
					<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 					<li style="margin-top:-5px;">SMFLキャピタル株式会社</li> -->
					<li style="margin-top:-5px;">三井住友ファイナンス＆リース株式会社</li>
					<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
					<li style="margin-top:-5px;">ＳＥＣＯＮＤ　ＰＬＵＳ係</li>
					<!-- Mod by SunJiaYang for 当社社名表記の訂正 2014/05/23 End-->
					<%-- 2019.11.05 mod by ShanYi for オフィス移転の対応 start --%>
					<li style="margin-top:-5px;">TEL：06-6282-6213</li>
					<li style="margin-top:-5px;">FAX：06-6282-6043</li>
					<%-- 2019.11.05 mod by ShanYi for オフィス移転の対応 end --%>
					<br>
					<li style="margin-top:-5px;">窓口担当者様以外の方で、ＩＤまたはメールアドレスがご不明の場合は、</li>
					<li style="margin-top:-5px;">窓口担当者様にご連絡頂き、パスワードの初期化、またはアカウントの再発行の手続きを頂きます様お願い申し上げます。</li>
					<!-- <li style="margin-top:-5px;"></li> -->
					
				</ul>
			</div>
		</div>
	</div>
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
						<!--  <li><a href="http://www.smfl.co.jp/" target="_blank"><img src="images/new_window_icon.png" alt="新しいウィンドウで開きます"  class="gesecond-new-window-icon" />三井住友ファイナンス＆リース株式会社</a></li>-->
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
</html:form>
</html>

