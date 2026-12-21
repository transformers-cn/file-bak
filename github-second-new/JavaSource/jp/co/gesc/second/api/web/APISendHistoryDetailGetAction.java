package jp.co.gesc.second.api.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import jp.co.gesc.second.api.base.APIAction;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.service.APISendHistoryDetailService;
/**
*
* File Name: APISendHistoryDetailGetAction.java (書類履歴送信明細)
*
* Created: 2018/09/17
* Original Author: Wang yaoguo
*
*-----------------------------------------------------------
*　Version    When            Who            Why
*-----------------------------------------------------------
*    1.0     2018/09/17      WangYaoguo     新規作成
**/
public class APISendHistoryDetailGetAction extends APIAction {

    @Override
    protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        // 送信ID
        String sendId = request.getParameter("sendId");

        APISendHistoryDetailService api = (APISendHistoryDetailService)getService("API_SENDHISTORYDETAIL_SERVICE", request);
        APIResponse apiRs =  api.getSendHistoryDetailList(sendId,request);
        WriteJsonString(response, apiRs);

        return null;
    }
}
