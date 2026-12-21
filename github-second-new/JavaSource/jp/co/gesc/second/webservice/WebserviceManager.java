package jp.co.gesc.second.webservice;

import java.util.List;

import javax.xml.ws.BindingProvider;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.gecapital.schema.ei.eiwsexception.EIWSExceptionType;
import jp.gecapital.schema.ei.ito.apl.AplRegInType;
import jp.gecapital.schema.ei.ito.apl.AplSearchInType;
import jp.gecapital.schema.ei.ito.apl.AplUpdInType;
import jp.gecapital.wsdl.ei.cdb.esbcustomerservice.ESBCustomerService;
import jp.gecapital.wsdl.ei.cdb.esbtdbservice.ESBTDBService;
import jp.gecapital.wsdl.ei.ito.esbaplpservice.ESBAplPService;
import jp.gecapital.wsdl.ei.ito.esbaplservice.ESBAplService;
import jp.gecapital.wsdl.ei.ito.esbaplupdpservice.ESBAplUpdPService;
import jp.gecapital.wsdl.ei.ito.esbcntfileservice.ESBCntFileService;
import jp.gecapital.wsdl.ei.otr.esbcontractservice.ESBContractService;

public class WebserviceManager {

	/** Log4jの配置 */
	private static final Log log = LogFactory.getLog(WebserviceManager.class);

	/** サービスエラーリスト */
	private List<EIWSExceptionType> exceptionList; 
	
	/** サービス結果 */
	private Object result;
	
	/** サービスユーザー名前 */
	private static final String USERNAME = javax.xml.ws.BindingProvider.USERNAME_PROPERTY;
	
	/** サービスパスワード */
	private static final String PASSWORD = javax.xml.ws.BindingProvider.PASSWORD_PROPERTY;
	// 顧客サービス1初期化
	private static ESBCustomerService esbCustomerService;
	// TDBサービス初期化
	private static ESBTDBService esbTDBService;
	// 申込照会と申込検索サービス初期化
	private static ESBAplService esbAplService;
	// 申込登録サービス初期化
	private static ESBAplPService esbAplPService;
	// 申込変更と申込変更再判定チェックサービス初期化
	private static ESBAplUpdPService esbAplUpdPService;
	// ITO サービス初期化
	private static ESBCntFileService esbCntFileService;
	
	// 2017/08/31 add by pactera for smart Second Api start
	//OTR契約サービス初期化
	private static ESBContractService esbContractService;
	// 2017/08/31 add by pactera for smart Second Api end
	
