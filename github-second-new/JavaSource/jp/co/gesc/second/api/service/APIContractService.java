package jp.co.gesc.second.api.service;

import javax.servlet.ServletContext;

import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.model.ContractImage;
import jp.co.gesc.second.api.model.ContractPaper;

public interface APIContractService {

    // modify by ld 2018.05.15 社外契約照会対応  Start
//    public APIResponse getContracts(String userId, String contractCode, String telPhone, String applicantkana,
//    		String applicantkanji, String storeCd, String ankkohoKbn, String tokenCd);
    public APIResponse getContracts(String userId, String contractCode, String telPhone, String applicantkana,
    		String applicantkanji, String storeCd, String ankkohoKbn, String tokenCd, String payFinishCode,
    			String acceptNumber);
    // modify by ld 2018.05.15 社外契約照会対応   End

    public APIResponse getContract(String userId,String contractCode);

    public APIResponse postContractPaper(ContractPaper contractPaper,ServletContext context);

    public APIResponse putContractPaper(String userId,ContractImage contractImage,ServletContext context);
    // add by ld 2018.03.12 SMART SECOND引用対応  Start
    public APIResponse getCorporatesCsm(String userId,String ankkokno);
    // add by ld 2018.03.12 SMART SECOND引用対応  End
    // ADD 2018/10/17 WangYaoguo 大和向けカスタマイズ  Start
    public APIResponse getMailList(String userId,String storeCode);
    // ADD 2018/10/17 WangYaoguo 大和向けカスタマイズ  End

}
