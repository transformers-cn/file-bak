/**
*
* File Name: A010.js 支払予定実績照会(明細)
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

	function doMeisiPdfoutput(){
		document.forms[0].action = "ShiharaiMeisaiOnePdfOutput.do";
		document.forms[0].target = "_blank";
		document.forms[0].submit();
		document.forms[0].target = "_self";
	}
