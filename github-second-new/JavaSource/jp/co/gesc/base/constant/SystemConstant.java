package jp.co.gesc.base.constant;


/**
 * システム内で共通的に利用される定数群のコンスタンツ
 * を定義するクラス。
 */
public class SystemConstant {

	/** セッションにユーザー情報を保管するためのキー **/
	public static final String USER_APP_INFO_KEY = "USER_APP_INFO_KEY";
	/** アプリケーションロックイン先を保管ためのキー **/
	public static final String ACCESS_APP_INFO_KEY = "ACCESS_APP_INFO_KEY";
	/** 認証用ユーザーキー **/
	//コードレビュー対応 by WANGZHEN START     属性ファイルからキーの値をクラスに実装するよう修正
	public static final String CREDENTIAL_USERID_KEY = "userId";
	public static final String CREDENTIAL_USERPWD_KEY = "userPwd";
	/** 認証情報の取得方法　Request、Header、Cookie **/
	public static final String CREDENTIAL_ID_METHOD = "";
	//コードレビュー対応 by WANGZHEN END
	
	/** スコープはセッションであるActionFormの接尾語 **/
	public static final String ACTIONFORM_SUFFIX = "Form";

	public static final String RELOAD_ACTIONFORM = "RELOAD_" + ACTIONFORM_SUFFIX;
	public static final String RELOAD_PATH = "RELOAD_PATH";
	public static final String MENU_PATH = "MENU_PATH";

	/** 業務チェックのメッセージのキー **/
	public static final String BUSINESS_MESSAGE = "BUSINESS_MESSAGE";

	/**参照ドキュメント情報PATH**/
	public static  final String ADVICEFILEPATH  = "/doc/";
	/** グロバール環境設定ファイルの名前 **/
	public static final String ENV_FILE = "environment.properties";
	/** メッセージマッピングファイルの名前（エラーメッセージと業務メッセージを含む） **/
	public static final String MESSAGE_FILE = "message.properties";
	/** SVF帳票印刷の配置ファイルの名前 **/
	public static final String SVF_CONFIG_FILE = "svfconfig.properties";
	/** CSV配置ファイルの名前 **/
	public static final String CSV_CONFIG_FILE = "csvconfig.properties";
	/** systemConstant 配置ファイルの名前 */
	public static  final String SYSTEM_CONSTANT_FILE  = "systemConstant.properties";
	/** mail送信 配置ファイルの名前 */
	public static  final String MAIL_FILE  = "mail.properties";
	/** mail送信 配置ファイルの名前 */
	public static  final String DATAACCESS_FILE  = "dataAccessContext.xml";
	/** mail送信 配置ファイルの名前 */
	public static  final String APPLICTION_FILE  = "applicationContext.xml";
	/** freemarker 配置ファイルの名前 */
	public static final String FREEMARKER_FILE = "freemarker.properties";
	/** mail送信 配置ファイルの名前 */
	//public static  final String APPLICTION_PATH  = "D:/second/WEB-INF/";*******************************************************************************************
	public static  final String APPLICTION_PATH  = "D:/second/ApplicationPro/";

	/** カンマ **/
	public static final String COMMA_SEPARATOR = ",";
	/** タプ **/
	public static final String TAB_SEPARATOR = "\t";
	

	//--------------------------------------------------
	// 定数定義
	//--------------------------------------------------
    /** テーブル名：ストアマスタ */
	public static final String TB_STOREMASTER					= "un2m003";
    /** テーブル名：銀行マスタ */
	public static final String TB_GINKOMASTER					= "un2m004";
    /** テーブル名：銀行支店マスタ */
	public static final String TB_GINKOSHITENMASTER			= "un2m005";
    /** テーブル名：契約内容一覧 */
	public static final String TB_KEIYAKUNAIYO				= "un2m025";
    /** テーブル名：郵便番号マスタ */
	public static final String TB_YUBINNOMASTER				= "un2m035";
    /** テーブル名：支払予定実績支払先金額集計ファイル */
	public static final String TB_SHIHARAI_SHIHARAISAKISHUKEI	= "un2m051";
    /** テーブル名：支払予定実績ストア金額集計ファイル */
	public static final String TB_SHIHARAI_STORESHUKEI		= "un2m052";
    /** テーブル名：支払予定実績明細ファイル */
	public static final String TB_SHIHARAI_MEISAI				= "un2m053";
    /** テーブル名：決済口座変更ファイル */
	public static final String TB_KESSAIKOZAHENKO				= "un2m054";
    /** テーブル名：DB閉塞管理 */
	public static final String TB_DBHEISOKUKANRI				= "un2m201";
    /** テーブル名：更新日付管理 */
	public static final String TB_KOSHINHIDUKEKANRI			= "un2m203";
	/** テーブル名：ＷＥＢ申込内容 */
	public static final String TB_WEBMAOWUSHIKOMITAIYAOU		= "un1m009";
	/** テーブル名：大塚商会申込情報 */
	public static final String TB_OTSUKAMOSIKOMIZYOHO			= "un1m013";
	
	
	/**B004 リスト　コード　**/
	/**完了予定月*/
	public static final String LIST_KANRYONENGETSU = "C02";
	/**表示件数*/
	public static final String LIST_MAXROWS = "C06";
	/**SECONDサービス*/
	public static final String LIST_SECONDSERVICE				= "C07";
	/**HOST:Web区分*/
	public static final String LIST_HOSTWEB					= "C08";
	/**HOST:取引状態*/
	public static final String LIST_HOSTSTOP					= "C09";
	/**設立年月*/
	public static final String LIST_SETSUYMD = "C11";
	/**法人呼称*/
	public static final String LIST_HIKOKBN = "00010";

	
	/**毎でページ切替で検索結果を表示件数設定*/
	public static final String MAINTENANCE_MAX_PAGE			= "500";
	public static final String STORESEARCH_MAX_PAGE			= "100";
	/**EXCELファイル読込最大行数 */
	public static final int EXCEL_MAX_LINES = 1000;
	
	public static final String THREE_ZERO = "000";
	
	// MOD BY HUDONG 20090818 FOR SBK-0006100047 START
	/** 通常時パスワード有効期間 */
	public static final String TERM_TUJYO_PWD = "TERM_TUJYO_PWD";
	
	/** 初期化後パスワード有効期間 */
	public static final String TERM_SYOKI_PWD = "TERM_SYOKI_PWD";
	
	/** 期限切れまでの日数 */
	public static final String TERM_ALERT_PWD = "TERM_ALERT_PWD";
	// MOD BY HUDONG 20090818 FOR SBK-0006100047 END
	
	/** ESBユーザ */
	public static final String ESB_WEBSERVICE_USER = "ESB_WEBSERVICE_USER";
	
	/** ESBパスワード */
	public static final String ESB_WEBSERVICE_PWD = "ESB_WEBSERVICE_PWD";
	
	/** パスワード変更の最短期間 */
	public static final String MIN_PWD_CHANGE_DAYS = "MIN_PWD_CHANGE_DAYS";	

	/** パスワードの最大失敗入力回数 */
	public static final String MAX_PWD_FAILED_CNT = "MAX_PWD_FAILED_CNT";
	
	/** 未設定*/
	public static final String UNDEFINE = "未設定";
	

	/** 代表電話番号上限桁数. */
	public static final int MAX_HONTELNO  = 14;

