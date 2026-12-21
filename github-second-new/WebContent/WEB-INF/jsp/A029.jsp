<%
//Classification: GE Confidential
/**
*
* File Name: A029.jsp (ＷＥＢ申込(申込内容確認)jsp)
*　　　　 
* Created: 2008/7/25
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 23:04:36 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.3 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/25		TengXiaoJun		新規作成
*	2.0		2009/9/23		CHENXF		電話申込（申込内容確認）
*	3.0		2009/9/24		WANGZHEN		電話申込（申込内容確認）
*	4.0		2010/04/08		HUDONG			ITO対応（WEB申込－企業情報入力）
*	5.0		2010/04/27		HUDONG			ITO対応（WEB申込－物件情報入力）
*	6.0		2010/04/27		JiangYun		電話申込（物件情報入力-受付日時項目追加対応）
*	7.0		2010/05/25		HUDONG			ITO対応（WEB申込－20100525変更）
*	8.0		2010/06/15		HUDONG			ITO対応（WEBサービス－実装UNT002）
*	9.0		2012/06/22		HUDONG			TDB引用
*	10.0	2012/08/24		WangYuanShen	GEA_SECOND改善
*	11.0    2012/09/28		YangGuang    	GEA_SECOND改善
*	12.0    2013/01/21		SunJiaYang    	サーバのチェックメッセジー内容表示位置調整
*	13.0	2014/04/04		SunJiaYang    	GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します
*	14.0	2014/05/29		SunJiaYang		GEA3_SECOND No.27:申込コメント・納品予定日を追加します
*	14.1	2017/01/05		DongZhengang	項目「法人番号」と項目「ダンズナンバー」を追加します
**/
%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ page import="jp.co.gesc.base.constant.SystemConstant"%>
<%@ page import="jp.co.gesc.base.util.StringUtil"%>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@ taglib uri = "/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<!DOCTYPE html>
<html lang="ja">
	<head>
		<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
		<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 		<title>審査申込 入力内容確認 | SMFLキャピタル SECOND PLUS</title> -->
		<title>審査申込 入力内容確認 | 三井住友ファイナンス＆リース SECOND PLUS</title>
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
		<script language="JavaScript" src="js/A029.js"></script>
		<SCRIPT language="JavaScript" src="js/CommonFunction.js"></SCRIPT>
		
		<!--[if lt IE 9]>
		<script src="js/html5.js"></script>
		<![endif]-->
		<script language="JavaScript">
			/** ankUkehou */
			ankUkehou = <%=SystemConstant.ANKUKEHOU_WEB %>;
			
		</script>
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->
	
	</head>
	<body id="web-application-04">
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
				<html:form action="/A029.do">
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
					<!-- ADD BY CHENXF FOR 電話申込（申込内容確認） START 2009/9/23-->
					<html:hidden name="CommonForm" property="a026vo01.storeUserName"/>
					<html:hidden name="CommonForm" property="a026vo01.ankUkehou"/>
					<!-- ADD BY CHENXF FOR 電話申込（申込内容確認） END 2009/9/23 -->
					<!-- ADD BY JIANGYUN FOR 電話申込（企業情報入力） START 2010/4/15-->
					<html:hidden name="CommonForm" property="a026vo01.ukeYear"/>
					<html:hidden name="CommonForm" property="a026vo01.ukeMonth"/>
					<html:hidden name="CommonForm" property="a026vo01.ukeDay"/>
					<html:hidden name="CommonForm" property="a026vo01.ukeHour"/>
					<html:hidden name="CommonForm" property="a026vo01.ukeMinute"/>
					<!-- ADD BY JIANGYUN FOR 電話申込（企業情報入力） END 2010/4/15-->
					<html:hidden name="CommonForm" property="a026vo01.ankyoshinoFlag"/>
					<html:hidden name="CommonForm" property="a026vo01.resetFlag"/>
					<html:hidden name="CommonForm" property="a026vo01.ankJudgeResultNotice"/>
					<html:hidden name="CommonForm" property="a026vo01.ankJudgeResultNotice2"/>
					<html:hidden name="CommonForm" property="a026vo01.ankContractOutputFlg"/>
					<!-- 【WEB申込 企業情報入力】 -->
					<html:hidden name="CommonForm" property="a027vo01.ankwebmouniu"/>
					<html:hidden name="CommonForm" property="a027vo01.ankwebmouniuName"/>
					<html:hidden name="CommonForm" property="a027vo01.hojin"/>
					<html:hidden name="CommonForm" property="a027vo01.denwa1"/>
					<html:hidden name="CommonForm" property="a027vo01.denwa2"/>
					<html:hidden name="CommonForm" property="a027vo01.denwa3"/>
					<html:hidden name="CommonForm" property="a027vo01.hojinName"/>
					<html:hidden name="CommonForm" property="a027vo01.tdbcd"/>
					<html:hidden name="CommonForm" property="a027vo01.tdbcdHidden"/>
					<html:hidden name="CommonForm" property="a027vo01.ankKeiTelNoForTDB"/>
					<html:hidden name="CommonForm" property="a027vo01.isAlertNoFind"/>
					<html:hidden name="CommonForm" property="a027vo01.isPopWIn"/>
					<html:hidden name="CommonForm" property="a027vo01.kokno"/>
					<html:hidden name="CommonForm" property="a027vo01.applicantNo"/>
					<html:hidden name="CommonForm" property="a027vo01.sumCd"/>
					<html:hidden name="CommonForm" property="a027vo01.citationFlg"/>
					<html:hidden name="CommonForm" property="a027vo01.typeSelectName"/>
					<html:hidden name="CommonForm" property="a027vo01.typeSelect"/>
					<html:hidden name="CommonForm" property="a027vo01.stateSelectName"/>
					<html:hidden name="CommonForm" property="a027vo01.stateSelect"/>
					<html:hidden name="CommonForm" property="a027vo01.canPress"/>
					<html:hidden name="CommonForm" property="a027vo01.hiKoKbn"/>
					<html:hidden name="CommonForm" property="a027vo01.hiKoKbnHidden"/>
					<html:hidden name="CommonForm" property="a027vo01.hoKoZgKbn"/>
					<html:hidden name="CommonForm" property="a027vo01.hoKoZgKbnHidden"/>
					<html:hidden name="CommonForm" property="a027vo01.keiNam_N"/>
					<html:hidden name="CommonForm" property="a027vo01.keiNam"/>
					<html:hidden name="CommonForm" property="a027vo01.keiTelNo"/>
					<html:hidden name="CommonForm" property="a027vo01.keiTelNo1"/>
					<html:hidden name="CommonForm" property="a027vo01.keiTelNo2"/>
					<html:hidden name="CommonForm" property="a027vo01.keiTelNo3"/>
					<html:hidden name="CommonForm" property="a027vo01.zipNo"/>
					<html:hidden name="CommonForm" property="a027vo01.zipNo1"/>
					<html:hidden name="CommonForm" property="a027vo01.zipNo2"/>
					<!-- ADD BY HUDONG 20100408 FOR ITO START -->
					<html:hidden name="CommonForm" property="a027vo01.shikucd"/>
					<!-- ADD BY HUDONG 20100408 FOR ITO END -->
					<html:hidden name="CommonForm" property="a027vo01.keiJuSho_N"/>
					<html:hidden name="CommonForm" property="a027vo01.keiJuSho_N1"/>
					<html:hidden name="CommonForm" property="a027vo01.keiJuSho_N2"/>
					<html:hidden name="CommonForm" property="a027vo01.keiJuSho_N3"/>
					<html:hidden name="CommonForm" property="a027vo01.keiJuSho"/>
					<html:hidden name="CommonForm" property="a027vo01.keiJuSho1"/>
					<html:hidden name="CommonForm" property="a027vo01.keiJuSho2"/>
					<html:hidden name="CommonForm" property="a027vo01.keiJuSho3"/>
					<html:hidden name="CommonForm" property="a027vo01.setSuDate"/>
					<html:hidden name="CommonForm" property="a027vo01.setSuYmd"/>
					<html:hidden name="CommonForm" property="a027vo01.setSuYmd_Year"/>
					<html:hidden name="CommonForm" property="a027vo01.setSuYmd_Month"/>
					<html:hidden name="CommonForm" property="a027vo01.shiHonKinDisp"/>
					<html:hidden name="CommonForm" property="a027vo01.shiHonKin"/>
					<html:hidden name="CommonForm" property="a027vo01.nenShoDisp"/>
					<html:hidden name="CommonForm" property="a027vo01.nenSho"/>
					<html:hidden name="CommonForm" property="a027vo01.daiNam_N"/>
					<html:hidden name="CommonForm" property="a027vo01.daiNam_N1"/>
					<html:hidden name="CommonForm" property="a027vo01.daiNam_N2"/>
					<html:hidden name="CommonForm" property="a027vo01.daiNam"/>
					<html:hidden name="CommonForm" property="a027vo01.daiNam1"/>
					<html:hidden name="CommonForm" property="a027vo01.daiNam2"/>
					<html:hidden name="CommonForm" property="a027vo01.strTanCd"/>
					<html:hidden name="CommonForm" property="a027vo01.steTanNm"/>
					<!-- ADD BY HUDONG 20100615 FOR ITO START -->
					<html:hidden name="CommonForm" property="a027vo01.acc_cd"/>
					<!-- ADD BY HUDONG 20100615 FOR ITO END -->
					
					<!-- 【WEB申込 物件情報入力】 -->
					<html:hidden name="CommonForm" property="a027vo01.hinNemOption1"/>
					<html:hidden name="CommonForm" property="a027vo01.hinNemOption2"/>
					<html:hidden name="CommonForm" property="a027vo01.hinNemOption3"/>
					<html:hidden name="CommonForm" property="a027vo01.hinBan1"/>
					<html:hidden name="CommonForm" property="a027vo01.hinBan2"/>
					<html:hidden name="CommonForm" property="a027vo01.hinBan3"/>
					<html:hidden name="CommonForm" property="a027vo01.hinNam1"/>
					<html:hidden name="CommonForm" property="a027vo01.hinNam2"/>
					<html:hidden name="CommonForm" property="a027vo01.hinNam3"/>
					<html:hidden name="CommonForm" property="a027vo01.soGak"/>
					<html:hidden name="CommonForm" property="a027vo01.hinKbn1"/>
					<html:hidden name="CommonForm" property="a027vo01.hinNam1Cmb"/>
					<html:hidden name="CommonForm" property="a027vo01.hinNam1Inp"/>
					<html:hidden name="CommonForm" property="a027vo01.kata1"/>
					<html:hidden name="CommonForm" property="a027vo01.su1"/>
					<html:hidden name="CommonForm" property="a027vo01.hinKbn2"/>
					<html:hidden name="CommonForm" property="a027vo01.hinNam2Cmb"/>
					<html:hidden name="CommonForm" property="a027vo01.hinNam2Inp"/>
					<html:hidden name="CommonForm" property="a027vo01.kata2"/>
					<html:hidden name="CommonForm" property="a027vo01.su2"/>
					<html:hidden name="CommonForm" property="a027vo01.hinKbn3"/>
					<html:hidden name="CommonForm" property="a027vo01.hinNam3Cmb"/>
					<html:hidden name="CommonForm" property="a027vo01.hinNam3Inp"/>
					<html:hidden name="CommonForm" property="a027vo01.kata3"/>
					<html:hidden name="CommonForm" property="a027vo01.su3"/>
					<html:hidden name="CommonForm" property="a027vo01.sechiKbn"/>
					<!-- ADD BY HUDONG 20100427 FOR ITO START -->
					<html:hidden name="CommonForm" property="a027vo01.sechizipNo"/>
					<html:hidden name="CommonForm" property="a027vo01.sechizipNo1"/>
					<html:hidden name="CommonForm" property="a027vo01.sechizipNo2"/>
					<html:hidden name="CommonForm" property="a027vo01.sechishikucd"/>
					<html:hidden name="CommonForm" property="a027vo01.sechiJuSho_N"/>
					<html:hidden name="CommonForm" property="a027vo01.sechiJuSho_N1"/>
					<html:hidden name="CommonForm" property="a027vo01.sechiJuSho_N2"/>
					<html:hidden name="CommonForm" property="a027vo01.sechiJuSho_N3"/>
					<html:hidden name="CommonForm" property="a027vo01.sechiJuSho"/>
					<html:hidden name="CommonForm" property="a027vo01.sechiJuSho1"/>
					<html:hidden name="CommonForm" property="a027vo01.sechiJuSho2"/>
					<html:hidden name="CommonForm" property="a027vo01.sechiJuSho3"/>
					<!-- ADD BY HUDONG 20100427 FOR ITO END -->
					<html:hidden name="CommonForm" property="a027vo01.kiKan"/>
					<html:hidden name="CommonForm" property="a027vo01.ketTak"/>
					<html:hidden name="CommonForm" property="a027vo01.knTak"/>
					<html:hidden name="CommonForm" property="a027vo01.inputMoney"/>
					<html:hidden name="CommonForm" property="a027vo01.knTakDisp"/>
					<html:hidden name="CommonForm" property="a027vo01.ketTakDisp"/>
					<html:hidden name="CommonForm" property="a027vo01.soGakDisp"/>
					<!-- ADD BY HUDONG FOR TDB引用 START 2012/6/22 -->
					<html:hidden name="CommonForm" property="a027vo01.syoZaiTiiSitaNa"/>
					<!-- ADD BY HUDONG FOR TDB引用 END 2012/6/22 -->
					
					<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/29 Start-->
					<html:hidden name="CommonForm" property="a027vo01.nouDt"/>
					<html:hidden name="CommonForm" property="a027vo01.busCmt"/>
					<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/29 End-->

					<!-- ADD BY DongZhengang FOR AMLプロセス 20170105 START -->
					<html:hidden name="CommonForm" property="a027vo01.corporateNumber"/>
					<html:hidden name="CommonForm" property="a027vo01.dunsNo"/>
					<html:hidden name="CommonForm" property="a027vo01.isInputTelFromTSRSearch"/>
					<html:hidden name="CommonForm" property="a027vo01.hojinNameSearch"/>
					<html:hidden name="CommonForm" property="a027vo01.knjtkk1"/>
					<html:hidden name="CommonForm" property="a027vo01.denwa1Search"/>
					<html:hidden name="CommonForm" property="a027vo01.denwa2Search"/>
					<html:hidden name="CommonForm" property="a027vo01.denwa3Search"/>
					<!-- ADD BY DongZhengang FOR AMLプロセス 20170105 END -->

					<html:hidden name="CommonForm" property="mode"/>
					<div id="gesecond-main-area-header">
						<header id="gesecond-heading-lvl01">
							<h1><img src="images/h1_ttl_01.png" alt="審査申込" /></h1>
						</header>
						<div id="gesecond-topic-path-A01" class="gesecond-step-04">
							<ul>
								<li id="gesecond-step-text-01">ご担当者様情報確認</li>
								<li id="gesecond-step-text-02">企業情報入力</li>
								<li id="gesecond-step-text-03">物件情報入力</li>
								<li id="gesecond-step-text-04"><em>入力内容確認</em></li>
								<li id="gesecond-step-text-05">申込完了</li>
							</ul>
						<!-- / #gesecond-topic-path-A02 --></div>
					<!-- / #gesecond-main-area-header --></div>
					
					<p class="gesecond-normal">申込内容にお間違いがないか確認してください</p>
					<jsp:include page="showErrorMessage.jsp"></jsp:include>
					<header class="gesecond-heading-lvl02">
						<h2>ご担当者様情報</h2>
					</header>
					<div class="gesecond-basic-panel-A01">
						<div class="gesecond-basic-panel-A01-content">
							<div class="gesecond-basic-panel-A01-content-inner">
							
								<ul class="gesecond-form-data-list-A02 gesecond-form-data-title-133">
									<logic:equal name="CommonForm" property="a026vo01.ankUkehou" value="<%=SystemConstant.ANKUKEHOU_WEB %>">
										<li>
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">アカウント名</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="CommonForm" property="a026vo01.userName"/></span>
												</dd>
											</dl>
											</li>
										
										<li>
										
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title">案件担当者名</dt>
											<dd class="gesecond-form-data-contents">
												<span class="gesecond-form-data"><bean:write name="CommonForm" property="a026vo01.storeUserName"/></span>
											</dd>
										</dl>
										</li>
										
										<li class="gesecond-full-length">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">メールアドレス</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="CommonForm" property="a026vo01.userMail"/></span>
												</dd>
												<!-- MOD BY CuiShunlin FOR WEB申込＋メール送信 START 2012/9/11-->
												<logic:notEmpty name="CommonForm" property="a026vo01.userMail2">
												<dd class="gesecond-form-data-contents gesecond-with-border-top">
													<span class="gesecond-form-data"><bean:write name="CommonForm" property="a026vo01.userMail2"/></span>
												</dd>
												</logic:notEmpty>
												<!-- MOD BY CuiShunlin FOR WEB申込＋メール送信 END 2012/9/11-->
											</dl>
										</li>
									</logic:equal>
									
									<logic:notEqual name="CommonForm" property="a026vo01.ankUkehou" value="<%=SystemConstant.ANKUKEHOU_WEB %>">
										<li>
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">お取扱店ご担当者</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="CommonForm" property="a026vo01.storeUserName"/></span>
												</dd>
											</dl>
											</li>
										
										<li>
										
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">受付方法</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="CommonForm" property="a026vo01.ankUkehouDisp"/></span>
												</dd>
											</dl>
										</li>
										
										
										<li class="gesecond-full-length">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">申込受付時間</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data">
														<bean:define id="strMM" name="CommonForm" property="a026vo01.ukeMonth" type="String" />
														<bean:define id="strDD" name="CommonForm" property="a026vo01.ukeDay" type="String" />
														<bean:define id="strHH" name="CommonForm" property="a026vo01.ukeHour" type="String" />
														<bean:define id="strMit" name="CommonForm" property="a026vo01.ukeMinute" type="String" />
														<%String strTemp = strMM.trim()+strDD.trim()+strHH.trim()+strMit.trim();%>
														<%if (strTemp.length()!=0) { 
															strMM = StringUtil.zeroPadding(strMM.trim(),2);
															strDD= StringUtil.zeroPadding(strDD.trim(),2);
															strHH= StringUtil.zeroPadding(strHH.trim(),2);
															strMit= StringUtil.zeroPadding(strMit.trim(),2);%>
															<bean:write name="CommonForm" property="a026vo01.ukeYear"></bean:write>/<%=strMM %>/<%=strDD %>
															&nbsp;&nbsp;&nbsp;<%=strHH %>:<%=strMit %>
														<%} %>
													</span>
												</dd>

											</dl>
										</li>
									</logic:notEqual>
								</ul>
							
							<!-- / .gesecond-basic-panel-A01-content-inner --></div>
						<!-- / .gesecond-basic-panel-A01-content --></div>
					<!-- / .gesecond-basic-panel-A01 --></div>
					
					<header class="gesecond-heading-lvl02">
						<h2>企業情報</h2>
					</header>
					<div class="gesecond-basic-panel-A01">
						<div class="gesecond-basic-panel-A01-content">
							<div class="gesecond-basic-panel-A01-content-inner">
							
								<ul class="gesecond-form-data-list-A02 gesecond-form-data-title-133">
								
									<li>
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title">取引種類</dt>
											<dd class="gesecond-form-data-contents">
												<span class="gesecond-form-data"><bean:write name="CommonForm" property="a027vo01.typeSelectName"/></span>
											</dd>
										</dl>
									</li>
									
									
									<li>
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title">申込形態</dt>
											<dd class="gesecond-form-data-contents">
												<span class="gesecond-form-data"><bean:write name="CommonForm" property="a027vo01.stateSelectName"/></span>
											</dd>
										</dl>
									</li>
									
									<li>
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title">入力方法</dt>
											<dd class="gesecond-form-data-contents">
												<span class="gesecond-form-data"><bean:write name="CommonForm" property="a027vo01.ankwebmouniuName"/></span>
											</dd>
										</dl>
									</li>
									
									<logic:equal name="CommonForm" property="a027vo01.ankwebmouniu" value="2">
										<li>
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">企業コード</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="CommonForm" property="a027vo01.tdbcd"/></span>
												</dd>
											</dl>
										</li>
									</logic:equal>
									<!-- 
									<li class="gesecond-full-length">
									
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title">法人呼称</dt>
											<dd class="gesecond-form-data-contents">
												<span class="gesecond-form-data"><bean:write name="CommonForm" property="a027vo01.hiKoKbn"/></span>
											</dd>
										</dl>
									</li>
									 -->
									<li class="gesecond-full-length">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title">契約法人名</dt>
											<dd class="gesecond-form-data-contents">
												<div class="gesecond-data-field-group">
													<div class="gesecond-data-field gesecond-width-310">
														<span class="gesecond-form-data"><bean:write name="CommonForm" property="a027vo01.keiNamDisp"/></span>
													<!-- / .gesecond-data-field --></div>
													<logic:notEqual name="CommonForm" property="a027vo01.ankwebmouniu" value="2">
														<div class="gesecond-data-field gesecond-width-310">
															<dl class="gesecond-form-definition-B01">
																<dt>（法人名ｶﾅ）</dt>
																<dd>
																	<span class="gesecond-form-data"><bean:write name="CommonForm" property="a027vo01.keiNam"/></span>
																</dd>
															</dl>
														<!-- / .gesecond-data-field --></div>
													</logic:notEqual>
												<!-- / .gesecond-data-field-group --></div>
											</dd>
										</dl>
									</li>
									
									
									<li>
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title">代表電話番号</dt>
											<dd class="gesecond-form-data-contents">
												<span class="gesecond-form-data"><bean:write name="CommonForm" property="a027vo01.keiTelNo"/></span>
											</dd>
										</dl>
									</li>
									
									<logic:notEqual name="CommonForm" property="a027vo01.ankwebmouniu" value="2">
										<li>
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">郵便番号</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="CommonForm" property="a027vo01.zipNo"/></span>
												</dd>
											</dl>
										</li>
									</logic:notEqual>
									
									<li class="gesecond-full-length">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title">住所</dt>
											<dd class="gesecond-form-data-contents">
												<div class="gesecond-data-field-group">
													<div class="gesecond-data-field gesecond-width-310">
														<span class="gesecond-form-data"><bean:write name="CommonForm" property="a027vo01.keiJuSho_N"/></span>
													<!-- / .gesecond-data-field --></div>
													<logic:notEqual name="CommonForm" property="a027vo01.ankwebmouniu" value="2">
														<div class="gesecond-data-field">
															<dl class="gesecond-form-definition-B01">
																<dt>（ﾌﾘｶﾞﾅ）</dt>
																<dd>
																	<span class="gesecond-form-data gesecond-width-380"><bean:write name="CommonForm" property="a027vo01.keiJuSho"/></span>
																</dd>
															</dl>
														<!-- / .gesecond-data-field --></div>
													</logic:notEqual>
												<!-- / .gesecond-data-field-group --></div>
											</dd>
										</dl>
									</li>
								</ul>						
							<!-- / .gesecond-basic-panel-A01-content-inner --></div>
						<!-- / .gesecond-basic-panel-A01-content --></div>
					<!-- / .gesecond-basic-panel-A01 --></div>
										
					<header class="gesecond-heading-lvl02">
						<h2>物件情報</h2>
					</header>
					<div class="gesecond-basic-panel-A01">
						<div class="gesecond-basic-panel-A01-content">
							<div class="gesecond-basic-panel-A01-content-inner">
								<ul class="gesecond-form-data-list-A02 gesecond-form-data-title-133 gesecond-housing-info-unit">
									<logic:iterate id="item" name="CommonForm" property="a027vo01.bukkenList" indexId="index">
									<logic:present name="item">
										<bean:define id="bukkenIndex">a027vo01.bukkenList[<%=index%>]</bean:define>
										<input type="hidden" id="hiddenPrice" name='<%=bukkenIndex%>.price' value='<bean:write name="item" property="price"/>'/>
										<input type="hidden" id="hiddenhHinKbn" name='<%=bukkenIndex%>.hinKbn' value='<bean:write name="item" property="hinKbn"/>'/>
										<input type="hidden" id="hiddenhHinKbnNm" name='<%=bukkenIndex%>.hinKbnNm' value='<bean:write name="item" property="hinKbnNm"/>'/>
										<input type="hidden" id="hiddenHinCd" name='<%=bukkenIndex%>.hinCd' value='<bean:write name="item" property="hinCd"/>'/>
										<input type="hidden" id="hiddenHinNm" name='<%=bukkenIndex%>.hinNm' value='<bean:write name="item" property="hinNm"/>'/>
										<input type="hidden" id="freeInputText" name='<%=bukkenIndex%>.freeInput' value='<bean:write name="item" property="freeInput"/>'/>
						
										<input type="hidden" id="makerNmText" name='<%=bukkenIndex%>.makerNm' value='<bean:write name="item" property="makerNm"/>'/>
										<input type="hidden" id="kataText" name='<%=bukkenIndex%>.kata' value='<bean:write name="item" property="kata"/>'/>
										<input type="hidden" id="manufacturingNoText" name='<%=bukkenIndex%>.manufacturingNo' value='<bean:write name="item" property="manufacturingNo"/>'/>
										<input type="hidden" id="hinNumText" name='<%=bukkenIndex%>.hinNum' value='<bean:write name="item" property="hinNum"/>'/>
										<input type="hidden" id="hiddenSechiKbn" name='<%=bukkenIndex%>.sechiKbn' value='<bean:write name="item" property="sechiKbn"/>'/>
										<input type="hidden" id="hiddenSechiKbnNm" name='<%=bukkenIndex%>.sechiKbnNm' value='<bean:write name="item" property="sechiKbnNm"/>'/>
										<input type="hidden" name='<%=bukkenIndex%>.sechishikucd' value='<bean:write name="item" property="sechishikucd"/>'/>
										<input type="hidden" id="sechizipNo1Text" name='<%=bukkenIndex%>.sechizipNo1' value='<bean:write name="item" property="sechizipNo1"/>'/>
										<input type="hidden" id="sechizipNo2Text" name='<%=bukkenIndex%>.sechizipNo2' value='<bean:write name="item" property="sechizipNo2"/>'/>
										<input type="hidden" name='<%=bukkenIndex%>.sechizipNo' value='<bean:write name="item" property="sechizipNo"/>'/>
										<input type="hidden" name='<%=bukkenIndex%>.sechiJuShoKanji' value='<bean:write name="item" property="sechiJuShoKanji"/>'/>
										<input type="hidden" id="sechiJuShoDetailText" name='<%=bukkenIndex%>.sechiJuShoDetail' value='<bean:write name="item" property="sechiJuShoDetail"/>'/>
										<li>
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">商品区分</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="item" property="kbnNam"/></span>
												</dd>
											</dl>
										</li>
										
										<li>
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">商品名</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data">
														<logic:notEqual name="item" property="hinNm" value="<%=SystemConstant.STRMSG_HINNAM1CMB_OTHER_NM%>">
															<bean:write name="item" property="hinNm"/>
														</logic:notEqual>
														<logic:equal name="item" property="hinNm" value="<%=SystemConstant.STRMSG_HINNAM1CMB_OTHER_NM%>">
															<bean:write name="item" property="freeInput"/>
														</logic:equal>
													</span>
												</dd>
											</dl>
										</li>
										<li>
											<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
												<dt class="gesecond-form-data-title">メーカー[任意]</dt>
												<dd class="gesecond-form-data-contents">
												<span class="gesecond-form-data"><bean:write name="item" property="makerNm"/>&nbsp;</span>
												</dd>
											</dl>
										</li>
										<li>
											<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
												<dt class="gesecond-form-data-title">型式[任意]</dt>
												<dd class="gesecond-form-data-contents">
												<span class="gesecond-form-data"><bean:write name="item" property="kata"/>&nbsp;</span>
												</dd>
											</dl>
										</li>
										<li >
											<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
												<dt class="gesecond-form-data-title">製造番号[任意]</dt>
												<dd class="gesecond-form-data-contents">
												<span class="gesecond-form-data"><bean:write name="item" property="manufacturingNo"/>&nbsp;</span>
												</dd>
											</dl>
										</li>
										<li >
											<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title">数量</dt>
											<dd class="gesecond-form-data-contents">
											<span class="gesecond-form-data"><bean:write name="item" property="hinNum"/>&nbsp;</span>
											</dd>
											</dl>
										</li>
								
									<logic:equal name="item" property="sechiKbn" value="<%=SystemConstant.STRMSG_SECHIJUSHO_SAME %>">
										<li class="gesecond-full-length1">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">設置場所</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="item" property="sechiKbnDisp"/></span>
												</dd>
											</dl>
										</li>
									</logic:equal>
								
									<logic:equal name="item" property="sechiKbn" value="<%=SystemConstant.STRMSG_SECHIJUSHO_DIFF %>">
										<li class="gesecond-full-length">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">設置場所</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="item" property="sechiKbnDisp"/></span>
												</dd>
											</dl>
										</li>
										
										<li class="gesecond-full-length">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">郵便番号</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="item" property="sechizipNo1"/>-<bean:write name="item" property="sechizipNo2"/></span>
												</dd>
											</dl>
										</li>
										
										<li class="gesecond-full-length1">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">住所</dt>
												<dd class="gesecond-form-data-contents">
													<div class="gesecond-data-field-group">
														<div class="gesecond-data-field gesecond-width-310">
															<span class="gesecond-form-data"><bean:write name="item" property="sechiJuShoDetailHidden"/></span>
														<!-- / .gesecond-data-field --></div>
														<div class="gesecond-data-field">
															<!--
															<dl class="gesecond-form-definition-B01">
																<dt>（フリガナ）</dt>
																<dd>
																	<span class="gesecond-form-data gesecond-width-380"><bean:write name="CommonForm" property="a027vo01.sechiJuShoDisp"/></span>
																</dd>
															</dl>
															-->
														<!-- / .gesecond-data-field --></div>
													<!-- / .gesecond-data-field-group --></div>
												</dd>
											</dl>
										</li>
									</logic:equal>
									</logic:present>
									</logic:iterate>
									<logic:equal name="CommonForm" property="a027vo01.typeSelect" value="1">
										<li class="gesecond-full-length">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">月額リース料</dt>
												<dd class="gesecond-form-data-contents">
													<logic:equal name="CommonForm" property="a027vo01.priceRadioValue" value="1">
														<span class="gesecond-form-data"><bean:write name="CommonForm" property="a027vo01.ketTakDisp"/>（税抜）</span>
													</logic:equal>
												</dd>
											</dl>
										</li>
										
										<li class="gesecond-full-length">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">リース期間</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="CommonForm" property="a027vo01.leaseKikanDisp"/></span>
												</dd>
											</dl>
										</li>
										
										<li class="gesecond-full-length">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">リース料総額</dt>
												<dd class="gesecond-form-data-contents">
													<logic:equal name="CommonForm" property="a027vo01.priceRadioValue" value="1">
														<span class="gesecond-form-data"><bean:write name="CommonForm" property="a027vo01.soGakDisp"/>（税抜）</span>
													</logic:equal>
												</dd>
											</dl>
										</li>
										
										<!-- Mod By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/29 -->
										<li class="gesecond-full-length1">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">物件価格合計</dt>
												<dd class="gesecond-form-data-contents">
													<logic:equal name="CommonForm" property="a027vo01.priceRadioValue" value="2">
														<span class="gesecond-form-data"><bean:write name="CommonForm" property="a027vo01.knTakDisp"/>（税抜）</span>
													</logic:equal>
												</dd>
											</dl>
										</li>
									</logic:equal>
									<logic:equal name="CommonForm" property="a027vo01.typeSelect" value="2">
										<!-- Mod By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/29 Start -->
										<li class="gesecond-full-length1">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">物件価格合計</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="CommonForm" property="a027vo01.knTakDisp"/>（税込）</span>
												</dd>
											</dl>
										</li>
										
										<li>
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">支払回数</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="CommonForm" property="a027vo01.loanKikanDisp"/></span>
												</dd>
											</dl>
										</li>
									</logic:equal>
									<html:hidden name="A026Form" property="ankFaxRenkbnflgHidden" ></html:hidden>	
									<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/29 -->
									<li class="gesecond-full-length1">
											<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
												<dt class="gesecond-form-data-title">納品予定日[任意]</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="CommonForm" property="a027vo01.nouDt"/></span>
												</dd>
											</dl>
									</li>
									<logic:notEqual name="CommonForm" property="a026vo01.ankUkehou" value="<%=SystemConstant.ANKUKEHOU_WEB %>">
										<li class="gesecond-full-length1">
											<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
												<dt class="gesecond-form-data-title">コメント[任意]</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="CommonForm" property="a027vo01.busCmt"/></span>
												</dd>
											</dl>
										</li>
									</logic:notEqual>
									<logic:equal name="CommonForm" property="a026vo01.ankUkehou" value="<%=SystemConstant.ANKUKEHOU_WEB %>">
										<li class="gesecond-full-length">
											<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
													<dt class="gesecond-form-data-title">コメント[任意]</dt>
													<dd class="gesecond-form-data-contents">
														<span class="gesecond-form-data"><bean:write name="CommonForm" property="a027vo01.busCmt"/></span>
													</dd>
											</dl>
										</li>
									</logic:equal>	
									<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/29 End -->
									<logic:notEqual name="CommonForm" property="a026vo01.ankUkehou" value="<%=SystemConstant.ANKUKEHOU_WEB %>">	
										<li class="gesecond-full-length">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title-B01">申込コメント</dt>
												<dd class="gesecond-form-data-contents-B01">
													<span class="gesecond-form-data-A01"><html:text name="CommonForm" property="a026vo01.knjMouCmt" styleClass="validate chkzenkaku chkzenkaku" size="45" styleId="knjMouCmt" maxlength="20" onblur="javascript:this.value = ByteToDoubleByte(this.value);"/>（全角20桁）</span>
													<logic:notEmpty name="errorsMOUCMT">
															<logic:iterate id="errorMOUCMT" name="errorsMOUCMT">														
																	<p class="gesecond-error"><bean:write name="errorMOUCMT"/></p>
															</logic:iterate>
													</logic:notEmpty>
													<logic:equal name="CommonForm" property="a027vo01.ankFaxRenkbnflg" value="1">
														<span class="gesecond-form-data-A02"><html:checkbox property="ankFaxRenkbnFlg" value="1"/>オートファックスを送信しない（審査結果FAXを送信しない場合はチェック）</span>
													</logic:equal>
												</dd>
											</dl>
										</li>
									</logic:notEqual>			
								</ul>
							
							<!-- / .gesecond-basic-panel-A01-content-inner --></div>
						<!-- / .gesecond-basic-panel-A01-content --></div>
					<!-- / .gesecond-basic-panel-A01 --></div>
					
					
					<div class="gesecond-form-footer-A01">
						<div class="gesecond-form-footer-left" onclick="javascript:btnSubmit('BAK');">
							<input type="button" style="color:#D3D3D3;" value="物件情報入力へ" />
						<!-- / .gesecond-form-footer-left --></div>
						
						<div class="gesecond-form-footer-right" onclick="javascript:btnSubmit('UPD');">
							<input type="button" value="申込完了" />
						<!-- / .gesecond-form-footer-right --></div>
					<!-- / .gesecond-form-footer-A01 --></div>
				
				</html:form>
			<!-- /gesecond-structure-content --></div>
		<!-- /gesecond-structure --></div>
		<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
		
		<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
		<jsp:include page="IncludeFooterNew.jsp"></jsp:include>
	</body>
</html>