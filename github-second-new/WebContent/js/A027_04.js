/**
*
* File Name: A027_04.js AMLプロセス(ＷＥＢ申込(opera検索))
*　　　　 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/12/23		 ShanYi		    新規作成
**/
var client = opera.create();
var page_index;
var itemsOnPage = 10;
var itemsTotal;
var countPage;
var buttonKbn = "";
//TSRコード
var dunsNo = "";
//法人番号
var corporateNumber = "";
//電話番号
var phone_no = "";
//法人カナ名
var applicantKana_nm = "";
//法人漢字名、法人格無しの商号
var applicantKanji_nm = "";
//法人格（区分）
var corporatedesignation_cls = "";
//法人格前後表記（区分）
var corporatedesignationba_cls = "";
//郵便番号
var postal_cd = "";
//市区町村コード
var shikucd = "";
//住所以下名漢字
var addressKanjiDetail_nm = "";
//住所以下名カナ、取得不可
var addressKanaDetail_nm = "";
//都道府県漢字地名
var municipality_kanji_nm = "";
//市区郡町村漢字地名
var municipality_kana_nm = "";
//TDBコード
var tdbCd = "";
var partners_cd = ""; 
var applicant_no = "";
var sum_cd = "";

$(function() {
	//法人名
	var name = $('#hojinNameVal').val();
	//都道府県＋市区町村＋町名
	var address = $('#selectPrefectural option:selected').text() + $('#selectMunicipality option:selected').text() + $('#buildingName').val();
	//電話番号
	var telephone = ""+ $('#contractorTelVal01').val() + $('#contractorTelVal02').val() + $('#contractorTelVal03').val();
	//郵便番号
	var postCode = ""+$('#zipNumVal01').val()+$('#zipNumVal02').val();
	//業種
	var industry = $('#industry').val();
	
	if(!checkEmpty(name) || !checkEmpty(postCode) || !checkEmpty(address) || !checkEmpty(telephone) || !checkEmpty(industry)){
		loading();
		//1 name 2 address 3 telephone 4 postCode 5 industry 6 branch 7closed
		client.getExternalCorporateInfo(name, address, telephone, postCode, industry, false, false, completed_handler, failed_handler);
	} else {
		$(".div_search_results").css({'display':'none'});
	}
    $("#gesecond-resulttable").on("click", "tr", function(){
		var checked = 'gesecond-pseudo-checked';
		$(this).addClass(checked).find(':radio').attr('checked', 'checked');
		$(this).siblings().removeClass(checked).find(':radio').attr('checked', false);
	});
    
    // 初期化の検索エリア設定
    if ($("#selectPrefectural").val() != null && $("#selectPrefectural").val() != ""){
		//都道府県
		$('#selectPrefectural').removeAttr("disabled").closest("label").removeClass("gesecond-disabled");
		$('#selectPrefectural').attr({"style": "background:#FFFFFF"});
		
    	//郵便番号
		$('#zipNumVal01').attr('disabled', true).attr('tabindex','-1').addClass("gesecond-disabled");
		$('#zipNumVal02').attr('disabled', true).attr('tabindex','-1').addClass("gesecond-disabled");
		//市区町村
		$('#selectMunicipality').removeAttr("disabled").closest("label").removeClass("gesecond-disabled");
		$('#selectMunicipality').attr({"style": "background:#FFFFFF"});
		//町名
		$('#buildingName').val("");
		$('#buildingName').attr('disabled', true).attr('tabindex','-1').addClass("gesecond-disabled");
    } else {
    	//郵便番号
		$('#zipNumVal01').attr('disabled', false).removeAttr("tabindex").removeClass("gesecond-disabled");
		$('#zipNumVal02').attr('disabled', false).removeAttr("tabindex").removeClass("gesecond-disabled");
		
		//都道府県
		$('#selectPrefectural').removeAttr("disabled").closest("label").removeClass("gesecond-disabled");
		$('#selectPrefectural').attr({"style": "background:#FFFFFF"});
		
		//市区町村
		$('#selectMunicipality').attr("disabled", "disabled").closest("label").addClass("gesecond-disabled");
		$('#selectMunicipality').attr({"style": "background:#ccc"});
		
		//町名
		$('#buildingName').val("");
		$('#buildingName').attr('disabled', true).attr('tabindex','-1').addClass("gesecond-disabled");
    }
    
	$("#searchRes").change(function(){
		itemsOnPage = $("#searchRes").val();
		setTableList();
		padingShow();
	});
	
	//入力し直す際エラー表示をリセット
	$(".validate").focus(function () {
		$(this).removeClass("gesecond-error").parent().find("p.gesecond-error").remove();

	});

	//入力し直す際エラー表示をリセット
	$(".validate").focus(function () {
		$(this).removeClass("gesecond-error").parent().parent().find("p.gesecond-error").remove();

	});
	
	$("#kensaku").click(function(){
		//エラー表示を削除
		$("p.gesecond-error").remove();
		$("body *").removeClass("gesecond-error");

		//法人名
		hojinNameVal = $('#hojinNameVal').val();
		//都道府県
		selectPrefectural = $('#selectPrefectural').val();
		//市区町村
		selectMunicipality = $('#selectMunicipality').val();
		//郵便番号
		zipNumVal01 = $('#zipNumVal01').val();
		zipNumVal02 = $('#zipNumVal02').val();
		//町名
		buildingName = $('#buildingName').val();
		//電話番号
		contractorTelVal01 = $('#contractorTelVal01').val();
		contractorTelVal02 = $('#contractorTelVal02').val();
		contractorTelVal03 = $('#contractorTelVal03').val();
		//業種
		industry = $('#industry').val();
		var checkErrorFlg = false;
		// 郵便番号の前３桁が【数字】以外 又は 入力した内容は3桁不足の場合
		if(zipNumVal01 !== "" && (!zipNumVal01.match(/^[0-9]+$/) || zipNumVal01.length !== 3)) {
			$("#zipNumVal01").addClass("gesecond-error").parent().parent().parent().parent().append('<p class="gesecond-error" style="font-size:87.5%;">郵便番号前３桁に半角数字で入力してください。</p>');
			checkErrorFlg = true;
		}
		if(zipNumVal02.length !== 0 && zipNumVal01.length == 0){
			$("#zipNumVal01").addClass("gesecond-error").parent().parent().parent().parent().append('<p class="gesecond-error" style="font-size:87.5%;">郵便番号前３桁に半角数字で入力してください。</p>');
			checkErrorFlg = true;
		}
		// 郵便番号の後４桁が【数字】以外 又は 入力した内容は4桁不足の場合
		if (zipNumVal02 !== "" && (!zipNumVal02.match(/^[0-9]+$/) || zipNumVal02.length !== 4)) {
			$("#zipNumVal02").addClass("gesecond-error").parent().parent().parent().parent().append('<p class="gesecond-error" style="font-size:87.5%;">郵便番号後４桁に半角数字で入力してください。</p>');
			checkErrorFlg = true;
		}
		if(zipNumVal01.length !== 0 && zipNumVal02.length == 0){
			$("#zipNumVal01").parent().parent().parent().parent().append('<p class="gesecond-error" style="font-size:87.5%;">フル桁入力されていません。</p>');
			$("#zipNumVal02").addClass("gesecond-error");
			checkErrorFlg = true;
		}
		
		//電話番号
		var telephone = "" + contractorTelVal01 + contractorTelVal02 + contractorTelVal03;
		//電話番号　半角数字と桁数の判定 (入力がある場合のみバリデート)
		if (contractorTelVal01 != "" && !contractorTelVal01.match(/^[0-9]+$/)){
			checkErrorFlg = true;
			$("#contractorTelVal01").addClass("gesecond-error").parent().parent().append('<p class="gesecond-error">市外局番は半角数字で入力ください。</p>');
		}
		if (contractorTelVal02 != "" && !contractorTelVal02.match(/^[0-9]+$/)){
			checkErrorFlg = true;
			$("#contractorTelVal02").addClass("gesecond-error").parent().parent().append('<p class="gesecond-error">市内局番は半角数字で入力ください。</p>');
		}
		if (contractorTelVal03 != "" && !contractorTelVal03.match(/^[0-9]+$/)){
			checkErrorFlg = true;
			$("#contractorTelVal03").addClass("gesecond-error").parent().parent().append('<p class="gesecond-error">加入者番号は半角数字で入力ください。</p>');
		}
		//電話番号の桁数＞14
		if (telephone.length > 14) {
			$("#contractorTelVal01,#contractorTelVal02,#contractorTelVal03").addClass("gesecond-error").parent().parent().append('<p class="gesecond-error">14桁以内で入力ください。</p>');
			checkErrorFlg = true;
		}
		if(!checkEmpty(telephone) && (contractorTelVal01=="" || contractorTelVal02=="" || contractorTelVal03=="")){
			$("#contractorTelVal01").parent().parent().append('<p class="gesecond-error">フル桁入力されていません。</p>');
			if(contractorTelVal01 == ""){
				$("#contractorTelVal01").addClass("gesecond-error");
			}
			if(contractorTelVal02 == ""){
				$("#contractorTelVal02").addClass("gesecond-error");
			}
			if(contractorTelVal03 == ""){
				$("#contractorTelVal03").addClass("gesecond-error");
			}
			checkErrorFlg = true;
		}
		//法人名
		var name = $.trim(hojinNameVal);
		//都道府県＋市区町村＋町名
		var address = $.trim($('#selectPrefectural option:selected').text()) + $.trim($('#selectMunicipality option:selected').text()) + $.trim(buildingName);
		//郵便番号
		var postCode = "" + zipNumVal01 + zipNumVal02;
		//if(checkEmpty(name) && checkEmpty(postCode) && checkEmpty(address) && checkEmpty(telephone) && checkEmpty(industry)){
		//法人名or電話番号どちらかを必須
		if(checkEmpty(name) && checkEmpty(telephone)){
			$("#hojinNameVal,#contractorTelVal01,#contractorTelVal02,#contractorTelVal03").addClass("gesecond-error");
			$(".gesecond-action-block-A01").parent().append('<p class="gesecond-error" style="font-size: 87.5%;">法人名、または電話番号のどちらかを入力して下さい。</p>');
			checkErrorFlg = true;
		} 
		if(checkErrorFlg){
			return;
		}
		loading();
		//1 name 2 address 3 telephone 4 postCode 5 industry 6 branch 7closed
		client.getExternalCorporateInfo(name, address, telephone, postCode, industry, false, false, completed_handler, failed_handler);
	});

	// 確定ボタン押下
	$("#chooseSubmit").click(function(){
		//エラー表示を削除
		$("p.gesecond-error").remove();
		$("body *").removeClass("gesecond-error");
		var chooseId=$('input:radio[name="corporateInfo"]:checked').val();
        if(checkEmpty(chooseId)){
        	$("#error").append('<p class="gesecond-error" style="margin-left:7px;font-size: 87.5%; font-weight: bold; line-height: 1.5">検索した法人情報を選択してください。</p>');
            return false;
        }
        loading();
        buttonKbn = "chooseSubmit";
        //TSRコード
        dunsNo = $.trim($("#"+chooseId).children('td').eq(2).text());
        //法人番号
        corporateNumber = $.trim($("#"+chooseId).children('td').eq(1).text());
        //TDBコード  hidden
        tdbCd = $.trim($("#"+chooseId).children('td').eq(3).text());
        //ヒットしたデータソース hidden(TSR/Corporate)
        var extTSROrCorporate = nullToBlank($.trim($("#"+chooseId).children('td').eq(8).text()));

        if("TSR" == extTSROrCorporate){
        	client.getTSRInfoByNumber(dunsNo,function(res){
        		//TSRコード
        		dunsNo = res.dunsNumber;
        		//電話番号
        		phone_no = res.telephoneNumber;
        		//法人カナ名
        		applicantKana_nm = res.businessNameKana;
        		//法人漢字名、法人格無しの商号
        		applicantKanji_nm = res.odinalName;
        		//法人格（区分）
        		corporatedesignation_cls = $.trim(res.corporateCase);
        		//法人格前後表記（区分）
        		corporatedesignationba_cls = $.trim(res.corporateCaseBorA);
        		if(corporatedesignationba_cls=="A"){
        			corporatedesignationba_cls = "2";//後表記
        		} else if("B"==corporatedesignationba_cls) {
        			corporatedesignationba_cls = "1";//前表記
        		} else if(checkEmpty(corporatedesignationba_cls)) {
        			corporatedesignationba_cls = "";
        		}
        		//郵便番号
        		postal_cd = res.postalCodeForStreetAdd;
        		getMunicipality_kanji_nm(postal_cd,res.streetCode);
        		//都道府県 + 市区郡名 + 町名１ + 町名２
        		var allAddress = nullToBlank(res.prefectureJapanese) + nullToBlank(res.cityJapanese)
        					+ nullToBlank(res.streetAddress1Japanese) + nullToBlank(res.streetAddress2Japanese);
        		//住所以下名漢字
        		addressKanjiDetail_nm = allAddress.replace(municipality_kanji_nm,'');
        		//A027法人情報入力画面に戻る。
        		returnHojin();
			},failed_handler);
        } else {	//Corporate
        	//検索キー　法人番号
        	client.getCorporateDetailByCorporateNumber(corporateNumber,function(res){
        		dunsNo = "";
        		//法人漢字名、法人格無しの商号
        		applicantKanji_nm = res.ordinalName;
        		//法人格（区分）
        		corporatedesignation_cls = $.trim(res.corporateCase);
        		//法人格前後表記（区分）
        		corporatedesignationba_cls = $.trim(res.corporateCaseBorA);
        		if(corporatedesignationba_cls=="A"){
        			corporatedesignationba_cls = "2";//後表記
        		} else if("B"==corporatedesignationba_cls) {
        			corporatedesignationba_cls = "1";//前表記
        		} else if(checkEmpty(corporatedesignationba_cls)){
        			corporatedesignationba_cls = "";
        		}
        		//郵便番号
        		postal_cd = res.postCode;
        		//住所以下名漢字
        		addressKanjiDetail_nm = res.streetNumber;
        		getMunicipality_kanji_nm(postal_cd,res.fullCityCode);
        		//A027法人情報入力画面に戻る。
        		returnHojin();
			},failed_handler);
        }
	});
	
	// 該当なしボタン押下
	$("#gaitouNaciButton").click(function () {
		buttonKbn = "gaitouNaciButton";
        partners_cd = "";
        corporatedesignationba_cls = "";
        corporatedesignation_cls = "";
        applicantKanji_nm = "";
        applicantKana_nm = "";
        phone_no = "";
        postal_cd = "";
        municipality_kanji_nm = "";
        addressKanjiDetail_nm = "";
        municipality_kana_nm = "";
        addressKanaDetail_nm = "";
        applicant_no = "";
        shikucd = "";
        sum_cd = "";
        tdbCd = "";
        corporateNumber = "";
        dunsNo = "";
        //A027法人情報入力画面に戻る。
    	returnHojin();
	});

	// 閉じるボタン押下
	$(".historyclose").click(function () {
		window.close();
		return true;
	});
}); 