	/** 住所上限桁数. */
	public static final int MAX_KEIJUSHON = 60;
	/** 住所(フリカナ)上限桁数. */
	public static final int MAX_KEIJUSHO = 50;
	/** 代表者（漢字）上限桁数. */
	public static final int MAX_DAINAMN   = 60;
	/** 代表者（フリガナ）上限桁数. */
	public static final int MAX_DAINAM    = 30;	
	/** 代表者（フリガナ） 全角 上限桁数. */
	public static final int MAX_DAINAM2    = 60;	
	/** 設立年月上限桁数. */
	public static final int MAX_SETSUYMD    = 2;
	/** 法人名(会社名)上限桁数. */
	public static final int MAX_KEINAM_N	= 60;
	/** 期間上限値. */
	public static final int MAX_KIKAN     = 108;
	/** 品名最大長. */
	//MOD 2013/04/17 商品名上限桁数 50に変更 By Jiangmq
	public static final int MAX_HINNAM = 50;
	/** 総額上限桁数. */
	public static final int MAX_SOGAKK    = 10;
	/** 郵便番号の前3桁上限桁数. */
	public static final int MAX_ZIPNO1    = 3;	
	/** 郵便番号の後4桁上限桁数. */
	public static final int MAX_ZIPNO2    = 4;
	/** 年商上限桁数. */
	public static final int MAX_NENSHO     = 8;
	/** 資本金上限桁数. */
	public static final int MAX_SHIHONKIN     = 6;
	/** ご担当者部署名上限桁数. */
	public static final int MAX_STRTANCD    = 40;
	/** ご担当者名上限桁数. */
	public static final int MAX_STETANNM    = 60;
	/** 数量1上限桁数. */
	public static final int MAX_SU1   = 4;
	/** 数量2上限桁数. */
	public static final int MAX_SU2   = 4;
	/** 数32上限桁数. */
	public static final int MAX_SU3   = 4;
	/** リース期間上限桁数. */
	public static final int MAX_KIKAN_L  = 3;
	/** 支払回数上限桁数.*/
	public static final int MAX_KAISU1  = 3;
	/** 物件価格合計（税込）上限桁数. */
	public static final int MAX_KNTAK1  = 10;
	/** 型式1上限桁数. */
	public static final int MAX_KATA1 = 15;
	/** 物件価格合計（税抜）上限桁数. */
	public static final int MAX_KNTAK  = 10;
	/** 月額リース料（税抜）上限桁数. */
	public static final int MAX_KETTAK  = 10;
	/** 型式2上限桁数. */
	public static final int MAX_KATA2 = 15;
	/** 型式3上限桁数. */
	public static final int MAX_KATA3 = 15;
	/** 物件名１の商品名上限桁数.*/
	//MOD 2013/04/17 商品名上限桁数 50に変更 By Jiangmq Start
	public static final int MAX_HINNAM1INP = 50;
	/** 物件名2の商品名上限桁数.*/
	public static final int MAX_HINNAM2INP = 50;
	/** 物件名3の商品名上限桁数.*/
	public static final int MAX_HINNAM3INP = 50;
	//MOD 2013/04/17 商品名上限桁数 50に変更 By Jiangmq End
	/** 設置住所上限桁数. */
	public static final int MAX_SECHIJUSHO = 100;
	/** 検索用契約者名上限桁数. */
	public static final int MAX_KENSAKUKEIYAKUSYANAME = 60;
	/** 検索用電話番号上限桁数. */
	public static final int MAX_ANKKENTELNO = 14;
	// ADD BY WANGZHEN FOR 電話申込（担当者情報確認） START
	/** 本店コード上限桁数. */
	public static final int MAX_HONTENCD = 6;
	/** 検索用ストア名（カナ）上限桁数. */
	public static final int MAX_KENSTRNAME = 30;
	
	/** 取引店担当者上限桁数. */
	public static final int MAX_TORIASUKAIUSERNAME = 24;	
	
	/** 申込コメント上限桁数. */
	public static final int MAX_MOUCMT	= 40;
	
	/** メッセージ　取扱店担当者. */
	public static final String STRMSG_TORIASUKAIUSERNAME = "取扱店担当者";	
	// ADD BY HUDONG 20120416 FOR S0120006 START
	/** メッセージ　営業担当者. */
	public static final String STRMSG_EIGYOUSERNAME = "案件担当者名";
	// ADD BY HUDONG 20120416 FOR S0120006 END
	/** メッセージ　本店コード. */
	public static final String STRMSG_HONTENCD = "本店コード";	
	/** メッセージ　ストア名（カナ）. */
	public static final String STRMSG_KENSTORENAME = "ストア名（カナ）";	
	// ADD BY WANGZHEN FOR 電話申込（担当者情報確認） END
	// ADD BY JiangYun FOR 電話申込（担当者情報確認） START
	/** メッセージ　申込受付時間. */
	public static final String STRMSG_UKETUKEYMDHHMM = "申込受付時間";
	// ADD BY JiangYun FOR 電話申込（担当者情報確認） END
	/** メッセージ　住所桁数. */
	public static final String STRMSG_KEIJUSHON = "住所";
	/** メッセージ　住所(フリカナ). */
	public static final String STRMSG_KEIJUSHO = "住所(フリカナ)";
	/** メッセージ　代表者（フリガナ）. */
	public static final String STRMSG_DAINAM    = "代表者（フリガナ）";
	
	/** メッセージ　代表者（フリガナ）のセイ. */
	public static final String STRMSG_DAINAM1    = "代表者（フリガナ）のセイ";
	/** メッセージ　代表者（フリガナ）のメイ. */
	public static final String STRMSG_DAINAM2    = "代表者（フリガナ）のメイ";
	
	/** メッセージ　代表者（漢字）. */
	public static final String STRMSG_DAINAMN   = "代表者（漢字）";
	
	/** メッセージ　代表者（漢字）の姓. */
	public static final String STRMSG_DAINAMN_N1   = "代表者（漢字）の姓）";
	/** メッセージ　代表者（漢字）の名. */
	public static final String STRMSG_DAINAMN_N2   = "代表者（漢字）の名";
	/** メッセージ　代表電話番号. */
	public static final String STRMSG_HONTELNO  = "代表電話番号";
	
	/** メッセージ　代表電話番号(市外局番). */
	public static final String STRMSG_HONTELNO1  = "市外局番";
	/** メッセージ　市外局番の最小桁数 */
	public static final String STRMSG_HONTELNO1_MIN_LEN  = "2";
	/** メッセージ　市外局番の最小桁数チェックメッセージ */
	public static final String STRMSG_HONTELNO1_MSG  = "２桁以上";
	/** メッセージ　市外局番のフリーダイヤル番号 */
	public static final String STRMSG_HONTELNO1_FREE  = "0120";
	
	
	/** メッセージ　代表電話番号(市内局番). */
	public static final String STRMSG_HONTELNO2  = "市内局番";
	/** メッセージ　市内局番の最大桁数 */
	public static final String STRMSG_HONTELNO2_MAX_LEN  = "4";
	/** メッセージ　市内局番の最大桁数チェックメッセージ */
	public static final String STRMSG_HONTELNO2_MSG  = "１～４桁";	
	
	/** メッセージ　代表電話番号(加入者番号). */
	public static final String STRMSG_HONTELNO3  = "加入者番号";
	/** メッセージ　加入者番号の固定桁数 */
	public static final String STRMSG_HONTELNO3_LEN  = "4";
	/** メッセージ　加入者番号の固定桁数チェックメッセージ */
	public static final String STRMSG_HONTELNO3_MSG  = "４桁";
	
	/** メッセージ　フリーダイヤルの番号. */
	public static final String STRMSG_HONTELNO_FREE  = "フリーダイヤルの番号";
	
	/** メッセージ　設立年月. */
	public static final String STRMSG_SETSUYMD  = "設立年月";
	
	/** メッセージ　設立年月の元号. */
	public static final String STRMSG_SETSUYMD_REK  = "設立年月の元号";
	/** メッセージ　設立年月の年. */
	public static final String STRMSG_SETSUYMD_YEAR  = "設立年月の年";
	/** メッセージ　設立年月の月. */
	public static final String STRMSG_SETSUYMD_MONTH  = "設立年月の月";
	
	
	/** メッセージ　法人名会社名. */
	public static final String STRMSG_KEINAM_N    = "法人名(会社名)";
	/** メッセージ　法人名フリガナ. */
	public static final String STRMSG_KEINAM    = "法人名フリガナ";
	
