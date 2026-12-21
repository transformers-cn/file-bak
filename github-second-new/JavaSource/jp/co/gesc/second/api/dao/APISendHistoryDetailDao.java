package jp.co.gesc.second.api.dao;

import java.util.List;

import jp.co.gesc.second.api.model.SendHistoryDetail;

/**
*
* File Name: APISendHistoryDetailDao.java (‘—Ş—š—ğ‘—M–¾×DAO)
*
* Created: 2018/09/17
* Original Author: WangYaoguo
*
*-----------------------------------------------------------
*@Version    When            Who            Why
*-----------------------------------------------------------
*    1.0     2018/09/17      WangYaoguo     V‹Kì¬
**/
public interface APISendHistoryDetailDao {

    public List<SendHistoryDetail> getSendHistoryDetailList(String sendId);
    
    public void insertSendHistoryDetail(SendHistoryDetail sendHistoryDetail);

    public String getSeqNum();
    
    public int updateSendHistoryDetail(String sendId);
    
    public int updateSendHistoryDetailByFaxFrontier(SendHistoryDetail sendHistoryDetail);
}
