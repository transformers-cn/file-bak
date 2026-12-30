package jp.co.smfl.second.webservice;

import java.net.URI;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import jakarta.xml.ws.BindingProvider;
import jp.co.smfl.base.constant.OtsukaConstants;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.util.StringUtil;
import jp.co.smfl.base.util.SystemConstantPropertyUtil;
import jp.co.smfl.second.config.OtsukaProperties;
import jp.gecapital.schema.ei.cdb.customer.CustInqResponse;
import jp.gecapital.schema.ei.cdb.customer.CustSearchInType;
import jp.gecapital.schema.ei.cdb.customer.CustSearchResponse;
import jp.gecapital.schema.ei.eiwsexception.EIWSExceptionType;
import jp.gecapital.schema.ei.ito.apl.AplBankAccountSearchInType;
import jp.gecapital.schema.ei.ito.apl.AplDigitalCntAccountInqInType;
import jp.gecapital.schema.ei.ito.apl.AplDigitalCntAppUpdInType;
import jp.gecapital.schema.ei.ito.apl.AplDigitalCntAppendedFileUpdInType;
import jp.gecapital.schema.ei.ito.apl.AplDigitalCntGrntUpdInType;
import jp.gecapital.schema.ei.ito.apl.AplDigitalCntUpdInType;
import jp.gecapital.schema.ei.ito.apl.AplRegInType;
import jp.gecapital.schema.ei.ito.apl.AplRegOutType;
import jp.gecapital.schema.ei.ito.apl.AplSearchInType;
import jp.gecapital.schema.ei.ito.apl.AplSearchOutDetail;
import jp.gecapital.schema.ei.ito.apl.AplSearchOutType;
import jp.gecapital.schema.ei.ito.apl.AplUpdInType;
import jp.gecapital.wsdl.ei.cdb.customerservice.CustomerService;
import jp.gecapital.wsdl.ei.ito.aplservice.AplRegPortType;
import jp.gecapital.wsdl.ei.ito.aplservice.AplRegService;
import jp.gecapital.wsdl.ei.ito.aplservice.AplService;
import jp.gecapital.wsdl.ei.ito.cntfileservice.CntFileService;
import jp.gecapital.wsdl.ei.otr.contractservice.ContractService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 概要： WebserviceManager.java
 * 作成者： wd807033 
 * 作成日: 2026/12/15 
 * 変更履歴：
 *   2026/12/15 wd807033 新規作成
 * 
 */

@Slf4j
@Service
@RequiredArgsConstructor
public class WebserviceManager {

	/** Log4jの定義 */
	private final Logger logger = LoggerFactory.getLogger(getClass());

	/** サービスエラーリスト */
	private List<EIWSExceptionType> exceptionList; 
	
	/** サービス結果 */
	private Object result;
	
	// ESB_USER
	private String esb_user=null;
	// ESB_PASS
	private String esb_pass=null;
	
	private jp.gecapital.schema.ei.cdb.customer.EIWSExceptionType exception;
	
	/** サービスユーザー名前 */
	private static final String USERNAME = jakarta.xml.ws.BindingProvider.USERNAME_PROPERTY;
	
	/** サービスパスワード */
	private static final String PASSWORD = jakarta.xml.ws.BindingProvider.PASSWORD_PROPERTY;
	
	// SCRUM顧客サービス初期化
	@Autowired
	private static CustomerService esbCustomerService;
	
	// ITO申込照会、申込検索サービス、申込変更、申込変更再判定チェックサービス初期化
	@Autowired
	private static AplService esbAplService;
	
	// ITO申込登録サービス初期化
	@Autowired
	private static AplRegService esbAplPService;

	// ITO契約書出力日更新サービス初期化
	@Autowired
	private static CntFileService esbCntFileService;
	
	//　SCRUM契約サービス初期化
	@Autowired
	private static ContractService esbContractService;
	
