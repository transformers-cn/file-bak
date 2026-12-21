
<%
	 /**
	 *
	 * File Name: A014.jsp (担当者照会画面)
	 *　　　　 
	 * Created: 2008/7/8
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
	 *	1.0		2008/7/8		Sun Yao		新規作成
	 *	2.0		2011/07/29		HUDONG		SBK[0008200019]親ストアIDの画面利用権限対応
	 *	3.0		2013/02/26		SUNJIAYANG	子取扱店照会メンテナンス画面の修正
	 *  4.0     2013/12/21      LIQIANG     SECOND利用区分変更
	 *  5.0     2014/02/25      SUNJIAYANG	S0130038 担当者照会画面に営業支援を追加する
	 *  6.0     2014/06/26      Jiangmq		GEA3 No.13 アカウント関連のタイトル名修正
	 **/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>

<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- <title>窓口担当者アカウント管理 | SMFLキャピタル SECOND PLUS</title> -->
<title>窓口担当者アカウント管理 | 三井住友ファイナンス＆リース SECOND PLUS</title>
<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->

<link rel="stylesheet" href="css/base.structure.css">
<link rel="stylesheet" href="css/base.component.css">
<link rel="stylesheet" href="css/mod_parts.css">


<!--[if IE]>
<link rel="stylesheet" href="css/ie.css">
<![endif]-->

<script src="js/tracking.js"></script>
<script src="js/jquery-1.7.2.min.js"></script>
<script src="js/jquery.ah-placeholder.js"></script>
<script src="js/ui.js"></script>
<script src="js/A014_validation.js"></script>
<SCRIPT language="JavaScript" src="js/CommonFunction.js"></SCRIPT>

<!--[if lt IE 9]>
<script src="js/html5.js"></script>
<![endif]-->
<script type="text/javascript">
	function ajaxLoader(key,ankuserId){
		$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
		$('#loading-wrapper').height($("body").height());
		
		if (key == "upd") {
			setContents(ankuserId);
		} else if (key == "add"){
			document.forms["A014Form"].action = "A017.do";
			document.forms["A014Form"].elements["mode"].value = "FRI";
			document.forms["A014Form"].submit();
		}
	}
	
	jQuery(function($) {
		$("#userId").attr('placeholder', '3桁の半角数字で入力してください');
	});
	
	function setContents(ankuserId){
		document.forms["A014Form"].action = "A016.do";
		document.forms["A014Form"].elements["mode"].value = "SEL";
		document.forms["A014Form"].elements["userID"].value = ankuserId;
		document.forms["A014Form"].elements["flagCheckStr"].value = "13";
		document.forms["A014Form"].submit();
	}
</script>

	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->
	
</head>

<body id="gesecond-add-info">
	<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
	<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
	<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
	<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
	<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
	<!-- google アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->

<% 
String isHontenAgent = "";
if (request.getSession().getAttribute("isHontenAgent") != null) {
	isHontenAgent = (String)request.getSession().getAttribute("isHontenAgent");
}
String SecondRKbn = "";
if (request.getSession().getAttribute("SecondRKbn") != null) {
	SecondRKbn = (String)request.getSession().getAttribute("SecondRKbn");
}
// Add by sunjiayang for S0130038 担当者照会画面に営業支援を追加する 2014/02/25 Start
String SanyoAgent = "";
if (request.getSession().getAttribute("SanyoAgent") != null) {
	SanyoAgent = (String)request.getSession().getAttribute("SanyoAgent");
}
// 営業支援表示用フラグ(1：ＷＥＢ申込利用、申込内容一覧照会、契約内容一覧照会も表示できる場合)
String  ankCanSalesSupport = "";
// Add by sunjiayang for S0130038 担当者照会画面に営業支援を追加する 2014/02/25 End

String ankAcars = "";
if (request.getSession().getAttribute("ankAcars") != null) {
	ankAcars = (String)request.getSession().getAttribute("ankAcars");
}
%>
<html:form styleClass="gesecond-form" action="/A014.do" >
<html:hidden property="mode"/>
<bean:define id="SearchCommonForm" name="A014Form" />
<bean:define id="StoreCode" name="StoreCode" scope="session" type="String" />
<html:hidden name="SearchCommonForm" property="userID"/>
<html:hidden name="SearchCommonForm" property="flagCheckStr"/>
<jsp:include page="IncludeHeaderNew.jsp"></jsp:include>


