<%
	 /**
	 *
	 * File Name: A017.jsp (担当者追加画面)
	 *　　　　 
	 * Created: 2008/7/16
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
	 *	1.0		2008/7/16		Sun Yao		新規作成
	 *	2.0		2013/2/26		SunJiaYang	子取扱店照会メンテナンス画面の修正
	 *	3.0		2014/1/23		Jiangmq		GEA2_SECOND SECOND利用区分の追加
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
<title>アカウント追加 | 三井住友ファイナンス＆リース SECOND PLUS</title>
<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->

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
<script src="js/A017_validation.js"></script>

<!--[if lt IE 9]>
<script src="js/html5.js"></script>
<![endif]-->
<script type="text/javascript">
	function ajaxLoader(ankuserId){
		$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
		$('#loading-wrapper').height($("body").height());
		setContents(ankuserId);
	}
	
	function setContents(ankuserId){
		document.forms["A017Form"].action = "A016.do";
		document.forms["A017Form"].elements["mode"].value = "SEL";
		document.forms["A017Form"].elements["userID"].value = ankuserId;
		document.forms["A017Form"].elements["flagCheckStr"].value = "11";
		document.forms["A017Form"].submit();
	}
</script>

	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->
	
</head>

	

<body id="gesecond-add-info">
	<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
	<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
	<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
	<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
	<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
	<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->

<% 
String isHontenAgent = "";
if (request.getSession().getAttribute("isHontenAgent") != null) {
	isHontenAgent = (String)request.getSession().getAttribute("isHontenAgent");
}
String SecondRKbn = "";
if (request.getSession().getAttribute("SecondRKbn") != null) {
	SecondRKbn = (String)request.getSession().getAttribute("SecondRKbn");
}
%>
<html:form styleClass="gesecond-form" action="/A017.do">
<html:hidden property="mode"/>
<bean:define id="StoreCode" name="StoreCode" scope="session" type="String" />
<bean:define id="SearchCommonForm" name="A017Form" />
<html:hidden name="SearchCommonForm" property="userID"/>
<html:hidden name="SearchCommonForm" property="flagCheckStr"/>
<jsp:include page="IncludeHeaderNew.jsp"></jsp:include>


<!-- [[[ GESECOND-MAIN-AREA ]]] -->
<div id="gesecond-main-area" class="gesecond-structure">
<div class="gesecond-structure-content">
<div id="gesecond-main-area-header"><header
	id="gesecond-heading-lvl01">
<h1><img src="images/addinfo_ttl.png" alt="アカウント追加"></h1>
</header> <!-- / #gesecond-main-area-header --></div>

<p class="gesecond-normal">※未採番のユーザID順番に2件表示します。<br />
ユーザID（6桁＋3桁）：</p>

<div class="gesecond-ui-corner-left">
	<jsp:include page="showErrorMessage.jsp"></jsp:include>
</div>

<div class="gesecond-basic-panel-A02">
<div class="gesecond-basic-panel-A02-content">
<div class="gesecond-basic-panel-A02-content-inner">

<div class="gesecond-action-block-A01 gesecond-search-block-A01">
<div class="gesecond-action-area-L">
<ul class="gesecond-form-data-list-A01">
	<li>
	<dl class="gesecond-form-definition-A01">
		<dt class="gesecond-form-data-title"><label for="userId">ユーザーID</label></dt>
		<dd class="gesecond-form-data-contents"><span
			class="gesecond-form-data"><%=StoreCode%></span><input type="text"
			class="validate chknumonly3 gesecond-text gesecond-input-243"
			name="a017vo.userIdText" maxlength="3" placeholder="3桁の半角英数字で入力してください" id="userId" value="<bean:write name="SearchCommonForm" property="a017vo.userIdText"/>"></dd>
	</dl>
	</li>

	<li>
	<dl class="gesecond-form-definition-A01">
	</dl>

	</li>

</ul>
<!-- / .gesecond-action-area-L --></div>
<div class="gesecond-action-area-R"><span
	class="gesecond-button-wrapper"><input
	class="gesecond-button-type-01 formValidate googleEventBtn" type="button" value="表示"></span> <!-- / .gesecond-action-area-R --></div>
<!-- / .gesecond-search-block-A01 --></div>

<!-- / .gesecond-basic-panel-A02-content-inner --></div>
<!-- / .gesecond-basic-panel-A02-content --></div>
<!-- / .gesecond-basic-panel-A02 --></div>



<bean:define id="searchTask" type="java.lang.String" value="/A017.do" />
<bean:define id="pageNum" name="SearchCommonForm" property="page" type="String" />
<logic:present name="SearchCommonForm" property="mode">
<bean:define id="minPageNum" name="SearchCommonForm" property="minPageNum" type="String" />
<bean:define id="maxPageNum" name="SearchCommonForm" property="maxPageNum" type="String" />


<div class="gesecond-search-result-nav-area-A01">
<div class="gesecond-pagination-aera">
<%@ include file="IncludeSearchHeader.jspf"%>
<!-- / .gesecond-pagination --></div>
<!-- / .gesecond-search-result-nav-area-A01 --></div>





<logic:iterate id="item" name="SearchCommonForm" property="pageList.pageList" indexId="indexNum">
	<logic:present name="item">
		<div class="gesecond-basic-panel-A01">
		<div class="gesecond-basic-panel-A01-content">
		<div class="gesecond-basic-panel-A01-content-inner">


		<ul class="gesecond-form-data-list-A01">
			<li>
			<div class="gesecond-form-layout-block">
			<div class="gesecond-form-column">
			<dl class="gesecond-form-definition-A01">
				<dt class="gesecond-form-data-title unregistered">ユーザーID</dt>
				<dd class="gesecond-form-data-contents"><span
					class="gesecond-button-wrapper"><input
					class="gesecond-button-type-04 googleEventBtn" type="button"
					value="<bean:write name="item"/>を追加" onclick="ajaxLoader('<bean:write name="item"/>');"></span>
				</dd>
			</dl>
			<!-- / .gesecond-form-column --></div>
			<!-- / .gesecond-layout-block --></div>
			</li>
			<li>
			<div class="gesecond-form-layout-block">
			<div class="gesecond-form-column">
			<dl class="gesecond-form-definition-A01">
			</dl>
			<!-- / .gesecond-form-column --></div>
			<!-- / .gesecond-layout-block --></div>
			</li>

			<li class="gesecond-with-dotted-border-bottom">
			<dl class="gesecond-form-definition-A01">
			</dl>
			</li>
			<!-- /gesecond-form-data-list-A01 -->
		</ul>



<%if("1".equals(isHontenAgent) && ("2".equals(SecondRKbn) || "3".equals(SecondRKbn) 
		|| SystemConstant.ANKSECONDRKBN_4.equals(SecondRKbn) || SystemConstant.ANKSECONDRKBN_5.equals(SecondRKbn) 
		|| SystemConstant.ANKSECONDRKBN_6.equals(SecondRKbn))) { %>
		<div class="gesecond-add-info-check-area2">
		<h2>利用権限</h2>

		<ul class="gesecond-add-info-check-list2">

			<logic:equal name="SecondRKbn" value="2">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelEntry authorityCheck"><span
					class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:equal>
			<logic:equal name="SecondRKbn" value="3">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelEntry authorityCheck"><span
					class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:equal>
			
			<!-- ADD 2014/01/23 Jiangmq For GEA2_SECOND SECOND利用区分の追加 Start -->
			<logic:equal name="SecondRKbn" value="4">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelEntry authorityCheck"><span
					class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:equal>
			<logic:equal name="SecondRKbn" value="5">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelEntry authorityCheck"><span
					class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:equal>
			<logic:equal name="SecondRKbn" value="6">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelEntry authorityCheck"><span
					class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:equal>
			<!-- ADD 2014/01/23 Jiangmq For GEA2_SECOND SECOND利用区分の追加 End -->

			<li class="gesecond-add-info-check-list2-00">
			<div class="labelContract authorityCheck"><span
				class="gesecond-outer">申込照会</span></div>
			</li>

			<li class="gesecond-add-info-check-list2-00">
			<div class="labelWatch authorityCheck"><span
				class="gesecond-outer">契約照会</span></div>
			</li>

			<li class="gesecond-add-info-check-list2-00">
			<div class="labelMoney authorityCheck"><span
				class="gesecond-outer">入金予定実績照会</span></div>
			</li>
			
			<li class="gesecond-add-info-check-list2-00">
			<div class="labelShop authorityCheck"><span
				class="gesecond-outer">子取扱店照会</span></div>
			</li>
		</ul>
		<!-- / .gesecond-add-info-check-area --></div>
<% } else {%>
				<div class="gesecond-add-info-check-area">
		<h2>利用権限</h2>

		<ul class="gesecond-add-info-check-list">

			<logic:equal name="SecondRKbn" value="2">
				<li class="gesecond-add-info-check-list-01">
				<div class="labelEntry authorityCheck"><span
					class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:equal>
			<logic:equal name="SecondRKbn" value="3">
				<li class="gesecond-add-info-check-list-01">
				<div class="labelEntry authorityCheck"><span
					class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:equal>

			<!-- ADD 2014/01/23 Jiangmq For GEA2_SECOND SECOND利用区分の追加 Start -->
			<logic:equal name="SecondRKbn" value="4">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelEntry authorityCheck"><span
					class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:equal>
			<logic:equal name="SecondRKbn" value="5">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelEntry authorityCheck"><span
					class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:equal>
			<logic:equal name="SecondRKbn" value="6">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelEntry authorityCheck"><span
					class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:equal>
			<!-- ADD 2014/01/23 Jiangmq For GEA2_SECOND SECOND利用区分の追加 End -->

			<li class="gesecond-add-info-check-list-01">
			<div class="labelContract authorityCheck"><span
				class="gesecond-outer">申込照会</span></div>
			</li>

			<li class="gesecond-add-info-check-list-01">
			<div class="labelWatch authorityCheck"><span
				class="gesecond-outer">契約照会</span></div>
			</li>

			<li class="gesecond-add-info-check-list-01">
			<div class="labelMoney authorityCheck"><span
				class="gesecond-outer">入金予定実績照会</span></div>
			</li>
			<logic:equal name="isHontenAgent" value="1">
				<li class="gesecond-add-info-check-list-01">
				<div class="labelShop authorityCheck"><span
					class="gesecond-outer">子取扱店照会</span></div>
				</li>
			</logic:equal>
		</ul>
		<!-- / .gesecond-add-info-check-area --></div>
<% } %>
		<!-- / .gesecond-basic-panel-A01-content-inner --></div>
		<!-- / .gesecond-basic-panel-A01-content --></div>
		<!-- / .gesecond-basic-panel-A01 --></div>
	</logic:present>
</logic:iterate>




<div class="gesecond-search-result-nav-area-A01">
<div class="gesecond-pagination-aera">
<%@ include file="IncludeSearchFooter.jspf"%>
<!-- / .gesecond-pagination --></div>
<!-- / .gesecond-search-result-nav-area-A01 --></div>


</logic:present>

<!-- /gesecond-structure-content --></div>
<!-- / #gesecond-main-area .gesecond-structure --></div>
<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->

<noscript>
<p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p>
</noscript>

<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
<jsp:include page="IncludeFooterNew2.jsp"></jsp:include>
<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->

<!-- 実際の明細 End -->
<script language="Javascript" src="js/A017.js"></script>

</html:form>

</body>

</html>
