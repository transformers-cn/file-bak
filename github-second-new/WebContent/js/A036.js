/**********************************************************************
 *Below is the comment for classification
 *Classification: GE Confidential
 **********************************************************************/
 
 
/**********************************************************************
 * 関数名	：doSubmit()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： SC一覧画面
 **********************************************************************/

jQuery(function($) {
	var nowDate = getStringDate()[0];
	var befDate = getStringDate()[1];
	var mode = document.forms["A036Form"].elements["mode"].value;
	if(mode == "INI" || mode == ""){
		$('#requestDate01').val(befDate);
		$('#requestDate02').val(nowDate);
	}
	
	chkDateFocusOut($('#requestDate01'));
	chkDateFocusOut($('#requestDate02'));
	
$(".notikomiSearch").click(function () {
	//エラー表示を削除
	$(".gesecond-history-quotation-area p.gesecond-error").remove();
	$(".gesecond-error").removeClass(".gesecond-error");
	
	if(!checkDateFromTo($('#requestDate02').val(),nowDate)){
		$('#requestDate02').addClass("gesecond-error").parent().append('<p class="gesecond-error">日付は本日までの範囲で指定してください。</p>');
	}
	
	// 社内フラグ
	var sanyo = $('#GAssostoreFlg').val();
	if(sanyo=="0"){
		// 社外
		startDateChk("requestDate");
	}
	startDateChk("payDate");
	startDateChk("syouninDate");
	
	
	// 受付日
	compareDate("requestDate","受付日")
	// 支払日
	compareDate("payDate","支払日")
	// 承認日
	compareDate("syouninDate","承認日")
	
	
	if($(".gesecond-history-quotation-area p.gesecond-error").size() > 0){
		$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
		return false;
		}
		else {
		//エラーが無い際にform[name="_dummy_"]をサブミット
			appendLoading();
			setTimeout(function(){
			$('form[name="_dummy_"]').submit();
			}, 1000);
	
			$(window).unload(function(){
			$("#loading").remove();
		});
			document.forms["A036Form"].elements["mode"].value = 'SEL';
			document.forms["A036Form"].submit();
				
			if ($("#selectSearchResults").val() == null || $("#selectSearchResults").val() == "") {
				$("#selectSearchResults").val("10");
			}
				
		}
		
});
$(".notikomishow").change(function () {
	//エラー表示を削除
	$(".gesecond-history-quotation-area p.gesecond-error").remove();
	
	if($(".gesecond-history-quotation-area p.gesecond-error").size() > 0){
		$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
		return false;
		}
		else {
			appendLoading();
				setTimeout(function(){
				$('form[name="_dummy_"]').submit();
				}, 1000);
		
				$(window).unload(function(){
				$("#loading").remove();
			});
				document.forms["A036Form"].elements["mode"].value = 'SEL';
				document.forms["A036Form"].submit();
				
				if ($("#selectSearchResults").val() == null || $("#selectSearchResults").val() == "") {
					$("#selectSearchResults").val("20");
				}
			
			function redisplay(msg) {
					
					alert(msg);
			}
		}	
		
});
$(".notikomixin").click(function () { 
			appendLoading();
			setTimeout(function(){
				$('form[name="_dummy_"]').submit();
			}, 1000);
	
			$(window).unload(function(){
				$("#loading").remove();
			});
		
});
	
	$("#btn_all_apply").click(
		function() {
			var aplNoStr = "";
			//担当
			var storeContactNm = "";
			var fxMailSendName = "";
			var storeContactEmail= "";
			var salecontactPcmail= "";
			var isrcontactPcmail= "";
			var synFlg = "SYN"
			recordCnt = $(":checkbox:checked").size();
			if (recordCnt == 0) {
				alert("一括承認を選択してください。");
				return;
			}
			if (!confirm(recordCnt + "件を注文承認します。よろしいですか？")) {
				return;
			}
			appendLoading();
			$(":checkbox:checked").each(
					function() {
						storeContactEmail += $(this).parent().parent().children().eq(2).children().eq(1).val() + ",";
						salecontactPcmail += $(this).parent().parent().children().eq(2).children().eq(2).val() + ",";
						isrcontactPcmail += $(this).parent().parent().children().eq(2).children().eq(3).val() + ",";
						fxMailSendName += $(this).parent().parent().children().eq(2).children().eq(4).val() + ",";
						aplNoStr += $.trim($(this).parent().parent().children().eq(2).get(0).innerText) + ",";
						storeContactNm += $.trim($(this).parent().parent().children().eq(3).get(0).innerText) + ",";
					});
			recordCnt = 0;
			doAction(synFlg,aplNoStr,fxMailSendName,storeContactNm,storeContactEmail,salecontactPcmail,isrcontactPcmail);
		});
});

