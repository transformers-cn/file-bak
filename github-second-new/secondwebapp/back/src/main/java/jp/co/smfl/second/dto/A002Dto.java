package jp.co.smfl.second.dto;

import java.io.Serializable;

import jp.co.smfl.base.util.StringUtil;

/**
 * 概要： A002Dto.java (ログインDTO)
 * 作成者： wd807033
 * 作成日: 2026/09/29
 * 変更履歴： 
 *   2026/09/29 wd807033 新規作成
 * 
 */
public class A002Dto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String ankUserId;

	private String ankUserPwd;

	private String knjUserName;

	private String ankStoreFlag;

	private String ankEmail;

	private String ankEmailExtrA;

	private String ankEmailExtrB;

	private String ankStatus;

	private String ankStatusSecondStarted;

	private String ankStatusTradestopped;

	private String ankCanUseInchargeModify;

	private String ankCanUsePaymentPlan;

	private String ankLastUpdated;

	private String ankCanUseShiharaisyo;

	private String ankCanUseMousikomisy;

	private String ankCanUseWebmousikom;

	private String ankDouiDate;

	private String ankPwdSetDate;

	private String ankLastPwd;

	private String ankCanUseToriadukai;

	private String ankStrCd;

	private String knjStrNam;

	private String knjStrNamN;

	private String ankHikiuke;

	private String ankSecondRkbn;

	private String ankTksymd;

	private String ankHokokbn;

	private String ankHokoZgkbn;
	// 本店コード
	private String ankHontenCd;

	private String tsort;

	/** パスワードAESCODE */
	private String ankUserAESPwd;

	/** 初期化パスワードキー */
	private String ankInitPwdKey;

	/** IPアプリ区分 1：両方（SECOND、スマセコ）、2：SECONDのみ、3：スマセコのみ */
	private String ankIpAppKbn;

	// IPチェック（０：FX以外、1：FX）
	private String ankipchkkbn;
	// 注文書出力利用（0：Off、1：On）
	private String ankOrderFlag;

	private String ankninshoum;
	// アカウントＩＤ
	private String ankAccountId;
	// パスワード暗号化区分 1：既存暗号化ルール 2:新暗号化ルール
	private String ankPwdFlg;
	/** 画面表示サプライヤコード */
	private String dispsplcode;
	/** サプライヤ本社コード */
	private String anksplhonhancd;
	/** サプライヤ営業所コード */
	private String anksplbuegycd;
	/** サプライヤグループコード */
	private String anksplgrpcd;
	/** ユーザ部署名 */
	private String ankuserdeptname;
	/** ユーザ電話 */
	private String ankusertel;
	/** 参照範囲区分 */
	private String ankrange;
	/** 申込情報CSVダウンロード */
	private String ankcandlcsvmousikomisy;
	/** 契約情報CSVダウンロード */
	private String ankcandlcsvshiharaisyo;
	/** 支払情報CSVダウンロード */
	private String ankcandlcsvpaymentplan;
	/** パスワード履歴1 */
	private String ankpwdhistory1;
	/** パスワード履歴2 */
	private String ankpwdhistory2;
	/** パスワード履歴3 */
	private String ankpwdhistory3;
	/** パスワード履歴4 */
	private String ankpwdhistory4;
	/** パスワード履歴5 */
	private String ankpwdhistory5;
	/** パスワード履歴6 */
	private String ankpwdhistory6;
	/** パスワード履歴7 */
	private String ankpwdhistory7;
	/** パスワード履歴8 */
	private String ankpwdhistory8;
	/** パスワード履歴9 */
	private String ankpwdhistory9;
	/** パスワード履歴10 */
	private String ankpwdhistory10;
	/** パスワード履歴1設定日付 */
	private String ankpwdhissetdate1;
	/** パスワード履歴2設定日付 */
	private String ankpwdhissetdate2;
	/** パスワード履歴3設定日付 */
	private String ankpwdhissetdate3;
	/** パスワード履歴4設定日付 */
	private String ankpwdhissetdate4;
	/** パスワード履歴5設定日付 */
	private String ankpwdhissetdate5;
	/** パスワード履歴6設定日付 */
	private String ankpwdhissetdate6;
	/** パスワード履歴7設定日付 */
	private String ankpwdhissetdate7;
	/** パスワード履歴8設定日付 */
	private String ankpwdhissetdate8;
	/** パスワード履歴9設定日付 */
	private String ankpwdhissetdate9;
	/** パスワード履歴10設定日付 */
	private String ankpwdhissetdate10;
	/** ユーザー削除フラグ */
	private String ankuserdeleteflg;
	/** パスワード再設定依頼メール送信日時 */
	private String send_email_time;
	/** ログインフラグ */
	private String ankloginflg;
	/** メール送信フラグ */
	private String ankusermailsendflg;
	/** メール種類 */
	private String ankemailtype;
	/** スマセコDLメール送信フラグ */
	private String ankdlmailsendflg;
	/** Second Plus利用区分 */
	private String anksecondpluskbn;
	/** サプライヤ個別区分 */
	private String ankkobetukb;
	/** サプライヤグループ名 */
	private String anksplgrpnm;
	/** 本店フラグ */
	private String ankmstrflg;
	/** CSVダウンロードモバイル利用区分 */
	private String ankmobilecsvdl;
	/** ログインユーザがダイキングループのフラグ 1:ダイキン/0:以外 */
	private String isdaikinflg;
	/** 電子契約書利用区分 */
	private String digitalContractFlag;

	/** 電子注文書利用区分 */
	private String digitalOrderFlag;

	/**
	 * @return the ankOrderFlag
	 */
	public String getAnkOrderFlag() {
		return ankOrderFlag;
	}

	/**
	 * @param ankOrderFlag the ankOrderFlag to set
	 */
	public void setAnkOrderFlag(String ankOrderFlag) {
		this.ankOrderFlag = ankOrderFlag;
	}

	/**
	 * @return the ankipchkkbn
	 */
	public String getAnkipchkkbn() {
		return ankipchkkbn;
	}

	/**
	 * @param ankipchkkbn the ankipchkkbn to set
	 */
	public void setAnkipchkkbn(String ankipchkkbn) {
		this.ankipchkkbn = ankipchkkbn;
	}

	private String ankKyuStrCd;

	private String ankCode1;
	private String ankCode2;
	private String ankFlg0;
	// 取消理由ｺｰﾄﾞ
	private String ankTksrycd;

	// パスワード入力失敗回数
	private String ankpwdfailedcnt;

	// 営業支援のDashBoard表示
	private String dashboardOutputFlag;

	// SECOND+ flag
	private String ankAcars;

	// パースワード初期化フラグ
	private String ankUserPwdInitFlg;

	// GUP満了画面表示フラグ
	private String ankUserGupFlg;

	// Store満了画面表示フラグ
	private String GupStoreFlg;

	public String getGupStoreFlg() {
		return GupStoreFlg;
	}

	public void setGupStoreFlg(String gupStoreFlg) {
		GupStoreFlg = gupStoreFlg;
	}

	// 管理者権限
	private String ankAdminFlg;

	public String getAnkAdminFlg() {
		return ankAdminFlg;
	}

	public void setAnkAdminFlg(String ankAdminFlg) {
		this.ankAdminFlg = ankAdminFlg;
	}

	public String getAnkUserGupFlg() {
		return ankUserGupFlg;
	}

	public void setAnkUserGupFlg(String ankUserGupFlg) {
		this.ankUserGupFlg = ankUserGupFlg;
	}

	public String getAnkUserPwdInitFlg() {
		return ankUserPwdInitFlg;
	}

	public void setAnkUserPwdInitFlg(String ankUserPwdInitFlg) {
		this.ankUserPwdInitFlg = ankUserPwdInitFlg;
	}

	public String getAnkAcars() {
		return ankAcars;
	}

	public void setAnkAcars(String ankAcars) {
		this.ankAcars = ankAcars;
	}

	public String getDashboardOutputFlag() {
		return dashboardOutputFlag;
	}

	public void setDashboardOutputFlag(String dashboardOutputFlag) {
		this.dashboardOutputFlag = dashboardOutputFlag;
	}

	/**
	 * @return ankTksrycd
	 */
	public String getAnkTksrycd() {
		return ankTksrycd;
	}

	/**
	 * @param ankTksrycd 設定する ankTksrycd
	 */
	public void setAnkTksrycd(String ankTksrycd) {
		this.ankTksrycd = ankTksrycd;
	}

	/**
	 * @return ankFlg0
	 */
	public String getAnkFlg0() {
		return ankFlg0;
	}

	/**
	 * @param ankFlg0 設定する ankFlg0
	 */
	public void setAnkFlg0(String ankFlg0) {
		this.ankFlg0 = ankFlg0;
	}

	/**
	 * @return ankCode1
	 */
	public String getAnkCode1() {
		return ankCode1;
	}

	/**
	 * @param ankCode1 設定する ankCode1
	 */
	public void setAnkCode1(String ankCode1) {
		this.ankCode1 = ankCode1;
	}

	/**
	 * @return ankCode2
	 */
	public String getAnkCode2() {
		return ankCode2;
	}

	/**
	 * @param ankCode2 設定する ankCode2
	 */
	public void setAnkCode2(String ankCode2) {
		this.ankCode2 = ankCode2;
	}

	public String getTsort() {
		return tsort;
	}

	public void setTsort(String tsort) {
		this.tsort = tsort;
	}

	public String getAnkCanUseInchargeModify() {
		return ankCanUseInchargeModify;
	}

	public void setAnkCanUseInchargeModify(String ankCanUseInchargeModify) {
		this.ankCanUseInchargeModify = ankCanUseInchargeModify;
	}

	public String getAnkCanUseMousikomisy() {
		return ankCanUseMousikomisy;
	}

	public void setAnkCanUseMousikomisy(String ankCanUseMousikomisy) {
		this.ankCanUseMousikomisy = ankCanUseMousikomisy;
	}

	public String getAnkCanUsePaymentPlan() {
		return ankCanUsePaymentPlan;
	}

	public void setAnkCanUsePaymentPlan(String ankCanUsePaymentPlan) {
		this.ankCanUsePaymentPlan = ankCanUsePaymentPlan;
	}

	public String getAnkCanUseShiharaisyo() {
		return ankCanUseShiharaisyo;
	}

	public void setAnkCanUseShiharaisyo(String ankCanUseShiharaisyo) {
		this.ankCanUseShiharaisyo = ankCanUseShiharaisyo;
	}

	public String getAnkCanUseToriadukai() {
		return ankCanUseToriadukai;
	}

	public void setAnkCanUseToriadukai(String ankCanUseToriadukai) {
		this.ankCanUseToriadukai = ankCanUseToriadukai;
	}

	public String getAnkCanUseWebmousikom() {
		return ankCanUseWebmousikom;
	}

	public void setAnkCanUseWebmousikom(String ankCanUseWebmousikom) {
		this.ankCanUseWebmousikom = ankCanUseWebmousikom;
	}

	public String getAnkDouiDate() {
		return ankDouiDate;
	}

	public void setAnkDouiDate(String ankDouiDate) {
		this.ankDouiDate = ankDouiDate;
	}

	public String getAnkEmail() {
		return ankEmail;
	}

	public void setAnkEmail(String ankEmail) {
		this.ankEmail = ankEmail;
	}

	public String getAnkEmailExtrA() {
		return ankEmailExtrA;
	}

	public void setAnkEmailExtrA(String ankEmailExtrA) {
		this.ankEmailExtrA = ankEmailExtrA;
	}

	public String getAnkEmailExtrB() {
		return ankEmailExtrB;
	}

	public void setAnkEmailExtrB(String ankEmailExtrB) {
		this.ankEmailExtrB = ankEmailExtrB;
	}

	public String getAnkHikiuke() {
		return ankHikiuke;
	}

	public void setAnkHikiuke(String ankHikiuke) {
		this.ankHikiuke = ankHikiuke;
	}

	public String getAnkHokokbn() {
		return ankHokokbn;
	}

	public void setAnkHokokbn(String ankHokokbn) {
		this.ankHokokbn = ankHokokbn;
	}

	public String getAnkHokoZgkbn() {
		return ankHokoZgkbn;
	}

	public void setAnkHokoZgkbn(String ankHokoZgkbn) {
		this.ankHokoZgkbn = ankHokoZgkbn;
	}

	public String getAnkHontenCd() {
		return ankHontenCd;
	}

	public void setAnkHontenCd(String ankHontenCd) {
		this.ankHontenCd = ankHontenCd;
	}

	public String getAnkLastPwd() {
		return ankLastPwd;
	}

	public void setAnkLastPwd(String ankLastPwd) {
		this.ankLastPwd = ankLastPwd;
	}

	public String getAnkLastUpdated() {
		return ankLastUpdated;
	}

	public void setAnkLastUpdated(String ankLastUpdated) {
		this.ankLastUpdated = ankLastUpdated;
	}

	public String getAnkPwdSetDate() {
		return ankPwdSetDate;
	}

	public void setAnkPwdSetDate(String ankPwdSetDate) {
		this.ankPwdSetDate = ankPwdSetDate;
	}

	public String getAnkSecondRkbn() {
		return ankSecondRkbn;
	}

	public void setAnkSecondRkbn(String ankSecondRkbn) {
		this.ankSecondRkbn = ankSecondRkbn;
	}

	public String getAnkStatus() {
		return ankStatus;
	}

	public void setAnkStatus(String ankStatus) {
		this.ankStatus = ankStatus;
	}

	public String getAnkStatusSecondStarted() {
		return ankStatusSecondStarted;
	}

	public void setAnkStatusSecondStarted(String ankStatusSecondStarted) {
		this.ankStatusSecondStarted = ankStatusSecondStarted;
	}

	public String getAnkStatusTradestopped() {
		return ankStatusTradestopped;
	}

	public void setAnkStatusTradestopped(String ankStatusTradestopped) {
		this.ankStatusTradestopped = ankStatusTradestopped;
	}

	public String getAnkStoreFlag() {
		return ankStoreFlag;
	}

	public void setAnkStoreFlag(String ankStoreFlag) {
		this.ankStoreFlag = ankStoreFlag;
	}

	public String getAnkStrCd() {
		return ankStrCd;
	}

	public void setAnkStrCd(String ankStrCd) {
		this.ankStrCd = ankStrCd;
	}

	public String getAnkTksymd() {
		return ankTksymd;
	}

	public void setAnkTksymd(String ankTksymd) {
		this.ankTksymd = ankTksymd;
	}

	public String getAnkUserId() {
		return ankUserId;
	}

	public void setAnkUserId(String ankUserId) {
		this.ankUserId = ankUserId;
	}

	public String getAnkUserPwd() {
		return ankUserPwd;
	}

	public void setAnkUserPwd(String ankUserPwd) {
		this.ankUserPwd = ankUserPwd;
	}

	public String getKnjStrNam() {
		return knjStrNam;
	}

	public void setKnjStrNam(String knjStrNam) {
		this.knjStrNam = knjStrNam;
	}

	public String getKnjStrNamN() {
		return knjStrNamN;
	}

	public void setKnjStrNamN(String knjStrNamN) {
		this.knjStrNamN = knjStrNamN;
	}

	public String getKnjUserName() {
		return knjUserName;
	}

	public void setKnjUserName(String knjUserName) {
		this.knjUserName = knjUserName;
	}

	public String getAnkKyuStrCd() {
		return ankKyuStrCd;
	}

	public void setAnkKyuStrCd(String ankKyuStrCd) {
		this.ankKyuStrCd = ankKyuStrCd;
	}

	public String getAnkpwdfailedcnt() {
		ankpwdfailedcnt = StringUtil.isBlank(ankpwdfailedcnt) ? "0" : ankpwdfailedcnt;
		return ankpwdfailedcnt;
	}

	public void setAnkpwdfailedcnt(String ankpwdfailedcnt) {
		this.ankpwdfailedcnt = ankpwdfailedcnt;
	}

	public String getAnkUserAESPwd() {
		return ankUserAESPwd;
	}

	public void setAnkUserAESPwd(String ankUserAESPwd) {
		this.ankUserAESPwd = ankUserAESPwd;
	}

	public String getAnkInitPwdKey() {
		return ankInitPwdKey;
	}

	public void setAnkInitPwdKey(String ankInitPwdKey) {
		this.ankInitPwdKey = ankInitPwdKey;
	}

	public String getAnkIpAppKbn() {
		return ankIpAppKbn;
	}

	public void setAnkIpAppKbn(String ankIpAppKbn) {
		this.ankIpAppKbn = ankIpAppKbn;
	}

	public String getAnkAccountId() {
		return ankAccountId;
	}

	public void setAnkAccountId(String ankAccountId) {
		this.ankAccountId = ankAccountId;
	}

	public String getAnkPwdFlg() {
		return ankPwdFlg;
	}

	public void setAnkPwdFlg(String ankPwdFlg) {
		this.ankPwdFlg = ankPwdFlg;
	}

	/**
	 * サプライヤ本社コード を取得する
	 */
	public String getAnksplhonhancd() {
		return anksplhonhancd;
	}

	/**
	 * サプライヤ本社コード をセットする
	 */
	public void setAnksplhonhancd(String anksplhonhancd) {
		this.anksplhonhancd = anksplhonhancd;
	}

	/**
	 * サプライヤ営業所コード を取得する
	 */
	public String getAnksplbuegycd() {
		return anksplbuegycd;
	}

	/**
	 * サプライヤ営業所コード をセットする
	 */
	public void setAnksplbuegycd(String anksplbuegycd) {
		this.anksplbuegycd = anksplbuegycd;
	}

	/**
	 * サプライヤグループコード を取得する
	 */
	public String getAnksplgrpcd() {
		return anksplgrpcd;
	}

	/**
	 * サプライヤグループコード をセットする
	 */
	public void setAnksplgrpcd(String anksplgrpcd) {
		this.anksplgrpcd = anksplgrpcd;
	}

	/**
	 * ユーザ部署名 を取得する
	 */
	public String getAnkuserdeptname() {
		return ankuserdeptname;
	}

	/**
	 * ユーザ部署名 をセットする
	 */
	public void setAnkuserdeptname(String ankuserdeptname) {
		this.ankuserdeptname = ankuserdeptname;
	}

	/**
	 * ユーザ電話 を取得する
	 */
	public String getAnkusertel() {
		return ankusertel;
	}

	/**
	 * ユーザ電話 をセットする
	 */
	public void setAnkusertel(String ankusertel) {
		this.ankusertel = ankusertel;
	}

	/**
	 * 参照範囲区分 を取得する
	 */
	public String getAnkrange() {
		return ankrange;
	}

	/**
	 * 参照範囲区分 をセットする
	 */
	public void setAnkrange(String ankrange) {
		this.ankrange = ankrange;
	}

	/**
	 * 申込情報CSVダウンロード を取得する
	 */
	public String getAnkcandlcsvmousikomisy() {
		return ankcandlcsvmousikomisy;
	}

	/**
	 * 申込情報CSVダウンロード をセットする
	 */
	public void setAnkcandlcsvmousikomisy(String ankcandlcsvmousikomisy) {
		this.ankcandlcsvmousikomisy = ankcandlcsvmousikomisy;
	}

	/**
	 * 契約情報CSVダウンロード を取得する
	 */
	public String getAnkcandlcsvshiharaisyo() {
		return ankcandlcsvshiharaisyo;
	}

	/**
	 * 契約情報CSVダウンロード をセットする
	 */
	public void setAnkcandlcsvshiharaisyo(String ankcandlcsvshiharaisyo) {
		this.ankcandlcsvshiharaisyo = ankcandlcsvshiharaisyo;
	}

	/**
	 * 支払情報CSVダウンロード を取得する
	 */
	public String getAnkcandlcsvpaymentplan() {
		return ankcandlcsvpaymentplan;
	}

	/**
	 * 支払情報CSVダウンロード をセットする
	 */
	public void setAnkcandlcsvpaymentplan(String ankcandlcsvpaymentplan) {
		this.ankcandlcsvpaymentplan = ankcandlcsvpaymentplan;
	}

	/**
	 * パスワード履歴1 を取得する
	 */
	public String getAnkpwdhistory1() {
		return ankpwdhistory1;
	}

	/**
	 * パスワード履歴1 をセットする
	 */
	public void setAnkpwdhistory1(String ankpwdhistory1) {
		this.ankpwdhistory1 = ankpwdhistory1;
	}

	/**
	 * パスワード履歴2 を取得する
	 */
	public String getAnkpwdhistory2() {
		return ankpwdhistory2;
	}

	/**
	 * パスワード履歴2 をセットする
	 */
	public void setAnkpwdhistory2(String ankpwdhistory2) {
		this.ankpwdhistory2 = ankpwdhistory2;
	}

	/**
	 * パスワード履歴3 を取得する
	 */
	public String getAnkpwdhistory3() {
		return ankpwdhistory3;
	}

	/**
	 * パスワード履歴3 をセットする
	 */
	public void setAnkpwdhistory3(String ankpwdhistory3) {
		this.ankpwdhistory3 = ankpwdhistory3;
	}

	/**
	 * パスワード履歴4 を取得する
	 */
	public String getAnkpwdhistory4() {
		return ankpwdhistory4;
	}

	/**
	 * パスワード履歴4 をセットする
	 */
	public void setAnkpwdhistory4(String ankpwdhistory4) {
		this.ankpwdhistory4 = ankpwdhistory4;
	}

	/**
	 * パスワード履歴5 を取得する
	 */
	public String getAnkpwdhistory5() {
		return ankpwdhistory5;
	}

	/**
	 * パスワード履歴5 をセットする
	 */
	public void setAnkpwdhistory5(String ankpwdhistory5) {
		this.ankpwdhistory5 = ankpwdhistory5;
	}

	/**
	 * パスワード履歴6 を取得する
	 */
	public String getAnkpwdhistory6() {
		return ankpwdhistory6;
	}

	/**
	 * パスワード履歴6 をセットする
	 */
	public void setAnkpwdhistory6(String ankpwdhistory6) {
		this.ankpwdhistory6 = ankpwdhistory6;
	}

	/**
	 * パスワード履歴7 を取得する
	 */
	public String getAnkpwdhistory7() {
		return ankpwdhistory7;
	}

	/**
	 * パスワード履歴7 をセットする
	 */
	public void setAnkpwdhistory7(String ankpwdhistory7) {
		this.ankpwdhistory7 = ankpwdhistory7;
	}

	/**
	 * パスワード履歴8 を取得する
	 */
	public String getAnkpwdhistory8() {
		return ankpwdhistory8;
	}

	/**
	 * パスワード履歴8 をセットする
	 */
	public void setAnkpwdhistory8(String ankpwdhistory8) {
		this.ankpwdhistory8 = ankpwdhistory8;
	}

	/**
	 * パスワード履歴9 を取得する
	 */
	public String getAnkpwdhistory9() {
		return ankpwdhistory9;
	}

	/**
	 * パスワード履歴9 をセットする
	 */
	public void setAnkpwdhistory9(String ankpwdhistory9) {
		this.ankpwdhistory9 = ankpwdhistory9;
	}

	/**
	 * パスワード履歴10 を取得する
	 */
	public String getAnkpwdhistory10() {
		return ankpwdhistory10;
	}

	/**
	 * パスワード履歴10 をセットする
	 */
	public void setAnkpwdhistory10(String ankpwdhistory10) {
		this.ankpwdhistory10 = ankpwdhistory10;
	}

	/**
	 * パスワード履歴1設定日付 を取得する
	 */
	public String getAnkpwdhissetdate1() {
		return ankpwdhissetdate1;
	}

	/**
	 * パスワード履歴1設定日付 をセットする
	 */
	public void setAnkpwdhissetdate1(String ankpwdhissetdate1) {
		this.ankpwdhissetdate1 = ankpwdhissetdate1;
	}

	/**
	 * パスワード履歴2設定日付 を取得する
	 */
	public String getAnkpwdhissetdate2() {
		return ankpwdhissetdate2;
	}

	/**
	 * パスワード履歴2設定日付 をセットする
	 */
	public void setAnkpwdhissetdate2(String ankpwdhissetdate2) {
		this.ankpwdhissetdate2 = ankpwdhissetdate2;
	}

	/**
	 * パスワード履歴3設定日付 を取得する
	 */
	public String getAnkpwdhissetdate3() {
		return ankpwdhissetdate3;
	}

	/**
	 * パスワード履歴3設定日付 をセットする
	 */
	public void setAnkpwdhissetdate3(String ankpwdhissetdate3) {
		this.ankpwdhissetdate3 = ankpwdhissetdate3;
	}

	/**
	 * パスワード履歴4設定日付 を取得する
	 */
	public String getAnkpwdhissetdate4() {
		return ankpwdhissetdate4;
	}

	/**
	 * パスワード履歴4設定日付 をセットする
	 */
	public void setAnkpwdhissetdate4(String ankpwdhissetdate4) {
		this.ankpwdhissetdate4 = ankpwdhissetdate4;
	}

	/**
	 * パスワード履歴5設定日付 を取得する
	 */
	public String getAnkpwdhissetdate5() {
		return ankpwdhissetdate5;
	}

	/**
	 * パスワード履歴5設定日付 をセットする
	 */
	public void setAnkpwdhissetdate5(String ankpwdhissetdate5) {
		this.ankpwdhissetdate5 = ankpwdhissetdate5;
	}

	/**
	 * パスワード履歴6設定日付 を取得する
	 */
	public String getAnkpwdhissetdate6() {
		return ankpwdhissetdate6;
	}

	/**
	 * パスワード履歴6設定日付 をセットする
	 */
	public void setAnkpwdhissetdate6(String ankpwdhissetdate6) {
		this.ankpwdhissetdate6 = ankpwdhissetdate6;
	}

	/**
	 * パスワード履歴7設定日付 を取得する
	 */
	public String getAnkpwdhissetdate7() {
		return ankpwdhissetdate7;
	}

	/**
	 * パスワード履歴7設定日付 をセットする
	 */
	public void setAnkpwdhissetdate7(String ankpwdhissetdate7) {
		this.ankpwdhissetdate7 = ankpwdhissetdate7;
	}

	/**
	 * パスワード履歴8設定日付 を取得する
	 */
	public String getAnkpwdhissetdate8() {
		return ankpwdhissetdate8;
	}

	/**
	 * パスワード履歴8設定日付 をセットする
	 */
	public void setAnkpwdhissetdate8(String ankpwdhissetdate8) {
		this.ankpwdhissetdate8 = ankpwdhissetdate8;
	}

	/**
	 * パスワード履歴9設定日付 を取得する
	 */
	public String getAnkpwdhissetdate9() {
		return ankpwdhissetdate9;
	}

	/**
	 * パスワード履歴9設定日付 をセットする
	 */
	public void setAnkpwdhissetdate9(String ankpwdhissetdate9) {
		this.ankpwdhissetdate9 = ankpwdhissetdate9;
	}

	/**
	 * パスワード履歴10設定日付 を取得する
	 */
	public String getAnkpwdhissetdate10() {
		return ankpwdhissetdate10;
	}

	/**
	 * パスワード履歴10設定日付 をセットする
	 */
	public void setAnkpwdhissetdate10(String ankpwdhissetdate10) {
		this.ankpwdhissetdate10 = ankpwdhissetdate10;
	}

	/**
	 * ユーザー削除フラグ を取得する
	 */
	public String getAnkuserdeleteflg() {
		return ankuserdeleteflg;
	}

	/**
	 * ユーザー削除フラグ をセットする
	 */
	public void setAnkuserdeleteflg(String ankuserdeleteflg) {
		this.ankuserdeleteflg = ankuserdeleteflg;
	}

	/**
	 * パスワード再設定依頼メール送信日時 を取得する
	 */
	public String getSend_email_time() {
		return send_email_time;
	}

	/**
	 * パスワード再設定依頼メール送信日時 をセットする
	 */
	public void setSend_email_time(String send_email_time) {
		this.send_email_time = send_email_time;
	}

	/**
	 * ログインフラグ を取得する
	 */
	public String getAnkloginflg() {
		return ankloginflg;
	}

	/**
	 * ログインフラグ をセットする
	 */
	public void setAnkloginflg(String ankloginflg) {
		this.ankloginflg = ankloginflg;
	}

	/**
	 * メール送信フラグ を取得する
	 */
	public String getAnkusermailsendflg() {
		return ankusermailsendflg;
	}

	/**
	 * メール送信フラグ をセットする
	 */
	public void setAnkusermailsendflg(String ankusermailsendflg) {
		this.ankusermailsendflg = ankusermailsendflg;
	}

	/**
	 * メール種類 を取得する
	 */
	public String getAnkemailtype() {
		return ankemailtype;
	}

	/**
	 * メール種類 をセットする
	 */
	public void setAnkemailtype(String ankemailtype) {
		this.ankemailtype = ankemailtype;
	}

	/**
	 * スマセコDLメール送信フラグ を取得する
	 */
	public String getAnkdlmailsendflg() {
		return ankdlmailsendflg;
	}

	/**
	 * スマセコDLメール送信フラグ をセットする
	 */
	public void setAnkdlmailsendflg(String ankdlmailsendflg) {
		this.ankdlmailsendflg = ankdlmailsendflg;
	}

	/**
	 * Second Plus利用区分 を取得する
	 */
	public String getAnksecondpluskbn() {
		return anksecondpluskbn;
	}

	/**
	 * Second Plus利用区分 をセットする
	 */
	public void setAnksecondpluskbn(String anksecondpluskbn) {
		this.anksecondpluskbn = anksecondpluskbn;
	}

	public String getAnkkobetukb() {
		return ankkobetukb;
	}

	public void setAnkkobetukb(String ankkobetukb) {
		this.ankkobetukb = ankkobetukb;
	}

	/**
	 * サプライヤグループ名を取得する
	 */
	public String getAnksplgrpnm() {
		return anksplgrpnm;
	}

	/**
	 * サプライヤグループ名をセットする
	 */
	public void setAnksplgrpnm(String anksplgrpnm) {
		this.anksplgrpnm = anksplgrpnm;
	}

	/**
	 * 本店フラグを取得する
	 */
	public String getAnkmstrflg() {
		return ankmstrflg;
	}

	/**
	 * 本店フラグをセットする
	 */
	public void setAnkmstrflg(String ankmstrflg) {
		this.ankmstrflg = ankmstrflg;
	}

	/**
	 * CSVダウンロードモバイル利用区分を取得する
	 */
	public String getAnkmobilecsvdl() {
		return ankmobilecsvdl;
	}

	/**
	 * CSVダウンロードモバイル利用区分をセットする
	 */
	public void setAnkmobilecsvdl(String ankmobilecsvdl) {
		this.ankmobilecsvdl = ankmobilecsvdl;
	}

	public String getDispsplcode() {
		return dispsplcode;
	}

	public void setDispsplcode(String dispsplcode) {
		this.dispsplcode = dispsplcode;
	}

	public String getIsdaikinflg() {
		return isdaikinflg;
	}

	public void setIsdaikinflg(String isdaikinflg) {
		this.isdaikinflg = isdaikinflg;
	}

	public String getAnkninshoum() {
		return ankninshoum;
	}

	public void setAnkninshoum(String ankninshoum) {
		this.ankninshoum = ankninshoum;
	}

	/**
	 * 電子契約書利用区分を取得する
	 */
	public String getDigitalContractFlag() {
		return digitalContractFlag;
	}

	/**
	 * 電子契約書利用区分をセットする
	 */
	public void setDigitalContractFlag(String digitalContractFlag) {
		this.digitalContractFlag = digitalContractFlag;
	}

	public String getDigitalOrderFlag() {
		return digitalOrderFlag;
	}

	public void setDigitalOrderFlag(String digitalOrderFlag) {
		this.digitalOrderFlag = digitalOrderFlag;
	}

}
