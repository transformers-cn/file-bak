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
* File Name: APICitiesGetAction.java (ésãÊí¨ë∫åüçı)
*
* Created: 2017/4/20
* Original Author: LD
*
*-----------------------------------------------------------
*     Version        When            Who            Why
*-----------------------------------------------------------
*    1.0            2017/4/20        LD            êVãKçÏê¨
**/
public class APICitiesGetAction extends APIAction {

    @Override
    protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        APIMasterDataService api = (APIMasterDataService)getService("API_MASTERDATA_SERVICE", request);
        APIResponse apiRs =  api.getCities();

        WriteJsonString(response, apiRs);
        return null;
    }
}
