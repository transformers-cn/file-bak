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
<!-- <title>法人検索 | SMFLキャピタル SECOND PLUS</title> -->
<title>法人検索 | 三井住友ファイナンス＆リース SECOND PLUS</title>
<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->

<link rel="stylesheet" href="css/base.structure.css">
<link rel="stylesheet" href="css/base.component.css">
<link rel="stylesheet" href="css/mod_parts.css">
<link type="text/css" rel="stylesheet" href="css/simplePagination.css"/>

<script src="js/tracking.js"></script>
<script src="js/jquery-1.7.2.min.js"></script>
<script src="js/jquery.ah-placeholder.js"></script>
<script src="js/ui.js"></script>
<script language="JavaScript" src="js/CommonFunction.js"></script>
<script src="js/Google_Analytics_GEA3.js"></script>
<script type="text/javascript" src="<%=request.getContextPath() %>/opera/js/opera-client.js"></script>
<script src="js/jquery.simplePagination.js"></script>
<script src="js/A027_04.js"></script>
</head>

    
<body id="web-application-07">
	<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
	<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
	<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
	<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">

<html:form  action="/A027_04.do" styleClass="gesecond-form">
<bean:define id="CommonForm" name="A027_04Form"/> 
<bean:define name="CommonForm" property="a027vo01.menuItem" id="menuItem"/>
<bean:define name="CommonForm" property="a027vo01.menuValue" id="menuValue"/>
<bean:define name="CommonForm" property="a027vo01.menuCount" id="MenuCount"/>
<bean:define name="CommonForm" property="a027vo01.knjskkOption" id="knjskkOption"/>
<SCRIPT LANGUAGE="JavaScript">
	/** 表示メニュー. */
	menuItem = [<%= menuItem %>];
	/** メニュー値. */
	menuValue = [<%= menuValue %>];
	/** 各メニュー数. */
	itemNum = [<%= MenuCount %>];
		
	/** 都道府県  */
	function selectknjskk(row) {
		// 項目のクリア
		document.forms["A027_04Form"].elements["a027vo01.knjskk1"].length = 0;
		document.forms["A027_04Form"].elements["a027vo01.knjskk1"].length = itemNum[row] - 1;
		for (i = 0; i < document.forms["A027_04Form"].elements["a027vo01.knjskk1"].length; i++) {
			document.forms["A027_04Form"].elements["a027vo01.knjskk1"].options[i] = null;
		}
		// 新規項目作成
		for (col = 0; col < itemNum[row]; col++) {
			document.forms["A027_04Form"].elements["a027vo01.knjskk1"].options[col] = new Option(menuItem[row][col], menuValue[row][col]);
			
		} 
		// 都道府県を選択されの場合
		if ($("#selectPrefectural").val() != null && $("#selectPrefectural").val() != ""){
			$('#zipNumVal01').attr('disabled', true).attr('tabindex','-1').addClass("gesecond-disabled");
			$('#zipNumVal02').attr('disabled', true).attr('tabindex','-1').addClass("gesecond-disabled");
			$('#selectMunicipality').removeAttr("disabled").closest("label").removeClass("gesecond-disabled");
			$('#selectMunicipality').attr({"style": "background:#FFFFFF"});
			$('#buildingName').val("");
			$('#buildingName').attr('disabled', true).attr('tabindex','-1').addClass("gesecond-disabled");
		} else {
			$('#zipNumVal01').attr('disabled', false).removeAttr("tabindex").removeClass("gesecond-disabled");
			$('#zipNumVal02').attr('disabled', false).removeAttr("tabindex").removeClass("gesecond-disabled");
			$('#selectMunicipality').attr("disabled", "disabled").closest("label").addClass("gesecond-disabled");
			$('#selectMunicipality').attr({"style": "background:#ccc"});
			$('#buildingName').val("");
			$('#buildingName').attr('disabled', true).attr('tabindex','-1').addClass("gesecond-disabled");
		}
	}

	// 市区町村を選択されの場合
	function setDisabled() {
		if ($("#selectMunicipality").val() != null && $("#selectMunicipality").val() != ""){
			$('#buildingName').attr('disabled', false).removeAttr("tabindex").removeClass("gesecond-disabled");
		} else {
			$('#buildingName').val("");
			$('#buildingName').attr('disabled', true).attr('tabindex','-1').addClass("gesecond-disabled");
		}
	}

	function chkPostNo(kbn) {
		// 郵便番号を入力されの場合
		if (($("#zipNumVal01").val() != null && $("#zipNumVal01").val() != "") || ($("#zipNumVal02").val() != null && $("#zipNumVal02").val() != "")){
			$('#selectPrefectural').attr("disabled", "disabled").closest("label").addClass("gesecond-disabled");
			$('#selectPrefectural').attr({"style": "background:#ccc"});
			$('#selectMunicipality').attr("disabled", "disabled").closest("label").addClass("gesecond-disabled");
			$('#selectMunicipality').attr({"style": "background:#ccc"});
			$('#buildingName').val("");
			$('#buildingName').attr('disabled', true).attr('tabindex','-1').addClass("gesecond-disabled");
		} else {
			$('#selectPrefectural').removeAttr("disabled").closest("label").removeClass("gesecond-disabled");
			$('#selectPrefectural').attr({"style": "background:#FFFFFF"});
			$('#buildingName').val("");
			$('#buildingName').attr('disabled', true).attr('tabindex','-1').addClass("gesecond-disabled");
		}
		
		var str;
	
		str = document.forms["A027_04Form"].elements["a027vo01.zipNo1"].value;
		if (((event.keyCode >= 96) && (event.keyCode <= 105)) ||
			((event.keyCode >= 48) && (event.keyCode <= 57))) {
			if (kbn == "1" && str.length == 3) {
				document.forms["A027_04Form"].elements["a027vo01.zipNo2"].focus();
				document.forms["A027_04Form"].elements["a027vo01.zipNo2"].select();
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
</SCRIPT>
<jsp:include page="IncludeHeaderNew3.jsp"></jsp:include>
<!-- [[[ GESECOND-MAIN-AREA ]]] -->
<div id="gesecond-main-area" class="gesecond-structure">
<div class="gesecond-structure-content">
	<header id="gesecond-heading-lvl01">
		<div style="font-size:150%;font-weight:bold;margin-top:12px;letter-spacing:1px;margin-left:7px;color:#333;">法人検索</div>
	</header>
	<div class="gesecond-ui-corner-left">
		<jsp:include page="showErrorMessage.jsp"></jsp:include>
	</div>
<html:hidden name="CommonForm" property="mode" styleId="searchmode"/>
<div id="error"></div>
<div class="gesecond-basic-panel-A02">
<div class="gesecond-basic-panel-A02-content">
<div class="gesecond-basic-panel-A02-content-inner">

<div class="gesecond-action-block-A01 gesecond-search-block-A01">
<div class="gesecond-action-area-L">
<ul class="gesecond-form-data-list-A01">

<li class="gesecond-devided3">
<div class="gesecond-form-layout-block">
<div class="gesecond-form-column" style="width: 100%">
<dl class="gesecond-form-definition-A01">
<dt class="gesecond-form-data-title-A01"><label for="hojinNameVal">法人名</label></dt>
<dd class="gesecond-form-data-contents">
<div style="width: 100%; float: left;">
<small class="gesecond-form-note-A05">
 	<span style="color:red;">※「株式会社」等の法人呼称を除いて、二文字以上ご入力ください。</span><br>
	<span style="font-size:80%;">（部分一致）</span>
</small><br>
<html:text name="CommonForm" property="a027vo01.hojinName" styleClass="gesecond-text gesecond-input-480" maxlength="50" style="width: 557px;" styleId="hojinNameVal" onblur="javascript:this.value = ByteToDoubleByte(this.value);spaceReplaceZen(this);"></html:text>
</div>
</dd>
</dl>
<!-- / .gesecond-form-column --></div>
<!-- / .gesecond-form-layout-block --></div>
</li>

<li class="gesecond-devided3">
<div class="gesecond-form-layout-block">
<div class="gesecond-form-column">
<dl class="gesecond-form-definition-A01">
<dt class="gesecond-form-data-title-A01" style="margin-top:22px;"><label for="selectPrefectural">都道府県</label></dt>
<dd class="gesecond-form-data-contents" style="margin-top:22px;">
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
<dt class="gesecond-form-data-title-A01" style="margin-top:22px;"><label for="selectMunicipality">市区町村</label></dt>
<dd class="gesecond-form-data-contents" style="margin-top:22px;">
<span class="zipValidateGroup">
<html:select styleClass="gesecond-select gesecond-select-118 validate" styleId="selectMunicipality" name="CommonForm" property="a027vo01.knjskk1" onchange="setDisabled()">
<%= knjskkOption %>
</html:select>
</span>
</dd>
</dl>
<!-- / .gesecond-form-column --></div>

<div class="gesecond-form-column">
<dl class="gesecond-form-definition-A01">
<dt class="gesecond-form-data-title" style="margin-top:22px;">郵便番号</dt>
<dd class="gesecond-form-data-contents">
<span class="zipValidateGroup">
<small class="gesecond-form-note-A05" style="font-size:80%; margin-left:-5px;">（完全一致）</small><br>
<html:text name="CommonForm" property="a027vo01.zipNo1" styleClass="gesecond-ime-mode gesecond-text gesecond-input-59 validate" styleId="zipNumVal01" title="郵便番号入力欄1" onkeyup="chkPostNo(1)" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);" maxlength="3" /><span class="gesecond-hyphen">-</span><html:text name="CommonForm" property="a027vo01.zipNo2" styleClass="gesecond-ime-mode gesecond-text gesecond-input-59 validate" styleId="zipNumVal02" title="郵便番号入力欄2" onkeyup="chkPostNo(2)" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);" maxlength="4"/>
</span>
</dd>
</dl>
<!-- / .gesecond-form-column --></div>

<!-- / .gesecond-form-layout-block --></div>
</li>
<li class="gesecond-devided3">
<div class="gesecond-form-column" style="width: 650px;">
<dl class="gesecond-form-definition-A01">
<dt class="gesecond-form-data-title" style="width:100px;"><label for="">町名</label></dt>
<dd class="gesecond-form-data-contents">
<html:text name="CommonForm" styleClass="gesecond-text gesecond-input-480 validate" styleId="buildingName" style="width:520px;" property="a027vo01.cyoumei" maxlength="30" onblur="javascript:this.value = ByteToDoubleByte(this.value);spaceReplaceZen(this);"/>
</dd>
</dl>
<!-- / .gesecond-form-column --></div>
</li>
<li class="gesecond-devided3">
<div class="gesecond-form-column" style="width: 384px;">
<dl class="gesecond-form-definition-A01">
<dt class="gesecond-form-data-title" style="margin-top:22px;">電話番号</dt>
<dd class="gesecond-form-data-contents">
<span class="zipValidateGroup">
<small class="gesecond-form-note-A05" style="font-size:80%;">（完全一致）</small><br>
<html:text name="CommonForm" property="a027vo01.denwa1" styleClass="gesecond-ime-mode gesecond-text gesecond-input-80" title="電話番号入力欄1" styleId="contractorTelVal01" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);spaceReplaceHan(this);"></html:text><span class="gesecond-hyphen">-</span><html:text name="CommonForm" property="a027vo01.denwa2" styleClass="gesecond-ime-mode gesecond-text gesecond-input-80" title="電話番号入力欄2" styleId="contractorTelVal02" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);spaceReplaceHan(this);"></html:text><span class="gesecond-hyphen">-</span><html:text name="CommonForm" property="a027vo01.denwa3" styleClass="gesecond-ime-mode gesecond-text gesecond-input-80" title="電話番号入力欄3" styleId="contractorTelVal03" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);spaceReplaceHan(this);"></html:text></span>
</dd>
</dl>
<!-- / .gesecond-form-column --></div>
</li>

