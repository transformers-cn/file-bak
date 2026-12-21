//Classification: GE Confidential
package jp.co.gesc.second.service.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.CommonNayose;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.HtmlUtility;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.util.PcToAcosUtility;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.StringUtility;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.base.util.UtlElementConverterForNayose;
import jp.co.gesc.base.valueobject.CTSVO;
import jp.co.gesc.second.dao.A02702Dao;
import jp.co.gesc.second.service.A02703Service;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.valueobject.A007VO;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.A027VO02;
import jp.co.gesc.second.valueobject.CropListVO;
//import jp.gecapital.www.schema.ei.ito.apl.AplSearchInType;
//import jp.gecapital.www.schema.ei.ito.apl.AplSearchOutDetail;
//import jp.gecapital.www.schema.ei.ito.apl.AplSearchOutType;
//import jp.gecapital.www.wsdl.ei.ito.ESBAplService.ESBAplPortType;
//import jp.gecapital.www.wsdl.ei.ito.ESBAplService.ESBAplService;
//import jp.gecapital.www.wsdl.ei.ito.ESBAplService.ESBAplServiceLocator;
import jp.co.gesc.second.webservice.WebserviceManager;
import jp.gecapital.schema.ei.eiwsexception.EIWSExceptionType;
import jp.gecapital.schema.ei.ito.apl.AplSearchInType;
import jp.gecapital.schema.ei.ito.apl.AplSearchOutDetail;
import jp.gecapital.schema.ei.ito.apl.AplSearchOutType;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.ibm.ws.webservices.engine.client.Stub;
/**
 * 
 * File Name: A02703ServiceImpl.java (申し込み履歴用サビース)
 *-----------------------------------------------------------
 *　Version      When            Who            Why
 *-----------------------------------------------------------
 *	1.0			2014/10/29		Jiangmq		新規作成
 *	2.0			2015/08/10		ShanYi		WebService
 */