	//ADD BY SUNJIAYANG FOR サーバのチェックメッセジー内容表示位置調整 START
	/** メッセージ　契約法人名. */
	public static final String STRMSG_KYKKEINAM_N  = "契約法人名";
	/** メッセージ　契約法人名（フリガナ）. */
	public static final String STRMSG_KYKKEINAM  = "契約法人名（フリガナ）";
	/** メッセージ　以下住所. */
	public static final String STRMSG_KJD_N = "以下住所";
	/** メッセージ　以下住所（フリガナ）. */
	public static final String STRMSG_KJD = "以下住所（フリガナ）";
	/** メッセージ　郵便番号前３桁. */
	public static final String STRMSG_ZIPNO_FT = "郵便番号前３桁";
	/** メッセージ　郵便番号後４桁. */
	public static final String STRMSG_ZIPNO_LF = "郵便番号後４桁";
	
	//	ADD BY SUNJIAYANG FOR サーバのチェックメッセジー内容表示位置調整 END
	
	/** エラーメッセージ　商品 整合性チェック. */
	public static final String STRMSG_HINNAM    = "物件選択の商品名が”その他”の場合、商品名";//"区分がその他の場合、商品名";
	/** ＷＥＢ取引種類　リース. */
	public static final String WEBTORSYU_LEASE  = "1";
	/** ＷＥＢ取引種類　ビジネスローン. */
	public static final String WEBTORSYU_lOAN   = "2";
	/** 様式NO　リース. */
	public static final String STYLENO_LEASE  = "701";
	/** 様式NO　ビジネスローン. */
	public static final String STYLENO_lOAN   = "504";
	/** 様式（取引種類）名称　リース. */
	public static final String STYLENM_LEASE  = "リース";
	/** 様式（取引種類）名称　ビジネスローン. */
	public static final String STYLENM_lOAN   = "ビジネスローン";
	/** メッセージ　回数. */
	public static final String STRMSG_KAISU     = "回数";
	/** メッセージ　月額リース料（税抜）. */
	public static final String STRMSG_GETGAK    = "月額リース料（税抜）";
	/** メッセージ　物件価格合計（税抜）. */
	public static final String STRMSG_BKNGAKN   = "物件価格合計（税抜）";
	/** 郵便番号 */
	public static final String STRMSG_ZIPNO    = "郵便番号";
	/** 郵便番号前 */
	public static final String STRMSG_ZIPNO_B    = "郵便番号前";
	/** 郵便番号後 */
	public static final String STRMSG_ZIPNO_A    = "郵便番号後";
	
	/** 郵便番号の前3桁 */
	public static final String STRMSG_ZIPNO1    = "郵便番号の前３桁";	
	/** 郵便番号の後4桁 */
	public static final String STRMSG_ZIPNO2    = "郵便番号の後４桁";	
	
	/** お申込形態 */
	public static final String STRMSG_WEBMOUKEI    = "お申込形態";
	
	/** 法人呼称 */
	public static final String STRMSG_HiKOKBN    = "法人呼称";
	//ADD BY HUDONG 20120622 FOR TDB引用 START
	/** 法人呼称 */
	public static final String STRMSG_HOKOZGKBN    = "呼称（前・後）";
	/** 法人名（カナ） */
	public static final String STRMSG_HOJINKANA    = "法人名（カナ）";
	//ADD BY HUDONG 20120622 FOR TDB引用 END
	/** 資本金 */
	public static final String STRMSG_SHIHONKIN   = "資本金";
	
	/** 万円単位 */
	public static final String STRTANYI_MANEN   = "万円";	
	
	/** 百万円単位 */
	public static final String STRTANYI_HIAKUMANEN   = "万円";		
	
	/** 年商 */
	public static final String STRMSG_NENSHO   = "年商";
	/** ご担当者部署名 */
	public static final String STRMSG_STRTANCD   = "ご担当者部署名";
	/** ご担当者名 */
	public static final String STRMSG_STETANNM   = "ご担当者名";
	
	// ADD BY HUDONG FOR 電話申込（共通改修） START
	/** 商品区分 */
	public static final String STRMSG_HINKBN1   = "商品区分";
	
	/** 商品名 */
	public static final String STRMSG_HINNAM1CMB   = "商品名";
	// ADD BY HUDONG FOR 電話申込（共通改修） END
	/** 商品区分の物件履歴 */
	// MOD BY JIMINGLU FOR S0130016 START
	public static final String STRMSG_HINKBN_07   = "01";
	// MOD BY JIMINGLU FOR S0130016 END
	/** 商品区分の申込済商品 */
	// MOD BY JIMINGLU FOR S0130016 START
	public static final String STRMSG_HINKBN_08   = "00";
	// MOD BY JIMINGLU FOR S0130016 END
	/** 申込済商品 */
	public static final String STRMSG_HINKBN_NM   = "申込済商品";
	/** その他商品CD */
	public static final String STRMSG_HINNAM1CMB_OTHER   = "ZZZ999";
	/** その他商品名 */
	public static final String STRMSG_HINNAM1CMB_OTHER_NM   = "その他";
	/** 数量 */
	public static final String STRMSG_SU   = "数量";
	
	/** 型式 */
	public static final String STRMSG_KATA  = "型式";
	/** 型式１ */
	public static final String STRMSG_KATA1 = "型式１";
	/** 型式2 */
	public static final String STRMSG_KATA2 = "型式2";
	/** 型式3 */
	public static final String STRMSG_KATA3 = "型式3";

	
	/** リース期間 */
	public static final String STRMSG_KIKAN  = "リース期間";
	/** 支払回数 */
	public static final String STRMSG_KAISU1  = "支払回数";
	/** 物件価格合計（税込） */
	public static final String STRMSG_KNTAK1  = "物件価格合計（税込）";
	
	
	/** 物件価格合計（税抜） */
	public static final String STRMSG_KNTAK  = "物件価格合計（税抜）";
	/** 月額リース料（税抜） */
	public static final String STRMSG_KETTAK  = "月額リース料（税抜）";
	
	/** 物件名１の商品名 */
	public static final String STRMSG_HINNAM1INP = "物件名１の商品名";
	/** 物件名2の商品名 */
	public static final String STRMSG_HINNAM2INP = "物件名2の商品名";
	/** 物件名3の商品名 */
	public static final String STRMSG_HINNAM3INP = "物件名3の商品名";
	
	/** 設置場所 */
	public static final String STRMSG_SECHIJUSHO = "設置場所";
	
	/** 設置場所区分 お客様住所と同じ */
	public static final String STRMSG_SECHIJUSHO_SAME = "1";
	
	//Add by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/08/26 Start
	/** 設置場所区分 自営店（勤務先）所在地と同じ */
	public static final String STRMSG_SECHIJUSHO_JIEYI = "2";
	//Add by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/08/26 End
	
	/** 設置場所区分 他（下記項目に入力ください） */
	public static final String STRMSG_SECHIJUSHO_DIFF = "3";
	
	/** 設置場所区分名称 お客様住所と同じ */
	public static final String STRMSG_SECHIJUSHO_NM_SAME = "お客様住所と同じ";
	
	//Add by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/08/26 Start
	/** 設置場所区分 自営店（勤務先）所在地と同じ */
	public static final String STRMSG_SECHIJUSHO_NM_JIEYI = "勤務先と同様";
	//Add by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/08/26 End
	
	/** 設置場所区分名称 その他（下記項目に入力ください） */
	public static final String STRMSG_SECHIJUSHO_NM_DIFF = "その他";
	
	/** 商品名 */                      
	public static final String STRMSG_HINNAMINP = "商品名";
	/** 法人名. */
	public static final String STRMSG_KENSAKUKEIYAKUSYANAME = "法人名";
	/** メッセージ　電話番号. */
	public static final String STRMSG_ANKKENTELNO = "電話番号";
	/**利用開始日*/
	public static final String STRMSG_ANKRIYOYMD = "利用開始日";
	/**利用停止日*/
	public static final String STRMSG_ANKRIYOTEIYMD = "利用停止日";
	/**Web申込 受付のご連絡*/
	public static final String STRMSG_SUBJECT = "Web申込 受付のご連絡";
	
