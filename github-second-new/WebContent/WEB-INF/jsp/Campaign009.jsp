<%
	 /**
	 * File Name: Campaign009.jsp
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
	<title>問合せフォーム</title>
	<link rel="stylesheet" href="css/base.structure.css">
	<link rel="stylesheet" href="css/base.component.css">
	<link rel="stylesheet" href="css/mod_parts.css">
	<link rel="stylesheet" href="css/system.css">
	
    <script src="js/tracking.js"></script>
	<script src="js/jquery-1.7.2.min.js"></script>
	<script language="JavaScript" src="js/CommonFunction.js"></script>
	<script language="JavaScript" src="js/Campaign009.js"></script>
	<style type="text/css">
		.mst_icon{
		   color: #FFFFFF;
		   background-position: 0 -15px;
		   background-color: #FF0000;
		   font-family: "Segoe UI", "Helvetica Neue", Helvetica, Arial, sans-serif;
		   font-size: 73%;
		   font-weight: normal;
		   padding: 2px 5px;
		   text-decoration: none;
		   vertical-align: middle;
		   border: 1px solid #e1e2e5;
		   border-radius: 4px;
		}
	</style>
	</head>
	<body>
		<html:form action="/Campaign009.do">
		<bean:define id="UN1M053Form" name="UN1M053Form" />
			<%
				String flag = "";
				if(null != request.getAttribute("flag")){
					flag = (String)request.getAttribute("flag");
				}
			 %>
			<input type="hidden" value="<%=(String)request.getAttribute("SearchKey")%>" name="aplPra" id="aplPra" class="SearchKey">
			<input type="hidden" value="<%=(String)request.getAttribute("Forward")%>" class="Forward"/>
			<input type="hidden" value="<%=flag%>" name="flag" id="flag">
		
			<table align="center" style="margin-top:1%;padding-left:12%;padding-right:12%;">
				<tr>
			 		<td colspan="2" style="text-align: left;">
			 			<span style="margin-left:-8.5%;font-size:120%; font-weight: bold;">SMFLキャピタル担当者宛連絡フォーム</span>
			 		</td>
			 	</tr>
			 	<tr>
					<td colspan="2" height="2px"></td>
				</tr>
				<tr>
			 		<td colspan="2" style="text-align: left;">
			 			こちらより担当者への連絡が可能です。
			 			<br>ご案件相談、確定与信票依頼、連絡事項等お気軽にご連絡ください。
			 			<br>（<span style="color:#ff0000;">赤字</span>の項目はいずれか一方のご入力で構いません）
			 		</td>
			 	</tr>
			 	<tr>
					<td colspan="2" height="10px"></td>
				</tr>
				<tr>
					<td colspan="2" style="text-align: left;" valign="top">
						<div style="float:left;color:#ff0000; width: 230px;">■&nbsp;受付no</div>
						<div style="float:left;width:400px;"><span><html:text name="UN1M053Form" property="aplNo" styleClass="gesecond-text" styleId="id_AplNo" maxlength="10" style="width:92px;" ></html:text></span></div>
					</td>
				</tr>
				<tr>
			 		<td colspan="2" style="text-align: left;">
						*Web与信ご依頼済でお分かりになる場合は与信表記載の10桁数字(例: 1601xxxxxx)をご入力ください
			 		</td>
			 	</tr>
			 	<tr>
					<td colspan="2" height="10px"></td>
				</tr>
				<tr>
					<td colspan="2" style="text-align: left;" valign="top">
						<div style="float:left;color:#ff0000; width: 230px;">■&nbsp;ご担当者様お名前</div>
						<div style="float:left;"><span>
							<html:text name="UN1M053Form" property="storeContactNm" styleClass="gesecond-text" styleId="id_storeContactNm" maxlength="15" style="width:230px;" ></html:text>
						</span></div>
					</td>
				</tr>
				<tr>
			 		<td colspan="2" style="text-align: left;">
						*受付noが無い、もしくは、ご不明の場合はご入力をお願いします
			 		</td>
			 	</tr>
				<tr>
					<td colspan="2" height="10px"></td>
				</tr>
				<tr>
					<td colspan="2" style="text-align: left;" valign="top">
						<div style="float:left; width: 230px;">■&nbsp;ご相談内容<span class="mst_icon">必須</span></div>
						<div style="float:left;"><span>
							<html:textarea name="UN1M053Form" property="talkContent" styleClass="gesecond-text" styleId="id_talkContent" style="resize: none;width:400px;height:40px;line-height:20px;overflow:hidden;border:1px solid #7f9db9;"></html:textarea>
						</span></div>
					</td>
				</tr>
				<tr>
			 		<td colspan="2" style="text-align: left;">
						*料率相談・確定金額変更依頼等、ご連絡内容がわかるようご入力ください
			 		</td>
			 	</tr>
			 	<tr>
					<td colspan="2" height="10px"></td>
				</tr>
				<tr>
					<td colspan="2" style="text-align: left;" valign="top">
						<div style="float:left; width: 230px;">■&nbsp;ご相談内容詳細</div>
						<div style="float:left;"><span>
							<html:textarea name="UN1M053Form" property="talkDetail" styleClass="gesecond-text" styleId="id_talkDetail" style="resize: none; width:400px;height:120px;line-height:20px;overflow-x:hidden;overflow-y:auto;border:1px solid #7f9db9;" ></html:textarea>
						</span></div>
					</td>
				</tr>
				<tr>
					<td colspan="2" height="10px"></td>
				</tr>
				<tr>
					<td colspan="2" style="text-align: left;" valign="top">
						<div style="float:left; width: 230px;">■&nbsp;ご相談案件の商談状況</div>
						<div style="float:left;"><span>
						<html:select name="UN1M053Form" property="un1m053vo.talkState" styleClass="gesecond-select gesecond-select-133" style="border:1px solid #7f9db9;" styleId="id_talkState">
							<html:optionsCollection style="color: #000000;" name="UN1M053Form" property="talkStateCollectionSelect" label="elementName" value="elementID"/>																
						</html:select>
						</span></div>
					</td>
				</tr>
				<tr>
					<td colspan="2" style="text-align: left;">
					*プルダウンより選択ください。商談にかかわらない場合は「その他」をご選択ください
			 		</td>
				</tr>
				<tr>
					<td colspan="2" height="10px"></td>
				</tr>
				<tr>
					<td colspan="2" style="text-align: center;" valign="top">
			 			<span class="historySearch gesecond-button-wrapper" style="margin-left:-16%;">
							<input class="gesecond-button-type-01" type="button" id="commitUN1M053Form_009" value="送信" >
						</span>
			 		</td>
				</tr>
				<tr>
					<td colspan="2" height="15px"></td>
				</tr>
				<tr>
					<td colspan="2" style="text-align: left; font-size:85%;">
			 			ご相談には可能な限り前向きに検討いたしますが、ご希望に添えない場合もございます。あらかじめご了承ください
			 			<br>ご回答はメールないしお電話にて当社担当よりご連絡いたします
			 		</td>
				</tr>
			</table>
		</html:form>
	</body>
</html>