<!-- [[[ GESECOND-MAIN-AREA ]]] -->
<div id="gesecond-main-area" class="gesecond-structure">
<div class="gesecond-structure-content">
<div id="gesecond-main-area-header"><header
	id="gesecond-heading-lvl01">
<h1><img src="images/addshow_ttl.png" alt="窓口担当者アカウント管理"></h1>
</header> <!-- / #gesecond-main-area-header --></div>

<logic:notEmpty name="errors">
	<div class="gesecond-ui-corner-left">
	<logic:iterate id="error" name="errors">
		<FONT color="#0000FF" style="font-size: 87.5%;line-height:1.5;">&nbsp;<bean:write name="error"/></FONT><br/>
	</logic:iterate>
	</div>
</logic:notEmpty>

<logic:notEmpty name="err">
	<div class="gesecond-ui-corner-left">
		<p class="gesecond-error" style="font-size:87.5%;line-height:1.5;">&nbsp;<bean:write name="err"/></p>
	</div>
</logic:notEmpty>


<div class="gesecond-basic-panel-A02">
<div class="gesecond-basic-panel-A02-content">
<div class="gesecond-basic-panel-A02-content-inner">

<div class="gesecond-action-block-A01 gesecond-search-block-A01">

<ul class="gesecond-form-data-list-A01">
	<li>
	<dl class="gesecond-form-definition-A01">
		<dd class="gesecond-form-data-contents">
			<span class="gesecond-form-data"><%=StoreCode%></span>
			<html:text styleClass="validate chknumonly3 gesecond-text gesecond-input-243" maxlength="3"  styleId="userId" name="SearchCommonForm" property="a014vo.userIdText" onblur="javascript:this.value = DoubleByteToByte(this.value);onblurSmallKana(this);"/>
		</dd>
		<dd class="gesecond-form-data-contents">
			<span class="gesecond-form-data"></span>
			<input class="gesecond-button-type-a14 formValidate googleEventBtn" type="button" value="検索" >
		</dd>
		<%if("0".equals(SanyoAgent) && "1".equals(ankAcars)) { %>
		<%} else { %>
		<dd class="gesecond-form-data-contents">
			<span class="gesecond-form-data"></span>
			<logic:notEqual name="ankAcars" value="1">
				<input class="gesecond-button-type-a14 googleEventBtn" type="button" value="新しいア力ウントを追加する" onclick="ajaxLoader('add','');">
			</logic:notEqual>
		</dd>
		<%} %>
	</dl>
	</li>
</ul>


<!-- / .gesecond-search-block-A01 --></div>

<!-- / .gesecond-basic-panel-A02-content-inner --></div>
<!-- / .gesecond-basic-panel-A02-content --></div>
<!-- / .gesecond-basic-panel-A02 --></div>

<bean:define id="searchTask" type="java.lang.String" value="/A014.do" />
<bean:define id="pageNum" name="SearchCommonForm" property="page" type="String" />
<logic:present name="SearchCommonForm" property="mode">
<logic:notEqual name="SearchCommonForm" property="itemsCount" value="0">
<bean:define id="minPageNum" name="SearchCommonForm" property="minPageNum" type="String" />
<bean:define id="maxPageNum" name="SearchCommonForm" property="maxPageNum" type="String" />
<bean:define name="SearchCommonForm" property="pageCountNum" id="pageCountNum"/>
<bean:define name="SearchCommonForm" property="userIdText" id="userIdText"/>


<div class="gesecond-search-result-nav-area-A01">
<div class="gesecond-pagination-aera">
<%@ include file="IncludeSearchHeader.jspf"%>
<!-- / .gesecond-pagination --></div>
<!-- / .gesecond-search-result-nav-area-A01 --></div>
	
