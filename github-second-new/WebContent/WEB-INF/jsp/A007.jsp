<%@page import="com.ibm.ws.webservices.xml.wassysapp.systemApp"%>
<%
/**
*
* File Name: A007.jsp (申込内容一覧照会)
*　　　　 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/09/01 23:29:43 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.6 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15		WangJiaQiang		新規作成
*	2.0		2013/2/4		SunJiaYang			デジタル契約書の社内出力は社外と統一する
*	3.0		2013/2/28		SunJiaYang			申込内容照会‐FAQ追加
*	4.0		2013/3/15		SunJiaYang			契約書出力ボタン横にメッセージ追加
*	5.0		2013/5/8		Jiangmq				申込照会・契約手続　画面　文言追加
*	6.0		2013/10/7		SunJiaYang			S0140026 社内SECOND向けデジタル契約書出力条件緩和
*	7.0		2014/4/7		ZengCheng			GEA3 google analytics機能追加
*	8.0		2014/05/28		SunJiaYang			GEA3_SECOND No.27:申込コメント・納品予定日を追加します
*	9.0		2016/09/08		YinDedong			FX注文書対応 追加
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
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 	<title>申込照会・契約手続 | SMFLキャピタル SECOND PLUS</title> -->
	<title>申込照会・契約手続 | 三井住友ファイナンス＆リース SECOND PLUS</title>
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
	<link href="css/UsersStandardCommon.css" rel="stylesheet" type="text/css">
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
	<SCRIPT language="JavaScript" src="js/CommonFunction.js"></SCRIPT>
	    	
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->
	<!-- 20160908 Add by YinDedong for FX注文書対応 Start -->
	<%  
	String ankOrderFlag = (String)request.getSession().getAttribute("AnkOrderFlag");
	if("1".equals(ankOrderFlag)){
	%>
	<style>
		.gesecond-form-data-footer-left{width:300px;}
		.gesecond-form-data-footer-left INPUT{margin-right:20px;}
		.gesecond-form-data-footer-right{width:310px;FLOAT: left;}
		.gesecond-form-data-footer-right INPUT{margin-left:30px;}
	</style>
	<%} %>
	<!-- 20160908 Add by YinDedong for FX注文書対応 End -->
	
</head>
<body id="gesecond-user-contract-list" onload="initUserAgent()">
	<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
	<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
	<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
	<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
	<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
	<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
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
	<jsp:include page="IncludeHeaderNew.jsp"></jsp:include>
	<!-- [[[ GESECOND-HEADER-AREA ]]] -->
	<html:form action="/A007.do">
	<bean:define id="CommonForm" name="A007Form" />
	<bean:define id="SearchCommonForm" name="A007Form" />
	<html:hidden name="A007Form" property="mode" />
	<html:hidden name="A007Form" property="userAgent" />
		<div id="gesecond-main-area" class="gesecond-structure">
					
			<div class="gesecond-structure-content">
												
				<div id="gesecond-main-area-header">
						<header id="gesecond-heading-lvl01">
							<h1><img src="images/end_user_contract_list_ttl2.png" alt="申込照会・契約手続" /></h1>
						</header>
					<!-- / #gesecond-main-area-header --></div>
					<header class="gesecond-heading-lvl02">
					<h2>絞り込む項目を入力して検索してください
					</h2>
				</header>
				<logic:equal name="SearchCommonForm" property="itemsCount" value="0">
				<jsp:include page="showErrorMessage.jsp"></jsp:include>
				</logic:equal>
			<INPUT Type="hidden" Name="command" Value="search">
			<logic:notEqual name="A007Form" property="mode"  value="SPE">

				<div class="gesecond-basic-panel-A02">
					<div class="gesecond-basic-panel-A02-content">
						<div class="gesecond-basic-panel-A02-content-inner">
							<div class="gesecond-action-block-A01 gesecond-search-block-A01 gesecond-history-quotation-area">
								<div class="gesecond-action-area-L">
								
									<ul class="gesecond-form-data-list-A01">

										<li class="gesecond-choice-L">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title"><label for="contractorNameVal">申込者名ｶﾅ</label></dt>
												<dd class="gesecond-form-data-contents">
												<html:text styleClass="gesecond-text gesecond-input-193" styleId="contractorNameVal" name="CommonForm" property="sedA007VO.ankRequestNameKana" maxlength="60" onblur="javascript:this.value=hira2kata(this.value);javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);spaceReplaceHan(this);"/>
												</dd>
											</dl>
										</li>
										
										<li class="gesecond-choice-R">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title"><label for="contractorNameVal1">案件担当者名</label></dt>
												<dd class="gesecond-form-data-contents">
												<html:text styleClass="gesecond-ime-mode-on gesecond-text gesecond-input-193" styleId="contractorNameVal1" name="CommonForm" property="sedA007VO.knjStrTanTo" maxlength="12" />
												</dd>
											</dl>
										</li>
									</ul>
									
									<ul class="gesecond-form-data-list-A01 last-child">
										<li class="gesecond-choice-L">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title"><label for="elementName">ステータス</label></dt>
												<dd class="gesecond-form-data-contents">
													<html:select property="knjStatus" styleClass="gesecond-select gesecond-select-133" styleId="selectPayment">
														<html:optionsCollection style="color: #000000;" property="knjStatusCollectionSelect" label="elementName" value="elementID"/>
													</html:select>
												</dd>
											</dl>
										</li>
										
										<li class="gesecond-choice-R">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title"><label for="elementName">受付月</label></dt>
												<dd class="gesecond-form-data-contents">
												<html:select property="requestMonth" styleClass="gesecond-select gesecond-select-133" styleId="selectPayment">
													<html:optionsCollection  property="requestMonthCollectionSelect" label="elementName" value="elementID"/>
												</html:select>
												</dd>
											</dl>
										</li>
									</ul>
									<!-- 20160912 Add by YinDedong for FX注文書対応 Start -->
									<%if ("1".equals(ankOrderFlag)){ %>
									<ul class="gesecond-form-data-list-A01 last-child">
										<li class="gesecond-choice-L">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title"><label for="elementName">注文書状況</label></dt>
												<dd class="gesecond-form-data-contents">
													<html:select property="fxOrderFileStatus" styleClass="gesecond-select gesecond-select-133" styleId="selectPayment">
														<html:optionsCollection style="color: #000000;" property="ankStatusCollectionSelect" label="elementName" value="elementID"/>
													</html:select>
												</dd>
											</dl>
										</li>
									</ul>
									<%} %>
									<!-- 20160912 Add by YinDedong for FX注文書対応 End -->
									<!-- / .gesecond-action-area-L --></div>
								<div class="gesecond-action-area-R">
									<span class="notikomiSearch gesecond-button-wrapper"><input class="gesecond-button-type-01 googleEventBtn" type="button" name="search" value="検索"></span>
							 
									<!-- / .gesecond-action-area-R --></div>
									<!-- / .gesecond-search-block-A01 --></div>
									
									<!-- / .gesecond-basic-panel-A02-content-inner --></div>
									<!-- / .gesecond-basic-panel-A02-content --></div>
									<!-- / .gesecond-basic-panel-A02 --></div>
     							</logic:notEqual>
								<logic:equal name="A007Form" property="mode"  value="SPE">
       							</logic:equal>
       							
       							<bean:define id="searchTask" type="java.lang.String" value="/A007.do" />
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
													<html:option value="10">10件</html:option>
													<html:option value="20">20件</html:option>
												</html:select>
												</dd>
											</dl>
											<!-- / .gesecond-select-action-area-A01 --></div>
											<%@ include file="IncludeSearchHeader.jspf"%>
									<!-- / .gesecond-search-result-nav-area-A01 --></div>
				<div class="gesecond-search-result-nav-area-A01">
				<!-- Mod 2013/05/08 Jiangmq 申込照会・契約手続　画面　文言追加 -->
				<!-- MOD 2014/01/22 SUNJIAYANG  契約書待ち→契約確認済の変更 START-->
				<small class="gesecond-normal">申込有効期限は、受付日より1ヶ月です。有効期限を過ぎた場合、またはお取引条件に変更が生じた場合、再度審査をさせていただくことになりますので、ご連絡をお願い</BR>
				します。なお、料率につきましては、ステータスが「契約済」、もしくは、「契約確認済」以外の場合、金利情勢の変動等により変更させていただくことがありますこと、</BR>
				また、お申込者が反社会的勢力であることが判明した場合、お申込みをお断りさせていただくことがありますことを、あらかじめご了承下さい。</small>
                  <div class="gesecond-pagination-aera">
                <!-- MOD 2014/01/22 SUNJIAYANG  契約書待ち→契約確認済の変更 END-->
					<ul class="gesecond-pagination">	
				    <logic:equal name="A007Form" property="csvFlag" value="1">
				    	<span class="historyxin gesecond-button-wrapper gesecond-button-width-142"><input onclick="doSubmit('DWN');" class="gesecond-button" type="button" name="output" value="CSVファイル出力"></span> 
			        </logic:equal>
					</ul>
				<!-- / .gesecond-pagination-aera --></div>
				<!-- / .gesecond-search-result-nav-area-A01 --></div>
				<div id="gesecond-footer-bottom-area2">
					<div id="gesecond-footer-copy-area">
						<p id="gesecond-footer-copy2"><small>承認番号欄に「仮」と表記されているものは、仮承認番号を表します。</small></p><br>
						<%if ("0".equals(SanyoAgent)){ %>
							<p id="gesecond-footer-copy3"><small>一部、申込内容修正・契約書出力機能がご利用頂けない場合がございます。詳細はこちら→</small></p>
							<ul class="gesecond-footer-utility3">
									<li><a href="pdfOutPut.do?fileDir=<%=SystemConstantMessage.getPropertyString("SECOND_DOC")%>&fileName=<%=SystemConstantMessage.getPropertyString("FILE_SECOND_FREQUENTLY")%>" class="gesecond-pdf-link2" target="new">よくあるご質問</a></li>
							</ul>
							<%if ("3".equals(SecondRKbn) || "4".equals(SecondRKbn) || "5".equals(SecondRKbn) || "6".equals(SecondRKbn)){ %>
								<ul class="gesecond-footer-utility2">
									<a href="pdfOutPut.do?fileDir=<%=SystemConstantMessage.getPropertyString("SECOND_DOC")%>&fileName=<%=SystemConstantMessage.getPropertyString("FILE_SECOND_NOTEBOOK")%>" class="gesecond-pdf-link" target="new">申込内容修正・契約書出力機能マニュアル</a>(PDF)
								</ul>
							<% } %>
						<% } %>
					</div>
				</div>
				<logic:iterate id="item" name="SearchCommonForm" property="pageList.pageList">
				<logic:present name="item">
				<bean:define id="knjStatus" name="item" property="knjStatus" type="String"/> 
				<bean:define id="ankRequestYmd" name="item" property="ankRequestYmd" />
				<bean:define name="item" property="seiRiNo" id = "seiRiNo" />
					<div class="gesecond-basic-panel-A01">
						<div class="gesecond-basic-panel-A01-content">
							<div class="gesecond-basic-panel-A01-content-inner">
								<div class="gesecond-action-block-A01">
									<div class="gesecond-action-area">
										<div class="gesecond-toggle-panel">												
											<ul class="gesecond-form-data-list-A01">
												<li class="gesecond-devided3">
													<div class="gesecond-form-layout-block">
														<div class="gesecond-form-column">
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">申込者名</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><strong class="gesecond-strong">
																	<logic:equal name="item" property="knjRequestName" value="">
													                  <bean:write name="item" property="ankRequestNameKana" /> 
												                  	</logic:equal>
																	<logic:notEqual name="item" property="knjRequestName" value="">
													                  <bean:write name="item" property="knjRequestName" />
																	</logic:notEqual></strong></span>
																</dd>
															</dl>
														<!-- / .gesecond-form-column --></div>
													<div class="gesecond-form-column">
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">案件担当者名</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item" property="knjStrTanTo" /></span>
																</dd>
															</dl>
													<!-- / .gesecond-form-column --></div>
													<!-- / .gesecond-form-layout-block --></div>
												</li>
											</ul>
											<ul class="gesecond-form-data-list-A01">
												<li class="gesecond-devided3">
													<div class="gesecond-form-layout-block">
														<div class="gesecond-form-column">
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">ステータス</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item" property="knjStatus" /></span>
																</dd>
															</dl>
														<!-- / .gesecond-form-column --></div>
														<logic:notEqual name="item" property="knjStatus" value="審査中">
															<div class="gesecond-form-column">
																<dl class="gesecond-form-definition-A01">
																	<dt class="gesecond-form-data-title">取組条件</dt>
																	<dd class="gesecond-form-data-contents">
																		<span class="gesecond-form-data"><strong class="gesecond-strong"><bean:write name="item" property="knjBiko" /></strong></span>
																	</dd>
																</dl>
															<!-- / .gesecond-form-column --></div>
														</logic:notEqual>
													<!-- / .gesecond-form-layout-block --></div>
												</li>
											</ul>
											<!-- 20160912 Add by YinDedong for FX注文書対応 Start -->
											<%if ("1".equals(ankOrderFlag)){ %>
											<ul class="gesecond-form-data-list-A01">
												<li class="gesecond-devided3">
													<div class="gesecond-form-layout-block">
														<div class="gesecond-form-column">
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">注文書状況</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data">
																	<logic:equal name="item" property="fxOrderFileStatus" value="">－</logic:equal>
																	<logic:equal name="item" property="fxOrderFileStatus" value="0">－</logic:equal>
																	<logic:equal name="item" property="fxOrderFileStatus" value="1">紙発行</logic:equal>
																	<logic:equal name="item" property="fxOrderFileStatus" value="2">発行待</logic:equal>
																	<logic:equal name="item" property="fxOrderFileStatus" value="3">請処理待</logic:equal>
																	<logic:equal name="item" property="fxOrderFileStatus" value="4">注文請完了</logic:equal>
																	<logic:equal name="item" property="fxOrderFileStatus" value="5">取消</logic:equal>
																	</span>
																</dd>
															</dl>
														<!-- / .gesecond-form-column --></div>
													<!-- / .gesecond-form-layout-block --></div>
												</li>
											</ul>
											<%} %>
											<!-- 20160912 Add by YinDedong for FX注文書対応 End -->
											<ul class="gesecond-form-data-list-A01 gesecond-hide-contents">
												<logic:notEqual name="item" property="knjStatus" value="否決">
													<li class="gesecond-devided3">
												</logic:notEqual>
												<logic:equal name="item" property="knjStatus" value="否決">
													<li>
												</logic:equal>
													<div class="gesecond-form-layout-block">
														<div class="gesecond-form-column">
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">受付日</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item" property="ankRequestYmd" /></span>
																</dd>
															</dl>
														<!-- / .gesecond-form-column --></div>
														<logic:notEqual name="item" property="knjStatus" value="否決">
															<div class="gesecond-form-column">
																	<dl class="gesecond-form-definition-A01">
																		<dt class="gesecond-form-data-title">承認番号</dt>
																		<dd class="gesecond-form-data-contents">
																			<span class="gesecond-form-data"><bean:write name="item" property="ankTyumonNo" /></span>
																		</dd>
																	</dl>
															<!-- / .gesecond-form-column --></div>
														</logic:notEqual>
													<!-- / .gesecond-form-layout-block --></div>
													
												</li>
												<li class="gesecond-devided3">
												<div class="gesecond-form-layout-block">
													<div class="gesecond-form-column">
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">
																	<logic:equal name="item" property="propertyNumNew" value="0">
																		商品名
																	</logic:equal>
																	<logic:notEqual name="item" property="propertyNumNew" value="0">
																		商品名(代表)
																	</logic:notEqual>
																</dt>
																	<dd class="gesecond-form-data-contents">
																		<span class="gesecond-form-data"><bean:write name="item" property="knjShoHin" /></span>
																	</dd>
															</dl>
													<!-- / .gesecond-form-column --></div>
													<div class="gesecond-form-column">
													<dl class="gesecond-form-definition-A01">
														<dt class="gesecond-form-data-title">数量</dt>
														<dd class="gesecond-form-data-contents">
															<span class="gesecond-form-data-C01"><bean:write name="item" property="propertyNum" /></span>
														</dd>
														<logic:notEqual name="item" property="propertyNumNew" value="0">
															<dd class="gesecond-form-data-contents">
																<span class="gesecond-form-data-C02">(他<bean:write name="item" property="propertyNumNew" />商品有り)</span>
															</dd>
														</logic:notEqual>
													</dl>
													<!-- / .gesecond-form-column --></div>
													<!-- / .gesecond-form-layout-block --></div>
												</li>
												<li class="gesecond-devided3">
													<div class="gesecond-form-layout-block">
														<div class="gesecond-form-column">
															<dl class="gesecond-form-definition-A01">
															<logic:equal name="item" property="knjSeido" value="クレジット">
																<dt class="gesecond-form-data-title">物件価格合計</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item" property="numRequestKin" />円</span>
																</dd>
															</logic:equal>
															<logic:notEqual name="item" property="knjSeido" value="クレジット">
																<logic:notEqual name="item" property="monthAmt" value="0">
																	<dt class="gesecond-form-data-title">月額リース料</dt>
																	<dd class="gesecond-form-data-contents">
																		<span class="gesecond-form-data"><bean:write name="item" property="monthAmt" />円</span>
																	</dd>
																</logic:notEqual>
																<logic:equal name="item" property="monthAmt" value="0">
																	<dt class="gesecond-form-data-title">物件価格合計</dt>
																	<dd class="gesecond-form-data-contents">
																		<span class="gesecond-form-data"><bean:write name="item" property="numRequestKin" />円</span>
																	</dd>
																</logic:equal>
															</logic:notEqual>
															</dl>
													<!-- / .gesecond-form-column --></div>
													<div class="gesecond-form-column">
															<dl class="gesecond-form-definition-A01">
															<logic:equal name="item" property="knjSeido" value="クレジット">
																<dt class="gesecond-form-data-title">回数</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item" property="collectTimes" /></span>
																</dd>
															</logic:equal>
															<logic:notEqual name="item" property="knjSeido" value="クレジット">
																<dt class="gesecond-form-data-title">期間</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item" property="collectTimes" />ヶ月</span>
																</dd>
															</logic:notEqual>
															</dl>
												<!-- / .gesecond-form-column --></div>
												<!-- / .gesecond-form-layout-block --></div>
										
												</li>
												<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 Start-->
												<logic:notEqual name="item" property="nouDt" value="">
													<li>
														<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
														<logic:notEqual name="item" property="nouDt" value="">
															<dt class="gesecond-form-data-title">納品予定日</dt>
															<dd class="gesecond-form-data-contents">
																<span class="gesecond-form-data"><bean:write name="item" property="nouDt" /></span>
															</dd>
														</logic:notEqual>
														</dl>
													</li>
												</logic:notEqual>
												<logic:notEqual name="item" property="busCmt" value="">
													<li>
														<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
														<logic:notEqual name="item" property="busCmt" value="">
															<dt class="gesecond-form-data-title">コメント</dt>
															<dd class="gesecond-form-data-contents">
																<span class="gesecond-form-data"><bean:write name="item" property="busCmt" /></span>
															</dd>
														</logic:notEqual>
														</dl>
													</li>
												</logic:notEqual>
												<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 End-->
												
												<li>
													<dl class="gesecond-form-definition-A01">
													<logic:equal name="item" property="knjSeido" value="クレジット">
														<dt class="gesecond-form-data-title">制度</dt>
														<dd class="gesecond-form-data-contents">
															<span class="gesecond-form-data">ビジネスローン</span>
														</dd>
													</logic:equal>
													<logic:notEqual name="item" property="knjSeido" value="クレジット">
														<dt class="gesecond-form-data-title">制度</dt>
														<dd class="gesecond-form-data-contents">
															<span class="gesecond-form-data"><bean:write name="item" property="knjSeido" /></span>
														</dd>
													</logic:notEqual>
													</dl>
												</li>
												<logic:notEqual name="item" property="individualCorporationflg" value="1">
													<li class="gesecond-devided3">
														<div class="gesecond-form-layout-block">
															<div class="gesecond-form-column">
																<dl class="gesecond-form-definition-A01">
																	<dt class="gesecond-form-data-title">郵便番号</dt>
																	<dd class="gesecond-form-data-contents">
																		<span class="gesecond-form-data"><bean:write name="item" property="postal_cd" /></span>
																	</dd>
																</dl>
														<!-- / .gesecond-form-column --></div>
														<div class="gesecond-form-column">
																<dl class="gesecond-form-definition-A01">
																	<dt class="gesecond-form-data-title">電話番号</dt>
																	<dd class="gesecond-form-data-contents">
																		<span class="gesecond-form-data"><bean:write name="item" property="phone_no" /></span>
																	</dd>
																</dl>
													<!-- / .gesecond-form-column --></div>
													<!-- / .gesecond-form-layout-block --></div>
											
													</li>
													<li>
														<dl class="gesecond-form-definition-A01">
															<dt class="gesecond-form-data-title">住所</dt>
															<dd class="gesecond-form-data-contents">
																<span class="gesecond-form-data"><bean:write name="item" property="addressKanji_nm" /></span>
															</dd>
														</dl>
													</li>
												</logic:notEqual>
											</ul>			
								
										<div class="gesecond-toggle-operation-button googleEventBtn-A007-detail"><span>詳しく見る</span></div>
										<!-- / .gesecond-toggle-panel --></div>
										<%if ("1".equals(SanyoAgent)) { %>
										<!-- DEL BY SUNJIAYANG FOR S0140026 社内SECOND向けデジタル契約書出力条件緩和 2013/10/07-->
										<%//  <logic:equal name="A007Form" property="sedA007VO.ankContractOutput" value="1"> %>
											<div class="gesecond-form-footer-B01" style="height:45px;">
												<logic:equal name="item" property="ankContractOutputflg" value="1">
													<span class="gesecond-button-wrapper">
														<!--解約情報を追加 2013/12/14 by JiangHaoRan Start-->
														<input type="button" value="PDFで契約書を出力※" class="gesecond-button-type-b07 notikomixin googleEventBtn-A007-PDF" name="search" onclick="window.location='A031.do?mode=REF&aplNo=<%=seiRiNo%>'">
														<!--解約情報を追加 2013/12/14 by JiangHaoRan End-->
													</span>
												</logic:equal>
												<logic:notEqual name="item" property="ankContractOutputflg" value="1">
													<span class="gesecond-button-wrapper">
														<input type="button" value="PDFで契約書を出力※" class="gesecond-button-type-gray-b07 ">
													</span>
												</logic:notEqual>
											<!-- 20160912 Add by YinDedong for FX注文書対応 Start -->
											<%if ("1".equals(ankOrderFlag)){ %>
												<logic:equal name="item" property="fxOrderFileFlag" value="1">
												<span class="gesecond-button-wrapper" style="margin-left:40px;">
													<input type="button" value="注文書発行" class="gesecond-button-type-b01 googleEventBtn-A007-mosikomi" onclick="window.open('ChumonSyoPdfOutPut.do?mode=FXPDF&aplNo=<%=seiRiNo%>&updFlg=1')">
												</span>
												</logic:equal>
												<logic:notEqual name="item" property="fxOrderFileFlag" value="1">
												<span class="gesecond-button-wrapper" style="margin-left:40px;">
													<input type="button" value="注文書発行" class="gesecond-button-type-gray-b01">
												</span>
												</logic:notEqual>
											<%} %>
											<!-- 20160912 Add by YinDedong for FX注文書対応 End -->
											<!-- / .gesecond-form-footer-B01 --></div>
											<div>
											<!-- 20160912 Mod by YinDedong for FX注文書対応 Start -->
											<%if ("1".equals(ankOrderFlag)){ %>
                                                <!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 												<small style="color:red;padding-left:180px;">※SMFLキャピタル指定の複写式契約書の出力（PDF）</small> -->
												<small style="color:red;padding-left:180px;">※三井住友ファイナンス&リース指定の複写式契約書の出力（PDF）</small>
												<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
											<%}else{ %>
											    <!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 												<small style="color:red;padding-left:330px;">※SMFLキャピタル指定の複写式契約書の出力（PDF）</small> -->
												<small style="color:red;padding-left:330px;">※三井住友ファイナンス&リース指定の複写式契約書の出力（PDF）</small>
												<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
											<%} %>
											<!-- 20160912 Mod by YinDedong for FX注文書対応 End -->
											</div>
										<%// </logic:equal> --> %>
										<% }else if ("0".equals(SanyoAgent)) { %>
										<logic:equal name="A007Form" property="sedA007VO.ankContractOutput" value="1">
											<logic:equal name="item" property="ankUpdateflg" value="0">
												<div class="gesecond-form-footer-B01" style="height:70px;">
													<logic:equal name="item" property="ankContractOutputflg" value="1">
														<logic:equal name="item" property="ankUpdateflg" value="0">
														<!-- Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/10/02 -->
														<small class="gesecond">※法人リース申込かつ保証人様の同意書を未取得のお申込の場合のみ、申込内容（物件・金額等）を変更可能です。</small>
															<div class="gesecond-form-data-footer-left">
															<span class="gesecond-button-wrapper">
																<input class="gesecond-button-type-gray-b01" type="button" value="申込内容修正">
															</span>
															<!-- / .gesecond-form-datafooter-left --></div>
															<div class="gesecond-form-data-footer-right">
																<span class="gesecond-button-wrapper">
																	<!--解約情報を追加 2013/12/14 by JiangHaoRan Start-->
																	<input type="button" value="PDFで契約書を出力※" class="gesecond-button-type-b07 googleEventBtn-A007-PDF" name="search" onclick="window.location='A031.do?mode=REF&aplNo=<%=seiRiNo%>'">
																	<!--解約情報を追加 2013/12/14 by JiangHaoRan End-->
																</span>
															<!-- / .gesecond-form-data-footer-right --></div>
														</logic:equal>
													</logic:equal>
													<logic:equal name="item" property="ankContractOutputflg" value="0">
														<logic:equal name="item" property="ankUpdateflg" value="0">
															<!-- Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/10/02 -->
															<small class="gesecond">※法人リース申込かつ保証人様の同意書を未取得のお申込の場合のみ、申込内容（物件・金額等）を変更可能です。</small>
															<div class="gesecond-form-data-footer-left">
															<span class="gesecond-button-wrapper">
																<input class="gesecond-button-type-gray-b01" type="button" value="申込内容修正">
															</span>
															<!-- / .gesecond-form-datafooter-left --></div>
															<div class="gesecond-form-data-footer-right">
																<span class="gesecond-button-wrapper">
																	<input type="button" value="PDFで契約書を出力※" class="gesecond-button-type-gray-b07 ">
																</span>
															<!-- / .gesecond-form-data-footer-right --></div>
														</logic:equal>
													</logic:equal>
													<!-- 20160912 Add by YinDedong for FX注文書対応 Start -->
													<%if ("1".equals(ankOrderFlag)){ %>
													<div class="gesecond-form-data-footer-right" style="width:300px">
														<logic:equal name="item" property="fxOrderFileFlag" value="1">
														<span class="gesecond-button-wrapper">
															<input type="button" value="注文書発行" style="margin-left:30px" class="gesecond-button-type-b01 googleEventBtn-A007-mosikomi" onclick="window.open('ChumonSyoPdfOutPut.do?mode=FXPDF&aplNo=<%=seiRiNo%>&updFlg=1')">
														</span>
														</logic:equal>
														<logic:notEqual name="item" property="fxOrderFileFlag" value="1">
														<span class="gesecond-button-wrapper">
															<input type="button" value="注文書発行" style="margin-left:30px" class="gesecond-button-type-gray-b01">
														</span>
														</logic:notEqual>
													</div>
													<%} %>
													<!-- 20160912 Add by YinDedong for FX注文書対応 End -->
												<!-- / .gesecond-form-footer-B01 --></div>
											</logic:equal>
											<logic:equal name="item" property="ankUpdateflg" value="1">
												<div class="gesecond-form-footer-B01" style="height:45px;">
													<logic:equal name="item" property="ankContractOutputflg" value="1">
														<logic:equal name="item" property="ankUpdateflg" value="1">
															<div class="gesecond-form-data-footer-left">
																<span class="gesecond-button-wrapper">
																	<input class="gesecond-button-type-b01 notikomixin googleEventBtn-A007-mosikomi" type="button" name="search" value="申込内容修正" onclick="window.location='A031.do?mode=SEL&aplNo=<%=seiRiNo%>&userAgent=<bean:write name="A007Form" property="userAgent"/>'">
																</span>
															<!-- / .gesecond-form-datafooter-left --></div>
															<div class="gesecond-form-data-footer-right">
																<span class="gesecond-button-wrapper">
																	<!--解約情報を追加 2013/12/14 by JiangHaoRan Start-->
																	<input type="button" value="PDFで契約書を出力※" class="gesecond-button-type-b07 notikomixin googleEventBtn-A007-PDF" name="search" onclick="window.location='A031.do?mode=REF&aplNo=<%=seiRiNo%>'">
																	<!--解約情報を追加 2013/12/14 by JiangHaoRan End-->
																</span>
															<!-- / .gesecond-form-data-footer-right --></div>
														</logic:equal>
													</logic:equal>
													<logic:equal name="item" property="ankContractOutputflg" value="0">
														<logic:equal name="item" property="ankUpdateflg" value="1">
															<div class="gesecond-form-data-footer-left">
																<span class="gesecond-button-wrapper">
																	<input class="gesecond-button-type-b01 notikomixin googleEventBtn-A007-mosikomi" type="button" name="search" value="申込内容修正" onclick="window.location='A031.do?mode=SEL&aplNo=<%=seiRiNo%>&userAgent=<bean:write name="A007Form" property="userAgent"/>'">
																</span>
															<!-- / .gesecond-form-datafooter-left --></div>
															<div class="gesecond-form-data-footer-right">
																<span class="gesecond-button-wrapper">
																	<input type="button" value="PDFで契約書を出力※" class="gesecond-button-type-gray-b07 ">
																</span>
															<!-- / .gesecond-form-data-footer-right --></div>
														</logic:equal>
													</logic:equal>
													<!-- 20160912 Add by YinDedong for FX注文書対応 Start -->
													<%if ("1".equals(ankOrderFlag)){ %>
													<div class="gesecond-form-data-footer-right" style="width:300px">
														<logic:equal name="item" property="fxOrderFileFlag" value="1">
														<span class="gesecond-button-wrapper">
															<input type="button" value="注文書発行" style="margin-left:30px" class="gesecond-button-type-b01 googleEventBtn-A007-mosikomi" onclick="window.open('ChumonSyoPdfOutPut.do?mode=FXPDF&aplNo=<%=seiRiNo%>&updFlg=1')">
														</span>
														</logic:equal>
														<logic:notEqual name="item" property="fxOrderFileFlag" value="1">
														<span class="gesecond-button-wrapper">
															<input type="button" value="注文書発行" style="margin-left:30px" class="gesecond-button-type-gray-b01">
														</span>
														</logic:notEqual>
													</div>
													<%} %>
													<!-- 20160912 Add by YinDedong for FX注文書対応 End -->
												<!-- / .gesecond-form-footer-B01 --></div>
											</logic:equal>

											<div>
											<!-- 20160912 Mod by YinDedong for FX注文書対応 Start -->
											<%if ("1".equals(ankOrderFlag)){ %>
											    <!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 												<small style="color:red;padding-left:330px;">※SMFLキャピタル指定の複写式契約書の出力（PDF）</small> -->
												<small style="color:red;padding-left:330px;">※三井住友ファイナンス&リース指定の複写式契約書の出力（PDF）</small>
												<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
											<%}else{ %>
											    <!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 												<small style="color:red;padding-left:510px;">※SMFLキャピタル指定の複写式契約書の出力（PDF）</small> -->
												<small style="color:red;padding-left:510px;">※三井住友ファイナンス&リース指定の複写式契約書の出力（PDF）</small>
												<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
											<%} %>
											<!-- 20160912 Mod by YinDedong for FX注文書対応 End -->
											</div>
										</logic:equal>
										<% } %>
										<!-- / .gesecond-action-area--></div>
										<!-- / .gesecond-action-block-A01 --></div>
								
										<!-- / .gesecond-basic-panel-A01-content-inner --></div>
										<!-- / .gesecond-basic-panel-A01-content --></div>
										<!-- / .gesecond-basic-panel-A01 --></div>
										</logic:present>
									</logic:iterate>
									<div class="gesecond-search-result-nav-area-A01">
									<%@ include file="IncludeSearchFooter.jspf"%>
									<logic:notEqual name="A007Form" property="mode"  value="SPE">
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
								<jsp:include page="IncludeFooterNew.jsp"></jsp:include>
									<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->
							</div>	
				</html:form>
				<script language="JavaScript" src="js/A007.js"></script>
	</body>
</html>

<script language="JavaScript" >
if(document.forms["A007Form"].elements["mode"].value != "SPE"){
	if (document.forms["A007Form"].elements["knjStatus"].value == null || document.forms["A007Form"].elements["knjStatus"].value == "") {
		document.forms["A007Form"].elements["knjStatus"].value = "0";
	}
	if (document.forms["A007Form"].elements["requestMonth"].value == null || document.forms["A007Form"].elements["requestMonth"].value == "") {
		document.forms["A007Form"].elements["requestMonth"].value = "0";
	}
	
	if ($("#selectSearchResults").val() == null || $("#selectSearchResults").val() == "") {
		$("#selectSearchResults").val("10");
	}
}
function doSubmit(flg) {

	document.forms["A007Form"].elements["mode"].value = flg;
	document.forms["A007Form"].submit();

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
	document.forms["A007Form"].elements["userAgent"].value = userAgent;
}
</script>


