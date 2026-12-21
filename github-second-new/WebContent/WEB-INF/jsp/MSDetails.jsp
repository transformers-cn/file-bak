<!-- Classification: GE Confidential -->
<?xml version="1.0" encoding="Windows-31J"?>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd"> 
<%@ page contentType="text/html; charset=Windows-31J" %>
<%@ page import = "jp.co.gesc.base.constant.SystemConstant" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ page import="jp.co.gesc.base.util.DateUtil" %>
<%@ page import="jp.co.gesc.base.util.NumberUtil" %>
<% 
java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat("yyyy/MM/dd"); 
java.util.Date currentTime = new java.util.Date(); 
String stime=formatter.format(currentTime);
%>

<html>
	<head>
		<title><%=SystemConstant.COMPANY_NAME%>　携帯照会詳細画面</title>
		<meta http-equiv="Content-Type" content="text/html; charset=Windows-31J" />
		<script src="js/tracking.js"></script>
	</head>
	<body bgcolor="#FFFFFF" text="#000000">

		<center>携帯照会詳細画面</center>
			<hr color="#0000FF" />
			<logic:iterate id="item" name="detailsList">
				<bean:define id="shimeicd" name="item" property="ankShimeicd" type="String" />
				<bean:define id="sosinymd" name="item" property="ankSosinymd" type="String" />
				<bean:define id="sosinhms" name="item" property="ankSosinhms" type="String" />
				<bean:define id="kingaku" name="item" property="ankKingaku" type="String" />
				<bean:define id="strtelno" name="item" property="ankStrtelno" type="String" />
				<bean:define id="mosymd" name="item" property="ankMosymd" type="String" />
				<font color="#0000FF"><%=DateUtil.getYMD(sosinymd) %>&nbsp;&nbsp;&nbsp;&nbsp;<%=DateUtil.getTime(sosinhms) %></font><br/>
			<%if(stime.compareTo("2009/03/31")>0){%>
			判定結果：&nbsp;&nbsp;&nbsp;&nbsp;<font color="red"><bean:write name="item" property="knjYoshinjyo"/></font><br/>
			<%}else{%>
			<font color="#0000FF"><bean:write name="item" property="knjTsuchi"/></font>&nbsp;&nbsp;&nbsp;&nbsp;<font color="red"><bean:write name="item" property="knjYoshinjyo"/></font><br/>
			<%}%>
			整理番号：<font color="#0000FF"><bean:write name="item" property="disAnkSeirino"/></font><br/>
			FAX送信：<font color="#0000FF"><bean:write name="item" property="knjFaxsousinn"/></font><br/>
			取扱店：<font color="#0000FF"><bean:write name="item" property="ankStrcd"/><br/>
				<bean:write name="item" property="knjStrnm"/></font><br/>
			<a href="tel:<%=strtelno %>" style="text-decoration:none" ><%=strtelno%></a><br/>
			担当者：<font color="#0000FF"><bean:write name="item" property="knjStrtannm"/></font><br/>
			申込者：<font color="#0000FF"><bean:write name="item" property="ankMosnm"/></font><br/>
			申込日：<font color="#0000FF"><%=DateUtil.getYMD(mosymd) %></font><br/>
			取引種類：<font color="#0000FF"><bean:write name="item" property="knjTori_seido"/></font><br/>
			<font color="#0000FF">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<bean:write name="item" property="ankKaisu"/></font>回<br/>
			金額：<font color="#0000FF"><%=NumberUtil.formatNumber(kingaku,"###,###")%></font><br/>
			商品名：<font color="#0000FF"><bean:write name="item" property="knjSyouhinnm"/></font><br/>
			判定者：<font color="#0000FF"><bean:write name="item" property="knjHantennm"/></font><br/>
			保証人数：<font color="#0000FF"><bean:write name="item" property="ankHosyoninsu"/></font><br/>
			内容：<br/>
			&nbsp;<font color="#0000FF"><bean:write name="item" property="knjHancoment"/></font>
			<br/>
			ACD審査結果：<br/>
			<logic:notEmpty name="item" property="ankSemCommtACD1">
				<bean:write name="item" property="ankSemCommtACD1"/>
				<br/>
			</logic:notEmpty>		
			<logic:notEmpty name="item" property="ankSemCommtACD2">
				<bean:write name="item" property="ankSemCommtACD2"/>
				<br/>
			</logic:notEmpty>		
			<logic:notEmpty name="item" property="ankSemCommtACD3">
				<bean:write name="item" property="ankSemCommtACD3"/>
				<br/>
			</logic:notEmpty>		
			<logic:notEmpty name="item" property="ankSemCommtACD4">
				<bean:write name="item" property="ankSemCommtACD4"/>
				<br/>
			</logic:notEmpty>		
			<logic:notEmpty name="item" property="ankSemCommtACD5">
				<bean:write name="item" property="ankSemCommtACD5"/>
				<br/>
			</logic:notEmpty>		
			<logic:notEmpty name="item" property="ankSemCommtACD6">
				<bean:write name="item" property="ankSemCommtACD6"/>
				<br/>
			</logic:notEmpty>		
			<logic:notEmpty name="item" property="ankSemCommtACD7">
				<bean:write name="item" property="ankSemCommtACD7"/>
				<br/>
			</logic:notEmpty>		
			<logic:notEmpty name="item" property="ankSemCommtACD8">
				<bean:write name="item" property="ankSemCommtACD8"/>
				<br/>
			</logic:notEmpty>		
			<logic:notEmpty name="item" property="ankSemCommtACD9">
				<bean:write name="item" property="ankSemCommtACD9"/>
				<br/>
			</logic:notEmpty>		
			<logic:notEmpty name="item" property="ankSemCommtACD10">
				<bean:write name="item" property="ankSemCommtACD10"/>
				<br/>
			</logic:notEmpty>		
			<logic:notEmpty name="item" property="ankSemCommtACD11">
				<bean:write name="item" property="ankSemCommtACD11"/>
				<br/>
			</logic:notEmpty>		
			<logic:notEmpty name="item" property="ankSemCommtACD12">
				<bean:write name="item" property="ankSemCommtACD12"/>
				<br/>
			</logic:notEmpty>		
			<logic:notEmpty name="item" property="ankSemCommtACD13">
				<bean:write name="item" property="ankSemCommtACD13"/>
				<br/>
			</logic:notEmpty>		
			<logic:notEmpty name="item" property="ankSemCommtACD14">
				<bean:write name="item" property="ankSemCommtACD14"/>
				<br/>
			</logic:notEmpty>	
			<logic:notEmpty name="item" property="ankSemCommtACD15">
				<bean:write name="item" property="ankSemCommtACD15"/>
				<br/>
			</logic:notEmpty>
			<center>
				<html:form action="/m/msDetListSelect.do" method="post" >
					<html:hidden property="sosinymd" value="<%=sosinymd%>"/>
					<html:hidden property="shimeicd" value="<%=shimeicd%>"/>
					<html:submit>明細選択</html:submit>
				</html:form>
				<br/>
				<html:form action="/m/msRefListSelect.do" method="post" >

						<html:hidden property="shimeicd" value="<%=shimeicd%>"/>
						<html:submit>照会日選択</html:submit>
				</html:form>

				<br/>
				<html:form action="/m/msLogin.do?mode=INI" method="post" >
					<html:submit>ログアウト</html:submit>
				</html:form>
				<br/>
			</center>
			</logic:iterate>
			<br/>
			<hr color="#0000FF" />
			<center><%=SystemConstant.COMPANY_NAME%></center>

	</body>
</html>
