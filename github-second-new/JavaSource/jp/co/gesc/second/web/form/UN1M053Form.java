package jp.co.gesc.second.web.form;

import jp.co.gesc.base.valueobject.BaseCTSVO;
import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.UN1M053VO;

/**
*
* File Name: UN1M053Form.java (料率特別対応申込履歴)
*　　　　 
* Created: 2015/11/17
* Original Author: ShanYi
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2015/11/17		ShanYi		新規作成
**/
public class UN1M053Form extends BaseSearchActionForm{
	
	// 画面から申込パラメータ
	private String aplPra;
	
	// 画面からご希望の管理番号（整理番号）
	private String aplNo;
	
	// 画面から次回商談予定日
	private String deliveryScheduleDt;
	
	/** 担当者名 */
	private String storeContactNm;
	
	/** ご相談内容 */
	private String talkContent;

	/** ご相談内容詳細 */
	private String talkDetail;

	/** ご相談案件の商談状況 */
	private static BaseCTSVO[] talkStateCollectionSelect = null;
	
	public BaseCTSVO[] getTalkStateCollectionSelect() {
		return talkStateCollectionSelect;
	}

	public void setTalkStateCollectionSelect(BaseCTSVO[] talkStateCollectionSelect) {
		UN1M053Form.talkStateCollectionSelect = talkStateCollectionSelect;
	}

	/* 実体bean「A027VO01」 */
	private UN1M053VO un1m053vo = new UN1M053VO();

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

	public UN1M053VO getUn1m053vo() {
		return un1m053vo;
	}

	public void setUn1m053vo(UN1M053VO un1m053vo) {
		this.un1m053vo = un1m053vo;
	}

	public String getStoreContactNm() {
		return storeContactNm;
	}

	public void setStoreContactNm(String storeContactNm) {
		this.storeContactNm = storeContactNm;
	}
	
}
