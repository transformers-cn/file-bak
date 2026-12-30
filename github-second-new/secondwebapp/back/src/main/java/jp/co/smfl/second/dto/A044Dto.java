package jp.co.smfl.second.dto;

import java.io.Serializable;

public class A044Dto implements Serializable {

	private static final long serialVersionUID = 1L;

	/** 整理番号 */
	private String aplNo;

	/** 発行日 */
	private String issueDate;

	/** 代表者肩書 */
	private String repPositionNm;

	/** 代表者名 */
	private String repNm;

	/** ストア担当者名(メールの受信者) */
	private String storeContactNm;

	/** ストア担当者メールアドレス(メールの受信者) */
	private String storeContactMail;

	/** 承認日 */
	private String approvedDt;

	/** 承認者名 */
	private String approvedNm;

	/** 修正オペレーターコード */
	private String changeUserId;

	/** 連携ステータス(1:メール送信済 / 2:SECOND承認済 / 3:取戻し中 / 9:取戻し済) */
	private String sendStatus;

	/** 申込者情報．個人法人区分 */
	private String applicantCls;

	/** 申込者情報．申込者氏名漢字 */
	private String applicantkanjiNm;

	/** 申込者情報．住所以下名 */
	private String addresskanjidetailNm;

	/** 申込者情報．勤務先部署名漢字 */
	private String workdeptkanjiNm;

	/** 申込者情報．勤務先住所漢字以下名 */
	private String workaddressdetailNm;

	/** 申込者情報．法人呼称前後区分 */
	private String corporatedesignationbaCls;

	/** 法人呼称 */
	private String clsNm1;

	/** 本人住所 */
	private String aa01hb00honnin;

	/** 勤務先住所 */
	private String aa01hb00work;

	/** 勤務先住所コード */
	private String workMunicipalityCd;

	/** 申込情報.与信状態 */
	private String creditState;

	/** 申込情報.様式番号 */
	private String styleNo;

	/** 申込情報.本申込日 */
	private String prpAplDt;

	/** 申込情報.検収日 */
	private String acptscheduleDt;

	/** 申込情報.受付日 */
	private String rcptDt;

	/** 商号・代表社名（画面表示用） */
	private String businessNm;

	/** 所在地（画面表示用） */
	private String businessAddr;

	public String getAplNo() {
		return aplNo;
	}

	public void setAplNo(String aplNo) {
		this.aplNo = aplNo;
	}

	public String getIssueDate() {
		return issueDate;
	}

	public void setIssueDate(String issueDate) {
		this.issueDate = issueDate;
	}

	public String getRepPositionNm() {
		return repPositionNm;
	}

	public void setRepPositionNm(String repPositionNm) {
		this.repPositionNm = repPositionNm;
	}

	public String getRepNm() {
		return repNm;
	}

	public void setRepNm(String repNm) {
		this.repNm = repNm;
	}

	public String getStoreContactNm() {
		return storeContactNm;
	}

	public void setStoreContactNm(String storeContactNm) {
		this.storeContactNm = storeContactNm;
	}

	public String getStoreContactMail() {
		return storeContactMail;
	}

	public void setStoreContactMail(String storeContactMail) {
		this.storeContactMail = storeContactMail;
	}

	public String getApprovedDt() {
		return approvedDt;
	}

	public void setApprovedDt(String approvedDt) {
		this.approvedDt = approvedDt;
	}

	public String getApprovedNm() {
		return approvedNm;
	}

	public void setApprovedNm(String approvedNm) {
		this.approvedNm = approvedNm;
	}

	public String getChangeUserId() {
		return changeUserId;
	}

	public void setChangeUserId(String changeUserId) {
		this.changeUserId = changeUserId;
	}

	public String getSendStatus() {
		return sendStatus;
	}

	public void setSendStatus(String sendStatus) {
		this.sendStatus = sendStatus;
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

	public String getAa01hb00honnin() {
		return aa01hb00honnin;
	}

	public void setAa01hb00honnin(String aa01hb00honnin) {
		this.aa01hb00honnin = aa01hb00honnin;
	}

	public String getAa01hb00work() {
		return aa01hb00work;
	}

	public void setAa01hb00work(String aa01hb00work) {
		this.aa01hb00work = aa01hb00work;
	}

	public String getWorkMunicipalityCd() {
		return workMunicipalityCd;
	}

	public void setWorkMunicipalityCd(String workMunicipalityCd) {
		this.workMunicipalityCd = workMunicipalityCd;
	}

	public String getCreditState() {
		return creditState;
	}

	public void setCreditState(String creditState) {
		this.creditState = creditState;
	}

	public String getStyleNo() {
		return styleNo;
	}

	public void setStyleNo(String styleNo) {
		this.styleNo = styleNo;
	}

	public String getPrpAplDt() {
		return prpAplDt;
	}

	public void setPrpAplDt(String prpAplDt) {
		this.prpAplDt = prpAplDt;
	}

	public String getAcptscheduleDt() {
		return acptscheduleDt;
	}

	public void setAcptscheduleDt(String acptscheduleDt) {
		this.acptscheduleDt = acptscheduleDt;
	}

	public String getRcptDt() {
		return rcptDt;
	}

	public void setRcptDt(String rcptDt) {
		this.rcptDt = rcptDt;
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

}
