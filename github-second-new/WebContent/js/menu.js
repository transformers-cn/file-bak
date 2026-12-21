function openWIn(flag)
{
	//WEB申込
	if (flag == "web") {
	// MOD BY WANGZHEN FOR 電話申込（メニュー） START
		document.forms[0].action = "A026.do?mode=INI&a026vo01.ankUkehou=<%=SystemConstant.ANKUKEHOU_WEB%>";
		//電話申込
	}else if (flag == "tel") {
		document.forms[0].action = "A026.do?mode=INI&a026vo01.ankUkehou=<%=SystemConstant.ANKUKEHOU_TEL%>";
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
	//Add by sunjiayang for 営業支援画面 2013/12/16 Start
	//営業支援画面
	}else if(flag == "assist") {
		document.forms[0].action = "assist.do";
	}
	//Add by sunjiayang for 営業支援画面 2013/12/16 End
	document.forms[0].submit();
}