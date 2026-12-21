package jp.co.gesc.second.api.model;

public class AccountStore {
    private String userId;
    private String storeCode;
    private String StoreName;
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
        return StoreName;
    }
    /**
     * @param storeName セットする storeName
     */
    public void setStoreName(String storeName) {
        StoreName = storeName;
    }


}
