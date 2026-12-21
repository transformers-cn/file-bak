<%
	 /**
	 * File Name: Campaign002.jsp (料率特別対応申込画面)
	 *　　　　 
	 * Created: 2015/11/17
	 * Original Author: shanyi
	 *
	 * Classification: GE Confidential
	 * 
	 *-----------------------------------------------------------
	 *　Version      When            Who            Why
	 *-----------------------------------------------------------
	 *	1.0			2015/11/17		shanyi	 	新規作成
	 **/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ page errorPage="/WEB-INF/jsp/GlobalError.jsp"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>


<!DOCTYPE html>
<html lang="ja">
	<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<title>料率相談フォーム</title>
	<link rel="stylesheet" href="css/base.structure.css">
	<link rel="stylesheet" href="css/base.component.css">
	<link rel="stylesheet" href="css/mod_parts.css">
	<link rel="stylesheet" href="css/system.css">
	<script src="js/tracking.js"></script>
	<script src="js/jquery-1.7.2.min.js"></script>
	<script language="JavaScript" src="js/Campaign002.js"></script>
	</head>
	<body>
		<html:form action="/Campaign002.do">
			<bean:define id="UN1M053Form" name="UN1M053Form" />
			<%
				String flag = "";
				if(null != request.getAttribute("flag")){
					flag = (String)request.getAttribute("flag");
				}
			 %>
			<input type="hidden" name="aplPra" id="aplPra" value="<%=(String)request.getAttribute("SearchKey")%>">
			<input type="hidden" name="flag" id="flag" value="<%=flag%>">
			
			<table align="center" style="margin-top:2%;padding-left:15%;padding-right:15%;">
			 	<tr>
			 		<td colspan="2" style="text-align: left;">
			 			<span style="font-size:130%; font-weight: bold; margin-left:-15%;">料率相談フォーム</span>
			 		</td>
			 	</tr>
			 	<tr>
					<td colspan="2" height="15px"></td>
				</tr>
			 	<tr>
			 		<td colspan="2" style="text-align: left;">
			 			料率相談をご希望の申込情報をご記入ください。
			 			<br>対象の案件は、ステータスが可決のものになります。
			 		</td>
			 	</tr>
			 	<tr>
					<td colspan="2" height="15px"></td>
				</tr>
			 	<tr>
			 		<td colspan="2" style="text-align: left;" valign="top">
			 			<span style="float:left; width:230px;">■&nbsp;受付no</span>
						<div style="float:left;">
							<html:text name="UN1M053Form" property="aplNo" styleClass="gesecond-text" styleId="id_AplNo" maxlength="10" style="width:92px;" ></html:text>
						</div>
			 		</td>
			 	</tr>
			 	<tr>
			 		<td colspan="2" style="text-align: left;" valign="top">
			 			*与信結果連絡票に記載のある10桁の数字(例: 1603xxxxxx)
			 		</td>
			 	</tr>
			 	<tr>
					<td colspan="2" height="15px"></td>
				</tr>
			 	<tr>
			 		<td colspan="2" style="text-align: left;" valign="top">
			 			<span style="float:left; width:230px;">■&nbsp;ご相談案件の商談状況</span>
			 			<div style="float:left;">
							<html:select name="UN1M053Form" property="un1m053vo.talkState" styleClass="gesecond-select gesecond-select-133" style="border:1px solid #7f9db9;" styleId="id_talkState">
								<html:optionsCollection style="color: #000000;" name="UN1M053Form" property="talkStateCollectionSelect" label="elementName" value="elementID"/>																
							</html:select>
						</div>
			 		</td>
			 	</tr>
			 	<tr>
			 		<td colspan="2" style="text-align: left;" valign="top">
			 			*プルダウンより選択ください。
			 		</td>
			 	</tr>
			 	<tr>
					<td colspan="2" height="20px"></td>
				</tr>
			 	<tr>
			 		<td colspan="2" style="text-align: center;">
			 			<span class="historySearch gesecond-button-wrapper">
							<input class="gesecond-button-type-01" type="button" id="commitUN1M053Form" value="送信" >
						</span>
			 		</td>
			 	</tr>
			 </table>
		</html:form>
	</body>
</html>
