<%
/**
*
* File Name: A004.jsp (初期情報入力)
*　　　　 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/06/05 06:10:54 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.3 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15		WangJiaQiang		新規作成
*	2.0		2012/8/1		WangAi	 			GEA_SECOND改善
*	3.0		2013/5/15		SunJiaYang			ユーザＩＤ,PASSを忘れた場合にメール通知
*	4.0		2014/11/19		SunJiaYang			アカウント管理の簡素化
**/
%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>
<!DOCTYPE html>
<html lang="ja">
	<head>
		<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
		<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 		<title>初期登録 | SMFLキャピタル SECOND PLUS</title> -->
		<title>初期登録 | 三井住友ファイナンス＆リース SECOND PLUS</title>
		<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
		<link rel="stylesheet" href="css/base.structure.css">
		<link rel="stylesheet" href="css/base.component.css">
		<link rel="stylesheet" href="css/mod_parts.css">
		<!--[if IE]>
		<link rel="stylesheet" href="css/ie.css">
		<![endif]-->
		<!--[if lt IE 9]>
		<script src="js/html5.js"></script>
		<![endif]-->
		
		<script src="js/tracking.js"></script>
		<script src="js/jquery-1.7.2.min.js"></script>
		<script src="js/jquery.ah-placeholder.js"></script>
		<script src="js/ui.js"></script>
		<script src="js/A004_validation.js"></script>
		<bean:define id="ankStoreFlag" name="ankStoreFlag" scope="session" type="String"/>
		<script language="JavaScript" src="js/CommonFunction.js"></script>
		
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->
	
	</head>
	<body id="gesecond-initial-registration">
		<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
		<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
		<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
		<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
		<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
		<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
		<!-- Add by SunJiaYang for アカウント管理の簡素化 2014/11/19 Start -->
		<% 
			String ankUserPwdInitFlg = "";
			if (request.getSession().getAttribute("ankUserPwdInitFlg") != null) {
				ankUserPwdInitFlg = (String)request.getSession().getAttribute("ankUserPwdInitFlg");
			}
			
			String ankAcars = "";
			if (request.getSession().getAttribute("ankAcars") != null) {
				ankAcars = (String)request.getSession().getAttribute("ankAcars");
			}
		%>
		<!-- Add by SunJiaYang for アカウント管理の簡素化 2014/11/19 End -->
		<jsp:include page="IncludeHeaderNew3.jsp"></jsp:include>
		
		<!-- [[[ GESECOND-MAIN-AREA ]]] -->
		<div id="gesecond-main-area" class="gesecond-structure">
			<div class="gesecond-structure-content">
				<html:form action="/A004.do?mode=UPD">
					<bean:define id="login_is_email" name="login_is_email" scope="session" type="String"/>
					<bean:define id="login_email" name="login_email" scope="session" type="String"/>
					
					<input type="hidden" name="secongPlus"  id="secongPlus"  value ='<%=ankAcars%>'>
					<input type="hidden" name="login_is_email"  id="login_is_email"  value ='<bean:write name="login_is_email"/>'>
					
					<div id="gesecond-main-area-header">
						<header id="gesecond-heading-lvl01">
							<h1><span class="gesecond-simple-ttl"><img src="images/initial_registration_ttl.png" alt="初期登録" /></span></h1>
						</header>
					</div>
					<div>
						<b><font size= 2  color="red">
				      	<span id ="errorinfo">
				      	</span></font></b>
			      	</div>
					<div class="gesecond-basic-panel-A01">
						<div class="gesecond-basic-panel-A01-content">
							<div class="gesecond-basic-panel-A01-content-inner">
								<ul class="gesecond-form-data-list-A01">
									<li>
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title">ユーザーID</dt>
											<dd class="gesecond-form-data-contents">
											 <logic:equal value="1" name="login_is_email">
												<bean:define id="userId" name="userId" scope="session" type="String"/>
												<html:hidden name="A004Form" property="sedA004VO.ankUserId" value="<%=userId %>" />
												<bean:write name="login_email" scope="session" />
											 </logic:equal>
											 <logic:notEqual value="1" name="login_is_email">
												<bean:define id="userId" name="userId" scope="session" type="String"/>
												<html:hidden name="A004Form" property="sedA004VO.ankUserId" value="<%=userId %>" />
												<bean:write name="userId" scope="session" />
											 </logic:notEqual>
											</dd>
										</dl>
									</li>
									<li>
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title"><label for="knjUserName">アカウント名</label></dt>
											<logic:notEqual name="ankStoreFlag" value="1">
												<dd class="gesecond-form-data-contents">
												 <logic:notEqual value="1" name="login_is_email">
													<img src="images/REQUIRE.gif" class="alignright" />&nbsp;
												</logic:notEqual>
												</dd>
											</logic:notEqual>
											<dd class="gesecond-form-data-contents">
												<bean:define id="UserName" name="UserName" scope="session" type="String"/>
												<bean:define id="UserEmail" name="UserEmail" scope="session" type="String"/>
												<bean:define id="UserEmail2" name="UserEmail2" scope="session" type="String"/>
												<logic:equal name="ankStoreFlag" value="1">
													<bean:write name="UserName" scope="session" />
													<html:hidden name="A004Form" property="sedA004VO.knjUserName" value="<%=UserName%>" />
												</logic:equal>
												<logic:notEqual name="ankStoreFlag" value="1">
													<span class="gesecond-form-data">
														 <logic:equal value="1" name="login_is_email">
															<bean:write name="UserName" scope="session" />
															<html:hidden name="A004Form" property="sedA004VO.knjUserName" value="<%=UserName%>" />
														 </logic:equal>
														 <logic:notEqual value="1" name="login_is_email">
															<html:text name="A004Form" property="sedA004VO.knjUserName" value="<%=UserName%>" maxlength="12" styleClass="validate gesecond-text gesecond-input-375 chkzenkaku"  styleId="knjUserName"/>
														 </logic:notEqual>
													</span>
												</logic:notEqual>
											</dd>
										</dl>
									</li>
									<li class="second_li_part1">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title"><label for="mailFstInput">メールアドレス1</label></dt>
											<dd class="gesecond-form-data-contents" style="width: 40px;">
												<%if(!"1".equals(ankAcars)) {%>
													<img src="images/REQUIRE.gif" class="alignright" />
												<%}%>&nbsp;
											</dd>
											<dd class="gesecond-form-data-contents">
											<!-- MOD  BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 START -->
												<%if (!"".equals(UserEmail) && UserEmail != null) { %>
													<logic:equal name="ankStoreFlag" value="1">		
														<span class="gesecond-form-data">
														<!-- Mod by SunJiaYang for アカウント管理の簡素化 2014/11/19 Start-->
															<%if("1".equals(ankAcars)) {%>
																<html:text name="A004Form" property="sedA004VO.ankEmail" maxlength="50" value="<%=UserEmail%>" styleClass="validate gesecond-text gesecond-input-375 chkmail gesecond-disabled" readonly="true" styleId="mailFstInput"/>
															<%} else { %>
																<html:text name="A004Form" property="sedA004VO.ankEmail" maxlength="50" value="<%=UserEmail%>" styleClass="validate gesecond-text gesecond-input-375 chkmail" styleId="mailFstInput"/>
															<%} %>
														<!-- Mod by SunJiaYang for アカウント管理の簡素化 2014/11/19 End-->	
														</span>
														<small id="gesecond-zip-message1" class="gesecond-form-note-A04" style="margin-left:0px;top:2px;">※こちらに登録頂いたE-mailアドレスに重要なお知らせをお送りする場合がございます。</small>
														<br>
														<small id="gesecond-zip-message1" class="gesecond-form-note-A04" style="top:-1px;">ご本人様のE-mailアドレスのご登録をお願いします。</small>
													</logic:equal>
													<logic:notEqual name="ankStoreFlag" value="1">
												   		<span class="gesecond-form-data">
												   		<!-- Mod by SunJiaYang for アカウント管理の簡素化 2014/11/19 Start-->
												   		<%if("1".equals(ankAcars)) {%>
												   			<html:text name="A004Form" property="sedA004VO.ankEmail" maxlength="50" value="<%=UserEmail%>" styleClass="validate gesecond-text gesecond-input-375 chkmail gesecond-disabled" readonly="true" styleId="mailFstInput"/>
												   		<%} else { %>
												   			<html:text name="A004Form" property="sedA004VO.ankEmail" maxlength="50" value="<%=UserEmail%>" styleClass="validate gesecond-text gesecond-input-375 chkmail" styleId="mailFstInput"/>
												   		<%} %>
												   		<!-- Mod by SunJiaYang for アカウント管理の簡素化 2014/11/19 End-->
												   		</span>
														<small id="gesecond-zip-message1" class="gesecond-form-note-A04" style="margin-left:0px;top:2px;">※こちらに登録頂いたE-mailアドレスに重要なお知らせをお送りする場合がございます。</small>
														<br>
														<small id="gesecond-zip-message1" class="gesecond-form-note-A04" style="top:-1px;">ご本人様のE-mailアドレスのご登録をお願いします。</small>
													</logic:notEqual>
												<%} else { %>
												   	<span class="gesecond-form-data">
												   		<html:text name="A004Form" property="sedA004VO.ankEmail" maxlength="50" styleClass="validate gesecond-text gesecond-input-375 chkmail" styleId="mailFstInput"/>
												   	</span>
													<small id="gesecond-zip-message1" class="gesecond-form-note-A04" style="margin-left:0px;top:2px;">※こちらに登録頂いたE-mailアドレスに重要なお知らせをお送りする場合がございます。</small>
													<br>
													<small id="gesecond-zip-message1" class="gesecond-form-note-A04" style="top:-1px;">ご本人様のE-mailアドレスのご登録をお願いします。</small>
												<%} %>
											<!-- MOD  BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 END -->
											</dd>
										</dl>
									</li>
									<li class="second_li_part1">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title"><label for="mailScndInput">メールアドレス1（再入力）</label></dt>
											<dd class="gesecond-form-data-contents" style="width: 40px;">
												<%if(!"1".equals(ankAcars)) {%>
													<img src="images/REQUIRE.gif" class="alignright" />
												<%}%>&nbsp;
											</dd>
											<dd class="gesecond-form-data-contents">
												<span class="gesecond-form-data">
												<!-- Mod by SunJiaYang for アカウント管理の簡素化 2014/11/19 Start-->
												<%if("1".equals(ankAcars) && !"".equals(UserEmail) && UserEmail != null) {%>
													<html:text name="A004Form" property="sedA004VO.ankEmail2" maxlength="50" value="<%=UserEmail%>" styleClass="validate gesecond-text gesecond-input-375 chkmailCheck gesecond-disabled" readonly="true" styleId="mailScndInput"/>
												<%} else { %>
													<html:text name="A004Form" property="sedA004VO.ankEmail2" maxlength="50" styleClass="validate gesecond-text gesecond-input-375 chkmailCheck" styleId="mailScndInput"/>
												<%} %>
												<!-- Mod by SunJiaYang for アカウント管理の簡素化 2014/11/19 End-->
												</span>
											</dd>
										</dl>
									</li>
									<li class="second_li_part1">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title"><label for="mailFstInput2">メールアドレス2</label></dt>
											<dd class="gesecond-form-data-contents"><img src="images/any.gif" class="alignright" />&nbsp;</dd>
											<dd class="gesecond-form-data-contents">
												<%if (!"".equals(UserEmail2) && UserEmail2 != null) { %>
													<logic:equal name="ankStoreFlag" value="1">		
														<span class="gesecond-form-data"><html:text name="A004Form" property="sedA004VO.ankEmailExtrA" maxlength="50" value="<%=UserEmail2%>" styleClass="validate gesecond-text gesecond-input-375 chkmail2" styleId="mailFstInput2"/></span>
													</logic:equal>
													<logic:notEqual name="ankStoreFlag" value="1">
												   		<span class="gesecond-form-data"><html:text name="A004Form" property="sedA004VO.ankEmailExtrA" maxlength="50" value="<%=UserEmail2%>" styleClass="validate gesecond-text gesecond-input-375 chkmail2" styleId="mailFstInput2"/></span>
													</logic:notEqual>
												<%} else { %>
												   	<span class="gesecond-form-data"><html:text name="A004Form" property="sedA004VO.ankEmailExtrA" maxlength="50" styleClass="validate gesecond-text gesecond-input-375 chkmail2" styleId="mailFstInput2"/></span>
												<%} %>
											</dd>
										</dl>
									</li>
									<li class="second_li_part1">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title"><label for="mailScndInput2">メールアドレス2（再入力）</label></dt>
											<dd class="gesecond-form-data-contents"><img src="images/any.gif" class="alignright" />&nbsp;</dd>
											<dd class="gesecond-form-data-contents">
												<span class="gesecond-form-data"><html:text name="A004Form" property="sedA004VO.ankEmailExtrA2" maxlength="50" styleClass="validate gesecond-text gesecond-input-375 chkmailCheck2" styleId="mailScndInput2"/></span>
											</dd>
										</dl>
									</li>
									<li class="second_li_part1">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title"><label for="passInitial">初期パスワード</label></dt>
											<dd class="gesecond-form-data-contents"><img src="images/REQUIRE.gif" class="alignright" />&nbsp;</dd>
											<dd class="gesecond-form-data-contents">
												<span class="gesecond-form-data">
												<!-- Mod by SunJiaYang for アカウント管理の簡素化 2014/11/19 Start-->
												<%if("1".equals(ankUserPwdInitFlg)) {%>
													<!-- 20170411 mod by ShanYi for パスワード桁数対応  maxlength:50⇒12　Start -->
													<html:password name="A004Form" property="sedA004VO.ankUserPwd" maxlength="12" styleClass="validate gesecond-text gesecond-input-375 chkprivilegepassInitial" styleId="passInitial"/>
												<%} else { %>
													<html:password name="A004Form" property="sedA004VO.ankUserPwd" maxlength="12" styleClass="validate gesecond-text gesecond-input-375 chkpassInitial" styleId="passInitial"/>
													<!-- 20170411 mod by ShanYi for パスワード桁数対応  maxlength:50⇒12　End -->
												<%} %>
												<!-- Mod by SunJiaYang for アカウント管理の簡素化 2014/11/19 Start-->
												</span>
											</dd>
										</dl>
									</li>
									<logic:present name="sameMailList">
								 		<bean:size id="cnt" name="sameMailList"/>
										<logic:greaterThan value="1" name="cnt">
											<li>
												<dl class="gesecond-form-definition-A01">
													<dt class="gesecond-form-data-title">対象アカウント</dt>
													<dd class="gesecond-form-data-contents">
														<span class="gesecond-form-data">
															<table>
														<logic:iterate id="item" name="sameMailList" indexId="idx">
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
										
									<li class="second_li_part2">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title">
											<logic:present name="sameMailList">
												<bean:size id="cnt" name="sameMailList"/>
												<input id="mailCount"  name="mailCount" type="hidden" value="<%=cnt %>" />
												1-<%=cnt %>の現在のパスワードを入力
											</logic:present>
											<logic:notPresent name="sameMailList">
												<input id="mailCount"  name="mailCount" type="hidden" value="0" />
											</logic:notPresent>
											</dt>
											<dd class="gesecond-form-data-contents">&nbsp;</dd>
											<dd class="gesecond-form-data-contents">
												<span class="gesecond-form-data">
												<html:radio name="A004Form" property="sedA004VO.useInitPwd" value="1"/> 既存のパスワードを利用する
												<br/>
												<html:radio name="A004Form" property="sedA004VO.useInitPwd" value="2"/> 新しいパスワードを設定する
												</span>
											</dd>
										</dl>
									</li>
										
									<li>
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title"><label for="passFstInput" id="label_Pwd2">新パスワード</label></dt>
											<dd class="gesecond-form-data-contents"><img src="images/REQUIRE.gif" class="alignright" />&nbsp;</dd>
											<dd class="gesecond-form-data-contents">
												<!-- 20170411 mod by ShanYi for パスワード桁数対応  maxlength:50⇒12　Start -->
												<span class="gesecond-form-data"><html:password name="A004Form" property="sedA004VO.ankUserPwd2" maxlength="12" styleClass="validate gesecond-text gesecond-input-375 chkpassUsers" styleId="passFstInput" /></span>
												<!-- 20170411 mod by ShanYi for パスワード桁数対応  maxlength:50⇒12　End -->
												<small class="gesecond-form-note-A01">8文字以上12文字以内の半角英数字で設定してください。<br/>英字の大文字と小文字は区別されます。</small>
											</dd>
										</dl>
									</li>
									<li class="li_UserPwd3">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title"><label for="passScndInput">新パスワード（再入力）</label></dt>
											<dd class="gesecond-form-data-contents"><img src="images/REQUIRE.gif" class="alignright" />&nbsp;</dd>
											<dd class="gesecond-form-data-contents">
												<!-- 20170411 mod by ShanYi for パスワード桁数対応  maxlength:50⇒12　Start -->
												<span class="gesecond-form-data"><html:password name="A004Form" property="sedA004VO.ankUserPwd3" maxlength="12" styleClass="validate gesecond-text gesecond-input-375 chkpassUsersCheck" styleId="passScndInput"/></span>
												<!-- 20170411 mod by ShanYi for パスワード桁数対応  maxlength:50⇒12　End -->
											</dd>
										</dl>
									</li>
								    <input name="CanUseShiharaisyo" type="hidden" value="">
								    <input name="CanUseMousikomisy" type="hidden" value="">
								    <input name="CanUsePaymentPlan" type="hidden" value="">
								    <input name="CanUseWebMousikom" type="hidden" value="">
								</ul>
							</div><!-- / .gesecond-basic-panel-A01-content-inner -->
						</div><!-- / .gesecond-basic-panel-A01-content -->
					</div><!-- / .gesecond-basic-panel-A01 -->
					<div class="gesecond-form-footer-A01">
						<div class="gesecond-form-footer-center">
							<input class="formValidate" type="submit" value="    登 録    "/>    
						</div><!-- / .gesecond-form-footer-center -->
					</div><!-- / .gesecond-form-footer-A01 -->
				</html:form>
			</div><!-- /gesecond-structure-content -->
		</div><!-- / #gesecond-main-area .gesecond-structure -->
		<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
		
		<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
		
		<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
		<jsp:include page="IncludeFooterNew4.jsp"></jsp:include>
		<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->
	</body>
