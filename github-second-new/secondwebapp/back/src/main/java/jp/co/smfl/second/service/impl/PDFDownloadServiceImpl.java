package jp.co.smfl.second.service.impl;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.base.common.LoggerUserInfoProvider;
import jp.co.smfl.base.common.SecondBizMonitor;
import jp.co.smfl.base.common.LoggerUserInfoProvider.LoggerUserInfo;
import jp.co.smfl.base.constant.MessageConstant;
import jp.co.smfl.base.util.MessagePropertyUtil;
import jp.co.smfl.base.util.StringUtil;
import jp.co.smfl.second.dto.PDFDownloadDto01;
import jp.co.smfl.second.dto.PDFDownloadDto02;
import jp.co.smfl.second.mapper.PDFDownloadMapper;
import jp.co.smfl.second.service.PDFDownloadService;

/**
 * 概要： PDFDownloadServiceImpl.java (ファイルダウンロード画面サービス)
 * 作成者： wd802648
 * 作成日: 2026/12/17
 */
@Service
public class PDFDownloadServiceImpl implements PDFDownloadService {

	/** Log4jの定義 */
	private final Logger logger = LoggerFactory.getLogger(getClass());
	
	@Autowired
	private LoggerUserInfoProvider loggerUserInfoProvider;
	
	@Autowired
	private SecondBizMonitor secondBizMonitor;

	@Autowired
	private PDFDownloadMapper mapper;
	
	private String className = getClass().getName();
	
	@Override
	public String getPDFDownloadUuid(String downloadId) throws Exception {
		logger.info(writeBizLog(className + " >>>>>>>>>>>>> PDFダウンロード初期化 開始"));
		String errorMessage = MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR132);
		if (StringUtil.isBlank(downloadId)) {
			logger.info(writeBizLog(className + " >>>>>>>>>>>>> PDFダウンロード初期化 終了（ドキュメントIDがNullです）"));
			return errorMessage;
		}
		
		int count = mapper.getPDFDownloadUuid(downloadId);
		if (count == 0) {
			logger.info(writeBizLog(className + " >>>>>>>>>>>>> PDFダウンロード初期化 終了（ドキュメントIDが存在しない）"));
			return errorMessage;
		}

		logger.info(writeBizLog(className + " >>>>>>>>>>>>> PDFダウンロード初期化 終了"));
		return null;
	}

	@Override
	public String getPDFDownloadInfo(PDFDownloadDto02 dto, HttpServletResponse response) throws Exception {
		logger.info(writeBizLog(className + " >>>>>>>>>>>>> PDFダウンロード処理 開始"));
		PDFDownloadDto01 pdfDownloadVO01 = mapper.getPDFDownloadInfo(dto);
		if (pdfDownloadVO01 == null) {
			logger.info(writeBizLog(className + " >>>>>>>>>>>>> PDFダウンロード処理 終了（ダウンロードファイルが存在しない）"));
			return MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR133);
		}
		
		Date systemDate = new Date();
		Date validityDate = pdfDownloadVO01.getValidityDate();
		if (systemDate.getTime() < validityDate.getTime()) {
			// PDFダウンロード
			String pdfPath = pdfDownloadVO01.getPdfFilePath();
			String pdfName = pdfDownloadVO01.getPdfFileNm();
			
		  	File downFile = new File(pdfPath + pdfName);
			String contentType= "application/pdf";
			try {
				response.setContentType(contentType);
				response.setHeader("Content-Disposition","attachment; filename=" + downFile.getName());
				response.addHeader("Cache-Control", "no-cache");
				InputStream blobStream = new FileInputStream(downFile);
				ServletOutputStream outStream = response.getOutputStream();
				byte[] buffer = new byte[10 * 1024];
				int nbytes = 0;
				while ((nbytes = blobStream.read(buffer)) != -1) {
					outStream.write(buffer, 0, nbytes);
				}
				outStream.flush();
				outStream.close();
				blobStream.close();
				// ダウンロードの件数更新
				mapper.updateDownloadCnt(dto);
				logger.info(writeBizLog(className + " >>>>>>>>>>>>> PDFダウンロード処理 終了"));
				return null;
			} catch (Exception e) {
				logger.info(writeBizLog(className + " >>>>>>>>>>>>> PDFダウンロード処理 終了（ダウンロード異常が発生される）"));
				response.setContentType("text/plain");
				return MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR134);
			}
		} else {
			logger.info(writeBizLog(className + " >>>>>>>>>>>>> PDFダウンロード処理 終了（ダウンロードの有効期限が切れている）"));
			return MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR135);
		}
	}
	
	/**
	 * ログ出力
	 * ビジネスログ出力
	 */
	private String writeBizLog(String msg) {
		LoggerUserInfo loggerUserInfo = loggerUserInfoProvider.getLoggerUserInfo();
		
		return secondBizMonitor.loadSecondBizAppInfo(
					loggerUserInfo == null ? null : loggerUserInfo.accountId(),
					null,
					loggerUserInfo == null ? null : loggerUserInfo.id(),
					msg);
	}

}
