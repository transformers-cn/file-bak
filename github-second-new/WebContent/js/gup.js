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
				var numsotzango = rowData.numsotzango;
				var name = rowData.knjkeinam;
				
				if (!numReg.test(num_val)||num_val==0){
					alert($(this).val() + "件目の月額に誤りがあります。正しい内容に変更後、再申込をお願いします。");
					numgetgaks = "";
					checkFlg = true;
					return;
				}
				if (numgetgaks == "") {
					numgetgaks = num_val;
				} else {
					numgetgaks += "," + num_val;
				}
				
/* 				if (!numReg.test(rowData.numkeicnt)){
					alert("第" + $(this).val() + "件のレコードの契約回数が不正です！数字を入力ください！");
					numkeicnts = "";
					checkFlg = true;
					return;
				} */
				if (numkeicnts == "") {
					numkeicnts = num_select_val;
				} else {
					numkeicnts += "," + num_select_val;
				}
				
				if (num_select_val != '' && num_select_val != '0' 
					&& num_val != '' && num_val != '0'
					&& numsotzango != '' && numsotzango != '0'
					&& parseInt(numsotzango)/(parseInt(num_val)*parseInt(num_select_val)) >= 0.5 ){
					alert(name + "様のお申し込みについてリース総額が想定残高の2倍以上になるようにお申し込みください。");
					numgetgaks = "";
					checkFlg = true;
					return;
				}
			});
			if (checkFlg) {
				return;
			}
			
			$(".applycheck:checked").each(function(){
				$(this).parent().html("申込中");
			});
			
			recordCnt = 0;
	 		$.ajax({
				url: "PreApplyApp.do",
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
	});
	
	function goToTopPage(isSyanai){
		var gupFlg = "";
		$("#gupcheckbox:checked").each(function(){
			gupFlg = "0";
		});
		$.ajax({
			url: "PreApplyApp.do",
			type: "POST",
			dataType: "json",
			data: {
				mode : "close",
				gupFlg : gupFlg
			},
			success: function(data, textStatus){
				if (isSyanai) {					
					window.location = "gohomeview.do?mode=";
				}else{					
					window.location = "gohome.do?mode=";
				}
			},
			error: function(xhr, textStatus, errorThrown){
			  // エラー処理c
			  console.log(errorThrown);
			}
	  });
	}
	
	// 満了契約一覧
	function buildEOTContractTable(storeCode) {
		// JSONオブジェクト格納
		var eotLocalJSON;

		jQuery("#second_eot_contract_grid")
				.jqGrid(
						{
							datatype : "json",
							url : 'EOTContract.do?storeCode=' + storeCode,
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
							colNames : [ '契約者名', '住所', '電話番号', '物件名（代表）','想定残高',
							             '支払完了', '月額', '回数', '審査申込' , '契約番号'],
							colModel : [ {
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
								name : 'knjjusho', //住所
								index : 'knjjusho',
								width : 120,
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
								name : 'numsotzango', //想定残高 
								index : 'numsotzango',
								width : 80,
								align : "right",
								editable : false,
								edittype : "text",
								search : false,
								sortable : false,
								formatter : 'currency',
								formatoptions : {
									thousandsSeparator : ','
								},
								hidden : false
							}, {
								name : 'ankkanym', //支払完了
								index : 'ankkanym',
								width : 70,
								align : "right",
								editable : false,
								edittype : "text",
								search : false,
								sortable : false
							}, {
								name : 'numgetgak', //月額 
								index : 'numgetgak',
								width : 80,
								align : "right",
								editable : true,
								edittype : "text",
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
								edittype : "select",
								editoptions:{value:"12:12;24:24;36:36;48:48;60:60;72:72;84:84;96:96;108:108"},
								search : false,
								sortable : false,
								hidden : false
							}, {
								name : 'apply', //審査依頼
								index : 'apply',
								width : 80,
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
									window.location = "gohome.do?mode=";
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
	