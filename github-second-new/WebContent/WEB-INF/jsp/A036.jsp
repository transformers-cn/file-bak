<%@page import="com.ibm.ws.webservices.xml.wassysapp.systemApp"%>
<%
/**
*
* File Name: A036.jsp (SC一覧画面)
*　　　　 
* Created: 2016/09/08
* Original Author: YinDedong
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	9.0		2016/09/08		YinDedong		FX注文書対応 新規
**/
%> 
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ page import="jp.co.gesc.base.constant.SystemConstantMessage;"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>  
<!DOCTYPE html>
	<html lang="ja">
	<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<title>注文請処理</title>
	<link rel="stylesheet" href="css/base.structure.css">
	<link rel="stylesheet" href="css/base.component.css">
	<link rel="stylesheet" href="css/mod_parts.css">
	<link rel="stylesheet" href="css/assist_business.css">
	<link rel="stylesheet" href="css/system.css">
	<script src="js/tracking.js"></script>
<style>
	.bt-gray {
	height: 22px;
	border-radius:         4px;
	-o-border-radius:      4px;
	-ms-border-radius:     4px;
	-moz-border-radius:    4px;
	-webkit-border-radius: 4px;
	background: url(images/basic_gray_button_sprite.png) no-repeat 9999px 9999px;
	color: #fff;
	line-height: 22px;
	text-align: center;
	font-weight: bold;
	text-decoration: none;
	display: block;
}
.bt-gray.bt-m {
	width: 72px;
	background-position: left -60px;
}
.gesecond-button {
	width: 100px;
	background: url(images/bacic_blue_button_100.png);
}
table {
	width: 100%;
	font-size: 70%;
	/* border: solid 1px; */
	/* border-width:1px 0px 0px 1px; */
	/* border-collapse: collapse; */
	border-top: 1px solid;
	border-left: 1px solid;
	border-collapse: separate;
	border-spacing: 0;
	margin: 10px auto 0;
	padding: 0;
}
th{
	border-right: 1px solid;
	border-bottom: 1px solid;
	letter-spacing:1px;
	background-color: #5794df;
	text-align:center;
}
td{
	border-right: 1px solid;
	border-bottom: 1px solid;
}
 .gesecond-button-gray {
  width: 100px;
  background: url(images/bacic_gray_button_100.png);
}
	</style>
	<!--[if IE]>
	<link rel="stylesheet" href="css/ie.css">
	<![endif]-->
	
	<script src="js/jquery-1.7.2.min.js"></script>
	<script src="js/jquery.ah-placeholder.js"></script>
	<script src="js/ui.js"></script>
	<script src="js/validation.js"></script>
	<SCRIPT language="JavaScript" src="js/CommonFunction.js"></SCRIPT>
	<SCRIPT language="VbScript" src="js/CheckStringData.vbs"></SCRIPT>
	<SCRIPT language="JavaScript" src="js/utils.js"></SCRIPT>
	<SCRIPT language="JavaScript" src="js/calendar.js"></SCRIPT>
	<SCRIPT language="JavaScript" src="js/calendar-setup.js"></SCRIPT>
	<SCRIPT language="JavaScript" src="js/calendar-en.js"></SCRIPT>
	<SCRIPT language="JavaScript" src="js/tooltips.js"></SCRIPT>
	<!--[if lt IE 9]>
	<script src="js/html5.js"></script>
	<![endif]-->
	    	
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->
	
</head>
<body id="gesecond-user-contract-list" >
	<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
	<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
	<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
	<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>">
