package jp.co.gesc.second.api.model;

import java.util.List;

public class Application {
    private String aplNo;              //(      更新・再通知)整理番号
    private String storeCd;            //(新規・更新        )ストアコード
    private String storeNm;            //(新規              )ストア名

    private String number;             //(新規              )法人番号
    private String applicantkana;      //(新規              )法人名カナ
    private String applicantkanji;     //(新規              )法人名漢字
    private String corporateCase;      //(新規              )法人呼称区分
    private String corporateCaseBorA;  //(新規              )法人呼称前後区分
    private String tel1;               //(新規              )電話番号
    private String tel2;               //(新規              )電話番号
    private String tel3;               //(新規              )電話番号
    private String postCode;           //(新規              )郵便番号
    private String cityCode;           //(新規              )市区コード
    private String addresskanji;       //(新規              )住所漢字
    private String addresskana;        //(新規              )住所カナ
    private String styleNo;            //(新規・更新        )様式番号
    private String appType;            //(新規              )社入替案件チェック(0:チェックしない 1:チェックした)
    private String discussStatusCode;  //(新規              ) 商談状態
    private String operator;           //(新規              )担当者名
    private String autoFaxNon;         //(新規              )AutoFax有無フラグ
    private String secondComment;      //(新規・            )
    private String monthlyCode;        //(新規・更新        )月額・物件価額区分
    private String moneyAmount;        //(新規・更新        )金額
    private String collectionTimes;    //(新規・更新        )期間

    private String rate;               //(      更新・再通知)料率
    private String salseComment;       //(          ・再通知)
    private String recordVersion;      //(      更新・再通知)申込レコードバージョン
    private String salesRecordversion; //(      更新・再通知)予定管理レコードバージョン
    private String deliveryscheduleDt;              //(      更新        )納品予定日

    private String tdbcd;
    private String dunsNumber;
    private String autofaxButtonStatus;
    
    // add by ld 2018.03.12 SMART SECOND引用対応  Start
    //住所カナ
    private String municipalityKanaNm;
    //住所以下カナ
    private String addresskanadetailNm;
    //住所全名(漢字)
    private String fullAddress;
    //市町村コード
    private String municipalityCd;
    //ITO顧客番号
    private String applicantNo;
  	//取引先CD
    private String partnersCd;
    //本社CD
    private String sumCd;
    // add by ld 2018.03.12 SMART SECOND引用対応  End

    //private String UpdateUserId;       //(      更新・再通知)変更担当者コード
    //private String UpdateUserName;     //(      更新・再通知)変更担当者名

    private List<Product> products;

    /**
     * @return tdbcd
     */
    public String getTdbcd() {
        return tdbcd;
    }

    /**
     * @param tdbcd セットする tdbcd
     */
    public void setTdbcd(String tdbcd) {
        this.tdbcd = tdbcd;
    }


    /**
     * @return dunsNumber
     */
    public String getDunsNumber() {
        return dunsNumber;
    }

    /**
     * @param dunsNumber セットする dunsNumber
     */
    public void setDunsNumber(String dunsNumber) {
        this.dunsNumber = dunsNumber;
    }

    /**
     * @return aplNo
     */
    public String getAplNo() {
        return aplNo;
    }

    /**
     * @param aplNo セットする aplNo
     */
    public void setAplNo(String aplNo) {
        this.aplNo = aplNo;
    }

    /**
     * @return storeCd
     */
    public String getStoreCd() {
        return storeCd;
    }

    /**
     * @param storeCd セットする storeCd
     */
    public void setStoreCd(String storeCd) {
        this.storeCd = storeCd;
    }

    /**
     * @return storeNm
     */
    public String getStoreNm() {
        return storeNm;
    }

    /**
     * @param storeNm セットする storeNm
     */
    public void setStoreNm(String storeNm) {
        this.storeNm = storeNm;
    }

    /**
     * @return number
     */
    public String getNumber() {
        return number;
    }

    /**
     * @param number セットする number
     */
    public void setNumber(String number) {
        this.number = number;
    }

