package jp.co.gesc.second.api.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import jp.co.gesc.second.api.base.APIAction;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.model.ContractPaper;
import jp.co.gesc.second.api.service.APIContractService;

public class APIContractPostAction extends APIAction {

    @Override
    protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        //String aplNo= request.getParameter("aplNo");
        //String userId = request.getParameter("userId");

        ContractPaper contractPaper = new ContractPaper();
        contractPaper.setAplNo(request.getParameter("aplNo"));
        contractPaper.setUserId(request.getParameter("userId"));
        contractPaper.setUserName(request.getParameter("username"));
        contractPaper.setUserDiv(request.getParameter("userDiv"));
        
        contractPaper.setYakusyokuKana(request.getParameter("yakusyokuKana"));
        contractPaper.setYakusyokuKanzi(request.getParameter("yakusyokuKanzi"));
        contractPaper.setDisplayMoney(request.getParameter("display"));
        contractPaper.setDownloadBaseUrl(request.getScheme()+"://"+
                           request.getServerName()+":"+
                           request.getServerPort()+
                           request.getContextPath()+"/");

        APIContractService api = (APIContractService)getService("API_CONTRACT_SERVICE", request);
        APIResponse apiRs =  api.postContractPaper(contractPaper,request.getServletContext());
        WriteJsonString(response, apiRs);


        return null;
    }

}
