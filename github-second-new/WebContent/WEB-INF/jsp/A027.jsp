<%
//Classification: GE Confidential
/**
*
* File Name: A027.jsp (ＷＥＢ申込(企業情報入力)jsp)
*　　　　 
* Created: 2008/7/9
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 23:04:52 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.3 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/9		TengXiaoJun		新規作成
*	2.0		2009/9/21		CHENXF		電話申込（企業情報入力）
*	3.0		2010/04/08		HUDONG			ITO対応（WEB申込－企業情報入力）
*	4.0		2010/04/15		JiangYun		電話申込（企業情報入力-受付日時項目追加対応）
*	5.0		2010/05/25		HUDONG			ITO対応（WEB申込－20100525変更）
*	6.0		2010/06/15		HUDONG			ITO対応（WEBサービス－実装UNT002）
*	7.0		2012/04/11		HUDONG			S0120006（WEB申込－取扱店担当者の追加）
*	8.0		2012/06/22		HUDONG			TDB引用
*	9.0		2012/08/15		Jiangmq			GEA_SECOND改善
*	10.0	2013/01/21		SUNJIAYANG		サーバのチェックメッセジー内容表示位置調整
*   11.0    2014/04/14      ZengCheng       google analytics追加
*   12.0    2016/08/05      LiuChong        AutoComplete
*   13.0    2016/12/20      DongZhenGang        TDB引用廃止
*   14.0    2016/12/26      DongZhenGang        法人情報検索機能追加
**/
%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ page import = "jp.co.gesc.base.constant.SystemConstant" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@ taglib uri = "/WEB-INF/struts-tiles.tld" prefix="tiles" %>

<bean:define id="ankStoreFlag" name="ankStoreFlag" scope="session" type="String"/>
<bean:define id="StoreName" name="StoreName" scope="session" type="String"/>
<bean:define id="UserName" name="UserName" scope="session" type="String"/>
<bean:define id="storeFlg" name="storeFlg" scope="session" type="String"/>
<bean:define id="SanyoAgent" name="SanyoAgent" scope="session" type="String"/>
<%
	String isUser = (String) request.getSession().getAttribute("isUser");
	if (isUser == null) {
		
		isUser = "";
		
	}
	// ADD BY WANGZHEN FOR 電話申込（メニュー） START
	// ｽﾄｱｺｰﾄﾞ入力ｱﾝｶｰ利用可能フラグ
	String CanUseStoreInput="";
	if (request.getSession().getAttribute("CanUseStoreInput")!= null) {
		CanUseStoreInput = (String)request.getSession().getAttribute("CanUseStoreInput");
	}	
	// ADD BY WANGZHEN FOR 電話申込（メニュー） END
%>

<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
<title>審査申込 企業情報入力 | <%=SystemConstant.COMPANY_NAME%></title>

