<%
/**
*
* File Name: IncludeFooterNew.jsp (IncludeFooterNew)
*　　　　 
* Created: 2012/8/13
* Original Author: WangYuanShen(DHC)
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
*	1.0		2012/8/13		WangYuanShen		新規作成
**/
%>

<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ page import = "jp.co.gesc.base.constant.SystemConstant" %>
<%@ page import="jp.co.gesc.base.constant.SystemConstantMessage;"%>

<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
<div id="gesecond-footer-area" class="gesecond-structure">
	<div class="gesecond-structure-content">
	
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
			
			<nav id="gesecond-support-nav" style="margin-left: 40px">
				<ul class="gesecond-footer-utility">
					<li><a href="pdfOutPut.do?fileDir=<%=SystemConstantMessage.getPropertyString("SECOND_DOC")%>&fileName=<%=SystemConstantMessage.getPropertyString("FILE_SECOND_MANUAL")%>" class="gesecond-pdf-link" target="new">SECOND PLUSサービスマニュアル</a>(PDF)</li>
					<li><a href="pdfOutPut.do?fileDir=<%=SystemConstantMessage.getPropertyString("SECOND_DOC")%>&fileName=<%=SystemConstantMessage.getPropertyString("FILE_SECOND_QUESTIONS")%>" target="new">よくあるご質問</a></li>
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