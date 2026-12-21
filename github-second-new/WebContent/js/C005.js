/**
* File Name: C005.js (アカウント情報確認画面)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2018/05/25		  ShanYi		新規作成（社内SECONDへSAMの項目表示の件）
**/
jQuery(function($) {
	$("#loading-wrapper").remove();
});

/**********************************************************************
 * 関数名	：doSubmit()
 * 引数		：アクションID
 * 戻り値	：なし 
 * 機能説明	： C005Actionを呼び出す。
 **********************************************************************/
function doSubmit(mode) {
	//エラー表示を削除
	$("p.gesecond-error").remove();
	$("body *").removeClass("gesecond-error");
	var submitFlg = true;
	
	// 本店コード
	var ankHontencd = $('#ankHontencd').val();

	// ストアコード
	var ankStrCd = $('#ankStrCd').val();
	
	// ストア名
	var knjStrnamN = $('#knjStrnamN').val();
	
	// ユーザ名
	var knjUserName = $('#knjUserName').val();
	
	// メールアドレース
	var ankEmail = $('#ankEmail').val();

	if (ankHontencd != "" && !checkEnglishLetterOnly(ankHontencd)) {
		$("#ankHontencd").addClass("gesecond-error").parent().append('<p class="gesecond-error">6桁半角英字で入力ください。</p>');
		submitFlg = false;
	} else if (ankHontencd.length > 0 && ankHontencd.length < 6) {
		$("#ankHontencd").addClass("gesecond-error").parent().append('<p class="gesecond-error">6桁で入力してください。</p>');
		submitFlg = false;
	}
	
	if (ankStrCd != "" && !checkEnglishLetterOnly(ankStrCd)) {
		$("#ankStrCd").addClass("gesecond-error").parent().append('<p class="gesecond-error">6桁半角英字で入力ください。</p>');
		submitFlg = false;
	} else if (ankStrCd.length > 0 && ankStrCd.length < 6) {
		$("#ankStrCd").addClass("gesecond-error").parent().append('<p class="gesecond-error">6桁で入力してください。</p>');
		submitFlg = false;
	}
	
	if(!submitFlg){
		return;
	}
	loading();
	//grid.jqGrid('clearGridData');  //clear table
	var ua = navigator.userAgent.toLowerCase();
	if (ua.match(/ipad/i) == "ipad") {
		$.jgrid.gridUnload('#tbl_searchResult');
	} else {
		jQuery("#tbl_searchResult").GridUnload();
	}
	grid = $("#tbl_searchResult");
	grid.jqGrid({
		datatype : "json",
		url : encodeURI(encodeURI('C005.do?mode='+mode+'&ankHontencd='+ankHontencd+"&ankStrCd="+ankStrCd+"&knjStrnamN="+knjStrnamN+"&knjUserName="+knjUserName+"&ankEmail="+ankEmail)),
		colNames : [
				'アカウント名',
				'メールアドレス',
				'ストア<br>コード',
				'ストア・事業所名',
				'設定日',
				'期限切日',
				'セコプラ',
				'スマセコ',
				'ログイン失敗回数',
				'メール種類',
				'セコプラ/スマセコ送信日時',
				'スマセコ単独<br/>DL依頼メール<br/>送信日時',
				'セコプラ区分<br/><span style="font-size:10px;">アカウント<br/>代行登録</span>',
				'スマセコ区分', 
				'審査申込', 
				'申込照会', 
				'契約照会', 
				'入金照会',
				'子取扱店照会',
				'窓口<br/>担当者'
				//add by ld 2019.08.01  社内SECONDのアカウント情報画面の修正 Start
				,''
				//add by ld 2019.08.01  社内SECONDのアカウント情報画面の修正 End
				],
        colModel: [{
					name : 'knjUserName',
					index : 'knjUserName',
					width : 70,
					align : 'left',
					sortable : false,
					frozen : true
				}, {
					name : 'ankEmail',
					index : 'ankEmail',
					width : 108,
					align : 'left',
					sortable : false,
					frozen : true
				}, {
					name : 'ankStrCd',
					index : 'ankStrCd',
					width : 47,
					align : 'center',
					sortable : false,
					frozen : true
				}, {
					name : 'knjStrnamN',
					index : 'knjStrnamN',
					width : 110,
					align : 'left',
					sortable : false,
					frozen : true
				}, {
					name : 'ankPwdSetDate',
					index : 'ankPwdSetDate',
					width : 67,
					align : 'right',
					sortable : false
				}, {
					name : 'pwdExpiryDate',
					index : 'pwdExpiryDate',
					width : 67,
					align : 'right',
					sortable : false
				}, {
					name : 'seondLoginDate',
					index : 'seondLoginDate',
					width : 67,
					align : 'right',
					sortable : false
				}, {
					name : 'smartLoginDate',
					index : 'smartLoginDate',
					width : 67,
					align : 'right',
					sortable : false
				}, {
					name : 'ankPwdFailedCnt',
					index : 'ankPwdFailedCnt',
					width : 46,
					align : 'center',
					sortable : false
				}, {
					name : 'ankEmailType',
					index : 'ankEmailType',
					width : 35,
					align : 'center',
					sortable : false
				}, {
					name : 'ankUserMailSendFlg',
					index : 'ankUserMailSendFlg',
					width : 103,
					align : 'right',
					sortable : false
				}, {
					name : 'ankDLMailSendFlg',
					index : 'ankDLMailSendFlg',
					width : 103,
					align : 'right',
					sortable : false
				}, {
					name : 'ankAcars',
					index : 'ankAcars',
					width : 52,
					align : 'center',
					sortable : false
				}, {
					name : 'ankSmartSecondKbn',
					index : 'ankSmartSecondKbn',
					width : 46,
					align : 'center',
					sortable : false
				}, {
					name : 'ankCanUseWebmousikom',
					index : 'ankCanUseWebmousikom',
					width : 46,
					align : 'center',
					sortable : false
				}, {
					name : 'ankCanUseMousikomisy',
					index : 'ankCanUseMousikomisy',
					width : 46,
					align : 'center',
					sortable : false
				}, {
					name : 'ankCanUseShiharaisyo',
					index : 'ankCanUseShiharaisyo',
					width : 46,
					align : 'center',
					sortable : false
				}, {
					name : 'ankCanUsePaymentPlan',
					index : 'ankCanUsePaymentPlan',
					width : 46,
					align : 'center',
					sortable : false
				}, {
					name : 'ankCanUseToriadukai',
					index : 'ankCanUseToriadukai',
					width : 46,
					align : 'center',
					sortable : false
				}, {
					name : 'ankAdminFlg',
					index : 'ankAdminFlg',
					width : 46,
					align : 'center',
					sortable : false
				}
				//add by ld 2019.08.01  社内SECONDのアカウント情報画面の修正 Start
				,{
					name : 'ankWebSmartSecondKbn',
					index : 'ankWebSmartSecondKbn',
					hidden : true
				}
				//add by ld 2019.08.01  社内SECONDのアカウント情報画面の修正 End
        ],
        rowNum: 10,
        rowList: [10, 20, 50],
        pager: '#pager',
        gridview: true,
        rownumbers: false,
        viewrecords: true,
        autowidth:true,
        height: '100%',
        shrinkToFit:false,
        loadonce : true,
//        loadtext : '',
        jsonReader: { repeatitems : false},
        gridComplete : function() {
        	$("#loading-wrapper").remove();
        	
			var ids = grid.jqGrid('getDataIDs');
			for (var i = 0; i < ids.length; i++) {
				var rowId = ids[i];
				var rowData = grid.jqGrid('getRowData', rowId);

				if(rowData.ankPwdFailedCnt >= 6){
					grid.setCell(rowId,"ankPwdFailedCnt","",{color: 'red'});
					grid.setCell(rowId,"knjUserName","",{color: 'red'});
				}
				if(!compareSysDate(rowData.pwdExpiryDate)){
					grid.setCell(rowId,"pwdExpiryDate","",{color: 'red'});
					grid.setCell(rowId,"knjUserName","",{color: 'red'});
				}
				
				grid.setCell(rowId,"ankEmailType",formatValue3(rowData.ankEmailType));
				grid.setCell(rowId,"ankAcars",formatValue4(rowData.ankAcars));
				//mod by ld 2019.08.01  社内SECONDのアカウント情報画面の修正 Start
				//grid.setCell(rowId,"ankSmartSecondKbn",formatValue1(rowData.ankSmartSecondKbn));
				grid.setCell(rowId,"ankSmartSecondKbn",formatValue6(rowData.ankSmartSecondKbn, rowData.ankWebSmartSecondKbn));
				//mod by ld 2019.08.01  社内SECONDのアカウント情報画面の修正 End
				grid.setCell(rowId,"ankAdminFlg",formatValue2(rowData.ankAdminFlg));
				grid.setCell(rowId,"ankCanUseWebmousikom",formatValue2(rowData.ankCanUseWebmousikom));
				grid.setCell(rowId,"ankCanUseMousikomisy",formatValue2(rowData.ankCanUseMousikomisy));
				grid.setCell(rowId,"ankCanUseShiharaisyo",formatValue2(rowData.ankCanUseShiharaisyo));
				grid.setCell(rowId,"ankCanUsePaymentPlan",formatValue2(rowData.ankCanUsePaymentPlan));
				grid.setCell(rowId,"ankCanUseToriadukai",formatValue2(rowData.ankCanUseToriadukai));
			}
		},
		loadComplete : function(){
			var re_records = grid.getGridParam('records');
			if(re_records == 0 || re_records == null){
//				grid.jqGrid('clearGridData');  //clear table
				if($(".norecords").html() == null){
					grid.parent().append("<div class=\"norecords\" style='color:red;padding:10px 0 10px 5px;font-size:12px;'>条件に該当するデータはありません。</div>");
					}
				$(".norecords").show();
			} 
		},
        loadError : function(xhr, status, error) {
        	// エラー処理
        	$("#loading-wrapper").remove();
        	grid.parent().append("<div class=\"norecords\" style='color:red;padding:10px 0 10px 5px;font-size:12px;'>エラーが発生しました。</div>");
			console.log(status);
			console.log(error);
		}
    });
	jQuery("#tbl_searchResult").jqGrid('navGrid', '#pager ', {
		add : false,
		del : false,
		edit : false
	});
	grid.jqGrid('setGroupHeaders', {
		useColSpanStyle: true,
		groupHeaders:[
		              {startColumnName: 'ankEmailType', numberOfColumns:2, titleText: '案内メール'},
		              {startColumnName: 'seondLoginDate', numberOfColumns:2, titleText: '最終ログイン日'},
		              {startColumnName: 'ankPwdSetDate', numberOfColumns:2, titleText: 'パスワード'},
		              {startColumnName: 'ankCanUseWebmousikom', numberOfColumns:6, titleText: '利用権限'}
		] 
	}); 
	grid.setGridWidth('950px');
	grid.jqGrid('setFrozenColumns');  
}