<link rel="stylesheet" href="css/base.structure.css">
<link rel="stylesheet" href="css/base.component.css">
<link rel="stylesheet" href="css/mod_parts.css">
<style type="text/css">
	a.teikokuSearch:link	{text-decoration:none;		color:#3a73b6;}
	a.teikokuSearch:visited	{text-decoration:none;		color:#3a73b6;}
	a.teikokuSearch:hover	{text-decoration:underline;	color:#3a73b6;}
	a.teikokuSearch:active	{text-decoration:none;		color:#3a73b6;}
</style>
<script src="js/tracking.js"></script>
<SCRIPT language="JavaScript" src="js/CommonFunction.js"></SCRIPT>
<SCRIPT language="VbScript" src="js/CheckStringData.vbs"></SCRIPT>
<SCRIPT language="JavaScript" src="js/ClientErrorMessage.js"></SCRIPT>
<!--[if IE]>
<link rel="stylesheet" href="css/ie.css">
<![endif]-->

<script src="js/jquery-1.7.2.min.js"></script>

<!-- +localScript -->

<script src="js/inputSelector.js"></script>
<!-- +/localScript -->

<script src="js/jquery.ah-placeholder.js"></script>
<script src="js/ui.js"></script>
<!-- <script src="js/validation.js"></script> -->


<!--[if lt IE 9]>
<script src="js/html5.js"></script>
<![endif]-->

<script language="JavaScript">
	//iPadの判断
	$(document).ready(function(){
		if(navigator.userAgent.indexOf('iPad') != -1){
			$("#searchBtnId").hide();
			$("#searchLinkId").show();
		}else{
			$("#searchBtnId").show();
			$("#searchLinkId").hide();
		}
		
		// ADD BY ShanYi FOR AMLプロセス 20161223 start
		if($("#ankwebmouniuHidden").val() == "6"){
			$("#radioHoujinKensaku01").val("6");
			$("#radioHoujinKensaku01").parent().addClass("gesecond-checked");
			$("#radioHoujinKensaku01").attr('checked','checked');
			$("#selectCompanyName option[value='"+$("#hiKoKbnHiddenSelect").val()+"']").attr("selected","selected");
		} else if ($("#ankwebmouniuHidden").val() == "1"){
				$("#inputAll").css('display','inline');
		}
		// ADD BY ShanYi FOR AMLプロセス 20161223 end
	});
	var refresh = "";
<%
String refresh = (String)request.getAttribute("refresh");
if(refresh != null){
	
	if(Integer.parseInt(refresh) == 4){
		//TDBから、検索結果が存在しない、警告メッセージを表示する。
	%>
	<%
	}else if(Integer.parseInt(refresh) == 6){
		//TDBから、検索結果が存在する、引用した後で、企業コードが入力不可になる。
	%>
	jQuery(function($) {
		$(document).ready(function(){
			$("#teikokuQuotationVal").attr("readonly","readonly").attr('tabindex','-1');
			$("#teikokuQuotationVal").addClass("gesecond-disabled");
			$("#span_teikokuQuotation").html('<input type="button" id="tdbResetId" value="リセット" class="teikokuQuotation gesecond-button"/>');
			// ADD BY ShanYi FOR AMLプロセス 20161223 start
			if($("#ankwebmouniuHidden").val() == "6"){
				$("#radioHoujinKensaku01").val("6");
				$("#radioHoujinKensaku01").parent().addClass("gesecond-checked");
				$("#radioHoujinKensaku01").attr('checked','checked');
				////法人呼称(hidden)
				$("#hiKoKbnHiddenSelect").val($("#selectCompanyName").val());
			};
			// ADD BY ShanYi FOR AMLプロセス 20161223 end
		})
	});
	<%
	}else if(Integer.parseInt(refresh) == 7){
	%>
		alert("取引先情報は存在していない");
		refresh = "7";
	<%
	}else if(Integer.parseInt(refresh) == 2){
	%>
		window.onload = popUpAddrList;
	<%
	}
}
%>
	
	function popUpAddrList() {
		document.forms["A026Form"].elements["a027vo01.isPopWIn"].value="";
		var url = "A027_02.do?mode=SELINI&ankZip1=" + document.forms["A026Form"].elements["a027vo01.zipNo1"].value + "&ankZip2=" + document.forms["A026Form"].elements["a027vo01.zipNo2"].value;
		popUpWindow(url,1200,800,0,0,0,1,0,0);
	}
	
	function showAddr() {	
		document.forms["A026Form"].elements["mode"].value = 'SEL';
		document.forms["A026Form"].submit();	
	}
	
	function chkPostNo() {
		var str;
	
		str = document.forms["A026Form"].elements["a027vo01.zipNo1"].value;
		if (((event.keyCode >= 96) && (event.keyCode <= 105)) ||
			((event.keyCode >= 48) && (event.keyCode <= 57))) {
			if (str.length == 3) {
				document.forms["A026Form"].elements["a027vo01.zipNo2"].focus();
				document.forms["A026Form"].elements["a027vo01.zipNo2"].select();
			}
		}
	}
	
	function clearJuSho() {
		/* 住所 */
		document.forms["A026Form"].elements["a027vo01.keiJuSho_N1"].value="";
		document.forms["A026Form"].elements["a027vo01.keiJuSho_N2"].value="";
		document.forms["A026Form"].elements["a027vo01.keiJuSho_N3"].value="";
		document.getElementById("P_keiJuSho_N1").innerHTML = "";
		/* 住所(フリカナ)*/
		document.forms["A026Form"].elements["a027vo01.keiJuSho1"].value="";
		document.forms["A026Form"].elements["a027vo01.keiJuSho2"].value="";
		document.forms["A026Form"].elements["a027vo01.keiJuSho3"].value="";
		document.getElementById("P_keiJuSho1").innerHTML = "";
		
		/* 市区コード*/	
		document.forms["A026Form"].elements["a027vo01.shikucd"].value="";
	}
	
	function clearKokno() {
		document.forms["A026Form"].elements["a027vo01.kokno"].value = "";
	}
	
	function setSearchAddr(zipNO1, zipNO2, addrValue1, addrValue2, addrValue4, addrValue5,shikucd) {
		/* 郵便番号 */
		document.getElementById("zipNumVal01").value=String(zipNO1);
		document.getElementById("zipNumVal02").value=String(zipNO2);
		
		/* 住所 */
		document.getElementById("keiJuSho_N1").value=String(addrValue1);
		document.getElementById("P_keiJuSho_N1").innerHTML = String(addrValue1);
		document.getElementById("keiJuSho_N2").value=String(addrValue2);
		document.getElementById("keiJuSho_N3").value="";
		/* 住所(フリカナ)*/
		document.getElementById("keiJuSho1").value=String(addrValue4);
		document.getElementById("P_keiJuSho1").innerHTML = String(addrValue4);
		document.getElementById("keiJuSho2").value=String(addrValue5);
		document.getElementById("keiJuSho3").value="";
		/* 市区コード*/	
		document.getElementById("shikucd").value=String(shikucd);
		// 住所なし
		if (document.forms["A026Form"].elements["a027vo01.isAlertNoFind"].value == '1') {
			moveCursorToEnd(document.getElementById("zipNumVal01"));
		} else {
			moveCursorToEnd(document.getElementById("keiJuSho_N2"));
		}
	}
	
	function setContract(_acc_cd,_sumCd) {
		$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
		$('#loading-wrapper').height($("body").height());
		$('#loading-wrapper').width($("body").width());
		setTimeout(function(){
			// ADD BY ShanYi FOR AMLプロセス 20170220 start
			clearAllVal();
			$("#ankwebmouniuHidden").val("3");
			// ADD BY ShanYi FOR AMLプロセス 20170220 end
			$("#acc_cd").val(_acc_cd);
			$("#sumCd").val(_sumCd);
			$("#citationFlg").val(0);
			$("#mode").val("CPY");
			$("#A027Form").submit();
		}, 1000);
	
		$(window).unload(function(){
			$("#loading").remove();
		});
	}
	
	function setHistoryContract(partners_cd, corporatedesignationba_cls, corporatedesignation_cls, applicantKanji_nm, applicantKana_nm, phone_no, postal_cd, municipality_kanji_nm, addressKanjiDetail_nm, municipality_kana_nm, addressKanaDetail_nm, applicant_no, shikucd, sum_cd) {
		// ADD BY ShanYi FOR AMLプロセス 20170204 start
		clearAllVal();
		$("#ankwebmouniuHidden").val("4");
		// ADD BY ShanYi FOR AMLプロセス 20170204 end
		$("#acc_cd").val(partners_cd);
		$("#radioCompanyNotation01").parent().removeClass("gesecond-disabled");
		$("#radioCompanyNotation02").parent().removeClass("gesecond-disabled");
		if (corporatedesignationba_cls == "1") {
			$("#radioCompanyNotation01").parent().addClass("gesecond-checked");
			$("#radioCompanyNotation02").parent().removeClass("gesecond-checked");
		} else if (corporatedesignationba_cls == "2") {
			$("#radioCompanyNotation02").parent().addClass("gesecond-checked");
			$("#radioCompanyNotation01").parent().removeClass("gesecond-checked");
		}
		$("#selectCompanyName").val(corporatedesignation_cls);
		$("#contractCompanyName").val(applicantKanji_nm);
		$("#contractCompanyNameKana").val(applicantKana_nm);
		var arryTel_no = phone_no.split("-");
		for (index = 0;index < arryTel_no.length; index ++) {
			$("#mainTelVal0" + (index + 1) + "").val(arryTel_no[index]);
		}
		var arryPost_no = postal_cd.split("-");
		$("#zipNumVal01").val(arryPost_no[0]);
		$("#zipNumVal02").val(arryPost_no[1]);
		$("#keiJuSho_N1").val(municipality_kanji_nm);
		$("#P_keiJuSho_N1").text(municipality_kanji_nm);
		$("#keiJuSho_N2").val(addressKanjiDetail_nm);
		$("#keiJuSho1").val(municipality_kana_nm);
		$("#P_keiJuSho1").text(municipality_kana_nm);
		$("#keiJuSho2").val(addressKanaDetail_nm);
		$("#applicantNo").val(applicant_no);
		$("#shikucd").val(shikucd);
		$("#sumCd").val(sum_cd);
		$('#gesecond-company-info-input-area').slideDown();
		$('.gesecond-company-address-kana').css({'display':'block'});
		$('.gesecond-select-company-name').removeAttr("disabled").closest("label").removeClass("gesecond-disabled");
		$('#contractCompanyName').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
		$('#keiJuSho_N2').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
		
		//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
		$('#zipNumVal01').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
		$('#zipNumVal02').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
		$('.searchAddressForA027').css({'display':'inline'});
		$('.gesecond-button-width-142').css({'display':'inline'});
		//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END
			
		$('#contractCompanyNameKana').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
		$('#mainTelVal01').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
		$('#mainTelVal02').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
		$('#mainTelVal03').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
		$('small#gesecond-zip-message1,small#gesecond-zip-message2,small#gesecond-zip-message3').css({'display':'none'});
		$('.gesecond-zip-number-search,.gesecond-zip-number').css({'display':'block'});
	}
	
	//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
	function sethojinHistoryContract(seearch_hojinNameVal, seearch_selectPrefectural, seearch_tel01, seearch_tel02, seearch_tel03, buttonKbn,tdbCd,partners_cd, corporatedesignationba_cls, corporatedesignation_cls, applicantKanji_nm, applicantKana_nm, phone_no, postal_cd, municipality_kanji_nm, addressKanjiDetail_nm, municipality_kana_nm, addressKanaDetail_nm, applicant_no, shikucd, sum_cd, corporateNumber, dunsNo) {
		//エラー表示を削除
		$("p.gesecond-error").remove();
		$("body *").removeClass("gesecond-error");
		$("#hojinNameVal").val(seearch_hojinNameVal);
		$("#selectPrefectural").val(seearch_selectPrefectural);
		$("#houjinJyouhouTelVal01").val(seearch_tel01);
		$("#houjinJyouhouTelVal02").val(seearch_tel02);
		$("#houjinJyouhouTelVal03").val(seearch_tel03);
		// 法人引用POPUP画面から確認ボタンを押下の場合
		if(buttonKbn == "chooseSubmit"){
			$("#inputAll").css('display','none');
			//取引先ｺｰﾄ
			$("#acc_cd").val(partners_cd);
			////表記
			$("#radioCompanyNotation01").parent().removeClass("gesecond-disabled");
			$("#radioCompanyNotation02").parent().removeClass("gesecond-disabled");
			if (corporatedesignationba_cls == "1") {
				$("#radioCompanyNotation01").attr("checked",true);
				$("#radioCompanyNotation01").parent().addClass("gesecond-checked");
				$("#radioCompanyNotation02").parent().removeClass("gesecond-checked");
			} else if (corporatedesignationba_cls == "2") {
				$("#radioCompanyNotation02").attr("checked",true);
				$("#radioCompanyNotation02").parent().addClass("gesecond-checked");
				$("#radioCompanyNotation01").parent().removeClass("gesecond-checked");
			} else if ("" == corporatedesignationba_cls) {
				//法人格前後表記区分 = ブランク
				$("#radioCompanyNotation01").attr("checked",false);
				$("#radioCompanyNotation02").attr("checked",false);
				$("#radioCompanyNotation01").parent().removeClass("gesecond-checked");
				$("#radioCompanyNotation02").parent().removeClass("gesecond-checked");
			}
			//法人呼称
			$("#selectCompanyName option").each(function(){  
	        	if($(this).text() == corporatedesignation_cls){
	        		$(this).attr("selected","selected");
	        	}
        	}); 
			//契約法人名
			$("#contractCompanyName").val(applicantKanji_nm);
			//法人名ｶﾅ
			$("#contractCompanyNameKana").val(applicantKana_nm);
			//代表電話番号
			if(""!=phone_no && "null"!=phone_no && null!=phone_no && "0"!=phone_no){
				var arryTel_no = phone_no.split("-");
				for (index = 0;index < arryTel_no.length; index ++) {
					$("#mainTelVal0" + (index + 1) + "").val(arryTel_no[index]);
				}
				var tel01Val = $("#mainTelVal01").val();
				if(tel01Val.length<2){
					$("#mainTelVal01").val(("00" + tel01Val).slice(-2));
				}
				$('#mainTelVal01').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
				$('#mainTelVal02').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
				$('#mainTelVal03').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
				//TRS検索時、tel手入力Flg
				$("#isInputTelFromTSRSearch").val("1");
			} else {
				$("#mainTelVal01").val("");
				$("#mainTelVal02").val("");
				$("#mainTelVal03").val("");
				$('#mainTelVal01').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
				$('#mainTelVal02').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
				$('#mainTelVal03').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
				$("#isInputTelFromTSRSearch").val("");
			}
			//郵便番号
			if (postal_cd != null && postal_cd != ""){
				if(postal_cd.indexOf("-") == -1){
					$("#zipNumVal01").val(postal_cd.substring(0,3));
					$("#zipNumVal02").val(postal_cd.substring(3,7));
				} else {
					var arryPost_no = postal_cd.split("-");
					$("#zipNumVal01").val(arryPost_no[0]);
					$("#zipNumVal02").val(arryPost_no[1]);
				}
			} else {
					$("#zipNumVal01").val("");
					$("#zipNumVal02").val("");
			}
			//都道府県市区漢字
			$("#keiJuSho_N1").val(municipality_kanji_nm);
			$("#P_keiJuSho_N1").text(municipality_kanji_nm);
			//以下住所漢字
			$("#keiJuSho_N2").val(addressKanjiDetail_nm);
			//都道府県市区ｶﾅ
			$("#keiJuSho1").val(municipality_kana_nm);
			$("#P_keiJuSho1").text(municipality_kana_nm);
			//以下住所ｶﾅ
			$("#keiJuSho2").val(addressKanaDetail_nm);
			//ITO取引先コード
			$("#applicantNo").val(applicant_no);
			//市区コード
			$("#shikucd").val(shikucd);
			//本社コード
			$("#sumCd").val(sum_cd);
			//法人番号
			$("#corporateNumber").val(corporateNumber);
			//ダンズナンバ
			$("#dunsNo").val(dunsNo);
			//TDBコード
			if(null==tdbCd || ""==tdbCd || "null"==tdbCd){
				$("#tdbCd").val("");
			} else {
				$("#tdbCd").val(tdbCd);
			}
			//法人呼称(hidden)
			$("#hiKoKbnHiddenSelect").val($("#selectCompanyName").val());
			//入力方法
			$("#radioHoujinKensaku01").val("6");
			$("#ankwebmouniuHidden").val("6");
			
			$('#gesecond-company-info-input-area').slideDown();
			//住所検索ボタン
			$('.gesecond-button-width-142').css({'display':'none'});
			//住所カナ 入力エリア
			$('.gesecond-company-address-kana').css({'display':'none'});
			$('#keiJuSho2').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
			$('#keiJuSho_N2').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
			//契約法人名
			$('#contractCompanyName').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
			//郵便番号
			$('#zipNumVal01').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
			$('#zipNumVal02').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
			//メッセージ
			$('small#gesecond-zip-message1,small#gesecond-zip-message2,small#gesecond-zip-message3').css({'display':'none'});
			//郵便番号
			$('.gesecond-zip-number-search,.gesecond-zip-number').css({'display':'block'});
			//法人呼称
			$('select.gesecond-select-company-name').attr("disabled", "disabled").closest("label").addClass("gesecond-disabled");
			$('input.gesecond-select-company-name').attr("readonly", "readonly").attr('tabindex','-1').closest("label").addClass("gesecond-disabled");
			//・前表記・後表記
			if ($("#radioCompanyNotation01").attr("checked") == "checked") {
				$("#radioCompanyNotation01").parent().addClass("gesecond-checked");
				$("#radioCompanyNotation02").parent().removeClass("gesecond-checked");
				$("#radioCompanyNotation01").parent().removeClass("gesecond-disabled");
			} else if ($("#radioCompanyNotation02").attr("checked") == "checked") {
				$("#radioCompanyNotation02").parent().addClass("gesecond-checked");
				$("#radioCompanyNotation01").parent().removeClass("gesecond-checked");
				$("#radioCompanyNotation02").parent().removeClass("gesecond-disabled");
			} else {
				//法人格前後表記区分 = ブランク
				$("#radioCompanyNotation01").parent().removeClass("gesecond-checked");
				$("#radioCompanyNotation01").parent().addClass("gesecond-disabled");
				$("#radioCompanyNotation02").parent().removeClass("gesecond-checked");
				$("#radioCompanyNotation02").parent().addClass("gesecond-disabled");
			}
			if (""!=dunsNo && null!=dunsNo && "null"!=dunsNo ){
				//法人名ｶﾅ
				$('#contractCompanyNameKana').attr("readonly", "readonly").attr('tabindex','-1').addClass("gesecond-disabled");
			} else {
				//法人名ｶﾅ
				$('#contractCompanyNameKana').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
			}
		} else {
			clearAllVal();
			$("#inputAll").css('display','inline');
			//入力方法
			$("#radioHoujinKensaku01").val("1");
			$("#ankwebmouniuHidden").val("1");
			//表記
			$("#radioCompanyNotation01").parent().removeClass("gesecond-disabled");
			$("#radioCompanyNotation02").parent().removeClass("gesecond-disabled");
			$("#radioCompanyNotation02").parent().removeClass("gesecond-checked");
			$("#radioCompanyNotation01").parent().addClass("gesecond-checked");
			$("#radioCompanyNotation01").attr("checked",true);
			
			$('#gesecond-company-info-input-area').slideDown();
			$('.gesecond-company-address-kana').css({'display':'block'});
			$('.searchAddressForA027').css({'display':'inline'});
			$('.gesecond-button-width-142').css({'display':'inline'});
			$('.gesecond-select-company-name').removeAttr("disabled").closest("label").removeClass("gesecond-disabled");
			$('#contractCompanyName').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
			$('#contractCompanyNameKana').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
			$('#mainTelVal01').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
			$('#mainTelVal02').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
			$('#mainTelVal03').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
			$('#zipNumVal01').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
			$('#zipNumVal02').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
			$('#keiJuSho2').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
			$('#keiJuSho_N2').removeAttr("readonly").removeAttr("tabindex").removeClass("gesecond-disabled");
			$('small#gesecond-zip-message1,small#gesecond-zip-message2,small#gesecond-zip-message3').css({'display':'inline'});
			$('.gesecond-zip-number-search,.gesecond-zip-number').css({'display':'block'});
		}
	}
	
	function clearAllVal() {
			//取引先ｺｰﾄ
			$("#acc_cd").val("");
			//法人呼称
			$("#selectCompanyName").val("0");
			//法人呼称(hidden)
			$("#hiKoKbnHiddenSelect").val("");
			//契約法人名
			$("#contractCompanyName").val("");
			//法人名ｶﾅ
			$("#contractCompanyNameKana").val("");
			//代表電話番号
			$("#mainTelVal01").val("");
			$("#mainTelVal02").val("");
			$("#mainTelVal03").val("");
			//郵便番号
			$("#zipNumVal01").val("");
			$("#zipNumVal02").val("");
			//都道府県市区漢字
			$("#keiJuSho_N1").val("");
			$("#P_keiJuSho_N1").text("");
			//以下住所漢字
			$("#keiJuSho_N2").val("");
			//都道府県市区ｶﾅ
			$("#keiJuSho1").val("");
			$("#P_keiJuSho1").text("");
			//以下住所ｶﾅ
			$("#keiJuSho2").val("");
			//ITO取引先コード
			$("#applicantNo").val("");
			//市区コード
			$("#shikucd").val("");
			//本社コード
			$("#sumCd").val("");
			//法人番号
			$("#corporateNumber").val("");
			//ダンズナンバ
			$("#dunsNo").val("");
			//TDBコード
			$("#tdbCd").val("");
			//TRS検索時、tel手入力Flg
			$('#isInputTelFromTSRSearch').val("");
	}
	//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END
	
</script>
<script type="text/javascript">
	$(document).ready(function(){
		var ua = navigator.userAgent.toLowerCase();
		s = ua.match(/firefox/i);
	    if (s == "firefox") {
			$('#zipNumVal01').bind('keyup', 	
				function () {
					var str;
					str = $("#zipNumVal01").val();
					if (str.length == 3) {
						$("#zipNumVal02").focus();
						$("#zipNumVal02").select();
					}
			});
		}
	});
</script>

	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->
	
</head>
<bean:define id="CommonForm" name="A026Form"/>
<body id="web-application-02">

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
<html:form action="/A027.do" styleId="A027Form">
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
<html:hidden name="CommonForm" property="a026vo01.ankUkehou" styleId="ankUkehou"/>
<html:hidden name="CommonForm" property="a026vo01.storeUserName" styleId="storeUserName"/>
<html:hidden name="CommonForm" property="a026vo01.ukeYear"/>
<html:hidden name="CommonForm" property="a026vo01.ukeMonth"/>
<html:hidden name="CommonForm" property="a026vo01.ukeDay"/>
<html:hidden name="CommonForm" property="a026vo01.ukeHour"/>
<html:hidden name="CommonForm" property="a026vo01.ukeMinute"/>
<html:hidden name="CommonForm" property="a026vo01.ankyoshinoFlag" styleId="ankyoshinoFlag"/>
<html:hidden name="CommonForm" property="a026vo01.resetFlag"/>
<html:hidden name="CommonForm" property="a026vo01.ankJudgeResultNotice"/>
<html:hidden name="CommonForm" property="a026vo01.ankJudgeResultNotice2"/>
<html:hidden name="CommonForm" property="a026vo01.ankContractOutputFlg"/>
<!--　2016/08/05 add by LiuChong for AutoComplete Start -->
<html:hidden name="CommonForm" property="autoComName" styleId="autoComName"/>
<html:hidden name="CommonForm" property="autoComNameMail" styleId="autoComNameMail"/>
<html:hidden name="CommonForm" property="ankacars" styleId="ankacars"/>
<!--　2016/08/05 add by LiuChong for AutoComplete End -->
<html:hidden name="CommonForm" property="a027vo01.kokno"/>
<html:hidden name="CommonForm" property="a027vo01.citationFlg" styleId="citationFlg"/>
<html:hidden name="CommonForm" property="a027vo01.addrErrMsg"/>
<html:hidden name="CommonForm" property="a027vo01.addrErrChar"/>
<html:hidden name="CommonForm" property="a027vo01.shikucd" styleId="shikucd"/>
<html:hidden name="CommonForm" property="a027vo01.shiHonKinDisp"/>
<html:hidden name="CommonForm" property="a027vo01.isPopWIn"/>
<html:hidden name="CommonForm" property="a027vo01.acc_cd" styleId="acc_cd"/>
<html:hidden name="CommonForm" property="a027vo01.sumCd" styleId="sumCd"/>
<html:hidden name="CommonForm" property="a027vo01.isAlertNoFind" styleId="isAlertNoFind"/>
<html:hidden name="CommonForm" property="a027vo01.hojinHidden" styleId="hojinHidden"/>
<html:hidden name="CommonForm" property="a027vo01.zipNo"/>
<html:hidden name="CommonForm" property="a027vo01.syoZaiTiiSitaNa"/>
<html:hidden name="CommonForm" property="a027vo01.hoKoZgKbnHidden"/>
<html:hidden name="CommonForm" property="a027vo01.ankKeiTelNoForTDB" styleId="ankKeiTelNoForTDB"/>
<html:hidden name="CommonForm" property="a027vo01.keiJuSho_N"/>
<html:hidden name="CommonForm" property="mode" styleId="mode"/>
<html:hidden name="CommonForm" property="a027vo01.applicantNo" styleId="applicantNo"/>
<html:hidden name="CommonForm" property="a027vo01.errFlag" styleId="errFlag"/>
<html:hidden name="CommonForm" property="sinkiFlg" styleId="sinkiFlg"/>
<html:hidden name="CommonForm" property="a027vo01.inputMoney"/>
<html:hidden name="CommonForm" property="a027vo01.alertTDBmsg" styleId="alertTDBmsg"/>

<!-- ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START -->
<html:hidden name="CommonForm" property="a027vo01.corporateNumber" styleId="corporateNumber"/>
<html:hidden name="CommonForm" property="a027vo01.dunsNo" styleId="dunsNo"/>
<html:hidden name="CommonForm" property="a027vo01.tdbcd" styleId="tdbCd"/>
<html:hidden name="CommonForm" property="a027vo01.ankwebmouniu" styleId="ankwebmouniuHidden"/>
<html:hidden name="CommonForm" property="a027vo01.hiKoKbnHiddenS" styleId="hiKoKbnHiddenSelect"/>
<html:hidden name="CommonForm" property="a027vo01.isInputTelFromTSRSearch" styleId="isInputTelFromTSRSearch"/>
<!-- ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END -->

<div id="gesecond-main-area-header">
<header id="gesecond-heading-lvl01">
<h1><img src="images/h1_ttl_01.png" alt="審査申込" /></h1>
</header>
<div id="gesecond-topic-path-A01" class="gesecond-step-02">
<ul>
<li id="gesecond-step-text-01">ご担当者様情報確認</li>
<li id="gesecond-step-text-02"><em>企業情報入力</em></li>
<li id="gesecond-step-text-03">物件情報入力</li>
<li id="gesecond-step-text-04">入力内容確認</li>
<li id="gesecond-step-text-05">申込完了</li>
</ul>
<!-- / #gesecond-topic-path-A02 --></div>
<!-- / #gesecond-main-area-header --></div>
<div class="gesecond-ui-corner-left">
	<jsp:include page="showErrorMessage.jsp"></jsp:include>
</div>
<header class="gesecond-heading-lvl02">
<h2>お取引種類を選択してください</h2>
</header>

<div class="gesecond-basic-panel-A02">
<div class="gesecond-basic-panel-A02-content">
<div class="gesecond-basic-panel-A02-content-inner">
<ul class="gesecond-form-data-list-A01 gesecond-form-data-title-113">
<li>
<dl class="gesecond-form-definition-A01">
<dt class="gesecond-form-data-title">取引種類</dt>
<dd class="gesecond-form-data-contents">
<logic:equal name="CommonForm" property="a026vo01.ankUkehou" value="<%=SystemConstant.ANKUKEHOU_WEB %>">
<div class="gesecond-radio-group">
	<div class="gesecond-ui-corner-left">
    <label class="gesecond-a027-label-typeSelect gesecond-checked gesecond-inputselect" for="radioLease">
	<html:radio name="CommonForm" property="a027vo01.typeSelect" styleClass="gesecond-radio" value="1" styleId="radioLease"/>
	<span class="gesecond-outer"><span class="gesecond-inner">リース</span></span></label>
	<!-- / .gesecond-ui-corner-left --></div>
    <div class="gesecond-ui-corner-right">
    <label for="radioLoan" class="gesecond-a027-label-typeSelect gesecond-inputselect">
	<html:radio name="CommonForm" property="a027vo01.typeSelect" styleClass="gesecond-radio" value="2" styleId="radioLoan"/>
	<span class="gesecond-outer"><span class="gesecond-inner">ビジネスローン</span></span></label>
	<!-- / .gesecond-ui-corner-right --></div>
<!-- / .gesecond-radio-group --></div>
</logic:equal>
<logic:notEqual name="CommonForm" property="a026vo01.ankUkehou" value="<%=SystemConstant.ANKUKEHOU_WEB %>">
<div class="gesecond-radio-group">
	<div class="gesecond-ui-btn-single">
    <label class="gesecond-a027-label-typeSelect gesecond-checked gesecond-inputselect" for="radioLease">
	<html:radio name="CommonForm" property="a027vo01.typeSelect" styleClass="gesecond-radio" value="1" styleId="radioLease"/>
	<span class="gesecond-outer"><span class="gesecond-inner">リース</span></span></label>
	<!-- / .gesecond-ui-corner-left --></div>
<!-- / .gesecond-radio-group --></div>
</logic:notEqual>
</dd>
<dt class="gesecond-form-data-title"></dt>
<dd><div id="gesecond-radio-error-msg"></div></dd>
</dl>
</li>
</ul>
<!-- / .gesecond-basic-panel-A02-content-inner --></div>
<!-- / .gesecond-basic-panel-A02-content --></div>
<!-- / .gesecond-basic-panel-A02 --></div>


<header class="gesecond-heading-lvl02">
<h2>お申込形態を選択してください</h2>
</header>

<div class="gesecond-basic-panel-A02">
<div class="gesecond-basic-panel-A02-content">
<div class="gesecond-basic-panel-A02-content-inner">

<ul class="gesecond-form-data-list-A01 gesecond-form-data-title-113">
<li>
<dl class="gesecond-form-definition-A01">
<dt class="gesecond-form-data-title">申込形態</dt>
<dd class="gesecond-form-data-contents">
<div class="gesecond-data-field-group">
<div class="gesecond-data-field gesecond-with-border">
<fieldset class="gesecond-fieldset">
<legend class="gesecond-legend">新たにお申込頂くお客様</legend>
<div class="gesecond-radio-group">
	<div class="gesecond-ui-btn-single">
    <label class="gesecond-input-new-group gesecond-inputselect" for="radioNewGroup">
	<html:radio name="CommonForm" property="a027vo01.stateSelect" styleClass="gesecond-radio" styleId="radioNewGroup" value="1"></html:radio>
	<span class="gesecond-outer"><span class="gesecond-inner">新規</span></span></label>
	<!-- / .gesecond-ui-btn-single--></div>
<!-- / .gesecond-radio-group --></div>
</fieldset>
<!-- / .gesecond-data-field gesecond-with-border --></div>

<div class="gesecond-data-field gesecond-with-border">
<fieldset class="gesecond-fieldset">
<legend class="gesecond-legend">すでに弊社と契約のあるお客様</legend>
<div class="gesecond-radio-group">
	<div class="gesecond-ui-corner-left">
    <label class="gesecond-input-ge-group gesecond-inputselect" for="radioGeGroup01">
	<html:radio name="CommonForm" property="a027vo01.stateSelect" styleClass="gesecond-radio" styleId="radioGeGroup01" value="2"></html:radio>
	<span class="gesecond-outer"><span class="gesecond-inner">当社契約先増設</span></span></label>
	<!-- / .gesecond-ui-corner-left --></div>
    <div class="gesecond-ui-corner-right">
    <label class="gesecond-input-ge-group gesecond-inputselect" for="radioGeGroup02">
	<html:radio name="CommonForm" property="a027vo01.stateSelect" styleClass="gesecond-radio" styleId="radioGeGroup02" value="3"></html:radio>
	<span class="gesecond-outer"><span class="gesecond-inner">当社契約先入替</span></span></label>
	<!-- / .gesecond-ui-corner-right --></div>
<!-- / .gesecond-radio-group --></div>
</fieldset>
<!-- / .gesecond-data-field gesecond-with-border --></div>
<!-- / .gesecond-data-field-group --></div>
</dd>
</dl>
</li>
</ul>
<!-- / .gesecond-basic-panel-A02-content-inner --></div>
<!-- / .gesecond-basic-panel-A02-content --></div>
<!-- / .gesecond-basic-panel-A02 --></div>



<!--======================== input-method-select-area =============================-->
<div id="input-method-select-area">
<header class="gesecond-heading-lvl02">
<h2>企業情報の入力方法を選択してください</h2>
</header>

<div class="gesecond-basic-panel-A02">
<div class="gesecond-basic-panel-A02-content">
<div class="gesecond-basic-panel-A02-content-inner">
<ul class="gesecond-form-data-list-A01 gesecond-form-data-title-113">
<li>
<dl class="gesecond-form-definition-A01">
<dt class="gesecond-form-data-title">入力方法</dt>
<dd class="gesecond-form-data-contents">



<div class="gesecond-radio-group gesecond-large gesecond-quotation-radio-group-01">
<!-- ADD BY ShanYi FOR AMLプロセス 20161223 start -->
<%-- 
	<div class="gesecond-ui-corner-left">
    <label class="gesecond-input-new-all gesecond-inputselect" for="radioNewAll">
	<html:radio name="CommonForm" property="a027vo01.ankwebmouniu" styleClass="gesecond-radio" value="1" styleId="radioNewAll" />
	<span class="gesecond-outer"><span class="gesecond-inner googleEventBtn">全項目を新規入力</span></span></label>
	<!-- / .gesecond-ui-corner-left --></div>
    <div class="gesecond-ui-corner-rectangel">
    <label class="gesecond-teikoku-quotation gesecond-inputselect" for="radioTeikokuQuotation01">
	<html:radio name="CommonForm" property="a027vo01.ankwebmouniu" styleClass="gesecond-radio" value="2" styleId="radioTeikokuQuotation01" />
	<span class="gesecond-outer"><span class="gesecond-inner googleEventBtn">帝国データバンク引用</span></span></label>
	<!-- / .gesecond-ui-corner-right --></div>
 --%>	
   <div class="gesecond-ui-corner-left">
    <label class="gesecond-input-radioHoujinKensaku01 gesecond-inputselect" for="radioHoujinKensaku01">
	<html:radio name="CommonForm" property="a027vo01.ankwebmouniu" styleClass="gesecond-radio" value="1" styleId="radioHoujinKensaku01" />
	<span class="gesecond-outer"><span class="gesecond-inner googleEventBtn">新規入力</span></span></label>
	<!-- / .gesecond-ui-corner-left --></div>
<!-- ADD BY ShanYi FOR AMLプロセス 20161223 end -->
	<div class="gesecond-ui-corner-right">
	<label class="gesecond-input-history02 gesecond-inputselect" for="radioHhistory02">
	<html:radio name="CommonForm" property="a027vo01.ankwebmouniu" styleClass="gesecond-radio" value="4" styleId="radioHhistory02" />
	<span class="gesecond-outer"><span class="gesecond-inner googleEventBtn">申込履歴引用</span></span></label>
	<!-- / .gesecond-ui-corner-right --></div>
<!-- / .gesecond-radio-group gesecond-large gesecond-quotation-radio-group-01 --></div>




<div class="gesecond-radio-group gesecond-large gesecond-quotation-radio-group-02">
<!-- MOD BY ShanYi FOR AMLプロセス 20161223 start -->
<%-- 	
	<div class="gesecond-ui-corner-left">
    <label class="gesecond-teikoku-quotation gesecond-inputselect" for="radioTeikokuQuotation02">
	<html:radio name="CommonForm" property="a027vo01.ankwebmouniu" styleClass="gesecond-radio" value="2" styleId="radioTeikokuQuotation02" />
	<span class="gesecond-outer"><span class="gesecond-inner googleEventBtn">帝国データバンク引用</span></span></label>
	<!-- / .gesecond-ui-corner-left --></div>
    <div class="gesecond-ui-corner-rectangel">
--%>
	<div class="gesecond-ui-corner-left">
<!-- MOD BY ShanYi FOR AMLプロセス 20161223 end -->
    <label class="gesecond-input-history01 gesecond-inputselect" for="radioHhistory01">
	<html:radio name="CommonForm" property="a027vo01.ankwebmouniu" styleClass="gesecond-radio " value="3" styleId="radioHhistory01" />
	<span class="gesecond-outer"><span class="gesecond-inner googleEventBtn">既契約引用</span></span></label>
	<!-- / .gesecond-ui-corner-right --></div>
	<div class="gesecond-ui-corner-right">
	<label class="gesecond-input-history02 gesecond-inputselect" for="radioHhistory03">
	<html:radio name="CommonForm" property="a027vo01.ankwebmouniu" styleClass="gesecond-radio" value="4" styleId="radioHhistory03" />
	<span class="gesecond-outer"><span class="gesecond-inner googleEventBtn">申込履歴引用</span></span></label>
	<!-- / .gesecond-ui-corner-right --></div>
<!-- / .gesecond-radio-group --></div>
</dd>
</dl>
</li>
<li class="teikoku-quotation-area teikoku-quotation-area-01">
<dl class="gesecond-form-definition-A01">
<dt class="gesecond-form-data-title"><label for="teikokuSearchVal">法人名</label></dt>
<dd class="gesecond-form-data-contents">
<small class="gesecond-form-note-A05">法人名を入力後、「検索」ボタンを押してください。</small>
<small class="gesecond-form-note-A05" style="color:red;">※「株式会社」等の法人呼称を除いてご入力ください。</small>
<br>
<html:text name="CommonForm" property="a027vo01.hojinName" styleClass="gesecond-text gesecond-input-375" maxlength="50" styleId="teikokuSearchVal"></html:text>
<span class="gesecond-button-wrapper gesecond-button-width-100">
<input class="teikokuSearch gesecond-button googleEventBtn" type="button" value="検索" id="searchBtnId">
<label id="searchLinkId" style="display: none;padding-left: 35px;"><a id="tdbLinkId" href="http://www.tdb.co.jp/service/u/1900.jsp" target="_blank">検索</a></label>
</span>
</dd>
</dl>

</li>

<li class="teikoku-quotation-area teikoku-quotation-area-02">
<dl class="gesecond-form-definition-A01">
<dt class="gesecond-form-data-title"><label for="teikokuQuotationVal">企業コード</label></dt>
<dd class="gesecond-form-data-contents">
<small class="gesecond-form-note-A05">ポップアップ画面左端の企業コードをコピーし下記に貼付後「引用」ボタンを押してください。</small><br>
<small class="gesecond-form-note-A05" style="color:red;">！！ご注意願います！！ 企業名、住所、業種をご確認の上、正しい企業コードをご選択ください。</small><br>
<html:text name="CommonForm" property="a027vo01.tdbcd" styleClass="gesecond-ime-mode gesecond-text gesecond-input-375" maxlength="9" styleId="teikokuQuotationVal" ></html:text>
<span class="gesecond-button-wrapper gesecond-button-width-100" id="span_teikokuQuotation">
<input class="teikokuQuotation gesecond-button googleEventBtn" id="tdbInYouId" type="button" value="引用">
</span>
<html:hidden name="CommonForm" property="a027vo01.tdbcdHidden" styleId="tdbcdHidden"/>
</dd>
</dl>
</li>


<li class="gesecond-history-quotation-area">

<div class="gesecond-action-block-A01 gesecond-search-block-A01">
<div class="gesecond-action-area-L">
<ul class="gesecond-form-data-list-A01 gesecond-form-data-title-113">

<li>
<dl class="gesecond-form-definition-A01">
<dt class="gesecond-form-data-title gesecond-contractor-name"><label for="contractorNameVal">契約者名ｶﾅ</label></dt>
<dd class="gesecond-form-data-contents">
<html:text name="CommonForm" property="a027vo01.hojin" styleClass="gesecond-text gesecond-input-364" styleId="contractorNameVal" onblur="javascript:this.value=hira2kata(this.value);javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);spaceReplaceHan(this);"></html:text>
<logic:notEmpty name="errorsKEINAM_N">
	<logic:iterate id="errorKEINAM_N" name="errorsKEINAM_N">
		<p class="gesecond-error"><bean:write name="errorKEINAM_N"/></p>
	</logic:iterate>
</logic:notEmpty>
</dd>
</dl>
</li>

<li>
<dl class="gesecond-form-definition-A01">
<dt class="gesecond-form-data-title">電話番号</dt>
<dd class="gesecond-form-data-contents">
<span class="telValidateGroup">
<html:text name="CommonForm" property="a027vo01.denwa1" styleClass="gesecond-ime-mode gesecond-text gesecond-input-80" title="電話番号入力欄1" styleId="contractorTelVal01" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);spaceReplaceHan(this);"></html:text><span class="gesecond-hyphen">-</span><html:text name="CommonForm" property="a027vo01.denwa2" styleClass="gesecond-ime-mode gesecond-text gesecond-input-80" title="電話番号入力欄2" styleId="contractorTelVal02" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);spaceReplaceHan(this);"></html:text><span class="gesecond-hyphen">-</span><html:text name="CommonForm" property="a027vo01.denwa3" styleClass="gesecond-ime-mode gesecond-text gesecond-input-80" title="電話番号入力欄3" styleId="contractorTelVal03" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);spaceReplaceHan(this);"></html:text></span>
<logic:notEmpty name="errorsANKKENTELNO">
	<logic:iterate id="errorANKKENTELNO" name="errorsANKKENTELNO">
		<p class="gesecond-error"><bean:write name="errorANKKENTELNO"/></p>
	</logic:iterate>
</logic:notEmpty>
</dd>
</dl>
</li>


</ul>
<!-- / .gesecond-action-area-L --></div>

<div class="gesecond-action-area-R">
<span class="gesecond-button-wrapper"><input class="keiyakuSearch  gesecond-button-type-01 googleEventBtn" type="button" value="検索"></span>
<!-- / .gesecond-action-area-R --></div>
<!-- / .gesecond-search-block-A01 --></div>

<!-- //ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START -->
<li class="houjin-Kensaku-area">
<dl class="gesecond-form-definition-A01">
<dt class="gesecond-form-data-title"><label for="hojinNameVal">法人名</label></dt>
<dd class="gesecond-form-data-contents">
<small class="gesecond-form-note-A05">
	法人名を入力後、「検索」ボタンを押してください。
	<small class="gesecond-form-note-A05" style="color:red;">※「株式会社」等の法人呼称を除いて、二文字以上ご入力ください。</small>
	<br><span style="font-size:80%;">（部分一致）</span>
</small>
<br>
<html:text name="CommonForm" property="a027vo01.hojinNameSearch" styleClass="gesecond-text gesecond-input-375" maxlength="50" styleId="hojinNameVal" onblur="javascript:this.value = ByteToDoubleByte(this.value);spaceReplaceZen(this);"></html:text>
<span class="gesecond-button-wrapper gesecond-button-width-100">
<input class="houjinSearch gesecond-button googleEventBtn" type="button" value="検索" id="houjinSearchBtnId">
<input class="reSet gesecond-button googleEventBtn" type="button" value="リセット" id="reSet">
</span>
</dd>
</dl>
</li>
<li class="houjin-Kensaku-area">
<dl class="gesecond-form-definition-A01">
<dt class="gesecond-form-data-title"><label for="selectPrefectural">都道府県</label></dt>
<dd class="gesecond-form-data-contents">
<span class="zipValidateGroup">
<html:select styleClass="gesecond-select gesecond-select-119 validate" styleId="selectPrefectural" name="CommonForm" property="a027vo01.knjtkk1">
<option value="" ></option>
<html:optionsCollection style="color: #000000;" name="CommonForm" property="a027vo01.knjtkk" label="elementName" value="elementID"/>
</html:select>
</span>
</dd>
</dl>
</li>

<li class="houjin-Kensaku-area">
<dl class="gesecond-form-definition-A01" id="dl_houjinTelSearch">
<dt class="gesecond-form-data-title" style="margin-top:22px;">電話番号</dt>
<dd class="gesecond-form-data-contents">
<span class="telValidateGroup">
<small class="gesecond-form-note-A05" style="font-size:80%">（完全一致）</small><br>
<html:text name="CommonForm" property="a027vo01.denwa1Search" styleClass="gesecond-ime-mode gesecond-text gesecond-input-80" title="電話番号入力欄1" styleId="houjinJyouhouTelVal01" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);spaceReplaceHan(this);"></html:text>
<span class="gesecond-hyphen">-</span>
<html:text name="CommonForm" property="a027vo01.denwa2Search" styleClass="gesecond-ime-mode gesecond-text gesecond-input-80" title="電話番号入力欄2" styleId="houjinJyouhouTelVal02" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);spaceReplaceHan(this);">
</html:text><span class="gesecond-hyphen">-</span>
<html:text name="CommonForm" property="a027vo01.denwa3Search" styleClass="gesecond-ime-mode gesecond-text gesecond-input-80" title="電話番号入力欄3" styleId="houjinJyouhouTelVal03" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);spaceReplaceHan(this);"></html:text></span>
<small class="gesecond-form-note-A05" style="color:red;">※電話番号検索で一致しなかった場合は法人名での検索をお勧めします。</small>
</dd>
</dl>
</li>
<!-- //ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END -->



