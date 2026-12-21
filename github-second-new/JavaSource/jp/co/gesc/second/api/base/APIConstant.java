package jp.co.gesc.second.api.base;

public class APIConstant {
    public static final String API_USER_TYPE_INTERNAL = "01";
    public static final String API_USER_TYPE_EXTERNAL = "02";

    public static final String API_APP_UPDATE_TYPE_NOTICE = "1";

    public static final String API_APP_JUDGE_YES = "1";
    public static final String API_APP_JUDGE_NO = "2";

    public static final String API_APP_STYLE_LOAN = "504";//ローン
    public static final String API_APP_STYLE_LEASE = "701";//リース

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
    // add by WangYaoguo 2018.09.19 SMART Chappie Start
    public static final String API_SEND_STATUS_CHECKING = "10"; // 簡易チェック中
    public static final String API_SEND_STATUS_CHECK_NG = "11"; // 簡易チェックNG
    public static final String API_SEND_STATUS_BASE_CHECKING = "20"; // 本チェック中
    public static final String API_SEND_STATUS_BASE_CHECKING_NG = "21"; // 本チェックNG
    public static final String API_SEND_STATUS_BASE_CHECK_OVER = "30"; // 完了
    // add by WangYaoguo 2018.09.19 SMART Chappie End
}
