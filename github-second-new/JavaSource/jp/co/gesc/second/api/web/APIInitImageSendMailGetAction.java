package jp.co.gesc.second.api.web;

import javax.servlet.http.HttpServletRequest;

import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import jp.co.gesc.second.api.base.APIAction;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.service.APIContractService;
/**
*
* File Name: APIInitImageSendMailGetAction.java (送信先プルダウン初期化)
*
* Created: 2018/11/01
* Original Author: WangYaoguo
*
*-----------------------------------------------------------
*　Version    When            Who            Why
*-----------------------------------------------------------
*    1.0     2018/11/01     WangYaoguo      新規作成
**/
public class APIInitImageSendMailGetAction extends APIAction {

    @Override
    protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        String storeCode = request.getParameter("storeCode");
        String userId = request.getParameter("userId");

        APIContractService api = (APIContractService)getService("API_CONTRACT_SERVICE", request);
        APIResponse apiRs =  api.getMailList(userId,storeCode);
        WriteJsonString(response, apiRs);


        return null;
    }

}