</li>
</ul>
<!-- / .gesecond-basic-panel-A02-content-inner --></div>
<!-- / .gesecond-basic-panel-A02-content --></div>
<!-- / .gesecond-basic-panel-A02 --></div>
<!-- / #input-method-select-area --></div>
<!--======================== /input-method-select-area-01 =============================-->


<!--======================== gesecond-company-info-input-area =============================-->
<div id="gesecond-company-info-input-area" style="margin-top:10px;">
<header class="gesecond-heading-lvl02">
<h2>企業情報（お客様情報）を入力してください<span style="color:red; padding-left:15px; display:none;" id="inputAll">全項目直接入力する場合はこちらから</span></h2>
</header>

<div class="gesecond-basic-panel-A01">
<div class="gesecond-basic-panel-A01-content">
<div class="gesecond-basic-panel-A01-content-inner">

<ul class="gesecond-form-data-list-A01 gesecond-form-data-title-113">
<li>
<dl class="gesecond-form-definition-A01">
<dt class="gesecond-form-data-title"><label for="selectCompanyName">法人呼称</label></dt>
<dd class="gesecond-form-data-contents">
<div class="gesecond-data-field-group">
<div class="gesecond-data-field">
<html:select name="CommonForm" property="a027vo01.hiKoKbn" styleClass="gesecond-select gesecond-select-company-name" styleId="selectCompanyName" onchange="clearKokno();">
	<html:optionsCollection style="color: #000000;" name="CommonForm" property="hiKoKbnCollectionSelect" label="elementName" value="elementID"/>								
