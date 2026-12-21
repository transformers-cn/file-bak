<%
/**
*
* File Name: menu.jsp (menu)
*　　　　 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 23:01:47 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.3 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15		WangJiaQiang		新規作成
*	2.0		2009/9/15		WANGZHEN			電話申込（メニュー）
**/
%>
<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ page import = "jp.co.gesc.base.constant.SystemConstant" %>
<%@page import="jp.co.gesc.base.constant.SystemConstantMessage;"%>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix="html" %>
<bean:define id="userAppliIDMap" name="USER_APP_INFO_KEY" property="appliIDs"/>
<link href="css/UsersStandardCommon.css" rel="stylesheet" type="text/css">
<link href="css/CostSheetG.css" rel="stylesheet" type="text/css">
<link href="css/style.css" rel="stylesheet" type="text/css">
<bean:define id="ankStoreFlag" name="ankStoreFlag" scope="session" type="String"/>
<bean:define id="storeFlg" name="storeFlg" scope="session" type="String"/>

<script language="JavaScript">

function vfunOpenMenu(vstrMenuName) {
  	
		switch(vstrMenuName) {
		
			case '1':

				vfunClearMenu("a");

				document.getElementById("a").innerHTML = '<ul class="openRoot"><li><img src="images/arrow_down.gif" width="8" height="16" ><a name="1" href="javascript:vfunCloseMenu(\'1\')">各種変更</a></li></ul>';

				document.getElementById("a1").innerHTML = '<ul class="closeSubMenu"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="javascript:vfunOpenMenu(\'2\')">ご担当者</a></li></ul>';
				document.getElementById("a2").innerHTML = '<ul class="closeSubMenu"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="A023.do?mode=SEL&ceType=5" >パスワード</a></li></ul>';
				document.getElementById("a3").innerHTML = '<ul class="closeSubMenu"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="A024.do?mode=SEL&ceType=6" >メールアドレス変更</a></li></ul>';

				break;

			case '2':
			
				var ankStoreFlag = <%=ankStoreFlag%>
				
				if (ankStoreFlag == 1) {
				
					vfunClearMenu("a1");
	
					document.getElementById("a1").innerHTML = '<ul class="openSubMenu"><li><img src="images/arrow_down.gif" width="8" height="16" ><a href="javascript:vfunCloseMenu(\'2\')">ご担当者</a></li></ul>';
	
					document.getElementById("a11").innerHTML = '<ul class="subMenu2"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="A014.do?mode=SEL&stateFlag=14&clickCount=1&ceType=0" >照　会</a></li></ul>';
					document.getElementById("a12").innerHTML = '<ul class="subMenu2"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="A014.do?mode=SEL2&stateFlag=13&clickCount=1&ceType=1" >変　更</a></li></ul>';
					document.getElementById("a13").innerHTML = '<ul class="subMenu2"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="A017.do?mode=FRI&ceType=2">追　加</a></li></ul>';
					document.getElementById("a14").innerHTML = '<ul class="subMenu2"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="A014.do?mode=SEL3&stateFlag=12&clickCount=1&ceType=3" >削　除</a></li></ul>';
					document.getElementById("a15").innerHTML = '<ul class="subMenu2"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="A014.do?mode=SEL4&stateFlag=15&clickCount=1&ceType=4" >パスワード初期化</a></li></ul>';
	
					break;
					
				} else {
				
					alert("ご利用権限ないため使用できません");
					
				}
				
			}
}

function vfunClearMenu(vstrMenuSpanName) {
	document.getElementById(vstrMenuSpanName).innerHTML = '';
}

function vfunCloseMenu(vstrMenuName) {

	switch(vstrMenuName) {
		
	   case '1':
	   /**document.getElementById("a").innerHTML = '<ul class="closeRoot"><li><img src="images/arrow_right.gif" width="8" height="16" ><a name="1" href="javascript:vfunOpenMenu(\'1\')">各種変更</a></li></ul>';
	   document.getElementById("a1").innerHTML = '';
	   document.getElementById("a2").innerHTML = '';
	   document.getElementById("a3").innerHTML = '';

	   document.getElementById("a11").innerHTML = '';
	   document.getElementById("a12").innerHTML = '';
	   document.getElementById("a13").innerHTML = '';
	   document.getElementById("a14").innerHTML = '';
	   document.getElementById("a15").innerHTML = ''; */

	   document.frmMenu.action = "store.do?mode=REP";
	   document.frmMenu.submit();

	   break;

	   case '2':

	   document.getElementById("a1").innerHTML = '<ul class="closeSubMenu"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="javascript:vfunOpenMenu(\'2\')">ご担当者</a></li></ul>';
	   

	   document.getElementById("a11").innerHTML = '';
	   document.getElementById("a12").innerHTML = '';
	   document.getElementById("a13").innerHTML = '';
	   document.getElementById("a14").innerHTML = '';
	   document.getElementById("a15").innerHTML = '';
	   
	   document.frmMenu.action = "store.do?mode=REP2";
	   document.frmMenu.submit();

	  break;

	}

}

