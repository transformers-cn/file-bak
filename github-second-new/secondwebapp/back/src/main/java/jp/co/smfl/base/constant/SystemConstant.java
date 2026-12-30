package jp.co.smfl.base.constant;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.nio.charset.Charset;
import java.util.regex.Pattern;

/**
 * 概要： システム内で共通的に利用される定数群のコンスタンツを定義するクラス。
 * 作成者： wd807033
 * 作成日: 2026/09/17
 * 変更履歴： 
 *   2026/09/17 wd807033 新規作成
 * 
 */
public class SystemConstant {

	/** セッションにユーザー情報を保管するためのキー **/
	public static final String USER_APP_INFO_KEY = "USER_APP_INFO_KEY";
	/** アプリケーションロックイン先を保管ためのキー **/
	public static final String ACCESS_APP_INFO_KEY = "ACCESS_APP_INFO_KEY";
	/** 認証用ユーザーキー **/
	public static final String CREDENTIAL_USERID_KEY = "userId";
	public static final String CREDENTIAL_USERPWD_KEY = "userPwd";
	/** 認証情報の取得方法 Request、Header、Cookie **/
	public static final String CREDENTIAL_ID_METHOD = "";
	/** スコープはセッションであるActionFormの接尾語 **/
	public static final String ACTIONFORM_SUFFIX = "Form";
	public static final String RELOAD_ACTIONFORM = "RELOAD_" + ACTIONFORM_SUFFIX;
	public static final String RELOAD_PATH = "RELOAD_PATH";
	public static final String MENU_PATH = "MENU_PATH";
	/** 業務チェックのメッセージのキー **/
	public static final String BUSINESS_MESSAGE = "BUSINESS_MESSAGE";
	/** 参照ドキュメント情報PATH **/
	public static final String ADVICEFILEPATH = "/doc/";
	/** グロバール環境設定ファイルの名前 **/
	public static final String ENV_FILE = "environment.properties";
	/** メッセージマッピングファイルの名前（エラーメッセージと業務メッセージを含む） **/
	public static final String MESSAGE_FILE = "message.properties";
	/** SVF帳票印刷の配置ファイルの名前 **/
	public static final String SVF_CONFIG_FILE = "svfconfig.properties";
	/** CSV配置ファイルの名前 **/
	public static final String CSV_CONFIG_FILE = "csvconfig.properties";
	/** systemConstant 配置ファイルの名前 */
	public static final String SYSTEM_CONSTANT_FILE = "systemConstant.properties";
	/** mail送信 配置ファイルの名前 */
	public static final String MAIL_FILE = "mail.properties";
	/** mail送信 配置ファイルの名前 */
	public static final String DATAACCESS_FILE = "dataAccessContext.xml";
	/** mail送信 配置ファイルの名前 */
	public static final String APPLICTION_FILE = "applicationContext.xml";
	/** freemarker 配置ファイルの名前 */
	public static final String FREEMARKER_FILE = "freemarker.properties";
	/** mail送信 配置ファイルの名前 */
	public static final String APPLICTION_PATH = "D:/second/ApplicationPro/";
	/** カンマ **/
	public static final String COMMA_SEPARATOR = ",";
	/** タプ **/
	public static final String TAB_SEPARATOR = "\t";