function formatValue1(val){
	if(""==val || "null"==val || null==val || "0"==val || 0==val){
		return "なし";
	} else if ("1"==val || 1==val){
		return "あり";
	} else {
		//次のページまたは前のページの操作を繰り返し、val=あり/なし、val≠1/0
		return val;
	}
}

function formatValue2(val){
	if(""==val || "null"==val || null==val || "0"==val || 0==val){
		return "不要";
	} else if ("1"==val || 1==val){
		return "要";
	} else {
		//次のページまたは前のページの操作を繰り返し、val=要/不要、val≠1/0
		return val;
	}
}

function formatValue3(val){
	if(""==val || "null"==val || null==val){
		return "";
	} else 	if(val=="1" || val==1){
		return "①";
	} else if(val=="2" || val==2){
		return "②";
	//add by ld 2019.08.01  社内SECONDのアカウント情報画面の修正 Start
	} else if(val=="3" || val==3){
		return "③";
	} else if(val=="4" || val==4){
		return "④";
	} else if(val=="5" || val==5){
		return "⑤";
	//add by ld 2019.08.01  社内SECONDのアカウント情報画面の修正 End
	} else {
		//次のページまたは前のページの操作を繰り返し、val=①/②、val≠1/2
		return val;
	}
}

function formatValue4(val){
	if(""==val || "null"==val || null==val || "0"==val || 0==val){
		return "無し";
	} else if ("1"==val || 1==val){
		return "有り";
	} else {
		//次のページまたは前のページの操作を繰り返し、val=有り/無し、val≠1/0
		return val;
	}
}

