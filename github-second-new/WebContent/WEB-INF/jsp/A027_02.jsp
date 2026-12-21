<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@ taglib uri = "/WEB-INF/struts-tiles.tld" prefix="tiles" %>

<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- <title>郵便番号・住所検索 | SMFLキャピタル SECOND PLUS</title> -->
<title>郵便番号・住所検索 | 三井住友ファイナンス＆リース SECOND PLUS</title>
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
<script src="js/A02702_validation.js"></script>
<SCRIPT language="JavaScript" src="js/CommonFunction.js"></SCRIPT>
<!--[if lt IE 9]>
<script src="js/html5.js"></script>
<![endif]-->

	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->
</head>
<% 
String onload = (String)request.getAttribute("ONLOAD");
String countFlg = (String)request.getAttribute("countFlg");
onload += ";window.doChange();";
String userAgent = session.getAttribute("userAgent") == null ? "" : (String)session.getAttribute("userAgent");

if ("ipad".equals(userAgent)) {
	if (!"".equals(countFlg) && !"1".equals(countFlg)) {
		//検索結果が一件以外の場合
		onload += ";window.parent.setJushoArea();";
	}
}
%>
<body id="web-application-07" onload='<%=onload %>'>
	<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
	<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
	<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
	<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
	<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
	<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->

<html:form  action="/A027_02.do" styleClass="gesecond-form">
<bean:define id="CommonForm" name="A027_02Form"/> 
<bean:define name="CommonForm" property="a027vo01.menuItem" id="menuItem"/>
<bean:define name="CommonForm" property="a027vo01.menuValue" id="menuValue"/>
<bean:define name="CommonForm" property="a027vo01.menuCount" id="MenuCount"/>
<bean:define name="CommonForm" property="a027vo01.knjskkOption" id="knjskkOption"/>

<bean:define name="CommonForm" property="maxRows" id="maxRows"/>
<bean:define name="CommonForm" property="pageCountNum" id="pageCountNum"/>

<% 
	//郵便番号
	String resultZipNO1 = (String)request.getAttribute("resultzipNo1");
	String resultZipNO2 = (String)request.getAttribute("resultzipNo2");
	//住所
	String addr1 = (String)request.getAttribute("addr1");
	String addr2 = (String)request.getAttribute("addr2"); 
	//住所(フリカナ)
	String addrAn1 = (String)request.getAttribute("addrAn1"); 
	String addrAn2 = (String)request.getAttribute("addrAn2"); 
	//市区コード
	String shikucd = (String)request.getAttribute("shikucd"); 
