<%
	 /**
	 *
	 * File Name: A016.jsp (担当者詳細画面)
	 *　　　　 
	 * Created: 2008/7/14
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
	 *	1.0		2008/7/14		Sun Yao		新規作成
	 *	2.0		2013/2/26		SunJiaYang	子取扱店照会メンテナンス画面の修正
	 *	3.0		2014/1/23		Jiangmq		GEA2_SECOND SECOND利用区分の追加
	 *	4.0		2014/11/7		SunJiaYang	アカウント管理の簡素化
	 **/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ page import = "jp.co.gesc.base.constant.SystemConstant" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>


<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- <title>アカウント追加 利用権限設定 | SMFLキャピタル SECOND PLUS</title> -->
<title>アカウント追加 利用権限設定 | 三井住友ファイナンス＆リース SECOND PLUS</title>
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

<!--[if lt IE 9]>
<script src="js/html5.js"></script>
<![endif]-->


	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->
	
</head>

<body id="gesecond-add-info-details">
	<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
	<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
	<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
	<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
	<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
	<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->

<% 
String ankHontenCd = "";
if (request.getSession().getAttribute("ankHontenCd") != null) {
	ankHontenCd = (String)request.getSession().getAttribute("ankHontenCd");
}
String SecondRKbn = "";
if (request.getSession().getAttribute("SecondRKbn") != null) {
	SecondRKbn = (String)request.getSession().getAttribute("SecondRKbn");
}
%>
<html:form action="/A016.do">
<bean:define id="userStoreID" name="A016Form" property="userStoreID"  type="String"/>

<script language="JavaScript">
<!--

if (navigator.userAgent.indexOf('iPad') !== -1) {
	
} else {
document.write('<link rel="stylesheet" href="css/no_iPad.css">');
}


function doSubmit(flg) {

		if (flg == 'INS') {
			if (document.A016Form.kiyaku.checked){
				document.A016Form.kiyakuHidden.value = '1';
			}else {
				document.A016Form.kiyakuHidden.value = '0';
			}
			if (document.A016Form.mosikomi.checked){
				document.A016Form.mosikomiHidden.value = '1';
			}else {
				document.A016Form.mosikomiHidden.value = '0';
			}
			if (document.A016Form.siharai.checked){
				document.A016Form.siharaiHidden.value = '1';
			}else {
				document.A016Form.siharaiHidden.value = '0';
			}
			if(document.A016Form.webMosi != null){
				if (document.A016Form.webMosi.checked){
					document.A016Form.webMosiHidden.value = '1';
				}else {
					document.A016Form.webMosiHidden.value = '0';
				}
			}
			if(document.A016Form.toriadukai != null){
				if (document.A016Form.toriadukai.checked){
					document.A016Form.toriadukaiHidden.value = '1';
				}else {
					document.A016Form.toriadukaiHidden.value = '0';
				}
			}
			$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
			$('#loading-wrapper').height($("body").height());
			document.A016Form.mode.value = flg;
			
			document.forms["A016Form"].submit();
		}
}

// -->
</script>

<jsp:include page="IncludeHeaderNew.jsp"></jsp:include>

<!-- [[[ GESECOND-MAIN-AREA ]]] -->
<div id="gesecond-main-area" class="gesecond-structure">
<div class="gesecond-structure-content">




<div id="gesecond-main-area-header"><header
	id="gesecond-heading-lvl01">
<h1><img src="images/addinfo_details_ttl.png" alt="アカウント追加　利用権限設定"></h1>
</header> <!-- / #gesecond-main-area-header --></div>

<p class="gesecond-normal">追加するアカウントの利用権限を設定してください。<br />
設定完了後、下記に表示されているユーザーIDをログインID、及びパスワードとして、<br />
追加するIDをご利用になる担当者様がSECOND PLUSサービスにログインし、初期登録を完了させてください。</p>



