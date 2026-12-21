package jp.co.gesc.second.api.service.impl;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import javax.servlet.ServletContext;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.exception.ITODataNotExistException;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.DateControl;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.FreeMarkerPropertyUtil;
import jp.co.gesc.base.util.MailInfo;
import jp.co.gesc.base.util.MailPropertyUtil;
import jp.co.gesc.base.util.MessagePropertyUtil;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.util.SendMail;
import jp.co.gesc.base.util.StringCheck;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.second.api.base.APIConstant;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.dao.APICommonDao;
import jp.co.gesc.second.api.dao.APIContractDao;
import jp.co.gesc.second.api.dao.APIMasterDataDao;
import jp.co.gesc.second.api.dao.APISendHistoryDao;
import jp.co.gesc.second.api.dao.APISendHistoryDetailDao;
import jp.co.gesc.second.api.model.ApplicationDetail;
import jp.co.gesc.second.api.model.Contract;
import jp.co.gesc.second.api.model.ContractImage;
import jp.co.gesc.second.api.model.ContractPaper;
import jp.co.gesc.second.api.model.ContractPaperLink;
import jp.co.gesc.second.api.model.SendHistory;
import jp.co.gesc.second.api.model.SendHistoryDetail;
import jp.co.gesc.second.api.model.SendToMst;
import jp.co.gesc.second.api.model.Setting;
import jp.co.gesc.second.api.model.Un1m057;
import jp.co.gesc.second.api.service.APIContractService;
import jp.co.gesc.second.api.util.Common;
import jp.co.gesc.second.api.util.MailUtil;
import jp.co.gesc.second.service.A006Service;
import jp.co.gesc.second.service.A031Service;
import jp.co.gesc.second.service.C002Service;
import jp.co.gesc.second.service.KeiyakuSyoPdfService;
import jp.co.gesc.second.service.UpdateDateService;
import jp.co.gesc.second.valueobject.A006VO;
import jp.co.gesc.second.valueobject.A031VO;
import jp.co.gesc.second.valueobject.C002VO;
import jp.co.gesc.second.valueobject.UpdateDateVO;
import jp.co.gesc.second.webservice.WebserviceManager;
import jp.gecapital.schema.ei.cdb.customer.CustInqOutType;
import jp.gecapital.schema.ei.eiwsexception.EIWSExceptionType;
import jp.gecapital.schema.ei.otr.contract.ConPayHisInqOutType;
import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.util.Zip4jConstants;

import org.apache.commons.lang.StringUtils;

import com.google.gson.Gson;

import freemarker.template.Configuration;
import freemarker.template.Template;

public class APIContractServiceImpl extends BaseBusinessServiceImpl implements APIContractService{

	// add by ld 2018.05.15 社外契約照会対応   Start
	// 月数
	int month;
	SimpleDateFormat sdfNengetsu = new SimpleDateFormat("yyyyMM");
	// add by ld 2018.05.15 社外契約照会対応   End
	
    private KeiyakuSyoPdfService pdfOutputService;

    private A031Service a031Service;

    private WebserviceManager webserviceManager;

    private APIContractDao apiContractDao;

    private APICommonDao apiCommonDao;

    private APIMasterDataDao apiMasterDataDao;
    // add by wyg 2018.09.19 SMART SECOND書類画像送信履歴 Start    
    private APISendHistoryDao apiSendHistoryDao;
    
	private APISendHistoryDetailDao apiSendHistoryDetailDao;
	// ADD 2018/12/12 Wangwm 大和向けカスタマイズ  Start
	private C002Service c002Service;
	
    public C002Service getC002Service() {
		return c002Service;
	}

	public void setC002Service(C002Service c002Service) {
		this.c002Service = c002Service;
	}
	// ADD 2018/12/12 Wangwm 大和向けカスタマイズ  End
	public APISendHistoryDao getApiSendHistoryDao() {
		return apiSendHistoryDao;
	}

	public void setApiSendHistoryDao(APISendHistoryDao apiSendHistoryDao) {
		this.apiSendHistoryDao = apiSendHistoryDao;
	}

	public APISendHistoryDetailDao getApiSendHistoryDetailDao() {
		return apiSendHistoryDetailDao;
	}

	public void setApiSendHistoryDetailDao(
			APISendHistoryDetailDao apiSendHistoryDetailDao) {
		this.apiSendHistoryDetailDao = apiSendHistoryDetailDao;
	}
	// add by wyg 2018.09.19 SMART SECOND書類画像送信履歴 End

    // add by ld 2018.07.25 契約照会の残高と残回数を修正  Start
    private UpdateDateService updateDateservice;
    private A006Service a006Service;
	public UpdateDateService getUpdateDateservice() {
		return updateDateservice;
	}

	public void setUpdateDateservice(UpdateDateService updateDateservice) {
		this.updateDateservice = updateDateservice;
	}
	
	public A006Service getA006Service() {
		return a006Service;
	}

	public void setA006Service(A006Service a006Service) {
		this.a006Service = a006Service;
	}
	// add by ld 2018.07.25  契約照会の残高と残回数を修正  End
    /**
     * @return pdfOutputService
     */
    public KeiyakuSyoPdfService getPdfOutputService() {
        return pdfOutputService;
    }

    /**
     * @param pdfOutputService セットする pdfOutputService
     */
    public void setPdfOutputService(KeiyakuSyoPdfService pdfOutputService) {
        this.pdfOutputService = pdfOutputService;
    }

    /**
     * @return a031Service
     */
    public A031Service getA031Service() {
        return a031Service;
    }

    /**
     * @param a031Service セットする a031Service
     */
    public void setA031Service(A031Service a031Service) {
        this.a031Service = a031Service;
    }

    /**
     * @return apiContractDao
     */
    public APIContractDao getApiContractDao() {
        return apiContractDao;
    }

    /**
     * @param apiContractDao セットする apiContractDao
     */
    public void setApiContractDao(APIContractDao apiContractDao) {
        this.apiContractDao = apiContractDao;
    }


    public APIMasterDataDao getApiMasterDataDao() {
        return apiMasterDataDao;
    }

    public void setApiMasterDataDao(APIMasterDataDao apiMasterDataDao) {
        this.apiMasterDataDao = apiMasterDataDao;
    }

    /**
     * @return webserviceManager
     */
    public WebserviceManager getWebserviceManager() {
        return webserviceManager;
    }

    /**
     * @param webserviceManager セットする webserviceManager
     */
    public void setWebserviceManager(WebserviceManager webserviceManager) {
        this.webserviceManager = webserviceManager;
    }



    /**
     * @return apiCommonDao
     */
    public APICommonDao getApiCommonDao() {
        return apiCommonDao;
    }

    /**
     * @param apiCommonDao セットする apiCommonDao
     */
    public void setApiCommonDao(APICommonDao apiCommonDao) {
        this.apiCommonDao = apiCommonDao;
    }

    private String getMaxPayDate(ConPayHisInqOutType conPayHis) {
        List<String> colJisekiDt = new ArrayList<String>();
        colJisekiDt.add(conPayHis.getColJisekiDt1());
        colJisekiDt.add(conPayHis.getColJisekiDt2());
        colJisekiDt.add(conPayHis.getColJisekiDt3());
        colJisekiDt.add(conPayHis.getColJisekiDt4());
        colJisekiDt.add(conPayHis.getColJisekiDt5());
        colJisekiDt.add(conPayHis.getColJisekiDt6());
        colJisekiDt.add(conPayHis.getColJisekiDt7());
        colJisekiDt.add(conPayHis.getColJisekiDt8());
        colJisekiDt.add(conPayHis.getColJisekiDt9());
        colJisekiDt.add(conPayHis.getColJisekiDt10());
        colJisekiDt.add(conPayHis.getColJisekiDt11());
        colJisekiDt.add(conPayHis.getColJisekiDt12());
        colJisekiDt.add(conPayHis.getColJisekiDt13());
        colJisekiDt.add(conPayHis.getColJisekiDt14());
        colJisekiDt.add(conPayHis.getColJisekiDt15());
        colJisekiDt.add(conPayHis.getColJisekiDt16());
        colJisekiDt.add(conPayHis.getColJisekiDt17());
        colJisekiDt.add(conPayHis.getColJisekiDt18());
        colJisekiDt.add(conPayHis.getColJisekiDt19());
        colJisekiDt.add(conPayHis.getColJisekiDt20());
        colJisekiDt.add(conPayHis.getColJisekiDt21());
        colJisekiDt.add(conPayHis.getColJisekiDt22());
        colJisekiDt.add(conPayHis.getColJisekiDt23());
        colJisekiDt.add(conPayHis.getColJisekiDt24());
        colJisekiDt.add(conPayHis.getColJisekiDt25());
        colJisekiDt.add(conPayHis.getColJisekiDt26());
        colJisekiDt.add(conPayHis.getColJisekiDt27());
        colJisekiDt.add(conPayHis.getColJisekiDt28());
        colJisekiDt.add(conPayHis.getColJisekiDt29());
        colJisekiDt.add(conPayHis.getColJisekiDt30());
        colJisekiDt.add(conPayHis.getColJisekiDt31());
        colJisekiDt.add(conPayHis.getColJisekiDt32());
        colJisekiDt.add(conPayHis.getColJisekiDt33());
        colJisekiDt.add(conPayHis.getColJisekiDt34());
        colJisekiDt.add(conPayHis.getColJisekiDt35());
        colJisekiDt.add(conPayHis.getColJisekiDt36());
        colJisekiDt.add(conPayHis.getColJisekiDt37());
        colJisekiDt.add(conPayHis.getColJisekiDt38());
        colJisekiDt.add(conPayHis.getColJisekiDt39());
        colJisekiDt.add(conPayHis.getColJisekiDt40());
        colJisekiDt.add(conPayHis.getColJisekiDt41());
        colJisekiDt.add(conPayHis.getColJisekiDt42());
        colJisekiDt.add(conPayHis.getColJisekiDt43());
        colJisekiDt.add(conPayHis.getColJisekiDt44());
        colJisekiDt.add(conPayHis.getColJisekiDt45());
        colJisekiDt.add(conPayHis.getColJisekiDt46());
        colJisekiDt.add(conPayHis.getColJisekiDt47());
        colJisekiDt.add(conPayHis.getColJisekiDt48());
        colJisekiDt.add(conPayHis.getColJisekiDt49());
        colJisekiDt.add(conPayHis.getColJisekiDt50());
        colJisekiDt.add(conPayHis.getColJisekiDt51());
        colJisekiDt.add(conPayHis.getColJisekiDt52());
        colJisekiDt.add(conPayHis.getColJisekiDt53());
        colJisekiDt.add(conPayHis.getColJisekiDt54());
        colJisekiDt.add(conPayHis.getColJisekiDt55());
        colJisekiDt.add(conPayHis.getColJisekiDt56());
        colJisekiDt.add(conPayHis.getColJisekiDt57());
        colJisekiDt.add(conPayHis.getColJisekiDt58());
        colJisekiDt.add(conPayHis.getColJisekiDt59());
        colJisekiDt.add(conPayHis.getColJisekiDt60());
        return Collections.max(colJisekiDt);

    }

