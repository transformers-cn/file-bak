<%
	 /**
	 *
	 * File Name: A010.jsp (支払予定実績照会(明細)jsp)
	 *　　　　 
	 * Created: 2008/7/28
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
	 *	1.0		2008/7/28		HeHaiQuan		新規作成
	 *	2.0		2010/04/08		JiangYun		ITO対応（支払予定実績照会）
	 *	3.0		2010/04/08		WangAi			GEA_SECOND改善
	 *	4.0		2013/07/09		Jiangmq			S0130002　本店集計
	 **/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ page import ="jp.co.gesc.base.constant.SystemConstantMessage"%>
<%@ page import ="jp.co.gesc.base.util.StringUtil" %>
<%@ page import="jp.co.gesc.second.valueobject.A010VO" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>

<!DOCTYPE html>
<html lang="ja">
	<bean:define id="middleDataTable" name="A009Form"/>
	<bean:define id="bottomDataTable" name="A010Form"/>
	<head>
		<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
		<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 		<title>入金予定実績照会 入金日別明細 | SMFLキャピタル SECOND PLUS</title> -->
		<title>入金予定実績照会 入金日別明細 | 三井住友ファイナンス＆リース SECOND PLUS</title>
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
		<!--[if lt IE 9]>
		<script src="js/html5.js"></script>
		<![endif]-->
		<script src="js/validation.js"></script>
		
		<!-- google analytics tool js-->
		<script src="js/Google_Analytics_GEA3.js"></script>
		<!-- google analytics tool js-->
		<!-- 2017/09/19 add by ShanYi for 大塚商会へ送る支払い明細の件 Start -->
		<%
		String otsukaHontenCode = SystemConstantMessage.getPropertyString("OTSUKA_HONTEN_CODE");
		String strnamN ="";
		String hontenCd = "";
		%>
		<!-- 2017/09/19 add by ShanYi for 大塚商会へ送る支払い明細の件 End -->
	</head>
	<body id="gesecond-payment-history-detail">
		<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
		<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
		<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
		<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
		<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
		<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
	
		<jsp:include page="IncludeHeaderNew.jsp"></jsp:include>
	
		<!-- [[[ GESECOND-MAIN-AREA ]]] -->
		<div id="gesecond-main-area" class="gesecond-structure">
			<div class="gesecond-structure-content">
				<div id="gesecond-main-area-header">
					<header id="gesecond-heading-lvl01">
						<h1><img src="images/payment_history_detail_ttl.png" alt="入金予定実績照会　入金日別明細" /></h1>
					</header>
				<!-- / #gesecond-main-area-header --></div>
				<h2 class="gesecond-normal-note-A01"><bean:write name="ankTblksnymdDateTime"/>時点の入金予定実績です。</h2>
				<div class="gesecond-division-block">
					<div class="gesecond-basic-panel-A03">
						<div class="gesecond-basic-panel-A03-content">
							<div class="gesecond-basic-panel-A03-content-inner">
								<logic:iterate id="item2" name="bottomDataTable"property="listItems2" indexId="indexNum">
									<logic:present name="item2">
										<logic:iterate id="item" name="middleDataTable"property="listItems2" indexId="indexNum">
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
													<li>
														<dl class="gesecond-form-definition-A01">
															<dt class="gesecond-form-data-title">お取扱店</dt>
															<dd class="gesecond-form-data-contents">
																<span class="gesecond-form-data"><bean:write name="item2" property="ankUStoreCd"/>&nbsp;<bean:write name="item2" property="knjStrnamN"/></span>
																<!-- 2017/09/19 add by ShanYi for 大塚商会へ送る支払い明細の件 Start -->
																<bean:define id="knjStrnamN" name="item2" property="knjStrnamN" type="String"/>
																<bean:define id="ankHontenCd" name="item2" property="ankHontenCd" type="String"/>
																<% strnamN = knjStrnamN; %>
																<% hontenCd = ankHontenCd; %>
																<!-- 2017/09/19 add by ShanYi for 大塚商会へ送る支払い明細の件 End -->
															</dd>
														</dl>
													</li>
												</ul>
											</logic:present>
										</logic:iterate>
									</logic:present>
								</logic:iterate>
							<!-- / .gesecond-basic-panel-A03-content-inner --></div>
						<!-- / .gesecond-basic-panel-A03-content --></div>
					<!-- / .gesecond-basic-panel-A03 --></div>
					
					<html:form action="/A010.do">
						<div class="gesecond-output-area">
							<span class="gesecond-button-wrapper">
								<input type="button" value="PDFで明細を出力" class="gesecond-button-type-05 googleEventBtn" name="submitGakuDownload" onclick="doMeisiPdfoutput()">
							</span>
						<!-- / .gesecond-output-area --></div>
					</html:form>
					
				<!-- / .gesecond-division-block --></div>
				<div class="gesecond-division-block">
					<div class="gesecond-division-L">
						<header class="gesecond-heading-lvl02">
							<h2>お振込先</h2>
						</header>
						<div class="gesecond-basic-panel-A04">
							<div class="gesecond-basic-panel-A04-content">
								<div class="gesecond-basic-panel-A04-content-inner">
									<ul class="gesecond-form-data-list-A01 gesecond-form-data-title-113">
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
													<span class="gesecond-form-data"><bean:write name="item2" property="ankYoshu"/></span>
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
								<!-- / .gesecond-basic-panel-A04-content-inner --></div>
							<!-- / .gesecond-basic-panel-A04-content --></div>
						<!-- / .gesecond-basic-panel-A04 --></div>
					<!-- / .gesecond-division-L --></div>
					<logic:equal name="bottomDataTable" property="flag" value="1">
						<div class="gesecond-division-R">
							<header class="gesecond-heading-lvl02">
								<h2>入金予定額</h2>
							</header>
							<%		
								Object objList = request.getAttribute("shiharaiMeisaiList");
								List shiharaiMeisaiList =  new ArrayList();
								A010VO sakibetsuView = new A010VO();
								if (objList != null) {
									shiharaiMeisaiList = (List)objList;			
								}
								if (shiharaiMeisaiList.size() > 0) {
									sakibetsuView = (A010VO)shiharaiMeisaiList.get(0);
								}
								String strNumTegata = "0";
								String strNumSihaKen = "0";
								String strNumFurikomi = sakibetsuView.getNumFurikomi()!=null?sakibetsuView.getNumFurikomi().trim():"0";
								boolean isDropTegataField      = ( "0".equals(strNumTegata));	// 手形欄を非表示にするか
								boolean isDropShiharaikenField = ( "0".equals(strNumSihaKen));	// 支払件欄を非表示にするか
								boolean isDropFurikomiField    = (("0".equals(strNumFurikomi)) && ! (isDropTegataField && isDropShiharaikenField) );	// 振込欄を非表示にするか
								int spanNum = 6 ;	// 元は全部で７列 (支払額の ColSpan の値)
								// 表示しない列の分 ColSpan の値を減らす
								if ( isDropFurikomiField	)	spanNum -= 2 ;	// 振り込み手数料も非表示
								if ( isDropTegataField		)	spanNum -- ;
								if ( isDropShiharaikenField )	spanNum -- ;
							%>						
							<div class="gesecond-basic-panel-A04">
								<div class="gesecond-basic-panel-A04-content">
									<div class="gesecond-basic-panel-A04-content-inner">
										<logic:iterate id="item2" name="bottomDataTable" property="listItems2" indexId="indexNum">
											<logic:present name="item2">
											<bean:define id="numStrFutan" name="item2" property="numStrFutan"/>
												<ul class="gesecond-form-data-list-A01 gesecond-form-data-title-width-auto">
													<%
													if ( ! isDropFurikomiField )
													{ %>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">
																<%
																	if (!"0".equals(numStrFutan))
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
																		<bean:write name="item2" property="numFuteryo"/>円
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
																	<bean:write name="item2" property="numTtlkin"/>円
																</span>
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
											</logic:present>
										</logic:iterate>
									<!-- / .gesecond-basic-panel-A04-content-inner --></div>
								<!-- / .gesecond-basic-panel-A04-content --></div>
							<!-- / .gesecond-basic-panel-A04 --></div>
						<!-- / .gesecond-division-R --></div>
						<p class="gesecond-normal">&nbsp;&nbsp;※振込手数料は消費税込の金額です。</p>
					</logic:equal>
				<!-- / .gesecond-division-block --></div>
					<logic:notEqual name="bottomDataTable" property="flag" value="1">
						<dl width="100%">
							<div class="gesecond-heading-lvl02">
								<p class="gesecond-error" style="font-size:87.5%;line-height:1.5;font-weight: bold;">&nbsp;明細の入金日別データが見つかりません。</p>
							</div> 
						</dl>
					</logic:notEqual>
				<logic:equal name="bottomDataTable" property="flag" value="1">
					<% int seiDoView = 0; %>	
					<logic:iterate id="item3" name="bottomDataTable" property="listItems" indexId="indexNum" type = "jp.co.gesc.second.valueobject.A010VO">
						<logic:present name="item3">
							<bean:define id="ankShiHohoho" name="item3" property="ankShiHohoho"/>
							<bean:define id="seiDo" name="item3" property="seiDo"/>
							<%
							if ( "リース".equals(seiDo))
							{ %>	
								<div class="gesecond-division-block">
									<% if (seiDoView == 0) { %>
										<header class="gesecond-heading-lvl02">
											<h2>入金予定額　契約別内訳</h2>
										</header>
									<%  } %>
									<% seiDoView ++; %>
									<div class="gesecond-basic-panel-A01">
										<div class="gesecond-basic-panel-A01-content">
											<div class="gesecond-basic-panel-A01-content-inner">
												<ul class="gesecond-form-data-list-A01 gesecond-with-dotted-border-bottom gesecond-form-data-title-113">
													<li>
														<dl class="gesecond-form-definition-A01">
															<dt class="gesecond-form-data-title">契約者名</dt>
															<dd class="gesecond-form-data-contents">
																<span class="gesecond-form-data"><strong class="gesecond-strong"><bean:write name="item3" property="knjKeinam"/></strong></span>
															</dd>
														</dl>
													</li>
												</ul>
												<div class="gesecond-data-column-layout">
													<ul class="gesecond-form-data-list-A01 gesecond-data-colsby3 gesecond-form-data-title-113">
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">契約番号</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item3" property="ankKeino"/></span>
																</dd>
															</dl>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">月額リース料(税抜)</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item3" property="numGetgak" />円</span>
																</dd>
															</dl>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">契約日</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item3" property="ankKEIYAKYMD"/></span>
																</dd>
															</dl>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">営業部</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item3" property="ankUriEigyocd"/></span>
																</dd>
															</dl>
														</li>
													</ul>
													<ul class="gesecond-form-data-list-A01 gesecond-data-colsby3 gesecond-form-data-title-74">
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">物件</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item3" property="knjHinnam"/></span>
																</dd>
															</dl>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">期間</dt>
																<dd class="gesecond-form-data-contents">
																	<!-- 2017/09/19 MOD by ShanYi for 大塚商会へ送る支払い明細の件 Start -->
																	<!-- SSBGWS大塚商会とりまとめ配下のドット無しストアのみ、支払い明細の回数、期間項目をブランクに表示。 -->
																	<%if(!otsukaHontenCode.equals(hontenCd) || (otsukaHontenCode.equals(hontenCd) && strnamN.endsWith("．"))){ %>
																		<span class="gesecond-form-data"><bean:write name="item3" property="numKeicnt"/>ヶ月</span>
																	<%} %>
																	<!-- 2017/09/19 MOD by ShanYi for 大塚商会へ送る支払い明細の件 End -->
																</dd>
															</dl>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">制度</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item3" property="seiDo"/></span>
																</dd>
															</dl>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">備考</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item3" property="knjBikou"/></span>
																</dd>
															</dl>
														</li>
													</ul>
													<ul class="gesecond-form-data-list-A01 gesecond-data-colsby3 gesecond-form-data-title-width-auto">
														<li class="gesecond-with-solid-border-bottom">
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">入金予定額（税込）</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item3" property="numShihagak"/>円</span>
																</dd>
															</dl>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">他店等への支払予定額（税込）</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item3" property="numHShihagak"/>円</span>
																</dd>
															</dl>
														</li>
														<dd class="gesecond-form-data-contents">
															<span class="gesecond-form-data"><B>
																<%
																	if ("9".equals(ankShiHohoho)) {
																%>
																	<html:link page="/A011.do?mode=" paramId="ankKeino" paramName="item3" paramProperty="ankKeino2" style="color: #cc0000;font-size:90%; text-decoration: underline">
																		(分割)
																	</html:link>				
																<%
																	} else {
																%>
																	&nbsp;
																<%
																	}
																%>
															</B></span>
														</dd>
													</ul>
												<!-- / .gesecond-data-column-layout --></div>
											<!-- / .gesecond-basic-panel-A01-content-inner --></div>
										<!-- / .gesecond-basic-panel-A01-content --></div>
									<!-- / .gesecond-basic-panel-A01 --></div>
								<!-- / .gesecond-division-block --></div>
							<%
							}
							else if ("相殺".equals(seiDo)) {
							 %>
								<div class="gesecond-division-block">
									<% if (seiDoView == 0) { %>
										<header class="gesecond-heading-lvl02">
											<h2>入金予定額　契約別内訳</h2>
										</header>
									<%  } %>
									<% seiDoView ++; %>	
									<div class="gesecond-basic-panel-A01">
										<div class="gesecond-basic-panel-A01-content">
											<div class="gesecond-basic-panel-A01-content-inner">
												<ul class="gesecond-form-data-list-A01 gesecond-with-dotted-border-bottom gesecond-form-data-title-113">
													<li>
														<dl class="gesecond-form-definition-A01">
															<dt class="gesecond-form-data-title">契約者名</dt>
															<dd class="gesecond-form-data-contents">
																<span class="gesecond-form-data"><strong class="gesecond-strong"><bean:write name="item3" property="knjKeinam"/></strong></span>
															</dd>
														</dl>
													</li>
												</ul>
												<div class="gesecond-data-column-layout">
													<ul class="gesecond-form-data-list-A01 gesecond-data-colsby3 gesecond-form-data-title-113">
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">契約番号</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item3" property="ankKeino"/></span>
																</dd>
															</dl>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">契約日</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item3" property="ankKEIYAKYMD"/></span>
																</dd>
															</dl>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">営業部</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item3" property="ankUriEigyocd"/></span>
																</dd>
															</dl>
														</li>
													</ul>
													<ul class="gesecond-form-data-list-A01 gesecond-data-colsby3 gesecond-form-data-title-74">
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">物件</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item3" property="knjHinnam"/></span>
																</dd>
															</dl>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">回数</dt>
																<dd class="gesecond-form-data-contents">
																	<!-- 2017/09/19 MOD by ShanYi for 大塚商会へ送る支払い明細の件 Start -->
																	<!-- SSBGWS大塚商会とりまとめ配下のドット無しストアのみ、支払い明細の回数、期間項目をブランクに表示。 -->
																	<%if(!otsukaHontenCode.equals(hontenCd) || (otsukaHontenCode.equals(hontenCd) && strnamN.endsWith("．"))){ %>
																		<span class="gesecond-form-data"><bean:write name="item3" property="numKeicnt"/></span>
																	<%} %>
																	<!-- 2017/09/19 MOD by ShanYi for 大塚商会へ送る支払い明細の件 End -->
																</dd>
															</dl>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">制度</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item3" property="seiDo"/></span>
																</dd>
															</dl>
														</li>
													</ul>
													<ul class="gesecond-form-data-list-A01 gesecond-data-colsby3 gesecond-form-data-title-width-auto">
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">貴社負担</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item3" property="numStrFutan"/>円</span>
																</dd>
															</dl>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">備考</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item3" property="knjBikou"/></span>
																</dd>
															</dl>
														</li>
														<dd class="gesecond-form-data-contents">
															<span class="gesecond-form-data"><B>
																<%
																	if ("9".equals(ankShiHohoho)) {
																%>
																	<html:link page="/A011.do?mode=" paramId="ankKeino" paramName="item3" paramProperty="ankKeino2" style="color: #cc0000;font-size:90%; text-decoration: underline">
																		(分割)
																	</html:link>				
																<%
																	} else {
																%>
																	&nbsp;
																<%
																	}
																%>
															</B></span>
														</dd>
													</ul>
												<!-- / .gesecond-data-column-layout --></div>
											<!-- / .gesecond-basic-panel-A01-content-inner --></div>
										<!-- / .gesecond-basic-panel-A01-content --></div>
									<!-- / .gesecond-basic-panel-A01 --></div>
								<!-- / .gesecond-division-block --></div>
							<%
							}
							else
							{ %>
								<div class="gesecond-division-block">
									<% if (seiDoView == 0) { %>
										<header class="gesecond-heading-lvl02">
											<h2>入金予定額　契約別内訳</h2>
										</header>
									<%  } %>
									<% seiDoView ++; %>	
									<div class="gesecond-basic-panel-A01">
										<div class="gesecond-basic-panel-A01-content">
											<div class="gesecond-basic-panel-A01-content-inner">
												<ul class="gesecond-form-data-list-A01 gesecond-with-dotted-border-bottom gesecond-form-data-title-113">
													<li>
														<dl class="gesecond-form-definition-A01">
															<dt class="gesecond-form-data-title">契約者名</dt>
															<dd class="gesecond-form-data-contents">
																<span class="gesecond-form-data"><strong class="gesecond-strong"><bean:write name="item3" property="knjKeinam"/></strong></span>
															</dd>
														</dl>
													</li>
												</ul>
												<div class="gesecond-data-column-layout">
													<ul class="gesecond-form-data-list-A01 gesecond-data-colsby3 gesecond-form-data-title-113">
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">契約番号</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item3" property="ankKeino"/></span>
																</dd>
															</dl>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">支払総額</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item3" property="numKEIYAKUKIN"/>円</span>
																</dd>
															</dl>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">契約日</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item3" property="ankKEIYAKYMD"/></span>
																</dd>
															</dl>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">営業部</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item3" property="ankUriEigyocd"/></span>
																</dd>
															</dl>
														</li>
													</ul>
													<ul class="gesecond-form-data-list-A01 gesecond-data-colsby3 gesecond-form-data-title-74">
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">物件</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item3" property="knjHinnam"/></span>
																</dd>
															</dl>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">回数</dt>
																<dd class="gesecond-form-data-contents">
																	<!-- 2017/09/19 MOD by ShanYi for 大塚商会へ送る支払い明細の件 Start -->
																	<!-- SSBGWS大塚商会とりまとめ配下のドット無しストアのみ、支払い明細の回数、期間項目をブランクに表示。 -->
																	<%if(!otsukaHontenCode.equals(hontenCd) || (otsukaHontenCode.equals(hontenCd) && strnamN.endsWith("．"))){ %>
																		<span class="gesecond-form-data"><bean:write name="item3" property="numKeicnt"/></span>
																	<%} %>
																	<!-- 2017/09/19 MOD by ShanYi for 大塚商会へ送る支払い明細の件 End -->
																</dd>
															</dl>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">制度</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item3" property="seiDo"/></span>
																</dd>
															</dl>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">備考</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item3" property="knjBikou"/></span>
																</dd>
															</dl>
														</li>
													</ul>
													<ul class="gesecond-form-data-list-A01 gesecond-data-colsby3 gesecond-form-data-title-width-auto">
														<li class="gesecond-with-solid-border-bottom">
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">入金予定額</dt>
																<dd class="gesecond-form-data-contents">
																	<!-- 2018/03/30 mod by ShanYi for クレジットの場合、差引残高(numSshkZandaka)を支払額(numShihagak)に変更する。 Start -->
																	<%-- <span class="gesecond-form-data"><bean:write name="item3" property="numSshkZandaka"/>円</span> --%>
																	<span class="gesecond-form-data"><bean:write name="item3" property="numShihagak"/>円</span>
																	<!-- 2018/03/30 mod by ShanYi for クレジットの場合、差引残高(numSshkZandaka)を支払額(numShihagak)に変更する。 End -->
																</dd>
															</dl>
														</li>
														<li>
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">他店等への入金予定額</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item3" property="numHShihagak"/>円</span>
																</dd>
															</dl>
														</li>
														<dd class="gesecond-form-data-contents">
															<span class="gesecond-form-data"><B>
																<%
																	if ("9".equals(ankShiHohoho)) {
																%>
																	<html:link page="/A011.do?mode=" paramId="ankKeino" paramName="item3" paramProperty="ankKeino2" style="color: #cc0000;font-size:90%; text-decoration: underline">
																		(分割)
																	</html:link>				
																<%
																	} else {
																%>
																	&nbsp;
																<%
																	}
																%>
															</B></span>
														</dd>
													</ul>
												<!-- / .gesecond-data-column-layout --></div>
											<!-- / .gesecond-basic-panel-A01-content-inner --></div>
										<!-- / .gesecond-basic-panel-A01-content --></div>
									<!-- / .gesecond-basic-panel-A01 --></div>
								<!-- / .gesecond-division-block --></div>
							<%
							}
							%>				
						</logic:present>
					</logic:iterate>
				</logic:equal>	
				<!-- MOD 2013/07/09 Jiangmq S0130002　本店集計 Start -->
				<%
				String strAction = "/A008.do";
				if("1".equals(request.getParameter("hontenFlag"))){
					strAction += "?hontenFlag=1";
				}
				%>
				<html:form action="<%= strAction %>">
				<!-- MOD 2013/07/09 Jiangmq S0130002　本店集計 End -->
					<div class="gesecond-form-footer-A01">
						<div class="gesecond-form-footer-center">
							<input class="formValidate googleEventBtn" type="submit" value="入金日別一覧へ"/>
						<!-- / .gesecond-form-footer-center --></div>
					<!-- / .gesecond-form-footer-A01 --></div>
				</html:form>
			<!-- /gesecond-structure-content --></div>
		<!-- / #gesecond-main-area .gesecond-structure --></div>
		<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->

		<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
		<jsp:include page="IncludeFooterNew.jsp"></jsp:include>
	</body>
	<script language="JavaScript" src="js/A010.js"></script>
</html>
