package jp.co.gesc.second.valueobject;

import java.io.Serializable;
import java.util.List;

import jp.co.gesc.base.util.AutoArrayList;

/**
* 
* File Name: A039VO.java (注文書情報VO)
*　　　　 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2018/07/06		 ShanYi		         新規作成
**/

public class A039VO implements Serializable {
	
	/** 物件リスト */
	private List bukkenList = new AutoArrayList(A039VO01.class);
	
	/** セコム注文書ステータス 
	 * 0	依頼無
	 * 1	紙発行		S紙発
	 * 2	請処理待		S請待
	 * 3	注文請完了	S請完		
	 * */
	private String secomOrderFileStatus;
	
	/** 整理番号 */
	private String aplNo;
	
	/** 連番 */
	private String seqNo;
	
	/** 発行日 */
	private String issueDate;
	
	/** 代表者肩書 */
	private String repKatagaki;
	
	/** 代表者名 */
	private String repNm;
	
	/** 搬入期日 */
	private String instalationDate;
	
	/** 引き渡し場所 */
	private String instalationPlace;
	
	/** 支払条件 */
	private String payCondition;
	
	/** 担当者名 */
	private String storeContactName;
	
	/** 個人法人区分 */
	private String applicantCls;
	
	/** 申込者氏名漢字 */
	private String applicantkanjiNm;
	
	/** 住所以下名 */
	private String addresskanjidetailNm;
	
	/** 法人呼称前後区分 */
	private String corporatedesignationbaCls;
	
	/** 法人呼称 */
	private String clsNm1;
	
	/** 税率 */
	private String consumptiontaxRt;
	
	/** 申込者情報．勤務先部署名漢字 */
	private String workdeptkanjiNm;
	
	/** 申込者情報．勤務先住所漢字以下名 */
	private String workaddressdetailNm;
	
	/** 本人住所 */
	private String aa01hb00Honnin;
	
	/** 申込者情報．勤務先市町村コード */
	private String workMunicipalityCd;
	
	/** 勤務先住所 */
	private String aa01hb00Work;
	
	/** 申込情報.与信状態 */
	private String creditState;
	
	/** 小計 */
	private String subtotal;
	
	/** 消費税 */
	private String tax;
	
	/** 合計 */
	private String total;
	
	/** 商号・代表社名（画面表示用） */
	private String businessNm;
	
	/** 所在地（画面表示用） */
	private String businessAddr;
	
	/** バイナリのPDFファイル */
	private byte[] pdfFile;
	
	public List getBukkenList() {
		return bukkenList;
	}

	public void setBukkenList(List bukkenList) {
		this.bukkenList = bukkenList;
	}
	
	public String getSecomOrderFileStatus() {
		return secomOrderFileStatus;
	}

	public void setSecomOrderFileStatus(String secomOrderFileStatus) {
		this.secomOrderFileStatus = secomOrderFileStatus;
	}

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

	public String getRepKatagaki() {
		return repKatagaki;
	}

	public void setRepKatagaki(String repKatagaki) {
		this.repKatagaki = repKatagaki;
	}

	public String getRepNm() {
		return repNm;
	}

	public void setRepNm(String repNm) {
		this.repNm = repNm;
	}

	public String getInstalationDate() {
		return instalationDate;
	}

	public void setInstalationDate(String instalationDate) {
		this.instalationDate = instalationDate;
	}

	public String getInstalationPlace() {
		return instalationPlace;
	}

	public void setInstalationPlace(String instalationPlace) {
		this.instalationPlace = instalationPlace;
	}

	public String getPayCondition() {
		return payCondition;
	}

	public void setPayCondition(String payCondition) {
		this.payCondition = payCondition;
	}

	public String getStoreContactName() {
		return storeContactName;
	}

	public void setStoreContactName(String storeContactName) {
		this.storeContactName = storeContactName;
	}

	public String getApplicantCls() {
		return applicantCls;
	}

	public void setApplicantCls(String applicantCls) {
		this.applicantCls = applicantCls;
	}

	public String getApplicantkanjiNm() {
		return applicantkanjiNm;
	}

	public void setApplicantkanjiNm(String applicantkanjiNm) {
		this.applicantkanjiNm = applicantkanjiNm;
	}

	public String getAddresskanjidetailNm() {
		return addresskanjidetailNm;
	}

	public void setAddresskanjidetailNm(String addresskanjidetailNm) {
		this.addresskanjidetailNm = addresskanjidetailNm;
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

	public String getConsumptiontaxRt() {
		return consumptiontaxRt;
	}

	public void setConsumptiontaxRt(String consumptiontaxRt) {
		this.consumptiontaxRt = consumptiontaxRt;
	}

	public String getWorkdeptkanjiNm() {
		return workdeptkanjiNm;
	}

	public void setWorkdeptkanjiNm(String workdeptkanjiNm) {
		this.workdeptkanjiNm = workdeptkanjiNm;
	}

	public String getWorkaddressdetailNm() {
		return workaddressdetailNm;
	}

	public void setWorkaddressdetailNm(String workaddressdetailNm) {
		this.workaddressdetailNm = workaddressdetailNm;
	}

	public String getAa01hb00Honnin() {
		return aa01hb00Honnin;
	}

	public void setAa01hb00Honnin(String aa01hb00Honnin) {
		this.aa01hb00Honnin = aa01hb00Honnin;
	}

	public String getWorkMunicipalityCd() {
		return workMunicipalityCd;
	}

	public void setWorkMunicipalityCd(String workMunicipalityCd) {
		this.workMunicipalityCd = workMunicipalityCd;
	}

	public String getAa01hb00Work() {
		return aa01hb00Work;
	}

	public void setAa01hb00Work(String aa01hb00Work) {
		this.aa01hb00Work = aa01hb00Work;
	}

	public String getCreditState() {
		return creditState;
	}

	public void setCreditState(String creditState) {
		this.creditState = creditState;
	}

	public String getSubtotal() {
		return subtotal;
	}

	public void setSubtotal(String subtotal) {
		this.subtotal = subtotal;
	}

	public String getTax() {
		return tax;
	}

	public void setTax(String tax) {
		this.tax = tax;
	}

	public String getTotal() {
		return total;
	}

	public void setTotal(String total) {
		this.total = total;
	}

	public String getBusinessNm() {
		return businessNm;
	}

	public void setBusinessNm(String businessNm) {
		this.businessNm = businessNm;
	}

	public String getBusinessAddr() {
		return businessAddr;
	}

	public void setBusinessAddr(String businessAddr) {
		this.businessAddr = businessAddr;
	}

	public byte[] getPdfFile() {
		return pdfFile;
	}

	public void setPdfFile(byte[] pdfFile) {
		this.pdfFile = pdfFile;
	}

}