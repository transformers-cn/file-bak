
<%@ page contentType="text/html;charset=Windows-31J"%>

<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ page import="jp.co.gesc.second.valueobject.A009VO"%>
<%@ page import="java.util.List"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="jp.co.gesc.base.constant.SystemConstant"%>

<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- <title>営業支援 | SMFLキャピタル SECOND PLUS</title> -->
<title>営業支援 | 三井住友ファイナンス＆リース SECOND PLUS</title>
<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->

<link rel="stylesheet" href="css/base.structure.css">
<link rel="stylesheet" href="css/base.component.css">
<link rel="stylesheet" href="css/redmond/jquery-ui-1.10.3.custom.css">
<link rel="stylesheet" href="css/mod_parts.css">

<link rel="stylesheet" href="css/gesecond-add.css">
<link rel="stylesheet" href="css/colorbox.css">
<link rel="stylesheet" href="css/assist_business.css">

<!--[if IE]>
<link rel="stylesheet" href="css/ie.css">
<![endif]-->

<!-- jQuery関連のJSファイル -->
<script src="js/tracking.js"></script>
<script src="js/jquery-1.7.2.min.js"></script>
<script src="js/jquery-ui-1.10.3.custom.js" type="text/javascript"></script>

<!-- HightChart関連のJSファイル -->
<script src="js/highcharts.js" type="text/javascript"></script>
<script src="js/service.chart.js" type="text/javascript"></script>

<!-- tool tip -->
<script type='text/javascript' src='js/jquery.qtip-1.0.0-rc3.min.js'></script>

<!-- 審査状況ステータス確認関連のJSファイル -->
<script type='text/javascript' src='js/com.ge.japan-1.0.0.js'></script>
<script type='text/javascript' src='js/com.ge.japan.second-1.0.0.js'></script>
<script type='text/javascript' src='js/service.appstatus.js'></script>

<!-- +localScript -->
<script src="js/jquery.colorbox-min.js"></script>
<script src="js/Assist_business.js"></script>

<!-- JQGridの関連のJSファイル -->
<script src="js/i18n/grid.locale-ja.js" type="text/javascript"></script>
<script src="js/jquery.jqGrid.min.js" type="text/javascript"></script>
<script src="js/service.grid.js" type="text/javascript"></script>

<!-- JQGridの関連のスタイルシート -->
<link rel="stylesheet" type="text/css" media="screen"
	href="css/ui.jqgrid.css" />

<meta http-equiv="X-UA-Compatible" content="IE=EmulateIE8" />
<style>

/* グリッドのヘッダーのフォント変更*/
.ui-jqgrid-sortable {
	font-size: 9px;
	color: #3b73b9;
}

.ui-state-default ui-jqgrid-toppager
{
	font-size: 9px;
	color: #3b73b9;
}


.ui-tooltip {
	font-size: 10px;
}



.ui-jqgrid tr.ui-row-ltr td {
       border-right-style: none;
       border-left-style: none;
       border-bottom: 1px dotted #ccc;
}

.ui-jqgrid .ui-jqgrid-htable th {
       background-image: none;
       background-color: white;
}

.ui-jqgrid .ui-jqgrid-hbo {
       background-image: none;
       background-color: white;
}



ui-state-default ui-jqgrid-hdiv {
       background-image: none;
       background-color: white;
}


#cboxTitle {
	height: 30px
}

.clearsearchclass
{
        display : none;

}

.ui-jqgrid 
{
	border-width: 0px;

}
 

.ui-tooltip-content
{
	color:red;
	
}

.ui-jqgrid-sortable{
	font-size:10px;

}

</style>