	// --------------------------------------------------
	// 定数定義
	// --------------------------------------------------
	/** テーブル名：ストアマスタ */
	public static final String TB_STOREMASTER = "un2m003";
	/** テーブル名：銀行マスタ */
	public static final String TB_GINKOMASTER = "un2m004";
	/** テーブル名：銀行支店マスタ */
	public static final String TB_GINKOSHITENMASTER = "un2m005";
	/** テーブル名：契約内容一覧 */
	public static final String TB_KEIYAKUNAIYO = "un2m025";
	/** テーブル名：支払予定実績支払先金額集計ファイル */
	public static final String TB_SHIHARAI_SHIHARAISAKISHUKEI = "un2m051";
	/** テーブル名：支払予定実績ストア金額集計ファイル */
	public static final String TB_SHIHARAI_STORESHUKEI = "un2m052";
	/** テーブル名：支払予定実績明細ファイル */
	public static final String TB_SHIHARAI_MEISAI = "un2m053";
	/** テーブル名：決済口座変更ファイル */
	public static final String TB_KESSAIKOZAHENKO = "un2m054";
	/** テーブル名：DB閉塞管理 */
	public static final String TB_DBHEISOKUKANRI = "un2m201";
	/** テーブル名：更新日付管理 */
	public static final String TB_KOSHINHIDUKEKANRI = "un2m203";
	/** テーブル名：ＷＥＢ申込内容 */
	public static final String TB_WEBMAOWUSHIKOMITAIYAOU = "un1m009";
	/** テーブル名：大塚商会申込情報 */
	public static final String TB_OTSUKAMOSIKOMIZYOHO = "un1m013";
	/** サプライヤーグループＭ */
	public static final String TB_SUPPLIER_GROUP = "un2m001";
	/** 住所Ｍ */
	public static final String TB_STREET_ADDRESS = "un2m004";
	/** 様式マッピングリスト */
	public static final String TB_YOSHIKI_LIST = "un2m015";
	public static final String TB_PAY_MENT = "un2m056";
	public static final String TB_TORIATSUKAI_TEN_BETSU = "un2m057";
	public static final String TB_SHIHARAI_MEISAI_SHIN = "un2m058";
	public static final String TB_EIGYOJO = "un2m002";
	/** 支払通知書送付情報 */
	public static final String TB_STREET_SIHARAYITUUTI = "un2m055";
	// リース
	public static final String TB_STREET_LEASE = "un2m012";
	// 延払
	public static final String TB_STREET_DEPAY = "un2m013";
	// 延払
	public static final String TB_STREET_SPOT = "un2m014";
	/** B004 リスト コード **/
	/** 完了予定月 */
	public static final String LIST_KANRYONENGETSU = "C02";
	/** 表示件数 */
	public static final String LIST_MAXROWS = "C06";
	/** SECONDサービス */
	public static final String LIST_SECONDSERVICE = "C07";
	/** HOST:Web区分 */
	public static final String LIST_HOSTWEB = "C08";
	/** HOST:取引状態 */
	public static final String LIST_HOSTSTOP = "C09";
	/** 設立年月 */
	public static final String LIST_SETSUYMD = "C11";
	/** 個人_続柄 */
	public static final String LIST_TUDUKIGARA = "ZG001";
	/** 法人_続柄 */
	public static final String LIST_TUDUKIHOJIN = "ZG002";
	/** 法人呼称 */
	public static final String LIST_HIKOKBN = "00010";
	/** 法人格_00013 */
	public static final String LIST_HIKOKBN_00013 = "00013";
	/** 毎でページ切替で検索結果を表示件数設定 */
	public static final String MAINTENANCE_MAX_PAGE = "500";
	public static final String STORESEARCH_MAX_PAGE = "100";
	/** EXCELファイル読込最大行数 */
	public static final int EXCEL_MAX_LINES = 1000;
	public static final String THREE_ZERO = "000";
	/** 通常時パスワード有効期間 */
	public static final String TERM_TUJYO_PWD = "TERM_TUJYO_PWD";
	/** 初期化後パスワード有効期間 */
	public static final String TERM_SYOKI_PWD = "TERM_SYOKI_PWD";
	/** 期限切れまでの日数 */
	public static final String TERM_ALERT_PWD = "TERM_ALERT_PWD";
	/** ESBユーザ */
	public static final String ESB_WEBSERVICE_USER = "ESB_WEBSERVICE_USER";
	/** ESBパスワード */
	public static final String ESB_WEBSERVICE_PWD = "ESB_WEBSERVICE_PWD";
	/** パスワード変更の最短期間 */
	public static final String MIN_PWD_CHANGE_DAYS = "MIN_PWD_CHANGE_DAYS";
	/** パスワードの最大失敗入力回数 */
	public static final String MAX_PWD_FAILED_CNT = "MAX_PWD_FAILED_CNT";
	/** パスワードの最大失敗入力回数(A042,A039,A043用) */
	public static final String MAX_ERROR_CNT = "MAX_ERROR_CNT";
	/** 未設定 */
	public static final String UNDEFINE = "未設定";
	/** 代表電話番号上限桁数. */
	public static final int MAX_HONTELNO = 14;
	/** 住所上限桁数. */
	public static final int MAX_KEIJUSHON = 60;
	/** 住所(フリカナ)上限桁数. */
	public static final int MAX_KEIJUSHO = 50;
	/** 代表者（漢字）上限桁数. */
	public static final int MAX_DAINAMN = 60;
	/** 代表者（フリガナ）上限桁数. */
	public static final int MAX_DAINAM = 30;
	/** 代表者（フリガナ） 全角 上限桁数. */
	public static final int MAX_DAINAM2 = 60;
	/** 設立年月上限桁数. */
	public static final int MAX_SETSUYMD = 2;
	/** 法人名(会社名)上限桁数. */
	public static final int MAX_KEINAM_N = 60;
	/** 期間上限値. */
	public static final int MAX_KIKAN = 120;
	/** 品名最大長. */
	public static final int MAX_HINNAM = 50;
	/** 総額上限桁数. */
	public static final int MAX_SOGAKK = 10;
	/** 郵便番号の前3桁上限桁数. */
	public static final int MAX_ZIPNO1 = 3;
	/** 郵便番号の後4桁上限桁数. */
	public static final int MAX_ZIPNO2 = 4;
	/** 年商上限桁数. */
	public static final int MAX_NENSHO = 8;
	/** 資本金上限桁数. */
	public static final int MAX_SHIHONKIN = 6;
	/** ご担当者部署名上限桁数. */
	public static final int MAX_STRTANCD = 40;
	/** ご担当者名上限桁数. */
	public static final int MAX_STETANNM = 60;
	/** 数量1上限桁数. */
	public static final int MAX_SU1 = 4;
	/** 数量2上限桁数. */
	public static final int MAX_SU2 = 4;
	/** 数32上限桁数. */
	public static final int MAX_SU3 = 4;
	/** リース期間上限桁数. */
	public static final int MAX_KIKAN_L = 3;
	/** 支払回数上限桁数. */
	public static final int MAX_KAISU1 = 3;
	/** 物件価格合計（税込）上限桁数. */
	public static final int MAX_KNTAK1 = 10;
	/** 型式1上限桁数. */
	public static final int MAX_KATA1 = 15;
	/** 物件価格合計（税抜）上限桁数. */
	public static final int MAX_KNTAK = 10;
	/** 月額リース料（税抜）上限桁数. */
	public static final int MAX_KETTAK = 10;
	/** 型式2上限桁数. */
	public static final int MAX_KATA2 = 15;
	/** 型式3上限桁数. */
	public static final int MAX_KATA3 = 15;
	/** 物件名１の商品名上限桁数. */
	public static final int MAX_HINNAM1INP = 50;
	/** 物件名2の商品名上限桁数. */
	public static final int MAX_HINNAM2INP = 50;
	/** 物件名3の商品名上限桁数. */
	public static final int MAX_HINNAM3INP = 50;
	/** 設置住所上限桁数. */
	public static final int MAX_SECHIJUSHO = 100;
	/** 検索用契約者名上限桁数. */
	public static final int MAX_KENSAKUKEIYAKUSYANAME = 60;
	/** 検索用電話番号上限桁数. */
	public static final int MAX_ANKKENTELNO = 14;
	/** 本店コード上限桁数. */
	public static final int MAX_HONTENCD = 9;
	/** グループコード桁数 */
	public static final int MAX_GROUPCD = 4;
	/** 検索用ストア名（カナ）上限桁数. */
	public static final int MAX_KENSTRNAME = 30;
	/** 取引店担当者上限桁数. */
	public static final int MAX_TORIASUKAIUSERNAME = 24;
	/** 申込コメント上限桁数. */
	public static final int MAX_MOUCMT = 40;
	/** メッセージ 取扱店担当者. */
	public static final String STRMSG_TORIASUKAIUSERNAME = "取扱店担当者";
	/** メッセージ 営業担当者. */
	public static final String STRMSG_EIGYOUSERNAME = "案件担当者名";
	/** メッセージ 本店コード. */
	public static final String STRMSG_HONTENCD = "本店コード";
	/** メッセージ ストア名（カナ）. */
	public static final String STRMSG_KENSTORENAME = "ストア名（カナ）";
	/** メッセージ 申込受付時間. */
	public static final String STRMSG_UKETUKEYMDHHMM = "申込受付時間";
	/** メッセージ 住所桁数. */
	public static final String STRMSG_KEIJUSHON = "住所";
	/** メッセージ 住所(フリカナ). */
	public static final String STRMSG_KEIJUSHO = "住所(フリカナ)";
	/** メッセージ 代表者（フリガナ）. */
	public static final String STRMSG_DAINAM = "代表者（フリガナ）";
	/** メッセージ 代表者（フリガナ）のセイ. */
	public static final String STRMSG_DAINAM1 = "代表者（フリガナ）のセイ";
	/** メッセージ 代表者（フリガナ）のメイ. */
	public static final String STRMSG_DAINAM2 = "代表者（フリガナ）のメイ";
	/** メッセージ 代表者（漢字）. */
	public static final String STRMSG_DAINAMN = "代表者（漢字）";
	/** メッセージ 代表者（漢字）の姓. */
	public static final String STRMSG_DAINAMN_N1 = "代表者（漢字）の姓）";
	/** メッセージ 代表者（漢字）の名. */
	public static final String STRMSG_DAINAMN_N2 = "代表者（漢字）の名";
	/** メッセージ 代表電話番号. */
	public static final String STRMSG_HONTELNO = "代表電話番号";
	/** メッセージ 代表電話番号(市外局番). */
	public static final String STRMSG_HONTELNO1 = "市外局番";
	/** メッセージ 市外局番の最小桁数 */
	public static final String STRMSG_HONTELNO1_MIN_LEN = "2";
	/** メッセージ 市外局番の最小桁数チェックメッセージ */
	public static final String STRMSG_HONTELNO1_MSG = "２桁以上";
	/** メッセージ 市外局番のフリーダイヤル番号 */
	public static final String STRMSG_HONTELNO1_FREE = "0120";
	/** メッセージ 代表電話番号(市内局番). */
	public static final String STRMSG_HONTELNO2 = "市内局番";
	/** メッセージ 市内局番の最大桁数 */
	public static final String STRMSG_HONTELNO2_MAX_LEN = "4";
	/** メッセージ 市内局番の最大桁数チェックメッセージ */
	public static final String STRMSG_HONTELNO2_MSG = "１～４桁";
	/** メッセージ 代表電話番号(加入者番号). */
	public static final String STRMSG_HONTELNO3 = "加入者番号";
	/** メッセージ 加入者番号の固定桁数 */
	public static final String STRMSG_HONTELNO3_LEN = "4";
	/** メッセージ 加入者番号の固定桁数チェックメッセージ */
	public static final String STRMSG_HONTELNO3_MSG = "４桁";
	/** メッセージ フリーダイヤルの番号. */
	public static final String STRMSG_HONTELNO_FREE = "フリーダイヤルの番号";
	/** メッセージ 設立年月. */
	public static final String STRMSG_SETSUYMD = "設立年月";
	/** メッセージ 設立年月の元号. */
	public static final String STRMSG_SETSUYMD_REK = "設立年月の元号";
	/** メッセージ 設立年月の年. */
	public static final String STRMSG_SETSUYMD_YEAR = "設立年月の年";
	/** メッセージ 設立年月の月. */
	public static final String STRMSG_SETSUYMD_MONTH = "設立年月の月";
	/** メッセージ 法人名会社名. */
	public static final String STRMSG_KEINAM_N = "法人名(会社名)";
	/** メッセージ 法人名フリガナ. */
	public static final String STRMSG_KEINAM = "法人名フリガナ";
	/** メッセージ 契約法人名. */
	public static final String STRMSG_KYKKEINAM_N = "契約法人名";
	/** メッセージ 契約法人名（フリガナ）. */
	public static final String STRMSG_KYKKEINAM = "契約法人名（フリガナ）";
	/** メッセージ 以下住所. */
	public static final String STRMSG_KJD_N = "以下住所";
	/** メッセージ 以下住所（フリガナ）. */
	public static final String STRMSG_KJD = "以下住所（フリガナ）";
	/** メッセージ 郵便番号前３桁. */
	public static final String STRMSG_ZIPNO_FT = "郵便番号前３桁";
	/** メッセージ 郵便番号後４桁. */
	public static final String STRMSG_ZIPNO_LF = "郵便番号後４桁";
	/** エラーメッセージ 商品 整合性チェック. */
	public static final String STRMSG_HINNAM = "物件選択の商品名が”その他”の場合、商品名";// "区分がその他の場合、商品名";
	/** ＷＥＢ取引種類 リース. */
	public static final String WEBTORSYU_LEASE = "1";
	/** ＷＥＢ取引種類 ビジネスローン. */
	public static final String WEBTORSYU_lOAN = "2";
	/** 様式NO リース. */
	public static final String STYLENO_LEASE = "701";
	/** 様式NO ビジネスローン. */
	public static final String STYLENO_lOAN = "504";
	/** 様式NO 立替払フラグ */
	public static final String STYLENO_503 = "503";
	/** 様式NO 延払フラグ */
	public static final String STYLENO_507 = "507";
	/** 様式NO 704：残価付リース */
	public static final String STYLENO_704 = "704";
	/** 様式NO 707：残価付リース（クローズ） */
	public static final String STYLENO_707 = "707";
	/** 様式NO 721：保守料等込リース */
	public static final String STYLENO_721 = "721";
	/** 様式NO 8704：残価付リース */
	public static final String STYLENO_8704 = "8704";
	/** 様式NO 8707：残価付リース（クローズ） */
	public static final String STYLENO_8707 = "8707";
	/** 様式NO 8721：保守料等込リース */
	public static final String STYLENO_8721 = "8721";
	/** 様式（取引種類）名称 リース. */
	public static final String STYLENM_LEASE = "リース";
	/** 様式（取引種類）名称 ビジネスローン. */
	public static final String STYLENM_lOAN = "ビジネスローン";
	/** メッセージ 回数. */
	public static final String STRMSG_KAISU = "回数";
	/** メッセージ 月額リース料（税抜）. */
	public static final String STRMSG_GETGAK = "月額リース料（税抜）";
	/** メッセージ 物件価格合計（税抜）. */
	public static final String STRMSG_BKNGAKN = "物件価格合計（税抜）";
	/** 期間 */
	public static final String STRMSG_KIKAN_NOBEBARAYI = "期間";
	/** メッセージ 月額（税抜）. */
	public static final String STRMSG_GETGAK_NOBEBARAYI = "月額（税抜）";
	/** メッセージ 売買代金総額（税抜）. */
	public static final String STRMSG_BKNGAKN_NOBEBARAYI = "売買代金総額（税抜）";
	/** 郵便番号 */
	public static final String STRMSG_ZIPNO = "郵便番号";
	/** 郵便番号前 */
	public static final String STRMSG_ZIPNO_B = "郵便番号前";
	/** 郵便番号後 */
	public static final String STRMSG_ZIPNO_A = "郵便番号後";
	/** 郵便番号の前3桁 */
	public static final String STRMSG_ZIPNO1 = "郵便番号の前３桁";
	/** 郵便番号の後4桁 */
	public static final String STRMSG_ZIPNO2 = "郵便番号の後４桁";
	/** お申込形態 */
	public static final String STRMSG_WEBMOUKEI = "お申込形態";
	/** 法人呼称 */
	public static final String STRMSG_HiKOKBN = "法人呼称";
	/** 法人呼称 */
	public static final String STRMSG_HOKOZGKBN = "呼称（前・後）";
	/** 法人名（カナ） */
	public static final String STRMSG_HOJINKANA = "法人名（カナ）";
	/** 資本金 */
	public static final String STRMSG_SHIHONKIN = "資本金";
	/** 万円単位 */
	public static final String STRTANYI_MANEN = "万円";
	/** 百万円単位 */
	public static final String STRTANYI_HIAKUMANEN = "万円";
	/** 年商 */
	public static final String STRMSG_NENSHO = "年商";
	/** ご担当者部署名 */
	public static final String STRMSG_STRTANCD = "ご担当者部署名";
	/** ご担当者名 */
	public static final String STRMSG_STETANNM = "ご担当者名";
	/** 商品区分 */
	public static final String STRMSG_HINKBN1 = "商品区分";
	/** 商品名 */
	public static final String STRMSG_HINNAM1CMB = "商品名";
	/** 商品区分の物件履歴 */
	public static final String STRMSG_HINKBN_07 = "01";
	/** 商品区分の申込済商品 */
	public static final String STRMSG_HINKBN_08 = "00";
	/** 都道府県 */
	public static final String TWO_ZERO = "00";
	/** 申込済商品 */
	public static final String STRMSG_HINKBN_NM = "申込済商品";
	/** その他商品CD */
	public static final String STRMSG_HINNAM1CMB_OTHER = "ZZZ999";
	/** その他商品名 */
	public static final String STRMSG_HINNAM1CMB_OTHER_NM = "その他";
	/** その他の法人格CD */
	public static final String HOKOKBN_OTHER_CD = "99";
	/** その他の法人格名 */
	public static final String HOKOKBN_OTHER_NM = "その他";
	/** 数量 */
	public static final String STRMSG_SU = "数量";
	/** 型式 */
	public static final String STRMSG_KATA = "型式";
	/** 型式１ */
	public static final String STRMSG_KATA1 = "型式１";
	/** 型式2 */
	public static final String STRMSG_KATA2 = "型式2";
	/** 型式3 */
	public static final String STRMSG_KATA3 = "型式3";
	/** リース期間 */
	public static final String STRMSG_KIKAN = "リース期間";
	/** 支払回数 */
	public static final String STRMSG_KAISU1 = "支払回数";
	/** 物件価格合計（税込） */
	public static final String STRMSG_KNTAK1 = "物件価格合計（税込）";
	/** 物件価格合計（税抜） */
	public static final String STRMSG_KNTAK = "物件価格合計（税抜）";
	/** 月額リース料（税抜） */
	public static final String STRMSG_KETTAK = "月額リース料（税抜）";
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
	/** 設置場所区分 自営店（勤務先）所在地と同じ */
	public static final String STRMSG_SECHIJUSHO_JIEYI = "2";
	/** 設置場所区分 他（下記項目に入力ください） */
	public static final String STRMSG_SECHIJUSHO_DIFF = "3";
	/** 設置場所区分名称 お客様住所と同じ */
	public static final String STRMSG_SECHIJUSHO_NM_SAME = "お客様住所と同じ";
	/** 設置場所区分 自営店（勤務先）所在地と同じ */
	public static final String STRMSG_SECHIJUSHO_NM_JIEYI = "勤務先と同様";
	/** 設置場所区分名称 その他（下記項目に入力ください） */
	public static final String STRMSG_SECHIJUSHO_NM_DIFF = "その他";
	/** 商品名 */
	public static final String STRMSG_HINNAMINP = "商品名";
	/** 法人名. */
	public static final String STRMSG_KENSAKUKEIYAKUSYANAME = "法人名";
	/** メッセージ 電話番号. */
	public static final String STRMSG_ANKKENTELNO = "電話番号";
	/** 利用開始日 */
	public static final String STRMSG_ANKRIYOYMD = "利用開始日";
	/** 利用停止日 */
	public static final String STRMSG_ANKRIYOTEIYMD = "利用停止日";
	/** Web申込 受付のご連絡 */
	public static final String STRMSG_SUBJECT = "Web申込 受付のご連絡";
	/** Web申込 受付のご連絡 */
	public static final String STRMSG_HINKBN = "01";
	/** Web申込 受付のご連絡 */
	public static final String STRMSG_HINKBNNM = "過去6か月の契約物件から選択";
	/** 令和 */
	public static final String REIWA = "R";
	/** 平成 */
	public static final String HEISEI = "H";
	/** 昭和 */
	public static final String SHOWA = "S";
	/** 大正 */
	public static final String TAISHO = "T";
	/** 明治 */
	public static final String MEIJI = "M";
	/** 商品区分コード. */
	public static final String CODE1_HINKBN = "00030"; // (WEB申込時の商品区分)
	public static final String CODE1_HINKBN_TEL = "00040";// (電話申込時の商品区分)
	/** 商品区分コード. */
	public static final String CODE1_HINKBN_1 = "00035";// (WEB申込時の商品区分)
	public static final String CODE1_HINKBN_1_TEL = "00045";// (電話申込時の商品区分)
	/** 法人呼称コード. */
	public static final String CODE1_HOKOKBN = "00010";
	/** デフォルトコード. */
	public static final String STR_DEFAULT = "0";
	/** 法人前後区分 前. */
	public static final String HOKOZGKBN_BEF = "1";
	/** 法人前後区分 後. */
	public static final String HOKOZGKBN_AFT = "2";
	/** 取引区分（引受書有無） */
	public static final String CODE1_HIKIUKE = "00055";
	/** 完了予定月 */
	public static final String KANRYONENGETSU = "1";
	/** 完了予定月 */
	public static final int MAXROWS = 10;
	/** WebServiceのトランザクション (ＵＮＴ００1)名称 */
	public static final String WEB_SERVICE_UNT001 = "申込検索";
	/** WebServiceのトランザクション (ＵＮＴ００2)名称 */
	public static final String WEB_SERVICE_UNT002 = "既契約顧客情報取得";
	/** WebServiceのトランザクション (ＵＮＴ００3)名称 */
	public static final String WEB_SERVICE_UNT003 = "申込情報送信";
	/** WebServiceのトランザクションＩＤ (ＵＮＴ００4) */
	public static final String WEB_SERVICE_TRANS_ID_UNT004 = "UNT004";
	/** グレードアップ物件判断条件機種コード **/
	public static final String ITO_MODELCD = "ZZZ002";
	/** コード種別：商品名用 */
	public static final String CODETYPE_SHOHIN = "001";

