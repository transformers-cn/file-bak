package jp.co.gesc.second.valueobject;
import java.io.Serializable;

/**
*
* File Name: GetSearchUserInfoVO.java (ユーザーデータを取得)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/03/12		Meng Dehe		新規作成
*	2.0		2018/05/25		ShanYi			案内メール統合
**/
public class GetSearchUserInfoVO implements Serializable {
	
	//ストアユーザマスタのユーザＩＤ
	private String ankuserId;
		
	//ストアユーザマスタのユーザ名
	private String knjuserName;
		
	//ストアユーザマスタのメールアドレス
	private String ankEmail;
	
	/**	審査申込 */
	private String ankCanUseWebmousikom;
	
	/**	申込照会 */
	private String ankCanUseMousikomisy;
	
	/**	契約照会 */
	private String ankCanUseShiharaisyo;
	
	/**	入金照会 */
	private String ankCanUsePaymentPlan;
	
	/**	子取扱店照会 */
	private String ankCanUseToriadukai;
	
	/**	窓口担当者 */
	private String ankAdminFlg;
	
	/**	メール種類 */
	private String ankEmailType;
	
	/**	secondメール送信日時 */
	private String ankUserMailSendFlg;
	
	/**	smartSecond DLメール送信日時 */
	private String ankDLMailSendFlg;
	
	/**	パスワード初期化フラグ */
	private String ankUserPwdInitFlg;
	
	/**	パスワード設定日 */
	private String ankPwdSetDate;
	
	/**	パスワード入力失敗回数 */
	private String ankpwdfailedcnt;
	
	/**	セコプラ・最終ログイン日付 */
	private String ankLogDate;
	
	/**	スマセコ・最終ログイン日付 */
    public String ankSMLogDate;
	
	/**	ストアコード */
	private String ankStrcd;
	
	/**	ストア名（漢字） or ストア名（カナ） */
	private String knjStrNamN;
	
	/**	事業所名 */
	private String knjjiGyosyonamn;
	
	/**	ユーザ部門名 */
	private String ankUserDeptName;
	
	/**	電話 */
	private String ankUserTel;
	
	/**	セコプラ区分　アカウント代行登録 */
	private String ankAcars;
	
	/**	初期化キー */
	private String ankInitPwdKey;
	
	/**	スマセコ区分 */
	private String ankSmartSecondKbn;
	
	/** スマセコ最終ログイン日付を取得のURL */
	private String smartSecondLoginLogUrl;
	// 20181019 add by Wangwm for SMART SECOND大和冷機 Start
	/** Second Plus利用区分*/
	private String ankSecondPlusKbn;
	
	public String getAnkSecondPlusKbn() {
		return ankSecondPlusKbn;
	}

	public void setAnkSecondPlusKbn(String ankSecondPlusKbn) {
		this.ankSecondPlusKbn = ankSecondPlusKbn;
	}

	/** 携帯電番号 */
	private String ankUserKTTel;
	
	public String getAnkUserKTTel() {
		return ankUserKTTel;
	}

	public void setAnkUserKTTel(String ankUserKTTel) {
		this.ankUserKTTel = ankUserKTTel;
	}
	// 20181019 add by Wangwm for SMART SECOND大和冷機 End
	// add by wangwm 2018.12.24 Web Smart Second対応 Start
	/** Web Smart Second利用区分 */
	private String ankWebSmartSecondKbn;
	/** WEBスマセコメール送信フラグ */
	private String ankWebMailSendFlg;
	
	public String getAnkWebMailSendFlg() {
		return ankWebMailSendFlg;
	}

	public void setAnkWebMailSendFlg(String ankWebMailSendFlg) {
		this.ankWebMailSendFlg = ankWebMailSendFlg;
	}

	public String getAnkWebSmartSecondKbn() {
		return ankWebSmartSecondKbn;
	}

	public void setAnkWebSmartSecondKbn(String ankWebSmartSecondKbn) {
		this.ankWebSmartSecondKbn = ankWebSmartSecondKbn;
	}
	// add by wangwm 2018.12.24 Web Smart Second対応 End
	public String getAnkuserId() {
		return ankuserId;
	}

	public void setAnkuserId(String ankuserId) {
		this.ankuserId = ankuserId;
	}

	public String getKnjuserName() {
		return knjuserName;
	}

	public void setKnjuserName(String knjuserName) {
		this.knjuserName = knjuserName;
	}

	public String getAnkEmail() {
		return ankEmail;
	}

	public void setAnkEmail(String ankEmail) {
		this.ankEmail = ankEmail;
	}

	public String getAnkCanUseWebmousikom() {
		return ankCanUseWebmousikom;
	}

	public void setAnkCanUseWebmousikom(String ankCanUseWebmousikom) {
		this.ankCanUseWebmousikom = ankCanUseWebmousikom;
	}

	public String getAnkCanUseMousikomisy() {
		return ankCanUseMousikomisy;
	}

