package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.service.SystemInfoService;
import jp.co.gesc.base.util.CsvExecutorFactory;
import jp.co.gesc.base.util.DateControl;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.EnvPropertyUtil;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.util.PcToAcosUtility;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.base.util.UnicodeConverter;
import jp.co.gesc.base.valueobject.BaseCTSVO;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A007Service;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.valueobject.A007VO;
import jp.co.gesc.second.valueobject.SecondVO;
import jp.co.gesc.second.web.form.A007Form;
//import jp.gecapital.www.schema.ei.ito.apl.AplSearchInType;
//import jp.gecapital.www.schema.ei.ito.apl.AplSearchOutDetail;
//import jp.gecapital.www.schema.ei.ito.apl.AplSearchOutType;
//import jp.gecapital.www.wsdl.ei.ito.ESBAplService.ESBAplPortType;
//import jp.gecapital.www.wsdl.ei.ito.ESBAplService.ESBAplService;
//import jp.gecapital.www.wsdl.ei.ito.ESBAplService.ESBAplServiceLocator;
import jp.co.gesc.second.webservice.WebserviceManager;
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
* File Name: A007Action.java (申込内容一覧照会)
*　　　　 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:34:47 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.4 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15		WangJiaQiang		新規作成
*	2.0		2010/06/22		HUDONG				ITO対応（WEBサービス－実装UNT003）
*	3.0		2010/09/20		HUDONG				ITO対応（承認番号から和暦削除対応）
*	4.0		2012/11/19		WANGYUANSHEN		個人法人区分判定
*	5.0		2013/11/25		JIANGHAORAN			GU_OPTION
*	6.0     2014/06/13		SunJiaYang		    GEA3_SECOND No.27:申込コメント・納品予定日を追加します
*	7.0		2015/08/10		ShanYi				WebService
*	8.0		2016/09/12		YinDedong			FX注文書対応
**/

