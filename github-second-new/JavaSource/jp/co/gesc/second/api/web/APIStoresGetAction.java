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
* File Name: APIStoresGetAction.java (ストア検索)
*
* Created: 2017/5/18
* Original Author: YQ
*
*-----------------------------------------------------------
*     Version        When            Who            Why
*-----------------------------------------------------------
*    1.0            2017/5/18        YQ            新規作成
**/
public class APIStoresGetAction extends APIAction {

    @Override
    protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response) throws Exception {
        String userId = request.getParameter("userId");
        String storeCode = request.getParameter("storeCode");
        String storeName = request.getParameter("storeName");
        String branchName = request.getParameter("branchName");

        APIMasterDataService api = (APIMasterDataService)getService("API_MASTERDATA_SERVICE", request);
        APIResponse apiRs =  api.searchStores(userId,storeCode, storeName, branchName);
        WriteJsonString(response, apiRs);
        return null;
    }
}
