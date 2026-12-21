<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ page import = "jp.co.gesc.base.constant.SystemConstant,jp.co.gesc.second.valueobject.A006VO" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<bean:define id="CanUseWebMousikomi" name="CanUseWebMousikomi" scope="session" type="String"/>

<!DOCTYPE html>
	<html lang="ja">
	<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 	<title>契約照会 | SMFLキャピタル SECOND PLUS</title> -->
	<title>契約照会 | 三井住友ファイナンス＆リース SECOND PLUS</title>
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
	
	<link rel="stylesheet" href="css/base.structure.css">
	<link rel="stylesheet" href="css/base.component.css">
	<link rel="stylesheet" href="css/mod_parts.css">
	<link rel="stylesheet" href="css/gesecond-add.css">
	
	<!--[if IE]>
	<link rel="stylesheet" href="css/ie.css">
	<![endif]-->
	
	<script src="js/tracking.js"></script>
	<script src="js/jquery-1.7.2.min.js"></script>
	<script src="js/jquery.ah-placeholder.js"></script>
	<script src="js/ui.js"></script>
	<!--[if lt IE 9]>
	<script src="js/html5.js"></script>
	<![endif]-->	
    <%
    String onload = "";
    String userAgent = session.getAttribute("userAgent") == null ? "" : (String)session.getAttribute("userAgent");
    if ("ipad".equals(userAgent)) {
    	onload += "window.parent.setKeiyakuFrameHeight();window.parent.setKeiyakuArea();window.parent.removeRoading()";
    }
    %>

	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->
	
</head> 
<body id="gesecond-end-user-contract-list" <%="onload='"+onload+"'" %>>

	<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
	<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
	<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
	<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
	<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
	<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->

<% 
String CanUseTELMousikomi = "";
if (request.getSession().getAttribute("CanUseTELMousikomi") != null) {
	CanUseTELMousikomi = (String)request.getSession().getAttribute("CanUseTELMousikomi");
}

//add by sunjiayang 2014/09/10 for GEA3-SECOND No.6:契約照会のCSV出力 start
String SanyoAgent = (String)request.getSession().getAttribute("SanyoAgent");
String storeCode = (String)request.getSession().getAttribute("StoreCode");
String mode = request.getParameter("mode");

String csvFlag = (String) request.getSession().getAttribute("isSpecialUser");
String csvDisFlg = "";
// 社外の場合
if("0".equals(SanyoAgent)){
	csvDisFlg = "1";
}
// 社内の場合
if("1".equals(SanyoAgent)){
	if("1".equals(csvFlag)){
		csvDisFlg = "1";
	} else {
		csvDisFlg = "0";
	}
}
//add by sunjiayang 2014/09/10 for GEA3-SECOND No.6:契約照会のCSV出力 end

%>
<script type="text/javascript">
	jQuery(function($) {
		<%
		if (mode != null && ("INI".equals(mode) || "SELINI".equals(mode))) {
			%>
			$(".storeselect").val("<%=storeCode%>");
			<%
		}
		%>

	});