function completed_handler(res) {
    if (res.warnings) {
    	$("#loading-wrapper").remove();
        for (var i = 0; i < res.warnings.length; i++) {
            alert(res.warnings[i]);
        }
        return;
    }
    itemsTotal = res.length;
    if(itemsTotal >0){
    	$(".div_search_results").css({'display':'block'});
    	$("#result_tbody .result").remove();
    	$("#itemsCnt").text(itemsTotal);
    	var item; 
    	$.each(res,function(i,result){ 
    		item = "<tr class='result' id='indexNum"+i+"'>"+
    		"<td class='res"+i+"'><label><span class='gesecond-pseudo-radioimg'>選択<input type='radio'name='corporateInfo' value='indexNum"+i+"'></span></label></td>"+
    		"<td class='res"+i+"' style='display:none;'>"+result['number']+"</td>" +		//法人番号 hidden
    		"<td class='res"+i+"' style='display:none;'>"+result['tsrDunsNumber']+"</td>" +	//TSRコード  hidden
    		"<td class='res"+i+"' style='display:none;'>"+result['tdbTDBCode']+"</td>" +	//TDBコード  hidden
    		"<td class='res"+i+"'>"+result['name']+"</td>" +		//商号又は名称
    		//"<td class='res"+i+"'style='width:20%'>"+nullToBlank(result['tsrBranchName'])+"</td>" + //支店名
    		"<td class='res"+i+"'>"+nullToBlank(result['address'])+"</td>" +		//所在地
    		"<td class='res"+i+"'style='width:14%;'>"+nullToBlank(result['telephone'])+"</td>" + //電話番号
    		"<td class='res"+i+"'>"+nullToBlank(result['industry'])+"</td>" +	//業種
    		"<td class='res"+i+"' style='display:none;'>"+result['extTSROrCorporate']+"</td>" +	//ヒットしたデータソース
    		"</tr>"; 
    		$('#result_tbody').append(item);
    	});
    	setTableList();
    } else {
    	$("#error").append('<p class="gesecond-error" style="margin-left:7px;font-size: 87.5%; font-weight: bold; line-height: 1.5">条件に該当する法人情報がありません。検索条件を変更して、再検索してください。</p>');
    	$(".div_search_results").css({'display':'none'});
    	$("#loading-wrapper").remove();
    }
}

