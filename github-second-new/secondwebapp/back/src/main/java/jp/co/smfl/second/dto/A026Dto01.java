package jp.co.smfl.second.dto;

import java.io.Serializable;

import jp.co.smfl.base.constant.SystemConstant;

/**
 * 概要： A026Dto01.java (ＷＥＢ申込(ご担当者情報確認)DTO)
 * 作成者： wd807033
 * 作成日: 2026/09/29
 * 変更履歴： 
 *   2026/09/29 wd807033 新規作成
 * 
 */
public class A026Dto01 implements Serializable {

	private static final long serialVersionUID = 1L;

	/** 担当者ID */
	private String userId;
	/** 担当者名 */
	private String userName;
	/** ストアコード */
	private String storeCode;
	/** ストア名称 */
	private String storeName;
	/** メールアドレス */
	private String userMail;
	/** メールアドレス２ */
	private String userMail2;
	/** メールアドレス初期保存 */
	private String userMailInit;
	/** メールアドレス２ */
	private String userMail2Init;
	/** お知らせ用メッセージ 0/1 押下が不可/押下が可 */
	private String canPress = "0";
	/**  */
	private String canUseMdfy;
	/** 契約内容一覧照会 */
	private String canUseShiharai;
	/**  */
	private String canUseMousikomi;
	/**  */
	private String canUseWebMousikomi;
	/** Web申込確定フラグ */
	private boolean webRequest;

	/** SECOND表示様式種類 */
	private String indyoshikikd;

	/** flag 0/1 false/true */
	private String isFileExist = "1";
	private String ankacars;

	public String getAnkacars() {
		return ankacars;
	}

	public void setAnkacars(String ankacars) {
		this.ankacars = ankacars;
	}

	private String hontenCode;

	public String getHontenCode() {
		return hontenCode;
	}

	public void setHontenCode(String hontenCode) {
		this.hontenCode = hontenCode;
	}

	/** 申込受付時間 年 */
	private String ukeYear;

	/** 申込受付時間 月 */
	private String ukeMonth;

	/** 申込受付時間 日 */
	private String ukeDay;

	/** 申込受付時間 時 */
	private String ukeHour;

	/** 申込受付時間 分 */
	private String ukeMinute;

	/** 画面リセット表示用 */
	private String resetFlag;

	/** 審査結果メール通知可能フラグ 登録者 */
	private String ankJudgeResultNotice;

	/** 審査結果メール通知可能フラグ 担当者 */
	private String ankJudgeResultNotice2;

	/** 契約書出力可能フラグ */
	private String ankContractOutputFlg;

	private String ankyoshino1;

	private String ankyoshino2;

	private String ankyoshino3;

	private String ankyoshino4;

	private String ankyoshino5;

	private String ankyoshino6;

	private String ankyoshino7;

	private String ankyoshino8;

	private String ankyoshino9;

	private String ankyoshino10;

	private String zennkakuSpace = "　";

	/** 様式フラグ */
	private String ankyoshinoFlag = "";

	/** 様式フラグ：1 リース */
	private String youSikiLeaseFlag = "";

	/** 様式フラグ：2 延払 */
	private String youSikiDepayFlag = "";

	/** 様式フラグ：3 立替払 */
	private String youSikiSpotFlag = "";

	/** 様式フラグ：4 リース、延払、立替払使用不可 */
	private String youSikiAllFlag = "";

	/** テーブルフラグ */
	private int tableFlag;

	private String ankFaxRenkbnflgHidden = "";

	/** userAgent */
	private String userAgent;

	public String getUkeDay() {
		return ukeDay;
	}

	public void setUkeDay(String ukeDay) {
		this.ukeDay = ukeDay;
	}

	public String getUkeHour() {
		return ukeHour;
	}

	public void setUkeHour(String ukeHour) {
		this.ukeHour = ukeHour;
	}

	public String getUkeMinute() {
		return ukeMinute;
	}

	public void setUkeMinute(String ukeMinute) {
		this.ukeMinute = ukeMinute;
	}

	public String getUkeMonth() {
		return ukeMonth;
	}

	public void setUkeMonth(String ukeMonth) {
		this.ukeMonth = ukeMonth;
	}

