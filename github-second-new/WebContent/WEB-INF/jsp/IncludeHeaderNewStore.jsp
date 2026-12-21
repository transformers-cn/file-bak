<%
/**
*
* File Name: IncludeHeaderNew.jsp (IncludeHeader)
*　　　　 
* Created: 2012/8/13
* Original Author: WangAi(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2012/08/13 06:10:54 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.0 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/8/13		WangAi		新規作成
*	2.0		2013/6/6		SunJiaYang	S0130002 本店集計
*	3.0		2013/12/16		sunjiayang		GEA2_SECOND
*	4.0		2014/5/13		sunjiayang		GEA3-SECOND No.13:アカウント関連のタイトル名修正
*	5.0		2014/8/13		SunJiaYang		GEA3-SECOND No.39:本店集計仕様変更
**/
%>

<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ page import = "jp.co.gesc.base.constant.SystemConstant" %>
<%@page import="jp.co.gesc.base.constant.SystemConstantMessage;"%>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %> 
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>

<bean:define id="ankStoreFlag" name="ankStoreFlag" scope="session" type="String"/>
<bean:define id="userId" name="userId" scope="session" type="String"/>
<bean:define id="UserName" name="UserName" scope="session" type="String"/>
<bean:define id="StoreCode" name="StoreCode" scope="session" type="String"/>
<bean:define id="StoreName" name="StoreName" scope="session" type="String"/>
<bean:define id="SecondRKbn" name="SecondRKbn" scope="session" type="String"/>
<bean:define id="CanUsePay" name="CanUsePay" scope="session" type="String"/>
<bean:define id="CanUseShiharai" name="CanUseShiharai" scope="session" type="String"/>
<bean:define id="CanUseMousikomi" name="CanUseMousikomi" scope="session" type="String"/>
<bean:define id="CanUseWebMousikomi" name="CanUseWebMousikomi" scope="session" type="String"/>
<bean:define id="SanyoAgent" name="SanyoAgent" scope="session" type="String"/>
<bean:define id="isSpecialUser" name="isSpecialUser" scope="session" type="String"/>
<bean:define id="userStoreCode" name="userStoreCode" scope="session" type="String"/>
<bean:define id="canUseToriaduKkai" name="canUseToriaduKkai" scope="session" type="String"/>
<bean:define id="isHontenAgent" name="isHontenAgent" scope="session" type="String"/>
<bean:define id="storeFlg" name="storeFlg" scope="session" type="String"/>
<script language="JavaScript" src="js/CommonFunction.js"></script>
<script language="javascript">
	function openWIn(flag)
	{
		//WEB申込
		if (flag == "web") {
		
			//google analytics 対応 20140408 start
			sendEvents("geEventCommon","「審査申込」ボタン押下");
			//google analytics 対応 20140408 end
		
			document.forms[0].action = "A026.do?mode=MENUINI&a026vo01.ankUkehou=<%=SystemConstant.ANKUKEHOU_WEB%>&sinkiFlg=0";
		//電話申込
		}else if (flag == "tel") {
		
			//google analytics 対応 20140408 start
			sendEvents("geEventCommon","「審査申込」ボタン押下");
			//google analytics 対応 20140408 end
		
			document.forms[0].action = "A026.do?mode=MENUINI&a026vo01.ankUkehou=<%=SystemConstant.ANKUKEHOU_TEL%>&sinkiFlg=0";
		//契約内容一覧照会
		}else if (flag == "contract") {
		
			//google analytics 対応 20140408 start
			sendEvents("geEventCommon","「契約照会」ボタン押下");
			//google analytics 対応 20140408 end
		
			document.forms[0].action = "A006L.do?mode=INI";
		//申込内容一覧照
		}else if (flag == "apply") {
		
			//google analytics 対応 20140408 start
			sendEvents("geEventCommon","「申込照会・契約手続」ボタン押下");
			//google analytics 対応 20140408 end
		
			document.forms[0].action = "A007.do?mode=INI";
		//支払予定実績照会
		}else if (flag == "payment") {
		
			//google analytics 対応 20140408 start
			sendEvents("geEventCommon","「入金予定実績照会」ボタン押下");
			//google analytics 対応 20140408 end
		
			document.forms[0].action = "A008.do?mode=SEL";
		}else if (flag == "inquiry") {
			document.forms[0].action = "A025.do?mode=INI";
		//ストアコード入力	
		}else if (flag == "inputStore") {
		
			//google analytics 対応 20140408 start
			sendEvents("geEventCommon","「header・ストアコード入力」ボタン押下");
			//google analytics 対応 20140408 end
		
			document.forms[0].action = "C002.do?mode=BACK";
		}else if(flag == "password") {
		
			//google analytics 対応 20140408 start
			sendEvents("geEventCommon","「header・パスワード変更」ボタン押下");
			//google analytics 対応 20140408 end
		
			document.forms[0].action = "A023.do?mode=SEL&ceType=5";
		}else if(flag == "mail") {
		
			//google analytics 対応 20140408 start
			sendEvents("geEventCommon","「header・メールアドレス変更」ボタン押下");
			//google analytics 対応 20140408 end
		
			document.forms[0].action = "A024.do?mode=SEL&ceType=6";
		}else if(flag == "store") {
		
			//google analytics 対応 20140408 start
			sendEvents("geEventCommon","「header・取扱店選択」ボタン押下");
			//google analytics 対応 20140408 end
		
			document.forms[0].action = "store.do?mode=&stoFlg=RESET";
		}else if(flag == "store_a014") {
		
			//google analytics 対応 20140408 start
			sendEvents("geEventCommon","「利用責任者アカウント管理」ボタン押下");
			//google analytics 対応 20140408 end
		
			document.forms[0].action = "A014.do?mode=SEL2&stateFlag=14&clickCount=1&ceType=0";
		//Add by sunjiayang for 営業支援画面 2013/12/16 Start
		//営業支援画面
		}else if(flag == "assist") {
		
			//google analytics 対応 20140408 start
			sendEvents("geEventCommon","「営業支援」ボタン押下");
			//google analytics 対応 20140408 end
		
			document.forms[0].action = "assist.do";
		}
		//Add by sunjiayang for 営業支援画面 2013/12/16 End
		//add by sunjiayang for S0130002 本店集計　start
		//本店集計の支店/営業所検索用
		else if(flag == "honten_contract"){
		
			//google analytics 対応 20140408 start
			sendEvents("geEventCommon","「契約照会」ボタン押下");
			//google analytics 対応 20140408 end
		
			document.forms[0].action = "SearchShiten.do?mode=INI";
		}
		//本店集計の入金予定実績照会用
		else if(flag == "honten_payment"){
		
			//google analytics 対応 20140408 start
			sendEvents("geEventCommon","「入金予定実績照会」ボタン押下");
			//google analytics 対応 20140408 end
		
			document.forms[0].action = "A008.do?mode=SEL&hontenFlag=1";
		} else if(flag == "PreApp") {
			document.forms[0].action = "PreApp.do";
		}
		//add by sunjiayang for S0130002 本店集計　end
		//20170117 add by ShanYi for SECOND PLUSユーザ異動対応 start
		else if(flag == "busyo") {
			document.forms[0].action = "A022.do?mode=SELINI";
		}
		//20170117 add by ShanYi for SECOND PLUSユーザ異動対応 end
		// 20170213 add by ShanYi for SECOND PLUSユーザ アカウント削除 start
		else if(flag == "store_a018") {
			sendEvents("geEventCommon","「アカウント管理」ボタン押下");
			document.forms[0].action = "A018.do?mode=SELINI";
		}
		// 20170213 add by ShanYi for SECOND PLUSユーザ アカウント削除 end
		loadingWrapper();
		document.forms[0].submit();	
	}
	
