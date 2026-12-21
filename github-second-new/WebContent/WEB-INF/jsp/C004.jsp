<%
/**
*
* File Name: C004.jsp (ストアコード検索画面)
*　　　　 
* Created: 2009/10/09
* Original Author: CHENXF(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 23:01:28 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2009/10/09			CHENXF(DHC)		新規作成
*	2.0		2012/09/10			LIYUN			GEA_SECOND改善
*	3.0		2013/01/21			SUNJIAYANG		サーバのチェックメッセジー内容表示位置調整
**/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ page errorPage="/WEB-INF/jsp/GlobalError.jsp"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ page import = "jp.co.gesc.base.constant.SystemConstant" %>

<!DOCTYPE html>
<html lang="ja">
<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 	<title>ストア検索 | SMFLキャピタル SECOND PLUS</title> -->
	<title>ストア検索 | 三井住友ファイナンス＆リース SECOND PLUS</title>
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
	<script src="js/CommonFunction.js"></script>
	<script src="js/ClientErrorMessage.js"></script>
	<!--[if lt IE 9]>
	<script src="js/html5.js"></script>
	<![endif]-->	
</head> 
<body id="web-application-07">
	<!-- [[[ GESECOND-HEADER-AREA ]]] -->
		<div id="gesecond-global-header-area" class="gesecond-structure">
			<div class="gesecond-structure-content">
				<header>
					<div id="gesecond-global-header">
						<h1 id="gesecond-header-site-identity">
						    <!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 							<span id="gesecond-ge-capital-logo"><img src="images/header_logo_ge_capital.png" alt="SMFLキャピタル" /></span> -->
							<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
							<span id="gesecond-second-logo"><img src="images/header_logo_second.png" alt="SECOND PLUS Toral Service Site" /></span>
						</h1>
						<h1 id="gesecond-header-account-name">
						</h1>
						<h3 class="gesecond-select-action-area-A01" style="float:right;margin-top: -4px; margin-left: 181px;">
							<dl class="gesecond-form-definition-A01">
								<dd class="gesecond-form-data-contents">
								 	<!-- 20180525 add by ShanYi for 社内SECONDへSAMの項目表示 Start -->
									<span class="gesecond-button-wrapper gesecond-button-width-122">
										<input class="gesecond-button" type="button" value="アカウント情報確認" onclick="javascript:doAccountSreach();" style='font-size:11px'/>&nbsp;
									</span>
								 	<!-- 20180525 add by ShanYi for 社内SECONDへSAMの項目表示 End -->
									<span class="gesecond-button-wrapper gesecond-button-width-122">
										<input class="gesecond-button formValidate" type="button" value="ストアコード入力" onclick="doself1();" style='font-size:11px'  >
									</span>
									<span class="gesecond-button-wrapper gesecond-button-width-122">
										&nbsp;<input class="gesecond-button formValidate" type="button" value="ログアウト" onclick="javascript:doLogOut1();" style='font-size:11px'  >
									</span>
								</dd>
							</dl>
						</h3>
					<!-- / #gesecond-global-header --></div>
				</header>
			<!-- /gesecond-structure-content --></div>
		<!-- /gesecond-structure --></div>
	<!-- /[[[ GESECOND-HEADER-AREA ]]] -->
