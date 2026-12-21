package jp.co.gesc.base.exception;

/**
 * 排他制御が発生する場合、この異常をThrow
 */
public class RollbackException extends BaseRuntimeException {

	/**
	 * コンストラクタメソッド。
	 *
	 */
	public RollbackException() {
		super();
	}

	/**
	 * コンストラクタメソッド。
	 *
	 * @param msg エラー文字列
	 */
	public RollbackException(String msg) {
		super(msg);
	}
}
