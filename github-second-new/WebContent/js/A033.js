//Classification: GE Confidential
/**
*
* File Name: A032.js (ＷＥＢ申込(申込情報変更完了)js)
*　　　　 
* Created: 2012/9/8
* Original Author: CuiShunlin(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:58:52 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.3 $
* $Author: CuiShunlin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/9/8		CuiShunlin		新規作成
**/

$(function(){
	
	//申込照会へボタンonclick
	$('#goBackToList').click(function(){
		document.forms["A031Form"].elements["mode"].value = 'BAK';
		loadingWrapper();
		document.forms["A031Form"].submit();
	});
	//申込内容・契約手続onclick
	$('#goSview').click(function(){
		document.forms["A031Form"].action = "A007.do?mode=INI";
		loadingWrapper();
		document.forms["A031Form"].submit();
	});
});

