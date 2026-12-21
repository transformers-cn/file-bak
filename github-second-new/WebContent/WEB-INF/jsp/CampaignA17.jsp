<%@ page contentType="text/html;charset=Windows-31J"%>
<%@ page errorPage="/WEB-INF/jsp/GlobalError.jsp"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>

<!DOCTYPE html>
<html lang="ja">
<head>
	<meta charset="Windows-31J" http-equiv="X-UA-Compatible" content="IE=EmulateIE8">
	<title>SECOND PLUS導入キャンペーン</title>
	<link rel="stylesheet" href="css/base.structure.css">
	<link rel="stylesheet" href="css/base.component.css">
	<link rel="stylesheet" href="css/mod_parts.css">
	<link rel="stylesheet" href="css/system.css">
	<script src="js/tracking.js"></script>
	<script src="js/jquery-1.7.2.min.js"></script>
	<%
		String htmlBody = "";
		if(null != request.getAttribute("htmlBody")){
			htmlBody = (String)request.getAttribute("htmlBody");
		}
		String btnShowFlg = "";
		if(null != request.getAttribute("btnShowFlg")){
			btnShowFlg = (String)request.getAttribute("btnShowFlg");
		}
	 %>
	<script type="text/javascript">
		$(function(){
 			var btnShowFlg = <%=btnShowFlg%>;
			if( "" != btnShowFlg && "0" != btnShowFlg){
				$("#A17btn_submit").hide();
				$("#A17btn_disable").show();
			} else {
				$("#A17btn_submit").show();
				$("#A17btn_disable").hide();
			}
		});
	</script>
</head>
<body style="background: #FFF;">
	<html:form action="/CampaignA16.do">
		<input type="hidden" name="SearchKey" value="<%=(String)request.getAttribute("SearchKey")%>" class="SearchKey"/>
		<input type="hidden" name="Forward" value="<%=(String)request.getAttribute("Forward")%>" class="Forward"/>
		<%=htmlBody %>
	</html:form>
</body>
</html>
