package jp.co.smfl.base.constant;

/**
 * エラーコード定数クラス
 */
public final class ErrorCodeConstants {

    /**
     * コンストラクタ
     */
    private ErrorCodeConstants() {
    }

    /** 6桁または9桁半角英数字エラー */
    public static final String ERR001 = "ERR001";

    /** 部署CD4桁半角英数字必須エラー */
    public static final String ERR002 = "ERR002";

    /** 該当サプライヤコード未登録エラー */
    public static final String ERR003 = "ERR003";

    /** サプライヤ部署CD先頭SJ以外エラー */
    public static final String ERR149 = "ERR149";

    /** エラー種別（仕入先本社コード） */
    public static final String ERROR_TYPE_HONHAN = "honhan";

    /** エラー種別（仕入先部営業コード） */
    public static final String ERROR_TYPE_BUEGY = "buegy";

    /** エラー種別（システムエラー） */
    public static final String ERROR_TYPE_SYSTEM = "system";

    // =========================================================================
    // 大塚商会与信連携 エラーメッセージキー (messages.properties)
    // =========================================================================

    /** 必須入力エラー */
    public static final String OTSUKA_ERR_REQUIRED = "OTSUKA.ERR.REQUIRED";

    /** 最大バイト数超過エラー */
    public static final String OTSUKA_ERR_MAX_BYTES = "OTSUKA.ERR.MAX_BYTES";

    /** 半角数字チェックエラー */
    public static final String OTSUKA_ERR_NUMERIC = "OTSUKA.ERR.NUMERIC";

    /** UN1M013登録失敗エラー */
    public static final String OTSUKA_ERR_DB_INSERT = "OTSUKA.ERR.DB_INSERT";

    /** ITO既存申込重複エラー */
    public static final String OTSUKA_ERR_ITO_DUP = "OTSUKA.ERR.ITO_DUP";

    /** 与信依頼管理No重複エラー */
    public static final String OTSUKA_ERR_IRAINO_DUP = "OTSUKA.ERR.IRAINO_DUP";

    /** 変更申込エラー */
    public static final String OTSUKA_ERR_HENKOU_MODIFY = "OTSUKA.ERR.HENKOU_MODIFY";

    /** 変更申込対象ITO未取得エラー */
    public static final String OTSUKA_ERR_HENKOU_NO_SEIRINO = "OTSUKA.ERR.HENKOU_NO_SEIRINO";

    /** 変更区分異常値エラー */
    public static final String OTSUKA_ERR_HENKOU_INVALID = "OTSUKA.ERR.HENKOU_INVALID";

    /** 店課未指定エラー */
    public static final String OTSUKA_ERR_VEND_DEP_REQ = "OTSUKA.ERR.VEND_DEP_REQ";

    /** 店課マスタマッピングエラー */
    public static final String OTSUKA_ERR_VEND_DEP_MAP = "OTSUKA.ERR.VEND_DEP_MAP";

    /** 担当者（漢字）未入力エラー */
    public static final String OTSUKA_ERR_VEND_TANTO_REQ = "OTSUKA.ERR.VEND_TANTO_REQ";

    /** 利用不可文字エラー */
    public static final String OTSUKA_ERR_INVALID_CHAR = "OTSUKA.ERR.INVALID_CHAR";

    /** 契約区分リース以外エラー */
    public static final String OTSUKA_ERR_KEIYAKU_LEASE = "OTSUKA.ERR.KEIYAKU_LEASE";

    /** リース料（月額）桁数超過エラー */
    public static final String OTSUKA_ERR_MONLAMT_LEN = "OTSUKA.ERR.MONLAMT_LEN";

    /** 物件価格合計桁数超過エラー */
    public static final String OTSUKA_ERR_VENDAMT_LEN = "OTSUKA.ERR.VENDAMT_LEN";

    /** リース料・購入額双方未設定エラー */
    public static final String OTSUKA_ERR_AMT_BOTH_EMPTY = "OTSUKA.ERR.AMT_BOTH_EMPTY";

    /** リース期間未入力エラー */
    public static final String OTSUKA_ERR_CONTMONS_REQ = "OTSUKA.ERR.CONTMONS_REQ";

    /** リース期間上限超過エラー */
    public static final String OTSUKA_ERR_CONTMONS_OVER = "OTSUKA.ERR.CONTMONS_OVER";

    /** 物件種類未設定エラー */
    public static final String OTSUKA_ERR_BUKKEN_REQ = "OTSUKA.ERR.BUKKEN_REQ";

    /** 物件種類マッピングエラー */
    public static final String OTSUKA_ERR_BUKKEN_MAP = "OTSUKA.ERR.BUKKEN_MAP";

    /** 契約先法人格未入力エラー */
    public static final String OTSUKA_ERR_HOUJIN_REQ = "OTSUKA.ERR.HOUJIN_REQ";

    /** 契約先法人格マッピングエラー */
    public static final String OTSUKA_ERR_HOUJIN_MAP = "OTSUKA.ERR.HOUJIN_MAP";

    /** 郵便番号未設定エラー */
    public static final String OTSUKA_ERR_ZIP_REQ = "OTSUKA.ERR.ZIP_REQ";

    /** 都道府県コード取得エラー */
    public static final String OTSUKA_ERR_ZIP_PREF = "OTSUKA.ERR.ZIP_PREF";

    /** 市区町村コード取得エラー */
    public static final String OTSUKA_ERR_ZIP_CITY = "OTSUKA.ERR.ZIP_CITY";

    /** 契約先名（漢字）未入力エラー */
    public static final String OTSUKA_ERR_CHOSA_NM_REQ = "OTSUKA.ERR.CHOSA_NM_REQ";

    /** 契約先名（カナ）未入力エラー */
    public static final String OTSUKA_ERR_CHOSA_KN_REQ = "OTSUKA.ERR.CHOSA_KN_REQ";

    /** 市区町村以下名未入力エラー */
    public static final String OTSUKA_ERR_ADDR_REQ = "OTSUKA.ERR.ADDR_REQ";

    /** 電話番号未設定エラー */
    public static final String OTSUKA_ERR_TEL_REQ = "OTSUKA.ERR.TEL_REQ";

    /** 電話番号形式異常エラー */
    public static final String OTSUKA_ERR_TEL_INVALID = "OTSUKA.ERR.TEL_INVALID";

    /** TDB企業番号半角数字エラー */
    public static final String OTSUKA_ERR_KIGYO_NUMERIC = "OTSUKA.ERR.KIGYO_NUMERIC";

    /** ESB申込登録Webサービス異常 */
    public static final String OTSUKA_ERR_ESB_CALL_FAILED = "OTSUKA.ERR.ESB_CALL_FAILED";
}
