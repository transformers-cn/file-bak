
<%
	 /**
	 *
	 * File Name: A023.jsp (パスワード変更画面)
	 *　　　　 
	 * Created: 2008/7/18
	 * Original Author: Sun Yao(DHC)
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
	 *	1.0		2008/7/18		Sun Yao		新規作成
	 *	2.0		2013/05/15		SunJiaYang	ユーザＩＤ,PASSを忘れた場合にメール通知
	 *	3.0		2014/11/19		SunJiaYang	アカウント管理の簡素化
	 **/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>


<!DOCTYPE html>
<html lang="ja">
<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 	<title>アカウント情報 | SMFLキャピタル SECOND PLUS</title> -->
	<title>アカウント情報 | 三井住友ファイナンス＆リース SECOND PLUS</title>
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
	<script src="js/A023_validation.js"></script>
	
	<!--[if lt IE 9]>
	<script src="js/html5.js"></script>
	<![endif]-->
	
	<script language="JavaScript">
		function ErrorDisplay() {
			document.getElementById("div01").style.display="none";
			document.getElementById("div02").style.display="block";
			document.getElementById("button01").style.display="none";
			document.getElementById("div03").style.display="block";
		}
	</script>
	
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->
	
</head>
<!-- ADD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 START  -->
<%	
	String displayFlag = "";
	if(request.getSession().getAttribute("displayFlag")!=null && !"".equals(request.getSession().getAttribute("displayFlag"))){
		displayFlag = request.getSession().getAttribute("displayFlag").toString();
	}
	String mode = "";
	if(request.getParameter("mode") != null && !"".equals(request.getParameter("mode"))){
		mode = request.getParameter("mode").toString();
	}
	request.setAttribute("mode", mode);
%>
<!-- ADD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 END  -->

