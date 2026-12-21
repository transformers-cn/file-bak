package jp.co.gesc.second.api.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import jp.co.gesc.second.api.base.APIAction;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.service.APIAccountService;

/**
*
* File Name: APIDeviceTokenPostAction.java (通知用デバイストークンを登録する)
*
* Created: 2017/05/08
* Original Author: YQ
*
*-----------------------------------------------------------
*     Version        When            Who            Why
*-----------------------------------------------------------
*    1.0            2017/05/08        YQ            新規作成
**/
public class APIDeviceTokenPostAction extends APIAction {

    @Override
    protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response) throws Exception {
        //デバイストークン
        String deviceToken = request.getParameter("deviceToken");
        //ユーザーID
        String userId = request.getParameter("userId");

        APIAccountService api = (APIAccountService)getService("API_ACCOUNT_SERVICE", request);
        APIResponse apiRs = api.postDeviceTokenInfo(userId,deviceToken);

        WriteJsonString(response, apiRs);
        return null;
    }
}
