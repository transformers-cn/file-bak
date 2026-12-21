jQuery(function($) {

	// 初期表示
	$("#eot_graph").css("display", "block");
	$("#application_graph").css("display", "none");
	$("#win_graph").css("display", "none");

	// 満了予定契約件数クリック時
	$('#eot_graph_id').click(function() {
		$("#eot_graph").css("display", "block");
		$("#application_graph").css("display", "none");
		$("#win_graph").css("display", "none");
		$("#eot_graph_message").html("※グラフをクリックいただくと、満了予定契約の一覧をご覧いただけます。");
		$("#eot_graph_message").css("visibility", "visible");
	});
	// 申込件数、承認率クリック時
	$('#approval_graph_id').click(function() {
		$("#application_graph").css("display", "block");
		$("#eot_graph").css("display", "none");
		$("#win_graph").css("display", "none");
		$("#eot_graph_message").css("visibility", "visible");
		$("#eot_graph_message").html("※毎月１日にデータ更新されます。");
	});
	// 成約件数、成約金額クリック時
	$('#deal_done_graph_id').click(function() {
		$("#eot_graph").css("display", "none");
		$("#application_graph").css("display", "none");
		$("#win_graph").css("display", "block");
		$("#eot_graph_message").css("visibility", "hidden");
	});
	
	
	//満了予定グラフ
	buildApplicationChart($('#tokenId').val());
	buildWinChart( $('#tokenId').val());
	buildEOTGraphData( $('#tokenId').val());
	
	
	$('#simulation_calc_btn').click(function() {
		$('#gesecond-calc .gesecond-content').slideToggle(500);
	});
	
	// 満了予定契約グリッドの出力
	buildEOTContractTable($('#tokenId').val(), $('#storeId').val());
	// 可決申込み一覧
	buildApprovedAppList($('#storeId').val(), $('#tokenId').val());
	// ステータス件数一覧
	buildApplicationStatusGridTable($('#storeId').val(), $('#tokenId').val());
	$('.ui-jqgrid-bdiv').css('height','280px');
	$('.ui-jqgrid-bdiv').css('width','auto');

	// colorboxを開く為のメソッドを呼ぶ
	popupSimpleInput();

	// リース料計算
	calcLease();
	// ローン計算
	calcLoan();
	
	reloadAppStatus();
	updateAppStatus();
	
	dashboardGrapgDpl();
	
	ChangeBorderForIE();
	
	//google analytics 対応 20140428
	var emailFont = $("#guidance").find("font");
	
	if(emailFont != "undefined" ){
		emailFont.addClass("googleEventBtn-mailclick");	
	}
	
	$(".googleEventBtn-mailclick").click(function(){
		
		sendEvents("geEventCommon","「メールアドレス」をクリック");
		
	});
	
	//google analytics 対応 20140428
	
});

function mapStatusName(status) {
	// 審査状況ｽﾃｰﾀｽ文字列吐き出し
	$('#inspection dd').each(function() {
		if ($(this).hasClass('state0')) {
			$(this).html(status);
		} else if ($(this).hasClass('state1')) {
			$(this).html(status);
		} else if ($(this).hasClass('state2')) {
			$(this).html(status);
		} else if ($(this).hasClass('state3')) {
			$(this).html(status);
		} else if ($(this).hasClass('state4')) {
			$(this).html(status);
		} else if ($(this).hasClass('state5')) {
			$(this).html(status);
		} else if ($(this).hasClass('state6')) {
			$(this).html(status);
		} else if ($(this).hasClass('state7')) {
			$(this).html(status);
		} else if ($(this).hasClass('state8')) {
			$(this).html(status);
		}
	});
}

// 数値のチェック
function isNumber(x) {
	if (typeof (x) != 'number' && typeof (x) != 'string')
		return false;
	else
		return (x == parseFloat(x) && isFinite(x));
}



function round(amt, num)
{

	amt =  Math.floor(parseFloat(amt));
	amt = Math.ceil(amt/num) * num;
	
	return amt

}


