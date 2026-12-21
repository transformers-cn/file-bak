package jp.co.gesc.second.api.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import jp.co.gesc.second.api.base.APIAction;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.service.APIContractService;

public class APICorporatesCsmGetAction extends APIAction {

    @Override
    protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response) throws Exception {

       //éÊà¯êÊÉRÅ[Éh
        String ankkokno = request.getParameter("ankkokno");
        String userId = request.getParameter("userId");

        APIContractService api = (APIContractService)getService("API_CONTRACT_SERVICE", request);
        APIResponse apiRs =  api.getCorporatesCsm(userId,ankkokno);
        WriteJsonString(response, apiRs);

        return null;
    }
}
