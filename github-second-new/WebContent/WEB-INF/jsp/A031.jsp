<%
//Classification: GE Confidential
/**
*
* File Name: A031.jsp (ＷＥＢ申込(申込情報変更)jsp)
*　　　　 
* Created: 2012/9/15
* Original Author: CuiShunlin(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:45:59 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/9/15		CuiShunlin		新規作成
*	2.0		2013/3/13		SunJiaYang		追加した物件の設置先住所は「お客様住所」でプリセット
*   3.0     2013/11/18      LIQIANG         審査結果一覧（既存申込改修)
*	4.0     2014/05/28		SunJiaYang		GEA3_SECOND No.27:申込コメント・納品予定日を追加します
**/
%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ page import="jp.co.gesc.base.constant.SystemConstant"%>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@ taglib uri = "/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<!DOCTYPE html>
<html lang="ja">
<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 	<title>申込情報変更 | SMFLキャピタル SECOND PLUS</title> -->
	<title>申込情報変更 | 三井住友ファイナンス＆リース SECOND PLUS</title>
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
	
	<link rel="stylesheet" href="css/base.structure.css">
	<link rel="stylesheet" href="css/base.component.css">
	<link rel="stylesheet" href="css/mod_parts.css">
	<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 -->
	<link rel="stylesheet" href="css/system.css">
	<!--[if IE]>
	<link rel="stylesheet" href="css/ie.css">
	<![endif]-->

	<script src="js/tracking.js"></script>
	<script src="js/jquery-1.7.2.min.js"></script>
	<!-- +localScript -->
	<script src="js/inputSelector.js"></script>
	<!-- +/localScript -->
	
	<script src="js/jquery.ah-placeholder.js"></script>
	
	<script language="JavaScript" src="js/CommonFunction.js"></script>
	<script src="js/ui.js"></script>
	<script language="JavaScript" src="js/A031.js"></script>
	<!--[if lt IE 9]>
	<script src="js/html5.js"></script>
	<![endif]-->
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->
	<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 Start -->
	<SCRIPT language="JavaScript" src="js/utils.js"></SCRIPT>
	<SCRIPT language="JavaScript" src="js/calendar.js"></SCRIPT>
	<SCRIPT language="JavaScript" src="js/calendar-setup.js"></SCRIPT>
	<SCRIPT language="JavaScript" src="js/calendar-en.js"></SCRIPT>
	<SCRIPT language="JavaScript" src="js/tooltips.js"></SCRIPT>
	<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 End -->
	
	<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 Start-->
	<script language="JavaScript">
		$(document).ready(function(){
			if(navigator.userAgent.indexOf("MSIE 8.0")>0 || navigator.userAgent.indexOf("MSIE 9.0")>0){
				ChangeColor();
				ChangToHolder();
				$("#dateOfnouhin").focusin(function() {
					if($(this).val() == "YYYY/MM/DD"){
						$(this).val("");
						ChangeColor();
					}
				});
				
				$("#dateOfnouhin").focusout(function() {
					if($(this).val() == ""){
						ChangToHolder();
					}
				});
			} else {
				$("#dateOfnouhin").attr('placeholder', 'YYYY/MM/DD');
			}
		});
		
		function ChangeColor(){
			if($("#dateOfnouhin").val() != "YYYY/MM/DD"){
				$("#dateOfnouhin").attr("style","color:black");
			} else {
				$("#dateOfnouhin").attr("style","color:#b2b2b2");
			}
		}
		
		function ChangToHolder(){
			if($("#dateOfnouhin").val() == ""){
				$("#dateOfnouhin").val("YYYY/MM/DD");
				$("#dateOfnouhin").attr("style","color:#b2b2b2");
			}
		}
	</script>
	<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 End-->
</head>

<body id="web-application-03">
		<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
		<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
		<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
		<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
		<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
		<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
