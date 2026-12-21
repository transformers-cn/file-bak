function buildGUTable() {

	var subdata = [ {
		contractStatus : "解約番号",
		propertyNumber : "20001",
		contractAmt : "10001",
		propertyName : "コピー機",
		location : "大阪府　堺市",
		productNumber : "1001",
		productType : "A00012",
		makerName : "富士通"
	} ];

	jQuery("#second_contract_grid").jqGrid({
		datatype : "json",
		url : '/SecondContractList',
		loadonce : true,
		height : 'auto',
		caption : "契約一覧",
		rowNum : 10,
		pager : '#second_contract_gridPager',
		rowList : [ 10, 20, 30 ],
		viewrecords : true,

		colNames : [ '契約ステータス', '契約番号', '契約者様名', '代表物件', '契約金額', '月額リース料', '想定残高', '回数', '満了予定日' ],
		colModel : [ {
			name : 'contractStatus',
			index : 'contractStatus',
			width : 100,
			align : "left",
			editable : false,
			edittype : "text"
		}, {
			name : 'contractNumber',
			index : 'contractNumber',
			width : 80,
			align : "left",
			editable : false,
			edittype : "text"
		}, {
			name : 'contractor',
			index : 'contractor',
			width : 80,
			align : "left",
			editable : false,
			edittype : "text"
		}, {
			name : 'property',
			index : 'property',
			width : 100,
			align : "left",
			editable : false,
			edittype : "text"
		}, {
			name : 'contractAmt',
			index : 'contractAmt',
			width : 80,
			align : "left",
			editable : false,
			edittype : "text",
			formatter : 'currency',
			formatoptions : {
				prefix : '(￥',
				suffix : ')',
				thousandsSeparator : ','
			}

		}, {
			name : 'leaseAmt',
			index : 'leaseAmt',
			width : 80,
			align : "right",
			editable : false,
			edittype : "text",
			formatter : 'currency',
			formatoptions : {
				prefix : '(￥',
				suffix : ')',
				thousandsSeparator : ','
			}
		}, {
			name : 'balance',
			index : 'balance',
			width : 80,
			align : "right",
			editable : false,
			edittype : "text",
			formatter : 'currency',
			formatoptions : {
				prefix : '(￥',
				suffix : ')',
				thousandsSeparator : ','
			}
		}, {
			name : 'times',
			index : 'times',
			width : 40,
			align : "right",
			editable : false,
			edittype : "text"
		}, {
			name : 'eotDate',
			index : 'eotDate',
			width : 100,
			align : "right",
			editable : false,
			edittype : "text"
		} ],
		multiselect : true,
		subGrid : true,
		subGridRowExpanded : function(subgrid_id, row_id) {
			var subgrid_table_id;
			subgrid_table_id = subgrid_id + "_t";
			jQuery("#" + subgrid_id).html("<table id='" + subgrid_table_id + "' class='scroll'></table>");
			jQuery("#" + subgrid_table_id).jqGrid({
				data : subdata,
				height : 'auto',
				datatype : "local",
				multiselect : false,
				caption : 'NA',
				colNames : [ 'ステータス', '物件番号', '契約金額', '物件名', '設置先住所', '製造番号', '型式', 'メーカー名' ],
				colModel : [ {
					name : 'contractStatus',
					index : 'contractStatus',
					width : 80,
					align : "left",
					editable : false,
					edittype : "text"
				}, {
					name : 'propertyNumber',
					index : 'propertyNumber',
					width : 80,
					align : "left",
					editable : false,
					edittype : "text"
				}, {
					name : 'contractAmt',
					index : 'contractAmt',
					width : 80,
					align : "right",
					editable : false,
					edittype : "text",
					formatter : 'currency',
					formatoptions : {
						prefix : '(￥',
						suffix : ')',
						thousandsSeparator : ','
					}
				}, {
					name : 'propertyName',
					index : 'propertyName',
					width : 80,
					align : "left",
					editable : false,
					edittype : "text"
				}, {
					name : 'location',
					index : 'location',
					width : 100,
					align : "left",
					editable : false,
					edittype : "text"
				}, {
					name : 'productNumber',
					index : 'productNumber',
					width : 80,
					align : "right",
					editable : false,
					edittype : "text"
				}, {
					name : 'productType',
					index : 'productType',
					width : 80,
					align : "right",
					editable : false,
					edittype : "text"
				}, {
					name : 'makerName',
					index : 'makerName',
					width : 80,
					align : "right",
					editable : false,
					edittype : "text"
				} ],

			});
		},

		beforeSelectRow : function(rowid, e) 
		{
			populateSelected(rowid);
			jQuery("#second_contract_grid").jqGrid('resetSelection');
			return (true);
		}

	});
	jQuery("#second_contract_grid").jqGrid('navGrid', '#second_contract_gridPager', {
		add : false,
		del : false,
		edit : false,
		position : 'right'
	});

	jQuery("#second_contract_grid").jqGrid('filterToolbar', {
		stringResult : true,
		searchOnEnter : false,
		defaultSearch : "cn"
	});
	var myGrid = $("#second_contract_grid");
	$("#cb_" + myGrid[0].id).hide();

}


// 選択された行をマッピングする
function populateSelected(rowid)
{
	var r = jQuery("#second_contract_grid").getRowData(rowid);
	
	// 契約番号のマッピング
	$('#gu_contract_number').val(r.contractNumber);
	// 解約損害金のマッピング
	$('#gu_penalty').val(r.balance);
	
	console.log(r);
}



