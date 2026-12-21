package jp.co.gesc.second.api.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import jp.co.gesc.second.api.base.APIAction;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.service.APIApplicationService;

public class APIApplicationOperatorsGetAction extends APIAction {

    @Override
    protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        String storeCode = request.getParameter("storeCode");

        APIApplicationService api = (APIApplicationService)getService("API_APPLICATION_SERVICE", request);
        //APIResponse apiRs =  api.getApplicationOperators(storeCode);
        APIResponse apiRs =  api.getAplOperatorsFromItoDB(storeCode);
        WriteJsonString(response, apiRs);
        return null;
    }

}