	//Add by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/11 Start
	/**Web申込 受付のご連絡*/
	public static final String STRMSG_HINKBN = "01";
	/**Web申込 受付のご連絡*/
	public static final String STRMSG_HINKBNNM = "過去6か月の契約物件から選択・その他";
	//Add by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/11 End
	
	/** 令和 */
	public static  final String REIWA  = "R"; // 2019/03 add by ShanYi for 年号変更
	/** 平成 */
	public static  final String HEISEI  = "H";
	/** 昭和 */
	public static final String SHOWA   = "S";
	/** 大正 */
	public static final String TAISHO  = "T";
	/** 明治 */
	public static final String MEIJI   = "M";
	
	/** 商品区分コード. */
	public static final String CODE1_HINKBN  = "00030";	//(WEB申込時の商品区分)
	public static final String CODE1_HINKBN_TEL  = "00040";//(電話申込時の商品区分)
	/** 商品区分コード. */
	public static final String CODE1_HINKBN_1  = "00035";//(WEB申込時の商品区分)
	public static final String CODE1_HINKBN_1_TEL  = "00045";//(電話申込時の商品区分)
	/** 法人呼称コード. */
	public static final String CODE1_HOKOKBN = "00010";
	/** デフォルトコード. */
	public static final String STR_DEFAULT  = "0";
	/** 法人前後区分　前. */
	public static final String HOKOZGKBN_BEF = "1";
	/** 法人前後区分　後. */
	public static final String HOKOZGKBN_AFT = "2";
	
	/** 取引区分（引受書有無） */
	public static final String CODE1_HIKIUKE = "00055";	
	
	/**完了予定月*/
	public static  final String KANRYONENGETSU  = "1";
	/**完了予定月*/
	public static  final int MAXROWS  = 10;


	/**WebServiceのトランザクション (ＵＮＴ００1)名称*/
	public static  final String WEB_SERVICE_UNT001  = "申込検索";
	
	/**WebServiceのトランザクション (ＵＮＴ００2)名称*/
	public static  final String WEB_SERVICE_UNT002  = "既契約顧客情報取得";
	
	/**WebServiceのトランザクション (ＵＮＴ００3)名称*/
	public static  final String WEB_SERVICE_UNT003  = "申込情報送信";	
	
	/**WebServiceのトランザクションＩＤ (ＵＮＴ００4)*/
	public static  final String WEB_SERVICE_TRANS_ID_UNT004  = "UNT004";	
	
	// ADD BY SUNJIAYANG FOR ITO機種コ－ドを追加 2014/01/17
	/**グレードアップ物件判断条件機種コード**/
	public static final String ITO_MODELCD = "ZZZ002";
	
	/**コード種別：商品名用 */
    public  static  final   String CODETYPE_SHOHIN	= "001";
    
    /**
     ***************************************************
     * PDF帳票出力用
     * **************************************************
     */
	/** PDF帳票ファイル拡張子 */
    public static final String PDFSUFFIX = ".pdf";
    
    /** PDF 帳票ファイル格納フォルダ */
    public static final String SVF_PDF_DIR = "PDFDir";

    /** PDF サーバーの接続アドレス */
    public static final String SVF_DEFAULT_HOSTURL = "HostURL";
    
    /** 支払明細 PDFファイル　prefix名　キー*/
    public static final String SVF_SHIHARAIMEISAI_PDF_PRENAME_KEY = "ShiharaiMeisai";
    
    /** 支払先別 フォーム　キー*/
    public static final String SVF_SHIHARAISAKIBETSU_PDF_PRENAME_KEY = "ShiharaiSakibetsu";
    
    /** Form key name in properties */
    public static final String SVF_FORM_DIR_KEY = "FormDir";
	
    /** 支払明細 フォーム　キー*/
    public static final String SVF_SHIHARAIMEISAI_FORM_NAME_KEY = "Form_Meisai";
    
    /** 支払先別 フォーム　キー*/
    public static final String SVF_SHIHARAISAKIBETSU_FORM_NAME_KEY = "Form_MiseBetsu";
    
    //add by sunjiayang for S0130002 本店集計　2013/07/04 start
    public static final String SVF_SHIHARAIMEISAISHITEN_FORM_NAME_KEY = "Form_MeisaiShiten";
    
    public static final String SVF_SHIHARAISAKIBETSUSHITEN_FORM_NAME_KEY = "Form_MiseBetsuShiten";
    //add by sunjiayang for S0130002 本店集計　2013/07/04 end
    //del by sunjiayang for GEA2_SECOND GUの作成 2013/11/25 start
    /** 契約書 フォーム　キー*/
    //public static final String SVF_KEIYAKUSYO_FORM_NAME_KEY = "Form_KeiyakuSyo";
    //del by sunjiayang for GEA2_SECOND GUの作成 2013/11/25 end
    /** 法人契約書 フォーム　キー*/
    public static final String SVF_KEIYAKUSYODISTINGUISH_FORM_NAME_KEY = "Form_KeiyakuSyoDistinguish";
    //add by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/11 Start
    /** 個人契約書 フォーム　キー*/
    public static final String SVF_KOJINKEIYAKUSYODISTINGUISH_FORM_NAME_KEY = "Form_KojinKeiyakuSyoDistinguish";
    //20160918 add by shanyi for FX注文書発行 start
    /** FX注文書フォーム　キー*/
    public static final String SVF_FxOrder1_FORM_NAME_KEY = "Form_FxOrder1";
    //20160918 add by shanyi for FX注文書発行 end
    
    //add by sunjiayang for GEA2_SECOND GUの作成 2013/11/25 start
    /** 契約書 フォーム　頁数セート用（０：出力しない　１：出力する）*/
    public static final String SVF_PAGE_FOUR = "1111000000";
    public static final String SVF_PAGE_SIX = "1111000011";
    public static final String SVF_PAGE_EIGHT = "1111111100";
    public static final String SVF_PAGE_TEN = "1111111111";
    public static final String SVF_HYOUJI_PAGE_FOUR = "4";
    public static final String SVF_HYOUJI_PAGE_SIX = "6";
    public static final String SVF_HYOUJI_PAGE_EIGHT = "8";
    public static final String SVF_HYOUJI_PAGE_TEN = "10";
    //add by sunjiayang for GEA2_SECOND GUの作成 2013/11/25 end
    /** フォーム　mode(svf用)*/
    public static final int MODE_REPORTWRITER = 4;
    
//	****************************** ZHANGNW ADD ***************************************************************	
	/** 直近ｎ日を指定 */
	public static final String TOP_NUM = "TOP_NUM";
	/** 暗号化key */
	public static final String ENCRYPTKEY = "ENCRYPTKEY";
	/** メール送信HOST */
	public static final String MAIL_HOST = "MAIL_HOST";
	/** メール送信FROM */
	public static final String MAIL_FROM = "MAIL_FROM";
	// 20160928 Add by YinDedong for FX注文書対応 Start
	/** FXメール送信FROM */
	public static final String FX_MAIL_FROM = "FX_MAIL_FROM";
	// 20160928 Add by YinDedong for FX注文書対応 End
	/** ＷＥＢ申込内容を表示するパス */
	public static final String WEB_PATH = "WEB_PATH";
	/** メール送信URL */
	public static final String MAIL_URL = "MAIL_URL";
//	****************************** ZHANGNW ADD ***************************************************************
	

