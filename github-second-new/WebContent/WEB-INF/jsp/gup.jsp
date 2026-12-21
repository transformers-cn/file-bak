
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
<script src="js/gup.js" type="text/javascript"></script>
<bean:define id="SanyoAgent" name="SanyoAgent" scope="session" type="String"/>
</head>
<body id="gesecond-top-page">
	<jsp:include page="IncludeHeaderNewStore.jsp"></jsp:include>
	<div id="gesecond-main-area"
		class="gesecond-structure gesecond-top-page">
		<div class="gesecond-structure-content">
			<div align="center" class="gup-content">
				<div class="gup-header">
					<div class="header-left">
						<div style="padding-left: 10px;">
							<div style="float: left;">
								<font color="white" size="4"><b>満了予定契約一覧が更新されました!</b></font>
							</div>
						</div>
					</div>
					<!-- 
						SanyoAgentは社内社外区分です
						SanyoAgent = 0 社外
						SanyoAgent = 1 社内
					-->
					<div class="header-right">
						<%if ("0".equals(SanyoAgent)) { %>
							<div class="gupcheckbox">
								<input type="checkbox" class="gup-checkbox" name="gupcheckbox" id="gupcheckbox">
							</div>
							<div class="gupcheckbox-text">
								<font color="white" size="1">次回更新まで表示しない</font>
							</div>
							<div class="cross-mark">
								<a id="btn_to_toppage" href="javascript:goToTopPage(false);" style="text-decoration: none;"><font size="4" color="white">×</font></a>
							</div>
						<%} else { %>
							<div class="cross-mark">
								<a id="btn_to_toppage" href="javascript:goToTopPage(true);" style="text-decoration: none;"><font size="4" color="white">×</font></a>
							</div>
						<%} %>
					</div>
				</div>
				<div class="gup-sub-header">
					<div class="gup-sub-header-left">
						<div class="gup-sub-header-upper-text">
							<font color="white" size="1">お取組に際して審査が必要です。各ご契約を確認いただき、一括審査申込よりお申込みください。</font>
						</div>
						<div class="gup-sub-header-lower-text">
							<font color="white" size="1">尚、一括審査お申し込みの場合、代表物件をお申込物件として受付いたします。</font>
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
								<font size="2">満了予定契約を<a href="assist.do?from=preapp">もっと見る</a>。審査の結果は<a href="A007.do?mode=INI">こちら</a>。</font>
							</div>
						</div>
						<div class="footer-right">
							<span class="gesecond-button-wrapper gesecond-button-width-122">
								<input class="gesecond-button googleEventBtn gesecond-gup-button" type="button" id="btn_all_apply" value="一括審査申込">
								<!-- <a id="btn_all_apply" href="#" class="bt-blue bt-l"><span>一括審査申込</span></a></li> -->
							</span>
						</div>
					</div>
				</div>
			</div>
			<!-- /gesecond-structure-content -->
		</div>
		<!-- /gesecond-structure -->
	</div>
	<form name="frmMenu" method="post" action="">
		<input type=hidden id="storeCode" value='<bean:write name="StoreCode"/>'>
		 <input type=hidden id="userId" value="">
	</form>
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