//承認
function syouNin(aplNo,fxMailSendName,storeContactNm,storeContactEmail,salecontactPcmail,isrcontactPcmail){
	if (!confirm("NO: " + aplNo + "の注文書、承認をします。よろしいですか？")) {
		return;
	}
	appendLoading();
	var synFlg = "SYN";
	doAction(synFlg,aplNo,fxMailSendName,storeContactNm,storeContactEmail,salecontactPcmail,isrcontactPcmail);
}
//承認取消
function syouNinCancel(aplNo){
	if (!confirm("NO: " + aplNo + "の注文書、承認取消をします。よろしいですか？")) {
		return;
	}
	appendLoading();
	var synFlg = "SYNCAL";
	doAction(synFlg,aplNo);
}
function doAction(synFlg,aplNoStr,fxMailSendName,storeContactNm,storeContactEmail,salecontactPcmail,isrcontactPcmail){
	$.ajax({
		url : "A036.do",
		type : "POST",
		dataType : "json",
		data : {
			mode : synFlg,
			aplNo : aplNoStr,
			fxMailSendName : encodeURI(fxMailSendName),
			storeContactNm : encodeURI(storeContactNm),
			storeContactEmail : storeContactEmail,
			salecontactPcmail : salecontactPcmail,
			isrcontactPcmail : isrcontactPcmail,
		},
		success : function(data, textStatus) {
			document.forms["A036Form"].elements["mode"].value = 'SEL';
			document.forms["A036Form"].submit();
		},
		error : function(xhr, textStatus, errorThrown) {
			// エラー処理
			console.log(errorThrown);
		}
	});
}

function getStringDate(){
	var dateArr = new Array();
	var date = new Date();
	var year = date.getFullYear();
	var month = date.getMonth() + 1;
	var day = date.getDate();
	
	var befYear = year;
	var befMonth = month - 5;
	if(befMonth <= 0){
		befMonth = befMonth + 12;
		befYear = befYear - 1;
	}
	if(befMonth.toString().length < 2){
		befMonth = "0"+befMonth;
	}
	if(month.toString().length < 2){
		month = "0"+month;
	}
	if(day.toString().length < 2){
		day = "0"+day;
	}
	dateArr[0] = String(year)+"/"+String(month)+"/"+String(day);
	dateArr[1] = String(befYear)+"/"+String(befMonth)+"/01";
	return dateArr;
}

function appendLoading(){
    $("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
	$('#loading-wrapper').height($("body").height());
	$('#loading-wrapper').width($("body").width());
}
//Date formate chk
function chkDateFocusOut($obj){
	$obj.removeClass("gesecond-error");
	$obj.focusout(function(obj) {
		if($obj.val() == ""){
			if($obj.attr("id").indexOf("1")!=-1){
				$obj.val(getStringDate()[1]);
			}else{
				$obj.val(getStringDate()[0]);
				}
		}
	});
}

function compareDate(dateStr,param){
	var $startDateObj = $("#"+dateStr+"01");
	var $endDateObj = $("#"+dateStr+"02");
	
	if($startDateObj.val()!="" && $endDateObj.val()!=""){
		if(!checkDateFromTo($startDateObj.val(),$endDateObj.val())){
			$startDateObj.addClass("gesecond-error");
			$endDateObj.addClass("gesecond-error").parent().append('<p class="gesecond-error">' + param + 'Fromは'+ param +'To以下の値を入力ください。</p>');
		}
	}
}

function startDateChk(param) {
	var $obj = $("#"+param+"01");
	var date = new Date();
	var year = date.getFullYear();
	var month = date.getMonth() + 1;
	if (month.toString().length < 2) {
		month = "0" + month;
	}
	var checkDate = String(year - 1) + "/" + String(month) + "/01";
	// 検索条件の開始日は一年以内の日付を選択ください。
	if($obj.val()!=""){
		if (checkDateFromTo($obj.val(),checkDate,"1")) {
			$obj.addClass("gesecond-error").parent().append('<p class="gesecond-error">検索条件の開始日は一年以内の日付を選択ください。</p>');
		}
	}
}