function changePage(){
    page_index = $(".paging").pagination('getCurrentPage') -1;
    $("#result_tbody .result").hide();
    for(var i=itemsOnPage*page_index; i<itemsOnPage*(page_index+1); i++){
        $('#indexNum'+i).show();
    }
    $(".res"+itemsOnPage*page_index).css("border-top","none");
    countPage = Math.ceil(itemsTotal/itemsOnPage);
    padingShow();
    if(countPage>5){
    	if((page_index+1) == countPage){
    		$(".next").parent().hide();
    	} else {
    		$(".next").show();
    	}
    	if((page_index+1) == 1){
    		$(".prev").parent().hide();
    	} else {
    		$(".prev").show();
    	}
    }
    $("#loading-wrapper").remove();
}
 
function failed_handler(res) {
	$("#loading-wrapper").remove();
    if (typeof(res) == 'string') {
    	alert("法人検索システムに異常が発生しました。\nお手数ですが全項目を入力して申込を進めてください。");
    } else {
        for (var i = 0; i < res.errors.length; i++) {
            alert(res.errors[i]);
        }
    }
}

function setTableList(){
	$(".paging").pagination({
		items: itemsTotal,
		itemsOnPage: itemsOnPage,
		cssStyle: 'second-theme',
		onInit: changePage,
		onPageClick: changePage
	});
}

