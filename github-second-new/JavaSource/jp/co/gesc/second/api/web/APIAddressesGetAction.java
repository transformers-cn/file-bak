package jp.co.gesc.second.api.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import jp.co.gesc.second.api.base.APIAction;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.service.APIMasterDataService;

public class APIAddressesGetAction extends APIAction {

    @Override
    protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        String zip1 = request.getParameter("zip1");
        String zip2 = request.getParameter("zip2");
        String address = request.getParameter("address");
        String cityCode = request.getParameter("cityCode");
        String cityCodeIto = request.getParameter("cityCodeIto");
        
        APIMasterDataService api = (APIMasterDataService)getService("API_MASTERDATA_SERVICE", request);
        APIResponse apiRs =  api.searchAddressesByZip(zip1, zip2,address,cityCode,cityCodeIto);
        WriteJsonString(response, apiRs);

        return null;
    }

}
