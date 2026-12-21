


/**
* 
 * 概要:満了予定件数グラフのデータ表示 引数：グラフオブジェクト,取扱店ID,トークン
* 
 */
function buildEOTGraphData( token) {
	var url = "EOTList.do?token=" + token;
	$.getJSON(url, function(data) {
		if (data !== null) {
			drawEOTChart(data);
		}
	}).fail(function(xhr, status, error) {
		console.log("error: " + error);
	});

}
/**
* 
 * 概要:満了予定件数作成 引数：JSONデータ
* 
 */
function drawEOTChart(data) {

		var colors = [
		   '#4572A7', 
		   '#98A5FA', 
		   '#89A54E', 
		   '#80699B', 
		   '#3D96AE', 
		   '#DB843D', 
		   '#92A8CD', 
		   '#A47D7C', 
		   '#B5CA92'
		];
		Highcharts.getOptions().colors = Highcharts.map(colors, function(color) {
		   return {
		       radialGradient: { cx: 0.5, cy: 0.3, r: 0.7 },
		       stops: [
		           [0, color],
		           [1, Highcharts.Color(color).brighten(-0.3).get('rgb')]
		       ]
		   };
		});
		var eot_graphChart;
		eot_graphChart = new Highcharts.Chart({
              chart : {
                     renderTo : 'eot_graph',
                     type : 'column'
              },
              title : {
                     text : ''
              },
              subtitle : {
                     text : ''
              },
              credits : {
                     enabled : false
              },
              xAxis : {
                     categories : data.xData,
                     tickmarkPlacement : 'on',
                     title : {
                            enabled : false
                     }
              },
              yAxis : {
              		 min: 0,
              		 minTickInterval:1,  
                     title : {
                            text : '契約数'
                     },
                     labels : {
                            formatter : function() {
                                   return Highcharts.numberFormat(this.value,0);
                            }
                     }
              },
              series : [

              {
                     name : '一次リース',
                     data : data.yData1


              }, {
                     name : '再リース',
                     data : data.yData2
              } ],
              tooltip : {
                     shared : true,
                     valueSuffix : ''
              },
              plotOptions : {
                     area : {
                            stacking : 'normal',
                            lineColor : '#666666',
                            lineWidth : 1,
                            marker : {
                                   lineWidth : 1,
                                   lineColor : '#666666'
                            }
                     },
                     series : {
                            cursor : 'pointer',
                            point : {
                                   events : {
                                          click : function(event) {
                                          	
                                                 {
                                                        console.log("グラフクリックされた");
                                                        console.log(this.series.name);
                                                        console.log(this.category);
                                                        if($.trim(this.series.name) == "再リース" && $.trim(this.category) == "半年以内")
                                                        {
                                                        	// 検索対象の値をセットする必要あり
                                                        	$('#eot_area').trigger('click');
                                                        	$('#gs_anksts_a').val('再リース中');
                                                        	$('#gs_manriobishitei').val('半年以内');                                                                                                
                                                        	$('#second_eot_contract_grid')[0].triggerToolbar();
                                                        	
                                                        	//google analytics 対応 20140428
															sendEvents("geEventCommon","「再リース・半年以内グラフ」をクリック");
															//google analytics 対応 20140428
                                                        } 

                                                        if($.trim(this.series.name) == "再リース" && $.trim(this.category) == "半~1年以内")
                                                        {
                                                        
                                                        
                                                        	// 検索対象の値をセットする必要あり
                                                        	$('#eot_area').trigger('click');
                                                        	$('#gs_anksts_a').val('再リース中');
                                                        	$('#gs_manriobishitei').val('半~1年以内');                                                                                                
                                                        	$('#second_eot_contract_grid')[0].triggerToolbar();

                                                        	//google analytics 対応 20140428
															sendEvents("geEventCommon","「再リース・半～1年以内グラフ」をクリック");
															//google analytics 対応 20140428

                                                        } 
                                                        if($.trim(this.series.name) == "再リース" && $.trim(this.category) == "1~2年以内")
                                                        {
                                                        
                                                        　　
                                                        	// 検索対象の値をセットする必要あり
                                                        	$('#eot_area').trigger('click');
                                                        	$('#gs_anksts_a').val('再リース中');
                                                        	$('#gs_manriobishitei').val('1~2年以内');                                                                                                
                                                        	$('#second_eot_contract_grid')[0].triggerToolbar();
                                                        
                                                        	//google analytics 対応 20140428
															sendEvents("geEventCommon","「再リース・1～2年以内グラフ」をクリック");
															//google analytics 対応 20140428
                                                        
                                                        }
                                                        
                                                        if($.trim(this.series.name) == "再リース" && $.trim(this.category) == "2~3年以内")
                                                        {
                                                        
                                                         	// 検索対象の値をセットする必要あり
                                                        	$('#eot_area').trigger('click');
                                                        	$('#gs_anksts_a').val('再リース中');
                                                        	$('#gs_manriobishitei').val("2~3年以内");                                                                                                
                                                        	$('#second_eot_contract_grid')[0].triggerToolbar();
                                                        
                                                        	//google analytics 対応 20140428
															sendEvents("geEventCommon","「再リース・2～3年以内グラフ」をクリック");
															//google analytics 対応 20140428
                                                      
                                                        }
                                                        
                                                      	if($.trim(this.series.name) == "一次リース" && $.trim(this.category) == "半年以内")
                                                        {
                                                        	
                                                        	//google analytics 対応 20140428
															sendEvents("geEventCommon","「一次リース・半年以内グラフ」をクリック");
															//google analytics 対応 20140428
                        
                                                         	// 検索対象の値をセットする必要あり
                                                        	$('#eot_area').trigger('click');
                                                        	
                                       						var myfilter = {
																"groupOp": "AND",
															    "groups":[
															    	{
															    		"groupOp": "OR",
															    		"rules": [{
																			"field": "manriobishitei",
																			"op":"eq",
																			"data":"半年以内"
																		}]
																	},
															    	{
																    	"groupOp": "OR",
																    	"rules": [{
																    		"field": "anksts_a",
																    		"op": "eq",
																    		"data": "一次リース中"
																    	},
																    	{
																    		"field": "anksts_a",
																    		"op": "eq",
																    		"data":"一次部分解約有"
																    	}]
															    	}
															    ]
															 };
                                       
                                                                             	
															var grid = $("#second_eot_contract_grid");
                                                        　　grid[0].p.search = true;
															$.extend(grid[0].p.postData,{filters:JSON.stringify(myfilter)});
															grid.trigger("reloadGrid"); 
															 
                                                            document.getElementById('gs_manriobishitei').selectedIndex = 0;
                                                            document.getElementById('gs_anksts_a').selectedIndex = 0;  
                                                      
                                                        }
                                                        
                                                      	if($.trim(this.series.name) == "一次リース" && $.trim(this.category) == "半~1年以内")
                                                        {
                                                        	
                                                        	//google analytics 対応 20140428
															sendEvents("geEventCommon","「一次リース・半～1年以内グラフ」をクリック");
															//google analytics 対応 20140428
                        
                                                         	// 検索対象の値をセットする必要あり
                                                        	$('#eot_area').trigger('click');
                                                        	
                                       						var myfilter = {
																"groupOp": "AND",
															    "groups":[
															    	{
															    		"groupOp": "OR",
															    		"rules": [{
																			"field": "manriobishitei",
																			"op":"eq",
																			"data":"半~1年以内"
																		}]
																	},
															    	{
																    	"groupOp": "OR",
																    	"rules": [{
																    		"field": "anksts_a",
																    		"op": "eq",
																    		"data": "一次リース中"
																    	},
																    	{
																    		"field": "anksts_a",
																    		"op": "eq",
																    		"data":"一次部分解約有"
																    	}]
															    	}
															    ]
															 };
                                       
                                                                             	
															var grid = $("#second_eot_contract_grid");
                                                        　　grid[0].p.search = true;
															$.extend(grid[0].p.postData,{filters:JSON.stringify(myfilter)});
															grid.trigger("reloadGrid");
															
                                                            document.getElementById('gs_manriobishitei').selectedIndex = 0;
                                                            document.getElementById('gs_anksts_a').selectedIndex = 0;  
	                                                        //$('#gs_anksts_a').val('');
	                                                        //$('#gs_manriobishitei').val('');  
                                                      
                                                        }
                                                        if($.trim(this.series.name) == "一次リース" && $.trim(this.category) == "1~2年以内")
                                                        {
                                                        	
                                                        	//google analytics 対応 20140428
															sendEvents("geEventCommon","「一次リース・1～2年以内グラフ」をクリック");
															//google analytics 対応 20140428
                                                        	
                                                        	// 検索対象の値をセットする必要あり
                                                        	$('#eot_area').trigger('click');
															var myfilter = 
															   {
															    "groupOp":"AND",
															    "rules":[{"field":"manriobishitei","op":"eq","data":"1~2年以内"}],
															    "groups":[
															         {
															             "groupOp":"OR",
															             "rules":[{"field":"anksts_a","op":"eq","data":"一次リース中"},
															             		  {"field":"anksts_a","op":"eq","data":"一次部分解約有"}
															             
															             ]
															             
															         }
															     ]
															}                                                     	
															var grid = $("#second_eot_contract_grid");
                                                        　　	grid[0].p.search = true;
															$.extend(grid[0].p.postData,{filters:JSON.stringify(myfilter)});
															grid.trigger("reloadGrid");  
															
                                                            document.getElementById('gs_manriobishitei').selectedIndex = 0;
                                                            document.getElementById('gs_anksts_a').selectedIndex = 0;
	                                                        //$('#gs_anksts_a').val('');
	                                                        //$('#gs_manriobishitei').val('');  
                                                        }
                                                        if($.trim(this.series.name) == "一次リース" && $.trim(this.category) == "2~3年以内")
                                                        {
                                                        
                                                        	//google analytics 対応 20140428
															sendEvents("geEventCommon","「一次リース・2～3年以内グラフ」をクリック");
															//google analytics 対応 20140428
                                                        
                                                        	// 検索対象の値をセットする必要あり
                                                        	$('#eot_area').trigger('click');
															var myfilter = 
															   {
															    "groupOp":"AND",
															    "rules":[{"field":"manriobishitei","op":"eq","data":"2~3年以内"}],
															    "groups":[
															         {
															             "groupOp":"OR",
															             "rules":[{"field":"anksts_a","op":"eq","data":"一次リース中"},
															             		  {"field":"anksts_a","op":"eq","data":"一次部分解約有"}
															             
															             ]
															             
															         }
															     ]
															}                                                     	
                                                        	
                                                        	
                                                        	
															
															var grid = $("#second_eot_contract_grid");
															
															
                                                        	
                                                        　　grid[0].p.search = true;
															$.extend(grid[0].p.postData,{filters:JSON.stringify(myfilter)});
															grid.trigger("reloadGrid");  
															
                                                        	
                                                        	
                                                        
                                                            document.getElementById('gs_manriobishitei').selectedIndex = 0;
                                                            document.getElementById('gs_anksts_a').selectedIndex = 0;
	                                                        //$('#gs_anksts_a').val('');
	                                                        //$('#gs_manriobishitei').val('');  
                                                      
                                                        }
                                                        

                                                        
                                                        
                                                        
                                                       
                                                       
                                                        
                                                 }
                                          }
                                   },
                                   marker : {
                                          lineWidth : 1
                                   }
                            }
                     }
              }
       });

       console.log("満了グラフ");

}

