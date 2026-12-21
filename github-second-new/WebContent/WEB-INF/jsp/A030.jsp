<%
//Classification: GE Confidential
/**
*
* File Name: A030.jsp (ＷＥＢ申込の完了jsp)
*　　　　 
* Created: 2008/7/28
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 23:03:36 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.3 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/28		TengXiaoJun		新規作成
*	2.0		2009/9/24		CHENXF		電話申込（申込完了）
*	3.0		2012/8/24		WangYuanShen	GEA_SECOND改善
*	4.0		2012/9/28		YangGuang    	GEA_SECOND改善
*	5.0		2013/4/11		Jiangmq    	審査結果メール通知可能フラグ（1:可/"",0:不可）
*	6.0		2014/5/21		SunJiaYang    	GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します
**/
%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ page import="jp.co.gesc.base.constant.SystemConstant;"%>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@ taglib uri = "/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<!DOCTYPE html>
<html lang="ja">
<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 	<title>審査申込 申込完了 | SMFLキャピタル SECOND PLUS</title> -->
	<title>審査申込 申込完了 | 三井住友ファイナンス＆リース SECOND PLUS</title>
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
	<script language="JavaScript" src="js/A030.js"></script>
	<SCRIPT language="JavaScript" src="js/CommonFunction.js"></SCRIPT>
	
	<!--[if lt IE 9]>
	<script src="js/html5.js"></script>
	<![endif]-->
	<style>
		div.gesecond-structure p.gesecond-complete-message a{ text-decoration:none;}
		div.gesecond-structure p.gesecond-complete-message a:hover{ text-decoration:underline;}
	</style>
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->
</head>

