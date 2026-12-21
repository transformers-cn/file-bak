package jp.co.gesc.second.api.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.second.api.base.APIAction;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.service.APIApplicationService;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
*
* File Name: APIApplicationGetAction.java (êRç∏åãâ åüçı)
*
* Created: 2017/6/1
* Original Author: LD
*
*-----------------------------------------------------------
*     Version        When            Who            Why
*-----------------------------------------------------------
*    1.0            2017/6/1        LD            êVãKçÏê¨
**/
public class APIApplicationGetAction extends APIAction {

    @Override
    protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response) throws Exception {
        //ÇvÇdÇaê\çûî‘çÜ
        String ankWebMouNo = request.getParameter("ankWebMouNo");
        APIApplicationService api = (APIApplicationService)getService("API_APPLICATION_SERVICE", request);
        APIResponse apiRs = api.getApplication(ankWebMouNo);

        WriteJsonString(response, apiRs);
        return null;
    }
}
