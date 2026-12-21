package jp.co.gesc.second.service;

import java.util.List;

import jp.co.gesc.second.valueobject.A038VO;
import jp.co.gesc.second.valueobject.A038VO01;

/**
*
* File Name: A038Service.java (FX注文書発行サービス)
*　　　　 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/9/18		 shanyi		         新規作成
**/
public interface A038Service {		
	
	/**
	 * FX注文書発行用情報を取得する。
	 * @param aplNo 整理番号
	 * @return FX注文書情報
	 */
	public A038VO getFxInfo(String aplNo);
	
	
	/**
	 * FX注文書物件情報を取得する。
	 * @param a038VO01
	 * @return　FX注文書物件情報
	 */
	public List getFxBukkenList(A038VO01 a038VO01);
	
	
	/**
	 * FX注文書を作成する。
	 * @param pdfPath
	 * @param userID
	 * @param a038VO
	 * @return
	 */
	public String createFxPdfFile(String pdfPath, String userID, A038VO a038VO);
	
	
	/**
	 * ITO DBリンクの「注文書管理」情報の「FX注文書ステータス」を更新する。
	 * @param a038VO
	 * @return
	 */
	public int updateFxOrderFileStatus (A038VO a038VO);
	
}