<li class="gesecond-full-length">
<dl class="gesecond-form-definition-A01">
<dt class="gesecond-form-data-title" style="width:105px;"><label for="industry">業種</label></dt>
<dd class="gesecond-form-data-contents">
	<select class="gesecond-select gesecond-select-300" id="industry">
		<option value=""></option>
		<option value="A">農業、林業、漁業</option>
		<option value="B">鉱業</option>
		<option value="C">建設業</option>
		<option value="D">製造業</option>
		<option value="E">運輸業、郵便業、電気・ガス・水道業</option>
		<option value="F">卸売業</option>
		<option value="G">小売業</option>
		<option value="H">金融業、保険業、不動産業</option>
		<option value="I">サービス業</option>
		<option value="J">公務</option>
		<option value="K">分類不能の産業</option>
	</select>
</dd>
</dl>
</li>
</ul>
<!-- / .gesecond-action-area-L --></div>

<div class="gesecond-action-area-R">
<span class="searchAddress02 gesecond-button-wrapper"><input class="gesecond-button-type-01 googleEventBtn" type="button" value="検索" id="kensaku"></span>
<%-- 2019.11.25 mod by ShanYi for 法人番号サイトのURLはhttpsに変更 start --%>
<%-- <div style="font-size:87.5%; margin-top:160px; margin-left:-40px; color:#3b73b9;">カナ名検索をご希望の場合は<a href="http://www.houjin-bangou.nta.go.jp/"; target="_blank">こちら</a>から</div> --%>
<div style="font-size:87.5%; margin-top:160px; margin-left:-40px; color:#3b73b9;">カナ名検索をご希望の場合は<a href="<%=request.getContextPath() %>/houjin-bangou.jsp" target="_blank">こちら</a>から</div>
<%-- 2019.11.25 mod by ShanYi for 法人番号サイトのURLはhttpsに変更 end --%>
<!-- / .gesecond-action-area-R --></div>
<!-- / .gesecond-search-block-A01 --></div>
<!-- / .gesecond-basic-panel-A02-content-inner --></div>
<!-- / .gesecond-basic-panel-A02-content --></div>
<!-- / .gesecond-basic-panel-A02 --></div>

