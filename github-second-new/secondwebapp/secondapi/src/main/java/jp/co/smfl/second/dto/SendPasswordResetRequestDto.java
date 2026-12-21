package jp.co.smfl.second.dto;

import java.io.Serializable;

public class SendPasswordResetRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;
	
	/** メール */
	private String ankeMail;

	/** ユーザＩＤ */
	private String ankUserid;

	/** パスワード再設定依頼メール送信日時 */
	private String sendEmailtime;

	/** パスワード */
	private String ankUserPwd;

	private String ankAcars;

	// アカウントＩＤ
	private String ankAccountId;/** メール */
	private String reseMail;

	/** ユーザＩＤ */
	private String reseUser;

	public String getReseMail() {
		return reseMail;
	}

	public void setReseMail(String reseMail) {
		this.reseMail = reseMail;
	}

	public String getReseUser() {
		return reseUser;
	}

	public void setReseUser(String reseUser) {
		this.reseUser = reseUser;
	}

	public String getAnkeMail() {
		return ankeMail;
	}

	public void setAnkeMail(String ankeMail) {
		this.ankeMail = ankeMail;
	}

	public String getAnkUserid() {
		return ankUserid;
	}

	public void setAnkUserid(String ankUserid) {
		this.ankUserid = ankUserid;
	}

	public String getSendEmailtime() {
		return sendEmailtime;
	}

	public void setSendEmailtime(String sendEmailtime) {
		this.sendEmailtime = sendEmailtime;
	}

	public String getAnkUserPwd() {
		return ankUserPwd;
	}

	public void setAnkUserPwd(String ankUserPwd) {
		this.ankUserPwd = ankUserPwd;
	}

	public String getAnkAcars() {
		return ankAcars;
	}

	public void setAnkAcars(String ankAcars) {
		this.ankAcars = ankAcars;
	}

	/**
	 * @return the ankAccountId
	 */
	public String getAnkAccountId() {
		return ankAccountId;
	}

	/**
	 * @param ankAccountId the ankAccountId to set
	 */
	public void setAnkAccountId(String ankAccountId) {
		this.ankAccountId = ankAccountId;
	}

}