	/**login*/
	public static final String PATH_LOGIN = "/login";
	/**index*/
	public static final String PATH_INDEX = "/index";
	/**INI*/
	public static final String PARAM_INI = "INI";
	/**staffMember*/
	public static final String PATH_STAFFMEMBER = "/staffMember";
	/**APPEND*/
	public static final String PATH_APPEND = "/APPEND";
	/**store*/
	public static final String PATH_STORE = "/store";
	/**A004*/
	public static final String PATH_A004 = "/A004";
	/**A006L*/
	public static final String PATH_A006L = "/A006L";
	/**A007*/
	public static final String PATH_A007 = "/A007";
	/**A007L*/
	public static final String PATH_A007L = "/A007L";
	/**A008L*/
	public static final String PATH_A008L = "/A008L";
	/**A023*/
	public static final String PATH_A023 = "/A023";
	/**A024*/
	public static final String PATH_A024 = "/A024";
	/**A025*/
	public static final String PATH_A025 = "/A025";
	/**A026*/
	public static final String PATH_A026 = "/A026";
	// ADD BY HUDONG FOR ITO対応（WEB申込ログ出力変更対応（UN1M005））20101111 START	
	/**A030*/
	public static final String PATH_A030 = "/A030";
	/**A027*/
	public static final String PATH_A027 = "/A027";
	// ADD BY HUDONG FOR ITO対応（WEB申込ログ出力変更対応（UN1M005））20101111 END
	// ADD BY HUDONG FOR 電話申込（共通改修） START
	/**申込終了*/
	public static final String PATH_OVERMOSIKOMI = "/overMosikomi";	
	// ADD BY HUDONG FOR 電話申込（共通改修） END
	
	/**C001*/
	public static final String PATH_C001 = "/C001";

	/**mobile request path   /m*/
	public static final String PATH_MOBILE = "/m";

	
	/**loginType*/
	public static final String LOGINTYPE = "/loginType";

	
	/**照会 A014*/
	public static final String APP_0 = "A014";	
	/**変更 A015*/
	public static final String APP_1 = "A015";
	/**追加 A017*/
	public static final String APP_2 = "A017";
	/**削除 A019*/
	public static final String APP_3 = "A019";
	/**パスワード初期化 A021*/
	public static final String APP_4 = "A021";
	/**パスワード A023*/
	public static final String APP_5 = "A023";
	/**メールアドレス変更 A024*/
	public static final String APP_6 = "A024";
	/**ce end CE_END*/
	public static final String APP_7 = "CE_END";
	/**A006*/
	public static final String APP_A006 = "A006";
	/**A007*/
	public static final String APP_A007 = "A007";
	/**A008*/
	public static final String APP_A008 = "A008";
	/**A025*/
	public static final String APP_A025 = "A025";
	/**A026*/
	public static final String APP_A026 = "A026";
	
	// ADD BY HUDONG FOR ITO対応（WEB申込ログ出力変更対応（UN1M005））20101111 START
	/**A030*/
	public static final String APP_A030 = "A030";
	/**A027*/
	public static final String APP_A027 = "A027";
	// ADD BY HUDONG FOR ITO対応（WEB申込ログ出力変更対応（UN1M005））20101111 END
	
	// ADD BY HUDONG FOR 電話申込（共通改修） START
	/**申込終了*/
	public static final String APP_OVERMOSIKOMI = "overMosikomi";	
	// ADD BY HUDONG FOR 電話申込（共通改修） END	
	
	/**Login*/
	public static final String APP_LOGIN = "Login";
	/**LogOut*/
	public static final String APP_LOGOUT = "LogOut";
	/**AppEnd*/
	public static final String APP_APPEND = "AppEnd";
	/**currentAppId*/
	public static final String APP_CURRENTAPPID = "currentAppId";

	/**login*/
	public static final String ACTTYPE_LOGIN = "login";
	/**logout*/
	public static final String ACTTYPE_LOGOUT = "logout";
	/**appEnd*/
	public static final String ACTTYPE_APPEND = "appEnd";

	
	/**ログイン*/
	public static final String APPNAME_LGOIN = "ログイン";
	/**契約内容一覧照会*/
	public static final String APPNAME_A006 = "契約内容一覧照会";
	/**申込内容一覧照会*/
	public static final String APPNAME_A007 = "申込内容一覧照会";
	/**支払予定実績照会*/
	public static final String APPNAME_A008 = "支払予定実績照会";
	/**お問い合わせ窓口*/
	public static final String APPNAME_A025 = "お問い合わせ窓口";
	/**WEB申込*/
	public static final String APPNAME_A026 = "WEB申込　ご担当者情報確認";
	/**各種変更　照会*/
	public static final String APPNAME_0 = "各種変更　照会";
	/**各種変更　変更*/
	public static final String APPNAME_1 = "各種変更　変更";
	/**各種変更　追加*/
	public static final String APPNAME_2 = "各種変更　追加";
	/**各種変更　削除*/
	public static final String APPNAME_3 = "各種変更　削除";
	/**パスワード初期化*/
	public static final String APPNAME_4 = "パスワード初期化";
	/**パスワード変更*/
	public static final String APPNAME_5 = "パスワード変更";
	/**メールアドレス変更*/
	public static final String APPNAME_6 = "メールアドレス変更";
	// ADD BY HUDONG FOR ITO対応（WEB申込ログ出力変更対応（UN1M005））20101111 START
	/**WEB申込　申込内容確認*/
	public static final String APPNAME_A030 = "WEB申込　申込内容確認";
	/**WEB申込　企業情報入力*/
	public static final String APPNAME_A027 = "WEB申込　企業情報入力";
	// ADD BY HUDONG FOR ITO対応（WEB申込ログ出力変更対応（UN1M005））20101111 END
	
	// ADD BY WANGZHEN FOR 電話申込（担当者情報確認） START
	/**申込終了*/
	public static final String APPNAME_overMosikomi = "申込終了";	

	/**受付方法－WEB申込*/
	public static final String ANKUKEHOU_WEB = "6";
	/**受付方法－電話申込*/
	public static final String ANKUKEHOU_TEL = "0";
	/**受付方法－携帯・メール申込*/
	public static final String ANKUKEHOU_MAIL = "1";
	/**受付方法－指定外FAX*/
	public static final String ANKUKEHOU_FAX = "2";
	/**受付方法名称－WEB申込*/
	public static final String ANKUKEHOU_NAME_WEB = "WEB申込";
	/**受付方法名称－電話申込*/
	public static final String ANKUKEHOU_NAME_TEL = "電話申込";
	/**受付方法名称－携帯・メール申込*/
	public static final String ANKUKEHOU_NAME_MAIL = "携帯・メール申込";
	/**受付方法名称－指定外FAX*/
	public static final String ANKUKEHOU_NAME_FAX = "指定外FAX";	
	/**申込コメント*/
	public static final String STRMSG_MOUCMT = "申込コメント";	
	// ADD BY WANGZHEN FOR 電話申込（担当者情報確認） END

	// ADD BY HUDONG FOR SBK[0006100058] START
	public static final String WEB_UKEHOU_NAME = "(ＷＥＢ受付分) ";
	// ADD BY HUDONG FOR SBK[0006100058] END
	
	// ADD BY HUDONG FOR 社名変更 START
	// 2018/10/16 mod by gaoyangyang for 社名変更 Start
//	public static final String COMPANY_NAME = "SMFLキャピタル";
//	public static final String COMPANY_NAME_HONSIA = "SMFLキャピタル株式会社";
//	public static final String COMPANY_DOMAIN_URL = "https://www.smflc.co.jp/";
	public static final String COMPANY_NAME = "三井住友ファイナンス＆リース";
	public static final String COMPANY_NAME_HONSIA = "三井住友ファイナンス＆リース株式会社";
	public static final String COMPANY_DOMAIN_URL = "https://www.smfl.co.jp/";
	public static final String PRIVACY_INFROMATION_URL = "https://www.smfl.co.jp/info/privacy.html";
	// 2019.11.18 add by ShanYi for Cookieポリシーリンク追加 start
	public static final String COOKIE_POLICY_URL = "https://www.smfl.co.jp/info/cookie_policy.html";
	// 2019.11.18 add by ShanYi for Cookieポリシーリンク追加 end
	public static final String SECOND_LAST_YEAR = "2011";
	// 2018/10/16 mod by gaoyangyang for 社名変更 End
	// ADD BY HUDONG FOR 社名変更 END	

	// ADD BY HUDONG FOR ｺｰﾄﾞﾚﾋﾞｭｰ(暗号化対応) START
	public static final String PWD_ENCRYPTKEY = "joijJIO4887G5WpKILPP56oija";
	// ADD BY HUDONG FOR ｺｰﾄﾞﾚﾋﾞｭｰ(暗号化対応) END	
	