</script>

<%

String web = "1";

if ("1".equals(SanyoAgent)) {
	// また、社員(SanyoAgentが"1")の場合はSECOND利用区分を"1"に読み換えて、「Web申込」ボタンを非表示
	
	web = "0";
	
}

String isUser = (String) request.getSession().getAttribute("isUser");
if (isUser == null) {
	isUser = "";
}

String CanUseTELMousikomi = "";
if (request.getSession().getAttribute("CanUseTELMousikomi") != null) {
	CanUseTELMousikomi = (String)request.getSession().getAttribute("CanUseTELMousikomi");
}
String CanUseStoreInput="";
if (request.getSession().getAttribute("CanUseStoreInput")!= null) {
	CanUseStoreInput = (String)request.getSession().getAttribute("CanUseStoreInput");
}
//add by sunjiayang for S0130002 本店集計　2013/06/05 start
String DisplayFlg = "";
if(request.getSession().getAttribute("displayFlg") != null){
	DisplayFlg = (String)request.getSession().getAttribute("displayFlg");
}
//add by sunjiayang for S0130002 本店集計　2013/06/05 end
//add by sunjiayang for GEA3-SECOND No.39:本店集計仕様変更　2014/08/13 start
String AnkHikiuke = "";
if(request.getSession().getAttribute("ankHikiuke") != null){
	AnkHikiuke = (String)request.getSession().getAttribute("ankHikiuke");
}
//add by sunjiayang for GEA3-SECOND No.39:本店集計仕様変更　2014/08/13 end
%>

