<%
	 /**
	 *
	 * File Name: A024.jsp (メールアドレス変更画面)
	 *　　　　 
	 * Created: 2008/7/18
	 * Original Author: Sun Yao(DHC)
	 *
	 * Classification: GE Confidential
	 * 
	 *-----------------------------------------------------------
	 * [VSS HISTORY]
	 * Last Check In $Date: 2009/08/03 23:21:28 $
	 * Last Modify $Modtime: $
	 * $Workfile: $
	 * $Revision: 1.3 $
	 * $Author: dhconadmin $
	 *-----------------------------------------------------------
	 *　Version      When            Who            Why
	 *-----------------------------------------------------------
	 *	1.0		2008/7/18		Sun Yao		新規作成
	 *	2.0		2014/11/13		SunJiaYang	アカウント管理の簡素化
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
	<script src="js/A024_validation.js"></script>
	<script src="js/CommonFunction.js"></script>
	
	<!--[if lt IE 9]>
	<script src="/assets/js/html5.js"></script>
	<![endif]-->

	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->
	
</head>
<!-- ADD BY SUNJIAYANG FOR アカウント管理の簡素化 2014/11/21 START -->
<%	
	String ankAcars = "";
	if(request.getSession().getAttribute("ankAcars")!=null && !"".equals(request.getSession().getAttribute("ankAcars"))){
		ankAcars = request.getSession().getAttribute("ankAcars").toString();
	}
%>
<!-- ADD BY SUNJIAYANG FOR アカウント管理の簡素化 2014/11/21 END  -->
<body id="gesecond-initial-registration">
	<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
	<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
	<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
	<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
	<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
	<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->

	<html:form styleClass="gesecond-form" action="/A024.do">
	<bean:define id="userId" name="userId" scope="session" type="String"/>
	<bean:define id="UserName" name="UserName" scope="session" type="String"/>
	
	<jsp:include page="IncludeHeaderNew.jsp"></jsp:include>
	
		<!-- [[[ GESECOND-MAIN-AREA ]]] -->
		<div id="gesecond-main-area" class="gesecond-structure">
			<div class="gesecond-structure-content">
			
				<div id="gesecond-main-area-header">
					<header id="gesecond-heading-lvl01">
						<h1><span class="gesecond-simple-ttl"><img src="images/initial_ttl.png" alt="アカウント情報" /></span></h1>
					</header>
				<!-- / #gesecond-main-area-header -->
				</div>
				<logic:notEqual name="specialUserPar" value="1">
					<!-- 20170329 Mod by shanyi for S+アカウントの時、文言変更 start -->
					<logic:equal value="1" name="login_is_email">
						<p class="gesecond-normal"><b>メールアドレス2の変更が可能です。</b></p>
					</logic:equal>
					<logic:notEqual value="1" name="login_is_email">
						<p class="gesecond-normal"><b>メールアドレスの変更が可能です。</b></p>
					</logic:notEqual>
					<!-- 20170329 Mod by shanyi for S+アカウントの時、文言変更 end -->
				</logic:notEqual>
				<logic:notEmpty name="errors">
					<div class="gesecond-ui-corner-left">
					<logic:iterate id="error" name="errors">
						<FONT color="#0000FF" style="font-size: 87.5%;line-height:1.5;">&nbsp;<bean:write name="error"/></FONT><br/>
					</logic:iterate>
					</div>
				</logic:notEmpty>
				
				<div class="gesecond-basic-panel-A01">
					<div class="gesecond-basic-panel-A01-content">
						<div class="gesecond-basic-panel-A01-content-inner">
							<ul class="gesecond-form-data-list-A01">
								<li>
									<dl class="gesecond-form-definition-A01">
										<dt class="gesecond-form-data-title">ユーザーID</dt>
										<dd class="gesecond-form-data-contents">
											<!-- 20170315 mod by shanyi for S+ユーザーID表示の修正 start -->
											<span class="gesecond-form-data">
											 <logic:equal value="1" name="login_is_email">
												<bean:write name="login_email" scope="session" />
											 </logic:equal>
											 <logic:notEqual value="1" name="login_is_email">
												<bean:write name="userId" scope="session" />
											 </logic:notEqual>
											</span>
											<!-- 20170315 mod by shanyi for S+ユーザーID表示の修正 end -->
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
							<div id="div01" style= "display:block">
								<li>
									<dl class="gesecond-form-definition-A01">
										<dt class="gesecond-form-data-title">メールアドレス1</dt>
										<dd class="gesecond-form-data-contents">
											<span class="gesecond-form-data"><bean:write name="A024Form" property="a024vo.mailAdd"/></span>
										</dd>
									</dl>
								</li>
								
								<li>
									<dl class="gesecond-form-definition-A01">
										<dt class="gesecond-form-data-title">メールアドレス2</dt>
										<dd class="gesecond-form-data-contents">
											<span class="gesecond-form-data"><bean:write name="A024Form" property="a024vo.mailExtra"/></span>
										</dd>
									</dl>
								</li>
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
							<div id="div02" style= "display:none">
								<li>
									<dl class="gesecond-form-definition-A01">
										<dt class="gesecond-form-data-title"><label for="mailInitial">メールアドレス1</label></dt>
										<dd class="gesecond-form-data-contents"><img src="images/REQUIRE.gif" class="alignright" />&nbsp;</dd>
										<dd class="gesecond-form-data-contents">
										<!-- Mod by SunJiaYang for アカウント管理の簡素化 2014/11/19 Start-->
											<span class="gesecond-form-data">
											<%if("1".equals(ankAcars)) {%>
												<html:text styleClass="gesecond-ime-mode validate gesecond-text gesecond-input-375 chkmail gesecond-disabled" readonly="true" styleId="mailInitial" name="A024Form" property="a024vo.mailAdd" maxlength="50"/>
											<%} else { %>
												<html:text styleClass="gesecond-ime-mode validate gesecond-text gesecond-input-375 chkmail" styleId="mailInitial" name="A024Form" property="a024vo.mailAdd" maxlength="50"/>
											<%} %>	
											</span>
										<!-- Mod by SunJiaYang for アカウント管理の簡素化 2014/11/19 End-->
										</dd>
									</dl>
								</li>
								<li>
									<dl class="gesecond-form-definition-A01">
										<dt class="gesecond-form-data-title"><label for="mailFstInput">メールアドレス1（再入力）</label></dt>
										<dd class="gesecond-form-data-contents"><img src="images/REQUIRE.gif" class="alignright" />&nbsp;</dd>
										<dd class="gesecond-form-data-contents">
											<!-- Mod by SunJiaYang for アカウント管理の簡素化 2014/11/19 Start-->
											<span class="gesecond-form-data">
											<%if("1".equals(ankAcars)) {%>
												<html:text styleClass="gesecond-ime-mode validate gesecond-text gesecond-input-375 chkmailCheck gesecond-disabled" readonly="true" styleId="mailFstInput" name="A024Form" property="a024vo.mailAddR" maxlength="50"/>
											<%} else { %>
												<html:text styleClass="gesecond-ime-mode validate gesecond-text gesecond-input-375 chkmailCheck" styleId="mailFstInput" name="A024Form" property="a024vo.mailAddR" maxlength="50"/>
											<%} %>	
											<!-- Mod by SunJiaYang for アカウント管理の簡素化 2014/11/19 End-->
										</dd>
									</dl>
								</li>
								<li>
									<dl class="gesecond-form-definition-A01">
										<dt class="gesecond-form-data-title"><label for="mailInitial2">メールアドレス2</label></dt>
										<dd class="gesecond-form-data-contents"><img src="images/any.gif" class="alignright" />&nbsp;</dd>
										<dd class="gesecond-form-data-contents">
											<span class="gesecond-form-data"><html:text styleClass="gesecond-ime-mode validate gesecond-text gesecond-input-375 chkmail2" styleId="mailInitial2" name="A024Form" property="a024vo.mailExtra" maxlength="50"/></span>
										</dd>
									</dl>
								</li>
								<li>
									<dl class="gesecond-form-definition-A01">
										<dt class="gesecond-form-data-title"><label for="mailFstInput2">メールアドレス2（再入力）</label></dt>
										<dd class="gesecond-form-data-contents"><img src="images/any.gif" class="alignright" />&nbsp;</dd>
										<dd class="gesecond-form-data-contents">
											<span class="gesecond-form-data"><html:text styleClass="gesecond-ime-mode validate gesecond-text gesecond-input-375 chkmailCheck2" styleId="mailFstInput2" name="A024Form" property="a024vo.mailExtraR" maxlength="50"/></span>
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
						<div class="gesecond-form-footer-center" id="div03" style= "display:none">
							<input class="formValidate googleEventBtn" type="button" value="変更を保存する"/>
						<!-- / .gesecond-form-footer-center -->
						</div>
					<!-- / .gesecond-form-footer-A01 -->
					</div>
				</logic:notEqual>
			<!-- /gesecond-structure-content -->
			</div>
			<!-- / #gesecond-main-area .gesecond-structure -->
		</div>
		<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
		
		<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
		
		<jsp:include page="IncludeFooterNew5.jsp"></jsp:include>
		
	<html:hidden name="A024Form" property="mode"/>
	</html:form>
</body>
</html>
