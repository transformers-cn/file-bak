package jp.co.gesc.second.api.dao;

import jp.co.gesc.second.api.model.Store;

public interface APICommonDao {

    public boolean isExistExternalUser(String userId);

    public boolean isExistInternalUser(String userId);

    public boolean isExistStore(String storeCode);

    public Store getStoreStyles(String storeCode);
    
    public String getStoreName(String storeCode);
}
