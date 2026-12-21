package jp.co.gesc.second.valueobject;

import java.io.Serializable;

import jp.co.gesc.base.constant.SystemConstant;

/**
*
* File Name: A007VO.java (申込内容一覧照会)
*　　　　 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2010/08/05 07:19:37 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.3 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15		WangJiaQiang		新規作成
*	1.1		2010/7/30		SunPeng		SECOND申込内容照会備考表示不具合
*	1.2		2012/9/27		Jiangmq		GEA_SECOND改善
*   1.3		2014/05/29		SunJiaYang	GEA3_SECOND No.27:申込コメント・納品予定日を追加します
**/

public class A007VO implements Serializable {
	
	private String ankSessionId;
	
	private String ankKey;
	
	private String ankRequestYmdHms;
	
	private String ankRequestNameKana;
	
	private String ankRequestNameKanji;
	
	private String knjStatus;
	
	private String ankRequestYmd;
	
	private String knjRequestName;
	
	private String knjShoHin;
	
	private String numRequestKin;
	
	private String knjSeido;
	
	private String knjStrTanTo;
	
	private String knjBiko;
	
	private String knjKinmuName;
	
	private String requestMonth;
	
	private String maxRows;
	
	private String seiRiNo;
	
	private String webMouNo;
	
	private String propertyNum;
	
	private String propertyNumNew;
	
	private String collectTimes;
	// 月額リース料
	private String monthAmt;
	// 金額/支払総額
	private String moneyAmt;
	
	//取引先CD
	private String partners_cd;
	
	//呼称（前・後） 区分CD
	private String corporatedesignationba_cls;
	
	//呼称（前・後） 区分
	private String corporatedesignationba;
	
	//法人呼称CD
	private String corporatedesignation_cls;
	
	//法人呼称
	private String corporatedesignation;
	
	//法人名
	private String applicantKanji_nm;
	
	//法人名（フリガナ）
	private String applicantKana_nm;
	
	//代表電話番号
	private String phone_no;
	
	//郵便番号
	private String postal_cd;
	
	//住所
	private String addressKanji_nm;
	
	//住所
	private String municipality_kanji_nm;
	
	//以下住所
	private String addressKanjiDetail_nm;
	
	//住所（フリガナ）
	private String addressKana_nm;
	
	//住所（フリガナ）
	private String municipality_kana_nm;
	
	//以下住所（フリガナ）
	private String addressKanaDetail_nm;
	
	//ITO取引先コード
	private String applicant_no;
	
	//市区コード
	private String shikucd;
	
	//本社コード
	private String sum_cd;
	
	//個人法人区分フラグ
	private String individualCorporationflg;
	
	/** 検索用注文予定番号 */
	private String ankTyumonNo;
	
	private String ankUserId;
//	契約書出力可能
	private String ankContractOutput = "";
//	契約書作成可否
	private String ankContractOutputflg = "";
	//申込変更可否
	private String ankUpdateflg = "";
	// ADD BY HUDONG FOR SBK[0006100058] START
	/**受付方法*/
	private String ankUkehou = "";
	
	/**備考初期値*/	
	private String orgKnjBiko = "";
	
	//ADD BY SUNJIAYANG 2014/05/29 FOR GEA3_SECOND No.27:申込コメント・納品予定日を追加します START
	/* 納品予定日 */
	private String nouDt = "";
	
	/* コメント */
	private String busCmt = "";
	
	/**
	 * @return busCmt
	 */
	public String getBusCmt() {
		return busCmt;
	}

	/**
	 * @param busCmt 設定する busCmt
	 */
	public void setBusCmt(String busCmt) {
		this.busCmt = busCmt;
	}

	/**
	 * @return nouDt
	 */
	public String getNouDt() {
		return nouDt;
	}

	/**
	 * @param nouDt 設定する nouDt
	 */
	public void setNouDt(String nouDt) {
		this.nouDt = nouDt;
	}
	//ADD BY SUNJIAYANG 2014/05/29 FOR GEA3_SECOND No.27:申込コメント・納品予定日を追加します END
	// 20160912 Add by YinDedong for FX注文書対応 Start
	// FX注文書発行フラグ
	private String fxOrderFileFlag = "";
	// 注文書状況
	private String fxOrderFileStatus = "";
	
	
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
	 * @return the fxOrderFileFlag
	 */
	public String getFxOrderFileFlag() {
		return fxOrderFileFlag;
	}

	/**
	 * @param fxOrderFileFlag the fxOrderFileFlag to set
	 */
	public void setFxOrderFileFlag(String fxOrderFileFlag) {
		this.fxOrderFileFlag = fxOrderFileFlag;
	}
	// 20160912 Add by YinDedong for FX注文書対応 End

	/**
	 * @return the orgKnjBiko
	 */
	public String getOrgKnjBiko() {
		if (orgKnjBiko == null) {
			return "";
		}
		return orgKnjBiko.trim();
	}
	/**
	 * @param orgKnjBiko the orgKnjBiko to set
	 */
	public void setOrgKnjBiko(String orgKnjBiko) {
		this.orgKnjBiko = orgKnjBiko;
	}
	/**
	 * @return the ankUkehou
	 */
	public String getAnkUkehou() {
		return ankUkehou;
	}
	/**
	 * @param ankUkehou the ankUkehou to set
	 */
	public void setAnkUkehou(String ankUkehou) {
		this.ankUkehou = ankUkehou;
	}	
	