<logic:present name="tanTouSyaitems">
	<logic:equal name="flagCheckStr" value="11">

		<div class="gesecond-basic-panel-A01">
		<div class="gesecond-basic-panel-A01-content">
		<div class="gesecond-basic-panel-A01-content-inner">
		
		<ul class="gesecond-form-data-list-A01">
			<li>
			<dl class="gesecond-form-definition-A01">
				<dt class="gesecond-form-data-title">ユーザーID</dt>
				<dd class="gesecond-form-data-contents"><span
					class="gesecond-form-data"><bean:write name="userID"/></span></dd>
			</dl>
			</li>
			<li>
			<dl class="gesecond-form-definition-A01">
			</dl>
			</li>
		
			<li class="gesecond-with-dotted-border-bottom">
			<dl class="gesecond-form-definition-A01">
			</dl>
			</li>
			<!-- /gesecond-form-data-list-A01 -->
		</ul>
		
	<%//MOD 2014/01/23 Jiangmq For GEA2_SECOND SECOND利用区分の追加
	if(ankHontenCd.equals(userStoreID) && ("2".equals(SecondRKbn) || "3".equals(SecondRKbn)
			|| SystemConstant.ANKSECONDRKBN_4.equals(SecondRKbn) || SystemConstant.ANKSECONDRKBN_5.equals(SecondRKbn) 
			|| SystemConstant.ANKSECONDRKBN_6.equals(SecondRKbn))) { %>
		<div class="gesecond-add-info-check-area2">
		<h2>利用権限</h2>
		
		<ul class="gesecond-add-info-check-list2">
		
			<logic:equal name="SecondRKbn" value="2">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelEntry googleEventBtn authorityCheck"><label
					class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
					type="checkbox" name="webMosi" value="1" id="checkAuthority01" /></div>
				</li>
			</logic:equal>
			<logic:equal name="SecondRKbn" value="3">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelEntry googleEventBtn authorityCheck"><label
					class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
					type="checkbox" name="webMosi" value="1" id="checkAuthority01" /></div>
				</li>
			</logic:equal>
		
			<!-- ADD 2014/01/23 Jiangmq For GEA2_SECOND SECOND利用区分の追加 Start -->
			<logic:equal name="SecondRKbn" value="4">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelEntry googleEventBtn authorityCheck"><label
					class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
					type="checkbox" name="webMosi" value="1" id="checkAuthority01" /></div>
				</li>
			</logic:equal>
			<logic:equal name="SecondRKbn" value="5">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelEntry googleEventBtn authorityCheck"><label
					class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
					type="checkbox" name="webMosi" value="1" id="checkAuthority01" /></div>
				</li>
			</logic:equal>
			<logic:equal name="SecondRKbn" value="6">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelEntry googleEventBtn authorityCheck"><label
					class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
					type="checkbox" name="webMosi" value="1" id="checkAuthority01" /></div>
				</li>
			</logic:equal>
			<!-- ADD 2014/01/23 Jiangmq For GEA2_SECOND SECOND利用区分の追加 End -->
			
			<li class="gesecond-add-info-check-list2-00">
			<div class="labelContract googleEventBtn authorityCheck"><label
				class="gesecond-outer" for="checkAuthority03">申込照会</label> <input
				type="checkbox" name="mosikomi" value="3" id="checkAuthority03" /></div>
			</li>
		
		
			<li class="gesecond-add-info-check-list2-00">
			<div class="labelWatch googleEventBtn authorityCheck"><label
				class="gesecond-outer" for="checkAuthority04">契約照会</label> <input
				type="checkbox" name="kiyaku" value="4" id="checkAuthority04" /></div>
			</li>
		
		
			<li class="gesecond-add-info-check-list2-00">
			<div class="labelMoney googleEventBtn authorityCheck"><label
				class="gesecond-outer" for="checkAuthority05">入金予定実績照会</label> <input
				type="checkbox" name="siharai" value="5" id="checkAuthority05" /></div>
			</li>
			
			<li class="gesecond-add-info-check-list2-00">
			<div class="labelShop googleEventBtn authorityCheck"><label
				class="gesecond-outer" for="checkAuthority02">子取扱店照会</label> <input
				type="checkbox" name="toriadukai" value="2" id="checkAuthority02" /></div>
			</li>
		
		</ul>
		
		<!-- / .gesecond-add-info-check-area --></div>
	<%} else { %>
		<div class="gesecond-add-info-check-area">
		<h2>利用権限</h2>
		
		<ul class="gesecond-add-info-check-list">
		
			<logic:equal name="SecondRKbn" value="2">
				<li class="gesecond-add-info-check-list-01">
				<div class="labelEntry googleEventBtn authorityCheck"><label
					class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
					type="checkbox" name="webMosi" value="1" id="checkAuthority01" /></div>
				</li>
			</logic:equal>
			<logic:equal name="SecondRKbn" value="3">
				<li class="gesecond-add-info-check-list-01">
				<div class="labelEntry googleEventBtn authorityCheck"><label
					class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
					type="checkbox" name="webMosi" value="1" id="checkAuthority01" /></div>
				</li>
			</logic:equal>
		
			<!-- ADD 2014/01/23 Jiangmq For GEA2_SECOND SECOND利用区分の追加 Start -->
			<logic:equal name="SecondRKbn" value="4">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelEntry googleEventBtn authorityCheck"><label
					class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
					type="checkbox" name="webMosi" value="1" id="checkAuthority01" /></div>
				</li>
			</logic:equal>
			<logic:equal name="SecondRKbn" value="5">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelEntry googleEventBtn authorityCheck"><label
					class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
					type="checkbox" name="webMosi" value="1" id="checkAuthority01" /></div>
				</li>
			</logic:equal>
			<logic:equal name="SecondRKbn" value="6">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelEntry googleEventBtn authorityCheck"><label
					class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
					type="checkbox" name="webMosi" value="1" id="checkAuthority01" /></div>
				</li>
			</logic:equal>
			<!-- ADD 2014/01/23 Jiangmq For GEA2_SECOND SECOND利用区分の追加 End -->
		
			<li class="gesecond-add-info-check-list-01">
			<div class="labelContract googleEventBtn authorityCheck"><label
				class="gesecond-outer" for="checkAuthority03">申込照会</label> <input
				type="checkbox" name="mosikomi" value="3" id="checkAuthority03" /></div>
			</li>
		
		
			<li class="gesecond-add-info-check-list-01">
			<div class="labelWatch googleEventBtn authorityCheck"><label
				class="gesecond-outer" for="checkAuthority04">契約照会</label> <input
				type="checkbox" name="kiyaku" value="4" id="checkAuthority04" /></div>
			</li>
		
		
			<li class="gesecond-add-info-check-list-01">
			<div class="labelMoney googleEventBtn authorityCheck"><label
				class="gesecond-outer" for="checkAuthority05">入金予定実績照会</label> <input
				type="checkbox" name="siharai" value="5" id="checkAuthority05" /></div>
			</li>
			
			<logic:equal name="ankHontenCd" value="<%=userStoreID%>">
				<li class="gesecond-add-info-check-list-01">
				<div class="labelShop googleEventBtn authorityCheck"><label
					class="gesecond-outer" for="checkAuthority02">子取扱店照会</label> <input
					type="checkbox" name="toriadukai" value="2" id="checkAuthority02" /></div>
				</li>
			</logic:equal>
		</ul>
		
		<!-- / .gesecond-add-info-check-area --></div>
	<% } %>
		<!-- / .gesecond-basic-panel-A01-content-inner --></div>
		<!-- / .gesecond-basic-panel-A01-content --></div>
		<!-- / .gesecond-basic-panel-A01 --></div>

	</logic:equal>
