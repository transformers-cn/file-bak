<%
	 /**
	 * File Name: Campaign012.jsp
	 *-----------------------------------------------------------
	 *　Version      When            Who            Why
	 *-----------------------------------------------------------
	 *	1.0			2016/01/28		shanyi	 	新規作成
	 **/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>

<!DOCTYPE html>
<html lang="ja">
	<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<title>キャンペーンのご案内</title>
	<link rel="stylesheet" href="css/base.structure.css">
	<link rel="stylesheet" href="css/base.component.css">
	<link rel="stylesheet" href="css/mod_parts.css">
	<script src="js/tracking.js"></script>
	<script src="js/jquery-1.7.2.min.js"></script>
	<script language="JavaScript" src="js/CommonFunction.js"></script>
	<script language="JavaScript" src="js/Campaign012.js"></script>
	</head>
	<body>
		<html:form action="/Campaign012.do">
			<bean:define id="UN1M053Form" name="UN1M053Form" />
			<%
				String flag = "";
				if(null != request.getAttribute("flag")){
					flag = (String)request.getAttribute("flag");
				}
			 %>
			<input type="hidden" name="aplPra" id="aplPra"value="<%=(String)request.getAttribute("SearchKey")%>" class="SearchKey">
			<input type="hidden" value="<%=(String)request.getAttribute("Forward")%>" class="Forward"/>
			<input type="hidden" name="flag" id="flag" value="<%=flag%>">

			<div style="padding-left: 18%;padding-right: 14%;">
				
				<table align="left" style="border:2px solid rgb(7,73,125); margin-top:2%;">
					<tr>
						<td colspan="2">
							<table align="center">
								<tr>
									<td style="text-align: left;">
										<span style="color:rgb(7,73,125);font-weight: bold;font-size:130%;">SECOND PLUS導入キャンペーンのご案内</span>
									</td>
								</tr>
							</table>
						</td>
					</tr>
					<tr>
						<td colspan="2" style="text-align: left;">■キャンペーン概要■</td>
					</tr>
					<tr>
						<td style="text-align: left;width: 100px;">・対象期間：</td>
						<td style="text-align: left;">2016 年2月1日～3月末日</td>
					</tr>
					<tr>
						<td style="text-align: left;">・対象案件：</td>
						<td style="text-align: left;">次の3点に該当するご案件が対象となります</td>
					</tr>
					<tr>
						<td style="text-align: left;"></td>
						<td style="text-align: left;">
							&nbsp;&nbsp;&nbsp;&nbsp;－SECOND PLUSよりお申込みいただいたご案件<br>
			 				&nbsp;&nbsp;&nbsp;&nbsp;－対象期間中に可決となったご案件<br>
			 				&nbsp;&nbsp;&nbsp;&nbsp;－料率のご提示が<span style="color:#ff0000;text-decoration:underline;">料率A・料率B・料率C</span>のいずれかのご案件
						</td>
					</tr>
					<tr>
						<td colspan="2">
							<table>
								<tr>
									<td>・内容：</td>
									<td><span style="color:#ff0000;font-size:120%;">5年料率1.73％にてお取組みさせていただきます</span></td>
								</tr>
								<tr><td colspan="2" height="2px"></td></tr>
								<tr>
									<td></td>
									<td>
										※次のご案件につきましては、個別にお問い合わせください<br>
										&nbsp;&nbsp;&nbsp;&nbsp;－キャンペーン対象案件の5年以外の料率<br>
										&nbsp;&nbsp;&nbsp;&nbsp;－<span style="font-weight: bold;">料率D・料率E</span>にてご提示させていただいたご案件の料率
									</td>
								</tr>
							</table>
						</td>
					</tr>
					<tr>
						<td colspan="2" height="7px"></td>
					</tr>
					<tr>
						<td colspan="2" style="text-align: left;">・提示料率の記載箇所</td>
					</tr>
					<tr>
						<td style="text-align: left;"></td>
						<td style="text-align: left;">
							・SECOND PLUS：「審査結果・契約手続き」ページの「取組条件」欄<br>
							・FAX（審査結果連絡票）：「お取組条件」欄
						</td>
					</tr>
					<tr>
						<td colspan="2" height="7px"></td>
					</tr>
					<tr>
						<td colspan="2" style="text-align: left;">
							お問合せ、ご不明点は営業担当までもしくは、以下の「お問合せフォーム」にてお気軽にお問合せ頂ければと存じます。<br>
							（お問合せフォームは本件以外のお問合せにもご利用いただけます）
						</td>
					</tr>
					<tr>
						<td colspan="2" height="7px"></td>
					</tr>
					<tr>
						<td colspan="2" style="text-align: left;">
							皆様のご利用心よりお待ちしております。よろしくお願いいたします。
						</td>
					</tr>
					<tr>
						<td colspan="2" style="text-align: right;">
							SMFLキャピタル
						</td>
					</tr>
				</table>
				
				
				<table align="left" style="margin-top:1%;">
					<tr>
				 		<td colspan="2" style="text-align: left;">
				 			<span style="font-weight: bold;">お問合せフォーム</span><br>
				 			（<span style="color:#ff0000;">赤字</span>の項目はいずれか一方のご入力で構いません）
				 		</td>
				 	</tr>
				 	<tr>
						<td colspan="2" height="5px"></td>
					</tr>
					<tr>
						<td colspan="2" style="text-align: left;" valign="top">
							<div style="float:left;color:#ff0000; width: 200px;">■&nbsp;承認番号/仮承認番号</div>
							<div style="float:left;/* width:400px; */"><span><html:text name="UN1M053Form" property="aplNo" styleClass="gesecond-text" styleId="id_AplNo" maxlength="10" style="width:50%;<%-- 92px; --%>" ></html:text></span></div>
						</td>
					</tr>
					<tr>
				 		<td colspan="2" style="text-align: left;">
							*SECOND PLUSの申込照会・契約手続画面、もしくは、FAXで確認できる10桁の数字(例: 1602xxxxxx)
				 		</td>
				 	</tr>
				 	<tr>
						<td colspan="2" height="10px"></td>
					</tr>
					<tr>
						<td colspan="2" style="text-align: left;" valign="top">
							<div style="float:left;color:#ff0000; width: 200px;">■&nbsp;ご担当者様お名前</div>
							<div style="float:left;/* width:400px; */"><span>
								<html:text name="UN1M053Form" property="storeContactNm" styleClass="gesecond-text" styleId="id_storeContactNm" maxlength="15" style="width:230px;" ></html:text>
							</span></div>
						</td>
					</tr>
					<tr>
				 		<td colspan="2" style="text-align: left;">
							*上記承認番号が無い、もしくは、ご不明の場合はご入力をお願いします
				 		</td>
				 	</tr>
					<tr>
						<td colspan="2" height="10px"></td>
					</tr>
					<tr>
						<td colspan="2" style="text-align: left;" valign="top">
							<div style="float:left; width: 200px;">■&nbsp;お問合せ内容</div>
							<div style="float:left;">
								<span>
									<html:textarea name="UN1M053Form" property="talkDetail" styleClass="gesecond-text" styleId="id_talkDetail" style="resize: none; width:400px;height:120px;line-height:20px;overflow-x:hidden;overflow-y:auto;border:1px solid #7f9db9;" ></html:textarea>
								</span>
							</div>
						</td>
					</tr>
					<tr>
						<td colspan="2" height="2px"></td>
					</tr>
					<tr>
						<td colspan="2" style="text-align: left;" valign="top">
							<div style="float:left; width: 200px;">&nbsp;</div>
							<div style="float:left;">
								<span class="historySearch gesecond-button-wrapper">
									<input class="gesecond-button-type-01" type="button" id="commitUN1M053Form_012" value="送信" >
								</span>
							</div>
				 		</td>
				 	</tr>
					<tr>
						<td colspan="2" height="10px"></td>
					</tr>
					<tr>
						<td colspan="2" style="text-align: left; font-size:85%;">
				 			ご相談には可能な限り前向きに検討いたしますが、ご希望に添えない場合もございます。あらかじめご了承ください<br>
				 			ご回答はメールないしお電話にて当社担当よりご連絡いたします。<br>
				 			※このキャンペーン情報は、当社より～SECOND PLUS導入キャンペーンのお知らせ～のメールを受信された販売店様に限り、利用可能です。<br><br>
				 		</td>
					</tr>
			</table>
		 </div>
		</html:form>
	</body>
</html>
