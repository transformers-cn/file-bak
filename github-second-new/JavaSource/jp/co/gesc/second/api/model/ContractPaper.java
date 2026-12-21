package jp.co.gesc.second.api.model;

public class ContractPaper {
    private String aplNo;
    private String userId;
    private String userName;
    private String userDiv;
    private String yakusyokuKana;//役職名
    private String yakusyokuKanzi;//代表者名
    private String displayMoney;//印字・ブランク区分
    private String downloadBaseUrl;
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
     * @return yakusyokuKana
     */
    public String getYakusyokuKana() {
        return yakusyokuKana;
    }
    /**
     * @param yakusyokuKana セットする yakusyokuKana
     */
    public void setYakusyokuKana(String yakusyokuKana) {
        this.yakusyokuKana = yakusyokuKana;
    }
    /**
     * @return yakusyokuKanzi
     */
    public String getYakusyokuKanzi() {
        return yakusyokuKanzi;
    }
    /**
     * @param yakusyokuKanzi セットする yakusyokuKanzi
     */
    public void setYakusyokuKanzi(String yakusyokuKanzi) {
        this.yakusyokuKanzi = yakusyokuKanzi;
    }
    /**
     * @return displayMoney
     */
    public String getDisplayMoney() {
        return displayMoney;
    }
    /**
     * @param displayMoney セットする displayMoney
     */
    public void setDisplayMoney(String displayMoney) {
        this.displayMoney = displayMoney;
    }
    /**
     * @return userDiv
     */
    public String getUserDiv() {
        return userDiv;
    }
    /**
     * @param userDiv セットする userDiv
     */
    public void setUserDiv(String userDiv) {
        this.userDiv = userDiv;
    }
    /**
     * @return downloadBaseUrl
     */
    public String getDownloadBaseUrl() {
        return downloadBaseUrl;
    }
    /**
     * @param downloadBaseUrl セットする downloadBaseUrl
     */
    public void setDownloadBaseUrl(String downloadBaseUrl) {
        this.downloadBaseUrl = downloadBaseUrl;
    }
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}





}