<logic:iterate id="item" name="SearchCommonForm" property="pageList.pageList" indexId="indexNum">
	<logic:present name="item">
	<div class="gesecond-basic-panel-A01">
	<div class="gesecond-basic-panel-A01-content">
	<div class="gesecond-basic-panel-A01-content-inner">
	<ul class="gesecond-form-data-list-A01" style="width:365px;">
		<li>
		<dl class="gesecond-form-definition-A01">
			<dt class="gesecond-form-data-title">ユーザーID</dt>
			
		
          <logic:equal name="pageCountNum" value="1">		
           		
	      		<logic:equal name="indexNum" value="0">
	      			<logic:equal name="userIdText" value="000">
	      				<dd class="gesecond-form-data-contents" style="width:228px;">
						<span class="gesecond-form-data"><bean:write name="item" property="ankuserId" /></span>
						</dd>
	      			</logic:equal>
	      			<logic:notEqual name="userIdText" value="000">
	      				<dd class="gesecond-form-data-contents" style="width:100px;"><span
						class="gesecond-button-wrapper"><input
						class="gesecond-button-type-a14 googleEventBtn" type="button"
						value="<bean:write name="item"
						property="ankuserId" />を変更・削除" onclick="ajaxLoader('upd','<bean:write name="item" property="ankuserId"/>');"></span>
						</dd>
	      			</logic:notEqual>
	         	</logic:equal>
	         	
	           <logic:notEqual name="indexNum" value="0">
		        <dd class="gesecond-form-data-contents" style="width:100px;"><span
					class="gesecond-button-wrapper"><input
					class="gesecond-button-type-a14 googleEventBtn" type="button"
					value="<bean:write name="item"
					property="ankuserId" />を変更・削除" onclick="ajaxLoader('upd','<bean:write name="item" property="ankuserId"/>');"></span>
				</dd>
	           </logic:notEqual>
	           
          </logic:equal> 
          
          	
          <logic:notEqual name="pageCountNum" value="1">
	       		<dd class="gesecond-form-data-contents" style="width:100px;"><span
				class="gesecond-button-wrapper"><input
				class="gesecond-button-type-a14 googleEventBtn" type="button"
				value="<bean:write name="item"
				property="ankuserId" />を変更・削除" onclick="ajaxLoader('upd','<bean:write name="item" property="ankuserId"/>');"></span>
				</dd>
          </logic:notEqual>

			
		</dl>
		</li>
		<li>
		<dl class="gesecond-form-definition-A01">
			<dt class="gesecond-form-data-title">アカウント名</dt>
			<dd class="gesecond-form-data-contents" style="width:228px;"><span
				class="gesecond-form-data"><bean:write name="item"
				property="knjuserName" /></span></dd>
		</dl>
		</li>
		<li class="gesecond-with-dotted-border-bottom">
		<dl class="gesecond-form-definition-A01">
			<dt class="gesecond-form-data-title">メールアドレス1</dt>
			<dd class="gesecond-form-data-contents" style="width:228px;"><span
				class="gesecond-form-data"><bean:write name="item"
				property="ankEmail" /></span></dd>
		</dl>
		</li>
		<li class="gesecond-with-dotted-border-bottom">
		<dl class="gesecond-form-definition-A01">
			<dt class="gesecond-form-data-title">メールアドレス2</dt>
			<dd class="gesecond-form-data-contents" style="width:228px;"><span
				class="gesecond-form-data"><bean:write name="item"
				property="ankEmailExtrA" /></span></dd>
		</dl>
		</li>


		<!-- /gesecond-form-data-list-A01 -->
	</ul>