%>
<SCRIPT LANGUAGE="JavaScript">
	<!--
	
	/** 表示メニュー. */
	menuItem = [<%= menuItem %>];
	/** メニュー値. */
	menuValue = [<%= menuValue %>];
	/** 各メニュー数. */
	itemNum = [<%= MenuCount %>];
	
		resultZipNO1 = [<%=resultZipNO1%>];
		resultZipNO2 = [<%=resultZipNO2%>];
	
		/* 住所１ */
		adr1 = [<%=addr1%>];
		/* 住所２ */
		adr2 = [<%=addr2%>];

		
		/* 住所(フリカナ)１ */
		adrAn1 = [<%=addrAn1%>];
		/* 住所(フリカナ)２ */
		adrAn2 = [<%=addrAn2%>];

		/* 市区コード */
		shikucode = [<%=shikucd%>];
		
		pageCountNum = <%= pageCountNum %>;
		maxRows = <%= maxRows %>;
		
		function checkRadio(){
			var v=$("input[name='address']");
			
			for (var i=0;i<v.length;i++){
			 if(v[i].checked){
			 
			 	/* google analytics source 20140415 */
			 	sendEvents("geEventCommon","「確定」ボタンを押下");
			 	/* google analytics source 20140415 */
			 	
			 	var j = (parseInt(pageCountNum) - 1) * maxRows + i;
		 		var ua = navigator.userAgent.toLowerCase();
		 		if (ua.match(/ipad/i) == "ipad") {
		 			window.parent.setSearchAddr(resultZipNO1[j], resultZipNO2[j], adr1[j], adr2[j], adrAn1[j], adrAn2[j],shikucode[j]);
		 			window.parent.resetJushoArea();
		 		} else {
		 			window.opener.setSearchAddr(resultZipNO1[j], resultZipNO2[j], adr1[j], adr2[j], adrAn1[j], adrAn2[j],shikucode[j]);
					window.close(); 
		 		}
				return;
			 }
			}
			alert("検索した住所情報を選択してください。");
		}
		
		
		
		function selectknjskk(row) {
			// 項目のクリア
			document.forms["A027_02Form"].elements["a027vo01.knjskk1"].length = 0;
			document.forms["A027_02Form"].elements["a027vo01.knjskk1"].length = itemNum[row] - 1;
			for (i = 0; i < document.forms["A027_02Form"].elements["a027vo01.knjskk1"].length; i++) {
				document.forms["A027_02Form"].elements["a027vo01.knjskk1"].options[i] = null;
			}
			// 新規項目作成
			for (col = 0; col < itemNum[row]; col++) {
				document.forms["A027_02Form"].elements["a027vo01.knjskk1"].options[col] = new Option(menuItem[row][col], menuValue[row][col]);
				
			} 
		}
		// -->
		function chkPostNo() {
			var str;
		
			str = document.forms["A027_02Form"].elements["a027vo01.zipNo1"].value;
			if (((event.keyCode >= 96) && (event.keyCode <= 105)) ||
				((event.keyCode >= 48) && (event.keyCode <= 57))) {
				if (str.length == 3) {
					document.forms["A027_02Form"].elements["a027vo01.zipNo2"].focus();
					document.forms["A027_02Form"].elements["a027vo01.zipNo2"].select();
				}
			}
		}
		$(document).ready(function(){
			var ua = navigator.userAgent.toLowerCase();
			s = ua.match(/firefox/i);
		    if (s == "firefox") {
				$('#zipNumVal01').bind('keyup', 	
					function () {
						var str;
						str = $("#zipNumVal01").val();
						if (str.length == 3) {
							$("#zipNumVal02").focus();
							$("#zipNumVal02").select();
						}
				});
			}
		});
		//iPadの場合、郵便番号を入力しれば、検索を行う。
		function doSearch() {
			$(".searchAddress02").trigger("click");
		}
		function doChange() {
			<%if("".equals(countFlg) || countFlg == null){%>	
				$('#web-application-07 .gesecond-form-footer-A01').css("padding-top","17px");
			<%}else{%>
				$('#web-application-07 .gesecond-form-footer-A01').css("padding-top","3px");
			<%}%>
		}
</SCRIPT>

	<jsp:include page="IncludeHeaderNew3.jsp"></jsp:include>

<!-- [[[ GESECOND-MAIN-AREA ]]] -->
	<div id="gesecond-main-area" class="gesecond-structure">
	<div class="gesecond-structure-content">
		<div id="gesecond-main-area-header">
			<header id="gesecond-heading-lvl01">
				<h1><span class="gesecond-simple-ttl"><img src="images/address_search_ttl_01.png" alt="郵便番号・住所検索" /></span></h1>
			</header>
<!-- / #gesecond-main-area-header -->
		</div>
		
	<header class="gesecond-heading-lvl02">
		<h2>郵便番号を入力、または都道府県及び市区郡を選択して検索してください。</h2>
	</header>
	<div class="gesecond-ui-corner-left">
		<jsp:include page="showErrorMessage.jsp"></jsp:include>
	</div>
	
<html:hidden name="CommonForm" property="mode" styleId="searchmode"/>
<div class="gesecond-basic-panel-A02">
<div class="gesecond-basic-panel-A02-content">
<div class="gesecond-basic-panel-A02-content-inner">




<div class="gesecond-action-block-A01 gesecond-search-block-A01">
<div class="gesecond-action-area-L">
<ul class="gesecond-form-data-list-A01">
<li class="gesecond-devided3">
<div class="gesecond-form-layout-block">

<div class="gesecond-form-column">
<dl class="gesecond-form-definition-A01">
<dt class="gesecond-form-data-title-A01"><label for="selectPrefectural">都道府県</label></dt>
<dd class="gesecond-form-data-contents">
<span class="zipValidateGroup">
<html:select styleClass="gesecond-select gesecond-select-119 validate" styleId="selectPrefectural" name="CommonForm" property="a027vo01.knjtkk1" onchange="javascript:selectknjskk(this.selectedIndex);">
<option value="" ></option>
<html:optionsCollection style="color: #000000;" name="CommonForm" property="a027vo01.knjtkk" label="elementName" value="elementID"/>
</html:select>
</span>
</dd>
</dl>
<!-- / .gesecond-form-column --></div>
 
