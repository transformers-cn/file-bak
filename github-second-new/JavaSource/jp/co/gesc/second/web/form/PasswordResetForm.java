package jp.co.gesc.second.web.form;
import jp.co.gesc.base.web.form.BaseActionForm;
/**
*
* File Name: PasswordResetForm.java (パスワード再設定画面)
*　　　　 
* Created: 2013/4/23
* Original Author: SunJiaYang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2013/04/23 07:45:19 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0			2013/4/23		SunJiaYang		新規作成
**/

public class PasswordResetForm extends BaseActionForm {
	
	/** 新しいパスワード */
	private String  ankUserpwd;
	
	/** 新しいパスワード（再入力） */
	private String  ankUserpwdR;
	
	/** ユーザID*/
	private String userId;
	
	public String getAnkUserpwdR() {
		return ankUserpwdR;
	}

	public void setAnkUserpwdR(String ankUserpwdR) {
		this.ankUserpwdR = ankUserpwdR;
	}

	public String getAnkUserpwd() {
		return ankUserpwd;
	}

	public void setAnkUserpwd(String ankUserpwd) {
		this.ankUserpwd = ankUserpwd;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}
	

	
}