	/**
	 * 取引先情報照会
	 * 
	 * @param String accCd			取引先番号
	 * @param String accSectionCd	取引先部署番号
	 * @return boolean
	 * @throws Exception 
	 * @throws なし 
	 */
	public boolean custInq(String accCd, String accSectionCd) throws Exception {
		
        try {
        	logger.info("取引先情報照会custInq  START ");
        	if (esbCustomerService == null) {
        		esbCustomerService = new jp.gecapital.wsdl.ei.cdb.customerservice.CustomerService();
        	}
        	jp.gecapital.wsdl.ei.cdb.customerservice.CustomerPortType port =esbCustomerService.getCustomerPortType();
            java.util.Map<String, Object> reqContext = ((jakarta.xml.ws.BindingProvider) port).getRequestContext();
            reqContext.put(USERNAME, getEsb_user());
            reqContext.put(PASSWORD, getEsb_pass());
            logger.info("取引先情報照会custInq 送信 ");
            CustInqResponse custInqResponse = port.custInq(accCd, accSectionCd);
            if(custInqResponse!=null && custInqResponse.getEIWSException()!=null){
            	this.setException(custInqResponse.getEIWSException());
            	return false;
            }else{
            	 this.setResult(custInqResponse.getCustInqOut());
            }
            logger.info("取引先情報照会custInq  END ");
        } catch (Exception ex){
        	throw ex;
        }
        return true;
	}
	
	/**
	 * 取引先情報検索
	 * 
	 * @param String accCd			取引先番号
	 * @param String accSectionCd	取引先部署番号
	 * @param THS003 動作区分
	 * @return boolean
	 * @throws Exception 
	 * @throws なし 
	 */
	public boolean custSearch(String actionType, CustSearchInType accSectionCd) throws Exception {
		
        try {
        	logger.info("取引先情報検索custSearch  START ");
        	if (esbCustomerService == null) {
        		esbCustomerService = new jp.gecapital.wsdl.ei.cdb.customerservice.CustomerService();
        	}
        	jp.gecapital.wsdl.ei.cdb.customerservice.CustomerPortType port =esbCustomerService.getCustomerPortType();
            java.util.Map<String, Object> reqContext = ((jakarta.xml.ws.BindingProvider) port).getRequestContext();
            reqContext.put(USERNAME, getEsb_user());
            reqContext.put(PASSWORD, getEsb_pass());
            logger.info("取引先情報検索custSearch 送信 ");
            CustSearchResponse custSearchResponse  = port.custSearch(actionType, accSectionCd);
            if(custSearchResponse!=null && custSearchResponse.getEIWSException()!=null){
            	this.setException(custSearchResponse.getEIWSException());
            	return false;
            }else{
            	 this.setResult(custSearchResponse.getCustSearchOut().get(0));
            }
            logger.info("取引先情報検索custSearch  END ");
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
        	logger.info("申込検索aplSearch  START ");
        	if (esbAplService == null) {
        		esbAplService = new jp.gecapital.wsdl.ei.ito.aplservice.AplService();
        	}
        	jp.gecapital.wsdl.ei.ito.aplservice.AplPortType port = esbAplService.getAplPortTypeBindingPort();
            java.util.Map<String, Object> reqContext = ((jakarta.xml.ws.BindingProvider) port).getRequestContext();
            reqContext.put(USERNAME, getEsb_user());
            reqContext.put(PASSWORD, getEsb_pass());
            logger.info("申込検索aplSearch  送信 ");
            this.setResult(port.aplSearch(aplSearchIn));
            // founded_ym=0の場合、空白に設定
            AplSearchOutDetail outDetail=(AplSearchOutDetail) getResult();
			if (outDetail != null && outDetail.getDetailsNumber() > 0) {
				List<AplSearchOutType> outType = outDetail.getApldatalist();
				for (int i = 0; i < outType.size(); i++) {
					AplSearchOutType outObj = outType.get(i);
					if (StringUtil.equals(outObj.getFoundedYm(), "0")) {
						outObj.setFoundedYm("");
					}
				}
			}
            logger.info("申込検索aplSearch  END ");
        } catch (jp.gecapital.wsdl.ei.ito.aplservice.EIWSException ex) {
            this.setExceptionList(ex.getFaultInfo().getEIWSException());
            return false;
        } catch (Exception ex){
        	throw ex;
        }
        return true;
	}
	
	/**
	 * 申込登録（大塚商会の与信依頼データの登録）
	 * 
	 * @param AplRegInType aplReqIn
	 * @return boolean
	 * @throws なし 
	 */
	private final OtsukaProperties props;
	
