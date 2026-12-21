package jp.co.gesc.second.service;

import jp.co.gesc.second.valueobject.A031VO;
/**
*
* File Name: KeiyakuSyoPdfService.java (PDFで契約書を出力)
*-----------------------------------------------------------
*　Version      When             Who            Why
*-----------------------------------------------------------
*　 1.0       2012/10/15  		Jiangmq    　新規作成
*	2.0		  2013/12/04		Sunjy    　　無効コード削除
*-----------------------------------------------------------
**/
public interface KeiyakuSyoPdfService {
	
	/**
	 * <p>１つのお取扱店明細を出力、PDFファイルを作成</p>
	 * 
	 * @param pdfPath					作成したPDFファイルのディレクトリ
	 * @param userID					ログインユーザID
	 * @param ankSvKsnymd				サーバ更新日付
	 * @param a031vo					契約書出力用情報
	 * @return 出力するＰＤＦファイルのパス(すべで、選択したの契約書がありませんの場合,return "")		
	 */
	// Mod by sunjiayang for 無効コード削除 2013/12/04
	public String createPdfFile(String pdfPath, String userID, A031VO a031vo);
}