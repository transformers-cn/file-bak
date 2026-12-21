package jp.co.gesc.second.api.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import jp.co.gesc.second.api.base.APIAction;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.service.APIAccountService;

public class APIAccountStoresGetAction extends APIAction {

    @Override
    protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        String mail = request.getParameter("loginUserId");

        APIAccountService api = (APIAccountService)getService("API_ACCOUNT_SERVICE", request);
        APIResponse apiRs =  api.getAccountStoresByMail(mail);
        WriteJsonString(response, apiRs);

        return null;
    }

}
