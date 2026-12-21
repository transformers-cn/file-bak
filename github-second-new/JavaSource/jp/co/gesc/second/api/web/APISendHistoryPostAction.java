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
* File Name: APISendHistoryPostAction.java (書類履歴送信継続処理)
*
* Created: 2018/09/17
* Original Author: WangYaoguo
*
*-----------------------------------------------------------
*　Version    When            Who            Why
*-----------------------------------------------------------
*    1.0     2018/09/17      WangYaoguo     新規作成
**/
public class APISendHistoryPostAction extends APIAction {

    @Override
    protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        // 送信ID
        String sendId = request.getParameter("sendId");

        APISendHistoryService api = (APISendHistoryService)getService("API_SENDHISTORY_SERVICE", request);
        // 継続処理ボタン押下
        APIResponse apiRs =  api.putSendHistoryStatus(sendId);
        WriteJsonString(response, apiRs);

        return null;
    }
}
