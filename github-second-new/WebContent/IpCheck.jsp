<%
/**
*
* File Name: IpCheck.jsp (IncludeHeader)
*　　　　 
* Created: 2016/09/23
* Original Author: YinDedong
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/09/23		YinDedong		FX注文書対応_IPチェツク新規作成
**/

%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>

<!DOCTYPE html>
<html lang="ja">
	<head>
		<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
		<title>IPチェック用画面</title>
	
		<link rel="stylesheet" href="css/base.structure.css">
		<link rel="stylesheet" href="css/base.component.css">
		<!--[if IE]>
			<link rel="stylesheet" href="css/ie.css">
		<![endif]-->
		<script src="js/tracking.js"></script>
		<script src="js/jquery-1.7.2.min.js"></script>
		<script src="js/validation.js"></script>
		
		<script language="JavaScript" type="text/JavaScript">
		$(function(){
			$('#cookieUserId').val("");
			$('#loginPassword').val("");
			
			$('#login').click(function(){
				if ($("p.gesecond-error").size() <1) {
 				$.ajax({
					url: "A037.do",
					type: "POST",
					success: function(data){
						if(data=="1"){
							window.location.href="IpCheckOK.jsp";
						}else{
							$("#loading-wrapper").remove();
							$('#err').append('<p class="gesecond-error">指定されたIPアドレス以外からのアクセスのためログインできません。</p>');
						}
					}
				}); 
				}
			});
		});
		</script>
		<style>
		.err-message p{
		FONT-SIZE: 87.5%;
		FONT-WEIGHT: bold; 
		LINE-HEIGHT: 1.5
		}
		</style>
	
	</head>
	<body id="gesecond-log-in">
			<div style="position:absolute; height: 50px; width: 500px; margin-left: 170px; margin-top: -10px;">
				<header class="gesecond-login-heading-lvl01">
				<h2>IPチェック用画面</h2>
				</header>
			</div>
	
		<!-- [[[ GESECOND-MAIN-AREA ]]] -->
		<div id="gesecond-login-action-area2" class="gesecond-structure">
			<div class="gesecond-structure-content" style="height:245px;">
					<header>
					    <!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 						<h1><img src="images/login_main_logo_01.png" alt="SMFLキャピタル SECOND PLUS" /></h1> -->
						<h1><img src="images/login_main_logo_01.png" alt="三井住友ファイナンス＆リース SECOND PLUS" /></h1>
						<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
					</header>
			</div><!-- /gesecond-structure-content -->
		</div><!-- / #gesecond-login-action-area .gesecond-structure -->
		<div id="err" class="err-message"></div>				
		<div id="gesecond-login-action-area" class="gesecond-structure">
			<div class="gesecond-structure-content" style="width:750px">
					<div class="gesecond-login-panel-A01">
						<div class="gesecond-login-panel-A01-content">
							<div class="gesecond-login-panel-A01-content-inner">
								<ul class="gesecond-form-data-list-A01">
									<li id="gesecond-user-id">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title"><label for="userId">ユーザーID</label></dt>
											<dd class="gesecond-form-data-contents">
												<input type="text" maxlength="50" value = "" class="validate gesecond-text gesecond-input-313 chkrequired" id="cookieUserId"/>
											</dd>
										</dl>
									</li>
									<li id="gesecond-pass">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title"><label for="loginPassword">パスワード</label></dt>
											<dd class="gesecond-form-data-contents">
												<input type="password" maxlength="50" value = "" class="validate gesecond-text gesecond-input-313 chkrequired" id="loginPassword"/>
											</dd>
										</dl>
									</li>
								</ul>
								<div class="gesecond-login-cheked-area">
								<div id="login-action" style="top:3px;right:0px">
									<span class="gesecond-button-wrapper"><input type="button" name="search" id="login"  value="ログイン" class="gesecond-button-login formValidate"></span>
								</div>
								</div><!-- / .login-cheked-area -->
							</div><!-- / .gesecond-login-panel-A01-content-inner -->
						</div><!-- / .gesecond-login-panel-A01-content -->
					</div><!-- / .gesecond-login-panel-A01 -->
			</div><!-- /gesecond-structure-content -->
		</div><!-- / #gesecond-login-action-area .gesecond-structure -->
		<!-- /[[[ GESECOND-MAIN-AREA ]]] -->
		
		<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>

	</body>
</html>

