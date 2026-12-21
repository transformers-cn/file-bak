//Classification: GE Confidential
package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
*
* File Name: UN1M052VO01.java (アクセス履歴作成＆特別キャンペーンのご案内画面VO)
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
public class UN1M052VO01 implements Serializable {

	private static final long serialVersionUID = 1L;
	
	/** アクセスURL */
	private String accessUrl   = "";
	/** アクセスパラメータ１ */
	private String accessPra1   = "";
	/** アクセスパラメータ２ */
	private String accessPra2   = "";
	/** IPアドレス */
	private String clientIPAddress = "";
	/** ブラウザ */
	private String clientBrowser = "";

	public String getAccessUrl() {
		return accessUrl;
	}
	public void setAccessUrl(String accessUrl) {
		this.accessUrl = accessUrl;
	}
	public String getAccessPra1() {
		return accessPra1;
	}
	public void setAccessPra1(String accessPra1) {
		this.accessPra1 = accessPra1;
	}
	public String getAccessPra2() {
		return accessPra2;
	}
	public void setAccessPra2(String accessPra2) {
		this.accessPra2 = accessPra2;
	}
	public String getClientIPAddress() {
		return clientIPAddress;
	}
	public void setClientIPAddress(String clientIPAddress) {
		this.clientIPAddress = clientIPAddress;
	}
	public String getClientBrowser() {
		return clientBrowser;
	}
	public void setClientBrowser(String clientBrowser) {
		this.clientBrowser = clientBrowser;
	}
	
}