	/**
	 ***************************************************
	 * PDF帳票出力用 **************************************************
	 */
	/** PDF帳票ファイル拡張子 */
	public static final String PDFSUFFIX = ".pdf";
	/** PDF 帳票ファイル格納フォルダ */
	public static final String SVF_PDF_DIR = "PDFDir";
	/** PDF サーバーの接続アドレス */
	public static final String SVF_DEFAULT_HOSTURL = "HostURL";
	/** 支払明細 PDFファイル prefix名 キー */
	public static final String SVF_SHIHARAIMEISAI_PDF_PRENAME_KEY = "ShiharaiMeisai";
	/** 支払先別 フォーム キー */
	public static final String SVF_SHIHARAISAKIBETSU_PDF_PRENAME_KEY = "ShiharaiSakibetsu";
	/** Form key name in properties */
	public static final String SVF_FORM_DIR_KEY = "FormDir";
	/** 支払明細 フォーム キー */
	public static final String SVF_SHIHARAIMEISAI_FORM_NAME_KEY = "Form_Meisai";
	/** 支払先別 フォーム キー */
	public static final String SVF_SHIHARAISAKIBETSU_FORM_NAME_KEY = "Form_MiseBetsu";
	public static final String SVF_SHIHARAIMEISAISHITEN_FORM_NAME_KEY = "Form_MeisaiShiten";
	public static final String SVF_SHIHARAISAKIBETSUSHITEN_FORM_NAME_KEY = "Form_MiseBetsuShiten";
	/** 法人契約書 フォーム キー */
	public static final String SVF_KEIYAKUSYODISTINGUISH_FORM_NAME_KEY = "Form_KeiyakuSyoDistinguish";
	/** 個人契約書 フォーム キー */
	public static final String SVF_KOJINKEIYAKUSYODISTINGUISH_FORM_NAME_KEY = "Form_KojinKeiyakuSyoDistinguish";
	/** FX注文書フォーム キー */
	public static final String SVF_FxOrder1_FORM_NAME_KEY = "Form_FxOrder1";
	/** 契約書 フォーム 頁数セート用（０：出力しない １：出力する） */
	public static final String SVF_PAGE_FOUR = "1111000000";
	public static final String SVF_PAGE_SIX = "1111000011";
	public static final String SVF_PAGE_EIGHT = "1111111100";
	public static final String SVF_PAGE_TEN = "1111111111";
	public static final String SVF_HYOUJI_PAGE_FOUR = "4";
	public static final String SVF_HYOUJI_PAGE_SIX = "6";
	public static final String SVF_HYOUJI_PAGE_EIGHT = "8";
	public static final String SVF_HYOUJI_PAGE_TEN = "10";
	/** フォーム mode(svf用) */
	public static final int MODE_REPORTWRITER = 4;
	/** 直近ｎ日を指定 */
	public static final String TOP_NUM = "TOP_NUM";
	/** 暗号化key */
	public static final String ENCRYPTKEY = "ENCRYPTKEY";
	/** メール送信HOST */
	public static final String MAIL_HOST = "MAIL_HOST";
	/** メール送信FROM */
	public static final String MAIL_FROM = "MAIL_FROM";
	/** FXメール送信FROM */
	public static final String FX_MAIL_FROM = "FX_MAIL_FROM";
	/** ＷＥＢ申込内容を表示するパス */
	public static final String WEB_PATH = "WEB_PATH";
	/** メール送信URL */
	public static final String MAIL_URL = "MAIL_URL";
	/** login */
	public static final String PATH_LOGIN = "/login";
	/** index */
	public static final String PATH_INDEX = "/index";
	/** INI */
	public static final String PARAM_INI = "INI";
	/** staffMember */
	public static final String PATH_STAFFMEMBER = "/staffMember";
	/** APPEND */
	public static final String PATH_APPEND = "/APPEND";
	/** store */
	public static final String PATH_STORE = "/store";
	/** A004 */
	public static final String PATH_A004 = "/A004";
	/** A006L */
	public static final String PATH_A006L = "/A006L";
	/** A007 */
	public static final String PATH_A007 = "/A007";
	/** A007L */
	public static final String PATH_A007L = "/A007L";
	/** A008L */
	public static final String PATH_A008L = "/A008L";
	/** A023 */
	public static final String PATH_A023 = "/A023";
	/** A024 */
	public static final String PATH_A024 = "/A024";
	/** A025 */
	public static final String PATH_A025 = "/A025";
	/** A026 */
	public static final String PATH_A026 = "/A026";
	/** A030 */
	public static final String PATH_A030 = "/A030";
	/** A027 */
	public static final String PATH_A027 = "/A027";
	/** 申込終了 */
	public static final String PATH_OVERMOSIKOMI = "/overMosikomi";
	/** C001 */
	public static final String PATH_C001 = "/C001";
	/** mobile request path /m */
	public static final String PATH_MOBILE = "/m";
	/** loginType */
	public static final String LOGINTYPE = "/loginType";
	/** 照会 A014 */
	public static final String APP_0 = "A014";
	/** 変更 A015 */
	public static final String APP_1 = "A015";
	/** 追加 A017 */
	public static final String APP_2 = "A017";
	/** 削除 A019 */
	public static final String APP_3 = "A019";
	/** パスワード初期化 A021 */
	public static final String APP_4 = "A021";
	/** パスワード A023 */
	public static final String APP_5 = "A023";
	/** メールアドレス変更 A024 */
	public static final String APP_6 = "A024";
	/** ce end CE_END */
	public static final String APP_7 = "CE_END";
	/** A006 */
	public static final String APP_A006 = "A006";
	/** A007 */
	public static final String APP_A007 = "A007";
	/** A008 */
	public static final String APP_A008 = "A008";
	/** A025 */
	public static final String APP_A025 = "A025";
	/** A026 */
	public static final String APP_A026 = "A026";
	/** A030 */
	public static final String APP_A030 = "A030";
	/** A027 */
	public static final String APP_A027 = "A027";
	/** 申込終了 */
	public static final String APP_OVERMOSIKOMI = "overMosikomi";
	/** Login */
	public static final String APP_LOGIN = "Login";
	/** LogOut */
	public static final String APP_LOGOUT = "LogOut";
	/** AppEnd */
	public static final String APP_APPEND = "AppEnd";
	/** currentAppId */
	public static final String APP_CURRENTAPPID = "currentAppId";
	/** login */
	public static final String ACTTYPE_LOGIN = "login";
	/** logout */
	public static final String ACTTYPE_LOGOUT = "logout";
	/** appEnd */
	public static final String ACTTYPE_APPEND = "appEnd";
	/** ログイン */
	public static final String APPNAME_LGOIN = "ログイン";
	/** 契約内容一覧照会 */
	public static final String APPNAME_A006 = "契約内容一覧照会";
	/** 申込内容一覧照会 */
	public static final String APPNAME_A007 = "申込内容一覧照会";
	/** 支払予定実績照会 */
	public static final String APPNAME_A008 = "支払予定実績照会";
	/** お問い合わせ窓口 */
	public static final String APPNAME_A025 = "お問い合わせ窓口";
	/** WEB申込 */
	public static final String APPNAME_A026 = "WEB申込　ご担当者情報確認";
	/** 各種変更 照会 */
	public static final String APPNAME_0 = "各種変更　照会";
	/** 各種変更 変更 */
	public static final String APPNAME_1 = "各種変更　変更";
	/** 各種変更 追加 */
	public static final String APPNAME_2 = "各種変更　追加";
	/** 各種変更 削除 */
	public static final String APPNAME_3 = "各種変更　削除";
	/** パスワード初期化 */
	public static final String APPNAME_4 = "パスワード初期化";
	/** パスワード変更 */
	public static final String APPNAME_5 = "パスワード変更";
	/** メールアドレス変更 */
	public static final String APPNAME_6 = "メールアドレス変更";
	/** WEB申込 申込内容確認 */
	public static final String APPNAME_A030 = "WEB申込　申込内容確認";
	/** WEB申込 企業情報入力 */
	public static final String APPNAME_A027 = "WEB申込　企業情報入力";
	/** 申込終了 */
	public static final String APPNAME_overMosikomi = "申込終了";
	/** 受付方法－WEB申込 */
	public static final String ANKUKEHOU_WEB = "6";
	/** 受付方法－電話申込 */
	public static final String ANKUKEHOU_TEL = "0";
	/** 受付方法－携帯・メール申込 */
	public static final String ANKUKEHOU_MAIL = "1";
	/** 受付方法－指定外FAX */
	public static final String ANKUKEHOU_FAX = "2";
	/** 受付方法名称－WEB申込 */
	public static final String ANKUKEHOU_NAME_WEB = "WEB申込";
	/** 受付方法名称－電話申込 */
	public static final String ANKUKEHOU_NAME_TEL = "電話申込";
	/** 受付方法名称－携帯・メール申込 */
	public static final String ANKUKEHOU_NAME_MAIL = "携帯・メール申込";
	/** 受付方法名称－指定外FAX */
	public static final String ANKUKEHOU_NAME_FAX = "指定外FAX";
	/** 申込コメント */
	public static final String STRMSG_MOUCMT = "申込コメント";
	public static final String WEB_UKEHOU_NAME = "(ＷＥＢ受付分) ";
	public static final String COMPANY_NAME = "三井住友ファイナンス＆リース";
	public static final String COMPANY_NAME_HONSIA = "三井住友ファイナンス＆リース株式会社";
	public static final String COMPANY_DOMAIN_URL = "https://www.smfl.co.jp/";
	public static final String PRIVACY_INFROMATION_URL = "https://www.smfl.co.jp/info/privacy.html";
	public static final String COOKIE_POLICY_URL = "https://www.smfl.co.jp/info/cookie_policy.html";
	public static final String SECOND_LAST_YEAR = "2011";
	public static final String PWD_ENCRYPTKEY = "joijJIO4887G5WpKILPP56oija";

