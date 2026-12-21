<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@ taglib uri = "/WEB-INF/struts-tiles.tld" prefix="tiles" %>

<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- <title>申込履歴照会 | SMFLキャピタル SECOND PLUS</title> -->
<title>申込履歴照会 | 三井住友ファイナンス＆リース SECOND PLUS</title>
<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->

<link rel="stylesheet" href="css/base.structure.css">
<link rel="stylesheet" href="css/base.component.css">
<link rel="stylesheet" href="css/mod_parts.css">

<!--[if IE]>
<link rel="stylesheet" href="css/ie.css">
<![endif]-->
<style type="text/css">
#gesecond-mosikomi-history .gesecond-search-block-A01 ul.gesecond-form-data-title-113:first-child{
  background:none;
}
</style>
<script src="js/tracking.js"></script>
<script src="js/jquery-1.7.2.min.js"></script>
<script src="js/jquery.ah-placeholder.js"></script>
<script src="js/ui.js"></script>
<script src="js/validation.js"></script>
<script src="js/A02703.js"></script>
<!--[if lt IE 9]>
<script src="js/html5.js"></script>
<![endif]-->
<SCRIPT language="JavaScript" src="js/CommonFunction.js"></SCRIPT>
<script language="JavaScript">
function inRyo (partners_cd, corporatedesignationba_cls, corporatedesignation_cls, applicantKanji_nm, applicantKana_nm, phone_no, postal_cd, municipality_kanji_nm, addressKanjiDetail_nm, municipality_kana_nm, addressKanaDetail_nm, applicant_no, shikucd, sum_cd, seriNo) {

	var seribangoID ;
	if (document.getElementById(seriNo) == null){
		seribangoID = "";
	}else{
		seribangoID = $("#" + seriNo).text();
		seribangoID = seribangoID.replace(/\t|\n/g,"");
	}
	
	
	sendEvents( "geEventCommon" ,"「引用」ボタンを押下,整理番号" + seribangoID);
	var ua = navigator.userAgent.toLowerCase();
	if (ua.match(/ipad/i) == "ipad") {
		window.parent.setHistoryContract(partners_cd, corporatedesignationba_cls, corporatedesignation_cls, applicantKanji_nm, applicantKana_nm, phone_no, postal_cd, municipality_kanji_nm, addressKanjiDetail_nm, municipality_kana_nm, addressKanaDetail_nm, applicant_no, shikucd, sum_cd);
		window.parent.resetMouxikomiArea();
	} else{
		window.opener.setHistoryContract(partners_cd, corporatedesignationba_cls, corporatedesignation_cls, applicantKanji_nm, applicantKana_nm, phone_no, postal_cd, municipality_kanji_nm, addressKanjiDetail_nm, municipality_kana_nm, addressKanaDetail_nm, applicant_no, shikucd, sum_cd);
		window.close();
	}
}
</script>
<%
    String onload = "";
    String userAgent = session.getAttribute("userAgent") == null ? "" : (String)session.getAttribute("userAgent");
    if ("ipad".equals(userAgent)) {
    	onload += "window.parent.setmouxikomiFrameHeight();window.parent.setMouxikomiArea();window.parent.removeRoading()";
    }
%>
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->
	
</head>


<body id="gesecond-mosikomi-history" <%="onload='"+onload+"'" %>>

	<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
	<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
	<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
	<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
	<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
	<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
	
<html:form  action="/A027_03.do" styleClass="gesecond-form" styleId="A02703Form">
<bean:define id="CommonForm" name="A027_03Form"/> 
<bean:define id="SearchCommonForm" name="A027_03Form" />
<jsp:include page="IncludeHeaderNew3.jsp"></jsp:include>
<!-- [[[ GESECOND-MAIN-AREA ]]] -->
	<div id="gesecond-main-area" class="gesecond-structure">
	<div class="gesecond-structure-content">
		<div id="gesecond-main-area-header">
			<header id="gesecond-heading-lvl01">
				<h1><span class="gesecond-simple-ttl"><img src="images/history_search.png" alt="申込履歴照会" /></span></h1>
			</header>
