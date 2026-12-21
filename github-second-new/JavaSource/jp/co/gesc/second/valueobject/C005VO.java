package jp.co.gesc.second.valueobject;
/**
*
* File Name: C005VO.java (アカウント情報確認画面用)
* 
* -----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2018/05/25		  ShanYi		新規作成（社内SECONDへSAMの項目表示の件）
*
************************************************************/
public class C005VO {
	
	/** 本社コード */
	private String ankHontencd;
	
	/** ユーザＩＤ */
	private String ankUserId;
	
	/** アカウント名 */
	private String knjUserName;
	
	/** メールアドレス*/
	private String ankEmail;
	
	/** ストアコード*/ 
	private String ankStrCd;
	
	/** ストア名 */
	private String knjStrnamN;
	
	/** メール種類*/
	private String ankEmailType;
	
	/** メール送信フラグ*/
	private String ankUserMailSendFlg;
	
	/** DLメール送信フラグ*/
	private String ankDLMailSendFlg;
	
	/** セコプラ・最終ログイン日付*/
	private String seondLoginDate;
	
	/** スマセコ・最終ログイン日付*/
	private String smartLoginDate;
	
	/** パスワード設定日*/
	private String ankPwdSetDate;
	
	/** パスワード期限切日*/
	private String pwdExpiryDate;
	
	/** ログイン失敗回数*/
	private String ankPwdFailedCnt;
	
	/** セコプラ区分　アカウント代行登録*/
	private String ankAcars;
	
	/** スマセコ区分*/
	private String ankSmartSecondKbn;
	
	/** 窓口担当者*/
	private String ankAdminFlg;
	
	/** 審査申込*/
	private String ankCanUseWebmousikom;
	
	/** 申込照会 */
	private String ankCanUseMousikomisy;
	
	/** 契約照会*/
	private String ankCanUseShiharaisyo;
	
	/** 入金照会*/
	private String ankCanUsePaymentPlan;
	
	/** 子取扱店照会*/
	private String ankCanUseToriadukai;
	
	/** スマセコ最終ログイン日付を取得のURL */
	private String smartSecondLoginLogUrl;
	
	/** add by ld 2019.08.01  社内SECONDのアカウント情報画面の修正 Start*/
	/** webスマセコ区分 */
	private String ankWebSmartSecondKbn;
	
	public String getAnkWebSmartSecondKbn() {
		return ankWebSmartSecondKbn;
	}

	public void setAnkWebSmartSecondKbn(String ankWebSmartSecondKbn) {
		this.ankWebSmartSecondKbn = ankWebSmartSecondKbn;
	}
	/** add by ld 2019.08.01  社内SECONDのアカウント情報画面の修正 End*/
	
	public String getAnkHontencd() {
		return ankHontencd;
	}

	public void setAnkHontencd(String ankHontencd) {
		this.ankHontencd = ankHontencd;
	}

	public String getAnkUserId() {
		return ankUserId;
	}

	public void setAnkUserId(String ankUserId) {
		this.ankUserId = ankUserId;
	}

	public String getKnjUserName() {
		return knjUserName;
	}

	public void setKnjUserName(String knjUserName) {
		this.knjUserName = knjUserName;
	}

	public String getAnkEmail() {
		return ankEmail;
	}

	public void setAnkEmail(String ankEmail) {
		this.ankEmail = ankEmail;
	}

	public String getAnkStrCd() {
		return ankStrCd;
	}

	public void setAnkStrCd(String ankStrCd) {
		this.ankStrCd = ankStrCd;
	}

	public String getKnjStrnamN() {
		return knjStrnamN;
	}

	public void setKnjStrnamN(String knjStrnamN) {
		this.knjStrnamN = knjStrnamN;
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

	public String getSeondLoginDate() {
		return seondLoginDate;
	}

	public void setSeondLoginDate(String seondLoginDate) {
		this.seondLoginDate = seondLoginDate;
	}

	public String getSmartLoginDate() {
		return smartLoginDate;
	}

	public void setSmartLoginDate(String smartLoginDate) {
		this.smartLoginDate = smartLoginDate;
	}

	public String getAnkPwdSetDate() {
		return ankPwdSetDate;
	}

	public void setAnkPwdSetDate(String ankPwdSetDate) {
		this.ankPwdSetDate = ankPwdSetDate;
	}

	public String getPwdExpiryDate() {
		return pwdExpiryDate;
	}

	public void setPwdExpiryDate(String pwdExpiryDate) {
		this.pwdExpiryDate = pwdExpiryDate;
	}

	public String getAnkPwdFailedCnt() {
		return ankPwdFailedCnt;
	}

	public void setAnkPwdFailedCnt(String ankPwdFailedCnt) {
		this.ankPwdFailedCnt = ankPwdFailedCnt;
	}

	public String getAnkAcars() {
		return ankAcars;
	}

	public void setAnkAcars(String ankAcars) {
		this.ankAcars = ankAcars;
	}

	public String getAnkSmartSecondKbn() {
		return ankSmartSecondKbn;
	}

	public void setAnkSmartSecondKbn(String ankSmartSecondKbn) {
		this.ankSmartSecondKbn = ankSmartSecondKbn;
	}

	public String getAnkAdminFlg() {
		return ankAdminFlg;
	}

	public void setAnkAdminFlg(String ankAdminFlg) {
		this.ankAdminFlg = ankAdminFlg;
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

	public String getSmartSecondLoginLogUrl() {
		return smartSecondLoginLogUrl;
	}

	public void setSmartSecondLoginLogUrl(String smartSecondLoginLogUrl) {
		this.smartSecondLoginLogUrl = smartSecondLoginLogUrl;
	}
	
}
