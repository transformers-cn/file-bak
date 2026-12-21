<%
/**
 *
 * File Name: SearchShiten.jsp (本店集計・契約照会画面)
 *　　　　 
 * Created: 2013/6/6
 * Original Author: SunJiaYang(DHC)
 *
 * Classification: GE Confidential
 * 
 *　Version      When            Who            Why
 *-----------------------------------------------------------
 *	1.0		2013/6/6		SunJiaYang		新規作成
 *	2.0		2014/03/27		Jiangmq			GEA3-SECOND No.8:契約照会画面で、検索条件「ステータス」を追加します
 *	3.0		2015/1/8		SunJiaYang		SECOND 本店集計 課題対応
 **/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ page import = "jp.co.gesc.base.constant.SystemConstant,jp.co.gesc.second.valueobject.A006VO" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<bean:define id="CanUseWebMousikomi" name="CanUseWebMousikomi" scope="session" type="String"/>

<!DOCTYPE html>
	<html lang="ja">
	<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 	<title>契約照会 | SMFLキャピタル SECOND PLUS</title> -->
	<title>契約照会 | 三井住友ファイナンス＆リース SECOND PLUS</title>
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
	
	<link rel="stylesheet" href="css/base.structure.css">
	<link rel="stylesheet" href="css/base.component.css">
	<link rel="stylesheet" href="css/mod_parts.css">
	<!-- Add By SunJiaYang For 本店集計の修正 2014/12/11 -->
	<link rel="stylesheet" href="css/gesecond-add.css">
	
	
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
	<script src="js/inputSelector.js"></script>
	<script language="JavaScript">
	<%
		String popWIn = "";
		String onload = "";
		if(request.getSession().getAttribute("PopWIn")!=null)
		{
			popWIn = request.getSession().getAttribute("PopWIn").toString();
		}
		if("1".equals(popWIn)){
			onload = "javascript:popUpAddrList();";
		} else {
			onload = (String)request.getAttribute("ONLOAD");
		}%>
		
		jQuery(function($) {
			$(".searchShitenbutton").click(function () {
				$("p.gesecond-error").remove();
				$("body *").removeClass("gesecond-error");
				var ua = navigator.userAgent.toLowerCase();
				//if (ua.match(/safari/i) == "safari") {
				//	popUpAddrList();
				//} else {
					//if ($("#searchShiten").val() == ""){
						popUpAddrList();
					//} else {
						//$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
						//$('#loading-wrapper').height($("body").height());
						//$('#loading-wrapper').width($("body").width());
						//setTimeout(function(){
						//	$("#SearchShitenForm").attr("action","SearchShiten.do?mode=SELINI");
						//	$("#SearchShitenForm").submit();
						//}, 1000);
						//$(window).unload(function(){
						//	$("#loading").remove();
						//});
					//}
				//}
			});
			
			$(".historySearchforhoten").click(function () {
				//エラー表示を削除
				$(".gesecond-history-quotation-area p.gesecond-error").remove();
				//半角カナ
				var contractorNameVal = $("#contractorNameVal").val();
				
				var recognitionNumVal = $(".chknocapsonly10").val();
			
				
				//電話番号
				var contractorTelVal01 = document.getElementById("contractorTelVal01").value;
				var contractorTelVal02 = document.getElementById("contractorTelVal02").value;
				var contractorTelVal03 = document.getElementById("contractorTelVal03").value;
				
				//契約者名　半角カナ判定 (入力がある場合のみバリデート)
				if (contractorNameVal=="" || contractorNameVal=="半角カナで入力してください") {
				}else if(contractorNameVal.length>30){
					$("#contractorNameVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角30文字以内で入力ください。</p>');
				} else if ( contractorNameVal !== "" && !contractorNameVal.match(/^[ !#$&()*+,-./0123456789:;=?@ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz|｡｢｣､･ｦｧｨｩｪｫｬｭｮｯｰｱｲｳｴｵｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾅﾆﾇﾈﾉﾊﾋﾌﾍﾎﾏﾐﾑﾒﾓﾔﾕﾖﾗﾘﾙﾚﾛﾜﾝﾞﾟ]*$/) ) {
				$("#contractorNameVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角カナで入力してください。</p>');	
				}
				
				//電話番号　半角数字判定 (入力がある場合のみバリデート)
				if ( (contractorTelVal01=="") &&  (contractorTelVal02=="") &&  (contractorTelVal03=="")) {
					
				} else if ( (contractorTelVal01 !== "" && !contractorTelVal01.match(/^[0-9]+$/))
					||(contractorTelVal02 !== "" && !contractorTelVal02.match(/^[0-9]+$/))
					||(contractorTelVal03 !== "" && !contractorTelVal03.match(/^[0-9]+$/))
					) {
					$("#contractorTelVal01,#contractorTelVal02,#contractorTelVal03").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力してください。</p>');
				}
				
				//10桁の半角数字判定 (入力がある場合のみバリデート)
				if (recognitionNumVal=="" || recognitionNumVal=="半角数字10桁") {
				} else if( !recognitionNumVal.match(/^[0-9]+$/)) {
					$(".chknocapsonly10").addClass("gesecond-error").parent().append('<p class="gesecond-error">10桁の半角数字で入力してください。</p>');
				} else if ( recognitionNumVal.length != 10) {
					$(".chknocapsonly10").addClass("gesecond-error").parent().append('<p class="gesecond-error">10桁の半角数字で入力してください。</p>');
				}
			
				if ($("#searchShiten").val() == ""){
					document.forms["SearchShitenForm"].elements["a006VO.ankStrcd"].value = "";
				} else if ($("#ankStrcd").val() == "") {
					$("#searchShiten").addClass("gesecond-error").parent().append('<p class="gesecond-error">「支店/営業所名」は入力・変更した場合に、</BR>支店/営業所用の「検索」ボタンをクリックしてください。</p>');
					return false;
				}
				if($(".gesecond-history-quotation-area p.gesecond-error").size() > 0){
					return false;
					}
					else {
						document.forms["SearchShitenForm"].elements["a006VO.kensakuKeiyakusyaName"].value = 
								fnConvertForSearch( document.forms["SearchShitenForm"].elements["kensakuKeiyakusyaName"].value );
						document.forms["SearchShitenForm"].action = "SearchShiten.do?mode=SEL";
						document.forms["SearchShitenForm"].submit();
					}
					if($("p.gesecond-error").size() > 0){
							$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
							return false;
					}
					//エラーが無い際にform[name="_dummy_"]をサブミット
					else { 
						$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
						$('#loading-wrapper').height($("body").height());
						$('#loading-wrapper').width($("body").width());
						setTimeout(function(){
						$('form[name="_dummy_"]').submit();
						}, 1000);
				
						$(window).unload(function(){
						$("#loading").remove();
					});
						
					}
					
			});
			
			//自動検索
			$(".historyshowChangeforhoten").change(function () {
				//エラー表示を削除
				$(".gesecond-history-quotation-area p.gesecond-error").remove();
				//半角カナ
				var contractorNameVal = $("#contractorNameVal").val();
				
				var recognitionNumVal = $(".chknocapsonly10").val();
			
				
				//電話番号
				var contractorTelVal01 = document.getElementById("contractorTelVal01").value;
				var contractorTelVal02 = document.getElementById("contractorTelVal02").value;
				var contractorTelVal03 = document.getElementById("contractorTelVal03").value;
				
				//契約者名　半角カナ判定 (入力がある場合のみバリデート)
				if (contractorNameVal=="" || contractorNameVal=="半角カナで入力してください") {
				}else if(contractorNameVal.length>30){
					$("#contractorNameVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角30文字以内で入力ください。</p>');
				} else if ( contractorNameVal !== "" && !contractorNameVal.match(/^[ !#$&()*+,-./0123456789:;=?@ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz|｡｢｣､･ｦｧｨｩｪｫｬｭｮｯｰｱｲｳｴｵｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾅﾆﾇﾈﾉﾊﾋﾌﾍﾎﾏﾐﾑﾒﾓﾔﾕﾖﾗﾘﾙﾚﾛﾜﾝﾞﾟ]*$/) ) {
				$("#contractorNameVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角カナで入力してください。</p>');	
				}
				
				
				//電話番号　半角数字判定 (入力がある場合のみバリデート)
				if ( (contractorTelVal01=="") &&  (contractorTelVal02=="") &&  (contractorTelVal03=="")) {
					
				} else if ( (contractorTelVal01 !== "" && !contractorTelVal01.match(/^[0-9]+$/))
					||(contractorTelVal02 !== "" && !contractorTelVal02.match(/^[0-9]+$/))
					||(contractorTelVal03 !== "" && !contractorTelVal03.match(/^[0-9]+$/))
					) {
					$("#contractorTelVal01,#contractorTelVal02,#contractorTelVal03").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力してください。</p>');
				}
				
				
				//10桁の半角数字判定 (入力がある場合のみバリデート)
				if (recognitionNumVal=="" || recognitionNumVal=="半角数字10桁") {
				} else if( !recognitionNumVal.match(/^[0-9]+$/)) {
					$(".chknocapsonly10").addClass("gesecond-error").parent().append('<p class="gesecond-error">10桁の半角数字で入力してください。</p>');
				} else if ( recognitionNumVal.length != 10) {
					$(".chknocapsonly10").addClass("gesecond-error").parent().append('<p class="gesecond-error">10桁の半角数字で入力してください。</p>');
				}
			
				if ($("#searchShiten").val() == ""){
					document.forms["SearchShitenForm"].elements["a006VO.ankStrcd"].value = "";
				} else if ($("#ankStrcd").val() == "") {
					$("#searchShiten").addClass("gesecond-error").parent().append('<p class="gesecond-error">「支店/営業所名」は入力・変更した場合に、</BR>支店/営業所用の「検索」ボタンをクリックしてください。</p>');
					return false;
				}
				
				if($(".gesecond-history-quotation-area p.gesecond-error").size() > 0){
					return false;
					}
					else {
						document.forms["SearchShitenForm"].elements["a006VO.kensakuKeiyakusyaName"].value = 
								fnConvertForSearch( document.forms["SearchShitenForm"].elements["kensakuKeiyakusyaName"].value );
						document.forms["SearchShitenForm"].action = "SearchShiten.do?mode=SEL";
						document.forms["SearchShitenForm"].submit();
					}
					if($("p.gesecond-error").size() > 0){
							$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
							return false;
					}
					//エラーが無い際にform[name="_dummy_"]をサブミット
					else { 
						$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
						$('#loading-wrapper').height($("body").height());
						$('#loading-wrapper').width($("body").width());
						setTimeout(function(){
						$('form[name="_dummy_"]').submit();
						}, 1000);
				
						$(window).unload(function(){
						$("#loading").remove();
					});
						
					}
			});
			
			//グーグルアナリティクス 詳しく見るボタン　トラキング
			$(".googleEventBtn-A006-detail").click(function(){
			
				if($(this).text() == '詳しく見る'){
				
					$(this).parents(".gesecond-toggle-panel").find(".gesecond-form-column").each(function(){
						if($(this).find(".gesecond-form-data-title").text() == "契約番号"){
							
							if( $(this).find(".gesecond-form-data").text() == "" ){
								sendEvents( "geEventCommon" ,"「詳しく見る」ボタンを押下");
							}else{
								sendEvents( "geViewEventKei" ,"「詳しく見る」ボタンを押下,契約番号" + $(this).find(".gesecond-form-data").text());
							}
							
						}
					});
				
				}	
			});
			
		});
		
		function setSearchShitenAddr(addrValue1,addrValue2) {
			document.forms["SearchShitenForm"].elements["a006VO.searchShiten"].value=String(addrValue1);
			document.forms["SearchShitenForm"].elements["a006VO.ankStrcd"].value=String(addrValue2);
		}
		
		function popUpAddrList(){
			var searchShiten = document.forms["SearchShitenForm"].elements["searchShiten"].value;
			var ankStrcd = document.forms["SearchShitenForm"].elements["a006VO.ankStrcd"].value;
			popUpWindow(encodeURI(encodeURI("Shiten.do?mode=SHITENINI&searchShiten=" + searchShiten + "&ankStrcd="+ankStrcd)),"1000","680",0,0,0,1,0,0,window.screenTop,window.screenLeft);
		}
		
		function searchShitenOnchange () {
			document.forms["SearchShitenForm"].elements["a006VO.ankStrcd"].value="";
		}
		
	</script>

	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->

</head> 
<body id="gesecond-searchshiten" onload="<%= onload %>">
	<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
	<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
	<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
	<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
	<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
	<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->

<% 
String CanUseTELMousikomi = "";
if (request.getSession().getAttribute("CanUseTELMousikomi") != null) {
	CanUseTELMousikomi = (String)request.getSession().getAttribute("CanUseTELMousikomi");
}
%>
	
	<!-- [[[ GESECOND-HEADER-AREA ]]] -->
	<html:form action="/SearchShiten.do" styleId="SearchShitenForm">
	<bean:define id="CommonForm" name="SearchShitenForm" />
	<jsp:include page="IncludeHeaderNew.jsp"></jsp:include>
		<div id="gesecond-main-area" class="gesecond-structure">
			<div class="gesecond-structure-content">
	
												
				<div id="gesecond-main-area-header">
						<header id="gesecond-heading-lvl01">
							<h1><img src="images/end_user_contract_list_ttl.png" alt="契約照会" /></h1>
							<!-- 20150923 ShanYi 本店集計を選択した場合に、本店集計の表示 start -->
							<span style="float: left; margin-left: 220px; margin-top: -47px;">本店集計</span>
							<!-- 20150923 ShanYi 本店集計を選択した場合に、本店集計の表示 end -->
						</header>
					<!-- / #gesecond-main-area-header --></div>
				
				<header class="gesecond-heading-lvl02">
					<h2>絞り込む項目を入力して検索してください
					</h2>
				</header>
				<jsp:include page="showErrorMessage.jsp"></jsp:include>
				<INPUT Type="hidden" Name="command" Value="search">
				<INPUT Type="hidden" Name="keiyakuValueKeiyakushaKana">
				<div class="gesecond-basic-panel-A02">
					<div class="gesecond-basic-panel-A02-content">
						<div class="gesecond-basic-panel-A02-content-inner">
							<div class="gesecond-action-block-A01 gesecond-search-block-A01 gesecond-history-quotation-area">
								<div class="gesecond-action-area-L">
								
									<ul class="gesecond-form-data-list-A01">

										<li class="gesecond-choice-L">
											<dl class="gesecond-form-definition-A01" style="width:600px;">
												<dt class="gesecond-form-data-title" style="width:93px;"><label for="contractorNameVal">契約者名ｶﾅ</label></dt>
												<dd class="gesecond-form-data-contents" style="width:360px;">
												
												<html:text style="width:340px;" styleClass="gesecond-text gesecond-input-364" styleId="contractorNameVal" name="CommonForm" maxlength="30" property="kensakuKeiyakusyaName" onblur="javascript:this.value=hira2kata(this.value);onblurSmallMoji(this);javascript:this.value = DoubleByteToByte(this.value);spaceReplaceHan(this);"/>
												<html:hidden name="CommonForm" property="a006VO.kensakuKeiyakusyaName"/>
												</dd>
											</dl>
										</li>
										
										<li class="gesecond-choice-R">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title"><label for="elementName">支払完了</label></dt>
												<dd class="gesecond-form-data-contents">
												<html:select name="CommonForm" property="a006VO.kanryoNengetsu" styleClass="gesecond-select gesecond-select-133" styleId="selectPayment">
													<html:optionsCollection style="color: #000000;" name="CommonForm" property="kanryoNengetsuCollectionSelect" label="elementName" value="elementID"/>																
												</html:select>
												</dd>
											</dl>
										</li>
									</ul>
									
									<ul class="gesecond-form-data-list-A01">
										<li class="gesecond-choice-L">
											<dl class="gesecond-form-definition-A01" style="width:600px;">
												<dt class="gesecond-form-data-title" style="width:93px;">電話番号</dt>
												<dd class="gesecond-form-data-contents" style="width:360px;">
													
												<html:text styleClass="gesecond-ime-mode gesecond-text gesecond-input-80" styleId="contractorTelVal01" name="CommonForm" property="a006VO.ankTelno1" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/> -
												<html:text styleClass="gesecond-ime-mode gesecond-text gesecond-input-80" styleId="contractorTelVal02" name="CommonForm" property="a006VO.ankTelno2" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/> -
												<html:text styleClass="gesecond-ime-mode gesecond-text gesecond-input-80" styleId="contractorTelVal03" name="CommonForm" property="a006VO.ankTelno3" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/>
													<logic:notEmpty name="errorsANKKENTELNO">
														<logic:iterate id="errorANKKENTELNO" name="errorsANKKENTELNO">
															<p class="gesecond-error"><bean:write name="errorANKKENTELNO"/></p>
														</logic:iterate>
													</logic:notEmpty>
												</dd>
											</dl>
										</li>
										
										<li class="gesecond-choice-R">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title"><label for="recognitionNum">承認番号</label></dt>
												<dd class="gesecond-form-data-contents">
													<html:text styleClass="gesecond-text gesecond-input-131 chknocapsonly10" styleId="recognitionNumVal" name="CommonForm" maxlength="10" property="a006VO.ankTyumonNo" />
													<html:hidden name="CommonForm" property="a006VO.ankTyumonNo"/>
												</dd>
											</dl>
										</li>
									</ul>
									<!-- ADD 2014/03/26 Jiangmq For 契約照会画面で、検索条件「ステータス」を追加します Start -->
									<ul class="gesecond-form-data-list-A01">
										<li class="gesecond-choice">
											<dl class="gesecond-form-definition-A01" style="width:615px;">
												<dt class="gesecond-form-data-title" style="width:93px;">ステータス</dt>
												<dd class="gesecond-form-data-contents">
												<html:select name="CommonForm" property="a006VO.contractState" styleClass="gesecond-select gesecond-select-133" styleId="selectPayment">
													<html:optionsCollection style="color: #000000;" name="CommonForm" property="stateListCollectionSelect" label="elementName" value="elementID"/>																
												</html:select>
												</dd>
											</dl>
										</li>
									</ul>
									<!-- ADD 2014/03/26 Jiangmq For 契約照会画面で、検索条件「ステータス」を追加します End -->
									<ul class="gesecond-form-data-list-A0">
										<li class="gesecond-choice-L">
											<dl class="gesecond-form-definition-A01" style="width:615px;">
												<dt class="gesecond-form-data-title" style="width:93px;">支店/営業所</dt>
												<dd class="gesecond-form-data-contents" style="width:510px;">
													<html:text styleClass="gesecond-text gesecond-input-364" name="CommonForm" property="a006VO.searchShiten" maxlength="35"  style="width:340px;" styleClass="gesecond-text gesecond-input-70" styleId="searchShiten" title="支店/営業所" onchange="searchShitenOnchange();"></html:text>
													<span class="gesecond-button-wrapper gesecond-button-width-100 searchShitenbutton">
														<input type="button" style="font-size:13px;" class="gesecond-button googleEventBtn" value="検索">
													</span>
													<html:hidden name="CommonForm" property="a006VO.ankStrcd" styleId="ankStrcd"/>
												</dd>
											</dl>
										</li>
									</ul>
									<!-- / .gesecond-action-area-L --></div>
								<div class="gesecond-action-area-R">
									<span class="historySearchforhoten gesecond-button-wrapper"><input class="gesecond-button-type-01 googleEventBtn" type="button" name="search" value="検索" ></span>
							 
									<!-- / .gesecond-action-area-R --></div>
									<!-- / .gesecond-search-block-A01 --></div>
									
									<!-- / .gesecond-basic-panel-A02-content-inner --></div>
									<!-- / .gesecond-basic-panel-A02-content --></div>
									<!-- / .gesecond-basic-panel-A02 --></div>
						<bean:define id="SearchCommonForm" name="SearchShitenForm" />
														 
				<bean:define id="searchTask" type="java.lang.String" value="/SearchShiten.do" />
								<logic:notEqual name="SearchCommonForm" property="itemsCount" value="0">
								<bean:define id="pageNum" name="SearchCommonForm" property="page" type="String" />
								<bean:define id="maxRows" name="SearchCommonForm" property="maxRows" type="Integer" />
								<logic:present name="SearchCommonForm" property="mode">
								<bean:define id="minPageNum" name="SearchCommonForm" property="minPageNum" type="String" />
								<bean:define id="maxPageNum" name="SearchCommonForm" property="maxPageNum" type="String" /> 
								<div class="gesecond-search-result-nav-area-A01">
										<div class="gesecond-select-action-area-A01">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title gesecond-normal"><label for="selectSearchResults">検索結果<span><bean:write name="SearchCommonForm" property="itemsCount"/></span>件</label></dt>
												<dd class="gesecond-form-data-contents">
												<html:select styleClass="historyshowChangeforhoten gesecond-select gesecond-select-89" styleId="selectSearchResults"  property="maxRows">
													<!-- Mod By SunJiaYang For  SECOND 本店集計 課題対応 2015/01/09 Start -->
													<html:option value="10">10件ずつ</html:option>
													<html:option value="20">20件ずつ</html:option>
													<!-- Mod By SunJiaYang For  SECOND 本店集計 課題対応 2015/01/09 End -->
												</html:select>
												</dd>
											</dl>
											<!-- / .gesecond-select-action-area-A01 --></div>

									<%@ include file="IncludeSearchHeader.jspf"%>
									<!-- / .gesecond-search-result-nav-area-A01 --></div>
				<div class="gesecond-search-result-nav-area-A01">
				<small class="gesecond-normal">※想定残高については約定通り弁済された場合としての残高です。/ ※この画面の月額、想定残高は税抜表示です。</small>
				<div class="gesecond-pagination-aera">
					<ul class="gesecond-pagination">	
						<span class="gesecond-button-wrapper gesecond-button-width-142"><input onclick="doSubmit('DWN');" class="gesecond-button" type="button" name="output" value="CSVファイル出力"></span>
					</ul>
				<!-- / .gesecond-pagination-aera --></div>
				<!-- / .gesecond-search-result-nav-area-A01 --></div>
				<!-- Mod By SunJiaYang For  SECOND 本店集計 課題対応 2015/01/09 -->
				<!-- Add by SunJiaYang for 本店集計 2014/12/09 Start -->
				<div width=100% align=right style="margin-top: -6px;"><small class="gesecond-normal"><font>絞り込み項目に関わらず、</BR>全ての支店営業所の契約中と完了分（過去３年）が全件出力されます</font></small></div>
				<!-- Add by SunJiaYang for 本店集計 2014/12/09 End -->
				<BASEFONT Size="2"><FONT Size="+2">
				<B><FONT Color="#009999">&nbsp;<bean:write name="CommonForm" property="ankTblksnymd" /></FONT> 
				現在</B></FONT></BASEFONT>
				<logic:iterate id="item" name="SearchCommonForm" property="pageList.pageList">
				<logic:present name="item">
					<bean:define name="item" property="ankKokno" id = "ankKokno" />
					<%
						A006VO a006vo = (A006VO)item;
						String sumCd = a006vo.getSumCd()==null?"":(String)a006vo.getSumCd();
					%>
					<div class="gesecond-basic-panel-A01">
						<div class="gesecond-basic-panel-A01-content">
							<div class="gesecond-basic-panel-A01-content-inner">
								<div class="gesecond-action-block-A01">
							
									<div class="gesecond-action-area-L" style="width:900px;">
										<div class="gesecond-toggle-panel">												
											<ul class="gesecond-form-data-list-A01">
												<li>
													<dl class="gesecond-form-definition-A01">
														<dt class="gesecond-form-data-title">契約者名</dt>
														<dd class="gesecond-form-data-contents">
															<span class="gesecond-form-data"><strong class="gesecond-strong"><bean:write name="item" property="knjKeinam" /></strong></span>
														</dd>
													</dl>
												</li>
												<li class="gesecond-devided3">
										<div class="gesecond-form-layout-block" style="width:920px;">
											<div class="gesecond-form-column">
												<dl class="gesecond-form-definition-A01">
												<logic:equal name="item" property="knjSeido" value="クレ">
												<dt class="gesecond-form-data-title">支払総額</dt>
													<dd class="gesecond-form-data-contents">
														<span class="gesecond-form-data gesecond-text-right"><bean:write name="item" property="numKeikin" />円</span>
													</dd>
												</logic:equal>
												<logic:notEqual name="item" property="knjSeido" value="クレ">
													<dt class="gesecond-form-data-title">月額</dt>
													<dd class="gesecond-form-data-contents">
														<span class="gesecond-form-data gesecond-text-right"><bean:write name="item" property="numGetgak" />円</span>
													</dd>
												</logic:notEqual>
												</dl>
												<!-- / .gesecond-form-column --></div>
										<div class="gesecond-form-column">
											<dl class="gesecond-form-definition-A01">
											<logic:equal name="item" property="knjSeido" value="クレ">
											<dt class="gesecond-form-data-title">回数</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="item" property="numKeicnt" /></span>
												</dd>
											</logic:equal>
											<logic:notEqual name="item" property="knjSeido" value="クレ">
												<dt class="gesecond-form-data-title">期間</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="item" property="numKeicnt" />ヶ月</span>
												</dd>
											</logic:notEqual>
											</dl>
											<!-- / .gesecond-form-column --></div>
										<div class="gesecond-form-column">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">支払完了</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="item" property="ankKanym" /></span>
												</dd>
											</dl>
											<!-- / .gesecond-form-column --></div>
										<div class="gesecond-form-column">
											<dl class="gesecond-form-definition-A01"  style="width:240px;">
												<dt class="gesecond-form-data-title" style="width:80px;">支店/営業所</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="item" property="knjjiGyosyonamn" /></span>
												</dd>
											</dl>
											<!-- / .gesecond-form-column --></div>
											<!-- / .gesecond-form-layout-block --></div>
												</li>
											</ul>
										
										
											<ul class="gesecond-form-data-list-A01 gesecond-hide-contents">
												<li class="gesecond-devided3">
													<div class="gesecond-form-layout-block" style="width:920px;">
														<div class="gesecond-form-column">
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">想定残高</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data gesecond-text-right"><bean:write name="item" property="numSotzango" />円</span>
																</dd>
															</dl>
														<!-- / .gesecond-form-column --></div>
													<div class="gesecond-form-column">
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">契約番号</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item" property="ankKeino" /></span>
																</dd>
															</dl>
													<!-- / .gesecond-form-column --></div>
													<div class="gesecond-form-column">
															<dl class="gesecond-form-definition-A01">
																<logic:equal name="item" property="knjSeido" value="クレ">
																<dt class="gesecond-form-data-title">制度</dt>
																	<dd class="gesecond-form-data-contents">
																		<span class="gesecond-form-data">ビジネスローン</span>
																	</dd>
															</logic:equal>
															<logic:notEqual name="item" property="knjSeido" value="クレ">
																<dt class="gesecond-form-data-title">制度</dt>
																	<dd class="gesecond-form-data-contents">
																		<span class="gesecond-form-data"><bean:write name="item" property="knjSeido" /></span>
																	</dd>
															</logic:notEqual>
															</dl>
													<!-- / .gesecond-form-column --></div>
													<div class="gesecond-form-column">
														<dl class="gesecond-form-definition-A01">
															<dt class="gesecond-form-data-title">商品名</dt>
															<dd class="gesecond-form-data-contents">
																<span class="gesecond-form-data" style="width:120px;"><bean:write name="item" property="knjHinnam" /></span>
															</dd>
														</dl>
													</div>
													<!-- / .gesecond-form-layout-block --></div>
												</li>
												<!-- Add By SunJiaYang For 本店集計の修正 2014/12/10 Start -->
												<li class="gesecond-devided3">
													<div class="gesecond-form-layout-block">
														<div class="gesecond-form-column">
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">ｽﾃｰﾀｽ</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data gesecond-text-right"><bean:write name="item" property="anksts_a" /></span>
																</dd>
															</dl>
														<!-- / .gesecond-form-column --></div>
													<!-- / .gesecond-form-layout-block --></div>
												</li>
												<logic:notEmpty name="item" property="itemSub">
												<li>
													<dl class="gesecond-form-definition-A01">
														<dt class="gesecond-form-data-title">物件情報</dt>
														<dd class="gesecond-form-data-contents">
															<ul class="gesecond-item-ul01">
																<logic:iterate id="itemSub" name="item" property="itemSub">
																<li>
																	<table class="gesecond-item-table01">
																		<thead>
																		<tr>
																			<th class="gesecond-itemNum">物件番号</th>
																			<td class="gesecond-itemNum"><bean:write name="itemSub" property="ankbushucd" /></td>
																		</tr>
																		</thead>
																		<tbody>
																		<tr>
																			<th class="gesecond-itemName">物件名</th>
																			<td class="gesecond-itemName"><bean:write name="itemSub" property="knjbushukjnm" /></td>
																			
																			<th class="gesecond-unitNum">台数</th>
																			<td colspan="3" class="gesecond-unitNum"><bean:write name="itemSub" property="numtaisuu" /></td>
																		</tr>
																		<tr>
																			<th class="gesecond-maker">メーカー名</th>
																			<td class="gesecond-maker"><bean:write name="itemSub" property="knjmekanm" /></td>
																			
																			<th class="gesecond-type">型式</th>
																			<td class="gesecond-type"><bean:write name="itemSub" property="ankkata" /></td>
																			
																			<th class="gesecond-productNum">製造番号</th>
																			<td class="gesecond-productNum"><bean:write name="itemSub" property="ankseizaonum" /></td>
																		</tr>
																		<tr>
																			<th class="gesecond-address">物件設置先</th>
																			<td colspan="5" class="gesecond-address"><bean:write name="itemSub" property="knjsechijusho" /></td>
																		</tr>
																		<tr>
																			<th class="gesecond-address">ステータス</th>
																			<td colspan="5" class="gesecond-address"><bean:write name="itemSub" property="anksts_b" /></td>
																		</tr>
																		</tbody>
																	</table>
																</li>
																</logic:iterate>
															</ul>
														</dd>
													</dl>
												</li>
												</logic:notEmpty>
												<!-- Add By SunJiaYang For 本店集計の修正 2014/12/10 End -->
													<li class="gesecond-devided2">
														<div class="gesecond-form-layout-block" style="width:920px;">
															<div class="gesecond-form-column" style="width:220px;">
																<dl class="gesecond-form-definition-A01">
																	<dt class="gesecond-form-data-title">郵便番号</dt>
																	<dd class="gesecond-form-data-contents">
																		<span class="gesecond-form-data gesecond-text-right"><bean:write name="item" property="ankZipno" /></span>
																	</dd>
																</dl>
														<!-- / .gesecond-form-column --></div>
														<div class="gesecond-form-column" style="width:218px;">
																<dl class="gesecond-form-definition-A01">
																	<dt class="gesecond-form-data-title">電話番号</dt>
																	<dd class="gesecond-form-data-contents">
																		<span class="gesecond-form-data"><bean:write name="item" property="ankTelno" /></span>
																	</dd>
																</dl>
													<!-- / .gesecond-form-column --></div>
														<div class="gesecond-form-column">
															<dl class="gesecond-form-definition-A01">
																<dt class="gesecond-form-data-title">承認番号</dt>
																<dd class="gesecond-form-data-contents">
																	<span class="gesecond-form-data"><bean:write name="item" property="ankTyumonNo" /></span>
																</dd>
															</dl>
														</div>
													<!-- / .gesecond-form-layout-block --></div>
											
													</li>
													<li>
														<dl class="gesecond-form-definition-A01">
															<dt class="gesecond-form-data-title">住所</dt>
															<dd class="gesecond-form-data-contents">
																<span class="gesecond-form-data"><bean:write name="item" property="knjJusho" /></span>
															</dd>
														</dl>
													</li>
											</ul>
										
								
										<div class="gesecond-toggle-operation-button googleEventBtn-A006-detail"><span>詳しく見る</span></div>
										<!-- / .gesecond-toggle-panel --></div>
										<!-- / .gesecond-action-area-L --></div>
										<!-- / .gesecond-action-block-A01 --></div>
										<!-- / .gesecond-basic-panel-A01-content-inner --></div>
										<!-- / .gesecond-basic-panel-A01-content --></div>
										<!-- / .gesecond-basic-panel-A01 --></div>
								</logic:present>		
							</logic:iterate>
								<div class="gesecond-search-result-nav-area-A01">
								<%@ include file="IncludeSearchFooter.jspf"%>
								<!-- / .gesecond-search-result-nav-area-A01 --></div>
								</logic:present>
								</logic:notEqual>
									<!-- /gesecond-structure-content --></div>
									<!-- / #gesecond-main-area .gesecond-structure --></div>
									<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
									

					<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
					
					<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
					<div class="gesecond-search-result-nav-area-C01">
					<jsp:include page="IncludeFooterNew.jsp"></jsp:include>
					</div>
					<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->
			
					<html:hidden name="SearchShitenForm" property="mode" styleId="mode" />
				</html:form>
				<div id="jushoArea" style="display: none; width:100%; height: 892px;">
					<%
					String userAgent = session.getAttribute("userAgent") == null ? "" : (String)session.getAttribute("userAgent");
					if ("ipad".equals(userAgent)) {
					%>
					<iframe id="jushoAreaFrame" name="jushoAreaFrame" src="" frameborder="0" width="100%" height="100%" scrolling="no">
					</iframe>
					<%} %>
					</div>
					<div id="keiyakuArea" style="display: none; width:100%; height: 800px;">
					<%
					if ("ipad".equals(userAgent)) {
					%>
					<iframe id="keiyakuAreaFrame" name="keiyakuAreaFrame" src="" frameborder="0" width="100%" height="100%" scrolling="no">
					</iframe>
					<%} %>
					</div>
					<div id="mouxikomiArea" style="display: none; width:100%; height: 800px;">
					<%
					if ("ipad".equals(userAgent)) {
					%>
					<iframe id="mouxikomiAreaFrame" name="mouxikomiAreaFrame" src="" frameborder="0" width="100%" height="100%">
					</iframe>
					<%} %>
				</div>
			<script language="JavaScript" src="js/SearchShiten.js"></script>
			<script language="JavaScript" src="js/CommonFunction.js"></script>
			<%
			if ("ipad".equals(userAgent)) {
			%>
			<script language="JavaScript">
				document.onreadystatechange = function(){
					if (document.readyState=="interactive") {
						$('#mainpage').css({'display':'none'});
						$('#jushoArea').css({'display':'none'});
						$('#keiyakuArea').css({'display':'none'});
						$('#mouxikomiArea').css({'display':'none'});
					}
					if(document.readyState=="complete") {
				        $('#mainpage').css({'display':'block'});
						$('#jushoArea').css({'display':'none'});
						$('#keiyakuArea').css({'display':'none'});
						$('#mouxikomiArea').css({'display':'none'});
			        }
				};
				//住所検索iFrame
				function setJushoArea(){
					$('#mainpage').css({'display':'none'});
					$('#jushoArea').css({'display':'block'});
					$('#keiyakuArea').css({'display':'none'});
					$('#mouxikomiArea').css({'display':'none'});
				}
				function resetJushoArea(){
					$('#mainpage').css({'display':'block'});
					$('#jushoArea').css({'display':'none'});
					$('#keiyakuArea').css({'display':'none'});
					$('#mouxikomiArea').css({'display':'none'});
				}
				//契約iFrame
				function setKeiyakuFrameHeight(){
					var iframe = document.getElementById("keiyakuAreaFrame");
					var iframeHeight = iframe.contentWindow.document.documentElement.scrollHeight;
					if(iframeHeight != 0){
						document.getElementById("keiyakuArea").style.height = iframeHeight+"px";
					}
				}
				function setKeiyakuArea(){
					$('#mainpage').css({'display':'none'});
					$('#jushoArea').css({'display':'none'});
					$('#keiyakuArea').css({'display':'block'});
					$('#mouxikomiArea').css({'display':'none'});
				}
				function resetKeiyakuArea(){
					$('#mainpage').css({'display':'block'});
					$('#jushoArea').css({'display':'none'});
					$('#keiyakuArea').css({'display':'none'});
					$('#mouxikomiArea').css({'display':'none'});
				}
			</script>
		<%} %>
	</body>
</html>