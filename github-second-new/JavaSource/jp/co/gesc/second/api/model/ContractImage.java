package jp.co.gesc.second.api.model;

import java.util.List;

public class ContractImage {

	private String aplNo;
    private String storeCode; //ストアコード
    private String storeOperator;//ストア担当者名
    private String SSOID;
    private String comment;//コメント
    private String dateTime;
    private String reason;
    private List<byte[]> images; //画像
    private List<String> backgroundCutFlag;
    private String previousSendId; //前回送信ID
    private String loginId; // ログインID
    
    public String getLoginId() {
		return loginId;
	}
	public void setLoginId(String loginId) {
		this.loginId = loginId;
	}
    
    
	public String getAplNo() {
		return aplNo;
	}
	public void setAplNo(String aplNo) {
		this.aplNo = aplNo;
	}
	
	/**
     * @return previousSendId
     */
    public String getPreviousSendId() {
		return previousSendId;
	}
    
    /**
     * @param previousSendId セットする previousSendId
     */
	public void setPreviousSendId(String previousSendId) {
		this.previousSendId = previousSendId;
	}
	
    // add by WangYaoguo 2018.10.20 大和冷機工業様内部のメールアドレス宛に送付する Start
    private String mailAddress; // 送信MAIL値
    private String mailAddressName; // 送信MAIL名
    public String getMailAddressName() {
		return mailAddressName;
	}

	public void setMailAddressName(String mailAddressName) {
		this.mailAddressName = mailAddressName;
	}
	public String getMailAddress() {
		return mailAddress;
	}
	public void setMailAddress(String mailAddress) {
		this.mailAddress = mailAddress;
	}
	// add by WangYaoguo 2018.10.20 大和冷機工業様内部のメールアドレス宛に送付する End
	// add by LD 2019.02.25  #23670  画像送信のjsonにappversionを追加 Start
    private String appVersion;
    public String getAppVersion() {
		return appVersion;
	}
	public void setAppVersion(String appVersion) {
		this.appVersion = appVersion;
	}
	// add by LD 2019.02.25  #23670  画像送信のjsonにappversionを追加 End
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
     * @return storeOperator
     */
    public String getStoreOperator() {
        return storeOperator;
    }
    /**
     * @param storeOperator セットする storeOperator
     */
    public void setStoreOperator(String storeOperator) {
        this.storeOperator = storeOperator;
    }
    /**
     * @return sSOID
     */
    public String getSSOID() {
        return SSOID;
    }
    /**
     * @param sSOID セットする sSOID
     */
    public void setSSOID(String sSOID) {
        SSOID = sSOID;
    }
    /**
     * @return comment
     */
    public String getComment() {
        return comment;
    }
    /**
     * @param comment セットする comment
     */
    public void setComment(String comment) {
        this.comment = comment;
    }
    /**
     * @return images
     */
    public List<byte[]> getImages() {
        return images;
    }
    /**
     * @param images セットする images
     */
    public void setImages(List<byte[]> images) {
        this.images = images;
    }
    public String getReason() {
		return reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}
	/**
     * @return dateTime
     */
    public String getDateTime() {
        return dateTime;
    }
    /**
     * @param dateTime セットする dateTime
     */
    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }
	public List<String> getBackgroundCutFlag() {
		return backgroundCutFlag;
	}
	public void setBackgroundCutFlag(List<String> backgroundCutFlag) {
		this.backgroundCutFlag = backgroundCutFlag;
	}
}
