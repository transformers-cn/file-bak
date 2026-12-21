package jp.co.smfl.base.exception;

import jp.co.smfl.base.util.MessagePropertyUtil;

/**
 * 概要： APIException.java
 * 作成者： wd807033
 * 作成日: 2026/09/17
 * 変更履歴： 
 *   2026/09/17 wd807033 新規作成
 * 
 */
public class APIException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	String errorCode = "";
	String errorMessage = "";
	Object data = new Object();

	public APIException() {
		super();
	}

	public APIException(String errorMessage) {
		super(errorMessage);
		this.errorMessage = errorMessage;
	}

	public APIException(String errorCode, Throwable arg1) {
		super(MessagePropertyUtil.getInstance().getEncodeProperty(errorCode), arg1);
		this.errorCode = errorCode;
		this.errorMessage = MessagePropertyUtil.getInstance().getEncodeProperty(errorCode);
	}

	public APIException(String errorCode, Object data) {
		super(MessagePropertyUtil.getInstance().getEncodeProperty(errorCode));
		this.errorCode = errorCode;
		this.errorMessage = MessagePropertyUtil.getInstance().getEncodeProperty(errorCode);
		this.data = data;
	}

	public String getMessage() {
		return errorMessage;
	}

	public String getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public Object getData() {
		return data;
	}

	public void setData(Object data) {
		this.data = data;
	}

	public String toString() {
		return errorMessage;
	}
}