<html:form action="/C004.do">
<bean:define id="CommonForm" name="C004Form" />
<div id="gesecond-main-area" class="gesecond-structure">
	<div class="gesecond-structure-content">
		<div id="gesecond-main-area-header">
			<header id="gesecond-heading-lvl01">
				<h1><span class="gesecond-simple-ttl"><img src="images/store_ttl.png" alt="ストアコード検索" /></span></h1>
			</header>
		<!-- / #gesecond-main-area-header --></div>
		<header class="gesecond-heading-lvl02">
			<h2>絞り込む項目を入力して検索してください
			</h2>
		</header>
		<jsp:include page="showErrorMessage.jsp"></jsp:include>
		
		<!-- 検索条件 -->
		<div class="gesecond-basic-panel-A02">
			<div class="gesecond-basic-panel-A02-content">
				<div class="gesecond-basic-panel-A02-content-inner">
					<div class="gesecond-action-block-A01 gesecond-search-block-A01">
						<div class="gesecond-action-area-L" style="width: 698px">
							<ul class="gesecond-form-data-list-A01">
								<li class="gesecond-devided3">
									<div class="gesecond-form-layout-block">
										<div class="gesecond-form-columnC004-01" style="margin-top:4px">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">
													<label for="contractorCodeVal">本店ｺｰﾄﾞ</label>
												</dt>
												<dd class="gesecond-form-data-contents" style="width:98px">
													<html:text property="c002VO.ankHontencd" styleClass="gesecond-ime-mode gesecond-text gesecond-input-80 validate" style="margin-left:10px" styleId="contractorCodeVal" onchange="javascript:this.value = convertToCapitalLetter(this.value);" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);" maxlength="6"/>
													<logic:notEmpty name="errorsHONTENCD">
														<logic:iterate id="errorHONTENCD" name="errorsHONTENCD">
															<p class="gesecond-error"><bean:write name="errorHONTENCD"/></p>
														</logic:iterate>
													</logic:notEmpty>
												</dd>
											</dl>
										<!-- / .gesecond-form-columnC004-01 --></div>
										
										
										
										<div class="gesecond-form-columnC004-02" style="margin-top:4px">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">
													<label for="contractorKanaVal">ストア名ｶﾅ</label>
												</dt>
												<dd class="gesecond-form-data-contents" style="width:155px">
													<html:text property="knjStrnam" styleClass="gesecond-text gesecond-input-145 validate" style="margin-left:10px" styleId="contractorKanaVal" onblur="javascript:this.value=hira2kata(this.value);javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);" maxlength="30"/>
													<logic:notEmpty name="errorsKENSTORENAME">
														<logic:iterate id="errorKENSTORENAME" name="errorsKENSTORENAME">
															<p class="gesecond-error"><bean:write name="errorKENSTORENAME"/></p>
														</logic:iterate>
													</logic:notEmpty>
													<!-- 検索条件ストア名(ｶﾅ) -->
													<html:hidden name="C004Form" property="c002VO.knjStrnam"/>
												</dd>
											</dl>
										<!-- / .gesecond-form-columnC004-02 --></div>
										 
										<div class="gesecond-form-columnC004-03">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title" style="margin-top:6px">
													<label for="contractorSortJun">ソース順</label>
												</dt>
												<dd class="gesecond-form-data-contents" style="width:140px">
												<html:select property="c002VO.sort" size="1" styleClass="gesecond-select gesecond-select-117" style="margin-left:10px" styleId="contractorSortJun">
													<html:option value="1">ストアコード順</html:option>
													<html:option value="2">ストア名</html:option>
												</html:select>	
												
												</dd>
											</dl>
										<!-- / .gesecond-form-columnC004-03 --></div>
									<!-- / .gesecond-form-layout-block --></div>
								</li>
							</ul>
							<ul class="gesecond-form-data-list-A01">
								<li class="gesecond-choice-LC004" style="margin-top:4px">
									<dl class="gesecond-form-definition-A01">
										<dt class="gesecond-form-data-title">電話番号</dt>
										<dd class="gesecond-form-data-contents" style="margin-left: 10px">
											<html:text styleClass="gesecond-ime-mode gesecond-text gesecond-input-80 checkTel validate" styleId="contractorTelVal01" name="CommonForm" property="c002VO.ankTelno1" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);setContractorTelVal()"/> -
											<html:text styleClass="gesecond-ime-mode gesecond-text gesecond-input-80 checkTel validate" styleId="contractorTelVal02" name="CommonForm" property="c002VO.ankTelno2" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);setContractorTelVal()"/> -
											<html:text styleClass="gesecond-ime-mode gesecond-text gesecond-input-80 checkTel validate" styleId="contractorTelVal03" name="CommonForm" property="c002VO.ankTelno3" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);setContractorTelVal()"/>
											<logic:notEmpty name="errorsANKKENTELNO">
												<logic:iterate id="errorANKKENTELNO" name="errorsANKKENTELNO">
													<p class="gesecond-error"><bean:write name="errorANKKENTELNO"/></p>
												</logic:iterate>
											</logic:notEmpty>
											<html:hidden property="c002VO.ankTelno" styleId="contractorTelVal"/>
										</dd>
									</dl>
								</li>
								
								<li class="gesecond-choice-RC004">
									<dl class="gesecond-form-definition-A01">
										<dt class="gesecond-form-data-title" style="width:102px">
											<label for="contractorKensuu">最大検索件数</label>
										</dt>
										<dd class="gesecond-form-data-contents" style="margin-left: 7px">
											<html:select property="c002VO.maxItems" styleClass="gesecond-select gesecond-select-89" styleId="contractorKensuu">
												<html:option value="500">500件</html:option>
												<html:option value="1000">1000件</html:option>
												<html:option value="3000">3000件</html:option>
												<html:option value="5000">5000件</html:option>									
											</html:select>
										</dd>
									</dl>
								</li>
							</ul>
						<!-- / .gesecond-action-area-L --></div>
						
						<div class="gesecond-action-area-R" style="padding-top:10px">
							<span class="searchAddress02 gesecond-button-wrapper">
								<input class="gesecond-button-type-01 formValidate" type="button" value="検索" onclick="doSubmit('SEL','');">
							</span>
						<!-- / .gesecond-action-area-R --></div>
					<!-- / .gesecond-search-block-A01 --></div>
				<!-- / .gesecond-basic-panel-A02-content-inner --></div>
			<!-- / .gesecond-basic-panel-A02-content --></div>
		<!-- / .gesecond-basic-panel-A02 --></div>
		
		<!-- 結果明細 -->
		<bean:define id="SearchCommonForm" name="C004Form"/>
		<logic:present name="SearchCommonForm" property="mode">
			<logic:notEqual name="SearchCommonForm" property="itemsCount" value="0">
				<bean:define id="searchTask" type="java.lang.String" value="/C004.do"/>
				<bean:define id="pageNum" name="SearchCommonForm" property="page" type="String"/>
				<bean:define id="maxRows" name="SearchCommonForm" property="maxRows" type="String"/>
				<bean:define id="minPageNum" name="SearchCommonForm" property="minPageNum" type="String" />
				<bean:define id="maxPageNum" name="SearchCommonForm" property="maxPageNum" type="String" />
				<div class="gesecond-search-result-nav-area-A01">
					<div class="gesecond-select-action-area-A01">
						<dl class="gesecond-form-definition-A01">
							<dt class="gesecond-form-data-title gesecond-normal"><label for="selectSearchResults">検索結果<span><bean:write name="SearchCommonForm" property="itemsCount"/></span></label>件</dt>
						</dl>
					<!-- / .gesecond-select-action-area-A01 --></div>
				<%@ include file="IncludeSearchHeader.jspf"%>
				<!-- / .gesecond-search-result-nav-area-A01 --></div>

				<logic:iterate id="item" name="SearchCommonForm" property="pageList.pageList" indexId="line">
					<logic:present name="item">
						<div class="gesecond-basic-panel-A01">
							<div class="gesecond-basic-panel-A01-content">
								<div class="gesecond-basic-panel-A01-content-inner">
									<div class="gesecond-action-block-A01">
										<div class="gesecond-action-area-L" style="padding-top:6px;width:770px">
											<ul>
												<li class="gesecond-devided2">
													<div class="gesecond-form-layout-block">
														<div class="gesecond-form-column" style="width:300px">
															<%-- <dl class="gesecond-form-definition-A01" style="background: url(images/dotted_border_687_divided2.png) no-repeat left bottom;padding-bottom: 4px"> --%>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">
																	<label>ストアコード</label>
																</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item" property="ankStrcd"/></span>
																</dd>
															</dl>
														<!-- / .gesecond-form-column --></div>
														<div class="gesecond-form-column">
															<%-- <dl class="gesecond-form-definition-A01" style="background: url(images/dotted_border_789.png) no-repeat left bottom;padding-bottom: 4px"> --%>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title"><label>ストア名</label></dt>
																<dd class="gesecond-form-data-contents" style="width:376px">
																	<span class="gesecond-form-data"><bean:write name="item" property="knjStrnamN" /></span>
																</dd>
															</dl>
														<!-- / .gesecond-form-column --></div>
													<!-- / .gesecond-form-layout-block --></div>
												</li>
												<%--
												<li class="gesecond-devided2">
													<div class="gesecond-form-layout-block">
														<div class="gesecond-form-column" style="width:750px">
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">
																	<label>住所</label>
																</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item" property="knjjushon"/></span>
																</dd>
															</dl>
														<!-- / .gesecond-form-column --></div>
													<!-- / .gesecond-form-layout-block --></div>
												</li>
												--%>
											</ul>
										</div>
										<div class="gesecond-action-area-R" style="width:140px">
												<span class="gesecond-button-wrapper" onclick='doSubmit("NEX","<bean:write name="item" property="ankStrcd" />");'><input class="gesecond-button-type-04" type="button" value="選択"/></span>
										<!-- / .gesecond-action-area-R --></div>
									<!-- / .gesecond-action-block-A01 --></div>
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
			</logic:notEqual>
		</logic:present>
		<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
		<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>	
		<div class="gesecond-search-result-nav-area-C01">
		<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
		<jsp:include page="IncludeFooterNew7.jsp"></jsp:include>
		<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->
		</div>
	<!-- gesecond-structure-content --></div>
<!-- gesecond-main-area --></div>
<!-- アクションモード -->
<html:hidden name="C004Form" property="mode"/>
</html:form>
<script language="JavaScript" src="js/C004.js"></script>
</body>
</html>