<script language="javascript">
function logout(){
	<% if ("1".equals(isUser)) { %>	
		document.forms[0].action = "staffMember.do?mode=LOGOUT";
	<% } else { %>		
		document.forms[0].action = "index.do?actType=logout";
 	<%} %>
 	
 	//google analytics 対応 20140408 start
 	sendEvents("geEventCommon","「ログアウト」ボタン押下");
 	//google analytics 対応 20140408 end
 	
	loadingWrapper();
	document.forms[0].submit();	
}

function gohome(){
	<% if ("1".equals(isUser)) { %>	
		document.forms[0].action = "gohomeview.do?mode=";
	<% } else { %>		
		document.forms[0].action = "gohome.do?mode=";
 	<%} %>
 	
 	//google analytics 対応 20140408 start
 	sendEvents("geEventCommon","「HOME」ボタン押下");
 	//google analytics 対応 20140408 end
 	
	loadingWrapper();
	document.forms[0].submit();	
}
</script>

<link rel="stylesheet" href="css/base.structure.css">
<!--[if IE]>
	<link rel="stylesheet" href="css/ie.css">
<![endif]-->
<style>
	ul#gesecond-account-info-list li#gesecond-account-info > a span#gesecond-input-store {
	  padding-left:5px;
	  padding-left:1px\9;
	}
	@media screen and (-webkit-min-device-pixel-ratio:0) {
	  ul#gesecond-account-info-list li#gesecond-account-info > a span#gesecond-input-store {
	    padding-left:1px;
	  }
	}
