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
public class StoreFav implements Serializable {

    //ストアコード
    private String storeCode;

    //ストアコード
    private String storeName;

    //ストアコード
    private String branchName;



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
     * @return createDate
     */

}