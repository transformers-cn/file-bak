package jp.co.gesc.second.api.model;
import java.io.Serializable;

/**
*
* File Name: APIStoreFavVO.java
*
* Created: 2017/05/03
* Original Author: LD
*
*-----------------------------------------------------------
*     Version        When            Who            Why
*-----------------------------------------------------------
*    1.0            2017/05/03        LD            新規作成
**/
public class FavoritesStore implements Serializable {

    //お知らせID
    private String userId;
    //ストアコード
    private String storeCode;

    private String branchName;

    private String storeName;
    //登録日
    private String createDate;
    //更新日
    private String updateDate;

    /**
     * @return the userId
     */
    public String getUserId() {
        return userId;
    }
    /**
     * @param userId the userId to set
     */
    public void setUserId(String userId) {
        this.userId = userId;
    }
    /**
     * @return the storeCode
     */
    public String getStoreCode() {
        return storeCode;
    }
    /**
     * @param storeCode the storeCode to set
     */
    public void setStoreCode(String storeCode) {
        this.storeCode = storeCode;
    }
    /**
     * @return the createDate
     */
    public String getCreateDate() {
        return createDate;
    }
    /**
     * @param createDate the createDate to set
     */
    public void setCreateDate(String createDate) {
        this.createDate = createDate;
    }
    /**
     * @return the updateDate
     */
    public String getUpdateDate() {
        return updateDate;
    }
    /**
     * @param updateDate the updateDate to set
     */
    public void setUpdateDate(String updateDate) {
        this.updateDate = updateDate;
    }
    /**
     * @return branchName
     */
    public String getBranchName() {
        return branchName;
    }
    /**
     * @param branchName セットする branchName
     */
    public void setBranchName(String branchName) {
        this.branchName = branchName;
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