<div id="mainpage" style="display: block;">
	<jsp:include page="IncludeHeaderNew.jsp"></jsp:include>
	
	<!-- [[[ GESECOND-MAIN-AREA ]]] -->
	<div id="gesecond-main-area" class="gesecond-structure">
		<div class="gesecond-structure-content">
		<html:form action="/A031.do">
			<bean:define id="CommonForm" name="A031Form" />
			
			<html:hidden name="CommonForm" property="mode" />
			<html:hidden name="CommonForm" property="functionType" styleId="hiddenFunctionType"/>
			<html:hidden name="CommonForm" property="mousikomi.aplNo" />
			<html:hidden name="CommonForm" property="mousikomi.styleno" />
			<html:hidden name="CommonForm" property="mousikomi.styleNm" />
			<html:hidden name="CommonForm" property="mousikomi.applicantKanjiNm" />
			<html:hidden name="CommonForm" property="mousikomi.applicantKanaNm" />
			<html:hidden name="CommonForm" property="mousikomi.phoneNo" />
			<html:hidden name="CommonForm" property="mousikomi.postalCd" />
			<html:hidden name="CommonForm" property="mousikomi.municipalityKanjiNm" />
			<html:hidden name="CommonForm" property="mousikomi.municipalityKanaNm" />
			<html:hidden name="CommonForm" property="mousikomi.recordVersion" />
			<html:hidden name="CommonForm" property="enableUpdate"/>
			<html:hidden name="CommonForm" property="enableOutput"/>
			<html:hidden name="CommonForm" property="bukenDiv" styleId="bukenDiv"/>
			<html:hidden name="CommonForm" property="postCd1" styleId="postCd1"/>
			<html:hidden name="CommonForm" property="postCd2" styleId="postCd2"/>
			<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/29 Start-->
			<html:hidden name="CommonForm" property="mousikomi.itoSalesVersion" />
			<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/29 End-->
		    <!-- ADD BY LIQIANG 20131118 FOR 審査結果一覧（既存申込改修) START -->
		    <html:hidden name="CommonForm" property="mousikomi.webMouNo" />
			<!-- ADD BY LIQIANG 20131118 FOR 審査結果一覧（既存申込改修) END -->
			<div id="gesecond-main-area-header">
				<header id="gesecond-heading-lvl01">
					<h1><img src="images/h1_ttl_031.png" alt="申込情報変更" /></h1>
				</header>
				<div id="gesecond-topic-path-A02" class="gesecond-step-03">
				</div><!-- / #gesecond-topic-path-A02 -->
			</div><!-- / #gesecond-main-area-header -->
			<header class="gesecond-heading-lvl02">
				<jsp:include page="showErrorMessage.jsp"></jsp:include>
				<FONT COLOR="#ff0000" size=2pt>※企業情報の変更については、SECOND PLUSから受付できません。変更される場合は弊社担当者へお問合せください。</FONT>
				<h2>企業情報</h2>
			</header>
			<div class="gesecond-basic-panel-A01 gesecond-housing-info-panel">
				<div class="gesecond-basic-panel-A01-content">
					<div class="gesecond-basic-panel-A01-content-inner">
						<ul class="gesecond-form-data-list-A02 gesecond-form-data-title-133">
							<li class="gesecond-full-length">
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">取引種類</dt>
									<dd class="gesecond-form-data-contents">
										<span class="gesecond-form-data" title="取引種類">
											<bean:write name="CommonForm" property="mousikomi.styleNm" />
										</span>
									</dd>
								</dl>
							</li>		
							<li class="gesecond-full-length">
								<div class="gesecond-form-column">
									<dl class="gesecond-form-definition-A01">
										<dt class="gesecond-form-data-title">契約法人名</dt>
										<dd class="gesecond-form-data-contents">
											<div class="gesecond-data-field-group">
												<div class="gesecond-data-field gesecond-width-310">
													<span class="gesecond-form-data" title="契約法人名">
														<bean:write name="CommonForm" property="mousikomi.applicantKanjiNm" />
													</span>
												<!-- / .gesecond-data-field --></div>
											<!-- / .gesecond-data-field-group --></div>
										</dd>
									</dl>
								</div>
								<div class="gesecond-form-column">
									<dl class="gesecond-form-definition-A01">
										<dt class="gesecond-form-data-title-A031">（法人名ｶﾅ）</dt>
										<dd class="gesecond-form-data-contents">
											<div class="gesecond-data-field-group">
												<div class="gesecond-data-field gesecond-width-350">
													<span class="gesecond-form-data" title="契約法人名のフリガナ">
														<bean:write name="CommonForm" property="mousikomi.applicantKanaNm" />
													</span>
												</div>
											</div>
										</dd>
									</dl>
								</div>
							</li>
							<li>
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">代表電話番号</dt>
									<dd class="gesecond-form-data-contents">
										<span class="gesecond-form-data" title="代表電話番号">
											<bean:write name="CommonForm" property="mousikomi.phoneNo" />
										</span>
									</dd>
								</dl>
							</li>
							<li>
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">郵便番号</dt>
									<dd class="gesecond-form-data-contents">
										<span class="gesecond-form-data" title="郵便番号">
											<bean:write name="CommonForm" property="mousikomi.postalCd" />
										</span>
									</dd>
								</dl>
							</li>
							<li class="gesecond-full-length">
								<div class="gesecond-form-column">
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">住所</dt>
									<dd class="gesecond-form-data-contents">
										<div class="gesecond-data-field-group">
											<div class="gesecond-data-field gesecond-width-310">
												<span class="gesecond-form-data" title="住所">
													<bean:write name="CommonForm" property="mousikomi.municipalityKanjiNm" />
												</span>
											</div><!-- / .gesecond-data-field -->
										</div><!-- / .gesecond-data-field-group -->
									</dd>
								</dl>
								</div>
								<div class="gesecond-form-column">
									<dl class="gesecond-form-definition-A01">
										<dt class="gesecond-form-data-title-A031">（フリガナ）</dt>
										<dd class="gesecond-form-data-contents">
											<div class="gesecond-data-field-group">
												<div class="gesecond-data-field gesecond-width-350">
													<span class="gesecond-form-data" title="住所のフリガナ">
														<bean:write name="CommonForm" property="mousikomi.municipalityKanaNm" />
													</span>
												</div>
											</div>
										</dd>
									</dl>
								</div>
							</li>
						</ul>
					<!-- / .gesecond-basic-panel-A01-content-inner --></div>
				<!-- / .gesecond-basic-panel-A01-content --></div>
			<!-- / .gesecond-basic-panel-A01 --></div>
			<logic:iterate id="item" name="CommonForm" property="mousikomi.bukkenList" indexId="index">
			<logic:present name="item">
				<bean:define id="bukkenIndex">mousikomi.bukkenList[<%=index%>]</bean:define>
				<div class="bukenDiv" id="<%=bukkenIndex%>" name="<%=index%>">
					<header class="gesecond-heading-lvl02">
						<h2>物件情報&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						<FONT COLOR="#ff0000" size=2pt>※商品名のリスト内に契約予定商品が無い場合は、当社営業担当までお問い合わせください。</FONT>
						</h2>
					</header>			
					<div class="gesecond-basic-panel-A01 gesecond-housing-info-panel">
						<a id="gesecond-hide-panel-button-01" class="gesecond-hide-panel-button">
							<span>この物件情報を消去</span>
						</a>
						<div class="gesecond-basic-panel-A01-content">
							<div class="gesecond-basic-panel-A01-content-inner">
								<input type="hidden" id="hiddenPrice" name='<%=bukkenIndex%>.price' value='<bean:write name="item" property="price"/>'/>
								<ul class="gesecond-form-data-list-A03 gesecond-form-data-title-123">
									<li>
										<div class="gesecond-form-layout-block">
											<div class="gesecond-form-column">
											
												<dl class="gesecond-form-definition-A01">
													<dt class="gesecond-form-data-title">
														<label>商品区分</label>
													</dt>
													<dd class="gesecond-form-data-contents">
														<select id='hinKbnSelect' class='gesecond-select gesecond-select-300 validate' title="商品区分">
															<logic:empty name="item" property="mousikomiSumiHinCd">
																<logic:iterate id="hinKbnOption" name="CommonForm" property="newHinKbnCollectionSelect">
																	<option value='<bean:write name="hinKbnOption" property="ankCode2"/>'><bean:write name="hinKbnOption" property="knjCodeName" /></option>
																</logic:iterate>
															</logic:empty>
															<logic:notEmpty name="item" property="mousikomiSumiHinCd">
																<logic:iterate id="hinKbnOption" name="CommonForm" property="hinKbnCollectionSelect">
																	<option value='<bean:write name="hinKbnOption" property="ankCode2"/>'><bean:write name="hinKbnOption" property="knjCodeName" /></option>
																</logic:iterate>
															</logic:notEmpty>
														</select>
														<input type="hidden" id="hiddenhHinKbn" name='<%=bukkenIndex%>.hinKbn' value='<bean:write name="item" property="hinKbn"/>'/>
														<input type="hidden" id="hiddenhHinKbnNm" name='<%=bukkenIndex%>.hinKbnNm' value='<bean:write name="item" property="hinKbnNm"/>'/>
													</dd>
												</dl>
											<!-- / .gesecond-form-column --></div>
											<div class="gesecond-form-column  gesecond-float-right">
												<dl class="gesecond-form-definition-A01">
													<dt class="gesecond-form-data-title"><label>商品名</label></dt>
													<dd class="gesecond-form-data-contents">
														<select id='hinCdSelect' class='gesecond-select gesecond-select-300 validate' title="商品名">
															<option value="" name="blank"></option>
															<logic:iterate id="hinNameOption" name="CommonForm" property="hinNameCollectionSelect">
																<option value='<bean:write name="hinNameOption" property="ankCode2"/>' name='<bean:write name="hinNameOption" property="ankCode3"/>'><bean:write name="hinNameOption" property="knjCodeName" /></option>
															</logic:iterate>
															<option value="<bean:write name="item" property="mousikomiSumiHinCd"/>" name="<bean:write name="item" property="mousikomiSumiHinKbn"/>"><bean:write name="item" property="mousikomiSumiHinNm"/></option>
														</select>
														<input type="hidden" id="hiddenHinCd" name='<%=bukkenIndex%>.hinCd' value='<bean:write name="item" property="hinCd"/>'/>
														<input type="hidden" id="hiddenHinNm" name='<%=bukkenIndex%>.hinNm' value='<bean:write name="item" property="hinNm"/>'/>
														<input type="hidden" name='<%=bukkenIndex%>.mousikomiSumiHinKbn' value='<bean:write name="item" property="mousikomiSumiHinKbn"/>'/>
														<input type="hidden" name='<%=bukkenIndex%>.mousikomiSumiHinCd' value='<bean:write name="item" property="mousikomiSumiHinCd"/>'/>
														<input type="hidden" name='<%=bukkenIndex%>.mousikomiSumiHinNm' value='<bean:write name="item" property="mousikomiSumiHinNm"/>'/>
														<input type="hidden" name='<%=bukkenIndex%>.durableyears' value='<bean:write name="item" property="durableyears"/>'/>
													</dd>
												</dl>
												<dl class="gesecond-form-definition-A01 gesecond-free-input-area">
													<dt class="gesecond-form-data-title">
														<label>商品名入力</label>
													</dt>
													<dd class="gesecond-form-data-contents">
														<input type="text" id="freeInputText" name='<%=bukkenIndex%>.freeInput' class='gesecond-text gesecond-input-193 validate'
														value='<bean:write name="item" property="freeInput"/>' title="商品名の自由入力欄"/>
													</dd>
												</dl>
											<!-- / .gesecond-form-column --></div>
										<!-- / .gesecond-layout-block --></div>
									</li>
									<li>
									<div class="gesecond-form-layout-block">
										<div class="gesecond-form-column">
											<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
											<dt class="gesecond-form-data-title"><label>メーカー[任意]</label></dt>
											<dd class="gesecond-form-data-contents">
												<input type="text" id="makerNmText" name='<%=bukkenIndex%>.makerNm' class='gesecond-text gesecond-input-298 validate'
														value='<bean:write name="item" property="makerNm"/>' title="メーカー入力欄" maxlength="12"/>
											</dd>
											</dl>
										<!-- / .gesecond-form-column --></div>
										<div class="gesecond-form-column gesecond-float-right">
											<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
												<dt class="gesecond-form-data-title"><label>型式[任意]</label></dt>
												<dd class="gesecond-form-data-contents">
													<input type="text" id="kataText" name='<%=bukkenIndex%>.kata' class='gesecond-text gesecond-input-145 validate'
														value='<bean:write name="item" property="kata"/>' title="型式入力欄" onfocus="removeErrorMsg(this);" maxlength="15"/>
													<font style="font-size: 70%">※英数字またはカナのみ入力可能です。</font>
												</dd>
											</dl>
										<!-- / .gesecond-form-column --></div>
									<!-- / .gesecond-layout-block --></div>
									</li>
									<li>	
										<div class="gesecond-form-layout-block">
											<div class="gesecond-form-column">
												<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
												<dt class="gesecond-form-data-title"><label>製造番号[任意]</label></dt>
												<dd class="gesecond-form-data-contents">
													<input type="text" id="manufacturingNoText" name='<%=bukkenIndex%>.manufacturingNo' class='gesecond-text gesecond-input-298 validate'
														value='<bean:write name="item" property="manufacturingNo"/>' title="製造番号入力欄" maxlength="15"/>
												</dd>
												</dl>
											<!-- / .gesecond-form-column --></div>
										<!-- / .gesecond-layout-block --></div>
									</li>
									<li class="gesecond-full-length">
										<div class="gesecond-form-layout-block">
											<div class="gesecond-form-column">
												<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">
													<label>数量</label>
												</dt>
												<dd class="gesecond-form-data-contents">
													<input type="text" id="hinNumText" name='<%=bukkenIndex%>.hinNum' class='gesecond-ime-mode gesecond-text gesecond-input-193 validate'
														value='<bean:write name="item" property="hinNum"/>' title="数量入力欄" maxlength="3"/>
												</dd>
											</dl>
											</div>
										</div>								
									</li>
									<li>
										<div class="gesecond-form-layout-block">
											<div class="gesecond-form-column">
												<dl class="gesecond-form-definition-A01">
													<dt class="gesecond-form-data-title">設置場所</dt>
													<dd class="gesecond-form-data-contents">
													<div class="gesecond-radio-group">
														<div class="gesecond-ui-corner-left">
													    <label for="radioSameAdress<%=index%>">
													    	<input type="radio" id='radioSameAdress<%=index%>' name='RadioSechiKbn<%=index%>' value='1' class='gesecond-radio validate'/>
															<span class="gesecond-outer" title="設置場所"><span class="gesecond-inner">お客様住所と同じ</span></span>
														</label>
														<!-- / .gesecond-ui-corner-left --></div>
													    <div class="gesecond-ui-corner-right">
													    <label for="radioOtherAdress<%=index%>">
															<input type="radio" id="radioOtherAdress<%=index%>" name='RadioSechiKbn<%=index%>' value='3' class='gesecond-radio validate'/>
															<span class="gesecond-outer" title="設置場所"><span class="gesecond-inner">その他</span></span>
														</label>
														<!-- / .gesecond-ui-corner-right --></div>
													<input type="hidden" id="hiddenSechiKbn" name='<%=bukkenIndex%>.sechiKbn' value='<bean:write name="item" property="sechiKbn"/>'/>
													<input type="hidden" id="hiddenSechiKbnNm" name='<%=bukkenIndex%>.sechiKbnNm' value='<bean:write name="item" property="sechiKbnNm"/>'/>
													<!-- / .gesecond-radio-group --></div>
													</dd>
												</dl>
											<!-- / .gesecond-form-column --></div>
										<!-- / .gesecond-layout-block --></div>
									</li>
								</ul>
								<ul class="gesecond-form-data-list-A01 gesecond-form-data-title-113" id="otherAddress" style='display: none'>
									<li>
									<dl class="gesecond-form-definition-A02">
									<dt class="gesecond-form-data-title">住所</dt>
									<dd class="gesecond-form-data-contents">
									<!-- 20151124 Mod by ShanYi for 住所検索のボタンの位置を移動 start -->
									<%-- 
									<div class="gesecond-data-field-group gesecond-zip-number-search">
									<div class="gesecond-data-field">
									<span class="gesecond-button-wrapper gesecond-button-width-149" title="住所検索">
										<input class="gesecond-button searchAddress validate" type="button" value="住所検索" id="searchAddressButton">
									</span>
									<small class="gesecond-form-note-A04">※必ず住所検索を行なって下さい。</small>
									<input type="hidden" name='<%=bukkenIndex%>.sechishikucd' id='hiddenSechishikucd' value='<bean:write name="item" property="sechishikucd"/>'/>
									<!-- / .gesecond-data-field --></div>
									<!-- / .gesecond-data-field-group --></div>
									 --%>
									<!-- 20151124 Mod by ShanYi for 住所検索のボタンの位置を移動 end -->
									
									<div class="gesecond-data-field-group gesecond-with-border-top gesecond-zip-number">
									<div class="gesecond-data-field">
									<dl class="gesecond-form-definition-B01">
									<dt><label>郵便番号</label></dt>
									<dd>
										<!-- 20151124 Mod by ShanYi for 住所検索のボタンの位置を移動 start -->
										<div><input type="text" id="sechizipNo1Text" name='<%=bukkenIndex%>.sechizipNo1' style="ime-mode: disabled;" class='gesecond-text gesecond-input-70 validate' title="郵便番号入力欄1"
												maxlength='3' value='<bean:write name="item" property="sechizipNo1"/>' onkeyup="chkPostNo(this);" onchange="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/>
										<span class="gesecond-hyphen">-</span>
										<input type="text" id="sechizipNo2Text" name='<%=bukkenIndex%>.sechizipNo2' style="ime-mode: disabled;" class='gesecond-text gesecond-input-70 validate' title="郵便番号入力欄2"
												maxlength='4' value='<bean:write name="item" property="sechizipNo2"/>' onchange="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/>
										<span class="gesecond-button-wrapper gesecond-button-width-149" title="住所検索">
											<input class="gesecond-button searchAddress validate" type="button" value="住所検索" id="searchAddressButton">
										</span>
										<small class="gesecond-form-note-A01">※必ず住所検索を行なって下さい。</small>
										<input type="hidden" name='<%=bukkenIndex%>.sechishikucd' id='hiddenSechishikucd' value='<bean:write name="item" property="sechishikucd"/>'/>
										<!-- <small class="gesecond-form-note-A01">※郵便番号を入力してから住所検索を行うことも可能です。</small> -->
										<input type="hidden" id='hiddenSechizipNo' name='<%=bukkenIndex%>.sechizipNo' value=''/>
										</div>
										<!-- 20151124 Mod by ShanYi for 住所検索のボタンの位置を移動 end -->
									</dd>
									</dl>
									<!-- / .gesecond-data-field gesecond-with-border-top --></div>
									<!-- / .gesecond-data-field-group --></div>				
									<div class="gesecond-data-field-group gesecond-address-detail">
									<div class="gesecond-data-field">
									
									<dl class="gesecond-form-definition-B01 with-kana">
									<dt>都道府県市区</dt>
									<dd>
										<span class="gesecond-form-data" title="都道府県市区" id='spanSechiJuShoKanji'><bean:write name="item" property="sechiJuShoKanji"/></span>
										<input type="hidden" name='<%=bukkenIndex%>.sechiJuShoKanji' value='<bean:write name="item" property="sechiJuShoKanji"/>' id='hiddenSechiJuShoKanji'/>
									</dd>
									</dl>
									<!-- / .gesecond-data-field --></div>
									<div class="gesecond-data-field gesecond-float-right">
									<dl class="gesecond-form-definition-B01 with-kana">
									<dt class="gesecond-text-right"><label>以下住所</label></dt>
									<dd>
									<input type="text" id="sechiJuShoDetailText"  maxlength="30" name='<%=bukkenIndex%>.sechiJuShoDetail' class='gesecond-text gesecond-input-375 gesecond-company-address validate'
										value='<bean:write name="item" property="sechiJuShoDetail"/>' title="以下住所入力欄"/>
										<input type="hidden" id="sechiJuShoDetailHid" name='<%=bukkenIndex%>.sechiJuShoDetailHidden' class='gesecond-text gesecond-input-375 gesecond-company-address 'value='<bean:write name="item" property="sechiJuShoDetailHidden"/>'/>
									</dd>
									</dl>
									<!-- / .gesecond-data-field gesecond-float-right --></div>
									<!-- / .gesecond-data-field-group gesecond-with-border-top --></div>					
									</dd>
									</dl>
									</li>				
								</ul>
									</li>
								</ul>
							</div><!-- / .gesecond-basic-panel-A01-content-inner -->
							</div><!-- / .gesecond-basic-panel-A01-content -->
						</div><!-- / .gesecond-basic-panel-A01 -->
						</div>
					</logic:present>
					</logic:iterate>
					<div id="newBukenDiv" style="display: none">
					<header class="gesecond-heading-lvl02">
						<h2>物件情報&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						<FONT COLOR="#ff0000" size=2pt>※商品名のリスト内に契約予定商品が無い場合は、当社営業担当までお問い合わせください。</FONT>
						</h2>
					</header>
					<div class="gesecond-basic-panel-A01 gesecond-housing-info-panel">
						<a id="gesecond-hide-panel-button-01" class="gesecond-hide-panel-button">
							<span>この物件情報を消去</span>
						</a>
						<div class="gesecond-basic-panel-A01-content">
							<div class="gesecond-basic-panel-A01-content-inner">
								<input type="hidden" id="hiddenPrice" name='newBukenDiv.price' value=''/>
								<ul class="gesecond-form-data-list-A03 gesecond-form-data-title-123">
									<li>
										<div class="gesecond-form-layout-block">
											<div class="gesecond-form-column">
											
												<dl class="gesecond-form-definition-A01">
													<dt class="gesecond-form-data-title">
														<label>商品区分</label>
													</dt>
													<dd class="gesecond-form-data-contents">
														<select id='hinKbnSelect' class='gesecond-select gesecond-select-300 validate' title="商品区分">
															<option value="" name="blank"></option>
															<logic:iterate id="hinKbnOption" name="CommonForm" property="newHinKbnCollectionSelect">
																<option value='<bean:write name="hinKbnOption" property="ankCode2"/>'><bean:write name="hinKbnOption" property="knjCodeName" /></option>
															</logic:iterate>
														</select>
														<input type="hidden" id="hiddenhHinKbn" name='newBukenDiv.hinKbn' value=''/>
														<input type="hidden" id="hiddenhHinKbnNm" name='newBukenDiv.hinKbnNm' value=''/>
													</dd>
												</dl>
											</div><!-- / .gesecond-form-column -->
											<div class="gesecond-form-column  gesecond-float-right">
												<dl class="gesecond-form-definition-A01">
													<dt class="gesecond-form-data-title"><label>商品名</label></dt>
													<dd class="gesecond-form-data-contents">
														<select id='hinCdSelect' class='gesecond-select gesecond-select-300 validate' title="商品名">
															<option value="" name="blank"></option>
															<logic:iterate id="hinNameOption" name="CommonForm" property="hinNameCollectionSelect">
																<option value='<bean:write name="hinNameOption" property="ankCode2"/>' name='<bean:write name="hinNameOption" property="ankCode3"/>'><bean:write name="hinNameOption" property="knjCodeName" /></option>
															</logic:iterate>
														</select>
														<input type="hidden" id="hiddenHinCd" name='newBukenDiv.hinCd' value=''/>
														<input type="hidden" id="hiddenHinNm" name='newBukenDiv.hinNm' value=''/>
													</dd>
												</dl>
												<dl class="gesecond-form-definition-A01 gesecond-free-input-area">
													<dt class="gesecond-form-data-title">
														<label>商品名入力</label>
													</dt>
													<dd class="gesecond-form-data-contents">
														<input type="text" id="freeInputText" name='newBukenDiv.freeInput' class='gesecond-text gesecond-input-193 validate'
														value='' title="商品名の自由入力欄"/>
													</dd>
												</dl>
											<!-- / .gesecond-form-column --></div>
										<!-- / .gesecond-layout-block --></div>
									</li>
									<li>
									<div class="gesecond-form-layout-block">
										<div class="gesecond-form-column">
											<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
											<dt class="gesecond-form-data-title"><label>メーカー[任意]</label></dt>
											<dd class="gesecond-form-data-contents">
												<input type="text" id='makerNmText' name='newBukenDiv.makerNm' class='gesecond-text gesecond-input-298 validate'
														value='' maxlength="12" title="メーカー入力欄"/>
											</dd>
											</dl>
										<!-- / .gesecond-form-column --></div>
										<div class="gesecond-form-column gesecond-float-right">
											<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
												<dt class="gesecond-form-data-title"><label>型式[任意]</label></dt>
												<dd class="gesecond-form-data-contents">
													<input type="text" id="kataText" name='newBukenDiv.kata' class='gesecond-text gesecond-input-145 validate'
														value='' title="型式入力欄" onfocus="removeErrorMsg(this);" maxlength="15" />
													<font style="font-size: 70%">※英数字またはカナのみ入力可能です。</font>
												</dd>
											</dl>
										<!-- / .gesecond-form-column --></div>
									<!-- / .gesecond-layout-block --></div>
									</li>
									<li>	
										<div class="gesecond-form-layout-block">
											<div class="gesecond-form-column">
												<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
												<dt class="gesecond-form-data-title"><label>製造番号[任意]</label></dt>
												<dd class="gesecond-form-data-contents">
													<input type="text" id="manufacturingNoText" name='newBukenDiv.manufacturingNo' class='gesecond-text gesecond-input-298 validate'
														value='' title="製造番号入力欄" maxlength="15"/>
												</dd>
												</dl>
											<!-- / .gesecond-form-column --></div>
										<!-- / .gesecond-layout-block --></div>
									</li>
									<li class="gesecond-full-length">
										<div class="gesecond-form-layout-block">
											<div class="gesecond-form-column">
												<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">
													<label>数量</label>
												</dt>
												<dd class="gesecond-form-data-contents">
													<input type="text" id="hinNumText" name='newBukenDiv.hinNum' class='gesecond-ime-mode gesecond-text gesecond-input-193 validate'
														value='' title="数量入力欄" maxlength="3"/>
												</dd>
											</dl>
											</div>
										</div>								
									</li>									
									<li>
										<div class="gesecond-form-layout-block">
											<div class="gesecond-form-column">
												<dl class="gesecond-form-definition-A01">
													<dt class="gesecond-form-data-title">設置場所</dt>
													<dd class="gesecond-form-data-contents">
													<div class="gesecond-radio-group">
														<div class="gesecond-ui-corner-left">
													    <label for="radioSameAdress">
													    	<input type="radio" id='radioSameAdress' name='RadioSechiKbn' value='1' class='gesecond-radio validate'/>
															<span class="gesecond-outer" title="設置場所"><span class="gesecond-inner">お客様住所と同じ</span></span>
														</label>
														<!-- / .gesecond-ui-corner-left --></div>
													    <div class="gesecond-ui-corner-right">
													    <label for="radioOtherAdress">
															<input type="radio" id="radioOtherAdress" name='RadioSechiKbn' value='3' class='gesecond-radio validate'/>
															<span class="gesecond-outer" title="設置場所"><span class="gesecond-inner">その他</span></span>
														</label>
														<!-- / .gesecond-ui-corner-right --></div>
													<input type="hidden" id="hiddenSechiKbn" name='newBukenDiv.sechiKbn' value='1'/>
													<input type="hidden" id="hiddenSechiKbnNm" name='newBukenDiv.sechiKbnNm' value=''/>
													<!-- / .gesecond-radio-group --></div>
													</dd>
												</dl>
											<!-- / .gesecond-form-column --></div>
										<!-- / .gesecond-layout-block --></div>
											</li>
										</ul>

										<ul class="gesecond-form-data-list-A01 gesecond-form-data-title-113" id="otherAddress" style='display: none'>
											<li>
											<dl class="gesecond-form-definition-A02">
											<dt class="gesecond-form-data-title">住所</dt>
											<dd class="gesecond-form-data-contents">
											<!-- 20151124 Mod by ShanYi for 住所検索のボタンの位置を移動 start -->
											<%-- 
											<div class="gesecond-data-field-group gesecond-zip-number-search">
											<div class="gesecond-data-field">
											<span class="gesecond-button-wrapper gesecond-button-width-149" title="住所検索">
												<input class="gesecond-button searchAddress validate" type="button" value="住所検索" id="searchAddressButton" >
											</span>
											<small class="gesecond-form-note-A04">※必ず住所検索を行なって下さい。</small>
											<input id='hiddenSechishikucd' type="hidden" name='newBukenDiv.sechishikucd' value=''/>
											<!-- / .gesecond-data-field --></div>
											<!-- / .gesecond-data-field-group --></div> --%>
											<!-- 20151124 Mod by ShanYi for 住所検索のボタンの位置を移動 end -->
											
											
											<div class="gesecond-data-field-group gesecond-with-border-top gesecond-zip-number">
											<div class="gesecond-data-field">
											<dl class="gesecond-form-definition-B01">
											<dt><label>郵便番号</label></dt>
											<dd>
												<!-- 20151124 Mod by ShanYi for 住所検索のボタンの位置を移動 start -->
												<div><input type="text" id="sechizipNo1Text" name='newBukenDiv.sechizipNo1' style="ime-mode: disabled;" class='gesecond-text gesecond-input-70 validate'
													maxlength='3' title="郵便番号入力欄1" value='' onkeyup="chkPostNo(this);" onchange="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/>
												<span class="gesecond-hyphen">-</span>
												<input type="text" id="sechizipNo2Text" name='newBukenDiv.sechizipNo2' style="ime-mode: disabled;" class='gesecond-text gesecond-input-70 validate'
													maxlength='4' title="郵便番号入力欄2" value='' onchange="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/>
												<span class="gesecond-button-wrapper gesecond-button-width-149" title="住所検索">
													<input class="gesecond-button searchAddress validate" type="button" value="住所検索" id="searchAddressButton" >
												</span>
												<small class="gesecond-form-note-A01">※必ず住所検索を行なって下さい。</small>
												<input id='hiddenSechishikucd' type="hidden" name='newBukenDiv.sechishikucd' value=''/>
												<!-- <small class="gesecond-form-note-A01">※郵便番号を入力してから住所検索を行うことも可能です。</small> -->
												<input type="hidden" id='hiddenSechizipNo' name='newBukenDiv.sechizipNo' value=''/>
												</div>
												<!-- 20151124 Mod by ShanYi for 住所検索のボタンの位置を移動 end -->
											</dd>
											</dl>
											<!-- / .gesecond-data-field gesecond-with-border-top --></div>
											<!-- / .gesecond-data-field-group --></div>				
											<div class="gesecond-data-field-group gesecond-address-detail">
											<div class="gesecond-data-field">
											
											<dl class="gesecond-form-definition-B01 with-kana">
											<dt>都道府県市区</dt>
											<dd>
												<span class="gesecond-form-data" title="都道府県市区" id='spanSechiJuShoKanji'></span>
												<input type="hidden" name='newBukenDiv.sechiJuShoKanji' value='' id='hiddenSechiJuShoKanji'/>
											</dd>
											</dl>
											<!-- / .gesecond-data-field --></div>
											<div class="gesecond-data-field gesecond-float-right">
											<dl class="gesecond-form-definition-B01 with-kana">
											<dt class="gesecond-text-right"><label>以下住所</label></dt>
											<dd>
											<input type="text" id="sechiJuShoDetailText" name='newBukenDiv.sechiJuShoDetail' class='gesecond-text gesecond-input-375 gesecond-company-address validate'
												title="以下住所入力欄" value='' maxlength="30"/>
												<input type="hidden" id="sechiJuShoDetailHid" name='newBukenDiv.sechiJuShoDetailHidden' class='gesecond-text gesecond-input-375 gesecond-company-address ' value=''/>
											</dd>
											</dl>
											<!-- / .gesecond-data-field gesecond-float-right --></div>
											<!-- / .gesecond-data-field-group gesecond-with-border-top --></div>					
											</dd>
											</dl>
											</li>				
										</ul>
									</li>
								</ul>
							</div><!-- / .gesecond-basic-panel-A01-content-inner -->
							</div><!-- / .gesecond-basic-panel-A01-content -->
						</div><!-- / .gesecond-basic-panel-A01 -->
						</div>
					<tr>&nbsp;</tr>
					<div id="gesecond-housing-info-area-footer">
						<a class="gesecond-blue-button" id="addBukenDiv" style="margin-right: 4px"><span>物件を追加</span></a>
					</div><!-- / #gesecond-housing-info-area-footer -->
				<logic:equal name="CommonForm" property="mousikomi.styleno" value="<%=SystemConstant.STYLENO_LEASE %>">
				<header class="gesecond-heading-lvl02">
					<h2>リース条件を入力してください</h2>
				</header>
				<div class="gesecond-basic-panel-A01 gesecond-housing-info-panel">
				<div class="gesecond-basic-panel-A01-content">
				<div class="gesecond-basic-panel-A01-content-inner">
					<ul class="gesecond-form-data-list-A01 gesecond-form-data-title-113">
							<li>
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">
										<label for="amountMoney">金額</label>
									</dt>
									<dd class="gesecond-form-data-contents">
										<div class="gesecond-data-field-group">
											<div class="gesecond-data-field">
												<div class="gesecond-radio-group">
													<div class="gesecond-ui-corner-left">
														<logic:equal name="CommonForm" property="mousikomi.priceRadio" value="1">
															<label id="radiomonthly" class="gesecond-checked" for="radioMonthly">
																<html:radio styleClass="gesecond-radio" name="CommonForm" property="mousikomi.priceRadio" value="1" onclick="radioMonthlyCheck();" styleId="radioMonthly" />
																<span class="gesecond-outer">
																	<span class="gesecond-inner">月額リース料</span>
																</span>
															</label>
														</logic:equal>
													    <logic:notEqual name="CommonForm" property="mousikomi.priceRadio" value="1">
															<label id="radiomonthly" for="radioMonthly">
																<html:radio styleClass="gesecond-radio" name="CommonForm" property="mousikomi.priceRadio" value="1" onclick="radioMonthlyCheck();" styleId="radioMonthly" />
																<span class="gesecond-outer">
																	<span class="gesecond-inner">月額リース料</span>
																</span>
															</label>
														</logic:notEqual>
													<!-- / .gesecond-ui-corner-left --></div>
												    <div class="gesecond-ui-corner-right">
												    	<logic:equal name="CommonForm" property="mousikomi.priceRadio" value="2">
												    		<label id="radiototal" class="gesecond-checked" for="radioTotal">
																<html:radio styleClass="gesecond-radio" name="CommonForm" property="mousikomi.priceRadio" value="2" onclick="radioTotalCheck();" styleId="radioTotal" />
																<span class="gesecond-outer">
																	<span class="gesecond-inner">物件価格合計</span>
																</span>
															</label>
												    	</logic:equal>
												    	<logic:notEqual name="CommonForm" property="mousikomi.priceRadio" value="2">
												    		<label id="radiototal" for="radioTotal">
																<html:radio styleClass="gesecond-radio" name="CommonForm" property="mousikomi.priceRadio" value="2" onclick="radioTotalCheck();" styleId="radioTotal" />
																<span class="gesecond-outer">
																	<span class="gesecond-inner">物件価格合計</span>
																</span>
															</label>
												    	</logic:notEqual>
													    
													<!-- / .gesecond-ui-corner-right --></div>
												<!-- / .gesecond-radio-group --></div>
											<!-- / .gesecond-data-field --></div>
											<div id="ketTakorknTak" class="gesecond-data-field">
												<html:text name="CommonForm" styleId="takText" property="mousikomi.inputMoney" onfocus="removeErrorMsg(this)"
													styleClass="gesecond-ime-mode gesecond-text gesecond-text-money gesecond-input-243 validate" title="物件価格合計入力欄" maxlength="10"/>
												<span class="gesecond-form-unit-A01">円（税抜）</span>
											<!-- / .gesecond-data-field --></div>
										<!-- / .gesecond-data-field-group --></div>
									</dd>
								</dl>
							</li>
							<li>
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">
										<label for="selectLeasePeriod">リース期間</label>
									</dt>
									<dd class="gesecond-form-data-contents">
										<select class="gesecond-select gesecond-select-138 validate" id="selectLeasePeriod" title="リース期間"  onfocus="removeErrorMsg(this)">
									<option value=""></option>
									<option value="12">12</option>
									<option value="24">24</option>
									<option value="36">36</option>
									<option value="48">48</option>
									<option value="60">60</option>
									<option value="72">72</option>
									<option value="84">84</option>
									<option value="96">96</option>
									<option value="108">108</option>
								</select>
								<html:hidden name="CommonForm" property="mousikomi.leaseKikan" styleId="leaseKikan"/>
								<span class="gesecond-form-unit-A01" style='width: 55px'>ヶ月</span>
									</dd>
								</dl>
							</li>
						</ul>
				</div><!-- / .gesecond-basic-panel-A01-content-inner -->
				</div><!-- / .gesecond-basic-panel-A01-content -->
				</div><!-- / .gesecond-basic-panel-A01 -->
				</logic:equal>
				<logic:equal name="CommonForm" property="mousikomi.styleno" value="<%=SystemConstant.STYLENO_lOAN %>">
				<header class="gesecond-heading-lvl02">
					<h2>ローン条件を入力してください</h2>
				</header>
				<div class="gesecond-basic-panel-A01">
					<div class="gesecond-basic-panel-A01-content">
						<div class="gesecond-basic-panel-A01-content-inner">
							<ul class="gesecond-form-data-list-A01 gesecond-form-data-title-113">
								<li>
									<div class="gesecond-form-layout-block">
									<div class="gesecond-form-column">
									<dl class="gesecond-form-definition-A01">
										<dt class="gesecond-form-data-title">
											<label for="collecttimesText">支払回数</label>
										</dt>
										<dd class="gesecond-form-data-contents">
											<div class="gesecond-data-field-group">
											<div class="gesecond-data-field">
											<html:text name="CommonForm" styleId="collecttimesText" property="mousikomi.collecttimes"
												styleClass="gesecond-text gesecond-input-243 validate" maxlength="3" title="支払回数入力欄"/>
											<span class="gesecond-form-unit-A01">回</span>
											</div>
											</div>
										</dd>
									</dl>
									</div>
									</div>
								</li>
								
								<li>
									<div class="gesecond-form-layout-block">
									<div class="gesecond-form-column">
									<dl class="gesecond-form-definition-A01">
										<dt class="gesecond-form-data-title">
										<label for="deductBalanceText">物件価格合計</label>
										</dt>
										<dd class="gesecond-form-data-contents">
											<html:text name="CommonForm" styleId="deductBalanceText" property="mousikomi.deductBalance"
												styleClass="gesecond-ime-mode gesecond-text gesecond-text-money gesecond-input-243 validate" maxlength="20" title="物件価格合計入力欄"/>
											<span class="gesecond-form-unit-A01">円（税込み）</span>
										</dd>
									</dl>
									</div>
									</div>
								</li>
							</ul>
						<!-- / .gesecond-basic-panel-A01-content-inner --></div>
					<!-- / .gesecond-basic-panel-A01-content --></div>
				<!-- / .gesecond-basic-panel-A01 --></div>
				</logic:equal>
	<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 Start -->
			<header class="gesecond-heading-lvl02">
				<h2>納品予定日を入力してください</h2>
			</header>
			<div class="gesecond-basic-panel-A01">
				<div class="gesecond-basic-panel-A01-content">
					<div class="gesecond-basic-panel-A01-content-inner">
						<ul class="gesecond-form-data-list-A01">
							<li>
								<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
									<dt class="gesecond-form-data-title" style="width:120px;">
										<label for="dateOfnouhin">納品予定日[任意]</label>
									</dt>
									<dd class="gesecond-form-data-contents">
										<html:text name="CommonForm" property="mousikomi.nouDt" styleClass="gesecond-text gesecond-input-91 Dateselect validate" styleId="dateOfnouhin" maxlength="10" size="11" onchange="javascript:this.value = ChkFormatDate(this.value);ChangeColor();"/>
										<img src="images/calendar.gif" id="imgOfnouhin" class="gesecond-form-data-img">
										<script language="javascript">
											Zapatec.Calendar.setup({
										        inputField        : "dateOfnouhin",
										        button            : "imgOfnouhin"
											});
										</script>	
									</dd>
								</dl>
							</li>
						</ul>
					<!-- / .gesecond-basic-panel-A01-content-inner --></div>
				<!-- / .gesecond-basic-panel-A01-content --></div>
			<!-- / .gesecond-basic-panel-A01 --></div>
			<header class="gesecond-heading-lvl02">
				<h2>コメントがありましたら入力してください</h2>
			</header>
			<div class="gesecond-basic-panel-A01">
				<div class="gesecond-basic-panel-A01-content">
					<div class="gesecond-basic-panel-A01-content-inner">
						<ul class="gesecond-form-data-list-A01">
							<li>
								<dl class="gesecond-form-definition-A01 gesecond-form-arbitrary">
									<dt class="gesecond-form-data-title" style="width:120px;">
										<label for="cmtOfbus">コメント[任意]</label>
									</dt>
									<dd class="gesecond-form-data-contents">
										<html:text styleId="cmtOfbus" name="CommonForm" property="mousikomi.busCmt"  styleClass="gesecond-text Cmtinput validate" size="20" maxlength="20" onblur="javascript:this.value = ByteToDoubleByte(this.value);"/>
									</dd>
								</dl>
							</li>
						</ul>
					<!-- / .gesecond-basic-panel-A01-content-inner --></div>
				<!-- / .gesecond-basic-panel-A01-content --></div>
			<!-- / .gesecond-basic-panel-A01 --></div>
	<!-- Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 End -->
		
				<div class="gesecond-form-footer-A01">
					<div class="gesecond-form-footer-left">
						<input type="button" class="googleEventBtn" value="戻る" id='cancel' style="color:#D3D3D3;"/>
					</div><!-- / .gesecond-form-footer-left -->
					<div class="gesecond-form-footer-right">
						<input type="button" class="googleEventBtn" value="変更内容を確認" id='contentConfirm'/>
					</div><!-- / .gesecond-form-footer-right -->
				</div><!-- / .gesecond-form-footer-A01 -->
			
			</html:form>
			<!-- /gesecond-structure-content --></div>
		<!-- /gesecond-structure --></div>
	<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
	
	<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
	<jsp:include page="IncludeFooterNew.jsp"></jsp:include>
	<script language="JavaScript">
		
		var refresh = "";
		
		<%
		String refresh = (String)request.getAttribute("refresh");
		if(refresh != null){
			
			if(Integer.parseInt(refresh) == 2){
			%>
				window.onload = popUpAddrListForOnload;
			<%
			}
			else if (Integer.parseInt(refresh) == 1) {%>
				window.onload = function () {
					setSearchAddrForOne('<%=(String)request.getAttribute("addsechizipNo1")%>', '<%=(String)request.getAttribute("addsechizipNo2")%>', <%=(String)request.getAttribute("addrValue1")%>, <%=(String)request.getAttribute("addrValue2")%>, <%=(String)request.getAttribute("addrValue4")%>, <%=(String)request.getAttribute("addrValue5")%>, <%=(String)request.getAttribute("shikucd")%>, document.forms['A031Form'].elements['bukenDiv'].value);
				}
			<%}
		}
		%>
		
		function radioMonthlyCheck(){
			$("#takText").removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
			//document.forms["A031Form"].elements["mousikomi.priceRadio"][0].checked =true;
			//document.forms["A031Form"].elements["mousikomi.priceRadio"][1].checked =false;
		}
		
		function radioTotalCheck(){
			$("#takText").removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
			//document.forms["A031Form"].elements["mousikomi.priceRadio"][0].checked =false;
			//document.forms["A031Form"].elements["mousikomi.priceRadio"][1].checked =true;
		}
	</script>
</div>
<div id="jushoArea" style="display: none; width:100%; height: 892px;">
<%
String userAgent = session.getAttribute("userAgent") == null ? "" : (String)session.getAttribute("userAgent");
if ("ipad".equals(userAgent)) {
%>
<iframe id="jushoAreaFrame" name="jushoAreaFrame" src="" frameborder="0" width="100%" height="100%" scrolling="no">
</iframe>
<%} %>
</div>
<%
if ("ipad".equals(userAgent)) {
%>
<script language="JavaScript">
	document.onreadystatechange = function(){
		if (document.readyState=="interactive") {
			$('#mainpage').css({'display':'none'});
			$('#jushoArea').css({'display':'none'});
		}
		if(document.readyState=="complete") {
	        $('#mainpage').css({'display':'block'});
			$('#jushoArea').css({'display':'none'});
        }
	};
	function setJushoArea(){
		$('#mainpage').css({'display':'none'});
		$('#jushoArea').css({'display':'block'});
	}
	function resetJushoArea(){
		$('#mainpage').css({'display':'block'});
		$('#jushoArea').css({'display':'none'});
	}
</script>
<%} %>
</body>
</html>