<div id="gesecond-main-area" class="gesecond-structure div_search_results" style="margin-top:13px;">
		<div class="gesecond-structure-content">
			<div class="gesecond-search-result-nav-area-A01">
				<div class="gesecond-select-action-area-A01" style="float:left;">
					<dl class="gesecond-form-definition-A01">
						<dt class="gesecond-form-data-title gesecond-normal" style="width:100px;"><label for="selectSearchResults">検索結果<span id="itemsCnt"></span>件</label></dt>
						<dd class="gesecond-form-data-contents">
							<select class="historyshowChange gesecond-select gesecond-select-89" id="searchRes">
								<option value="10">10件ずつ</option>
								<option value="20">20件ずつ</option>
							</select>
						</dd>
					</dl>
				</div>
				<div style="color:#ff0000; font-size:100%; font-weight:bold; float:left; margin-left:40px; margin-top:3px;">※選択後、画面下段の確定ボタンを押下して下さい。</div>
				<div class="paging" class="pagination" style="float:right;"></div>
			</div>
			<div class="gesecond-basic-panel-A01">
				<div class="gesecond-basic-panel-A01-content">
				<div class="gesecond-basic-panel-A01-content-inner">
					<table id="gesecond-resulttable">
						<thead>
							<tr id="testtr">
								<td class="gesecond-resulttable-head-01" style="width:3%"></td>
								<!-- <th class="gesecond-resulttable-head-02" scope="col" style="width:14%"><p>法人番号</p></th> -->
								<th class="gesecond-resulttable-head-02" scope="col" style="width:30%"><p>商号又は名称</p></th>
								<!-- <th class="gesecond-resulttable-head-02" scope="col" style="width:20%"><p>支店名</p></th> -->
								<th class="gesecond-resulttable-head-02" scope="col" style="width:33%"><p>所在地</p></th>
								<th class="gesecond-resulttable-head-02" scope="col" style="width:14%"><p>電話番号</p></th>
								<th class="gesecond-resulttable-head-02" scope="col" style="width:20%"><p>業種</p></th>
							</tr>
						</thead>
						<tbody id="result_tbody">
						</tbody>
					</table>
				</div>
				</div>
			</div>
			<div class="paging" class="pagination" style="float:right; margin-top:20px;"></div>
		</div>
	</div>
<%-- <logic:notEqual name="SearchCommonForm" property="itemsCount" value="0"> --%>

<div class="gesecond-search-result-nav-area-A01">
<div class="gesecond-pagination-aera">
<!-- / .gesecond-pagination --></div>
<!-- / .gesecond-search-result-nav-area-A01 --></div>
<div class="gesecond-form-footer-A01">
<input class="googleEventBtn" type="button" value="確定" id="chooseSubmit"/>
<input class="googleEventBtn" type="button" value="該当なし" id="gaitouNaciButton"/>
<input class="historyclose googleEventBtn" type="button" value="閉じる"/>
<!-- / .gesecond-form-footer-A01 --></div>

<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
<!-- /gesecond-structure-content --></div>
<!-- / #gesecond-main-area .gesecond-structure --></div>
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
</html:form>
</body>

</html>
