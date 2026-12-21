package jp.co.gesc.second.api.dao.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

import jp.co.gesc.second.api.dao.APIAccountDao;
import jp.co.gesc.second.api.model.DeviceToken;
import jp.co.gesc.second.api.model.OnedayPassword;
import jp.co.gesc.second.api.model.SSOUser;
import jp.co.gesc.second.api.model.StoreInfo;
import jp.co.gesc.second.api.model.UserInfo;
import jp.co.gesc.second.valueobject.A002VO;

public class APIAccountDaoImpl extends SqlMapClientDaoSupport implements APIAccountDao{

    @Override
    public SSOUser getUserInfoBySSO(String ssoId) {

        Map<String,Object> param = new HashMap<String,Object>();
        param.put("ssoId", ssoId);
        return (SSOUser)getSqlMapClientTemplate().queryForObject("getUserInfoBySSO",param);

    }

    @Override
    public UserInfo getUserInfoById(String userId) {
        Map<String,Object> param = new HashMap<String,Object>();
        param.put("userId", userId);
        return (UserInfo)getSqlMapClientTemplate().queryForObject("getUserInfoById",param);

    }

    @Override
    public StoreInfo getStoreInfoById(String storeCode) {
        Map<String,Object> param = new HashMap<String,Object>();
        param.put("storeCode", storeCode);
        return (StoreInfo)getSqlMapClientTemplate().queryForObject("getStoreInfoById",param);

    }

    public DeviceToken selectDeviceTokenInfo(DeviceToken apiDeviceTokenvo){
        return (DeviceToken)getSqlMapClientTemplate().queryForObject("selectDeviceTokenInfo",apiDeviceTokenvo);
    }

    public void insertDeviceTokenInfo(DeviceToken apiDeviceTokenvo) {
        getSqlMapClientTemplate().insert("insertDeviceTokenInfo", apiDeviceTokenvo);
    }

    public int updateDeviceTokenInfo(DeviceToken apiDeviceTokenvo){
        int upCount = getSqlMapClientTemplate().update("updateDeviceTokenInfo", apiDeviceTokenvo);
        return upCount;
    }

	@Override
	public List<String> getHonTenByMail(String mail) {
        
        Map<String,String> param = new HashMap<String,String>();
        param.put("mail", mail);
        return getSqlMapClientTemplate().queryForList("getHonTenByMail", param);
        
	}

	@Override
	public List<String> getUserIdByMail(String mail) {

        Map<String,String> param = new HashMap<String,String>();
        param.put("mail", mail);
        return getSqlMapClientTemplate().queryForList("getUserIdByMail", param);
        
	}
    
	//ユーザーID検索
	public List<String> getUserIdListByMail(String mail){
		return getSqlMapClientTemplate().queryForList("getUserIdListByMail", mail);
		 
	}
	
	public List<A002VO> getSmartSecondAccountListByEmail(String ankEmail) {
		return getSqlMapClientTemplate().queryForList("getSmartSecondAccountListByEmail", ankEmail);
	}

	
	@Override
	public List<String> getUserIdByMailforInit(String mail) {
        Map<String,String> param = new HashMap<String,String>();
        param.put("mail", mail);
        return getSqlMapClientTemplate().queryForList("getUserIdByMailforInit", param);
        
	}
	// ADD 2018/10/17 WangYaoguo 大和向けカスタマイズ  Start
	public OnedayPassword selectOneDayPasswordInfo(String loginUserId) {
		return (OnedayPassword)getSqlMapClientTemplate().queryForObject("selectOneDayPasswordInfoByUserId",loginUserId);
	}
	
	public void insertOnedayPasswordInfo(OnedayPassword onedayPassword) {
		getSqlMapClientTemplate().insert("insertOnedayPasswordInfo", onedayPassword);
	}
	
    public int updateOnedayPasswordCount(OnedayPassword onedayPassword) {
        int upCount = getSqlMapClientTemplate().update("updateOnedayPasswordCount", onedayPassword);
        return upCount;
    }
    
    public int updateOnedayPasswordInfo(OnedayPassword onedayPassword) {
        int upCount = getSqlMapClientTemplate().update("updateOnedayPasswordInfo", onedayPassword);
        return upCount;
    }
    
    public int lockAccount(String userId) {
        int upCount = getSqlMapClientTemplate().update("lockAccount", userId);
        return upCount;
    }
    
    public int resetPwdFailCnt(String userId) {
        int upCount = getSqlMapClientTemplate().update("resetPwdFailCnt", userId);
        return upCount;
    }
    
    public int resetErrCount(String userId) {
        int upCount = getSqlMapClientTemplate().update("resetErrCount", userId);
        return upCount;
    }
    
    public String getAccountAuthByStoreCd(String storeCode) {
    	return (String)getSqlMapClientTemplate().queryForObject("getAccountAuthByStoreCd",storeCode);
    }
    
    public String getUserPhoneNumByUserId(String userId) {
    	return (String)getSqlMapClientTemplate().queryForObject("getUserPhoneNumByUserId",userId);
    }
    // ADD 2018/10/17 WangYaoguo 大和向けカスタマイズ  End
}