<script>
	$(document)
			.ready(
					function() {

						//for IE7 and IE8
						if ((window.navigator.userAgent.toLowerCase().indexOf('msie') != -1)
								&& (window.navigator.appVersion.toLowerCase().indexOf('msie 7.') != -1 || window.navigator.appVersion.toLowerCase().indexOf(
										'msie 8.') != -1)) {
							//ｼｬﾄﾞｳがないため罫線を引きます
							$('.right > div > div').css({
								borderLeft : '1px solid #ccc',
								borderRight : '1px solid #ccc'
							});
							$('.right #status-list div').css({
								borderBottom : '1px solid #ccc'
							});
							$('#status-list table tr:nth-child(2n)').css({
								background : '#f8f8f8'
							});
						}

	



						//ｱｺｰﾃﾞｨｵﾝ
						$('h4').on('click', function() {
						
							//google analytics対応 googleEventBtn追加 20140428
							sendEvents("geEventCommon","「" + $(this).text() + "」ボタンを押下");
							//google analytics対応 googleEventBtn追加 20140428
							
							var clickNo = $('.right > div').index($(this).parent());
							$('h4').each(function(i) {
								if (clickNo == i || $(this).hasClass('selected')) {

									console.log(this);
									$(this).toggleClass('selected').next().stop().slideToggle();
								}
							});
						});

						//＋ﾎﾞﾀﾝ
						$('.entry').on('click', function() {
							if ($(this).toggleClass('open').html() == '＋') {
								$(this).html('－');
							} else {
								$(this).html('＋');
							}
							$(this).next().find('.sub').stop().toggle();
						});

						//ﾀﾞｯｼｭﾎﾞｰﾄﾞ
						$('#dashboard ul li').on('click', function() {
							var clickNo = $(this).index();
							$('#dashboard ul li').each(function(i) {
								if (clickNo == i || $(this).hasClass('selected')) {
									$(this).stop().toggleClass('selected');
								}
							});
						});
						//second+
						<%if (request.getParameter("from") != null  && "preapp".equals(request.getParameter("from"))) { %>
	                       	$('#eot_area').trigger('click');
	                       	$('#gs_manriobishitei').val('1~2年以内');
						<%}%>
					});
</script>

<script src="js/jquery.ah-placeholder.js"></script>
<script src="js/ui.js"></script>
<script src="js/validation.js"></script>

<!--[if lt IE 9]>
<script src="js/html5.js"></script>
<![endif]-->

	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->