	/** CEMap */
	public static final String MAP_CEMAP = "CeMap";
	/** LogMap */
	public static final String MAP_LOGMAP = "LogMap";
	/** data NUMSE */
	public static final String NUMSEQ = "NUMSEQ";
	/** WEB申込内容NUMSEQ */
	public static final String WEB_NUMSEQ = "WEB申込内容NUMSEQ：";
	/** 申込元区分 01:大塚 */
	public static final String MOUKBN_01 = "01";
	/** 申込元区分 02:SECOND */
	public static final String MOUKBN_02 = "02";
	/** 業務処理中 ID： */
	public static final String LOG_PREFIX = "業務処理中　ID：";
	/** 業務処理中 ID： */
	public static final String LOG_PREFIX2 = "申込　ID：";
	/** logId */
	public static final String LOG_LOGID = "logId";
	/** ng */
	public static final String FORWARD_NG = "ng";
	/** success */
	public static final String FORWARD_SUCCESS = "success";
	/** upd */
	public static final String FORWARD_UPD = "upd";
	/** menu */
	public static final String FORWARD_MENU = "menu";
	/** Index */
	public static final String FORWARD_INDEX = "Index";
	/** A007 */
	public static final String FORWARD_SUCCESS2 = "success2";
	/** 業務処理中 ID： */
	public static final String FORWARD_RELOGIN = "relogin";
	public static final String FORWARD_RELOGINTOINDEX = "relogintoindex";
	/** CE_TYPE */
	public static final String CE_TYPE = "CE_TYPE";
	/** curCeAppId */
	public static final String CURCEAPPID = "CURCEAPPID";
	/** ceBegin */
	public static final String CEBEGIN = "CEbegin";
	/** IsLogout */
	public static final String PARAM_ISLOGOUT = "IsLogout";
	/** Procudureログ出力フォルダ */
	public static final String IN_CHARLOGDIR = "IN_CHARLOGDIR";
	/** Procudureログ出力ファイル名 */
	public static final String IN_CHARLOGFILE = "IN_CHARLOGFILE";
	/** GESC担当者 */
	public static final String Error_EIGYOUSERNAME = "EIGYOUSERNAME";
	/** お取扱店担当者 */
	public static final String Error_TORIASUKAIUSERNAME = "TORIASUKAIUSERNAME";
	/** 申込受付時間 */
	public static final String Error_UKETUKEYMDHHMM = "UKETUKEYMDHHMM";
	/** 法人呼称 */
	public static final String Error_HiKOKBN = "HiKOKBN";
	/** 契約法人名 */
	public static final String Error_KYKKEINAM_N = "KYKKEINAM_N";
	/** 契約法人名（フリガナ） */
	public static final String Error_KYKKEINAM = "KYKKEINAM";
	/** 代表電話番号 */
	public static final String Error_HONTELNO = "HONTELNO";
	/** 郵便番号 */
	public static final String Error_ZIPNO = "ZIPNO";
	/** 以下住所 */
	public static final String Error_KJD_N = "KJD_N";
	/** 以下住所（フリガナ） */
	public static final String Error_KJD = "KJD";
	/** 既契約引用の電話番号 */
	public static final String Error_ANKKENTELNO = "ANKKENTELNO";
	/** 法人名（会社名） */
	public static final String Error_KEINAM_N = "KEINAM_N";
	/** 法人名フリガナ */
	public static final String Error_KEINAM = "KEINAM";
	/** 都道府県市区 */
	public static final String Error_KEIJUSHO_N = "KEIJUSHO_N";
	/** フリガナ */
	public static final String Error_KEIJUSHO_N2 = "KEIJUSHO";
	/** 商品１ */
	public static final String Error_STRMSG_HINNAM1 = "STRMSG_HINNAM1";
	/** 商品１の商品名が”その他”の場合 */
	public static final String Error_STRMSG_HINNAM1_W = "STRMSG_HINNAM1_W";
	/** 数量１ */
	public static final String Error_STRMSG_SU1 = "STRMSG_SU1";
	/** 型式１ */
	public static final String Error_STRMSG_KATA1 = "STRMSG_KATA1";
	/** 商品２ */
	public static final String Error_STRMSG_HINNAM2 = "STRMSG_HINNAM2";
	/** 商品２の商品名が”その他”の場合 */
	public static final String Error_STRMSG_HINNAM2_W = "STRMSG_HINNAM2_W";
	/** 数量２ */
	public static final String Error_STRMSG_SU2 = "STRMSG_SU2";
	/** 型式２ */
	public static final String Error_STRMSG_KATA2 = "STRMSG_KATA2";
	/** 商品３ */
	public static final String Error_STRMSG_HINNAM3 = "STRMSG_HINNAM3";
	/** 商品３の商品名が”その他”の場合 */
	public static final String Error_STRMSG_HINNAM3_W = "STRMSG_HINNAM3_W";
	/** 数量３ */
	public static final String Error_STRMSG_SU3 = "STRMSG_SU3";
	/** 型式３ */
	public static final String Error_STRMSG_KATA3 = "STRMSG_KATA3";
	/** 金額 */
	public static final String Error_Amount = "Amount";
	/** リース期間 */
	public static final String Error_STRMSG_KAISU = "STRMSG_KAISU";
	/** 住所 */
	public static final String Error_KEIJUSHON = "KEIJUSHON";
	/** 支払回数 */
	public static final String Error_STRMSG_KAISU1 = "STRMSG_KAISU1";
	/** 申込コメント */
	public static final String Error_MOUCMT = "MOUCMT";
	public static final String Error_BUKKEN1 = "BUKKEN1";
	/** 本店コード */
	public static final String Error_HONTENCD = "HONTENCD";
	/** グループコード */
	public static final String Error_GROUPCD = "GROUPCD";
	/** グループ名 */
	public static final String Error_GROUPNM = "GROUPNM";
	/** サプライヤ名 */
	public static final String Error_SUPPLIERNAME = "SUPPLIERNAME";
	/** コメント */
	public static final String Error_Comment = "Comment";
	/** 検索用ストア名 */
	public static final String Error_KENSTORENAME = "KENSTORENAME";
	/** ユーザーID */
	public static final String Error_RESEUSER = "RESEUSER";
	/** メール */
	public static final String Error_RESEMAIL = "RESEMAIL";
	/** メッセージダイジェスト：SHA-256 */
	public static final String ALG_SHA256 = "SHA-256";
	/** 新パスワード */
	public static final String Error_NewPassword = "NEWPASSWORD";
	/** 旧パスワード */
	public static final String Error_OldPassword = "OLDPASSWORD";
	/**
	 * エラーフラグ 0:エラー無
	 */
	public static final String ERRORFLG_OTSUKA_0 = "0";
	/**
	 * チェック失敗 申込データベースのレコードのエラーフラグ
	 */
	public static final String ERROR_OTSUKA_1 = "1";
	/**
	 * 発信失敗 申込データベースのレコードのエラーフラグ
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
	 * マスタテーブルの有効区分 <br>
	 * 0: 有効
	 */
	public static final String FLAG_UNDELETE = "0";
	/**
	 * マスタテーブルの有効区分 <br>
	 * 1: 無効
	 */
	public static final String FLAG_DELETED = "1";
	/**
	 * 法人個人区分(大塚) <br>
	 * 1: 法人
	 */
	public static final String HOJIN_KOJIN_KUBUN_HOJIN = "1";
	/**
	 * 法人個人区分(大塚) <br>
	 * 2: 個人
	 */
	public static final String HOJIN_KOJIN_KUBUN_KOJIN = "2";
	/**
	 * SECOND通用マスタの情報区分:ADMIN_OTSUKA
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
	 * 解約レベルアップサイン 3:他社
	 */
	public static final String CANCEL_CONT_SN_OTHER = "3";
	/**
	 * 解約レベルアップサイン 4：自社・他社
	 */
	public static final String CANCEL_CONT_SN_ZISYA_OTHER = "4";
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
	public static final String GU_KAIYAKU_KB_01 = "01";
	public static final String GU_KAIYAKU_KB_02 = "02";
	/**
	 * 可決
	 */
	public static final String AGREE_NAME = "可決";
	/**
	 * 審査中
	 */
	public static final String INVEST_NAME = "審査中";
	/**
	 * 再申込依頼
	 */
	public static final String AGAIN_NAME = "再申込依頼";
	/**
	 * 契約確認中
	 */
	public static final String CONFIRMING_NAME = "契約確認中";
	/**
	 * 契約確認済
	 */
	public static final String CONFIRMED_NAME = "契約確認済";
	public static final String ITO_DB_LINK = "ITO_DB_LINK";
	/**
	 * 契約書出力の制御フラグ
	 */
	public static final String KEIYAKUSYUTSURYOKU_FLY = "0";
	public static final String GRAPH_CACHE = "GRAPH_CACHE";
	public static final String STR_SPACE = " ";
	/** 満了予定契約件数CacheKey */
	public static final String GRAPH_CACHE_EOTLIST = "EOTList";
	/** 申込件数・承認率CacheKey */
	public static final String GRAPH_CACHE_APPROVEDATA = "ApproveData";
	/** 成約件数、成約金額CacheKey */
	public static final String GRAPH_CACHE_WINDATA = "WinData";
	/** 満了予定契約一覧CacheKey */
	public static final String GRAPH_CACHE_EOTGRIDLIST = "EOTGridList";
	/** 法人格CacheKey */
	public static final String HYOUJI_CACHE_CROPLIST = "CropList";
	public static final String ANKSECONDRKBN_2 = "2";
	/** ＳＥＣＯＮＤ利用区分(WEB申込有り（契約書有り+GUなし+すべてのグラフ表示）) */
	public static final String ANKSECONDRKBN_3 = "3";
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
	/** デフォルト写真 */
	public static final String DEFAULT_PHOTO_SESSION_VALUE = "DEFAULT_PHOTO";
	/** GU引き落とし月のプルダウンの更新日:10 */
	public static final String GU_CHANGE_DAY = "10";
	/** 検索条件「ステータス」の一番項目の値 */
	public static final String CONTRACT_STATE_ALL = "すべて";
	/** 検索条件「ストア検索」の一番項目の値 */
	public static final String STORE_CODE_SEARCH_ALL = "すべて";
	/** 契約書GU出力フラグ(1:GUあり) */
	public static final String CONTRACT_GU_FLG_ISGU = "1";
	/** 契約書GU出力フラグ(0:GUなし) */
	public static final String CONTRACT_GU_FLG_ISNOTGU = "0";
	public static final String CONTRACT_ITOWS_USER = "ITO_WEBSERVICE_USER";
	public static final String CONTRACT_ITOWS_PASS = "ITO_WEBSERVICE_PWD";
	public static final String CONTRACT_ITOWS_URL = "ITO_WEBSERVICE_URL";
	// ESB_HOST
	public static final String ESB_HOST = "ESB_HOST";
	// SCRUM顧客サービス
	public static final String ESBCUSTOMERSERVICE = "CustomerService";
	// 申込照会、申込検索、申込変更、申込変更再判定チェックサービス
	public static final String ESBAPLSERVICE = "AplService";
	// 申込登録サービス
	public static final String ESBAPLPSERVICE = "AplRegService";
	// ITO契約書サービス
	public static final String ESBCNTFILESERVICE = "CntFileService";
	// SCRUM契約サービス
	public static final String ESBOTRCONTRACTSERVICE = "ContractService";
	public static final String SECOND_LOGIN_URL = "SECOND_LOGIN_URL";
	/** MARTINGのメール送信FROM */
	public static final String MARTING_MAIL_FROM1 = "MARTING_MAIL_FROM1";
	public static final String MARTING_MAIL_FROM2 = "MARTING_MAIL_FROM2";
	public static final String SECOM_EM = "動産総合保険に電気的機械的事故担保特約が含まれます。";
	public static final String SECOM_APAMAN = "この契約は期間更新（再リース）できません。リース期間満了後、お申込者は裏面条項に従って物件を返還、処理するものとします。";
	public static final String SECOM_APAMAN_DC_YOU = "この契約は期間更新（再リース）できません。\nリース期間満了後、お申込者は電子契約書条項に従って物件を返還、処理するものとします。";
	public static final String FXSC_STORE_CODE = "FXSC_STORE_CODE";
	public static final String IMAGE_CONTRACT_PATH = "IMAGE_CONTRACT_PATH";
	public static final String INDEX_FILE_PATH = "INDEX_FILE_PATH";
	public static final String OTSUKA_HONTEN_CODE = "OTSUKA_HONTEN_CODE";
	public static final String SMARTSECOND_LOGINLOG_URL = "SMARTSECOND_LOGINLOG_URL";
	// IPアドレスのTABLE(UN1M058)にSECOM区分フラグ
	public static final String SECOM_KBN_IP = "02";
	// サプライヤ本社コード追加
	public static final String ANKSPLHONHANCD = "ANKSPLHONHANCD";
	// サプライヤ営業所コード （ログイン時）追加
	public static final String ANKSPLBUEGYCD = "ANKSPLBUEGYCD";
	// 参照範囲区分
	public static final String ANKRANGE_GROUP = "00";
	public static final String ANKRANGE_HONSYA = "01";
	public static final String ANKRANGE_BUEGY = "02";
	// パスワード暗号化区分:1：既存暗号化ルール
	public static final String ANKPWDFLG_OLD = "1";
	// パスワード暗号化区分:2:新暗号化ルール
	public static final String ANKPWDFLG_NEW = "2";
	// ITO個人法人区分 1：個人、2：個人事業者、3：法人
	public static final String ITOAPPLICANTCLS_HOJIN = "3";
	// サプライヤファイルMAP
	public static final String SECOND_FILE_INFO_MAP = "SECOND_FILE_INFO_MAP";
	// サプライヤ申込情報CSVダウンロード
	public static final String ANKCANDLCSVMOUSIKOMISY = "ANKCANDLCSVMOUSIKOMISY";
	public static final String SECOND_FILE_INFO = "SECOND_FILE_INFO";
	public static final String SECOND_FILE_PATH = "SECOND_FILE_PATH";
	public static final String ITO_FILE_PATH = "ITO_FILE_PATH";
	public static final String ITO_FILE_PATH_OTHER = "ITO_FILE_PATH_OTHER";
	// CSVダイキン出力
	public static final String DAIKIN_TITLE_SUFFIX = "_DAIKIN_CSV_TITLE";
	public static final String DAIKIN_FIELD_SUFFIX = "_DAIKIN_CSV_FIELD";
	public static final String TEKIYOU_LEASE = "リース";
	public static final String TEKIYOU_TATEKAE = "立替払";
	public static final String TEKIYOU_NOBEBARAYI = "延払";
	public static final String TEKIYOU_INDEX_LEASE = "1";
	public static final String TEKIYOU_INDEX_TATEKAE = "3";
	public static final String TEKIYOU_INDEX_NOBEBARAYI = "2";
	public static final String TEKIYOU_HOJIN = "法人";
	public static final String TEKIYOU_INDIVIDUAL = "個人事業者";
	public static final String TEKIYOU_INDEX_HOJIN = "1";
	public static final String TEKIYOU_INDEX_INDIVIDUAL = "2";
	// 宗教法人
	public static final String SYUWUKYOWU_HOJIN = "宗教法人";
	// 特定非営利活動法人
	public static final String TOKUTEYI_HOJIN = "特定非営利活動法人";
	// 労働組合
	public static final String ROWUDOWU_HOJIN = "労働組合";
	// 取扱
	public static final String Error_TORIKOMI = "TORIKOMI";
	// ダイキンログインフラグ_セッション利用
	public static final String DAIKIN_LOGIN_FLG = "YES";
	/** メッセージ 申込者区分. */
	public static final String STRMSG_MOWUSIKOMIKSELECT = "申込者区分";
	/** メッセージ 取引種類. */
	public static final String STRMSG_TYPESELECT = "取引種類";
	/** メッセージ 入力方法. */
	public static final String STRMSG_ANKWEBMOUNIU = "入力方法";
	/** メッセージ 屋号名（漢字）. */
	public static final String STRMSG_EMPLOYMENT_NAME = "屋号名漢字";
	/** メッセージ 屋号名（カナ）. */
	public static final String STRMSG_EMPLOYMENT_NAME_KANA = "屋号名カナ";
	/** メッセージ 事業所電話. */
	public static final String STRMSG_BUSINESSTEL = "事業所電話";
	/** メッセージ 創業年月（和暦・年号名）. */
	public static final String STRMSG_NENNGOWU = "創業年月";
	/** メッセージ 郵便番号. */
	public static final String STRMSG_EMPLOYMENT_ZIP = "郵便番号";
	/** メッセージ 郵便番号上３桁. */
	public static final String STRMSG_EMPLOYMENT_ZIP01 = "郵便番号の上３桁";
	/** メッセージ 郵便番号下４桁. */
	public static final String STRMSG_EMPLOYMENT_ZIP02 = "郵便番号の下４桁";
	/** メッセージ 住所. */
	public static final String STRMSG_EMPLOYMENT_ADDRESS_NAME = "住所";
	/** メッセージ 番地以降. */
	public static final String STRMSG_EMPLOYMENT_STREET_ADDRESS_NAME = "番地以降";
	/** メッセージ フリガナ. */
	public static final String STRMSG_EMPLOYMENT_ADDRESS_NAME_KANA = "フリガナ";
	/** メッセージ 申込者名（漢字）. */
	public static final String STRMSG_ACC_NAME = "申込者名漢字";
	/** メッセージ 申込者名（カナ）. */
	public static final String STRMSG_ACC_NAME_KANA = "申込者名カナ";
	/** メッセージ 自宅電話. */
	public static final String STRMSG_JITAKUTEVAL = "自宅電話";
	/** メッセージ 生年月日. */
	public static final String STRMSG_BIRTH_DATE_NENGOU = "生年月日";
	/** メッセージ 創業年月（年）. */
	public static final String STRMSG_FOUNDED_YYYY = "創業年月（年）";
	/** メッセージ 創業年月（月）. */
	public static final String STRMSG_FOUNDE_MM = "創業年月（月）";
	/** 屋号名（漢字）. */
	public static final String Error_EMPLOYMENT_NAME = "EMPLOYMENT_NAME";
	/** 屋号名（カナ）. */
	public static final String Error_EMPLOYMENT_NAME_KANA = "EMPLOYMENT_NAME_KANA";
	/** 事業所住所:電話. */
	public static final String Error_BUSINESSTEL = "BUSINESSTEL";
	/** 創業年月（和暦・年号名）. */
	public static final String Error_NENNGOWU = "NENNGOWU";
	/** 事業所住所:郵便番号. */
	public static final String Error_EMPLOYMENT_ZIP = "EMPLOYMENT_ZIP";
	/** 事業所住所:住所. */
	public static final String Error_EMPLOYMENT_ADDRESS_NAME = "EMPLOYMENT_ADDRESS_NAME";
	/** 事業所住所:フリガナ. */
	public static final String Error_EMPLOYMENT_ADDRESS_NAME_KANA = "EMPLOYMENT_ADDRESS_NAME_KANA";
	/** 申込者名（漢字）. */
	public static final String Error_ACC_NAME = "ACC_NAME";
	/** 申込者名（カナ）. */
	public static final String Error_ACC_NAME_KANA = "ACC_NAME_KANA";
	/** 自宅住所:電話. */
	public static final String Error_JITAKUTEVAL = "JITAKUTEVAL";
	/** 生年月日. */
	public static final String Error_BIRTH_DATE_NENGOU = "BIRTH_DATE_NENGOU";
	/** 自宅住所:郵便番号. */
	public static final String Error_EMPLOYMENT_ZIP1 = "EMPLOYMENT_ZIP1";
	/** 自宅住所:住所. */
	public static final String Error_EMPLOYMENT_ADDRESS_NAME1 = "EMPLOYMENT_ADDRESS_NAME1";
	/** 自宅住所:フリガナ. */
	public static final String Error_EMPLOYMENT_ADDRESS_NAME_KANA1 = "EMPLOYMENT_ADDRESS_NAME_KANA1";
	/** 事業所住所:番地以降. */
	public static final String Error_EMPLOYMENT_STREET_ADDRESS_NAME = "EMPLOYMENT_STREET_ADDRESS_NAME";
	/** 事業所住所:番地以降:フリガナ. */
	public static final String Error_EMPLOYMENT_ADDRESS_NAME_KANA0 = "EMPLOYMENT_ADDRESS_NAME_KANA0";
	/** 自宅住所:番地以降. */
	public static final String Error_EMPLOYMENT_STREET_ADDRESS_NAME1 = "EMPLOYMENT_STREET_ADDRESS_NAME1";
	/** 自宅住所:番地以降:フリガナ. */
	public static final String Error_EMPLOYMENT_ADDRESS_NAME_KANA2 = "EMPLOYMENT_ADDRESS_NAME_KANA2";
	/** 販売店名. */
	public static final String Error_AssociatedsalestoreNm = "AssociatedsalestoreNm";
	/** 供給先名１. */
	public static final String Error_AssociatedsupplierNm1 = "AssociatedsupplierNm1";
	/** 供給先名2. */
	public static final String Error_AssociatedsupplierNm2 = "AssociatedsupplierNm2";
	public static final String RUNNING_HOUR_FROM_HHMI = "RUNNING_HOUR_FROM_HHMI";
	public static final String RUNNING_HOUR_TO_HHMI = "RUNNING_HOUR_TO_HHMI";
	public static final String VALID_WEEKDAY = "VALID_WEEKDAY";
	/** 支払先別 フォーム キー */
	public static final String SVF_SHIHARAISAKIBETSU_FORM_NAME_KEY_NEW = "Form_NewMiseBetsu";
	/** 支払明細 フォーム キー */
	public static final String SVF_SHIHARAIMEISAI_FORM_NAME_KEY_NEW = "Form_NewMeisai";
	/** 支払明細 PDFファイル prefix名 キー */
	public static final String SVF_SHIHARAIMEISAI_PDF_PRENAME_KEY_NEW = "NewShiharaiMeisai";
	/** 支払先別 フォーム キー */
	public static final String SVF_SHIHARAISAKIBETSU_PDF_PRENAME_KEY_NEW = "NewShiharaiSakibetsu";
	public static final String APAMAN_SPLCD = "APAMAN_SPLCD";
	/** ASSETFORCEのaccessToken */
	public static final String ASSET_FORCE_ACCESSTOKEN = "ASSETFORCEACCESSTOKEN";
	/** ASSETFORCEのrefreshToken */
	public static final String ASSET_FORCE_REFRESHTOKEN = "ASSETFORCERREFRESHTOKEN";
	/** ASSETFORCEのzoneId */
	public static final String ASSET_FORCE_ZONEID = "ASSETFORCEZONEID";
	/** 電子契約有効IP */
	public static final String DIGITALCONTRACT_VALID_IP = "DIGITALCONTRACT_VALID_IP";
	/** 電子契約画面請求有効IP */
	public static final String ASSET_FORCE_LIVE_VALID_IP = "ASSET_FORCE_LIVE_VALID_IP";
	public static final String SECOND_TO_AFL_TEMP_PATH = "SECOND_TO_AFL_TEMP_PATH";
	public static final String ASSET_FORCE_SYANAI_TENANTID = "ASSET_FORCE_SYANAI_TENANTID";
	public static final String CUSTOMER_MAILADDRESS_NAME = "顧客メールアドレス";
	public static final String CUSTOMER_DAIHYOUSHA_NAME = "顧客氏名";
	public static final String CUSTOMER_YAKUSYOKU_NAME = "顧客役職";
	public static final String CUSTOMER_BUSYO_NAME = "顧客部署名";
	public static final String DENSHIKEIYAKU_CUSTOMER_NAME_LENGTH = "全角75";
	public static final String DENSHIKEIYAKU_CUSTOMER_EMAIL_LENGTH = "半角150";
	public static final String DENSHIKEIYAKU_MSG_NAME = "電子契約メッセージ";
	public static final String DENSHIKEIYAKU_MSG_LENGTH = "全角128";
	// 電子契約メール送信FROMを指定
	public static final String DC_MAIL_FROM = "DC_MAIL_FROM";
	public static final List<String> DENWAKI_CODE_LIST = new ArrayList<String>(Arrays.asList("DDD001", "DDD002",
			"TEL001", "TEL005", "TEK001", "TEL003", "TEL004", "STB005", "SWD091", "VAL001", "VALTEL", "DDD021"));