	public boolean aplReg_Otsuka(AplRegInType aplReqIn) {
        String iraiNo = aplReqIn != null ? aplReqIn.getIraiNo() : "null";
        OtsukaProperties.Esb esb = props.getEsb();

        if (!esb.isEnabled()) {
            log.info("[ESB Disabled] Skipping remote SOAP call. Validated AplRegInType for iraiNo={}, storeCD={}, styleType={}, collectTimes={}, cntAmt={}",
                    iraiNo,
                    aplReqIn != null ? aplReqIn.getStoreCD() : "",
                    aplReqIn != null ? aplReqIn.getStyleType() : "",
                    aplReqIn != null ? aplReqIn.getCollectTimes() : 0,
                    aplReqIn != null ? aplReqIn.getCNTAMT() : "");
            return true;
        }

        try {
            // エンドポイントURLからWSDLクライアントを生成する
            AplRegService service;
            if (StringUtils.hasText(esb.getEndpointUrl())) {
                String rawUrl = esb.getEndpointUrl().trim();
                String wsdlLocation = rawUrl.toLowerCase().endsWith(OtsukaConstants.WSDL_QUERY_SUFFIX)
                        ? rawUrl
                        : rawUrl + OtsukaConstants.WSDL_QUERY_SUFFIX;
                service = new AplRegService(URI.create(wsdlLocation).toURL());
            } else {
                service = new AplRegService();
            }
            AplRegPortType port = service.getAplPortTypeBindingPort();

            // 認証情報およびタイムアウト設定をバインディングへ設定する
            Map<String, Object> reqContext = ((BindingProvider) port).getRequestContext();
            reqContext.put(BindingProvider.USERNAME_PROPERTY, esb.getUsername());
            reqContext.put(BindingProvider.PASSWORD_PROPERTY, esb.getPassword());
            if (StringUtils.hasText(esb.getEndpointUrl())) {
                reqContext.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, esb.getEndpointUrl());
            }
            reqContext.put("com.sun.xml.ws.connect.timeout", esb.getConnectTimeoutMs());
            reqContext.put("com.sun.xml.ws.request.timeout", esb.getReadTimeoutMs());

            // SOAP電文を送信して応答結果を取得する
            log.info("Calling ESB AplReg WebService. iraiNo={}", iraiNo);
            AplRegOutType result = port.aplReg(aplReqIn);

            if (result == null || !"0".equals(result.getStatus())) {
                log.error("ESB AplReg returned error. iraiNo={}, status={}",
                        iraiNo, result != null ? result.getStatus() : "null");
                return false;
            }

            log.info("ESB AplReg succeeded. iraiNo={}", iraiNo);
            return true;
        } catch (Exception e) {
            log.error("ESB AplReg WebService exception. iraiNo={}", iraiNo, e);
            return false;
        }
	}
	
	/**
	 * 申込登録（大塚商会以外の申込登録）
	 * 
	 * @param AplRegInType aplReqIn
	 * @return boolean
	 * @throws なし 
	 */
	public boolean aplReg(AplRegInType aplReqIn)  throws Exception{
		
        try {
        	logger.info("申込登録aplReg  START ");
        	if (esbAplPService == null) {
        		esbAplPService = new jp.gecapital.wsdl.ei.ito.aplservice.AplRegService();
        	}
        	jp.gecapital.wsdl.ei.ito.aplservice.AplRegPortType port =esbAplPService.getAplPortTypeBindingPort();
            java.util.Map<String, Object> reqContext = ((jakarta.xml.ws.BindingProvider) port).getRequestContext();
            reqContext.put(USERNAME, getEsb_user());
            reqContext.put(PASSWORD, getEsb_pass());
            logger.info("申込登録aplReg 送信 ");
            this.setResult(port.aplReg(aplReqIn));
            logger.info("申込登録aplReg  END ");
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
        	logger.info("申込情報取得aplInq  START ");
        	if (esbAplService == null) {
        		esbAplService = new jp.gecapital.wsdl.ei.ito.aplservice.AplService();
        	}
        	jp.gecapital.wsdl.ei.ito.aplservice.AplPortType port = esbAplService.getAplPortTypeBindingPort();
            java.util.Map<String, Object> reqContext = ((jakarta.xml.ws.BindingProvider) port).getRequestContext();
            reqContext.put(USERNAME, getEsb_user());
            reqContext.put(PASSWORD, getEsb_pass());
            logger.info("申込情報取得aplInq 送信 ");
            this.setResult(port.aplInq(aplNo));
            logger.info("申込情報取得aplInq  END ");
        } catch (jp.gecapital.wsdl.ei.ito.aplservice.EIWSException ex) {
	       	 this.setExceptionList(ex.getFaultInfo().getEIWSException());
	         return false;
        } catch (Exception ex){
        	throw ex;
        }
        return true;
	}
	
	/**
	 * 引落口座情報検索データリスト取得
	 * 
	 * @param String aplNo
	 * @return boolean
	 * @throws なし 
	 */
	public boolean aplBankAccountSearch(AplBankAccountSearchInType aplNo)  throws Exception{
		
        try {
        	logger.info("引落口座情報検索データリスト取得 aplBankAccountSearch  START ");
        	if (esbAplService == null) {
        		esbAplService = new jp.gecapital.wsdl.ei.ito.aplservice.AplService();
        	}
        	jp.gecapital.wsdl.ei.ito.aplservice.AplPortType port = esbAplService.getAplPortTypeBindingPort();
            java.util.Map<String, Object> reqContext = ((jakarta.xml.ws.BindingProvider) port).getRequestContext();
            reqContext.put(USERNAME, getEsb_user());
            reqContext.put(PASSWORD, getEsb_pass());
            logger.info("引落口座情報検索データリスト取得 aplBankAccountSearch 送信 ");
            this.setResult(port.aplBankAccountSearch(aplNo));
            logger.info("引落口座情報検索データリスト取得 aplBankAccountSearch  END ");
        } catch (jp.gecapital.wsdl.ei.ito.aplservice.EIWSException ex) {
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
        	logger.info("再判定チェックaplUpdChk  START ");
        	if (esbAplService == null) {
        		esbAplService = new jp.gecapital.wsdl.ei.ito.aplservice.AplService();
        	}
        	jp.gecapital.wsdl.ei.ito.aplservice.AplPortType port = esbAplService.getAplPortTypeBindingPort();
            java.util.Map<String, Object> reqContext = ((jakarta.xml.ws.BindingProvider) port).getRequestContext();
            reqContext.put(USERNAME, getEsb_user());
            reqContext.put(PASSWORD, getEsb_pass());
            logger.info("再判定チェックaplUpdChk 送信 ");
            this.setResult(port.aplUpdChk(aplUpdInType));
            logger.info("再判定チェックaplUpdChk  END ");
        } catch (jp.gecapital.wsdl.ei.ito.aplservice.EIWSException ex) {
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
        	logger.info("申込変更aplUpd  START ");
        	if (esbAplService == null) {
        		esbAplService = new jp.gecapital.wsdl.ei.ito.aplservice.AplService();
        	}
        	jp.gecapital.wsdl.ei.ito.aplservice.AplPortType port = esbAplService.getAplPortTypeBindingPort();
            java.util.Map<String, Object> reqContext = ((jakarta.xml.ws.BindingProvider) port).getRequestContext();
            reqContext.put(USERNAME, getEsb_user());
            reqContext.put(PASSWORD, getEsb_pass());
            logger.info("申込変更aplUpd 送信 ");
            this.setResult(port.aplUpd(aplUpdInType));
            logger.info("申込変更aplUpd  END ");
        } catch (jp.gecapital.wsdl.ei.ito.aplservice.EIWSException ex) {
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
        	logger.info("契約書出力日更新cntFileDtUpd  START ");
        	if (esbCntFileService == null) {
        		esbCntFileService = new jp.gecapital.wsdl.ei.ito.cntfileservice.CntFileService();
        	}
        	jp.gecapital.wsdl.ei.ito.cntfileservice.CntFilePortType port = esbCntFileService.getCntFilePortTypeBindingPort();
            java.util.Map<String, Object> reqContext = ((jakarta.xml.ws.BindingProvider) port).getRequestContext();
            reqContext.put(USERNAME, getEsb_user());
            reqContext.put(PASSWORD, getEsb_pass());
            logger.info("契約書出力日更新cntFileDtUpd 送信 ");
            this.setResult(port.cntFileDtUpd(aplno,isGUcd,printDate));
            logger.info("契約書出力日更新cntFileDtUpd  END ");
        } catch (jp.gecapital.wsdl.ei.ito.cntfileservice.EIWSException ex) { 
	       	 this.setExceptionList(ex.getFaultInfo().getEIWSException());
	         return false;
        } catch (Exception ex){
        	throw ex;
        }
        return true;
	}
	
    /**
     * 支払履歴照会
     *
     * @param String usrCd		契約先コード
     * @param String usrSubCd	契約先部署コード
     * @param String conNo		契約番号
     * @return boolean
     * @throws Exception
     * @throws なし
     */
    public boolean conPayHisInq(String usrCd, String usrSubCd, String conNo) throws Exception {

        try {
            logger.info("回収予定実績照会conPayHisInq  START ");
            if (esbContractService == null) {
                esbContractService = new jp.gecapital.wsdl.ei.otr.contractservice.ContractService();
            }
            jp.gecapital.wsdl.ei.otr.contractservice.ContractPortType port = esbContractService.getContractPortType();
            java.util.Map<String, Object> reqContext = ((jakarta.xml.ws.BindingProvider) port).getRequestContext();
            reqContext.put(USERNAME, getEsb_user());
            reqContext.put(PASSWORD, getEsb_pass());
            logger.info("回収予定実績照会conPayHisInq 送信 ");
            this.setResult(port.conPayHisInq(usrCd, usrSubCd, conNo));
            logger.info("回収予定実績照会conPayHisInq  END ");
        } catch (Exception ex){
            throw ex;
        }
        return true;
    }
	
	/**
	 * 電子契約口座情報登録
	 * 
	 * @param String aplNo
	 * @return boolean
	 * @throws なし 
	 */
	public boolean aplDigitalCntAppUpd(AplDigitalCntAppUpdInType  aplDigitalCnt)  throws Exception{
		
        try {
        	logger.info("電子契約口座情報登録 aplDigitalCntAccountUpd  START ");
        	if (esbAplService == null) {
        		esbAplService = new jp.gecapital.wsdl.ei.ito.aplservice.AplService();
        	}
        	jp.gecapital.wsdl.ei.ito.aplservice.AplPortType port = esbAplService.getAplPortTypeBindingPort();
            java.util.Map<String, Object> reqContext = ((jakarta.xml.ws.BindingProvider) port).getRequestContext();
            reqContext.put(USERNAME, getEsb_user());
            reqContext.put(PASSWORD, getEsb_pass());
            logger.info("電子契約口座情報登録 aplDigitalCntAccountUpd 送信 ");
            this.setResult(port.aplDigitalCntAppUpd(aplDigitalCnt));
            logger.info("電子契約口座情報登録 aplDigitalCntAccountUpd  END ");
        } catch (jp.gecapital.wsdl.ei.ito.aplservice.EIWSException ex) {
	       	 this.setExceptionList(ex.getFaultInfo().getEIWSException());
	         return false;
        } catch (Exception ex){
        	throw ex;
        }
        return true;
	}
	
	/**
	 * 引落口座情報検索データリスト取得
	 * 
	 * @param String aplNo
	 * @return boolean
	 * @throws なし 
	 */
	public boolean aplDigitalCntAccountInq(AplDigitalCntAccountInqInType aplDigitalCnt)  throws Exception{
		
        try {
        	logger.info("電子契約口座情報照会 aplDigitalCntAccountInq  START ");
        	if (esbAplService == null) {
        		esbAplService = new jp.gecapital.wsdl.ei.ito.aplservice.AplService();
        	}
        	jp.gecapital.wsdl.ei.ito.aplservice.AplPortType port = esbAplService.getAplPortTypeBindingPort();
            java.util.Map<String, Object> reqContext = ((jakarta.xml.ws.BindingProvider) port).getRequestContext();
            reqContext.put(USERNAME, getEsb_user());
            reqContext.put(PASSWORD, getEsb_pass());
            logger.info("電子契約口座情報照会 aplDigitalCntAccountInq 送信 ");
            this.setResult(port.aplDigitalCntAccountInq(aplDigitalCnt));
            logger.info("電子契約口座情報照会 aplDigitalCntAccountInq  END ");
        } catch (jp.gecapital.wsdl.ei.ito.aplservice.EIWSException ex) {
	       	 this.setExceptionList(ex.getFaultInfo().getEIWSException());
	         return false;
        } catch (Exception ex){
        	throw ex;
        }
        return true;
	}
	
	/**
	 * 電子契約連携情報登録
	 * 
	 * @param String aplNo
	 * @return boolean
	 * @throws なし 
	 */
	public boolean aplDigitalCntUpd(AplDigitalCntUpdInType  aplDigitalCnt)  throws Exception{
		
        try {
        	logger.info("電子契約連携情報登録 aplDigitalCntUpd  START ");
        	if (esbAplService == null) {
        		esbAplService = new jp.gecapital.wsdl.ei.ito.aplservice.AplService();
        	}
        	jp.gecapital.wsdl.ei.ito.aplservice.AplPortType port = esbAplService.getAplPortTypeBindingPort();
            java.util.Map<String, Object> reqContext = ((jakarta.xml.ws.BindingProvider) port).getRequestContext();
            reqContext.put(USERNAME, getEsb_user());
            reqContext.put(PASSWORD, getEsb_pass());
            logger.info("電子契約連携情報登録 aplDigitalCntUpd 送信 ");
            this.setResult(port.aplDigitalCntUpd(aplDigitalCnt));
            logger.info("電子契約連携情報登録 aplDigitalCntUpd  END ");
        } catch (jp.gecapital.wsdl.ei.ito.aplservice.EIWSException ex) {
	       	 this.setExceptionList(ex.getFaultInfo().getEIWSException());
	         return false;
        } catch (Exception ex){
        	throw ex;
        }
        return true;
	}
	/**
	 * 連帯保証人情報登録
	 * 
	 * @param String aplNo
	 * @return boolean
	 * @throws なし 
	 */
	public boolean aplDigitalCntGrntUpd(AplDigitalCntGrntUpdInType  aplDigitalCnt)  throws Exception{
		
        try {
        	logger.info("連帯保証人情報登録 aplDigitalCntUpd  START ");
        	if (esbAplService == null) {
        		esbAplService = new jp.gecapital.wsdl.ei.ito.aplservice.AplService();
        	}
        	jp.gecapital.wsdl.ei.ito.aplservice.AplPortType port = esbAplService.getAplPortTypeBindingPort();
            java.util.Map<String, Object> reqContext = ((jakarta.xml.ws.BindingProvider) port).getRequestContext();
            reqContext.put(USERNAME, getEsb_user());
            reqContext.put(PASSWORD, getEsb_pass());
            logger.info("連帯保証人情報登録 aplDigitalCntUpd 送信 ");
            this.setResult(port.aplDigitalCntGrntUpd(aplDigitalCnt));
            logger.info("連帯保証人情報登録 aplDigitalCntUpd  END ");
        } catch (jp.gecapital.wsdl.ei.ito.aplservice.EIWSException ex) {
	       	 this.setExceptionList(ex.getFaultInfo().getEIWSException());
	         return false;
        } catch (Exception ex){
        	throw ex;
        }
        return true;
	}
	
	/**
	 * 添付ファイル情報登録
	 * 
	 * @param String aplNo
	 * @return boolean
	 * @throws なし 
	 */
	public boolean aplDigitalCntAppendedFileUpd(AplDigitalCntAppendedFileUpdInType  appendedFileUpdInType)  throws Exception{
		
        try {
        	logger.info("添付ファイル情報登録 aplDigitalCntAppendedFileUpd  START ");
        	if (esbAplService == null) {
        		esbAplService = new jp.gecapital.wsdl.ei.ito.aplservice.AplService();
        	}
        	jp.gecapital.wsdl.ei.ito.aplservice.AplPortType port = esbAplService.getAplPortTypeBindingPort();
            java.util.Map<String, Object> reqContext = ((jakarta.xml.ws.BindingProvider) port).getRequestContext();
            reqContext.put(USERNAME, getEsb_user());
            reqContext.put(PASSWORD, getEsb_pass());
            logger.info("添付ファイル情報登録 aplDigitalCntAppendedFileUpd 送信 ");
            this.setResult(port.aplDigitalCntAppendedFileUpd(appendedFileUpdInType));
            logger.info("添付ファイル情報登録 aplDigitalCntAppendedFileUpd  END ");
        } catch (jp.gecapital.wsdl.ei.ito.aplservice.EIWSException ex) {
	       	 this.setExceptionList(ex.getFaultInfo().getEIWSException());
	         return false;
        } catch (Exception ex){
        	throw ex;
        }
        return true;
	}
	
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
	
	public jp.gecapital.schema.ei.cdb.customer.EIWSExceptionType getException() {
		return exception;
	}
	
	public void setException(jp.gecapital.schema.ei.cdb.customer.EIWSExceptionType eiwsExceptionType) {
		this.exception = eiwsExceptionType;
	}
	
}
