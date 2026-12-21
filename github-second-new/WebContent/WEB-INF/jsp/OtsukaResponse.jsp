<%
/**
*
* File Name: OtsukaResponse.jsp (大塚側へ受信結果を返信する)
*　　　　 
* Created: 2013/03/12
* Original Author: Pang DeYong(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/09/01 23:29:43 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.6 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/03/12		Pang DeYong		新規作成
**/
%> 
<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ page import="jp.co.gesc.base.constant.SystemConstantMessage;"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>  
<!DOCTYPE html>
	<html lang="ja">
	<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<title>大塚へSECOND PLUS受信結果返信</title>
	<script src="js/tracking.js"></script>
</head>
<body>
	<script type="text/javascript">
		<logic:notEmpty name="responseScript">
			<bean:write name="responseScript" filter="false" />
		</logic:notEmpty>
		window.close();
	</script>
	<table align="center">
		<tr>
			<td width="100%">大塚へSECOND PLUS受信結果返信中です
			</td>
		</tr>
	</table>
</body>
</html>