function insertComma(input)
{
	

	
	var output = input
   	if (parseFloat(input)) {
       input = new String(input); 
       var parts = input.split(".");
       parts[0] = parts[0].split("").reverse().join("").replace(/(\d{3})(?!$)/g, "$1,").split("").reverse().join("");
       output = parts.join(".");
   	}
   	

   	return output;
	

   
}

// ローンの計算

function doLoadCalc(propertyPrice,loanRate,paymentTimes)
{
	var result = new Array();
	
	//var num1 = round((parseInt(propertyPrice) * (parseFloat(loanRate) / 100)),10) +  parseInt(propertyPrice);
	var num1 = round((parseInt(propertyPrice) * (parseFloat(loanRate) * parseInt(paymentTimes)/ 1200)),10) +  parseInt(propertyPrice);
    // 第２回目以降支払月額
    var secondPayment = Math.floor((num1/paymentTimes)/100)*100;
    // 初回支払月額
    var firstPayement = num1 - (parseInt(secondPayment) * (parseInt(paymentTimes)-1));
    
    result[0] = firstPayement;
	result[1] = secondPayment;
	
	
	return result;
    


}



// リース料計算
function calcLease() {
       // 変更箇所
       $("#lease_property_price").keyup(function() {
       		  
              var propertyPrice = $('#lease_property_price').val();
              var lease_rate = $('#lease_rate').val();

              if (isNumber(propertyPrice) && isNumber(lease_rate)) {
                     var num1 = round(parseInt(propertyPrice) * (parseFloat(lease_rate) / 100),100);                   
                     $('#lease_monthly_amt').text(insertComma(num1) + "円");
              } else

              {
                     $('#lease_monthly_amt').text("");
              }

       });
       $("#lease_rate").keyup(function() {
              var propertyPrice = $('#lease_property_price').val();
              var lease_rate = $('#lease_rate').val();
              
              
              
              
              if (isNumber(propertyPrice) && isNumber(lease_rate)) {
                     console.log("リース料計算");
                     console.log(propertyPrice);
                     console.log(lease_rate);
                     var num1 = round(parseInt(propertyPrice) * (parseFloat(lease_rate) / 100),100);
                     $('#lease_monthly_amt').text(insertComma(num1) + "円");
              } else

              {
                     $('#lease_monthly_amt').text("");
              }

       });

}


// 変更箇所
function calcLoan()
{
       
       $("#loan_property_price").keyup(function() {
       
		       // 物件価格
		       var  propertyPrice = $('#loan_property_price').val();
		       // 支払回数
		       var paymentTimes = $('#loan_payment_times').val();
		       // 利率
		       var loanRate = $('#loan_rate').val();
       
       
              if (isNumber(propertyPrice) && isNumber(paymentTimes) && isNumber(loanRate)) 
               {
               
               				var  results =  doLoadCalc(propertyPrice,loanRate,paymentTimes)
                            // 初回支払
                            $('#loan_first_payment').text(insertComma(results[0]) + "円");
                            // ２回目支払
                            $('#loan_second_payment').text(insertComma(results[1]) + "円");


               } else
              {
                            // 初回支払
                            $('#loan_first_payment').text("");
                            // ２回目支払
                            $('#loan_second_payment').text("");

              
               }
              
       });
       $("#loan_payment_times").keyup(function() {
       
       		       // 物件価格
		       var  propertyPrice = $('#loan_property_price').val();
		       // 支払回数
		       var paymentTimes = $('#loan_payment_times').val();
		       // 利率
		       var loanRate = $('#loan_rate').val();
       
       
       
       
              if (isNumber(propertyPrice) && isNumber(paymentTimes) && isNumber(loanRate)) 
              {
              		        
              		        
              		        var  results =  doLoadCalc(propertyPrice,loanRate,paymentTimes)
                            // 初回支払
                            $('#loan_first_payment').text(insertComma(results[0]) + "円");
                            // ２回目支払
                            $('#loan_second_payment').text(insertComma(results[1]) + "円");



              } else
              {
                            // 初回支払
                            $('#loan_first_payment').text("");
                            // ２回目支払
                            $('#loan_second_payment').text("");

              
              }
              
       });
       
       $("#loan_rate").keyup(function() {
       
       		    // 物件価格
		       var  propertyPrice = $('#loan_property_price').val();
		       // 支払回数
		       var paymentTimes = $('#loan_payment_times').val();
		       // 利率
		       var loanRate = $('#loan_rate').val();
       
       
       
              if (isNumber(propertyPrice) && isNumber(paymentTimes) && isNumber(loanRate)) 
              {
              				
              				
              				var  results =  doLoadCalc(propertyPrice,loanRate,paymentTimes)
                            // 初回支払
                            $('#loan_first_payment').text(insertComma(results[0]) + "円");
                            // ２回目支払
                            $('#loan_second_payment').text(insertComma(results[1]) + "円");
                          



              } else
              {
                            // 初回支払
                            $('#loan_first_payment').text("");
                            // ２回目支払
                            $('#loan_second_payment').text("");

              
               }
              
       });
}






