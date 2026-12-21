package jp.co.gesc.second.api.model;

public class Address {
    private String zip;
    private String stateCode;
    private String stateName;
    private String cityCode;
    private String cityName;
    private String address;

    private String ankShikucd;
    private String ankMckana;
    private String ankTDkana;
    private String ankSKkana;

    private String knjTDkanji;
    private String knjSKkanji;
    private String jisCityCode;
    
    // add by ld 2018.03.12 SMART SECOND引用対応  Start
    //都道府県カナ地名
    private String stateNameKana;
    //市区郡町村カナ地名
    private String cityNameKana;
    // add by ld 2018.03.12 SMART SECOND引用対応  End

    public String getZip() {
        return zip;
    }
    public void setZip(String zip) {
        this.zip = zip;
    }
    public String getStateCode() {
        return stateCode;
    }
    public void setStateCode(String stateCode) {
        this.stateCode = stateCode;
    }
    public String getStateName() {
        return stateName;
    }
    public void setStateName(String stateName) {
        this.stateName = stateName;
    }
    public String getCityCode() {
        return cityCode;
    }
    public void setCityCode(String cityCode) {
        this.cityCode = cityCode;
    }
    public String getCityName() {
        return cityName;
    }
    public void setCityName(String cityName) {
        this.cityName = cityName;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    /**
     * @return ankMckana
     */
    public String getAnkMckana() {
        return ankMckana;
    }
    /**
     * @param ankMckana セットする ankMckana
     */
    public void setAnkMckana(String ankMckana) {
        this.ankMckana = ankMckana;
    }
    /**
     * @return ankShikucd
     */
    public String getAnkShikucd() {
        return ankShikucd;
    }
    /**
     * @param ankShikucd セットする ankShikucd
     */
    public void setAnkShikucd(String ankShikucd) {
        this.ankShikucd = ankShikucd;
    }
    /**
     * @return ankTDkana
     */
    public String getAnkTDkana() {
        return ankTDkana;
    }
    /**
     * @param ankTDkana セットする ankTDkana
     */
    public void setAnkTDkana(String ankTDkana) {
        this.ankTDkana = ankTDkana;
    }
    /**
     * @return ankSKkana
     */
    public String getAnkSKkana() {
        return ankSKkana;
    }
    /**
     * @param ankSKkana セットする ankSKkana
     */
    public void setAnkSKkana(String ankSKkana) {
        this.ankSKkana = ankSKkana;
    }
    /**
     * @return knjTDkanji
     */
    public String getKnjTDkanji() {
        return knjTDkanji;
    }
    /**
     * @param knjTDkanji セットする knjTDkanji
     */
    public void setKnjTDkanji(String knjTDkanji) {
        this.knjTDkanji = knjTDkanji;
    }
    /**
     * @return knjSKkanji
     */
    public String getKnjSKkanji() {
        return knjSKkanji;
    }
    /**
     * @param knjSKkanji セットする knjSKkanji
     */
    public void setKnjSKkanji(String knjSKkanji) {
        this.knjSKkanji = knjSKkanji;
    }
	public String getJisCityCode() {
		return jisCityCode;
	}
	public void setJisCityCode(String jisCityCode) {
		this.jisCityCode = jisCityCode;
	}
	// add by ld 2018.03.12 SMART SECOND引用対応  Start
	public String getStateNameKana() {
		return stateNameKana;
	}
	public void setStateNameKana(String stateNameKana) {
		this.stateNameKana = stateNameKana;
	}
	public String getCityNameKana() {
		return cityNameKana;
	}
	public void setCityNameKana(String cityNameKana) {
		this.cityNameKana = cityNameKana;
	}
	// add by ld 2018.03.12 SMART SECOND引用対応  End

}