<% 
String SanyoAgent = "";
String SecondRKbn = "";
if (request.getSession().getAttribute("SanyoAgent") != null) {
	SanyoAgent = (String)request.getSession().getAttribute("SanyoAgent");
}
if (request.getSession().getAttribute("SecondRKbn") != null) {
	SecondRKbn = (String)request.getSession().getAttribute("SecondRKbn");
}
%>
	<jsp:include page="IncludeHeaderA035.jsp"></jsp:include>
	<!-- [[[ GESECOND-HEADER-AREA ]]] -->
	<html:form action="/A036.do">
	<bean:define id="CommonForm" name="A036Form" />
	<bean:define id="SearchCommonForm" name="A036Form" />
	<html:hidden name="A036Form" property="mode" />
	<html:hidden name="A036Form" property="userAgent" />
		<div id="gesecond-main-area" class="gesecond-structure">
					
			<div class="gesecond-structure-content">
												
				<div id="gesecond-main-area-header">
						<header id="gesecond-heading-lvl01">
							<h1><img src="images/A036_new_pic.png" alt="注文請処理" /></h1>
						</header>
					<!-- / #gesecond-main-area-header --></div>
				<logic:equal name="SearchCommonForm" property="itemsCount" value="0">
				<jsp:include page="showErrorMessage.jsp"></jsp:include>
				</logic:equal>
			<logic:notEqual name="A036Form" property="mode"  value="SPE">

				<div class="gesecond-basic-panel-A02">
					<div class="gesecond-basic-panel-A02-content">
						<div class="gesecond-basic-panel-A02-content-inner">
							<div class="gesecond-action-block-A01 gesecond-search-block-A01 gesecond-history-quotation-area">
								<div class="gesecond-action-area-L" style="width:auto;">
								
									<ul class="gesecond-form-data-list-A01">

										<li class="gesecond-choice-L" style="width:236px;">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title" style="width:90px;"><label for="aplNo">注文書NO</label></dt>
												<dd class="gesecond-form-data-contents" style="width:130px;">
												<html:text style="width:120px;" styleClass="gesecond-text gesecond-input-193" styleId="aplNo" name="CommonForm" property="sedA036VO.aplNo" maxlength="10"/>
												</dd>
											</dl>
										</li>
										
										<li class="gesecond-choice-L">
											<dl class="gesecond-form-definition-A01" style="width:326px;margin-left:20px;">
												<dt class="gesecond-form-data-title"><label for="storeName">販社名</label></dt>
												<dd class="gesecond-form-data-contents">
												<html:text styleClass="gesecond-ime-mode-on gesecond-text gesecond-input-193" styleId="storeName" name="CommonForm" property="sedA036VO.storeNm" maxlength="35" />
												</dd>
											</dl>
										</li>
										
										<li class="gesecond-choice-R">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title"><label for="applicantName">お客様名</label></dt>
												<dd class="gesecond-form-data-contents">
												<html:text styleClass="gesecond-ime-mode-on gesecond-text gesecond-input-193" styleId="applicantName" name="CommonForm" property="sedA036VO.applicantKanjiNm" maxlength="30" />
												</dd>
											</dl>
										</li>
									</ul>
									
									<ul class="gesecond-form-data-list-A01 last-child">
										<li class="gesecond-choice-L" style="width:236px;">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title" style="width:90px;"><label for="elementName">注文書状況</label></dt>
												<dd class="gesecond-form-data-contents" style="width:130px;">
													<html:select property="sedA036VO.fxOrderFileStatus" styleClass="gesecond-select gesecond-select-133" styleId="selectPayment">
														<html:option value="9">&nbsp;</html:option>
														<html:option value="3">請処理待</html:option>
														<html:option value="4">注文請完了</html:option>
														<%-- <html:option value="5">取消</html:option> --%>
														<html:option value="1">紙発行</html:option>
													</html:select>
												</dd>
											</dl>
										</li>
										
										<li class="gesecond-choice-L" style="width:326px;margin-left:20px;">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title"><label for=tantouVal>担当者</label></dt>
												<dd class="gesecond-form-data-contents">
												<html:text styleClass="gesecond-ime-mode-on gesecond-text gesecond-input-193" styleId="tantouVal" name="CommonForm" property="sedA036VO.storeContactNm" maxlength="15" />
												</dd>
											</dl>
										</li>
									</ul>
									<ul class="gesecond-form-data-list-A01 last-child">
										<li class="gesecond-choice-L" style="width:390px">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title" style="width:90px;"><label for="requestDate01">受付日</label></dt>
												<dd class="gesecond-form-data-contents" style="width:280px">
												<html:text name="CommonForm" property="sedA036VO.requestDate01" styleClass="gesecond-text gesecond-input-91 validate" styleId="requestDate01" maxlength="10" size="11" onchange="javascript:this.value = ChkFormatDate(this.value);" style="color:black;"/>
												<img src="images/calendar.gif" id="requestDate1" class="gesecond-form-data-img">
												 -
												<html:text name="CommonForm" property="sedA036VO.requestDate02" styleClass="gesecond-text gesecond-input-91 validate" styleId="requestDate02" maxlength="10" size="11" onchange="javascript:this.value = ChkFormatDate(this.value);" style="color:black;"/>
												<img src="images/calendar.gif" id="requestDate2" class="gesecond-form-data-img" >
												</dd>
											</dl>
										</li>
										<li class="gesecond-choice-L" style="width:390px">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title"><label for="payDate01">支払日</label></dt>
												<dd class="gesecond-form-data-contents" style="width:280px">
												<html:text name="CommonForm" property="sedA036VO.payDate01" styleClass="gesecond-text gesecond-input-91 validate" styleId="payDate01" maxlength="10" size="11" onchange="javascript:this.value = ChkFormatDate(this.value);" style="color:black;"/>
												<img src="images/calendar.gif" id="payDate1" class="gesecond-form-data-img">
												 -
												<html:text name="CommonForm" property="sedA036VO.payDate02" styleClass="gesecond-text gesecond-input-91 validate" styleId="payDate02" maxlength="10" size="11" onchange="javascript:this.value = ChkFormatDate(this.value);" style="color:black;"/>
												<img src="images/calendar.gif" id="payDate2" class="gesecond-form-data-img" >
												</dd>
											</dl>
										</li>
									</ul>
									<ul class="gesecond-form-data-list-A01 last-child">
										<li class="gesecond-choice-L" style="width:390px">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title" style="width:90px;"><label for="syouninDate01">注文書承認日</label></dt>
												<dd class="gesecond-form-data-contents" style="width:280px">
												<html:text name="CommonForm" property="sedA036VO.syouninDate01" styleClass="gesecond-text gesecond-input-91 validate" styleId="syouninDate01" maxlength="10" size="11" onchange="javascript:this.value = ChkFormatDate(this.value);" style="color:black;"/>
												<img src="images/calendar.gif" id="syouninDate1" class="gesecond-form-data-img">
												 -
												<html:text name="CommonForm" property="sedA036VO.syouninDate02" styleClass="gesecond-text gesecond-input-91 validate" styleId="syouninDate02" maxlength="10" size="11" onchange="javascript:this.value = ChkFormatDate(this.value);" style="color:black;"/>
												<img src="images/calendar.gif" id="syouninDate2" class="gesecond-form-data-img" >
												</dd>
											</dl>
										</li>
										<li style="WIDTH: 300px; FLOAT: left; MARGIN-TOP: 5px"><small >過去1年分（受付日ベース）まで検索ができます</small></li>
										<li style="WIDTH: 100px; FLOAT: right; MARGIN-TOP: 5px"><span class="notikomiSearch gesecond-button-wrapper"><input class="gesecond-button googleEventBtn" type="button" name="search" value="検索"/></span></li>
									</ul>
										<script language="javascript">
											  Zapatec.Calendar.setup({
										        inputField        : "requestDate01",
										        button            : "requestDate1"
											}); 
											  Zapatec.Calendar.setup({
										        inputField        : "requestDate02",
										        button            : "requestDate2"
											}); 
											  Zapatec.Calendar.setup({
										        inputField        : "payDate01",
										        button            : "payDate1"
											}); 
											  Zapatec.Calendar.setup({
										        inputField        : "payDate02",
										        button            : "payDate2"
											}); 
											  Zapatec.Calendar.setup({
										        inputField        : "syouninDate01",
										        button            : "syouninDate1"
											}); 
											  Zapatec.Calendar.setup({
										        inputField        : "syouninDate02",
										        button            : "syouninDate2"
											}); 
										</script>	
									<!-- / .gesecond-action-area-L --></div>
									<!-- / .gesecond-search-block-A01 --></div>
									
									<!-- / .gesecond-basic-panel-A02-content-inner --></div>
									<!-- / .gesecond-basic-panel-A02-content --></div>
									<!-- / .gesecond-basic-panel-A02 --></div>
     							</logic:notEqual>
								<logic:equal name="A036Form" property="mode"  value="SPE">
       							</logic:equal>
       							
       							<bean:define id="searchTask" type="java.lang.String" value="/A036.do" />
       							<logic:notEqual name="SearchCommonForm" property="itemsCount" value="0">
       							<bean:define id="pageNum" name="SearchCommonForm" property="page" type="String" />
								<logic:present name="SearchCommonForm" property="mode">
								<bean:define id="minPageNum" name="SearchCommonForm" property="minPageNum" type="String" />
								<bean:define id="maxPageNum" name="SearchCommonForm" property="maxPageNum" type="String" /> 
								<jsp:include page="showErrorMessage.jsp"></jsp:include>
								<div class="gesecond-search-result-nav-area-A01">
										<div class="gesecond-select-action-area-A01">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title gesecond-normal"><label for="selectSearchResults">検索結果<span><bean:write name="SearchCommonForm" property="itemsCount"/></span>件</label></dt>
												<dd class="gesecond-form-data-contents">
												<html:select styleClass="notikomishow gesecond-select gesecond-select-89" styleId="selectSearchResults"  property="maxRows">
													<html:option value="20">20件</html:option>
													<html:option value="50">50件</html:option>
												</html:select>
												</dd>
											</dl>
											<!-- / .gesecond-select-action-area-A01 --></div>
											<%@ include file="IncludeSearchHeader.jspf"%>
									<!-- / .gesecond-search-result-nav-area-A01 --></div>

								<table id="gesecond-resulttable">
								<thead>
								<tr>
									<th style="width:17%" scope="col"><p>販社名</p></th>
									<!-- <th style="width:8%" scope="col"><p>事業所名</p></th> -->
									<th style="width:17%" scope="col"><p>お客様名</p></th>
									<th style="width:8%" scope="col"><p>注文書NO</p></th>
									<th style="width:7%" scope="col"><p>担当者</p></th>
									<th style="width:7.5%" scope="col"><p>受付日</p></th>
									<th style="width:7.5%" scope="col"><p>支払日</p></th>
									<th style="width:8%" scope="col"><p>物件代金</p></th>
									<th style="width:7.5%" scope="col"><p>注文書状況</p></th>
									<th style="width:6.5%" scope="col"><p>出力</p></th>
									<th style="width:6%" scope="col"><p>一括承認</p></th>
									<th style="width:8%" scope="col"><p>承認</p></th>
								</tr>
								</thead>
								<tbody>
									<logic:iterate id="item" name="SearchCommonForm" property="pageList.pageList">
									<logic:present name="item">
										<tr >
											<td title="<bean:write name='item' property='storeNm'/>">
												<bean:write name="item" property="storeNmLimit"/>
												<html:hidden name="item" property="storeNm"/>
											</td>
											<!-- <td title="<bean:write name='item' property='storelocationNm'/>">
												<bean:write name="item" property="storelocationNmLimit"/>
												<html:hidden name="item" property="storelocationNm"/>
											</td> -->
											<td title="<bean:write name='item' property='applicantKanjiNm'/>">
												<bean:write name="item" property="applicantKanjiNmLimit"/>
												<html:hidden name="item" property="applicantKanjiNm"/>
											</td>
											<td>
												<bean:write name="item" property="aplNo"/>
												<html:hidden name="item" property="aplNo"/>
												<html:hidden name="item" property="storeContactEmail"/>
												<html:hidden name="item" property="salecontactPcmail"/>
												<html:hidden name="item" property="isrcontactPcmail"/>
												<html:hidden name="item" property="fxMailSendName"/>
											</td>
											<td>
												<bean:write name="item" property="storeContactNm"/>
												<html:hidden name="item" property="storeContactNm"/>
											</td>
											<td>
												<bean:write name="item" property="rcptDt"/>
												<html:hidden name="item" property="rcptDt"/>
											</td>
											<td>
												<bean:write name="item" property="payScheduleDt"/>
												<html:hidden name="item" property="payScheduleDt"/>
											</td>
											<td style="text-align:right">
												<bean:write name="item" property="propertyAmt"/>
												<html:hidden name="item" property="propertyAmt"/>
											</td>
											<td style="text-align:center">
												<logic:equal name="item" property="fxOrderFileStatus" value="0">－</logic:equal>
												<logic:equal name="item" property="fxOrderFileStatus" value="1">紙発行</logic:equal>
												<logic:equal name="item" property="fxOrderFileStatus" value="2">発行待</logic:equal>
												<logic:equal name="item" property="fxOrderFileStatus" value="3">請処理待</logic:equal>
												<logic:equal name="item" property="fxOrderFileStatus" value="4">注文請完了</logic:equal>
												<logic:equal name="item" property="fxOrderFileStatus" value="5">取消</logic:equal>
												<html:hidden name="item" property="fxOrderFileStatus"/>
											</td>
											<td align="center">
												<logic:equal name="item" property="fxOrderFileStatus" value="3">
													<a class ="bt-blue bt-m" target="_blank" href="ChumonSyoPdfOutPut.do?mode=FXPDF&aplNo=<bean:write name="item" property="aplNo"/>" >PDF</a>
												</logic:equal>
												<logic:equal name="item" property="fxOrderFileStatus" value="4">
													<a class ="bt-blue bt-m" target="_blank" href="ChumonSyoPdfOutPut.do?mode=FXPDF&aplNo=<bean:write name="item" property="aplNo"/>" >PDF</a>
												</logic:equal>
												<logic:notEqual name="item" property="fxOrderFileStatus" value="3">
													<logic:notEqual name="item" property="fxOrderFileStatus" value="4">
														<a class ="bt-gray bt-m">PDF</a>
													</logic:notEqual>
												</logic:notEqual>
											</td>
											<td align="center">
												<logic:equal name="item" property="fxOrderFileStatus" value="3">
													<logic:equal name="item" property="creditState" value="true">
														<input name="fxOrderCheck" type="checkbox" value="1">
													</logic:equal>
													<logic:notEqual name="item" property="creditState" value="true">
														<input name="fxOrderCheck" type="checkbox" value="0" disabled>
													</logic:notEqual>
												</logic:equal>
												<logic:notEqual name="item" property="fxOrderFileStatus" value="3">
													<input name="fxOrderCheck" type="checkbox" value="0" disabled>
												</logic:notEqual>
											</td>
											<td align="center">
												<logic:equal name="item" property="fxOrderFileStatus" value="4">
													<logic:notEmpty name="item" property="approvedDt">
														<bean:write name="item" property="approvedDt"/>
													</logic:notEmpty>
													<% if(SanyoAgent.equals("0")){ %>
														<logic:equal name="item" property="creditState" value="true">
															<a class ="bt-blue bt-m" style="" href="javascript:syouNinCancel('<bean:write name='item' property='aplNo'/>');" >承認取消</a>
														</logic:equal>
														<logic:notEqual name="item" property="creditState" value="true">
															<a class ="bt-gray bt-m" style="" >承認取消</a>
														</logic:notEqual>
													<% }else{ %>
														<a class ="bt-gray bt-m" style="" >承認取消</a>
													<% } %>
												</logic:equal>
												<logic:notEqual name="item" property="fxOrderFileStatus" value="4">
												&nbsp;
												<% if(SanyoAgent.equals("0")){ %>
													<logic:equal name="item" property="fxOrderFileStatus" value="3">
														<logic:equal name="item" property="creditState" value="true">
															<a class ="bt-blue bt-m" style="" href="javascript:syouNin('<bean:write name='item' property='aplNo'/>','<bean:write name='item' property='fxMailSendName'/>','<bean:write name='item' property='storeContactNm'/>','<bean:write name='item' property='storeContactEmail'/>','<bean:write name='item' property='salecontactPcmail'/>','<bean:write name='item' property='isrcontactPcmail'/>');" >承認</a>
														</logic:equal>
														<logic:notEqual name="item" property="creditState" value="true">
															<a class ="bt-gray bt-m" style="">承認</a>
														</logic:notEqual>
													</logic:equal>
													<logic:notEqual name="item" property="fxOrderFileStatus" value="3">
														<a class ="bt-gray bt-m" style="">承認</a>
													</logic:notEqual>
												<% }else{ %>
													<a class ="bt-gray bt-m" style="">承認</a>
												<% } %>
												</logic:notEqual>
											</td>
										</tr>
									</logic:present>
									</logic:iterate>
								</tbody>
								</table>
								<div>
								<% if(SanyoAgent.equals("0")){ %>
									<span style="margin-left:89.5%" class="gesecond-button-wrapper">
										<input class="gesecond-button googleEventBtn" type="button" style="font-size:90%" id="btn_all_apply" value="一括注文承認">
									</span>
								<% }else{ %>
									<span style="margin-left:89.5%" class=" gesecond-button-wrapper">
										<input class="gesecond-button-gray" type="button" style="font-size:90%" disabled value="一括注文承認">
									</span>
								<% } %>
								 </div>
								<div class="gesecond-search-result-nav-area-A01">
								<%@ include file="IncludeSearchFooter.jspf"%>
								<logic:notEqual name="A036Form" property="mode"  value="SPE">
								</logic:notEqual>
								<!-- / .gesecond-search-result-nav-area-A01 --></div>
							</logic:present>
							</logic:notEqual>
									<!-- /gesecond-structure-content --></div>
									<!-- / #gesecond-main-area .gesecond-structure --></div>
									<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
									

				<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
				
				<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
							<div class="gesecond-search-result-nav-area-C01">
								<jsp:include page="IncludeFooterA035.jsp"></jsp:include>
									<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->
							</div>	
				</html:form>
				<script language="JavaScript" src="js/A036.js"></script>
	</body>
</html>

<script language="JavaScript" >
if(document.forms["A036Form"].elements["mode"].value != "SPE"){
	
	if ($("#selectSearchResults").val() == null || $("#selectSearchResults").val() == "") {
		$("#selectSearchResults").val("10");
	}
}
function doSubmit(flg) {

	document.forms["A036Form"].elements["mode"].value = flg;
	document.forms["A036Form"].submit();

}

function redisplay(msg) {
		
		alert(msg);
}

function initUserAgent() {
	var ua = navigator.userAgent.toLowerCase();
	var userAgent;
	if (ua.match(/ipad/i) == "ipad") {
		userAgent = "ipad";
	} else if (ua.match(/firefox/i) == "firefox") {
		userAgent = "firefox";
	} else if (ua.match(/msie/i) == "msie") {
		userAgent = "msie";
	} else if (ua.match(/chrome/i) == "chrome") {
		userAgent = "chrome";
	}
	document.forms["A036Form"].elements["userAgent"].value = userAgent;
}
</script>


