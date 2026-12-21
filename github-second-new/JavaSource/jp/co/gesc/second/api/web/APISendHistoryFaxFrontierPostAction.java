package jp.co.gesc.second.api.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import jp.co.gesc.second.api.base.APIAction;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.service.APISendHistoryService;
/**
*
* File Name: APISendHistoryFaxFrontierPutAction.java (FaxFrontier用)
*
* Created: 2018/09/17
* Original Author: WangYaoguo
*
*-----------------------------------------------------------
*　Version    When            Who            Why
*-----------------------------------------------------------
*    1.0     2018/09/17      WangYaoguo     新規作成
**/
public class APISendHistoryFaxFrontierPostAction extends APIAction {

    @Override
    protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        // 送信ID
        String sendId = request.getParameter("sendId");
        // 画像番号
        String imageNo = request.getParameter("imageNo");
        // メッセージ
        String description = request.getParameter("description");
        // ステータス
        String status = request.getParameter("status");
        APISendHistoryService api = (APISendHistoryService)getService("API_SENDHISTORY_SERVICE", request);
        APIResponse apiRs =  api.postSendHistoryFaxFrontier(sendId,imageNo,description,status);
        WriteJsonString(response, apiRs);

        return null;
    }
}