	public void setAnkCanUseMousikomisy(String ankCanUseMousikomisy) {
		this.ankCanUseMousikomisy = ankCanUseMousikomisy;
	}

	public String getAnkCanUseShiharaisyo() {
		return ankCanUseShiharaisyo;
	}

	public void setAnkCanUseShiharaisyo(String ankCanUseShiharaisyo) {
		this.ankCanUseShiharaisyo = ankCanUseShiharaisyo;
	}

	public String getAnkCanUsePaymentPlan() {
		return ankCanUsePaymentPlan;
	}

	public void setAnkCanUsePaymentPlan(String ankCanUsePaymentPlan) {
		this.ankCanUsePaymentPlan = ankCanUsePaymentPlan;
	}

	public String getAnkCanUseToriadukai() {
		return ankCanUseToriadukai;
	}

	public void setAnkCanUseToriadukai(String ankCanUseToriadukai) {
		this.ankCanUseToriadukai = ankCanUseToriadukai;
	}

	public String getAnkAdminFlg() {
		return ankAdminFlg;
	}

	public void setAnkAdminFlg(String ankAdminFlg) {
		this.ankAdminFlg = ankAdminFlg;
	}

	public String getAnkEmailType() {
		return ankEmailType;
	}

	public void setAnkEmailType(String ankEmailType) {
		this.ankEmailType = ankEmailType;
	}

	public String getAnkUserMailSendFlg() {
		return ankUserMailSendFlg;
	}

	public void setAnkUserMailSendFlg(String ankUserMailSendFlg) {
		this.ankUserMailSendFlg = ankUserMailSendFlg;
	}

	public String getAnkDLMailSendFlg() {
		return ankDLMailSendFlg;
	}

	public void setAnkDLMailSendFlg(String ankDLMailSendFlg) {
		this.ankDLMailSendFlg = ankDLMailSendFlg;
	}

	public String getAnkUserPwdInitFlg() {
		return ankUserPwdInitFlg;
	}

	public void setAnkUserPwdInitFlg(String ankUserPwdInitFlg) {
		this.ankUserPwdInitFlg = ankUserPwdInitFlg;
	}

	public String getAnkPwdSetDate() {
		return ankPwdSetDate;
	}

	public void setAnkPwdSetDate(String ankPwdSetDate) {
		this.ankPwdSetDate = ankPwdSetDate;
	}

	public String getAnkpwdfailedcnt() {
		return ankpwdfailedcnt;
	}

	public void setAnkpwdfailedcnt(String ankpwdfailedcnt) {
		this.ankpwdfailedcnt = ankpwdfailedcnt;
	}

	public String getAnkLogDate() {
		return ankLogDate;
	}

	public void setAnkLogDate(String ankLogDate) {
		this.ankLogDate = ankLogDate;
	}

	public String getAnkSMLogDate() {
		return ankSMLogDate;
	}

	public void setAnkSMLogDate(String ankSMLogDate) {
		this.ankSMLogDate = ankSMLogDate;
	}

	public String getAnkStrcd() {
		return ankStrcd;
	}

	public void setAnkStrcd(String ankStrcd) {
		this.ankStrcd = ankStrcd;
	}

	public String getKnjStrNamN() {
		return knjStrNamN;
	}

	public void setKnjStrNamN(String knjStrNamN) {
		this.knjStrNamN = knjStrNamN;
	}

	public String getKnjjiGyosyonamn() {
		return knjjiGyosyonamn;
	}

	public void setKnjjiGyosyonamn(String knjjiGyosyonamn) {
		this.knjjiGyosyonamn = knjjiGyosyonamn;
	}

	public String getAnkUserDeptName() {
		return ankUserDeptName;
	}

	public void setAnkUserDeptName(String ankUserDeptName) {
		this.ankUserDeptName = ankUserDeptName;
	}

	public String getAnkUserTel() {
		return ankUserTel;
	}

	public void setAnkUserTel(String ankUserTel) {
		this.ankUserTel = ankUserTel;
	}

	public String getAnkAcars() {
		return ankAcars;
	}

	public void setAnkAcars(String ankAcars) {
		this.ankAcars = ankAcars;
	}

	public String getAnkInitPwdKey() {
		return ankInitPwdKey;
	}

	public void setAnkInitPwdKey(String ankInitPwdKey) {
		this.ankInitPwdKey = ankInitPwdKey;
	}

	public String getAnkSmartSecondKbn() {
		return ankSmartSecondKbn;
	}

	public void setAnkSmartSecondKbn(String ankSmartSecondKbn) {
		this.ankSmartSecondKbn = ankSmartSecondKbn;
	}

	public String getSmartSecondLoginLogUrl() {
		return smartSecondLoginLogUrl;
	}

	public void setSmartSecondLoginLogUrl(String smartSecondLoginLogUrl) {
		this.smartSecondLoginLogUrl = smartSecondLoginLogUrl;
	}

	
}