	// ESB_USER
	private String esb_user=null;
	// ESB_PASS
	private String esb_pass=null;
	// esb_host
	private String esb_host;
	/**
	 * 取引先情報照会
	 * 
	 * @param String accCd
	 * @return boolean
	 * @throws Exception 
	 * @throws なし 
	 */
	public boolean custInq(String accCd) throws Exception {
		
        try {
        	log.info("取引先情報照会custInq  START ");
        	if (esbCustomerService == null) {
        		esbCustomerService = new jp.gecapital.wsdl.ei.cdb.esbcustomerservice.ESBCustomerService();
        	}
        	jp.gecapital.wsdl.ei.cdb.esbcustomerservice.ESBCustomerPortType port =esbCustomerService.getESBCustomerPortType();
            java.util.Map<String, Object> reqContext = ((javax.xml.ws.BindingProvider) port).getRequestContext();
            reqContext.put(USERNAME, getEsb_user());
            reqContext.put(PASSWORD, getEsb_pass());
            reqContext.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY,  getEsb_host()+SystemConstant.ESBCUSTOMERSERVICE);
            log.info("取引先情報照会custInq 送信 ");
            this.setResult(port.custInq(accCd));
            log.info("取引先情報照会custInq  END ");
        } catch (jp.gecapital.wsdl.ei.cdb.esbcustomerservice.EIWSException ex) {
	       	 this.setExceptionList(ex.getFaultInfo().getEIWSException());
	         return false;
        } catch (Exception ex){
        	throw ex;
        }
        return true;
	}
	/**
	 * TDB情報照会
	 * 
	 * @param String tdbCd
	 * @return boolean
	 * @throws Exception 
	 * @throws なし 
	 */
	public boolean tdbInquiry(String tdbCd) throws Exception {
        try { 
        	log.info("TDB情報照会tdbInquiry  START ");
        	if (esbTDBService == null) {
        		esbTDBService = new jp.gecapital.wsdl.ei.cdb.esbtdbservice.ESBTDBService();
        	}
        	jp.gecapital.wsdl.ei.cdb.esbtdbservice.ESBTDBPortType port = esbTDBService.getESBTDBPortType();
            java.util.Map<String, Object> reqContext = ((javax.xml.ws.BindingProvider) port).getRequestContext();
            reqContext.put(USERNAME, getEsb_user());
            reqContext.put(PASSWORD, getEsb_pass());
            reqContext.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY,  getEsb_host()+SystemConstant.ESBTDBSERVICE);
            log.info("TDB情報照会tdbInquiry  送信 ");
            this.setResult(port.tdbInquiry(tdbCd));
            log.info("TDB情報照会tdbInquiry  END ");
        } catch (jp.gecapital.wsdl.ei.cdb.esbtdbservice.EIWSException ex) {
            this.setExceptionList(ex.getFaultInfo().getEIWSException());
            return false;
        } catch (Exception ex){
        	throw ex;
        }
        return true;
	}
	/**
	 * 申込検索
	 * 
	 * @param String tdbCd
	 * @return boolean
	 * @throws なし 
	 */
	public boolean aplSearch(AplSearchInType aplSearchIn)  throws Exception{
        try { 
        	log.info("申込検索aplSearch  START ");
        	if (esbAplService == null) {
        		esbAplService = new jp.gecapital.wsdl.ei.ito.esbaplservice.ESBAplService();
        	}
        	jp.gecapital.wsdl.ei.ito.esbaplservice.ESBAplPortType port = esbAplService.getESBAplService();
            java.util.Map<String, Object> reqContext = ((javax.xml.ws.BindingProvider) port).getRequestContext();
            reqContext.put(USERNAME, getEsb_user());
            reqContext.put(PASSWORD, getEsb_pass());
            reqContext.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY,  getEsb_host()+SystemConstant.ESBAPLSERVICE);
            log.info("申込検索aplSearch  送信 ");
            this.setResult(port.aplSearch(aplSearchIn));
            log.info("申込検索aplSearch  END ");
        } catch (jp.gecapital.wsdl.ei.ito.esbaplservice.EIWSException ex) {
            this.setExceptionList(ex.getFaultInfo().getEIWSException());
            return false;
        } catch (Exception ex){
        	throw ex;
        }
        return true;
	}
	/**
	 * 申込登録
	 * 
	 * @param AplRegInType aplReqIn
	 * @return boolean
	 * @throws なし 
	 */
	public boolean aplReg(AplRegInType aplReqIn)  throws Exception{
		
        try {
        	log.info("申込登録aplReg  START ");
        	if (esbAplPService == null) {
        		esbAplPService = new jp.gecapital.wsdl.ei.ito.esbaplpservice.ESBAplPService();
        	}
        	jp.gecapital.wsdl.ei.ito.esbaplpservice.ESBAplPPortType port =esbAplPService.getESBAplPService();
            java.util.Map<String, Object> reqContext = ((javax.xml.ws.BindingProvider) port).getRequestContext();
            reqContext.put(USERNAME, getEsb_user());
            reqContext.put(PASSWORD, getEsb_pass());
            reqContext.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY,   getEsb_host()+SystemConstant.ESBAPLPSERVICE);
            log.info("申込登録aplReg 送信 ");
            this.setResult(port.aplReg(aplReqIn));
            log.info("申込登録aplReg  END ");
        } catch (jp.gecapital.wsdl.ei.ito.esbaplpservice.EIWSException ex) {
	       	 this.setExceptionList(ex.getFaultInfo().getEIWSException());
	         return false;
        } catch (Exception ex){
        	throw ex;
        }
        return true;
	}
	/**
	 * 申込情報取得
	 * 
	 * @param String aplNo
	 * @return boolean
	 * @throws なし 
	 */
	public boolean aplInq(String aplNo)  throws Exception{
		
        try {
        	log.info("申込情報取得aplInq  START ");
        	if (esbAplService == null) {
        		esbAplService = new jp.gecapital.wsdl.ei.ito.esbaplservice.ESBAplService();
        	}
        	jp.gecapital.wsdl.ei.ito.esbaplservice.ESBAplPortType port = esbAplService.getESBAplService();
            java.util.Map<String, Object> reqContext = ((javax.xml.ws.BindingProvider) port).getRequestContext();
            reqContext.put(USERNAME, getEsb_user());
            reqContext.put(PASSWORD, getEsb_pass());
            reqContext.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY,  getEsb_host()+SystemConstant.ESBAPLSERVICE);
            log.info("申込情報取得aplInq 送信 ");
            this.setResult(port.aplInq(aplNo));
            log.info("申込情報取得aplInq  END ");
        } catch (jp.gecapital.wsdl.ei.ito.esbaplservice.EIWSException ex) {
	       	 this.setExceptionList(ex.getFaultInfo().getEIWSException());
	         return false;
        } catch (Exception ex){
        	throw ex;
        }
        return true;
	}
	
	/**
	 * 再判定チェック
	 * 
	 * @param AplUpdInType aplUpdInType
	 * @return boolean
	 * @throws なし 
	 */
	public boolean aplUpdChk(AplUpdInType aplUpdInType)  throws Exception{
		
        try {
        	log.info("再判定チェックaplUpdChk  START ");
        	if (esbAplUpdPService == null) {
        		esbAplUpdPService = new jp.gecapital.wsdl.ei.ito.esbaplupdpservice.ESBAplUpdPService();
        	}
        	jp.gecapital.wsdl.ei.ito.esbaplupdpservice.ESBAplUpdPPortType port = esbAplUpdPService.getESBAplUpdPService();
            java.util.Map<String, Object> reqContext = ((javax.xml.ws.BindingProvider) port).getRequestContext();
            reqContext.put(USERNAME, getEsb_user());
            reqContext.put(PASSWORD, getEsb_pass());
            reqContext.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY,  getEsb_host()+SystemConstant.ESBAPLUPDPSERVICE);
            log.info("再判定チェックaplUpdChk 送信 ");
            this.setResult(port.aplUpdChk(aplUpdInType));
            log.info("再判定チェックaplUpdChk  END ");
        } catch (jp.gecapital.wsdl.ei.ito.esbaplupdpservice.EIWSException ex) {
	       	 this.setExceptionList(ex.getFaultInfo().getEIWSException());
	         return false;
        } catch (Exception ex){
        	throw ex;
        }
        return true;
	}
	/**
	 * 申込変更
	 * 
	 * @param AplUpdInType aplUpdInType
	 * @return boolean
	 * @throws なし 
	 */
	public boolean aplUpd(AplUpdInType aplUpdInType)  throws Exception{
		
        try {
        	log.info("申込変更aplUpd  START ");
        	if (esbAplUpdPService == null) {
        		esbAplUpdPService = new jp.gecapital.wsdl.ei.ito.esbaplupdpservice.ESBAplUpdPService();
        	}
        	jp.gecapital.wsdl.ei.ito.esbaplupdpservice.ESBAplUpdPPortType port = esbAplUpdPService.getESBAplUpdPService();
            java.util.Map<String, Object> reqContext = ((javax.xml.ws.BindingProvider) port).getRequestContext();
            reqContext.put(USERNAME, getEsb_user());
            reqContext.put(PASSWORD, getEsb_pass());
            reqContext.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY,  getEsb_host()+SystemConstant.ESBAPLUPDPSERVICE);
            log.info("申込変更aplUpd 送信 ");
            this.setResult(port.aplUpd(aplUpdInType));
            log.info("申込変更aplUpd  END ");
        } catch (jp.gecapital.wsdl.ei.ito.esbaplupdpservice.EIWSException ex) {
	       	 this.setExceptionList(ex.getFaultInfo().getEIWSException());
	         return false;
        } catch (Exception ex){
        	throw ex;
        }
        return true;
	}
	
	/**
	 *　契約書出力日更新
	 * 
	 * @param AplUpdInType aplUpdInType
	 * @return boolean
	 * @throws なし 
	 */
	public boolean cntFileDtUpd(String aplno,String isGUcd,String printDate)  throws Exception{
		
        try {
        	log.info("契約書出力日更新cntFileDtUpd  START ");
        	if (esbCntFileService == null) {
        		esbCntFileService = new jp.gecapital.wsdl.ei.ito.esbcntfileservice.ESBCntFileService();
        	}
        	jp.gecapital.wsdl.ei.ito.esbcntfileservice.ESBCntFilePortType port = esbCntFileService.getESBCntFilePortTypeBindingPort();
            java.util.Map<String, Object> reqContext = ((javax.xml.ws.BindingProvider) port).getRequestContext();
            reqContext.put(USERNAME, getEsb_user());
            reqContext.put(PASSWORD, getEsb_pass());
            reqContext.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, getEsb_host()+SystemConstant.ESBCNTFILESERVICE);
            log.info("契約書出力日更新cntFileDtUpd 送信 ");
            this.setResult(port.cntFileDtUpd(aplno,isGUcd,printDate));
            log.info("契約書出力日更新cntFileDtUpd  END ");
        } catch (jp.gecapital.wsdl.ei.ito.esbcntfileservice.EIWSException ex) { 
	       	 this.setExceptionList(ex.getFaultInfo().getEIWSException());
	         return false;
        } catch (Exception ex){
        	throw ex;
        }
        return true;
	}
	
	// 2017/08/31 add by pactera for smart Second Api start
    /**
     * 支払履歴照会
     *
     * @param String accCd
     * @param String conNo
     * @return boolean
     * @throws Exception
     * @throws なし
     */
    public boolean conPayHisInq(String accCd,String conNo) throws Exception {

        try {
            log.info("回収予定実績照会conPayHisInq  START ");
            if (esbContractService == null) {
                esbContractService = new jp.gecapital.wsdl.ei.otr.esbcontractservice.ESBContractService();
            }
            jp.gecapital.wsdl.ei.otr.esbcontractservice.ESBContractPortType port = esbContractService.getESBContractPortType();
            java.util.Map<String, Object> reqContext = ((javax.xml.ws.BindingProvider) port).getRequestContext();
            reqContext.put(USERNAME, getEsb_user());
            reqContext.put(PASSWORD, getEsb_pass());
            reqContext.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY,  getEsb_host()+SystemConstant.ESBOTRCONTRACTSERVICE);
            log.info("回収予定実績照会conPayHisInq 送信 ");
            this.setResult(port.conPayHisInq(accCd, conNo));
            log.info("回収予定実績照会conPayHisInq  END ");
        } catch (jp.gecapital.wsdl.ei.otr.esbcontractservice.EIWSException ex) {
                this.setExceptionList(ex.getFaultInfo().getEIWSException());
             return false;
        } catch (Exception ex){
            throw ex;
        }
        return true;
    }
	// 2017/08/31 add by pactera for smart Second Api end
	
	public List<EIWSExceptionType> getExceptionList() {
		return exceptionList;
	}

	public void setExceptionList(List<EIWSExceptionType> exceptionList) {
		this.exceptionList = exceptionList;
	}

	public Object getResult() {
		return result;
	}

	public void setResult(Object result) {
		this.result = result;
	}
	public ESBCustomerService getEsbCustomerService() {
		return esbCustomerService;
	}
	public void setEsbCustomerService(ESBCustomerService esbCustomerService) {
		this.esbCustomerService = esbCustomerService;
	}
	public ESBTDBService getEsbTDBService() {
		return esbTDBService;
	}
	public void setEsbTDBService(ESBTDBService esbTDBService) {
		this.esbTDBService = esbTDBService;
	}
	public ESBAplService getEsbAplService() {
		return esbAplService;
	}
	public void setEsbAplService(ESBAplService esbAplService) {
		this.esbAplService = esbAplService;
	}
	public ESBAplPService getEsbAplPService() {
		return esbAplPService;
	}
	public void setEsbAplPService(ESBAplPService esbAplPService) {
		this.esbAplPService = esbAplPService;
	}
	public ESBAplUpdPService getEsbAplUpdPService() {
		return esbAplUpdPService;
	}
	public void setEsbAplUpdPService(ESBAplUpdPService esbAplUpdPService) {
		this.esbAplUpdPService = esbAplUpdPService;
	}
	public ESBCntFileService getEsbCntFileService() {
		return esbCntFileService;
	}
	public void setEsbCntFileService(ESBCntFileService esbCntFileService) {
		this.esbCntFileService = esbCntFileService;
	}
	public String getEsb_user() {
		if(esb_user==null){
			esb_user=SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ESB_WEBSERVICE_USER);
		}
		return esb_user;
	}
	public void setEsb_user(String esb_user) {
		this.esb_user = esb_user;
	}
	public String getEsb_pass() {
		if(esb_pass==null){
			esb_pass=SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ESB_WEBSERVICE_PWD);
		}
		return esb_pass;
	}
	public void setEsb_pass(String esb_pass) {
		this.esb_pass = esb_pass;
	}
	public String getEsb_host() {
		if(esb_host==null){
			esb_host=SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ESB_HOST);
		}
		return esb_host;
	}
	public void setEsb_host(String esb_host) {
		this.esb_host = esb_host;
	}
	
	// 2017/08/31 add by pactera for smart Second Api start
    /**
     * @return esbContractService
     */
    public static ESBContractService getEsbContractService() {
        return esbContractService;
    }
    /**
     * @param esbContractService セットする esbContractService
     */
    public static void setEsbContractService(ESBContractService esbContractService) {
        WebserviceManager.esbContractService = esbContractService;
    }
	// 2017/08/31 add by pactera for smart Second Api end	
}
