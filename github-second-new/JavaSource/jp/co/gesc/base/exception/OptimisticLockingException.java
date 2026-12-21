package jp.co.gesc.base.exception;

/**
 * 排他制御が発生する場合、この異常をThrow
 */
public class OptimisticLockingException extends BaseRuntimeException {

	/**
	 * コンストラクタメソッド。
	 *
	 */
	public OptimisticLockingException() {
		super();
	}

	/**
	 * コンストラクタメソッド。
	 *
	 * @param msg エラー文字列
	 */
	public OptimisticLockingException(String msg) {
		super(msg);
	}
}
