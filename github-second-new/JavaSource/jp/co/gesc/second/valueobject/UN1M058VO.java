package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
*
* File Name: UN1M058VO.java
*　　　　 
* Created: 2016/08/29
* Original Author: YinDedong
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/08/29		   YinDedong	FX注文書対応新規作成
**/
public class UN1M058VO implements Serializable {

	private static final long serialVersionUID = 1L;

	private String ankStoreKbn;// ストア区分
	private String ankIpAddress;// IPアドレス

	/**
	 * @return the ankStoreKbn
	 */
	public String getAnkStoreKbn() {
		return ankStoreKbn;
	}

	/**
	 * @param ankStoreKbn the ankStoreKbn to set
	 */
	public void setAnkStoreKbn(String ankStoreKbn) {
		this.ankStoreKbn = ankStoreKbn;
	}

	/**
	 * @return the ankIpAddress
	 */
	public String getAnkIpAddress() {
		return ankIpAddress;
	}

	/**
	 * @param ankIpAddress the ankIpAddress to set
	 */
	public void setAnkIpAddress(String ankIpAddress) {
		this.ankIpAddress = ankIpAddress;
	}

}