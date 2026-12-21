package jp.co.gesc.second.api.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import jp.co.gesc.second.api.base.APIAction;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.model.Application;
import jp.co.gesc.second.api.model.RequestHeader;
import jp.co.gesc.second.api.service.APIApplicationService;

public class APIApplicationPatchAction extends APIAction {

    @Override
    protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        RequestHeader reqHeader = new RequestHeader();

        reqHeader.setUserId(request.getParameter("userId"));
        reqHeader.setUsername(request.getParameter("username"));
        reqHeader.setUserDiv(request.getParameter("userDiv"));
        reqHeader.setStoreCode(request.getParameter("storeCode"));
        reqHeader.setStoreName(request.getParameter("storeName"));

        Application app = new Application();
        app.setAplNo(request.getParameter("aplNo"));                //整理番号
        app.setRate(request.getParameter("rate"));                  //料率
        app.setSalseComment(request.getParameter("salseComment"));  //連絡コメント
        app.setRecordVersion(request.getParameter("recordversion"));//申込レコードバージョン
        app.setSalesRecordversion(request.getParameter("salesRecordversion"));
        app.setStoreCd(request.getParameter("storeCd"));
        app.setAutofaxButtonStatus(request.getParameter("autofaxButtonStatus"));

        APIApplicationService api = (APIApplicationService)getService("API_APPLICATION_SERVICE", request);
        APIResponse apiRs =  api.patchApplication(reqHeader, app);
        WriteJsonString(response, apiRs);

        return null;
    }
}
