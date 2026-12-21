<%
	 /**
	 * File Name: A022.jsp (部署変更画面)
	 *-----------------------------------------------------------
	 *　Version      When            Who            Why
	 *-----------------------------------------------------------
	 *	1.0		2017/01/17		  ShanYi		新規作成
	 **/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ page import="jp.co.gesc.base.constant.SystemConstantMessage;"%>

<!DOCTYPE html>
<html lang="ja">
<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 	<title>部署変更 | SMFLキャピタル SECOND PLUS</title> -->
	<title>部署変更 | 三井住友ファイナンス＆リース SECOND PLUS</title>
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
	
	<link rel="stylesheet" href="css/base.structure.css">
	<link rel="stylesheet" href="css/base.component.css">
	<link rel="stylesheet" href="css/mod_parts.css">
    <script src="js/tracking.js"></script>	
	<script src="js/jquery-1.7.2.min.js"></script>
	<script src="js/jquery.ah-placeholder.js"></script>
	<script src="js/ui.js"></script>
	<script src="js/A023_validation.js"></script>
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->
	<script language="JavaScript">
		function ErrorDisplay() {
			$('#msgError').css({'display':'block'});
		}
		function doSubmit() {
			//エラー表示を削除
			$("p.gesecond-error").remove();
			$("body *").removeClass("gesecond-error");
			if(""==$("#newBusyo").val()){
				$("#newBusyo").addClass("gesecond-error").parent().append('<p class="gesecond-error">異動先部署を選択して下さい。</p>');
				return;
			}
 			loadingWrapper();
			document.forms[0].submit();
			$(window).unload(function(){
				$("#loading").remove();
			});
		}
		$(function() {
			$("#newBusyo").change(function() {
			  	$("p.gesecond-error").remove();
			  	$("body *").removeClass("gesecond-error");
			});
		}); 
	</script>
</head>
<%	
	String knjjiGyosyonamn = "";
	if(null != request.getSession().getAttribute("knjjiGyosyonamn")){
		knjjiGyosyonamn = request.getSession().getAttribute("knjjiGyosyonamn").toString();
	}
	
	String existFlg = "";
	if(null != request.getAttribute("existFlg") && !"".equals(request.getAttribute("existFlg"))){
		existFlg = request.getAttribute("existFlg").toString();
	}
%>

<body id="gesecond-initial-registration" <%if("1".equals(existFlg)) {%>onload="ErrorDisplay()"<% }%>>
	<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
	<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
	<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
	<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
	<html:form action="/A022.do?mode=upd">
		<bean:define id="A022Form" name="A022Form" />
		<jsp:include page="IncludeHeaderNew.jsp"></jsp:include>
	
		<!-- [[[ GESECOND-MAIN-AREA ]]] -->
		<div id="gesecond-main-area" class="gesecond-structure">
			<div class="gesecond-structure-content">
				<div id="gesecond-main-area-header" style="height:75px;width:100%;">
					<div style="float:left; width:300px;height:75px;line-height:75px;font-size:145%;font-weight:bold;letter-spacing:3px;margin-left:7px;color:#333;">
						部署変更
					</div>
					<div style="float:right; margin-top:30px; font-size:85%; padding-right:8px;">
						<a style="color:#FF0000; text-decoration:none;" href="pdfOutPut.do?fileDir=<%=SystemConstantMessage.getPropertyString("SECOND_DOC")%>&fileName=<%=SystemConstantMessage.getPropertyString("FILE_SECOND_MANUAL7")%>" target="new">アカウント異動のマニュアルのリンク</a>
					</div>
				</div>
				<p class="gesecond-normal">異動先の部署が不明の場合は当社営業担当までお問い合わせ下さい。</p>
				<p class="gesecond-error" id="msgError" style="display:none; font-size:87.5%; padding-left:5px;">該当アカウントは既に存在しています。</p>
				<div class="gesecond-ui-corner-left">
					<jsp:include page="showErrorMessage.jsp"></jsp:include>
				</div>
				<div class="gesecond-basic-panel-A01">
					<div class="gesecond-basic-panel-A01-content">
						<div class="gesecond-basic-panel-A01-content-inner">
							<ul class="gesecond-form-data-list-A01">
								<li>
									<dl class="gesecond-form-definition-A01">
										<dt class="gesecond-form-data-title">現在の部署</dt>
										<dd class="gesecond-form-data-contents">
											<span class="gesecond-form-data"><%=knjjiGyosyonamn %></span>
										</dd>
									</dl>
								</li>
								<div>
									<li>
										<dl class="gesecond-form-definition-A01" style="height:30px;">
											<dt class="gesecond-form-data-title"><label for=newBusyo>新しい部署</label></dt>
											<dd class="gesecond-form-data-contents">
												<html:select name="A022Form" property="a022vo.ankStrcd" styleId="newBusyo" styleClass="gesecond-select gesecond-select-133" style="overflow-x: hidden; overflow-y: hidden;width:350px;">
													<html:optionsCollection style="color: #000000;" name="A022Form" property="busyoNmCollectionSelect" label="elementName" value="elementID"/>																
												</html:select>
											</dd>
										</dl>
									</li>
								</div>
							</ul>
						</div>
					</div>
				</div>
				<div class="gesecond-form-footer-A01">
					<div class="gesecond-form-footer-center">
						<input class="googleEventBtn" type="button" onclick="doSubmit();" value="変更を保存する"/>
					</div>
				</div>
			</div>
		</div>
		<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->
		
		<noscript>
		<p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p>
		</noscript>
		
		<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
		<jsp:include page="IncludeFooterNew5.jsp"></jsp:include>
		<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->
	</html:form>
</body>
</html>