    private boolean createImageFile(String fileName,byte[] image) throws IOException {

        File file = new File(fileName);
        FileOutputStream fos= null;
        try {
            fos = new FileOutputStream(fileName);
            if (!file.exists()) {
                file.createNewFile();
            }
            fos.write(image);
            fos.flush();
        }finally{
            try {
                if (fos!=null)
                    fos.close();
            } catch (IOException e) {

                e.printStackTrace();
            }
        }
        return true;
    }

    //JSON説明ファイル作成
    private boolean createJsonFile(String fileName,ContractImage contractImage) throws IOException {

        OutputStreamWriter osw = null;
        try {
            osw = new OutputStreamWriter(new FileOutputStream(fileName),"UTF-8");
            Gson gson = new Gson();
            System.out.println("gson=" + gson.toJson(contractImage));
            osw.write(gson.toJson(contractImage));
        }finally {
            try {
                if (osw!= null)
                    osw.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return true;
    }

    //Indexファイル作成
    private boolean createIndexFile(String fileName, String fileSeq) throws IOException {
        FileWriter indexFw =null;
        try {
            indexFw = new FileWriter(fileName, true);
            //indexFw.write(fileSeq + System.getProperty("line.separator"));
        }finally {
            try {
                if (indexFw!= null)
                    indexFw.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return true;

    }

    private A031VO nullA031VO(A031VO a031VO) {
        a031VO.setAplNo (a031VO.getAplNo ()==null?"":a031VO.getAplNo ());
        a031VO.setStyleNm (a031VO.getStyleNm ()==null?"":a031VO.getStyleNm ());
        a031VO.setStyleno (a031VO.getStyleno ()==null?"":a031VO.getStyleno ());
        a031VO.setApplicantKanjiNm (a031VO.getApplicantKanjiNm ()==null?"":a031VO.getApplicantKanjiNm ());
        a031VO.setApplicantKanaNm (a031VO.getApplicantKanaNm ()==null?"":a031VO.getApplicantKanaNm ());
        a031VO.setPhoneNo (a031VO.getPhoneNo ()==null?"":a031VO.getPhoneNo ());
        a031VO.setPostalCd (a031VO.getPostalCd ()==null?"":a031VO.getPostalCd ());
        a031VO.setMunicipalityKanjiNm (a031VO.getMunicipalityKanjiNm ()==null?"":a031VO.getMunicipalityKanjiNm ());
        a031VO.setMunicipalityKanaNm (a031VO.getMunicipalityKanaNm ()==null?"":a031VO.getMunicipalityKanaNm ());
        a031VO.setLeaseKikan (a031VO.getLeaseKikan ()==null?"":a031VO.getLeaseKikan ());
        a031VO.setKetTak (a031VO.getKetTak ()==null?"":a031VO.getKetTak ());
        a031VO.setKnTak (a031VO.getKnTak ()==null?"":a031VO.getKnTak ());
        a031VO.setCollecttimes (a031VO.getCollecttimes ()==null?"":a031VO.getCollecttimes ());
        a031VO.setDeductBalance (a031VO.getDeductBalance ()==null?"":a031VO.getDeductBalance ());
        a031VO.setJudgeFlag (a031VO.getJudgeFlag ()==null?"":a031VO.getJudgeFlag ());
        a031VO.setRecordVersion (a031VO.getRecordVersion ()==null?"":a031VO.getRecordVersion ());
        a031VO.setUpdateTime (a031VO.getUpdateTime ()==null?"":a031VO.getUpdateTime ());
        a031VO.setUpdateUserId (a031VO.getUpdateUserId ()==null?"":a031VO.getUpdateUserId ());
        a031VO.setUpdateUserName (a031VO.getUpdateUserName ()==null?"":a031VO.getUpdateUserName ());
        a031VO.setUpdateStoreCd (a031VO.getUpdateStoreCd ()==null?"":a031VO.getUpdateStoreCd ());
        a031VO.setEnableUpdate (a031VO.getEnableUpdate ()==null?"":a031VO.getEnableUpdate ());
        a031VO.setEnableOutput (a031VO.getEnableOutput ()==null?"":a031VO.getEnableOutput ());
        a031VO.setEnableOutputForPdf (a031VO.getEnableOutputForPdf ()==null?"":a031VO.getEnableOutputForPdf ());
        a031VO.setSaledeptCd (a031VO.getSaledeptCd ()==null?"":a031VO.getSaledeptCd ());
        a031VO.setSaledeptNm (a031VO.getSaledeptNm ()==null?"":a031VO.getSaledeptNm ());
        a031VO.setSyoninBango (a031VO.getSyoninBango ()==null?"":a031VO.getSyoninBango ());
        a031VO.setVersion (a031VO.getVersion ()==null?"":a031VO.getVersion ());
        a031VO.setTinsyakuPostNo (a031VO.getTinsyakuPostNo ()==null?"":a031VO.getTinsyakuPostNo ());
        a031VO.setTinsyakuAddressKana (a031VO.getTinsyakuAddressKana ()==null?"":a031VO.getTinsyakuAddressKana ());
        a031VO.setTinsyakuAddressKanaIka (a031VO.getTinsyakuAddressKanaIka ()==null?"":a031VO.getTinsyakuAddressKanaIka ());
        a031VO.setTinsyakuAddressKanzi (a031VO.getTinsyakuAddressKanzi ()==null?"":a031VO.getTinsyakuAddressKanzi ());
        a031VO.setTinsyakuAddressKanziIka (a031VO.getTinsyakuAddressKanziIka ()==null?"":a031VO.getTinsyakuAddressKanziIka ());
        a031VO.setTinsyakuZyogoKana (a031VO.getTinsyakuZyogoKana ()==null?"":a031VO.getTinsyakuZyogoKana ());
        a031VO.setTinsyakuMosikomiKana (a031VO.getTinsyakuMosikomiKana ()==null?"":a031VO.getTinsyakuMosikomiKana ());
        a031VO.setTinsyakuZyogoKanzi (a031VO.getTinsyakuZyogoKanzi ()==null?"":a031VO.getTinsyakuZyogoKanzi ());
        a031VO.setTinsyakuMosikomiKanzi (a031VO.getTinsyakuMosikomiKanzi ()==null?"":a031VO.getTinsyakuMosikomiKanzi ());
        a031VO.setYakusyokuKana (a031VO.getYakusyokuKana ()==null?"":a031VO.getYakusyokuKana ());
        a031VO.setYakusyokuKanzi (a031VO.getYakusyokuKanzi ()==null?"":a031VO.getYakusyokuKanzi ());
        a031VO.setTinsyakuTel (a031VO.getTinsyakuTel ()==null?"":a031VO.getTinsyakuTel ());
        a031VO.setTinsyakuMail (a031VO.getTinsyakuMail ()==null?"":a031VO.getTinsyakuMail ());
        a031VO.setGuarantorCls (a031VO.getGuarantorCls ()==null?"":a031VO.getGuarantorCls ());
        a031VO.setHosyo1PostNo (a031VO.getHosyo1PostNo ()==null?"":a031VO.getHosyo1PostNo ());
        a031VO.setHosyo1AddressKanzi (a031VO.getHosyo1AddressKanzi ()==null?"":a031VO.getHosyo1AddressKanzi ());
        a031VO.setHosyo1AddressKanziIka (a031VO.getHosyo1AddressKanziIka ()==null?"":a031VO.getHosyo1AddressKanziIka ());
        a031VO.setHosyo1AddressKana (a031VO.getHosyo1AddressKana ()==null?"":a031VO.getHosyo1AddressKana ());
        a031VO.setHosyo1AddressKanaIka (a031VO.getHosyo1AddressKanaIka ()==null?"":a031VO.getHosyo1AddressKanaIka ());
        a031VO.setHosyo1Tel (a031VO.getHosyo1Tel ()==null?"":a031VO.getHosyo1Tel ());
        a031VO.setHosyo2PostNo (a031VO.getHosyo2PostNo ()==null?"":a031VO.getHosyo2PostNo ());
        a031VO.setHosyo2AddressKanzi (a031VO.getHosyo2AddressKanzi ()==null?"":a031VO.getHosyo2AddressKanzi ());
        a031VO.setHosyo2AddressKanziIka (a031VO.getHosyo2AddressKanziIka ()==null?"":a031VO.getHosyo2AddressKanziIka ());
        a031VO.setHosyo2AddressKana (a031VO.getHosyo2AddressKana ()==null?"":a031VO.getHosyo2AddressKana ());
        a031VO.setHosyo2AddressKanaIka (a031VO.getHosyo2AddressKanaIka ()==null?"":a031VO.getHosyo2AddressKanaIka ());
        a031VO.setHosyo2Tel (a031VO.getHosyo2Tel ()==null?"":a031VO.getHosyo2Tel ());
        a031VO.setBuken1Nm (a031VO.getBuken1Nm ()==null?"":a031VO.getBuken1Nm ());
        a031VO.setBuken1MakerNm (a031VO.getBuken1MakerNm ()==null?"":a031VO.getBuken1MakerNm ());
        a031VO.setBuken1Katasiki (a031VO.getBuken1Katasiki ()==null?"":a031VO.getBuken1Katasiki ());
        a031VO.setBuken1Daisu (a031VO.getBuken1Daisu ()==null?"":a031VO.getBuken1Daisu ());
        a031VO.setBuken1MakeBango (a031VO.getBuken1MakeBango ()==null?"":a031VO.getBuken1MakeBango ());
        a031VO.setBuken1Kubun (a031VO.getBuken1Kubun ()==null?"":a031VO.getBuken1Kubun ());
        a031VO.setBuken1PostNo (a031VO.getBuken1PostNo ()==null?"":a031VO.getBuken1PostNo ());
        a031VO.setBuken1AddressIka (a031VO.getBuken1AddressIka ()==null?"":a031VO.getBuken1AddressIka ());
        a031VO.setBuken2Nm (a031VO.getBuken2Nm ()==null?"":a031VO.getBuken2Nm ());
        a031VO.setBuken2MakerNm (a031VO.getBuken2MakerNm ()==null?"":a031VO.getBuken2MakerNm ());
        a031VO.setBuken2Katasiki (a031VO.getBuken2Katasiki ()==null?"":a031VO.getBuken2Katasiki ());
        a031VO.setBuken2Daisu (a031VO.getBuken2Daisu ()==null?"":a031VO.getBuken2Daisu ());
        a031VO.setBuken2MakeBango (a031VO.getBuken2MakeBango ()==null?"":a031VO.getBuken2MakeBango ());
        a031VO.setBuken2Kubun (a031VO.getBuken2Kubun ()==null?"":a031VO.getBuken2Kubun ());
        a031VO.setBuken2PostNo (a031VO.getBuken2PostNo ()==null?"":a031VO.getBuken2PostNo ());
        a031VO.setBuken2AddressIka (a031VO.getBuken2AddressIka ()==null?"":a031VO.getBuken2AddressIka ());
        a031VO.setBuken3Nm (a031VO.getBuken3Nm ()==null?"":a031VO.getBuken3Nm ());
        a031VO.setBuken3MakerNm (a031VO.getBuken3MakerNm ()==null?"":a031VO.getBuken3MakerNm ());
        a031VO.setBuken3Katasiki (a031VO.getBuken3Katasiki ()==null?"":a031VO.getBuken3Katasiki ());
        a031VO.setBuken3Daisu (a031VO.getBuken3Daisu ()==null?"":a031VO.getBuken3Daisu ());
        a031VO.setBuken3MakeBango (a031VO.getBuken3MakeBango ()==null?"":a031VO.getBuken3MakeBango ());
        a031VO.setBuken3Kubun (a031VO.getBuken3Kubun ()==null?"":a031VO.getBuken3Kubun ());
        a031VO.setBuken3PostNo (a031VO.getBuken3PostNo ()==null?"":a031VO.getBuken3PostNo ());
        a031VO.setBuken3AddressIka (a031VO.getBuken3AddressIka ()==null?"":a031VO.getBuken3AddressIka ());
        a031VO.setBuken4Nm (a031VO.getBuken4Nm ()==null?"":a031VO.getBuken4Nm ());
        a031VO.setBuken4MakerNm (a031VO.getBuken4MakerNm ()==null?"":a031VO.getBuken4MakerNm ());
        a031VO.setBuken4Katasiki (a031VO.getBuken4Katasiki ()==null?"":a031VO.getBuken4Katasiki ());
        a031VO.setBuken4Daisu (a031VO.getBuken4Daisu ()==null?"":a031VO.getBuken4Daisu ());
        a031VO.setBuken4MakeBango (a031VO.getBuken4MakeBango ()==null?"":a031VO.getBuken4MakeBango ());
        a031VO.setBuken4Kubun (a031VO.getBuken4Kubun ()==null?"":a031VO.getBuken4Kubun ());
        a031VO.setBuken4PostNo (a031VO.getBuken4PostNo ()==null?"":a031VO.getBuken4PostNo ());
        a031VO.setBuken4AddressIka (a031VO.getBuken4AddressIka ()==null?"":a031VO.getBuken4AddressIka ());
        a031VO.setBuken5Nm (a031VO.getBuken5Nm ()==null?"":a031VO.getBuken5Nm ());
        a031VO.setBuken5MakerNm (a031VO.getBuken5MakerNm ()==null?"":a031VO.getBuken5MakerNm ());
        a031VO.setBuken5Katasiki (a031VO.getBuken5Katasiki ()==null?"":a031VO.getBuken5Katasiki ());
        a031VO.setBuken5Daisu (a031VO.getBuken5Daisu ()==null?"":a031VO.getBuken5Daisu ());
        a031VO.setBuken5MakeBango (a031VO.getBuken5MakeBango ()==null?"":a031VO.getBuken5MakeBango ());
        a031VO.setBuken5Kubun (a031VO.getBuken5Kubun ()==null?"":a031VO.getBuken5Kubun ());
        a031VO.setBuken5PostNo (a031VO.getBuken5PostNo ()==null?"":a031VO.getBuken5PostNo ());
        a031VO.setBuken5AddressIka (a031VO.getBuken5AddressIka ()==null?"":a031VO.getBuken5AddressIka ());
        a031VO.setBuken1ItomodelCd (a031VO.getBuken1ItomodelCd ()==null?"":a031VO.getBuken1ItomodelCd ());
        a031VO.setBuken2ItomodelCd (a031VO.getBuken2ItomodelCd ()==null?"":a031VO.getBuken2ItomodelCd ());
        a031VO.setBuken3ItomodelCd (a031VO.getBuken3ItomodelCd ()==null?"":a031VO.getBuken3ItomodelCd ());
        a031VO.setBuken4ItomodelCd (a031VO.getBuken4ItomodelCd ()==null?"":a031VO.getBuken4ItomodelCd ());
        a031VO.setBuken5ItomodelCd (a031VO.getBuken5ItomodelCd ()==null?"":a031VO.getBuken5ItomodelCd ());
        a031VO.setKeiyakuZyoukenLeaseMonth (a031VO.getKeiyakuZyoukenLeaseMonth ()==null?"":a031VO.getKeiyakuZyoukenLeaseMonth ());
        a031VO.setKeiyakuZyoukenLeaseMonth ("0".equals(a031VO.getKeiyakuZyoukenLeaseMonth ())?"":a031VO.getKeiyakuZyoukenLeaseMonth ());
        
        a031VO.setKeiyakuZyoukenLeaseTime (a031VO.getKeiyakuZyoukenLeaseTime ()==null?"":a031VO.getKeiyakuZyoukenLeaseTime ());
        a031VO.setKeiyakuZyoukenLeaseTotal (a031VO.getKeiyakuZyoukenLeaseTotal ()==null?"":a031VO.getKeiyakuZyoukenLeaseTotal ());
        a031VO.setKeiyakuZyoukenReLeaseTotal (a031VO.getKeiyakuZyoukenReLeaseTotal ()==null?"":a031VO.getKeiyakuZyoukenReLeaseTotal ());
        a031VO.setStoreNm (a031VO.getStoreNm ()==null?"":a031VO.getStoreNm ());
        a031VO.setStoreTantouNm (a031VO.getStoreTantouNm ()==null?"":a031VO.getStoreTantouNm ());
        a031VO.setStoreCd (a031VO.getStoreCd ()==null?"":a031VO.getStoreCd ());
        a031VO.setPostCd (a031VO.getPostCd ()==null?"":a031VO.getPostCd ());
        a031VO.setAddress (a031VO.getAddress ()==null?"":a031VO.getAddress ());
        a031VO.setAddressIka (a031VO.getAddressIka ()==null?"":a031VO.getAddressIka ());
        a031VO.setTelphone (a031VO.getTelphone ()==null?"":a031VO.getTelphone ());
        a031VO.setBuken1instalationmunicipalityKanjiNm (a031VO.getBuken1instalationmunicipalityKanjiNm ()==null?"":a031VO.getBuken1instalationmunicipalityKanjiNm ());
        a031VO.setBuken2instalationmunicipalityKanjiNm (a031VO.getBuken2instalationmunicipalityKanjiNm ()==null?"":a031VO.getBuken2instalationmunicipalityKanjiNm ());
        a031VO.setBuken3instalationmunicipalityKanjiNm (a031VO.getBuken3instalationmunicipalityKanjiNm ()==null?"":a031VO.getBuken3instalationmunicipalityKanjiNm ());
        a031VO.setBuken4instalationmunicipalityKanjiNm (a031VO.getBuken4instalationmunicipalityKanjiNm ()==null?"":a031VO.getBuken4instalationmunicipalityKanjiNm ());
        a031VO.setBuken5instalationmunicipalityKanjiNm (a031VO.getBuken5instalationmunicipalityKanjiNm ()==null?"":a031VO.getBuken5instalationmunicipalityKanjiNm ());
        a031VO.setCorporatedesignationbacls (a031VO.getCorporatedesignationbacls ()==null?"":a031VO.getCorporatedesignationbacls ());
        a031VO.setPriceRadio (a031VO.getPriceRadio ()==null?"":a031VO.getPriceRadio ());
        a031VO.setInputMoney (a031VO.getInputMoney ()==null?"":a031VO.getInputMoney ());
        a031VO.setSanyoAgent (a031VO.getSanyoAgent ()==null?"":a031VO.getSanyoAgent ());
        a031VO.setPdfdistinguish (a031VO.getPdfdistinguish ()==null?"":a031VO.getPdfdistinguish ());
        a031VO.setWebMouNo (a031VO.getWebMouNo ()==null?"":a031VO.getWebMouNo ());
        a031VO.setAnkCreatorCd (a031VO.getAnkCreatorCd ()==null?"":a031VO.getAnkCreatorCd ());
        a031VO.setSpage_hyouji (a031VO.getSpage_hyouji ()==null?"":a031VO.getSpage_hyouji ());
        a031VO.setGu_knjjusho (a031VO.getGu_knjjusho ()==null?"":a031VO.getGu_knjjusho ());
        a031VO.setGu_knjkeinam (a031VO.getGu_knjkeinam ()==null?"":a031VO.getGu_knjkeinam ());
        a031VO.setGu_finaldate (a031VO.getGu_finaldate ()==null?"":a031VO.getGu_finaldate ());
        a031VO.setGu_finalmonth (a031VO.getGu_finalmonth ()==null?"":a031VO.getGu_finalmonth ());
        a031VO.setGu_ankkeiymd (a031VO.getGu_ankkeiymd ()==null?"":a031VO.getGu_ankkeiymd ());
        a031VO.setGu_numgetgak (a031VO.getGu_numgetgak ()==null?"":a031VO.getGu_numgetgak ());
        a031VO.setGu_numgetgak ("0".equals(a031VO.getGu_numgetgak())?"":a031VO.getGu_numgetgak ());
        
        a031VO.setGu_numkeicnt (a031VO.getGu_numkeicnt ()==null?"":a031VO.getGu_numkeicnt ());
        a031VO.setGu_cnt_amt (a031VO.getGu_cnt_amt ()==null?"":a031VO.getGu_cnt_amt ());
        a031VO.setGu_ankkeino (a031VO.getGu_ankkeino ()==null?"":a031VO.getGu_ankkeino ());
        a031VO.setGu_knjhinnam (a031VO.getGu_knjhinnam ()==null?"":a031VO.getGu_knjhinnam ());
        a031VO.setGu_kaiyakukin (a031VO.getGu_kaiyakukin ()==null?"":a031VO.getGu_kaiyakukin ());
        a031VO.setGu_allfees (a031VO.getGu_allfees ()==null?"":a031VO.getGu_allfees ());
        a031VO.setGu_kintax (a031VO.getGu_kintax ()==null?"":a031VO.getGu_kintax ());
        a031VO.setGu_moushikananam (a031VO.getGu_moushikananam ()==null?"":a031VO.getGu_moushikananam ());
        a031VO.setKaiyakuFlg (a031VO.getKaiyakuFlg ()==null?"":a031VO.getKaiyakuFlg ());
        a031VO.setNoMoneyFlg (a031VO.getNoMoneyFlg ()==null?"":a031VO.getNoMoneyFlg ());
        a031VO.setPartners_cd (a031VO.getPartners_cd ()==null?"":a031VO.getPartners_cd ());
        a031VO.setGu_ankkeino1 (a031VO.getGu_ankkeino1 ()==null?"":a031VO.getGu_ankkeino1 ());
        a031VO.setAplAmt (a031VO.getAplAmt ()==null?"":a031VO.getAplAmt ());
        a031VO.setAnksts (a031VO.getAnksts ()==null?"":a031VO.getAnksts ());
        a031VO.setAnkmosymd (a031VO.getAnkmosymd ()==null?"":a031VO.getAnkmosymd ());
        a031VO.setTorikumicondition (a031VO.getTorikumicondition ()==null?"":a031VO.getTorikumicondition ());
        a031VO.setNouDt (a031VO.getNouDt ()==null?"":a031VO.getNouDt ());
        a031VO.setBusCmt (a031VO.getBusCmt ()==null?"":a031VO.getBusCmt ());
        a031VO.setItoSalesVersion (a031VO.getItoSalesVersion ()==null?"":a031VO.getItoSalesVersion ());
        a031VO.setPdfstoreFlg (a031VO.getPdfstoreFlg ()==null?"":a031VO.getPdfstoreFlg ());
        a031VO.setPdfcoverFlg (a031VO.getPdfcoverFlg ()==null?"":a031VO.getPdfcoverFlg ());
        a031VO.setApplicantcls (a031VO.getApplicantcls ()==null?"":a031VO.getApplicantcls ());
        a031VO.setTinsyakuAddressCD (a031VO.getTinsyakuAddressCD ()==null?"":a031VO.getTinsyakuAddressCD ());
        a031VO.setTinsyakuAddressKanzi_shiku (a031VO.getTinsyakuAddressKanzi_shiku ()==null?"":a031VO.getTinsyakuAddressKanzi_shiku ());
        a031VO.setTinsyakuAddressKana_shiku (a031VO.getTinsyakuAddressKana_shiku ()==null?"":a031VO.getTinsyakuAddressKana_shiku ());
        a031VO.setSyakukinmuKanzi (a031VO.getSyakukinmuKanzi ()==null?"":a031VO.getSyakukinmuKanzi ());
        a031VO.setSyakukinmuKana (a031VO.getSyakukinmuKana ()==null?"":a031VO.getSyakukinmuKana ());
        a031VO.setSyakukinmuPostNo (a031VO.getSyakukinmuPostNo ()==null?"":a031VO.getSyakukinmuPostNo ());
        a031VO.setSyakukinmuAddressKanziIka (a031VO.getSyakukinmuAddressKanziIka ()==null?"":a031VO.getSyakukinmuAddressKanziIka ());
        a031VO.setSyakukinmuAddressKanaIka (a031VO.getSyakukinmuAddressKanaIka ()==null?"":a031VO.getSyakukinmuAddressKanaIka ());
        a031VO.setSyakukinmuAddressCD (a031VO.getSyakukinmuAddressCD ()==null?"":a031VO.getSyakukinmuAddressCD ());
        a031VO.setSyakukinmuAddressKanzi (a031VO.getSyakukinmuAddressKanzi ()==null?"":a031VO.getSyakukinmuAddressKanzi ());
        a031VO.setSyakukinmuAddressKana (a031VO.getSyakukinmuAddressKana ()==null?"":a031VO.getSyakukinmuAddressKana ());
        a031VO.setSyakukinmuTel (a031VO.getSyakukinmuTel ()==null?"":a031VO.getSyakukinmuTel ());
        a031VO.setSecomEmFlg (a031VO.getSecomEmFlg ()==null?"":a031VO.getSecomEmFlg ());
        return a031VO;
    }

    @SuppressWarnings("unused")
    @Override
    public APIResponse postContractPaper(ContractPaper contractPaper,ServletContext context) {
        APIResponse res = new APIResponse();

        String pdfPath=SystemConstantPropertyUtil.getInstance().getPropertyString("PDF_CONTRACT_PATH");
        String secondUrl= SystemConstantPropertyUtil.getInstance().getPropertyString("SECOND_LOGIN_URL");
        if (StringUtil.isEmpty(contractPaper.getUserId()))
            return res.setBizError( MessageConstant.ERR012,"ユーザーID");

        switch (contractPaper.getUserDiv()) {
        case APIConstant.API_USER_TYPE_INTERNAL:
            if (!apiCommonDao.isExistInternalUser(contractPaper.getUserId()))
                return res.setBizError( MessageConstant.ERR096);
            break;
        case APIConstant.API_USER_TYPE_EXTERNAL:
            if (!apiCommonDao.isExistExternalUser(contractPaper.getUserId()))
                return res.setBizError( MessageConstant.ERR096);
            break;
        default:
            return res.setBizError(MessageConstant.ERR096);
        }

        if (StringUtil.isEmpty(contractPaper.getAplNo()))
            return res.setBizError( MessageConstant.ERR012,"整理番号");

//        /////////////////////////
//        // システム日付
//        String nowDate = DateUtil.getNowDate();
//        // システム日付（日）
//        String nowDateDay = StringUtil.substring(nowDate, 6, 8);
//        // 引落月
//        String hikiOtoshimonth = null;
//        //MOD 2014/03/24 Jiangmq For GEA3-SECOND No.16:GU引き落とし月のプルダウンの更新を6日ではなく10日に
//        if (nowDateDay.compareTo(SystemConstant.GU_CHANGE_DAY) <= 0) {
//            if ("0".equals(a031Form.getHikiOtoshimonth())) {
//                hikiOtoshimonth = a031Form.getHikiOtoshimonth01();
//            } else if ("1".equals(a031Form.getHikiOtoshimonth())) {
//                hikiOtoshimonth = a031Form.getHikiOtoshimonth02();
//            }
//        } else {
//            if ("1".equals(a031Form.getHikiOtoshimonth())) {
//                hikiOtoshimonth = a031Form.getHikiOtoshimonth01();
//            } else if ("2".equals(a031Form.getHikiOtoshimonth())) {
//                hikiOtoshimonth = a031Form.getHikiOtoshimonth02();
//            }
//        }
//
//        if (StringUtil.isNotEmpty(hikiOtoshimonth)) {
//            // 年月編集
//            hikiOtoshimonth = hikiOtoshimonth.replace("年", "").replace("月", "");
//            // 解約予定日設定
//            a031VO.setGu_finaldate(hikiOtoshimonth);
//            // 最終自動振替予定日設定
//            a031VO.setGu_finalmonth(hikiOtoshimonth);
//            // 解約日設定
//            a031VO.setGu_finaldate(hikiOtoshimonth);
//            // 解約によるリース料の最終支払日設定
//            a031VO.setGu_finalmonth(hikiOtoshimonth);
//        }
//
//        // 解約損害金（税抜）設定
//        a031VO.setGu_kaiyakukin(a031Form.getGu_kaiyakukin());
//        // 清算金額合計設定
//        a031VO.setGu_allfees(a031Form.getGu_allfees());
//        // 消費税設定
//        a031VO.setGu_kintax(a031Form.getGu_kintax());

        A031VO a031VO = null;
        try {
            a031VO = a031Service.getMousikomiInfo(contractPaper.getAplNo(),"");

            if (a031VO==null )
                return res.setBizError( MessageConstant.ERR004, "申込照会");

            if (!"1".equals(a031VO.getEnableOutput()))
                return res.setBizError( MessageConstant.ERR129);

            a031VO = nullA031VO(a031VO);
        } catch (ITODataNotExistException e) {
            return res.setBizError( MessageConstant.ERR004, "申込照会");
        }

        a031VO.setYakusyokuKana(contractPaper.getYakusyokuKana());
        a031VO.setYakusyokuKanzi(contractPaper.getYakusyokuKanzi());

//=====================================================

//==========================================================================

        //「契約者控え出力」⇒必要
        a031VO.setPdfdistinguish("1");
        //「取扱店様控え出力」⇒必要
        a031VO.setPdfstoreFlg("1");

        //「グレードアップの解約書類を出力」）⇒不要
        //a031vo.getKaiyakuFlg()
        //「カバーページ」⇒不要、
        //a031vo.setPdfcoverFlg("0");

        //01：社内、02：社外
        //1:社内   0:社外
        String mailAddress = null;
        switch (contractPaper.getUserDiv()) {
        case APIConstant.API_USER_TYPE_INTERNAL:
            a031VO.setSanyoAgent("1");
            mailAddress = apiContractDao.getSSOMailByUserId(contractPaper.getUserId());
            break;
        case APIConstant.API_USER_TYPE_EXTERNAL:
            a031VO.setSanyoAgent("0");
            mailAddress = apiContractDao.getMailByUserId(contractPaper.getUserId());
            break;
        }

        //1:表示しない
        if ("2".equals(contractPaper.getDisplayMoney()))
            a031VO.setNoMoneyFlg("1");

        //String pdfFullPathName=null ;
        String pdfFullPathName = pdfPath + pdfOutputService.createPdfFile(pdfPath, contractPaper.getUserId(),a031VO);
        logger.info("契約書PDF："+pdfFullPathName);

        String uuid = Common.createUUID();
        String passCode = Common.createPassCode();
        Setting setting = apiMasterDataDao.getSettings("VALIDITY_TIME");
        int ValidityHour = NumberUtil.toInt(setting.getValue() ,24);

        Date  validityDate = DateControl.addHour(new Date(),ValidityHour);
        //DBに登録
        ContractPaperLink contractPaperLink = new ContractPaperLink();
        contractPaperLink.setPdfFileNm(pdfFullPathName.substring(pdfFullPathName.lastIndexOf(File.separator)+1));         //PDFファイル名
        contractPaperLink.setPdfFilePath(pdfFullPathName.substring(0,pdfFullPathName.lastIndexOf(File.separator)+1));       //PDFファイルパス
        
        System.out.println(ValidityHour);
        System.out.println(DateUtil.getDateMilSec(validityDate));
        System.out.println(pdfPath);
        System.out.println(pdfFullPathName);
        System.out.println(contractPaperLink.getPdfFileNm());
        System.out.println(contractPaperLink.getPdfFilePath());
        
        contractPaperLink.setPassCode(passCode);          //パスコード
        contractPaperLink.setDownUuid(uuid);          //ダウンロード用UUID
        contractPaperLink.setValidityDate(validityDate);      //有効期間
        contractPaperLink.setDownCnt(0L);           //ダウンロード回数
        contractPaperLink.setCreateUserId(contractPaper.getUserId());      //登録ユーザ

        apiContractDao.insertContractLink(contractPaperLink);

        if (!StringUtil.isEmpty(mailAddress)) {
        	
        	String aplName = "";
        	//法人場合
			if("3".equals(a031VO.getApplicantcls())) { 
				aplName = Common.maskName(a031VO.getTinsyakuMosikomiKanzi());
				if("1".equals(a031VO.getCorporatedesignationbacls()))
					aplName = StringUtil.nullToBlank(a031VO.getTinsyakuZyogoKanzi()) + "　" + aplName;
				else
					aplName = aplName + "　" + StringUtil.nullToBlank(a031VO.getTinsyakuZyogoKanzi());
			//個人事業者
			} else if("2".equals(a031VO.getApplicantcls())){
				if(StringUtil.isBlank(a031VO.getSyakukinmuKanzi()))
					aplName = Common.maskName(Common.getFirstName(a031VO.getTinsyakuMosikomiKanzi())) + "　様";
				else
					aplName = Common.maskName(a031VO.getSyakukinmuKanzi());
			//個人
			}else {
				aplName = Common.maskName(Common.getFirstName(a031VO.getTinsyakuMosikomiKanzi())) + "　様";
			}
        			
			Calendar cal = Calendar.getInstance();
			cal.setTime(validityDate);		
			
			String expireDate = cal.get(Calendar.YEAR) + "年" + 
					(cal.get(Calendar.MONTH)+1) + "月" +
					cal.get(Calendar.DATE) + "日" +
					cal.get(Calendar.HOUR_OF_DAY) + "時" +
					cal.get(Calendar.MINUTE)+"分";

            Map<String,String> downloadUrlMap = new HashMap<String,String>();
            downloadUrlMap.put("name",contractPaper.getUserName() );
            downloadUrlMap.put("aplNo",a031VO.getAplNo() );
            downloadUrlMap.put("aplName",aplName );
            downloadUrlMap.put("url", secondUrl+"download.do?downloadId="+uuid);
            downloadUrlMap.put("expireDate",expireDate);
            //リンクメール送信
            try {
                MailUtil.sendMail(mailAddress, "ML000006", downloadUrlMap, "contractUrl.ftl", context);
            } catch (Exception e) {
            	e.printStackTrace();
                return res.setBizError(MessageConstant.ERR136);
            }

            //パスコード送信
            Map<String,String> passCodeMap = new HashMap<String,String>();
            passCodeMap.put("name",contractPaper.getUserName() );         
            passCodeMap.put("aplNo",a031VO.getAplNo() );
            passCodeMap.put("aplName",aplName );
            passCodeMap.put("passCode", passCode);
            passCodeMap.put("expireDate",expireDate);
            try {
                MailUtil.sendMail(mailAddress, "ML000007", passCodeMap, "contractPassCode.ftl", context);
            } catch (Exception e) {
            	e.printStackTrace();
                return res.setBizError(MessageConstant.ERR136);
            }
        }
        return res.setBizSuccess(null);
    }

    @Override
    // modify by ld 2018.05.15 社外契約照会対応  Start
//    public APIResponse getContracts(String userId, String contractCode, String telPhone, String applicantkana,
//            String applicantkanji, String storeCd, String ankkohoKbn, String tokenCd) {
    public APIResponse getContracts(String userId, String contractCode, String telPhone, String applicantkana,
            String applicantkanji, String storeCd, String ankkohoKbn, String tokenCd, String payFinishCode, String acceptNumber) {
    // modify by ld 2018.05.15 社外契約照会対応  End
        APIResponse res = new APIResponse();
        // modify by ld 2018.05.15 社外契約照会対応  Start
        String exteranlFlg = "0";
        // modify by ld 2018.05.15 社外契約照会対応  End
        if (StringUtil.isEmpty(userId))
            return res.setBizError( MessageConstant.ERR012,"ユーザーID");
        
        switch (Common.userType(userId)) {
        case APIConstant.API_USER_TYPE_INTERNAL:
            if (!apiCommonDao.isExistInternalUser(userId))
                return res.setBizError( MessageConstant.ERR096);
        // add by ld 2018.05.15 社外契約照会対応  Start
            break;
        case APIConstant.API_USER_TYPE_EXTERNAL:
        	exteranlFlg = "1";
            if (!apiCommonDao.isExistExternalUser(userId))
                return res.setBizError( MessageConstant.ERR096);
            break;
        default:
            return res.setBizError( MessageConstant.ERR096);
        }
        // add by ld 2018.05.15 社外契約照会対応   End
            Map<String,String> param = new HashMap<String,String>();
            param.put("contractCode", contractCode);
            param.put("telPhone", telPhone);
            param.put("applicantkana", applicantkana);
            param.put("applicantkanji", applicantkanji);
            param.put("fullSpace", "　");
            param.put("storeCd", storeCd);
            //個人法人区分
            param.put("ankkohoKbn", ankkohoKbn);
            // add by ld 2018.05.15 社外契約照会対応  Start
            //param.put("tokenCd", tokenCd);
            if (exteranlFlg == "0") {
            	//都県Ｃ（市区所在）
            	param.put("tokenCd", tokenCd);
            } else {
            	//ストアコート
            	param.put("searchStoreCD", tokenCd);
            }
            if (payFinishCode != null && !"".equals(payFinishCode.trim())) {
    			switch(Integer.parseInt(payFinishCode)){
    			case 3:						// ２ヶ月以内分
    				// 指定月数を決定
    				month = 2;
    				break;
    			case 4:						// ３ヶ月以内分
    				// 指定月数を決定
    				month = 3;
    				break;
    			case 5:						// 半年以内分
    				// 指定月数を決定
    				month = 6;
    				break;
    			case 6:						// １年以内分
    				// 指定月数を決定
    				month = 12;
    				break;
    			case 7:						// ２年以内分
    				// 指定月数を決定
    				month = 24;
    				break;
    			default:	// その他
    				// 何にもしない
    			}
            }
    		// 現在日付を取得
    		Calendar cal = Calendar.getInstance();
    		// 日付を年月文字列に
    		param.put("nengetsu", sdfNengetsu.format(cal.getTime()));
    		// 現在日付のクローンを作成
    		Calendar calClone = (Calendar)cal.clone();
    		calClone.add(Calendar.MONTH, month-1);
    		param.put("payFinishCode", payFinishCode);
    		param.put("zennengetsu", sdfNengetsu.format(calClone.getTime()));
    		
    		//承認番号
    		String ankMouym = "";
    		//申込日
    		String ankSeino = "";
    		String ankMouymWa = "";
    		String ankMouymSei = "";
    		
			if(acceptNumber != null && !"".equals(acceptNumber) && acceptNumber.getBytes().length == 10){	
				ankMouym = acceptNumber.substring(0, 4);
				ankSeino = acceptNumber.substring(4);
			} else
			{
				ankMouym = "";
				ankSeino = "";
			}
    		if(!StringUtil.isEmpty(ankMouym) && !StringUtil.isEmpty(ankSeino)) {
    			if (StringCheck.isNumberCheck(ankMouym)) {
    				if(ankMouym.getBytes().length == 4 &&
    						Integer.parseInt(ankMouym.substring(2,4)) <= 12 &&
    						Integer.parseInt(ankMouym.substring(0,2)) > 0){
    					String strAnkMosym = String.valueOf(DateUtil.chgWarekiToSeireki(Integer.parseInt(ankMouym)+"01","H"));
    				    ankMouymWa = strAnkMosym.substring(0,6);
    				}
    			}
    			ankMouymSei = "20" + ankMouym;
    		}
      		//承認番号
    		param.put("ankSeino", ankSeino);
    		//申込日
    		param.put("ankMouym", ankMouym);
    		param.put("ankMouymWa", ankMouymWa);
    		param.put("ankMouymSei", ankMouymSei);
    		//社外
    		param.put("exteranlFlg", exteranlFlg);
    		// add by ld 2018.05.15 社外契約照会対応   End
            
            List<Contract> contractsList = apiContractDao.searchContracts(param);
            
            List<Contract> contractsListTemp = new ArrayList<Contract>();;
            for (Contract contracts:contractsList) {
            	//契約者名
				String chg_kiyakuName =convertName(contracts.getApplicantkanji());
	
				// 法人個人区分（ankkohokbn） ０，１ の場合 契約者名を表示
				// (社内と社外、契約者名編集なし)
				if ("0".equals(contracts.getAnkkohokbn()) || "1".equals(contracts.getAnkkohokbn())) {
					// 法人個人区分（ankkohokbn） ２ の場合で、かつ 契約者名表示区分(ankkeinamkbn) が
					// ２ の場合 屋号（knjyago）を表示 (社内と社外)
				} else if ("2".equals(contracts.getAnkkohokbn()) && "2".equals(contracts.getAnkkeinamkbn())) {
					contracts.setApplicantkanji(StringUtil.nullToBlank(contracts.getKnjyago()));
					// 法人個人区分（ankkohokbn） ２ の場合で、かつ 契約者名表示区分(ankkeinamkbn) が
					// １ の場合
				} else if ("2".equals(contracts.getAnkkohokbn()) && "1".equals(contracts.getAnkkeinamkbn())) {
					contracts.setApplicantkanji(chg_kiyakuName);
					// 法人個人区分（ankkohokbn） ３ の場合で、かつ 契約者名表示区分(ankkeinamkbn) が
					// ２ の場合 屋号（knjyago）を表示 (社内と社外)
				} else if ("3".equals(contracts.getAnkkohokbn()) && "2".equals(contracts.getAnkkeinamkbn())) {
					contracts.setApplicantkanji(StringUtil.nullToBlank(contracts.getKnjyago()));
					// 法人個人区分（ankkohokbn） ３ の場合で、かつ 契約者名表示区分(ankkeinamkbn) が
					// １ の場合
				} else if ("3".equals(contracts.getAnkkohokbn()) && "1".equals(contracts.getAnkkeinamkbn())) {
					contracts.setApplicantkanji(chg_kiyakuName);
				}
				contractsListTemp.add(contracts);
            }
            res.setBizSuccess(contractsListTemp,500);
            return res;
            // del by ld 2018.05.15 社外契約照会対応  Start
//        case APIConstant.API_USER_TYPE_EXTERNAL:
//            return res.setBizError(MessageConstant.ERR124);

//        default:
//            return res.setBizError(MessageConstant.ERR096);
            // del by ld 2018.05.15 社外契約照会対応  End
//        }


    }

    @SuppressWarnings("unchecked")
    @Override
    public APIResponse getContract(String userId,String contractCode) {

        APIResponse res = new APIResponse();

        if (StringUtil.isEmpty(userId))
            return res.setBizError( MessageConstant.ERR012,"ユーザーID");

        if (StringUtil.isEmpty(contractCode))
            return res.setBizError(MessageConstant.ERR012,"契約番号");


        switch (Common.userType(userId)) {
        case APIConstant.API_USER_TYPE_INTERNAL:
            if (!apiCommonDao.isExistInternalUser(userId))
                return res.setBizError(MessageConstant.ERR096);
            break;
         // modify by ld 2018.05.15 社外契約照会対応  Start
//        case APIConstant.API_USER_TYPE_EXTERNAL:
//            return res.setBizError(MessageConstant.ERR124);
        case APIConstant.API_USER_TYPE_EXTERNAL:
            if (!apiCommonDao.isExistExternalUser(userId))
                return res.setBizError( MessageConstant.ERR096);
            break;
        // modify by ld 2018.05.15 社外契約照会対応  End
        default:
            return res.setBizError(MessageConstant.ERR096);
        }

        Contract contract = apiContractDao.getContract(contractCode);
        if (contract == null)
            return res.setBizError(MessageConstant.ERR125);

        contract.setProducts(apiContractDao.getContractDetails(contractCode) );

//        try {
//            if (!StringUtil.isEmpty(contract.getApplyDate()) && contract.getApplyDate().length()==8) {
//                String aplNo=StringUtil.substring(contract.getApplyDate(), 2, 6)+contract.getNo();
//                boolean flag =webserviceManager.aplInq(aplNo);
//                if (flag) {
//                    AplInqOutType inqOut=(AplInqOutType) webserviceManager.getResult();
//                    if (inqOut != null) {
//                        contract.setFirstDate(inqOut.getStcollectDt()); //初回支払日
//                        contract.setSecondDate(inqOut.getNdcollectYm());//２回支払日
//                    }
//
//                }
//            }
//        } catch (Exception e) {
//
//        }
        
        String cno = StringUtil.isEmpty(contract.getAnkgenkeino())?contract.getContractCode():contract.getAnkgenkeino();
        String styleNo = "";//様式番号
        try {
            boolean flag = webserviceManager.conPayHisInq(null, cno);
            if (flag) {
                List<ConPayHisInqOutType> conPayHis = (List<ConPayHisInqOutType>)webserviceManager.getResult();
                if (conPayHis.size()>0) {
                	// del by ld 2018.07.25 契約照会の残高と残回数を修正  Start
                    //残高
                    //contract.setRestAmount(String.valueOf(conPayHis.get(0).getConAmt() - conPayHis.get(0).getColAmt()));
                    // del by ld 2018.07.25 契約照会の残高と残回数を修正  End
                    //未落回数(ふ) + 遅延回数(ち)
                    contract.setPayStatus("ふ_"+String.valueOf(conPayHis.get(0).getUnColTms()) +
                                         "/ち_"+String.valueOf(conPayHis.get(0).getLateColTms()));
                    //最新入金日
                    contract.setLatestDate(getMaxPayDate(conPayHis.get(0)));
                    // 契約時回収方法
                    switch (conPayHis.get(0).getConColMtd()) {
                    case "1":
                    	contract.setCntColMtd(conPayHis.get(0).getConColMtd() + "　約手");
                    	break;
                    case "2": 
                    	contract.setCntColMtd(conPayHis.get(0).getConColMtd() + "　為手");
                    	break;
                    case "3": 
                    	contract.setCntColMtd(conPayHis.get(0).getConColMtd() + "　振込");
                    	break;
                    case "4": 
                    	contract.setCntColMtd(conPayHis.get(0).getConColMtd() + "　小切手");
                    	break;
                    case "5": 
                    	contract.setCntColMtd(conPayHis.get(0).getConColMtd() + "　自動送金");
                    	break;
                    case "9": 
                    	contract.setCntColMtd(conPayHis.get(0).getConColMtd() + "　口座振替");
                    	break;
                    default: 
                    	contract.setCntColMtd(conPayHis.get(0).getConColMtd());
                    	break;
                    }
                    // del by ld 2018.07.25 契約照会の残高と残回数を修正  Start
                    //残回数=残高/月額
//                    if (!StringUtil.isEmpty(contract.getMoneyAmount()) && !"0".equals(contract.getMoneyAmount())) {
//						long restTimes = (conPayHis.get(0).getConAmt()-conPayHis.get(0).getColAmt())/Long.valueOf(contract.getMoneyAmount());
//						contract.setRestCollectionTimes(String.valueOf(restTimes));
//                    }
                    // del by ld 2018.07.25 契約照会の残高と残回数を修正  End
                    //様式番号
                    styleNo = conPayHis.get(0).getScStyleId();
                }

            }
        } catch (Exception e) {

        }
        
        // add by ld 2018.07.25 契約照会の残高と残回数を修正  Start
		String ankTblName = StringUtil.charRightPadding(SystemConstant.TB_KEIYAKUNAIYO, 8, " ");
		UpdateDateVO updateDateVO = updateDateservice.getAnkTblKsnymdList(ankTblName);
		
		A006VO a006VO = new A006VO();
		//支払日
		a006VO.setAnkShihabi(contract.getAnkShihabi());
		//想定残高（前）
		a006VO.setNumSotzanzen(contract.getNumSotzanzen());
		//想定残高（後）
		a006VO.setNumSotzango(contract.getNumSotzango());
		
		//残高
		String restAmount = a006Service.getSouteiZandaka(a006VO, updateDateVO);
		contract.setRestAmount(restAmount);
		//残回数=残高/月額
        if (!StringUtil.isEmpty(contract.getMoneyAmount()) && !"0".equals(contract.getMoneyAmount())) {
			long restTimes = Long.valueOf(restAmount)/Long.valueOf(contract.getMoneyAmount());
			contract.setRestCollectionTimes(String.valueOf(restTimes));
        }
		// add by ld 2018.07.25  契約照会の残高と残回数を修正  End
		
    	//契約者名
		String chg_kiyakuName =convertName(contract.getApplicantkanji());

		// 法人個人区分（ankkohokbn） ０，１ の場合 契約者名を表示
		// (社内と社外、契約者名編集なし)
		if ("0".equals(contract.getAnkkohokbn()) || "1".equals(contract.getAnkkohokbn())) {
			// 法人個人区分（ankkohokbn） ２ の場合で、かつ 契約者名表示区分(ankkeinamkbn) が
			// ２ の場合 屋号（knjyago）を表示 (社内と社外)
		} else if ("2".equals(contract.getAnkkohokbn()) && "2".equals(contract.getAnkkeinamkbn())) {
			contract.setApplicantkanji(StringUtil.nullToBlank(contract.getKnjyago()));
			// 法人個人区分（ankkohokbn） ２ の場合で、かつ 契約者名表示区分(ankkeinamkbn) が
			// １ の場合
		} else if ("2".equals(contract.getAnkkohokbn()) && "1".equals(contract.getAnkkeinamkbn())) {
			contract.setApplicantkanji(chg_kiyakuName);
			// 法人個人区分（ankkohokbn） ３ の場合で、かつ 契約者名表示区分(ankkeinamkbn) が
			// ２ の場合 屋号（knjyago）を表示 (社内と社外)
		} else if ("3".equals(contract.getAnkkohokbn()) && "2".equals(contract.getAnkkeinamkbn())) {
			contract.setApplicantkanji(StringUtil.nullToBlank(contract.getKnjyago()));
			// 法人個人区分（ankkohokbn） ３ の場合で、かつ 契約者名表示区分(ankkeinamkbn) が
			// １ の場合
		} else if ("3".equals(contract.getAnkkohokbn()) && "1".equals(contract.getAnkkeinamkbn())) {
			contract.setApplicantkanji(chg_kiyakuName);
		}
		
        //契約日
        if (!StringUtil.isEmpty(contract.getContractDate()) && contract.getContractDate().length()==8)
            contract.setContractDate(DateUtil.formatDate(contract.getContractDate(), "yyyy/MM/dd"));

//        //初回支払日
//        if (!StringUtil.isEmpty(contract.getFirstDate()) && contract.getFirstDate().length()==8) {
//            contract.setFirstDate(DateUtil.formatDate(contract.getFirstDate(), "yyyy/MM/dd"));
//        }
//
//        //2回支払月
//        if (!StringUtil.isEmpty(contract.getSecondDate()) && contract.getSecondDate().length()==6 ) {
//            contract.setSecondDate(DateUtil.formatMonth(contract.getSecondDate(), "yyyy/MM"));
//        }

        //最新入金日
        if (!StringUtil.isEmpty(contract.getLatestDate()) && contract.getLatestDate().length()==8)
            contract.setLatestDate(DateUtil.formatDate(contract.getLatestDate(), "yyyy/MM/dd"));

        //最終支払年月
        if (!StringUtil.isEmpty(contract.getLastDate()) && contract.getLastDate().length()==6)
            contract.setLastDate(DateUtil.formatMonth(contract.getLastDate(), "yyyy/MM"));

        if (!StringUtil.isEmpty(contract.getCollectionTimes()))
            contract.setCollectionTimes(contract.getCollectionTimes()+" 回");

        if (!StringUtil.isEmpty(contract.getMoneyAmount())) {
        	if ("0".equals(contract.getMoneyAmount()))
        		contract.setMoneyAmount("");
        	else {
        		if (StringCheck.isNumberCheck(contract.getMoneyAmount())) {
        			DecimalFormat df=new DecimalFormat(",###,##0");
        			contract.setMoneyAmount(df.format(Long.valueOf(contract.getMoneyAmount()))+" 円");
        		}
        	}
        }

        if (!StringUtil.isEmpty(contract.getRestAmount())) { 
        	if (StringCheck.isNumberCheck(contract.getRestAmount())) {
    			DecimalFormat df=new DecimalFormat(",###,##0");
    			contract.setRestAmount(df.format(Long.valueOf(contract.getRestAmount()))+" 円");        		
        	}
        }

        //契約種類
        if("クレ".equals(contract.getAnkKeisyurui())) {
        	contract.setAnkKeisyurui("クレジット");
        }
        contract.setAnkKeisyurui(contract.getAnkKeisyurui()+ "　"+ styleNo);
        
        // add by ld 2018.03.12 SMART SECOND引用対応  Start
        //法人呼称
        if (!StringUtil.isEmpty(contract.getApplicantkanji())) {
    		if (apiMasterDataDao.getCorporateTypesForCodeName(contract.getApplicantkanji())) {
    			contract.setCorporateTypeFlg("0");
    		} else{
    			contract.setCorporateTypeFlg("1");
    		}
        }
        // add by ld 2018.03.12 SMART SECOND引用対応  End
        
        return res.setBizSuccess(contract);
    }

    @Override
    public APIResponse putContractPaper(String userId,ContractImage contractImage,ServletContext context) {

        APIResponse res = new APIResponse();

        if (StringUtil.isEmpty(userId))
            return res.setBizError( MessageConstant.ERR012,"ユーザーID");

        switch (Common.userType(userId)) {
        case APIConstant.API_USER_TYPE_INTERNAL:
            if (!apiCommonDao.isExistInternalUser(userId))
                return res.setBizError(MessageConstant.ERR096);
            break;
        case APIConstant.API_USER_TYPE_EXTERNAL:
            if (!apiCommonDao.isExistExternalUser(userId))
                return res.setBizError(MessageConstant.ERR096);
            break;
        default:
            return res.setBizError(MessageConstant.ERR096);
        }

        if (contractImage.getImages()==null || contractImage.getImages().size()==0)
            return res.setBizError( MessageConstant.ERR012,"画像");


        String fileSeq = apiContractDao.getSeqNum();
        fileSeq = "SS" + StringUtils.leftPad(fileSeq, 11, "0");

        String filepath = SystemConstantPropertyUtil.getInstance().getPropertyString("IMAGE_CONTRACT_PATH");
        //String indexFilepath = SystemConstantPropertyUtil.getInstance().getPropertyString("INDEX_FILE_PATH");
        String indexFilepath =filepath+"INDEX/"+ fileSeq;
        String imageFile = filepath +"DATA/"+ fileSeq;
        
        //イメージファイル作成
        int fileNum = 0;
        // add by WangYaoguo 2018.09.19 SMART SECOND書類画像送信履歴 Start
        // 参照パス
        String applePath = SystemConstantPropertyUtil.getInstance().getPropertyString("IMAGE_APPLE_PATH") + fileSeq;
        List<String> imageNameList = new ArrayList<String>();
        // add by WangYaoguo 2018.09.19 SMART SECOND書類画像送信履歴 End
        Map<String,String> imageMap = new HashMap<String,String>();
        String mailAddress = null;
        String ccMailAddress = null;
        switch (Common.userType(userId)) {
        //社内
        case APIConstant.API_USER_TYPE_INTERNAL:
        	imageMap.put("storeName", "");
        	mailAddress = apiContractDao.getSSOMailByUserId(userId);
            break;
        //社外
        case APIConstant.API_USER_TYPE_EXTERNAL:
        	//ストア名
        	// ADD 2018/12/12 Wangwm 大和向けカスタマイズ  Start
    		C002VO c002VO = new C002VO();
    		c002VO.setAnkStrcd(contractImage.getStoreCode());
    		List<C002VO> storeTemp = c002Service.getC002VOList(c002VO);
    		c002VO = storeTemp.get(0);
    		imageMap.put("storeName", c002VO.getKnjStrnamN());
    	    if (StringUtil.isEmpty(c002VO.getKnjjiGyosyonamn())) {
    	    	c002VO.setKnjjiGyosyonamn(" ");
    		}
    	    imageMap.put("storeJName",  c002VO.getKnjjiGyosyonamn());
    	    // ADD 2018/12/12 Wangwm 大和向けカスタマイズ  End
    	    mailAddress = apiContractDao.getMailByUserId(userId);
            List<String> ccMailList = apiContractDao.getPcMailByStoreCd(contractImage.getStoreCode());
            if (ccMailList.size() > 1) {
            	//売上担当
  				String ankUritan = ccMailList.get(0);
  				//ISR担当者
  				String ankIsrcd= ccMailList.get(1);
  				if(!StringUtil.isBlank(ankUritan) && !StringUtil.isBlank(ankIsrcd)){
  					ccMailAddress = ankUritan + "," + ankIsrcd;
				} else if(!StringUtil.isBlank(ankUritan) && StringUtil.isBlank(ankIsrcd)){
					ccMailAddress = ankUritan;
				} else if(StringUtil.isBlank(ankUritan) && !StringUtil.isBlank(ankIsrcd)){
					ccMailAddress = ankIsrcd;
				}
            } else if (ccMailList.size() == 1) {
            	if(!StringUtil.isBlank(ccMailList.get(0)) ){
            		ccMailAddress = ccMailList.get(0);
				}
            }
            break;
        }
        if (StringUtils.isEmpty(contractImage.getMailAddress())
        		|| (StringUtils.isNotEmpty(contractImage.getMailAddress()) && mailAddress.equals(contractImage.getMailAddress()) && "SMFL".equals(contractImage.getMailAddressName()))) {
            for (byte[] image :contractImage.getImages()) {
                try {
                    createImageFile(imageFile+"_"+StringUtil.charPadding(String.valueOf(fileNum), 3, "0")+".jpg",image);
                    // add by WangYaoguo 2018.09.19 SMART SECOND書類画像送信履歴 Start
                    createImageFile(applePath+"_"+StringUtil.charPadding(String.valueOf(fileNum), 3, "0")+".jpg",image);
                    imageNameList.add(fileSeq+"_"+StringUtil.charPadding(String.valueOf(fileNum), 3, "0")+".jpg");
                    // add by WangYaoguo 2018.09.19 SMART SECOND書類画像送信履歴 End
                } catch (IOException e) {
                	e.printStackTrace();
                    return res.setBizError(MessageConstant.ERR126);
                }
                fileNum ++;
            }

            //JSON説明ファイル作成
            contractImage.setImages(null);
        	// add by LD 2019.02.25  #23670  画像送信のjsonにappversionを追加 Start
            String info = StringUtils.substringBefore(contractImage.getAppVersion(), " ");
            
    		if (info.toLowerCase().contains("smartsecond")) {
    			contractImage.setAppVersion(apiContractDao.getAppVersion(StringUtils.substringAfter(info, "/")));
    		} else {
    			contractImage.setAppVersion("web");
    		}
    		// add by LD 2019.02.25  #23670  画像送信のjsonにappversionを追加 End
            try {
                createJsonFile(imageFile+".json", contractImage);
            } catch (IOException e) {
            	e.printStackTrace();
                return res.setBizError(MessageConstant.ERR127);
            }

            //indexファイル作成する
            try {
                createIndexFile(indexFilepath, fileSeq);
            } catch (IOException e) {
            	e.printStackTrace();
                return res.setBizError(MessageConstant.ERR128);
            }
        }
        
        // add by ld 2018.02.24 SMART SECOND書類画像送信完了後メール送信  Start
        SimpleDateFormat df = new SimpleDateFormat("yyyy/MM/dd　HH:mm:ss");
		String sysdate = df.format(new Date());
		//ユーザ名
        imageMap.put("name", contractImage.getStoreOperator());
        //受付日時
        imageMap.put("acceptTime", sysdate);
        //送信内容
        imageMap.put("reason", contractImage.getReason());
        //送信番号
        imageMap.put("fileSeq", fileSeq);
        //送信画像枚数
        imageMap.put("imageCount", String.valueOf(fileNum));
        // add by WangYaoguo 2018.09.19 SMART SECOND書類画像送信履歴 Start
        // 送信判定フラグ
        boolean sendFlg = false;
        //大和送信成功フラグ　成功：true
        boolean mailFlg = false;
        // add by WangYaoguo 2018.09.19 SMART SECOND書類画像送信履歴 End
        // ADD 2018/10/17 WangYaoguo 大和向けカスタマイズ  Start
        String inputPath = SystemConstantPropertyUtil.getInstance().getPropertyString("ZIP_FILE_PATH");
        String delPath = "";
        // ADD 2018/10/17 WangYaoguo 大和向けカスタマイズ  End
        try {
        	 // ADD 2018/10/17 WangYaoguo 大和向けカスタマイズ  Start
             if (StringUtils.isEmpty(contractImage.getMailAddress()) 
            		 || (StringUtils.isNotEmpty(contractImage.getMailAddress()) && mailAddress.equals(contractImage.getMailAddress()) && "SMFL".equals(contractImage.getMailAddressName()))) {
             // ADD 2018/10/17 WangYaoguo 大和向けカスタマイズ  End
            	 MailUtil.sendMailForCc(mailAddress, ccMailAddress, "ML000008", imageMap, "contractImageSendMail.ftl", context);
             // ADD 2018/10/17 WangYaoguo 大和向けカスタマイズ  Start
             } else {
               inputPath = inputPath + userId + File.separator;
               File file = new File(inputPath);
               if (!file.exists()) {
            	   file.mkdir();
               }
               file.mkdir();
               String tempFilePath = inputPath + fileSeq;
            	 int num = 0;
                 for (byte[] image :contractImage.getImages()) {
                     try {
                    	 createImageFile(tempFilePath+"_"+StringUtil.charPadding(String.valueOf(num), 3, "0")+".jpg",image);
                     } catch (IOException e) {
                     	e.printStackTrace();
                         return res.setBizError(MessageConstant.ERR126);
                     }
                     num ++;
                 }
                 
                 // MOD 2018/12/12 Wangwm 大和向けカスタマイズ  Start
                 //送付名
                 imageMap.put("addressName", contractImage.getMailAddressName());
                 //送付先
                 imageMap.put("sendTo", contractImage.getMailAddress());
                 //送信画像枚数
                 imageMap.put("imageCount", String.valueOf(num));
                 String nameZip = fileSeq +".zip";
                 String param[] = zipFilesAndEncrypt(inputPath,nameZip);
            	 // 解凍パスワードメール送付
                 imageMap.put("password", param[0]);
                 // Zip名
                 imageMap.put("nameZip", nameZip);
                 // commen
                 imageMap.put("comment", contractImage.getComment());
                 
            	 MailInfo mailInfo = new MailInfo();
            	 mailInfo.setFrom(MailPropertyUtil.getInstance().getPropertyString(SystemConstant.MAIL_FROM));
            	 mailInfo.setSubject(MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ML000013));
            	 mailInfo.setTo(contractImage.getMailAddress());
            	 mailInfo.setContent(getMailContent(imageMap, "sendImageMail.ftl", context));
            	 String[] nameZipUrl = {param[1]};
            	 SendMail.sendMailForHtml(mailInfo, nameZipUrl);
            	 
            	 MailUtil.sendMail(contractImage.getMailAddress(), MessageConstant.ML000014, imageMap, "sendImagePassword.ftl", context);
            	 delPath = inputPath;
            	 mailFlg = true;
            	 // MOD 2018/12/12 Wangwm 大和向けカスタマイズ  End
             }
          // ADD 2018/10/17 WangYaoguo 大和向けカスタマイズ  End
        } catch (Exception e) {
        	// add by WangYaoguo 2018.09.19 SMART SECOND書類画像送信履歴 Start
        	sendFlg = true;
        	// add by WangYaoguo 2018.09.19 SMART SECOND書類画像送信履歴 End
        	e.printStackTrace();
        	logger.debug("ユーザＩＤ >> " + userId);
            logger.debug("メール送信の宛先 >> " + mailAddress);
            logger.debug("異常 >> " + e);
        }
        // ADD 2018/10/17 WangYaoguo 大和向けカスタマイズ  Start
        // 添付ファイル削除および登録者へ送信
        if (mailFlg) {
        	delAllFile(delPath);
        	// MOD 2018/12/12 Wangwm 大和向けカスタマイズ  Start
        	try {
				MailUtil.sendMail(mailAddress, MessageConstant.ML000015, imageMap, "sendImageKanryou.ftl", context);
			} catch (Exception e) {
				e.printStackTrace();
			}
        	// MOD 2018/12/12 Wangwm 大和向けカスタマイズ  End
        }
        // ADD 2018/10/17 WangYaoguo 大和向けカスタマイズ  End
        // add by ld 2018.02.24 SMART SECOND書類画像送信完了後メール送信 End
        // add by WangYaoguo 2018.09.19 SMART SECOND書類画像送信履歴 Start
        if (!sendFlg && (StringUtils.isEmpty(contractImage.getMailAddress())
       		 || (StringUtils.isNotEmpty(contractImage.getMailAddress()) && mailAddress.equals(contractImage.getMailAddress()) && "SMFL".equals(contractImage.getMailAddressName())))) {
        	// 書類送信履歴情報登録
        	SendHistory sendHistory = new SendHistory();
        	// 送信ID
        	sendHistory.setSendId(fileSeq);
        	// ユーザID
        	sendHistory.setUserId(userId);
        	Date currentTime = new Date();
        	String sendTime = DateUtil.format(currentTime, "yyyyMMddHHmm");
        	// 送信日時
        	sendHistory.setSendTime(sendTime);
        	// 簡易チェック中を設定
        	if ("新規審査申込".equals(contractImage.getReason())
        			|| "契約内容・納品確認依頼".equals(contractImage.getReason())
        			|| "契約書不備チェック".equals(contractImage.getReason())) {
        		sendHistory.setStatus("10");
        		sendHistory.setDescription("簡易チェック中です。しばらくお待ち下さい。");
        	} else {
        		sendHistory.setStatus("00");
        		sendHistory.setDescription("送信が完了しました。");
        	}
        	
        	// 送信内容
        	sendHistory.setReason(contractImage.getReason());
        	apiSendHistoryDao.insertSendHistory(sendHistory);
        	
        	// 書類送信履歴明細情報登録
        	for (int i = 0; i < fileNum; i++) {
        		SendHistoryDetail sendHistoryDetail = new SendHistoryDetail();
        		String id = apiSendHistoryDetailDao.getSeqNum();
        		// ID
            	sendHistoryDetail.setId(id);
            	// 写真番号
            	sendHistoryDetail.setImageNo(String.valueOf(i));
            	// ファイルパス
            	sendHistoryDetail.setImageFilePathName(imageNameList.get(i));
            	// 送信ID
            	sendHistoryDetail.setSendId(fileSeq);
            	// チェックフラグ
            	sendHistoryDetail.setCheckFlg("0");
            	apiSendHistoryDetailDao.insertSendHistoryDetail(sendHistoryDetail);
        	}
        }
        // add by WangYaoguo 2018.09.19 SMART SECOND書類画像送信履歴 End
        return res.setBizSuccess(null);
    }

	public String convertName(String strName){
		
		
		char[] chars = strName.toCharArray();
		for(int i = 0;i<chars.length;i++)
		{
			if(chars[i]=='　'){
				String[] fruit = strName.split("　");
				strName = fruit[0] + "　様";
				return strName;
			}
		}	
		
		float intLength=0;
		float fltLength =0;
		 
		intLength = strName.length();	
		intLength = intLength/2;
		fltLength =   (float)(Math.round(intLength*1))/1;
		
		strName = (String) strName.subSequence(0,(int)fltLength);
		strName = strName + "　様";
		return strName;
			
	}
	
	// add by ld 2018.03.12 SMART SECOND引用対応  Start
	@Override
	public APIResponse getCorporatesCsm(String userId,String ankkokno) {

        APIResponse res = new APIResponse();
        
        ApplicationDetail applicationDetail = new ApplicationDetail();
        
        if (StringUtil.isEmpty(userId)) {
            return res.setBizError(MessageConstant.ERR012,"ユーザーID");
        }

        if (StringUtil.isEmpty(ankkokno)) {
            return res.setBizError(MessageConstant.ERR012,"取引先コード");
        }

        switch (Common.userType(userId)) {
        case APIConstant.API_USER_TYPE_INTERNAL:
            if (!apiCommonDao.isExistInternalUser(userId))
                return res.setBizError(MessageConstant.ERR096);
            break;
            // modify by ld 2018.05.15 社外契約照会対応  Start
//          case APIConstant.API_USER_TYPE_EXTERNAL:
//              return res.setBizError(MessageConstant.ERR124);
          case APIConstant.API_USER_TYPE_EXTERNAL:
              if (!apiCommonDao.isExistExternalUser(userId))
                  return res.setBizError( MessageConstant.ERR096);
              break;
          // modify by ld 2018.05.15 社外契約照会対応  End
        default:
            return res.setBizError(MessageConstant.ERR096);
        }
        
        try { 
        	// WebServiceを呼び出す
        	boolean flag = webserviceManager.custInq(ankkokno);
			// CDBから取引先情報は取得できない
			if (webserviceManager.getExceptionList() != null && webserviceManager.getExceptionList().size() > 0) {
				List<EIWSExceptionType>  arrEIWSExceptionType=webserviceManager.getExceptionList();
				for (int i = 0; i < arrEIWSExceptionType.size(); i++) {
					EIWSExceptionType objException = arrEIWSExceptionType.get(i);
					// WebServiceから異常IDを取得する。
					String wsExceptionID = objException.getID();
					// 業務異常が発生する場合
					if ("CDB-050-0010".equals(wsExceptionID) || "CDB-050-0020".equals(wsExceptionID) || "CDB-050-0030".equals(wsExceptionID)
							|| "CDB-050-0040".equals(wsExceptionID)) {
						logger.debug("Webサービス異常 >>" + wsExceptionID + " >> "+objException.getMessage());
						res.setMessageCode("99");
						res.setMessage("Webサービス業務異常が発生。");
						return res;
					// システムエラー発生する場合						
					} else {
						logger.debug("Webサービス異常 >>" + wsExceptionID + " >> "+objException.getMessage());
						res.setMessageCode("99");
						res.setMessage("Webサービスシステムエラー発生。");
						return res;
					}
				}		
			}

			CustInqOutType outResult=null;
			if (flag) {
				outResult = (CustInqOutType) webserviceManager.getResult();
				this.logger.debug("outResult >＞　"+outResult);
				if (null != outResult) {
					//契約者名（カナ）
					applicationDetail.setApplicantkanaNm(StringUtil.nullToBlank(outResult.getAccNameKana()));
					//契約者名（漢字）
					applicationDetail.setApplicantKana(StringUtil.nullToBlank(outResult.getAccName()));
					//法人呼称区分
					applicationDetail.setCorporatedesignationCls(StringUtil.nullToBlank(outResult.getCorporationCd()));
					//法人呼称前後区分
					applicationDetail.setAnkhokozgkbn(StringUtil.nullToBlank(outResult.getCaType()));
					//契約者電話番号
					applicationDetail.setPhoneNo(StringUtil.nullToBlank(outResult.getAccTel()));
					//契約者郵便番号
					applicationDetail.setPostalCd(StringUtil.nullToBlank(outResult.getZip()));
					//市区コード
					applicationDetail.setMunicipalityCd(StringUtil.nullToBlank(outResult.getMunicipalityCd()));
					// modify by ld 2018.05.29 SMART SECOND引用バグ対応  Start
					//契約者住所 (以下名漢字)
					//applicationDetail.setMunicipalityKanjiNm(StringUtil.nullToBlank(outResult.getPftsName() + outResult.getCityName() + "　" + outResult.getStreetAddress()));
					applicationDetail.setMunicipalityKanjiNm(StringUtil.nullToBlank(outResult.getStreetAddress()));
					// modify by ld 2018.05.29 SMART SECOND引用バグ対応  End
					//契約者住所カナ (都県カナ＋市区カナ)
					applicationDetail.setMunicipalityKanaNm(StringUtil.nullToBlank(outResult.getPftsNameKana() + outResult.getCityNameKana()));
					//契約者住所カナ
					applicationDetail.setAddresskanadeteilNm(StringUtil.nullToBlank(outResult.getStreetAddressKana()));
					//法人番号
					applicationDetail.setCorporationNumber(StringUtil.nullToBlank(outResult.getCorporationNumber()));
				}
			} 
 		} catch (Exception e) {
			e.printStackTrace();
			logger.debug("Webサービス異常 >> "+e);
		}
        
        //顧客番号/取引先CD
        applicationDetail.setAnkkokno(ankkokno);
        return res.setBizSuccess(applicationDetail);
    }
	// add by ld 2018.03.12 SMART SECOND引用対応  End
	
	// ADD 2018/10/17 WangYaoguo 大和向けカスタマイズ  Start
	public APIResponse getMailList(String userId,String storeCode) {
		APIResponse res = new APIResponse();
		String mailAddress = "";
        switch (Common.userType(userId)) {
        //社内
        case APIConstant.API_USER_TYPE_INTERNAL:
        	mailAddress = apiContractDao.getSSOMailByUserId(userId);
            break;
        //社外
        case APIConstant.API_USER_TYPE_EXTERNAL:
            mailAddress = apiContractDao.getMailByUserId(userId);
            break;
		
        }
        List<SendToMst> mailList = new ArrayList<SendToMst>();
        Un1m057 un1M057 = apiContractDao.getDisplayFlgByStoreCd(storeCode);
        if (null != un1M057 && "1".equals(un1M057.getAnkSendToSelFlag())) {
            SendToMst mst = new SendToMst();
            mst.setSendToNm("SMFL");
            mst.setSendToMailAdd(mailAddress);
            mailList.add(mst);
            List<SendToMst> mstList = apiContractDao.getMailListByStoreCd(storeCode);
            if (null != mstList && mstList.size() > 0) {
            	mailList.addAll(mstList);
            }
        }
        res.setData(mailList);
        res.setStatus("0");
        return res;
	}
	
	private static boolean delAllFile(String path) {
		boolean flag = false;
		File file = new File(path);
		if (!file.exists()) {
			return flag;
		}
		if (!file.isDirectory()) {
			return flag;
		}
		String[] tempList = file.list();
		File temp = null;
		for (int i=0;i<tempList.length;i++) {
			if (path.endsWith(File.separator)) {
				temp = new File(path+tempList[i]);
			} else {
				temp = new File(path + File.separator + tempList[i]);
			}
			if (temp.isFile()) {
				temp.delete();
			}
			if (temp.isDirectory()) {
				delAllFile(path + "/" + tempList[i]);
				delFolder(path + "/" + tempList[i]);
				flag = true;
			}
		}
		return flag;
	}
	
	private static void delFolder(String folderPath) {
		try {
			delAllFile(folderPath);
			String filePath = folderPath;
			filePath = filePath.toString();
			File file = new File(filePath);
			file.delete();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	// ADD 2018/10/17 WangYaoguo 大和向けカスタマイズ  End
	// ADD 2018/12/12 Wangwm 大和向けカスタマイズ  Start
    private static String getMailContent(Map map, String templateName, ServletContext context) throws Exception {
        StringWriter out = new StringWriter();
        Configuration cfg = new Configuration();
        Class cls = Class.forName("org.apache.struts.action.Action");
        cfg.setSettings(FreeMarkerPropertyUtil.getInstance().getProperties());
        cfg.setServletContextForTemplateLoading(context, "WEB-INF/templates");

        Template t = cfg.getTemplate(templateName);

        t.process(map, out);

        return out.toString();

    }
    
	/**
	 * 2018/10/24 add by Wangyaoguo
	 * 添付ファイルを付く
	 * @param srcFile 圧縮元フォルダー
	 * @param zipFileName 目標フォルダー
	 * @throws Exception
	 */
	public static String[] zipFilesAndEncrypt(String srcFile, String nameZip) throws Exception {
		// 圧縮パスワード
		String password = getRandomPwd(8);
		String result[] = new String[2];
		result[0] = password;

		String outputPath = srcFile + nameZip;
		ZipFile zipFile = new ZipFile(outputPath);
		ZipParameters para = new ZipParameters();
		para.setCompressionMethod(Zip4jConstants.COMP_DEFLATE);
		para.setCompressionLevel(Zip4jConstants.DEFLATE_LEVEL_NORMAL);
		if (password != null) {
			para.setEncryptFiles(true);
			para.setEncryptionMethod(Zip4jConstants.ENC_METHOD_STANDARD);
			para.setPassword(password.toCharArray());
		}
		zipFile.addFolder(srcFile, para);
		result[1] = outputPath;
		return result;
	}
	
	/**
	 * 生成されたパスワード有効性チェック
	 * @param length
	 * @return
	 */
	public static String getRandomPwd(int length) {
		String result = null;
		result = makeRandomPwd(8);
		while (true) {
			if (result.matches(".*[a-z]{1,}.*") && result.matches(".*[A-Z]{1,}.*") && result.matches(".*\\d{1,}.*") && result.matches(".*[~;<@#:>^]{1,}.*")) {
				return result;
			} else {
				result = makeRandomPwd(8);
			}
		}
	}
	/**
	 * 8位パスワードを生成
	 * @param length
	 * @return
	 */
	public static String makeRandomPwd(int length) {
		char charr[] = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890~;<@#:>%^".toCharArray();
		StringBuilder sb = new StringBuilder();
		Random ran = new Random();
		for (int i=0; i<8; i++) {
			sb.append(charr[ran.nextInt(charr.length)]);
		}
		return sb.toString();
	}
	// ADD 2018/12/12 Wangwm 大和向けカスタマイズ  End
}
