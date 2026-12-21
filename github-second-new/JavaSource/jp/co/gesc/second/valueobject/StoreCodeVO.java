package jp.co.gesc.second.valueobject;
/**
*
* File Name: StoreCodeVO.java (ストアコード検索)
*　　　　 
* Created: 2012/11/15
* Original Author: WangYuanShen(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2010/06/01 07:45:37 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2010/06/01		WangYuanShen	新規作成
**/
public class StoreCodeVO {
	/** SESSIONからストアコード */
	private String storeCode1;
	/** 検索したストアコード */
	private String storeCode2;
	/** 戻る件数*/
	private int storeCount;
	
	public String getStoreCode1() {
		return storeCode1;
	}
	public void setStoreCode1(String storeCode1) {
		this.storeCode1 = storeCode1;
	}
	public String getStoreCode2() {
		return storeCode2;
	}
	public void setStoreCode2(String storeCode2) {
		this.storeCode2 = storeCode2;
	}
	public int getStoreCount() {
		return storeCount;
	}
	public void setStoreCount(int storeCount) {
		this.storeCount = storeCount;
	}
	
}
