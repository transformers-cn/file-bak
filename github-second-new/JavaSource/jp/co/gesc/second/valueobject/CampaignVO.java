//Classification: GE Confidential
package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
*
* File Name: CampaignVO.java
*　　　　 
* Created: 2015/11/17
* Original Author: ShanYi
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2015/11/17		   ShanYi		新規作成
**/
public class CampaignVO implements Serializable {

	/** (ストア事業所名)支店 */
	private String storeShitenNm ;
	
	/** ストア担当者名 */
	private String storeContact1Nm;

	/** 整理番号 */
	private String aplNo;
	
	public String getStoreShitenNm() {
		return storeShitenNm;
	}

	public void setStoreShitenNm(String storeShitenNm) {
		this.storeShitenNm = storeShitenNm;
	}

	public String getStoreContact1Nm() {
		return storeContact1Nm;
	}

	public void setStoreContact1Nm(String storeContact1Nm) {
		this.storeContact1Nm = storeContact1Nm;
	}

	public String getAplNo() {
		return aplNo;
	}

	public void setAplNo(String aplNo) {
		this.aplNo = aplNo;
	}
	
}