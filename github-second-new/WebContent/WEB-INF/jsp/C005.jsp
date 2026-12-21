<%
/**
*
* File Name: C005.jsp (アカウント情報確認画面)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2018/05/25		  ShanYi		新規作成（社内SECONDへSAMの項目表示の件）
**/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ page errorPage="/WEB-INF/jsp/GlobalError.jsp"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ page import = "jp.co.gesc.base.constant.SystemConstant" %>

<!DOCTYPE html>
<html lang="ja">
<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 	<title>アカウント情報確認 | SMFLキャピタル SECOND PLUS</title> -->
	<title>アカウント情報確認 | 三井住友ファイナンス＆リース SECOND PLUS</title>
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->

	<link rel="stylesheet" href="css/base.structure.css">
	<link rel="stylesheet" href="css/base.component.css">
	<link rel="stylesheet" href="css/mod_parts.css">
	<link rel="stylesheet" href="css/redmond/jquery-ui-1.10.3.custom.css">
	<link rel="stylesheet" href="css/ui.jqgrid-5.3.0.css"/>
	<link rel="stylesheet" href="css/C005.css">
	<!--[if IE]>
	<link rel="stylesheet" href="css/ie.css">
	<![endif]-->
	
	<script src="js/tracking.js"></script>
	<script src="js/jquery-1.7.2.min.js"></script>
    <script type="text/javascript" src="js/i18n/grid.locale-ja.js"></script>
    <script type="text/javascript">
    	var ua = navigator.userAgent.toLowerCase();
    	var scriptNode = document.createElement("script");
    	scriptNode.setAttribute("type", "text/javascript");
    	if (ua.match(/ipad/i) == "ipad") {
    		scriptNode.setAttribute("src", "js/jqgrid/jquery.jqGrid-5.3.0.js");
    	} else {
    		scriptNode.setAttribute("src", "js/jqgrid/jquery.jqGrid.js");
    	}
    	document.getElementsByTagName("head")[0].appendChild(scriptNode);
    </script>
	<script src="js/CommonFunction.js"></script>
	<script src="js/C005.js"></script>
	<!--[if lt IE 9]>
	<script src="js/html5.js"></script>
	<![endif]-->
