<%
/**
*
* File Name: A040.jsp (セコム注文書承認・ダウンロード)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		 2018/07/06		  ShanYi		新規作成
**/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ page errorPage="/WEB-INF/jsp/GlobalError.jsp"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>

<!DOCTYPE html>
<html lang="ja">
<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 	<title>注文書発行 | SMFLキャピタル SECOND PLUS</title> -->
	<title>注文書発行 | 三井住友ファイナンス＆リース SECOND PLUS</title>
	<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
	<link rel="stylesheet" href="css/base.structure.css">
	<link rel="stylesheet" href="css/base.component.css">
	<link rel="stylesheet" href="css/mod_parts.css">
	<!--[if IE]>
	<link rel="stylesheet" href="css/ie.css">
	<![endif]-->

	<script src="js/tracking.js"></script>
	<script src="js/jquery-1.7.2.min.js"></script>
	<script src="js/A039.js"></script>
	<!--[if lt IE 9]>
	<script src="js/html5.js"></script>
	<![endif]-->
</head>
<body>
	<!-- [[[ GESECOND-HEADER-AREA ]]] -->
	<jsp:include page="IncludeHeaderNew2.jsp"></jsp:include>
	<!-- [[[ GESECOND-HEADER-AREA ]]] -->

	<html:form action="/ChumonSyoDownload.do">
	<bean:define id="CommonForm" name="A039Form" />
	<html:hidden name="CommonForm" property="downUuid"></html:hidden>
	<!-- [[[ GESECOND-MAIN-AREA ]]] -->
	<div id="gesecond-main-area" class="gesecond-structure">
		<div class="gesecond-structure-content">
			<div id="gesecond-main-area-header" style="height:60px;">
				<header id="gesecond-heading-lvl01">
					<h1 style="margin-top:14px;margin-left:7px;">注文書発行</h1>
				</header>
			</div><!-- / #gesecond-main-area-header -->
			
			<div style="width:950px;">
				<logic:notEmpty name="errors">
					<logic:iterate id="error" name="errors">
						<p class="gesecond-error" style="font-size:87.5%;line-height:1.5; margin-left:8px;"><bean:write name="error"/></p>
					</logic:iterate>
				</logic:notEmpty>
			</div>
			
			<div class="gesecond-basic-panel-A01">
				<div class="gesecond-basic-panel-A01-content">
					<div class="gesecond-basic-panel-A01-content-inner">
						<ul class="gesecond-form-data-list-A02 gesecond-form-data-title-133">
							<li>
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">発行日</dt>
									<dd class="gesecond-form-data-contents">
										<span class="gesecond-form-data"><bean:write name="CommonForm" property="a039vo.issueDate"/></span>
										<html:hidden name="CommonForm" property="a039vo.issueDate"></html:hidden>
									</dd>
								</dl>
							</li>
							<li>
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">整理番号</dt>
									<dd class="gesecond-form-data-contents">
										<span class="gesecond-form-data"><bean:write name="CommonForm" property="a039vo.aplNo"/></span>
										<html:hidden name="CommonForm" property="a039vo.aplNo"></html:hidden>
									</dd>
								</dl>
							</li>
						</ul>
					</div><!-- / .gesecond-basic-panel-A01-content-inner -->
				</div><!-- / .gesecond-basic-panel-A01-content -->
			</div><!-- / .gesecond-basic-panel-A01 -->
			
			<header class="gesecond-heading-lvl02">
				<h2>申込者情報</h2>
			</header>
			<div class="gesecond-basic-panel-A01 gesecond-calcSwitch">
				<div class="gesecond-basic-panel-A01-content">
					<div class="gesecond-basic-panel-A01-content-inner">
						<ul class="gesecond-form-data-list-A02 gesecond-form-data-title-133">
							<li class="gesecond-full-length">
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">商号・代表者氏名</dt>
									<dd class="gesecond-form-data-contents">
										<span class="gesecond-form-data"><bean:write name="CommonForm" property="a039vo.businessNm"/></span>
										<html:hidden name="CommonForm" property="a039vo.businessNm"></html:hidden>
									</dd>
								</dl>
							</li>
							<li class="gesecond-full-length">
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">所在地</dt>
									<dd class="gesecond-form-data-contents">
										<span class="gesecond-form-data"><bean:write name="CommonForm" property="a039vo.businessAddr"/></span>
										<html:hidden name="CommonForm" property="a039vo.businessAddr"></html:hidden>
									</dd>
								</dl>
							</li>
							<li class="gesecond-full-length">
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">代表者肩書</dt>
									<dd class="gesecond-form-data-contents">
										<span class="gesecond-form-data"><bean:write name="CommonForm" property="a039vo.repKatagaki"/></span>
										<html:hidden name="CommonForm" property="a039vo.repKatagaki"></html:hidden>
									</dd>
								</dl>
							</li>
							<li class="gesecond-full-length">
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">代表者名</dt>
									<dd class="gesecond-form-data-contents">
										<span class="gesecond-form-data"><bean:write name="CommonForm" property="a039vo.repNm"/></span>
										<html:hidden name="CommonForm" property="a039vo.repNm"></html:hidden>
									</dd>
								</dl>
							</li>
						</ul>
					</div><!-- / .gesecond-basic-panel-A01-content-inner -->
				</div><!-- / .gesecond-basic-panel-A01-content -->
			</div><!-- / .gesecond-basic-panel-A01 -->
		
			<header class="gesecond-heading-lvl02">
				<h2>物件情報</h2>
			</header>
			<div class="gesecond-basic-panel-A01">
				<div class="gesecond-basic-panel-A01-content">
					<div class="gesecond-basic-panel-A01-content-inner">
						<ul class="gesecond-form-data-list-A02 gesecond-form-data-title-133 gesecond-housing-info-unit">
						
							<logic:iterate id="item" name="CommonForm" property="a039vo.bukkenList" indexId="index">
								<logic:present name="item">
									<bean:define id="bukkenIndex">a039vo.bukkenList[<%=index%>]</bean:define>
									<input type="hidden" name='<%=bukkenIndex%>.propertyInf' value='<bean:write name="item" property="propertyInf"/>'/>
									<input type="hidden" name='<%=bukkenIndex%>.propertyNum' value='<bean:write name="item" property="propertyNum"/>'/>
									<input type="hidden" name='<%=bukkenIndex%>.propertyPrice' value='<bean:write name="item" property="propertyPrice"/>'/>
									<input type="hidden" name='<%=bukkenIndex%>.propertyPriceSum' value='<bean:write name="item" property="propertyPriceSum"/>'/>
									
									<li class="gesecond-full-length">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title" style="width:225px;">物件名、メーカー名、型式（品番）</dt>
											<dd class="gesecond-form-data-contents" style="width:670px;">
												<span class="gesecond-form-data"><bean:write name="item" property="propertyInf"/></span>
											</dd>
										</dl>
									</li>
									<li style="width:250px; border-bottom:none;">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title" style="width:50px;">台数</dt>
											<dd class="gesecond-form-data-contents">
												<span class="gesecond-form-data"><bean:write name="item" property="propertyNum"/></span>
											</dd>
										</dl>
									</li>
									<li style="width:250px; border-bottom:none;">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title" style="width:50px;">単価</dt>
											<dd class="gesecond-form-data-contents">
												<span class="gesecond-form-data"><bean:write name="item" property="propertyPrice"/>円</span>
											</dd>
										</dl>
									</li>
									<li style="width:250px; border-bottom:none;">
										<dl class="gesecond-form-definition-A01">
											<dt class="gesecond-form-data-title" style="width:50px;">金額</dt>
											<dd class="gesecond-form-data-contents">
												<span class="gesecond-form-data"><bean:write name="item" property="propertyPriceSum"/>円</span>
											</dd>
										</dl>
									</li>
									<li style="border-bottom-width:2px; border-bottom-style:solid;width:920px;overflow:hidden;"></li>
								</logic:present>
							</logic:iterate>
							
							<li class="gesecond-full-length">
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">小　計</dt>
									<dd class="gesecond-form-data-contents">
										<span class="gesecond-form-data"><bean:write name="CommonForm" property="a039vo.subtotal"/>円</span>
										<html:hidden name="CommonForm" property="a039vo.subtotal"></html:hidden>
									</dd>
								</dl>
							</li>
							<li class="gesecond-full-length">
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">消費税</dt>
									<dd class="gesecond-form-data-contents">
										<span class="gesecond-form-data"><bean:write name="CommonForm" property="a039vo.tax"/>円</span>
										<html:hidden name="CommonForm" property="a039vo.tax"></html:hidden>
									</dd>
								</dl>
							</li>
							<li class="gesecond-full-length">
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">合　計</dt>
									<dd class="gesecond-form-data-contents">
										<span class="gesecond-form-data"><bean:write name="CommonForm" property="a039vo.total"/>円</span>
										<html:hidden name="CommonForm" property="a039vo.total"></html:hidden>
									</dd>
								</dl>
							</li>
						</ul>
					</div><!-- / .gesecond-basic-panel-A01-content-inner -->
				</div><!-- / .gesecond-basic-panel-A01-content -->
			</div><!-- / .gesecond-basic-panel-A01 -->
		
			<header class="gesecond-heading-lvl02">
				<h2>条件等</h2>
			</header>
			<div class="gesecond-basic-panel-A01">
				<div class="gesecond-basic-panel-A01-content">
					<div class="gesecond-basic-panel-A01-content-inner">
						<ul class="gesecond-form-data-list-A02 gesecond-form-data-title-133 gesecond-housing-info-unit">
							<li class="gesecond-full-length">
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">搬入期日</dt>
									<dd class="gesecond-form-data-contents">
										<span class="gesecond-form-data"><bean:write name="CommonForm" property="a039vo.instalationDate"/></span>
										<html:hidden name="CommonForm" property="a039vo.instalationDate"></html:hidden>
									</dd>
								</dl>
							</li>
							<li class="gesecond-full-length">
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">引き渡し場所</dt>
									<dd class="gesecond-form-data-contents">
										<span class="gesecond-form-data"><bean:write name="CommonForm" property="a039vo.instalationPlace"/></span>
										<html:hidden name="CommonForm" property="a039vo.instalationPlace"></html:hidden>
									</dd>
								</dl>
							</li>
							<li class="gesecond-full-length">
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">支払条件</dt>
									<dd class="gesecond-form-data-contents">
										<span class="gesecond-form-data"><bean:write name="CommonForm" property="a039vo.payCondition"/></span>
										<html:hidden name="CommonForm" property="a039vo.payCondition"></html:hidden>
									</dd>
								</dl>
							</li>
							<logic:notEmpty name="CommonForm" property="a039vo.storeContactName">
							<html:hidden name="CommonForm" property="a039vo.storeContactName"></html:hidden>
								<li class="gesecond-full-length">
									<dl class="gesecond-form-definition-A01">
										<dt class="gesecond-form-data-title">担当者名</dt>
										<dd class="gesecond-form-data-contents">
											<span class="gesecond-form-data"><bean:write name="CommonForm" property="a039vo.storeContactName"/>　様</span>
										</dd>
									</dl>
								</li>
							</logic:notEmpty>
						</ul>
					</div><!-- / .gesecond-basic-panel-A01-content-inner -->
				</div><!-- / .gesecond-basic-panel-A01-content -->
			</div><!-- / .gesecond-basic-panel-A01 -->
	
			<html:hidden name="CommonForm" property="a039vo.secomOrderFileStatus"></html:hidden>
			<html:hidden name="CommonForm" property="a039vo.creditState"></html:hidden>
			<bean:define id="creditState" name="CommonForm" property="a039vo.creditState" type="String"/>
			<div class="gesecond-form-footer-A01">
				<logic:equal name="CommonForm" property="a039vo.secomOrderFileStatus" value="2">
					<div class="gesecond-form-footer-center1" style="width:950px;float:center;">
							<input type="button" value="承認" id="SYN_btn" style="width:271px;height:39px;padding:0px;"/>
					</div>
				</logic:equal>
				<logic:equal name="CommonForm" property="a039vo.secomOrderFileStatus" value="3">
					<div class="gesecond-form-footer-center1" style="width:950px;float:center; margin-left:80px;">
						<%
							if("05".equals(creditState) || "06".equals(creditState) || "07".equals(creditState)){
							//【与信状態】が「05:確認中」「06:確認済」「07:P申請中」以外の場合、「承認取消し」ボタンを無効にする。
						%>
							<input type="button" value="承認取消し" id="SYNCAL_btn" style="width:271px;height:39px;padding:0px;"/>
						<%} else {%>
							<input type="button" value="承認取消し" style="background-image: url(images/button_type_gray_271_39.png); width:271px;height:39px;padding:0px;"/>
						<%} %>
						&nbsp;&nbsp;
						<input type="button" value="印刷" id="PDF_btn" style="width:271px;height:39px;padding:0px;"/>
						<span style="font-size:75%; margin-left:4px;">カラー、長辺両面で出力下さい</span>
					</div><!-- / .gesecond-form-footer-center -->
				</logic:equal>
			</div><!-- / .gesecond-form-footer-A01 -->
	
		</div><!-- /gesecond-structure-content -->
	</div><!-- /gesecond-structure -->
	</html:form>
	<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
	<div>
		<jsp:include page="IncludeFooterNew7.jsp"></jsp:include>
	</div>
	<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->
</body>
</html>

