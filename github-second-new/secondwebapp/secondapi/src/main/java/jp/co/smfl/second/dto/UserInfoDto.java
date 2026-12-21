package jp.co.smfl.second.dto;

public class UserInfoDto {
    private String userId;
    private String userPassword;
    private String userName;
    private String storeFlag;
    private String email;
    private String emailExtrA;
    private String emailExtrB;
    private String status;
    private String statusSecondStarted;
    private String lastUpdate;
    private String canUseWebmousikom;
    private String douiDate;
    private String pwdSetDate;
    private String pwdFailedcnt;
    private String canUseToriadukai;
    private String userPwdInitFlg;
    private String acars;
    private String userGupFlg;
    private String adminFlg;
    // add by ld 2018.05.15 社外契約照会対応  Start
    private String canUseShiharaisyo;
    // add by ld 2018.05.15 社外契約照会対応  End
    // add 20230101 by LD SAM権限反映 Start
    private String canUseMousikomisy;
    // add 20230101 by LD SAM権限反映 End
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
     * @return userPassword
     */
    public String getUserPassword() {
        return userPassword;
    }
    /**
     * @param userPassword セットする userPassword
     */
    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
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
     * @return storeFlag
     */
    public String getStoreFlag() {
        return storeFlag;
    }
    /**
     * @param storeFlag セットする storeFlag
     */
    public void setStoreFlag(String storeFlag) {
        this.storeFlag = storeFlag;
    }
    /**
     * @return email
     */
    public String getEmail() {
        return email;
    }
    /**
     * @param email セットする email
     */
    public void setEmail(String email) {
        this.email = email;
    }
    /**
     * @return emailExtrA
     */
    public String getEmailExtrA() {
        return emailExtrA;
    }
    /**
     * @param emailExtrA セットする emailExtrA
     */
    public void setEmailExtrA(String emailExtrA) {
        this.emailExtrA = emailExtrA;
    }
    /**
     * @return emailExtrB
     */
    public String getEmailExtrB() {
        return emailExtrB;
    }
    /**
     * @param emailExtrB セットする emailExtrB
     */
    public void setEmailExtrB(String emailExtrB) {
        this.emailExtrB = emailExtrB;
    }
    /**
     * @return status
     */
    public String getStatus() {
        return status;
    }
    /**
     * @param status セットする status
     */
    public void setStatus(String status) {
        this.status = status;
    }
    /**
     * @return statusSecondStarted
     */
    public String getStatusSecondStarted() {
        return statusSecondStarted;
    }
    /**
     * @param statusSecondStarted セットする statusSecondStarted
     */
    public void setStatusSecondStarted(String statusSecondStarted) {
        this.statusSecondStarted = statusSecondStarted;
    }
    /**
     * @return lastUpdate
     */
    public String getLastUpdate() {
        return lastUpdate;
    }
    /**
     * @param lastUpdate セットする lastUpdate
     */
    public void setLastUpdate(String lastUpdate) {
        this.lastUpdate = lastUpdate;
    }
    /**
     * @return canUseWebmousikom
     */
    public String getCanUseWebmousikom() {
        return canUseWebmousikom;
    }
    /**
     * @param canUseWebmousikom セットする canUseWebmousikom
     */
    public void setCanUseWebmousikom(String canUseWebmousikom) {
        this.canUseWebmousikom = canUseWebmousikom;
    }
    /**
     * @return douiDate
     */
    public String getDouiDate() {
        return douiDate;
    }
    /**
     * @param douiDate セットする douiDate
     */
    public void setDouiDate(String douiDate) {
        this.douiDate = douiDate;
    }
    /**
     * @return pwdSetDate
     */
    public String getPwdSetDate() {
        return pwdSetDate;
    }
    /**
     * @param pwdSetDate セットする pwdSetDate
     */
    public void setPwdSetDate(String pwdSetDate) {
        this.pwdSetDate = pwdSetDate;
    }
    /**
     * @return pwdFailedcnt
     */
    public String getPwdFailedcnt() {
        return pwdFailedcnt;
    }
    /**
     * @param pwdFailedcnt セットする pwdFailedcnt
     */
    public void setPwdFailedcnt(String pwdFailedcnt) {
        this.pwdFailedcnt = pwdFailedcnt;
    }
    /**
     * @return canUseToriadukai
     */
    public String getCanUseToriadukai() {
        return canUseToriadukai;
    }
    /**
     * @param canUseToriadukai セットする canUseToriadukai
     */
    public void setCanUseToriadukai(String canUseToriadukai) {
        this.canUseToriadukai = canUseToriadukai;
    }
    /**
     * @return userPwdInitFlg
     */
    public String getUserPwdInitFlg() {
        return userPwdInitFlg;
    }
    /**
     * @param userPwdInitFlg セットする userPwdInitFlg
     */
    public void setUserPwdInitFlg(String userPwdInitFlg) {
        this.userPwdInitFlg = userPwdInitFlg;
    }
    /**
     * @return acars
     */
    public String getAcars() {
        return acars;
    }
    /**
     * @param acars セットする acars
     */
    public void setAcars(String acars) {
        this.acars = acars;
    }
    /**
     * @return userGupFlg
     */
    public String getUserGupFlg() {
        return userGupFlg;
    }
    /**
     * @param userGupFlg セットする userGupFlg
     */
    public void setUserGupFlg(String userGupFlg) {
        this.userGupFlg = userGupFlg;
    }
    /**
     * @return adminFlg
     */
    public String getAdminFlg() {
        return adminFlg;
    }
    /**
     * @param adminFlg セットする adminFlg
     */
    public void setAdminFlg(String adminFlg) {
        this.adminFlg = adminFlg;
    }
    // add by ld 2018.05.15 社外契約照会対応  Start
	public String getCanUseShiharaisyo() {
		return canUseShiharaisyo;
	}
	public void setCanUseShiharaisyo(String canUseShiharaisyo) {
		this.canUseShiharaisyo = canUseShiharaisyo;
	}
    // add by ld 2018.05.15 社外契約照会対応  End
	// add 20230101 by LD SAM権限反映 Start
	public String getCanUseMousikomisy() {
		return canUseMousikomisy;
	}
	public void setCanUseMousikomisy(String canUseMousikomisy) {
		this.canUseMousikomisy = canUseMousikomisy;
	}
	// add 20230101 by LD SAM権限反映 End
}
