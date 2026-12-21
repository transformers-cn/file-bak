package jp.co.smfl.second.dto;

public class StoreInfoDto {
    private String storeCode            ;// ストアコード
    private String storeName            ;// ストア漢字名（カナ名）
    private String storeBranchName      ;// ストア漢字名（カナ名）
    private String storeTradeType        ;// 取引区分（引受書有無）
    private String storeSecondkbn        ;// ＳＥＣＯＮＤ利用区分
    private String storeCancelDate        ;// 取消日
    private String storeCancelReason    ;// 取消理由コード
    private String storeCancelFlg    ;       // 取消理由コードフラグ
    private String storeCall            ;// 法人呼称区分
    private String storeCallAround        ;// 法人呼称前後区分
    private String storeCodeParent        ;// 本店コード
    private String storeGupFlg            ;// GU フラグ（0:権限なし/1:あり）
    private String storeFxFlag            ;// IPチェック（０：FX以外、1：FX）
    private String contactCode            ;// 担当者コード
    private String contactDeptCode        ;// 部課コード
    private String contactOfficePhone    ;// オフィス電話番号
    private String contactMobilePhone    ;// 携帯電話
    private String contactName            ;// 担当者漢字名（カナ名）
    private String contactMail            ;// PCメール（携帯電話Mail）
    private String contactPhoto        ;// 写真イメージファイル名
    private String contactDisplay        ;// 表示フラグ
    private String contactDeptName        ;// 営業所漢字名（カナ名）
    private String storeSmartSecondKbn;    //SmartSecond利用区分
    private String ankIpAppKbn;            //IPアプリ区分
    // add by ld 2018.12.17 Web Smart Second対応 Start
    private String storeWebSmartSecondKbn;   //WebSmartSecond利用区分
    // add by ld 2018.12.17 Web Smart Second対応 End
    // add by wangwm 2018.11.15 大和冷機対応  Start
    private String storeSendRecordFlag;         // 書類送信履歴機能 使用可:1 使用不可:0
    // add by wangwm 2018.11.15 大和冷機対応   End
    //add 20190321 by liu ali 統合対応 Start
    private String groupCode;     
    /**
     * @return ankGroupCode
     */
    public String getGroupCode() {
        return groupCode;
    }
    /**
     * @param ankGroupCode セットする ankGroupCode
     */
    public void setGroupCode(String groupCode) {
        this.groupCode = groupCode;
    }
    //add 20190321 by liu ali 統合対応 End
    // add 20191025 by LD 1DayPassword翌日の認証対応 Start
    private String secondNinSyouFlg;
    public String getSecondNinSyouFlg() {
		return secondNinSyouFlg;
	}
	public void setSecondNinSyouFlg(String secondNinSyouFlg) {
		this.secondNinSyouFlg = secondNinSyouFlg;
	}
	// add 20191025 by LD 1DayPassword翌日の認証対応 End
    /**
     * @return storeCode
     */
    public String getStoreCode() {
        return storeCode;
    }
    /**
     * @param storeCode セットする storeCode
     */
    public void setStoreCode(String storeCode) {
        this.storeCode = storeCode;
    }
    /**
     * @return storeName
     */
    public String getStoreName() {
        return storeName;
    }
    /**
     * @param storeName セットする storeName
     */
    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }
    /**
     * @return storeTradeType
     */
    public String getStoreTradeType() {
        return storeTradeType;
    }
    /**
     * @param storeTradeType セットする storeTradeType
     */
    public void setStoreTradeType(String storeTradeType) {
        this.storeTradeType = storeTradeType;
    }
    /**
     * @return storeSecondkbn
     */
    public String getStoreSecondkbn() {
        return storeSecondkbn;
    }
    /**
     * @param storeSecondkbn セットする storeSecondkbn
     */
    public void setStoreSecondkbn(String storeSecondkbn) {
        this.storeSecondkbn = storeSecondkbn;
    }
    /**
     * @return storeCancelDate
     */
    public String getStoreCancelDate() {
        return storeCancelDate;
    }
    /**
     * @param storeCancelDate セットする storeCancelDate
     */
    public void setStoreCancelDate(String storeCancelDate) {
        this.storeCancelDate = storeCancelDate;
    }
    /**
     * @return storeCancelReason
     */
    public String getStoreCancelReason() {
        return storeCancelReason;
    }
    /**
     * @param storeCancelReason セットする storeCancelReason
     */
    public void setStoreCancelReason(String storeCancelReason) {
        this.storeCancelReason = storeCancelReason;
    }
    /**
     * @return storeCall
     */
    public String getStoreCall() {
        return storeCall;
    }
    /**
     * @param storeCall セットする storeCall
     */
    public void setStoreCall(String storeCall) {
        this.storeCall = storeCall;
    }
    /**
     * @return storeCallAround
     */
    public String getStoreCallAround() {
        return storeCallAround;
    }
    /**
     * @param storeCallAround セットする storeCallAround
     */
    public void setStoreCallAround(String storeCallAround) {
        this.storeCallAround = storeCallAround;
    }
    /**
     * @return storeCodeParent
     */
    public String getStoreCodeParent() {
        return storeCodeParent;
    }
    /**
     * @param storeCodeParent セットする storeCodeParent
     */
    public void setStoreCodeParent(String storeCodeParent) {
        this.storeCodeParent = storeCodeParent;
    }
    /**
     * @return storeGupFlg
     */
    public String getStoreGupFlg() {
        return storeGupFlg;
    }
    /**
     * @param storeGupFlg セットする storeGupFlg
     */
    public void setStoreGupFlg(String storeGupFlg) {
        this.storeGupFlg = storeGupFlg;
    }
    /**
     * @return storeFxFlag
     */
    public String getStoreFxFlag() {
        return storeFxFlag;
    }
    /**
     * @param storeFxFlag セットする storeFxFlag
     */
    public void setStoreFxFlag(String storeFxFlag) {
        this.storeFxFlag = storeFxFlag;
    }
    /**
     * @return contactCode
     */
    public String getContactCode() {
        return contactCode;
    }
    /**
     * @param contactCode セットする contactCode
     */
    public void setContactCode(String contactCode) {
        this.contactCode = contactCode;
    }
    /**
     * @return contactDeptCode
     */
    public String getContactDeptCode() {
        return contactDeptCode;
    }
    /**
     * @param contactDeptCode セットする contactDeptCode
     */
    public void setContactDeptCode(String contactDeptCode) {
        this.contactDeptCode = contactDeptCode;
    }
    /**
     * @return contactOfficePhone
     */
    public String getContactOfficePhone() {
        return contactOfficePhone;
    }
    /**
     * @param contactOfficePhone セットする contactOfficePhone
     */
    public void setContactOfficePhone(String contactOfficePhone) {
        this.contactOfficePhone = contactOfficePhone;
    }
    /**
     * @return contactMobilePhone
     */
    public String getContactMobilePhone() {
        return contactMobilePhone;
    }
    /**
     * @param contactMobilePhone セットする contactMobilePhone
     */
    public void setContactMobilePhone(String contactMobilePhone) {
        this.contactMobilePhone = contactMobilePhone;
    }
    /**
     * @return contactName
     */
    public String getContactName() {
        return contactName;
    }
    /**
     * @param contactName セットする contactName
     */
    public void setContactName(String contactName) {
        this.contactName = contactName;
    }
    /**
     * @return contactMail
     */
    public String getContactMail() {
        return contactMail;
    }
    /**
     * @param contactMail セットする contactMail
     */
    public void setContactMail(String contactMail) {
        this.contactMail = contactMail;
    }
    /**
     * @return contactPhoto
     */
    public String getContactPhoto() {
        return contactPhoto;
    }
    /**
     * @param contactPhoto セットする contactPhoto
     */
    public void setContactPhoto(String contactPhoto) {
        this.contactPhoto = contactPhoto;
    }
    /**
     * @return contactDisplay
     */
    public String getContactDisplay() {
        return contactDisplay;
    }
    /**
     * @param contactDisplay セットする contactDisplay
     */
    public void setContactDisplay(String contactDisplay) {
        this.contactDisplay = contactDisplay;
    }
    /**
     * @return contactDeptName
     */
    public String getContactDeptName() {
        return contactDeptName;
    }
    /**
     * @param contactDeptName セットする contactDeptName
     */
    public void setContactDeptName(String contactDeptName) {
        this.contactDeptName = contactDeptName;
    }
    /**
     * @return storeCancelFlg
     */
    public String getStoreCancelFlg() {
        return storeCancelFlg;
    }
    /**
     * @param storeCancelFlg セットする storeCancelFlg
     */
    public void setStoreCancelFlg(String storeCancelFlg) {
        this.storeCancelFlg = storeCancelFlg;
    }
    /**
     * @return storeSmartSecondKbn
     */
    public String getStoreSmartSecondKbn() {
        return storeSmartSecondKbn;
    }
    /**
     * @param storeSmartSecondKbn セットする storeSmartSecondKbn
     */
    public void setStoreSmartSecondKbn(String storeSmartSecondKbn) {
        this.storeSmartSecondKbn = storeSmartSecondKbn;
    }
    /**
     * @return storeBranchName
     */
    public String getStoreBranchName() {
        return storeBranchName;
    }
    /**
     * @param storeBranchName セットする storeBranchName
     */
    public void setStoreBranchName(String storeBranchName) {
        this.storeBranchName = storeBranchName;
    }
	public String getAnkIpAppKbn() {
		return ankIpAppKbn;
	}
	public void setAnkIpAppKbn(String ankIpAppKbn) {
		this.ankIpAppKbn = ankIpAppKbn;
	}
    // add by ld 2018.12.17 Web Smart Second対応 Start
	public String getStoreWebSmartSecondKbn() {
		return storeWebSmartSecondKbn;
	}
	public void setStoreWebSmartSecondKbn(String storeWebSmartSecondKbn) {
		this.storeWebSmartSecondKbn = storeWebSmartSecondKbn;
	}
    // add by ld 2018.12.17 Web Smart Second対応 End
	// add by wangwm 2018.11.15 大和冷機対応  Start
    public String getStoreSendRecordFlag() {
		return storeSendRecordFlag;
	}
	public void setStoreSendRecordFlag(String storeSendRecordFlag) {
		this.storeSendRecordFlag = storeSendRecordFlag;
	}
	// add by wangwm 2018.11.15 大和冷機対応  End
}