<!-- / #gesecond-main-area-header -->
		</div>
	<header class="gesecond-heading-lvl02">
		<h2>絞り込む項目を入力して検索してください</h2>
	</header>
	<logic:equal name="SearchCommonForm" property="itemsCount" value="0">
	<jsp:include page="showErrorMessage.jsp"></jsp:include>
	</logic:equal>

<html:hidden name="CommonForm" property="mode" styleId="searchmode"/>
<div class="gesecond-basic-panel-A02">
<div class="gesecond-basic-panel-A02-content">
<div class="gesecond-basic-panel-A02-content-inner">
<div class="gesecond-action-block-A01 gesecond-search-block-A01">
<div class="gesecond-action-area-L">
<ul class="gesecond-form-data-list-A01 gesecond-form-data-title-113">
<li>
<dl class="gesecond-form-definition-A01">
<dt class="gesecond-form-data-title gesecond-contractor-name"><label for="contractorNameVal">申込者名ｶﾅ</label></dt>
<dd class="gesecond-form-data-contents">
<html:text name="CommonForm" property="search_hojin" styleClass="gesecond-text gesecond-input-364" styleId="id_search_hojin" maxlength="60" onblur="javascript:this.value=hira2kata(this.value);javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);spaceReplaceHan(this);"></html:text>
</dd>
</dl>
</li>

<li style="border-bottom:none;">
<dl class="gesecond-form-definition-A01">
<dt class="gesecond-form-data-title">電話番号</dt>
<dd class="gesecond-form-data-contents">
<span class="telValidateGroup">
<html:text name="CommonForm" property="search_denwa1" styleClass="gesecond-text gesecond-input-80" title="電話番号入力欄1" styleId="id_search_denwa1" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);spaceReplaceHan(this);"></html:text><span class="gesecond-hyphen">-</span><html:text name="CommonForm" property="search_denwa2" styleClass="gesecond-text gesecond-input-80" title="電話番号入力欄2" styleId="id_search_denwa2" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);spaceReplaceHan(this);"></html:text><span class="gesecond-hyphen">-</span><html:text name="CommonForm" property="search_denwa3" styleClass="gesecond-text gesecond-input-80" title="電話番号入力欄3" styleId="id_search_denwa3" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);spaceReplaceHan(this);"></html:text></span>
</dd>
</dl>
</li>


</ul>
<!-- / .gesecond-action-area-L --></div>

<div class="gesecond-action-area-R">
<span class="gesecond-button-wrapper"><input class="gesecond-button-type-01 googleEventBtn" type="button" value="検索" id="A02703kensaku"></span>
<!-- / .gesecond-action-area-R --></div>
<!-- / .gesecond-search-block-A01 --></div>

<!-- / .gesecond-basic-panel-A02-content-inner --></div>
<!-- / .gesecond-basic-panel-A02-content --></div>
<!-- / .gesecond-basic-panel-A02 --></div>

<bean:define id="searchTask" type="java.lang.String" value="/A027_03.do" />
<logic:notEqual name="SearchCommonForm" property="itemsCount" value="0">
<bean:define id="pageNum" name="SearchCommonForm" property="page" type="String" />
<bean:define id="minPageNum" name="SearchCommonForm" property="minPageNum" type="String" />
<bean:define id="maxPageNum" name="SearchCommonForm" property="maxPageNum" type="String" /> 
<div class="gesecond-ui-corner-left">
	<jsp:include page="showErrorMessage.jsp"></jsp:include>
</div>
<div class="gesecond-search-result-nav-area-A01">
<div class="gesecond-select-action-area-A01">
	<dl class="gesecond-form-definition-A01">
		<dt class="gesecond-form-data-title gesecond-normal"><label for="selectSearchResults">検索結果<span><bean:write name="SearchCommonForm" property="itemsCount"/></span>件</label></dt>
	<dd class="gesecond-form-data-contents">
	<html:select styleClass="gesecond-select gesecond-select-89" styleId="selectSearchResults"  property="maxRows">
		<html:option value="10">10件</html:option>
		<html:option value="20">20件</html:option>
	</html:select>
	</dd>
	</dl>
