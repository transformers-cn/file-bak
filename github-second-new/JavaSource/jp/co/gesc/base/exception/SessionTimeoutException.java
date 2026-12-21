package jp.co.gesc.base.exception;

/**
 * アプリケーションで設定したタイムアウト時間が超える場合、
 * この異常をThrow
 */
public class SessionTimeoutException extends BaseRuntimeException {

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
