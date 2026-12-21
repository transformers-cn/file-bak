<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ page errorPage="/WEB-INF/jsp/GlobalError.jsp"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<!DOCTYPE html>
<html lang="ja">
<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<title>リース料計算シミュレーター</title>
	<link rel="stylesheet" href="css/base.structure.css">
	<link rel="stylesheet" href="css/base.component.css">
	<link rel="stylesheet" href="css/mod_parts.css">
	<link rel="stylesheet" href="css/system.css">
	<script src="js/tracking.js"></script>
	<script src="js/jquery-1.7.2.min.js"></script>
	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_Campaign.js"></script>
	<!-- google analytics tool js-->
	<script language="JavaScript" src="js/CommonFunction.js"></script>
	<script language="JavaScript" src="js/CampaignA05.js"></script>
</head>
<body>
<html:form action="/CampaignA05.do">
<bean:define id="UN1M056Form" name="UN1M056Form" />

	<input type="hidden" value="<%=(String)request.getAttribute("SearchKey")%>" name="SearchKey" id="SearchKey" class="SearchKey">
	<input type="hidden" value="<%=(String)request.getAttribute("Forward")%>" name="Forward" id="Forward" class="Forward"/>
 <div style="background: #fff; width:100%;">	
	<div style="background: #FFF; margin-top: 1%; padding-left: 12%; padding-right: 12%; padding-bottom: 1%; color:rgb(30,65,145);">
	
	<table align="center"  width="80%">
		<tr>
			<td colspan="2" align="left" valign="top">
				<div style="background: url(images/campaign601_06.png); color:#FFF; font-size:200%; font-weight: bold; padding-top:1%; border-radius:10px;">
					<table align="center">
						<tr><td align="left" valign="top">リース料計算シミュレーター</td></tr>
					</table>
				</div>
			</td>
		</tr>
		<tr><td colspan="2" height="5px;"></td></tr>
		<tr>
			<td colspan="2" align="left" valign="top" style="font-size:100%;color:black">
				リースに関する計算をサポートするページをご用意いたしました。ぜひご利用ください。
			</td>
		</tr>
		<tr>
			<td colspan="2" align="left" valign="top" style="font-size:100%;">
			
					<table width="90%" align="center"  style="font-size:100%;border:1px solid rgb(127,171,245);padding-left:3%;padding-top:1%; border-radius:20px;color:black">
						<tr>
							<td align="left" colspan="2">
								<span>
								＜使い方＞
								</span>
							</td>
						</tr>
						<tr>
							<td align="left" colspan="2">
								<span style="text-decoration:underline;font-weight: bold;">（１）計算したい項目を選ぶ</span>
							</td>
						</tr>
						<tr>
							<td align="left" style="width:5%;">
								
							</td>
							<td align="left" valign="top">
								<span>①月額リース料</span>
								<span>（物件価格・リース料率を入力）</span>
							</td>
						</tr>
						<tr>
							<td align="left">
								
							</td>
							<td align="left">
								<span>&nbsp;&nbsp;※計算結果は100円未満切り上げ（小数点以下も同様）</span>
							</td>
						</tr>
						<tr>
							<td align="left">
								
							</td>
							<td align="left" valign="top">
								<span>②物件価格</span>
								<span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</span>
								<span>（月額・リース料率を入力）</span>
							</td>
						</tr>
						<tr>
							<td align="left">
								
							</td>
							<td align="left">
								<span>&nbsp;&nbsp;※計算結果は100円未満切り捨て</span>
							</td>
						</tr>
						<tr>
							<td align="left">
								
							</td>
							<td align="left" valign="top">
								<span>③リース料率</span>
								<span>&nbsp;&nbsp;</span>
								<span>（月額・物件価格を入力）</span>
							</td>
						</tr>
						<tr>
							<td align="left">
								
							</td>
							<td align="left">
								<span>&nbsp;&nbsp;※計算結果は小数点2位以下切り捨て</span>
							</td>
						</tr>
						<tr>
							<td align="left" colspan="2">
								<span style="text-decoration:underline;font-weight: bold;">（２）必要な情報を入力（全て税抜）</span>
							</td>
						</tr>
						<tr>
							<td align="left" colspan="2">
								<span style="text-decoration:underline;font-weight: bold;">（３）計算ボタンを押す</span>
							</td>
						</tr>
					</table>
			</td>
		</tr>
		<tr><td colspan="2" height="5px;"></td></tr>
		<tr>
			<td align="center" valign="top" width="30%;">
				<span style="white-space:norwap;color:black">計算したい項目</span>
			</td>
			<td align="left" valign="top">
				<ul class="gesecond-note-list-A01">
					<li>
						<html:select styleId="A05FormSelect" property="calculateitem" styleClass="gesecond-select gesecond-select-133" style="border:1px solid #7f9db9;width:80%;height:30PX; font-size:100%;color:black">
							<html:option value="1">①月額リース料</html:option>
							<html:option value="2">②物件価格</html:option>
							<html:option value="3">③リース料率</html:option>		
						</html:select>
					</li>
					<li><span id="resetSelectHtmlValue" style="color:black">物件価格・料率・期間をいれてください</span></li>
					
				</ul>
			</td>
		</tr>
		<tr>
			<td align="center" valign="top">
				<span style="white-space:norwap;color:black">月額</span>
			</td>
			<td align="left" valign="top">
				<html:text styleId="monthlease" name="UN1M056Form" property="monthleaseamt" styleClass="gesecond-text" maxlength="15" style="width:80%;height:20PX; font-size:100%;text-align:right;"></html:text>
				<span style="color:black">円</span>
			</td>
		</tr>
		<tr>
			<td align="center" valign="top">
				<span style="white-space:norwap;color:black">物件価格</span>
			</td>
			<td align="left" valign="top">
				<html:text styleId="propertyprice" name="UN1M056Form" property="propertyprice" styleClass="gesecond-text" maxlength="15" style="width:80%;height:20PX; font-size:100%;text-align:right;"></html:text>
				<span style="color:black">円</span>
			</td>
		</tr>
		<tr>
			<td align="center" valign="top">
				<span style="white-space:norwap;color:black">料率</span>
			</td>
			<td align="left" valign="top">
				<html:text styleId="rate" name="UN1M056Form" property="leaserate" styleClass="gesecond-text" maxlength="5" style="width:80%;height:20PX; font-size:100%;text-align:right;"></html:text>
				<span style="color:black">％</span>
			</td>
		</tr>
		<tr>
	 		<td colspan="2" style="text-align: center;">
	 			<span class="historySearch gesecond-button-wrapper">
					<input class="gesecond-button-type-01" type="button" id="commitCampaignA05Form" value="計算" >
				</span>
	 		</td>
		</tr>
		<tr>
			<td align="center" valign="top" width="100%" colspan="2" style ="color:black">
				SMFLキャピタル株式会社　ベンダーファイナンス営業統括本部
			</td>
		</tr>
		<tr>
			<td align="left" valign="top" width="100%" style="font-size:90%;color:black" colspan="2">
					<table width="100%" style="border:1px solid rgb(255,0,0);padding-left:1%;padding-right:1%;padding-bottom:1%;padding-top:1%; border-radius:20px;">
						<tr>
							<td align="left">
								<span style="font-size:80%;">
								&nbsp;&nbsp;＜免責事項－必ずご確認ください＞
								</span>
							</td>
						</tr>
						<tr>
							<td align="left">
							<span style="font-size:80%;">当サイトは、ご利用者の利便性向上を目的として、所定の計算方法によるリース料等の試算結果をご検討の参考として表示します。試算結果の正確性、確実性、有用性、汎用性その他一切について、当社はいかなる保証を行うものではありません。また、当社は試算結果による契約のお申込の受付、審査、契約の締結その他何らのお約束をするものではなく、試算結果に関していかなる義務、責任も負いません。試算結果については、ご利用者の責任において検証のうえご利用ください。
							</span>
							</td>
						</tr>
						<tr>
							<td align="right">
							<span style="font-size:80%;">（SMFLキャピタル株式会社）</span>
							</td>
						</tr>
					</table>
			</td>
		</tr>
	</table>
</div>
</div>
</html:form>
</body>
</html>