// 審査状況ステータスをマッピングする
function findStatus(status) 
{

	   console.log('findStatus');
	   console.log(status);

       var result;
       if (status == "契約確認中") {
              result = "state0";
       } else if (status == "審査中") {
              result = "state1";
       } else if (status == "契約確認済") {
              result = "state2";
       } else if (status == "再申込依頼") {
              result = "state8";
       } else if (status == "キャンセル") {
              result = "state4";
       } else if (status == "否決") {
              result = "state5";
       } else if (status == "条件付可決") {
              result = "state7";
       } else if (status == "事前可決") {
              result = "state7";
       } else if (status == "可決") {
              result = "state6";
       } else if (status == "契約済") {
              result = "state8";
       } else if (status == "保留"){
              result = "state8";
       } else 
       {
       		  result = "state4";
       }
       return result;
}




// 審査状況ステータス５件分の状況を30秒毎に更新する
function updateAppStatus() {

	var uwlist;
	var gea2 = com.ge.japan.second;

	// function(accountID,token,callback)
	gea2.request_evaluation($('#storeId').val(), $('#tokenId').val(), function(data) {
		if (data !== null && data !== 'undefined') {

			uwlist = data.rows;
			
	        for ( var i = 0; i < uwlist.length; i++) 
            {
            	if (uwlist[i] !== null) {
                                 
                                  
                                   
                                   
                                   // 申込者名更新
                                   $('#li_' + i).find('dt').text(uwlist[i].knjkeinamn);
                                   
                                   // 申込ステータス更新
                                   $('#li_' + i).find('dd').each(function() {
                                          var currentElement = $(this);
                                          if (currentElement.hasClass('state')) {
                                               
                                                 currentElement.removeClass();
                                                 currentElement.addClass('state '+ findStatus(uwlist[i]. knjhantei
                                  ) + ' kadomaru2');
                                  				 currentElement.html("");
                                  				 
                                  				 if(uwlist[i].knjhantei == "保留"){

		                                          	currentElement.html("再申込依頼");
		                                          	
		                                         }else {
                                  				 
                                                 	currentElement.html(uwlist[i].knjhantei);
                                                 
                                                 }
                                          }
                                   });
                                   
                                  
                                   
                                    // 契約書出力ボタンの編集
                                   if(uwlist[i].keiyakusyutsuryokuflg =='0')
                                   {
                                          $('#li_' + i).find('a').text("");
                                          $('#li_' + i).find('a').text("申込内容");
                                          //MOD 2014/02/14 Jiangmq For S0130038 取組条件項目追加
                                          $('#li_' + i).find('a').attr('title', uwlist[i].torikumicondtion);
                                          $('#li_' + i).find('a').attr('class', 'bt-blue bt-m popup_form');
                                          
                                          //google analytics 対応 20140428
                                          $('#li_' + i).find('a').attr('id', 'googleEventBtn-RlistLease_apply-' + i);
                                          //google analytics 対応 20140428
                                                                                    
                                          //MOD 2014/02/19 Jiangmq For 受付日、取組条件追加表示
                                          $('#li_' + i).find('a').attr('href',  'SampleRequest.do?mode=Change&ankseirino=' + uwlist[i].ankseirino + 
											"&knjStatus=0&token=" +  $('#tokenId').val() + "&anksts=" + uwlist[i].knjhantei + "&ankmosymd=" + uwlist[i].rcptdt);
                                          
                                          $('#li_' + i).find('a').tooltip();

										//google analytics 対応 20140428
										$('#googleEventBtn-RlistLease_apply-' + i).click(function(){
											var google_rid = $(this).attr("id");
											
											google_rid = google_rid.split("-RlistLease_apply-")[1];
											
											sendEvents( "geEventCommon" ,"「" + $(this).text() + "」ボタンを押下,整理番号" + uwlist[google_rid].ankseirino);	
										});
										//google analytics 対応 20140428

                                   }else if(uwlist[i].keiyakusyutsuryokuflg =='1') {
                                   		 	
                                   		  $('#li_' + i).find('a').text("");
                                          $('#li_' + i).find('a').text("契約書出力");
                                          

										  
                                          if(uwlist[i].knjhantei == "可決"){
                                            var kaketsu = true;
                                            //MOD 2014/02/14 Jiangmq For S0130038 取組条件項目追加
                                          	$('#li_' + i).find('a').attr('title', uwlist[i].torikumicondtion);
                                          	$('#li_' + i).find('a').attr('class', 'bt-blue bt-m popup_form kaketsu');
											  var button = $('#li_' + i).find('a');
	                                          /*button.tooltip({
	                                          	open : function(event, ui) {
	                                          		if (kaketsu) {
	                                          			ui.tooltip.css("color", "red");
	                                          		}
	                                          	}
	                                          });*/
	                                          button.tooltip({
	                                          	position: {
										            my: "left+5 center",
										            at: "right center"
										        }
	                                          });
                                          }else {
                                          	//MOD 2014/02/14 Jiangmq For S0130038 取組条件項目追加
                                          	$('#li_' + i).find('a').attr('title', uwlist[i].torikumicondtion);
                                          	$('#li_' + i).find('a').attr('class', 'bt-blue bt-m popup_form');
                                          	var button = $('#li_' + i).find('a');
	                                          button.tooltip({
	                                          	position: {
										            my: "left+5 center",
										            at: "right center"
										        }
	                                          });
                                          }
                                          
                                          //google analytics 対応 20140428
                                          $('#li_' + i).find('a').attr('id', 'googleEventBtn-RlistLease_apply-' + i);
                                          //google analytics 対応 20140428
                                          
                                          //MOD 2014/02/19 Jiangmq For 受付日、取組条件追加表示
                                          $('#li_' + i).find('a').attr('href',  'SampleRequest.do?mode=Change&ankseirino=' + uwlist[i].ankseirino + 
											"&knjStatus=0&token=" +  $('#tokenId').val()+ "&anksts=" + uwlist[i].knjhantei + "&ankmosymd=" + uwlist[i].rcptdt);
                                          

                                          $('#li_' + i).find('a').tooltip();
                                          
                                          
										//google analytics 対応 20140428
										$('#googleEventBtn-RlistLease_apply-' + i).click(function(){
											var google_rid = $(this).attr("id");
											
											google_rid = google_rid.split("-RlistLease_apply-")[1];
											
											sendEvents( "geEventCommon" ,"「" + $(this).text() + "」ボタンを押下,整理番号" + uwlist[google_rid].ankseirino);	
										});
										//google analytics 対応 20140428
                                          
                                   
                                   }
                                   
                                   // 審査中の場合は、ボタンを非表示
                                   
                            	　　if(uwlist[i].knjhantei == "審査中")
                           			{
                           				 $('#li_' + i).find('a').css("display", "none");
                           		
                           	
                           			}else
                           			{
                           				 $('#li_' + i).find('a').css("display", "block");
                           
                            		}
                            		
                            		popupSimpleInput();
                         }                                      
                     }
	

		}
	
	//条件付可決の色設定
	$('.state7').css("backgroundImage","none");
	$('.state7').css("background","#32cd32");
	});
}

