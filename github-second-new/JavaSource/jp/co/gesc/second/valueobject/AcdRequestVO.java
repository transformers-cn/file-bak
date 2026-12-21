//Classification: GE Confidential
package jp.co.gesc.second.valueobject;

import java.io.Serializable;

public class AcdRequestVO implements Serializable {

	private static final long serialVersionUID = 1L;

	private String requestId;
	private String applicationId;
	private String aplNo;
	private String applicantNo;
	private String requestStatus;
	private String styleno;
	private String collecttimes;
	private String collectmethodCls;
	private String storeCd;
	private String sumPropertyprice;
	private String propertyNm1;
	private String propertyNum1;
	private String propertyprice1;
	private String itomodelCd1;
	private String itomodelDurableyears1;
	private String corporatedesignationCls;
	private String partnersCd;
	private String sumCd;
	private String sumZip;
	private String applicantCls;
	private String scoreType;
	private String industry;
	private String corpkanaNm;
	private String corpkanjiNm;
	private String corpPhoneNo;
	private String corpRepPhoneNo;
	private String corpPostalCd;
	private String businessyears;
	private String tdbCd;
	private String itomodelLongestyears;
	private String failedStatus;
	private String failedCount;
	private String blngDeptCd;
	private String capital;
	private String channelCode;
	private String cntAmt;
	private String corpAddressPrefecture;
	private String createUserId;
	private String estDt;
	private String firstStcollectAmt;
	private String monthlyPayAmt;
	private String nameNayoType;
	private String prpState;
	private String rcptDt;
	private String refExtFlg;
	private String transcriptIndustry;
	private String selfprocCls;
	private String sNo;
	
	private String guarantorCls;
	private String annualSale;
	private String saledeptCd;
	private String secondcollectAmt;
	private String windowCd;
	private String channel;

	public String getRequestStatus() {
		return requestStatus;
	}

	public void setRequestStatus(String requestStatus) {
		this.requestStatus = requestStatus;
	}

	public String getChannel() {
		return channel;
	}

	public void setChannel(String channel) {
		this.channel = channel;
	}

	public String getWindowCd() {
		return windowCd;
	}

	public void setWindowCd(String windowCd) {
		this.windowCd = windowCd;
	}

	public String getSecondcollectAmt() {
		return secondcollectAmt;
	}

	public void setSecondcollectAmt(String secondcollectAmt) {
		this.secondcollectAmt = secondcollectAmt;
	}

	public String getSaledeptCd() {
		return saledeptCd;
	}

	public void setSaledeptCd(String saledeptCd) {
		this.saledeptCd = saledeptCd;
	}

	public String getAnnualSale() {
		return annualSale;
	}

	public void setAnnualSale(String annualSale) {
		this.annualSale = annualSale;
	}

	public String getGuarantorCls() {
		return guarantorCls;
	}

	public void setGuarantorCls(String guarantorCls) {
		this.guarantorCls = guarantorCls;
	}

	public String getsNo() {
		return sNo;
	}

	public void setsNo(String sNo) {
		this.sNo = sNo;
	}

	public String getSelfprocCls() {
		return selfprocCls;
	}

	public void setSelfprocCls(String selfprocCls) {
		this.selfprocCls = selfprocCls;
	}

	public String getApplicationId() {
		return applicationId;
	}

	public void setApplicationId(String applicationId) {
		this.applicationId = applicationId;
	}

	public String getBlngDeptCd() {
		return blngDeptCd;
	}

	public void setBlngDeptCd(String blngDeptCd) {
		this.blngDeptCd = blngDeptCd;
	}

	public String getCapital() {
		return capital;
	}

	public void setCapital(String capital) {
		this.capital = capital;
	}

	public String getChannelCode() {
		return channelCode;
	}

	public void setChannelCode(String channelCode) {
		this.channelCode = channelCode;
	}

	public String getCntAmt() {
		return cntAmt;
	}

	public void setCntAmt(String cntAmt) {
		this.cntAmt = cntAmt;
	}

	public String getCorpAddressPrefecture() {
		return corpAddressPrefecture;
	}

	public void setCorpAddressPrefecture(String corpAddressPrefecture) {
		this.corpAddressPrefecture = corpAddressPrefecture;
	}

	public String getCreateUserId() {
		return createUserId;
	}

	public void setCreateUserId(String createUserId) {
		this.createUserId = createUserId;
	}

	public String getEstDt() {
		return estDt;
	}

	public void setEstDt(String estDt) {
		this.estDt = estDt;
	}

	public String getFirstStcollectAmt() {
		return firstStcollectAmt;
	}

	public void setFirstStcollectAmt(String firstStcollectAmt) {
		this.firstStcollectAmt = firstStcollectAmt;
	}

	public String getMonthlyPayAmt() {
		return monthlyPayAmt;
	}

	public void setMonthlyPayAmt(String monthlyPayAmt) {
		this.monthlyPayAmt = monthlyPayAmt;
	}

	public String getNameNayoType() {
		return nameNayoType;
	}

	public void setNameNayoType(String nameNayoType) {
		this.nameNayoType = nameNayoType;
	}

	public String getPrpState() {
		return prpState;
	}

	public void setPrpState(String prpState) {
		this.prpState = prpState;
	}

	public String getRcptDt() {
		return rcptDt;
	}

	public void setRcptDt(String rcptDt) {
		this.rcptDt = rcptDt;
	}

