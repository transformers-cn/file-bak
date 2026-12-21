package jp.co.smfl.base.exception;

/**
 * 概要： OptimisticLockingException.java(排他制御が発生する場合、この異常をThrow)
 * 作成者： wd807033
 * 作成日: 2026/09/17
 * 変更履歴： 
 *   2026/09/17 wd807033 新規作成
 * 
 */
public class OptimisticLockingException extends BaseRuntimeException {

	private static final long serialVersionUID = 1L;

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