</html:select>
<html:hidden name="CommonForm" property="a027vo01.hiKoKbnHidden"/>
<!-- / .gesecond-data-field --></div>
<div class="gesecond-data-field">
<div class="gesecond-radio-group">
	<div class="gesecond-ui-corner-left">
    <label class="gesecond-checked" for="radioCompanyNotation01">
	<html:radio name="CommonForm" property="a027vo01.hoKoZgKbn" styleClass="gesecond-radio gesecond-select-company-name" value="1" styleId="radioCompanyNotation01" onchange="clearKokno();"/>
	<span class="gesecond-outer"><span class="gesecond-inner">前表記</span></span></label>
	<!-- / .gesecond-ui-corner-left --></div>
	
    <div class="gesecond-ui-corner-right">
    <label for="radioCompanyNotation02">
	<html:radio name="CommonForm" property="a027vo01.hoKoZgKbn" styleClass="gesecond-radio gesecond-select-company-name" value="2" styleId="radioCompanyNotation02" onchange="clearKokno();"/>
	<span class="gesecond-outer"><span class="gesecond-inner">後表記</span></span></label>
	<!-- / .gesecond-ui-corner-right --></div>
	<html:hidden name="CommonForm" property="a027vo01.hiKoKbnHidden"/>
<!-- / .gesecond-radio-group --></div>
<small class="gesecond-form-note-A03">※前表記の例：株式会社○○○○、後表記の例：○○○○株式会社</small>
<!-- / .gesecond-data-field --></div>
<!-- / .gesecond-data-field-group --></div>
<logic:notEmpty name="errorsHiKOKBN">
	<logic:iterate id="errorHiKOKBN" name="errorsHiKOKBN">
		<p class="gesecond-error"><bean:write name="errorHiKOKBN"/></p>
	</logic:iterate>
