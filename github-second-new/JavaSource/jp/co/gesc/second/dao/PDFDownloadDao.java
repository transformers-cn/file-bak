package jp.co.gesc.second.dao;

import jp.co.gesc.second.valueobject.PDFDownloadVO01;
import jp.co.gesc.second.valueobject.PDFDownloadVO02;


public interface PDFDownloadDao {
	
	/**
	 * UUIDのチェック
	 */
	public Integer getUUIDCheck(String uuid);
	
	/**
	 * PassCodeのチェック
	 */
	public PDFDownloadVO01 getPassCodeCheck(PDFDownloadVO02 pdfDownloadVO02);
	
	/**
	 * ダウンロード回数更新
	 */
	public void updateDownloadCnt(PDFDownloadVO02 pdfDownloadVO02);
	
	
}