<%
	String PwdErrInfo = (String)request.getAttribute("PwdErrInfo");
	if (PwdErrInfo!=null && !"".equals(PwdErrInfo)) {
%>
<script language="JavaScript">
	document.getElementById("errorinfo").innerHTML = '<%=PwdErrInfo%>';
	document.forms["A004Form"].elements["sedA004VO.ankUserPwd"].value = "";		
	document.forms["A004Form"].elements["sedA004VO.ankUserPwd2"].value = "";
	document.forms["A004Form"].elements["sedA004VO.ankUserPwd3"].value = "";
	
</script>
<%} %>
<!-- Mod by SunJiaYang for アカウント管理の簡素化 2014/11/19 Start-->
<%
	String PwdDbChk = (String)request.getAttribute("PwdDbChk");
	if (PwdDbChk!=null && "failure".equals(PwdDbChk)) {
%>
<script language="JavaScript">
	$(".chkprivilegepassInitial").addClass("gesecond-error").parent().append('<p class="gesecond-error">初期パスワードの内容が正しくありません。</p>');
	
	document.forms["A004Form"].elements["sedA004VO.ankUserPwd"].value = "";		
	document.forms["A004Form"].elements["sedA004VO.ankUserPwd2"].value = "";
	document.forms["A004Form"].elements["sedA004VO.ankUserPwd3"].value = "";

</script>
<%} %>
<!-- Mod by SunJiaYang for アカウント管理の簡素化 2014/11/19 Start-->
<script language="JavaScript">

</script>
</html>