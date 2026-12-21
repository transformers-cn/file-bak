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
* File Name: APIAccountPasswordPostAction.java (パスワード忘れた)
*
* Created: 2017/5/09
* Original Author: YQ
*
*-----------------------------------------------------------
*     Version        When            Who            Why
*-----------------------------------------------------------
*    1.0            2017/5/10        YQ            新規作成
**/
public class APIAccountPasswordPostAction extends APIAction {

    @Override
    protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response) throws Exception {
        //送信宛
        String mail_to = request.getParameter("mailTo");

        APIAccountService api = (APIAccountService)getService("API_ACCOUNT_SERVICE", request);
        APIResponse apiRs = api.postAccountPassword(mail_to, request.getServletContext());

        WriteJsonString(response, apiRs);
        return null;
    }
}