</style>
<% 
String CanUseTELMousikomiNew = "";
if (request.getSession().getAttribute("CanUseTELMousikomi") != null) {
	CanUseTELMousikomiNew = (String)request.getSession().getAttribute("CanUseTELMousikomi");
}
//営業支援表示フラグ
//社外：ＷＥＢ申込利用、申込内容一覧照会、契約内容一覧照会も表示できる場合、営業支援を表示できる
//社内：申込電話受付区分=1の場合、営業支援を表示できる
boolean bussFlg = false;
//社外の場合
if ("0".equals(SanyoAgent) && "1".equals(CanUseWebMousikomi) && "1".equals(CanUseMousikomi) && "1".equals(CanUseShiharai) && !"2".equals(SecondRKbn)) {
	bussFlg = true;
} 
//社内の場合
else if ("1".equals(SanyoAgent) && "1".equals(CanUseTELMousikomiNew)) {
	bussFlg = true;
}
//cssIDは、true：グレイを表示。
boolean cssID = false;
if ("1".equals(CanUseTELMousikomiNew)) {
	cssID = false;
} else if("0".equals(CanUseTELMousikomiNew)) {
	cssID = true;
} else {
	if ("1".equals(CanUseWebMousikomi) || "2".equals(CanUseWebMousikomi)) {
		cssID = false;
	}else {
		cssID = true;
	}
}
//mod by sunjiayang for S0130002 本店集計　2013/06/06 start
if(!"HONTENSYUKE".equals(DisplayFlg) ){
	%>
	<!-- Mod by sunjiayang for GEA3-SECOND No.39:本店集計仕様変更 2014/08/13 Start -->
	<%if(!"1".equals(CanUseMousikomi) && "9".equals(AnkHikiuke)) { %>
		<%if (cssID){
			if (bussFlg) {
		%>
			<style>
			.gesecond-global-menu-selected ul#gesecond-global-menu-list {
			  background: url(images/globa_menu_open_bg3.png) no-repeat -1px -2px;
			}
			
			ul#gesecond-global-menu-list li#gesecond-global-menu ul {
			  width: 456px;
			  left: -135px;
			}
			</style>
		<%
			} else {
		%>
			<style>
			.gesecond-global-menu-selected ul#gesecond-global-menu-list {
			  background: url(images/globa_menu_open_bg2.png) no-repeat -1px -2px;
			}
			
			ul#gesecond-global-menu-list li#gesecond-global-menu ul {
			  width: 356px;
			  left: -75px;
			}
			</style>
		<%
			}
		} else {
			if (!bussFlg) {%>
			<style>
			.gesecond-global-menu-selected ul#gesecond-global-menu-list {
			  background: url(images/globa_menu_open_bg3.png) no-repeat -1px -2px;
			}
			
			ul#gesecond-global-menu-list li#gesecond-global-menu ul {
			  width: 456px;
			  left: -120px;
			}
			</style>
			<% }
		} 
	} else {%>
		<%if (cssID){
			if (bussFlg) {
		%>
			<style>
			.gesecond-global-menu-selected ul#gesecond-global-menu-list {
			  background: url(images/globa_menu_open_bg4.png) no-repeat -1px -2px;
			}
			
			ul#gesecond-global-menu-list li#gesecond-global-menu ul {
			  width: 456px;
			  left: -135px;
			}
			</style>
		<%
			} else {
		%>
			<style>
			.gesecond-global-menu-selected ul#gesecond-global-menu-list {
			  background: url(images/globa_menu_open_bg3.png) no-repeat -1px -2px;
			}
			
			ul#gesecond-global-menu-list li#gesecond-global-menu ul {
			  width: 456px;
			  left: -135px;
			}
			</style>
		<%
			}
		} else {
			if (!bussFlg) {%>
			<style>
			.gesecond-global-menu-selected ul#gesecond-global-menu-list {
			  background: url(images/globa_menu_open_bg4.png) no-repeat -1px -2px;
			}
			
			ul#gesecond-global-menu-list li#gesecond-global-menu ul {
			  width: 456px;
			  left: -120px;
			}
			</style>
			<% }
		} 
	}
} else {%>
<!-- Mod by sunjiayang for GEA3-SECOND No.39:本店集計仕様変更 2014/08/13 End -->
<style>
/* 2015/12/02 Mod by ShanYi for 本店集計menuの修正 start */
.gesecond-global-menu-selected ul#gesecond-global-menu-list {
  background: url(images/globa_menu_open_bg1.png) no-repeat -1px -2px;
}

