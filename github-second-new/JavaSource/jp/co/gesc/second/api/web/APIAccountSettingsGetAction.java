package jp.co.gesc.second.api.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import jp.co.gesc.second.api.base.APIAction;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.service.APIAccountService;

public class APIAccountSettingsGetAction extends APIAction{

    @Override
    protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response) throws Exception {


        String userid = request.getParameter("userId");
        String ip = request.getParameter("ip");

        APIAccountService apiAccountSettingsGet = (APIAccountService)getService("API_ACCOUNT_SERVICE", request);
        APIResponse apiRs =  apiAccountSettingsGet.getAccountSettings(userid,ip);
        WriteJsonString(response, apiRs);

        return null;
    }

}
