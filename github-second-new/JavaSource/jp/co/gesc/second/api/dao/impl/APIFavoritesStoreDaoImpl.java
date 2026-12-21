package jp.co.gesc.second.api.dao.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

import jp.co.gesc.second.api.dao.APIFavoritesStoreDao;
import jp.co.gesc.second.api.model.FavoritesStore;
import jp.co.gesc.second.api.model.Store;

public class APIFavoritesStoreDaoImpl extends SqlMapClientDaoSupport implements APIFavoritesStoreDao{

    @Override
    public List<Store> getFavoritesStores(String userId) {
        Map<String,String> param = new HashMap<String,String>();
        param.put("userId", userId);
        return getSqlMapClientTemplate().queryForList("getFavoritesStores", param);
    }

    @Override
    public Store getFavoritesStore(String userId, String storeCode) {
        Map<String,String> param = new HashMap<String,String>();
        param.put("userId", userId);
        param.put("storeCode", storeCode);
        return (Store)getSqlMapClientTemplate().queryForObject("getFavoritesStores", param);
    }

    @Override
    public int deleteFavoritesStore(String userId, String storeCode) {
        Map<String,String> param = new HashMap<String,String>();
        param.put("userId", userId);
        param.put("storeCode", storeCode);
        return getSqlMapClientTemplate().delete("deleteFavoritesStore", param);
    }

    @Override
    public void postFavoritesStore(FavoritesStore store) {
        getSqlMapClientTemplate().insert("postFavoritesStore", store);

    }

}
