package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
*
* File Name: A036VO.java (SC一覧画面)
*　　　　 
* Created: 2016/09/18
* Original Author: YinDedong
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/09/18		YinDedong		FX注文書対応新規作成
**/

public class A036VO implements Serializable {
	
	// 注文書NO(整理番号)
	private String aplNo;
	// 注文書状況(FX注文書ステータス)
	private String fxOrderFileStatus = "";
	// 承認日(承認日)
	private String approvedDt;
	// 担当者(ストア担当者名)
	private String storeContactNm;
	//ストア担当者メールアドレス
	private String storeContactEmail;
	// 支払日(支払予定日)
	private String payScheduleDt;
	// 物件代金(物件代金)
	private String propertyAmt;
	// 販社名(ストア名)
	private String storeNm;
	// 事業所名(ストア事業所名)
	private String storelocationNm;
	// 受付日(受付日)
	private String rcptDt;
	// 与信状態
	private String creditState;
	// お客様名
	// 申込者氏名漢字
	private String applicantKanjiNm;
	// 個人法人区分
	private String applicantCls;
	// 勤務先部署名漢字
	private String workdeptkanjiNm;
	// 法人呼称前後区分
	private String corporatedesignationbaCls;
	// 法人呼称
	private String clsNm1;
	// 売上担当者PCMAIL
	private String salecontactPcmail;
	// ISR担当者PCMAIL
	private String isrcontactPcmail;
	
	private String storeNmLimit;
	private String storelocationNmLimit;
	private String applicantKanjiNmLimit;
	
	private String payDate01;
	private String payDate02;
	private String requestDate01;
	private String requestDate02;
	private String syouninDate01;
	private String syouninDate02;
	
	private String maxRows;
	private String fxMailSendName;

	/**
	 * @return the aplNo
	 */
	public String getAplNo() {
		return aplNo;
	}

	/**
	 * @param aplNo the aplNo to set
	 */
	public void setAplNo(String aplNo) {
		this.aplNo = aplNo;
	}

	/**
	 * @return the fxOrderFileStatus
	 */
	public String getFxOrderFileStatus() {
		return fxOrderFileStatus;
	}

	/**
	 * @param fxOrderFileStatus the fxOrderFileStatus to set
	 */
	public void setFxOrderFileStatus(String fxOrderFileStatus) {
		this.fxOrderFileStatus = fxOrderFileStatus;
	}

	/**
	 * @return the approvedDt
	 */
	public String getApprovedDt() {
		return approvedDt;
	}

	/**
	 * @param approvedDt the approvedDt to set
	 */
	public void setApprovedDt(String approvedDt) {
		this.approvedDt = approvedDt;
	}

	/**
	 * @return the storeContactNm
	 */
	public String getStoreContactNm() {
		return storeContactNm;
	}

	/**
	 * @param storeContactNm the storeContactNm to set
	 */
	public void setStoreContactNm(String storeContactNm) {
		this.storeContactNm = storeContactNm;
	}

	/**
	 * @return the storeContactEmail
	 */
	public String getStoreContactEmail() {
		return storeContactEmail;
	}

	/**
	 * @param storeContactEmail the storeContactEmail to set
	 */
	public void setStoreContactEmail(String storeContactEmail) {
		this.storeContactEmail = storeContactEmail;
	}

	/**
	 * @return the payScheduleDt
	 */
	public String getPayScheduleDt() {
		return payScheduleDt;
	}

	/**
	 * @param payScheduleDt the payScheduleDt to set
	 */
	public void setPayScheduleDt(String payScheduleDt) {
		this.payScheduleDt = payScheduleDt;
	}

	/**
	 * @return the propertyAmt
	 */
	public String getPropertyAmt() {
		return propertyAmt;
	}

	/**
	 * @param propertyAmt the propertyAmt to set
	 */
	public void setPropertyAmt(String propertyAmt) {
		this.propertyAmt = propertyAmt;
	}

	/**
	 * @return the storeNm
	 */
	public String getStoreNm() {
		return storeNm;
	}

	/**
	 * @param storeNm the storeNm to set
	 */
	public void setStoreNm(String storeNm) {
		this.storeNm = storeNm;
	}

	/**
	 * @return the storelocationNm
	 */
	public String getStorelocationNm() {
		return storelocationNm;
	}

	/**
	 * @param storelocationNm the storelocationNm to set
	 */
	public void setStorelocationNm(String storelocationNm) {
		this.storelocationNm = storelocationNm;
	}

	/**
	 * @return the rcptDt
	 */
	public String getRcptDt() {
		return rcptDt;
	}

	/**
	 * @param rcptDt the rcptDt to set
	 */
	public void setRcptDt(String rcptDt) {
		this.rcptDt = rcptDt;
	}

	/**
	 * @return the creditState
	 */
	public String getCreditState() {
		return creditState;
	}

	/**
	 * @param creditState the creditState to set
	 */
	public void setCreditState(String creditState) {
		this.creditState = creditState;
	}

	/**
	 * @return the applicantKanjiNm
	 */
	public String getApplicantKanjiNm() {
		return applicantKanjiNm;
	}

	/**
	 * @param applicantKanjiNm the applicantKanjiNm to set
	 */
	public void setApplicantKanjiNm(String applicantKanjiNm) {
		this.applicantKanjiNm = applicantKanjiNm;
	}

	/**
	 * @return the applicantCls
	 */
	public String getApplicantCls() {
		return applicantCls;
	}