<!-- / .gesecond-select-action-area-A01 --></div>
<%@ include file="IncludeSearchHeader.jspf"%>
<!-- / .gesecond-search-result-nav-area-A01 --></div>
<font style="font-size: 87.5%">＊ステータスはお申込み当時の審査状況を表示しております。</font>
<% int countList = 0; %>
<logic:iterate id="item" name="SearchCommonForm" property="pageList.pageList">
<logic:present name="item">
<% countList = countList + 1;%>
<div class="gesecond-basic-panel-A01">
	<div class="gesecond-basic-panel-A01-content">
		<div class="gesecond-basic-panel-A01-content-inner">
			<div class="gesecond-action-block-A01">
				<div class="gesecond-action-area-L">
					<div class="gesecond-toggle-panel">												
						<ul class="gesecond-form-data-list-A01">
							<li class="gesecond-devided2">
								<div class="gesecond-form-layout-block">
									<div class="gesecond-form-column">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title">申込者名</dt>
											<dd class="gesecond-form-data-contents">
												<span class="gesecond-form-data">											
													<strong class="gesecond-strong">
						                  				<bean:write name="item" property="ankRequestNameKanji" />
													</strong>
												</span>
											</dd>
										</dl>
									<!-- / .gesecond-form-column --></div>
								<div class="gesecond-form-column">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title-C01">ステータス</dt>
											<dd class="gesecond-form-data-contents-C01">
												<span class="gesecond-form-data-C01">
													<bean:write name="item" property="knjStatus" />
												</span>
											</dd>
										</dl>
								<!-- / .gesecond-form-column --></div>
								<!-- / .gesecond-form-layout-block --></div>
							</li>
							
							<li>
								<div class="gesecond-form-layout-block">
									<div class="gesecond-form-column">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title">案件担当者名</dt>
											<dd class="gesecond-form-data-contents">
												<span class="gesecond-form-data">
													<bean:write name="item" property="knjStrTanTo" />
												</span>
											</dd>
										</dl>
									<!-- / .gesecond-form-column --></div>
								<!-- <div class="gesecond-form-column">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title">取組条件</dt>
											<dd class="gesecond-form-data-contents">
												<span class="gesecond-form-data">
													<strong class="gesecond-strong">
														<bean:write name="item" property="knjBiko" />
													</strong>
												</span>
											</dd>
										</dl>-->
								<!-- / .gesecond-form-column --><!--</div> -->
								<!-- / .gesecond-form-layout-block --></div>
							</li>
							<logic:notEqual name="item" property="knjStatus" value="否決">
								<li class="gesecond-devided2" style="border-bottom:none;">
							</logic:notEqual>
							<logic:equal name="item" property="knjStatus" value="否決">
								<li>
							</logic:equal>
								<div class="gesecond-form-layout-block">
									<div class="gesecond-form-column">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title">受付日</dt>
											<dd class="gesecond-form-data-contents">
												<span class="gesecond-form-data">
													<bean:write name="item" property="ankRequestYmd" />
												</span>
											</dd>
										</dl>
									<!-- / .gesecond-form-column --></div>
								<logic:notEqual name="item" property="knjStatus" value="否決">
									<div class="gesecond-form-column">
											<dl class="gesecond-form-definition-A01">
												<dt class="gesecond-form-data-title">承認番号</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data" id="googleEventBtn-A007-Quote<%= countList %>">
														<bean:write name="item" property="ankTyumonNo" />
													</span>
												</dd>
											</dl>
									<!-- / .gesecond-form-column --></div>
								</logic:notEqual>
								<!-- / .gesecond-form-layout-block --></div>
							</li>
						</ul>
					
					
						<ul class="gesecond-form-data-list-A01 gesecond-hide-contents">
							<li class="gesecond-devided2">
							<div class="gesecond-form-layout-block">
								<div class="gesecond-form-column">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title">
												<logic:equal name="item" property="propertyNumNew" value="0">
													商品名
												</logic:equal>
												<logic:notEqual name="item" property="propertyNumNew" value="0">
													商品名(代表)
												</logic:notEqual>
											</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data">
														<bean:write name="item" property="knjShoHin" />
													</span>
												</dd>
										</dl>
								<!-- / .gesecond-form-column --></div>
								<div class="gesecond-form-column">
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">数量</dt>
									<dd class="gesecond-form-data-contents-C01">
										<span class="gesecond-form-data">
											<bean:write name="item" property="propertyNum" />
										</span>
									</dd>
									<logic:notEqual name="item" property="propertyNumNew" value="0">
										<dd class="gesecond-form-data-contents-C01">
											<span class="gesecond-form-data">
												(他<bean:write name="item" property="propertyNumNew" />商品有り)
											</span>
										</dd>
									</logic:notEqual>
								</dl>
								<!-- / .gesecond-form-column --></div>
								<!-- / .gesecond-form-layout-block --></div>
							</li>
							<li class="gesecond-devided2">
								<div class="gesecond-form-layout-block">
									<div class="gesecond-form-column">
										<dl class="gesecond-form-definition-A01">
											<logic:equal name="item" property="knjSeido" value="クレジット">
												<dt class="gesecond-form-data-title">物件価格合計</dt>
											</logic:equal>
											<logic:notEqual name="item" property="knjSeido" value="クレジット">
												<logic:notEqual name="item" property="monthAmt" value="0">
													<dt class="gesecond-form-data-title">月額リース料</dt>
												</logic:notEqual>
												<logic:equal name="item" property="monthAmt" value="0">
													<dt class="gesecond-form-data-title">物件価格合計</dt>
												</logic:equal>
											</logic:notEqual>
											<dd class="gesecond-form-data-contents">
												<span class="gesecond-form-data"><bean:write name="item" property="numRequestKin" />円</span>
											</dd>
										</dl>
								<!-- / .gesecond-form-column --></div>
								<div class="gesecond-form-column">
										<dl class="gesecond-form-definition-A01">
											<logic:equal name="item" property="knjSeido" value="クレジット">
												<dt class="gesecond-form-data-title">回数</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="item" property="collectTimes" /></span>
												</dd>
											</logic:equal>
											<logic:notEqual name="item" property="knjSeido" value="クレジット">
												<dt class="gesecond-form-data-title">期間</dt>
												<dd class="gesecond-form-data-contents">
													<span class="gesecond-form-data"><bean:write name="item" property="collectTimes" />ヶ月</span>
												</dd>
											</logic:notEqual>
										</dl>
							<!-- / .gesecond-form-column --></div>
							<!-- / .gesecond-form-layout-block --></div>
					
							</li>
							<li>
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">制度</dt>
									<dd class="gesecond-form-data-contents">
										<span class="gesecond-form-data">
										<logic:equal name="item" property="knjSeido" value="クレジット">
											ビジネスローン
										</logic:equal>
										<logic:notEqual name="item" property="knjSeido" value="クレジット">
											<bean:write name="item" property="knjSeido" />
										</logic:notEqual>
										</span>
									</dd>
								</dl>
							</li>
							<li class="gesecond-devided2">
								<div class="gesecond-form-layout-block">
									<div class="gesecond-form-column">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title">郵便番号</dt>
											<dd class="gesecond-form-data-contents">
												<span class="gesecond-form-data"><bean:write name="item" property="postal_cd" /></span>
											</dd>
										</dl>
								<!-- / .gesecond-form-column --></div>
								<div class="gesecond-form-column">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title">電話番号</dt>
											<dd class="gesecond-form-data-contents">
												<span class="gesecond-form-data"><bean:write name="item" property="phone_no" /></span>
											</dd>
										</dl>
							<!-- / .gesecond-form-column --></div>
							<!-- / .gesecond-form-layout-block --></div>
					
							</li>
							<li>
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">住所</dt>
									<dd class="gesecond-form-data-contents">
										<span class="gesecond-form-data"><bean:write name="item" property="addressKanji_nm" /></span>
									</dd>
								</dl>
							</li>
						</ul>
					
			
					<div class="gesecond-toggle-operation-button googleEventBtn-A027-detail"><span>詳しく見る</span></div>
					<!-- / .gesecond-toggle-panel --></div>
					<!-- / .gesecond-action-area-L --></div>
					<div class="gesecond-action-area-R">
					<bean:define name="item" property="partners_cd" id = "partners_cd" />
					<bean:define name="item" property="corporatedesignationba_cls" id = "corporatedesignationba_cls" />
					<bean:define name="item" property="corporatedesignation_cls" id = "corporatedesignation_cls" />
					<bean:define name="item" property="applicantKanji_nm" id = "applicantKanji_nm" />
					<bean:define name="item" property="applicantKana_nm" id = "applicantKana_nm" />
					<bean:define name="item" property="phone_no" id = "phone_no" />
					<bean:define name="item" property="postal_cd" id = "postal_cd" />
					<bean:define name="item" property="municipality_kanji_nm" id = "municipality_kanji_nm" />
					<bean:define name="item" property="addressKanjiDetail_nm" id = "addressKanjiDetail_nm" />
					<bean:define name="item" property="municipality_kana_nm" id = "municipality_kana_nm" />
					<bean:define name="item" property="addressKanaDetail_nm" id = "addressKanaDetail_nm" />
					<bean:define name="item" property="applicant_no" id = "applicant_no" />
					<bean:define name="item" property="shikucd" id = "shikucd" />
					<bean:define name="item" property="sum_cd" id = "sum_cd" />
					<span class="gesecond-button-wrapper"><input class="googleEventBtn-A007-Quote gesecond-button-type-02" type="button" name="yinyou" value="引用" onclick="javascript:inRyo('<%=partners_cd %>', '<%=corporatedesignationba_cls %>', '<%=corporatedesignation_cls %>', '<%=applicantKanji_nm %>', '<%=applicantKana_nm %>', '<%=phone_no %>', '<%=postal_cd %>', '<%=municipality_kanji_nm %>', '<%=addressKanjiDetail_nm %>', '<%=municipality_kana_nm %>', '<%=addressKanaDetail_nm %>', '<%=applicant_no %>','<%=shikucd %>','<%=sum_cd %>', 'googleEventBtn-A007-Quote<%= countList %>');"> </span>
					<!-- / .gesecond-action-area-R --></div>
					<!-- / .gesecond-action-block-A01 --></div>
			
					<!-- / .gesecond-basic-panel-A01-content-inner --></div>
					<!-- / .gesecond-basic-panel-A01-content --></div>
					<!-- / .gesecond-basic-panel-A01 --></div>
					</logic:present>
					</logic:iterate>
					<div class="gesecond-search-result-nav-area-A01">
					<%@ include file="IncludeSearchFooter.jspf"%>
					</div>
					</logic:notEqual>
					<div class="gesecond-search-result-nav-area-A01">
					<div class="gesecond-form-footer-A01">
						<div class="gesecond-form-footer-center">
							<input class="historyclose googleEventBtn" type="button" value="閉じる">
						</div>
					</div>
					<!-- / .gesecond-search-result-nav-area-A01 --></div>



<noscript><p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p></noscript>
<!-- /gesecond-structure-content --></div>
<!-- / #gesecond-main-area .gesecond-structure --></div>
<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
<div class="gesecond-search-result-nav-area-C01">
<jsp:include page="IncludeFooterNew.jsp"></jsp:include>
</div>
<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->
</html:form>


</body>

<!-- goolge analytics 20140423 -->
<script type="text/javascript">
$(document).ready(function(){

	$(".googleEventBtn-A027-detail").click(function(){
	
		if($(this).text() == '詳しく見る'){
		
			$(this).parents(".gesecond-toggle-panel").find(".gesecond-form-definition-A01").each(function(){
				if($(this).find(".gesecond-form-data-title").text() == "承認番号"){
					
					if( $(this).find(".gesecond-form-data").text() == "" ){
						sendEvents( "geEventCommon" ,"「詳しく見る」ボタンを押下");
					}else{
						sendEvents( "geViewEventMo" ,"「詳しく見る」ボタンを押下,整理番号" + $(this).find(".gesecond-form-data").text());
					}
					
				}
			});
		
		}	
	});

});
</script>
<!-- goolge analytics 20140423 -->

</html>
