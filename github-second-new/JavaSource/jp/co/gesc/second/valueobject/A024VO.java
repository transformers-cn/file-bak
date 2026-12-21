package jp.co.gesc.second.valueobject;
import java.io.Serializable;

/**
* Classification: GE Confidential
* File Name: A024VO.java (メールアドレス変更VO)
*　　　　 
* Created: 2008/7/18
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
*	1.0		2008/7/18		Sun Yao		新規作成
**/
public class A024VO implements Serializable {
	
	//ストアユーザマスタのユーザＩＤ
	private String ankuserId;
	
	//ストアユーザマスタのユーザ名
	private String knjuserName;
	
	//ストアユーザマスタのメールアドレス
	private String ankEmail;
	
	//検索条件のユーザＩＤ
	private String userId;
	
	//メールアドレス1
	private String mailAdd;
	
	//メールアドレス1再入力
	private String mailAddR;
	
	//メールアドレス2
	private String mailExtra;

	//メールアドレス2再入力
	private String mailExtraR;

	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getAnkEmail() {
		return ankEmail;
	}
	public void setAnkEmail(String ankEmail) {
		this.ankEmail = ankEmail;
	}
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
	public String getMailAdd() {
		return mailAdd;
	}
	public void setMailAdd(String mailAdd) {
		this.mailAdd = mailAdd;
	}
	public String getMailAddR() {
		return mailAddR;
	}
	public void setMailAddR(String mailAddR) {
		this.mailAddR = mailAddR;
	}
	public String getMailExtra() {
		return mailExtra;
	}
	public void setMailExtra(String mailExtra) {
		this.mailExtra = mailExtra;
	}
	public String getMailExtraR() {
		return mailExtraR;
	}
	public void setMailExtraR(String mailExtraR) {
		this.mailExtraR = mailExtraR;
	}
}