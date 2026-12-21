package jp.co.gesc.second.api.dao.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

import jp.co.gesc.second.api.dao.APISendHistoryDao;
import jp.co.gesc.second.api.model.SendHistory;
/**
*
* File Name: APISendHistoryDaoImpl.java (èëóﬁóöóëóêMDAO)
*
* Created: 2018/09/17
* Original Author: WangYaoguo
*
*-----------------------------------------------------------
*Å@Version    When            Who            Why
*-----------------------------------------------------------
*    1.0     2018/09/17      WangYaoguo     êVãKçÏê¨
**/
public class APISendHistoryDaoImpl extends SqlMapClientDaoSupport implements APISendHistoryDao {

    @Override
    public List<SendHistory> getSendHistory(String userId) {
        Map<String,String> param = new HashMap<String,String>();
        param.put("userId", userId);
        return getSqlMapClientTemplate().queryForList("getSendHistoryList", param);
    }
    
    public void insertSendHistory(SendHistory sendHistory) {
    	getSqlMapClientTemplate().insert("insertSendHistory", sendHistory);
    }
    
    public int updateSendHistoryStatusByFaxFrontier(SendHistory sendHistory) {
        int upCount = getSqlMapClientTemplate().update("updateSendHistoryStatusByFaxFrontier", sendHistory);
        return upCount;
    }
    
    public String getStatusBySendId(String sendId) {
    	return (String)getSqlMapClientTemplate().queryForObject("getStatusBySendId", sendId);
    }
}