    /**
     * @return applicantkana
     */
    public String getApplicantkana() {
        return applicantkana;
    }

    /**
     * @param applicantkana セットする applicantkana
     */
    public void setApplicantkana(String applicantkana) {
        this.applicantkana = applicantkana;
    }

    /**
     * @return applicantkanji
     */
    public String getApplicantkanji() {
        return applicantkanji;
    }

    /**
     * @param applicantkanji セットする applicantkanji
     */
    public void setApplicantkanji(String applicantkanji) {
        this.applicantkanji = applicantkanji;
    }

    /**
     * @return corporateCase
     */
    public String getCorporateCase() {
        return corporateCase;
    }

    /**
     * @param corporateCase セットする corporateCase
     */
    public void setCorporateCase(String corporateCase) {
        this.corporateCase = corporateCase;
    }

    /**
     * @return corporateCaseBorA
     */
    public String getCorporateCaseBorA() {
        return corporateCaseBorA;
    }

    /**
     * @param corporateCaseBorA セットする corporateCaseBorA
     */
    public void setCorporateCaseBorA(String corporateCaseBorA) {
        this.corporateCaseBorA = corporateCaseBorA;
    }

    /**
     * @return tel1
     */
    public String getTel1() {
        return tel1;
    }

    /**
     * @param tel1 セットする tel1
     */
    public void setTel1(String tel1) {
        this.tel1 = tel1;
    }

    /**
     * @return tel2
     */
    public String getTel2() {
        return tel2;
    }

    /**
     * @param tel2 セットする tel2
     */
    public void setTel2(String tel2) {
        this.tel2 = tel2;
    }

    /**
     * @return tel3
     */
    public String getTel3() {
        return tel3;
    }

    /**
     * @param tel3 セットする tel3
     */
    public void setTel3(String tel3) {
        this.tel3 = tel3;
    }

    /**
     * @return postCode
     */
    public String getPostCode() {
        return postCode;
    }

    /**
     * @param postCode セットする postCode
     */
    public void setPostCode(String postCode) {
        this.postCode = postCode;
    }

    /**
     * @return cityCode
     */
    public String getCityCode() {
        return cityCode;
    }

    /**
     * @param cityCode セットする cityCode
     */
    public void setCityCode(String cityCode) {
        this.cityCode = cityCode;
    }

    /**
     * @return addresskanji
     */
    public String getAddresskanji() {
        return addresskanji;
    }

    /**
     * @param addresskanji セットする addresskanji
     */
    public void setAddresskanji(String addresskanji) {
        this.addresskanji = addresskanji;
    }

    /**
     * @return addresskana
     */
    public String getAddresskana() {
        return addresskana;
    }

    /**
     * @param addresskana セットする addresskana
     */
    public void setAddresskana(String addresskana) {
        this.addresskana = addresskana;
    }

    /**
     * @return styleno
     */
    public String getStyleNo() {
        return styleNo;
    }

    /**
     * @param styleno セットする styleno
     */
    public void setStyleNo(String styleNo) {
        this.styleNo = styleNo;
    }

    /**
     * @return appType
     */
    public String getAppType() {
        return appType;
    }

    /**
     * @param appType セットする appType
     */
    public void setAppType(String appType) {
        this.appType = appType;
    }

    /**
     * @return discussStatusCode
     */
    public String getDiscussStatusCode() {
        return discussStatusCode;
    }

    /**
     * @param discussStatusCode セットする discussStatusCode
     */
    public void setDiscussStatusCode(String discussStatusCode) {
        this.discussStatusCode = discussStatusCode;
    }

    /**
     * @return operator
     */
    public String getOperator() {
        return operator;
    }

    /**
     * @param operator セットする operator
     */
    public void setOperator(String operator) {
        this.operator = operator;
    }

    /**
     * @return autoFaxNon
     */
    public String getAutoFaxNon() {
        return autoFaxNon;
    }

    /**
     * @param autoFaxNon セットする autoFaxNon
     */
    public void setAutoFaxNon(String autoFaxNon) {
        this.autoFaxNon = autoFaxNon;
    }