<!-- MOD BY LIQIANG 20131221 FOR SECOND利用区分変更 -->
<%if("1".equals(isHontenAgent) && ("2".equals(SecondRKbn) || "3".equals(SecondRKbn) || "4".equals(SecondRKbn) || "5".equals(SecondRKbn) || "6".equals(SecondRKbn))) { %>
	<div class="gesecond-add-info-check-area2" style="width:540px;">
	<h2>利用権限</h2>

	<ul class="gesecond-add-info-check-list2">
		<logic:equal name="SecondRKbn" value="2">
			<logic:equal name="item" property="ankCanUseWebmousikom" value="1">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelEntry authorityCheck iconed"><span class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:equal>
			<logic:notEqual name="item" property="ankCanUseWebmousikom" value="1">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelEntry authorityCheck"><span class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:notEqual>	
		</logic:equal>
		<logic:equal name="SecondRKbn" value="3">
			<logic:equal name="item" property="ankCanUseWebmousikom" value="1">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelEntry authorityCheck iconed"><span class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:equal>
			<logic:notEqual name="item" property="ankCanUseWebmousikom" value="1">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelEntry authorityCheck"><span class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:notEqual>	
		</logic:equal>
		<!-- MOD BY LIQIANG 20131221 FOR SECOND利用区分変更 START -->
		<logic:equal name="SecondRKbn" value="4">
			<logic:equal name="item" property="ankCanUseWebmousikom" value="1">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelEntry authorityCheck iconed"><span class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:equal>
			<logic:notEqual name="item" property="ankCanUseWebmousikom" value="1">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelEntry authorityCheck"><span class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:notEqual>	
		</logic:equal>
		<logic:equal name="SecondRKbn" value="5">
			<logic:equal name="item" property="ankCanUseWebmousikom" value="1">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelEntry authorityCheck iconed"><span class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:equal>
			<logic:notEqual name="item" property="ankCanUseWebmousikom" value="1">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelEntry authorityCheck"><span class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:notEqual>	
		</logic:equal>
		<logic:equal name="SecondRKbn" value="6">
			<logic:equal name="item" property="ankCanUseWebmousikom" value="1">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelEntry authorityCheck iconed"><span class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:equal>
			<logic:notEqual name="item" property="ankCanUseWebmousikom" value="1">
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelEntry authorityCheck"><span class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:notEqual>	
		</logic:equal>
		<!-- MOD BY LIQIANG 20131221 FOR SECOND利用区分変更 END -->
		<logic:equal name="item" property="ankCanUseMousikomisy" value='1'>
			<li class="gesecond-add-info-check-list2-00">
			<div class="labelContract authorityCheck iconed"><span class="gesecond-outer">申込照会</span></div>
			</li>
		</logic:equal>
		<logic:notEqual name="item" property="ankCanUseMousikomisy" value='1'>
			<li class="gesecond-add-info-check-list2-00">
			<div class="labelContract authorityCheck"><span class="gesecond-outer">申込照会</span></div>
			</li>
		</logic:notEqual>

		<logic:equal name="item" property="ankCanUseShiharaisyo" value="1">
			<li class="gesecond-add-info-check-list2-00">
			<div class="labelWatch authorityCheck iconed"><span class="gesecond-outer">契約照会</span></div>
			</li>
		</logic:equal>
		<logic:notEqual name="item" property="ankCanUseShiharaisyo" value="1">
			<li class="gesecond-add-info-check-list2-00">
			<div class="labelWatch authorityCheck"><span class="gesecond-outer">契約照会</span></div>
			</li>
		</logic:notEqual>
		<logic:equal name="item" property="ankCanUsePaymentPlan" value="1">
			<li class="gesecond-add-info-check-list2-00">
			<div class="labelMoney authorityCheck iconed"><span class="gesecond-outer">入金予定実績照会</span></div>
			</li>
		</logic:equal>
		<logic:notEqual name="item" property="ankCanUsePaymentPlan" value="1">
			<li class="gesecond-add-info-check-list2-00">
			<div class="labelMoney authorityCheck"><span class="gesecond-outer">入金予定実績照会</span></div>
			</li>
		</logic:notEqual>
		<logic:equal name="item" property="ankCanUseToriadukai" value="1">
			<li class="gesecond-add-info-check-list2-00">
			<div class="labelShop authorityCheck iconed"><span class="gesecond-outer">子取扱店照会</span></div>
			</li>
		</logic:equal>
		<logic:notEqual name="item" property="ankCanUseToriadukai" value="1">
			<li class="gesecond-add-info-check-list2-00">
			<div class="labelShop authorityCheck"><span class="gesecond-outer">子取扱店照会</span></div>
			</li>
		</logic:notEqual>
		<!-- Add by sunjiayang for S0130038 担当者照会画面に営業支援を追加する 2014/02/25 Start -->
		<%ankCanSalesSupport = "0"; %>
		<logic:equal name="item" property="ankCanUseWebmousikom" value="1">
		<logic:equal name="item" property="ankCanUseMousikomisy" value="1">
		<logic:equal name="item" property="ankCanUseShiharaisyo" value="1">
		<%ankCanSalesSupport = "1"; %>
		</logic:equal></logic:equal></logic:equal>
		<%if ("3".equals(SecondRKbn) || "4".equals(SecondRKbn) || "5".equals(SecondRKbn) || "6".equals(SecondRKbn)) { %>
			<%if ("1".equals(ankCanSalesSupport)) { %>
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelSales authorityCheck iconed"><span class="gesecond-outer">営業支援</span></div>
				</li>
			<% } else { %>
				<li class="gesecond-add-info-check-list2-00">
				<div class="labelSales authorityCheck"><span class="gesecond-outer">営業支援</span></div>
				</li>
			<% } %>
		<% } %>
		<!-- Add by sunjiayang for S0130038 担当者照会画面に営業支援を追加する 2014/02/25 End -->
	</ul>
	</div>


	
<% } else { %>
	<div class="gesecond-add-info-check-area" style="width:540px;">
	<h2>利用権限</h2>

	<ul class="gesecond-add-info-check-list" style="width:550px;">
		<logic:equal name="SecondRKbn" value="2">
			<logic:equal name="item" property="ankCanUseWebmousikom" value="1">
				<li class="gesecond-add-info-check-list-01">
				<div class="labelEntry authorityCheck iconed"><span class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:equal>
			<logic:notEqual name="item" property="ankCanUseWebmousikom" value="1">
				<li class="gesecond-add-info-check-list-01">
				<div class="labelEntry authorityCheck"><span class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:notEqual>	
		</logic:equal>
		<logic:equal name="SecondRKbn" value="3">
			<logic:equal name="item" property="ankCanUseWebmousikom" value="1">
				<li class="gesecond-add-info-check-list-01">
				<div class="labelEntry authorityCheck iconed"><span class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:equal>
			<logic:notEqual name="item" property="ankCanUseWebmousikom" value="1">
				<li class="gesecond-add-info-check-list-01">
				<div class="labelEntry authorityCheck"><span class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:notEqual>	
		</logic:equal>
		<!-- MOD BY LIQIANG 20131221 FOR SECOND利用区分変更 START -->
        <logic:equal name="SecondRKbn" value="4">
			<logic:equal name="item" property="ankCanUseWebmousikom" value="1">
				<li class="gesecond-add-info-check-list-01">
				<div class="labelEntry authorityCheck iconed"><span class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:equal>
			<logic:notEqual name="item" property="ankCanUseWebmousikom" value="1">
				<li class="gesecond-add-info-check-list-01">
				<div class="labelEntry authorityCheck"><span class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:notEqual>	
		</logic:equal>
		<logic:equal name="SecondRKbn" value="5">
			<logic:equal name="item" property="ankCanUseWebmousikom" value="1">
				<li class="gesecond-add-info-check-list-01">
				<div class="labelEntry authorityCheck iconed"><span class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:equal>
			<logic:notEqual name="item" property="ankCanUseWebmousikom" value="1">
				<li class="gesecond-add-info-check-list-01">
				<div class="labelEntry authorityCheck"><span class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:notEqual>	
		</logic:equal>
		<logic:equal name="SecondRKbn" value="6">
			<logic:equal name="item" property="ankCanUseWebmousikom" value="1">
				<li class="gesecond-add-info-check-list-01">
				<div class="labelEntry authorityCheck iconed"><span class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:equal>
			<logic:notEqual name="item" property="ankCanUseWebmousikom" value="1">
				<li class="gesecond-add-info-check-list-01">
				<div class="labelEntry authorityCheck"><span class="gesecond-outer">審査申込</span></div>
				</li>
			</logic:notEqual>	
		</logic:equal>
		<!-- MOD BY LIQIANG 20131221 FOR SECOND利用区分変更 END -->
		<logic:equal name="item" property="ankCanUseMousikomisy" value='1'>
			<li class="gesecond-add-info-check-list-01">
			<div class="labelContract authorityCheck iconed"><span class="gesecond-outer">申込照会</span></div>
			</li>
		</logic:equal>
		<logic:notEqual name="item" property="ankCanUseMousikomisy" value='1'>
			<li class="gesecond-add-info-check-list-01">
			<div class="labelContract authorityCheck"><span class="gesecond-outer">申込照会</span></div>
			</li>
		</logic:notEqual>

		<logic:equal name="item" property="ankCanUseShiharaisyo" value="1">
			<li class="gesecond-add-info-check-list-01">
			<div class="labelWatch authorityCheck iconed"><span class="gesecond-outer">契約照会</span></div>
			</li>
		</logic:equal>
		<logic:notEqual name="item" property="ankCanUseShiharaisyo" value="1">
			<li class="gesecond-add-info-check-list-01">
			<div class="labelWatch authorityCheck"><span class="gesecond-outer">契約照会</span></div>
			</li>
		</logic:notEqual>

		<logic:equal name="item" property="ankCanUsePaymentPlan" value="1">
			<li class="gesecond-add-info-check-list-01">
			<div class="labelMoney authorityCheck iconed"><span class="gesecond-outer">入金予定実績照会</span></div>
			</li>
		</logic:equal>
		<logic:notEqual name="item" property="ankCanUsePaymentPlan" value="1">
			<li class="gesecond-add-info-check-list-01">
			<div class="labelMoney authorityCheck"><span class="gesecond-outer">入金予定実績照会</span></div>
			</li>
		</logic:notEqual>
		<logic:equal name="isHontenAgent" value="1">
			<logic:equal name="item" property="ankCanUseToriadukai" value="1">
				<li class="gesecond-add-info-check-list-01">
				<div class="labelShop authorityCheck iconed"><span class="gesecond-outer">子取扱店照会</span></div>
				</li>
			</logic:equal>
			<logic:notEqual name="item" property="ankCanUseToriadukai" value="1">
				<li class="gesecond-add-info-check-list-01">
				<div class="labelShop authorityCheck"><span class="gesecond-outer">子取扱店照会</span></div>
				</li>
			</logic:notEqual>
		</logic:equal>
		<!-- Add by sunjiayang for S0130038 担当者照会画面に営業支援を追加する 2014/02/25 Start -->
		<%ankCanSalesSupport = "0"; %>
		<logic:equal name="item" property="ankCanUseWebmousikom" value="1">
		<logic:equal name="item" property="ankCanUseMousikomisy" value="1">
		<logic:equal name="item" property="ankCanUseShiharaisyo" value="1">
		<%ankCanSalesSupport = "1"; %>
		</logic:equal></logic:equal></logic:equal>
		<%if ("3".equals(SecondRKbn) || "4".equals(SecondRKbn) || "5".equals(SecondRKbn) || "6".equals(SecondRKbn)) { %>
			<%if ("1".equals(ankCanSalesSupport)) { %>
				<li class="gesecond-add-info-check-list-01">
					<div class="labelSales authorityCheck iconed"><span class="gesecond-outer">営業支援</span></div>
				</li>
			<% } else { %>
				<li class="gesecond-add-info-check-list-01">
					<div class="labelSales authorityCheck"><span class="gesecond-outer">営業支援</span></div>
				</li>
			<% } %>
		<%} %>
		<!-- Add by sunjiayang for S0130038 担当者照会画面に営業支援を追加する 2014/02/25 End -->
	</ul>
	<!-- / .gesecond-add-info-check-area --></div>
<% } %>
	<!-- / .gesecond-basic-panel-A01-content-inner --></div>
	<!-- / .gesecond-basic-panel-A01-content --></div>
	<!-- / .gesecond-basic-panel-A01 --></div>


	
	</logic:present>
</logic:iterate>	
<div class="gesecond-search-result-nav-area-A01">
<div class="gesecond-pagination-aera">
<%@ include file="IncludeSearchFooter.jspf"%>
<!-- / .gesecond-pagination --></div>
<!-- / .gesecond-search-result-nav-area-A01 --></div>
	</logic:notEqual>
</logic:present>



 <!-- /gesecond-structure-content --></div>
<!-- / #gesecond-main-area .gesecond-structure --></div>
<!-- /[[[ NTTDATAJPN-MAIN-AREA ]]] -->

<noscript>
<p id="noscript">当サイトをご利用になるためには、JavaScript対応のブラウザが必要です。また、設定でJavaScriptを有効にする必要があります。</p>
</noscript>

<!-- [[[ GESECOND-FOOTER-AREA ]]] -->
<div class="gesecond-search-result-nav-area-C01">
<jsp:include page="IncludeFooterNew2.jsp"></jsp:include>
</div>
<!-- /[[[ GESECOND-FOOTER-AREA ]]] -->

</html:form>
</body>
</html>
