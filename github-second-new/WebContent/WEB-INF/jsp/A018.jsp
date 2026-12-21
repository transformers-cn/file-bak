<%
	 /**
	 *
	 * File Name: A018.jsp (SECOND PLUSユーザ アカウント削除)
	 *-----------------------------------------------------------
	 *　Version      When            Who            Why
	 *-----------------------------------------------------------
	 *	1.0		2017/02/13		  ShanYi		新規作成
	 **/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ page import="jp.co.gesc.base.constant.SystemConstantMessage;"%>

<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- <title>窓口担当者アカウント管理 | SMFLキャピタル SECOND PLUS</title> -->
<title>窓口担当者アカウント管理 | 三井住友ファイナンス＆リース SECOND PLUS</title>
<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->

<link rel="stylesheet" href="css/base.structure.css">
<link rel="stylesheet" href="css/base.component.css">
<link rel="stylesheet" href="css/mod_parts.css">
<script src="js/tracking.js"></script>
<script src="js/jquery-1.7.2.min.js"></script>
<script src="js/jquery.ah-placeholder.js"></script>
<script src="js/ui.js"></script>
<script language="JavaScript" src="js/CommonFunction.js"></script>
<script language="JavaScript" src="js/A018.js"></script>
<!-- google analytics tool js-->
<script src="js/Google_Analytics_GEA3.js"></script>
<!-- google analytics tool js-->
	<% 
		String  ankCanSalesSupport = "";
		
		String errMsgFlg = "";
		if(null != request.getAttribute("errMsgFlg")){
			errMsgFlg = (String)request.getAttribute("errMsgFlg");
		}
		
		String deletedMsg = "";
		if(null != request.getAttribute("deletedMsg")){
			deletedMsg = (String)request.getAttribute("deletedMsg");
		}
	%>
</head>

<body id="gesecond-add-info">
	<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
	<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
	<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
	<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>">
	
	<html:form styleClass="gesecond-form" action="/A018.do" >
	<bean:define id="SearchCommonForm" name="A018Form" />
	<html:hidden property="mode"/>
	<html:hidden property="userId"/>
	<html:hidden property="userEmail"/>
	<jsp:include page="IncludeHeaderNew.jsp"></jsp:include>

<div id="gesecond-main-area" class="gesecond-structure">
<div class="gesecond-structure-content">
	<div id="gesecond-main-area-header" style="height:75px;width:100%;">
		<div style="float:left; width:300px;height:75px;">
			<header id="gesecond-heading-lvl01">
				<img src="images/addshow_ttl.png" alt="窓口担当者アカウント管理">
			</header>
		</div>
		<div style="float:right; margin-top:30px; font-size:85%; padding-right:8px;">
			<a style="color:#FF0000; text-decoration:none;" href="pdfOutPut.do?fileDir=<%=SystemConstantMessage.getPropertyString("SECOND_DOC")%>&fileName=<%=SystemConstantMessage.getPropertyString("FILE_SECOND_MANUAL6")%>" target="new">アカウント削除のマニュアルのリンク</a>
		</div>
	</div>

	<logic:notEmpty name="deletedMsg">
		<div class="gesecond-ui-corner-left">
			<font color="#0000FF" style="font-size: 87.5%;line-height:1.5;">&nbsp;<bean:write name="deletedMsg"/></font><br/>
		</div>
	</logic:notEmpty>

	<div class="gesecond-basic-panel-A02">
		<%if("1".equals(errMsgFlg)){ %>
			<p class="gesecond-error" style="font-size:87.5%; padding-left:5px; font-weight:bold;">該当のデータが見当たりません。検索条件を変更して、再検索してください。</p>
		<%} %>
		<div class="gesecond-basic-panel-A02-content">
			<div class="gesecond-basic-panel-A02-content-inner">
				<div class="gesecond-action-block-A01 gesecond-search-block-A01">
					<ul class="gesecond-form-data-list-A01">
						<li>
							<dl class="gesecond-form-definition-A01">
								<dt class="gesecond-form-data-title">アカウント名</dt>
								<dd class="gesecond-form-data-contents">
									<html:text styleClass="validate chknumonly3 gesecond-text gesecond-input-243" styleId="accountName" name="SearchCommonForm" property="a018vo.knjuserName"/>
									<small class="gesecond-form-note-A05" style="font-size:80%; margin-left:-5px;">（前方一致検索）</small>
								</dd>
							</dl>
						</li>
						<li>
							<dl class="gesecond-form-definition-A01">
								<dt class="gesecond-form-data-title">ユーザーID</dt>
								<dd class="gesecond-form-data-contents">
									<html:text styleClass="validate chknumonly3 gesecond-text gesecond-input-243" styleId="accountId" name="SearchCommonForm" property="a018vo.ankEmail"/>
									<small class="gesecond-form-note-A05" style="font-size:80%; margin-left:-5px;">（前方一致検索）</small>
									<input class="gesecond-button-type-a14 formValidate googleEventBtn" style="margin-left:50px" type="button" value="検索" onclick="doSearch();">
								</dd>
							</dl>
						</li>
					</ul>
				</div>
			</div>
		</div>
	</div>