/**
* 
 * 概要:成約件数、金額グラフ作成 引数：取扱店コード、トークン
* 
 */
function buildWinChart(token) {

       var url = "WinData.do?token=" + token;
       // 成約件数、成約金額のデータ取得
       $.getJSON(url, function(data) {

              console.log(data);
              if (data !== null) {
                     drawWinChart(data);

              }
       }).fail(function(xhr, status, error) {
              console.log("error: " + error);
       });

}

/**
* 
 * 概要:成約件数、金額グラフ作成 引数：JSONデータ
* 
 */
function drawWinChart(data) {

		var colors = [
		   '#4572A7', 
		   '#98A5FA', 
		   '#89A54E', 
		   '#80699B', 
		   '#3D96AE', 
		   '#DB843D', 
		   '#92A8CD', 
		   '#A47D7C', 
		   '#B5CA92'
		];
		Highcharts.getOptions().colors = Highcharts.map(colors, function(color) {
		   return {
		       radialGradient: { cx: 0.5, cy: 0.3, r: 0.7 },
		       stops: [
		           [0, color],
		           [1, Highcharts.Color(color).brighten(-0.3).get('rgb')]
		       ]
		   };
		});
       var win_graphChart = new Highcharts.Chart({
              chart : {
                     zoomType : 'xy',
                     renderTo : 'win_graph',
                     type : 'column'
              },
              title : {
                     text : ''
              },
              credits : {
                     enabled : false
              },
              xAxis : [ {
                     categories :  data.xData
              } ],
              yAxis : [ { // Primary yAxis
              		 min: 0,
              		 minTickInterval:1,  
                     labels : {
                            format : '{value}'
                     },
                     title : {
                            text : '成約件数'
                     }
              }, { // Secondary yAxis
                     title : {
                            text : '成約金額（税抜）'
                     },
                     min: 0,
              		 minTickInterval:1,  
                     labels : {
                     		formatter:function()
                     		{
                     			return Highcharts.numberFormat(this.value,0,'',',')
                     		}
                     
                            
                     },
                     opposite : true
              } ],
              tooltip : {
                     shared : true
              },
              legend : {
                     layout : 'vertical',
                     align : 'left',
                     x : 120,
                     verticalAlign : 'top',
                     y : 0,
                     floating : true
              },

              series : [

              {
                     name : "成約件数",
                     data : data.yData1

              }, {
                     name : "成約金額",
                     data : data.yData2,
                     type : 'spline',
                     yAxis : 1

              }

              ]
       });

}

