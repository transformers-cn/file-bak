package jp.co.gesc.second.api.dao;

import java.util.List;

import jp.co.gesc.second.api.model.SendHistory;

/**
*
* File Name: APISendHistoryDao.java (‘—Ş—š—ğ‘—MDAO)
*
* Created: 2018/09/17
* Original Author: WangYaoguo
*
*-----------------------------------------------------------
*@Version    When            Who            Why
*-----------------------------------------------------------
*    1.0     2018/09/17      WangYaoguo     V‹Kì¬
**/
public interface APISendHistoryDao {

    public List<SendHistory> getSendHistory(String userId);
    
    public void insertSendHistory(SendHistory sendHistory);
    
    public int updateSendHistoryStatusByFaxFrontier(SendHistory sendHistory);
    
    public String getStatusBySendId(String sendId);
    
}
