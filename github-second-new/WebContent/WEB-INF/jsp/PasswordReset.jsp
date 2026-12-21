<%
 /**
 *
 * File Name: PasswordReset.jsp (パスワード再設定)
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
 *	2.0			2013/7/17		Jiangmq		 	バッグ修正
 **/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ page import="jp.co.gesc.base.constant.SystemConstant"%>
<%@ page import="jp.co.gesc.base.constant.SystemConstantMessage;"%>
<%@ page errorPage="/WEB-INF/jsp/GlobalError.jsp"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>

<!DOCTYPE html>
<html lang="ja">
<html:form action="/PasswordReset.do?mode=SPE" styleId="PasswordResetForm">
	<bean:define id="CommonForm" name="PasswordResetForm"/>
	<bean:define id="UserId" name="UserId" scope="session" type="String"/>
	<bean:define id="UserName" name="UserName" scope="session" type="String"/>
	<input type="hidden" name="mode" value="INI">
	<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible"
		content="IE=EmulateIE8">
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 	<title>パスワード再設定 | SMFLキャピタル SECOND PLUS</title> -->
	<title>パスワード再設定 | 三井住友ファイナンス＆リース SECOND PLUS</title>
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
	<link rel="stylesheet" href="css/base.structure.css">
	<link rel="stylesheet" href="css/base.component.css">
	<link rel="stylesheet" href="css/mod_parts.css">
	
	<script src="js/tracking.js"></script>
	<script src="js/jquery-1.7.2.min.js"></script>
	<script src="js/jquery.ah-placeholder.js"></script>
	<script src="js/ui.js"></script>
	<script src="js/PasswordReset.js"></script>
	
	</head>
	<body id="gesecond-contact-us">
	<!-- [[[ GESECOND-HEADER-AREA ]]] -->
	<div id="gesecond-global-header-area" class="gesecond-structure">
		<div class="gesecond-structure-content"><header>
			<div id="gesecond-global-header">
			<h1 id="gesecond-header-site-identity">
			    <!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 				<span id="gesecond-ge-capital-logo"><img src="images/header_logo_ge_capital.png" alt="SMFLキャピタル" /></span> -->
				<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
				<span id="gesecond-second-logo"><a href="javascript:gohome();"><img src="images/header_logo_second.png" alt="SECOND PLUS Toral Service Site" /></a></span>
			</h1>
			</div>
		</header></div>
	</div>
	<!-- [[[ GESECOND-MAIN-AREA ]]] -->
	<div id="gesecond-main-area" class="gesecond-structure">
		<div class="gesecond-structure-content">
		
		<div id="gesecond-main-area-header">
			<header id="gesecond-heading-lvl01">
				<h1><span class="gesecond-simple-ttl"><img src="images/passwordreset.png" alt="パスワード再設定" /></span></h1>
			</header> <!-- / #gesecond-main-area-header -->
		</div>
		<div style="height:10px;"></div>
		<p class="gesecond-normal"><b>パスワードの変更が可能です。</b></p>
		
		<div class="gesecond-basic-panel-A01">
			<div class="gesecond-basic-panel-A01-content">
				<div class="gesecond-basic-panel-A01-content-inner">
					<ul class="gesecond-form-data-list-A01">
						<li>
							<dl class="gesecond-form-definition-A01">
								<dt class="gesecond-form-data-title" style="width:200px;">ユーザーID/メール</dt>
								<dd class="gesecond-form-data-contents">
									<span class="gesecond-form-data">
		<% 
			String session_reset_mail = "";
			if (request.getSession().getAttribute("session_reset_mail") != null) {
				session_reset_mail = (String)request.getSession().getAttribute("session_reset_mail");
			}
		%>
							   		    <%if(session_reset_mail!= null && !"".equals(session_reset_mail)) {%>
								   			<bean:write name="session_reset_mail"/>
								   		<%} else { %>
								   			<bean:write name="UserId" scope="session" />
								   		<%} %>
										<html:hidden  styleId="passFstID" name="CommonForm" property="userId" value="<%=UserId %>"></html:hidden>
									</span>
								</dd>
							</dl>
						</li>
						<li>
							<dl class="gesecond-form-definition-A01">
								<dt class="gesecond-form-data-title" style="width:200px;">アカウント名</dt>
								<dd class="gesecond-form-data-contents">
									<span class="gesecond-form-data"><bean:write name="UserName"scope="session"/></span>
								</dd>
							</dl>
						</li>
						<logic:present name="session_samemail">
							<bean:size id="cnt" name="session_samemail"/>
							<logic:greaterThan value="1" name="cnt">
								<li>
									<dl class="gesecond-form-definition-A01">
										<dt class="gesecond-form-data-title" style="width:200px;">対象アカウント</dt>
										<dd class="gesecond-form-data-contents">
											<span class="gesecond-form-data">
											<table>
										<logic:iterate id="item" name="session_samemail" indexId="idx">
										    	<tr>
										    		<td><%=(idx.intValue() + 1) %>&nbsp;</td>
										    		<td><bean:write name="item" property="knjStrNamN"/>&nbsp;</td>
										    		<td><bean:write name="item" property="knjjgyosyonamn"/>&nbsp;</td>
										    		<td></td>
										    	</tr>
										</logic:iterate>
											</table>
											<small id="gesecond-zip-message1" class="gesecond-form-note-A04" style="margin-left:0px;top:2px;">※同一メールアドレスで登録されているアカウントが複数あります。パスワードを統一する必要があります。</small>
											</span>
										</dd>
									</dl>
								</li>
							</logic:greaterThan>
						</logic:present>
						<li>
							<dl class="gesecond-form-definition-A01">
								<dt class="gesecond-form-data-title" style="width:200px;">
									<label for="passFstInput">新しいパスワード</label>
									<logic:present name="session_samemail">
										<bean:size id="cnt" name="session_samemail"/>
										<logic:greaterThan value="1" name="cnt"><br/>1-<%=cnt %>の現在のパスワード を入力
										</logic:greaterThan>
									</logic:present>
								</dt>
								<dd class="gesecond-form-data-contents"><img src="images/REQUIRE.gif" class="alignright" />&nbsp;</dd>
								<dd class="gesecond-form-data-contents">
									<span class="gesecond-form-data"><html:password styleClass="validate gesecond-text gesecond-input-375 chkpassUsers" styleId="passFstInput" name="CommonForm" property="ankUserpwd" maxlength="12"/></span> 
									<logic:notEmpty name="errors">
										<logic:iterate id="error" name="errors">
											<p class="gesecond-error">&nbsp;<bean:write name="error"/></p>
										</logic:iterate>
									</logic:notEmpty>
									<small class="gesecond-form-note-A01">8文字以上12文字以内の半角英数字で設定してください。<br/>英字の大文字と小文字は区別されます。</small>
								</dd>
							</dl>
						</li>
						<li>
							<dl class="gesecond-form-definition-A01" style="height:30px;">
								<dt class="gesecond-form-data-title" style="width:200px;"><label for="passScndInput">新しいパスワード（再入力）</label></dt>
								<dd class="gesecond-form-data-contents"><img src="images/REQUIRE.gif" class="alignright" />&nbsp;</dd>
								<dd class="gesecond-form-data-contents">
									<span class="gesecond-form-data"><html:password styleClass="validate gesecond-text gesecond-input-375 chkpassUsersCheck" styleId="passScndInput" name="CommonForm" property="ankUserpwdR" maxlength="12"/></span>
								</dd>
							</dl>
						</li>
					</ul>
				<!-- / .gesecond-basic-panel-A01-content-inner -->
				</div>
			<!-- / .gesecond-basic-panel-A01-content -->
			</div>
		<!-- / .gesecond-basic-panel-A01 -->
		</div>

		<div class="gesecond-form-footer-A01">
			<div>
				<!-- MOD 2013/07/17 Jiangmq バッグ修正 -->
				<input class="formValidate" type="button" value="変更を保存する"/>
			</div>
		<!-- / .gesecond-form-footer-A01 -->
		</div>

		<!-- /gesecond-structure-content -->
		</div>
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
							<!-- <li><a href="http://www.smfl.co.jp/" target="_blank"><img src="images/new_window_icon.png" alt="新しいウィンドウで開きます"  class="gesecond-new-window-icon" />三井住友ファイナンス＆リース株式会社</a></li> -->
							<li><a href="<%=SystemConstant.PRIVACY_INFROMATION_URL%>" target="_blank"><img src="images/new_window_icon.png" alt="新しいウィンドウで開きます"  class="gesecond-new-window-icon" />個人情報保護方針</a></li>
						</ul>
					</nav>
					<div id="gesecond-footer-copy-area" style="padding-top: 0px;">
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
</html:form>
</html>

