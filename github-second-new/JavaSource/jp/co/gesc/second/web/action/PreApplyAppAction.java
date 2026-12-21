package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.SystemInfoService;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.valueobject.CommonMasterVO;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A002Service;
import jp.co.gesc.second.service.A027Service;
import jp.co.gesc.second.service.A029Service;
import jp.co.gesc.second.valueobject.A002VO;
import jp.co.gesc.second.valueobject.A026VO01;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.A027VO03;
import jp.co.gesc.second.valueobject.A029VO01;
import jp.co.gesc.second.valueobject.EOTGridKeiyakuListVO;
import jp.co.gesc.second.valueobject.GupContractVO;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

public class PreApplyAppAction extends BaseAction {
	
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		String kykNos = request.getParameter("ankkeinos");
		String mode = request.getParameter("mode");
		String gupFlg = request.getParameter("gupFlg");
		String userId = (String) request.getSession().getAttribute("userId");
		String numgetgaks = request.getParameter("numgetgaks");
		String numkeicnts = request.getParameter("numkeicnts");
		int soGak = 0;
		// 契約回数
		String numkeicnt;
		// 月額リース料
		String numgetgak;
		String storeCode;
		
		A002Service sedA002Service = (A002Service)getService("A002_SERVICE", request);
		A029Service a029Service = (A029Service)getService("A029_SERVICE", request);
		A027Service a027Service = (A027Service)getService("A027_SERVICE", request);
		SystemInfoService systemInfoService = (SystemInfoService)getService("SYS_INFO_SERVICE", request);
		String SanyoAgent = (String)request.getSession().getAttribute("SanyoAgent");
		
