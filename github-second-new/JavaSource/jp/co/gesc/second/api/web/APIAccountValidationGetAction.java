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
* File Name: APIAccountValidationGetAction.java (大和冷機ユーザワンデイパスワードAction)
*
* Created: 2018/11/01
* Original Author: WangYaoguo
*
*-----------------------------------------------------------
*　Version    When            Who            Why
*-----------------------------------------------------------
*    1.0     2018/11/01     WangYaoguo      新規作成
**/
public class APIAccountValidationGetAction extends APIAction{

    @Override
    protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response) throws Exception {


        String userid = request.getParameter("userId");
        String validationCd = request.getParameter("validationCd");

        APIAccountService apiAccountSettingsGet = (APIAccountService)getService("API_ACCOUNT_SERVICE", request);
        APIResponse apiRs =  apiAccountSettingsGet.getValidationCd(userid,validationCd);
        WriteJsonString(response, apiRs);

        return null;
    }

}
