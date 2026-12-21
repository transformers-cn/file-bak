
<%
/**
*
* File Name: A014.jsp (ITOとUATテスト用審査結果検索)
*　　　　 
* Created: 2013/4/12
* Original Author: SunJiaYang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2013/4/12 06:10:54 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/4/11	SunJiaYang		新規作成
**/
%>
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ page
	import="jp.co.gesc.second.valueobject.ITOTestVO,jp.co.gesc.second.web.form.ITOTestForm"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="Windows-31J" http-equiv="X-UA-Compatible"
	content="IE=EmulateIE8">
<!-- 2018/10/16 mod by gaoyangyang for 社名変更 Start -->
<!-- <title>ITOとUATテスト用審査結果検索 | SMFLキャピタル SECOND PLUS</title> -->
<title>ITOとUATテスト用審査結果検索 | 三井住友ファイナンス＆リース SECOND PLUS</title>
<!-- 2018/10/16 mod by gaoyangyang for 社名変更 End -->

<link rel="stylesheet" href="css/base.structure.css">
<link rel="stylesheet" href="css/base.component.css">
<link rel="stylesheet" href="css/mod_parts.css">
<script src="js/tracking.js"></script>
<script src="js/jquery-1.7.2.min.js"></script>
<script src="js/jquery.ah-placeholder.js"></script>
<script src="js/ui.js"></script>
<script src="js/A004_validation.js"></script>
<script language="JavaScript" src="js/CommonFunction.js"></script>

	<!-- google analytics tool js-->
	<script src="js/Google_Analytics_GEA3.js"></script>
	<!-- google analytics tool js-->

</head>
<bean:define id="CommonForm" name="ITOTestForm" />

		<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->
		<input type=hidden id="GAstoreUserId" value="<%= (String) request.getSession().getAttribute("userId")%>">
		<input type=hidden id="GAssoUserId" value="<%= (String) request.getSession().getAttribute("CanUseWebSsoId")%>">
		<input type=hidden id="GAssostoreFlg" value="<%= (String) request.getSession().getAttribute("SanyoAgent")%>">
		<input type=hidden id="GAstoreId" value="<%= (String) request.getSession().getAttribute("StoreCode")%>"">
		<!-- グーグル アナリティクス　エベント　トラッキング　追加アイテム　20140318 -->