</head>
<body>
	<!-- [[[ GESECOND-HEADER-AREA ]]] -->
	<div id="gesecond-global-header-area" class="gesecond-structure">
		<div class="gesecond-structure-content">
			<header>
				<div id="gesecond-global-header">
					<h1 id="gesecond-header-site-identity">
					    <!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 						<span id="gesecond-ge-capital-logo"><img src="images/header_logo_ge_capital.png" alt="SMFLキャピタル" /></span> -->
						<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
						<span id="gesecond-second-logo"><img src="images/header_logo_second.png" alt="SECOND PLUS Toral Service Site" /></span>
					</h1>
					<h1 id="gesecond-header-account-name">
					</h1>
					<h3 class="gesecond-select-action-area-A01" style="float:right;margin-top: -4px; margin-left: 181px;">
						<dl class="gesecond-form-definition-A01">
							<dd class="gesecond-form-data-contents">
								<span class="gesecond-button-wrapper gesecond-button-width-122-g">
									<input class="gesecond-button-gray" type="button" value="アカウント情報確認" style='font-size:11px'>
									&nbsp;
								</span>
								<span class="gesecond-button-wrapper gesecond-button-width-122">
									<input class="gesecond-button formValidate" type="button" value="ストアコード入力" onclick="javascript:doself1();" style='font-size:11px'  >
								</span>
								<span class="gesecond-button-wrapper gesecond-button-width-122">
									&nbsp;<input class="gesecond-button formValidate" type="button" value="ログアウト" onclick="javascript:doLogOut1();" style='font-size:11px'  >
								</span>
							</dd>
						</dl>
					</h3>
				</div><!-- / #gesecond-global-header -->
			</header>
		</div><!-- /gesecond-structure-content -->
	</div><!-- /gesecond-structure -->
	<!-- /[[[ GESECOND-HEADER-AREA ]]] -->
	
	<html:form action="/C005.do">
		<bean:define id="CommonForm" name="C005Form" />
		<div id="gesecond-main-area" class="gesecond-structure">
			<div class="gesecond-structure-content">
				<div id="gesecond-main-area-header">
					<header id="gesecond-heading-lvl01" style="padding-top: 15px; padding-left:7px;">
						<h1>アカウント情報確認</h1>
					</header>
				</div><!-- / #gesecond-main-area-header -->
				<jsp:include page="showErrorMessage.jsp"></jsp:include>
				<div class="gesecond-basic-panel-A02">
					<div class="gesecond-basic-panel-A02-content">
						<div class="gesecond-basic-panel-A02-content-inner">
							<div class="gesecond-action-block-A01 gesecond-search-block-A01">
								<div class="gesecond-action-area-L" style="width: 710px">
									<ul class="gesecond-form-data-list-A01">					
										<li class="gesecond-choice-L" style="width:305px;">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title" style="width:95px;"><label for="ankHontencd">本店コード</label></dt>
												<dd class="gesecond-form-data-contents" style="width:195px;">
													<html:text style="width:70px;" styleClass="gesecond-text gesecond-input-193" styleId="ankHontencd" name="CommonForm" property="c005vo.ankHontencd" maxlength="6" 
													onchange="javascript:this.value = convertToCapitalLetter(this.value);" onblur="javascript:this.value = DoubleByteToByte(this.value);"/>
												</dd>
											</dl>
										</li>
										<li class="gesecond-choice-R" style="width: 400px;">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title" style="width:120px;"><label for="knjStrnam">ストア名</label></dt>
												<dd class="gesecond-form-data-contents" style="width:130px;">
													<html:text style="width:250px;" styleClass="gesecond-text gesecond-input-193" styleId="knjStrnamN" name="CommonForm" property="c005vo.knjStrnamN"/>
												</dd>
											</dl>
										</li>
									</ul>
									
									<ul class="gesecond-form-data-list-A01">					
										<li class="gesecond-choice-L" style="width:305px;">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title" style="width:95px;"><label for="ankStrcd">ストアコード</label></dt>
												<dd class="gesecond-form-data-contents" style="width:195px;">
													<html:text style="width:70px;" styleClass="gesecond-text gesecond-input-193"  styleId="ankStrCd" name="CommonForm" property="c005vo.ankStrCd" maxlength="6" 
													onchange="javascript:this.value = convertToCapitalLetter(this.value);" onblur="javascript:this.value = DoubleByteToByte(this.value);"/>
												</dd>
											</dl>
										</li>
									</ul>
									
									<ul class="gesecond-form-data-list-A01">					
										<li class="gesecond-choice-L" style="width:275px;">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title" style="width:95px;"><label for="knjUserName">ユーザ名</label></dt>
												<dd class="gesecond-form-data-contents" style="width:165px;">
													<html:text style="width:150px;" styleClass="gesecond-text gesecond-input-193" styleId="knjUserName" name="CommonForm" property="c005vo.knjUserName"/>
												</dd>
											</dl>
										</li>
										<li class="gesecond-choice-R" style="width: 400px;">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title" style="width:120px;"><label for="ankEmail">メールアドレス</label></dt>
												<dd class="gesecond-form-data-contents" style="width:255px;">
													<html:text style="width:250px;" styleClass="gesecond-text gesecond-input-193" styleId="ankEmail" name="CommonForm" property="c005vo.ankEmail" maxlength="50" onblur="javascript:this.value = DoubleByteToByte(this.value);"/>
												</dd>
											</dl>
										</li>
									</ul>
								</div><!-- / .gesecond-action-area-L -->
								<div class="gesecond-action-area-R" style="padding-top:25px;width:188px;">
									<span class="searchAddress02 gesecond-button-wrapper">
										<input class="gesecond-button-type-C005" type="button" value="検索" onclick="doSubmit('SEL');">
									</span>
								</div><!-- / .gesecond-action-area-R -->
							</div><!-- / .gesecond-search-block-A01 -->
						</div><!-- / .gesecond-basic-panel-A02-content-inner -->
					</div><!-- / .gesecond-basic-panel-A02-content -->
				</div><!-- / .gesecond-basic-panel-A02 -->
				
				<div class="gesecond-search-result-nav-area-A01">
					<div class="gesecond-select-action-area-A01">
						<dl class="gesecond-form-definition-A01">
							<!-- <dt class="gesecond-form-data-title gesecond-normal"><label for="selectSearchResults">検索結果<span>25件</span></label></dt> -->
							<dt class="gesecond-form-data-title gesecond-normal">&nbsp;</dt>
						</dl>
					</div><!-- / .gesecond-select-action-area-A01 -->
				</div><!-- / .gesecond-search-result-nav-area-A01 -->
						
				<!-- 結果明細 -->
				<table id="tbl_searchResult"></table>
				<div id="pager"></div>
   				
				<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
				<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>	
				<div class="gesecond-search-result-nav-area-C01">
					<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
					<jsp:include page="IncludeFooterNew7.jsp"></jsp:include>
					<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->
				</div>
			</div><!-- gesecond-structure-content -->
		</div><!-- gesecond-main-area -->
		<!-- アクションモード -->
		<html:hidden name="C005Form" property="mode"/>
	</html:form>
</body>
</html>
