package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
*
* File Name: UN1M054.java (料率特別対応email取得)
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2015/12/24		   ShanYi		新規作成
**/
public class UN1M054VO implements Serializable {
	
	/** ISR担当者のメールアドレス  */
	private String isrMail;
	
	/** 売上担当者のメールアドレス  */
	private String saleMail;
	
	/** Marketing連絡先メールアドレス  */
	private String mailAddress;

	/** メール区分  */
	private String mailType;

	public String getIsrMail() {
		return isrMail;
	}

	public void setIsrMail(String isrMail) {
		this.isrMail = isrMail;
	}

	public String getSaleMail() {
		return saleMail;
	}

	public void setSaleMail(String saleMail) {
		this.saleMail = saleMail;
	}

	public String getMailAddress() {
		return mailAddress;
	}

	public void setMailAddress(String mailAddress) {
		this.mailAddress = mailAddress;
	}

	public String getMailType() {
		return mailType;
	}

	public void setMailType(String mailType) {
		this.mailType = mailType;
	}
	
}