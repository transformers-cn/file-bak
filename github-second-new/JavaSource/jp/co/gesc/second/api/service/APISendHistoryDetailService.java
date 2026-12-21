package jp.co.gesc.second.api.service;


import javax.servlet.http.HttpServletRequest;

import jp.co.gesc.second.api.base.APIResponse;
/**
*
* File Name: APISendHistoryDetailService.java (書類履歴送信明細サービス)
*
* Created: 2018/09/17
* Original Author: WangYaoguo
*
*-----------------------------------------------------------
*　Version    When            Who            Why
*-----------------------------------------------------------
*    1.0     2018/09/17      WangYaoguo     新規作成
**/
public interface APISendHistoryDetailService {

    public APIResponse getSendHistoryDetailList(String sendId, HttpServletRequest request);

}