	/**CEMap*/
	public static final String MAP_CEMAP = "CeMap";
	/**LogMap*/
	public static final String MAP_LOGMAP = "LogMap";
	// ADD BY WANGSHUAI FOR SECONDのQUEING化 20130308 START
	/**data NUMSE*/
	public static final String NUMSEQ = "NUMSEQ";
	/**WEB申込内容NUMSEQ*/
	public static final String WEB_NUMSEQ = "WEB申込内容NUMSEQ：";
	/**申込元区分 01:大塚*/
	public static final String MOUKBN_01 = "01";
	/**申込元区分 02:SECOND*/
	public static final String MOUKBN_02 = "02";
	// ADD BY WANGSHUAI FOR SECONDのQUEING化 20130308 END
	/**業務処理中　ID：*/
	public static final String LOG_PREFIX = "業務処理中　ID：";
	// ADD BY HUDONG FOR ITO対応（WEB申込ログ出力変更対応（UN1M005））20101111 START
	/**業務処理中　ID：*/
	public static final String LOG_PREFIX2 = "申込　ID：";
	// ADD BY HUDONG FOR ITO対応（WEB申込ログ出力変更対応（UN1M005））20101111 END
	/**logId*/
	public static final String LOG_LOGID = "logId";

	/**ng*/
	public static final String FORWARD_NG = "ng";
	/**success*/
	public static final String FORWARD_SUCCESS = "success";
	/**upd*/
	public static final String FORWARD_UPD = "upd";
	/**menu*/
	public static final String FORWARD_MENU = "menu";
	/**Index*/
	public static final String FORWARD_INDEX = "Index";
	/**A007*/
	public static final String FORWARD_SUCCESS2 = "success2";
	// ADD BY HUDONG FOR ITO対応（WEB申込ログ出力変更対応（UN1M005））20101111 START
	/**業務処理中　ID：*/
	public static final String FORWARD_RELOGIN = "relogin";
	
	public static final String FORWARD_RELOGINTOINDEX = "relogintoindex";
	// ADD BY HUDONG FOR ITO対応（WEB申込ログ出力変更対応（UN1M005））20101111 END	
	
	/**CE_TYPE*/
	public static final String CE_TYPE= "CE_TYPE";
	/**curCeAppId*/
	public static final String CURCEAPPID= "CURCEAPPID";
	/**ceBegin*/
	public static final String CEBEGIN= "CEbegin";
	
		
	
	
	/**IsLogout */
	public static final String PARAM_ISLOGOUT = "IsLogout";
	
	
	
	/**Procudureログ出力フォルダ */
	public static final String IN_CHARLOGDIR = "IN_CHARLOGDIR";
	/**Procudureログ出力ファイル名 */
	public static final String IN_CHARLOGFILE = "IN_CHARLOGFILE";
	
	/**リース*/
	public static final String ANKYOSHINO_701 = "701";
	/**ビジネスローン*/
	public static final String ANKYOSHINO_504 = "504";
	
	//ADD BY SUNJIAYANG FOR サーバのチェックメッセジー内容表示位置調整 20130121 START
	/**GESC担当者*/
	public static final String Error_EIGYOUSERNAME = "EIGYOUSERNAME";
	/**お取扱店担当者*/
	public static final String Error_TORIASUKAIUSERNAME = "TORIASUKAIUSERNAME";
	/**申込受付時間*/
	public static final String Error_UKETUKEYMDHHMM = "UKETUKEYMDHHMM";
	/**法人呼称*/
	public static final String Error_HiKOKBN = "HiKOKBN";
	/**契約法人名*/
	public static final String Error_KYKKEINAM_N = "KYKKEINAM_N";
	/**契約法人名（フリガナ）*/
	public static final String Error_KYKKEINAM = "KYKKEINAM";
	/**代表電話番号*/
	public static final String Error_HONTELNO = "HONTELNO";
	/**郵便番号*/
	public static final String Error_ZIPNO = "ZIPNO";
	/**以下住所*/
	public static final String Error_KJD_N = "KJD_N";
	/**以下住所（フリガナ）*/
	public static final String Error_KJD = "KJD";
	/**既契約引用の電話番号*/
	public static final String Error_ANKKENTELNO = "ANKKENTELNO";
	/**法人名（会社名）*/
	public static final String Error_KEINAM_N = "KEINAM_N";
	/**法人名フリガナ*/
	public static final String Error_KEINAM = "KEINAM";
	/**都道府県市区*/
	public static final String Error_KEIJUSHO_N = "KEIJUSHO_N";
	/**フリガナ*/
	public static final String Error_KEIJUSHO_N2 = "KEIJUSHO";
	/**物件価格合計*/
	//public static final String Error_STRMSG_KNTAK = "STRMSG_KNTAK";
	/**商品１*/
	public static final String Error_STRMSG_HINNAM1 = "STRMSG_HINNAM1";
	/**商品１の商品名が”その他”の場合*/
	public static final String Error_STRMSG_HINNAM1_W = "STRMSG_HINNAM1_W";
	/**数量１*/
	public static final String Error_STRMSG_SU1 = "STRMSG_SU1";
	/**型式１*/
	public static final String Error_STRMSG_KATA1 = "STRMSG_KATA1";
	/**商品２*/
	public static final String Error_STRMSG_HINNAM2 = "STRMSG_HINNAM2";
	/**商品２の商品名が”その他”の場合*/
	public static final String Error_STRMSG_HINNAM2_W = "STRMSG_HINNAM2_W";
	/**数量２*/
	public static final String Error_STRMSG_SU2 = "STRMSG_SU2";
	/**型式２*/
	public static final String Error_STRMSG_KATA2 = "STRMSG_KATA2";
	/**商品３*/
	public static final String Error_STRMSG_HINNAM3 = "STRMSG_HINNAM3";
	/**商品３の商品名が”その他”の場合*/
	public static final String Error_STRMSG_HINNAM3_W = "STRMSG_HINNAM3_W";
	/**数量３*/
	public static final String Error_STRMSG_SU3 = "STRMSG_SU3";
	/**型式３*/
	public static final String Error_STRMSG_KATA3 = "STRMSG_KATA3";
	/**金額*/
	public static final String Error_Amount = "Amount";
	/**リース期間*/
	public static final String Error_STRMSG_KAISU = "STRMSG_KAISU";
	/**住所*/
	public static final String Error_KEIJUSHON = "KEIJUSHON";
	/**支払回数*/
	public static final String Error_STRMSG_KAISU1 = "STRMSG_KAISU1";
	/**申込コメント*/
	public static final String Error_MOUCMT = "MOUCMT";
	/**本店コード*/
	public static final String Error_HONTENCD = "HONTENCD";
	/**検索用ストア名*/
	public static final String Error_KENSTORENAME = "KENSTORENAME";
	//ADD BY SUNJIAYANG FOR サーバのチェックメッセジー内容表示位置調整 20130121 END

	// ADD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 STRAT
	
	/**ユーザーID*/
	public static final String Error_RESEUSER = "RESEUSER";
	/**メール*/
	public static final String Error_RESEMAIL = "RESEMAIL";
    /**メッセージダイジェスト：SHA-256*/
    public static final String ALG_SHA256= "SHA-256";
    /** 新パスワード*/
    public static final String Error_NewPassword = "NEWPASSWORD";
    /** 旧パスワード*/
    public static final String Error_OldPassword = "OLDPASSWORD";
	// ADD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 END
	// Add by pangdeyong for 大塚へ返信　Start
	/**
	 * エラーフラグ
	 * 0:エラー無
	 */
	public static final String ERRORFLG_OTSUKA_0 = "0";
	/**
	 * チェック失敗
	 * 申込データベースのレコードのエラーフラグ
	 */
	public static final String ERROR_OTSUKA_1 = "1";
	
	/**
	 * 発信失敗
	 * 申込データベースのレコードのエラーフラグ
	 */
	public static final String ERROR_OTSUKA_2 = "2";
	
