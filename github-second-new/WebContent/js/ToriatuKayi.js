/**
*
* File Name: ToriatuKayi.js (本店集計の支払予定実績照会(取扱店別)
*　　　　 
* Created: 2013/6/27
* Original Author:SunJiaYang(DHC)
*
* Classification: GE Confidential
* 
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/6/27		SunJiaYang		S0130002 本店集計
**/

 	//ＰＤＦで取扱店別集計を出力
 	function doSakibetsuShitenPdfoutput(){
		document.forms["A009Form"].action = "ShiharaiSakibetsuPdfOutput.do?hontenFlag=1";
		document.forms["A009Form"].target = "_blank";
		document.forms["A009Form"].submit();
		document.forms["A009Form"].target = "_self";
	}
	
	//ＰＤＦで明細を一括出力
	function doMeisiShitenPdfoutput(){
		isCheck = false ;
		var printLength = document.getElementsByName("inputPrintCheck").length;
		if(typeof(printLength) =="undefined"){
			if ( document.A009Form.inputPrintCheck.checked){
				isCheck = true ;
			}
		}else{
			for ( idx = 0   ;  idx < printLength ;  idx ++ ){
				if (document.A009Form.inputPrintCheck[idx].checked){
					isCheck = true ;
					break ;
				}
			}
		}
		if ( isCheck ){
			document.forms["A009Form"].action = "ShiharaiMeisaiMultiPdfOutput.do?hontenFlag=1" ;
			document.forms["A009Form"].target = "_blank";
			document.forms["A009Form"].submit();
			document.forms["A009Form"].target = "_self";
		}else{
			// displayWarnMsg("MSG031");
			alert("明細がチェックされていません。\n\n・出力したい明細行にチェックを入れて下さい。");
		}
	}
	
	function doSubmit(flg,storeCd,storeCd2) {
		if (flg == 'Detailed') {
			document.A009Form.action = "A010.do?storeCd="+storeCd+"&storeCd2="+storeCd2+"&hontenFlag=1";
			document.forms["A009Form"].submit();
		} else {
			checkSubmitFlg = false;
		}
	}

	//checkbox保存
	function doCheckBoxSave(){
		var printLength = document.getElementsByName("inputPrintCheck").length;
		for ( idx = 0   ;  idx < printLength ;  idx ++ ){
			if (document.A009Form.inputPrintCheck[idx].checked){
				var checkPdf = "#pdfCheckBox" + idx ;
				$(checkPdf).addClass('pdf-checked');
			}
		}
	}
	
	//CSV出力
	function doCSVSubmit(flg){
		document.forms["A009Form"].elements["mode"].value = flg;
		document.forms["A009Form"].action = "A009.do";
		document.forms["A009Form"].submit();
	}