
<%
	/**
	 *
	 * File Name: pre_app.jsp
	 *　　　　 
	 * Created: 2015/04/02
	 * Original Author: Tomy Chen
	 *
	 * Classification: GE Confidential
	 * 
	 *-----------------------------------------------------------
	 *　Version      When            Who            Why
	 *-----------------------------------------------------------
	 *	1.0		2015/04/02		   Tomy	新規作成
	 **/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="Windows-31J" http-equiv="X-UA-Compatible"
	content="IE=EmulateIE8">
<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- <title>トップページ | SMFLキャピタル SECOND PLUS</title> -->
<title>トップページ | 三井住友ファイナンス＆リース SECOND PLUS</title>
<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->

<link rel="stylesheet" href="css/base.structure.css">
<link rel="stylesheet" href="css/base.component.css">
<link rel="stylesheet" href="css/mod_parts.css">
<link rel="stylesheet" href="css/redmond/jquery-ui-1.10.3.custom.css">
<link rel="stylesheet" href="css/assist_business.css">

<!--[if lt IE 9]>
<link rel="stylesheet" href="css/ie-gup.css">
<![endif]-->
<link rel="stylesheet" href="css/gup.css">

<style type="text/css">
.ui-jqgrid tr.jqgrow td {
	/* jqGrid cell content wrap  */
	text-overflow : ellipsis;
}
</style>

<!--[if IE]>
	<link rel="stylesheet" href="./css/ie.css">
<![endif]-->

<script src="js/tracking.js"></script>
<script src="js/jquery-1.7.2.min.js"></script>
<script src="js/jquery.ah-placeholder.js"></script>
<script src="js/ui.js"></script>
<SCRIPT language="JavaScript" src="js/CommonFunction.js"></SCRIPT>

<!--[if lt IE 9]>
	<script src="js/html5.js"></script>
<![endif]-->

<!-- JQGridの関連のJSファイル -->
<script src="js/i18n/grid.locale-ja.js" type="text/javascript"></script>
<!-- <script src="js/jquery.jqGrid.min.js" type="text/javascript"></script> -->
<script src="js/jqgrid/jquery.jqGrid.js" type="text/javascript"></script>

<!-- google analytics tool js-->
<script src="js/Google_Analytics_GEA3.js"></script>
<!-- google analytics tool js-->
<meta http-equiv="x-ua-compatible" content="ie=7" />
<!-- +/localScript -->

<!-- JQGridの関連のスタイルシート -->
<link rel="stylesheet" type="text/css" media="screen" href="css/ui.jqgrid.css" />
<script src="js/gupge.js" type="text/javascript"></script>
<bean:define id="SanyoAgent" name="SanyoAgent" scope="session" type="String"/>
</head>
<body id="gesecond-top-page">
	<div id="gesecond-main-area"
		class="gesecond-structure gesecond-top-page">
		<div class="gesecond-structure-content">
			<div align="center" class="gup-content">
				<div class="gup-header">
					<div class="header-left">
						<div style="padding-left: 10px;">
							<div style="float: left;">
								<font color="white" size="4"><b>GUP失敗申込一覧</b></font>
							</div>
						</div>
					</div>
					<div class="header-right">
						<div class="cross-mark">
						</div>
					</div>
				</div>
				<div class="gup-sub-header">
					<div class="gup-sub-header-left">
						<div class="gup-sub-header-geinternal-text">
							<form name="frmMenu" method="post" action="">
								<font class="gesecond-form-data" >ストアコード：</font>
								<input type="text" id="storeCode" value=""　class="gesecond-text gesecond-input-80" style="height: 16px;size: 4;">
								<input type=hidden id="userId" value="">
								 <span class="gesecond-button-wrapper gesecond-button-width-100"> <input class="gesecond-button googleEventBtn" type="button" id="btn_search" value="検索"></span>
							</form>
						</div>
					</div>
					<div class="gup-sub-header-right">
						<span>
							<div class="sub-header-right">
								<div class="subtitle-checkbox">
									<input type="checkbox" class="gup-checkbox" name="allckbox" id="allckbox" />
								</div>
								<div class="subtitle-checkbox-text">
									<font color="white" size="1">すべて選択</font>
								</div>
							</div>
						</span>
					</div>
				</div>
				<div class="gup-sub-body">
					<table id="second_eot_contract_grid"></table>
				</div>
				<div class="gupfooter">
					<div class="gupfooter-content kadomaru shadow">
						<div class="footer-left">
							<div class="text-left-indentation">
							</div>
						</div>
						<div class="footer-right">
							<span class="gesecond-button-wrapper gesecond-button-width-122">
								<input class="gesecond-button googleEventBtn gesecond-gup-button" type="button" id="btn_all_apply" value="一括審査申込">
							</span>
						</div>
					</div>
				</div>
			</div>
			<!-- /gesecond-structure-content -->
		</div>
		<!-- /gesecond-structure -->
	</div>

	<noscript>
		<p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p>
	</noscript>
	<jsp:include page="IncludeFooterNew4.jsp"></jsp:include>
	<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->
	<!-- JQUERY -->

	<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
	<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
	<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
	<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
	<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
	<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
	
</body>
</html>
