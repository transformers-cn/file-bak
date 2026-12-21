package jp.co.gesc.second.api.model;

public class Product {
    private String itomodelCd;        //(新規・更新)物件コード
    private String propertyNm;   //(新規・更新)物件名
    private String propertyNum;         //(新規・更新)台数

    private String makerNm;      //(       更新)メーカー名
    private String propertymodel;       //(       更新)型式
    private String propertyprice;      //(       更新)単価
    private String manufacturingNo;     //(       更新)製造番号
    private String instalationplaceCls;    //(       更新)設置先区分
    private String instalationpostalCd;       //(       更新)郵便番号1
    private String instalationmunicipalityCd;   //(       更新)市区町村コード
    private String instalationlocationdetailNm;        //(       更新)以下名（漢字）


    /**
     * @return itomodelCd
     */
    public String getItomodelCd() {
        return itomodelCd;
    }
    /**
     * @param itomodelCd セットする itomodelCd
     */
    public void setItomodelCd(String itomodelCd) {
        this.itomodelCd = itomodelCd;
    }
    /**
     * @return propertyNm
     */
    public String getPropertyNm() {
        return propertyNm;
    }
    /**
     * @param propertyNm セットする propertyNm
     */
    public void setPropertyNm(String propertyNm) {
        this.propertyNm = propertyNm;
    }
    /**
     * @return propertyNum
     */
    public String getPropertyNum() {
        return propertyNum;
    }
    /**
     * @param propertyNum セットする propertyNum
     */
    public void setPropertyNum(String propertyNum) {
        this.propertyNum = propertyNum;
    }
    /**
     * @return makerNm
     */
    public String getMakerNm() {
        return makerNm;
    }
    /**
     * @param makerNm セットする makerNm
     */
    public void setMakerNm(String makerNm) {
        this.makerNm = makerNm;
    }
    /**
     * @return propertymodel
     */
    public String getPropertymodel() {
        return propertymodel;
    }
    /**
     * @param propertymodel セットする propertymodel
     */
    public void setPropertymodel(String propertymodel) {
        this.propertymodel = propertymodel;
    }
    /**
     * @return propertyprice
     */
    public String getPropertyprice() {
        return propertyprice;
    }
    /**
     * @param propertyprice セットする propertyprice
     */
    public void setPropertyprice(String propertyprice) {
        this.propertyprice = propertyprice;
    }
    /**
     * @return manufacturingNo
     */
    public String getManufacturingNo() {
        return manufacturingNo;
    }
    /**
     * @param manufacturingNo セットする manufacturingNo
     */
    public void setManufacturingNo(String manufacturingNo) {
        this.manufacturingNo = manufacturingNo;
    }
    /**
     * @return instalationplaceCls
     */
    public String getInstalationplaceCls() {
        return instalationplaceCls;
    }
    /**
     * @param instalationplaceCls セットする instalationplaceCls
     */
    public void setInstalationplaceCls(String instalationplaceCls) {
        this.instalationplaceCls = instalationplaceCls;
    }
    /**
     * @return instalationpostalCd
     */
    public String getInstalationpostalCd() {
        return instalationpostalCd;
    }
    /**
     * @param instalationpostalCd セットする instalationpostalCd
     */
    public void setInstalationpostalCd(String instalationpostalCd) {
        this.instalationpostalCd = instalationpostalCd;
    }
    /**
     * @return instalationmunicipalityCd
     */
    public String getInstalationmunicipalityCd() {
        return instalationmunicipalityCd;
    }
    /**
     * @param instalationmunicipalityCd セットする instalationmunicipalityCd
     */
    public void setInstalationmunicipalityCd(String instalationmunicipalityCd) {
        this.instalationmunicipalityCd = instalationmunicipalityCd;
    }
    /**
     * @return instalationlocationdetailNm
     */
    public String getInstalationlocationdetailNm() {
        return instalationlocationdetailNm;
    }
    /**
     * @param instalationlocationdetailNm セットする instalationlocationdetailNm
     */
    public void setInstalationlocationdetailNm(String instalationlocationdetailNm) {
        this.instalationlocationdetailNm = instalationlocationdetailNm;
    }


}
