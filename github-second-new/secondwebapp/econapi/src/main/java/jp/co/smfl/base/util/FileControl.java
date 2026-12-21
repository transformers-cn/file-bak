package jp.co.smfl.base.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import jakarta.activation.MimetypesFileTypeMap;
import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.base.constant.SystemConstantMessage;

/**
 * 概要： FileControl.java（WR-025927_書類ダウンロード機能開発）
 * 作成者： wd807033
 * 作成日: 2026/09/20
 * 変更履歴： 
 *   2026/09/20 wd807033 新規作成
 * 
 */
public class FileControl {
	/** Log4jの定義 */
	private final static Log logger = LogFactory.getLog(FileControl.class);

	public static final Map<String, String> CONTENT_TYPE_LIST = new HashMap<>();
	static {
		CONTENT_TYPE_LIST.put("pdf", "application/pdf");
		CONTENT_TYPE_LIST.put("xls", "application/xls");
		CONTENT_TYPE_LIST.put("xlsx", "application/xlsx");
		CONTENT_TYPE_LIST.put("ppt", "application/ppt");
		CONTENT_TYPE_LIST.put("pptx", "application/pptx");
		CONTENT_TYPE_LIST.put("doc", "application/doc");
		CONTENT_TYPE_LIST.put("docx", "application/docx");
		CONTENT_TYPE_LIST.put("jpg", "image/jpg");
		CONTENT_TYPE_LIST.put("jpeg", "image/jpeg");
		CONTENT_TYPE_LIST.put("png", "image/png");
		CONTENT_TYPE_LIST.put("gif", "image/gif");
	}

	/**
	 * ファイルをダウンロード
	 * 
	 * @param fileDir        ファイル位置
	 * @param serverFileName wasサーバのファイル名（英数字）
	 * @param showFileName   ダウンロードするファイル名（日文できる）
	 * @param response
	 */
	public static void fileDownload(String fileDir, String serverFileName, String showFileName,
			HttpServletResponse response) {
		InputStream iStream = null;
		OutputStream oStream = null;
		try {
			if (StringUtil.isBlank(fileDir)) {
				fileDir = SystemConstantMessage.getPropertyString("SECOND_DOC");
			}
			if (StringUtil.isBlank(showFileName)) {
				showFileName = serverFileName;
			}

			String fileSuffix = "";
			if (serverFileName.lastIndexOf(".") != -1) {
				fileSuffix = serverFileName.substring(serverFileName.lastIndexOf(".") + 1);
			}

			String contentType = CONTENT_TYPE_LIST.get(fileSuffix.toLowerCase());
			if (StringUtil.isNotBlank(contentType)) {
				response.setContentType(contentType);
			} else {
				response.setContentType(new MimetypesFileTypeMap().getContentType(serverFileName));
			}

			iStream = new FileInputStream(fileDir + File.separator + serverFileName);
			oStream = response.getOutputStream();
			response.addHeader("content-disposition",
					"attachment;filename=\"" + java.net.URLEncoder.encode(showFileName, "utf-8")
							+ "\";filename*=utf-8''" + java.net.URLEncoder.encode(showFileName, "utf-8"));
			byte[] b = new byte[1024];
			int len = 0;
			while ((len = iStream.read(b)) != -1) {
				oStream.write(b, 0, len);
			}
			oStream.flush();

		} catch (FileNotFoundException e) {
			logger.debug("異常1 >>" + e);
			e.printStackTrace();

		} catch (IOException e) {
			logger.debug("異常2 >>" + e);
			e.printStackTrace();

		} catch (Exception e) {
			logger.debug("異常3 >>" + e);
			e.printStackTrace();

		} finally {
			if (iStream != null) {
				try {
					iStream.close();
				} catch (IOException e) {
					logger.debug("異常4 >>" + e);
					e.printStackTrace();
				}
			}
			if (oStream != null) {
				try {
					oStream.close();
				} catch (IOException e) {
					logger.debug("異常5 >>" + e);
					e.printStackTrace();
				}
			}
		}
	}

}