	public static final String PLUSBAIPLUS_SPLCD = "PLUSBAIPLUS_SPLCD";
	public static final String PLUSBAIPLUS_DENWAKI_CODE = "YYCG22";
	public static final String NOUHIN_MAIL_FROM = "NOUHIN_MAIL_FROM";
	public static final String TOKUYAKU_YITIRANN_NOTES = "TOKUYAKU_YITIRANN_NOTES";
	/** 電子契約区分 */
	public static final String LIST_DIGITALCONTRACT = "C16";
	/** 電子注文区分 */
	public static final String LIST_DIGITALORDERFILE = "C17";
	public static final String CANON_SYSANDSP_SPLCD = "CANON_SYSANDSP_SPLCD";
	public static final String CANON_SYSANDSP_TOKUYAKU_MSG = "第4条第1項に「甲に検収日を確認した後」とあるのを「売主等から甲が物件を検収した \n旨の署名等のある売主等所定の書面の写しを受領して甲の検収日を確認した後」に変更します。";
	/** 電子契約スタータス */
	public static final String LIST_DIGITALCONTRACTSTATUS = "C19";
	/** 電子注文スタータス */
	public static final String LIST_DIGITALORDERSTATUS = "C18";
	/** 頭金請求方法 */
	public static final String LIST_DEPOSITMETHODCLS = "C20";
	/** 解約区分 */
	public static final String LIST_CANCELCLS = "C28";
	// ContentTypeマッピング
	public static final Map<String, String> conntentTypeList = new HashMap<>();
	static {
		conntentTypeList.put("jpg", "image/jpg");
		conntentTypeList.put("jpeg", "image/jpeg");
		conntentTypeList.put("png", "image/png");
		conntentTypeList.put("gif", "image/gif");
		conntentTypeList.put("pdf", "application/pdf");
		conntentTypeList.put("doc", "application/doc");
		conntentTypeList.put("docx", "application/docx");
		conntentTypeList.put("xls", "application/xls");
		conntentTypeList.put("xlsx", "application/xlsx");
	}

