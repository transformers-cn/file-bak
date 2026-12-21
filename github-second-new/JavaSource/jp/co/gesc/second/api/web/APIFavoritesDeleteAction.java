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
* File Name: APIFavoritesDeleteAction.java (お気に入り削除)
*
* Created: 2017/4/20
* Original Author: LD
*
*-----------------------------------------------------------
*     Version        When            Who            Why
*-----------------------------------------------------------
*    1.0            2017/4/20        LD            新規作成
**/
public class APIFavoritesDeleteAction extends APIAction {

    @Override
    protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response) throws Exception {
        //ストアコード
        String storeCd = request.getParameter("storeCd");
        //ユーザＩＤ（社員ID）
        String userId = request.getParameter("userId");

        APIFavoritesStoreService api = (APIFavoritesStoreService)getService("API_FAVORITESSTORE_SERVICE", request);
        APIResponse apiRs =  api.deleteFavoritesStore(userId, storeCd);

        WriteJsonString(response, apiRs);
        return null;
    }
}