function padingShow(){
	if(itemsTotal<=itemsOnPage){
		$(".paging").hide();
	} else {
		$(".paging").show();
	}
	if(countPage>5){
		$(".prev").show();
		$(".next").show();
	} else {
		$(".prev").parent().hide();
		$(".next").parent().hide();
	}
}

function loading(){
	$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
	$('#loading-wrapper').height($("body").height());
	$('#loading-wrapper').width($("body").width());
}

function checkEmpty(checkStr){
	checkStr=$.trim(checkStr);
	if(null==checkStr || ""==checkStr || "null"==checkStr){
		return true;
	} else {
		return false
	}
}

function nullToBlank(strVal) {
	strVal=$.trim(strVal);
	if(null==strVal || ""==strVal || "null"==strVal){
		return "";
	} else {
		return strVal;
	}
}
//A027法人情報入力画面に戻る。
function returnHojin(){
	$("#loading-wrapper").remove();
	corporatedesignation_cls = nullToBlank(corporatedesignation_cls);
	corporateNumber = nullToBlank(corporateNumber);//法人番号は'null'をブランクに変換
	var seearch_hojinNameVal = $("#hojinNameVal").val();
	var seearch_selectPrefectural = $("#selectPrefectural").val();
	var seearch_tel01 = $("#contractorTelVal01").val();
	var seearch_tel02 = $("#contractorTelVal02").val();
	var seearch_tel03 = $("#contractorTelVal03").val();
    window.opener.sethojinHistoryContract(seearch_hojinNameVal, seearch_selectPrefectural, seearch_tel01, seearch_tel02, seearch_tel03, buttonKbn,tdbCd,partners_cd, corporatedesignationba_cls, corporatedesignation_cls, applicantKanji_nm, applicantKana_nm, phone_no, postal_cd, municipality_kanji_nm, addressKanjiDetail_nm, municipality_kana_nm, addressKanaDetail_nm, applicant_no, shikucd, sum_cd,corporateNumber,dunsNo);
	window.close(); 
}

/**
 * 都道府県漢字地名を取得する。
 * @param zipNo
 * @param shikucdVal
 */
function getMunicipality_kanji_nm(zipNo, shikucdVal){
	if(!checkEmpty(zipNo) || !checkEmpty(shikucdVal)){
		$.ajax({
			url: "A027_04.do",
			data: {
				mode : "selAddress",
				zipNo : $.trim(zipNo.replace('-','')),
				shikucd : $.trim(shikucdVal)
			},
			async:false,
			type: "POST",
			success: function(data){
				//都道府県漢字地名 + 市区郡町村漢字地名
				municipality_kanji_nm = data.knjTdkanji + data.knjSkkanji;
				//都道府県カナ地名 + 市区郡町村カナ地名
				municipality_kana_nm = data.ankTdkana + data.ankSkkana;
				//以下住所カナ地名
				addressKanaDetail_nm = data.ankMckana;
				//市区コード
        		shikucd = data.ankShikucd;
			},
			error: function(xhr, textStatus, errorThrown){
				console.log(errorThrown);
			}
			
		});
	}
}
