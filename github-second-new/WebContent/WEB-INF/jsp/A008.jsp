<%
/**
*
* File Name: A026.jsp (入金予定実績照会 入金日別一覧)jsp)
*　　　　 
* Created: 2012/8/18
* Original Author: WangYuanShen(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2012/08/08 14:50:05 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.0 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/8/18		WangYuanShen	 新規作成
*	2.0		2013/6/24		SunJiayang		 S0130002 本店集計
**/
%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="jp.co.gesc.second.valueobject.A008VO" %>
<!DOCTYPE html>
<html lang="ja">
	<head>
		<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
		<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 		<title>入金予定実績照会 入金日別一覧 | SMFLキャピタル SECOND PLUS</title> -->
		<title>入金予定実績照会 入金日別一覧 | 三井住友ファイナンス＆リース SECOND PLUS</title>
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
		<script language="JavaScript">
			function doSubmit(flg,dateTime) {
				$("#selectPeriod").removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
				//ボタンを押す
				if(flg == "searchView") {				
					document.forms["A008Form"].elements["mode"].value = flg;
					document.forms["A008Form"].elements["dateTime"].value = dateTime;
					//mod by sunjiayang for S0130002 本店集計　2013/06/24 start
					<%if("1".equals(request.getParameter("hontenFlag"))){%>
						document.forms["A008Form"].action = "A009.do?mode=searchView&hontenFlag=1";
					<%} else {%>
						document.A008Form.action = "A009.do";
					<%}%>
					//mod by sunjiayang for S0130002 本店集計　2013/06/24 end
					loadingWrapper();
					document.forms["A008Form"].submit();
				
					$(window).unload(function(){
					$("#loading").remove();
					});
				} else if (flg == "DATESEL") {
					if (document.getElementById("selectPeriod").value == "0") {
						// $("#selectPeriod").addClass("gesecond-error").parent().append('<p class="gesecond-error">選択してください。</p>');
						return false;
					} else {
						dateTime = document.getElementById("selectPeriod").value;
						document.forms["A008Form"].elements["dateTime"].value = dateTime;
						//mod by sunjiayang for S0130002 本店集計　2013/06/24 start
						<%if("1".equals(request.getParameter("hontenFlag"))){%>
							document.forms["A008Form"].action = "A008.do?mode=DATESEL&hontenFlag=1";
						<%} else {%>
							document.forms["A008Form"].elements["mode"].value = flg;
						<%}%>
						//mod by sunjiayang for S0130002 本店集計　2013/06/24 end
						loadingWrapper();
						document.forms["A008Form"].submit();
					
						$(window).unload(function(){
						$("#loading").remove();
						});
					}
				}
			}
			
		</script>
		
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->
	
	</head>
	<body id="gesecond-payment-history-day">
	
		<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
		<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
		<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
		<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
		<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
		<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
		
		<jsp:include page="IncludeHeaderNew.jsp"></jsp:include>
		<html:form action="/A008.do">
		<bean:define id="SearchCommonForm" name="A008Form"/>
		<html:hidden name="SearchCommonForm" property="mode"/>
		<html:hidden name="SearchCommonForm" property="dateTime"/>
		<INPUT Type="hidden" Name="inputDataIndex">
		<!-- [[[ GESECOND-MAIN-AREA ]]] -->
		<div id="gesecond-main-area" class="gesecond-structure">
			<div class="gesecond-structure-content">
				<div id="gesecond-main-area-header">
					<header id="gesecond-heading-lvl01">
						<h1><img src="images/payment_history_day_ttl.png" alt="入金予定実績照会　入金日別一覧" /></h1>
					</header>
					
					<div class="gesecond-select-action-area-A01">
						<dl class="gesecond-form-definition-A01">
							<dt class="gesecond-form-data-title"><label for="selectPeriod">入金日/入金予定日</label></dt>
							<dd class="gesecond-form-data-contents">
								<html:select property="a008VO.ankShihaymd" size="1" styleClass="gesecond-select gesecond-select-171" styleId="selectPeriod" onchange="javascript:doSubmit('DATESEL','');">
									<html:option value="0">選択して下さい</html:option>
									<logic:equal name="SearchCommonForm" property="messageFlag" value="1">
										<html:optionsCollection name="SearchCommonForm" property="ankShihaymdCollectionSelect" label="ankShihaymd" value="ankShihaymd"/>
									</logic:equal>
									<html:option value="すべて">すべて</html:option>															
								</html:select>
								
							</dd>
						</dl>
					<!-- / .gesecond-select-action-area-A01 --></div>
				<!-- / #gesecond-main-area-header --></div>
				
				<p class="gesecond-normal"><bean:write name="SearchCommonForm" property="ankTblksnymd" /> 時点の入金予定実績です。最新の入金予定実績が表示されています。<br />
				日別の[明細を表示]ボタンを押していただくと、各入金予定額の明細をご確認いただけます。また、PDFで明細を出力することも可能です。</p>
				
				<logic:equal name="SearchCommonForm" property="messageFlag" value="1">
					<%------------- 非表示項目の判定 -----------  --%>
				    <%
						Object objList = request.getAttribute("shiharaiGakubetsuList");
						List shiharaiGakubetsuList = new ArrayList();
					    if (objList!= null) {
					    	shiharaiGakubetsuList = (List)objList;
					    }
					    
						boolean isDropFurikomi	  = true ;
						for ( int idxData = 0  ; idxData < shiharaiGakubetsuList.size(); idxData ++ )
						{
							A008VO shiharaiData = (A008VO)shiharaiGakubetsuList.get(idxData);
							
							if (shiharaiData == null) continue;
							
							String strNumFurikomi = shiharaiData.getNumFurikomi()!=null?shiharaiData.getNumFurikomi():"0";
							
							if ( !"0".equals(strNumFurikomi))  isDropFurikomi	 = false ;
						}
						
						//  非表示項目に応じて、見出しの ColSpan の値を計算する
						int spanNum = 7 ;							//  非表示が無ければ ColSpan="7" となる
						if ( isDropFurikomi    )  spanNum -= 2 ;	// 振込手数料も非表示
					%>
													 
					<bean:define id="searchTask" type="java.lang.String" value="/A008.do" />
					<bean:define id="pageNum" name="SearchCommonForm" property="page" type="String" />
						<logic:present name="SearchCommonForm" property="mode">
							<bean:define id="minPageNum" name="SearchCommonForm" property="minPageNum" type="String" />
							<bean:define id="maxPageNum" name="SearchCommonForm" property="maxPageNum" type="String" /> 
							<div class="gesecond-search-result-nav-area-A01">
								<%@ include file="IncludeSearchHeader.jspf"%>
							<!-- / .gesecond-search-result-nav-area-A01 --></div>
							<small class="gesecond-normal">&nbsp;</small>
							<logic:iterate id="item" name="SearchCommonForm" property="pageList.pageList">
								<logic:present name="item">					
									<div class="gesecond-basic-panel-A01">
										<div class="gesecond-basic-panel-A01-content">
											<div class="gesecond-basic-panel-A01-content-inner">
												<div class="gesecond-action-block-A01">
												
													<div class="gesecond-action-area-L">
														<div class="gesecond-data-division-block">
															<ul class="gesecond-form-data-list-A01 gesecond-data-division-L">
																<li>
																	<dl class="gesecond-form-definition-A01">
																		<dt class="gesecond-form-data-title">入金日</dt>
																		<dd class="gesecond-form-data-contents">
																			<span class="gesecond-form-data"><bean:write name="item" property="ankShihaymd"/></span>
																		</dd>
																	</dl>
																</li>
																
																<li>
																	<dl class="gesecond-form-definition-A01">
																		<dt class="gesecond-form-data-title">ステータス</dt>
																		<dd class="gesecond-form-data-contents">
																			<span class="gesecond-form-data">
																				<logic:equal name="item" property="flag" value="1">
																					確定
																				</logic:equal>
																			</span>
																		</dd>
																	</dl>
																</li>
															
															</ul>
															
															<ul class="gesecond-form-data-list-A01 gesecond-data-division-R">
																<li>
																	<dl class="gesecond-form-definition-A01">
																		<dt class="gesecond-form-data-title">
																			<%
																			//if ( ! isDropFurikomi )
																			//{ %>
																				入金予定額総額（貴社負担額控除後）①				
																			<%
																			//}
																			%>
																		</dt>
																		<dd class="gesecond-form-data-contents">
																			<span class="gesecond-form-data">
																			<%
																			//if ( ! isDropFurikomi )
																			//{ %>
																				<bean:write name="item" property="numFurikomi"/>円
																			<%
																			//}
																			%>
																			</span>
																		</dd>
																	</dl>
																</li>
																
																<li class="gesecond-with-solid-border-bottom">
																	<dl class="gesecond-form-definition-A01">
																		<dt class="gesecond-form-data-title">
																			
																			<%
																			//if ( ! isDropFurikomi )
																			//{ %>
																				振込手数料②
																			<%
																			//} %>
																		</dt>
																		<dd class="gesecond-form-data-contents">
																			<span class="gesecond-form-data">
																			<%
																			//if ( ! isDropFurikomi )
																			//{ %>
																				<bean:write name="item" property="numFuteryo"/>円
																			<%
																			//} %>
																			</span>
																		</dd>
																	</dl>
																</li>
																
																<li class="gesecond-with-solid-border-bottom">
																	<dl class="gesecond-form-definition-A01">
																		<dt class="gesecond-form-data-title">合計（①-②）</dt>
																		<dd class="gesecond-form-data-contents">
																			<span class="gesecond-form-data"><bean:write name="item" property="numTtlkin"/>円</span>
																		</dd>
																	</dl>
																</li>
																
																<li>
																	<dl class="gesecond-form-definition-A01">
																		<dt class="gesecond-form-data-title">他店等への支払予定額総額</dt>
																		<dd class="gesecond-form-data-contents">
																			<span class="gesecond-form-data"><bean:write name="item" property="numHShihagak"/>円</span>
																		</dd>
																	</dl>
																</li>
															</ul>
													
														<!-- / .gesecond-data-division-block --></div>
													<!-- / .gesecond-action-area-L --></div>
													
													<div class="gesecond-action-area-R">
														<span class="gesecond-button-wrapper">
															<input type="button" value="明細を表示" onclick="javascript:doSubmit('searchView','<bean:write name='item' property='ankShihaymd'/>');" class="gesecond-button-type-02 googleEventBtn">
														</span>
													<!-- / .gesecond-action-area-R --></div>
												<!-- / .gesecond-action-block-A01 --></div>
											
											<!-- / .gesecond-basic-panel-A01-content-inner --></div>
										<!-- / .gesecond-basic-panel-A01-content --></div>
									<!-- / .gesecond-basic-panel-A01 --></div>
									<p class="gesecond-normal">※振込手数料は消費税込の金額です。</p>
								</logic:present>
							</logic:iterate>
							<div class="gesecond-search-result-nav-area-A01">
							<%@ include file="IncludeSearchFooter.jspf"%>
							<!-- / .gesecond-search-result-nav-area-A01 --></div>
							</logic:present>
				</logic:equal>
				<logic:notEqual name="SearchCommonForm" property="messageFlag" value="1">
					<p class="gesecond-error" style="font-size:87.5%;line-height:1.5;font-weight: bold;">&nbsp;入金予定実績の情報がありません。</p>
				</logic:notEqual>
			<!-- /gesecond-structure-content --></div>
		<!-- / #gesecond-main-area .gesecond-structure --></div>
		<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
		
		<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
		</html:form>
		<jsp:include page="IncludeFooterNew.jsp"></jsp:include>
	</body>
</html>
<script language="JavaScript">
	window.onload = function() { 
		<%
			if (request.getSession().getAttribute("dateTimeView") != null 
					&& !"".equals((String)request.getSession().getAttribute("dateTimeView"))) {
		%>
				document.getElementById("selectPeriod").value = "<%=request.getSession().getAttribute("dateTimeView")%>";
		<%
				request.getSession().setAttribute("dateTimeView","");
			}
		%>
	}
</script>