<bean:define id="searchTask" type="java.lang.String" value="/A018.do" />
<bean:define id="pageNum" name="SearchCommonForm" property="page" type="String" />
<logic:present name="SearchCommonForm" property="mode">
<logic:notEqual name="SearchCommonForm" property="itemsCount" value="0">
<bean:define id="minPageNum" name="SearchCommonForm" property="minPageNum" type="String" />
<bean:define id="maxPageNum" name="SearchCommonForm" property="maxPageNum" type="String" />
<bean:define name="SearchCommonForm" property="pageCountNum" id="pageCountNum"/>

<div class="gesecond-search-result-nav-area-A01">
	<div class="gesecond-pagination-aera">
		<%@ include file="IncludeSearchHeader.jspf"%>
	</div>
</div>

<logic:iterate id="item" name="SearchCommonForm" property="pageList.pageList" indexId="indexNum">
	<logic:present name="item">
	<div class="gesecond-basic-panel-A01">
	<div class="gesecond-basic-panel-A01-content">
	<div class="gesecond-basic-panel-A01-content-inner">
		<ul class="gesecond-form-data-list-A01" style="width:365px;">
			<li>
				<dl class="gesecond-form-definition-A01">
					<dt class="gesecond-form-data-title">ユーザーID</dt>
					<dd class="gesecond-form-data-contents" style="width:228px;">
						<span class="gesecond-form-data"><bean:write name="item" property="ankEmail" /></span>
					</dd>
				</dl>
			</li>
			<li>
				<dl class="gesecond-form-definition-A01">
					<dt class="gesecond-form-data-title">アカウント名</dt>
					<dd class="gesecond-form-data-contents" style="width:228px;">
						<span class="gesecond-form-data"><bean:write name="item" property="knjuserName"/></span>
					</dd>
				</dl>
			</li>
			<li class="gesecond-with-dotted-border-bottom">
				<dl class="gesecond-form-definition-A01">
					<dt class="gesecond-form-data-title">事業所名</dt>
					<dd class="gesecond-form-data-contents" style="width:228px;">
						<span class="gesecond-form-data"><bean:write name="item" property="knjjiGyosyonamn"/></span>
					</dd>
				</dl>
			</li>
			<li class="gesecond-with-dotted-border-bottom">
				<dl class="gesecond-form-definition-A01">
					<dd class="gesecond-form-data-contents" style="width:365px;">
	 					<div style="float:left; width:115px;text-align:center; height:32px; line-height:32px; font-size:87.5%;">
							<logic:equal name="item" property="pwdLockedFlg" value="1">
								<div style="background-color:#CE0000; color:#FFF;">パスワードロック</div>
							</logic:equal>
						</div>
						<div style="float:left; width:105px; text-align:center; height:32px; line-height:32px; font-size:87.5%;">
							<logic:equal name="item" property="ankAdminFlg" value="1">
								<span>窓口担当者</span>
							</logic:equal>
						</div>
						<div style="float:left; width:144px;">
							<logic:notEqual name="item" property="ankAdminFlg" value="1">
								<span class="gesecond-form-data">
									<input class="gesecond-button-type-04 googleEventBtn" type="button" value="アカウント削除" onclick="doDel('<bean:write name="item" property="ankUserId"/>', '<bean:write name="item" property="ankEmail"/>');">
								</span>
							</logic:notEqual>
						</div>
					</dd>
				</dl>
			</li>
		</ul>
	
		<div class="gesecond-add-info-check-area2" style="width:540px;">
		<h2>利用権限</h2>
		<ul class="gesecond-add-info-check-list2">
			<logic:equal name="item" property="ankSecondRkbn" value="2">
				<logic:equal name="item" property="ankCanUseWebmousikom" value="1">
					<li class="gesecond-add-info-check-list2-00">
					<div class="labelEntry authorityCheck iconed"><span class="gesecond-outer">審査申込</span></div>
					</li>
				</logic:equal>
				<logic:notEqual name="item" property="ankCanUseWebmousikom" value="1">
					<li class="gesecond-add-info-check-list2-00">
					<div class="labelEntry authorityCheck"><span class="gesecond-outer">審査申込</span></div>
					</li>
				</logic:notEqual>	
			</logic:equal>
			<logic:equal name="item" property="ankSecondRkbn" value="3">
				<logic:equal name="item" property="ankCanUseWebmousikom" value="1">
					<li class="gesecond-add-info-check-list2-00">
					<div class="labelEntry authorityCheck iconed"><span class="gesecond-outer">審査申込</span></div>
					</li>
				</logic:equal>
				<logic:notEqual name="item" property="ankCanUseWebmousikom" value="1">
					<li class="gesecond-add-info-check-list2-00">
					<div class="labelEntry authorityCheck"><span class="gesecond-outer">審査申込</span></div>
					</li>
				</logic:notEqual>	
			</logic:equal>
			<logic:equal name="item" property="ankSecondRkbn" value="4">
				<logic:equal name="item" property="ankCanUseWebmousikom" value="1">
					<li class="gesecond-add-info-check-list2-00">
					<div class="labelEntry authorityCheck iconed"><span class="gesecond-outer">審査申込</span></div>
					</li>
				</logic:equal>
				<logic:notEqual name="item" property="ankCanUseWebmousikom" value="1">
					<li class="gesecond-add-info-check-list2-00">
					<div class="labelEntry authorityCheck"><span class="gesecond-outer">審査申込</span></div>
					</li>
				</logic:notEqual>	
			</logic:equal>
			<logic:equal name="item" property="ankSecondRkbn" value="5">
				<logic:equal name="item" property="ankCanUseWebmousikom" value="1">
					<li class="gesecond-add-info-check-list2-00">
					<div class="labelEntry authorityCheck iconed"><span class="gesecond-outer">審査申込</span></div>
					</li>
				</logic:equal>
				<logic:notEqual name="item" property="ankCanUseWebmousikom" value="1">
					<li class="gesecond-add-info-check-list2-00">
					<div class="labelEntry authorityCheck"><span class="gesecond-outer">審査申込</span></div>
					</li>
				</logic:notEqual>	
			</logic:equal>
			<logic:equal name="item" property="ankSecondRkbn" value="6">
				<logic:equal name="item" property="ankCanUseWebmousikom" value="1">
					<li class="gesecond-add-info-check-list2-00">
					<div class="labelEntry authorityCheck iconed"><span class="gesecond-outer">審査申込</span></div>
					</li>
				</logic:equal>
				<logic:notEqual name="item" property="ankCanUseWebmousikom" value="1">
					<li class="gesecond-add-info-check-list2-00">
					<div class="labelEntry authorityCheck"><span class="gesecond-outer">審査申込</span></div>
					</li>
				</logic:notEqual>	
			</logic:equal>
			
			<logic:equal name="item" property="ankCanUseMousikomisy" value='1'>
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelContract authorityCheck iconed"><span class="gesecond-outer">申込照会</span></div>
				</li>
			</logic:equal>
			<logic:notEqual name="item" property="ankCanUseMousikomisy" value='1'>
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelContract authorityCheck"><span class="gesecond-outer">申込照会</span></div>
				</li>
			</logic:notEqual>
			
			<logic:equal name="item" property="ankCanUseShiharaisyo" value="1">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelWatch authorityCheck iconed"><span class="gesecond-outer">契約照会</span></div>
				</li>
			</logic:equal>
			<logic:notEqual name="item" property="ankCanUseShiharaisyo" value="1">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelWatch authorityCheck"><span class="gesecond-outer">契約照会</span></div>
				</li>
			</logic:notEqual>
	
			<logic:equal name="item" property="ankCanUsePaymentPlan" value="1">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelMoney authorityCheck iconed"><span class="gesecond-outer">入金予定実績照会</span></div>
				</li>
			</logic:equal>
			<logic:notEqual name="item" property="ankCanUsePaymentPlan" value="1">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelMoney authorityCheck"><span class="gesecond-outer">入金予定実績照会</span></div>
				</li>
			</logic:notEqual>
			
			<logic:equal name="item" property="isHontenFlg" value="1">
				<logic:equal name="item" property="ankCanUseToriadukai" value="1">
					<li class="gesecond-add-info-check-list2-00">
					<div class="labelShop authorityCheck iconed"><span class="gesecond-outer">子取扱店照会</span></div>
					</li>
				</logic:equal>
				<logic:notEqual name="item" property="ankCanUseToriadukai" value="1">
					<li class="gesecond-add-info-check-list2-00">
					<div class="labelShop authorityCheck"><span class="gesecond-outer">子取扱店照会</span></div>
					</li>
				</logic:notEqual>
			</logic:equal>
			
			<%ankCanSalesSupport = "0"; %>
			<logic:equal name="item" property="ankCanUseWebmousikom" value="1">
				<logic:equal name="item" property="ankCanUseMousikomisy" value="1">
					<logic:equal name="item" property="ankCanUseShiharaisyo" value="1">
						<%ankCanSalesSupport = "1"; %>
					</logic:equal>
				</logic:equal>
			</logic:equal>
			
			
			<logic:equal name="item" property="ankSecondRkbn" value="3">
				<%if ("1".equals(ankCanSalesSupport)) { %>
					<li class="gesecond-add-info-check-list2-00">
					<div class="labelSales authorityCheck iconed"><span class="gesecond-outer">営業支援</span></div>
					</li>
				<% } else { %>
					<li class="gesecond-add-info-check-list2-00">
					<div class="labelSales authorityCheck"><span class="gesecond-outer">営業支援</span></div>
					</li>
				<% } %>
			</logic:equal>
			<logic:equal name="item" property="ankSecondRkbn" value="4">
				<%if ("1".equals(ankCanSalesSupport)) { %>
					<li class="gesecond-add-info-check-list2-00">
					<div class="labelSales authorityCheck iconed"><span class="gesecond-outer">営業支援</span></div>
					</li>
				<% } else { %>
					<li class="gesecond-add-info-check-list2-00">
					<div class="labelSales authorityCheck"><span class="gesecond-outer">営業支援</span></div>
					</li>
				<% } %>
			</logic:equal>
			<logic:equal name="item" property="ankSecondRkbn" value="5">
				<%if ("1".equals(ankCanSalesSupport)) { %>
					<li class="gesecond-add-info-check-list2-00">
					<div class="labelSales authorityCheck iconed"><span class="gesecond-outer">営業支援</span></div>
					</li>
				<% } else { %>
					<li class="gesecond-add-info-check-list2-00">
					<div class="labelSales authorityCheck"><span class="gesecond-outer">営業支援</span></div>
					</li>
				<% } %>
			</logic:equal>
			<logic:equal name="item" property="ankSecondRkbn" value="6">
				<%if ("1".equals(ankCanSalesSupport)) { %>
					<li class="gesecond-add-info-check-list2-00">
					<div class="labelSales authorityCheck iconed"><span class="gesecond-outer">営業支援</span></div>
					</li>
				<% } else { %>
					<li class="gesecond-add-info-check-list2-00">
					<div class="labelSales authorityCheck"><span class="gesecond-outer">営業支援</span></div>
					</li>
				<% } %>
			</logic:equal>
		</ul>
		</div>
	</div><!-- / .gesecond-basic-panel-A01-content-inner -->
	</div><!-- / .gesecond-basic-panel-A01-content -->
	</div><!-- / .gesecond-basic-panel-A01 -->
	</logic:present>
</logic:iterate>	
<div class="gesecond-search-result-nav-area-A01">
	<div class="gesecond-pagination-aera">
		<%@ include file="IncludeSearchFooter.jspf"%>
	</div>
</div>

</logic:notEqual>
</logic:present>
</div><!-- /gesecond-structure-content -->
</div><!-- / #gesecond-main-area .gesecond-structure -->

<noscript>
	<p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p>
</noscript>

<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
<div class="gesecond-search-result-nav-area-C01">
	<jsp:include page="IncludeFooterNew2.jsp"></jsp:include>
</div>
<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->

</html:form>
</body>
</html>