</logic:notEmpty>
</dd>
</dl>
</li>

<li>
<dl class="gesecond-form-definition-A01">
<dt class="gesecond-form-data-title"><label for="contractCompanyName">契約法人名</label></dt>
<dd class="gesecond-form-data-contents">
<div class="gesecond-data-field-group">
<div class="gesecond-data-field">
<bean:define id="keiNam_None" name="CommonForm" property="a027vo01.keiNam_N" />
<html:text name="CommonForm" property="a027vo01.keiNam_N" styleClass="gesecond-text gesecond-input-360"  styleId="contractCompanyName" onchange="clearKokno();" maxlength="30" onblur="javascript:this.value = ByteToDoubleByte(this.value);spaceReplaceZen(this);"></html:text>
<logic:notEmpty name="errorsKYKKEINAM_N">
	<logic:iterate id="errorKYKKEINAM_N" name="errorsKYKKEINAM_N">
		<p class="gesecond-error gesecond-error-width"><bean:write name="errorKYKKEINAM_N"/></p>
	</logic:iterate>
</logic:notEmpty>
<!-- / .gesecond-data-field --></div>
<div class="gesecond-data-field">
<dl class="gesecond-form-definition-B01">
<dt><label for="contractCompanyNameKana">法人名ｶﾅ</label></dt>
<dd>
<html:text name="CommonForm" property="a027vo01.keiNam" styleClass="gesecond-text gesecond-input-360" styleId="contractCompanyNameKana" onchange="clearKokno();" maxlength="30" onblur="javascript:this.value=hira2kata(this.value);javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);spaceReplaceHan(this);"></html:text>
<logic:notEmpty name="errorsKYKKEINAM">
	<logic:iterate id="errorKYKKEINAM" name="errorsKYKKEINAM">
		<p class="gesecond-error gesecond-error-width"><bean:write name="errorKYKKEINAM"/></p>
	</logic:iterate>