ul#gesecond-global-menu-list li#gesecond-global-menu ul {
  width: 356px;
  left: -22px;/* -75px; */
}
/* 2015/12/02 Mod by ShanYi for 本店集計menuの修正 end */
</style>
<%} %>
<!--mod by sunjiayang for S0130002 本店集計　2013/06/06 end -->
<!-- [[[ GESECOND-HEADER-AREA ]]] -->
	<div id="gesecond-global-header-area" class="gesecond-structure" style="left:-80px;">
		<div class="gesecond-structure-content">
			<header>
				<div id="gesecond-global-header">
					<h1 id="gesecond-header-site-identity">
					    <!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 						<span id="gesecond-ge-capital-logo"><img src="images/header_logo_ge_capital.png" alt="SMFLキャピタル" /></span> -->
						<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
						<!-- Mod By Sunjiayang for GEA3-SECOND No.13:アカウント関連のタイトル名修正 2014/05/13-->
						<span id="gesecond-second-logo"><a href="javascript:gohome();"><img src="images/header_logo_second.png" alt="SECOND PLUS Toral Service Site" title="TOPページに戻ります"/></a></span>
					</h1>
					<!-- Mod By Sunjiayang for GEA3-SECOND No.13:アカウント関連のタイトル名修正 2014/05/15 Start-->
					<h1 id="gesecond-header-account-name" style="width: 400px;">
						<!-- 20170315 mod by shanyi for 窓口担当者の場合でも名前表示するように start -->
						<%if("0".equals(SanyoAgent)){ %>
							<span><%= StoreName %>&nbsp;&nbsp;<%= UserName %></span>様
						<%} else { %>
							<span><%= StoreName %></span>様
						<%} %>
						<%-- 
						<%if ("1".equals(ankStoreFlag)) { %>
							<span><%= StoreName %></span>様
						<%} else { %>
							<span><%= StoreName %>&nbsp;&nbsp;<%= UserName %></span>様
						<%} %>
						 --%>
						<!-- 20170315 mod by shanyi for 窓口担当者の場合でも名前表示するように end -->
					</h1>
					<!-- Mod By Sunjiayang for GEA3-SECOND No.13:アカウント関連のタイトル名修正 2014/05/15 End-->
					<%if (!StoreCode.equals(userStoreCode)) { %>
						<!-- Mod By Sunjiayang for GEA3-SECOND No.13:アカウント関連のタイトル名修正 2014/05/15-->
						<div id="gesecond-global-nav-area">
							<nav id="gesecond-global-function-nav">
								<!-- Add By Sunjiayang for GEA3-SECOND No.13:アカウント関連のタイトル名修正 2014/05/13 Start-->
								<ul id="gesecond-global-menu-list-store" style="left:160px;">
									<li id="gesecond-global-menu-store" ><a href="javascript:gohome();"><span>HOME</span></a></li>
								</ul>
								<!-- Add By Sunjiayang for GEA3-SECOND No.13:アカウント関連のタイトル名修正 2014/05/13 End-->
								<% if("1".equals(storeFlg) ){ %>
									<!-- Mod By Sunjiayang for GEA3-SECOND No.13:アカウント関連のタイトル名修正 2014/05/13-->
									<ul id="gesecond-global-menu-list-store" style="left:375px;">
										<li id="gesecond-global-menu-store" ><a href="javascript:openWIn('store');"><span>取扱店選択</span></a></li>
									</ul>
								<% } %>
								<!-- Mod By Sunjiayang for GEA3-SECOND No.13:アカウント関連のタイトル名修正 2014/05/13-->
								<ul id="gesecond-global-menu-list" style="left:160px;">
									<li id="gesecond-global-menu"><a href="#open-global-menu"><span>メニュー</span></a>
										<ul>
											<%if ("1".equals(CanUseTELMousikomiNew)) { %>	
												<li id="gesecond-top-main-menu-01"><a href="javascript:openWIn('tel');"><img src="images/global_menu_01.png" alt="審査申込"></a></li>
											<%} else if("0".equals(CanUseTELMousikomiNew)) { %>
												<%--
												<li id="gesecond-top-main-menu-01"><a><img src="images/global_menu_store1.png" alt="審査申込"></a></li>
												--%>
											<%} else { %>
												<li id="gesecond-top-main-menu-01">
													<%if ("1".equals(CanUseWebMousikomi)) { %>
														<a href="javascript:openWIn('web');">
															<img src="images/global_menu_01.png" alt="審査申込">
														</a>
													<%} else if ("2".equals(CanUseWebMousikomi)) { %>
														<a>
															<img src="images/global_menu_store1.png" alt="審査申込">
														</a>
													<%} %>	
												</li>
											<% } %>
											<li id="gesecond-global-menu-02">
												<%if ("1".equals(CanUseMousikomi)) { %>	
													<a href="javascript:openWIn('apply');">
														<img src="images/global_menu_02.png" alt="申込照会・契約手続" />
													</a>
												<%} else { %>
													<!-- Mod by sunjiayang for GEA3-SECOND No.39:本店集計仕様変更 2014/08/13 Start-->
													<%if(!"9".equals(AnkHikiuke)){ %>
													<a><img src="images/global_menu_store2.png" alt="申込照会・契約手続"></a>
													<% }%>
													<!-- Mod by sunjiayang for GEA3-SECOND No.39:本店集計仕様変更 2014/08/13 End-->
												<%} %>
											</li>
											<li id="gesecond-global-menu-03">
												<%if ("1".equals(CanUseShiharai)) {%>
													<a href="javascript:openWIn('contract');">
														<img src="images/global_menu_03.png" alt="契約照会" />
													</a>
												<%} else { %>
													<a><img src="images/global_menu_store3.png" alt="契約照会"></a>
												<%} %>
											</li>
											<li id="gesecond-global-menu-04">
												<%if ("1".equals(CanUsePay)) { %>
													<a href="javascript:openWIn('payment');">
														<img src="images/global_menu_04.png" alt="入金予定実績照会" />
													</a>
												<%} else { %>
													<a><img src="images/global_menu_store4.png" alt="入金予定実績照会"></a>
												<%} %>
											</li>
											<!--add by Jiangmq for GEA2_SECOND　2014/01/07 Start-->
											<%if (bussFlg) {%>
											<li id="gesecond-top-main-menu-05">
												<a href="javascript:openWIn('assist');">
													<img src="images/global_menu_05.png" alt="営業支援">
												</a>
											</li>
											<%}%>
											<!--add by Jiangmq for GEA2_SECOND　2014/01/07 End-->
										</ul>
									</li>
								</ul>
								<!-- Mod By Sunjiayang for GEA3-SECOND No.13:アカウント関連のタイトル名修正 2014/05/13 Start-->
									<ul id="gesecond-logout" style="left:490px;">
										<li><a href="javascript:logout()"><span>ログアウト</span></a></li>
									</ul>
								<!-- Mod By Sunjiayang for GEA3-SECOND No.13:アカウント関連のタイトル名修正 2014/05/13 End-->
							</nav>
						<!-- / gesecond-global-nav-area --></div>
					<%} else { %>	
						<div id="gesecond-global-nav-area">
							<nav id="gesecond-global-function-nav">
								<!-- Add By Sunjiayang for GEA3-SECOND No.13:アカウント関連のタイトル名修正 2014/05/13 Start-->
								<ul id="gesecond-global-menu-list-store" style="left:160px;">
									<li id="gesecond-global-menu-store" ><a href="javascript:gohome();"><span>HOME</span></a></li>
								</ul>
								<!-- Add By Sunjiayang for GEA3-SECOND No.13:アカウント関連のタイトル名修正 2014/05/13 End-->
								<% if("1".equals(storeFlg) ){ %>
									<!-- Mod By Sunjiayang for GEA3-SECOND No.13:アカウント関連のタイトル名修正 2014/05/13-->
									<ul id="gesecond-global-menu-list-store" style="left:375px;">
										<li id="gesecond-global-menu-store" ><a href="javascript:openWIn('store');"><span>取扱店選択</span></a></li>
									</ul>
								<% } %>
								<!-- Mod By Sunjiayang for GEA3-SECOND No.13:アカウント関連のタイトル名修正 2014/05/13-->
								<ul id="gesecond-global-menu-list" style="left:160px;">
									<li id="gesecond-global-menu"><a href="#open-global-menu"><span>メニュー</span></a>
										<ul>
										<!-- add by sunjiayang for S0130002 本店集計　2013/06/05 「本店集計の権限フラグ」-->
										<%if(!"HONTENSYUKE".equals(DisplayFlg) ){ %>
											<%if ("1".equals(CanUseTELMousikomiNew)) { %>	
												<li id="gesecond-global-menu-01"><a href="javascript:openWIn('tel');"><img src="images/global_menu_01.png" alt="審査申込"></a></li>
											<%} else if("0".equals(CanUseTELMousikomiNew)) { %>
												<%--
												<li id="gesecond-global-menu-01"><a><img src="images/global_menu_store1.png" alt="審査申込"></a></li>
												--%>
											<%} else { %>
												<li id="gesecond-global-menu-01">
													<%if ("1".equals(CanUseWebMousikomi)) { %>
														<a href="javascript:openWIn('web');">
															<img src="images/global_menu_01.png" alt="審査申込">
														</a>
													<%} else if ("2".equals(CanUseWebMousikomi)) { %>
														<a>
															<img src="images/global_menu_store1.png" alt="審査申込">
														</a>
													<%} %>	
												</li>
											<% } %>
											<li id="gesecond-global-menu-02">
												<%if ("1".equals(CanUseMousikomi)) { %>	
													<a href="javascript:openWIn('apply');">
														<img src="images/global_menu_02.png" alt="申込照会・契約手続" />
													</a>
												<%} else { %>
													<!-- Mod by sunjiayang for GEA3-SECOND No.39:本店集計仕様変更 2014/08/13 Start-->
													<%if(!"9".equals(AnkHikiuke)){ %>
													<a><img src="images/global_menu_store2.png" alt="申込照会・契約手続"></a>
													<% }%>
													<!-- Mod by sunjiayang for GEA3-SECOND No.39:本店集計仕様変更 2014/08/13 End-->
												<%} %>
											</li>
											<li id="gesecond-global-menu-03">
												<%if ("1".equals(CanUseShiharai)) {%>
													<a href="javascript:openWIn('contract');">
														<img src="images/global_menu_03.png" alt="契約照会" />
													</a>
												<%} else { %>
													<a><img src="images/global_menu_store3.png" alt="契約照会"></a>
												<%} %>
											</li>
											<li id="gesecond-global-menu-04">
												<%if ("1".equals(CanUsePay)) { %>
													<a href="javascript:openWIn('payment');">
														<img src="images/global_menu_04.png" alt="入金予定実績照会" />
													</a>
												<%} else { %>
													<a><img src="images/global_menu_store4.png" alt="入金予定実績照会"></a>
												<%} %>
											</li>
											<!--add by Jiangmq for GEA2_SECOND　2014/01/07 Start-->
											<%if (bussFlg) {%>
											<li id="gesecond-top-main-menu-05">
												<a href="javascript:openWIn('assist');">
													<img src="images/global_menu_05.png" alt="営業支援">
												</a>
											</li>
											<%}%>
											<!--add by Jiangmq for GEA2_SECOND　2014/01/07 End-->
										<!-- add by sunjiayang for S0130002 本店集計　2013/06/05 start-->
										<%} else { %>
											<li id="gesecond-global-menu-03">
												<a href="javascript:openWIn('honten_contract');">
													<img src="images/global_menu_03.png" alt="契約照会" />
												</a>
											</li>
											<!-- 2015/12/02 Mod by ShanYi for 本店集計menuの修正 start -->
											<!-- 
											<li id="gesecond-global-menu-04">
												<a href="javascript:openWIn('honten_payment');">
													<img src="images/global_menu_04.png" alt="入金予定実績照会" />
												</a>
											</li>
											 -->
											<!-- 2015/12/02 Mod by ShanYi for 本店集計menuの修正 end -->
										<% } %>
										<!-- add by sunjiayang for S0130002 本店集計　2013/06/05 end-->
										</ul>
									</li>
								</ul>
								<!-- Mod By Sunjiayang for GEA3-SECOND No.13:アカウント関連のタイトル名修正 2014/05/13 Start-->
								<%if ("0".equals(SanyoAgent) || "1".equals(isSpecialUser)) { %>
										<% if ("1".equals(CanUseStoreInput)){ %>
											<ul id="gesecond-account-info-list" style="margin-left:160px;">
												<li id="gesecond-account-info" class="gesecond-account-info-top"><a id="gesecond-store" href="javascript:openWIn('inputStore');"><span id="gesecond-input-store" style="background:none;">ストアコード入力</span></a></li>
											</ul>
										<%} else { %>
											<!-- 
											<li id="gesecond-account-info"><a href="#open-account-info"><span>アカウント情報</span></a>
												<ul>
													<li id="gesecond-account-info-01"><a href="javascript:openWIn('password');">パスワード変更</a></li>
													<li id="gesecond-account-info-02"><a href="javascript:openWIn('mail');">メールアドレス変更</a></li>
												</ul>
											</li> 
											-->
										<% }%>
										<% if("0".equals(SanyoAgent)){ %>
											<ul id="gesecond-logout" style="left:490px;">
												<li><a href="javascript:logout()"><span>ログアウト</span></a></li>
											</ul>
										<%} else { %>
											<ul id="gesecond-logout" style="left:535px;">
												<li><a href="javascript:logout()"><span>ログアウト</span></a></li>
											</ul>
										<% } %>
								<%} else { %>
									<ul id="gesecond-logout" style="left:535px;">
										<li><a href="javascript:logout()"><span>ログアウト</span></a></li>
									</ul>
								<%} %>
								<!-- Mod By Sunjiayang for GEA3-SECOND No.13:アカウント関連のタイトル名修正 2014/05/13 End-->

							</nav>
						<!-- / gesecond-global-nav-area --></div>
					<%} %>
				<!-- / #gesecond-global-header --></div>
			</header>
		<!-- /gesecond-structure-content --></div>
	<!-- /gesecond-structure --></div>
<!-- /[[[ GESECOND-HEADER-AREA ]]] -->