<body id="gesecond-add-info">
<jsp:include page="IncludeHeaderNew.jsp"></jsp:include>
<html:form styleClass="gesecond-form" action="/itotest.do" >
	<div id="gesecond-main-area" class="gesecond-structure"
		style="padding-top:15px;padding-left:0px;">
	<div class="gesecond-structure-content">
	<div class="gesecond-basic-panel-A02">
	<div class="gesecond-basic-panel-A02-content">
	<div class="gesecond-basic-panel-A02-content-inner">
	<div class="gesecond-action-block-A01 gesecond-search-block-A01">
	<ul class="gesecond-form-data-list-A01">
		<samll style="font-size:10px;">
		調査依頼管理№
		</samll>
		<html:text name="CommonForm" property="iraino"></html:text>
		<input type="button" value="検索" onclick="search();">
		<logic:notEmpty name="errors">
			<logic:iterate id="error" name="errors">
				<p class="gesecond-error"><bean:write name="error" /></p>
			</logic:iterate>
		</logic:notEmpty>
	</ul>
	</div>
	</div>
	</div>
	</div>
	</div>
	</div>
	<logic:iterate id="item" name="CommonForm" property="itotestvoList">
	<logic:present name="item">
	<logic:notEmpty name = "item" property = "sinsaseq">
	<div  style="padding-left:160px;">
		<font size=2><span><B>シーケンス（審査結果履歴No）（SINSASEQ）:</B><bean:write name = "item" property = "sinsaseq"/></sapn></font>
		<br>
		<font size=2><span><B>調査依頼管理№（IRAINO）:</B><bean:write name = "item" property = "iraino"/></sapn></font>
		<br>
		<font size=2><span><B>審査結果（KEKKA）:</B>
		<bean:write name = "item" property = "kekka"/></sapn></font>
		<br>
		<font size=2><span><B>審査結果コメント1（COMENT1）:</B>
		<bean:write name = "item" property = "coment1"/></sapn></font>
		<br>
		<font size=2><span><B>審査結果コメント2（COMENT2）:</B>
		<bean:write name = "item" property = "coment2"/></sapn></font>
		<br>
		<font size=2><span><B>審査結果コメント3（COMENT3）:</B>
		<bean:write name = "item" property = "coment3"/></sapn></font>
		<br>
		<font size=2><span><B>審査結果コメント4（COMENT4）:</B>
		<bean:write name = "item" property = "coment4"/></sapn></font>
		<br>
		<font size=2><span><B>審査結果コメント5（COMENT5）:</B>
		<bean:write name = "item" property = "coment5"/></sapn></font>
		<br>
		<font size=2><span><B>購入額（物件価格）（VENDAMT）:</B>
		<bean:write name = "item" property = "vendamt"/></sapn></font>
		<br>
		<font size=2><span><B>リース料（月額）（MONLAMT）:</B>
		<bean:write name = "item" property = "monlamt"/></sapn></font>
		<br>
		<font size=2><span><B>リース料率（MONLRATE）:</B>
		<bean:write name = "item" property = "monlrate"/></sapn></font>
		<br>
		<font size=2><span><B>計算指定区分（CALCKBN）:</B>
		<bean:write name = "item" property = "calckbn"/></sapn></font>
		<br>
		<font size=2><span><B>リース期間	（CONTMONS）:</B>
		<bean:write name = "item" property = "contmons"/></sapn></font>
		<br>
		<font size=2><span><B>有効期限（KIGEN）:</B>
		<bean:write name = "item" property = "kigen"/></sapn></font>
		<br>
		<font size=2><span><B>備考/メモ1（BIKOU1）:</B>
		<bean:write name = "item" property = "bikou1"/></sapn></font>
		<br>
		<font size=2><span><B>備考/メモ2（BIKOU2）:</B>
		<bean:write name = "item" property = "bikou2"/></sapn></font>
		<br>
		<font size=2><span><B>備考/メモ3（BIKOU3）:</B>
		<bean:write name = "item" property = "bikou3"/></sapn></font>
		<br>
		<font size=2><span><B>備考/メモ4（BIKOU4）:</B>
		<bean:write name = "item" property = "bikou4"/></sapn></font>
		<br>
		<font size=2><span><B>備考/メモ5（BIKOU5）:</B>
		<bean:write name = "item" property = "bikou5"/></sapn></font>
		<br>
		<font size=2><span><B>備考/メモ6（BIKOU6）:</B>
		<bean:write name = "item" property = "bikou6"/></sapn></font>
		<br>
		<font size=2><span><B>備考/メモ7（BIKOU7）:</B>
		<bean:write name = "item" property = "bikou7"/></sapn></font>
		<br>
		<font size=2><span><B>整理番号（SEIRINO）:</B>
		<bean:write name = "item" property = "seirino"/></sapn></font>
		<br>
		<font size=2><span><B>変更区分(1新規2変更)（HENKOUSN）:</B>
		<bean:write name = "item" property = "henkousn"/></sapn></font>
		<br>
		<font size=2><span><B>(リース会社)担当部署（TANBUSNM）:</B>
		<bean:write name = "item" property = "tanbusnm"/></sapn></font>
		<br>
		<font size=2><span><B>(リース会社)担当者名（TANNM）:</B>
		<bean:write name = "item" property = "tannm"/></sapn></font>
		<br>
		<font size=2><span><B>(リース会社）TEL（TANTEL）:</B>
		<bean:write name = "item" property = "tantel"/></sapn></font>
		<br>
		<font size=2><span><B>審査結果作成日付（CREATEDATE）:</B>
		<bean:write name = "item" property = "createdate"/></sapn></font>
		<br>
		<font size=2><span><B>審査結果作成時刻（CREATETIME）:</B>
		<bean:write name = "item" property = "createtime"/></sapn></font>
		<br>
		<font size=2><span><B>審査結果送信ステータス（SENDINFOSTATUS）:</B>
		<bean:write name = "item" property = "sendinfostatus"/></sapn></font>
		<br>
		<font size=2><span><B>審査結果送信日付（SENDINFODATE）:</B>
		<bean:write name = "item" property = "sendinfodate"/></sapn></font>
		<br>
		<font size=2><span><B>審査結果送信時刻（SENDINFOTIME）:</B>
		<bean:write name = "item" property = "sendinfotime"/></sapn></font>
		<br>
		<font size=2><span><B>審査結果受信ステータス（RECINFOSTATUS）:</B>
		<bean:write name = "item" property = "recinfostatus"/></sapn></font>
		<br>
		<font size=2><span><B>審査結果受信日付（RECINFODATE）:</B>
		<bean:write name = "item" property = "recinfodate"/></sapn></font>
		<br>
		<font size=2><span><B>審査結果受信時刻（RECINFOTIME）:</B>
		<bean:write name = "item" property = "recinfotime"/></sapn></font>
		<span><B>===============================================================</B>
		</sapn>
	</div>
	</logic:notEmpty>
	</logic:present>
	</logic:iterate>
</html:form>
<jsp:include page="IncludeFooterNew.jsp"></jsp:include>
</body>
</html>
<script language="javascript">
function search(){
	document.forms[0].action = "itosearchtest.do";
	document.forms[0].submit();
}
</script>