<div class="gesecond-form-column">
<dl class="gesecond-form-definition-A01">
<dt class="gesecond-form-data-title-A01"><label for="selectMunicipality">市区町村</label></dt>
<dd class="gesecond-form-data-contents">
<span class="zipValidateGroup">
<html:select styleClass="gesecond-select gesecond-select-118 validate" styleId="selectMunicipality" name="CommonForm" property="a027vo01.knjskk1">
<%= knjskkOption %>
</html:select>
</span>
</dd>
</dl>
<!-- / .gesecond-form-column --></div>

<div class="gesecond-form-column">
<dl class="gesecond-form-definition-A01">
<dt class="gesecond-form-data-title">郵便番号</dt>
<dd class="gesecond-form-data-contents">
<span class="zipValidateGroup">
<html:text name="CommonForm" property="a027vo01.zipNo1" styleClass="gesecond-ime-mode gesecond-text gesecond-input-59 validate" styleId="zipNumVal01" title="郵便番号入力欄1" onkeyup="chkPostNo()" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);" maxlength="3" /><span class="gesecond-hyphen">-</span><html:text name="CommonForm" property="a027vo01.zipNo2" styleClass="gesecond-ime-mode gesecond-text gesecond-input-59 validate" styleId="zipNumVal02" title="郵便番号入力欄2" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);" maxlength="4"/>
</span>
</dd>
</dl>
<!-- / .gesecond-form-column --></div>

<!-- / .gesecond-form-layout-block --></div>
</li>
<li class="gesecond-full-length">
<dl class="gesecond-form-definition-A01">
<dt class="gesecond-form-data-title" style="width:142px;"><label for="buildingName">町名</label></dt>
<dd class="gesecond-form-data-contents">
<html:text name="CommonForm" styleClass="gesecond-text gesecond-input-480 validate" styleId="buildingName"  style="width:520px;" property="a027vo01.keiJuSho_N3" maxlength="30"/>
</dd>
</dl>
</li>
</ul>
<!-- / .gesecond-action-area-L --></div>

<div class="gesecond-action-area-R">
<span class="searchAddress02 gesecond-button-wrapper"><input class="gesecond-button-type-01 googleEventBtn" type="button" value="検索" id="kensaku"></span>
<!-- / .gesecond-action-area-R --></div>
<!-- / .gesecond-search-block-A01 --></div>





<!-- / .gesecond-basic-panel-A02-content-inner --></div>
<!-- / .gesecond-basic-panel-A02-content --></div>
<!-- / .gesecond-basic-panel-A02 --></div>





<bean:define id="SearchCommonForm" name="A027_02Form" />
<bean:define id="searchTask" type="java.lang.String" value="/A027_02.do" />
<bean:define id="pageNum" name="SearchCommonForm" property="page" type="String" />
<bean:define id="maxRows" name="SearchCommonForm" property="maxRows" type="Integer" />
<logic:present name="SearchCommonForm" property="mode">

<logic:notEqual name="SearchCommonForm" property="itemsCount" value="0">
<bean:define id="minPageNum" name="SearchCommonForm" property="minPageNum" type="String" />
<bean:define id="maxPageNum" name="SearchCommonForm" property="maxPageNum" type="String" />
	<div class="gesecond-search-result-nav-area-A01">
	
	<div class="gesecond-select-action-area-A01">
	<dl class="gesecond-form-definition-A01">
	<dt class="gesecond-form-data-title gesecond-normal"><label for="selectSearchResults">検索結果<span><bean:write name="SearchCommonForm" property="itemsCount"/></span>件</label></dt>
	<dd class="gesecond-form-data-contents">
	<html:select styleClass="searchAddressChange gesecond-select gesecond-select-89" property="maxRows">
	<option value="10" <%="10".equals(String.valueOf(request.getParameter("maxRows"))) || "10".equals(String.valueOf(request.getAttribute("maxRows")))?"selected":"" %>>10件ずつ</option>
	<option value="20" <%="20".equals(String.valueOf(request.getParameter("maxRows"))) || "20".equals(String.valueOf(request.getAttribute("maxRows")))?"selected":"" %>>20件ずつ</option>
	</html:select>
	</dd>
	</dl>
	<!-- / .gesecond-select-action-area-A01 --></div>
	
