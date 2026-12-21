<%
/**
*
* File Name: A026.jsp (ＷＥＢ申込(ご担当者情報確認)jsp)
*　　　　 
* Created: 2012/8/1
* Original Author: WangYuanShen(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2012/08/01 22:03:59 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.0 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/8/1		WangYuanShen	 新規作成
*	2.0		2013/1/5		SunJiaYang	   サーバのチェックメッセジー内容表示位置調整
*	3.0		2013/4/11		Jiangmq				 S0130007 審査結果通知メール送信条件をCSMからIFするように 
*   4.0     2016/8/5        LiuChong        AutoComplete
**/
%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ page import="jp.co.gesc.base.constant.SystemConstant,jp.co.gesc.second.valueobject.A026VO01,jp.co.gesc.second.web.form.A026Form"%>
<%@ page import="jp.co.gesc.base.constant.SystemConstantMessage;"%>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@ taglib uri = "/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<%@ taglib uri = "/WEB-INF/autocomplete.tld" prefix="text" %>

<%
	String IS03 = "";
	if (session.getAttribute("IS03") != null) {
		IS03 = (String)session.getAttribute("IS03");
	}
%>
<!DOCTYPE html>
<html lang="ja">
<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 	<title>審査申込 ご担当者様情報確認 | SMFLキャピタル SECOND PLUS</title> -->
	<title>審査申込 ご担当者様情報確認 | 三井住友ファイナンス＆リース SECOND PLUS</title>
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

	<script src="js/A026_validation.js"></script>
	
	<!--[if lt IE 9]>
		<script src="js/html5.js"></script>
	<![endif]-->
	
	<script language="JavaScript" src="js/A026.js"></script>
	<script language=JavaScript src="js/CommonFunction.js"></script>
	<script language=VbScript src="js/CheckStringData.vbs"></script>
	<script language=JavaScript src="js/ClientErrorMessage.js"></script>
	<script language="JavaScript">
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
			document.forms["A026Form"].elements["a026vo01.userAgent"].value = userAgent;
		}
	</script>
	
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->
	<!-- 2016/08/05 add by LiuChong for AutoComplete Start-->
	<style>
		.auto_hidden {
			width: 204px;
			border-top: 1px solid #333;
			border-bottom: 1px solid #333;
			border-left: 1px solid #333;
			border-right: 1px solid #333;
			position: absolute;
			display: none;
		}
		
		.auto_show {
			width: 204px;
			border-top: 1px solid #333;
			border-bottom: 1px solid #333;
			border-left: 1px solid #333;
			border-right: 1px solid #333;
			position: absolute;
			z-index: 9999;
			display: block;
			OVERFLOW-Y: auto; OVERFLOW-X:hidden;
		}
		
		.auto_onmouseover {
			color: #ffffff;
			background-color: highlight;
			width: 100%;
			height: 22px;
			vertical-align: middle;
			word-break:keep-all;
			white-space:nowrap;
			overflow:hidden;
			text-overflow:ellipsis;
		}
		
		.auto_onmouseout {
			color: #000000;
			width: 100%;
			background-color: #ffffff;
			height: 22px;
			vertical-align: middle;
			word-break:keep-all;
			white-space:nowrap;
			overflow:hidden;
			text-overflow:ellipsis;
		}
	</style>
	<!-- 2016/08/05 add by LiuChong for AutoComplete End-->
