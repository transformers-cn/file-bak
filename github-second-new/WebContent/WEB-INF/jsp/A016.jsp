<%
	 /**
	 *
	 * File Name: A016.jsp (担当者詳細画面)
	 *　　　　 
	 * Created: 2008/7/14
	 * Original Author: Sun Yao(DHC)
	 *
	 * Classification: GE Confidential
	 * 
	 *-----------------------------------------------------------
	 * [VSS HISTORY]
	 * Last Check In $Date: 2009/06/05 06:10:54 $
	 * Last Modify $Modtime: $
	 * $Workfile: $
	 * $Revision: 1.2 $
	 * $Author: dhconadmin $
	 *-----------------------------------------------------------
	 *　Version      When            Who            Why
	 *-----------------------------------------------------------
	 *	1.0		2008/7/14		Sun Yao		新規作成
	 *	2.0		2014/11/7		SunJiaYang	アカウント管理の簡素化
	 **/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ page import = "jp.co.gesc.base.constant.SystemConstant" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<link href="css/UsersStandardCommon.css" rel="stylesheet" type="text/css">
<!-- 実際の明細 Begin -->
<html:form action="/A016.do">

<bean:define id="userStoreID" name="A016Form" property="userStoreID"  type="String"/>

<table border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td nowrap>&nbsp;</td>
		<td>

		<table border="0" cellspacing="0" cellpadding="0">		
			<tr>
				<td><img src="./images/UsersCornerTopLeft.gif"></td>
				<td background="./images/UsersCornerTopCenter.gif"><img src="./images/UsersSpacerOneDot.gif"></td>
				<td><img src="./images/UsersCornerTopRight.gif"></td>
			</tr>
			<tr>
				<td background="./images/UsersCornerMiddleLeft.gif"><img src="./images/UsersSpacerOneDot.gif"></td>
				<td>
		
				<table border="0" cellspacing="0" cellpadding="0" width=650>
					<tr><td align=center>
					<img src="./images/UsersSpacerDialog.gif">
					<table align="center" Border="0" CellPadding="2" CellSpacing="0" width="80%">
						<tr>
							<logic:equal  name="flagCheckStr" value="14">
								<th Align="Center" style="font-size: 16px; letter-spacing: 1px; background-color: white; color: black;">ご担当者照会</th>
							</logic:equal>
							<logic:equal  name="flagCheckStr" value="13">
								<th Align="Center" style="font-size: 16px; letter-spacing: 1px; background-color: white; color: black;">ご担当者変更</th>
							</logic:equal>
							<logic:equal  name="flagCheckStr" value="15">
								<th Align="Center" style="font-size: 16px; letter-spacing: 1px; background-color: white; color: black;">パスワード初期化</th>
							</logic:equal>
							<logic:equal  name="flagCheckStr" value="12">
								<th Align="Center" style="font-size: 16px; letter-spacing: 1px; background-color: white; color: black;">ご担当者削除</th>
							</logic:equal>
							<logic:equal  name="flagCheckStr" value="11">
								<th Align="Center" style="font-size: 16px; letter-spacing: 1px; background-color: white; color: black;">ご担当者追加</th>
							</logic:equal>
						</tr>
						<tr>
							<td>&nbsp</td>
						</tr>
					</table>	
					<table border="0" cellspacing="10" cellpadding="0">
					<logic:present name="tanTouSyaitems">
						<logic:equal name="flagCheckStr" value="11">
							<tr>
								<td nowrap><img src="./images/UsersBulItem.gif"></td>
								<td nowrap class="classUICaption">ユーザＩＤ</td>
								<td nowrap class="classUIColon">：</td>
								<td nowrap class="classUITextData">
									<bean:write name="userID"/>
								</td>
								<td nowrap><img src="./images/UsersSpacerItemEnd.gif"></td>
							</tr>
							<tr>
								<td nowrap><img src="./images/UsersBulItem.gif"></td>
								<td nowrap class="classUICaption">ご担当者名</td>
								<td nowrap class="classUIColon">：</td>
								<td>&nbsp</td>
								<td nowrap><img src="./images/UsersSpacerItemEnd.gif"></td>
							</tr>
							<tr>
								<td nowrap><img src="./images/UsersBulItem.gif"></td>
								<td nowrap class="classUICaption">メールアドレス</td>
								<td nowrap class="classUIColon">：</td>
								<td>&nbsp</td>
								<td nowrap><img src="./images/UsersSpacerItemEnd.gif"></td>
							</tr>
							<tr>
								<td nowrap><img src="./images/UsersBulItem.gif"></td>
								<td nowrap class="classUICaption">契約照会の利用権限</td>
								<td nowrap class="classUIColon">：</td>
								<td nowrap class="classComment">
									<input name="kiyaku" class="classCheckbox" type="checkbox" value="0">
								</td>
								<td nowrap><img src="./images/UsersSpacerItemEnd.gif"></td>			
							</tr>
							<tr>
								<td nowrap><img src="./images/UsersBulItem.gif"></td>
								<td nowrap class="classUICaption">申込照会の利用権限</td>
								<td nowrap class="classUIColon">：</td>
								<td nowrap class="classComment">
									<input name="mosikomi" class="classCheckbox" type="checkbox" value="0">
								</td>
								<td nowrap><img src="./images/UsersSpacerItemEnd.gif"></td>
							</tr>
							<tr>
								<td nowrap><img src="./images/UsersBulItem.gif"></td>
								<td nowrap class="classUICaption">支払照会の利用権限</td>
								<td nowrap class="classUIColon">：</td>
								<td nowrap class="classComment">
									<input name="siharai" class="classCheckbox" type="checkbox" value="0">
								</td>
								<td nowrap><img src="./images/UsersSpacerItemEnd.gif"></td>
							</tr>
							<logic:equal name="SecondRKbn" value="2">
							<tr>
								<td nowrap><img src="./images/UsersBulItem.gif"></td>
								<td nowrap class="classUICaption">WEB申込の利用権限</td>
								<td nowrap class="classUIColon">：</td>
								<td nowrap class="classComment">
									<input name="webMosi" class="classCheckbox" type="checkbox" value="0">
								</td>
								<td nowrap><img src="./images/UsersSpacerItemEnd.gif"></td>
							</tr>
							</logic:equal>
							<logic:equal name="SecondRKbn" value="3">
							<tr>
								<td nowrap><img src="./images/UsersBulItem.gif"></td>
								<td nowrap class="classUICaption">WEB申込の利用権限</td>
								<td nowrap class="classUIColon">：</td>
								<td nowrap class="classComment">
									<input name="webMosi" class="classCheckbox" type="checkbox" value="0">
								</td>
								<td nowrap><img src="./images/UsersSpacerItemEnd.gif"></td>
							</tr>
							</logic:equal>
							<logic:equal  name="ankHontenCd" value="<%=userStoreID%>">
								<tr>
									<td nowrap><img src="./images/UsersBulItem.gif"></td>
									<td nowrap class="classUICaption">子取扱店の照会権限</td>
									<td nowrap class="classUIColon">：</td>
									<td nowrap class="classComment">
										<input name="toriadukai" class="classCheckbox" type="checkbox" value="0">
									</td>
									<td nowrap><img src="./images/UsersSpacerItemEnd.gif"></td>
								</tr>
							</logic:equal>
						</logic:equal>
						<logic:notEqual name="flagCheckStr" value="11">
							<logic:iterate id="item" name="tanTouSyaitems" indexId="indexNum">
								<tr>
									<td nowrap><img src="./images/UsersBulItem.gif"></td>
									<td nowrap class="classUICaption">ユーザＩＤ</td>
									<td nowrap class="classUIColon">：</td>
									<td nowrap class="classUITextData"><bean:write name="item" property="ankuserId" /></td>
									<td nowrap><img src="./images/UsersSpacerItemEnd.gif"></td>
								</tr>
								<tr>
									<td nowrap><img src="./images/UsersBulItem.gif"></td>
									<td nowrap class="classUICaption">ご担当者名</td>
									<td nowrap class="classUIColon">：</td>
									<logic:notEqual name="flagCheckStr" value="11">
										<td nowrap class="classUITextData"><bean:write name="item" property="knjuserName" /></td>
									</logic:notEqual>
									<td nowrap><img src="./images/UsersSpacerItemEnd.gif"></td>
								</tr>
								<tr>
								<td nowrap><img src="./images/UsersBulItem.gif"></td>
								<td nowrap class="classUICaption">メールアドレス</td>
								<td nowrap class="classUIColon">：</td>
								<logic:notEqual name="flagCheckStr" value="11">
									<td nowrap class="classUITextData"><bean:write name="item" property="ankEmail" /></td>
								</logic:notEqual>
								<td nowrap><img src="./images/UsersSpacerItemEnd.gif"></td>
								</tr>
								<tr>
									<td nowrap><img src="./images/UsersBulItem.gif"></td>
									<td nowrap class="classUICaption">契約照会の利用権限</td>
									<td nowrap class="classUIColon">：</td>
									<logic:equal name="flagCheckStr" value="13">
										<td nowrap class="classComment">
											<logic:equal name="item"property="ankCanUseShiharaisyo" value="1">
												<input name="kiyaku" class="classCheckbox" type="checkbox" value="1"  checked>
											</logic:equal>
											<logic:notEqual  name="item"property="ankCanUseShiharaisyo" value="1">
												<input name="kiyaku" class="classCheckbox" type="checkbox" value="0" >
											</logic:notEqual>
										</td>
									</logic:equal>
									<logic:notEqual name="flagCheckStr" value="13">
										<logic:equal name="item"property="ankCanUseShiharaisyo" value="1">
											<td nowrap><img src="./images/UsersChecked.gif"></td>
										</logic:equal>
										<logic:notEqual  name="item"property="ankCanUseShiharaisyo" value="1">
											<td>&nbsp</td>
										</logic:notEqual>
									</logic:notEqual>
									 
									<td nowrap><img src="./images/UsersSpacerItemEnd.gif"></td>
								</tr>
	
								<tr>
									<td nowrap><img src="./images/UsersBulItem.gif"></td>
									<td nowrap class="classUICaption">申込照会の利用権限</td>
									<td nowrap class="classUIColon">：</td>
									<logic:equal name="flagCheckStr" value="13">
										<td nowrap class="classComment">
											<logic:equal name="item"property="ankCanUseMousikomisy" value="1">
												<input name="mosikomi" class="classCheckbox" type="checkbox" value="1"  checked  >
											</logic:equal>
											<logic:notEqual name="item"property="ankCanUseMousikomisy" value="1">
												<input name="mosikomi" class="classCheckbox" type="checkbox" value="0">
											</logic:notEqual>
										</td>
									</logic:equal>
									<logic:notEqual name="flagCheckStr" value="13">
										<logic:equal name="item"property="ankCanUseMousikomisy" value="1">
											<td nowrap><img src="./images/UsersChecked.gif"></td>
										</logic:equal>
										<logic:notEqual  name="item"property="ankCanUseMousikomisy" value="1">
											<td>&nbsp</td>
										</logic:notEqual>
									</logic:notEqual>
									<td nowrap><img src="./images/UsersSpacerItemEnd.gif"></td>   
								</tr>
								<tr>
									<td nowrap><img src="./images/UsersBulItem.gif"></td>
									<td nowrap class="classUICaption">支払照会の利用権限</td>
									<td nowrap class="classUIColon">：</td>
									<logic:equal name="flagCheckStr" value="13">
										<td nowrap class="classComment">
											<logic:equal name="item"property="ankCanUsePaymentPlan" value="1">
												<input name="siharai" class="classCheckbox" type="checkbox" value="1"  checked  >
											</logic:equal>
											<logic:notEqual name="item"property="ankCanUsePaymentPlan" value="1">
												<input name="siharai" class="classCheckbox" type="checkbox" value="0" >
											</logic:notEqual>
										</td>
									</logic:equal>
									<logic:notEqual name="flagCheckStr" value="13">
										<logic:equal name="item"property="ankCanUsePaymentPlan" value="1">
											<td nowrap><img src="./images/UsersChecked.gif"></td>
										</logic:equal>
										<logic:notEqual name="item"property="ankCanUsePaymentPlan" value="1">
											<td>&nbsp</td>
										</logic:notEqual>
									</logic:notEqual>
									<td nowrap><img src="./images/UsersSpacerItemEnd.gif"></td>
								</tr>
								<logic:equal name="SecondRKbn" value="2">
								<tr>
									<td nowrap><img src="./images/UsersBulItem.gif"></td>
									<td nowrap class="classUICaption">WEB申込の利用権限</td>
									<td nowrap class="classUIColon">：</td>
									<logic:equal name="flagCheckStr" value="13">
										<td nowrap class="classComment">
											<logic:equal name="item"property="ankCanUseWebmousikom" value="1">
												<input name="webMosi" class="classCheckbox" type="checkbox" value="1"  checked  >
											</logic:equal>
											<logic:notEqual name="item"property="ankCanUseWebmousikom" value="1">
												<input name="webMosi" class="classCheckbox" type="checkbox" value="0">
											</logic:notEqual>
										</td>
									</logic:equal>
									<logic:notEqual name="flagCheckStr" value="13">
										<logic:equal name="item"property="ankCanUseWebmousikom" value="1">
											<td nowrap><img src="./images/UsersChecked.gif"></td>
										</logic:equal>
										<logic:notEqual name="item"property="ankCanUseWebmousikom" value="1">
											<td>&nbsp</td>
										</logic:notEqual>
									</logic:notEqual>
									<td nowrap><img src="./images/UsersSpacerItemEnd.gif"></td>
								</tr>
								</logic:equal>
								<logic:equal name="SecondRKbn" value="3">
								<tr>
									<td nowrap><img src="./images/UsersBulItem.gif"></td>
									<td nowrap class="classUICaption">WEB申込の利用権限</td>
									<td nowrap class="classUIColon">：</td>
									<logic:equal name="flagCheckStr" value="13">
										<td nowrap class="classComment">
											<logic:equal name="item"property="ankCanUseWebmousikom" value="1">
												<input name="webMosi" class="classCheckbox" type="checkbox" value="1"  checked  >
											</logic:equal>
											<logic:notEqual name="item"property="ankCanUseWebmousikom" value="1">
												<input name="webMosi" class="classCheckbox" type="checkbox" value="0">
											</logic:notEqual>
										</td>
									</logic:equal>
									<logic:notEqual name="flagCheckStr" value="13">
										<logic:equal name="item"property="ankCanUseWebmousikom" value="1">
											<td nowrap><img src="./images/UsersChecked.gif"></td>
										</logic:equal>
										<logic:notEqual name="item"property="ankCanUseWebmousikom" value="1">
											<td>&nbsp</td>
										</logic:notEqual>
									</logic:notEqual>
									<td nowrap><img src="./images/UsersSpacerItemEnd.gif"></td>
								</tr>
								</logic:equal>
								<logic:equal  name="ankHontenCd" value="<%=userStoreID%>">
									<tr>
										<td nowrap><img src="./images/UsersBulItem.gif"></td>
										<td nowrap class="classUICaption">子取扱店の照会権限</td>
										<td nowrap class="classUIColon">：</td>
										<logic:equal name="flagCheckStr" value="13">
											<td nowrap class="classComment">
												<logic:equal name="item"property="ankCanUseToriadukai" value="1">
													<input name="toriadukai" class="classCheckbox" type="checkbox" value="1"  checked>	       		
												</logic:equal>
												<logic:notEqual name="item"property="ankCanUseToriadukai" value="1">
													<input name="toriadukai" class="classCheckbox" type="checkbox" value="0">
												</logic:notEqual>
											</td>
										</logic:equal>
										<logic:notEqual name="flagCheckStr" value="13">
											<logic:equal name="item"property="ankCanUseToriadukai" value="1">
												<td nowrap><img src="./images/UsersChecked.gif"></td>
											</logic:equal>
											<logic:notEqual name="item"property="ankCanUseToriadukai" value="1">
												<td>&nbsp</td>
											</logic:notEqual>
										</logic:notEqual>
										<td><img src="./images/UsersSpacerItemEnd.gif"></td>
									</tr>
								</logic:equal>
							</logic:iterate>
						</logic:notEqual>
					</logic:present>
					</table>
					<table border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td>&nbsp</td>
					</tr>
					<tr>
						<td>&nbsp</td>
					</tr>
					<tr>
						<!-- Mod by sunjiayang for アカウント管理の簡素化 2014/11/07 Start -->
							<logic:equal  name="flagCheckStr" value="13">
								<td align=center><html:button property="search" onclick="doSubmit('UPD');" style="font-size: 13px;width:70">更 新</html:button></td>
							</logic:equal>
							<logic:equal  name="flagCheckStr" value="15">
								<td align=center><html:button property="search" onclick="doSubmit('UPDINI');" style="font-size: 13px;width:70">初期化</html:button></td>
							</logic:equal>
							<logic:equal  name="flagCheckStr" value="12">
								<td align=center><html:button property="search" onclick="doSubmit('DEL');" style="font-size: 13px;width:70">削 除</html:button></td>
							</logic:equal>
							<logic:equal  name="flagCheckStr" value="11">
								<td align=center><html:button property="search" onclick="doSubmit('INS');" style="font-size: 13px;width:70">追 加</html:button></td>
							</logic:equal>
						<!-- Mod by sunjiayang for アカウント管理の簡素化 2014/11/07 End -->
						
					</tr>
					</table>
					<img src="./images/UsersSpacerDialogSmall.gif">
					</td></tr>
				</table>
				</td>
				<td background="./images/UsersCornerMiddleRight.gif"><img src="./images/UsersSpacerOneDot.gif"></td>
			</tr>
			<tr>
				<td><img src="./images/UsersCornerBottomLeft.gif"></td>
				<td background="./images/UsersCornerBottomCenter.gif">
					<img src="./images/UsersSpacerOneDot.gif">
				</td>				
				<td><img src="./images/UsersCornerBottomRight.gif"></td>
			</tr>
			<table>
			<!-- Del by sunjiayang for アカウント管理の簡素化 2014/11/07 Start -->
			<!-- 
				<tr>
					<logic:equal name="specialUserPar" value="1">
						<td class="classExplanatoryNote" width=800>社員は参照のみ可能です。</td>
					</logic:equal>
				</tr>
			-->
			<!-- Del by sunjiayang for アカウント管理の簡素化 2014/11/07 End -->
			</table>
		</table>
		</td>
	</tr>
	
</table>

<html:hidden name="A016Form" property="mode"/>
<html:hidden  property="kiyakuHidden"/>
<html:hidden  property="mosikomiHidden"/>
<html:hidden  property="siharaiHidden"/>
<html:hidden  property="webMosiHidden"/>
<html:hidden  property="toriadukaiHidden"/>
<html:hidden  property="flagCheckStr"/>
</html:form>
<!-- 実際の明細 End -->
<script language="Javascript" src="./js/A016.js"></script>
<script language="Javascript" >
	var flag = document.all.flagCheckStr.value;
	var titleHeader="<%out.print(SystemConstant.COMPANY_NAME);%>";   
	if(flag == 11){
		document.title = titleHeader+"　ご担当者追加";
	}
	if(flag == 12){
		document.title = titleHeader+"　ご担当者削除";
	}
	if(flag == 13){
		document.title = titleHeader+"　ご担当者変更";
	}
	if(flag == 15){
		document.title = titleHeader+"　パスワード初期化";
	}


</script>