<div class="gesecond-pagination-aera">


<%@ include file="IncludeSearchHeader.jspf"%>



<!-- / .gesecond-pagination --></div>

<!-- / .gesecond-search-result-nav-area-A01 --></div>

<small class="gesecond-normal">※下記表示住所によりセットされます。引用後地番以下の入力を引き続きお願いします。</small>
<div class="gesecond-basic-panel-A01">
<div class="gesecond-basic-panel-A01-content">
<div class="gesecond-basic-panel-A01-content-inner">


<table id="gesecond-resulttable">
 <caption>
  <details><summary>郵便番号・住所　検索結果</summary></details>
 </caption>
<thead>
<tr>
	<td class="gesecond-resulttable-head-01"></td>
	<th class="gesecond-resulttable-head-02" scope="col"><p>郵便番号</p></th>
	<th class="gesecond-resulttable-head-03" scope="col"><p>都道府県</p></th>
	<th class="gesecond-resulttable-head-04" scope="col"><p>市区町村</p></th>
	<th class="gesecond-resulttable-head-05" scope="col"><p>町名、番地、ビル名</p></th>
</tr>
</thead>
<tbody>
<logic:iterate id="item" name="SearchCommonForm" property="pageList.pageList" indexId="index">
<logic:present name="item">
		<tr>
			<td><label for="<%= index.intValue()%>"><span class="gesecond-pseudo-radioimg">選択<input type="radio" name="address" value="" id="<%= index.intValue()%>"></span></label></td>
			<td><bean:write name="item" property="zipNo1"/>-<bean:write name="item" property="zipNo2"/></td>
			<td><bean:write name="item" property="knjTdkanji"/></td>
			<td><bean:write name="item" property="knjSkkanji"/></td>
			<td><bean:write name="item" property="knjMckanji"/></td>
		</tr>
</logic:present>
</logic:iterate>
</tbody>
</table>


<!-- / .gesecond-basic-panel-A01-content-inner --></div>
<!-- / .gesecond-basic-panel-A01-content --></div>
<!-- / .gesecond-basic-panel-A01 --></div>





<div class="gesecond-search-result-nav-area-A01">

<div class="gesecond-pagination-aera">


<%@ include file="IncludeSearchFooter.jspf"%>


<!-- / .gesecond-pagination --></div>

<!-- / .gesecond-search-result-nav-area-A01 --></div>


<div class="gesecond-form-footer-A01">
<div class="gesecond-form-footer-left">
<input type="button" value="確定" onclick="checkRadio()"/>
<!-- / .gesecond-form-footer-left --></div>
<div class="gesecond-form-footer-right">
<input class="historyclose googleEventBtn" type="button" value="閉じる">
<!-- / .gesecond-form-footer-right --></div>
<!-- / .gesecond-form-footer-A01 --></div>

</logic:notEqual>
</logic:present>
<logic:equal name="SearchCommonForm" property="itemsCount" value="0">
<div class="gesecond-search-result-nav-area-A01">
<div class="gesecond-form-footer-A01">
<div class="gesecond-form-footer-center">
<input class="historyclose" type="button" value="閉じる">
</div>
</div>
<!-- / .gesecond-search-result-nav-area-A01 --></div>
</logic:equal>
<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
<!-- /gesecond-structure-content --></div>
<!-- / #gesecond-main-area .gesecond-structure --></div>
<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->



<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
<div class="gesecond-search-result-nav-area-C01">
<div id="gesecond-footer-area" class="gesecond-structure">
<div class="gesecond-structure-content">

<div id="gesecond-footer-bottom-area">

<div id="gesecond-footer-copy-area" style="padding-top:0px;">
<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- <p id="gesecond-footer-copy"><small>&#169; 2016 SMFL Capital Company, Limited</small></p> -->
<p id="gesecond-footer-copy"><small>&#169; 2019 Sumitomo Mitsui Finance and Leasing Co., Ltd.</small></p>
<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
<!-- /gesecond-footer-copy-area --></div>
<!-- / #gesecond-footer-bottom-area --></div>


<!-- /gesecond-structure-content --></div>
<!-- /gesecond-structure --></div>
</div>
<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->
</html:form>
</body>

</html>
