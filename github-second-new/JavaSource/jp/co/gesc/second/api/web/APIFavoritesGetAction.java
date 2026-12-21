package jp.co.gesc.second.api.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import jp.co.gesc.second.api.base.APIAction;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.service.APIFavoritesStoreService;

/**
*
* File Name: APIFavoritesGetAction.java (Ç®ãCÇ…ì¸ÇËåüçı)
*
* Created: 2017/5/04
* Original Author: YQ
*
*-----------------------------------------------------------
*Å@Version    When            Who            Why
*-----------------------------------------------------------
*    1.0        2017/5/04        YQ            êVãKçÏê¨
**/
public class APIFavoritesGetAction extends APIAction {

    @Override
    protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response) throws Exception {
        String userId = request.getParameter("userId");

        APIFavoritesStoreService api = (APIFavoritesStoreService)getService("API_FAVORITESSTORE_SERVICE", request);
        APIResponse apiRs = api.getFavoritesStores(userId);
        WriteJsonString(response, apiRs);
        return null;
    }
}