/**
* 
 * 概要:申込件数、承認率グラフデータ表示
* 引数： トークン
* 
 */
function buildApplicationChart(token) {

       var url = "ApproveData.do?token=" + token;
       // 成約件数、成約金額のデータ取得
       $.getJSON(url, function(data) {
              console.log("申込件数、承認率");
              if (data !== null) {
                     drawApplicationChart(data);
              }
       }).fail(function(xhr, status, error) {
              console.log("error: " + error);
       });

}


/**
* 
 * 概要:申込件数、承認率 グラフ作成
* 引数：JSONデータ
* 
 */
function drawApplicationChart(data) 
{
       	var colors = [
		   '#4572A7', 
		   '#98A5FA', 
		   '#89A54E', 
		   '#80699B', 
		   '#3D96AE', 
		   '#DB843D', 
		   '#92A8CD', 
		   '#A47D7C', 
		   '#B5CA92'
		];
		Highcharts.getOptions().colors = Highcharts.map(colors, function(color) {
		   return {
		       radialGradient: { cx: 0.5, cy: 0.3, r: 0.7 },
		       stops: [
		           [0, color],
		           [1, Highcharts.Color(color).brighten(-0.3).get('rgb')]
		       ]
		   };
		});
       var app_graphChart = new Highcharts.Chart({
              chart : {
                     zoomType : 'xy',
                     renderTo : 'application_graph',
                     type : 'column',
                     //Add by sunjiayang for GEA3 No10.ダッシュボードの件数の軸は整数の目盛に変更（現在は0.5カウントの目盛）・率の軸の最大目盛は100%に（現在は125%）2014/05/07
                     alignTicks: false
              },
              title : {
                     text : ''
              },
              credits : {
                     enabled : false
              },

              xAxis : [ {
                     categories : data.xData
              } ],
              yAxis : [ { // Primary yAxis
                     //Add by sunjiayang for GEA3 No10.ダッシュボードの件数の軸は整数の目盛に変更（現在は0.5カウントの目盛）・率の軸の最大目盛は100%に（現在は125%）2014/05/07
              		 minTickInterval:5,
              		 
                     labels : {
                            format : '{value}'
                     },
                     title : {
                            text : '申込件数'
                     }
              }, { // Secondary yAxis
              
              		  min: 0,     
   					  max: 100,
              		 
              		 
                     title : {
                            text : '承認率'
                     },
                     labels : {
                     		formatter: function() {
            
               					return this.value + "%";
            
        					}

                     },
                     opposite : true
              } ],
              tooltip : {
                     shared : true
                     
              },
              legend : {
                     layout : 'vertical',
                     align : 'left',
                     x : 120,
                     verticalAlign : 'top',
                     y : 0,
                    
                     floating : true
              },
              
              series : [
                            {
                                   name : "申込件数",
                                   data : data.yData1

                            }, {
                                   name : "承認率",
                                   data : data.yData2,
                                   type : 'spline',
                                   yAxis : 1
                            }
              ]
});
}


