package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.util.CommonNayose;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.EnvPropertyUtil;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.util.PcToAcosUtility;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.base.util.UtlElementConverterForNayose;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A006Service;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.valueobject.A007VO;
import jp.co.gesc.second.valueobject.CropListVO;
import jp.co.gesc.second.valueobject.SecondVO;
import jp.co.gesc.second.web.form.A027_03Form;
//import jp.gecapital.www.schema.ei.EIWSException.EIWSExceptionType;
//import jp.gecapital.www.schema.ei.EIWSException.EIWSExceptionsType;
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

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.springframework.beans.support.PagedListHolder;

import com.ibm.ws.webservices.engine.client.Stub;

/**
* 
* File Name: A027_03Action.java (審査申込/電話申込(企業情報入力)申込履歴引用ACTION)
* 
* Created: 2012/9/25 Original Author: Jiangmq(DHC)
* 
* Classification: GE Confidential
* 
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/9/25		Jiangmq		新規作成
*	2.0		2014/4/21		SunJiaYang	GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする
*	3.0		2015/08/10		ShanYi		WebService 
**/

public class A027_03Action extends BaseAction {

	public ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {

		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);
		
		A006Service a006Service = (A006Service)getService("A006_SERVICE", request);
		
		A027_03Form acctForm = (A027_03Form) form;
		
		//現在利用しているセッションID
		String sessionId = request.getSession().getId();
		
