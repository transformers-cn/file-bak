package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
* File Name: SecomOrderfileDownloadVO.java
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2018/07/06		ShanYi			新規作成
**/

public class SECOMOrderfileDownloadVO implements Serializable {
	
	/** 整理番号 */
	private String aplNo;
	
	/** 連番 */
	private String seqNo;
	
	/** ダウンロード用UUID */
	private String downUuid;
	
	/** パスコード */
	private String passCode;
	
	/** 有効期間 */
	private String validityDate;
	
	/** 取り消しフラグ(1:取り消し、以外:正常) */
	private String cancelFlag;

	public String getAplNo() {
		return aplNo;
	}

	public void setAplNo(String aplNo) {
		this.aplNo = aplNo;
	}

	public String getSeqNo() {
		return seqNo;
	}

	public void setSeqNo(String seqNo) {
		this.seqNo = seqNo;
	}

	public String getDownUuid() {
		return downUuid;
	}

	public void setDownUuid(String downUuid) {
		this.downUuid = downUuid;
	}

	public String getPassCode() {
		return passCode;
	}

	public void setPassCode(String passCode) {
		this.passCode = passCode;
	}

	public String getValidityDate() {
		return validityDate;
	}

	public void setValidityDate(String validityDate) {
		this.validityDate = validityDate;
	}

	public String getCancelFlag() {
		return cancelFlag;
	}

	public void setCancelFlag(String cancelFlag) {
		this.cancelFlag = cancelFlag;
	}
	
}
