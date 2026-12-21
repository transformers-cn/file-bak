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
* File Name: APIAccountStoreCheckGetAction.java (大和冷機ユーザチェックAction)
*
* Created: 2018/11/01
* Original Author: WangYaoguo
*
*-----------------------------------------------------------
*　Version    When            Who            Why
*-----------------------------------------------------------
*    1.0     2018/11/01     WangYaoguo      新規作成
**/
public class APIAccountStoreCheckGetAction extends APIAction {

    @Override
    protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        String storeCode = request.getParameter("storeCode");
        String userId = request.getParameter("userId");
        APIAccountService api = (APIAccountService)getService("API_ACCOUNT_SERVICE", request);
        // MOD 2018/12/12 Wangwm 大和向けカスタマイズ  Start
        APIResponse apiRs =  api.getAccountAuthByStoreCd(userId, storeCode, request.getServletContext());
        // MOD 2018/12/12 Wangwm 大和向けカスタマイズ  End
        WriteJsonString(response, apiRs);

        return null;
    }

}
