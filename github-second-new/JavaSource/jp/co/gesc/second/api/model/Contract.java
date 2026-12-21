package jp.co.gesc.second.api.model;

import java.util.List;

public class Contract {

    //契約番号
    private String contractCode;
    //電話番号
    private String telPhone;
    //契約名
    private String applicantkanji;
    //住所
    private String address;

    //整理番号
    private String no;

    //申込日
    private String applyDate;

    //月額
    private String moneyAmount;
    //期間
    private String collectionTimes;
    //契約日
    private String contractDate;
    //最終年月
    private String lastDate;

    //初回支払日
    //private String firstDate;
    //２回支払日
    //private String secondDate;


    //最新入金日
    private String latestDate;
    //残高
    private String restAmount;

    private String restCollectionTimes;

    private String cntColMtd;

    //未落回数
    private String unColTms;
    //遅延回数
    private String lateColTms;

    //支払
    private String payStatus;
    
    //個人法人区分
    private String ankkohokbn;
    //契約者名表示区分
    private String ankkeinamkbn;
    //屋号
    private String knjyago;
    //ストア名（漢字）
    private String storeName;
    //契約種類
    private String ankKeisyurui;
    //ステータス
    private String ankSts;
    //原契約№
    private String ankgenkeino;
    
    //顧客番号
    private String  ankkokno;
    
    // add by ld 2018.03.12 SMART SECOND引用対応  Start
    //本社CD
    private String ankhonsyacd;
    //ストアコード
    private String ankstrcd;
    //法人呼称
    private String corporateTypeFlg;
    // add by ld 2018.03.12 SMART SECOND引用対応  End
    
    // add by ld 2018.07.25 契約照会の残高と残回数を修正  Start
	//支払日
    private String ankShihabi;
	//想定残高（前）
    private String numSotzanzen;
	//想定残高（後）
    private String numSotzango;
    // add by ld 2018.07.25 契約照会の残高と残回数を修正  End
    private List<ContractProduct> products;