	/**
	 * @param applicantCls the applicantCls to set
	 */
	public void setApplicantCls(String applicantCls) {
		this.applicantCls = applicantCls;
	}

	
	/**
	 * @return the workdeptkanjiNm
	 */
	public String getWorkdeptkanjiNm() {
		return workdeptkanjiNm;
	}

	/**
	 * @param workdeptkanjiNm the workdeptkanjiNm to set
	 */
	public void setWorkdeptkanjiNm(String workdeptkanjiNm) {
		this.workdeptkanjiNm = workdeptkanjiNm;
	}


	/**
	 * @return the corporatedesignationbaCls
	 */
	public String getCorporatedesignationbaCls() {
		return corporatedesignationbaCls;
	}

	/**
	 * @param corporatedesignationbaCls the corporatedesignationbaCls to set
	 */
	public void setCorporatedesignationbaCls(String corporatedesignationbaCls) {
		this.corporatedesignationbaCls = corporatedesignationbaCls;
	}

	/**
	 * @return the clsNm1
	 */
	public String getClsNm1() {
		return clsNm1;
	}

	/**
	 * @param clsNm1 the clsNm1 to set
	 */
	public void setClsNm1(String clsNm1) {
		this.clsNm1 = clsNm1;
	}

	/**
	 * @return the salecontactPcmail
	 */
	public String getSalecontactPcmail() {
		return salecontactPcmail;
	}

	/**
	 * @param salecontactPcmail the salecontactPcmail to set
	 */
	public void setSalecontactPcmail(String salecontactPcmail) {
		this.salecontactPcmail = salecontactPcmail;
	}

	/**
	 * @return the isrcontactPcmail
	 */
	public String getIsrcontactPcmail() {
		return isrcontactPcmail;
	}

	/**
	 * @param isrcontactPcmail the isrcontactPcmail to set
	 */
	public void setIsrcontactPcmail(String isrcontactPcmail) {
		this.isrcontactPcmail = isrcontactPcmail;
	}

	/**
	 * @return the payDate01
	 */
	public String getPayDate01() {
		return payDate01;
	}

	/**
	 * @param payDate01 the payDate01 to set
	 */
	public void setPayDate01(String payDate01) {
		this.payDate01 = payDate01;
	}

	/**
	 * @return the payDate02
	 */
	public String getPayDate02() {
		return payDate02;
	}

	/**
	 * @param payDate02 the payDate02 to set
	 */
	public void setPayDate02(String payDate02) {
		this.payDate02 = payDate02;
	}

	/**
	 * @return the requestDate01
	 */
	public String getRequestDate01() {
		return requestDate01;
	}

	/**
	 * @param requestDate01 the requestDate01 to set
	 */
	public void setRequestDate01(String requestDate01) {
		this.requestDate01 = requestDate01;
	}

	/**
	 * @return the requestDate02
	 */
	public String getRequestDate02() {
		return requestDate02;
	}

	/**
	 * @param requestDate02 the requestDate02 to set
	 */
	public void setRequestDate02(String requestDate02) {
		this.requestDate02 = requestDate02;
	}

	/**
	 * @return the syouninDate01
	 */
	public String getSyouninDate01() {
		return syouninDate01;
	}

	/**
	 * @param syouninDate01 the syouninDate01 to set
	 */
	public void setSyouninDate01(String syouninDate01) {
		this.syouninDate01 = syouninDate01;
	}

	/**
	 * @return the syouninDate02
	 */
	public String getSyouninDate02() {
		return syouninDate02;
	}

	/**
	 * @param syouninDate02 the syouninDate02 to set
	 */
	public void setSyouninDate02(String syouninDate02) {
		this.syouninDate02 = syouninDate02;
	}

	/**
	 * @return the maxRows
	 */
	public String getMaxRows() {
		return maxRows;
	}

	/**
	 * @param maxRows the maxRows to set
	 */
	public void setMaxRows(String maxRows) {
		this.maxRows = maxRows;
	}

	/**
	 * @return the fxMailSendName
	 */
	public String getFxMailSendName() {
		return fxMailSendName;
	}

	/**
	 * @param fxMailSendName the fxMailSendName to set
	 */
	public void setFxMailSendName(String fxMailSendName) {
		this.fxMailSendName = fxMailSendName;
	}

	/**
	 * @return the storeNmLimit
	 */
	public String getStoreNmLimit() {
		return storeNmLimit;
	}

	/**
	 * @param storeNmLimit the storeNmLimit to set
	 */
	public void setStoreNmLimit(String storeNmLimit) {
		this.storeNmLimit = storeNmLimit;
	}

	/**
	 * @return the storelocationNmLimit
	 */
	public String getStorelocationNmLimit() {
		return storelocationNmLimit;
	}

	/**
	 * @param storelocationNmLimit the storelocationNmLimit to set
	 */
	public void setStorelocationNmLimit(String storelocationNmLimit) {
		this.storelocationNmLimit = storelocationNmLimit;
	}

	/**
	 * @return the applicantKanjiNmLimit
	 */
	public String getApplicantKanjiNmLimit() {
		return applicantKanjiNmLimit;
	}

	/**
	 * @param applicantKanjiNmLimit the applicantKanjiNmLimit to set
	 */
	public void setApplicantKanjiNmLimit(String applicantKanjiNmLimit) {
		this.applicantKanjiNmLimit = applicantKanjiNmLimit;
	}
	
	
}