	/**
	 * ０:未送信
	 */
	public static final String SEND_ESBFLG_0 = "0";
	
	/**
	 * １：送信中
	 */
	public static final String SEND_ESBFLG_1 = "1";
	
	/**
	 * ２：送信済
	 */
	public static final String SEND_ESBFLG_2 = "2";
	
	/**
	 * ９：送信失敗
	 */
	public static final String SEND_ESBFLG_9 = "9";
	
	/**
	 * マスタテーブルの有効区分
	 * <br>
	 * 0: 有効
	 */
	public static final String FLAG_UNDELETE = "0";
	
	/**
	 * マスタテーブルの有効区分
	 * <br>
	 * 1: 無効
	 */
	public static final String FLAG_DELETED = "1";
	
	/**
	 * 法人個人区分(大塚)
	 * <br>
	 * 1: 法人
	 */
	public static final String HOJIN_KOJIN_KUBUN_HOJIN = "1";
	
	/**
	 * 法人個人区分(大塚)
	 * <br>
	 * 2: 個人
	 */
	public static final String HOJIN_KOJIN_KUBUN_KOJIN = "2";
	
	/**
	 *  SECOND通用マスタの情報区分:ADMIN_OTSUKA
	 */
	public static final String INFOTYPE_ADMIN_OTSUKA = "ADMIN_OTSUKA";
	
	/**
	 * SECOND通用マスタの情報区分:USER_OTSUKA
	 */
	public static final String INFOTYPE_USER_OTSUKA = "USER_OTSUKA";
	
	/**
	 * SECOND通用マスタの情報区分:IP_FIREWALL
	 */
	public static final String INFOTYPE_IP_FIREWALL = "IP_FIREWALL";
	
	/**
	 * 変更区分 1:新規
	 */
	public static final String HENKOUSN_CREATE = "1";
	
	/**
	 * 変更区分 2:変更
	 */
	public static final String HENKOUSN_MODIFY = "2";
	
	/**
	 * 契約区分(大塚用) 1:リース
	 */
	public static final String KEIYAKUKBN_OTSUKA_LEASE = "1";
	
	/**
	 * 申込形態 1:新規
	 */
	public static final String STRMSG_WEBMOUKEI_CREATE = "1";
	
	/**
	 * 計算指定区分 1
	 */
	public static final String CALCKBN_1 = "1";
	
	/**
	 * 計算指定区分 2
	 */
	public static final String CALCKBN_2 = "2";
	
	/**
	 * 大塚へ送信する用URL
	 */
	public static final String SEND_RETINIFO_TO_OTSUKA_URL = "SEND_RETINIFO_TO_OTSUKA_URL";
	
	/**
	 * 大塚へ送信する用項目：依頼先リース会社コード
	 */
	public static final String IRAISAKI = "0000000020";
	
	/**
	 * 大塚へ送信する用項目：審査結果 NG
	 */
	public static final String KEKKA_NG = "2";
	
	/**
	 * 大塚へ送信する後で受信結果 成功:1
	 */
	public static final String RESVFLG_SUCCESS = "1";
	
	/**
	 * 大塚へ送信する後で受信結果 失敗:2
	 */
	public static final String RESVFLG_FAILURE = "2";
	
	/**
	 * 大塚へ送信する用項目：審査結果コメント１ 個人の申込データはWEB受付できません。
	 */
	public static final String COMENT1_KOJIN = "個人の申込データはWEB受付できません。";
	
	/**
	 * 解約レベルアップサイン 1:自社
	 */
	public static final String CANCEL_CONT_SN_ZISYA = "1";
	
	/**
	 * 申込形態 3:グレードアップ
	 */
	public static final String STRMSG_WEBMOUKEI_GRADE_UP = "3";
	
	/**
	 * Blank
	 */
	public static final String STRING_BLANK = "";
	
	/**
	 * 大塚用SECOND法人格（SECONDHOUJIN）0：--------------
	 */
	public static final String SECONDHOUJIN_DEFAULT = "0";
	
	/**
	 * TDB企業番号 000000000
	 */
	public static final String TDBCODE_DEFAULT = "000000000";
	
	// Add by pangdeyong for 大塚へ返信　End
	// ADD 2013/11/15 Jiangmq For GEA2_SECOND-ログイン制御 Start
	/**
	 * 機能ID（ankmoduleid）G0021 満了予定契約件数グラフ
	 */
	public static final String ANKMODULEID_G0021 = "G0021";
	
	/**
	 * 機能ID（ankmoduleid）G0022 承認率グラフ
	 */
	public static final String ANKMODULEID_G0022 = "G0022";
	
	/**
	 * 機能ID（ankmoduleid）G0023 申込件数・申込金額グラフ
	 */
	public static final String ANKMODULEID_G0023 = "G0023";
	
	/**
	 * 機能ID（ankmoduleid）G0024 成約件数・成約金額グラフ
	 */
	public static final String ANKMODULEID_G0024 = "G0024";
	
	/**
	 * 機能ID（ankmoduleid）G0025 満了予定データ一覧
	 */
	public static final String ANKMODULEID_G0025 = "G0025";
	
	/**
	 * 機能ID（ankmoduleid）G0026 可決申込一覧（30日以内）
	 */
	public static final String ANKMODULEID_G0026 = "G0026";
	
	/**
	 * 機能ID（ankmoduleid）G0027 申込案件ステータス一覧
	 */
	public static final String ANKMODULEID_G0027 = "G0027";
	
	/**
	 * 機能利用可能区分 1:表示可
	 */
	public static final String ANKCANUSERFLG_DISPLAY = "1";
	
	/**
	 * 機能利用可能区分 0:表示不可
	 */
	public static final String ANKCANUSERFLG_HIDDEN = "0";
	
	/**
	 * sessionにtokenをセット用キー
	 */
	public static final String AJAX_TOKEN_ID = "AJAX_TOKEN_ID";
	
	/**
	 * 写真のフォルダ
	 */
	public static final String PHOTO_FOLDER = "PHOTO_FOLDER";
	
	/**
	 * 画面案内情報 メッセージ
	 */
	public static final String GUIDE_INFO_MESSAGE = "GUIDE_INFO_MESSAGE";
	
	/**
	 * 画面案内情報 写真名
	 */
	public static final String GUIDE_INFO_PHOTO = "GUIDE_INFO_PHOTO";
	
	/**
	 * 画面案内情報 社員情報表示用フラグ
	 */
	public static final String GUIDE_INFO_HYOUJIFLG = "GUIDE_INFO_HYOUJIFLG";
	// ADD 2013/11/15 Jiangmq For GEA2_SECOND-ログイン制御 End
	
	// ADD 2013/11/25 Jianghr For GU_OPTION Begin
	public static final String GU_KAIYAKU_KB_01 = "01";
	
	public static final String GU_KAIYAKU_KB_02 = "02";
	// ADD 2013/11/25 Jianghr For GU_OPTION End
	
	// ADD 2013/11/25 cuihao For GEA2 申込案件ステータス
	/**
	 * 可決
	 * */
	public static final String AGREE_NAME = "可決";
	/**
	 * 審査中
	 * */
	public static final String INVEST_NAME = "審査中";
	/**
	 * 再申込依頼
	 * */
	public static final String AGAIN_NAME = "再申込依頼";
	/**
	 * 契約確認中
	 * */
	public static final String CONFIRMING_NAME = "契約確認中";
	/**
	 * 契約確認済
	 * */
	public static final String CONFIRMED_NAME = "契約確認済";
	// ADD 2013/11/25 cuihao GEA2 申込案件ステータス
	//ADD 2013/11/25 cuihao For GEA2 ITO DBLINK
	public static final String ITO_DB_LINK="ITO_DB_LINK";
	//ADD 2013/11/25 cuihao For GEA2 ITO DBLINK
	//ADD 2013/12/02 liqiang For 審査結果一覧 Start
	/**
	 * 契約書出力の制御フラグ
	 * */
	public static final String KEIYAKUSYUTSURYOKU_FLY="0";
	//ADD 2013/12/02 liqiang For 審査結果一覧 End
	
