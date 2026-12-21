package jp.co.smfl.second.dto;

public class AccountDto {


    private String  loginUserId;
    private String  userId;
    private String  userName;
    private String  userDeptName;
    private String  userType;
    private String  userRights;
    private String  accountFlag;


    private String  storeCode;              // ストアコード
    private String  storeName;              // ストア漢字名（カナ名）
    private String  storeSmartSecondkbn;
    private String  leaseFlag;//1:利用できる、以外利用できない
    private String  loanFlag; //1:利用できる、以外利用できない
    private String  contactCode;            // 担当者コード
    private String  contactName;            // 担当者漢字名（カナ名）
    private String  contactDeptCode;        // 部課コード
    private String  contactDeptName;        // 営業所漢字名（カナ名）
    private String  contactMail;            // PCメール（携帯電話Mail）
    private String  contactOfficePhone;     // オフィス電話番号
    private String  contactMobilePhone;     // 携帯電話
    private String  contactFax;
    private String  contactDisplay;         // 表示フラグ
    private byte[] contactPhoto;           // 写真イメージ
    private String storeTradeType;         // 取引区分(引受書有無)
    // add by ld 2018.05.15 社外契約照会対応  Start
    private String contractFlag;         // 契約内容一覧照会(1:利用できる、以外利用できない)
    // add by ld 2018.05.15 社外契約照会対応   End
    // add by wangwm 2018.11.15 大和冷機対応  Start
    private String storeSendRecordFlag;         // 書類送信履歴機能 使用可:1 使用不可:0
    // add by wangwm 2018.11.15 大和冷機対応   End
    // add 20190129 by wangwm 統合対応 Start
    private String nobeFlag; //1:利用できる、以外利用できない 延払
    private String tateFlag; //1:利用できる、以外利用できない 立替払
    // add 20230101 by LD SAM権限反映 Start
    //審査申込
    private String canUseWebmousikomFlag;
    //審査結果
    private String canUseMousikomisyFlag;
    public String getCanUseWebmousikomFlag() {
		return canUseWebmousikomFlag;
	}

	public void setCanUseWebmousikomFlag(String canUseWebmousikomFlag) {
		this.canUseWebmousikomFlag = canUseWebmousikomFlag;
	}
	public String getCanUseMousikomisyFlag() {
		return canUseMousikomisyFlag;
	}

	public void setCanUseMousikomisyFlag(String canUseMousikomisyFlag) {
		this.canUseMousikomisyFlag = canUseMousikomisyFlag;
	}
	// add 20230101 by LD SAM権限反映 End
    //add 20190321 by liu ali 統合対応 Start
    private String groupCode;     
  

    public String getGroupCode() {
        return groupCode;
    }

    public void setGroupCode(String groupCode) {
        this.groupCode = groupCode;
    }
    //add 20190321 by liu ali 統合対応 End
    // add 20191025 by LD 1DayPassword翌日の認証対応 Start
    private String checkFlag;
    
	public String getCheckFlag() {
		return checkFlag;
	}

	public void setCheckFlag(String checkFlag) {
		this.checkFlag = checkFlag;
	}
	// add 20191025 by LD 1DayPassword翌日の認証対応 end
	// add 20201228 by LD 社外：SJ部署以外利用できない Start
	private String storeCancelFlg;

	public String getStoreCancelFlg() {
		return storeCancelFlg;
	}

	public void setStoreCancelFlg(String storeCancelFlg) {
		this.storeCancelFlg = storeCancelFlg;
	}

