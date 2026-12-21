//Classification: GE Confidential
package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
*
* File Name: UN1M053.java (料率特別対応申込履歴VO)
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
public class UN1M053VO implements Serializable {

	private static final long serialVersionUID = 1L;
	
	/** 申込パラメータ */
	private String aplPra   = "";
	
	/** ご希望の管理番号 */
	private String aplNo   = "";
	
	/** 次回商談予定日 */
	private String deliveryScheduleDt   = "";
	
	/** ご相談内容 */
	private String talkContent = "";
	
	/** ご相談内容詳細 */
	private String talkDetail = "";
	
	/** ご相談案件の商談状況 */
	private String talkState = "";

	/** ご相談案件の商談状況  表示用*/
	private String talkStateDisp = "";
	
	/** 担当者名 */
	private String storeContactNm;
	
	/** 申込日 */
	private String aplDay;

	/** 申込時間 */
	private String aplTime;

	/** 申込パラメータ２ */
	private String aplPra2;
	
	public String getAplPra() {
		return aplPra;
	}

	public void setAplPra(String aplPra) {
		this.aplPra = aplPra;
	}

	public String getAplNo() {
		return aplNo;
	}

	public void setAplNo(String aplNo) {
		this.aplNo = aplNo;
	}

	public String getDeliveryScheduleDt() {
		return deliveryScheduleDt;
	}

	public void setDeliveryScheduleDt(String deliveryScheduleDt) {
		this.deliveryScheduleDt = deliveryScheduleDt;
	}

	public String getTalkContent() {
		return talkContent;
	}

	public void setTalkContent(String talkContent) {
		this.talkContent = talkContent;
	}

	public String getTalkDetail() {
		return talkDetail;
	}

	public void setTalkDetail(String talkDetail) {
		this.talkDetail = talkDetail;
	}

	public String getTalkState() {
		return talkState;
	}

	public void setTalkState(String talkState) {
		this.talkState = talkState;
	}

	public String getTalkStateDisp() {
		return talkStateDisp;
	}

	public void setTalkStateDisp(String talkStateDisp) {
		this.talkStateDisp = talkStateDisp;
	}

	public String getStoreContactNm() {
		return storeContactNm;
	}

	public void setStoreContactNm(String storeContactNm) {
		this.storeContactNm = storeContactNm;
	}

	
	public String getAplDay() {
		return aplDay;
	}

	public void setAplDay(String aplDay) {
		this.aplDay = aplDay;
	}

	public String getAplTime() {
		return aplTime;
	}

	public void setAplTime(String aplTime) {
		this.aplTime = aplTime;
	}

	public String getAplPra2() {
		return aplPra2;
	}

	public void setAplPra2(String aplPra2) {
		this.aplPra2 = aplPra2;
	}
	
}