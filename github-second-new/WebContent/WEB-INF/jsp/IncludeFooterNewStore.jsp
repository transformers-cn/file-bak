<%@page import="org.apache.commons.lang.StringUtils"%>
<%
/**
*
* File Name: IncludeFooterNew.jsp (IncludeFooterNew)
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
*	3.0		2014/5/13		sunjiayang	GEA3-SECOND No.13:アカウント関連のタイトル名修正
*	4.0		2014/11/7		sunjiayang	アカウント管理の簡素化
**/
%>

<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ page import = "jp.co.gesc.base.constant.SystemConstant" %>
<%@ page import="jp.co.gesc.base.constant.SystemConstantMessage;"%>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %> 
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>

<bean:define id="StoreCode" name="StoreCode" scope="session" type="String"/>
<bean:define id="isSpecialUser" name="isSpecialUser" scope="session" type="String"/>
<bean:define id="userStoreCode" name="userStoreCode" scope="session" type="String"/>
<bean:define id="SanyoAgent" name="SanyoAgent" scope="session" type="String"/>
<bean:define id="ankStoreFlag" name="ankStoreFlag" scope="session" type="String"/>
<bean:define id="storeFlg" name="storeFlg" scope="session" type="String"/>
<% 
	String CanUseTELMousikomiNew = "";
	if (request.getSession().getAttribute("CanUseTELMousikomi") != null) {
		CanUseTELMousikomiNew = (String)request.getSession().getAttribute("CanUseTELMousikomi");
	}
//	add by sunjiayang for S0130002 本店集計　2013/06/05 start
	String DisplayFlg = "";
	if(request.getSession().getAttribute("displayFlg") != null){
		DisplayFlg = (String)request.getSession().getAttribute("displayFlg");
	}
//	add by sunjiayang for S0130002 本店集計　2013/06/05 end
// Add By Sunjiayang for GEA3-SECOND No.13:アカウント関連のタイトル名修正 2014/05/13 Start
String CanUseStoreInput="";
if (request.getSession().getAttribute("CanUseStoreInput")!= null) {
	CanUseStoreInput = (String)request.getSession().getAttribute("CanUseStoreInput");
}
// Add By Sunjiayang for GEA3-SECOND No.13:アカウント関連のタイトル名修正 2014/05/13 End

// SECOND+ 
String ankAcarsFlg = "";
if (request.getSession().getAttribute("ankAcars") != null) {
	ankAcarsFlg = (String)request.getSession().getAttribute("ankAcars");
}

String ankAdminFlg = "";
if (request.getSession().getAttribute("ankAdminFlg") != null) {
	ankAdminFlg = (String)request.getSession().getAttribute("ankAdminFlg");
}
String UseridNum = "";
if (request.getSession().getAttribute("UseridNum") != null) {
	UseridNum = (String)request.getSession().getAttribute("UseridNum");
}

