//テストfunction
function openAppDialog(appType, grid, id) {

	//申込照会画面遷移
	if (appType == 'status') {
	
		//google analytics対応 20140428
		var btnCategory;
		//google analytics対応 20140428
	
		if (id == '1') {//可決
			id = 'A';
			
			//google analytics対応 20140428
			btnCategory = "可決・詳細";
			//google analytics対応 20140428
			
		}else if (id == '2'){ //審査中
			id = '5';
			
			//google analytics対応 20140428
			btnCategory = "審査中・詳細";
			//google analytics対応 20140428
			
		}else if (id == '3'){//再申込依頼
			id = '2';
			
			//google analytics対応 20140428
			btnCategory = "再申込依頼・詳細";
			//google analytics対応 20140428
			
		}else if (id == '4'){//契約確認中
			id = '6';
			
			//google analytics対応 20140428
			btnCategory = "契約確認中・詳細";
			//google analytics対応 20140428
			
		}else if (id == '5'){//契約確認済
			id = '7';
			
			//google analytics対応 20140428
			btnCategory = "契約確認済・詳細";
			//google analytics対応 20140428
			
		}
		
		sendEvents("geEventCommon","「" + btnCategory + "」ボタンを押下");
		
		$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
		$('#loading-wrapper').height($("body").height());
		document.forms["A007Form"].elements["knjStatus"].value = id;
		document.forms["A007Form"].submit();
		$(window).unload(function(){
		$("#loading").remove();
		});
	
	//契約書出力ボタンテスト
	} else if (appType == 'approved') {
		alert('test approved ' + id);
	//審査申込ボタンテスト	
	} else if (appType == 'eots'){
		alert('test eots ' + id);
	
	}

}


// 変更 (2013/12/16)
/**
* 可決申込み一覧のサブグリッドデータ取得
* @param rows
*            (行オブジェクト)
* @param approvalNo
*            (整理番号)
*/
function searchApplication(rows, approvalNo) {
	   var data;
       $.each(rows, function(i, item) {
              if (item.kariapproveno == approvalNo) {
                     console.log("可決申込み一覧サブグリッド");
                     console.log(item);
                     data = item.subGridApprovedList;
              }

       });
       
       return data;
}
/**
* 
 * 満了予定契約一覧のサブグリッドデータ取得
* @param rows (行オブジェクト)
* @param contractNo (契約番号)
*/
function searchProperty(rows, contractNo) {
	   var data;
       $.each(rows, function(i, item) {
              if (item.ankkeino == contractNo) {
                     console.log("満了予定一覧サブグリッド");
                     console.log(item);
                     data=  item.eotGridBukkennList;
              }

       });
       
       return data;
}


function buildApplicationStatusGridTable(storeid, token) {
	jQuery("#second_application_status_grid").jqGrid(
			{
				datatype : "json",
				url : 'ApplyStatusGridList.do?actionFlg=init&token=' + token,				
				loadonce : true,
				height : '200',
				width : '255',
				//caption : "申込案件ステータス一覧",
				rowNum : 10,
				pager : '#second_application_status_gridPager',
				rowList : [ 10, 20, 30 ],
				viewrecords : true,
				//toppager : true,
				//title : 'true',
								
				colNames : [ '◎', 'ステータス', '件数' ],
				colModel : [ {
					name : 'apply',
					index : 'apply',
					width : 65,
					align : "center",
					editable : false
				}, {
					name : 'knjhantei',
					index : 'knjhantei',
					width : 100,
					align : "left",
					editable : false,
					edittype : "text"
				}, {
					name : 'ankmousikomicnt',
					index : 'ankmousikomicnt',
					width : 100,
					align : "left",
					editable : false,
					edittype : "text"
				} ],

				gridComplete : function() {
					var grid = jQuery("#second_application_status_grid");
					var ids = grid.jqGrid('getDataIDs');
					for ( var i = 0; i < ids.length; i++) {
						var rowId = ids[i];
						var checkOut = "<a class ='bt-blue bt-s' " + " href=\"javascript:openAppDialog('status','#contract_grid',"
								+ rowId + ");\" >詳細</a>";
						grid.jqGrid('setRowData', rowId, {
							apply : checkOut
						});
					}
				}

			});

	jQuery("#second_application_status_grid").jqGrid('navGrid', '#second_application_status_gridPager ', {
		add : false,
		del : false,
		edit : false,
		position : 'right'
	});

	jQuery("#second_application_status_grid").jqGrid('setLabel', 'knjhantei', '', {
		'text-align' : 'left'
	});

	// 変更　ヘッダーを隠す
    var grid = $("#second_application_status_grid");
    var gview = grid.parents("div.ui-jqgrid-view");
    gview.children("div.ui-jqgrid-hdiv").hide();
    //gview.children("div.ui-jqgrid-hdiv").css('font-size','15px');
	
}

