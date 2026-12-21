<%
	 /**
	 *
	 * File Name: ToriatuKayi.jsp (本店集計の支払予定実績照会(取扱店別)jsp)
	 *　　　　 
	 * Created: 2013/6/25
	 * Original Author: SunJiaYang(DHC)
	 *
	 * Classification: GE Confidential
	 * 
	 *　Version      When            Who            Why
	 *-----------------------------------------------------------
	 *	1.0		2013/6/25		SunJiaYang		S0130002　本店集計
	 **/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ page import="jp.co.gesc.second.valueobject.A009VO" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import = "jp.co.gesc.base.constant.SystemConstant" %>


<!DOCTYPE html>
<html lang="ja">
		<html:form action="/A009.do">
		<html:hidden name="A009Form" property="mode" />
		<bean:define id="SearchCommonForm" name="A009Form"/>
		<head>
			<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
			<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 			<title>入金予定実績照会 取扱店別一覧 | SMFLキャピタル SECOND PLUS</title> -->
			<title>入金予定実績照会 取扱店別一覧 | 三井住友ファイナンス＆リース SECOND PLUS</title>
			<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
			<link rel="stylesheet" href="css/base.structure.css">
			<link rel="stylesheet" href="css/A009_base.component.css">
			<link rel="stylesheet" href="css/mod_parts.css">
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
			<script src="js/validation.js"></script>
			<script language="JavaScript" src="js/ToriatuKayi.js"></script>
			<SCRIPT language=JavaScript src="js/CommonFunction.js"></SCRIPT>
			<SCRIPT language=VbScript src="js/CheckStringData.vbs"></SCRIPT>
			<SCRIPT language=JavaScript src="js/ClientErrorMessage.js"></SCRIPT>
			<script language="JavaScript">
			jQuery(function($) {
				$('#gesecond-payment-history-detail #omitCheckToriatukayi').css({'opacity': '0'});
			
				$(".selectAll").click(function () {
					var inputPrintCheck = document.getElementsByName("inputPrintCheck");
					var len = inputPrintCheck.length;
					var countFlg = 0;
					for(i=0;i<len;i++){
						var pdfCheckBoxItem = "#pdfCheckBox"+i;
						if(inputPrintCheck[i].checked){
							countFlg = countFlg+1;
						} else {
							$(pdfCheckBoxItem).trigger("click");
						}
					}
					if(countFlg==len){
						for(i=0;i<len;i++){
							var pdfCheckBoxItem = "#pdfCheckBox"+i;
							$(pdfCheckBoxItem).trigger("click");
						}
					}
				});
			});
			</script>
			
		<!-- google analytics tool js-->
		<script src="js/Google_Analytics_GEA3.js"></script>
		<!-- google analytics tool js-->
		</head>
		<%
			String dateTime = "";
			if(request.getSession().getAttribute("dateTime")!=null && !"".equals(request.getSession().getAttribute("dateTime"))){
				dateTime = request.getSession().getAttribute("dateTime").toString();
			}
		%>
		<body id="gesecond-payment-history-detail">
		<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
		<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
		<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
		<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
		<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
		<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->

			<bean:define id="ALERT" name="ALERT" scope="request" type="String"/>
			<script language="JavaScript" type="text/JavaScript">
				window.onload = function() {
				doCheckBoxSave();
				<% if ((String)request.getAttribute("ALERT") == "A009_ERROR") { %>
					// displayWarnMsg("MSG030");
					alert("選択した支払予定実績の明細情報がありません。PDF帳票出力に失敗しました。");
				<% }%>
				};
			</script>
			<jsp:include page="IncludeHeaderNew.jsp"></jsp:include>
			<!-- [[[ GESECOND-MAIN-AREA ]]] -->
			<div id="gesecond-main-area" class="gesecond-structure">
				<div class="gesecond-structure-content">
					<div id="gesecond-main-area-header">
						<header id="gesecond-heading-lvl01">
							<h1><img src="images/payment_history_store_ttl.png" alt="入金予定実績照会　取扱店別一覧" /></h1>
						</header>
					<!-- </ #gesecond-main-area-header --></div>
					<h2 class="gesecond-normal-note-A01"><bean:write name="ankTblksnymdDateTime"/>時点の入金予定実績です。</h2>
					<div class="gesecond-division-block">
						<div class="gesecond-division-L">
							<header class="gesecond-heading-lvl02">
								<h2>入金予定額</h2>
							</header>
						</div>
						<logic:notEqual name="SearchCommonForm" property="flag" value="0">
							<div class="gesecond-output-area" style="float:right;">
								<div style="height:67px;">
									<span class="gesecond-button-wrapper">
										<input type="button" value="ＰＤＦで集計を出力" class="gesecond-button-type-06 googleEventBtn" name="submitGakuDownload" onclick="doSakibetsuShitenPdfoutput()">
									</span>
								</div>
								<INPUT Type="hidden" Name="inputCommand">
								<INPUT Type="hidden" Name="inputDataIndex">
								<div>
									<span class="gesecond-button-wrapper">
										<input type="button" value="ＰＤＦで明細を一括出力" class="gesecond-button-type-06 googleEventBtn" style="font-size: 15px;margin-top:20px;" name="submitGakuDownload" onclick="doMeisiShitenPdfoutput()">
									</span>
								</div>
								<div style="padding-top:8px;font-size:98%;">
									<div class="gesecond-output-test" >
										※お支払のお知らせは対象を選択し</BR>「一括出力」ボタンを押下ください。
									</div>
								</div>
							<!-- / .gesecond-output-area --></div>
						</logic:notEqual>
						<div class="gesecond-basic-panel-A03">
							<div class="gesecond-basic-panel-A03-content">
								<div class="gesecond-basic-panel-A03-content-inner">
									<logic:iterate id="chileItem" name="SearchCommonForm" property="hontenDatalistItems" indexId="indexNum">
										<logic:present name="chileItem">
											<ul class="gesecond-form-data-list-A01 gesecond-form-data-title-113">
												<li class="gesecond-devided2">
													<div class="gesecond-form-layout-block">
														<div class="gesecond-form-column" style="width:220px;">
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">入金日</dt>
																<dd class="gesecond-form-data-contents" style="width:80px;">
																	<span class="gesecond-form-data"><bean:write name="chileItem" property="ankShihaymd"/></span>
																	<html:hidden name="SearchCommonForm" property="dateTime"></html:hidden>
																</dd>
															</dl>
														<!-- / .gesecond-form-column --></div>
														<div class="gesecond-form-column" style="width:440px;">
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title" style="width:300px;">入金予定額総額（貴社負担額控除後）①</dt>
																<dd class="gesecond-form-data-contents" style="width:90px;">
																	<span class="gesecond-form-data" style=" text-align: right;"><bean:write name="chileItem" property="numFurikomi"/>円</span>
																</dd>
															</dl>
														<!-- / .gesecond-form-column --></div>
													<!-- / .gesecond-form-layout-block --></div>
												</li>
												<li class="gesecond-devided2">
													<div class="gesecond-form-layout-block">
														<div class="gesecond-form-column" style="width:220px;">
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">ステータス</dt>
																<dd class="gesecond-form-data-contents" style="width:80px;">
																	<span class="gesecond-form-data">
																		<logic:equal name="chileItem" property="flag" value="1">
																			確定
																		</logic:equal>
																	</span>
																</dd>
															</dl>
														<!-- / .gesecond-form-column --></div>
														<div class="gesecond-form-column" style="width:440px;">
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title" style="width:300px;">振込手数料②</dt>
																<dd class="gesecond-form-data-contents" style="width:90px;">
																	<span class="gesecond-form-data" style=" text-align: right;"><bean:write name="chileItem" property="numFuteryo"/>円</span>
																</dd>
															</dl>
														<!-- / .gesecond-form-column --></div>
													<!-- / .gesecond-form-layout-block --></div>
												</li>
												<li class="gesecond-devided2">
													<div class="gesecond-form-layout-block" style="padding-left:236px;">
														<div class="gesecond-form-column" style="width:440px;">
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title" style="width:300px;">合計（①-②）</dt>
																<dd class="gesecond-form-data-contents" style="width:90px;">
																	<span class="gesecond-form-data" style=" text-align: right;"><bean:write name="chileItem" property="numTtlkin"/>円</span>
																</dd>
															</dl>
														<!-- / .gesecond-form-column --></div>
													<!-- / .gesecond-form-layout-block --></div>
												</li>
												<li>
													<div class="gesecond-form-layout-block" style="padding-left:236px;">
														<div class="gesecond-form-column" style="width:440px;">
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title" style="width:300px;">他店等への支払予定額総額</dt>
																<dd class="gesecond-form-data-contents" style="width:90px;">
																	<span class="gesecond-form-data" style=" text-align: right;"><bean:write name="chileItem" property="numHShihagak"/>円</span>
																</dd>
															</dl>
														<!-- / .gesecond-form-column --></div>
													<!-- / .gesecond-form-layout-block --></div>
												</li>
											</ul>
										</logic:present>
									</logic:iterate>
								<!-- / .gesecond-basic-panel-A03-content-inner --></div>
							<!-- / .gesecond-basic-panel-A03-content --></div>
						<!-- / .gesecond-basic-panel-A03 --></div>
						
						<div class="gesecond-division-block" style="float:left;">
							<p class="gesecond-normal-note-A01">&nbsp;&nbsp;※振込手数料は消費税込の金額です。</p>
						<!-- / .gesecond-division-block --></div>
					<!-- / .gesecond-division-block --></div>
						<div class="gesecond-search-result-nav-area-A01">
							<div class="gesecond-pagination-aera">
								<ul class="gesecond-pagination" style="padding-left:800px;">	
									<span class="gesecond-button-wrapper gesecond-button-width-142"><input onclick="doCSVSubmit('DWN');" class="gesecond-button googleEventBtn" type="button" name="output" value="CSVファイル出力"></span>
								</ul>
							</div>
						</div>
						<div class="gesecond-search-result-nav-area-A01">
							<div class="gesecond-pagination-aera">
								<ul class="gesecond-pagination" style="padding-left:800px;">	
									<span class="gesecond-button-wrapper gesecond-button-width-142"><input class="gesecond-button selectAll googleEventBtn" type="button" name="selectAll" value="全部選択"></span>
								</ul>
							</div>
						</div>
					<logic:equal name="SearchCommonForm" property="flag" value="1">
						<logic:iterate id="item2" name="SearchCommonForm" property="listItems" indexId="indexNum">
							<logic:present name="item2">
								<bean:define id="numStrFutan2" name="item2" property="numStrFutan"/>				
								<div class="gesecond-division-block">
									<div class="gesecond-basic-panel-A01">
										<div class="gesecond-basic-panel-A01-content">
											<div class="gesecond-basic-panel-A01-content-inner">
												<ul class="gesecond-form-data-list-A01 gesecond-with-dotted-border-bottom gesecond-form-data-title-113">
													<li>
														<dl class="gesecond-form-definition-A01">
															<dt class="gesecond-form-data-title">お取扱店名</dt>
															<dd class="gesecond-form-data-contents">
																<span class="gesecond-form-data"><strong class="gesecond-strong"><bean:write name="item2" property="knjStrnamN"/></strong></span>
															</dd>
														</dl>
													</li>
												</ul>
												<div class="gesecond-data-column-layout">
													<ul class="gesecond-form-data-list-A01 gesecond-data-colsby3 gesecond-form-data-title-113">
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">金融機関名</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item2" property="knjGinnamN"/></span>
																</dd>
															</dl>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">支店名</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item2" property="knjGinshinamN"/>支店</span>
																</dd>
															</dl>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">種目</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data">
																	<logic:equal name="item2" property="ankYoshu" value="futuu">
																		普通
																	</logic:equal>
																	<logic:equal name="item2" property="ankYoshu" value="touza">
																		当座
																	</logic:equal>
																	<logic:notEqual name="item2" property="ankYoshu" value="futuu">
																		<logic:notEqual name="item2" property="ankYoshu" value="touza">
																			
																		</logic:notEqual>
																	</logic:notEqual>
																	</span>
																</dd>
															</dl>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">口座番号</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item2" property="ankKozano"/></span>
																</dd>
															</dl>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">口座名義人</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item2" property="knjKozamnam"/></span>
																</dd>
															</dl>
														</li>
													</ul>
													<ul class="gesecond-form-data-list-A01 gesecond-data-colsby3 gesecond-form-data-title-width-auto">
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">
																	<%if (!"0".equals(numStrFutan2))
																	{%>
																		入金予定額総額（貴社負担額控除後）①	
																	<%} else { %>	
																		入金予定額総額①
																	<% } %>	
																</dt>
																<dd class="gesecond-form-data-contents">
																<span class="gesecond-form-data">
																	<bean:write name="item2" property="numFurikomi"/>円
																</span>
																</dd>
															</dl>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">振込手数料②</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item2" property="numFuteryo"/>円</span>
																</dd>
															</dl>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">合計（①-②）</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item2" property="numShihagak"/>円</span>
																</dd>
															</dl>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">
																	他店等への支払予定額総額
																</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data">
																		<bean:write name="item2" property="numHShihagak"/>円
																	</span>
																</dd>
															</dl>
														</li>
													</ul>
													<ul class="gesecond-form-data-list-A01 gesecond-data-colsby3 gesecond-form-data-title-74">
														<li>
															<dl class="gesecond-form-definition-A01">
																<input class="gesecond-button-type-07 googleEventBtn" style="width: 143px;" type="button" onclick='doSubmit("Detailed","<bean:write name="item2" property="ankUStoreCd"/>","<bean:write name="item2" property="ankKStoreCd"/>");' value="明細を表示"/>
																<div class="gesecond-button-type-08">
																    <label id="pdfCheckBox<%=indexNum%>" for="omitCheckToriatukayi">
																	    <html:multibox name = "A009Form" property="inputPrintCheck" styleClass="gesecond-checkbox" styleId="omitCheckToriatukayi"><%=indexNum%></html:multibox>
																		<span>選択</span>
																    </label>
																</div>
															</dl>
														</li>
													</ul>
												<!-- / .gesecond-data-column-layout --></div>
											<!-- / .gesecond-basic-panel-A01-content-inner --></div>
										<!-- / .gesecond-basic-panel-A01-content --></div>
									<!-- / .gesecond-basic-panel-A01 --></div>
								<!-- / .gesecond-division-block --></div>
							</logic:present>
						</logic:iterate>	
					</logic:equal>
				<!-- /gesecond-structure-content --></div>
			<!-- / #gesecond-main-area .gesecond-structure --></div>
			<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
	
			<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
			<jsp:include page="IncludeFooterNew.jsp"></jsp:include>
		</body>
	</html:form>
</html>