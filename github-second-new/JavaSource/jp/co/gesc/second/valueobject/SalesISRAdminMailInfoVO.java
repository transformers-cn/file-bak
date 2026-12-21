package jp.co.gesc.second.valueobject;

import java.io.Serializable;

import jp.co.gesc.base.util.StringUtil;

/**
*
* File Name: SalesISRAdminMailInfoVO.java (ログイン)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/4/2		JiangMingQiang		新規作成
**/
public class SalesISRAdminMailInfoVO implements Serializable {
	
	// ストアコード
	private String ankstrcd;
	
	// salesのPCメールアドレス
	private String salesPcMailAddr;
	
	// salesのPhoneメールアドレス
	private String salesPhoneMailAddr;
	
	// ISRのPCメールアドレス
	private String isrPcMailAddr;
	
	// ISRのPhoneメールアドレス
	private String isrPhoneMailAddr;

	public String getAnkstrcd() {
		return ankstrcd;
	}

	public String getIsrPcMailAddr() {
		return isrPcMailAddr;
	}

	public void setIsrPcMailAddr(String isrPcMailAddr) {
		this.isrPcMailAddr = isrPcMailAddr;
	}

	public String getIsrPhoneMailAddr() {
		return isrPhoneMailAddr;
	}

	public void setIsrPhoneMailAddr(String isrPhoneMailAddr) {
		this.isrPhoneMailAddr = isrPhoneMailAddr;
	}

	public String getSalesPcMailAddr() {
		return salesPcMailAddr;
	}

	public void setSalesPcMailAddr(String salesPcMailAddr) {
		this.salesPcMailAddr = salesPcMailAddr;
	}

	public String getSalesPhoneMailAddr() {
		return salesPhoneMailAddr;
	}

	public void setSalesPhoneMailAddr(String salesPhoneMailAddr) {
		this.salesPhoneMailAddr = salesPhoneMailAddr;
	}

	public void setAnkstrcd(String ankstrcd) {
		this.ankstrcd = ankstrcd;
	}

}
