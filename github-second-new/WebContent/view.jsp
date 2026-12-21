<%
/**
*
* File Name: staffs.jsp (社員ログイン)
*　　　　 
* Created: 2008/7/15
* Original Author: Will(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2008/10/30 04:37:17 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15			Will		新規作成
*	2.0		2015/01/06			SunJiaYang	ITO案件管理画面→SECONDの契約書出力画面遷移
**/
%>
<%@ page language="java" contentType="text/html; charset=Windows-31J"
    pageEncoding="Windows-31J"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=Windows-31J">
<title></title>
<script src="js/tracking.js"></script>
</head>
<!-- Add By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 Start --> 
<%
	String itoStoreCode = request.getParameter("StoreCode");
	String ankseirino = request.getParameter("ankseirino");
	String mode = request.getParameter("ITOclick");
	
	String url = "";
	if(mode!=null){
		url = "staffMember.do?mode="+mode+"&ankseirino="+ankseirino+"&StoreCode="+itoStoreCode;
	} else {
		url = "staffMember.do";
	}
%>
<!-- Add By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 End --> 
<body>
<!-- Mod By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 --> 
<jsp:forward page="<%=url %>" />
</body>
</html>