<%
//Classification: GE Confidential
/**
*
* File Name: PDFDownload.jsp (契約書PDFダウンロード)
*　　　　 
* Created: 2017/05/23
* Original Author: duchengbin
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2017/05/23		duchengbin		新規作成
**/
%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@ taglib uri = "/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<!DOCTYPE html>
<html lang="ja">
<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<title>ファイルダウンロード</title>
	<link rel="stylesheet" href="css/base.structure.css">
	<link rel="stylesheet" href="css/base.component.css">
	<script src="js/tracking.js"></script>
</head>
<script language=JavaScript>
	function checkPassCode() {
		// passCodeのNullチェック
		var passCode = document.forms["PDFDownloadForm"].inPassCode.value;
		if (passCode == "") {
			document.forms["PDFDownloadForm"].passCode.value = document.forms["PDFDownloadForm"].inPassCode.value;
			document.forms["PDFDownloadForm"].submit();
		}else{
			document.forms["PDFDownloadForm"].passCode.value = document.forms["PDFDownloadForm"].inPassCode.value;
			document.forms["PDFDownloadForm"].inPassCode.value = "";
			document.getElementById("errorInfo").style.display="none";
			document.forms["PDFDownloadForm"].submit();
		}
	}
</script>
<body id="gesecond-log-in">
	<html:form action="/download.do">
	<bean:define id="pdfDownloadForm" name="PDFDownloadForm" />
	<div style="background: #fff; width:100%;">
		<div style="background: #FFF; margin-top: 1%; padding-left: 12%; padding-right: 12%; padding-bottom: 1%; color:rgb(30,65,145);">
			<table align="center" width="88%">
				<tr>
					<td colspan="2" align="left" valign="top">
						<div style="background: url(images/campaign601_06.png); color:#FFF; font-size:200%; font-weight: bold; padding-top:1%; border-radius:10px;">
							<table align="center">
								<tr><td valign="top">ファイルダウンロード</td></tr>
							</table>
						</div>
					
				</tr>
				<tr>
					<td colspan="2" align="left" valign="top">
						<div id="errorInfo" align="center">
							<logic:notEmpty name="errors">
									<logic:iterate id="error" name="errors">
										<p class="gesecond-error" style="font-size:87.5%;line-height:1.5;font-weight: bold;">&nbsp;<bean:write name="error"/></p>
									</logic:iterate>
							</logic:notEmpty>
						</div>
						<div class="gesecond-note-group-A01">
							<ul class="gesecond-note-list-A01">
								<li>メールでお届けの「ダウンロードパスワード」を入力して、お進みください。</li>
							</ul>
						</div>
					</td>
				</tr>
				<BR>
				<tr>
					<td>
						<div>
							<logic:equal name="pdfDownloadForm" property="flg" value="0">
								<td align="center">パスワード&nbsp;
								<input type="password" name="inPassCode" maxlength="50" styleClass="validate gesecond-text gesecond-input-313 chkrequired">
								<html:button property="Download" style="width:100" onclick="checkPassCode();">ダウンロード</html:button></td>
								<html:hidden property="mode" />
								<html:hidden property="downUuid" />
								<html:hidden property="passCode" />
							</logic:equal>
						</div>
					</td>
				</tr>
			</table>
		</div>
	</div>
	</html:form>
</body>
</html>