</script>
	
	<!-- [[[ GESECOND-HEADER-AREA ]]] -->
	<html:form action="/A006.do" styleId="A006Form">
	<bean:define id="CommonForm" name="A006Form" />
	<bean:define id="flag" name="CommonForm" property="flag" />
	<html:hidden name="CommonForm" property="flag" />
	<html:hidden name="CommonForm" property="kaiFlg" />
	<html:hidden name="CommonForm" property="sinkiFlg" styleId="sinkiFlg"/>
	<html:hidden name="CommonForm" property="a026vo01.ankUkehou" styleId="ankUkehou"/>
	<html:hidden name="CommonForm" property="a027vo01.typeSelect" styleId="typeSelect"/>
	<html:hidden name="CommonForm" property="a027vo01.acc_cd" styleId="acc_cd"/>
	<html:hidden name="CommonForm" property="a027vo01.sumCd" styleId="sumCd"/>
	<html:hidden name="CommonForm" property="knjKenkeinamFlg"/>
	<!-- Add by Sunjiayang For GEA3-SECOND No.6 2014/08/22 -->
	<html:hidden name="CommonForm" property="itemsCount"/>
	<logic:notEqual name="CommonForm" property="flag" value="1">
	<jsp:include page="IncludeHeaderNew.jsp"></jsp:include>
	</logic:notEqual>
	<logic:equal name="CommonForm" property="flag" value="1">
	<jsp:include page="IncludeHeaderNew3.jsp"></jsp:include>
	</logic:equal>
		<div id="gesecond-main-area" class="gesecond-structure">
					
			<div class="gesecond-structure-content">
			<!--物件情報を追加 2013/12/19 by JiangHaoRan Start-->
			<logic:notEqual name="CommonForm" property="kaiFlg" value="1">
				<logic:notEqual name="CommonForm" property="flag" value="1">
												
				<div id="gesecond-main-area-header">
						<header id="gesecond-heading-lvl01">
							<h1><img src="images/end_user_contract_list_ttl.png" alt="契約照会" /></h1>
						</header>
					<!-- / #gesecond-main-area-header --></div>
				</logic:notEqual>
				
				<logic:equal name="CommonForm" property="flag" value="1">
												
				<div id="gesecond-main-area-header">
						<header id="gesecond-heading-lvl01">
							<h1><img src="images/quote_contract_list_ttl.png" alt="既契約引用" /></h1>
						</header>
					<!-- / #gesecond-main-area-header --></div>
				</logic:equal>

				
				<header class="gesecond-heading-lvl02">
					<h2>絞り込む項目を入力して検索してください
					</h2>
				</header>
			</logic:notEqual>
			<jsp:include page="showErrorMessage.jsp"></jsp:include>
			<!--物件情報を追加 2013/12/19 by JiangHaoRan End-->
			<INPUT Type="hidden" Name="command" Value="search">
			<INPUT Type="hidden" Name="keiyakuValueKeiyakushaKana">
			<logic:notEqual name="CommonForm" property="kaiFlg" value="1">
				<% if ("1".equals(flag)) {%>
									<div class="gesecond-basic-panel-A02">
					<div class="gesecond-basic-panel-A02-content">
						<div class="gesecond-basic-panel-A02-content-inner">
							<div class="gesecond-action-block-A01 gesecond-search-block-A01 gesecond-history-quotation-area">
								<div class="gesecond-action-area-L">
								
									<ul class="gesecond-form-data-list-A01">

										<li class="gesecond-choice-L">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title"><label for="contractorNameVal">契約者名ｶﾅ</label></dt>
												<dd class="gesecond-form-data-contents">
												
												<html:text styleClass="gesecond-text gesecond-input-364" styleId="contractorNameVal" name="CommonForm" maxlength="30" property="knjKenkeinam" onblur="javascript:this.value=hira2kata(this.value);onblurSmallMoji(this);javascript:this.value=DoubleByteToByte(this.value);spaceReplaceHan(this);"/>
												<html:hidden name="CommonForm" property="a006VO.knjKenkeinam"/>
												</dd>
											</dl>
										</li>
										
										<li class="gesecond-choice-R">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title"><label for="elementName">支払完了</label></dt>
												<dd class="gesecond-form-data-contents">
												<html:select name="CommonForm" property="a006VO.kanryoNengetsu" styleClass="gesecond-select gesecond-select-133" styleId="selectPayment">
													<html:optionsCollection style="color: #000000;" name="CommonForm" property="kanryoNengetsuCollectionSelect" label="elementName" value="elementID"/>																
												</html:select>
												</dd>
											</dl>
										</li>
									</ul>
									
									<ul class="gesecond-form-data-list-A01">
										<li class="gesecond-choice-L">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">電話番号</dt>
												<dd class="gesecond-form-data-contents">
													
												<html:text styleClass="gesecond-ime-mode gesecond-text gesecond-input-80" styleId="contractorTelVal01" name="CommonForm" property="a006VO.ankTelno1" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/> -
												<html:text styleClass="gesecond-ime-mode gesecond-text gesecond-input-80" styleId="contractorTelVal02" name="CommonForm" property="a006VO.ankTelno2"onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/> -
												<html:text styleClass="gesecond-ime-mode gesecond-text gesecond-input-80" styleId="contractorTelVal03" name="CommonForm" property="a006VO.ankTelno3"onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/>
												</dd>
											</dl>
										</li>
										
										<li class="gesecond-choice-R">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title"><label for="recognitionNum">承認番号</label></dt>
												<dd class="gesecond-form-data-contents">
													<html:text styleClass="gesecond-ime-mode gesecond-text gesecond-input-131 chknocapsonly10" styleId="recognitionNumVal" name="CommonForm" maxlength="10" property="a006VO.ankTyumonNo" />
													<html:hidden name="CommonForm" property="a006VO.ankTyumonNo"/>
												</dd>
											</dl>
										</li>
									</ul>
									<!-- ADD 2014/03/26 Jiangmq For 契約照会画面で、検索条件「ステータス」を追加します Start -->
									<ul class="gesecond-form-data-list-A01">
										<li class="gesecond-choice-L">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">ステータス</dt>
												<dd class="gesecond-form-data-contents">
												<html:select name="CommonForm" property="a006VO.contractState" styleClass="gesecond-select gesecond-select-133" styleId="selectPayment">
													<html:optionsCollection style="color: #000000;" name="CommonForm" property="stateListCollectionSelect" label="elementName" value="elementID"/>																
												</html:select>
												</dd>
											</dl>
										</li>
									</ul>
									<!-- ADD 2014/03/26 Jiangmq For 契約照会画面で、検索条件「ステータス」を追加します End -->
									<ul>
										<li class="gesecond-choice-L">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">ストア検索</dt>
												<dd class="gesecond-form-data-contents">
												<html:select name="CommonForm" property="a006VO.searchStoreCD" styleClass="gesecond-select storeselect" styleId="selectPayment">
													<html:optionsCollection style="color: #000000;" name="storeListCollectionSelect" label="elementName" value="elementID"/>																
												</html:select>
												</dd>
											</dl>
										</li>
									</ul>
									<!-- / .gesecond-action-area-L --></div>
								<div class="gesecond-action-area-R">
									<span class="historyshow gesecond-button-wrapper"><input class="gesecond-button-type-01 googleEventBtn" type="button" name="search" value="検索" ></span>
							 
									<!-- / .gesecond-action-area-R --></div>
									<!-- / .gesecond-search-block-A01 --></div>
									
								 	<!-- / .gesecond-basic-panel-A02-content-inner --></div>
									<!-- / .gesecond-basic-panel-A02-content --></div>
									<!-- / .gesecond-basic-panel-A02 --></div>
				<% } else {%>
				<div class="gesecond-basic-panel-A02">
					<div class="gesecond-basic-panel-A02-content">
						<div class="gesecond-basic-panel-A02-content-inner">
							<div class="gesecond-action-block-A01 gesecond-search-block-A01 gesecond-history-quotation-area">
								<div class="gesecond-action-area-L">
								
									<ul class="gesecond-form-data-list-A01">

										<li class="gesecond-choice-L">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title"><label for="contractorNameVal">契約者名ｶﾅ</label></dt>
												<dd class="gesecond-form-data-contents">
												
												<html:text styleClass="gesecond-text gesecond-input-364" styleId="contractorNameVal" name="CommonForm" maxlength="30" property="kensakuKeiyakusyaName" onblur="javascript:this.value=hira2kata(this.value);onblurSmallMoji(this);javascript:this.value = DoubleByteToByte(this.value);spaceReplaceHan(this);"/>
												<html:hidden name="CommonForm" property="a006VO.kensakuKeiyakusyaName"/>
												</dd>
											</dl>
										</li>
										
										<li class="gesecond-choice-R">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title"><label for="elementName">支払完了</label></dt>
												<dd class="gesecond-form-data-contents">
												<html:select name="CommonForm" property="a006VO.kanryoNengetsu" styleClass="gesecond-select gesecond-select-133" styleId="selectPayment">
													<html:optionsCollection style="color: #000000;" name="CommonForm" property="kanryoNengetsuCollectionSelect" label="elementName" value="elementID"/>																
												</html:select>
												</dd>
											</dl>
										</li>
									</ul>

									<ul class="gesecond-form-data-list-A01">
										<li class="gesecond-choice-L">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">電話番号</dt>
												<dd class="gesecond-form-data-contents">
													
												<html:text styleClass="gesecond-ime-mode gesecond-text gesecond-input-80" styleId="contractorTelVal01" name="CommonForm" property="a006VO.ankTelno1" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/> -
												<html:text styleClass="gesecond-ime-mode gesecond-text gesecond-input-80" styleId="contractorTelVal02" name="CommonForm" property="a006VO.ankTelno2" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/> -
												<html:text styleClass="gesecond-ime-mode gesecond-text gesecond-input-80" styleId="contractorTelVal03" name="CommonForm" property="a006VO.ankTelno3" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/>
												<!--add by wangshuai for KK120031 サーバのチェックメッセジー内容表示位置調整 start-->
													<logic:notEmpty name="errorsANKKENTELNO">
														<logic:iterate id="errorANKKENTELNO" name="errorsANKKENTELNO">
															<p class="gesecond-error"><bean:write name="errorANKKENTELNO"/></p>
														</logic:iterate>
													</logic:notEmpty>
												<!--add by wangshuai for KK120031 サーバのチェックメッセジー内容表示位置調整 end-->
												</dd>
											</dl>
										</li>
										
										<li class="gesecond-choice-R">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title"><label for="recognitionNum">承認番号</label></dt>
												<dd class="gesecond-form-data-contents">
													<html:text styleClass="gesecond-text gesecond-input-131 chknocapsonly10" styleId="recognitionNumVal" name="CommonForm" maxlength="10" property="a006VO.ankTyumonNo" />
													<html:hidden name="CommonForm" property="a006VO.ankTyumonNo"/>
												</dd>
											</dl>
										</li>
									</ul>
									<!-- ADD 2014/03/26 Jiangmq For 契約照会画面で、検索条件「ステータス」を追加します Start -->
									<ul class="gesecond-form-data-list-A01">
										<li class="gesecond-choice">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">ステータス</dt>
												<dd class="gesecond-form-data-contents">
												<html:select name="CommonForm" property="a006VO.contractState" styleClass="gesecond-select gesecond-select-133" styleId="selectPayment">
													<html:optionsCollection style="color: #000000;" name="CommonForm" property="stateListCollectionSelect" label="elementName" value="elementID"/>																
												</html:select>
												</dd>
											</dl>
										</li>
									</ul>
									<!-- ADD 2014/03/26 Jiangmq For 契約照会画面で、検索条件「ステータス」を追加します End -->
									<ul>
										<li class="gesecond-choice-L">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">ストア検索</dt>
												<dd class="gesecond-form-data-contents">
												<html:select name="CommonForm" property="a006VO.searchStoreCD" styleClass="gesecond-select storeselect" styleId="selectPayment">
													<html:optionsCollection style="color: #000000;" name="storeListCollectionSelect" label="elementName" value="elementID"/>																
												</html:select>
												</dd>
											</dl>
										</li>
									</ul>
									<!-- / .gesecond-action-area-L --></div>
								<div class="gesecond-action-area-R">
									<span class="historySearch gesecond-button-wrapper"><input class="gesecond-button-type-01 googleEventBtn" type="button" name="search" value="検索" ></span>
							 
									<!-- / .gesecond-action-area-R --></div>
									<!-- / .gesecond-search-block-A01 --></div>
									
									<!-- / .gesecond-basic-panel-A02-content-inner --></div>
									<!-- / .gesecond-basic-panel-A02-content --></div>
									<!-- / .gesecond-basic-panel-A02 --></div>
						<%} %>
						</logic:notEqual>
						<bean:define id="SearchCommonForm" name="A006Form" />
														 
				<bean:define id="searchTask" type="java.lang.String" value="/A006.do" />
				<% if ("1".equals(flag)) {%>
										 																					
								<logic:notEqual name="SearchCommonForm" property="itemsCount" value="0">
								<bean:define id="pageNum" name="SearchCommonForm" property="page" type="String" />
								<bean:define id="maxRows" name="SearchCommonForm" property="maxRows" type="Integer" />
								<logic:present name="SearchCommonForm" property="mode">
								<bean:define id="minPageNum" name="SearchCommonForm" property="minPageNum" type="String" />
								<bean:define id="maxPageNum" name="SearchCommonForm" property="maxPageNum" type="String" /> 
								<div class="gesecond-search-result-nav-area-A01">
										<div class="gesecond-select-action-area-A01">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title gesecond-normal"><label for="selectSearchResults">検索結果<span><bean:write name="SearchCommonForm" property="itemsCount"/></span>件</label></dt>
												<dd class="gesecond-form-data-contents">
												<html:select styleClass="historyshowChange gesecond-select gesecond-select-89" styleId="selectSearchResults"  property="maxRows">
													<!-- Mod By SunJiaYang For  SECOND 本店集計 課題対応 2015/01/09 Start -->
													<html:option value="10">10件ずつ</html:option>
													<html:option value="20">20件ずつ</html:option>
													<!-- Mod By SunJiaYang For  SECOND 本店集計 課題対応 2015/01/09 End -->
												</html:select>
												</dd>
											</dl>
											<!-- / .gesecond-select-action-area-A01 --></div>

									<%@ include file="IncludeSearchHeader.jspf"%>
									<!-- / .gesecond-search-result-nav-area-A01 --></div>
				<div class="gesecond-search-result-nav-area-A01">
				<!-- Add 20140821 Sunjiayang For GEA3-SECOND No.6 -->
				<small class="gesecond-normal" style="float:left;">※想定残高については約定通り弁済された場合としての残高です。/ ※この画面の月額、想定残高は税抜表示です。</small>
				<div class="gesecond-pagination-aera">
					<ul class="gesecond-pagination">	
					<%if("1".equals(csvDisFlg)){ %>
						<span class="gesecond-button-wrapper gesecond-button-width-142"><input onclick="doSubmit('DWN');" class="gesecond-button googleEventBtn" type="button" name="output" value="CSVファイル出力"></span>
					<%} %>
					</ul>
				<!-- / .gesecond-pagination-aera --></div>
				<!-- / .gesecond-search-result-nav-area-A01 --></div>
				<!-- Add 20140821 Jiangmq For GEA3-SECOND No.6 Start -->
				<%if("1".equals(csvDisFlg)){ %>
					<div width=100% align=right style="margin-top: -26px;"><small class="gesecond-normal"><font>絞り込み項目に関わらず、</BR>契約中と完了分（過去3年）が全件出力されます。</font></small></div>
				<%} %>
				<!-- Add 20140821 Jiangmq For GEA3-SECOND No.6 End -->
				<BASEFONT Size="2"><FONT Size="+2">
				<B><FONT Color="#009999">&nbsp;<bean:write name="CommonForm" property="ankTblksnymd" /></FONT> 
				現在</B></FONT></BASEFONT>
				
				<!--google analytics 20140422 -->
				<% int googleCount = 0; %>
				<!--google analytics 20140422 -->
				
				<logic:iterate id="item" name="SearchCommonForm" property="pageList.pageList" indexId="index">
				<logic:present name="item">
				
				<!--google analytics 20140422 -->
				<% googleCount = googleCount + 1; %>
				<!--google analytics 20140422 -->
				
					<bean:define name="item" property="ankKokno" id = "ankKokno" />
					<%
						A006VO a006vo = (A006VO)item;
						String sumCd = a006vo.getSumCd()==null?"":(String)a006vo.getSumCd();
					%>
					<div class="gesecond-basic-panel-A01">
						<div class="gesecond-basic-panel-A01-content">
							<div class="gesecond-basic-panel-A01-content-inner">
								<div class="gesecond-action-block-A01">
							
									<div class="gesecond-action-area-L">
										<div class="gesecond-toggle-panel">												
											<ul class="gesecond-form-data-list-A01">
												<li>
													<dl class="gesecond-form-definition-A01">
														<dt class="gesecond-form-data-title">契約者名</dt>
														<dd class="gesecond-form-data-contents">
															<span class="gesecond-form-data"><strong class="gesecond-strong"><bean:write name="item" property="knjKeinam" /></strong></span>
														</dd>
													</dl>
												</li>
												<li class="gesecond-devided3">
										<div class="gesecond-form-layout-block">
											<div class="gesecond-form-column">
												<dl class="gesecond-form-definition-A01">
												<logic:equal name="item" property="knjSeido" value="クレ">
												<dt class="gesecond-form-data-title">支払総額</dt>
													<dd class="gesecond-form-data-contents">
														<span class="gesecond-form-data gesecond-text-right"><bean:write name="item" property="numKeikin" />円</span>
													</dd>
												</logic:equal>
												<logic:notEqual name="item" property="knjSeido" value="クレ">
													<dt class="gesecond-form-data-title">月額</dt>
													<dd class="gesecond-form-data-contents">
														<span class="gesecond-form-data gesecond-text-right"><bean:write name="item" property="numGetgak" />円</span>
													</dd>
												</logic:notEqual>
												</dl>
												<!-- / .gesecond-form-column --></div>
										<div class="gesecond-form-column">
											<dl class="gesecond-form-definition-A01">
											<logic:equal name="item" property="knjSeido" value="クレ">
											<dt class="gesecond-form-data-title">回数</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="item" property="numKeicnt" /></span>
												</dd>
											</logic:equal>
											<logic:notEqual name="item" property="knjSeido" value="クレ">
												<dt class="gesecond-form-data-title">期間</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="item" property="numKeicnt" />ヶ月</span>
												</dd>
											</logic:notEqual>
											</dl>
											<!-- / .gesecond-form-column --></div>
										<div class="gesecond-form-column">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">支払完了</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="item" property="ankKanym" /></span>
												</dd>
											</dl>
											<!-- / .gesecond-form-column --></div>
											<!-- / .gesecond-form-layout-block --></div>
												</li>
											</ul>
										
										
											<ul class="gesecond-form-data-list-A01 gesecond-hide-contents">
												<li class="gesecond-devided3">
													<div class="gesecond-form-layout-block">
														<div class="gesecond-form-column">
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">想定残高</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data gesecond-text-right"><bean:write name="item" property="numSotzango" />円</span>
																</dd>
															</dl>
														<!-- / .gesecond-form-column --></div>
													<div class="gesecond-form-column">
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">契約番号</dt>
																<dd class="gesecond-form-data-contents">
																
																	<!--google analytics 20140422  id 追加 -->
																	<span class="gesecond-form-data" id="google-kyNo-<%= googleCount %>"><bean:write name="item" property="ankKeino" /></span>
																	<!--google analytics 20140422 -->
																	
																</dd>
															</dl>
													<!-- / .gesecond-form-column --></div>
													<div class="gesecond-form-column">
															<dl class="gesecond-form-definition-A01">
																<logic:equal name="item" property="knjSeido" value="クレ">
																<dt class="gesecond-form-data-title">制度</dt>
																	<dd class="gesecond-form-data-contents">
																		<span class="gesecond-form-data">ビジネスローン</span>
																	</dd>
															</logic:equal>
															<logic:notEqual name="item" property="knjSeido" value="クレ">
																<dt class="gesecond-form-data-title">制度</dt>
																	<dd class="gesecond-form-data-contents">
																		<span class="gesecond-form-data"><bean:write name="item" property="knjSeido" /></span>
																	</dd>
															</logic:notEqual>
															</dl>
													<!-- / .gesecond-form-column --></div>
													<!-- / .gesecond-form-layout-block --></div>
												</li>
												<!--物件情報を追加 2013/12/14 by JiangHaoRan Start-->
												<li class="gesecond-devided3">
													<div class="gesecond-form-layout-block">
														<div class="gesecond-form-column">
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">ｽﾃｰﾀｽ</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data gesecond-text-right"><bean:write name="item" property="anksts_a" /></span>
																</dd>
															</dl>
														<!-- / .gesecond-form-column --></div>
													<!-- / .gesecond-form-layout-block --></div>
												</li>
												<logic:notEmpty name="item" property="itemSub">
												<li>
													<dl class="gesecond-form-definition-A01">
														<dt class="gesecond-form-data-title">物件情報</dt>
														<dd class="gesecond-form-data-contents">
															<ul class="gesecond-item-ul01">
																<logic:iterate id="itemSub" name="item" property="itemSub">
																<li>
																	<table class="gesecond-item-table01">
																		<thead>
																		<tr>
																			<th class="gesecond-itemNum">物件番号</th>
																			<td class="gesecond-itemNum"><bean:write name="itemSub" property="ankbushucd" /></td>
																		</tr>
																		</thead>
																		<tbody>
																		<tr>
																			<th class="gesecond-itemName">物件名</th>
																			<td class="gesecond-itemName"><bean:write name="itemSub" property="knjbushukjnm" /></td>
																			
																			<th class="gesecond-unitNum">台数</th>
																			<td colspan="3" class="gesecond-unitNum"><bean:write name="itemSub" property="numtaisuu" /></td>
																		</tr>
																		<tr>
																			<th class="gesecond-maker">メーカー名</th>
																			<td class="gesecond-maker"><bean:write name="itemSub" property="knjmekanm" /></td>
																			
																			<th class="gesecond-type">型式</th>
																			<td class="gesecond-type"><bean:write name="itemSub" property="ankkata" /></td>
																			
																			<th class="gesecond-productNum">製造番号</th>
																			<td class="gesecond-productNum"><bean:write name="itemSub" property="ankseizaonum" /></td>
																		</tr>
																		<tr>
																			<th class="gesecond-address">物件設置先</th>
																			<td colspan="5" class="gesecond-address"><bean:write name="itemSub" property="knjsechijusho" /></td>
																		</tr>
																		<tr>
																			<th class="gesecond-address">ステータス</th>
																			<td colspan="5" class="gesecond-address"><bean:write name="itemSub" property="anksts_b" /></td>
																		</tr>
																		</tbody>
																	</table>
																</li>
																</logic:iterate>
															</ul>
														</dd>
													</dl>
												</li>
												</logic:notEmpty>
												<!--物件情報を追加 2013/12/14 by JiangHaoRan End-->
												<li class="gesecond-with-solid-border-bottom">
													<div class="gesecond-form-column">
														<dl class="gesecond-form-definition-A01">
															<dt class="gesecond-form-data-title">商品名</dt>
															<dd class="gesecond-form-data-contents">
																<span class="gesecond-form-data" style="width:369px;"><bean:write name="item" property="knjHinnam" /></span>
															</dd>
														</dl>
													</div>
													<div class="gesecond-form-column">
														<dl class="gesecond-form-definition-A01">
															<dt class="gesecond-form-data-title">承認番号</dt>
															<dd class="gesecond-form-data-contents">
																<span class="gesecond-form-data"><bean:write name="item" property="ankTyumonNo" /></span>
															</dd>
														</dl>
													</div>
												</li>
												<bean:define name="item" property="ankKohokbn" id ="ankKohokbnView" />
												<bean:define name="item" property="ankKeinamkbn" id ="ankKeinamkbnView" />
												<%if (("3".equals(ankKohokbnView) && "1".equals(ankKeinamkbnView)) || ("2".equals(ankKohokbnView) && "1".equals(ankKeinamkbnView))) { %>
												<%} else { %>
													<li class="gesecond-devided2">
														<div class="gesecond-form-layout-block">
															<div class="gesecond-form-column">
																<dl class="gesecond-form-definition-A01">
																	<dt class="gesecond-form-data-title">郵便番号</dt>
																	<dd class="gesecond-form-data-contents">
																		<span class="gesecond-form-data"><bean:write name="item" property="ankZipno" /></span>
																	</dd>
																</dl>
														<!-- / .gesecond-form-column --></div>
														<div class="gesecond-form-column">
																<dl class="gesecond-form-definition-A01">
																	<dt class="gesecond-form-data-title">電話番号</dt>
																	<dd class="gesecond-form-data-contents">
																		<span class="gesecond-form-data"><bean:write name="item" property="ankTelno" /></span>
																	</dd>
																</dl>
													<!-- / .gesecond-form-column --></div>
													<!-- / .gesecond-form-layout-block --></div>
											
													</li>
													<li>
														<dl class="gesecond-form-definition-A01">
															<dt class="gesecond-form-data-title">住所</dt>
															<dd class="gesecond-form-data-contents">
																<span class="gesecond-form-data"><bean:write name="item" property="knjJusho" /></span>
															</dd>
														</dl>
													</li>
												<%} %>
											</ul>
								
										<div class="gesecond-toggle-operation-button googleEventBtn-A006-detail"><span>詳しく見る</span></div>
										<!-- / .gesecond-toggle-panel --></div>
										<!-- / .gesecond-action-area-L --></div>
										
									<div class="gesecond-action-area-R">
										<logic:equal name="CommonForm" property="flag" value="1">
											<logic:notEqual name="CommonForm" property="kaiFlg" value="1">
												<!-- google analyics 20140422 onclickに契約IDを追加 -->
												<span class="gesecond-button-wrapper"><input class="gesecond-button-type-03" type="button" name="yinyou" onclick="javascript:citation('<%=ankKokno%>','<%=sumCd%>','google-kyNo-<%= googleCount %>');" value="引用"> </span>
												<!-- google analyics 20140422 onclickに契約IDを追加 -->
											</logic:notEqual>
											<logic:equal name="CommonForm" property="kaiFlg" value="1">
												<logic:equal name="item" property="closeFlg" value="1">
													<bean:define name="item" property="ankKeieigcd" id = "ankKeieigcd" />
													<bean:define name="item" property="ankKeino_p" id = "ankKeino_p" />
													<bean:define name="item" property="ankGkbn" id = "ankGkbn" />
													<!-- google analyics 20140422 onclickに契約IDを追加 -->
													<span class="gesecond-button-wrapper"><input class="gesecond-button-type-03" type="button" name="yinyou" onclick="javascript:selKaiyaku('<%=ankKeieigcd%>','<%=ankKeino_p%>','<%=ankGkbn%>','google-kyNo-<%= googleCount %>');" value="選択"> </span>
													<!-- google analyics 20140422 onclickに契約IDを追加 -->
												</logic:equal>
												<logic:equal name="item" property="closeFlg" value="0">
													<!-- google analyics 20140422 onclickに契約IDを追加 -->
													<span class="gesecond-button-wrapper-ka"><input class="gesecond-button-type-03-d" type="button" name="yinyou" onclick="javascript:showCanntSelMsg('<%= "row_" + index%>','<bean:write name="item" property="selBtnFlg" />','google-kyNo-<%= googleCount %>');" value="選択"> </span>
													<!-- google analyics 20140422 onclickに契約IDを追加 -->
													<span id="<%= "row_" + index%>" style="hidden:none;color:red;font-size:80%"></span>
												</logic:equal>
											</logic:equal>
										</logic:equal>
										<!-- / .gesecond-action-area-R --></div>
										
										<!-- / .gesecond-action-block-A01 --></div>
								
										<!-- / .gesecond-basic-panel-A01-content-inner --></div>
										<!-- / .gesecond-basic-panel-A01-content --></div>
										<!-- / .gesecond-basic-panel-A01 --></div>
								</logic:present>		
							</logic:iterate>
								<div class="gesecond-search-result-nav-area-A01">
								<%@ include file="IncludeSearchFooter.jspf"%>
								<!-- / .gesecond-search-result-nav-area-A01 --></div>
								</logic:present>
								<logic:equal name="CommonForm" property="kaiFlg" value="1">
									<small class="gesecond-normal">
										＜SECOND PLUSから解約書類を出力いただけない場合の主な条件＞<br>
										・すでに一次リース契約が満了している場合（再リース中となっている契約を含む）<br>
										・貴社に複数営業拠点があり、今回お申込みいただいている拠点と、解約する契約をお取組いただいた拠点が異なる場合<br>
										・複数契約を解約して、1つの契約でまとめてグレードアップする場合<br>
										・複数物件ある契約において、一部の物件のみを解約してグレードアップする場合<br>
										・解約損害金の支払方法が相殺以外の場合<br>
										・解約する契約に以下の物件が含まれる場合<br>
										　１）医療機器　２）建設機器　３）フォークリフト　等<br><br>
										※該当契約が選択できない（一覧に表示されない、「選択」がクリックできない）、または上記条件に該当する場合は、当社営業担当までお問い合わせください。
									</small>
								</logic:equal>
								</logic:notEqual>
								<div class="gesecond-search-result-nav-area-A01">
								<div class="gesecond-form-footer-A01">
									<div class="gesecond-form-footer-center">
										<input class="historyclose googleEventBtn" type="button" value="閉じる">
									</div>
								</div>
								<!-- / .gesecond-search-result-nav-area-A01 --></div>
				<% } else {%>
								<logic:notEqual name="SearchCommonForm" property="itemsCount" value="0">
								<bean:define id="pageNum" name="SearchCommonForm" property="page" type="String" />
								<bean:define id="maxRows" name="SearchCommonForm" property="maxRows" type="Integer" />
								<logic:present name="SearchCommonForm" property="mode">
								<bean:define id="minPageNum" name="SearchCommonForm" property="minPageNum" type="String" />
								<bean:define id="maxPageNum" name="SearchCommonForm" property="maxPageNum" type="String" /> 
								<div class="gesecond-search-result-nav-area-A01">
										<div class="gesecond-select-action-area-A01">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title gesecond-normal"><label for="selectSearchResults">検索結果<span><bean:write name="SearchCommonForm" property="itemsCount"/></span></label>件</dt>
												<dd class="gesecond-form-data-contents">
												<html:select styleClass="historySearchChange gesecond-select gesecond-select-89" styleId="selectSearchResults"  property="maxRows">
													<!-- Mod By SunJiaYang For  SECOND 本店集計 課題対応 2015/01/09 Start -->
													<html:option value="10">10件ずつ</html:option>
													<html:option value="20">20件ずつ</html:option>
													<!-- Mod By SunJiaYang For  SECOND 本店集計 課題対応 2015/01/09 End -->
												</html:select>
												</dd>
											</dl>
											<!-- / .gesecond-select-action-area-A01 --></div>

									<%@ include file="IncludeSearchHeader.jspf"%>
									<!-- / .gesecond-search-result-nav-area-A01 --></div>
				<div class="gesecond-search-result-nav-area-A01">
				<!-- Add 20140821 Sunjiayang For GEA3-SECOND No.6 -->
				<small class="gesecond-normal" style="float:left;">※想定残高については約定通り弁済された場合としての残高です。/ ※この画面の月額、想定残高は税抜表示です。</small>
				<div class="gesecond-pagination-aera">
					<ul class="gesecond-pagination">	
						<%if("1".equals(csvDisFlg)){ %>
							<span class="gesecond-button-wrapper gesecond-button-width-142"><input onclick="doSubmit('DWN');" class="gesecond-button googleEventBtn" type="button" name="output" value="CSVファイル出力"></span>
						<%} %>
					</ul>
				<!-- / .gesecond-pagination-aera --></div>
				<!-- / .gesecond-search-result-nav-area-A01 --></div>
				<!-- Add 20140821 Jiangmq For GEA3-SECOND No.6 Start -->
				<%if("1".equals(csvDisFlg)){ %>
					<div width=100% align=right style="margin-top: -26px;"><small class="gesecond-normal"><font>絞り込み項目に関わらず、</BR>契約中と完了分（過去3年）が全件出力されます。</font></small></div>
				<%} %>
				<!-- Add 20140821 Jiangmq For GEA3-SECOND No.6 End -->
				
				<BASEFONT Size="2"><FONT Size="+2">
				<B><FONT Color="#009999">&nbsp;<bean:write name="CommonForm" property="ankTblksnymd" /></FONT> 
				現在</B></FONT></BASEFONT>
				
				<!--google analytics 20140422 -->
				<% int googleCount = 0; %>
				<!--google analytics 20140422 -->
				
				<logic:iterate id="item" name="SearchCommonForm" property="pageList.pageList">
				<logic:present name="item">
				
				<!--google analytics 20140422 -->
				<% googleCount = googleCount + 1; %>
				<!--google analytics 20140422 -->
				
					<bean:define name="item" property="ankKokno" id ="ankKokno" />
					<%
						A006VO a006vo = (A006VO)item;
						String sumCd = a006vo.getSumCd()==null?"":(String)a006vo.getSumCd();
					%>
					<div class="gesecond-basic-panel-A01">
						<div class="gesecond-basic-panel-A01-content">
							<div class="gesecond-basic-panel-A01-content-inner">
								<div class="gesecond-action-block-A01">
							
									<div class="gesecond-action-area-L">
										<div class="gesecond-toggle-panel">												
											<ul class="gesecond-form-data-list-A01">
												<li>
													<dl class="gesecond-form-definition-A01">
														<dt class="gesecond-form-data-title">契約者名</dt>
														<dd class="gesecond-form-data-contents">
															<span class="gesecond-form-data"><strong class="gesecond-strong"><bean:write name="item" property="knjKeinam" /></strong></span>
														</dd>
													</dl>
												</li>
												<li class="gesecond-devided3">
										<div class="gesecond-form-layout-block">
											<div class="gesecond-form-column">
												<dl class="gesecond-form-definition-A01">
													<logic:equal name="item" property="knjSeido" value="クレ">
												<dt class="gesecond-form-data-title">支払総額</dt>
													<dd class="gesecond-form-data-contents">
														<span class="gesecond-form-data gesecond-text-right"><bean:write name="item" property="numKeikin" />円</span>
													</dd>
												</logic:equal>
												<logic:notEqual name="item" property="knjSeido" value="クレ">
													<dt class="gesecond-form-data-title">月額</dt>
													<dd class="gesecond-form-data-contents">
														<span class="gesecond-form-data gesecond-text-right"><bean:write name="item" property="numGetgak" />円</span>
													</dd>
												</logic:notEqual>
												</dl>
												<!-- / .gesecond-form-column --></div>
										<div class="gesecond-form-column">
											<dl class="gesecond-form-definition-A01">
												<logic:equal name="item" property="knjSeido" value="クレ">
											<dt class="gesecond-form-data-title">回数</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="item" property="numKeicnt" /></span>
												</dd>
											</logic:equal>
											<logic:notEqual name="item" property="knjSeido" value="クレ">
												<dt class="gesecond-form-data-title">期間</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="item" property="numKeicnt" />ヶ月</span>
												</dd>
											</logic:notEqual>
											</dl>
											<!-- / .gesecond-form-column --></div>
										<div class="gesecond-form-column">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">支払完了</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="item" property="ankKanym" /></span>
												</dd>
											</dl>
											<!-- / .gesecond-form-column --></div>
											<!-- / .gesecond-form-layout-block --></div>
												</li>
											</ul>
										
										
											<ul class="gesecond-form-data-list-A01 gesecond-hide-contents">
												<li class="gesecond-devided3">
													<div class="gesecond-form-layout-block">
														<div class="gesecond-form-column">
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">想定残高</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data gesecond-text-right"><bean:write name="item" property="numSotzango" />円</span>
																</dd>
															</dl>
														<!-- / .gesecond-form-column --></div>
													<div class="gesecond-form-column">
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">契約番号</dt>
																<dd class="gesecond-form-data-contents">
																
																	<!--google analytics 20140422  id 追加 -->
																	<span class="gesecond-form-data" id="google-kyNo-<%= googleCount %>"><bean:write name="item" property="ankKeino" /></span>
																	<!--google analytics 20140422 -->
																	
																</dd>
															</dl>
													<!-- / .gesecond-form-column --></div>
													<div class="gesecond-form-column">
															<dl class="gesecond-form-definition-A01">
															<logic:equal name="item" property="knjSeido" value="クレ">
																<dt class="gesecond-form-data-title">制度</dt>
																	<dd class="gesecond-form-data-contents">
																		<span class="gesecond-form-data">ビジネスローン</span>
																	</dd>
															</logic:equal>
															<logic:notEqual name="item" property="knjSeido" value="クレ">
																<dt class="gesecond-form-data-title">制度</dt>
																	<dd class="gesecond-form-data-contents">
																		<span class="gesecond-form-data"><bean:write name="item" property="knjSeido" /></span>
																	</dd>
															</logic:notEqual>
															</dl>
													<!-- / .gesecond-form-column --></div>
													<!-- / .gesecond-form-layout-block --></div>
												</li>
												<!--物件情報を追加 2013/12/14 by JiangHaoRan Start-->
												<li class="gesecond-devided3">
													<div class="gesecond-form-layout-block">
														<div class="gesecond-form-column">
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">ｽﾃｰﾀｽ</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data gesecond-text-right"><bean:write name="item" property="anksts_a" /></span>
																</dd>
															</dl>
														<!-- / .gesecond-form-column --></div>
													<!-- / .gesecond-form-layout-block --></div>
												</li>
												<logic:notEmpty name="item" property="itemSub">
												<li>
													<dl class="gesecond-form-definition-A01">
														<dt class="gesecond-form-data-title">物件情報</dt>
														<dd class="gesecond-form-data-contents">
															<ul class="gesecond-item-ul01">
																<logic:iterate id="itemSub" name="item" property="itemSub">
																<li>
																	<table class="gesecond-item-table01">
																		<thead>
																		<tr>
																			<th class="gesecond-itemNum">物件番号</th>
																			<td class="gesecond-itemNum"><bean:write name="itemSub" property="ankbushucd" /></td>
																		</tr>
																		</thead>
																		<tbody>
																		<tr>
																			<th class="gesecond-itemName">物件名</th>
																			<td class="gesecond-itemName"><bean:write name="itemSub" property="knjbushukjnm" /></td>
																			
																			<th class="gesecond-unitNum">台数</th>
																			<td colspan="3" class="gesecond-unitNum"><bean:write name="itemSub" property="numtaisuu" /></td>
																		</tr>
																		<tr>
																			<th class="gesecond-maker">メーカー名</th>
																			<td class="gesecond-maker"><bean:write name="itemSub" property="knjmekanm" /></td>
																			
																			<th class="gesecond-type">型式</th>
																			<td class="gesecond-type"><bean:write name="itemSub" property="ankkata" /></td>
																			
																			<th class="gesecond-productNum">製造番号</th>
																			<td class="gesecond-productNum"><bean:write name="itemSub" property="ankseizaonum" /></td>
																		</tr>
																		<tr>
																			<th class="gesecond-address">物件設置先</th>
																			<td colspan="5" class="gesecond-address"><bean:write name="itemSub" property="knjsechijusho" /></td>
																		</tr>
																		<tr>
																			<th class="gesecond-address">ステータス</th>
																			<td colspan="5" class="gesecond-address"><bean:write name="itemSub" property="anksts_b" /></td>
																		</tr>
																		</tbody>
																	</table>
																</li>
																</logic:iterate>
															</ul>
														</dd>
													</dl>
												</li>
												</logic:notEmpty>
												<!--物件情報を追加 2013/12/14 by JiangHaoRan End-->
												<li class="gesecond-with-solid-border-bottom">
													<div class="gesecond-form-column">
														<dl class="gesecond-form-definition-A01">
															<dt class="gesecond-form-data-title">商品名</dt>
															<dd class="gesecond-form-data-contents">
																<span class="gesecond-form-data" style="width:369px;"><bean:write name="item" property="knjHinnam" /></span>
															</dd>
														</dl>
													</div>
													<div class="gesecond-form-column">
														<dl class="gesecond-form-definition-A01">
															<dt class="gesecond-form-data-title">承認番号</dt>
															<dd class="gesecond-form-data-contents">
																<span class="gesecond-form-data"><bean:write name="item" property="ankTyumonNo" /></span>
															</dd>
														</dl>
													</div>
												</li>
												<bean:define name="item" property="ankKohokbn" id ="ankKohokbnView" />
												<bean:define name="item" property="ankKeinamkbn" id ="ankKeinamkbnView" />
												<%if (("3".equals(ankKohokbnView) && "1".equals(ankKeinamkbnView)) || ("2".equals(ankKohokbnView) && "1".equals(ankKeinamkbnView))) { %>
												<% } else {%>
													<li class="gesecond-devided2">
														<div class="gesecond-form-layout-block">
															<div class="gesecond-form-column">
																<dl class="gesecond-form-definition-A01">
																	<dt class="gesecond-form-data-title">郵便番号</dt>
																	<dd class="gesecond-form-data-contents">
																		<span class="gesecond-form-data"><bean:write name="item" property="ankZipno" /></span>
																	</dd>
																</dl>
														<!-- / .gesecond-form-column --></div>
														<div class="gesecond-form-column">
																<dl class="gesecond-form-definition-A01">
																	<dt class="gesecond-form-data-title">電話番号</dt>
																	<dd class="gesecond-form-data-contents">
																		<span class="gesecond-form-data"><bean:write name="item" property="ankTelno" /></span>
																	</dd>
																</dl>
													<!-- / .gesecond-form-column --></div>
													<!-- / .gesecond-form-layout-block --></div>
											
													</li>
													<li>
														<dl class="gesecond-form-definition-A01">
															<dt class="gesecond-form-data-title">住所</dt>
															<dd class="gesecond-form-data-contents">
																<span class="gesecond-form-data"><bean:write name="item" property="knjJusho" /></span>
															</dd>
														</dl>
													</li>
												<% } %>
											</ul>
										
								
										<div class="gesecond-toggle-operation-button googleEventBtn-A006-detail"><span>詳しく見る</span></div>
										<!-- / .gesecond-toggle-panel --></div>
										<!-- / .gesecond-action-area-L --></div>
										
									<div class="gesecond-action-area-R">
									<bean:define name="item" property="ankKohokbn" id ="ankKohokbn" />
									<!-- Add by sunjiayang for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする 2014/04/22 -->
									<bean:define name="item" property="cropFlg" id ="cropFlg" />
								    <%if ("1".equals(CanUseTELMousikomi)) {
								    	// Mod By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする
								    	if (("0".equals(ankKohokbn) || "1".equals(ankKohokbn)) && "1".equals(cropFlg)) {%>
								    	<logic:equal name="item" property="knjSeido" value="クレ">
								    	
								    		<!-- google analytics 20140422 onclickに契約番号IDを追加 -->
								    		<span class="gesecond-button-wrapper"><input class="gesecond-button-type-03-d" type="button" value="新規審査申込" onclick="sinkiMosikomi('<%=SystemConstant.ANKUKEHOU_TEL%>','2', '<%=ankKokno %>','<%=sumCd %>','google-kyNo-<%= googleCount %>');" /> </span>
								    		<!-- google analytics 20140422 onclickに契約番号IDを追加 -->
								    		
								    	</logic:equal>
								    	<logic:notEqual name="item" property="knjSeido" value="クレ">
								    	
								    		<!-- google analytics 20140422 onclickに契約番号IDを追加 -->
								    		<span class="gesecond-button-wrapper"><input class="gesecond-button-type-03" type="button" value="新規審査申込" onclick="sinkiMosikomi('<%=SystemConstant.ANKUKEHOU_TEL%>','2', '<%=ankKokno %>','<%=sumCd %>','google-kyNo-<%= googleCount %>');" /> </span>
								    		<!-- google analytics 20140422 onclickに契約番号IDを追加 -->
								    		
								    	</logic:notEqual>
									<%	} else { %>
											<span class="gesecond-button-wrapper"><input class="gesecond-button-type-03-d" type="button" value="新規審査申込"/> </span>
									<% 	}
									  } else if ("0".equals(CanUseTELMousikomi)) {%>
										<%--<span class="gesecond-button-wrapper"><input class="gesecond-button-type-03-d" type="button" value="新規審査申込"/> </span>--%>
									<%} else { %>
										<%if ("1".equals(CanUseWebMousikomi)) {
											// Mod By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする
											if (("0".equals(ankKohokbn) || "1".equals(ankKohokbn)) && "1".equals(cropFlg)) {
											%>
											<logic:equal name="item" property="knjSeido" value="クレ">
											
								    			<!-- google analytics 20140422 onclickに契約番号IDを追加 -->
												<span class="gesecond-button-wrapper"><input class="gesecond-button-type-03" type="button" value="新規審査申込" onclick="sinkiMosikomi('<%=SystemConstant.ANKUKEHOU_WEB%>','2', '<%=ankKokno %>','<%=sumCd %>','google-kyNo-<%= googleCount %>');" /> </span>
												<!-- google analytics 20140422 onclickに契約番号IDを追加 -->
												
											</logic:equal>
											<logic:notEqual name="item" property="knjSeido" value="クレ">
											
												<!-- google analytics 20140422 onclickに契約番号IDを追加 -->
												<span class="gesecond-button-wrapper"><input class="gesecond-button-type-03" type="button" value="新規審査申込" onclick="sinkiMosikomi('<%=SystemConstant.ANKUKEHOU_WEB%>','1', '<%=ankKokno %>','<%=sumCd %>','google-kyNo-<%= googleCount %>');" /> </span>
												<!-- google analytics 20140422 onclickに契約番号IDを追加 -->
												
											</logic:notEqual>
											<%
											} else { %>
												<span class="gesecond-button-wrapper"><input class="gesecond-button-type-03-d" type="button" value="新規審査申込"/> </span>
										 <% } %>
										<%} else if ("2".equals(CanUseWebMousikomi)) { %>
											<span class="gesecond-button-wrapper"><input class="gesecond-button-type-03-d" type="button" value="新規審査申込"/> </span>
										<%} %>
									<% } %>
									
										<!-- / .gesecond-action-area-R --></div>
										<!-- / .gesecond-action-block-A01 --></div>
								
										<!-- / .gesecond-basic-panel-A01-content-inner --></div>
										<!-- / .gesecond-basic-panel-A01-content --></div>
										<!-- / .gesecond-basic-panel-A01 --></div>
								</logic:present>		
							</logic:iterate>
								<div class="gesecond-search-result-nav-area-A01">
								<%@ include file="IncludeSearchFooter.jspf"%>
								
								<!-- / .gesecond-search-result-nav-area-A01 --></div>
								</logic:present>
								</logic:notEqual>	
			              <% } %>    
									<!-- /gesecond-structure-content --></div>
									<!-- / #gesecond-main-area .gesecond-structure --></div>
									<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
									

					<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
					
					<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
					<div class="gesecond-search-result-nav-area-C01">
					<logic:notEqual name="CommonForm" property="flag" value="1">
					<jsp:include page="IncludeFooterNew.jsp"></jsp:include>
					</logic:notEqual>
					<logic:equal name="CommonForm" property="flag" value="1">
					<jsp:include page="IncludeFooterNew3.jsp"></jsp:include>
					</logic:equal>
					</div>
					<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->
			
					<html:hidden name="A006Form" property="mode" styleId="mode" />
				</html:form>
			<script language="JavaScript" src="js/A006.js"></script>
			<script language="JavaScript" src="js/CommonFunction.js"></script>
	</body>
</html>