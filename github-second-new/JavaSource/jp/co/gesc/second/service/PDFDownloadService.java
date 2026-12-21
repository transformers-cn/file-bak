package jp.co.gesc.second.service;

import jp.co.gesc.second.valueobject.PDFDownloadVO01;
import jp.co.gesc.second.web.form.PDFDownloadForm;


public interface PDFDownloadService {
	/**
	 * UUIDのチェック
	 */
	public boolean getUUIDCheck(String uuid);
	
	/**
	 * PassCodeのチェック
	 */
	public PDFDownloadVO01 getPassCodeCheck(PDFDownloadForm pdfDownloadForm);
	
	/**
	 * ダウンロード回数更新
	 */
	public void updateDownloadCnt(PDFDownloadForm pdfDownloadForm);
}
