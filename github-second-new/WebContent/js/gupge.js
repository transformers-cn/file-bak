jQuery(function($) {
		buildEOTContractTable($('#storeCode').val());
		
		$("#btn_all_apply").click(function(event){
			var ankkeinos = "";
			var numgetgaks = "";
			var numkeicnts = "";
			var numReg = new RegExp("^[0-9]*$");
			var checkFlg = false;
			recordCnt = $(".applycheck:checked").size();

			if (recordCnt == 0) {
				alert("対象の申込を選択ください。");
				return;
			}
			if (!confirm(recordCnt + "件の審査申込をします、よろしいですか？")) {
				return;
			}
			$(".applycheck:checked").each(function(){
				var rowData = $("#second_eot_contract_grid").jqGrid('getRowData', $(this).val());
				if (ankkeinos == "") {
					ankkeinos = rowData.itoAnkkeino;
				} else {
					ankkeinos += "," + rowData.itoAnkkeino;
				}
				
				var rowId = $(this).val();
				var num_id = "#" + rowId + "_numgetgak";
				var num_select_id = "#" + rowId + "_numkeicnt";
				var num_val = numCommaDel($(num_id).val());
				var num_select_val = $(num_select_id).val();
				
				if (!numReg.test(num_val)){
					alert("第" + $(this).val() + "件のレコードの月額が不正です！数字を入力ください！");
					numgetgaks = "";
					checkFlg = true;
					return;
				}
				if (numgetgaks == "") {
					numgetgaks = num_val;
				} else {
					numgetgaks += "," + num_val;
				}
				if (numkeicnts == "") {
					numkeicnts = num_select_val;
				} else {
					numkeicnts += "," + num_select_val;
				}
				$(this).parent().html("申込中");
			});
			if (checkFlg) {
				return;
			}
			recordCnt = 0;
	 		$.ajax({
				url: "GEPreApplyApp.do",
				type: "POST",
				dataType: "json",
				data: {
					mode : "allapply",
					ankkeinos : ankkeinos,
					numgetgaks : numgetgaks,
					numkeicnts : numkeicnts
					},
				success: function(data, textStatus){
					jQuery("#second_eot_contract_grid").GridUnload();
					buildEOTContractTable($('#storeCode').val());
				},
				error: function(xhr, textStatus, errorThrown){
				  // エラー処理
				  console.log(errorThrown);
				}
		  	});
		});
		
		$("#allckbox").click(function(event){
			if ($("#allckbox").prop("checked")) {
				$(".applycheck").each(function() {
					if(!$(this).prop("checked")) {
						$(this).prop("checked",true); 
						$(this).trigger("click");
						$(this).prop("checked",true); 
					}
	            });
			} else {
				$(".applycheck").each(function() {
					if($(this).prop("checked")) {
						$(this).prop("checked",false); 
						$(this).trigger("click");
						$(this).prop("checked",false); 
					}
	            });
			}
		});
		
		$("#btn_search").click(function(event){
			jQuery("#second_eot_contract_grid").GridUnload();
			buildEOTContractTable($('#storeCode').val());
		});
	});
	
	// 満了契約一覧
	function buildEOTContractTable(storeCode) {
		// JSONオブジェクト格納
		var eotLocalJSON;

		jQuery("#second_eot_contract_grid")
				.jqGrid(
						{
							datatype : "json",
							url : 'GEEOTContract.do?storeCode=' + storeCode,
							loadonce : true,
							height :　240,
							rowNum : 11,
							multipleSearch : false,
							pager : '#eotpager',
							pgbuttons : false,
							pginput : false,
							viewrecords : true,
							cellEdit: true,
							cellsubmit: "clientArray",
							beforeEditCell: function (rowid, cellname, value, iRow, iCol) { 
					             var rec = jQuery("#second_eot_contract_grid").jqGrid('getRowData', rowid); 
					             if ((cellname == 'numgetgak' || cellname == 'numkeicnt') && $("#apply-" + rowid).attr("checked") != "checked") {
					                 setTimeout(function () {
					                     jQuery("#second_eot_contract_grid").jqGrid('restoreCell', iRow, iCol);
					                 }, 0.1); 
					             }
					        },
							colNames : [ 'ストアコード','契約者名', 'TDBCD', '電話番号', '物件名（代表）',
							              '月額', '回数',　'申込者',　'送信日時', '審査申込' , '契約番号'],
							colModel : [{
								name : 'storecd', //ストアコード
								index : 'ankStrCd',
								width : 70,
								align : "left",
								editable : false,
								edittype : "text",
								search : false,
								sortable : false,
								hidden : false
							},  {
								name : 'knjkeinam', //お客様名
								index : 'knjkeinam',
								width : 150,
								align : "left",
								editable : false,
								edittype : "text",
								search : false,
								sortable : false,
								hidden : false
							}, {
								name : 'tdbcd', //TDBCD
								index : 'tdbcd',
								width : 62,
								align : "left",
								editable : false,
								edittype : "text",
								search : false,
								sortable : false,
								hidden : false
							}, {
								name : 'anktelno', //電話番号
								index : 'anktelno',
								width : 80,
								align : "left",
								editable : false,
								edittype : "text",
								search : false,
								sortable : false,
								hidden : false
							}, {
								name : 'knjhinnam', //物件名 (代表)
								index : 'knjhinnam',
								width : 90,
								align : "left",
								editable : false,
								edittype : "text",
								search : false,
								sortable : false,
								hidden : false
							}, {
								name : 'numgetgak', //月額 
								index : 'numgetgak',
								width : 50,
								align : "right",
								editable : true,
								edittype : "text",
								editoptions: {readonly: "readonly"},
								search : false,
								sortable : false,
								formatter : 'currency',
								formatoptions : {
									thousandsSeparator : ','
								},
								hidden : false
							}, {
								name : 'numkeicnt', //契約回数
								index : 'numkeicnt',
								width : 50,
								align : "right",
								editable : true,
								edittype : "text",
								editoptions:{readonly: "readonly"},
								search : false,
								sortable : false,
								hidden : false
							},  {
								name : 'knjUserName', //送信者
								index : 'knjUserName',
								width : 70,
								align : "left",
								editable : false,
								edittype : "text",
								search : false,
								sortable : false,
								hidden : false
							}, {
								name : 'sendTime', //送信日時
								index : 'sendTime',
								width : 110,
								align : "left",
								editable : false,
								edittype : "text",
								search : false,
								sortable : false,
								hidden : false
							},{
								name : 'apply', //審査依頼
								index : 'apply',
								width : 60,
								align : "center",
								editable : false,
								edittype : "text",
								search : false,
								sortable : false,
								hidden : false
							} , {
								name : 'itoAnkkeino', //契約番号
								index : 'itoAnkkeino',
								width : 80,
								align : "center",
								editable : false,
								edittype : "text",
								search : false,
								sortable : false,
								hidden : true
							} ],
							gridComplete : function() {
								// グリッドオブジェクト作成
								var grid = jQuery("#second_eot_contract_grid");
								var ids = grid.jqGrid('getDataIDs');

								for (var i = 0; i < ids.length; i++) {
									var rowId = ids[i];
									var rowData = $("#second_eot_contract_grid")
											.jqGrid('getRowData', rowId);
									var checkOut;
									// アクションクラスを呼び出す
									//checkOut = "<div align='center'><a id='apply-" + rowId + "' class='bt-blue bt-s popup_form' href='#'>審査申込</a></div>";
									checkOut = "<div align='center'><input type='checkbox' id='apply-" + rowId + "' class='applycheck' value='" + rowId +"' onclick='applycheckClick(" + rowId + "," + rowData.numgetgak + "," + rowData.numkeicnt + ");'/></div>";
									// 審査ボタンを追加
									grid.jqGrid('setRowData', rowId, {
										apply : checkOut
									});
								}
								
								if (grid.getGridParam('records') == 0) {
									alert("対象データがありません。");
								}
							},
							// データロード完了
							beforeProcessing : function(data) {
								//console.log("満了データ");
								//console.log(eotLocalJSON);

								if (data !== null) {
									//eotLocalJSON = data.rows;
									//console.log(eotLocalJSON);
								}
							},

							loadError : function(xhr, status, error) {
								//console.log(status);
								//console.log(error);
								// Error Handling方法を検討する必要あり
								alert("満了予定契約出力時にエラーが発生しました。" + xhr.statusText);
							}
						});
	}
	
	function applycheckClick(rowId, numgetgak, numkeicnt) {
		if ($("#apply-" + rowId).attr("checked") != "checked") {
			$("#second_eot_contract_grid").jqGrid('restoreRow', rowId);
		} else {
			$("#second_eot_contract_grid").jqGrid('editRow', rowId);
			var num_id = "#" + rowId + "_numgetgak";
			$(num_id).attr("maxlength","10");
			$(num_id).focus(function(event){
				$(num_id).val(numCommaDel($(num_id).val()));
			});
			$(num_id).blur(function(event){
				$(num_id).val(numCommaSet($(num_id).val()));
			});
		}
	}
	