package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
*
* File Name: SendPasswordResetVO.java (パスワード再設定依頼作成画面)
*　　　　 
* Created: 2013/4/23
* Original Author: SunJiaYang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2013/4/23 22:50:26 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/4/23			SunJiaYang		新規作成
**/
public class SendPasswordResetVO implements Serializable {
	
	/** メール */
	private String  ankeMail;
	
	/** ユーザＩＤ */
	private String  ankUserid;
	
	/** パスワード再設定依頼メール送信日時*/
	private String sendEmailtime;
	
	// 20170411 Add by ShanYi for 従来SECOND初期パスワード送信対応 Start
	/**	パスワード */
	private String ankUserPwd;
	// 20170411 Add by ShanYi for 従来SECOND初期パスワード送信対応 End
	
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

	// 20170411 Add by ShanYi for 従来SECOND初期パスワード送信対応 Start
	public String getAnkUserPwd() {
		return ankUserPwd;
	}

	public void setAnkUserPwd(String ankUserPwd) {
		this.ankUserPwd = ankUserPwd;
	}
	// 20170411 Add by ShanYi for 従来SECOND初期パスワード送信対応 End
}
