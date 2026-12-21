/**
*
* File Name: CampaignA05.js (リース計算便利シート)
*　　　　 
* Created: 2016/06/13
* Original Author: tangming
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/06/13		tangming		新規作成
**/


$(function(){

	//初期化入力項目の色を設定する
	//月額--monthlease
	$('#monthlease').css('border-color', '');
	$('#monthlease').css('background-color', '#D0D0D0');
	$("#monthlease").attr({ unselectable: 'on' });
	$("#monthlease").attr({ readonly: 'true' });    //add readonly// $("#ID").attr({ readonly: 'true' });
	$("#monthlease").css({color:"red"});
	//$("#id").removeAttr("readonly");    //delete readonly
	//物件価格---propertyprice
	$('#propertyprice').css('border-color', 'blue');
	//料率--rate
	$('#rate').css('border-color', 'blue');

	
	$('#propertyprice').css('background-color', '');
	$('#rate').css('background-color', '');
	
	setpageOnload();
	
	$('#A05FormSelect').change(function(){
		setpage();
	});
	//計算btn onclick
	$('#commitCampaignA05Form').click(function(){
		//月額--monthlease
		var monthleaseVal = $("#monthlease").val();
		//物件価格---propertyprice
		var propertypriceVal = $("#propertyprice").val();
		//料率--rate
		var rateVal = $("#rate").val();

		//プルダウン値
		var checkValue=$("#A05FormSelect").val();

		//月額リース料を選択された
		if(checkValue=="1"){
			//物件価格---propertyprice
			if(!checkTextboxNull(document.getElementById('propertyprice'))){
				//$('#propertyprice').val("");
				return alert("物件価格をいれてください");
			}else{
				if(!$.isNumeric(propertypriceVal.replace(/,/g, ""))){
					return alert("物件価格は半角数字をいれてください");
				}else{
					
				}
			}
			//料率--rate
			if(!checkTextboxNull(document.getElementById('rate'))){
				//$('#rate').val("");
				return alert("料率をいれてください");
			}else{
				if(!$.isNumeric(rateVal.replace(/,/g, ""))){
					return alert("料率は半角数字をいれてください");
				}else{
					
				}
			}
			
			//物件価格---propertypriceカンマと空白を削除
			var propertypriceCalculate = propertypriceVal.replace(/^(\s|　)+|(\s|　)+$/g, "").replace(/,/g, "");
			//料率--rateカンマと空白を削除
			var rateCalculate = rateVal.replace(/^(\s|　)+|(\s|　)+$/g, "").replace(/,/g, "");

			//月額リース料＝物件価格×リース料率
			var calculate = round_ceil(parseInt(propertypriceCalculate) * parseFloat(rateCalculate) / 100,100);
			//計算した値は月額に設定する
			$('#monthlease').val(numCommaSet(calculate));
			$("#monthlease").css({color:"red"});

			saveCalculateResult();
		}
		//物件価格を選択された
		else if(checkValue=="2"){
			//月額リース料---monthlease
			if(!checkTextboxNull(document.getElementById('monthlease'))){
				return alert("月額リース料をいれてください");
			}else{
				if(!$.isNumeric(monthleaseVal.replace(/,/g, ""))){
					return alert("月額リース料は半角数字をいれてください");
				}else{
					
				}
			}
			//料率--rate
			if(!checkTextboxNull(document.getElementById('rate'))){
				//$('#rate').val("");
				return alert("料率をいれてください");
			}else{
				if(!$.isNumeric(rateVal.replace(/,/g, ""))){
					return alert("料率は半角数字をいれてください");
				}else{
					
				}
			}
			//月額リース料---monthleaseカンマと空白を削除
			var monthleaseCalculate = monthleaseVal.replace(/^(\s|　)+|(\s|　)+$/g, "").replace(/,/g, "");
			//料率--rateカンマと空白を削除
			var rateCalculate = rateVal.replace(/^(\s|　)+|(\s|　)+$/g, "").replace(/,/g, "");
			//物件価格＝月額リース料÷リース料率
			var calculate =parseInt(monthleaseCalculate) / parseFloat(rateCalculate) * 100;
			
			calculate =  round_floor(calculate,100);
			
			//計算した値は物件価格に設定する
			$('#propertyprice').val(numCommaSet(calculate));
			$("#propertyprice").css({color:"red"});
			
			saveCalculateResult();

		}
		//リース料率を選択された
		else if(checkValue=="3"){
			//月額リース料---monthlease
			if(!checkTextboxNull(document.getElementById('monthlease'))){
				return alert("月額リース料をいれてください");
			}else{
				if(!$.isNumeric(monthleaseVal.replace(/,/g, ""))){
					return alert("月額リース料は半角数字をいれてください");
				}else{
					
				}
			}
			//物件価格---propertyprice
			if(!checkTextboxNull(document.getElementById('propertyprice'))){
				//$('#propertyprice').val("");
				return alert("物件価格をいれてください");
			}else{
				if(!$.isNumeric(propertypriceVal.replace(/,/g, ""))){
					return alert("物件価格は半角数字をいれてください");
				}else{
					
				}
			}
			//月額リース料---monthleaseカンマと空白を削除
			var monthleaseCalculate = monthleaseVal.replace(/^(\s|　)+|(\s|　)+$/g, "").replace(/,/g, "");
			//物件価格---propertypriceカンマと空白を削除
			var propertypriceCalculate = propertypriceVal.replace(/^(\s|　)+|(\s|　)+$/g, "").replace(/,/g, "");
			//リース料率＝月額リース料÷物件価格×100
			var calculate = parseInt(monthleaseCalculate) / parseInt(propertypriceCalculate) * 100;

			//計算した値はリース料率に設定する
			//'.'後３桁を保留
			var calculateStr = calculate.toFixed(3).toString();

			if (calculateStr.indexOf('.') > -1) {
				var calculate1 = calculateStr.substr(0, calculateStr.indexOf('.'));
				var calculate2 = calculateStr.substr(calculateStr.indexOf('.'));
				if (calculate2.length > 3) {
					//'.'を含む、３桁を切る
					calculate2 = calculate2.substr(0, 3);
				}
				calculateStr = calculate1 + calculate2;
				$('#rate').val(numCommaSet(calculateStr));
			}else{
				$('#rate').val(numCommaSet(calculate));
			}
			$("#rate").css({color:"red"});
			
			saveCalculateResult();
		}
	});
	//物件価格---propertypriceフォーカスを失う
	$('#propertyprice').blur(function(){
		//物件価格---propertyprice
		var propertypriceVal = $("#propertyprice").val();

		//物件価格---propertyprice
		if(checkTextboxNull(document.getElementById('propertyprice'))){
			if($.isNumeric(propertypriceVal.replace(/,/g, ""))){
				//物件価格---propertypriceカンマと空白を削除
				var propertypriceCalculate = propertypriceVal.replace(/^(\s|　)+|(\s|　)+$/g, "").replace(/,/g, "");
				$('#propertyprice').val(numCommaSet(propertypriceCalculate));
			}
		}
	});
	//月額リース料---monthleaseフォーカスを失う
	$('#monthlease').blur(function(){
		//月額リース料---monthlease
		var monthleaseVal = $("#monthlease").val();

		//月額リース料---monthlease
		if(checkTextboxNull(document.getElementById('monthlease'))){
			if($.isNumeric(monthleaseVal.replace(/,/g, ""))){
				//月額リース料---monthleaseカンマと空白を削除
				var monthleaseCalculate = monthleaseVal.replace(/^(\s|　)+|(\s|　)+$/g, "").replace(/,/g, "");
				$('#monthlease').val(numCommaSet(monthleaseCalculate));
			}
		}
	});

	//料率--rateフォーカスを失う
	$('#rate').blur(function(){
		//料率--rate
		var rateVal = $("#rate").val();

		//料率--rate
		if(checkTextboxNull(document.getElementById('rate'))){
			if($.isNumeric(rateVal.replace(/,/g, ""))){
				//料率--rateカンマと空白を削除
				var rateCalculate = rateVal.replace(/^(\s|　)+|(\s|　)+$/g, "").replace(/,/g, "");
				$('#rate').val(numCommaSet(rateCalculate));
			}
		}
	});
});

