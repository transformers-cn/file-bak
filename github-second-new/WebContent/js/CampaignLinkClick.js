/**
*
* File Name: CampaignLinkClick.js
* 
*-----------------------------------------------------------
*Å@Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/01/14		 shanyi		    êVãKçÏê¨
**/

function funSecondLogin(linkFlg){
	window.open($('.second_login_url').val());
	$.ajax({
		url: "Campaign.do",
		type: "POST",
		data: {
			linkFlg : linkFlg,
			SearchKey : $(".SearchKey").val(),
			Forward : $(".Forward").val()
		},
		success: function(data, textStatus){
			//window.open($('.second_login_url').val());
		},
		error: function(xhr, textStatus, errorThrown){
			console.log(errorThrown);
		}
  	});
}

function funPdfOutPut(pdfFlg){
	var searchKey = $(".SearchKey").val();
	var forward = $(".Forward").val();
	window.open("Campaign.do?linkFlg=openPdfLink&SearchKey="+searchKey+"&Forward="+forward+"&pdfFlg="+pdfFlg); 
}
function funPdfOutPutFor201(pdfFlg){
	var searchKey = $(".SearchKey").val();
	var forward = $(".Forward").val();
	window.open("PdfDownload/SECOND_PLUS_Manual.do?linkFlg=openPdfLink&SearchKey="+searchKey+"&Forward="+forward+"&pdfFlg="+pdfFlg); 
}
function funLinkClick(linkURL,linkFlg){
	if("pwd"==linkFlg){
		linkURL = $('.second_login_url').val()+linkURL;
	}
	window.open(linkURL);
	$.ajax({
		url: "Campaign.do",
		type: "POST",
		data: {
			linkFlg : linkFlg,
			accessUrl : linkURL,
			SearchKey : $(".SearchKey").val(),
			Forward : $(".Forward").val()
		},
		success: function(data, textStatus){
			//window.open(linkURL);
		},
		error: function(xhr, textStatus, errorThrown){
			console.log(errorThrown);
		}
	});
}