String isPrivilegeUser="";
if (request.getSession().getAttribute("isPrivilegeUser")!= null) {
	isPrivilegeUser = (String)request.getSession().getAttribute("isPrivilegeUser");
}
// 20170117 add by ShanYi for SECOND PLUSユーザ異動対応 star
String canBusyoUpdate="";
if (null != request.getSession().getAttribute("canBusyoUpdate")) {
	canBusyoUpdate = (String)request.getSession().getAttribute("canBusyoUpdate");
}
// 20170117 add by ShanYi for SECOND PLUSユーザ異動対応 end
%>
<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
<div id="gesecond-footer-area" class="gesecond-structure">
	<div class="gesecond-structure-content">	
			<div id="gesecond-administrator-nav-area">
				<nav id="gesecond-administrator-nav">
				<!-- mod by sunjiayang for S0130002 本店集計　2013/06/07 start-->
				<%String  ExitFlg = "";%>
				<%if(!"HONTENSYUKE".equals(DisplayFlg)) {%>
					<%if (!StoreCode.equals(userStoreCode)) { %>
					
						<!--Add by Mengdehe for 管理者権限 2015/06/02 Start-->
						<%if ("0".equals(SanyoAgent)  && ("1".equals(ankAdminFlg) || "000".equals(UseridNum)) && "1".equals(ankAcarsFlg) ) { %>
						<%ExitFlg = "1"; %>
							<!-- 20170213 add by ShanYi for SECOND PLUSユーザ アカウント削除 start -->
							<h1 title="" id="gesecond-administrator-info" style="height:20px; margin-top:-25px;"><a href="javascript:openWIn('store_a018');">窓口担当者アカウント管理</a></h1><br>
							<h1 title="" id="gesecond-administrator-info" style="margin-top:-16px;"><a href="pdfOutPut.do?fileDir=<%=SystemConstantMessage.getPropertyString("ACCOUNTGRIDEXCEL_FOLDER")%>&fileName=<%=(String)request.getSession().getAttribute("ankHontenCd")%>.xlsx" >アカウント一覧ダウンロード</a></h1>
							<!-- 20170213 add by ShanYi for SECOND PLUSユーザ アカウント削除 end -->
						<%} %>
						<!--Add by Mengdehe for 管理者権限 2015/06/02 End-->
					
					<%} else { %>
						<!--Mod by sunjiayang for アカウント管理の簡素化 2014/11/21 -->
						<!-- 
							SanyoAgentは社内社外区分です
							SanyoAgent = 0 社外
							SanyoAgent = 1 社内
						-->
						<%if (("0".equals(SanyoAgent) && !"1".equals(ankAcarsFlg)) || ("1".equals(SanyoAgent)  && "1".equals(isPrivilegeUser))) { %>
							<!-- 
							ankStoreFlag
							①社内の場合、1に固定セットします。
							②社外の場合、UN1M001のANKSTOREFLAGを取得します。 
							-->
							<%if ("1".equals(ankStoreFlag)) {%>
								<!-- Mod by sunjiayang for アカウント管理の簡素化 2014/11/07 Start -->
								<%//if (!"1".equals(CanUseTELMousikomiNew) && !"0".equals(CanUseTELMousikomiNew)) { %>
								<%ExitFlg = "1"; %>
									<!-- Mod By Sunjiayang for GEA3-SECOND No.13:アカウント関連のタイトル名修正 2014/05/13-->	
									<h1 title="子アカウントの追加登録、パスワードの初期化などを行います。" id="gesecond-administrator-info"><a href="javascript:openWIn('store_a014');">窓口担当者アカウント管理</a></h1>
								<%//} %>
								<!-- Mod by sunjiayang for アカウント管理の簡素化 2014/11/07 End -->
							<%} %>
						<%} %>
						<!--Add by Mengdehe for 管理者権限 2015/06/02 Start-->
						<%if ("0".equals(SanyoAgent)  && ("1".equals(ankAdminFlg) || "000".equals(UseridNum)) && "1".equals(ankAcarsFlg) ) { %>
						<%ExitFlg = "1"; %>
							<!-- 20170213 add by ShanYi for SECOND PLUSユーザ アカウント削除 start -->
							<h1 title="" id="gesecond-administrator-info" style="height:20px; margin-top:-25px;"><a href="javascript:openWIn('store_a018');">窓口担当者アカウント管理</a></h1><br>
							<h1 title="" id="gesecond-administrator-info" style="margin-top:-16px;"><a href="pdfOutPut.do?fileDir=<%=SystemConstantMessage.getPropertyString("ACCOUNTGRIDEXCEL_FOLDER")%>&fileName=<%=(String)request.getSession().getAttribute("ankHontenCd")%>.xlsx" >アカウント一覧ダウンロード</a></h1>		
							<!-- 20170213 add by ShanYi for SECOND PLUSユーザ アカウント削除 end -->
						<%} %>
						<!--Add by Mengdehe for 管理者権限 2015/06/02 End-->
					<%} %>	
				<% } %>
				<!-- mod by sunjiayang for S0130002 本店集計　2013/06/07 end-->
				<!-- Add By Sunjiayang for GEA3-SECOND No.13:アカウント関連のタイトル名修正 2014/05/13 Start-->
				<% if (!"1".equals(CanUseStoreInput)){ %>
				<%if("1".equals(ExitFlg)) { %>
				<div id="gesecond-global-nav-area-footer" style="top:-25px;">
				<%} else {  %>
				<div id="gesecond-global-nav-area-footer" style="left:-155px;top:-36px">
				<%} %>
					<ul id="gesecond-account-info-list" style="padding-left:30px">
						<li id="gesecond-account-info" class="gesecond-account-info-bottom" style="width:215px;" title="ご自身のメールアドレスやパスワードの変更を行います。">
							<a href="#open-account-info"><span>メールアドレス/パスワード変更</span></a>
							<ul>
								<li id="gesecond-account-info-01"><a href="javascript:openWIn('password');">パスワード変更</a></li>
								<li id="gesecond-account-info-02"><a href="javascript:openWIn('mail');">メールアドレス変更</a></li>
							</ul>
						</li>
					</ul>
				</div>
				<% } %>
				<!-- Add By Sunjiayang for GEA3-SECOND No.13:アカウント関連のタイトル名修正 2014/05/13 End-->
				<!-- 20170117 add by ShanYi for SECOND PLUSユーザ異動対応 start -->
				<%if("0".equals(SanyoAgent) && "1".equals(canBusyoUpdate) && "1".equals(ankAcarsFlg)){ %>
					<!-- 20170213 MOD style by ShanYi for SECOND PLUSユーザ アカウント削除 start-->
					<%if("1".equals(ExitFlg)) { %>
					<div style="font-size:87.5%; border:1px solid #C0C0C0; width:330px; margin-left:500px; padding:6px; line-height:20px;margin-top:-16px;">
					<%} else { %>
					<div style="font-size:87.5%; border:1px solid #C0C0C0; width:330px; margin-left:500px; padding:6px; line-height:20px;">
					<%} %>
					<!-- 20170213 MOD style by ShanYi for SECOND PLUSユーザ アカウント削除 end -->
						所属部署（支店、営業所）が変更された場合には、<br>お手数ですが、部署変更をお願い致します。
					</div>
					<div id="gesecond-global-nav-area-footer" style="left:490px;top:0px;">
						<ul id="gesecond-logout">
							<li><a href="javascript:openWIn('busyo');" style="text-decoration:none;"><span style="margin-left:4.5px;">部署変更</span></a></li>
						</ul>
					</div>
				<%} %>
				<!-- 20170117 add by ShanYi for SECOND PLUSユーザ異動対応 end -->
				</nav> 
			</div><!-- / #administrator-nav-area -->
		<div id="gesecond-footer-bottom-area">
			<nav id="gesecond-site-nav">
				<!-- comment -->
				<ul class="gesecond-footer-utility">
				    <!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<%-- 					<li><a href="<%=SystemConstant.COMPANY_DOMAIN_URL%>" target="_blank"><img src="images/new_window_icon.png" alt="新しいウィンドウで開きます" class="gesecond-new-window-icon" />SMFLキャピタル株式会社</a></li> --%>
					<li><a href="<%=SystemConstant.COMPANY_DOMAIN_URL%>" target="_blank"><img src="images/new_window_icon.png" alt="新しいウィンドウで開きます" class="gesecond-new-window-icon" />三井住友ファイナンス＆リース株式会社</a></li>
					<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
					<!--<li><a href="http://www.smfl.co.jp/" target="_blank"><img src="images/new_window_icon.png" alt="新しいウィンドウで開きます"  class="gesecond-new-window-icon" />三井住友ファイナンス＆リース株式会社</a></li> -->
					<li><a href="<%=SystemConstant.PRIVACY_INFROMATION_URL%>" target="_blank"><img src="images/new_window_icon.png" alt="新しいウィンドウで開きます"  class="gesecond-new-window-icon" />個人情報保護方針</a></li>
				</ul>
			</nav>
			<nav id="gesecond-support-nav">
				<ul class="gesecond-footer-utility">
					<!-- SECOND+ flag on -->
					<%if ("1".equals(ankAcarsFlg)){ %>
						<li><a href="pdfOutPut.do?fileDir=<%=SystemConstantMessage.getPropertyString("SECOND_DOC")%>&fileName=<%=SystemConstantMessage.getPropertyString("FILE_SECOND_MANUAL")%>" class="gesecond-pdf-link" target="new">SECOND PLUSサービスマニュアル</a>(PDF)</li>
					<%} else { %>
						<li><a href="pdfOutPut.do?fileDir=<%=SystemConstantMessage.getPropertyString("SECOND_DOC")%>&fileName=<%=SystemConstantMessage.getPropertyString("FILE_SECOND_MANUAL")%>" class="gesecond-pdf-link" target="new">SECOND PLUSサービスマニュアル</a>(PDF)</li>
					<%}%>
					<li><a href="pdfOutPut.do?fileDir=<%=SystemConstantMessage.getPropertyString("SECOND_DOC")%>&fileName=<%=SystemConstantMessage.getPropertyString("FILE_SECOND_QUESTIONS")%>" target="new">よくあるご質問</a></li>
					<%if (!StoreCode.equals(userStoreCode)) { %>
					<%} else { %>
						<li><a href="javascript:openWIn('inquiry')">お問い合わせ</a></li>
					<%} %>
				</ul>
			</nav>
			
		<!-- / #gesecond-footer-bottom-area --></div>
		<div id="gesecond-footer-copy-area">
		        <!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 				<p id="gesecond-footer-copy"><small>&#169; 2016 SMFL Capital Company, Limited</small></p> -->
				<p id="gesecond-footer-copy"><small>&#169; 2019 Sumitomo Mitsui Finance and Leasing Co., Ltd.</small></p>
				<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
			<!-- /gesecond-footer-copy-area --></div>
	<!-- /gesecond-structure-content --></div>
<!-- /gesecond-structure --></div>
<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->