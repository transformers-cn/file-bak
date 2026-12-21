package jp.co.gesc.second.valueobject;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class APIToken implements Serializable {

	private static final long serialVersionUID = 1L;

	/** ユーザー名 */
	private String userName;

	/** APIトークン */
	private String accessToken;

	/** 更新用トークン */
	private String refreshToken;

	/** 有効期間 */
	private Date expireTime;

	/** 状態 */
	private String status;

	/** エラーメッセージ */
	private String errorMessage;

	/** 担当者コード */
	private String contactCD;
	
	/** SSO ID */
	private String ssO;
	
	/** 担当者名*/
	private String contact;
	
	/** CSV抽出特権*/
	private String ankkk01;

	private Map<String, String> variables;

	public APIToken() {
	}

	public static final APIToken createErrorToken(String errorMessage) {
		APIToken apiToken = new APIToken();
		apiToken.setStatus("error");;
		apiToken.setErrorMessage(errorMessage);
		return apiToken;
	}

	public String getRefreshToken() {
		return refreshToken;
	}

	public String getStatus() {
		return this.status;
	}

	public String getAccessToken() {
		return accessToken;
	}

	public Map<String, String> getVariables() {
		return this.variables;
	}

	public void setVariable(String key, String value) {
		this.variables.put(key, value);
	}

	public Date getExpireTime() {
		return expireTime;
	}

	public void setExpireTime(Date expireTime) {
		this.expireTime = expireTime;
	}

	public void setAccessToken(String accessToken) {
		this.accessToken = accessToken;
	}

	public void setRefreshToken(String refreshToken) {
		this.refreshToken = refreshToken;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public String getContactCD() {
		return contactCD;
	}

	public void setContactCD(String contactCD) {
		this.contactCD = contactCD;
	}

	public String getSsO() {
		return ssO;
	}

	public void setSsO(String ssO) {
		this.ssO = ssO;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public String getAnkkk01() {
		return ankkk01;
	}

	public void setAnkkk01(String ankkk01) {
		this.ankkk01 = ankkk01;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public void setVariables(Map<String, String> variables) {
		this.variables = variables;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}
	
}
