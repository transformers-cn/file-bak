package jp.co.gesc.second.api.model;

/**
*
* File Name: OnedayPassword.java (ワンデイパスワードモーデル)
*
* Created: 2018/11/01
* Original Author: WangYaoguo
*
*-----------------------------------------------------------
*　Version    When            Who            Why
*-----------------------------------------------------------
*    1.0     2018/11/01     WangYaoguo      新規作成
**/
public class OnedayPassword {
    private String userId;            // ユーザＩＤ
    private String loginDate;         // 登録日付
	private String loginTime;         // 登録時間
    private int loginErrCount;        // 入力間違え回数
    private String validationCd;      // コード
    private String loginSuccessFlg;   //　登録済フラグ
    
    public String getLoginTime() {
		return loginTime;
	}
	public void setLoginTime(String loginTime) {
		this.loginTime = loginTime;
	}
    
	public String getLoginSuccessFlg() {
		return loginSuccessFlg;
	}

	public void setLoginSuccessFlg(String loginSuccessFlg) {
		this.loginSuccessFlg = loginSuccessFlg;
	}

	public String getValidationCd() {
		return validationCd;
	}

	public void setValidationCd(String validationCd) {
		this.validationCd = validationCd;
	}

	public String getUserId() {
		return userId;
	}
	
	public void setUserId(String userId) {
		this.userId = userId;
	}
	
	public String getLoginDate() {
		return loginDate;
	}
	
	public void setLoginDate(String loginDate) {
		this.loginDate = loginDate;
	}
	
	public int getLoginErrCount() {
		return loginErrCount;
	}
	
	public void setLoginErrCount(int loginErrCount) {
		this.loginErrCount = loginErrCount;
	}
}