// 審査状況ステータス５件分再読み込みする
function reloadAppStatus() {
	var uwlist;
	var url = "UWList.do?token=" + $('#tokenId').val();
	
	$("#inspection_ul").children().remove();
	$("#inspsection_loading").html('読み込み中.. ');

       $.getJSON(url, function(data) {
       
              //if (data !== null) {
              if (data !== null && data !== 'undefined') {

                     uwlist = data.rows;
             
                     // データはGETでJSONで取得する
                     for ( var i = 0; i < uwlist.length; i++) {
                         if (uwlist[i] !== null) {
                            
                            var outputText;
                            var status = uwlist[i].knjhantei;
                            
                            if(uwlist[i].keiyakusyutsuryokuflg =='1')
                            {
                            	outputText ='契約書出力';
                            
                            }else if(uwlist[i].keiyakusyutsuryokuflg =='0')
                           	{
                           	    outputText ='申込内容';
                           	}
                            
                            var list_item = $('<li/>', {
                                   // 整理番号、Web受付番号をセットする
                                   'id' : 'li_' + i,
                                   'class' : 'kadomaru shadow2'
                            });

                            var dl = $('<dl/>', {

                            });
                            // 申込者
                            var dt = $('<dt/>', {
                                   'text' : uwlist[i].knjkeinamn
                            });
                            // 申込ステータス
                            var dd = $('<dd/>', {
                                   'class' : 'state '+ findStatus(uwlist[i].knjhantei
                            ) +' kadomaru2'
                            });
                            var ddout = $('<dd/>', {
                                   'class' : 'output'
                            });
                            var anchor = $('<a/>', {
                                   'class' : 'bt-blue bt-m popup_form',
                                   'text' : outputText,
                                   
                                   // XXXX.do に変更する必要あり
                                   'href' : 'SampleRequest.do?mode=Change&ankseirino=' + uwlist[i].ankseirino + 
											"&knjStatus=0&token=" +  $('#tokenId').val()
                            });
                            
                            dt.remove();
                            dl.remove();
                            ddout.remove();
                            

                            if(status =="保留")
                            {
                            	status = "再申込依頼";
                            }
                            
                            dd.html(status);
                            
                            
                            
                            dl.append(dt);
                            dl.append(dd);                                     	
                            dl.append(ddout);
                            
                            ddout.append(anchor);
                            
                            list_item.append(dl);
                            $('#inspection_ul').append(list_item);
                            
                            
                            if(uwlist[i].keiyakusyutsuryokuflg =='0')
                            {
                            	$('#li_' + i).find('a').text("");
                            	$('#li_' + i).find('a').text("申込内容");
                            	//MOD 2014/02/14 Jiangmq For S0130038 取組条件項目追加
                            	$('#li_' + i).find('a').attr('title', uwlist[i].torikumicondtion);
                            	$('#li_' + i).find('a').attr('class', 'bt-blue bt-m popup_form');
                            }
                            else if(uwlist[i].keiyakusyutsuryokuflg =='1')
                            {
	                            
	                            if(status =="可決"){
									var kaketsu = true;
									//MOD 2014/02/14 Jiangmq For S0130038 取組条件項目追加
	                                $('#li_' + i).find('a').attr('title', uwlist[i].torikumicondtion);
	                                $('#li_' + i).find('a').attr('class', 'bt-blue bt-m popup_form kaketsu');
									var button = $('#li_' + i).find('a');
		                            /*button.tooltip({
		                            open : function(event, ui) {
		                            	if (kaketsu) {
		                            		ui.tooltip.css("color", "red");
		                            	}
		                            }
		                            });*/

									button.tooltip({
		                            	position: {
								            my: "left+5 center",
								            at: "right center"
								        }
		                            });
                           
	                            }else {
	                            	//MOD 2014/02/14 Jiangmq For S0130038 取組条件項目追加
	                                $('#li_' + i).find('a').attr('title', uwlist[i].torikumicondtion);
	                                $('#li_' + i).find('a').attr('class', 'bt-blue bt-m popup_form');
	                                                                          	var button = $('#li_' + i).find('a');
                                      button.tooltip({
                                      	position: {
								            my: "left+5 center",
								            at: "right center"
								        }
                                      });
	                                
	                                
	                            }
	                            

	                        }
	                        $('#li_' + i).find('a').tooltip();
                            
                            if(uwlist[i].knjhantei == "審査中")
                           	{
                           	   
                           		$('#li_' + i).find('a').css("display", "none");
                           		
                           	}else
                           	{
                           		$('#li_' + i).find('a').css("display", "block");
                            }
                                        
                            $("#inspsection_loading").html("");
  
                           // mapStatusName(uwlist[i].knjhantei);
                           
                           $("#inspection ul dl").css("padding","8px 4px");
                           popupSimpleInput();
                     	}
                     }
              }else
              {
              	// 0件の場合
              	$("#inspsection_loading").html('データが存在しません。');
              	$("#inspsection_loading").css("left","10px");
              
              }
		//条件付可決の色設定
		$('.state7').css("backgroundImage","none");
		$('.state7').css("background","#32cd32");
       }).fail(function(xhr, status, error) {
              console.log("error: " + error);
       });
       
}




