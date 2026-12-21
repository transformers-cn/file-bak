//Classification: GE Confidential
package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
*
* File Name: UN1M051VO01.java (開封履歴作成VO)
*　　　　 
* Created: 2015/11/02
* Original Author: taihui
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2015/11/02 22:42:29 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.0 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2015/11/02		   taihui		新規作成
**/
public class UN1M051VO01 implements Serializable {

	private static final long serialVersionUID = 1L;
	
	/** 開封URL */
	private String mailOpenURL = "";
	/** 開封パラメータ１ */
	private String mailOpenPra1 = "";
	/** 開封パラメータ２ */
	private String mailOpenPra2 = "";
	/** IPアドレス */
	private String clientIPAddress = "";

	public String getMailOpenURL() {
		return mailOpenURL;
	}
	public void setMailOpenURL(String mailOpenURL) {
		this.mailOpenURL = mailOpenURL;
	}
	public String getMailOpenPra1() {
		return mailOpenPra1;
	}
	public void setMailOpenPra1(String mailOpenPra1) {
		this.mailOpenPra1 = mailOpenPra1;
	}
	public String getMailOpenPra2() {
		return mailOpenPra2;
	}
	public void setMailOpenPra2(String mailOpenPra2) {
		this.mailOpenPra2 = mailOpenPra2;
	}
	public String getClientIPAddress() {
		return clientIPAddress;
	}
	public void setClientIPAddress(String clientIPAddress) {
		this.clientIPAddress = clientIPAddress;
	}
	
	
}