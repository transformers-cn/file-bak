package jp.co.gesc.second.web.form;
import jp.co.gesc.base.web.form.BaseActionForm;
import jp.co.gesc.second.valueobject.SendPasswordResetVO;
/**
*
* File Name: SendPasswordResetForm.java (パスワード再設定依頼作成画面)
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

public class SendPasswordResetForm extends BaseActionForm {
	
	/** メール */
	private String  reseMail;
	
	/** ユーザＩＤ */
	private String  reseUser;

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