</head>
<body id="gethird-lease-application-01">
		<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
		<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
		<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
		<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
		<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
		<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
		<%if (request.getParameter("from") != null  && "preapp".equals(request.getParameter("from"))) { %>
			<input type=hidden id="gup_flg" value="1">
			
		<%}else{%>
			<input type=hidden id="gup_flg" value="0">
		<%}%>
	<!-- [[[ GESECOND-HEADER-AREA ]]] -->
	<jsp:include page="IncludeHeaderNewStore.jsp"></jsp:include>
	<input type=hidden id="tokenId" value="<%= (String) request.getSession().getAttribute(SystemConstant.AJAX_TOKEN_ID)%>">
	<input type=hidden id="storeId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>">
	<input type=hidden id="userId" value="<%= (String) request.getSession().getAttribute(SystemConstant.CREDENTIAL_USERID_KEY)%>">
	<input type=hidden id="CanUseMousikomi" value="<%= (String) request.getSession().getAttribute("CanUseWebMousikomi")%>">
	<input type=hidden id="CanUseTelMousikomi" value="<%= (String) request.getSession().getAttribute("CanUseTELMousikomi")%>">
	<input type=hidden id="dashboardflg" value="<%= (String) request.getSession().getAttribute("dashboardOutputFlag")%>">
	<!-- [[[ GESECOND-MAIN-AREA ]]] -->
	<div id="gesecond-main-area" class="gesecond-structure">
		<div id="assist-business" class="gesecond-structure-content">
			<div class="left">
				<%
				// 画面案内情報 社員情報表示用フラグ:　０：非表示　１：表示　なし：表示
				String guhyoujiflg = "";
				if(request.getSession().getAttribute(SystemConstant.GUIDE_INFO_HYOUJIFLG) != null 
						&& !"".equals(request.getSession().getAttribute(SystemConstant.GUIDE_INFO_HYOUJIFLG))){
					guhyoujiflg = (String) request.getSession().getAttribute(SystemConstant.GUIDE_INFO_HYOUJIFLG);
				}
				if(!"0".equals(guhyoujiflg)){
				%>
					<div id="guidance" class="kadomaru shadow" style="line-height : 14px;height : 149px">
					    <!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- 						<h2>SMFLキャピタルからのご案内</h2> -->
						<h2>ご案内</h2>
						<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->
						<div style="height : 110px">
						<p><font color=red>無断転載・複製禁止</font></p>
						<%
						String photoInfo = (String) request.getSession().getAttribute(SystemConstant.GUIDE_INFO_PHOTO);
						if (photoInfo != null && !"".equals(photoInfo)) {
							if (SystemConstant.DEFAULT_PHOTO_SESSION_VALUE.equals(photoInfo)) {%>	
								<img src="images/rolodex.gif" width="50" height="60" alt="" />
						<%	
							} else {
						%>
								<img src="DisplayPhoto.do?PhotoName=<%= photoInfo%>" width="50" height="60" alt="" />
						<%	
							}
						}
						
						String guideInfo = (String) request.getSession().getAttribute(SystemConstant.GUIDE_INFO_MESSAGE);
						if (guideInfo != null && !"".equals(guideInfo)) {
						%>
						<%= guideInfo%>
						<%
						}
						%>
						</div>
					</div>
				<% } %>
				<div id="inspection" class="kadomaru shadow"  style="height : 400px">
					<h3>審査状況</h3>

					<p id="inspsection_loading"
						style="position: relative; left: 50px; top: 0px"></p>
					<ul id="inspection_ul" style="height:330px">

					</ul>
				</div>
			</div>
			<div class="right shadow">
				<!-- ﾀﾞｯｼｭﾎﾞｰﾄﾞSTART ******************************************************************************* -->
				<div id="dashboard">
					<h4 class="selected">ダッシュボード</h4>
					<div>
						<ul class="clearfix">
						
							<!-- google analytics対応 googleEventBtn追加 20140428-->
							<li id="eot_graph_id" class="selected googleEventBtn">満了予定契約件数</li>

							<li id="approval_graph_id" class="googleEventBtn" >申込件数・承認率</li>

							<li id="deal_done_graph_id" class="googleEventBtn" >成約件数・成約金額</li>
							<!-- google analytics対応 googleEventBtn追加 20140428-->
											
						</ul>
						<p id="eot_graph_message">※グラフをクリックいただくと、満了予定契約の一覧をご覧いただけます。</p>
						
						
						<div id="eot_graph"
							style="width: 682px; height: 300px; left: 0px; top: 0px"></div>
						<div id="application_graph"
							style="width: 682px; height: 300px; left: 0px; top: 0px"></div>

						<div id="win_graph"
							style="width: 682px; height: 300px; left: 0px; top: 0px"></div>
						
						


					</div>
				</div>



				<div id="expired-planning-contract">
					<h4 id="eot_area">満了予定契約</h4>
					<div>
						<%
						String SanyoAgent = "";
						if (request.getSession().getAttribute("SanyoAgent") != null) {
							SanyoAgent = (String)request.getSession().getAttribute("SanyoAgent");
						}
						
						if("0".equals(SanyoAgent)) {%>
						<div class="csv">
							<a class="bt-blue bt-l googleEventBtn" href="EOTGridList.do?actionFlg=csv&token=<%= (String) request.getSession().getAttribute(SystemConstant.AJAX_TOKEN_ID)%>">CSV出力</a>
						</div>
						<%	
						}
						%>
						<table id="second_eot_contract_grid">
						</table>
						
					</div>
				</div>

				<!-- 可決申込一覧 START **************************************************************************** -->
				<div id="approval-entry-list">
					<h4>可決申込一覧</h4>
					<table id ="second_approved_app_grid">
					</table>

				 	<!-- END -->
				</div>
				<!-- 申込案件ステータス一覧 START ****************************************************************** -->
				<div id="status-list">
					<h4>申込案件ステータス一覧</h4>
					<div>
						<html:form action="/A007.do">
						<bean:define id="CommonForm" name="A007Form" />
						<html:hidden name="CommonForm" property="sedA007VO.ankRequestNameKana" value=""/>
						<html:hidden name="CommonForm" property="sedA007VO.knjStrTanTo" value=""/>
						<html:hidden name="CommonForm" property="requestMonth" value="0"/>
						<html:hidden name="CommonForm" property="mode" value="SEL"/>
						<html:hidden name="CommonForm" property="knjStatus" value="0"/>
						<table id="title_Statuslist" border="1" >
							<tr style="width:255px ; color:#00008B ; font-size:11px ; font-family: -webkit-body ; font-weight: bolder">
								<td style="width:53px" align="center" >◎</td>
								<td style="width:84px" >ステータス</td>
								<td style="width:84px" >件数</td>
							</tr>
						</table>
						
						<table id ="second_application_status_grid">
						</table>
						
						</html:form>
						
						<FONT COLOR="blue" size=2pt>「詳細」ボタンをクリックすると、「申込照会・契約手続」画面へ移動します。</FONT><br/>
						<FONT COLOR="blue" size=2pt>※「申込照会・契約手続」画面は、該当件数が多数ある場合、最大100件までしか表示されませんのでご了承ください。</FONT><br/>
						<FONT COLOR="blue" size=2pt>    その場合は、条件を絞り込んで検索をお願いいたします。</FONT>
					</div>
				</div>
			</div>




			<!-- /gesecond-structure-content -->
		</div>
		<!-- / #gesecond-main-area .gesecond-structure -->
	</div>
	<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->

	<div id="gesecond-calc">
		<div class="gesecond-content gesecond-calcLease">
			<header class="gesecond-heading-lvl02 gesecond-calcSwitch">
				<h2>取引種類を選択してください</h2>
			</header>

			<div class="gesecond-basic-panel-A01 gesecond-calcSwitch">
				<div class="gesecond-basic-panel-A01-content">
					<div class="gesecond-basic-panel-A01-content-inner">
						<ul class="gesecond-form-data-list-A01">
							<li>
								<dl class="gesecond-form-definition-A01">
									<dt class="gesecond-form-data-title">取引種類</dt>
									<dd class="gesecond-form-data-contents">
										<div class="gesecond-radio-group">
											<div class="gesecond-ui-corner-left">
												<label for="gesecond-calc-radioLease"
													class="gesecond-checked"> <input type="radio"
													class="gesecond-radio" name="_dummy_01"
													value="gesecond-calcLease" checked="checked"
													id="gesecond-calc-radioLease" style="opacity: 0;">
													<span class="gesecond-outer"><span
														class="gesecond-inner">リース</span></span></label>
												<!-- / .gesecond-ui-corner-left -->
											</div>
											<div class="gesecond-ui-corner-right">
												<label for="gesecond-calc-radioLoan"> <input
													type="radio" class="gesecond-radio" name="_dummy_01"
													value="gesecond-calcLoan" id="gesecond-calc-radioLoan"
													style="opacity: 0;"> <span class="gesecond-outer"><span
														class="gesecond-inner">ビジネスローン</span></span></label>
												<!-- / .gesecond-ui-corner-right -->
											</div>
											<!-- / .gesecond-radio-group -->
										</div>
									</dd>
								</dl>
							</li>
						</ul>
						<!-- / .gesecond-basic-panel-A01-content-inner -->
					</div>
					<!-- / .gesecond-basic-panel-A01-content -->
				</div>
				<!-- / .gesecond-basic-panel-A01 -->
			</div>



			<div class="gesecond-switch-content gesecond-calcLease">
				<header class="gesecond-heading-lvl02">
					<h2>リース料計算</h2>
				</header>

				<div class="gesecond-basic-panel-A01">
					<div class="gesecond-basic-panel-A01-content">
						<div class="gesecond-basic-panel-A01-content-inner">

							<ul
								class="gesecond-form-data-list-A01 gesecond-form-data-title-203">
								<li>
									<dl class="gesecond-form-definition-A01">
										<dt class="gesecond-form-data-title">
											<label for="contractCompanyName">物件価格合計(税抜)</label>
										</dt>
										<dd class="gesecond-form-data-contents">
											<div class="gesecond-data-field-group">
												<div class="gesecond-data-field">
													<input type="text" id ="lease_property_price" value ="" class="gesecond-text gesecond-input-193">
													<span
														class="gesecond-form-unit-A01">円</span>
													<!-- / .gesecond-data-field -->
												</div>
												<!-- / .gesecond-data-field-group -->
											</div>
										</dd>
									</dl>
								</li>

								<li>
									<dl class="gesecond-form-definition-A01">
										<dt class="gesecond-form-data-title">リース料率（仮）</dt>
										<dd class="gesecond-form-data-contents">
											<div class="gesecond-data-field-group">
												<div class="gesecond-data-field">
													<input type="text" value ="" id="lease_rate" class="gesecond-text gesecond-input-193"><span
														class="gesecond-form-unit-A01">％</span>
													<!-- / .gesecond-data-field -->
												</div>
												<!-- / .gesecond-data-field-group -->
											</div>
										</dd>
									</dl>
								</li>


								<li>
									<dl class="gesecond-form-definition-A01">
										<dt class="gesecond-form-data-title">月額リース料概算（税抜）</dt>
										<dd class="gesecond-form-data-contents">
											<div class="gesecond-data-field-group">
												<div id ="lease_monthly_amt" class="gesecond-data-field" style="width:220px">
												
												
													<!-- / .gesecond-data-field -->
												</div>
												<!-- / .gesecond-data-field-group -->
											</div>
										</dd>
									</dl>
								</li>
							</ul>

							<!-- / .gesecond-basic-panel-A01-content-inner -->
						</div>
						<!-- / .gesecond-basic-panel-A01-content -->
					</div>
					<!-- / .gesecond-basic-panel-A01 -->
				</div>
				<!-- / .gesecond-switch-content -->
			</div>

                     <div class="gesecond-switch-content gesecond-calcLoan">
                            <header class="gesecond-heading-lvl02">
                                   <h2>ローン計算</h2>
                            </header>



                            <div class="gesecond-basic-panel-A01">
                                   <div class="gesecond-basic-panel-A01-content">
                                          <div class="gesecond-basic-panel-A01-content-inner">

                                                 <ul
                                                        class="gesecond-form-data-list-A01 gesecond-form-data-title-203">
                                                        <li>
                                                               <dl class="gesecond-form-definition-A01">
                                                                      <dt class="gesecond-form-data-title">
                                                                             <label for="contractCompanyName">物件価格合計（税込）</label>
                                                                      </dt>
                                                                      <dd class="gesecond-form-data-contents">
                                                                             <div class="gesecond-data-field-group">
                                                                                    <div class="gesecond-data-field">
                                                                                           <input type="text" id= "loan_property_price" class="gesecond-text gesecond-input-193"><span
                                                                                                  class="gesecond-form-unit-A01">円</span>
                                                                                           <!-- / .gesecond-data-field -->
                                                                                    </div>
                                                                                    <!-- / .gesecond-data-field-group -->
                                                                             </div>
                                                                      </dd>
                                                               </dl>
                                                        </li>

                                                        <li>
                                                               <dl class="gesecond-form-definition-A01">
                                                                      <dt class="gesecond-form-data-title">支払回数</dt>
                                                                      <dd class="gesecond-form-data-contents">
                                                                             <div class="gesecond-data-field-group">
                                                                                    <div class="gesecond-data-field">
                                                                                           <input type="text" id="loan_payment_times" class="gesecond-text gesecond-input-193"><span
                                                                                                  class="gesecond-form-unit-A01">回</span>
                                                                                           <!-- / .gesecond-data-field -->
                                                                                    </div>
                                                                                    <!-- / .gesecond-data-field-group -->
                                                                             </div>
                                                                      </dd>
                                                               </dl>
                                                        </li>

                                                        <li>
                                                               <dl class="gesecond-form-definition-A01">
                                                                      <dt class="gesecond-form-data-title">年AD（仮）</dt>
                                                                      <dd class="gesecond-form-data-contents">
                                                                             <div class="gesecond-data-field-group">
                                                                                    <div class="gesecond-data-field">
                                                                                           <input type="text" id="loan_rate" class="gesecond-text gesecond-input-193"><span
                                                                                                  class="gesecond-form-unit-A01">%</span>
                                                                                           <!-- / .gesecond-data-field -->
                                                                                    </div>
                                                                                    <!-- / .gesecond-data-field-group -->
                                                                             </div>
                                                                      </dd>
                                                               </dl>
                                                        </li>

                                                        <li>
                                                               <dl class="gesecond-form-definition-A01">
                                                                      <dt class="gesecond-form-data-title">第1回分括支払金</dt>
                                                                      <dd class="gesecond-form-data-contents">
                                                                             <div class="gesecond-data-field-group">
                                                                                    <div id="loan_first_payment" class="gesecond-data-field" style="width:200px">
                                                                                           <span class="gesecond-form-unit-A01">円</span>
                                                                                           <!-- / .gesecond-data-field -->
                                                                                    </div>
                                                                                    <!-- / .gesecond-data-field-group -->
                                                                             </div>
                                                                      </dd>
                                                               </dl>
                                                        </li>

                                                        <li>
                                                               <dl class="gesecond-form-definition-A01">
                                                                      <dt class="gesecond-form-data-title">第2回目以降分括支払金</dt>
                                                                      <dd class="gesecond-form-data-contents">
                                                                             <div class="gesecond-data-field-group">
                                                                                    <div id="loan_second_payment" class="gesecond-data-field" style="width:200px">
                                                                                           <span class="gesecond-form-unit-A01">円</span>
                                                                                           <!-- / .gesecond-data-field -->
                                                                                    </div>
                                                                                    <!-- / .gesecond-data-field-group -->
                                                                             </div>
                                                                      </dd>
                                                               </dl>
                                                        </li>
                                                 </ul>

                                                 <!-- / .gesecond-basic-panel-A01-content-inner -->
                                          </div>
                                          <!-- / .gesecond-basic-panel-A01-content -->
                                   </div>
                                   <!-- / .gesecond-basic-panel-A01 -->
                            </div>
                            <!-- / .gesecond-switch-content -->
                     </div>






		</div>
		<!-- /.gesecond-content -->

		<div class="gesecond-btnArea">
			<button id="simulation_calc_btn" type="button">試算機能</button>  
		</div>
	</div>
	<!-- /#gesecond-calc -->



	<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
	<!--<div id="gesecond-footer-area" class="gesecond-structure">
		<div class="gesecond-structure-content">

			<div id="gesecond-footer-bottom-area">
				<nav id="gesecond-site-nav">
					 comment 
					<ul class="gesecond-footer-utility">
						<li><a href="http://www.ge.com/jp/" target="_blank"><img
								src="images/new_window_icon.png" alt="新しいウィンドウで開きます"
								class="gesecond-new-window-icon" />日本GE株式会社</a></li>
						<li><a href="http://www.gecapital.jp/" target="_blank"><img
								src="images/new_window_icon.png" alt="新しいウィンドウで開きます"
								class="gesecond-new-window-icon" />GEキャピタル</a></li>
					</ul>
				</nav>
				<nav id="gesecond-support-nav">
					<ul class="gesecond-footer-utility">
						<li><a href="_dummy_" class="gesecond-pdf-link">SECONDサービスマニュアル</a>(PDF)</li>
						<li><a href="_dummy_">お問い合わせ</a></li>
					</ul>
				</nav>
				<div id="gesecond-footer-copy-area">
					<p id="gesecond-footer-copy">
						<small>&#169; 2012 General Electric Company</small>
					</p>
					 /gesecond-footer-copy-area 
				</div>
				 / #gesecond-footer-bottom-area 
			</div>


			 /gesecond-structure-content 
		</div>
		 /gesecond-structure 
	</div>
	-->
	<div class="gesecond-search-result-nav-area-C01">
		<jsp:include page="IncludeFooterNew_AssistB.jsp"></jsp:include>
			<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->
	</div>	
	
	<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->
	<script >
		$('#ui-state-default ui-jqgrid-hdiv').css('display','block');
	</script>
</body>
</html>