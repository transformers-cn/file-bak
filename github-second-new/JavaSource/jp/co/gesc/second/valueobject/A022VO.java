package jp.co.gesc.second.valueobject;
import java.io.Serializable;

/**
* File Name: A022VO.java (部署変更VO)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2017/01/17	      ShanYi		新規作成
**/
public class A022VO implements Serializable {

	/** ユーザＩＤ */
	private String ankUserId;
	/** 新しいユーザＩＤ */
	private String newUserId;
	/** パスワード */
	private String ankUserPwd;
	/** パスワードAESCODE */
	private String ankUserAESPwd;
	/** ストアコード */
	private String ankStrcd;
	/** 部署名 */
	private String busyoNm;
	/** メールアドレス */
	private String ankEmail;
	/** 事業所名漢字 */
	private String knjjiGyosyonamn;
	
	public String getAnkUserId() {
		return ankUserId;
	}
	public void setAnkUserId(String ankUserId) {
		this.ankUserId = ankUserId;
	}
	public String getNewUserId() {
		return newUserId;
	}
	public void setNewUserId(String newUserId) {
		this.newUserId = newUserId;
	}
	public String getAnkUserPwd() {
		return ankUserPwd;
	}
	public void setAnkUserPwd(String ankUserPwd) {
		this.ankUserPwd = ankUserPwd;
	}
	public String getAnkUserAESPwd() {
		return ankUserAESPwd;
	}
	public void setAnkUserAESPwd(String ankUserAESPwd) {
		this.ankUserAESPwd = ankUserAESPwd;
	}
	public String getAnkStrcd() {
		return ankStrcd;
	}
	public void setAnkStrcd(String ankStrcd) {
		this.ankStrcd = ankStrcd;
	}
	public String getBusyoNm() {
		return busyoNm;
	}
	public void setBusyoNm(String busyoNm) {
		this.busyoNm = busyoNm;
	}
	public String getAnkEmail() {
		return ankEmail;
	}
	public void setAnkEmail(String ankEmail) {
		this.ankEmail = ankEmail;
	}
	public String getKnjjiGyosyonamn() {
		return knjjiGyosyonamn;
	}
	public void setKnjjiGyosyonamn(String knjjiGyosyonamn) {
		this.knjjiGyosyonamn = knjjiGyosyonamn;
	}
}