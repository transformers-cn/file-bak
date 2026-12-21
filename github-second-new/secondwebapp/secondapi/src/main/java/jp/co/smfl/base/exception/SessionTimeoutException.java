package jp.co.smfl.base.exception;

/**
 * 概要： SessionTimeoutException.java(アプリケーションで設定したタイムアウト時間が超える場合、この異常をThrow)
 * 作成者： wd807033
 * 作成日: 2026/09/17
 * 変更履歴： 
 *   2026/09/17 wd807033 新規作成
 * 
 */
public class SessionTimeoutException extends BaseRuntimeException {

	private static final long serialVersionUID = 1L;

	/**
	 * コンストラクタメソッド。
	 *
	 */
	public SessionTimeoutException() {
		super();
	}

	/**
	 * コンストラクタメソッド。
	 *
	 * @param msg エラー文字列
	 */
	public SessionTimeoutException(String msg) {
		super(msg);
	}
}
