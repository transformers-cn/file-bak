package jp.co.gesc.second.valueobject;
import java.io.Serializable;

/**
* Classification: GE Confidential
* File Name: A018VO.java (SECOND PLUSユーザ アカウント削除VOン)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2017/02/13		  ShanYi		新規作成
**/
public class A018VO implements Serializable {
	
	/** ストアCD */
	private String storeCd;

	/** ユーザＩＤ */
	private String ankUserId;
	
	/** アカウント名 */
	private String knjuserName;
	
	/** メールアドレス */
	private String ankEmail;
	
	/** メールアドレス:予備1 */
	private String ankEmailExtrA;
	
	/** 管理者権限 */
	private String ankAdminFlg;
	
	/** パスワード初期化フラグ */
	private String ankUserPwdInitFlg;

	/** パスワード入力失敗回数 */
	private String ankPwdFailedCnt;
	
	/** パスワード設定日付 */
	private String ankPwdSetDate;
	
	/** ＷＥＢ申込利用 */
	private String ankCanUseWebmousikom;
		
	/** 申込内容一覧照会 */
	private String ankCanUseMousikomisy;
		
	/** 契約照会 */
	private String ankCanUseShiharaisyo;
		
	/** 支払予定実績照会 */
	private String ankCanUsePaymentPlan;

	/** 子取扱店参照フラグ */
	private String ankCanUseToriadukai;
	
	/** パスワードロックFLAG */
	private String pwdLockedFlg;
	
	/** ＳＥＣＯＮＤ利用区分 */
	private String ankSecondRkbn;
	
	/** 本店/支店 */
	private String isHontenFlg;
	
	/** 事業所名 */
	private String knjjiGyosyonamn;

	
	public String getStoreCd() {
		return storeCd;
	}

	public void setStoreCd(String storeCd) {
		this.storeCd = storeCd;
	}

	public String getAnkUserId() {
		return ankUserId;
	}

	public void setAnkUserId(String ankUserId) {
		this.ankUserId = ankUserId;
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

	public String getAnkEmailExtrA() {
		return ankEmailExtrA;
	}

	public void setAnkEmailExtrA(String ankEmailExtrA) {
		this.ankEmailExtrA = ankEmailExtrA;
	}

	public String getAnkAdminFlg() {
		return ankAdminFlg;
	}

	public void setAnkAdminFlg(String ankAdminFlg) {
		this.ankAdminFlg = ankAdminFlg;
	}

	public String getAnkUserPwdInitFlg() {
		return ankUserPwdInitFlg;
	}

	public void setAnkUserPwdInitFlg(String ankUserPwdInitFlg) {
		this.ankUserPwdInitFlg = ankUserPwdInitFlg;
	}

	public String getAnkPwdFailedCnt() {
		return ankPwdFailedCnt;
	}

	public void setAnkPwdFailedCnt(String ankPwdFailedCnt) {
		this.ankPwdFailedCnt = ankPwdFailedCnt;
	}

	public String getAnkPwdSetDate() {
		return ankPwdSetDate;
	}

	public void setAnkPwdSetDate(String ankPwdSetDate) {
		this.ankPwdSetDate = ankPwdSetDate;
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

	public String getPwdLockedFlg() {
		return pwdLockedFlg;
	}

	public void setPwdLockedFlg(String pwdLockedFlg) {
		this.pwdLockedFlg = pwdLockedFlg;
	}

	public String getAnkSecondRkbn() {
		return ankSecondRkbn;
	}

	public void setAnkSecondRkbn(String ankSecondRkbn) {
		this.ankSecondRkbn = ankSecondRkbn;
	}

	public String getIsHontenFlg() {
		return isHontenFlg;
	}

	public void setIsHontenFlg(String isHontenFlg) {
		this.isHontenFlg = isHontenFlg;
	}

	public String getKnjjiGyosyonamn() {
		return knjjiGyosyonamn;
	}

	public void setKnjjiGyosyonamn(String knjjiGyosyonamn) {
		this.knjjiGyosyonamn = knjjiGyosyonamn;
	}
}