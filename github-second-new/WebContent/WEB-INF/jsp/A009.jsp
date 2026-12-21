<%
	 /**
	 *
	 * File Name: A009.jsp (支払予定実績照会(取扱店別)jsp)
	 *　　　　 
	 * Created: 2008/7/22
	 * Original Author: HeHaiQuan(DHC)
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
	 *	1.0		2008/7/22		HeHaiQuan		新規作成
	 *  1.1	2008/08/14			Will		修正
	 *  1.2	2008/09/10	Zheng Chengkun	修正
	 *	2.0		2010/04/08		JiangYun		ITO対応（支払予定実績照会）
	 *	3.0		2010/04/08		WangAi			GEA_SECOND改善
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
			<script language="JavaScript" src="js/A009.js"></script>
			<SCRIPT language=JavaScript src="js/CommonFunction.js"></SCRIPT>
			<SCRIPT language=VbScript src="js/CheckStringData.vbs"></SCRIPT>
			<SCRIPT language=JavaScript src="js/ClientErrorMessage.js"></SCRIPT>
			
		<!-- google analytics tool js-->
		<script src="js/Google_Analytics_GEA3.js"></script>
		<!-- google analytics tool js-->
	
		</head>
		<body id="gesecond-payment-history-detail">
		
			<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
			<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
			<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
			<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
			<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
			<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
			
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
						<div class="gesecond-basic-panel-A03">
							<div class="gesecond-basic-panel-A03-content">
								<div class="gesecond-basic-panel-A03-content-inner">
									<logic:iterate id="item" name="SearchCommonForm" property="listItems2" indexId="indexNum">
										<logic:present name="item">
													<ul class="gesecond-form-data-list-A01 gesecond-form-data-title-113">
														<li class="gesecond-devided2">
															<div class="gesecond-form-layout-block">
																<div class="gesecond-form-column">
																	<dl class="gesecond-form-definition-A01">
																		<dt class="gesecond-form-data-title">入金日</dt>
																		<dd class="gesecond-form-data-contents">
																			<span class="gesecond-form-data"><bean:write name="item" property="ankShihaymd"/></span>
																		</dd>
																	</dl>
																<!-- / .gesecond-form-column --></div>
																<div class="gesecond-form-column">
																	<dl class="gesecond-form-definition-A01">
																		<dt class="gesecond-form-data-title">ステータス</dt>
																		<dd class="gesecond-form-data-contents">
																			<span class="gesecond-form-data">確定</span>
																		</dd>
																	</dl>
																<!-- / .gesecond-form-column --></div>
															<!-- / .gesecond-form-layout-block --></div>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">入金先</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item" property="ankShihacd"/>&nbsp;<bean:write name="item" property="knjStrnamN"/></span>
																</dd>
															</dl>
														</li>
													</ul>
										</logic:present>
									</logic:iterate>
								<!-- / .gesecond-basic-panel-A03-content-inner --></div>
							<!-- / .gesecond-basic-panel-A03-content --></div>
						<!-- / .gesecond-basic-panel-A03 --></div>
						<logic:notEqual name="SearchCommonForm" property="flag" value="0">
							<div class="gesecond-output-area">
								<span class="gesecond-button-wrapper">
									<input type="button" value="ＰＤＦで集計を出力" class="gesecond-button-type-06 googleEventBtn" name="submitGakuDownload" onclick="doSakibetsuPdfoutput()">
								</span>
							<!-- / .gesecond-output-area --></div>
						</logic:notEqual>
					<!-- / .gesecond-division-block --></div>
					<div class="gesecond-division-block">
						<div class="gesecond-division-L">
							<header class="gesecond-heading-lvl02">
								<h2>お振込先</h2>
							</header>
							<%
								List shiharaiSakibetsuList = new ArrayList();
								A009VO shiharaiGakubetsuData = new A009VO();
								Object objList = request.getAttribute("shiharaiSakibetsuList");
								if (objList != null) {
									shiharaiSakibetsuList = (List)objList;
									if (shiharaiSakibetsuList.size() > 0) {
										shiharaiGakubetsuData = (A009VO)shiharaiSakibetsuList.get(0);
									}
								}				
								
								String strNumTegata = "0";
								String strNumSihaKen = "0";
								String strNumFurikomi = shiharaiGakubetsuData.getNumFurikomi()!=null?shiharaiGakubetsuData.getNumFurikomi().trim():"0";
								boolean isDropTegataField     = ("0".equals(strNumTegata));	// 手形欄を非表示にするか
								boolean isDropShiharaikenField= ("0".equals(strNumSihaKen));	// 支払件欄を非表示にするか
								boolean isDropFurikomiField   = ("0".equals(strNumFurikomi));
								int spanNum = 5 ;   // 元は全部で５列 (支払額の ColSpan の値)
								// 表示しない列の分 ColSpan の値を減らす
								if ( isDropFurikomiField    )   spanNum -= 2 ;	// 振り込み手数料も非表示
								if ( isDropTegataField      )   spanNum -- ;
								if ( isDropShiharaikenField )   spanNum -- ;     
							%>
							<div class="gesecond-basic-panel-A04">
								<div class="gesecond-basic-panel-A04-content">
									<div class="gesecond-basic-panel-A04-content-inner">
										<logic:iterate id="item" name="SearchCommonForm" property="listItems2" indexId="indexNum">
											<logic:present name="item">
												<ul class="gesecond-form-data-list-A01 gesecond-form-data-title-113">
													<%
													if ( ! isDropFurikomiField )
													{ 
													%>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">金融機関名</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item" property="knjGinnamN"/></span>
																</dd>
															</dl>
														</li>
													<%
													}
													%>
													<%
													if ( ! isDropFurikomiField )
													{ %>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">支店名</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item" property="knjGinshinamN"/>支店</span>
																</dd>
															</dl>
														</li>
													<%
													}
													%>
													<%
													if ( ! isDropFurikomiField )
													{ %>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">種目</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item" property="ankYoshuname"/></span>
																</dd>
															</dl>
														</li>
													<%
													}
													%>
													<%
													if ( ! isDropFurikomiField )
													{ %>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">口座番号</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item" property="ankKozano"/></span>
																</dd>
															</dl>
														</li>
													<%
													}
													%>
													<%
													if ( ! isDropFurikomiField )
													{ %>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">口座名義人</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item" property="knjKozamnam"/></span>
																</dd>
															</dl>
														</li>
													<%
													} %>
												</ul>
											</logic:present>
										</logic:iterate>
									<!-- / .gesecond-basic-panel-A04-content-inner --></div>
								<!-- / .gesecond-basic-panel-A04-content --></div>
							<!-- / .gesecond-basic-panel-A04 --></div>
						<!-- / .gesecond-division-L --></div>
						<div class="gesecond-division-R">
							<header class="gesecond-heading-lvl02">
								<h2>入金予定額</h2>
							</header>
							<div class="gesecond-basic-panel-A04">
								<div class="gesecond-basic-panel-A04-content">
									<div class="gesecond-basic-panel-A04-content-inner">
										<logic:iterate id="item" name="SearchCommonForm" property="listItems2" indexId="indexNum">
											<logic:present name="item">
												<bean:define id="numStrFutan1" name="item" property="numStrFutan"/>									
												<ul class="gesecond-form-data-list-A01 gesecond-form-data-title-width-auto">
													<%
													if ( ! isDropFurikomiField )
													{ %>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">
																	<%
																	if (!"0".equals(numStrFutan1))
																	{%>
																		入金予定額総額（貴社負担額控除後）①	
																	<%} else { %>	
																		入金予定額総額①
																	<% } %>				
																</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data">
																		<bean:write name="item" property="numFurikomi"/>円
																	</span>
																</dd>
															</dl>
														</li>
													<%
													}
													%>
													<%
													if ( ! isDropFurikomiField )
													{ %>
														<li class="gesecond-with-solid-border-bottom">
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">
																振込手数料②
																</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data">
																		<bean:write name="item" property="numFuteryo"/>円
																	</span>
																</dd>
															</dl>
														</li>
													<%
													}
													%>
													<li class="gesecond-with-solid-border-bottom">
														<dl class="gesecond-form-definition-A01">
															<dt class="gesecond-form-data-title">
															合計（①-②）
															</dt>
															<dd class="gesecond-form-data-contents">
																<span class="gesecond-form-data">
																	<bean:write name="item" property="numTtlkin"/>円
																</span>
															</dd>
														</dl>
													</li>
												</ul>
											</logic:present>
										</logic:iterate>
									<!-- / .gesecond-basic-panel-A04-content-inner --></div>
								<!-- / .gesecond-basic-panel-A04-content --></div>
							<!-- / .gesecond-basic-panel-A04 --></div>
						<!-- / .gesecond-division-R --></div>
						<p class="gesecond-normal-note-A01">&nbsp;&nbsp;※振込手数料は消費税込の金額です。</p>
						<INPUT Type="hidden" Name="inputCommand">
						<INPUT Type="hidden" Name="inputDataIndex">
						<logic:notEqual name="SearchCommonForm" property="flag" value="0">
							<div class="gesecond-output-area">
								<span class="gesecond-button-wrapper">
									<input type="button" value="ＰＤＦで明細を一括出力" class="gesecond-button-type-06 googleEventBtn" style="font-size: 15px; margin-top: 20px;" name="submitGakuDownload" onclick="doMeisiPdfoutput()">
								</span>
							<!-- / .gesecond-output-area --></div>
						</logic:notEqual>
					<!-- / .gesecond-division-block --></div>
					<logic:notEqual name="SearchCommonForm" property="flag" value="0">
						<div class="gesecond-division-block">
							<div class="gesecond-output-test" >
								※お支払のお知らせは対象を選択し「一括出力」ボタンを押下ください。
							</div>
						<!-- / .gesecond-division-block --></div>
					</logic:notEqual>
					<logic:notEqual name="SearchCommonForm" property="flag" value="1">
						<dl width="100%">
							<div class="gesecond-heading-lvl02" style="margin-top: -10px; margin-bottom: 50px;">
								<p class="gesecond-error" style="font-size:87.5%;line-height:1.5;font-weight: bold;">&nbsp;取扱店別の支払予定実績データが見つかりません。</p>
							</div> 
						</dl>
					</logic:notEqual>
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
																<dt class="gesecond-form-data-title">契約件数</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item2" property="numKeicnt"/>件</span>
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
													</ul>
													<ul class="gesecond-form-data-list-A01 gesecond-data-colsby3 gesecond-form-data-title-74">
														<li>
															<dl class="gesecond-form-definition-A01">
																<input class="gesecond-button-type-07 formValidate googleEventBtn" style="width: 143px;" type="button" onclick='doSubmit("Detailed","<bean:write name="item2" property="ankUStoreCd"/>");' value="明細を表示"/>
																<div class="gesecond-button-type-08">
																    <label id="pdfCheckBox<%=indexNum%>" for="omitCheckA009">
																	    <html:multibox name = "A009Form" property="inputPrintCheck" styleClass="gesecond-checkbox" styleId="omitCheckA009"><%=indexNum%></html:multibox>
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