    /**
     * @return secondComment
     */
    public String getSecondComment() {
        return secondComment;
    }

    /**
     * @param secondComment セットする secondComment
     */
    public void setSecondComment(String secondComment) {
        this.secondComment = secondComment;
    }

    /**
     * @return monthlyCode
     */
    public String getMonthlyCode() {
        return monthlyCode;
    }

    /**
     * @param monthlyCode セットする monthlyCode
     */
    public void setMonthlyCode(String monthlyCode) {
        this.monthlyCode = monthlyCode;
    }

    /**
     * @return moneyAmount
     */
    public String getMoneyAmount() {
        return moneyAmount;
    }

    /**
     * @param moneyAmount セットする moneyAmount
     */
    public void setMoneyAmount(String moneyAmount) {
        this.moneyAmount = moneyAmount;
    }

    /**
     * @return collectionTimes
     */
    public String getCollectionTimes() {
        return collectionTimes;
    }

    /**
     * @param collectionTimes セットする collectionTimes
     */
    public void setCollectionTimes(String collectionTimes) {
        this.collectionTimes = collectionTimes;
    }

    /**
     * @return rate
     */
    public String getRate() {
        return rate;
    }

    /**
     * @param rate セットする rate
     */
    public void setRate(String rate) {
        this.rate = rate;
    }

    /**
     * @return salseComment
     */
    public String getSalseComment() {
        return salseComment;
    }

    /**
     * @param salseComment セットする salseComment
     */
    public void setSalseComment(String salseComment) {
        this.salseComment = salseComment;
    }

    /**
     * @return recordVersion
     */
    public String getRecordVersion() {
        return recordVersion;
    }

    /**
     * @param recordVersion セットする recordVersion
     */
    public void setRecordVersion(String recordVersion) {
        this.recordVersion = recordVersion;
    }

    /**
     * @return salesRecordversion
     */
    public String getSalesRecordversion() {
        return salesRecordversion;
    }

    /**
     * @param salesRecordversion セットする salesRecordversion
     */
    public void setSalesRecordversion(String salesRecordversion) {
        this.salesRecordversion = salesRecordversion;
    }

    /**
     * @return nouDt
     */
    public String getDeliveryscheduleDt() {
        return deliveryscheduleDt;
    }

    /**
     * @param nouDt セットする nouDt
     */
    public void setDeliveryscheduleDt(String deliveryscheduleDt) {
        this.deliveryscheduleDt = deliveryscheduleDt;
    }

    /**
     * @return products
     */
    public List<Product> getProducts() {
        return products;
    }

    /**
     * @param products セットする products
     */
    public void setProducts(List<Product> products) {
        this.products = products;
    }

	public String getAutofaxButtonStatus() {
		return autofaxButtonStatus;
	}

	public void setAutofaxButtonStatus(String autofaxButtonStatus) {
		this.autofaxButtonStatus = autofaxButtonStatus;
	}
    // add by ld 2018.03.12 SMART SECOND引用対応  Start
	public String getMunicipalityKanaNm() {
		return municipalityKanaNm;
	}

	public void setMunicipalityKanaNm(String municipalityKanaNm) {
		this.municipalityKanaNm = municipalityKanaNm;
	}

	public String getAddresskanadetailNm() {
		return addresskanadetailNm;
	}

	public void setAddresskanadetailNm(String addresskanadetailNm) {
		this.addresskanadetailNm = addresskanadetailNm;
	}
	public String getFullAddress() {
		return fullAddress;
	}

	public void setFullAddress(String fullAddress) {
		this.fullAddress = fullAddress;
	}
	public String getMunicipalityCd() {
		return municipalityCd;
	}

	public void setMunicipalityCd(String municipalityCd) {
		this.municipalityCd = municipalityCd;
	}
	public String getApplicantNo() {
		return applicantNo;
	}

	public void setApplicantNo(String applicantNo) {
		this.applicantNo = applicantNo;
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
	// add by ld 2018.03.12 SMART SECOND引用対応  End
}
