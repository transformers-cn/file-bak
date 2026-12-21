package jp.co.gesc.second.api.dao.impl;

import java.util.List;
import java.util.Map;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

import jp.co.gesc.second.api.dao.APIContractDao;
import jp.co.gesc.second.api.model.Contract;
import jp.co.gesc.second.api.model.ContractPaperLink;
import jp.co.gesc.second.api.model.ContractProduct;
import jp.co.gesc.second.api.model.SendToMst;
import jp.co.gesc.second.api.model.Un1m057;
public class APIContractDaoImpl extends SqlMapClientDaoSupport implements APIContractDao {

    @Override
    public List<Contract> searchContracts(Map param) {
        // TODO 自動生成されたメソッド・スタブ
        return getSqlMapClientTemplate().queryForList("searchContracts",param,0,500);
    }

    @Override
    public Contract getContract(String contractCode) {
        // TODO 自動生成されたメソッド・スタブ
        return (Contract)getSqlMapClientTemplate().queryForObject("getContract", contractCode);
    }

    @Override
    public List<ContractProduct> getContractDetails(String contractCode) {
        // TODO 自動生成されたメソッド・スタブ
        return getSqlMapClientTemplate().queryForList("getContractDetails",contractCode);
    }

    public void insertContractLink(ContractPaperLink contractPaperLink) {
        getSqlMapClientTemplate().insert("insertContractLink", contractPaperLink);
    }

    public String getSeqNum() {
        return (String) getSqlMapClientTemplate().queryForObject("getSqeContractPhotoId", "");
    }


    public String getMailByUserId(String userId) {
        return (String) getSqlMapClientTemplate().queryForObject("getMailByUserId", userId);
    }

    public String getSSOMailByUserId(String userId) {
        return (String) getSqlMapClientTemplate().queryForObject("getSSOMailByUserId", userId);
    }
    
    public List<String> getPcMailByStoreCd(String storeCode) {
        return getSqlMapClientTemplate().queryForList("getPcMailByStoreCd", storeCode);
    }
    // ADD 2018/10/17 WangYaoguo 大和向けカスタマイズ  Start
    
    public List<SendToMst> getMailListByStoreCd(String storeCode) {
    	return getSqlMapClientTemplate().queryForList("getMailListByStoreCd", storeCode);
    }
    
    public Un1m057 getDisplayFlgByStoreCd(String storeCode) {
    	return (Un1m057) getSqlMapClientTemplate().queryForObject("getDisplayFlgByStoreCd", storeCode);
    }
    // ADD 2018/10/17 WangYaoguo 大和向けカスタマイズ  End
	// add by LD 2019.02.25  #23670  画像送信のjsonにappversionを追加 Start
    public String getAppVersion(String buildVersion) {
    	String appVersion = (String) getSqlMapClientTemplate().queryForObject("getAppVersion", buildVersion);
    	if ("".equals(appVersion) || appVersion == null) {
    		appVersion= "9.9.9";
    	}
    	return appVersion;		
    }
	// add by LD 2019.02.25  #23670  画像送信のjsonにappversionを追加 End
}