	public static final String CSV_MAXROWS_MAIL = "CSV_MAXROWS_MAIL";
	/** 電子契約特約条項：SMFL */
	public static final String TOKUYAKUCODE_MOUKEI_ZISYA = "049";
	/** 電子契約特約条項：他リース会社 */
	public static final String TOKUYAKUCODE_MOUKEI_OTHER = "050";
	/** 申込形態:SMFL */
	public static final String MOUKEI_ZISYA = "3";
	/** 申込形態:他リース会社 */
	public static final String MOUKEI_OTHER = "6";
	/** レベルアップ対象 */
	public static final String LEVELUP_TARGET = "1";
	/** レベルアップ非対象 */
	public static final String LEVELUP_NON_TARGET = "2";
	/** 旧契約会社区分:SMFL */
	public static final String GUKEIYAKUKAISYA_ZISYA = "1";
	/** 旧契約会社区分:他リース会社 */
	public static final String GUKEIYAKUKAISYA_OTHER = "2";
	/** 商品区分:車両 */
	public static final String HINKBN_CAR_ON = "01";
	/** 商品区分:車両以外 */
	public static final String HINKBN_CAR_OFF = "02";
	/** 車両種類:新車 */
	public static final String CAR_TYPE_NEW = "01";
	/** 車両種類:中古車 */
	public static final String CAR_TYPE_TORK = "02";
	/** 中古区分:1 新車 */
	public static final String HANDCLS_1 = "1";
	/** 中古区分:2 中古車 */
	public static final String HANDCLS_2 = "2";
	/** 機種コ－ド SUP053 （立替車両） */
	public static final String ITO_MODELCD_SUP053 = "SUP053";
	/** 機種コ－ド SUP054（立替車両以外） */
	public static final String ITO_MODELCD_SUP054 = "SUP054";
	// 与信状態が09：否決
	public static final String APL_STATE_NAME_09 = "否決";
	// 与信状態が10：キャンセル(取消)
	public static final String APL_STATE_NAME_10 = "キャンセル";
	// メンテナンス特約文言のグループコード
	public static final String BUNGEN_MAITENANCE_GROUPCD = "BUNGEN_MAITENANCE_GROUPCD";
	
	/** 文字コード Shift_JIS */
	public static final Charset SHIFT_JIS = Charset.forName("Shift_JIS");

	/** 文字コード Windows-31J */
	public static final Charset WINDOWS_31J = Charset.forName("windows-31j");

	/** 半角ハイフン */
	public static final String HANKAKU_HYPHEN = "-";

	/** 全角ハイフン */
	public static final String ZENKAKU_HYPHEN = "－";

	/** 半角英数字正規表現パターン */
	public static final Pattern ALPHANUM_PATTERN = Pattern.compile("[A-Za-z0-9]+");

	/** 電話番号正規表現パターン */
	public static final Pattern TEL_NO_PATTERN = Pattern.compile("^[0-9-]+$");

	/** SI情報フラグ IS02 */
	public static final String IS02 = "IS02";

}