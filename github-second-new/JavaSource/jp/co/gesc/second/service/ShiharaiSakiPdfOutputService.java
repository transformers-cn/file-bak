package jp.co.gesc.second.service;

import java.util.List;

import jp.co.gesc.second.valueobject.A009VO;
/**
*
* File Name: ShiharaiSakiPdfOutputService.java (PDFで取扱店別集計を出力)
*　　　　 
* Created: 2008/08/10
* Original Author: Will(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 
* Last Modify $Modtime: 
* $Workfile:
* $Revision: 
* $Author: 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*　    1.0       2008/08/10  		Will    　新規作成
*-----------------------------------------------------------
**/
public interface ShiharaiSakiPdfOutputService {

	/**
	 * <p>PDFで取扱店別集計を出力、PDFファイルを作成</p>
	 * 
	 * @param pdfPath					作成したPDFファイルのディレクトリ
	 * @param userID					ログインユーザID
	 * @param shiharaiHeader			お支払先ヘッダの情報
	 * @param shiharaiList				出力したいお支払先明細行の情報
	 * 
	 * @return 出力するＰＤＦファイルのパス		
	 */
	public String createPdfFile(String padPath,String userID, A009VO shiharaiHeader,
			List shiharaiList, String ankSvKsnymd);
	

}