	// add 20201228 by LD 社外：SJ部署以外利用できない End
    public String getNobeFlag() {
		return nobeFlag;
	}
	public void setNobeFlag(String nobeFlag) {
		this.nobeFlag = nobeFlag;
	}
	public String getTateFlag() {
		return tateFlag;
	}
	public void setTateFlag(String tateFlag) {
		this.tateFlag = tateFlag;
	}
	// add 20190129 by wangwm 統合対応 End
	/**
     * @return loginUserId
     */
    public String getLoginUserId() {
        return loginUserId;
    }
	/**
     * @param loginUserId セットする loginUserId
     */
    public void setLoginUserId(String loginUserId) {
        this.loginUserId = loginUserId;
    }
    /**
     * @return userId
     */
    public String getUserId() {
        return userId;
    }
    /**
     * @param userId セットする userId
     */
    public void setUserId(String userId) {
        this.userId = userId;
    }
    /**
     * @return userName
     */
    public String getUserName() {
        return userName;
    }
    /**
     * @param userName セットする userName
     */
    public void setUserName(String userName) {
        this.userName = userName;
    }
    /**
     * @return userType
     */
    public String getUserType() {
        return userType;
    }
    /**
     * @param userType セットする userType
     */
    public void setUserType(String userType) {
        this.userType = userType;
    }
    /**
     * @return userRights
     */
    public String getUserRights() {
        return userRights;
    }
    /**
     * @param userRights セットする userRights
     */
    public void setUserRights(String userRights) {
        this.userRights = userRights;
    }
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
     * @return storeSmartSecondkbn
     */
    public String getStoreSmartSecondkbn() {
        return storeSmartSecondkbn;
    }
    /**
     * @param storeSmartSecondkbn セットする storeSmartSecondkbn
     */
    public void setStoreSmartSecondkbn(String storeSmartSecondkbn) {
        this.storeSmartSecondkbn = storeSmartSecondkbn;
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
     * @return contactPcMail
     */
    public String getContactMail() {
        return contactMail;
    }
    /**
     * @param contactPcMail セットする contactPcMail
     */
    public void setContactMail(String contactMail) {
        this.contactMail = contactMail;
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
     * @return contactFax
     */
    public String getContactFax() {
        return contactFax;
    }
    /**
     * @param contactFax セットする contactFax
     */
    public void setContactFax(String contactFax) {
        this.contactFax = contactFax;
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
     * @return contactPhoto
     */
    public byte[] getContactPhoto() {
        return contactPhoto;
    }
    /**
     * @param contactPhoto セットする contactPhoto
     */
    public void setContactPhoto(byte[] contactPhoto) {
        this.contactPhoto = contactPhoto;
    }
    /**
     * @return userDeptName
     */
    public String getUserDeptName() {
        return userDeptName;
    }
    /**
     * @param userDeptName セットする userDeptName
     */
    public void setUserDeptName(String userDeptName) {
        this.userDeptName = userDeptName;
    }
    /**
     * @return leaseFlag
     */
    public String getLeaseFlag() {
        return leaseFlag;
    }
    /**
     * @param leaseFlag セットする leaseFlag
     */
    public void setLeaseFlag(String leaseFlag) {
        this.leaseFlag = leaseFlag;
    }
    /**
     * @return loanFlag
     */
    public String getLoanFlag() {
        return loanFlag;
    }
    /**
     * @param loanFlag セットする loanFlag
     */
    public void setLoanFlag(String loanFlag) {
        this.loanFlag = loanFlag;
    }
	public String getAccountFlag() {
		return accountFlag;
	}
	public void setAccountFlag(String accountFlag) {
		this.accountFlag = accountFlag;
	}
	public String getStoreTradeType() {
		return storeTradeType;
	}
	public void setStoreTradeType(String storeTradeType) {
		this.storeTradeType = storeTradeType;
	}
    // add by ld 2018.05.15 社外契約照会対応  Start
	public String getContractFlag() {
		return contractFlag;
	}
	public void setContractFlag(String contractFlag) {
		this.contractFlag = contractFlag;
	}
    // add by ld 2018.05.15 社外契約照会対応   End
	// add by wangwm 2018.11.15 大和冷機対応  Start
    public String getStoreSendRecordFlag() {
		return storeSendRecordFlag;
	}
	public void setStoreSendRecordFlag(String storeSendRecordFlag) {
		this.storeSendRecordFlag = storeSendRecordFlag;
	}
	// add by wangwm 2018.11.15 大和冷機対応  End
}