	// ADD BY HUDONG FOR SBK[0006100058] END	
	
	/** 検索用注文予定番号 */
	public String getAnkTyumonNo() {
		return ankTyumonNo;
	}
	/** 検索用注文予定番号 */
	public void setAnkTyumonNo(String ankTyumonNo) {
		this.ankTyumonNo = ankTyumonNo;
	}
	
	public String getSeiRiNo() {
		return seiRiNo;
	}

	public void setSeiRiNo(String seiRiNo) {
		this.seiRiNo = seiRiNo;
	}

	public String getWebMouNo() {
		return webMouNo;
	}

	public void setWebMouNo(String webMouNo) {
		this.webMouNo = webMouNo;
	}

	public String getMaxRows() {
		return maxRows;
	}

	public void setMaxRows(String maxRows) {
		this.maxRows = maxRows;
	}

	public String getRequestMonth() {
		return requestMonth;
	}

	public void setRequestMonth(String requestMonth) {
		this.requestMonth = requestMonth;
	}

	public String getAnkKey() {
		return ankKey;
	}

	public void setAnkKey(String ankKey) {
		this.ankKey = ankKey;
	}

	public String getAnkRequestNameKana() {
		return ankRequestNameKana;
	}

	public void setAnkRequestNameKana(String ankRequestNameKana) {
		this.ankRequestNameKana = ankRequestNameKana;
	}

	public String getAnkRequestYmd() {
		return ankRequestYmd;
	}

	public void setAnkRequestYmd(String ankRequestYmd) {
		this.ankRequestYmd = ankRequestYmd;
	}

	public String getAnkRequestYmdHms() {
		return ankRequestYmdHms;
	}

	public void setAnkRequestYmdHms(String ankRequestYmdHms) {
		this.ankRequestYmdHms = ankRequestYmdHms;
	}

	public String getAnkSessionId() {
		return ankSessionId;
	}

	public void setAnkSessionId(String ankSessionId) {
		this.ankSessionId = ankSessionId;
	}

	public String getKnjBiko() {
		
		// ADD BY HUDONG FOR SBK[0006100058] START
		// 受付方法=6の場合に
		if (SystemConstant.ANKUKEHOU_WEB.equals(this.getAnkUkehou())) {
			// 「（web受付分）」 + 備考欄表示内容
			knjBiko = SystemConstant.WEB_UKEHOU_NAME+this.getOrgKnjBiko();
		//Add by SunPeng for SECOND申込内容照会備考表示不具合 --Start
		}else{
			//備考欄表示内容
			knjBiko = this.getOrgKnjBiko();
		//Add by SunPeng for SECOND申込内容照会備考表示不具合 --End
		}
		// ADD BY HUDONG FOR SBK[0006100058] END
		return knjBiko;
	}

	public void setKnjBiko(String knjBiko) {
		this.knjBiko = knjBiko;
	}

	public String getKnjKinmuName() {
		return knjKinmuName;
	}

	public void setKnjKinmuName(String knjKinmuName) {
		this.knjKinmuName = knjKinmuName;
	}

	public String getKnjRequestName() {
		return knjRequestName;
	}

	public void setKnjRequestName(String knjRequestName) {
		this.knjRequestName = knjRequestName;
	}

	public String getKnjSeido() {
		return knjSeido;
	}

	public void setKnjSeido(String knjSeido) {
		this.knjSeido = knjSeido;
	}

	public String getKnjShoHin() {
		return knjShoHin;
	}

	public void setKnjShoHin(String knjShoHin) {
		this.knjShoHin = knjShoHin;
	}

	public String getKnjStatus() {
		return knjStatus;
	}

	public void setKnjStatus(String knjStatus) {
		this.knjStatus = knjStatus;
	}

	public String getKnjStrTanTo() {
		return knjStrTanTo;
	}

	public void setKnjStrTanTo(String knjStrTanTo) {
		this.knjStrTanTo = knjStrTanTo;
	}

	public String getNumRequestKin() {
		return numRequestKin;
	}