function buildApprovedAppList(storeid, token) {

	var approvedLocalJSON;

	jQuery("#second_approved_app_grid").jqGrid({
		datatype : "json",
		url : 'ApproveGridList.do?actionFlg=init&token=' + token,
		loadonce : true,
		height : 330,
		pager: '#approvedpager',
		caption : "可決申込一覧",
		rowNum : 5,
		viewrecords : true,
		toppager : true,
		colNames : [ '契約書出力', '受付日', '(仮)承認番号', '申込者名', 'ステータス', '代表物件', '案件担当者名', '整理番号', '契約出力フラグ', '法人個人区分'],
		colModel : [ {
			name : 'apply',
			index : 'apply',
			width : 60,
			align : "center",
			editable : false,
			search : false,
			sortable : false
		}, {
			// 受付日
			name : 'ankmosymd',
			index : 'ankmosymd',
			width : 70,
			align : "left",
			editable : false,
			edittype : "text",
			search : false,
			sortable : true
		}, {
			// (仮)承認番号
			name : 'kariapproveno',
			index : 'kariapproveno',
			width : 70,
			align : "left",
			editable : false,
			edittype : "text",
			search : false,
			sortable : true
		}, {
			// 申込者名
			name : 'ankmosnm',
			index : 'ankmosnm',
			width : 150,
			align : "left",
			editable : false,
			edittype : "text",
			search : true,
			sortable : false
		}, {
			// ステータス
			name : 'anksts',
			index : 'anksts',
			width : 100,
			align : "left",
			editable : false,
			edittype : "text",
			stype : "select",
			searchoptions : {
				value : ":全件;条件付可決:条件付可決;可決:可決",
				defaultValue : "1"
			}
			
		}, {
			// 代表物件
			name : 'daibukken',
			index : 'daibukken',
			width : 157,
			align : "left",
			editable : false,
			edittype : "text",
			search : false,
			sortable : false
		},

		{
			// 案件担当者名
			name : 'knjeigyousername',
			index : 'knjeigyousername',
			width : 100,
			align : "left",
			editable : false,
			edittype : "text",
			search : true,
			sortable : false
		},
		
		{
			// 整理番号
			name : 'ankseirino',
			index : 'ankseirino',
			width : 70,
			align : "left",
			editable : false,
			edittype : "text",
			hidden:true
		},
		
		{
			// 契約出力フラグ
			name : 'anknewmodifyflg',
			index : 'anknewmodifyflg',
			width : 70,
			align : "left",
			editable : false,
			edittype : "text",
			hidden:true
		},
		
		{
			// 法人個人区分
			name : 'applicant_cls',
			index : 'applicant_cls',
			width : 70,
			align : "left",
			editable : false,
			edittype : "text",
			hidden:true
		} ],

		gridComplete : function() {
			var grid = jQuery("#second_approved_app_grid");
			var ids = grid.jqGrid('getDataIDs');
			for ( var i = 0; i < ids.length; i++) {
				var rowId = ids[i];
				var rowData = $("#second_approved_app_grid").jqGrid('getRowData',rowId);
				var statusN = 'A';
				var canPdfFlg = rowData.anknewmodifyflg;
				var canUseBtn = rowData.applicant_cls;
				
				/*
				0 すべて
				2 再申込依頼
				4 否決
				5 審査中
				6 契約確認中
				7 契約確認済
				8 契約済
				9 キャンセル
				A 可決   
				
				if (rowData.anksts == 'すべて') {
					statusN = '0';
				}else if (rowData.anksts == '再申込依頼') {
					statusN = '2';
				}else if (rowData.anksts == '否決') {
					statusN = '4';
				}else if (rowData.anksts == '審査中') {
					statusN = '5';
				}else if (rowData.anksts == '契約確認中') {
					statusN = '6';
				}else if (rowData.anksts == '契約確認済') {
					statusN = '7';
				}else if (rowData.anksts == '契約済') {
					statusN = '8';
				}else if (rowData.anksts == 'キャンセル') {
					statusN = '9';
				}else if (rowData.anksts == '可決' ||rowData.anksts ==  '条件付可決' ||rowData.anksts == '事前可決' ) {
					statusN = 'A';
				}
				*/
				
//				var checkOut = "<a class='bt-blue bt-s ' href=\"javascript:openAppDialog('approved','#contract_grid'," + rowData.ankseirino + ");\" >契約書出力</a>";    //テストfunction
				
				//契約書出力できるかどうかの判断　ボタンの名前：できる場合「契約書出力」、できない場合「申込内容」
				if (canPdfFlg == '1') {
					//MOD 2014/02/14 Jiangmq For S0130038 ステータス、申込受付日の表示
					var checkOut = "<a id='googleEventBtn-lease_apply-" + rowId + "' class='bt-blue bt-s popup_form' href='SampleRequest.do?mode=Change&ankseirino=" + rowData.ankseirino + "&anksts=" + rowData.anksts + "&ankmosymd=" + rowData.ankmosymd + "'>契約書出力</a>";    						
				}else if (canPdfFlg == '0') {
					//MOD 2014/02/14 Jiangmq For S0130038 ステータス、申込受付日の表示
					var checkOut = "<a id='googleEventBtn-lease_apply-" + rowId + "' class='bt-blue bt-s popup_form' href='SampleRequest.do?mode=Change&ankseirino=" + rowData.ankseirino + "&anksts=" + rowData.anksts + "&ankmosymd=" + rowData.ankmosymd + "'>申込内容</a>";
				}
				
				//alert(canUseBtn);
				//個人の場合、ボタンを表示しません。
			// Del by sunjiayang for 個人事業主DC 2014/08/26 Start
			//	if (canUseBtn !== '3'){
			//		checkOut = "";
			//	}
			// Del by sunjiayang for 個人事業主DC 2014/08/26 End	
				grid.jqGrid('setRowData', rowId, {
					apply : checkOut
				});
				
				//google analytics対応 20140428
				$("#googleEventBtn-lease_apply-" + rowId).click(function(){
					var google_rid = $(this).attr("id");
					
					google_rid = google_rid.split("-lease_apply-")[1];
					
					rowData = $("#second_approved_app_grid").jqGrid('getRowData',google_rid);

					sendEvents( "geEventCommon" ,"「" + $(this).text() + "」ボタンを押下,整理番号" + rowData.ankseirino);	
				});
				//google analytics対応 20140428
				
			}
			// colorboxを開く為のメソッドを呼ぶ
			popupSimpleInput();
		},
		// データロード完了
		beforeProcessing : function(data) {
			if (data !== null) {
				approvedLocalJSON = data.rows;
				console.log("可決申込一覧");
				console.log(approvedLocalJSON);
			}
		},

		loadError : function(xhr, status, error) {
			console.log(error);
			alert(xhr.statusText);
		},

		subGrid : true,
		subGridRowExpanded : function(subgrid_id, row_id) {
			


			// 行 Indexの取得 (2013/12/16 変更)
           	var approvalNo = jQuery("#second_approved_app_grid").jqGrid('getCell',row_id,'kariapproveno');
           	console.log('整理番号');
            console.log(approvalNo);
            var subdata = searchApplication(approvedLocalJSON,approvalNo);


			console.log('可決申込のサブグリッド');
			console.log(subdata);

			var subgrid_table_id;
			subgrid_table_id = subgrid_id + "_t";
			jQuery("#" + subgrid_id).html("<table id='" + subgrid_table_id + "' class='scroll'></table>");
			jQuery("#" + subgrid_table_id).jqGrid({
				data : subdata,
				height : 'auto',
				datatype : "local",
				multiselect : false,
				caption : 'NA',
				colNames : [ 'リース料', '物件金額', '回数', '取引種類', '取組条件' ],
				colModel : [
				// リース料
				{
					name : 'monlamt',
					index : 'monlamt',
					width : 70,
					align : "right",
					editable : false,
					formatter : 'currency',
					formatoptions : {
							thousandsSeparator : ','
				},
					edittype : "text"
				}, {
					// 物件金額
					name : 'vendamt',
					index : 'vendamt',
					width : 70,
					align : "right",
					editable : false,
					edittype : "text",
					formatter : 'currency',
					formatoptions : {
							thousandsSeparator : ','
					}
					
				}, {
					// 回数
					name : 'numkeicnt',
					index : 'numkeicnt',
					width : 70,
					align : "right",
					editable : false,
					edittype : "text"
				}, {
					// 取引種類
					name : 'ANKWEBTORSYU_DB',
					index : 'ANKWEBTORSYU_DB',
					width : 70,
					align : "right",
					editable : false,
					edittype : "text"
				}, {
					// 取組条件
					name : 'torikomizyouken',
					index : 'torikomizyouken',
					width : 422,
					align : "left",
					editable : false,
					edittype : "text"
				} ]

			});
			
			//google analytics 20140627 Zeng
			sendEvents( "geEventCommon" ,"「+」ボタンを押下,整理番号" + approvalNo);
			
			// SubGridのタイトルバーを隠す
			$(".ui-jqgrid-titlebar", "#" + subgrid_id).hide();

		}

	});
	
	// 変更タイトルバーを削除
    $(".ui-jqgrid-titlebar").hide();
	

	jQuery("#second_approved_app_grid").jqGrid('filterToolbar', {
		stringResult : true,
		searchOnEnter : false,
		defaultSearch : "cn"
	});
	
	
	jQuery("#second_approved_app_grid").jqGrid('navGrid','#approvedpager',{add:false,edit:false,del:false})
	// SubGridのタイトルバーを隠す
	
	$('#second_approved_app_grid_toppager_left').html('※金額は税抜になります');
	$('#second_approved_app_grid_toppager_left').css('color','blue');
	$('#second_approved_app_grid_toppager_left').css('padding-left','10px');
}

