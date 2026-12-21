<%
/**
*
* File Name: A039.jsp (セコム注文書承認・ダウンロードのログイン)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		 2018/07/06		  ShanYi		新規作成
**/
%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<!DOCTYPE html>
<html lang="ja">
	<head>
		<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
		<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 		<title>ログイン | SMFLキャピタル SECOND PLUS</title>	 -->
		<title>ログイン | 三井住友ファイナンス＆リース SECOND PLUS</title>
		<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
		<link rel="stylesheet" href="css/base.structure.css">
		<link rel="stylesheet" href="css/base.component.css">
		<link rel="stylesheet" href="css/mod_parts.css">	
		<!--[if IE]>
		<link rel="stylesheet" href="css/ie.css">
		<![endif]-->
		
		<script src="js/tracking.js"></script>
		<script src="js/jquery-1.7.2.min.js"></script>
		<script src="js/A039.js"></script>
		<!--[if lt IE 9]>
		<script src="js/html5.js"></script>
		<![endif]-->
	</head>
	<body>
		<!-- [[[ GESECOND-HEADER-AREA ]]] -->
		<jsp:include page="IncludeHeaderNew2.jsp"></jsp:include>
		<!-- [[[ GESECOND-HEADER-AREA ]]] -->
		
		<html:form action="ChumonSyoDownload.do?mode=INI">
			<bean:define id="A039Form" name="A039Form" />
			<html:hidden name="A039Form" property="downUuid"></html:hidden>
			<!-- [[[ GESECOND-MAIN-AREA ]]] -->
			<div id="gesecond-login-action-area" class="gesecond-structure" style="margin-top:240px;">
				<div class="gesecond-structure-content">
					<div class="gesecond-login-panel-A01">
						<div style="margin:-50px 0 0 90px;">メールでお届けの「ダウンロードパスワード」を入力して、お進みください。</div>
						<dl class="gesecond-form-definition-A01" style="margin-top:20px;">
							<dt class="gesecond-form-data-title" style="top:8px; margin-left: 219px;background:none;" ><label style="font-size: 14px">パーワード</label></dt>
							<dd class="gesecond-form-data-contents" style="margin-left:10px;">
								<html:password name="A039Form" property="passCode" styleId="passCode" styleClass="gesecond-ime-mode gesecond-text gesecond-input-375" style="font-size: 14px;width:250px;"></html:password>
								<span class="gesecond-button-wrapper" style="margin-left:25px;">
									<input type="button" id="loginBtn" class="gesecond-button-type-04" value="ログイン"/>
								</span>
								<logic:notEmpty name="errors">
									<logic:iterate id="error" name="errors">
										<p class="gesecond-error"><bean:write name="error"/></p>
									</logic:iterate>
								</logic:notEmpty>	
							</dd>
						</dl>
					</div><!-- / .gesecond-login-panel-A01 -->
					<br/>		
				</div><!-- /gesecond-structure-content -->
			</div><!-- / #gesecond-login-action-area .gesecond-structure -->
			<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
		</html:form>
		<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
		<div style="margin-top:220px;">
			<jsp:include page="IncludeFooterNew7.jsp"></jsp:include>
		</div>
		<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->
	</body>
</html>