public class A02703ServiceImpl extends BaseBusinessServiceImpl implements
		A02703Service {

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());

	private String className = getClass().getName();

	private SecondService secondService;
	
	//Add 20150810 start.
	private WebserviceManager webserviceManager;
	
	public WebserviceManager getWebserviceManager() {
		return webserviceManager;
	}

	public void setWebserviceManager(WebserviceManager webserviceManager) {
		this.webserviceManager = webserviceManager;
	}
	//Add 20150810 end.
		
		
	public SecondService getSecondService() {
		return secondService;
	}

	public void setSecondService(SecondService secondService) {
		this.secondService = secondService;
	}

	/**
	 * セットメセッジ
	 */
	public void setMessage(String err) {

		addBusinessMessage(err);

	}

	public List<A007VO> getAplHistroy(String storeCode, String applicantkana_nm, String phone_no1, String phone_no2, String phone_no3, String sessionId) throws Exception {
		List<A007VO> item = new ArrayList<A007VO>();
		try {
		logger.debug("送信データの作成	start <<<<<<");
//		ESBAplService service = new ESBAplServiceLocator();
//		ESBAplPortType port = service.getESBAplService();
		
		AplSearchInType aplSearchIn = new AplSearchInType();
		// ｽﾄｱｺｰﾄﾞ store_cd
		aplSearchIn.setStoreCD(PcToAcosUtility.pcToAcos(storeCode));
		
		// 申込者名 Contact_Name
		aplSearchIn.setApplicantkanaNm(PcToAcosUtility.pcToAcos(applicantkana_nm));
		
		// 電話番号 Tel_No
		aplSearchIn.setPhoneNo(PcToAcosUtility.pcToAcos(phone_no1 + phone_no2 + phone_no3));
		
		// 申込月区分 ３
		aplSearchIn.setAPLMothType(PcToAcosUtility.pcToAcos("3"));
		
		// 動作区分 SMS002
		aplSearchIn.setActionType(PcToAcosUtility.pcToAcos("SMS002"));
		
		// 状態 
		aplSearchIn.setAPLState(PcToAcosUtility.pcToAcos("0"));
		
        logger.debug("ｽﾄｱｺｰﾄﾞ >>>>>> "+aplSearchIn.getStoreCD());
        logger.debug("申込者名 >>>>>> "+aplSearchIn.getApplicantkanaNm());
        logger.debug("電話番号 >>>>>> "+aplSearchIn.getPhoneNo());
        logger.debug("申込月区分 >>>>>> "+aplSearchIn.getAPLMothType());
        logger.debug("動作区分 >>>>>> "+aplSearchIn.getActionType());
        logger.debug("状態 >>>>>> "+aplSearchIn.getAPLState());
        
		logger.debug("送信データの作成	end <<<<<<");
//		List<A007VO> item = new ArrayList<A007VO>();
		
		logger.debug("受信データ処理　start <<<<<<");
		
//		// ESB接続情報をセットする。
//        Stub stub = (Stub)service.getESBAplService();
//        // ユーザ
//        stub.setUsername(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ESB_WEBSERVICE_USER));
//        // パスワード
//        stub.setPassword(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ESB_WEBSERVICE_PWD));
//        port = (ESBAplPortType)stub;
//		
//		// Webサービスを呼び出し、申込検索を行う
//        AplSearchOutDetail outDetail = port.aplSearch(aplSearchIn);
		AplSearchOutDetail outDetail=null;
		boolean flag = webserviceManager.aplSearch(aplSearchIn);//TODO
		if (flag) {
			outDetail=(AplSearchOutDetail) webserviceManager.getResult();
		}
		
		this.logger.debug("outDetail >＞　"+outDetail);
		//実行結果はヌル以外
		if (outDetail != null && outDetail.getDetailsNumber() > 0) {
//			AplSearchOutType[] outType = outDetail.getAplSearchOutList();
			List<AplSearchOutType> outType = outDetail.getAplSearchOutList();
//			for (int i = 0; i < outType.length; i++) {
			for (int i = 0; i < outType.size(); i++) {
//				AplSearchOutType outObj = outType[i];
				AplSearchOutType outObj = outType.get(i);
				logger.debug("申込者名 = " + outObj.getApplicantKanaNM());
				logger.debug("申込者氏名漢字 = " + outObj.getApplicantKanjiNM());
				logger.debug("案件担当者名 = " + outObj.getSTOREContactNM());
				logger.debug("ステータス = " + outObj.getAPLState());
				logger.debug("取組条件 = " + outObj.getNote());
				logger.debug("受付日 = " + outObj.getRCPTDT());
				logger.debug("承認番号 = " + outObj.getAPLNO());
				logger.debug("商品名 = " + outObj.getPropertyNM());
				logger.debug("数量 = " + outObj.getPropertyNum());
				logger.debug("制度 = " + outObj.getStyleNM());
				logger.debug("金額 = " + outObj.getMonthAmtleaseAmt());
				logger.debug("支払総額 = " + outObj.getAPLAMT());
				logger.debug("期間/回数 = " + outObj.getCollecttimes());
				logger.debug("取引先CD = " + outObj.getPartnersCd());
				logger.debug("呼称（前・後） 区分CD = " + outObj.getCorporatedesignationbaCls());
				logger.debug("呼称（前・後） 区分 = " + outObj.getCorporatedesignationba());
				logger.debug("法人呼称CD = " + outObj.getCorporatedesignationCls());
				logger.debug("法人呼称 = " + outObj.getCorporatedesignation());
				logger.debug("法人名 = " + outObj.getApplicantKanjiNM());
				logger.debug("法人名（フリガナ） = " + outObj.getApplicantKanaNM());
				logger.debug("代表電話番号 = " + outObj.getPhoneNo());
				logger.debug("郵便番号 = " + outObj.getPostalCd());
				logger.debug("住所 = " + outObj.getMunicipalityKanjiNm());
				logger.debug("以下住所 = " + outObj.getAddresskanjidetailNm());
				logger.debug("住所（フリガナ） = " + outObj.getMunicipalityKanaNm());
				logger.debug("以下住所（フリガナ） = " + outObj.getAddresskanadetailNm());
				logger.debug("ITO取引先コード = " + outObj.getApplicantNo());
				logger.debug("市区コード = " + outObj.getMunicipalityCd());
				logger.debug("他の物件台数 = " + outObj.getPropertyCount());
				logger.debug("本社コード = " + outObj.getSumCd());
				logger.debug("");
					
				A007VO sedA007VO2 = new A007VO();
				sedA007VO2.setAnkSessionId(sessionId);
				
				// 申込者名 ApplicantKana_NM
				sedA007VO2.setAnkRequestNameKana(StringUtil.trimAll(outObj.getApplicantKanaNM()));
				
//				 申込者名 ApplicantKana_NM
				sedA007VO2.setAnkRequestNameKanji(StringUtil.trimAll(outObj.getApplicantKanjiNM()));
				
				// 案件担当者名 Contact_Name
				sedA007VO2.setKnjStrTanTo(StringUtil.trimAll(outObj.getSTOREContactNM()));
				
				// ステータス APL_State
				sedA007VO2.setKnjStatus(StringUtil.trimAll(outObj.getAPLState()));
				
				// 取組条件 Note
				sedA007VO2.setOrgKnjBiko(StringUtil.trimAll(outObj.getNote()));
				
				// 受付日 RCPT_DT
				String ankRequestYmd = DateUtil.chgSeirekiToWareki(Integer.parseInt(StringUtil.trimAll(outObj.getRCPTDT())));
				sedA007VO2.setAnkRequestYmd(ankRequestYmd.substring(0, 3) + "." + ankRequestYmd.substring(3, 5) + "." + ankRequestYmd.substring(5));
				
				// 承認番号 APL_NO
				sedA007VO2.setAnkTyumonNo(StringUtil.trimAll(outObj.getAPLNO()));
				
				// 商品名 Property_NM
				sedA007VO2.setKnjShoHin(StringUtil.trimAll(outObj.getPropertyNM()));
				//数量 PROPERTY_NUM
				
				sedA007VO2.setPropertyNum(StringUtil.trimAll(outObj.getPropertyNum()));
				
				// 他の物件台数
				long property_count = (outObj.getPropertyCount() - 1) < 0 ? 0 : (outObj.getPropertyCount() - 1);
				sedA007VO2.setPropertyNumNew(String.valueOf(property_count));
				
				// 本社コード
				sedA007VO2.setSum_cd(String.valueOf(StringUtil.trimAll(outObj.getSumCd())));
				
				// 制度 Style_NM
				sedA007VO2.setKnjSeido(StringUtil.trimAll(outObj.getStyleNM()));
				
				//月額リース料
				sedA007VO2.setMonthAmt(String.valueOf(outObj.getMonthAmtleaseAmt()));
				
//				//申込金額
				sedA007VO2.setMoneyAmt(String.valueOf(outObj.getAPLAMT()));
				
				// 金額/支払総額 MONTH_AMTLEASE_AMT/APL_AMT
				if ("クレジット".equals(StringUtil.trimAll(outObj.getStyleNM()))) {
					sedA007VO2.setNumRequestKin(NumberUtil.formatNumber(StringUtil.trimAll(String.valueOf(outObj.getAPLAMT())),"###,###"));
				} else {
					if (outObj.getMonthAmtleaseAmt() != 0) {
						sedA007VO2.setNumRequestKin(NumberUtil.formatNumber(StringUtil.trimAll(String.valueOf(outObj.getMonthAmtleaseAmt())),"###,###"));
					} else {
						sedA007VO2.setNumRequestKin(NumberUtil.formatNumber(StringUtil.trimAll(String.valueOf(outObj.getAPLAMT())),"###,###"));
					}
				}
				
				// 期間/回数 COLLECTTIMES
				sedA007VO2.setCollectTimes(StringUtil.trimAll(outObj.getCollecttimes()));
		  		
				// 取引先CD
				sedA007VO2.setPartners_cd(StringUtil.trimAll(outObj.getPartnersCd()));
				
				// 呼称（前・後） 区分CD
				sedA007VO2.setCorporatedesignationba_cls(StringUtil.trimAll(outObj.getCorporatedesignationbaCls()));
				
				// 呼称（前・後） 区分
				sedA007VO2.setCorporatedesignationba(StringUtil.trimAll(outObj.getCorporatedesignationba()));
				
				// 法人呼称CD
				sedA007VO2.setCorporatedesignation_cls(StringUtil.trimAll(outObj.getCorporatedesignationCls()));
				
				// 法人呼称
				sedA007VO2.setCorporatedesignation(StringUtil.trimAll(outObj.getCorporatedesignation()));
				
				// 法人名
				String applicantKanjiNm = StringUtil.trimAll(outObj.getApplicantKanjiNM());
				if (applicantKanjiNm != null && !"".equals(applicantKanjiNm)) {
					applicantKanjiNm = CommonNayose.deleteCorp(applicantKanjiNm, UtlElementConverterForNayose.allCorpName);
				}
				sedA007VO2.setApplicantKanji_nm(StringUtil.trimAll(applicantKanjiNm));
				
				// 法人名（フリガナ）
				sedA007VO2.setApplicantKana_nm(StringUtil.trimAll(outObj.getApplicantKanaNM()));
				
				// 代表電話番号
				sedA007VO2.setPhone_no(StringUtil.trimAll(outObj.getPhoneNo()));
				
				// 郵便番号
				sedA007VO2.setPostal_cd(NumberUtil.editPostNo(StringUtil.trimAll(outObj.getPostalCd())));
				
				// 住所
				sedA007VO2.setMunicipality_kanji_nm(StringUtil.trimAll(outObj.getMunicipalityKanjiNm()));
				
				// 以下住所
				sedA007VO2.setAddressKanjiDetail_nm(StringUtil.trimAll(outObj.getAddresskanjidetailNm()));
				//住所
				sedA007VO2.setAddressKanji_nm(StringUtil.trimAll(sedA007VO2.getMunicipality_kanji_nm())+StringUtil.trimAll(sedA007VO2.getAddressKanjiDetail_nm()));
				
				// 住所（フリガナ）
				sedA007VO2.setMunicipality_kana_nm(StringUtil.trimAll(outObj.getMunicipalityKanaNm()));
				
				// 以下住所（フリガナ）
				sedA007VO2.setAddressKanaDetail_nm(StringUtil.trimAll(outObj.getAddresskanadetailNm()));
				
				//住所（フリガナ）
				sedA007VO2.setAddressKana_nm(StringUtil.trimAll(sedA007VO2.getMunicipality_kana_nm())+StringUtil.trimAll(sedA007VO2.getAddressKanaDetail_nm()));
				
				// ITO取引先コード
				sedA007VO2.setApplicant_no(StringUtil.trimAll(outObj.getApplicantNo()));
				
				// 市区コード
				sedA007VO2.setShikucd(StringUtil.trimAll(outObj.getMunicipalityCd()));
				//Mod By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする Start
				List<CropListVO> corpList= secondService.getCropList(aplSearchIn.getStoreCD());
		        if(UtlElementConverterForNayose.checkCorpNm(corpList,outObj.getApplicantKanjiNM())) {
		        	item.add(sedA007VO2);
		        }
				//Mod By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする End
			}
		}
		} catch (Exception e) {
			e.printStackTrace();
			logger.debug("Webサービス異常 >> "+e);
			return null;
		}
		logger.debug("受信データ処理　end <<<<<<");
		return item;
	}

}