package jp.co.smfl.second.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.second.dto.PDFDownloadDto02;
import jp.co.smfl.second.service.PDFDownloadService;

/**
 * 概要： PDFDownloadController.java (ファイルダウンロード画面Controller)
 * 作成者： wd802648
 * 作成日: 2026/12/17
 */
@RestController
@RequestMapping("/api/PDFDownload")
public class PDFDownloadController {

	@Autowired
	private PDFDownloadService service;
	
	/**
	 * 初期化
	 * 
	 * @param request　リクエスト
	 * @return　メッセージ
	 * @throws Exception　異常
	 */
	@GetMapping("/init")
	public String init(HttpServletRequest request) throws Exception {
		String downloadId = request.getParameter("downloadId");
		return service.getPDFDownloadUuid(downloadId);
	}

	/**
	 * PDFダウンロード
	 * 
	 * @param dto　入力パラメータ
	 * @param response　レスポンス
	 * @return メッセージとファイル
	 * @throws Exception　異常
	 */
	@PostMapping("/pdfDownload")
	public String filedw(@RequestBody PDFDownloadDto02 dto, HttpServletResponse response) throws Exception {
		return service.getPDFDownloadInfo(dto, response);
	}
}