		if ("SELINI".equals(acctForm.getMode()) || "SEL".equals(acctForm.getMode())) {
			SecondVO secondvo = new SecondVO();	
			SecondService secondService = (SecondService)getService("SECOND_SERVICE", request);
			EnvPropertyUtil env = EnvPropertyUtil.getInstance();
			
			int tableFlag;							
			
			//テーブル名前のリスト
			List tableNameList = new ArrayList();
			List<A007VO> item = new ArrayList<A007VO>();
			tableNameList.add(SystemConstant.TB_WEBMAOWUSHIKOMITAIYAOU);
			
			tableFlag = secondService.IsDBEnale(tableNameList);
			
			//テーブル利用不可能能の場合
			if (tableFlag == 0){
				return mapping.findForward("dbUnable");
			}
			
			A007VO sedA007VO = acctForm.getSedA007VO();
			 
			sedA007VO.setAnkSessionId(sessionId);
			
			// ｽﾄｱｺｰﾄﾞ
			String storeCd = (String) request.getSession().getAttribute("StoreCode");
			
			//clear maxRows
			if ("SELINI".equals(acctForm.getMode())) {
				acctForm.setMaxRows(String.valueOf(env.getPropertyInt("DEFAULT_PAGE_MAX_ROW")));
			}
			
			// 案件担当者名(お客様名)
			String search_hojin = "";
			if ("SELINI".equals(acctForm.getMode())) {
				search_hojin = request.getAttribute("search_hojin")!=null?
						(String)request.getAttribute("search_hojin"):request.getParameter("search_hojin");
				search_hojin = java.net.URLDecoder.decode(search_hojin, "utf-8");
				acctForm.setSearch_hojin(search_hojin);
			} else {
				search_hojin = acctForm.getSearch_hojin();
			}

			
			//電話番号 Tel_No
			String search_denwa1 = "";
			String search_denwa2 = "";
			String search_denwa3 = "";
			
			if ("SELINI".equals(acctForm.getMode())) {
				search_denwa1 = request.getAttribute("search_denwa1")!=null?
						(String)request.getAttribute("search_denwa1"):request.getParameter("search_denwa1");
				search_denwa2 = request.getAttribute("search_denwa2")!=null?
						(String)request.getAttribute("search_denwa2"):request.getParameter("search_denwa2");
				search_denwa3 = request.getAttribute("search_denwa2")!=null?
						(String)request.getAttribute("search_denwa3"):request.getParameter("search_denwa3");
				acctForm.setSearch_denwa1(search_denwa1);
				acctForm.setSearch_denwa2(search_denwa2);
				acctForm.setSearch_denwa3(search_denwa3);
			} else {
				search_denwa1 = acctForm.getSearch_denwa1();
				search_denwa2 = acctForm.getSearch_denwa2();
				search_denwa3 = acctForm.getSearch_denwa3();
			}
			
			try {
				
				logger.debug("送信データの作成	start <<<<<<");
				WebserviceManager webserviceManager = (WebserviceManager)getService("WebserviceManager_Service", request);
//				ESBAplService service = new ESBAplServiceLocator();
//				ESBAplPortType port = service.getESBAplService();
				
				AplSearchInType aplSearchIn = new AplSearchInType();
				// ｽﾄｱｺｰﾄﾞ store_cd
				aplSearchIn.setStoreCD(PcToAcosUtility.pcToAcos((String) request.getSession().getAttribute("StoreCode")));
				
				// 申込者名 Contact_Name
				aplSearchIn.setApplicantkanaNm(PcToAcosUtility.pcToAcos(search_hojin));
				
				// 電話番号 Tel_No
				aplSearchIn.setPhoneNo(PcToAcosUtility.pcToAcos(search_denwa1 + search_denwa2 + search_denwa3));
				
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
				
				
				logger.debug("受信データ処理　start <<<<<<");
				
				// ESB接続情報をセットする。
//		        Stub stub = (Stub)service.getESBAplService();
//		        // ユーザ
//		        stub.setUsername(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ESB_WEBSERVICE_USER));
//		        // パスワード
//		        stub.setPassword(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ESB_WEBSERVICE_PWD));
//		        port = (ESBAplPortType)stub;
				
				// Webサービスを呼び出し、申込検索を行う
//				AplSearchOutDetail outDetail = port.aplSearch(aplSearchIn);
				AplSearchOutDetail outDetail=null;
				boolean flag = webserviceManager.aplSearch(aplSearchIn);//TODO
				if (flag) {
					outDetail=(AplSearchOutDetail) webserviceManager.getResult();
				}else{
					List<EIWSExceptionType> arrEIWSExceptionType=new ArrayList<EIWSExceptionType>();
					EIWSExceptionType objException =null;
					for (int i = 0; i < arrEIWSExceptionType.size(); i++) {
						objException = arrEIWSExceptionType.get(i);
						// WebServiceから異常IDを取得する。
						String wsExceptionID = objException.getID();
						
						// 業務異常が発生する場合
						if ("CDB-050-0010".equals(wsExceptionID) || "CDB-050-0020".equals(wsExceptionID) || "CDB-050-0030".equals(wsExceptionID) || "CDB-050-0040".equals(wsExceptionID)) {
							logger.debug("Webサービス異常 >>" + wsExceptionID + " >> "+objException.getMessage());
							
						// システムエラー発生する場合						
						} else {
							logger.debug("Webサービス異常 >>" + wsExceptionID + " >> "+objException.getMessage());
							// WEBサービス異常画面に遷移する。
							break;						
						}
					}
				}
				this.logger.debug("outDetail >＞　"+outDetail);
				//実行結果はヌル以外
				if (outDetail != null && outDetail.getDetailsNumber() > 0) {
//					AplSearchOutType[] outType = outDetail.getAplSearchOutList();
					List<AplSearchOutType> outType = outDetail.getAplSearchOutList();
//					for (int i = 0; i < outType.length; i++) {
					for (int i = 0; i < outType.size(); i++) {
//						AplSearchOutType outObj = outType[i];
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
						
//						 申込者名 ApplicantKana_NM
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
						
//						//申込金額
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
		        
				logger.debug("受信データ処理　end <<<<<<");

			  	if (item == null || item.size() < 1 ) {
			  		a006Service.setMessage(MessageConstant.ERR074);
			  		item = new ArrayList<A007VO>();
			  	} else if (outDetail.getDetailsNumber() > 100) {
			  		a006Service.setMessage(MessageConstant.ERR066);
			  	}
				
				} catch (Exception e) {
//					if (e instanceof EIWSExceptionsType) {
//						EIWSExceptionType[] arrEIWSExceptionType = ((EIWSExceptionsType)e).getEIWSException();
//						for (int i = 0; i < arrEIWSExceptionType.length; i++) {
//							EIWSExceptionType objException = arrEIWSExceptionType[i];
//							// WebServiceから異常IDを取得する。
//							String wsExceptionID = objException.getID();
//							
//							// 業務異常が発生する場合
//							if ("CDB-050-0010".equals(wsExceptionID) || "CDB-050-0020".equals(wsExceptionID) || "CDB-050-0030".equals(wsExceptionID) || "CDB-050-0040".equals(wsExceptionID)) {
//								logger.debug("Webサービス異常 >>" + wsExceptionID + " >> "+objException.getMessage());
//								
//							// システムエラー発生する場合						
//							} else {
//								logger.debug("Webサービス異常 >>" + wsExceptionID + " >> "+objException.getMessage());
//								// WEBサービス異常画面に遷移する。
//								break;						
//							}
//						}				
//					} else {
						e.printStackTrace();
						logger.debug("Webサービス異常 >> "+e);
						return mapping.findForward("dbUnable");
//					}
				}
				
				acctForm.setMosikomiList(item);
				
				PagedListHolder itemList = new PagedListHolder(item);
				
				//画面一覧対象の設定
				
				acctForm.setPageList(itemList);
				
				acctForm.setPageSize(acctForm.getMaxRows());
				acctForm.setMinPageNum("1");
				acctForm.setPageCountNum("1");
				if("0".equals(acctForm.getMaxRows()) || acctForm.getMaxRows() == null){
					if(item.size()%env.getPropertyInt("DEFAULT_PAGE_MAX_ROW")==0){
						acctForm.setMaxPageCount(String.valueOf(item.size()/env.getPropertyInt("DEFAULT_PAGE_MAX_ROW")));
					}else{
						acctForm.setMaxPageCount(String.valueOf(item.size()/env.getPropertyInt("DEFAULT_PAGE_MAX_ROW")+1));
					}
				}else{
					if(item.size()%Integer.valueOf(acctForm.getMaxRows())==0){
						acctForm.setMaxPageCount(String.valueOf(item.size()/Integer.valueOf(acctForm.getMaxRows())));
					}else{
						acctForm.setMaxPageCount(String.valueOf(item.size()/Integer.valueOf(acctForm.getMaxRows())+1));
					}
				}
				if (Integer.valueOf(acctForm.getPagesCount()) <=5) {
					acctForm.setMaxPageNum(String.valueOf(Integer.valueOf(acctForm.getPagesCount()) + 1));
				} else {
					acctForm.setMaxPageNum("6");
				}
				
				logService.updateLog("A027_03", "申込履歴引用", "検索", request);
		} else if ("NUM".equals(acctForm.getMode())||"NEX".equals(acctForm.getMode())||"PRE".equals(acctForm.getMode())) {
			acctForm.setPageCountNum(request.getParameter("pageCountNum"));
		}
		
		return mapping.findForward("success");
	}
}