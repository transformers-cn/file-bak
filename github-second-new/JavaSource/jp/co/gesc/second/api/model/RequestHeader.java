package jp.co.gesc.second.api.model;

public class RequestHeader {
    private String Authorization;
    private String userId;
    private String username;
    private String userDiv;
    private String storeCode;
    private String storeName;
    /**
     * @return authorization
     */
    public String getAuthorization() {
        return Authorization;
    }
    /**
     * @param authorization セットする authorization
     */
    public void setAuthorization(String authorization) {
        Authorization = authorization;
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
     * @return username
     */
    public String getUsername() {
        return username;
    }
    /**
     * @param username セットする username
     */
    public void setUsername(String username) {
        this.username = username;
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


}
