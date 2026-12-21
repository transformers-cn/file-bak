package jp.co.gesc.second.api.dao.impl;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

import jp.co.gesc.second.api.dao.APICommonDao;
import jp.co.gesc.second.api.model.Store;

public class APICommonDaoImpl extends SqlMapClientDaoSupport implements APICommonDao{

    @Override
    public boolean isExistExternalUser(String userId) {

        int cnt = (int)getSqlMapClientTemplate().queryForObject ("getUserCountbyUserId",userId);
        return (cnt==0?false:true);

    }

    @Override
    public boolean isExistInternalUser(String contractCode) {
        int cnt = (int)getSqlMapClientTemplate().queryForObject ("getSSOUserCountByContractCode",contractCode);
        return (cnt==0?false:true);
    }


    @Override
    public boolean isExistStore(String storeCode) {
        int cnt = (int)getSqlMapClientTemplate().queryForObject ("getStoreCountByStoreCode",storeCode);
        return (cnt==0?false:true);
    }

    @Override
    public Store getStoreStyles(String storeCode) {
        return (Store) getSqlMapClientTemplate().queryForObject ("getStoreStyles",storeCode);
    }

    @Override
    public String getStoreName(String storeCode) {
        return (String) getSqlMapClientTemplate().queryForObject("getStoreName",storeCode);
    }

}
