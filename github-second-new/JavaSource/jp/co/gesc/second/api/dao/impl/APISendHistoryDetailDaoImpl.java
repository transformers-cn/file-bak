package jp.co.gesc.second.api.dao.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

import jp.co.gesc.second.api.dao.APISendHistoryDetailDao;
import jp.co.gesc.second.api.model.SendHistoryDetail;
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
public class APISendHistoryDetailDaoImpl extends SqlMapClientDaoSupport implements APISendHistoryDetailDao {

    @SuppressWarnings("unchecked")
	@Override
    public List<SendHistoryDetail> getSendHistoryDetailList(String sendId) {
        Map<String,String> param = new HashMap<String,String>();
        param.put("sendId", sendId);
        return getSqlMapClientTemplate().queryForList("getSendHistoryDetailList", param);
    }
    
    public void insertSendHistoryDetail(SendHistoryDetail sendHistoryDetail) {
    	getSqlMapClientTemplate().insert("insertSendHistoryDetail", sendHistoryDetail);
    }
    
    public String getSeqNum() {
        return (String) getSqlMapClientTemplate().queryForObject("getSqeSendHistoryDetailId", "");
    }
    
    public int updateSendHistoryDetail(String sendId) {
        int upCount = getSqlMapClientTemplate().update("updateSendHistoryDetail", sendId);
        return upCount;
    }
    
    public int updateSendHistoryDetailByFaxFrontier(SendHistoryDetail sendHistoryDetail) {
        int upCount = getSqlMapClientTemplate().update("updateSendHistoryDetailByFaxFrontier", sendHistoryDetail);
        return upCount;
    }

}
