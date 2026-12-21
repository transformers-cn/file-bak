
<%
	 /**
	 *
	 * File Name: A016UPD.jsp (担当者詳細画面)
	 *　　　　 
	 * Created: 2012/9/05
	 * Original Author: Sun Lizhen(DHC)
	 *
	 * Classification: GE Confidential
	 * 
	 *-----------------------------------------------------------
	 * [VSS HISTORY]
	 * Last Check In $Date: 2012/9/05 $
	 * Last Modify $Modtime: $
	 * $Workfile: $
	 * $Revision: 1.2 $
	 * $Author: dhconadmin $
	 *-----------------------------------------------------------
	 *　Version      When            Who            Why
	 *-----------------------------------------------------------
	 *	1.0		2012/9/05		Sun Lizhen		新規作成
	 *	2.0		2013/2/26		SunJiaYang		子取扱店照会メンテナンス画面の修正
	 *	3.0		2014/1/23		Jiangmq			GEA2_SECOND SECOND利用区分の追加
	 *	4.0		2014/07/11		Jiangmq			GEA3 No.35 security対応でタスク  High:URLでアクセスされません 
	 *	5.0		2014/11/7		SunJiaYang		アカウント管理の簡素化
	 **/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ page import="jp.co.gesc.base.constant.SystemConstant"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>


<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- <title>アカウント変更・削除 | SMFLキャピタル SECOND PLUS</title> -->
<title>アカウント変更・削除 | 三井住友ファイナンス＆リース SECOND PLUS</title>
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
<script type="text/javascript">
	function ajaxLoader(){
		$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
		$('#loading-wrapper').height($("body").height());
	}
</script>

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

