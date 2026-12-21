package jp.co.smfl.base.exception;

/**
 * 概要： BaseRuntimeException.java(カスタマーズ定義の異常クラスの親クラス。)
 * 作成者： wd807033
 * 作成日: 2026/09/17
 * 変更履歴： 
 *   2026/09/17 wd807033 新規作成
 * 
 */
public abstract class BaseRuntimeException extends RuntimeException {
	
	private static final long serialVersionUID = 1L;

	/** ルート異常 */
	private Throwable cause = null;

	/**
	 * コンストラクタメソッド。
	 *
	 * @param msg エラーコード文字列
	 */
	public BaseRuntimeException() {
		super();
	}

	/**
	 * コンストラクタメソッド。
	 *
	 * @param msg エラーコード文字列
	 */
	public BaseRuntimeException(String msg) {
		super(msg);
	}

	/**
	 * コンストラクタメソッド。
	 *
	 * @param msg   エラーコード文字列
	 * @param cause 発生してる異常
	 */
	public BaseRuntimeException(String msg, Throwable ex) {
		super(msg);
		this.cause = ex;
	}

	/**
	 * 発生してる異常（Throwable）を返す
	 */
	public Throwable getCause() {
		return cause;
	}

	/**
	 * Return the detail message, including the message from the nested exception if
	 * there is one.
	 */
	public String getMessage() {
		String message = super.getMessage();
		Throwable cause = getCause();
		if (cause != null) {
			return message + "; nested exception is " + cause;
		}
		return message;
	}

	/**
	 * エラー情報とスタックトレース情報を標準エラー出力に出力するメソッド。
	 *
	 * @param None 引数なし
	 */
	public void printStackTrace() {
		super.printStackTrace();
		if (cause != null) {
			cause.printStackTrace();
		}
	}

	/**
	 * エラー情報とスタックトレース情報を引数で与えられた プリントストリームに出力するメソッド。
	 * プリントストリームがNullオブジェクトの場合は標準エラー出力に出力する。
	 *
	 * @param PrintStream ps プリントストリーム
	 */
	public void printStackTrace(java.io.PrintStream ps) {
		if (getCause() == null) {
			super.printStackTrace(ps);
		} else {
			ps.println(this);
			getCause().printStackTrace(ps);
		}
	}

	/**
	 * エラー情報とスタックトレース情報を引数で与えられた プリントライターにに出力するメソッド。
	 * プリントライターがNullオブジェクトの場合は標準エラー出力に出力する。
	 *
	 * @param PrintWriter pw プリントライター
	 */
	public void printStackTrace(java.io.PrintWriter pw) {
		if (getCause() == null) {
			super.printStackTrace(pw);
		} else {
			pw.println(this);
			getCause().printStackTrace(pw);
		}
	}
}