</logic:present>

<!-- Mod by sunjiayang for アカウント管理の簡素化 2014/11/07 Start -->
<div class="gesecond-form-footer-A01">
<div class="gesecond-form-footer-center"><input class="googleEventBtn"
	  type="button" value="このアカウントを追加" onclick="doSubmit('INS');"> <!-- / .gesecond-form-footer-center --></div>
<!-- / .gesecond-form-footer-A01 --></div>
<!-- Mod by sunjiayang for アカウント管理の簡素化 2014/11/07 End -->

<!-- Del by sunjiayang for アカウント管理の簡素化 2014/11/07 Start -->
<!-- 
<logic:equal name="specialUserPar" value="1">
<div class="gesecond-ui-corner-left">
	<B><FONT color="#0000FF" style="font-size: 12">社員は参照のみ可能です。</FONT></B><br/>
</div>
</logic:equal>
-->
<!-- Del by sunjiayang for アカウント管理の簡素化 2014/11/07 End -->

<!-- /gesecond-structure-content --></div>
<!-- / #gesecond-main-area .gesecond-structure --></div>
<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->



<noscript>
<p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p>
</noscript>

<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
<jsp:include page="IncludeFooterNew2.jsp"></jsp:include>
<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->


<html:hidden name="A016Form" property="mode"/>
<html:hidden  property="kiyakuHidden"/>
<html:hidden  property="mosikomiHidden"/>
<html:hidden  property="siharaiHidden"/>
<html:hidden  property="webMosiHidden"/>
<html:hidden  property="toriadukaiHidden"/>
<html:hidden  property="flagCheckStr"/>
</html:form>
</body>
</html>