//second+
String ankAcars = "";
if (request.getSession().getAttribute("ankAcars") != null) {
	ankAcars = (String)request.getSession().getAttribute("ankAcars");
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

		if (flg == 'UPD') {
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
			$("body").append('<div id="loading-wrapper"><div id="loading"><p>保存中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
			document.A016Form.mode.value = flg;
			document.forms["A016Form"].submit();
		}
		
		if (flg == 'UPDINI'){
			if(!confirm("一度初期化すると元に戻すことができなくなります。本当に初期化しますか？")){
				return;
			} else {
				$("body").append('<div id="loading-wrapper"><div id="loading"><p>初期化中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
				document.A016Form.mode.value = flg;
				document.forms["A016Form"].submit();
			}
		} 
		
		if (flg == 'DEL') {
			if (!confirm("一度削除すると元に戻すことができなくなります。本当に削除しますか？")){
				return;
			}else {
				$("body").append('<div id="loading-wrapper"><div id="loading"><p>削除中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
				document.A016Form.mode.value = flg;
				document.forms["A016Form"].submit();
			}
		}
		
		//Add 2014/07/11 Jiangmq For GEA3 No.35 Start
		if (flg == 'BAK') {
			$("body").append('<div id="loading-wrapper"><div id="loading"><p>戻る中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
			document.A016Form.action="A014.do";
			document.A016Form.mode.value = "SEL2";
			document.forms["A016Form"].submit();
		}
		//Add 2014/07/11 Jiangmq For GEA3 No.35 End
}
// -->
</script>



<jsp:include page="IncludeHeaderNew.jsp"></jsp:include>


<!-- [[[ GESECOND-MAIN-AREA ]]] -->
<div id="gesecond-main-area" class="gesecond-structure">
<div class="gesecond-structure-content">

<div id="gesecond-main-area-header"><header
	id="gesecond-heading-lvl01">
<h1><img src="images/Upd_Del_ttl.png"
	alt="アカウント変更・削除"></h1>
</header> <!-- / #gesecond-main-area-header --></div>







<logic:present name="tanTouSyaitems">
	<logic:iterate id="item" name="tanTouSyaitems" indexId="indexNum">

		<div class="gesecond-basic-panel-A01">
		<div class="gesecond-basic-panel-A01-content">
		<div class="gesecond-basic-panel-A01-content-inner">
		
		<ul class="gesecond-form-data-list-A01">
			<li>
			<dl class="gesecond-form-definition-A01">
				<dt class="gesecond-form-data-title">ユーザーID</dt>
				<dd class="gesecond-form-data-contents"><span
					class="gesecond-form-data"><bean:write name="item" property="ankuserId" /></span></dd>
			</dl>
			</li>
			
			<li>
			<dl class="gesecond-form-definition-A01">
				<dt class="gesecond-form-data-title">アカウント名</dt>
				<dd class="gesecond-form-data-contents"><span
					class="gesecond-form-data"><bean:write name="item" property="knjuserName" /></span></dd>
			</dl>
			</li>
			
			<li>
			<dl class="gesecond-form-definition-A01">
				<dt class="gesecond-form-data-title">メールアドレス1</dt>
				<dd class="gesecond-form-data-contents"><span
					class="gesecond-form-data"><bean:write name="item" property="ankEmail" /></span></dd>
			</dl>
			</li>

			<li>
			<dl class="gesecond-form-definition-A01">
				<dt class="gesecond-form-data-title">メールアドレス2</dt>
				<dd class="gesecond-form-data-contents"><span
					class="gesecond-form-data"><bean:write name="item" property="ankEmailExtrA" /></span></dd>
			</dl>
			</li>
			<li>
				<dl class="gesecond-form-definition-A01">
					<dt class="gesecond-form-data-title"></dt>
					<dd class="gesecond-form-data-contents" style="text-align:right;"><span><input class="gesecond-button-type-04 googleEventBtn" type="button" value="変更を保存" onclick="doSubmit('UPD');"></span></dd>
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
					<logic:equal name="item"property="ankCanUseWebmousikom" value="1">
						<div class="labelEntry googleEventBtn authorityCheck checked"><label
							 class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
							 type="checkbox" name="webMosi" value="1" id="checkAuthority01" checked="checked"/></div>
					</logic:equal>
					<logic:notEqual name="item"property="ankCanUseWebmousikom" value="1">
						<div class="labelEntry googleEventBtn authorityCheck"><label
							 class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
							 type="checkbox" name="webMosi" value="1" id="checkAuthority01" /></div>
					</logic:notEqual>
				</li>
			</logic:equal>
			<logic:equal name="SecondRKbn" value="3">
				<li class="gesecond-add-info-check-list2-00">
					<logic:equal name="item"property="ankCanUseWebmousikom" value="1">
						<div class="labelEntry googleEventBtn authorityCheck checked"><label
							 class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
							 type="checkbox" name="webMosi" value="1" id="checkAuthority01" checked="checked"/></div>
					</logic:equal>
					<logic:notEqual name="item"property="ankCanUseWebmousikom" value="1">
						<div class="labelEntry googleEventBtn authorityCheck"><label
							 class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
							 type="checkbox" name="webMosi" value="1" id="checkAuthority01" /></div>
					</logic:notEqual>
				</li>
			</logic:equal>
			
			<!-- ADD 2014/01/23 Jiangmq For GEA2_SECOND SECOND利用区分の追加 Start -->
			<logic:equal name="SecondRKbn" value="4">
				<li class="gesecond-add-info-check-list2-00">
					<logic:equal name="item"property="ankCanUseWebmousikom" value="1">
						<div class="labelEntry googleEventBtn authorityCheck checked"><label
							 class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
							 type="checkbox" name="webMosi" value="1" id="checkAuthority01" checked="checked"/></div>
					</logic:equal>
					<logic:notEqual name="item"property="ankCanUseWebmousikom" value="1">
						<div class="labelEntry googleEventBtn authorityCheck"><label
							 class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
							 type="checkbox" name="webMosi" value="1" id="checkAuthority01" /></div>
					</logic:notEqual>
				</li>
			</logic:equal>
			<logic:equal name="SecondRKbn" value="5">
				<li class="gesecond-add-info-check-list2-00">
					<logic:equal name="item"property="ankCanUseWebmousikom" value="1">
						<div class="labelEntry googleEventBtn authorityCheck checked"><label
							 class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
							 type="checkbox" name="webMosi" value="1" id="checkAuthority01" checked="checked"/></div>
					</logic:equal>
					<logic:notEqual name="item"property="ankCanUseWebmousikom" value="1">
						<div class="labelEntry googleEventBtn authorityCheck"><label
							 class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
							 type="checkbox" name="webMosi" value="1" id="checkAuthority01" /></div>
					</logic:notEqual>
				</li>
			</logic:equal>
			<logic:equal name="SecondRKbn" value="6">
				<li class="gesecond-add-info-check-list2-00">
					<logic:equal name="item"property="ankCanUseWebmousikom" value="1">
						<div class="labelEntry googleEventBtn authorityCheck checked"><label
							 class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
							 type="checkbox" name="webMosi" value="1" id="checkAuthority01" checked="checked"/></div>
					</logic:equal>
					<logic:notEqual name="item"property="ankCanUseWebmousikom" value="1">
						<div class="labelEntry googleEventBtn authorityCheck"><label
							 class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
							 type="checkbox" name="webMosi" value="1" id="checkAuthority01" /></div>
					</logic:notEqual>
				</li>
			</logic:equal>
			<!-- ADD 2014/01/23 Jiangmq For GEA2_SECOND SECOND利用区分の追加 End -->
			
			<li class="gesecond-add-info-check-list2-00">
				<logic:equal name="item"property="ankCanUseMousikomisy" value="1">
					<div class="labelContract googleEventBtn authorityCheck checked"><label
						 class="gesecond-outer" for="checkAuthority02">申込照会</label> <input
						 type="checkbox" name="mosikomi" value="2" id="checkAuthority02" checked="checked"/></div>
				</logic:equal>
				<logic:notEqual name="item"property="ankCanUseMousikomisy" value="1">
					<div class="labelContract googleEventBtn authorityCheck"><label
					 	 class="gesecond-outer" for="checkAuthority02">申込照会</label> <input
						 type="checkbox" name="mosikomi" value="2" id="checkAuthority02" /></div>
				</logic:notEqual>
			</li>
		
		
			<li class="gesecond-add-info-check-list2-00">
				<logic:equal name="item"property="ankCanUseShiharaisyo" value="1">
					<div class="labelWatch googleEventBtn authorityCheck checked"><label
						 class="gesecond-outer" for="checkAuthority03">契約照会</label> <input
						 type="checkbox" name="kiyaku" value="3" id="checkAuthority03" checked="checked"/></div>
				</logic:equal>
				<logic:notEqual  name="item"property="ankCanUseShiharaisyo" value="1">
					<div class="labelWatch googleEventBtn authorityCheck"><label
					     class="gesecond-outer" for="checkAuthority03">契約照会</label> <input
						 type="checkbox" name="kiyaku" value="3" id="checkAuthority03" /></div>
				</logic:notEqual>
			
			</li>

			<li class="gesecond-add-info-check-list2-00">
				<logic:equal name="item"property="ankCanUsePaymentPlan" value="1">
					<div class="labelMoney googleEventBtn authorityCheck checked"><label
						 class="gesecond-outer" for="checkAuthority04">入金予定実績照会</label> <input
						 type="checkbox" name="siharai" value="4" id="checkAuthority04" checked="checked"/></div>
				</logic:equal>
				<logic:notEqual name="item"property="ankCanUsePaymentPlan" value="1">
					<div class="labelMoney googleEventBtn authorityCheck"><label
						 class="gesecond-outer" for="checkAuthority04">入金予定実績照会</label> <input
						 type="checkbox" name="siharai" value="4" id="checkAuthority04" /></div>
				</logic:notEqual>
			</li>
			
			<li class="gesecond-add-info-check-list2-00">
				<logic:equal name="item"property="ankCanUseToriadukai" value="1">
					<div class="labelShop googleEventBtn authorityCheck checked"><label
						 class="gesecond-outer" for="checkAuthority01">子取扱店照会</label> <input
						 type="checkbox" name="toriadukai" value="1" id="checkAuthority01" checked="checked"/></div>       		
				</logic:equal>
				<logic:notEqual name="item"property="ankCanUseToriadukai" value="1">
					<div class="labelShop googleEventBtn authorityCheck"><label
					     class="gesecond-outer" for="checkAuthority01">子取扱店照会</label> <input
					     type="checkbox" name="toriadukai" value="1" id="checkAuthority01" /></div>
				</logic:notEqual>
			</li>
		</ul>
		
		<!-- / .gesecond-add-info-check-area --></div>
	<% } else { %>
			<div class="gesecond-add-info-check-area">
		<h2>利用権限</h2>
		
		
		
		<ul class="gesecond-add-info-check-list">
		
			<logic:equal name="SecondRKbn" value="2">
				<li class="gesecond-add-info-check-list-01">
					<logic:equal name="item"property="ankCanUseWebmousikom" value="1">
						<div class="labelEntry googleEventBtn authorityCheck checked"><label
							 class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
							 type="checkbox" name="webMosi" value="1" id="checkAuthority01" checked="checked"/></div>
					</logic:equal>
					<logic:notEqual name="item"property="ankCanUseWebmousikom" value="1">
						<div class="labelEntry googleEventBtn authorityCheck"><label
							 class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
							 type="checkbox" name="webMosi" value="1" id="checkAuthority01" /></div>
					</logic:notEqual>
				</li>
			</logic:equal>
			<logic:equal name="SecondRKbn" value="3">
				<li class="gesecond-add-info-check-list-01">
					<logic:equal name="item"property="ankCanUseWebmousikom" value="1">
						<div class="labelEntry googleEventBtn authorityCheck checked"><label
							 class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
							 type="checkbox" name="webMosi" value="1" id="checkAuthority01" checked="checked"/></div>
					</logic:equal>
					<logic:notEqual name="item"property="ankCanUseWebmousikom" value="1">
						<div class="labelEntry googleEventBtn authorityCheck"><label
							 class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
							 type="checkbox" name="webMosi" value="1" id="checkAuthority01" /></div>
					</logic:notEqual>
				</li>
			</logic:equal>
			<!-- ADD 2014/01/23 Jiangmq For GEA2_SECOND SECOND利用区分の追加 Start -->
			<logic:equal name="SecondRKbn" value="4">
				<li class="gesecond-add-info-check-list2-00">
					<logic:equal name="item"property="ankCanUseWebmousikom" value="1">
						<div class="labelEntry googleEventBtn authorityCheck checked"><label
							 class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
							 type="checkbox" name="webMosi" value="1" id="checkAuthority01" checked="checked"/></div>
					</logic:equal>
					<logic:notEqual name="item"property="ankCanUseWebmousikom" value="1">
						<div class="labelEntry googleEventBtn authorityCheck"><label
							 class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
							 type="checkbox" name="webMosi" value="1" id="checkAuthority01" /></div>
					</logic:notEqual>
				</li>
			</logic:equal>
			<logic:equal name="SecondRKbn" value="5">
				<li class="gesecond-add-info-check-list2-00">
					<logic:equal name="item"property="ankCanUseWebmousikom" value="1">
						<div class="labelEntry googleEventBtn authorityCheck checked"><label
							 class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
							 type="checkbox" name="webMosi" value="1" id="checkAuthority01" checked="checked"/></div>
					</logic:equal>
					<logic:notEqual name="item"property="ankCanUseWebmousikom" value="1">
						<div class="labelEntry googleEventBtn authorityCheck"><label
							 class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
							 type="checkbox" name="webMosi" value="1" id="checkAuthority01" /></div>
					</logic:notEqual>
				</li>
			</logic:equal>
			<logic:equal name="SecondRKbn" value="6">
				<li class="gesecond-add-info-check-list2-00">
					<logic:equal name="item"property="ankCanUseWebmousikom" value="1">
						<div class="labelEntry googleEventBtn authorityCheck checked"><label
							 class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
							 type="checkbox" name="webMosi" value="1" id="checkAuthority01" checked="checked"/></div>
					</logic:equal>
					<logic:notEqual name="item"property="ankCanUseWebmousikom" value="1">
						<div class="labelEntry googleEventBtn authorityCheck"><label
							 class="gesecond-outer" for="checkAuthority01">審査申込</label> <input
							 type="checkbox" name="webMosi" value="1" id="checkAuthority01" /></div>
					</logic:notEqual>
				</li>
			</logic:equal>
			<!-- ADD 2014/01/23 Jiangmq For GEA2_SECOND SECOND利用区分の追加 End -->
			
			<li class="gesecond-add-info-check-list-01">
				<logic:equal name="item"property="ankCanUseMousikomisy" value="1">
					<div class="labelContract googleEventBtn authorityCheck checked"><label
						 class="gesecond-outer" for="checkAuthority02">申込照会</label> <input
						 type="checkbox" name="mosikomi" value="2" id="checkAuthority02" checked="checked"/></div>
				</logic:equal>
				<logic:notEqual name="item"property="ankCanUseMousikomisy" value="1">
					<div class="labelContract googleEventBtn authorityCheck"><label
					 	 class="gesecond-outer" for="checkAuthority02">申込照会</label> <input
						 type="checkbox" name="mosikomi" value="2" id="checkAuthority02" /></div>
				</logic:notEqual>
			</li>
		
		
			<li class="gesecond-add-info-check-list-01">
				<logic:equal name="item"property="ankCanUseShiharaisyo" value="1">
					<div class="labelWatch googleEventBtn authorityCheck checked"><label
						 class="gesecond-outer" for="checkAuthority03">契約照会</label> <input
						 type="checkbox" name="kiyaku" value="3" id="checkAuthority03" checked="checked"/></div>
				</logic:equal>
				<logic:notEqual  name="item"property="ankCanUseShiharaisyo" value="1">
					<div class="labelWatch googleEventBtn authorityCheck"><label
					     class="gesecond-outer" for="checkAuthority03">契約照会</label> <input
						 type="checkbox" name="kiyaku" value="3" id="checkAuthority03" /></div>
				</logic:notEqual>
			
			</li>

			<li class="gesecond-add-info-check-list-01">
				<logic:equal name="item"property="ankCanUsePaymentPlan" value="1">
					<div class="labelMoney googleEventBtn authorityCheck checked"><label
						 class="gesecond-outer" for="checkAuthority04">入金予定実績照会</label> <input
						 type="checkbox" name="siharai" value="4" id="checkAuthority04" checked="checked"/></div>
				</logic:equal>
				<logic:notEqual name="item"property="ankCanUsePaymentPlan" value="1">
					<div class="labelMoney googleEventBtn authorityCheck"><label
						 class="gesecond-outer" for="checkAuthority04">入金予定実績照会</label> <input
						 type="checkbox" name="siharai" value="4" id="checkAuthority04" /></div>
				</logic:notEqual>
			</li>
			
			<logic:equal  name="ankHontenCd" value="<%=userStoreID%>">
				<li class="gesecond-add-info-check-list-01">
					<logic:equal name="item"property="ankCanUseToriadukai" value="1">
						<div class="labelShop googleEventBtn authorityCheck checked"><label
							 class="gesecond-outer" for="checkAuthority01">子取扱店照会</label> <input
							 type="checkbox" name="toriadukai" value="1" id="checkAuthority01" checked="checked"/></div>       		
					</logic:equal>
					<logic:notEqual name="item"property="ankCanUseToriadukai" value="1">
						<div class="labelShop googleEventBtn authorityCheck"><label
						     class="gesecond-outer" for="checkAuthority01">子取扱店照会</label> <input
						     type="checkbox" name="toriadukai" value="1" id="checkAuthority01" /></div>
					</logic:notEqual>
				</li>
			</logic:equal>
		</ul>
		
		<!-- / .gesecond-add-info-check-area --></div>
	<% } %>
		<!-- / .gesecond-basic-panel-A01-content-inner --></div>
		<!-- / .gesecond-basic-panel-A01-content --></div>
		<!-- / .gesecond-basic-panel-A01 --></div>


	</logic:iterate>
</logic:present>

<!-- Mod by sunjiayang for アカウント管理の簡素化 2014/11/07 Start -->
<div id="gesecond-housing-info-area-footer-A16UPD">
<logic:notEqual name="ankAcars" value="1">
	<span><input class="gesecond-button-type-04 googleEventBtn" type="button" value="パスワード初期化" onclick="doSubmit('UPDINI');">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</span>
</logic:notEqual>
<span><input class="gesecond-button-type-04 googleEventBtn" type="button" value="アカウン卜削除" onclick="doSubmit('DEL');">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</span>
<!-- Mod 2014/07/11 Jiangmq For GEA3 No.35 -->
<span><input class="gesecond-button-type-04 googleEventBtn" type="button" value="戻る" onclick="doSubmit('BAK');"></span>
<!-- / #gesecond-housing-info-area-footer-A16UPD --></div>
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