</logic:notEmpty>
</dd>
</dl>
<!-- / .gesecond-data-field --></div>
<!-- / .gesecond-data-field-group --></div>
</dd>
</dl>
</li>

<li>
<dl class="gesecond-form-definition-A01">
<dt class="gesecond-form-data-title">代表電話番号</dt>
<dd class="gesecond-form-data-contents">
<div class="gesecond-data-field-group">
<div class="gesecond-data-field">
<span class="telValidateGroup">
<html:text name="CommonForm" property="a027vo01.keiTelNo1" style="ime-mode: disabled;" styleClass="gesecond-text gesecond-input-80" styleId="mainTelVal01" title="代表電話番号入力欄1" onchange="clearKokno();javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"></html:text><span class="gesecond-hyphen">-</span><html:text name="CommonForm" property="a027vo01.keiTelNo2"  style="ime-mode: disabled;" styleClass="gesecond-text gesecond-input-80" styleId="mainTelVal02" title="代表電話番号入力欄2" onchange="clearKokno();javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"></html:text><span class="gesecond-hyphen">-</span><html:text name="CommonForm" property="a027vo01.keiTelNo3" style="ime-mode: disabled;" styleClass="gesecond-text gesecond-input-80" styleId="mainTelVal03" title="代表電話番号入力欄3" onchange="clearKokno();javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"></html:text></span>
<logic:notEmpty name="errorsHONTELNO">
	<logic:iterate id="errorHONTELNO" name="errorsHONTELNO">
		<p class="gesecond-error"><bean:write name="errorHONTELNO"/></p>
	</logic:iterate>