    /**
     * @return payStatus
     */
    public String getPayStatus() {
        return payStatus;
    }
    /**
     * @param payStatus セットする payStatus
     */
    public void setPayStatus(String payStatus) {
        this.payStatus = payStatus;
    }
    /**
     * @return no
     */
    public String getNo() {
        return no;
    }
    /**
     * @param no セットする no
     */
    public void setNo(String no) {
        this.no = no;
    }
    /**
     * @return applyDate
     */
    public String getApplyDate() {
        return applyDate;
    }
    /**
     * @param applyDate セットする applyDate
     */
    public void setApplyDate(String applyDate) {
        this.applyDate = applyDate;
    }
    /**
     * @return contractCode
     */
    public String getContractCode() {
        return contractCode;
    }
    /**
     * @param contractCode セットする contractCode
     */
    public void setContractCode(String contractCode) {
        this.contractCode = contractCode;
    }
    /**
     * @return telPhone
     */
    public String getTelPhone() {
        return telPhone;
    }
    /**
     * @param telPhone セットする telPhone
     */
    public void setTelPhone(String telPhone) {
        this.telPhone = telPhone;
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
     * @return address
     */
    public String getAddress() {
        return address;
    }
    /**
     * @param address セットする address
     */
    public void setAddress(String address) {
        this.address = address;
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
     * @return contractDate
     */
    public String getContractDate() {
        return contractDate;
    }
    /**
     * @param contractDate セットする contractDate
     */
    public void setContractDate(String contractDate) {
        this.contractDate = contractDate;
    }
    /**
     * @return lastDate
     */
    public String getLastDate() {
        return lastDate;
    }
    /**
     * @param lastDate セットする lastDate
     */
    public void setLastDate(String lastDate) {
        this.lastDate = lastDate;
    }

    /**
     * @return restCollectionTimes
     */
    public String getRestCollectionTimes() {
        return restCollectionTimes;
    }
    /**
     * @param restCollectionTimes セットする restCollectionTimes
     */
    public void setRestCollectionTimes(String restCollectionTimes) {
        this.restCollectionTimes = restCollectionTimes;
    }

    /**
     * @return latestDate
     */
    public String getLatestDate() {
        return latestDate;
    }
    /**
     * @param latestDate セットする latestDate
     */
    public void setLatestDate(String latestDate) {
        this.latestDate = latestDate;
    }
    
    public String getCntColMtd() {
		return cntColMtd;
	}
	public void setCntColMtd(String cntColMtd) {
		this.cntColMtd = cntColMtd;
	}
	/**
     * @return restAmount
     */
    public String getRestAmount() {
        return restAmount;
    }
    /**
     * @param restAmount セットする restAmount
     */
    public void setRestAmount(String restAmount) {
        this.restAmount = restAmount;
    }
    /**
     * @return unColTms
     */
    public String getUnColTms() {
        return unColTms;
    }
    /**
     * @param unColTms セットする unColTms
     */
    public void setUnColTms(String unColTms) {
        this.unColTms = unColTms;
    }
    /**
     * @return lateColTms
     */
    public String getLateColTms() {
        return lateColTms;
    }
    /**
     * @param lateColTms セットする lateColTms
     */
    public void setLateColTms(String lateColTms) {
        this.lateColTms = lateColTms;
    }
    /**
	 * @return the ankkohokbn
	 */
	public String getAnkkohokbn() {
		return ankkohokbn;
	}
	/**
	 * @param ankkohokbn the ankkohokbn to set
	 */
	public void setAnkkohokbn(String ankkohokbn) {
		this.ankkohokbn = ankkohokbn;
	}
	/**
	 * @return the ankkeinamkbn
	 */
	public String getAnkkeinamkbn() {
		return ankkeinamkbn;
	}
	/**
	 * @param ankkeinamkbn the ankkeinamkbn to set
	 */
	public void setAnkkeinamkbn(String ankkeinamkbn) {
		this.ankkeinamkbn = ankkeinamkbn;
	}
	/**
	 * @return the knjyago
	 */
	public String getKnjyago() {
		return knjyago;
	}
	/**
	 * @param knjyago the knjyago to set
	 */
	public void setKnjyago(String knjyago) {
		this.knjyago = knjyago;
	}
	public String getStoreName() {
		return storeName;
	}
	public void setStoreName(String storeName) {
		this.storeName = storeName;
	}
	/**
     * @return products
     */
    public List<ContractProduct> getProducts() {
        return products;
    }
    /**
     * @param products セットする products
     */
    public void setProducts(List<ContractProduct> products) {
        this.products = products;
    }
	public String getAnkKeisyurui() {
		return ankKeisyurui;
	}
	public void setAnkKeisyurui(String ankKeisyurui) {
		this.ankKeisyurui = ankKeisyurui;
	}
	public String getAnkSts() {
		return ankSts;
	}
	public void setAnkSts(String ankSts) {
		this.ankSts = ankSts;
	}
	public String getAnkgenkeino() {
		return ankgenkeino;
	}
	public void setAnkgenkeino(String ankgenkeino) {
		this.ankgenkeino = ankgenkeino;
	}
	public String getAnkkokno() {
		return ankkokno;
	}
	public void setAnkkokno(String ankkokno) {
		this.ankkokno = ankkokno;
	}
	// add by ld 2018.03.12 SMART SECOND引用対応  Start
	public String getAnkhonsyacd() {
		return ankhonsyacd;
	}
	public void setAnkhonsyacd(String ankhonsyacd) {
		this.ankhonsyacd = ankhonsyacd;
	}
	public String getAnkstrcd() {
		return ankstrcd;
	}
	public void setAnkstrcd(String ankstrcd) {
		this.ankstrcd = ankstrcd;
	}
	public String getCorporateTypeFlg() {
		return corporateTypeFlg;
	}
	public void setCorporateTypeFlg(String corporateTypeFlg) {
		this.corporateTypeFlg = corporateTypeFlg;
	}
	// add by ld 2018.03.12 SMART SECOND引用対応  End
	// add by ld 2018.07.25 契約照会の残高と残回数を修正  Start
	public String getAnkShihabi() {
		return ankShihabi;
	}
	public void setAnkShihabi(String ankShihabi) {
		this.ankShihabi = ankShihabi;
	}
	public String getNumSotzanzen() {
		return numSotzanzen;
	}
	public void setNumSotzanzen(String numSotzanzen) {
		this.numSotzanzen = numSotzanzen;
	}
	public String getNumSotzango() {
		return numSotzango;
	}
	public void setNumSotzango(String numSotzango) {
		this.numSotzango = numSotzango;
	}
	// add by ld 2018.07.25 契約照会の残高と残回数を修正  End

}
