package jp.co.gesc.second.service;

import java.util.List;

import jp.co.gesc.second.valueobject.A009VO;
import jp.co.gesc.second.valueobject.A010VO;
/**
*
* File Name: ShiharaiMeisaiPdfOutputService.java (PDFで明細を出力)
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
*　Version      When             Who            Why
*-----------------------------------------------------------
*　    1.0       2008/08/10  		Will    　	新規作成
*-----------------------------------------------------------
**/
public interface ShiharaiMeisaiPdfOutputService {
	
	/**
	 * <p>１つのお取扱店明細を出力、PDFファイルを作成</p>
	 * 
	 * @param pdfPath					作成したPDFファイルのディレクトリ
	 * @param userID					ログインユーザID
	 * @param a009ShiharaiHeader		お支払先ヘッダの情報
	 * @param a010ShiharaiHeader		お取扱店ヘッダの情報
	 * @param a010ShiharaiMeisaiList	出力したいお取扱店の明細行の情報
	 * 
	 * @return 出力するＰＤＦファイルのパス(すべで、選択したのお取扱店の明細情報がありませんの場合,return "")		
	 */
	public String createOneMeisaiPdfFile(String padPath, String userID,
			A009VO a009ShiharaiHeader, A010VO a010ShiharaiHeader,
			List shiharaiList);
	
	/**
	 * <p>多数のお取扱店明細を出力、PDFファイルを作成</p>
	 * 
	 * @param pdfPath					作成したPDFファイルのディレクトリ
	 * @param userID					ログインユーザID
	 * @param a009ShiharaiHeader		お支払先ヘッダの情報
	 * @param argShiharaiList			出力したいお取扱店の情報
	 * 
	 * @return 出力するＰＤＦファイルのパス(すべで、選択したのお取扱店の明細情報がありませんの場合,return "")		
	 */
	public String createMultiMeisaiPdfFile(String padPath,String userID, A009VO shiharaiHeader,
			List shiharaiList);
}