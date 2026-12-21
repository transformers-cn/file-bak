package jp.co.gesc.second.valueobject;
import java.io.Serializable;

/**
* Classification: GE Confidential
* File Name: A014VO.java (担当者照会VO)
*　　　　 
* Created: 2008/7/8
* Original Author: Sun Yao(DHC)
*
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:45:37 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/8		Sun Yao		新規作成
**/
public class A014VO implements Serializable {
	
	//ストアユーザマスタのユーザＩＤ
	private String ankuserId;
	
	//ストアユーザマスタのパスワード
	private String ankuserPwd;
	
	//ストアユーザマスタのユーザ名
	private String knjuserName;
	
	//ストアユーザマスタのストアレコード区分
	private String ankstoreFlag;
	
	//ストアユーザマスタのメールアドレス
	private String ankEmail;
	
	//ストアユーザマスタのメールアドレス:予備1
	private String ankEmailExtrA;
	
	//ストアユーザマスタのメールアドレス:予備2
	private String ankEmailExtrB;
	
	//ストアユーザマスタのログインＯＫ
	private String ankStatus;
	
	//ストアユーザマスタのSECONDサービス開始フラグ
	private String ankStatusSecondStarted;
	
	//ストアユーザマスタの取引停止フラグ
	private String ankStatusTradeStopped;
	
	//ストアユーザマスタの担当者一括メンテナンス
	private String ankCanUseInchargeModify;
	
	//ストアユーザマスタの支払予定実績照会
	private String ankCanUsePaymentPlan;
	
	//ストアユーザマスタの更新日付
	private String ankIastUpdated;
	
	//ストアユーザマスタの契約内容一覧照会
	private String ankCanUseShiharaisyo;
	
	//ストアユーザマスタの申込内容一覧照会
	private String ankCanUseMousikomisy;
	
	//ストアユーザマスタの子取扱店照会
	private String ankCanUseToriadukai;
	
	//ストアユーザマスタのＷＥＢ申込利用
	private String ankCanUseWebmousikom;
	
	//ストアユーザマスタの同意年月日
	private String ankDouiDate;
	
	//ストアユーザマスタのパスワード設定日付
	private String ankPwdSetDate;	
	
	//検索条件のユーザＩＤ
	private String  userId;
	
	//	ユーザＩＤ(3桁)
	private String userIdText;
	
   //初期化キー
	private String ankInitPwdKey;
	
	//PWD初期化フラグ
	private String ankUserPwdInitFlg;
	
	//ユーザ部門名
	private String ankUserDeptName;

	//電話
	private String ankUserTel;
	
	public String getAnkLogDate() {
		return ankLogDate;
	}

	public void setAnkLogDate(String ankLogDate) {
		this.ankLogDate = ankLogDate;
	}
	//ログイン日付
	private String ankLogDate;
	
	public String getAnkUserTel() {
		return ankUserTel;
	}

	public void setAnkUserTel(String ankUserTel) {
		this.ankUserTel = ankUserTel;
	}
	//事業所名
	private String knjjiGyosyonamn;
	//ストア名
	private String knjStrNamN;
	
	private String ankStrcd;
	
	private String ankAcars;
	
	private String ankpwdfailedcnt;
	
	// 20170303 Add by ShanYi for S+アカウント一覧EXCELの作成 start
	/** 検索条件の本店コード */
	private String hontenCd;
	// 20170303 Add by ShanYi for S+アカウント一覧EXCELの作成 end
		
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

	public String getAnkUserPwdInitFlg() {
		return ankUserPwdInitFlg;
	}

	public void setAnkUserPwdInitFlg(String ankUserPwdInitFlg) {
		this.ankUserPwdInitFlg = ankUserPwdInitFlg;
	}
	private String ankAdminFlg;
	public String getAnkAdminFlg() {
		return ankAdminFlg;
	}

	public void setAnkAdminFlg(String ankAdminFlg) {
		this.ankAdminFlg = ankAdminFlg;
	}
	public String getAnkInitPwdKey() {
		return ankInitPwdKey;
	}
	public void setAnkInitPwdKey(String ankInitPwdKey) {
		this.ankInitPwdKey = ankInitPwdKey;
	}
	private String ankUserMailSendFlg;
	public String getAnkUserMailSendFlg() {
		return ankUserMailSendFlg;
	}
	public void setAnkUserMailSendFlg(String ankUserMailSendFlg) {
		this.ankUserMailSendFlg = ankUserMailSendFlg;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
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
	public String getAnkIastUpdated() {
		return ankIastUpdated;
	}
	public void setAnkIastUpdated(String ankIastUpdated) {
		this.ankIastUpdated = ankIastUpdated;
	}
	public String getAnkStrcd() {
		return ankStrcd;
	}

	public void setAnkStrcd(String ankStrcd) {
		this.ankStrcd = ankStrcd;
	}

	public String getAnkAcars() {
		return ankAcars;
	}

	public void setAnkAcars(String ankAcars) {
		this.ankAcars = ankAcars;
	}

	public String getAnkpwdfailedcnt() {
		return ankpwdfailedcnt;
	}

	public void setAnkpwdfailedcnt(String ankpwdfailedcnt) {
		this.ankpwdfailedcnt = ankpwdfailedcnt;
	}

	public String getAnkPwdSetDate() {
		return ankPwdSetDate;
	}
	public void setAnkPwdSetDate(String ankPwdSetDate) {
		this.ankPwdSetDate = ankPwdSetDate;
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
	public String getAnkStatusTradeStopped() {
		return ankStatusTradeStopped;
	}
	public void setAnkStatusTradeStopped(String ankStatusTradeStopped) {
		this.ankStatusTradeStopped = ankStatusTradeStopped;
	}
	public String getAnkstoreFlag() {
		return ankstoreFlag;
	}
	public void setAnkstoreFlag(String ankstoreFlag) {
		this.ankstoreFlag = ankstoreFlag;
	}
	public String getAnkuserId() {
		return ankuserId;
	}
	public void setAnkuserId(String ankuserId) {
		this.ankuserId = ankuserId;
	}
	public String getAnkuserPwd() {
		return ankuserPwd;
	}
	public void setAnkuserPwd(String ankuserPwd) {
		this.ankuserPwd = ankuserPwd;
	}
	public String getKnjuserName() {
		return knjuserName;
	}
	public void setKnjuserName(String knjuserName) {
		this.knjuserName = knjuserName;
	}
	public String getUserIdText() {
		return userIdText;
	}
	public void setUserIdText(String userIdText) {
		this.userIdText = userIdText;
	}

	// 20170303 Add by ShanYi for S+アカウント一覧EXCELの作成 start
	public String getHontenCd() {
		return hontenCd;
	}

	public void setHontenCd(String hontenCd) {
		this.hontenCd = hontenCd;
	}
	// 20170303 Add by ShanYi for S+アカウント一覧EXCELの作成 end
}