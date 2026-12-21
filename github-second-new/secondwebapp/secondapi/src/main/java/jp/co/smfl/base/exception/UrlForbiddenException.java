package jp.co.smfl.base.exception;

import jakarta.servlet.ServletException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * 概要： UrlForbiddenException.java
 * 作成者： wd807033
 * 作成日: 2026/09/17
 * 変更履歴： 
 *   2026/09/17 wd807033 新規作成
 * 
 */
public class UrlForbiddenException extends ServletException {

	/** Log4jの配置 */
	private final Log logger = LogFactory.getLog(this.getClass());

	private static final long serialVersionUID = 1L;

	String errorMessage = "";

	public UrlForbiddenException(String errorMessage) {
		this.errorMessage = errorMessage;
		logger.debug("本機能はURLでアクセスされません。");
	}

	public String toString() {
		return errorMessage;
	}

	public String getMessage() {
		return errorMessage;
	}
}