	public String getRefExtFlg() {
		return refExtFlg;
	}

	public void setRefExtFlg(String refExtFlg) {
		this.refExtFlg = refExtFlg;
	}

	public String getTranscriptIndustry() {
		return transcriptIndustry;
	}

	public void setTranscriptIndustry(String transcriptIndustry) {
		this.transcriptIndustry = transcriptIndustry;
	}

	public String getFailedStatus() {
		return failedStatus;
	}

	public void setFailedStatus(String failedStatus) {
		this.failedStatus = failedStatus;
	}

	public String getFailedCount() {
		return failedCount;
	}

	public void setFailedCount(String failedCount) {
		this.failedCount = failedCount;
	}

	public String getRequestId() {
		return requestId;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public String getAplNo() {
		return aplNo;
	}

	public String getStyleno() {
		return styleno;
	}

	public void setStyleno(String styleno) {
		this.styleno = styleno;
	}

	public void setAplNo(String aplNo) {
		this.aplNo = aplNo;
	}

	public String getStoreCd() {
		return storeCd;
	}

	public void setStoreCd(String storeCd) {
		this.storeCd = storeCd;
	}

	public String getApplicantNo() {
		return applicantNo;
	}

	public void setApplicantNo(String applicantNo) {
		this.applicantNo = applicantNo;
	}

	public String getCorporatedesignationCls() {
		return corporatedesignationCls;
	}

	public void setCorporatedesignationCls(String corporatedesignationCls) {
		this.corporatedesignationCls = corporatedesignationCls;
	}

	public String getPartnersCd() {
		return partnersCd;
	}

	public void setPartnersCd(String partnersCd) {
		this.partnersCd = partnersCd;
	}

	public String getSumCd() {
		return sumCd;
	}

	public void setSumCd(String sumCd) {
		this.sumCd = sumCd;
	}

	public String getSumZip() {
		return sumZip;
	}

	public void setSumZip(String sumZip) {
		this.sumZip = sumZip;
	}

	public String getScoreType() {
		return scoreType;
	}

	public void setScoreType(String scoreType) {
		this.scoreType = scoreType;
	}

	public String getIndustry() {
		return industry;
	}

	public void setIndustry(String industry) {
		this.industry = industry;
	}

	public String getCorpkanaNm() {
		return corpkanaNm;
	}

	public void setCorpkanaNm(String corpkanaNm) {
		this.corpkanaNm = corpkanaNm;
	}

	public String getCorpkanjiNm() {
		return corpkanjiNm;
	}

	public void setCorpkanjiNm(String corpkanjiNm) {
		this.corpkanjiNm = corpkanjiNm;
	}

	public String getCorpPhoneNo() {
		return corpPhoneNo;
	}

	public void setCorpPhoneNo(String corpPhoneNo) {
		this.corpPhoneNo = corpPhoneNo;
	}

	public String getCorpRepPhoneNo() {
		return corpRepPhoneNo;
	}

	public void setCorpRepPhoneNo(String corpRepPhoneNo) {
		this.corpRepPhoneNo = corpRepPhoneNo;
	}

	public String getCorpPostalCd() {
		return corpPostalCd;
	}

	public void setCorpPostalCd(String corpPostalCd) {
		this.corpPostalCd = corpPostalCd;
	}

	public String getBusinessyears() {
		return businessyears;
	}

	public void setBusinessyears(String businessyears) {
		this.businessyears = businessyears;
	}

	public String getTdbCd() {
		return tdbCd;
	}

	public void setTdbCd(String tdbCd) {
		this.tdbCd = tdbCd;
	}

	public String getCollecttimes() {
		return collecttimes;
	}

	public void setCollecttimes(String collecttimes) {
		this.collecttimes = collecttimes;
	}

	public String getCollectmethodCls() {
		return collectmethodCls;
	}

	public void setCollectmethodCls(String collectmethodCls) {
		this.collectmethodCls = collectmethodCls;
	}

	public String getSumPropertyprice() {
		return sumPropertyprice;
	}

	public void setSumPropertyprice(String sumPropertyprice) {
		this.sumPropertyprice = sumPropertyprice;
	}

	public String getPropertyNm1() {
		return propertyNm1;
	}

	public void setPropertyNm1(String propertyNm1) {
		this.propertyNm1 = propertyNm1;
	}

	public String getPropertyNum1() {
		return propertyNum1;
	}

	public void setPropertyNum1(String propertyNum1) {
		this.propertyNum1 = propertyNum1;
	}

	public String getPropertyprice1() {
		return propertyprice1;
	}

	public void setPropertyprice1(String propertyprice1) {
		this.propertyprice1 = propertyprice1;
	}

	public String getItomodelCd1() {
		return itomodelCd1;
	}

	public void setItomodelCd1(String itomodelCd1) {
		this.itomodelCd1 = itomodelCd1;
	}

	public String getItomodelDurableyears1() {
		return itomodelDurableyears1;
	}

	public void setItomodelDurableyears1(String itomodelDurableyears1) {
		this.itomodelDurableyears1 = itomodelDurableyears1;
	}

	public String getApplicantCls() {
		return applicantCls;
	}

	public void setApplicantCls(String applicantCls) {
		this.applicantCls = applicantCls;
	}

	public String getItomodelLongestyears() {
		return itomodelLongestyears;
	}

	public void setItomodelLongestyears(String itomodelLongestyears) {
		this.itomodelLongestyears = itomodelLongestyears;
	}

}