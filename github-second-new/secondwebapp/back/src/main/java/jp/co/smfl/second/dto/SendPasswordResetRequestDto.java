package jp.co.smfl.second.dto;

import java.io.Serializable;

public class SendPasswordResetRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;
	
	/** メール */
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

}