<body id="web-application-05">
	<jsp:include page="IncludeHeaderNew.jsp"></jsp:include>
	
	<!-- [[[ GESECOND-MAIN-AREA ]]] -->
		<div id="gesecond-main-area" class="gesecond-structure">
			<div class="gesecond-structure-content">
				<html:form action="/A030.do">			
				<bean:define id="CommonForm" name="A026Form"/>

				<!-- 【WEB申込】（申込担当） -->
				<html:hidden name="CommonForm" property="a026vo01.userId"/>
				<html:hidden name="CommonForm" property="a026vo01.userName"/>
				<html:hidden name="CommonForm" property="a026vo01.storeCode"/>
				<html:hidden name="CommonForm" property="a026vo01.storeName"/>
				<html:hidden name="CommonForm" property="a026vo01.userMail"/>
				<!-- ADD BY CuiShunlin FOR WEB申込＋メール送信 START 2012/9/11-->
				<html:hidden name="CommonForm" property="a026vo01.userMail2"/>
				<html:hidden name="CommonForm" property="a026vo01.userMailInit"/>
				<html:hidden name="CommonForm" property="a026vo01.userMail2Init"/>
				<html:hidden name="CommonForm" property="a026vo01.storeUserId"/>
				<!-- ADD BY CuiShunlin FOR WEB申込＋メール送信 END 2012/9/11-->
				<html:hidden name="CommonForm" property="a026vo01.canPress"/>
				<html:hidden name="CommonForm" property="a026vo01.canUseMdfy"/>
				<html:hidden name="CommonForm" property="a026vo01.canUseShiharai"/>
				<html:hidden name="CommonForm" property="a026vo01.canUseMousikomi"/>
				<html:hidden name="CommonForm" property="a026vo01.canUseWebMousikomi"/>
				<html:hidden name="CommonForm" property="a026vo01.webRequest"/>
				<!-- ADD BY CHENXF FOR 電話申込（企業情報入力） START 2009/9/25-->
				<html:hidden name="CommonForm" property="a026vo01.storeUserName"/>
				<html:hidden name="CommonForm" property="a026vo01.ankUkehou"/>
				<html:hidden name="CommonForm" property="a027vo01.applicantNo"/>
				<html:hidden name="CommonForm" property="a027vo01.sumCd"/>
				<html:hidden name="CommonForm" property="a027vo01.acc_cd"/>
				<!-- ADD BY CHENXF FOR 電話申込（企業情報入力） END 2009/9/25-->
				<html:hidden name="CommonForm" property="a026vo01.resetFlag"/>
				<html:hidden name="CommonForm" property="a026vo01.ankJudgeResultNotice"/>
				<html:hidden name="CommonForm" property="a026vo01.ankJudgeResultNotice2"/>
				<html:hidden name="CommonForm" property="a026vo01.ankContractOutputFlg"/>
				<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
				<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
				<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
				<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
				<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
				<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
				<html:hidden name="CommonForm" property="mode"/>
					<div id="gesecond-main-area-header">
						<header id="gesecond-heading-lvl01">
							<h1><img src="images/h1_ttl_01.png" alt="審査申込" /></h1>
						</header>
						<div id="gesecond-topic-path-A01" class="gesecond-step-05">
							<ul>
								<li id="gesecond-step-text-01">ご担当者様情報確認</li>
								<li id="gesecond-step-text-02">企業情報入力</li>
								<li id="gesecond-step-text-03">物件情報入力</li>
								<li id="gesecond-step-text-04">入力内容確認</li>
								<li id="gesecond-step-text-05"><em>申込完了</em></li>
							</ul>
						<!-- / #gesecond-topic-path-A02 --></div>
					<!-- / #gesecond-main-area-header --></div>
					
					<div id="gesecond-complete-message-area">
						<header>
							<h1>審査申込完了</h1>
						</header>
						
						<p class="gesecond-complete-message">審査申込の受付を完了しました。<br />
						申込のステータスは　<a style="cursor: pointer;" onclick="javascript:btnSubmit('SVIEW');"><b>申込内容・契約手続</b></a>　画面からご確認いただけます。</p>
						
						<p class="gesecond-complete-time">受付日時：
							<bean:write name="CommonForm" property="a027vo01.webMouYmdDisp"/>
							<bean:write name="CommonForm" property="a027vo01.webMouHmsDisp"/>
						</p>
						<p class="gesecond-complete-time">受付物件（代表）：
							<!-- Mod by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/05/21 Start -->
							<logic:notEqual name="CommonForm" property="a027vo01.bukkenList[0].hinNm" value="<%=SystemConstant.STRMSG_HINNAM1CMB_OTHER_NM%>">
								<bean:write name="CommonForm" property="a027vo01.bukkenList[0].hinNm"/>
							</logic:notEqual>
							<logic:equal name="CommonForm" property="a027vo01.bukkenList[0].hinNm" value="<%=SystemConstant.STRMSG_HINNAM1CMB_OTHER_NM%>">
								<bean:write name="CommonForm" property="a027vo01.bukkenList[0].freeInput"/>
							</logic:equal>
							<!-- Mod by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/05/21 End -->
						</p>
						<logic:equal name="CommonForm" property="a026vo01.ankUkehou" value="<%=SystemConstant.ANKUKEHOU_WEB %>">
						<!-- //MOD 2013/4/11 Jiangmq 審査結果メール通知可能フラグ（1:可/"",0:不可）Start -->				
							<logic:notEqual name="CommonForm" property="webMOSIKOMIMailErr" value="1">
								<p class="gesecond-complete-message">
									<logic:equal name="CommonForm" property="a026vo01.ankJudgeResultNotice2" value="1">
										<logic:equal name="CommonForm" property="a026vo01.ankJudgeResultNotice2" value="1">
											受付通知・審査結果連絡票の送信通知は、設定頂いたメールアドレスに送信いたします。
										</logic:equal>
										<logic:notEqual name="CommonForm" property="a026vo01.ankJudgeResultNotice2" value="1">
											受付通知は、お申込担当者様のメールアドレスに送信いたします。
										</logic:notEqual>
									</logic:equal>
									<logic:notEqual name="CommonForm" property="a026vo01.ankJudgeResultNotice2" value="1">
										<logic:equal name="CommonForm" property="a026vo01.ankJudgeResultNotice" value="1">
											受付通知・審査結果連絡票の送信通知は、設定頂いたメールアドレスに送信いたします。
										</logic:equal>
										<logic:notEqual name="CommonForm" property="a026vo01.ankJudgeResultNotice" value="1">
											受付通知は、お申込担当者様のメールアドレスに送信いたします。
										</logic:notEqual>
									</logic:notEqual>
								</p>
							</logic:notEqual>
						<!-- //MOD 2013/4/11 Jiangmq 審査結果メール通知可能フラグ（1:可/"",0:不可）End -->
						</logic:equal>
					<!-- / #gesecond-complete-message-area --></div>
					
					<div class="gesecond-form-footer-A01">
						<div class="gesecond-form-footer-center" onclick="javascript:btnSubmit('NEX');">
							<input type="button" value="続けて審査申込を行う" />
						<!-- / .gesecond-form-footer-center --></div>
					<!-- / .gesecond-form-footer-A01 --></div>
				</html:form>
				<!-- /gesecond-structure-content --></div>
		<!-- / #gesecond-main-area .gesecond-structure --></div>
	<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
	
	<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
	<jsp:include page="IncludeFooterNew.jsp"></jsp:include>
</body>
</html>
<script language="JavaScript">
   document.oncontextmenu=new Function("event.returnValue=false;"); 
</script>
<script language="JavaScript">
/**********************************************************************
 * 関数名	：btnSubmit()
 * 引数		：flag
 * 戻り値	：なし 
 * 機能説明	： submit処理function. 
 **********************************************************************/
function btnSubmit(flag) {
	//次へボタンを押す
	if (flag == 'NEX') {
	
		//google analytics トラッキング 20140424
		sendEvents( "geEventCommon" ,"「続けて審査申込を行う」ボタンを押下");
		//google analytics トラッキング 20140424
	
		document.forms["A026Form"].elements["mode"].value = flag;
		loadingWrapper();
		document.forms["A026Form"].submit();	
	} else if(flag == 'SVIEW') {
	
		//google analytics トラッキング 20140424
		sendEvents( "geEventCommon" ,"「申込内容・契約手続」リンクを押下");
		//google analytics トラッキング 20140424
	
		document.forms["A026Form"].action = "A007.do?mode=INI";
		loadingWrapper();
		document.forms["A026Form"].submit();	
	}
}
</script>