<%
/**
*
* File Name: C002.jsp (ストアコード入力)
*　　　　 
* Created: 2012/9/06
* Original Author: WangGuangHui(DHC)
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
*	1.0		2012/9/06		WangGuangHui	 新規作成

**/
%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ page import = "jp.co.gesc.base.constant.SystemConstant" %>
<%@ page errorPage = "/WEB-INF/jsp/GlobalError.jsp" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %> 
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>

<%
	boolean isUser = false;
	isUser = ("1".equals(request.getSession().getAttribute("CanUseStaffMaintain")))?false:true;
%>

<!DOCTYPE html>
<html lang="ja">
<html:form action="/C002.do">
<input type="hidden" name="mode" value="INI">
	<head>
		<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
		<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 		<title>ストアコード入力 | SMFLキャピタル SECOND PLUS</title>	 -->
		<title>ストアコード入力 | 三井住友ファイナンス＆リース SECOND PLUS</title>	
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
		<script src="js/validation.js"></script>
		<SCRIPT language=JavaScript src="js/CommonFunction.js"></SCRIPT>
		<SCRIPT language=VbScript src="js/CheckStringData.vbs"></SCRIPT>
		<SCRIPT language=JavaScript src="js/ClientErrorMessage.js"></SCRIPT>
		<bean:define id="ankStoreFlag" name="ankStoreFlag" scope="session" type="String"/>
		<bean:define id="userAppliIDMap" name="USER_APP_INFO_KEY" property="appliIDs"/>
		<!--[if lt IE 9]>
		<script src="js/html5.js"></script>
		<![endif]-->
	</head>
	<body id="gesecond-contact-us">
	
		<!-- [[[ GESECOND-HEADER-AREA ]]] -->
			<div id="gesecond-global-header-area" class="gesecond-structure">
				<div class="gesecond-structure-content">
					<header>
						<div id="gesecond-global-header">
							<h1 id="gesecond-header-site-identity">
							    <!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 								<span id="gesecond-ge-capital-logo"><img src="images/header_logo_ge_capital.png" alt="SMFLキャピタル" /></span> -->
								<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
								<span id="gesecond-second-logo"><img src="images/header_logo_second.png" alt="SECOND PLUS Toral Service Site" /></span>
							</h1>
							<h1 id="gesecond-header-account-name">
							</h1>
							<h3 class="gesecond-select-action-area-A01" style=" margin-top: -5px; margin-left: 185px;">
								<dl class="gesecond-form-definition-A01">
									<dd class="gesecond-form-data-contents">
									 	<!-- 20180525 add by ShanYi for 社内SECONDへSAMの項目表示 Start -->
										<span class="gesecond-button-wrapper gesecond-button-width-122">
											<input class="gesecond-button formValidate" type="button" value="アカウント情報確認" onclick="javascript:doAccountSreach();" style='font-size:11px'/>&nbsp;
										</span>
									 	<!-- 20180525 add by ShanYi for 社内SECONDへSAMの項目表示 End -->
										<span class="gesecond-button-wrapper gesecond-button-width-122-g">
											<input class="gesecond-button-gray" type="button" value="ストアコード入力" style='font-size:11px'> 
										</span>
										<span class="gesecond-button-wrapper gesecond-button-width-122">
											&nbsp;<input class="gesecond-button formValidate" type="button" value="ログアウト" onclick="javascript:doLogOut1();" style='font-size:12px'>
										</span>
									</dd>
								</dl>
							</h3>
						<!-- / #gesecond-global-header --></div>
					</header>
				<!-- /gesecond-structure-content --></div>
			<!-- /gesecond-structure --></div>
		<!-- /[[[ GESECOND-HEADER-AREA ]]] -->
		<br/><br/><br/><br/><br/><br/><br/><br/><br/><br/>
		<!-- [[[ GESECOND-MAIN-AREA ]]] -->
			<div id="gesecond-login-action-area" class="gesecond-structure">
				<div class="gesecond-structure-content">
					<div class="err-message-c002" style="margin-left: 219px">
						<jsp:include page="showErrorMessage.jsp"></jsp:include>
						<logic:empty name="errors">
							&nbsp;
						</logic:empty>
					</div>
					<div class="gesecond-login-panel-A01">
						<dl class="gesecond-form-definition-A01">
							<dt class="gesecond-form-data-title" style="top:8px; margin-left: 219px" ><label for="userid" style="font-size: 14px">ストアコード</label></dt>
							<dd class="gesecond-form-data-contents">
								<html:text property="c002vo.ankStrcd" onchange="lowContent(this)" maxlength="6" styleClass="gesecond-ime-mode gesecond-text gesecond-input-375" style="font-size: 14px;width:206.5px;" styleId="userid"></html:text>
							<span class="gesecond-button-wrapper">
								<html:button style="font-size: 13px;padding-top: 2px"  property="selStore" styleClass="gesecond-button-type-04 formValidate" onclick="doSubmit('SEL');">ストア検索</html:button>
							</span>
						</dl>
					</div><!-- / .gesecond-login-panel-A01 --><br/>		
					<div class="gesecond-form-footer-A01" style="padding-top: 0px">
						<div class="gesecond-form-footer-center">
							<html:button onclick="doSubmit('BEGIN');" style="font-size: 13px" property="startService" disabled="<%=isUser%>">サービス開始</html:button>							
						<!-- / .gesecond-form-footer-center --></div>
					<!-- / .gesecond-form-footer-A01 --></div>
				</div><!-- /gesecond-structure-content -->
			</div><!-- / #gesecond-login-action-area .gesecond-structure -->
		<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
		<br/><br/><br/><br/><br/><br/><br/><br/><br/>
		<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>	
		<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
		<jsp:include page="IncludeFooterNew7.jsp"></jsp:include>
		<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->
	</body>
<input style="display:none">
<script language="JavaScript" src="js/C002.js"></script>
<script language="JavaScript">
document.forms[0].elements["c002vo.ankStrcd"].focus();

function doLogOut1(){	
	document.forms[0].action = "staffMember.do?mode=LOGOUT";
	document.forms[0].submit();	
}

// 20180525 add by ShanYi for 社内SECONDへSAMの項目表示 Start
function doAccountSreach(){
	document.forms[0].action = "C005.do?mode=INI";
	document.forms[0].submit();	
}
// 20180525 add by ShanYi for 社内SECONDへSAMの項目表示 End

</script>
</html:form>
</html>