// 簡単申込み、契約書出力のポップアップ表示する
function popupSimpleInput() {

       $('.popup_form').colorbox({
              iframe : true,
              overlayClose : false,
              width : '980px',
              height : '90%',
              initialWidth : '980px',
              initialHeight : '90%',
              close : '&#10006;閉じる',
              transition : 'fade',
              onOpen : function() {
                     $('#colorbox').addClass('Open');
                     $('#gesecond-calc .gesecond-content').hide();
                     $('#gesecond-calc').removeClass().addClass($(this).attr('calcState'));
              },
              onComplete : function() {
                     $('#colorbox').removeClass('Open');
                     $('#colorbox').addClass('Complete');
              },
              onClosed : function() {
                    $('#lease_monthly_amt').html('');
					$('#loan_first_payment').html('');
					$('#loan_second_payment').html('');
					document.getElementById('lease_rate').value = "";
					document.getElementById('lease_property_price').value = "";
					document.getElementById('loan_property_price').value = "";
					document.getElementById('loan_payment_times').value = "";
					document.getElementById('loan_rate').value = "";
              
                    $('#colorbox').removeClass('Complete');
              }
       });
       $('#cboxTitle').after('<div id="cboxFooter"><button type="button" class="cboxClose">&#10006;閉じる</button></div>');
       $('#gesecond-calc').insertAfter('#cboxTitle');
       $('#gesecond-calc .gesecond-content').hide();

       // 変更箇所
	/*$('#gesecond-calc .gesecond-calcSwitch input:radio').change(function() {
		$('#gesecond-calc .gesecond-content').removeClass('gesecond-calcLease gesecond-calcLoan').addClass($('#gesecond-calc .gesecond-calcSwitch input:radio:checked').val());
	});*/
	
	$('#cboxFooter .cboxClose').click(function() {

		$.colorbox.close();
	});
	
  
}

//ダッシュポートグラフ制御
function dashboardGrapgDpl(){
	var dashboardflag = document.getElementById("dashboardflg").value;
	
	if (dashboardflag !== '2'){
		$('#approval_graph_id').css("display","none");
		$('#deal_done_graph_id').css("display","none");
	
	}
	

}

function ChangeBorderForIE(){

	if(window.ActiveXObject){
	    $('#guidance').css("background","none");
	    $('#guidance').css("border","#ccc 1px solid");
  
	}
	
}