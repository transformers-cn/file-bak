package jp.co.gesc.second.api.service;


import jp.co.gesc.second.api.base.APIResponse;
/**
*
* File Name: APISendHistoryService.java (書類履歴送信サービス)
*
* Created: 2018/09/17
* Original Author: WangYaoguo
*
*-----------------------------------------------------------
*　Version    When            Who            Why
*-----------------------------------------------------------
*    1.0     2018/09/17      WangYaoguo     新規作成
**/
public interface APISendHistoryService {

	// 書類履歴送信一覧
    public APIResponse getSendHistoryList(String userId);
    // 継続処理
    public APIResponse putSendHistoryStatus(String sendId);
    // FAX FRONTIER
    public APIResponse postSendHistoryFaxFrontier(String sendId,String imageNo,String description,String status);
    // 送信ステータス取得(FAX FRONTIER)
    public APIResponse getStatusBySendId(String sendId);

}