</head>
<body id="web-application-01" onload="initUserAgent()">

	<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
	<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
	<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
	<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
	<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>">
	<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->

	<jsp:include page="IncludeHeaderNew.jsp"></jsp:include>
	<!-- [[[ GESECOND-MAIN-AREA ]]] -->
		<div id="gesecond-main-area" class="gesecond-structure">
			<div class="gesecond-structure-content">
				<html:form action="/A026.do?mode=NEX">
					<bean:define id="CommonForm" name="A026Form"/>
					<html:hidden name="CommonForm" property="a026vo01.userId"/>
					<html:hidden name="CommonForm" property="a026vo01.userName"/>
					<html:hidden name="CommonForm" property="a026vo01.storeCode"/>
					<html:hidden name="CommonForm" property="a026vo01.storeName"/>
					<html:hidden name="CommonForm" property="a026vo01.userMail"/>
					<html:hidden name="CommonForm" property="a026vo01.userMail2"/>
					<html:hidden name="CommonForm" property="a026vo01.userMailInit"/>
					<html:hidden name="CommonForm" property="a026vo01.userMail2Init"/>
					<html:hidden name="CommonForm" property="a026vo01.storeUserId"/>
					
					<html:hidden name="CommonForm" property="a026vo01.canPress"/>
					<html:hidden name="CommonForm" property="a026vo01.canUseMdfy"/>
					<html:hidden name="CommonForm" property="a026vo01.canUseShiharai"/>
					<html:hidden name="CommonForm" property="a026vo01.canUseMousikomi"/>
					<html:hidden name="CommonForm" property="a026vo01.canUseWebMousikomi"/>
					<html:hidden name="CommonForm" property="a026vo01.webRequest"/>
					<html:hidden name="CommonForm" property="a026vo01.ankUkehou"/>
					<html:hidden name="CommonForm" property="a026vo01.resetFlag"/>
					<html:hidden name="CommonForm" property="a026vo01.ankJudgeResultNotice"/>
					<html:hidden name="CommonForm" property="a026vo01.ankJudgeResultNotice2"/>
					<html:hidden name="CommonForm" property="a026vo01.ankContractOutputFlg"/>
					<html:hidden name="CommonForm" property="mode"/>
					<html:hidden name="CommonForm" property="sinkiFlg"/>
					<html:hidden name="CommonForm" property="autoComName"/>
					<html:hidden name="CommonForm" property="autoComNameMail"/>
					<html:hidden name="CommonForm" property="ankacars"/>

					<html:hidden name="CommonForm" property="a027vo01.kokno"/>
					<html:hidden name="CommonForm" property="a027vo01.citationFlg"/>
					<html:hidden name="CommonForm" property="a027vo01.shikucd"/>
					<html:hidden name="CommonForm" property="a027vo01.shiHonKinDisp"/>
					<html:hidden name="CommonForm" property="a027vo01.isPopWIn"/>
					<html:hidden name="CommonForm" property="a027vo01.acc_cd"/>	
					<html:hidden name="CommonForm" property="a027vo01.sumCd"/>
					<html:hidden name="CommonForm" property="a027vo01.isAlertNoFind"/>
					<html:hidden name="CommonForm" property="a027vo01.hojinHidden"/>		
					<html:hidden name="CommonForm" property="a027vo01.zipNo"/>
					<html:hidden name="CommonForm" property="a027vo01.syoZaiTiiSitaNa"/>
					<html:hidden name="CommonForm" property="a027vo01.ankKeiTelNoForTDB"/>
					<html:hidden name="CommonForm" property="a027vo01.keiJuSho_N"/>
					<html:hidden name="CommonForm" property="a027vo01.applicantNo"/>																																																										
					
					<html:hidden name="CommonForm" property="a027vo01.typeSelect"/>
					<html:hidden name="CommonForm" property="a027vo01.stateSelect"/>
					<html:hidden name="CommonForm" property="a027vo01.ankwebmouniu"/>
					<html:hidden name="CommonForm" property="a027vo01.hojinName"/>
					<html:hidden name="CommonForm" property="a027vo01.tdbcd"/>
					<html:hidden name="CommonForm" property="a027vo01.tdbcdHidden"/>
					<html:hidden name="CommonForm" property="a027vo01.hojin"/>
					<html:hidden name="CommonForm" property="a027vo01.denwa1"/>
					<html:hidden name="CommonForm" property="a027vo01.denwa2"/>
					<html:hidden name="CommonForm" property="a027vo01.denwa3"/>
					<html:hidden name="CommonForm" property="a027vo01.hiKoKbn"/>
					<html:hidden name="CommonForm" property="a027vo01.hiKoKbnHidden"/>															
					<html:hidden name="CommonForm" property="a027vo01.hoKoZgKbn"/>					
					<html:hidden name="CommonForm" property="a027vo01.hoKoZgKbnHidden"/>
					<html:hidden name="CommonForm" property="a027vo01.keiNam_N"/>
					<html:hidden name="CommonForm" property="a027vo01.keiNam"/>										
					<html:hidden name="CommonForm" property="a027vo01.keiTelNo1"/>
					<html:hidden name="CommonForm" property="a027vo01.keiTelNo2"/>
					<html:hidden name="CommonForm" property="a027vo01.keiTelNo3"/>
					<html:hidden name="CommonForm" property="a027vo01.zipNo1"/>
					<html:hidden name="CommonForm" property="a027vo01.zipNo2"/>
					<html:hidden name="CommonForm" property="a027vo01.keiJuSho_N1"/>
					<html:hidden name="CommonForm" property="a027vo01.keiJuSho_N2"/>
					<html:hidden name="CommonForm" property="a027vo01.keiJuSho_N3"/>															
					<html:hidden name="CommonForm" property="a027vo01.keiJuSho1"/>
					<html:hidden name="CommonForm" property="a027vo01.keiJuSho2"/>
					<html:hidden name="CommonForm" property="a027vo01.keiJuSho3"/>
					<html:hidden name="CommonForm" property="a027vo01.inputMoney"/>
					<!-- ADD BY Shanyi FOR AMLプロセス 20170217 START -->
					<html:hidden name="CommonForm" property="a027vo01.corporateNumber"/>
					<html:hidden name="CommonForm" property="a027vo01.dunsNo"/>
					<html:hidden name="CommonForm" property="a027vo01.hiKoKbnHiddenS"/>
					<html:hidden name="CommonForm" property="a027vo01.isInputTelFromTSRSearch"/>
					<html:hidden name="CommonForm" property="a027vo01.hojinNameSearch"/>
					<html:hidden name="CommonForm" property="a027vo01.knjtkk1"/>
					<html:hidden name="CommonForm" property="a027vo01.denwa1Search"/>
					<html:hidden name="CommonForm" property="a027vo01.denwa2Search"/>
					<html:hidden name="CommonForm" property="a027vo01.denwa3Search"/>
					<!-- ADD BY Shanyi FOR AMLプロセス 20170217 END -->
					<html:hidden name="CommonForm" property="a026vo01.userAgent"/>
					<script type="text/javascript">
					<!--
					document.forms["A026Form"].elements["ankacars"].value = "<%= (String) request.getSession().getAttribute("ankAcars")%>";
					document.forms["A026Form"].elements["autoComName"].value = "<%= (String) request.getSession().getAttribute("autoComName")%>";
					document.forms["A026Form"].elements["autoComNameMail"].value = "<%= (String) request.getSession().getAttribute("autoComNameMail")%>";
					-->
					</script>
					<%
						String ankJudgeResultNotice = "";
						String ankJudgeResultNotice2 = "";
						A026Form a026From = (A026Form)CommonForm;
						A026VO01 a026 = a026From.getA026vo01();
						if (a026.getAnkJudgeResultNotice() != null && !"".equals(a026.getAnkJudgeResultNotice())) {
							ankJudgeResultNotice = a026.getAnkJudgeResultNotice();
						}
						if (a026.getAnkJudgeResultNotice2() != null && !"".equals(a026.getAnkJudgeResultNotice2())) {
							ankJudgeResultNotice2 = a026.getAnkJudgeResultNotice2();
						}
						a026From.setAnkacars((String)request.getSession().getAttribute("ankAcars"));
						a026From.setAutoComName((String)request.getSession().getAttribute("autoComName"));
						a026From.setAutoComNameMail((String)request.getSession().getAttribute("autoComNameMail"));
					%>
					<div id="gesecond-main-area-header">
						<header id="gesecond-heading-lvl01">
							<h1><img src="images/h1_ttl_01.png" alt="審査申込" /></h1>
						</header>
					<!-- / #gesecond-main-area-header --></div>
					
					<div class="gesecond-flow-info-area">
						<ol class="gesecond-flow-info-list">
							<li class="gesecond-current-flow">
								<dl class="gesecond-flow-definition-list">
									<dt>ご担当者様情報確認</dt>
									<dd>ご担当者様の基本情報を確認・入力してください。</dd>
								</dl>
							</li>
							
							<li>
								<dl class="gesecond-flow-definition-list">
									<dt>企業情報入力</dt>
									<dd>申込されるお客様の企業情報を入力してください。</dd>
								</dl>
							</li>
							
							<li>
								<dl class="gesecond-flow-definition-list">
									<dt>物件情報入力</dt>
									<dd>申込される物件の情報を入力してください。</dd>
								</dl>
							</li>
							
							<li>
								<dl class="gesecond-flow-definition-list">
									<dt>入力内容確認</dt>
									<dd>申込内容をご確認ください。</dd>
								</dl>
							</li>
							
							<li>
								<dl class="gesecond-flow-definition-list">
									<dt>申込完了</dt>
									<dd>
										<!-- //MOD 2013/4/11 Jiangmq 審査結果メール通知可能フラグ（1:可/"",0:不可） -->
										<label id="showKanryoInfo" style="display:<%=(!"1".equals(ankJudgeResultNotice2))?("1".equals(ankJudgeResultNotice)?"":"none"):("1".equals(ankJudgeResultNotice2)?"":"none")%>">受付通知・審査結果連絡票の送信通知がメールで届きます。</label>
										<logic:equal name="CommonForm" property="a026vo01.ankContractOutputFlg" value="1">
											契約書のPDFダウンロードも可能です。
										</logic:equal>
									</dd>
								</dl>
							</li>
						</ol>
					<!-- / .flow-info-area --></div>
					
					
					<header class="gesecond-heading-lvl02">
						<h2>案件を実際にご担当される方のお名前を入力してください。</h2>
						<logic:equal name="CommonForm" property="sinkiFlg" value="1">
							<h2 style="background: url('images/square_icon_red.png') no-repeat scroll left 0.35em transparent;
							    font-size: 87.5%;
							    font-weight: normal;
							    line-height: 1.5;
							    margin: 2px 0 -2px 5px;
							    padding: 0 0 0 11px;">
								<font color="red">お客様情報は次画面で引用されています。ご担当者を入力して次画面へ進んでください。</font>
							</h2>
						</logic:equal>
					</header>
					<jsp:include page="showErrorMessage.jsp"></jsp:include>
					<!-- WEB申込の場合 -->
					<logic:equal name="CommonForm" property="a026vo01.ankUkehou" value="<%=SystemConstant.ANKUKEHOU_WEB %>">
						<div class="gesecond-basic-panel-A01">
							<div class="gesecond-basic-panel-A01-content">
								<div class="gesecond-basic-panel-A01-content-inner">					
									<ul class="gesecond-form-data-list-A01" style="overflow: visible;">
										<li>
											<div class="gesecond-form-layout-block">
												<div class="gesecond-form-column">
													<dl class="gesecond-form-definition-A01">
														<dt class="gesecond-form-data-title">アカウント名</dt>
														<dd class="gesecond-form-data-contents gesecond-width-300">
															<span class="gesecond-form-data"><bean:write name="CommonForm" property="a026vo01.userName"/></span>
														</dd>
													</dl>
												<!-- / .gesecond-form-column --></div>
												<div class="gesecond-form-column gesecond-float-right">
													<dl class="gesecond-form-definition-A01">
														<dt class="gesecond-form-data-title">案件担当者名</dt>
														<dd class="gesecond-form-data-contents">
															<!-- 2016/08/05 add by LiuChong for AutoComplete Start -->
															<logic:equal name="CommonForm" property="ankacars" value="1">
																<text:text name="CommonForm" property="a026vo01.storeUserName" maxlength="12" styleId="personnelSearchVal" onblur="changValueNameMail(this.value);" onfocus="autoComplete.start(event)" onkeyup="autoComplete.start(event)" autocomplete="off" styleClass="gesecond-ime-mode-on gesecond-text gesecond-input-131 validate chkzenkaku chkzenkaku"/>
																<div class="auto_hidden" id="auto"></div>
																<div style="position:absolute;display:none" id="autoClose">
																	<img src="images/close.png" height="17px" width="17px" onclick="document.getElementById('auto').className='auto_hidden';document.getElementById('autoClose').style.display='none'"/>
																</div>
																<span class="gesecond-button-wrapper gesecond-button-width-122">
																	<input class="gesecond-button personnelSearch googleEventBtn" type="button" value="検索" >
																</span>
															</logic:equal>
															<logic:notEqual name="CommonForm" property="ankacars" value="1">
															<!-- 2016/08/05 add by LiuChong for AutoComplete End -->
																<html:text name="CommonForm" property="a026vo01.storeUserName" maxlength="12" styleId="personnelSearchVal" styleClass="gesecond-ime-mode-on gesecond-text gesecond-input-193 validate chkzenkaku chkzenkaku"/>
																<!-- 2016/08/05 add by LiuChong for AutoComplete Start -->
																<script language="JavaScript">
																	$(document).ready(function(){
																		if(navigator.userAgent.indexOf("MSIE 8.0")>0 || navigator.userAgent.indexOf("MSIE 9.0")>0){
																			ChangeColor();
																			ChangToHolder();
																			$("#personnelSearchVal").focusin(function() {
																				if($(this).val() == "氏名（フルネーム）"){
																					$(this).val("");
																					ChangeColor();
																				}
																			});
																			
																			$("#personnelSearchVal").focusout(function() {
																				if($(this).val() == ""){
																					ChangToHolder();
																				}
																			});
																		} else {
																			$("#personnelSearchVal").attr('placeholder', '氏名（フルネーム）');
																		}
																	});
																	
																	function ChangeColor(){
																		if($("#personnelSearchVal").val() != "氏名（フルネーム）"){
																			$("#personnelSearchVal").attr("style","color:black");
																		} else {
																			$("#personnelSearchVal").attr("style","color:#b2b2b2");
																		}
																	}
																	
																	function ChangToHolder(){
																		if($("#personnelSearchVal").val() == ""){
																			$("#personnelSearchVal").val("氏名（フルネーム）");
																			$("#personnelSearchVal").attr("style","color:#b2b2b2");
																		}
																	}
																</script>
																<!-- 2016/08/05 add by LiuChong for AutoComplete End -->
																<span class="gesecond-button-wrapper gesecond-button-width-142">
																	<input class="gesecond-button personnelSearch googleEventBtn" type="button" value="検索" >
																</span>
															</logic:notEqual>
															<logic:notEmpty name="errorsEIGYOUSERNAME">
																<logic:iterate id="errorEIGYOUSERNAME" name="errorsEIGYOUSERNAME">
																	<p class="gesecond-error"><bean:write name="errorEIGYOUSERNAME"/></p>
																</logic:iterate>
															</logic:notEmpty>
														</dd>
													</dl>
												<!-- / .gesecond-form-column --></div>
											<!-- / .gesecond-layout-block --></div>
										</li>
										
										<li>
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">メールアドレス</dt>
												<dd class="gesecond-form-data-contents" id='userMail'>
													<div class="gesecond-form-layout-block">
														<div class="gesecond-form-column" style="min-width: 180px">
															<span class="gesecond-form-data" id="userMailSpan"><bean:write name="CommonForm" property="a026vo01.userMail"/></span>
														<!-- / .gesecond-form-column --></div>	
															<div class="gesecond-form-column">
																<!-- //MOD 2013/4/11 Jiangmq 審査結果メール通知可能フラグ（1:可/"",0:不可） -->
																<small class="gesecond-form-note-A003" style="display:<%=(!"1".equals(ankJudgeResultNotice2))?("1".equals(ankJudgeResultNotice)?"none":""):("1".equals(ankJudgeResultNotice2)?"none":"")%>">
																	※お申込確認メールをこちらにお送りいたします。
																</small>
															<!-- / .gesecond-form-column --></div>	
															<div class="gesecond-form-column">
																<!-- //MOD 2013/4/11 Jiangmq 審査結果メール通知可能フラグ（1:可/"",0:不可） -->
																<small class="gesecond-form-note-A03" style="display:<%=(!"1".equals(ankJudgeResultNotice2))?("1".equals(ankJudgeResultNotice)?"":"none"):("1".equals(ankJudgeResultNotice2)?"":"none")%>">
																	※お申込み確認及び審査結果メールをこちらにお送りいたします。
																</small>
															<!-- / .gesecond-form-column --></div>
													<!-- / .gesecond-layout-block --></div>
												</dd>
												
												<dd class="gesecond-form-data-contents gesecond-with-border-top" id='userMail2'>
													<div class="gesecond-form-layout-block">
														<div class="gesecond-form-column" style="width: 180px">
															<span class="gesecond-form-data" id="userMail2Span"><bean:write name="CommonForm" property="a026vo01.userMail2"/></span>
														<!-- / .gesecond-form-column --></div>	
															<div class="gesecond-form-column">
																<!-- //MOD 2013/4/11 Jiangmq 審査結果メール通知可能フラグ（1:可/"",0:不可） -->
																<small class="gesecond-form-note-A003" style="display:<%=(!"1".equals(ankJudgeResultNotice2))?("1".equals(ankJudgeResultNotice)?"none":""):("1".equals(ankJudgeResultNotice2)?"none":"")%>">
																	※お申込確認メールをこちらにお送りいたします。
																</small>
															<!-- / .gesecond-form-column --></div>
															<div class="gesecond-form-column">
																<!-- //MOD 2013/4/11 Jiangmq 審査結果メール通知可能フラグ（1:可/"",0:不可） -->
																<small class="gesecond-form-note-A03" style="display:<%=(!"1".equals(ankJudgeResultNotice2))?("1".equals(ankJudgeResultNotice)?"":"none"):("1".equals(ankJudgeResultNotice2)?"":"none")%>">
																	※お申込み確認及び審査結果メールをこちらにお送りいたします。
																</small>
															<!-- / .gesecond-form-column --></div>
													<!-- / .gesecond-layout-block --></div>
												</dd>
											</dl>
										</li>
									</ul>
								<!-- / .gesecond-basic-panel-A01-content-inner --></div>
							<!-- / .gesecond-basic-panel-A01-content --></div>
						<!-- / .gesecond-basic-panel-A01 --></div>
						<html:hidden name="CommonForm" property="a026vo01.ukeYear" />
						<html:hidden name="CommonForm" property="a026vo01.ukeMonth" />
						<html:hidden name="CommonForm" property="a026vo01.ukeDay"  />
						<html:hidden name="CommonForm" property="a026vo01.ukeHour" />
						<html:hidden name="CommonForm" property="a026vo01.ukeMinute" />	
					</logic:equal>
					<logic:notEqual name="CommonForm" property="a026vo01.ankUkehou" value="<%=SystemConstant.ANKUKEHOU_WEB %>">
						<div class="gesecond-basic-panel-A01">
							<div class="gesecond-basic-panel-A01-content">
								<div class="gesecond-basic-panel-A01-content-inner">
								
									<ul class="gesecond-form-data-list-A01" style="overflow: visible;">
										<li>
											<div class="gesecond-form-layout-block">
												<div class="gesecond-form-column">
													<dl class="gesecond-form-definition-A01">
														<dt class="gesecond-form-data-title">弊社担当者</dt>
														<dd class="gesecond-form-data-contents gesecond-width-300">
															<span class="gesecond-form-data"><bean:write name="CommonForm" property="a026vo01.userName"/></span>
														</dd>
													</dl>
												<!-- / .gesecond-form-column --></div>
												<div class="gesecond-form-column gesecond-float-right">
													<dl class="gesecond-form-definition-A01">
														<dt class="gesecond-form-data-title">お取扱店担当者</dt>
														<dd class="gesecond-form-data-contents">
															<text:text name="CommonForm" property="a026vo01.storeUserName" maxlength="12" styleId="personnelSearchVal" onfocus="autoComplete.start(event)" onkeyup="autoComplete.start(event)" autocomplete="off" styleClass="gesecond-ime-mode-on gesecond-text gesecond-input-193 validate chkzenkaku chkzenkaku"/>
															<div class="auto_hidden" id="auto"></div>
															<div style="position:absolute;display:none" id="autoClose">
																<img src="images/close.png" height="17px" width="17px" onclick="document.getElementById('auto').className='auto_hidden';document.getElementById('autoClose').style.display='none'"/>
															</div>
															<logic:notEmpty name="errorsTORIASUKAIUSERNAME">
																<logic:iterate id="errorTORIASUKAIUSERNAME" name="errorsTORIASUKAIUSERNAME">
																	<p class="gesecond-error"><bean:write name="errorTORIASUKAIUSERNAME"/></p>
																</logic:iterate>
															</logic:notEmpty>
															<dd class="gesecond-form-data-contents gesecond-width-100">
															<span class="gesecond-form-data">&nbsp;</span>
														</dd>
													</dl>
												<!-- / .gesecond-form-column --></div>
											<!-- / .gesecond-layout-block --></div>
										</li>
											
										<li>
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">受付方法</dt>
												<dd class="gesecond-form-data-contents">
													<div class="gesecond-radio-group">
														<div class="gesecond-ui-corner-left">
														    <html:radio name="CommonForm" property="ankUkehou" onclick="setUkehou();" value="<%=SystemConstant.ANKUKEHOU_TEL%>" styleId="stateSelect_7" styleClass="gesecond-radio">
																<label id="gesecond-checked-radio1" for="stateSelect_7">
																	<span class="gesecond-outer"><span class="gesecond-inner"><%=SystemConstant.ANKUKEHOU_NAME_TEL%></span></span>
																</label>
															</html:radio>
														<!-- / .gesecond-ui-corner-left --></div>
														<div class="gesecond-ui-corner-center">
															<html:radio name="CommonForm" property="ankUkehou" onclick="setUkehou();" value="<%=SystemConstant.ANKUKEHOU_MAIL%>" styleId="stateSelect_8" styleClass="gesecond-radio">
																<label id="gesecond-checked-radio2" for="stateSelect_8">
																	<span class="gesecond-outer"><span class="gesecond-inner"><%=SystemConstant.ANKUKEHOU_NAME_MAIL%></span></span>
																</label>
															</html:radio>
														<!-- / .gesecond-ui-corner-center --></div>
														<div class="gesecond-ui-corner-right"> 
															<html:radio name="CommonForm" property="ankUkehou" onclick="setUkehou();" value="<%=SystemConstant.ANKUKEHOU_FAX%>" styleId="stateSelect_9" styleClass="gesecond-radio">
																<label id="gesecond-checked-radio3" for="stateSelect_9">
																	<span class="gesecond-outer"><span class="gesecond-inner"><%=SystemConstant.ANKUKEHOU_NAME_FAX%></span></span>
																</label>
															</html:radio>
														<!-- / .gesecond-ui-corner-right --></div>
													<!-- / .gesecond-radio-group --></div>
												</dd>
											</dl>
										</li>
										<li>
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title">申込受付時間</dt>
											<dd class="gesecond-form-data-contents">
												<div class="gesecond-data-field-group">
													<div class="gesecond-data-field">
														<html:text name="CommonForm" property="a026vo01.ukeYear" styleClass="gesecond-ime-mode gesecond-text gesecond-input-70 validate" size="4" maxlength="4" onkeyup="javascript:chkPostNo(this)" onblur="javascript:this.value = addZeroForMonthAndDay(this.value);javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);" styleId="dateVal01"></html:text>
														<span class="gesecond-hyphen">/</span>
														<html:text name="CommonForm" property="a026vo01.ukeMonth" styleClass="gesecond-ime-mode gesecond-text gesecond-input-70 validate" size="3" maxlength="2" onkeyup="javascript:chkPostNo(this)" onblur="javascript:this.value = addZeroForMonthAndDay(this.value);javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);" styleId="dateVal02"></html:text>
														<span class="gesecond-hyphen">/</span>
														<html:text name="CommonForm" property="a026vo01.ukeDay" styleClass="gesecond-ime-mode gesecond-text gesecond-input-70 validate" size="3"  maxlength="2" onkeyup="javascript:chkPostNo(this)" onblur="javascript:this.value = addZeroForMonthAndDay(this.value);javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);" styleId="dateVal03"></html:text>
														<span class="gesecond-hyphen"> </span>
														<html:text name="CommonForm" property="a026vo01.ukeHour" styleClass="gesecond-ime-mode gesecond-text gesecond-input-70 validate" size="3"  maxlength="2" onkeyup="javascript:chkPostNo(this)" onblur="javascript:this.value = addZeroForMonthAndDay(this.value);javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);" styleId="dateVal04"></html:text>
														<span class="gesecond-hyphen">:</span>
														<html:text name="CommonForm" property="a026vo01.ukeMinute" styleClass="gesecond-ime-mode gesecond-text gesecond-input-70 validate" size="3"  maxlength="2" onblur="javascript:this.value = addZeroForMonthAndDay(this.value);javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);" styleId="dateVal05"></html:text>
													
													</div>
												<!-- / .gesecond-data-field-group --></div>
												<logic:notEmpty name="errorsUKETUKEYMDHHMM">
													<logic:iterate id="errorUKETUKEYMDHHMM" name="errorsUKETUKEYMDHHMM">
														<p class="gesecond-error"><bean:write name="errorUKETUKEYMDHHMM"/></p>
													</logic:iterate>
												</logic:notEmpty>
											</dd>
										</dl>
										
										</li>
									</ul>
									
								<!-- / .gesecond-basic-panel-A01-content-inner --></div>
							<!-- / .gesecond-basic-panel-A01-content --></div>
						<!-- / .gesecond-basic-panel-A01 --></div>
					
					</logic:notEqual>
					
					<div class="gesecond-form-footer-A01">			
						<div class="gesecond-form-footer-center">
							<input class="formValidate googleEventBtn" type="submit" value="企業情報入力へ"/>
						<!-- / .gesecond-form-footer-center --></div>
					<!-- / .gesecond-form-footer-A01 --></div>
					
					<div class="gesecond-news-area">
						<!-- WEB申込の場合 -->
						<logic:equal name="CommonForm" property="a026vo01.ankUkehou" value="<%=SystemConstant.ANKUKEHOU_WEB %>">
							<% if (!"".equals(IS03)) {%>
							<header class="gesecond-action-heading-lvl01">
								<h1>お知らせ</h1>
							</header>
							<tr>
								<td >
									<TEXTAREA ID=txtInfor style="font-family:Meiryo,MS PGothic;font-size:87.5%;BORDER-BOTTOM:1px solid #C0C0C0;BORDER-LEFT:1px solid #C0C0C0;BORDER-RIGHT:1px solid #C0C0C0;BORDER-TOP:1px solid #C0C0C0;resize:none;height:230px;width:948px;" readOnly="true" tabindex="-1" ROWS="15" COLS="110"><%=IS03%></TEXTAREA>										
								</td>
							</tr>
							<% }%>
							<div class="gesecond-action-heading-lvl02">
								<a class="gesecond-pdf-link" href="pdfOutPut.do?fileDir=<%=SystemConstantMessage.getPropertyString("SECOND_DOC")%>&fileName=<%=SystemConstantMessage.getPropertyString("FILE_SECOND_WEBMOSIKOMI")%>" target="_blank">審査申込みマニュアルダウンロード</a>(PDF)
							</div>
						</logic:equal>
					</div><!-- / .gesecond-news-area -->
				</html:form>

				<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
			<!-- /gesecond-structure-content --></div>
		<!-- / #gesecond-main-area .gesecond-structure --></div>
	<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
	<jsp:include page="IncludeFooterNew.jsp"></jsp:include>
