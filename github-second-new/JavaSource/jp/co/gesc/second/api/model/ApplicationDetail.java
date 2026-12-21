package jp.co.gesc.second.api.model;

import java.util.List;

public class ApplicationDetail {
    //お客様名
    private String applicantkanjiNm;
    //仮承認番号
    private String aplno;
    //ストアコート
    private String storeCd;
    //ストア名
    private String storeNm;
    //代表物件
    private String propertyNm;
    //台数
    private String propertyNum;
    //入替区分
    private String moukei;
    //取引種類
    private String styleNo;
    //月額
    private String numGetGak;
    //物件価額
    private String numBknGak;
    //総額
    private String numSoGak;
    //物件価格合計
    private String aplAmt;
    //支払回数
    private String collectionTimes;
    //契約条件
    private String conditionComment;
    //コメント
    private String salesComment;
    private String monthlyFlag;
    //ユニークコード
    private Long numSeq;
    //法人呼称前後区分
    private String ankhokozgkbn;
    //名称
    private String knjcodename;
    //契約者住所市区以下
    private String address;
    //契約者電話番号
    private String phoneNo;
    //ストア担当
    private String storeOperator;

    private List<Product> product;
	//申込者氏名カナ
	private String applicantkanaNm;
	//申込者氏名漢字
	private String applicantKana;
	//法人呼称区分
	private String corporatedesignationCls;
	//郵便番号
	private String postalCd;
	//市町村コード
	private String municipalityCd;
	//市町村名称漢字
	private String municipalityKanjiNm;
	
	// add by ld 2018.03.12 SMART SECOND引用対応  Start
	//顧客番号/取引先CD
	private String ankkokno;
	//契約者住所カナ
	private String municipalityKanaNm;
	//契約者住所カナ
    private String addresskanadeteilNm;
    //法人番号
    private String corporationNumber;
    // add by ld 2018.03.12 SMART SECOND引用対応  End
    
    public String getApplicantkanjiNm() {
        return applicantkanjiNm;
    }
    public void setApplicantkanjiNm(String applicantkanjiNm) {
        this.applicantkanjiNm = applicantkanjiNm;
    }
    public String getAplno() {
        return aplno;
    }
    public void setAplno(String aplno) {
        this.aplno = aplno;
    }
    public String getStoreCd() {
        return storeCd;
    }
    public void setStoreCd(String storeCd) {
        this.storeCd = storeCd;
    }
    public String getStoreNm() {
        return storeNm;
    }
    public void setStoreNm(String storeNm) {
        this.storeNm = storeNm;
    }
    public String getPropertyNm() {
        return propertyNm;
    }
    public void setPropertyNm(String propertyNm) {
        this.propertyNm = propertyNm;
    }
    public String getPropertyNum() {
        return propertyNum;
    }
    public void setPropertyNum(String propertyNum) {
        this.propertyNum = propertyNum;
    }
    public String getMoukei() {
        return moukei;
    }
    public void setMoukei(String moukei) {
        this.moukei = moukei;
    }
    public String getStyleNo() {
        return styleNo;
    }
    public void setStyleNo(String styleNo) {
        this.styleNo = styleNo;
    }
    public String getNumGetGak() {
        return numGetGak;
    }
    public void setNumGetGak(String numGetGak) {
        this.numGetGak = numGetGak;
    }
    public String getNumBknGak() {
        return numBknGak;
    }
    public void setNumBknGak(String numBknGak) {
        this.numBknGak = numBknGak;
    }
    public String getNumSoGak() {
        return numSoGak;
    }
    public void setNumSoGak(String numSoGak) {
        this.numSoGak = numSoGak;
    }
    public String getAplAmt() {
        return aplAmt;
    }
    public void setAplAmt(String aplAmt) {
        this.aplAmt = aplAmt;
    }
    public String getCollectionTimes() {
        return collectionTimes;
    }
    public void setCollectionTimes(String collectionTimes) {
        this.collectionTimes = collectionTimes;
    }
    public String getConditionComment() {
        return conditionComment;
    }
    public void setConditionComment(String conditionComment) {
        this.conditionComment = conditionComment;
    }
    public String getSalesComment() {
        return salesComment;
    }
    public void setSalesComment(String salesComment) {
        this.salesComment = salesComment;
    }
    public String getMonthlyFlag() {
        return monthlyFlag;
    }
    public void setMonthlyFlag(String monthlyFlag) {
        this.monthlyFlag = monthlyFlag;
    }
    public List<Product> getProduct() {
        return product;
    }
    public void setProduct(List<Product> product) {
        this.product = product;
    }
    /**
     * @return numSeq
     */
    public Long getNumSeq() {
        return numSeq;
    }
    /**
     * @param numSeq セットする numSeq
     */
    public void setNumSeq(Long numSeq) {
        this.numSeq = numSeq;
    }
	public String getAnkhokozgkbn() {
		return ankhokozgkbn;
	}
	public void setAnkhokozgkbn(String ankhokozgkbn) {
		this.ankhokozgkbn = ankhokozgkbn;
	}
	public String getKnjcodename() {
		return knjcodename;
	}
	public void setKnjcodename(String knjcodename) {
		this.knjcodename = knjcodename;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getPhoneNo() {
		return phoneNo;
	}
	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}
	public String getStoreOperator() {
		return storeOperator;
	}
	public void setStoreOperator(String storeOperator) {
		this.storeOperator = storeOperator;
	}
	public String getApplicantkanaNm() {
		return applicantkanaNm;
	}
	public void setApplicantkanaNm(String applicantkanaNm) {
		this.applicantkanaNm = applicantkanaNm;
	}
	public String getApplicantKana() {
		return applicantKana;
	}
	public void setApplicantKana(String applicantKana) {
		this.applicantKana = applicantKana;
	}
	public String getCorporatedesignationCls() {
		return corporatedesignationCls;
	}
	public void setCorporatedesignationCls(String corporatedesignationCls) {
		this.corporatedesignationCls = corporatedesignationCls;
	}
	public String getPostalCd() {
		return postalCd;
	}
	public void setPostalCd(String postalCd) {
		this.postalCd = postalCd;
	}
	public String getMunicipalityCd() {
		return municipalityCd;
	}
	public void setMunicipalityCd(String municipalityCd) {
		this.municipalityCd = municipalityCd;
	}
	public String getMunicipalityKanjiNm() {
		return municipalityKanjiNm;
	}
	public void setMunicipalityKanjiNm(String municipalityKanjiNm) {
		this.municipalityKanjiNm = municipalityKanjiNm;
	}
	// add by ld 2018.03.12 SMART SECOND引用対応  Start
	public String getAnkkokno() {
		return ankkokno;
	}
	public void setAnkkokno(String ankkokno) {
		this.ankkokno = ankkokno;
	}
	public String getMunicipalityKanaNm() {
		return municipalityKanaNm;
	}
	public void setMunicipalityKanaNm(String municipalityKanaNm) {
		this.municipalityKanaNm = municipalityKanaNm;
	}
	public String getAddresskanadeteilNm() {
		return addresskanadeteilNm;
	}
	public void setAddresskanadeteilNm(String addresskanadeteilNm) {
		this.addresskanadeteilNm = addresskanadeteilNm;
	}
	public String getCorporationNumber() {
		return corporationNumber;
	}
	public void setCorporationNumber(String corporationNumber) {
		this.corporationNumber = corporationNumber;
	}
	// add by ld 2018.03.12 SMART SECOND引用対応  End

	
}
