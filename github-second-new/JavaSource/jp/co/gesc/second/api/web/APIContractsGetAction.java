package jp.co.gesc.second.api.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import jp.co.gesc.second.api.base.APIAction;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.service.APIContractService;

/**
*
* File Name: APIContractsGetAction.java (Œ_–ñî•ñŒŸõ)
*
* Created: 2017/5/22
* Original Author: YQ
*
*-----------------------------------------------------------
*     Version        When            Who            Why
*-----------------------------------------------------------
*    1.0            2017/5/22        YQ            V‹Kì¬
**/
public class APIContractsGetAction extends APIAction {

    @Override
    protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        String userId = request.getParameter("userId");
        String contractCode = request.getParameter("contractCode");
        String telPhone = request.getParameter("telPhone");
        String applicantkana = request.getParameter("applicantkana");
        String applicantkanji = request.getParameter("applicantkanji");
        String storeCd = request.getParameter("storeCd");
        String ankkohoKbn = request.getParameter("ankkohoKbn");
        String tokenCd = request.getParameter("tokenCd");
        // add by ld 2018.05.15 ĞŠOŒ_–ñÆ‰ï‘Î‰  Start
        String payFinishCode = request.getParameter("payFinishCode");
        //³”F”Ô†
        String acceptNumber = request.getParameter("acceptNumber");
        // add by ld 2018.05.15 ĞŠOŒ_–ñÆ‰ï‘Î‰   End

        APIContractService api = (APIContractService)getService("API_CONTRACT_SERVICE", request);
        // add by ld 2018.05.15 ĞŠOŒ_–ñÆ‰ï‘Î‰  Start
//        APIResponse apiRs =  api.getContracts(userId,contractCode,telPhone,applicantkana,applicantkanji,storeCd,ankkohoKbn,tokenCd);
        APIResponse apiRs =  api.getContracts(userId,contractCode,telPhone,applicantkana,applicantkanji,storeCd,ankkohoKbn,tokenCd,payFinishCode,acceptNumber);
        // add by ld 2018.05.15 ĞŠOŒ_–ñÆ‰ï‘Î‰   End

        WriteJsonString(response, apiRs);
        return null;
    }
}