</logic:notEmpty>
<!-- / .gesecond-data-field --></div>
<!-- / .gesecond-data-field-group --></div>
</dd>
</dl>
</li>


<li>
<dl class="gesecond-form-definition-A02">
<dt class="gesecond-form-data-title">住所</dt>
<dd class="gesecond-form-data-contents">
<!-- 20150916 ShanYi 住所検索のボタンの位置を移動 start -->
<!-- 
<div class="gesecond-data-field-group gesecond-zip-number-search"><div class="gesecond-data-field"><span class="gesecond-button-wrapper gesecond-button-width-149"><input class="gesecond-button searchAddressForA027 googleEventBtn" type="button" value="住所検索"></span><small id="gesecond-zip-message1" class="gesecond-form-note-A04">※必ず住所検索を行なって下さい。</small>
/ .gesecond-data-field</div>
/ .gesecond-data-field-group</div>
 -->
<!-- 20150916 ShanYi 住所検索のボタンの位置を移動 end -->

<div class="gesecond-data-field-group gesecond-with-border-top gesecond-zip-number" style="border-top: 0px;">
<div class="gesecond-data-field">
<dl class="gesecond-form-definition-B01">
<dt>郵便番号</dt>
<dd>

<!-- 20151009 ShanYi 住所検索のボタンの位置を移動 start -->
<%-- <html:text name="CommonForm" property="a027vo01.zipNo1" maxlength="3" style="ime-mode: disabled;" styleClass="gesecond-text gesecond-input-70" styleId="zipNumVal01" title="郵便番号入力欄1" onkeyup="chkPostNo()" onchange="clearJuSho();clearKokno();javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"></html:text><span class="gesecond-hyphen">-</span><html:text name="CommonForm" property="a027vo01.zipNo2" style="ime-mode: disabled;" maxlength="4" styleClass="gesecond-text gesecond-input-70" styleId="zipNumVal02" title="郵便番号入力欄2" onchange="clearJuSho();clearKokno();javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"></html:text><small id="gesecond-zip-message2" class="gesecond-form-note-A01" style="font-size:74.9%">※郵便番号を入力してから住所検索を行うことも可能です。</small>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<small id="gesecond-zip-message3" class="gesecond-form-note-A01" style="font-size:74.9%">番地は1-1-1の様にハイフンでつなげて入力してください。</small> --%>

<html:text name="CommonForm" property="a027vo01.zipNo1" maxlength="3" style="ime-mode: disabled;" styleClass="gesecond-text gesecond-input-70" styleId="zipNumVal01" title="郵便番号入力欄1" onkeyup="chkPostNo()" onchange="clearJuSho();clearKokno();javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"></html:text><span class="gesecond-hyphen">-</span><html:text name="CommonForm" property="a027vo01.zipNo2" style="ime-mode: disabled;" maxlength="4" styleClass="gesecond-text gesecond-input-70" styleId="zipNumVal02" title="郵便番号入力欄2" onchange="clearJuSho();clearKokno();javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"></html:text>
<span class="gesecond-button-wrapper gesecond-button-width-142" style="margin-left: 1px;"><input class="gesecond-button searchAddressForA027 googleEventBtn" type="button" value="住所検索"></span>
<small id="gesecond-zip-message1" class="gesecond-form-note-A04" style="top: 0px; margin-left: 1px;">※必ず住所検索を行なって下さい。</small>
<small id="gesecond-zip-message3" class="gesecond-form-note-A01" style="font-size:74.9%">番地は1-1-1の様にハイフンでつなげて入力してください。</small>
<!-- 20151009 ShanYi 住所検索のボタンの位置を移動 end -->