	public String getUkeYear() {
		return ukeYear;
	}

	public void setUkeYear(String ukeYear) {
		this.ukeYear = ukeYear;
	}

	/** 受付方法 */
	private String ankUkehou = "";

	/** 取扱担当者 */
	private String storeUserName = "";

	/** 取扱担当者Id */
	private String storeUserId = "";

	/** 申込コメント */
	private String knjMouCmt = "";

	/** エラーフラグ */
	private String errFlag = "";

	/**
	 * @return the ankUkehou
	 */
	public String getAnkUkehou() {
		return ankUkehou;
	}

	/**
	 * @param ankUkehou the ankUkehou to set
	 */
	public void setAnkUkehou(String ankUkehou) {
		this.ankUkehou = ankUkehou;
	}

	/**
	 * @return the ankUkehouDisp
	 */
	public String getAnkUkehouDisp() {
		String ankUkehouDisp = "";
		// 6 : WEB申込
		if (SystemConstant.ANKUKEHOU_WEB.equals(ankUkehou)) {
			ankUkehouDisp = SystemConstant.ANKUKEHOU_NAME_WEB;
			// 7 : 電話申込
		} else if (SystemConstant.ANKUKEHOU_TEL.equals(ankUkehou)) {
			ankUkehouDisp = SystemConstant.ANKUKEHOU_NAME_TEL;
			// 8 : 携帯・メール申込
		} else if (SystemConstant.ANKUKEHOU_MAIL.equals(ankUkehou)) {
			ankUkehouDisp = SystemConstant.ANKUKEHOU_NAME_MAIL;
			// 9 : 指定外FAX
		} else if (SystemConstant.ANKUKEHOU_FAX.equals(ankUkehou)) {
			ankUkehouDisp = SystemConstant.ANKUKEHOU_NAME_FAX;
		}

		return ankUkehouDisp;
	}

	/**
	 * @return the storeUserName
	 */
	public String getStoreUserName() {
		return storeUserName;
	}

	/**
	 * @param storeUserName the storeUserName to set
	 */
	public void setStoreUserName(String storeUserName) {
		this.storeUserName = storeUserName;
	}

	/**
	 * @return the knjMouCmt
	 */
	public String getKnjMouCmt() {
		return knjMouCmt;
	}

	/**
	 * @param knjMouCmt the knjMouCmt to set
	 */
	public void setKnjMouCmt(String knjMouCmt) {
		this.knjMouCmt = knjMouCmt;
	}

	/**
	 * @return the errFlag
	 */
	public String getErrFlag() {
		return errFlag;
	}

	/**
	 * @param errFlag the errFlag to set
	 */
	public void setErrFlag(String errFlag) {
		this.errFlag = errFlag;
	}

	public String getCanPress() {
		return canPress;
	}

	public void setCanPress(String canPress) {
		this.canPress = canPress;
	}

	public String getStoreName() {
		return storeName;
	}

