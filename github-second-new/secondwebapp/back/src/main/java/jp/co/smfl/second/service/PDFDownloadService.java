package jp.co.smfl.second.service;

import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.second.dto.PDFDownloadDto02;

/**
 * 概要： PDFDownloadService.java (ファイルダウンロード画面インタフェース)
 * 作成者： wd802648
 * 作成日: 2026/12/17
 */
public interface PDFDownloadService {

	public String getPDFDownloadUuid(String downloadId) throws Exception;
	
	public String getPDFDownloadInfo(PDFDownloadDto02 dto, HttpServletResponse response) throws Exception;
}
