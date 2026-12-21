package jp.co.gesc.second.api.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import jp.co.gesc.second.api.base.APIAction;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.service.APIMasterDataService;

/**
*
* File Name: APICorporateTypeGetAction.java (ñ@êlåƒèÃåüçı)
*
* Created: 2018/01/02
* Original Author: LD
*
*-----------------------------------------------------------
*     Version        When            Who            Why
*-----------------------------------------------------------
*    1.0            2018/01/02        LD            êVãKçÏê¨
**/
public class APICorporateTypesGetAction extends APIAction {

    @Override
    protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        APIMasterDataService api = (APIMasterDataService)getService("API_MASTERDATA_SERVICE", request);
        APIResponse apiRs =  api.getCorporateTypes();
        WriteJsonString(response, apiRs);
        return null;
    }
}