public class A007Action extends BaseAction {
	
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		A007Service sedA007Service = (A007Service)getService("A007_SERVICE", request);
		
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);		
		
		A007Form acctForm = (A007Form) form;
		
		// 現在利用しているセッションID
		String sessionId = request.getSession().getId();
	  	String ankRequestYmd = "";
	  	if ("MENU".equals(acctForm.getMode())) {
	  		return mapping.findForward("menu");
	  	}
	  	if ("SEL".equals(acctForm.getMode())) {
			SecondVO secondvo = new SecondVO();	
			SecondService secondService = (SecondService)getService("SECOND_SERVICE", request);
			EnvPropertyUtil env = EnvPropertyUtil.getInstance();
			/**テーブルフラグ変数
			 * tableFlag = 1	テーブル利用可能
			 * tableFlag = 0	テーブル利用不可能
			 */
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
			
			try {
				// 検索ボタンを押し
				
				A007VO sedA007VO = acctForm.getSedA007VO();
				sedA007VO.setAnkUserId(PcToAcosUtility.pcToAcos((String) request.getSession().getAttribute("userId")));
				
				
				String secondRKbn = (String)request.getSession().getAttribute("SecondRKbn");
				 
				sedA007VO.setAnkSessionId(sessionId);
				//Second利用を判断して、契約書出力可能フラグを設定する。
				if ("2".equals(secondRKbn)) {
					sedA007VO.setAnkContractOutput("0");
				} else if ("3".equals(secondRKbn) || SystemConstant.ANKSECONDRKBN_4.equals(secondRKbn)
						|| SystemConstant.ANKSECONDRKBN_5.equals(secondRKbn)
						|| SystemConstant.ANKSECONDRKBN_6.equals(secondRKbn)) {
					sedA007VO.setAnkContractOutput("1");
				}
				
				logger.debug("送信データの作成	start <<<<<<");
//				ESBAplService service = new ESBAplServiceLocator();
//				ESBAplPortType port = service.getESBAplService();
				
				WebserviceManager webserviceManager = (WebserviceManager)getService("WebserviceManager_Service", request);
				
				AplSearchInType aplSearchIn = new AplSearchInType();
				// ｽﾄｱｺｰﾄﾞ store_cd
				aplSearchIn.setStoreCD(PcToAcosUtility.pcToAcos((String) request.getSession().getAttribute("StoreCode")));
				
				// 整理番号 apl_no
				aplSearchIn.setAPLNO(PcToAcosUtility.pcToAcos(""));
				
				// 申込月 apl_moth_type
				aplSearchIn.setAPLMothType(PcToAcosUtility.pcToAcos(acctForm.getRequestMonth()));
				
				// 状態 apl_state
				aplSearchIn.setAPLState(PcToAcosUtility.pcToAcos(acctForm.getKnjStatus()));
//				 申込者名 apl_state
				aplSearchIn.setApplicantkanaNm(PcToAcosUtility.pcToAcos(sedA007VO.getAnkRequestNameKana()));
//				 案件担当者名 apl_state
				aplSearchIn.setAplContactNm(sedA007VO.getKnjStrTanTo());
				//動作区分 SMS001
				aplSearchIn.setActionType(PcToAcosUtility.pcToAcos("SMS001"));
				// 20160912 Add by YinDedong for FX注文書対応 Start
				// 注文書状況
				if(!"9".equals(acctForm.getFxOrderFileStatus())){
					aplSearchIn.setFxOrderFileStatus(PcToAcosUtility.pcToAcos(acctForm.getFxOrderFileStatus()));
				}
				// 20160912 Add by YinDedong for FX注文書対応 End
	            logger.debug("ｽﾄｱｺｰﾄﾞ >>>>>> "+aplSearchIn.getStoreCD());
	            logger.debug("整理番号 >>>>>> "+aplSearchIn.getAPLNO());
	            logger.debug("申込月 >>>>>> "+aplSearchIn.getAPLMothType());
	            logger.debug("状態 >>>>>> "+aplSearchIn.getAPLState());
	            logger.debug("申込者名 >>>>>> "+aplSearchIn.getApplicantkanaNm());
	            logger.debug("案件担当者名 >>>>>> "+aplSearchIn.getAplContactNm());
	            logger.debug("動作区分 >>>>>> "+aplSearchIn.getActionType());
	            logger.debug("注文書状況 >>>>>> "+aplSearchIn.getFxOrderFileStatus());
	            
				logger.debug("送信データの作成	end <<<<<<");
				
				
				logger.debug("受信データ処理　start <<<<<<");
				
//				// ESB接続情報をセットする。
//		        Stub stub = (Stub)service.getESBAplService();
//		        // ユーザ
//		        stub.setUsername(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ESB_WEBSERVICE_USER));
//		        // パスワード
//		        stub.setPassword(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ESB_WEBSERVICE_PWD));
//		        port = (ESBAplPortType)stub;
//				
//				// Webサービスを呼び出し、申込検索を行う
//		        AplSearchOutDetail outDetail = port.aplSearch(aplSearchIn);
				
				// Webサービスを呼び出し、申込検索を行う
				boolean flag=webserviceManager.aplSearch(aplSearchIn);//TODO
				AplSearchOutDetail outDetail=null;
				if(flag){
					outDetail=(AplSearchOutDetail) webserviceManager.getResult();
				}
				this.logger.debug("outDetail >＞　"+outDetail);
				// 実行結果はヌル以外
				if (outDetail != null && outDetail.getDetailsNumber() > 0) {
//					AplSearchOutType[] outType = outDetail.getAplSearchOutList();
					List<AplSearchOutType> outType = outDetail.getAplSearchOutList();
//					for (int i = 0; i < outType.length; i++) {
					for (int i = 0; i < outType.size(); i++) {
//						AplSearchOutType outObj = outType[i];
						AplSearchOutType outObj = outType.get(i);
						logger.debug("申込状態 = " + outObj.getAPLState());
						logger.debug("受付日 = " + outObj.getRCPTDT());
						logger.debug("申込者氏名カナ = " + outObj.getApplicantKanaNM());
						logger.debug("申込者氏名漢字 = " + outObj.getApplicantKanjiNM());
						logger.debug("代表電話番号 = " + outObj.getPhoneNo());
						logger.debug("郵便番号 = " + outObj.getPostalCd());
						logger.debug("住所 = " + outObj.getMunicipalityKanjiNm());
						logger.debug("以下住所 = " + outObj.getAddresskanjidetailNm());
						logger.debug("住所（フリガナ） = " + outObj.getMunicipalityKanaNm());
						logger.debug("以下住所（フリガナ） = " + outObj.getAddresskanadetailNm());
						logger.debug("物件名 = " + outObj.getPropertyNM());
						logger.debug("申込金額 = " + outObj.getAPLAMT());
						logger.debug("月額リース料 = " + outObj.getMonthAmtleaseAmt());
						logger.debug("様式名称（略称） = " + outObj.getStyleNM());
						logger.debug("先方担当者名 = " + outObj.getSTOREContactNM());
						logger.debug("勤務先名 = " + outObj.getWorkNM());
						logger.debug("WEB受付番号 = " + outObj.getWEBRCPTNO());
						logger.debug("申込整理番号 = " + outObj.getAPLNO());
						logger.debug("受付方法 = " + outObj.getRCPTMean());
						logger.debug("備考 = " + outObj.getNote());
						logger.debug("台数 = " + outObj.getPropertyNum());
						logger.debug("回収回数 = " + outObj.getCollecttimes());
						logger.debug("申込変更可否フラグ = " + outObj.getAplUpdateStatus());
						logger.debug("契約書作成可否フラグ = " + outObj.getKeiyakuFileFlag());
						logger.debug("他の物件台数 = " + outObj.getPropertyCount());
						logger.debug("個人法人区分 = " + outObj.getItoApplicantCls());
						//ADD BY SUNJIAYANG 2014/06/13 FOR GEA3_SECOND No.27:申込コメント・納品予定日を追加します START
						logger.debug("納品予定日 = " + outObj.getDeliveryscheduleDt());
						logger.debug("コメント = " + outObj.getSecondcomment ());
						//ADD BY SUNJIAYANG 2014/06/13 FOR GEA3_SECOND No.27:申込コメント・納品予定日を追加します END
						// 20160912 Add by YinDedong for FX注文書対応 Start
						logger.debug("FX注文書発行フラグ = " + outObj.getFxOrderFileFlag());
						logger.debug("注文書状況 = " + outObj.getFxOrderFileStatus());
						// 20160912 Add by YinDedong for FX注文書対応 End
						logger.debug("");
						
							
						A007VO sedA007VO2 = new A007VO();
						sedA007VO2.setAnkSessionId(sessionId);

						// ADD BY JIANGHAORAN 20131125 FOR GU_OPTION START
						// 取引先コード
						sedA007VO2.setPartners_cd(StringUtil.trimAll(outObj.getPartnersCd()));
						// ADD BY JIANGHAORAN 20131125 FOR GU_OPTION END

				  		// 申込状態
						if(StringUtil.trimAll(outObj.getAPLState()).equals("売上済")){
							sedA007VO2.setKnjStatus("契約済");
							
						}else if(StringUtil.trimAll(outObj.getAPLState()).equals("受付中")){
							sedA007VO2.setKnjStatus("審査中");
						}else{
							sedA007VO2.setKnjStatus(StringUtil.trimAll(outObj.getAPLState()));
						}
				  		// 受付日 (和暦変換)			  
				  		ankRequestYmd = DateUtil.chgSeirekiToWareki(Integer.parseInt(StringUtil.trimAll(outObj.getRCPTDT())));
			        	sedA007VO2.setAnkRequestYmd(ankRequestYmd.substring(0, 3) + "." + ankRequestYmd.substring(3, 5) + "." + ankRequestYmd.substring(5));					
						
						// 申込者氏名カナ
						sedA007VO2.setAnkRequestNameKana(StringUtil.trimAll(outObj.getApplicantKanaNM()));			  		
				  		
				  		// 申込者氏名漢字
				  		sedA007VO2.setKnjRequestName(StringUtil.trimAll(StringUtil.nullToBlank(UnicodeConverter.toEncodedString(outObj.getApplicantKanjiNM(),"MS932"))));
				  		
				  		//代表電話番号
						sedA007VO2.setPhone_no(StringUtil.trimAll(outObj.getPhoneNo()));
						
						// 郵便番号
						sedA007VO2.setPostal_cd(NumberUtil.editPostNo(StringUtil.trimAll(outObj.getPostalCd())));
						
						// 住所
						sedA007VO2.setMunicipality_kanji_nm(StringUtil.trimAll(outObj.getMunicipalityKanjiNm()));
						
						//以下住所
						sedA007VO2.setAddressKanjiDetail_nm(StringUtil.trimAll(StringUtil.nullToBlank(UnicodeConverter.toEncodedString(outObj.getAddresskanjidetailNm(),"MS932"))));
						//住所
						sedA007VO2.setAddressKanji_nm(StringUtil.trimAll(sedA007VO2.getMunicipality_kanji_nm())+StringUtil.trimAll(StringUtil.nullToBlank(UnicodeConverter.toEncodedString(outObj.getAddresskanjidetailNm(),"MS932"))));
						
						// 住所（フリガナ）
						sedA007VO2.setMunicipality_kana_nm(StringUtil.trimAll(outObj.getMunicipalityKanaNm()));
						
						// 以下住所（フリガナ）
						sedA007VO2.setAddressKanaDetail_nm(StringUtil.trimAll(outObj.getAddresskanadetailNm()));
						
						//住所（フリガナ）
						sedA007VO2.setAddressKana_nm(StringUtil.trimAll(sedA007VO2.getMunicipality_kana_nm())+StringUtil.trimAll(sedA007VO2.getAddressKanaDetail_nm()));
				  		
				  		// 物件名
				  		sedA007VO2.setKnjShoHin(StringUtil.trimAll(outObj.getPropertyNM()));
				  		
			        	// 申込金額
			        	sedA007VO2.setNumRequestKin(NumberUtil.formatNumber(StringUtil.trimAll(String.valueOf(outObj.getAPLAMT())),"###,###"));
			        	//月額リース料
				  		sedA007VO2.setMonthAmt(NumberUtil.formatNumber(StringUtil.trimAll(String.valueOf(outObj.getMonthAmtleaseAmt())),"###,###"));

				  		// 様式名称（略称）
				  		sedA007VO2.setKnjSeido(StringUtil.trimAll(outObj.getStyleNM()));
				  		
						//金額/支払総額
						if("リース".equals(sedA007VO2.getKnjSeido())){
							sedA007VO2.setMoneyAmt(sedA007VO2.getMonthAmt());
						}else{
							sedA007VO2.setMoneyAmt(sedA007VO2.getNumRequestKin());
						}
						
				  		// 先方担当者名
				  		sedA007VO2.setKnjStrTanTo(StringUtil.trimAll(StringUtil.nullToBlank(UnicodeConverter.toEncodedString(outObj.getSTOREContactNM(),"MS932"))));
				  		
				  		// 勤務先名
				  		sedA007VO2.setKnjKinmuName(StringUtil.trimAll(outObj.getWorkNM()));

				  		// WEB受付番号
				  		sedA007VO2.setWebMouNo(StringUtil.trimAll(outObj.getWEBRCPTNO()));
				  		
				  		// 申込整理番号
				  		sedA007VO2.setSeiRiNo(StringUtil.trimAll(outObj.getAPLNO()));			  		
				  		
				  		// 受付方法
				  		sedA007VO2.setAnkUkehou(StringUtil.trimAll(outObj.getRCPTMean()));
				  		
				  		// 備考
				  		sedA007VO2.setOrgKnjBiko(StringUtil.trimAll(outObj.getNote()));
				  		
				  		// 台数
				  		sedA007VO2.setPropertyNum(StringUtil.trimAll(outObj.getPropertyNum()));
				  		
				  		//他の物件台数
				  		long property_count = (outObj.getPropertyCount() - 1) < 0 ? 0 : (outObj.getPropertyCount() - 1);
				  		sedA007VO2.setPropertyNumNew(String.valueOf(property_count));
				  		
				  		// 回収回数
				  		sedA007VO2.setCollectTimes(StringUtil.trimAll(outObj.getCollecttimes()));				  		
				  		//契約書作成可否
				  		sedA007VO2.setAnkContractOutputflg(outObj.getKeiyakuFileFlag());
				  		//申込変更可否
				  		sedA007VO2.setAnkUpdateflg(outObj.getAplUpdateStatus());
				  		
				  		// MOD BY WANGYUANSHEN BY 20121119 FOR 個人法人区分判定ロジック START
				  		// 個人法人区分
				  		sedA007VO2.setIndividualCorporationflg(outObj.getItoApplicantCls());
				  		// MOD BY WANGYUANSHEN BY 20121119 FOR 個人法人区分判定ロジック END
				  		
				  		// 「申込状態」はヌル以外
				  		if(!"".equals(sedA007VO2.getKnjStatus())&&sedA007VO2.getKnjStatus()!=null){
				  			// MOD BY SUNJIAYANG FOR 契約書待ち→契約確認済の変更 2014/01/22 START
					  		// 「申込状態」は”契約確認済”、”契約済”
					  		if(sedA007VO2.getKnjStatus().equals("契約確認済")||
						  	// MOD BY SUNJIAYANG FOR 契約書待ち→契約確認済の変更 2014/01/22 END
					  				sedA007VO2.getKnjStatus().equals("契約済")){
					  		// MOD BY HUDONG BY 20100920 FOR ITO対応（承認番号から和暦削除対応）START
					  		String strAnkTyumonNo = sedA007VO2.getSeiRiNo();
					  		// MOD BY HUDONG BY 20100920 FOR ITO対応（承認番号から和暦削除対応）END
					  		// 検索用注文予定番号
					  		sedA007VO2.setAnkTyumonNo(strAnkTyumonNo);

					  		// 「申込状態」は”条件付可決”、”事前可決”、”契約確認中”
					  		}else if(sedA007VO2.getKnjStatus().equals("条件付可決") ||
					  				sedA007VO2.getKnjStatus().equals("事前可決")||
					  				sedA007VO2.getKnjStatus().equals("契約確認中")){
						  		// MOD BY HUDONG BY 20100920 FOR ITO対応（承認番号から和暦削除対応）START
					  			String strAnkTyumonNo = sedA007VO2.getSeiRiNo()+" (仮)".trim();
						  		// MOD BY HUDONG BY 20100920 FOR ITO対応（承認番号から和暦削除対応）END
					  			sedA007VO2.setAnkTyumonNo(strAnkTyumonNo);
					  		}else{
					  			sedA007VO2.setAnkTyumonNo("");
					  		}
				  		}
				  		
						//　ADD BY SUNJIAYANG 2014/06/13 FOR GEA3_SECOND No.27:申込コメント・納品予定日を追加します START
				  		//　納品予定日
				  		if(outObj.getDeliveryscheduleDt() !=null && !"".equals(outObj.getDeliveryscheduleDt())){
					  		String ankNoudtYmd = DateUtil.chgSeirekiToWareki(Integer.parseInt(StringUtil.trimAll(outObj.getDeliveryscheduleDt())));
				        	sedA007VO2.setNouDt(ankNoudtYmd.substring(0, 3) + "." + ankNoudtYmd.substring(3, 5) + "." + ankNoudtYmd.substring(5));
				  		}
				  		//　コメント
						if(outObj.getSecondcomment()!=null && !"".equals(outObj.getSecondcomment())){
							sedA007VO2.setBusCmt(outObj.getSecondcomment());
						}
						//　ADD BY SUNJIAYANG 2014/06/13 FOR GEA3_SECOND No.27:申込コメント・納品予定日を追加します END
						// 20160912 Add by YinDedong for FX注文書対応 Start
						if (outObj.getFxOrderFileFlag() != null
								&& !"".equals(outObj.getFxOrderFileFlag())) {
							sedA007VO2.setFxOrderFileFlag(outObj
									.getFxOrderFileFlag());
						}
						if (outObj.getFxOrderFileStatus() != null
								&& !"".equals(outObj.getFxOrderFileStatus())) {
							sedA007VO2.setFxOrderFileStatus(outObj
									.getFxOrderFileStatus());
						}
						// 20160912 Add by YinDedong for FX注文書対応 End
						
				  		item.add(sedA007VO2);			  		
					}
				}

				logger.debug("受信データ処理　end <<<<<<");
			  	if (item == null || item.size() < 1 ) {
			  		
			  		sedA007Service.setMessage(MessageConstant.ERR073);
			  		
			  	} else if (outDetail.getDetailsNumber() > 100) {
			  		sedA007Service.setMessage(MessageConstant.ERR066);
			  	}

				} catch (Exception e) {				
					e.printStackTrace();
					logger.debug("Webサービス異常 >> "+e);
					return mapping.findForward("dbUnable");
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
				
				String userId = (String) request.getSession().getAttribute("userId");
				
				// 該当データが存在、かつ下記の特定ユーザーのみ、ＣＳＶファイルのダウンロード出力を可能にする
				if("1".equals((String) request.getSession().getAttribute("isSpecialUser"))){
		        	acctForm.setCsvFlag("1");
				}
				

			logService.updateLog("A007", "申込内容一覧照会", "検索", request);

		} else if ("DWN".equals(acctForm.getMode())) {
			// CSVファイル出力ボタンを押し
			
			List item = new ArrayList();
			
			item = acctForm.getMosikomiList();
			
			A007VO sedA007VO = acctForm.getSedA007VO();

			// ユーザー名称
			String StoreName = (String) request.getSession().getAttribute("StoreName");
			
			// ユーザー名称 + "様"
			//StoreName = StoreName + MessagePropertyUtil.getInstance().getPropertyString(MessageConstant.ERR011);
			StoreName = StoreName + "様";				//	      DHC    chenxf  mod    2009.06.16
			
			Map<Integer, String> para = new HashMap<Integer, String>();
			
			// 今時の処理 　
			String nowDate = DateUtil.getDateString(String.valueOf(DateUtil.getNowDate()), "yyyy/MM/dd HH:mm:ss");
			
			nowDate = nowDate.replace("/", ".");
			
			// 2019/03 MOD by ShanYi for 年号変更 Start
//			nowDate = DateUtil.chgSeirekiToWareki2(nowDate.substring(0, 4)+"0101").substring(0,3) + nowDate.substring(4);
			String nowDate_ymd = nowDate.substring(0, 10).replace(".", "");
			nowDate = DateUtil.chgSeirekiToWareki2(nowDate_ymd).substring(0,3) + nowDate.substring(4);
			// 2019/03 MOD by ShanYi for 年号変更 End
			
			para.put(0, nowDate);
			
			para.put(1, sedA007VO.getAnkRequestNameKana());
			
			para.put(2, sedA007VO.getKnjStrTanTo());
			
			
			String knjStatus = acctForm.getKnjStatus();
			
			A007VO a007VO = new A007VO();
			
			a007VO.setKnjStatus(knjStatus);
			
			String knjStatusName = sedA007Service.getKnjStatusName(a007VO); 
			
			para.put(3, knjStatusName);
			
			String requestMonth = acctForm.getRequestMonth();
			
			if ("0".equals(requestMonth)) {
				
				requestMonth = "すべて";
				
			} else if ("1".equals(requestMonth)) {
				
				requestMonth = "当月分";
				
			} else if ("2".equals(requestMonth)) {
				
				requestMonth = "前月以前分";
				
			} else {
				
				requestMonth = "";
				
			}
			
			para.put(4, requestMonth);
			
			// 申込内容一覧照会
			StoreName = " "+"("+StoreName+")";
			
			//StoreName = MessagePropertyUtil.getInstance().getPropertyString(MessageConstant.ERR028) + StoreName;
			StoreName = SystemConstant.APPNAME_A007 + StoreName;    	//	      DHC    chenxf  mode    2009.06.16
			
			CsvExecutorFactory.createCsvWriter(0).executeCSV("A007", item, response,StoreName,para,"mousikomi");
			
			logService.updateLog("A007", "申込内容一覧照会", "CSVファイル出力", request);
			
			return mapping.findForward("");
			
		}
		
		// Selecttextの処理
		this.selectFormat(acctForm, request);
		
		if (request.getSession().getAttribute("loginFrom") == null || "".equals(request.getSession().getAttribute("loginFrom"))) {
			
			// ログインから
			request.getSession().setAttribute("loginFrom", "0");
			
		}
		
		return mapping.findForward("success");
		
	}
	
	private void selectFormat(A007Form acctForm, HttpServletRequest request) {
		
		BaseCTSVO[] baseCTSVO = ((SystemInfoService)getService("SYS_INFO_SERVICE", request)).getALLElements("C04");
		
		BaseCTSVO[] baseCTSVO2 = new  BaseCTSVO[baseCTSVO.length - 1];
		
		for (int i = 0; i < baseCTSVO2.length; i++) {
				
			baseCTSVO2[i] = baseCTSVO[i + 1];

		}
		
		acctForm.setKnjStatusCollectionSelect(baseCTSVO2);
		
		baseCTSVO = ((SystemInfoService)getService("SYS_INFO_SERVICE", request)).getALLElements("C05");
		
		BaseCTSVO[] baseCTSVO3 = new  BaseCTSVO[baseCTSVO.length - 1];
		
		for (int i = 0; i < baseCTSVO3.length; i++) {

			baseCTSVO3[i] = baseCTSVO[i + 1];

		}
		
		acctForm.setRequestMonthCollectionSelect(baseCTSVO3);
		
		// 20160908 Add by YinDedong for FX注文書対応 Start
		baseCTSVO = ((SystemInfoService)getService("SYS_INFO_SERVICE", request)).getALLElements("C14");
		
//		BaseCTSVO[] baseCTSVO4 = new  BaseCTSVO[baseCTSVO.length - 2];
		BaseCTSVO[] baseCTSVO4 = new  BaseCTSVO[baseCTSVO.length - 1];
		
		for (int i = 0; i < baseCTSVO4.length; i++) {
//
//			if (i < 1) {
				baseCTSVO4[i] = baseCTSVO[i + 1];
//			} else {
//				baseCTSVO4[i] = baseCTSVO[i + 2];
//			}
//
		}
		
		acctForm.setAnkStatusCollectionSelect(baseCTSVO4);
		// 20160908 Add by YinDedong for FX注文書対応 End
		
	}
	
}
