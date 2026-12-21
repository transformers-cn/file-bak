package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
* 
* File Name: A038VO.java (FX注文書情報VO)
*　　　　 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/9/18		 shanyi		         新規作成
**/

public class A038VO implements Serializable {
	
	/** 申込番号 */
	private String aplNo;
	/** 連番 */
	private String seqNo;
	/** 発行日 */
	private String issueDate;
	/** ストア名 */
	private String storeNm;
	/** ストア事業所名 */
	private String storelocationNm;
	/** 担当者名 */
	private String tantousyaName;
	/** 担当部門名 */
	private String butenName;
	/** 電話番号 */
	private String telNo;
	/** 申込者情報.申込者氏名漢字 */
	private String applicantkanjiNm;
	/** 申込者情報.勤務先部署名漢字 */
	private String workdeptkanjiNm;
	/** 個人法人区分 */
	private String applicantCls;
	/** 法人呼称前後区分 */
	private String corporatedesignationbaCls;
	/** 法人呼称 */
	private String clsNm1;
	/** 納入期限 */
	private String instalationDate;
	/** 支払予定日 */
	private String payDat;
	/** 連絡事項 */
	private String contactComment;
	/** 顧客名 */
	private String businessNm;
	/** 物件代金合計 */
	private String subtotal;
	/** 消費税および地方消費税相当額（円未満切捨） */
	private String taxCls;
	/** 総合計 */
	private String total;
	/** 税率 */
	private String consumptiontaxRt;
	/** FX注文書ステータス */
	private String fxOrderFileStatus;
	/** FX注文書連番 */
	private String fxOrderFileVersion;
	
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
	public String getIssueDate() {
		return issueDate;
	}
	public void setIssueDate(String issueDate) {
		this.issueDate = issueDate;
	}
	public String getStoreNm() {
		return storeNm;
	}
	public void setStoreNm(String storeNm) {
		this.storeNm = storeNm;
	}
	public String getStorelocationNm() {
		return storelocationNm;
	}
	public void setStorelocationNm(String storelocationNm) {
		this.storelocationNm = storelocationNm;
	}
	public String getTantousyaName() {
		return tantousyaName;
	}
	public void setTantousyaName(String tantousyaName) {
		this.tantousyaName = tantousyaName;
	}
	public String getButenName() {
		return butenName;
	}
	public void setButenName(String butenName) {
		this.butenName = butenName;
	}
	public String getTelNo() {
		return telNo;
	}
	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}
	public String getApplicantkanjiNm() {
		return applicantkanjiNm;
	}
	public void setApplicantkanjiNm(String applicantkanjiNm) {
		this.applicantkanjiNm = applicantkanjiNm;
	}
	public String getWorkdeptkanjiNm() {
		return workdeptkanjiNm;
	}
	public void setWorkdeptkanjiNm(String workdeptkanjiNm) {
		this.workdeptkanjiNm = workdeptkanjiNm;
	}
	public String getApplicantCls() {
		return applicantCls;
	}
	public void setApplicantCls(String applicantCls) {
		this.applicantCls = applicantCls;
	}
	public String getCorporatedesignationbaCls() {
		return corporatedesignationbaCls;
	}
	public void setCorporatedesignationbaCls(String corporatedesignationbaCls) {
		this.corporatedesignationbaCls = corporatedesignationbaCls;
	}
	public String getClsNm1() {
		return clsNm1;
	}
	public void setClsNm1(String clsNm1) {
		this.clsNm1 = clsNm1;
	}
	public String getInstalationDate() {
		return instalationDate;
	}
	public void setInstalationDate(String instalationDate) {
		this.instalationDate = instalationDate;
	}
	public String getPayDat() {
		return payDat;
	}
	public void setPayDat(String payDat) {
		this.payDat = payDat;
	}
	public String getContactComment() {
		return contactComment;
	}
	public void setContactComment(String contactComment) {
		this.contactComment = contactComment;
	}
	public String getBusinessNm() {
		return businessNm;
	}
	public void setBusinessNm(String businessNm) {
		this.businessNm = businessNm;
	}
	public String getSubtotal() {
		return subtotal;
	}
	public void setSubtotal(String subtotal) {
		this.subtotal = subtotal;
	}
	public String getTaxCls() {
		return taxCls;
	}
	public void setTaxCls(String taxCls) {
		this.taxCls = taxCls;
	}
	public String getTotal() {
		return total;
	}
	public void setTotal(String total) {
		this.total = total;
	}
	public String getConsumptiontaxRt() {
		return consumptiontaxRt;
	}
	public void setConsumptiontaxRt(String consumptiontaxRt) {
		this.consumptiontaxRt = consumptiontaxRt;
	}
	public String getFxOrderFileStatus() {
		return fxOrderFileStatus;
	}
	public void setFxOrderFileStatus(String fxOrderFileStatus) {
		this.fxOrderFileStatus = fxOrderFileStatus;
	}
	public String getFxOrderFileVersion() {
		return fxOrderFileVersion;
	}
	public void setFxOrderFileVersion(String fxOrderFileVersion) {
		this.fxOrderFileVersion = fxOrderFileVersion;
	}
	
}