	public void setNumRequestKin(String numRequestKin) {
		this.numRequestKin = numRequestKin;
	}
	public String getCollectTimes() {
		return collectTimes;
	}
	public void setCollectTimes(String collectTimes) {
		this.collectTimes = collectTimes;
	}
	public String getPropertyNum() {
		return propertyNum;
	}
	public void setPropertyNum(String propertyNum) {
		this.propertyNum = propertyNum;
	}
	public String getAnkContractOutput() {
		return ankContractOutput;
	}
	public void setAnkContractOutput(String ankContractOutput) {
		this.ankContractOutput = ankContractOutput;
	}
	public String getAnkUserId() {
		return ankUserId;
	}
	public void setAnkUserId(String ankUserId) {
		this.ankUserId = ankUserId;
	}
	public String getAnkContractOutputflg() {
		return ankContractOutputflg;
	}
	public void setAnkContractOutputflg(String ankContractOutputflg) {
		this.ankContractOutputflg = ankContractOutputflg;
	}
	public String getAnkUpdateflg() {
		return ankUpdateflg;
	}
	public void setAnkUpdateflg(String ankUpdateflg) {
		this.ankUpdateflg = ankUpdateflg;
	}
	public String getMonthAmt() {
		return monthAmt;
	}
	public void setMonthAmt(String monthAmt) {
		this.monthAmt = monthAmt;
	}
	public String getCorporatedesignation() {
		return corporatedesignation;
	}
	public void setCorporatedesignation(String corporatedesignation) {
		this.corporatedesignation = corporatedesignation;
	}
	public String getCorporatedesignation_cls() {
		return corporatedesignation_cls;
	}
	public void setCorporatedesignation_cls(String corporatedesignation_cls) {
		this.corporatedesignation_cls = corporatedesignation_cls;
	}
	public String getCorporatedesignationba() {
		return corporatedesignationba;
	}
	public void setCorporatedesignationba(String corporatedesignationba) {
		this.corporatedesignationba = corporatedesignationba;
	}
	public String getCorporatedesignationba_cls() {
		return corporatedesignationba_cls;
	}
	public void setCorporatedesignationba_cls(String corporatedesignationba_cls) {
		this.corporatedesignationba_cls = corporatedesignationba_cls;
	}
	public String getMunicipality_kana_nm() {
		return municipality_kana_nm;
	}
	public void setMunicipality_kana_nm(String municipality_kana_nm) {
		this.municipality_kana_nm = municipality_kana_nm;
	}
	public String getMunicipality_kanji_nm() {
		return municipality_kanji_nm;
	}
	public void setMunicipality_kanji_nm(String municipality_kanji_nm) {
		this.municipality_kanji_nm = municipality_kanji_nm;
	}
	public String getPartners_cd() {
		return partners_cd;
	}
	public void setPartners_cd(String partners_cd) {
		this.partners_cd = partners_cd;
	}
	public String getPhone_no() {
		return phone_no;
	}
	public void setPhone_no(String phone_no) {
		this.phone_no = phone_no;
	}
	public String getPostal_cd() {
		return postal_cd;
	}
	public void setPostal_cd(String postal_cd) {
		this.postal_cd = postal_cd;
	}
	public String getAddressKanaDetail_nm() {
		return addressKanaDetail_nm;
	}
	public void setAddressKanaDetail_nm(String addressKanaDetail_nm) {
		this.addressKanaDetail_nm = addressKanaDetail_nm;
	}
	public String getAddressKanjiDetail_nm() {
		return addressKanjiDetail_nm;
	}
	public void setAddressKanjiDetail_nm(String addressKanjiDetail_nm) {
		this.addressKanjiDetail_nm = addressKanjiDetail_nm;
	}
	public String getApplicant_no() {
		return applicant_no;
	}
	public void setApplicant_no(String applicant_no) {
		this.applicant_no = applicant_no;
	}
	public String getApplicantKana_nm() {
		return applicantKana_nm;
	}
	public void setApplicantKana_nm(String applicantKana_nm) {
		this.applicantKana_nm = applicantKana_nm;
	}
	public String getApplicantKanji_nm() {
		return applicantKanji_nm;
	}
	public void setApplicantKanji_nm(String applicantKanji_nm) {
		this.applicantKanji_nm = applicantKanji_nm;
	}
	public String getShikucd() {
		return shikucd;
	}
	public void setShikucd(String shikucd) {
		this.shikucd = shikucd;
	}
	public String getMoneyAmt() {
		return moneyAmt;
	}
	public void setMoneyAmt(String moneyAmt) {
		this.moneyAmt = moneyAmt;
	}
	public String getAnkRequestNameKanji() {
		return ankRequestNameKanji;
	}
	public void setAnkRequestNameKanji(String ankRequestNameKanji) {
		this.ankRequestNameKanji = ankRequestNameKanji;
	}
	public String getPropertyNumNew() {
		return propertyNumNew;
	}
	public void setPropertyNumNew(String propertyNumNew) {
		this.propertyNumNew = propertyNumNew;
	}
	public String getAddressKana_nm() {
		return addressKana_nm;
	}
	public void setAddressKana_nm(String addressKana_nm) {
		this.addressKana_nm = addressKana_nm;
	}
	public String getAddressKanji_nm() {
		return addressKanji_nm;
	}
	public void setAddressKanji_nm(String addressKanji_nm) {
		this.addressKanji_nm = addressKanji_nm;
	}
	public String getSum_cd() {
		return sum_cd;
	}
	public void setSum_cd(String sum_cd) {
		this.sum_cd = sum_cd;
	}
	public String getIndividualCorporationflg() {
		return individualCorporationflg;
	}
	public void setIndividualCorporationflg(String individualCorporationflg) {
		this.individualCorporationflg = individualCorporationflg;
	}

	
	

}