<!-- MOD  BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 （onloadを追加です）-->
<body id="gesecond-initial-registration" <%if("1".equals(displayFlag)) {%>onload="ErrorDisplay()"<% }%>>
	<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
	<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
	<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
	<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
	<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
	<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->

	<html:form styleClass="gesecond-form" action="/A023.do?mode=UPD">
	<bean:define id="userId" name="userId" scope="session" type="String"/>
	<bean:define id="UserName" name="UserName" scope="session" type="String"/>
	
	<jsp:include page="IncludeHeaderNew.jsp"></jsp:include>
	
	<!-- [[[ GESECOND-MAIN-AREA ]]] -->
	<div id="gesecond-main-area" class="gesecond-structure">
		<div class="gesecond-structure-content">
		
		<div id="gesecond-main-area-header">
			<header id="gesecond-heading-lvl01">
				<h1><span class="gesecond-simple-ttl"><img src="images/initial_ttl.png" alt="アカウント情報" /></span></h1>
			</header> <!-- / #gesecond-main-area-header -->
		</div>
		
		<p class="gesecond-normal">
			<logic:notEqual value="UPD" name="mode">
				<b>パスワードの変更が可能です。</b>
			</logic:notEqual>
		</p>
		
		<div class="gesecond-ui-corner-left">
			<jsp:include page="showErrorMessage.jsp"></jsp:include>
		</div>
		
		<logic:equal name="msgFlag" value="1">
			<logic:notEmpty name="msgList">
				<div class="gesecond-ui-corner-left">
				<logic:iterate id="msg" name="msgList">
					<FONT color="#0000FF" style="font-size: 87.5%;line-height:1.5;">&nbsp;<bean:write name="msg"/></FONT><br/>
				</logic:iterate>
				</div>
			</logic:notEmpty>
		</logic:equal>
		
		
		
		<logic:equal name="specialUserPar" value="1">
			<div class="gesecond-ui-corner-left">
				<B><FONT color="#0000FF" style="font-size: 12">社員はこの画面では変更できません。</FONT></B><br/>
				<B><FONT color="#0000FF" style="font-size: 12">ログインし直しストアコード入力画面下よりご利用下さい。</FONT></B>
			</div>
		</logic:equal>
		
		<div class="gesecond-basic-panel-A01">
			<div class="gesecond-basic-panel-A01-content">
				<div class="gesecond-basic-panel-A01-content-inner">
					<ul class="gesecond-form-data-list-A01">
						<li>
							<dl class="gesecond-form-definition-A01">
								<dt class="gesecond-form-data-title">ユーザーID</dt>
								<dd class="gesecond-form-data-contents">
									<span class="gesecond-form-data">
									 <logic:equal value="1" name="login_is_email">
										<bean:write name="login_email" scope="session" />
									 </logic:equal>
									 <logic:notEqual value="1" name="login_is_email">
										<bean:write name="userId" scope="session" />
									 </logic:notEqual>
									</span>
								</dd>
							</dl>
						</li>
						<li>
							<dl class="gesecond-form-definition-A01">
								<dt class="gesecond-form-data-title">アカウント名</dt>
								<dd class="gesecond-form-data-contents">
									<span class="gesecond-form-data"><bean:write name="UserName"scope="session"/></span>
								</dd>
							</dl>
						</li>
						<div id="div01" style="display:block">
							<li>
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">パスワード</dt>
									<dd class="gesecond-form-data-contents">
										<span class="gesecond-form-data">パスワードは表示されません。</span>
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
								</dd>
							</dl>
						</li>
					</logic:greaterThan>
				</logic:present>
							<logic:notEqual name="specialUserPar" value="1">
							<li>
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title"></dt>
									<dd class="gesecond-form-data-contents">
									<span class="gesecond-form-data"><input type="button" class="gesecond-button-type-04 googleEventBtn" id="button01" value="変更" onclick='document.getElementById("div01").style.display="none";document.getElementById("div02").style.display="block";document.getElementById("button01").style.display="none";document.getElementById("div03").style.display="block";'></span>
									</dd>
								</dl>
							</li>
							</logic:notEqual>
						</div>
						<div id="div02" style="display:none">
							<li>
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title"><label for="passInitial">現在のパスワード</label></dt>
									<dd class="gesecond-form-data-contents"><img src="images/REQUIRE.gif" class="alignright" />&nbsp;</dd>
									<dd class="gesecond-form-data-contents">
										<html:hidden name="A023Form" property="a023vo.uiPwd"/>
										<span class="gesecond-form-data"><html:password  styleClass="validate gesecond-text gesecond-input-375 chkpassInitial" styleId="passInitial" name="A023Form" property="a023vo.oldPwd" maxlength="50"/></span>
										<logic:notEmpty name="errorsOLDPASSWORD">
											<logic:iterate id="errorOLDPASSWORD" name="errorsOLDPASSWORD">
												<p class="gesecond-error" style="font-size:14px;"><bean:write name="errorOLDPASSWORD"/></p>
											</logic:iterate>
										</logic:notEmpty>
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
							<li>
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">
										<label for="passFstInput">新しいパスワード</label>
										<logic:present name="sameMailList">
							 				<bean:size id="cnt" name="sameMailList"/>
							 				<br/>
											<logic:greaterThan value="1" name="cnt">1-<%=cnt %>の現在のパスワードを入力</logic:greaterThan>
										</logic:present>
									</dt>
									<dd class="gesecond-form-data-contents"><img src="images/REQUIRE.gif" class="alignright" />&nbsp;</dd>
									<dd class="gesecond-form-data-contents">
										<!-- 20170411 mod by ShanYi for パスワード桁数対応  maxlength:50⇒12　Start -->
										<span class="gesecond-form-data"><html:password styleClass="validate gesecond-text gesecond-input-375 chkpassUsers" styleId="passFstInput" name="A023Form" property="a023vo.newPwd" maxlength="12"/></span> 
										<!-- 20170411 mod by ShanYi for パスワード桁数対応  maxlength:50⇒12　End -->
										<logic:notEmpty name="errorsNEWPASSWORD">
											<logic:iterate id="errorNEWPASSWORD" name="errorsNEWPASSWORD">
												<p class="gesecond-error" style="font-size:14px;"><bean:write name="errorNEWPASSWORD"/></p>
											</logic:iterate>
										</logic:notEmpty>
										<small class="gesecond-form-note-A01">8文字以上12文字以内の半角英数字で設定してください。<br/>英字の大文字と小文字は区別されます。</small>
									</dd>
								</dl>
							</li>
							<li>
								<!-- MOD BY SUNJIAYANG FOR S0120009 ユーザＩＤ,PASSを忘れた場合にメール通知 20130517 （style="height:30px;"）-->
								<dl class="gesecond-form-definition-A01" style="height:30px;">
									<dt class="gesecond-form-data-title"><label for="passScndInput">新しいパスワード（再入力）</label></dt>
									<dd class="gesecond-form-data-contents"><img src="images/REQUIRE.gif" class="alignright" />&nbsp;</dd>
									<dd class="gesecond-form-data-contents">
										<!-- 20170411 mod by ShanYi for パスワード桁数対応  maxlength:50⇒12　Start -->
										<span class="gesecond-form-data"><html:password styleClass="validate gesecond-text gesecond-input-375 chkpassUsersCheck" styleId="passScndInput" name="A023Form" property="a023vo.newPwdR" maxlength="12"/></span>
										<!-- 20170411 mod by ShanYi for パスワード桁数対応  maxlength:50⇒12　End -->
									</dd>
								</dl>
							</li>
						</div>
					</ul>
				<!-- / .gesecond-basic-panel-A01-content-inner -->
				</div>
			<!-- / .gesecond-basic-panel-A01-content -->
			</div>
		<!-- / .gesecond-basic-panel-A01 -->
		</div>

		<logic:notEqual name="specialUserPar" value="1">
			<div class="gesecond-form-footer-A01">
				<div class="gesecond-form-footer-center" id="div03" style="display:none">
					<input class="formValidate googleEventBtn" type="button" value="変更を保存する"/> <!-- / .gesecond-form-footer-center -->
				</div>
			<!-- / .gesecond-form-footer-A01 -->
			</div>
		</logic:notEqual>

		<!-- /gesecond-structure-content -->
		</div>
	<!-- / #gesecond-main-area .gesecond-structure -->
	</div>
	<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
	
	<noscript>
	<p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p>
	</noscript>
	
	<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
	<jsp:include page="IncludeFooterNew5.jsp"></jsp:include>
	<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->
	
	<html:hidden name="A023Form" property="mode"/>
	</html:form>
	</body>
</html>

