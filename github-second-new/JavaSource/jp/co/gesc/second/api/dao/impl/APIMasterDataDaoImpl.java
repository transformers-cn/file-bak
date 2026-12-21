package jp.co.gesc.second.api.dao.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

import jp.co.gesc.second.api.dao.APIMasterDataDao;
import jp.co.gesc.second.api.model.Address;
import jp.co.gesc.second.api.model.City;
import jp.co.gesc.second.api.model.CorporateType;
import jp.co.gesc.second.api.model.ElementInfo;
import jp.co.gesc.second.api.model.Setting;
import jp.co.gesc.second.api.model.Store;

public class APIMasterDataDaoImpl extends SqlMapClientDaoSupport implements APIMasterDataDao{

    @Override
    public List<City> getCities() {
        return getSqlMapClientTemplate().queryForList("getCities", null);
    }

    @Override
    public List<City> getCitiesByState(String stateCode) {
        Map<String,String> param = new HashMap<String,String>();
        param.put("stateCode", stateCode);
        return getSqlMapClientTemplate().queryForList("getCities", param);
    }

    @Override
    public List<Setting> getSettings() {
        return getSqlMapClientTemplate().queryForList("getSettings",null);
    }

    @Override
    public Setting getSettings(String key) {
        Map<String,String> param = new HashMap<String,String>();
        param.put("key", key);
        return (Setting)getSqlMapClientTemplate().queryForObject("getSettings",param);
    }

    @Override
    public List<Store> searchStores(Map<String, String> param) {
        return getSqlMapClientTemplate().queryForList("searchStores",param,0,500);
    }

    @Override
    public List<Address> searchAddresses(Map<String, String> param) {
        return getSqlMapClientTemplate().queryForList("searchAddresses",param,0,500);
    }

    
    public List<CorporateType> getCorporateTypes() {
    	  return getSqlMapClientTemplate().queryForList("getCorporateTypes",null);
    }
    
    // add by ld 2018.03.12 SMART SECOND引用対応  Start
    public boolean getCorporateTypesForCodeName(String knjCodeName) {
        int cnt = (int)getSqlMapClientTemplate().queryForObject ("getCorporateTypesForCodeName",knjCodeName);
        return (cnt > 1?true:false);
    }
    // add by ld 2018.03.12 SMART SECOND引用対応  End
    // add by ld 2018.05.15 社外契約照会対応  Start
    public List<ElementInfo> getPayFinish(String code) {
        return getSqlMapClientTemplate().queryForList("getPayFinish",code);
    };
    // add by ld 2018.05.15 社外契約照会対応   End
}