function goLogin() {

	document.frmMenu.target = "_top";
	document.frmMenu.action = "./top.html";
	document.frmMenu.submit();

}

function openWIn(flag)
{
	//WEB申込
	if (flag == "web") {
	// MOD BY WANGZHEN FOR 電話申込（メニュー） START
		document.forms[0].action = "A026.do?mode=INI&a026vo01.ankUkehou=<%=SystemConstant.ANKUKEHOU_WEB%>&sinkiFlg=0";
		//電話申込
	}else if (flag == "tel") {
		document.forms[0].action = "A026.do?mode=INI&a026vo01.ankUkehou=<%=SystemConstant.ANKUKEHOU_TEL%>&sinkiFlg=0";
	// MOD BY WANGZHEN FOR 電話申込（メニュー） END
	//契約内容一覧照会
	}else if (flag == "contract") {
		document.forms[0].action = "A006L.do?mode=INI";
	//申込内容一覧照
	}else if (flag == "apply") {
		document.forms[0].action = "A007L.do?mode=INI";
	//支払予定実績照会
	}else if (flag == "payment") {
		document.forms[0].action = "A008L.do?mode=INI";
	}else if (flag == "inquiry") {
		document.forms[0].action = "A025.do?mode=INI";
	//ストアコード入力	
	}else if (flag == "inputStore") {
		document.forms[0].action = "C002L.do?mode=INI";
	}
	document.forms[0].submit();
}

var storeflag = <%=storeFlg%> ;
if (storeflag == 1){
	window.history.forward(1);
}

function redisplay(msg) {
	alert(msg);
}

</script>
<form name="frmMenu" method="post" action="">
<bean:define id="userId" name="userId" scope="session" type="String"/>
<bean:define id="UserName" name="UserName" scope="session" type="String"/>
<bean:define id="StoreCode" name="StoreCode" scope="session" type="String"/>
<bean:define id="StoreName" name="StoreName" scope="session" type="String"/>
<bean:define id="SecondRKbn" name="SecondRKbn" scope="session" type="String"/>
<bean:define id="CanUsePay" name="CanUsePay" scope="session" type="String"/>
<bean:define id="CanUseShiharai" name="CanUseShiharai" scope="session" type="String"/>
<bean:define id="CanUseMousikomi" name="CanUseMousikomi" scope="session" type="String"/>
<bean:define id="CanUseWebMousikomi" name="CanUseWebMousikomi" scope="session" type="String"/>
<bean:define id="SanyoAgent" name="SanyoAgent" scope="session" type="String"/>
<bean:define id="isSpecialUser" name="isSpecialUser" scope="session" type="String"/>
<bean:define id="userStoreCode" name="userStoreCode" scope="session" type="String"/>
<bean:define id="canUseToriaduKkai" name="canUseToriaduKkai" scope="session" type="String"/>
<bean:define id="isHontenAgent" name="isHontenAgent" scope="session" type="String"/>
<%

String web = "1";

if ("1".equals(SanyoAgent)) {
	// また、社員(SanyoAgentが"1")の場合はSECOND利用区分を"1"に読み換えて、「Web申込」ボタンを非表示
	
	web = "0";
	
}

