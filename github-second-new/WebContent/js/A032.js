//Classification: GE Confidential
/**
*
* File Name: A032.js (ＷＥＢ申込(申込情報変更確認)js)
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
	//金額欄にカンマ追加
	$('.moneySapn').each(function(){
		$(this).text(numCommaSet($(this).text()));
	});
	
	//確認画面の戻るボタンonclick
	$('#cancelButton').click(function(){
		$('#formMode').val('CNL');
		loadingWrapper();
		document.forms["A031Form"].submit();
	});
	
	//変更依頼ボタンonclick
	$('#updateButton').click(function(){
		if (!confirm("お申込内容を変更します。宜しければOKボタンを押してください。変更しない場合はキャンセルボタンを押してください。")) {
			$('#formMode').val('INI');
			document.forms["A031Form"].action = "A007.do";
			loadingWrapper();
			document.forms["A031Form"].submit();
		} else {
		
			//google analytics トラッキング 20140424
			sendEvents( "geMoChangeEvent" ,"「変更依頼」ボタンを押下");
			//google analytics トラッキング 20140424
		
			$('#formMode').val('UPD');
			loadingWrapper();
			document.forms["A031Form"].submit();
		}
	});
	
	//照会画面の戻るボタンonclick
	$('#goBackButton').click(function(){
	
		//google analytics トラッキング 20140424
		sendEvents( "geEventCommon" ,"「戻る」ボタンを押下");
		//google analytics トラッキング 20140424
	
		$('#formMode').val('BAK');
		loadingWrapper();
		document.forms["A031Form"].submit();
	});
	
	//照会画面の変更ボタンonclick
	$('#goUpdateButton').click(function(){
	
		//google analytics トラッキング 20140424
		sendEvents( "geEventCommon" ,"「変更」ボタンを押下");
		//google analytics トラッキング 20140424
	
		$('#formMode').val('CNL');
		loadingWrapper();
		document.forms["A031Form"].submit();
	});
	//照会画面の契約書出力ボタンonclick
	$('#outPutButton').click(function(){
	
		//google analytics トラッキング 20140424
		sendEvents( "geEventCommon" ,"「契約書出力」ボタンを押下");
		//google analytics トラッキング 20140424
	
		$('#formMode').val('PRT');
		loadingWrapper();
		document.forms["A031Form"].submit();
	});
});

