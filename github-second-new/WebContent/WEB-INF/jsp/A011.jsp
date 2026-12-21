
<%
	 /**
	 *
	 * File Name: A011.jsp (支払予定実績照会(決済口座変更)jsp)
	 *　　　　 
	 * Created: 2008/7/31
	 * Original Author: HeHaiQuan(DHC)
	 *
	 * Classification: GE Confidential
	 * 
	 *-----------------------------------------------------------
	 * [VSS HISTORY]
	 * Last Check In $Date: 2009/11/30 23:39:39 $
	 * Last Modify $Modtime: $
	 * $Workfile: $
	 * $Revision: 1.3 $
	 * $Author: dhconadmin $
	 *-----------------------------------------------------------
	 *　Version      When            Who            Why
	 *-----------------------------------------------------------
	 *	1.0		2008/7/31		HeHaiQuan		新規作成
	 *	2.0		2010/04/08		JiangYun		ITO対応（支払予定実績照会）
	 *	3.0		2010/04/08		WangAi			GEA_SECOND改善
	 **/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ page import="jp.co.gesc.base.constant.SystemConstantMessage"%>
<!DOCTYPE html>
<html lang="ja">
	<html:form action="/A011.do">
	<bean:define id="a009FormBean" name="A009Form"/>
	<bean:define id="a010FormBean" name="A010Form"/>
	<bean:define id="a011FormBean" name="A011Form"/>
	<html:hidden name="a011FormBean" property="mode"/>
	<head>
		<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
		<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 		<title>入金予定実績照会 決済口座変更 | SMFLキャピタル SECOND PLUS</title> -->
		<title>入金予定実績照会 決済口座変更 | 三井住友ファイナンス＆リース SECOND PLUS</title>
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
		<script language=JavaScript src="js/CommonFunction.js"></script>
		<!--[if lt IE 9]>
		<script src="js/html5.js"></script>
		<![endif]-->
		<script type="text/javascript">
			function doSubmit(flg) {
				if (flg == 'BAK') {
					document.forms["A011Form"].elements["mode"].value = flg;
					loadingWrapper();
					document.forms["A011Form"].submit();
				
					$(window).unload(function(){
					$("#loading").remove();
					});
				}
			}
		</script>
		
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
	
		<jsp:include page="IncludeHeaderNew.jsp"></jsp:include>
	
		<!-- [[[ GESECOND-MAIN-AREA ]]] -->
		<div id="gesecond-main-area" class="gesecond-structure">
			<div class="gesecond-structure-content">
				<div id="gesecond-main-area-header">
					<header id="gesecond-heading-lvl01">
						<h1><img src="images/payment_history_koza_ttl.png" alt="入金予定実績照会　入金日別明細" /></h1>
					</header>
				<!-- / #gesecond-main-area-header --></div>
				<h2 class="gesecond-normal-note-A01"><bean:write name="ankTblksnymdDateTime"/>時点の入金予定実績です。</h2>
		  		<logic:iterate id="item2" name="a010FormBean" property="listItems2" indexId="indexNum">
					<logic:present name="item2">
						<logic:iterate id="item" name="a009FormBean" property="listItems2" indexId="indexNum">
							<logic:present name="item">
								<logic:iterate id="item3" name="a011FormBean" property="listItems" indexId="indexNum" type="jp.co.gesc.second.valueobject.A011VO">
									<logic:present name="item3">
										<div class="gesecond-division-block">
											<div class="gesecond-basic-panel-A03">
												<div class="gesecond-basic-panel-A03-content">
													<div class="gesecond-basic-panel-A03-content-inner">
														<ul class="gesecond-form-data-list-A01 gesecond-form-data-title-113">
															<li class="gesecond-devided2">
																<div class="gesecond-form-layout-block">
																	<div class="gesecond-form-column">
																		<dl class="gesecond-form-definition-A01">
																			<dt class="gesecond-form-data-title">入金日</dt>
																			<dd class="gesecond-form-data-contents"><span class="gesecond-form-data"><bean:write name="item" property="ankShihaymd"/></span></dd>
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
																	<dt class="gesecond-form-data-title">お取扱店</dt>
																	<dd class="gesecond-form-data-contents">
																		<span class="gesecond-form-data"><bean:write name="item2" property="ankUStoreCd"/>&nbsp;<bean:write name="item2" property="knjStrnamN"/></span>
																		<!-- 2017/09/19 add by ShanYi for 大塚商会へ送る支払い明細の件 Start -->
																		<bean:define id="strnamN" name="item2" property="knjStrnamN" type="String"/>
																		<bean:define id="hontenCd" name="item2" property="ankHontenCd" type="String"/>
																		<!-- 2017/09/19 add by ShanYi for 大塚商会へ送る支払い明細の件 End -->
																	</dd>
																</dl>
															</li>
														</ul>
													<!-- / .gesecond-basic-panel-A03-content-inner --></div>
												<!-- / .gesecond-basic-panel-A03-content --></div>
											<!-- / .gesecond-basic-panel-A03 --></div>
										<!-- / .gesecond-division-block --></div>
										<div class="gesecond-division-block">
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
																			<%
																			String otsukaHontenCode = SystemConstantMessage.getPropertyString("OTSUKA_HONTEN_CODE");
																			if(!otsukaHontenCode.equals(hontenCd) || (otsukaHontenCode.equals(hontenCd) && strnamN.endsWith("．"))){
																			%>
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
																		<dt class="gesecond-form-data-title">
																		<logic:equal name="item3" property="seiDo" value="リース">
																			入金予定額（税込）
																		</logic:equal>
																		<logic:notEqual name="item3" property="seiDo" value="リース">
																			入金予定額
																		</logic:notEqual>
																		</dt>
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
															</ul>
														<!-- / .gesecond-data-column-layout --></div>
													<!-- / .gesecond-basic-panel-A01-content-inner --></div>
												<!-- / .gesecond-basic-panel-A01-content --></div>
											<!-- / .gesecond-basic-panel-A01 --></div>
										<!-- / .gesecond-division-block --></div>
						  			</logic:present>
						  		</logic:iterate>
					  		</logic:present>
				  		</logic:iterate>
			  		</logic:present>
			  	</logic:iterate>
			  	<logic:equal name="a011FormBean" property="flag" value="0">
					<dl width="100%">
						<div class="gesecond-heading-lvl02">
							<p class="gesecond-error" style="font-size:87.5%;line-height:1.5;font-weight: bold;">&nbsp;決済口座変更の支払予定実績データが見つかりません。</p>
						</div> 
					</dl>
				</logic:equal>
			  	<logic:equal name="a011FormBean" property="flag" value="1">	
			  		<logic:iterate id="item4" name="a011FormBean" property="listItems2" indexId="indexNum">
						<logic:present name="item4">
							<div class="gesecond-division-block">
								<div class="gesecond-basic-panel-A01">
									<div class="gesecond-basic-panel-A01-content">
										<div class="gesecond-basic-panel-A01-content-inner">
											<div class="gesecond-data-column-layout">
												<ul class="gesecond-form-data-list-A01 gesecond-data-colsby3 gesecond-form-data-title-113">
													<li>
														<dl class="gesecond-form-definition-A01">
															<dt class="gesecond-form-data-title">銀行</dt>
															<dd class="gesecond-form-data-contents">
																<span class="gesecond-form-data"><bean:write name="item4" property="knjGinnamN"/></span>
															</dd>
														</dl>
													</li>
													<li>
														<dl class="gesecond-form-definition-A01">
															<dt class="gesecond-form-data-title">口座番号</dt>
															<dd class="gesecond-form-data-contents">
																<span class="gesecond-form-data"><bean:write name="item4" property="ankKozano"/></span>
															</dd>
														</dl>
													</li>
												</ul>
												<ul class="gesecond-form-data-list-A01 gesecond-data-colsby3 gesecond-form-data-title-113">
													<li>
														<dl class="gesecond-form-definition-A01">
															<dt class="gesecond-form-data-title">支店</dt>
															<dd class="gesecond-form-data-contents">
																<span class="gesecond-form-data"><bean:write name="item4" property="knjGinshinamN"/></span>
															</dd>
														</dl>
													</li>
													<li>
														<dl class="gesecond-form-definition-A01">
															<dt class="gesecond-form-data-title">口座名義人</dt>
															<dd class="gesecond-form-data-contents">
																<span class="gesecond-form-data"><bean:write name="item4" property="knjKozaMNam"/></span>
															</dd>
														</dl>
													</li>
												</ul>
												<ul class="gesecond-form-data-list-A01 gesecond-data-colsby3 gesecond-form-data-title-width-auto">
													<li>
														<dl class="gesecond-form-definition-A01">
															<dt class="gesecond-form-data-title-A01">種目</dt>
															<dd class="gesecond-form-data-contents-A01">
																<span class="gesecond-form-data"><bean:write name="item4" property="ankYoshu"/></span>
															</dd>
														</dl>
													</li>
													<li class="gesecond-with-solid-border-bottom">
														<dl class="gesecond-form-definition-A01">
															<dt class="gesecond-form-data-title">金額</dt>
															<dd class="gesecond-form-data-contents">
																<span class="gesecond-form-data"><bean:write name="item4" property="numShihagak"/>円</span>
															</dd>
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
				<div class="gesecond-form-footer-A01">
					<div class="gesecond-form-footer-center">
						<input type="button" class="googleEventBtn" value="入金日別明細へ" onclick="doSubmit('BAK');"/>
					<!-- / .gesecond-form-footer-center --></div>
				<!-- / .gesecond-form-footer-A01 --></div>
			<!-- /gesecond-structure-content --></div>
		<!-- / #gesecond-main-area .gesecond-structure --></div>
		<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
		
		<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
		<jsp:include page="IncludeFooterNew.jsp"></jsp:include>
	</body>
	</html:form>
</html>