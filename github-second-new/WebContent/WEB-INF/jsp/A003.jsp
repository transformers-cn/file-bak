<%
/**
*
* File Name: A003.jsp (同意文言)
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
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15		WangJiaQiang		新規作成
*	2.0		2012/8/22		WangAi		        GEA_SECOND改善
**/
%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ page import = "jp.co.gesc.base.constant.SystemConstant" %>
<!DOCTYPE html>
<html lang="ja">
	<head>
		<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
		<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 		<title>個人情報の取り扱いについて | SMFLキャピタル SECOND PLUS</title> -->
		<title>個人情報の取り扱いについて | 三井住友ファイナンス＆リース SECOND PLUS</title>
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
		<script src="js/A004_validation.js"></script>
		<script language="JavaScript" src="js/CommonFunction.js"></script>
		<!--[if lt IE 9]>
		<script src="js/html5.js"></script>
		<![endif]-->
		<script language="JavaScript">
			function doSubmit() {
				document.form1.action = "A004.do?mode=INI";
				document.form1.submit();	
			}
		</script>
		
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->

	</head>
	
	<body id="gesecond-privacy-policy">
	<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
	<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
	<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
	<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
	<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
	<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
	
		<jsp:include page="IncludeHeaderNew3.jsp"></jsp:include>
		<!-- [[[ GESECOND-MAIN-AREA ]]] -->
		<div id="gesecond-main-area" class="gesecond-structure">
			<div class="gesecond-structure-content">
				<form name="form1" method="post" action="index.do">
						<div id="gesecond-main-area-header">
							<header id="gesecond-heading-lvl01">
								<h1><span class="gesecond-simple-ttl"><img src="images/privacy_policy_ttl.png" alt="個人情報の取り扱いについて" /></span></h1>
							</header>
						<!-- / #gesecond-main-area-header --></div>
					
						<p class="gesecond-normal">以下「個人情報保護方針」をお読みいただき、内容をご理解、同意いただいた上で次へお進みください。<br />
						次のページでメールアドレスの登録と初期パスワードの変更を行なって下さい。</p>
					
						<header class="gesecond-heading-lvl02">
						    <!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 							<h2>SMFLキャピタル株式会社　個人情報保護方針</h2> -->
							<h2>三井住友ファイナンス＆リース株式会社　個人情報保護方針</h2>
							<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
						</header>
					
						<div class="gesecond-basic-panel-A01">
							<div class="gesecond-basic-panel-A01-content">
								<div class="gesecond-basic-panel-A01-content-inner">
									<ul class="gesecond-privacy-policy-list">
										<li>個人情報の開示請求・訂正・削除・利用停止等、ご本人からのお申し出には、適切に対応します。</li>
										<li>ご本人の承諾なく、個人情報を第三者に提供することはありません。ただし、法令等により個人情報の提供を求められた場合を除きます。</li>
										<li>個人情報の取り扱いを、保護措置を講じたうえで委託する場合がございます。この場合、委託先に対し、必要かつ適切な監督を行います。</li>
										<li>個人情報に関するお問い合わせ窓口は、カスタマーセンター（TEL：0120-917-034）となります。</li>
										<li>フォームから送信される情報は、SSL（暗号通信技術）により保護されます。</li>
									</ul>
								<!-- / .gesecond-basic-panel-A01-content-inner --></div>
							<!-- / .gesecond-basic-panel-A01-content --></div>
						<!-- / .gesecond-basic-panel-A01 --></div>
						<div class="gesecond-form-footer-A01">
							<div class="gesecond-form-footer-center">
								<input class="formValidate" type="submit" name="agreeBtn" value="同意して次に進む" onclick="doSubmit();"/>
							<!-- / .gesecond-form-footer-center --></div>
						<!-- / .gesecond-form-footer-A01 --></div>
				</form>
			<!-- /gesecond-structure-content --></div>
		<!-- / #gesecond-main-area .gesecond-structure --></div>
		<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
	
		<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
	
		<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
		<jsp:include page="IncludeFooterNew4.jsp"></jsp:include>
		<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->
		
	</body>
</html>