</body>
</html>
<script language="JavaScript">
	// 2016/08/05 add by LiuChong for AutoComplete Start
	var autoComplete = new AutoComplete();
	// 2016/08/05 add by LiuChong for AutoComplete End
	
	var nowdate = new Date();
	var year = nowdate.getFullYear(); // 年 
	var sysMonth = addZeroForMonthAndDay(nowdate.getMonth() + 1); // 月
	var sysDay = addZeroForMonthAndDay(nowdate.getDate()); // 日
	var sysHour = addZeroForMonthAndDay(nowdate.getHours()); // 時
	var sysMin = addZeroForMonthAndDay(nowdate.getMinutes()); // 分
	
	var vyear=document.forms["A026Form"].elements["a026vo01.ukeYear"].value;
	var vMonth=document.forms["A026Form"].elements["a026vo01.ukeMonth"].value;
	var vDay=document.forms["A026Form"].elements["a026vo01.ukeDay"].value;
	var vHour=document.forms["A026Form"].elements["a026vo01.ukeHour"].value;
	var vMin=document.forms["A026Form"].elements["a026vo01.ukeMinute"].value;
	
	// 2016/08/05 add by LiuChong for AutoComplete Start
	var userNameInit = document.forms["A026Form"].elements["a026vo01.userName"].value;
	var userMailInit = document.forms["A026Form"].elements["a026vo01.userMailInit"].value;
	var userMail2Init = document.forms["A026Form"].elements["a026vo01.userMail2Init"].value;
	// 2016/08/05 add by LiuChong for AutoComplete End
	
	if (vyear.length == 0) 
	{
		document.forms["A026Form"].elements["a026vo01.ukeYear"].value = year;
	}
	
	if (document.forms["A026Form"].elements["a026vo01.ankUkehou"].value != "6") {
		if (vMonth.length == 0) 
		{
			document.forms["A026Form"].elements["a026vo01.ukeMonth"].value = sysMonth;
		}
		if (vDay.length == 0) 
		{
			document.forms["A026Form"].elements["a026vo01.ukeDay"].value = sysDay;
		}
		if (vHour.length == 0) 
		{
			document.forms["A026Form"].elements["a026vo01.ukeHour"].value = sysHour;
		}
		if (vMin.length == 0) 
		{
			document.forms["A026Form"].elements["a026vo01.ukeMinute"].value = sysMin;
		}
		document.forms['A026Form'].elements["a026vo01.ukeYear"].select();
		document.forms['A026Form'].elements["a026vo01.ukeMonth"].select();
		document.forms['A026Form'].elements["a026vo01.ukeDay"].select();
		document.forms["A026Form"].elements["a026vo01.ukeHour"].select();
		document.forms["A026Form"].elements["a026vo01.ukeMinute"].select();
	}
	
	// 2016/08/05 add by LiuChong for AutoComplete Start
	//if (document.forms['A026Form'].elements["a026vo01.ankUkehou"].value == 6 && 
	//		document.forms["A026Form"].elements["ankacars"].value != 1) {
	//	document.forms["A026Form"].elements["a026vo01.storeUserName"].focus();
	//}
	// 2016/08/05 add by LiuChong for AutoComplete End
	
	var objRadio = document.forms["A026Form"].elements["a026vo01.ankUkehou"].value;
	if(objRadio != null) {
		if(objRadio == 1) {
			$("#gesecond-checked-radio2").addClass("gesecond-checked").parent();
		} else if(objRadio == 2) {
			$("#gesecond-checked-radio3").addClass("gesecond-checked").parent();
		} else {
			$("#gesecond-checked-radio1").addClass("gesecond-checked").parent();
		}
	}
	
	//リセットする場合
	if ('1' == document.forms["A026Form"].elements["a026vo01.resetFlag"].value) {
		$('#personnelSearchVal').attr('readonly', true).attr('tabindex','-1').addClass("gesecond-disabled");
		$('input.gesecond-button').val('リセット').data('reset', 'Y');
	}

</script>