<logic:notEmpty name="errorsZIPNO">
	<logic:iterate id="errorZIPNO" name="errorsZIPNO">
		<p class="gesecond-error"><bean:write name="errorZIPNO"/></p>
	</logic:iterate>
</logic:notEmpty>
</dd>
</dl>
<!-- / .gesecond-data-field gesecond-with-border-top --></div>
<!-- / .gesecond-data-field-group --></div>


<div class="gesecond-data-field-group gesecond-address-detail">
<div class="gesecond-data-field">

<dl class="gesecond-form-definition-B01 with-kana">
<dt>都道府県市区</dt>
<dd><span class="gesecond-form-data">：<span id="P_keiJuSho_N1"><bean:write name="CommonForm" property="a027vo01.keiJuSho_N1"/></span></span></dd>
<html:hidden name="CommonForm" property="a027vo01.keiJuSho_N1" styleId="keiJuSho_N1"/>
<logic:notEmpty name="errorsKEIJUSHO_N">
	<logic:iterate id="errorKEIJUSHO_N" name="errorsKEIJUSHO_N">
		<p class="gesecond-error"><bean:write name="errorKEIJUSHO_N"/></p>
	</logic:iterate>
</logic:notEmpty>
<dt class="gesecond-company-address-kana">フリガナ</dt>
<dd class="gesecond-company-address-kana"><span class="gesecond-form-data">：<span id="P_keiJuSho1"><bean:write name="CommonForm" property="a027vo01.keiJuSho1"/></span></span></dd>
<html:hidden name="CommonForm" property="a027vo01.keiJuSho1" styleId="keiJuSho1"/>
<logic:notEmpty name="errorsKEIJUSHO">
	<logic:iterate id="errorKEIJUSHO" name="errorsKEIJUSHO">
		<p class="gesecond-error"><bean:write name="errorKEIJUSHO"/></p>
	</logic:iterate>
</logic:notEmpty>
</dl>
<!-- / .gesecond-data-field --></div>


<div class="gesecond-data-field gesecond-float-right">
<dl class="gesecond-form-definition-B01 with-kana">
<dt class="gesecond-text-right"><label for="addressDetails">以下住所</label></dt>
<dd>
<html:text name="CommonForm" property="a027vo01.keiJuSho_N2" styleClass="gesecond-text gesecond-input-375 gesecond-company-address" styleId="keiJuSho_N2" maxlength="30" onchange="clearKokno();" onblur="javascript:this.value = ByteToDoubleByte(this.value);spaceReplaceZen(this);"></html:text>
<logic:notEmpty name="errorsKJD_N">
	<logic:iterate id="errorKJD_N" name="errorsKJD_N">
		<p class="gesecond-error"><bean:write name="errorKJD_N"/></p>
	</logic:iterate>
</logic:notEmpty>
</dd>
<div id="gesecond-banchi-Comment"  style="display:none;font-size:99%;padding-left:15px;">
<dt style="color: red;">※番地以下の住所は、帝国データバンクとの契約上表示されませんが、そのまま次へお進みください</dt>
</div>
<html:hidden name="CommonForm" property="a027vo01.keiJuSho_N3" styleId="keiJuSho_N3"/>

<dt class="gesecond-text-right gesecond-company-address-kana"><label for="addressDetailsKana">フリガナ</label></dt>
<dd  class="gesecond-company-address-kana">
<html:text name="CommonForm" property="a027vo01.keiJuSho2" styleClass="gesecond-text gesecond-input-375" styleId="keiJuSho2"  maxlength="25" onchange="clearKokno();" onblur="javascript:this.value=hira2kata(this.value);javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);spaceReplaceHan(this);"></html:text>
<logic:notEmpty name="errorsKJD">
	<logic:iterate id="errorKJD" name="errorsKJD">
		<p class="gesecond-error"><bean:write name="errorKJD"/></p>
	</logic:iterate>
</logic:notEmpty>
</dd>
<html:hidden name="CommonForm" property="a027vo01.keiJuSho3" styleId="keiJuSho3"/>
</dl>
<!-- / .gesecond-data-field gesecond-float-right --></div>
<!-- / .gesecond-data-field-group gesecond-with-border-top --></div>


</dd>
</dl>

</li>
</ul>

<!-- / .gesecond-basic-panel-A01-content-inner --></div>
<!-- / .gesecond-basic-panel-A01-content --></div>
<!-- / .gesecond-basic-panel-A01 --></div>
<div id="gesecond-tdb-info" style="display: none">
<small class="gesecond-form-note-A01" style="color: red;">※弊社は、貴社にて選択された帝国企業コードに紐づく企業について、審査結果を通知させて頂きます。 誤入力に起因する責任は負いかねますので、何卒ご注意いただきますよう、宜しくお願いいたします。 ご審査時は、選択された企業コードに紐づく住所情報にてご審査をさせて頂きます。</small>
</div>
<!-- / #gesecond-company-info-input-area --></div>
<!--======================== /gesecond-company-info-input-area =============================-->


<div class="gesecond-form-footer-A01">
<div class="gesecond-form-footer-left">
<input type="button" value="ご担当者様情報確認へ" class="preButton googleEventBtn" style="color:#D3D3D3;"/>
<!-- / .gesecond-form-footer-left --></div>

<div class="gesecond-form-footer-right">
<input type="button" value="物件情報入力へ" class="formValidateForA027 nexButton googleEventBtn"/>
<!-- / .gesecond-form-footer-right --></div>
<!-- / .gesecond-form-footer-A01 --></div>
	<script language="JavaScript">
		var AnkyoshinoFlag = $("#ankyoshinoFlag").val();
		if(AnkyoshinoFlag=="2" && $("#radioLease").attr("checked") == "checked"){
			$("#radioNewGroup").parent().addClass("gesecond-disabled");
			$("#radioGeGroup01").parent().addClass("gesecond-disabled");
			$("#radioGeGroup02").parent().addClass("gesecond-disabled");
			$("#gesecond-radio-error-msg").append('<p class="gesecond-error" style="font-size:80%;">リースのお取扱ができません。お手数ですが、再度ビジネスローンからお申込みをお願いします。</p>');
		}else if(AnkyoshinoFlag=="3"){
			$("#radioNewGroup").parent().addClass("gesecond-disabled");
			$("#radioGeGroup01").parent().addClass("gesecond-disabled");
			$("#radioGeGroup02").parent().addClass("gesecond-disabled");
			$("#gesecond-radio-error-msg").append('<p class="gesecond-error" style="font-size:80%;">リース及びビジネスローンのお取扱ができません。お手数ですが、SECOND PLUSお問い合わせ窓口までご連絡ください。</p>');
		}else if(AnkyoshinoFlag=="1" && $("#radioLoan").attr("checked") == "checked") {
			$("#radioNewGroup").parent().addClass("gesecond-disabled");
			$("#radioGeGroup01").parent().addClass("gesecond-disabled");
			$("#radioGeGroup02").parent().addClass("gesecond-disabled");
			$("#gesecond-radio-error-msg").append('<p class="gesecond-error" style="font-size:80%;">ビジネスローンのお取扱ができません。お手数ですが、再度リースからお申し込みをお願いします。</p>');
		}
	</script>
</html:form>
<!-- /gesecond-structure-content --></div>
<!-- /gesecond-structure --></div>
<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->

<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
<jsp:include page="IncludeFooterNew.jsp"></jsp:include>
<form name="TDBSearchForm" method="post"></form>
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
	//申込iFrame
	function setmouxikomiFrameHeight(){
		var iframe = document.getElementById("mouxikomiAreaFrame");
		var iframeHeight = iframe.contentWindow.document.documentElement.scrollHeight;
		if(iframeHeight != 0){
			document.getElementById("mouxikomiArea").style.height = iframeHeight+"px";
		}
	}
	function setMouxikomiArea(){
		$('#mainpage').css({'display':'none'});
		$('#jushoArea').css({'display':'none'});
		$('#keiyakuArea').css({'display':'none'});
		$('#mouxikomiArea').css({'display':'block'});
	}
	function resetMouxikomiArea(){
		$('#mainpage').css({'display':'block'});
		$('#jushoArea').css({'display':'none'});
		$('#keiyakuArea').css({'display':'none'});
		$('#mouxikomiArea').css({'display':'none'});
	}
	function removeRoading(){
		$("#loading-wrapper").remove();
	}
</script>
<%} %>
</body>
</html>