	// ADD 2013/12/02 liqiang For CacheのKey値 Start
	public static final String GRAPH_CACHE = "GRAPH_CACHE";
	// ADD 2013/12/02 liqiang For CacheのKey値 End

	//ADD 2013/12/02 JiangHaoRan For Start
	public static final String STR_SPACE = " ";
	
	/** 満了予定契約件数CacheKey */
	public static final String GRAPH_CACHE_EOTLIST = "EOTList";

	/** 申込件数・承認率CacheKey */
	public static final String GRAPH_CACHE_APPROVEDATA = "ApproveData";

	/** 成約件数、成約金額CacheKey */
	public static final String GRAPH_CACHE_WINDATA = "WinData";

	/** 満了予定契約一覧CacheKey */
	public static final String GRAPH_CACHE_EOTGRIDLIST = "EOTGridList";
	
	// Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする Start
	/**法人格CacheKey */
	public static final String HYOUJI_CACHE_CROPLIST = "CropList";
	// Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする End
	
	// ADD BY SUNJIAYANG FOR サーバのチェックメッセジー内容表示位置調整 START
	/** ＳＥＣＯＮＤ利用区分(WEB申込有り（契約書有り+GUなし+すべてのグラフ表示）) */
	public static final String ANKSECONDRKBN_3 = "3";
	// ADD BY SUNJIAYANG FOR サーバのチェックメッセジー内容表示位置調整 END
	
	/** ＳＥＣＯＮＤ利用区分(WEB申込有り（契約書有り+GUなし+すべてのグラフ表示）) */
	public static final String ANKSECONDRKBN_4 = "4";
	
	/** ＳＥＣＯＮＤ利用区分(WEB申込有り（契約書有り+GUあり+すべてのグラフ表示）) */
	public static final String ANKSECONDRKBN_5 = "5";
	
	/** ＳＥＣＯＮＤ利用区分(WEB申込有り（契約書有り+GUあり+すべてのグラフ表示）) */
	public static final String ANKSECONDRKBN_6 = "6";
	
	/** 満了予定期間:半年以内 */
	public static final String SEP_HALFYEAR = "半年以内";
	
	/** 満了予定期間:半～1年以内 */
	public static final String SEP_HALF2ONEYEAR = "半~1年以内";
	
	/** 満了予定期間:1～2年以内 */
	public static final String SEP_ONE2TWOYEAR = "1~2年以内";
	
	/** 満了予定期間:2～3年以内 */
	public static final String SEP_TWO2THREEYEAR = "2~3年以内";
	
	
	//ADD 2013/12/02 JiangHaoRan For End
	
	//ADD 2014/02/25 Jiangmq For 写真無の場合、デフォルト写真を表示する Start
	/** デフォルト写真 */
	public static final String DEFAULT_PHOTO_SESSION_VALUE = "DEFAULT_PHOTO";
	//ADD 2014/02/25 Jiangmq For 写真無の場合、デフォルト写真を表示する End
	
	//ADD 2014/03/24 Jiangmq For GEA3-SECOND No.16 GU引き落とし月のプルダウンの更新を6日ではなく10日に Start
	/** GU引き落とし月のプルダウンの更新日:10 */
	public static final String GU_CHANGE_DAY = "10";
	//ADD 2014/03/24 Jiangmq For GEA3-SECOND No.16 GU引き落とし月のプルダウンの更新を6日ではなく10日に End
	//ADD 2014/03/26 Jiangmq For 契約照会画面で、検索条件「ステータス」を追加します Start
	/** 検索条件「ステータス」の一番項目の値*/
	public static final String CONTRACT_STATE_ALL = "すべて";
	//ADD 2014/03/26 Jiangmq For 契約照会画面で、検索条件「ステータス」を追加します End
	/** 検索条件「ストア検索」の一番項目の値*/
	public static final String STORE_CODE_SEARCH_ALL = "すべて";
	//ADD 2014/04/10 Jiangmq For GEA3-SECOND No.28 契約書GU出力フラグ(0:GUなし/1:GUあり) Start
	/** 契約書GU出力フラグ(1:GUあり) */
	public static final String CONTRACT_GU_FLG_ISGU = "1";
	
	/** 契約書GU出力フラグ(0:GUなし) */
	public static final String CONTRACT_GU_FLG_ISNOTGU = "0";
	
	public static final String CONTRACT_ITOWS_USER = "ITO_WEBSERVICE_USER";
	
	public static final String CONTRACT_ITOWS_PASS = "ITO_WEBSERVICE_PWD";
	
	public static final String CONTRACT_ITOWS_URL = "ITO_WEBSERVICE_URL";
	//ADD 2014/04/10 Jiangmq For GEA3-SECOND No.28 契約書GU出力フラグ(0:GUなし/1:GUあり) End
	
	//ADD 2015/08/10 Yangyi Start
	// ESB_HOST
	public static final String ESB_HOST = "ESB_HOST";
	// 顧客サービス 
	public static final String  ESBCUSTOMERSERVICE = "ESBCustomerService";
	// TDBサービス
	public static final String  ESBTDBSERVICE = "ESBTDBService";
	// 申込照会と申込検索サービス
	public static final String  ESBAPLSERVICE = "ESBAplService";
	// 申込登録サービス
	public static final String  ESBAPLPSERVICE = "ESBAplPService";
	// 申込変更と申込変更再判定チェックサービス
	public static final String  ESBAPLUPDPSERVICE = "ESBAplUpdPService";
	// ITO サービス
	public static final String  ESBCNTFILESERVICE = "ESBCntFileService";
	//ADD 2015/08/10 Yangyi End

	// 2017/08/31 add by pactera for smart Second Api start
    //OTR サービス
    public static final String  ESBOTRCONTRACTSERVICE = "ESBOTRContractService";
	// 2017/08/31 add by pactera for smart Second Api end
	
	// 2016/01/15 add by shanyi start
	public static final String SECOND_LOGIN_URL = "SECOND_LOGIN_URL";
	// 2016/01/15 add by shanyi end

	//　2016/01/21 add by shanyi for Marting Start
	/** MARTINGのメール送信FROM */
	public static final String MARTING_MAIL_FROM1 = "MARTING_MAIL_FROM1";
	public static final String MARTING_MAIL_FROM2 = "MARTING_MAIL_FROM2";
	//　2016/01/21 add by shanyi for Marting End
	
	// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 start
	public static final String SECOM_EM_1 = "動産総合保険に電気的機械的事故担保";
	public static final String SECOM_EM_2 = "特約が含まれます";
	// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 end
	// 20160829 Add by YinDedong for FX注文書対応 Start
	public static final String FXSC_STORE_CODE = "FXSC_STORE_CODE";
	// 20160829 Add by YinDedong for FX注文書対応 End

    // 2017/08/31 add by pactera for smart Second Api start
	public static final String IMAGE_CONTRACT_PATH = "IMAGE_CONTRACT_PATH";
    public static final String INDEX_FILE_PATH = "INDEX_FILE_PATH";
	// 2017/08/31 add by pactera for smart Second Api end
    
    // 2017/09/19 add by ShanYi for 大塚商会へ送る支払い明細の件 Start
    public static final String OTSUKA_HONTEN_CODE = "OTSUKA_HONTEN_CODE";
    // 2017/09/19 add by ShanYi for 大塚商会へ送る支払い明細の件 End
    
    // 20180525 add by ShanYi for 社内SECONDへSAMの項目表示 Start
    public static final String SMARTSECOND_LOGINLOG_URL = "SMARTSECOND_LOGINLOG_URL";
    // 20180525 add by ShanYi for 社内SECONDへSAMの項目表示 End

    // 2018/07 add by ShanYi for SECOM注文書ダウンロード start
    // IPアドレスのTABLE(UN1M058)にSECOM区分フラグ
    public static final String SECOM_KBN_IP   = "02";
    // 2018/07 add by ShanYi for SECOM注文書ダウンロード end
}