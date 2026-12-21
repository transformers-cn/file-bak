package jp.co.smfl.second.constant;

public class APIConstant {
    public static final String API_USER_TYPE_INTERNAL = "01";
    public static final String API_USER_TYPE_EXTERNAL = "02";

    public static final String API_APP_UPDATE_TYPE_NOTICE = "1";

    public static final String API_APP_JUDGE_YES = "1";
    public static final String API_APP_JUDGE_NO = "2";

    public static final String API_APP_STYLE_LOAN = "504";//ローン
    public static final String API_APP_STYLE_LEASE = "1901";//リース
    public static final String API_APP_STYLE_NOBEFLAG = "1904";//延払
    public static final String API_APP_STYLE_TATEFLAG = "8032";//立替払
    
    public static final String ITO_APP_STYLE_LEASE = "701";//リース
    public static final String ITO_APP_STYLE_NOBEFLAG = "507";//延払
    public static final String ITO_APP_STYLE_TATEFLAG = "503";//立替払
    
    public static final String API_APP_TORITYPE_LEASE = "1";//リース
    public static final String API_APP_TORITYPE_LEASE_NAME = "リース";//リース
    public static final String API_APP_TORITYPE_NOBE = "2";//延払
    public static final String API_APP_TORITYPE_NOBE_NAME = "延払";//延払
    public static final String API_APP_TORITYPE_TATE = "3";//立替払
    public static final String API_APP_TORITYPE_TATE_NAME = "立替払";//立替払

    public static final String API_APP_STYLE_TYPE_LOAN = "2";//ローン
    public static final String API_APP_STYLE_TYPE_LEASE = "1";//リース

    public static final String API_APP_TYPE_CHECK_NEW="0";

    public static final String API_APP_TYPE_CHECK_GU="1";

    public static final String API_APP_TYPE_NEW="1";

    public static final String API_APP_TYPE_GU="3";

    public static final String API_APP_METHOD_INTERNAL_Q="Q";

    public static final String API_APP_METHOD_EXTERNAL_P="P";

    public static final String API_APP_AMMOUNT_MONTHLY="1";
    public static final String API_APP_AMMOUNT_PRODUCT="2";

    public static final String API_SEND_STATUS_CHECKING = "10"; // 簡易チェック中
    public static final String API_SEND_STATUS_CHECK_NG = "11"; // 簡易チェックNG
    public static final String API_SEND_STATUS_BASE_CHECKING = "20"; // 本チェック中
    public static final String API_SEND_STATUS_BASE_CHECKING_NG = "21"; // 本チェックNG
    public static final String API_SEND_STATUS_BASE_CHECK_OVER = "30"; // 完了
}