function round_ceil(amt, num)
{
	amt =  Math.ceil(parseFloat(amt));
	amt = Math.ceil(amt/num) * num;
	return amt

}
function round_floor(amt, num)
{

	amt =  Math.floor(parseFloat(amt));
	amt = Math.floor(amt/num) * num;
	
	return amt

}
function setpage(){
	var checkValue=$("#A05FormSelect").val();
	if(checkValue=="1"){
		$('#resetSelectHtmlValue').html("物件価格・料率をいれてください");

		//月額--物件価格--料率--期間初期化
		$('#monthlease').val("");
		$('#propertyprice').val("");
		$('#rate').val("");
		
		$("#monthlease").css({color:""});
		$("#propertyprice").css({color:""});
		$("#rate").css({color:""});
		
		$('#monthlease').css('background-color', '');
		$('#propertyprice').css('background-color', '');
		$('#rate').css('background-color', '');
		
		$("#monthlease").attr({ unselectable: 'off' });
		$("#propertyprice").attr({ unselectable: 'off' });
		$("#rate").attr({ unselectable: 'off' });
		
		//月額--monthlease
		$('#monthlease').css('border-color', '');
		$('#monthlease').css('background-color', '#D0D0D0');
		$("#monthlease").attr({ unselectable: 'on' });
		$("#monthlease").attr({ readonly: 'true' });    //add readonly// $("#ID").attr({ readonly: 'true' });
		$("#monthlease").css({color:"red"});
		//$("#id").removeAttr("readonly");    //delete readonly
		//物件価格---propertyprice
		$("#propertyprice").removeAttr("readonly");
		$('#propertyprice').css('border-color', 'blue');
		//料率--rate
		$("#rate").removeAttr("readonly");
		$('#rate').css('border-color', 'blue');
		
	}else if(checkValue=="2"){
		$('#resetSelectHtmlValue').html("月額・リース料率を入れてください");

		//月額--物件価格--料率--期間初期化
		$('#monthlease').val("");
		$('#propertyprice').val("");
		$('#rate').val("");
		
		$("#monthlease").css({color:""});
		$("#propertyprice").css({color:""});
		$("#rate").css({color:""});
		
		$('#monthlease').css('background-color', '');
		$('#propertyprice').css('background-color', '');
		$('#rate').css('background-color', '');
		
		$("#monthlease").attr({ unselectable: 'off' });
		$("#propertyprice").attr({ unselectable: 'off' });
		$("#rate").attr({ unselectable: 'off' });
		
		//月額--monthlease
		$("#monthlease").removeAttr("readonly");    //delete readonly
		$('#monthlease').css('border-color', 'blue');
		//物件価格---propertyprice
		$('#propertyprice').css('border-color', '');
		$('#propertyprice').css('background-color', '#D0D0D0');
		$("#propertyprice").attr({ unselectable: 'on' });
		$("#propertyprice").attr({ readonly: 'true' });    //add readonly// $("#ID").attr({ readonly: 'true' });
		$("#propertyprice").css({color:"red"});
		//$("#id").removeAttr("readonly");    //delete readonly
		//料率--rate
		$('#rate').css('border-color', '');
		$("#rate").removeAttr("readonly");
		$('#rate').css('border-color', 'blue');
		//$("#rate").attr({ readonly: 'true' });    //add readonly// $("#ID").attr({ readonly: 'true' });
		//$("#id").removeAttr("readonly");    //delete readonly
		
	}else if(checkValue=="3"){
		$('#resetSelectHtmlValue').html("物件価格・月額リース料を入れてください");
		
		//月額--物件価格--料率--期間初期化
		$('#monthlease').val("");
		$('#propertyprice').val("");
		$('#rate').val("");
		
		$("#monthlease").css({color:""});
		$("#propertyprice").css({color:""});
		$("#rate").css({color:""});
		
		$('#monthlease').css('background-color', '');
		$('#propertyprice').css('background-color', '');
		$('#rate').css('background-color', '');
		
		$("#monthlease").attr({ unselectable: 'off' });
		$("#propertyprice").attr({ unselectable: 'off' });
		$("#rate").attr({ unselectable: 'off' });
		
		//月額--monthlease
		$("#monthlease").removeAttr("readonly");    //delete readonly
		$('#monthlease').css('border-color', 'blue');
		//物件価格---propertyprice
		$("#propertyprice").removeAttr("readonly");    //delete readonly
		$('#propertyprice').css('border-color', 'blue');
		//料率--rate
		$('#rate').css('border-color', '');
		$('#rate').css('background-color', '#D0D0D0');
		$("#rate").attr({ unselectable: 'on' });
		$("#rate").attr({ readonly: 'true' });    //add readonly// $("#ID").attr({ readonly: 'true' });
		$("#rate").css({color:"red"});
	}
}
function setpageOnload(){	
	var checkValue=$("#A05FormSelect").val();
	if(checkValue=="1"){
		$('#resetSelectHtmlValue').html("物件価格・料率をいれてください");
		
		$("#monthlease").css({color:""});
		$("#propertyprice").css({color:""});
		$("#rate").css({color:""});
		
		$('#monthlease').css('background-color', '');
		$('#propertyprice').css('background-color', '');
		$('#rate').css('background-color', '');
		
		$("#monthlease").attr({ unselectable: 'off' });
		$("#propertyprice").attr({ unselectable: 'off' });
		$("#rate").attr({ unselectable: 'off' });
		
		//月額--monthlease
		$('#monthlease').css('border-color', '');
		$('#monthlease').css('background-color', '#D0D0D0');
		$("#monthlease").attr({ unselectable: 'on' });
		$("#monthlease").attr({ readonly: 'true' });    //add readonly// $("#ID").attr({ readonly: 'true' });
		$("#monthlease").css({color:"red"});
		//$("#id").removeAttr("readonly");    //delete readonly
		//物件価格---propertyprice
		$("#propertyprice").removeAttr("readonly");
		$('#propertyprice').css('border-color', 'blue');
		//料率--rate
		$("#rate").removeAttr("readonly");
		$('#rate').css('border-color', 'blue');
		
	}else if(checkValue=="2"){
		$('#resetSelectHtmlValue').html("月額・リース料率を入れてください");
		
		$("#monthlease").css({color:""});
		$("#propertyprice").css({color:""});
		$("#rate").css({color:""});
		
		$('#monthlease').css('background-color', '');
		$('#propertyprice').css('background-color', '');
		$('#rate').css('background-color', '');
		
		$("#monthlease").attr({ unselectable: 'off' });
		$("#propertyprice").attr({ unselectable: 'off' });
		$("#rate").attr({ unselectable: 'off' });
		
		//月額--monthlease
		$("#monthlease").removeAttr("readonly");    //delete readonly
		$('#monthlease').css('border-color', 'blue');
		//物件価格---propertyprice
		$('#propertyprice').css('border-color', '');
		$('#propertyprice').css('background-color', '#D0D0D0');
		$("#propertyprice").attr({ unselectable: 'on' });
		$("#propertyprice").attr({ readonly: 'true' });    //add readonly// $("#ID").attr({ readonly: 'true' });
		$("#propertyprice").css({color:"red"});
		//$("#id").removeAttr("readonly");    //delete readonly
		//料率--rate
		$('#rate').css('border-color', '');
		$("#rate").removeAttr("readonly");
		$('#rate').css('border-color', 'blue');
		
	}else if(checkValue=="3"){
		$('#resetSelectHtmlValue').html("物件価格・月額リース料を入れてください");
		
		$("#monthlease").css({color:""});
		$("#propertyprice").css({color:""});
		$("#rate").css({color:""});
		
		$('#monthlease').css('background-color', '');
		$('#propertyprice').css('background-color', '');
		$('#rate').css('background-color', '');
		
		$("#monthlease").attr({ unselectable: 'off' });
		$("#propertyprice").attr({ unselectable: 'off' });
		$("#rate").attr({ unselectable: 'off' });
		
		//月額--monthlease
		$("#monthlease").removeAttr("readonly");    //delete readonly
		$('#monthlease').css('border-color', 'blue');
		//物件価格---propertyprice
		$("#propertyprice").removeAttr("readonly");    //delete readonly
		$('#propertyprice').css('border-color', 'blue');
		//料率--rate
		$('#rate').css('border-color', '');
		$('#rate').css('background-color', '#D0D0D0');
		$("#rate").attr({ unselectable: 'on' });
		$("#rate").attr({ readonly: 'true' });    //add readonly// $("#ID").attr({ readonly: 'true' });
		$("#rate").css({color:"red"});
	}
}
//to save data into DB
function saveCalculateResult() {
	var SearchKey = $("#SearchKey").val();
	var Forward = $("#Forward").val();
	var selectItemPara = $("#A05FormSelect").val();
	var monthleasePara = $('#monthlease').val();
	var propertypricePara = $('#propertyprice').val();
	var ratePara = $('#rate').val();
    $.ajax({
	    url: 'CampaignA05.do',       
	    data: {'SearchKey':SearchKey,'Forward':Forward,'A05FormSelect':selectItemPara,'monthlease':monthleasePara,'propertyprice':propertypricePara,'rate':ratePara },// Parameter
        success : function(){}
    });
}
