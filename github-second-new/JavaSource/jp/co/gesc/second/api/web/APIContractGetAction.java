package jp.co.gesc.second.api.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import jp.co.gesc.second.api.base.APIAction;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.service.APIContractService;

public class APIContractGetAction extends APIAction {

    @Override
    protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        String contractCode = request.getParameter("contractCode");
        String userId = request.getParameter("userId");

        APIContractService api = (APIContractService)getService("API_CONTRACT_SERVICE", request);
        APIResponse apiRs =  api.getContract(userId,contractCode);
        WriteJsonString(response, apiRs);


        return null;
    }

}
