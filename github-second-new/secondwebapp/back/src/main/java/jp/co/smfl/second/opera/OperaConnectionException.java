package jp.co.smfl.second.opera;

/**
 * 概要： OperaConnectionException.java (Opera実装) 
 * 
 * 作成者： wd807033 
 * 作成日: 2026/12/02
 *  変更履歴：
 * 2026/12/02 wd807033 新規作成
 * 
 */
public class OperaConnectionException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public OperaConnectionException() {
		super();
	}

	public OperaConnectionException(String message) {
		super(message);
	}

	public OperaConnectionException(String message, Throwable cause) {
		super(message, cause);
	}

	public OperaConnectionException(Throwable cause) {
		super(cause);
	}

}