String isUser = (String) request.getSession().getAttribute("isUser");
if (isUser == null) {
	isUser = "";
}
// ADD BY WANGZHEN FOR 電話申込（メニュー） START
String CanUseTELMousikomi = "";
if (request.getSession().getAttribute("CanUseTELMousikomi") != null) {
	CanUseTELMousikomi = (String)request.getSession().getAttribute("CanUseTELMousikomi");
}
// ADD BY WANGZHEN FOR 電話申込（メニュー） END
String CanUseStoreInput="";
if (request.getSession().getAttribute("CanUseStoreInput")!= null) {
	CanUseStoreInput = (String)request.getSession().getAttribute("CanUseStoreInput");
}
%>
	<table width="100%" class="GEFSLeftNavi2" cellspacing="1" border="0">
		<tr width="100%" height="100%" align="left" valign="top">
			<td colspan="3" width="100%" height="100%" align="left" valign="top">
				<input type="hidden" name="RequestFlag" value="" />
				<div id="nav2">				
				
				<%if ("1".equals(storeFlg)) {%>								
					<ul class="closeRoot"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="./store.do?stoFlg=RESET">取扱店選択</a></li></ul>
				<%} %>
				
				<%if ("1".equals(CanUseStoreInput)) {%>								
					<ul class="closeRoot"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="javascript:openWIn('inputStore');">ストアコード入力</a></li></ul>
				<%} %>
				
				 	<ul class="closeRoot"><li>&nbsp;</li></ul>
				
				<logic:notEqual name="currentPage" value="bodyIndex">
					<ul class="closeRoot"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="javascript:gohome();">HOME</a></li></ul>
				</logic:notEqual>
				<logic:equal name="currentPage" value="bodyIndex">
					<ul class="openRoot"><li><img src="images/arrow_down.gif" width="8" height="16" >HOME</li></ul>
				</logic:equal>
				
				<%if ("1".equals(CanUseShiharai)) {%>								
				<logic:notEqual name="currentPage" value="A006">
					<ul class="closeRoot"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="javascript:openWIn('contract');">契約内容一覧照会</a></li></ul>
				</logic:notEqual>
				<logic:equal name="currentPage" value="A006">
					<ul class="openRoot"><li><img src="images/arrow_down.gif" width="8" height="16" >契約内容一覧照会</li></ul>
				</logic:equal>
				<%} else { %>
				<ul class="closeRoot"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="javascript:alert('ご利用権限ないため使用できません')" >契約内容一覧照会</a></li></ul>
				<%} %>
				
				<%if ("1".equals(CanUseMousikomi)) { %>							
				<logic:notEqual name="currentPage" value="A007">
					<ul class="closeRoot"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="javascript:openWIn('apply');">申込内容一覧照会</a></li></ul>
				</logic:notEqual>
				<logic:equal name="currentPage" value="A007">
					<ul class="openRoot"><li><img src="images/arrow_down.gif" width="8" height="16" >申込内容一覧照会</li></ul>
				</logic:equal>				
				<%} else { %>
				<ul class="closeRoot"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="javascript:alert('ご利用権限ないため使用できません')" >申込内容一覧照会</a></li></ul>
				<%} %>
				
				<%if ("1".equals(CanUsePay)) { %>								
				<logic:notEqual name="currentPage" value="A008L">
					<ul class="closeRoot"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="javascript:openWIn('payment');">支払予定実績照会</a></li></ul>
				</logic:notEqual>
				<logic:equal name="currentPage" value="A008L">
					<ul class="openRoot"><li><img src="images/arrow_down.gif" width="8" height="16" >支払予定実績照会</li></ul>
				</logic:equal>
				<%} else { %>
				<ul class="closeRoot"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="javascript:alert('ご利用権限ないため使用できません')" >支払予定実績照会</a></li></ul>
				<%} %>
				
				
				<%if (!StoreCode.equals(userStoreCode) 
						) { %>
				
				<%} else { %>
					<span id="a">
					<%if ("0".equals(SanyoAgent) 
							|| "1".equals(isSpecialUser) 
							) { %>
							
					<logic:notEqual name="page" value="1">
						<logic:notEqual name="page" value="2">
							<ul class="closeRoot"><li><img src="images/arrow_right.gif" width="8" height="16" ><a name = "1" href="javascript:vfunOpenMenu('1')">各種変更</a></li></ul>
						</logic:notEqual>
					</logic:notEqual>
					
					<logic:equal name="page" value="1">
						<ul class="openRoot"><li><img src="images/arrow_down.gif" width="8" height="16" ><a name="1" href="javascript:vfunCloseMenu('1')">各種変更</a></li></ul>
					</logic:equal>
					<logic:equal name="page" value="2">
						<ul class="openRoot"><li><img src="images/arrow_down.gif" width="8" height="16" ><a name="1" href="javascript:vfunCloseMenu('1')">各種変更</a></li></ul>
					</logic:equal>
					
					<%} else { %>
					<ul class="closeRoot"><li><img src="images/arrow_right.gif" width="8" height="16" ><a name = "1" href="javascript:alert('この機能はご利用頂けません')" >各種変更</a></li></ul>
					<%} %>
					</span>
					
					
					
					
					
					<span id="a1">  
					<logic:equal name="page" value="1">
						<ul class="closeSubMenu"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="javascript:vfunOpenMenu('2')">ご担当者</a></li></ul>
					</logic:equal>
					<logic:equal name="page" value="2">
						<ul class="openSubMenu"><li><img src="images/arrow_down.gif" width="8" height="16" ><a href="javascript:vfunCloseMenu('2')">ご担当者</a></li></ul>
					</logic:equal>
					</span>
					
					<span id="a11"> 
						<logic:equal name="page" value="2">
							<logic:notEqual name="currentPage" value="A014SEL">
								<ul class="subMenu2"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="A014.do?mode=SEL&stateFlag=14&clickCount=1&ceType=0" >照　会</a></li></ul>
							</logic:notEqual>
							<logic:equal name="currentPage" value="A014SEL">
								<ul class="subMenu2"><li><img src="images/arrow_right.gif" width="8" height="16" >照　会</li></ul>
							</logic:equal>
						</logic:equal> 
					</span>
					<span id="a12">  
						<logic:equal name="page" value="2">
							<logic:notEqual name="currentPage" value="A014UPD">		
								<ul class="subMenu2"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="A014.do?mode=SEL2&stateFlag=13&linkFlag=33&ceType=1" >変　更</a></li></ul>
							</logic:notEqual>
							<logic:equal name="currentPage" value="A014UPD">		
								<ul class="subMenu2"><li><img src="images/arrow_right.gif" width="8" height="16" >変　更</li></ul>
							</logic:equal>
						</logic:equal>
					</span>
					<span id="a13">
						<logic:equal name="page" value="2">
							<logic:notEqual name="currentPage" value="A017">
								<ul class="subMenu2"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="A017.do?mode=FRI&ceType=2" >追　加</a></li></ul>
							</logic:notEqual>
								<logic:equal name="currentPage" value="A017">
								<ul class="subMenu2"><li><img src="images/arrow_right.gif" width="8" height="16" >追　加</li></ul>
							</logic:equal>
						</logic:equal>  
					</span>
					<span id="a14">
						<logic:equal name="page" value="2">
							<logic:notEqual name="currentPage" value="A014DEL">	
								<ul class="subMenu2"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="A014.do?mode=SEL3&stateFlag=12&linkFlag=22&ceType=3" >削　除</a></li></ul>
							</logic:notEqual>
							<logic:equal name="currentPage" value="A014DEL">	
								<ul class="subMenu2"><li><img src="images/arrow_right.gif" width="8" height="16" >削　除</li></ul>
							</logic:equal>
						</logic:equal>  
					</span>
					<span id="a15">  
						<logic:equal name="page" value="2">
							<logic:notEqual name="currentPage" value="A014INI">	
								<ul class="subMenu2"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="A014.do?mode=SEL4&stateFlag=15&linkFlag=44&ceType=4" >パスワード初期化</a></li></ul>
							</logic:notEqual>
							<logic:equal name="currentPage" value="A014INI">	
								<ul class="subMenu2"><li><img src="images/arrow_right.gif" width="8" height="16" >パスワード初期化</li></ul>
							</logic:equal>
						</logic:equal>
					</span>
		
					<span id="a2"> 
					
						<logic:equal name="page" value="1">
							<logic:notEqual name="currentPage" value="A023">		
								<ul class="closeSubMenu"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="A023.do?mode=SEL&ceType=5" >パスワード</a></li></ul>
							</logic:notEqual>
							<logic:equal name="currentPage" value="A023">		
								<ul class="closeSubMenu"><li><img src="images/arrow_right.gif" width="8" height="16" >パスワード</li></ul>
							</logic:equal>
						</logic:equal>
						<logic:equal name="page" value="2">
							<logic:notEqual name="currentPage" value="A023">		
								<ul class="closeSubMenu"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="A023.do?mode=SEL&ceType=5" >パスワード</a></li></ul>
							</logic:notEqual>
							<logic:equal name="currentPage" value="A023">		
								<ul class="closeSubMenu"><li><img src="images/arrow_right.gif" width="8" height="16" >パスワード</li></ul>
							</logic:equal>
						</logic:equal> 
					
					</span>
					<span id="a3"> 
					
						<logic:equal name="page" value="1">
							<logic:notEqual name="currentPage" value="A024">
								<ul class="closeSubMenu"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="A024.do?mode=SEL&ceType=6" >メールアドレス変更</a></li></ul>
							</logic:notEqual>
							<logic:equal name="currentPage" value="A024">
								<ul class="closeSubMenu"><li><img src="images/arrow_right.gif" width="8" height="16" >メールアドレス変更</li></ul>
							</logic:equal>
						</logic:equal>
						<logic:equal name="page" value="2">
							<logic:notEqual name="currentPage" value="A024">
								<ul class="closeSubMenu"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="A024.do?mode=SEL&ceType=6" >メールアドレス変更</a></li></ul>
							</logic:notEqual>
							<logic:equal name="currentPage" value="A024">
								<ul class="closeSubMenu"><li><img src="images/arrow_right.gif" width="8" height="16" >メールアドレス変更</li></ul>
							</logic:equal>
						</logic:equal> 
						
					</span>
							
					<logic:notEqual name="currentPage" value="A025">
						<ul class="closeRoot"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="javascript:openWIn('inquiry')">お問い合わせ窓口</a></li></ul>
					</logic:notEqual>
					<logic:equal name="currentPage" value="A025">
						<ul class="openRoot"><li><img src="images/arrow_down.gif" width="8" height="16" >お問い合わせ窓口</li></ul>
					</logic:equal>
					
					<%if ("1".equals(web) && "1".equals(CanUseWebMousikomi)) { %>										
					<logic:notEqual name="page" value="A026">
						<ul class="closeRoot"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="javascript:openWIn('web');">WEB申込</a></li></ul>
					</logic:notEqual>
					<logic:equal name="page" value="A026">
						<ul class="openRoot"><li><img src="images/arrow_down.gif" width="8" height="16" >WEB申込</li></ul>
					</logic:equal>
					<%} %>
					<!-- ADD BY WANGZHEN FOR 電話申込（メニュー） START -->
					<%if ("1".equals(CanUseTELMousikomi)) { %>					
					<logic:notEqual name="page" value="A026">
						<ul class="closeRoot"><li><img src="images/arrow_right.gif" width="8" height="16" ><a href="javascript:openWIn('tel');">申込み入力</a></li></ul>
					</logic:notEqual>
					<logic:equal name="page" value="A026">
						<ul class="openRoot"><li><img src="images/arrow_down.gif" width="8" height="16" >申込み入力</li></ul>
					</logic:equal>
					<%} %>
					<!-- ADD BY WANGZHEN FOR 電話申込（メニュー） END -->
				<%} %>
				 <ul class="closeRoot"><li>&nbsp;</li></ul>
				 <ul class="closeRoot"><li><img src="images/arrow_down.gif" width="8" height="16" ><a href="javascript:logout()" >ログアウト</a></li></ul>
				</div>
			</td>
		</tr>
		<tr>
			<td width="5%" >		
			</td>
			<td colspan="2">
				
			<a href="<%=SystemConstant.PRIVACY_INFROMATION_URL%>" style="font-size:12px" target="new">個人情報保護方針</a>
				

				
			</td>
		</tr>
		<tr>
			<td width="5%" >		
			</td>
			<td colspan="2">	
			<A HREF="http://www.adobe.co.jp/products/acrobat/readstep2.html" target="_brank"><IMG SRC="images/getacro.gif" BORDER="0" HEIGHT="31" WIDTH="88"></A>	
		</tr>

		<tr>
			<td width="5%" >		
			</td>
			<td width="10%">	
				<img src="images/pdficonsmall.gif">
			</td>
			<td align="left" width="85%">
				<font face="ＭＳ Ｐゴシック, Osaka" size="-2" ><a href="pdfOutPut.do?fileDir=<%=SystemConstantMessage.getPropertyString("SECOND_DOC")%>&fileName=<%=SystemConstantMessage.getPropertyString("FILE_SECOND_MANUAL")%>" target="new">
				ＳＥＣＯＮＤ　ＰＬＵＳサービス<br>マニュアルダウンロード</a></font>
			</td>
			
		</tr>

	</table>
</form>
<script type="text/javascript">
<!--
function logout(){
	<% if ("1".equals(isUser)) { %>	
		window.location.href= "staffMember.do?mode=LOGOUT";
	<% } else { %>		
		window.location.href= "index.do?actType=logout";
 	<%} %>
}

function gohome(){
	<% if ("1".equals(isUser)) { %>	
		window.location.href= "gohomeview.do";
	<% } else { %>		
		window.location.href= "gohome.do";
 	<%} %>
}
//-->
</script>
