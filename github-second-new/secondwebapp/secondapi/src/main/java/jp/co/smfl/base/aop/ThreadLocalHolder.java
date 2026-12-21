package jp.co.smfl.base.aop;

/**
 * 概要： トランザクションステータスクラス
 * 作成者： wd807033
 * 作成日: 2026/09/11
 * 変更履歴：
 *    2026/09/11 wd807033 新規作成
 *
 */
public class ThreadLocalHolder {

	private static final ThreadLocal<Integer> TX_STATUS = new ThreadLocal<>();

	public static void setTxStatus(int status) {
		TX_STATUS.set(status);
	}

	public static Integer getTxStatus() {
		return TX_STATUS.get();
	}

	public static void clear() {
		TX_STATUS.remove();
	}

}