	public void setStoreName(String storeName) {
		this.storeName = storeName;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getUserMail() {
		return userMail;
	}

	public void setUserMail(String userMail) {
		this.userMail = userMail;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getCanUseMdfy() {
		return canUseMdfy;
	}

	public void setCanUseMdfy(String canUseMdfy) {
		this.canUseMdfy = canUseMdfy;
	}

	public String getCanUseMousikomi() {
		return canUseMousikomi;
	}

	public void setCanUseMousikomi(String canUseMousikomi) {
		this.canUseMousikomi = canUseMousikomi;
	}

	public String getCanUseShiharai() {
		return canUseShiharai;
	}

	public void setCanUseShiharai(String canUseShiharai) {
		this.canUseShiharai = canUseShiharai;
	}

	public String getCanUseWebMousikomi() {
		return canUseWebMousikomi;
	}

	public void setCanUseWebMousikomi(String canUseWebMousikomi) {
		this.canUseWebMousikomi = canUseWebMousikomi;
	}

	public String getStoreCode() {
		return storeCode;
	}

	public void setStoreCode(String storeCode) {
		this.storeCode = storeCode;
	}

	public boolean isWebRequest() {
		return webRequest;
	}

	public void setWebRequest(boolean webRequest) {
		this.webRequest = webRequest;
	}

	public String getIsFileExist() {
		return isFileExist;
	}

	public void setIsFileExist(String isFileExist) {
		this.isFileExist = isFileExist;
	}

	public String getUserMail2() {
		return userMail2;
	}

	public void setUserMail2(String userMail2) {
		this.userMail2 = userMail2;
	}

	public String getStoreUserId() {
		return storeUserId;
	}

	public void setStoreUserId(String storeUserId) {
		this.storeUserId = storeUserId;
	}

	public String getResetFlag() {
		return resetFlag;
	}

	public void setResetFlag(String resetFlag) {
		this.resetFlag = resetFlag;
	}

	public String getAnkJudgeResultNotice() {
		return ankJudgeResultNotice;
	}

	public void setAnkJudgeResultNotice(String ankJudgeResultNotice) {
		this.ankJudgeResultNotice = ankJudgeResultNotice;
	}

	public String getAnkJudgeResultNotice2() {
		return ankJudgeResultNotice2;
	}

	public void setAnkJudgeResultNotice2(String ankJudgeResultNotice2) {
		this.ankJudgeResultNotice2 = ankJudgeResultNotice2;
	}

	public String getUserMail2Init() {
		return userMail2Init;
	}

	public void setUserMail2Init(String userMail2Init) {
		this.userMail2Init = userMail2Init;
	}

	public String getUserMailInit() {
		return userMailInit;
	}

	public void setUserMailInit(String userMailInit) {
		this.userMailInit = userMailInit;
	}

	public String getAnkyoshino1() {
		return ankyoshino1;
	}

	public void setAnkyoshino1(String ankyoshino1) {
		this.ankyoshino1 = ankyoshino1;
	}

	public String getAnkyoshino2() {
		return ankyoshino2;
	}

	public void setAnkyoshino2(String ankyoshino2) {
		this.ankyoshino2 = ankyoshino2;
	}

	public String getAnkyoshino3() {
		return ankyoshino3;
	}

	public void setAnkyoshino3(String ankyoshino3) {
		this.ankyoshino3 = ankyoshino3;
	}

	public String getAnkyoshino4() {
		return ankyoshino4;
	}

	public void setAnkyoshino4(String ankyoshino4) {
		this.ankyoshino4 = ankyoshino4;
	}

	public String getAnkyoshino5() {
		return ankyoshino5;
	}

	public void setAnkyoshino5(String ankyoshino5) {
		this.ankyoshino5 = ankyoshino5;
	}

	public String getAnkyoshino6() {
		return ankyoshino6;
	}

	public void setAnkyoshino6(String ankyoshino6) {
		this.ankyoshino6 = ankyoshino6;
	}

	public String getAnkyoshino7() {
		return ankyoshino7;
	}

	public void setAnkyoshino7(String ankyoshino7) {
		this.ankyoshino7 = ankyoshino7;
	}

	public String getAnkyoshino8() {
		return ankyoshino8;
	}

	public void setAnkyoshino8(String ankyoshino8) {
		this.ankyoshino8 = ankyoshino8;
	}

	public String getAnkyoshino9() {
		return ankyoshino9;
	}

	public void setAnkyoshino9(String ankyoshino9) {
		this.ankyoshino9 = ankyoshino9;
	}

	public String getAnkyoshino10() {
		return ankyoshino10;
	}

	public void setAnkyoshino10(String ankyoshino10) {
		this.ankyoshino10 = ankyoshino10;
	}

	public String getAnkyoshinoFlag() {
		return ankyoshinoFlag;
	}

	public void setAnkyoshinoFlag(String ankyoshinoFlag) {
		this.ankyoshinoFlag = ankyoshinoFlag;
	}

	public int getTableFlag() {
		return tableFlag;
	}

	public void setTableFlag(int tableFlag) {
		this.tableFlag = tableFlag;
	}

	public String getAnkFaxRenkbnflgHidden() {
		return ankFaxRenkbnflgHidden;
	}

	public void setAnkFaxRenkbnflgHidden(String ankFaxRenkbnflgHidden) {
		this.ankFaxRenkbnflgHidden = ankFaxRenkbnflgHidden;
	}

	public String getAnkContractOutputFlg() {
		return ankContractOutputFlg;
	}

	public void setAnkContractOutputFlg(String ankContractOutputFlg) {
		this.ankContractOutputFlg = ankContractOutputFlg;
	}

	public String getZennkakuSpace() {
		return zennkakuSpace;
	}

	public String getUserAgent() {
		return userAgent;
	}

	public void setUserAgent(String userAgent) {
		this.userAgent = userAgent;
	}

	/** アカウントＩＤ */
	private String ankAccountId;

	/** サプライヤ本社コード */
	private String ankSplhonhanCd;

	/** サプライヤ営業所コード */
	private String ankSplbuegyCd;

	/** 取扱担当者Id */
	private String storeAccountId;

	/**
	 * アカウントＩＤを取得する
	 */
	public String getAnkAccountId() {
		return ankAccountId;
	}

	/**
	 * アカウントＩＤをセットする
	 */

	public void setAnkAccountId(String ankAccountId) {
		this.ankAccountId = ankAccountId;
	}

	/**
	 * サプライヤ本社コードを取得する
	 */
	public String getAnkSplhonhanCd() {
		return ankSplhonhanCd;
	}

	/**
	 * サプライヤ本社コードをセットする
	 */
	public void setAnkSplhonhanCd(String ankSplhonhanCd) {
		this.ankSplhonhanCd = ankSplhonhanCd;
	}

	/**
	 * サプライヤ営業所コードを取得する
	 */
	public String getAnkSplbuegyCd() {
		return ankSplbuegyCd;
	}

	/**
	 * サプライヤ営業所コードをセットする
	 */
	public void setAnkSplbuegyCd(String ankSplbuegyCd) {
		this.ankSplbuegyCd = ankSplbuegyCd;
	}

	/**
	 * 取扱担当者Idを取得する
	 */
	public String getStoreAccountId() {
		return storeAccountId;
	}

	/**
	 * 取扱担当者Idをセットする
	 */
	public void setStoreAccountId(String storeAccountId) {
		this.storeAccountId = storeAccountId;
	}

	/**
	 * @return 様式フラグ：1 リース
	 */
	public String getYouSikiLeaseFlag() {
		return youSikiLeaseFlag;
	}

	/**
	 * @param youSikiLeaseFlag 様式フラグ：1 リース
	 */
	public void setYouSikiLeaseFlag(String youSikiLeaseFlag) {
		this.youSikiLeaseFlag = youSikiLeaseFlag;
	}

	/**
	 * @return 様式フラグ：2 延払
	 */
	public String getYouSikiDepayFlag() {
		return youSikiDepayFlag;
	}

	/**
	 * @param youSikiDepayFlag 様式フラグ：2 延払
	 */
	public void setYouSikiDepayFlag(String youSikiDepayFlag) {
		this.youSikiDepayFlag = youSikiDepayFlag;
	}

	/**
	 * @return 様式フラグ：3 立替払
	 */
	public String getYouSikiSpotFlag() {
		return youSikiSpotFlag;
	}

	/**
	 * @param youSikiSpotFlag 様式フラグ：3 立替払
	 */
	public void setYouSikiSpotFlag(String youSikiSpotFlag) {
		this.youSikiSpotFlag = youSikiSpotFlag;
	}

	/**
	 * @return 様式フラグ：4 リース、延払、立替払使用不可
	 */
	public String getYouSikiAllFlag() {
		return youSikiAllFlag;
	}

	/**
	 * @param youSikiAllFlag 様式フラグ：4 リース、延払、立替払使用不可
	 */
	public void setYouSikiAllFlag(String youSikiAllFlag) {
		this.youSikiAllFlag = youSikiAllFlag;
	}

	/**
	 * @return the indyoshikikd
	 */
	public String getIndyoshikikd() {
		return indyoshikikd;
	}

	/**
	 * @param indyoshikikd the indyoshikikd to set
	 */
	public void setIndyoshikikd(String indyoshikikd) {
		this.indyoshikikd = indyoshikikd;
	}
}
