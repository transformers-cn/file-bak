<%
/**
*
* File Name: A025.jsp (お問い合わせ窓口)
*　　　　 
* Created: 2012/8/21
* Original Author: WangGuangHui(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date:  $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.0 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/8/21		  WangGuangHui	   新規作成
*	2.0		2012/8/21		  WangGuangHui	   GEA_SECOND改善
**/
%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>
<!DOCTYPE html>
<html:form action="A025.do?mode=INS">
<html lang="ja">
	<head>
		<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
		<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 		<title>お問い合わせ | SMFLキャピタル SECOND PLUS</title> -->
		<title>お問い合わせ | 三井住友ファイナンス＆リース SECOND PLUS</title>
		<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
		<link rel="stylesheet" href="css/base.structure.css">
		<link rel="stylesheet" href="css/base.component.css">
		<link rel="stylesheet" href="css/mod_parts.css">	
		<!--[if IE]>
		<link rel="stylesheet" href="css/ie.css">
		<![endif]-->	
		<script src="js/tracking.js"></script>
		<script src="js/jquery-1.7.2.min.js"></script>
		<script src="js/jquery.ah-placeholder.js"></script>
		<script src="js/ui.js"></script>
		<script src="js/A025_validation.js"></script>	
		<script src="js/CommonFunction.js"></script>		
		<!--[if lt IE 9]>
		<script src="js/html5.js"></script>
		<![endif]-->
		
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->
	
	</head>
	<body id="gesecond-contact-us">
	<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
	<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
	<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
	<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
	<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
	<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
	
		<!-- [[[ GESECOND-HEADER-AREA ]]] -->
		<jsp:include page="IncludeHeaderNew.jsp"></jsp:include>	
		<!-- /[[[ GESECOND-HEADER-AREA ]]] -->
		<!-- [[[ GESECOND-MAIN-AREA ]]] -->
			<div id="gesecond-main-area" class="gesecond-structure">
				<div class="gesecond-structure-content">
						<div id="gesecond-main-area-header">
							<header id="gesecond-heading-lvl01">
								<h1><img src="images/contact_ttl.png" alt="お問い合わせ" /></h1>
							</header>
						<!-- / #gesecond-main-area-header --></div>
								<p class="gesecond-contact-message">お問い合わせの内容によっては、お答えできない場合や回答に時間を要する場合があります。<br />また、メールでのお問い合わせの受付は24時間実施しておりますが、お客さまへのご回答は平日（午前9時～午後5時）となりますので、<br />予めご了承ください。回答はご登録いただいております、電子メールアドレスまたは電話番号宛にお返事をさせていただきます。</p>
							<header class="gesecond-heading-lvl02">
								<h2>お問い合わせ内容のご入力</h2>
							</header>
						<div class="gesecond-basic-panel-A01">
							<div class="gesecond-basic-panel-A01-content">
								<div class="gesecond-basic-panel-A01-content-inner">
									<ul class="gesecond-form-data-list-A01">			
										<li id="gesecond-step3-select">
											<div class="gesecond-form-layout-block">
												<div class="gesecond-form-column">
													<dl class="gesecond-form-definition-A01">
														<dt class="gesecond-form-data-title" id="category_title"><label for="selectClassification">お問い合わせ区分</label></dt>
														<dd class="gesecond-form-data-contents">								
															<select class="gesecond-select gesecond-select-250 validate chkselect " id="selectClassification" name="sedA025VO.ankToikBn">
																<option selected="" value="0">選択して下さい</option>
																<option value="1">ご質問</option>
																<option value="2">ご意見</option>
																<option value="3">ご要望</option>
																<option value="4">営業的なご質問</option>
																<option value="5">住所/電話等のご変更</option>
															</select>												
														</dd>
													</dl>
												<!-- / .gesecond-form-column --></div>
											<!-- / .gesecond-layout-block --></div>
										</li>
										<li id="gesecond-step3-title">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title"><label for="contactSubject">件名</label></dt>
												<dd class="gesecond-form-data-contents">
												<input type="text" name="sedA025VO.knjHyoDai" size="155" class="gesecond-text gesecond-input-375 validate contactSubject" maxlength="50" id="contactSubject">
												</dd>
											</dl>
										</li>					
										<li id="gesecond-step3-text">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title"><label for="contactContent">お問い合わせ内容</label></dt>
												<dd class="gesecond-form-data-contents">
												<textarea name="sedA025VO.knjNaiYo" class="gesecond-textarea gesecond-input-773 validate contactContent" cols="155" rows="18" maxlength="1000" id="contactContent"></textarea>
												</dd>
											</dl>
										</li>			
									</ul>
								<!-- / .gesecond-basic-panel-A01-content-inner --></div>
							<!-- / .gesecond-basic-panel-A01-content --></div>
						<!-- / .gesecond-basic-panel-A01 --></div>
						<div class="gesecond-form-footer-A01">
							<div class="gesecond-form-footer-center">
								<html:submit style="font-size: 13px" styleClass="formValidate googleEventBtn" property="textfieldNameS">送　　信</html:submit>
							<!-- / .gesecond-form-footer-center --></div>
						<!-- / .gesecond-form-footer-A01 --></div>
				<!-- /gesecond-structure-content --></div>
			<!-- / #gesecond-main-area .gesecond-structure --></div>
		<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->		
		<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
		<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
		<jsp:include page="IncludeFooterNew.jsp"></jsp:include>
		<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->	
	</body>
</html>
</html:form>