//add by ld 2019.08.01  社内SECONDのアカウント情報画面の修正 Start
function formatValue6(smartSecond, webSmartSecond){
	if((""==smartSecond || "null"==smartSecond || null==smartSecond || "0"==smartSecond || 0==smartSecond) &&
			(""==webSmartSecond || "null"==webSmartSecond || null==webSmartSecond || "0"==webSmartSecond || 0==webSmartSecond))	{
		return "なし";
	} else if ("1"==smartSecond || 1==smartSecond) {
		return "アプリ";
	} else if("1"==webSmartSecond || 1==webSmartSecond) {
		return "Web";
	} else {
		return smartSecond;
	}
}
//add by ld 2019.08.01  社内SECONDのアカウント情報画面の修正 End

function doLogOut1(){	
	document.forms[0].action = "staffMember.do?mode=LOGOUT";
	loading();
	document.forms[0].submit();	
}

function doself1(){	
	document.forms[0].action = "C001.do";
	loading();
	document.forms[0].submit();	
}

function loading(){
	$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
    $('#loading-wrapper').height($(window).height());  
		setTimeout(function(){
	}, 1000);
}

/*************************************************************
/*メソッド ：compareSysDate(strDate)
/*用途  ：当日以降の判断
/*引数  ：strDate,　文字列
/*戻値  ：true:strDate>当日日付、false：strDate<当日日付
**************************************************************/
function compareSysDate(strDate) {
	var date = new Date();
	var year = date.getFullYear();
	var month = date.getMonth() + 1;
	var day = date.getDate();
	if(month.toString().length < 2){
		month = "0"+month;
	}
	if(day.toString().length < 2){
		day = "0"+day;
	}
	var nowDate = String(year)+String(month)+String(day);
	
	while( strDate.indexOf("/") > -1 ){
		strDate=strDate.replace("/","");
	}
	
	if(parseInt(nowDate) <= parseInt(strDate)){
		return true;
	} else {
		return false;
	}
}