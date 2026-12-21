/**
*
* File Name: A009.js (支払予定実績照会(取扱店別)
*　　　　 
* Created: 2008/7/21
* Original Author: Will(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/06/05 07:29:49 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/8/14		Will		新規作成
**/

 	//ＰＤＦで取扱店別集計を出力
 	function doSakibetsuPdfoutput(){
		document.A009Form.action = "ShiharaiSakibetsuPdfOutput.do";
		document.A009Form.target = "_blank";
		document.A009Form.submit();
		document.A009Form.target = "_self";
	}
	
	//ＰＤＦで明細を一括出力
	function doMeisiPdfoutput(){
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
			document.forms["A009Form"].action = "ShiharaiMeisaiMultiPdfOutput.do" ;
			document.forms["A009Form"].target = "_blank";
			document.forms["A009Form"].submit();
			document.forms["A009Form"].target = "_self";
		}else{
			// displayWarnMsg("MSG031");
			alert("明細がチェックされていません。\n\n・出力したい明細行にチェックを入れて下さい。");
		}
	}
	
	function doSubmit(flg,storeCd) {
		if (flg == 'Detailed') {
			document.A009Form.action = "A010.do?storeCd="+storeCd;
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