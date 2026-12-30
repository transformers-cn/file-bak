package jp.co.smfl.base.constant;

/**
 * 大塚商会与信連携定数クラス
 */
public final class OtsukaConstants {

	/**
	 * コンストラクタ
	 */
	private OtsukaConstants() {
	}

	/** 法人個人区分：法人 */
	public static final String HOJIN_KUBUN_HOJIN = "1";

	/** 変更区分：新規 */
	public static final String HENKOU_CREATE = "1";

	/** 変更区分：変更 */
	public static final String HENKOU_MODIFY = "2";

	/** ESB送信フラグ：未送信 */
	public static final String ESB_UNSENT = "0";

	/** ESB送信フラグ：送信済 */
	public static final String ESB_SENT = "1";

	/** エラーフラグ：正常 */
	public static final String ERR_NONE = "0";

	/** エラーフラグ：整合性チェックエラー */
	public static final String ERR_VALIDATION = "1";

	/** エラーフラグ：ESB送信エラー */
	public static final String ERR_ESB = "2";

	/** メール送信先区分：運用管理者 */
	public static final String MAIL_ADMIN = "ADMIN";

	/** メール送信先区分：営業・ISR・運用管理者 */
	public static final String MAIL_SALES_ISR_ADMIN = "SALES_ISR_ADMIN";

	/** エラーフラグ 0:エラー無 */
	public static final String ERRORFLG_OTSUKA_0 = "0";

	/** チェック失敗 申込データベースのレコードのエラーフラグ */
	public static final String ERROR_OTSUKA_1 = "1";

	/** 発信失敗 申込データベースのレコードのエラーフラグ */
	public static final String ERROR_OTSUKA_2 = "2";

	/** ０:未送信 */
	public static final String SEND_ESBFLG_0 = "0";

	/** １：送信中 */
	public static final String SEND_ESBFLG_1 = "1";

	/** ２：送信済 */
	public static final String SEND_ESBFLG_2 = "2";

	/** ９：送信失敗 */
	public static final String SEND_ESBFLG_9 = "9";

	/** WSDLクエリパラメータサフィックス */
	public static final String WSDL_QUERY_SUFFIX = "?wsdl";

	/** 契約区分(大塚用) 1:リース */
	public static final String KEIYAKUKBN_OTSUKA_LEASE = "1";
}