		if ("close".equals(mode) && StringUtil.isNotBlank(userId) && "0".equals(gupFlg)) {
			A002VO a002vo = new A002VO();
			a002vo.setAnkUserId(userId);
			a002vo.setAnkUserGupFlg(gupFlg);
			sedA002Service.updateGupFlg(a002vo);
		} else if ("allapply".equals(mode)) {
			
			List<EOTGridKeiyakuListVO> applyList = new ArrayList<EOTGridKeiyakuListVO>();
			List<EOTGridKeiyakuListVO> eotGridList = (List<EOTGridKeiyakuListVO>) request.getSession().getAttribute("GUPData");

		    List<CommonMasterVO> mailList = systemInfoService.getCommonInfoFromCommonMaster("GUP_ALERT_MAIL_ADDRESS");
		    String mailTo = "";
		    if (mailList != null && mailList.size() > 0) {
		    	mailTo = mailList.get(0).getParamenter1();
		    } 
			
			String[] kykNosArry = kykNos.split(",");
			String[] numgetgaksArry = numgetgaks.split(",");
			String[] numkeicntsArry = numkeicnts.split(",");
			
			for (int index = 0; index < kykNosArry.length; index ++) {
				for (EOTGridKeiyakuListVO eotVO : eotGridList) {
					if (kykNosArry[index].equals(eotVO.getItoAnkkeino())) {
						//get company info via CSM web service
						A027VO01 accVO = new A027VO01();
						accVO.setAcc_cd(eotVO.getAnkkokno());
						accVO = a027Service.getDataFromWebService(accVO);

						if ("0".equals(accVO.getErrFlag())) {
							//exist in CSM
							if (!StringUtil.isBlank(accVO.getKeiNam())) {
								eotVO.setKeinam(accVO.getKeiNam());
								eotVO.setKeinamn(accVO.getKeiNam_N());
								eotVO.setSyozaitiisitana(StringUtil.nullToBlank(accVO.getKeiJuSho_N2()));
								eotVO.setKeitelno1(accVO.getTorihikisakiTelNo());
								eotVO.setHikokbn(accVO.getHiKoKbn());
								eotVO.setHokozgkbn(accVO.getHoKoZgKbn());
								eotVO.setZipno(accVO.getZipNo());
								eotVO.setShikucd(accVO.getShikucd());
								eotVO.setStrTanCd(accVO.getBillingDeptName());
								eotVO.setKeiJuSho_N1(accVO.getKeiJuSho_N1());
								
								eotVO.setKeiJuSho(StringUtil.nullToBlank(accVO.getKeiJuSho()));
								eotVO.setKeiJuSho1(StringUtil.nullToBlank(accVO.getKeiJuSho1()));
								eotVO.setKeiJuSho2(StringUtil.nullToBlank(accVO.getKeiJuSho2()));
								eotVO.setKeiJuSho3(StringUtil.nullToBlank(accVO.getKeiJuSho3()));
							//not exist in CSM
							} else {
								eotVO.setCsmErrFlag("91");
							}

						} else {
							eotVO.setCsmErrFlag(accVO.getErrFlag());
						}
						//set values from input
						eotVO.setNumgetgak(numgetgaksArry[index]);
						eotVO.setNumkeicnt(numkeicntsArry[index]);
						applyList.add(eotVO);
						break;
					}
				}
			}
			
			for (EOTGridKeiyakuListVO eotVO : applyList) {
				GupContractVO gupContractVO = new GupContractVO();
				gupContractVO.setContractCd(eotVO.getItoAnkkeino());
				gupContractVO.setAnkUserID(userId);
				//メールの内容を設定
			    Map map = new HashMap();
			    map.put("storeCode", eotVO.getStorecd());
			    map.put("knjkeinam", eotVO.getKnjkeinam());
			    map.put("itoAnkkeino", eotVO.getItoAnkkeino());
			    map.put("numgetgak", eotVO.getNumgetgak());
			    map.put("numkeicnt", eotVO.getNumkeicnt());
			    map.put("userId", userId);

				try {
					List<GupContractVO> gupList = a029Service.getGupContratStatusList(gupContractVO);
					
					if (gupList == null || gupList.size() == 0) {
						gupContractVO.setStatus("0");
						a029Service.insertGupContractStatus(gupContractVO);
					} else {
						continue;
					}
					
					//handle CSM exception
					if ("91".equals(eotVO.getCsmErrFlag())) {
						map.put("error", "この契約者はＣＳＭに存在していません");
						throw new CSMDataNotExistException("GUP一括審査申込の時、エラー発生しました。契約番号：" + eotVO.getItoAnkkeino());
					} else if ("1".equals(eotVO.getCsmErrFlag()) || "9".equals(eotVO.getCsmErrFlag())) { 
						map.put("error", "ＣＳＭＷｅｂサービスエラーが発生しました");
						throw new CSMWebServiceException("GUP一括審査申込の時、エラー発生しました。契約番号：" + eotVO.getItoAnkkeino());
					}

					
					A027VO01 a027vo01 = new A027VO01();
					A026VO01 a026vo01 = new A026VO01();
					
					storeCode = StringUtil.nullToBlank((String)request.getSession().getAttribute("StoreCode"));
					a026vo01.setStoreCode(storeCode);
					a026vo01.setStoreName(StringUtil.nullToBlank((String)request.getSession().getAttribute("StoreName")));
					// 社内の場合
					if("1".equals(SanyoAgent)){
						a027vo01.setAnkCreatorCd("");
					} else {
						a027vo01.setAnkCreatorCd((String)request.getSession().getAttribute("userId"));
					}
					
					a027vo01.setAnkAutoFaxFlg("");
					a027vo01.setAcc_cd(StringUtil.nullToBlank(eotVO.getAnkkokno()));
					a027vo01.setApplicantNo("");
					a027vo01.setSumCd(StringUtil.nullToBlank(eotVO.getAnkhonsyacd()));
					a027vo01.setGaibutantouCd("");
					a027vo01.setStrTanCd(StringUtil.nullToBlank(eotVO.getStrTanCd()));
					a027vo01.setKeiJuSho(a027Service.getKeiJuShoByObject(eotVO));
					a027vo01.setSteTanNm("");
					a027vo01.setDaiNam("");
					a027vo01.setDaiNam_N("");
					a027vo01.setTypeSelect("1");
					a027vo01.setStateSelect("4");
					a027vo01.setKeiNam(StringUtil.nullToBlank(eotVO.getKeinam()));
					a027vo01.setKeiNam_N(StringUtil.nullToBlank(eotVO.getKeinamn()));
					a027vo01.setSyoZaiTiiSitaNa(StringUtil.nullToBlank(eotVO.getSyozaitiisitana()));
					a027vo01.setKeiJuSho1(StringUtil.nullToBlank(eotVO.getKeiJuSho1()));
					a027vo01.setKeiJuSho2(StringUtil.nullToBlank(eotVO.getKeiJuSho2()));
					a027vo01.setKeiJuSho3(StringUtil.nullToBlank(eotVO.getKeiJuSho3()));
					a027vo01.setKeiTelNo1(StringUtil.nullToBlank(eotVO.getKeitelno1()));
					a027vo01.setHiKoKbn(StringUtil.nullToBlank(eotVO.getHikokbn()));
					a027vo01.setHoKoZgKbn(StringUtil.nullToBlank(eotVO.getHokozgkbn()));
					a027vo01.setZipNo(StringUtil.nullToBlank(eotVO.getZipno()));
					a027vo01.setShikucd(StringUtil.nullToBlank(eotVO.getShikucd()));
					a027vo01.setKeiJuSho_N1(StringUtil.nullToBlank(eotVO.getKeiJuSho_N1()));

					List<A027VO03> bukkenList = new ArrayList<A027VO03>();
					A027VO03 a027vo03 = new A027VO03();
					a027vo03.setHinCd(StringUtil.nullToBlank(eotVO.getItoModelCd()));
					a027vo03.setHinNm(StringUtil.nullToBlank(eotVO.getPropertynm()));
					a027vo03.setHinNum("1");
					a027vo03.setMakerNm("");
					a027vo03.setKata("");
					a027vo03.setManufacturingNo("");
					a027vo03.setSechiKbn("1");
					a027vo03.setSechizipNo1("");
					a027vo03.setSechizipNo2("");
					a027vo03.setSechishikucd("");
					a027vo03.setSechiJuShoDetail("");
					bukkenList.add(a027vo03);
					a027vo01.setBukkenList(bukkenList);
					
					a027vo01.setKiKan(StringUtil.nullToBlank(eotVO.getNumkeicnt()));
					a027vo01.setKetTak(StringUtil.nullToBlank(eotVO.getNumgetgak()));
					a027vo01.setKnTak("0");
					a027vo01.setSoGak("");
					a027vo01.setNouDt("");
					a027vo01.setBusCmt("");
					
					// 社内の場合
					if("1".equals(SanyoAgent)){
						a026vo01.setUserId("");
						a026vo01.setStoreUserName("");
					} else {
						a026vo01.setUserId(userId);
						a026vo01.setStoreUserName((String) request.getSession().getAttribute("UserName"));
					}

					a026vo01.setKnjMouCmt("");
					a026vo01.setAnkUkehou(SystemConstant.ANKUKEHOU_WEB);
					a026vo01.setUkeYear("");
					a026vo01.setUkeMonth("");
					a026vo01.setUkeMinute("");
					a026vo01.setUkeHour("");
					a026vo01.setUkeDay("");
					a027vo01.setTdbcd("");
					a027vo01.setAnkwebmouniu("2");
					
					numkeicnt = StringUtil.nullToBlank(eotVO.getNumkeicnt());
					numgetgak = StringUtil.nullToBlank(eotVO.getNumgetgak());

					if (StringUtil.isNotBlank(numkeicnt) && StringUtil.isNotBlank(numgetgak)) {
						soGak = Integer.parseInt(numkeicnt) * Integer.parseInt(numgetgak);
						a027vo01.setSoGak(soGak);
					}
					
					A029VO01 a029vo01 = a029Service.insertRegistinfoA029(a027vo01, a026vo01);
					
					A027VO01 retVO = a029Service.getDataFromWebService(a027vo01, a026vo01, a029vo01);
					
					if ("1".equals(retVO.getErrFlag())) {
						map.put("error", "ＩＴＯＷｅｂサービスエラーが発生しました");
						throw new ITOWebServiceException("GUP一括審査申込の時、エラー発生しました。契約番号：" + eotVO.getItoAnkkeino());
					} else {
						gupContractVO.setStatus("1");
						a029Service.updateGupContractStatus(gupContractVO);
					}
			    //0:未送信/1:送信成功/2:ITOウェブサービス異常/3:CSMデータ不存在/4:CSMウェブサービス異常
				} catch (ITOWebServiceException e) {
					logger.error("GUPの場合、エラー発生：" + e.getMessage());
					gupContractVO.setStatus("2");
					gupContractVO.setNumgetgak(eotVO.getNumgetgak());
					gupContractVO.setNumkeicnt(eotVO.getNumkeicnt());
					a029Service.updateGupContractStatus(gupContractVO);
					if (StringUtil.isNotBlank(mailTo))
						sendMail(mailTo, MessageConstant.ML000004, map, "manryouITmail.ftl");
				} catch (CSMWebServiceException e) {
					logger.error("GUPの場合、エラー発生：" + e.getMessage());
					gupContractVO.setStatus("4");
					gupContractVO.setNumgetgak(eotVO.getNumgetgak());
					gupContractVO.setNumkeicnt(eotVO.getNumkeicnt());
					a029Service.updateGupContractStatus(gupContractVO);
					if (StringUtil.isNotBlank(mailTo))
						sendMail(mailTo, MessageConstant.ML000004, map, "manryouITmail.ftl");
				} catch (CSMDataNotExistException e) {
					logger.error("GUPの場合、エラー発生：" + e.getMessage());
					gupContractVO.setStatus("3");
					gupContractVO.setNumgetgak(eotVO.getNumgetgak());
					gupContractVO.setNumkeicnt(eotVO.getNumkeicnt());
					a029Service.updateGupContractStatus(gupContractVO);
					if (StringUtil.isNotBlank(mailTo))
						sendMail(mailTo, MessageConstant.ML000004, map, "manryouITmail.ftl");
				}
			}
		}
		return null;
	}

   class ITOWebServiceException extends Exception{
	    public ITOWebServiceException(String message) {
	        super(message);
	    }
   }
   class CSMWebServiceException extends Exception{
	    public CSMWebServiceException(String message) {
	        super(message);
	    }
   }
   class CSMDataNotExistException extends Exception{
	    public CSMDataNotExistException(String message) {
	        super(message);
	    }
   }
}