// 満了契約一覧

/**
 * 
 */
function buildEOTContractTable(token, storeId) {
	// JSONオブジェクト格納
	var eotLocalJSON;

	jQuery("#second_eot_contract_grid").jqGrid({
		datatype : "json",
		url : 'EOTGridList.do?actionFlg=init&token=' + token,
		loadonce : true,
		height : 290,
		rowNum : 5,
		toppager : true,
		multipleSearch:true,
		pager: '#eotpager',
		viewrecords : true,
		colNames : [ '審査申込', 'ステータス', '契約番号', '契約者名', '住所', '物件名 (代表)', '月額', '満了予定期間指定', '想定残高', '支払完了', '取引先コード', '満了日', '解約フラグ', '消費税区分', '見做し法人フラグ', '個人法人の区分' ],
		colModel : [ {
			name : 'apply',
			index : 'apply',
			width : 60,
			align : "left",
			editable : false,
			edittype : "text",
			search : false,
			sortable : false
		}, {
			name : 'anksts_a',
			index : 'anksts_a',
			width : 80,
			align : "left",
			editable : false,
			edittype : "text",
			stype : "select",
			searchoptions : {
				value : ":;:全件;一次リース中:一次リース中;再リース中:再リース中;一次解約:一次解約;一次部分解約有:一次部分解約有;契約中（クレ）:契約中（クレ）;解約（クレ）:解約（クレ）",
				defaultValue : "1"
			},
			search : true,
			sortable : false
			
			
			
		}, {
			name : 'ankkeino',
			index : 'ankkeino',
			width : 60,
			align : "left",
			editable : false,
			edittype : "text",
			search : true,
			sortable : true
			
		}, {
			name : 'knjkeinam',
			index : 'knjkeinam',
			width : 60,
			align : "left",
			editable : false,
			edittype : "text",
			search : true,
			sortable : true
			
		}, {
			name : 'knjjusho',
			index : 'knjjusho',
			width : 79,
			align : "left",
			editable : false,
			edittype : "text",
			search : true,
			sortable : true
			
		}, {
			name : 'knjhinnam',
			index : 'knjhinnam',
			width : 75,
			align : "left",
			editable : false,
			edittype : "text",
			search :true,
			sortable : true
			
		}, {
			name : 'numgetgak',
			index : 'numgetgak',
			width : 59,
			align : "right",
			editable : false,
			edittype : "text",
			formatter : 'currency',
			formatoptions : {
				thousandsSeparator : ','
			},
			search : false,
			sortable : true,
			sorttype : "int"
			
		}, {
			name : 'manriobishitei',
			index : 'manriobishitei',
			width : 80,
			align : "right",
			editable : false,
			edittype : "text",
			stype : "select",
			searchoptions : {
				//value : ": ;:全件;半年以内:半年以内;半-1年以内:半-1年以内;1-2年以内:1-2年以内;2-3年以内:2-3年以内",
				value : ":;:全件;半年以内:半年以内;半~1年以内:半~1年以内;1~2年以内:1~2年以内;2~3年以内:2~3年以内",
				//value : ": ;:全件;半年以内:半年以内;一年以内:半~1年以内;二年以内:1~2年以内;三年以内:2~3年以内",
				defaultValue : "1"
			},
			
			
			search : true,
			sortable : false
			
			
		}, {
			name : 'numsotzango',
			index : 'numsotzango',
			width : 70,
			align : "right",
			editable : false,
			edittype : "text",
			formatter : 'currency',
			formatoptions : {
				thousandsSeparator : ','
			},
			
			search : false,
			sortable : true
			
			
		}, {
			name : 'ankkanym',
			index : 'ankkanym',
			width : 70,
			align : "right",
			editable : false,
			edittype : "text",
			search : false,
			sortable : true
		},
		
		{
			// 取引先コード
			name : 'ankkokno',
			index : 'ankkokno',
			width : 70,
			align : "left",
			editable : false,
			edittype : "text",
			hidden:true
		},
		
		{
			// 満了日
			name : 'ankmanriobi',
			index : 'ankmanriobi',
			width : 70,
			align : "left",
			editable : false,
			edittype : "text",
			hidden:true
		},
		
		{
			// 解約フラグ
			name : 'closeflg',
			index : 'closeflg',
			width : 70,
			align : "left",
			editable : false,
			edittype : "text",
			hidden:true
		},
		
		{
			// 消費税区分
			name : 'taxkbn',
			index : 'taxkbn',
			width : 70,
			align : "left",
			editable : false,
			edittype : "text",
			hidden:true
		} ,
//Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする Start		
		{
			// 見做し法人フラグ
			name : 'cropFlg',
			index : 'cropFlg',
			width : 70,
			align : "left",
			editable : false,
			edittype : "text",
			hidden:true
		} ,
//Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする End		
		{
			// 個人、法人の区分 ANKKOHOKBN
			name : 'ankkohokbn',
			index : 'ankkohokbn',
			width : 70,
			align : "left",
			editable : false,
			edittype : "text",
			hidden:true
		}  ],


		gridComplete : function() {

			// グリッドオブジェクト作成
			var grid = jQuery("#second_eot_contract_grid");
			var ids = grid.jqGrid('getDataIDs');
			var canUseMousikomi = document.getElementById("CanUseMousikomi").value;
			var canUseTelMousikomi = document.getElementById("CanUseTelMousikomi").value;
			
			for ( var i = 0; i < ids.length; i++) {
				var rowId = ids[i];
				var rowData = $("#second_eot_contract_grid").jqGrid('getRowData',rowId);
				var checkOut ;
				var kohoflg = rowData.ankkohokbn;

				// アクションクラスを呼び出す
//				checkOut = "<a class='bt-blue bt-s ' href=\"javascript:openAppDialog('eots','#contract_grid'," + rowData.ankkokno + ");\" >審査申込</a>";    //テストfunction
				checkOut = "<a id='googleEventBtn-ease_apply-" + rowId + "' class='bt-blue bt-s popup_form' href='SampleRequest.do?mode=New&ankKokno=" + rowData.ankkokno + "&token=" + token + "'>審査申込</a>";    //機能実装
				
				//法人が個人の場合、審査申込できない
				if (kohoflg == '2' || kohoflg=='3') {
					checkOut = "";
				}
				
				//社内、審査申込できない
				if(canUseTelMousikomi == '0'){					
					checkOut = "";					
				}else if(canUseTelMousikomi == '1'){
					canUseTelMousikomi = '1';
				//社外、審査申込できない
				}else {
					if(canUseMousikomi == '0'){
						checkOut = "";
					}
				}
				
				// Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする Start
				// 見做し法人は引用申込できない
				if(rowData.cropFlg == '0'){
					checkOut = "";
				}
				// Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする End
				
				// 契約書出力ボタンを追加
				grid.jqGrid('setRowData', rowId, {
					apply : checkOut
				});
				
				
				//google analytics対応 20140428
				$("#googleEventBtn-ease_apply-" + rowId).click(function(){
					var google_rid = $(this).attr("id");
					
					google_rid = google_rid.split("-ease_apply-")[1];
					
					rowData = $("#second_eot_contract_grid").jqGrid('getRowData',google_rid);

					sendEvents( "geEventCommon" ,"「" + $(this).text() + "」ボタンを押下,契約番号" + rowData.ankkeino);	
				});
				//google analytics対応 20140428
			}
			// colorboxを開く為のメソッドを呼ぶ
			popupSimpleInput();
			
			setTimeout(function(){
				if ($('#gup_flg').val()=="1") {
					//$('#gs_manriobishitei').val('1~2年以内').trigger("change");
					$('#second_eot_contract_grid')[0].triggerToolbar();
					$('#gup_flg').val(0);
				} 
			},1000);
		},
		// データロード完了
		beforeProcessing : function(data) {
			console.log("満了データ");
			console.log(eotLocalJSON);
			
			if (data !== null) {
				eotLocalJSON = data.rows;
				console.log(eotLocalJSON);
			}
		},

		loadError : function(xhr, status, error) {
			console.log(status);
			console.log(error);
			// Error Handling方法を検討する必要あり
	
			alert("満了予定契約出力時にエラーが発生しました。" + xhr.statusText);
		},

		subGrid : true,
		subGridRowExpanded : function(subgrid_id, row_id) {

			var subgrid_table_id;
			// 行 Indexの取得
			
			var contractNo = jQuery("#second_eot_contract_grid").jqGrid('getCell',row_id,'ankkeino');
                     console.log("満了予定一覧 - [契約番号]");
                     console.log(contractNo);
                     
                     // Subgridのデータを取得
                     var subdata = searchProperty(eotLocalJSON, contractNo);
                     console.log("満了予定一覧サブグリッドデータ");
			console.log(subdata);


			subgrid_table_id = subgrid_id + "_t";
			jQuery("#" + subgrid_id).html("<table id='" + subgrid_table_id + "' class='scroll'></table>");
			jQuery("#" + subgrid_table_id).jqGrid({
				data : subdata,
				height : 'auto',
				datatype : "local",
				multiselect : false,
				caption : 'NA',
				colNames : [ 'ステータス', '物件番号', '物件名', 'メーカー名', '型式(品番)', '製造番号', '台数', '設置先' ],
				colModel : [ {
					// ステータス
					name : 'anksts_b',
					index : 'anksts_b',
					width : 70,
					align : "left",
					editable : false,
					edittype : "text"
				}, {
					// 物件番号
					name : 'ankbushucd',
					index : 'ankbushucd',
					width : 70,
					align : "left",
					editable : false,
					edittype : "text"
				}, {
					// 物件名
					name : 'knjbushukjnm',
					index : 'knjbushukjnm',
					width : 70,
					align : "left",
					editable : false,
					edittype : "text"
				}, {
					// メーカー名
					name : 'knjmekanm',
					index : 'knjmekanm',
					width : 70,
					align : "left",
					editable : false,
					edittype : "text"
				}, {
					// 型式(品番)
					name : 'ankkata',
					index : 'ankkata',
					width : 70,
					align : "left",
					editable : false,
					edittype : "text"
				}, {
					// 製造番号
					name : 'ankseizaonum',
					index : 'ankseizaonum',
					width : 70,
					align : "right",
					editable : false,
					edittype : "text"
				}, {
					// 台数
					name : 'numtaisuu',
					index : 'numtaisuu',
					width : 70,
					align : "right",
					editable : false,
					edittype : "text"
				}, {
					name : 'knjsechijusho',
					index : 'knjsechijusho',
					width : 197,
					align : "left",
					editable : false,
					edittype : "text"
				} ]

			});

			// SubGridのタイトルバーを隠す
			$(".ui-jqgrid-titlebar", "#" + subgrid_id).hide();

		}
	});

	jQuery("#second_eot_contract_grid").jqGrid('filterToolbar', {
		stringResult : true,
		searchOnEnter : false,
		defaultSearch : "cn"
	});
	
	jQuery("#second_eot_contract_grid").jqGrid('navGrid','#eotpager',
					{edit:false,add:false,del:false},
					{},
					{},
					{},
					{multipleSearch:true, multipleGroup:true});
	
	$('#second_eot_contract_grid_toppager_left').html('※金額は税抜になります');
	$('#second_eot_contract_grid_toppager_left').css('color','blue');
	$('#second_eot_contract_grid_toppager_left').css('padding-left','10px');
	//jQuery("#second_eot_contract_grid").jqGrid('navGrid','#eotpager',{add:false,edit:false,del:false},{multipleSearch: true},{multipleGroup: true});

}
