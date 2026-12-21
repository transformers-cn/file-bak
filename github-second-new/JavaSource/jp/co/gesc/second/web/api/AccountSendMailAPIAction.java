package jp.co.gesc.second.web.api;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstantMessage;
import jp.co.gesc.base.service.SystemInfoService;
import jp.co.gesc.base.util.BasePropertyUtil;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.valueobject.CommonMasterVO;
import jp.co.gesc.base.web.action.APIBaseAction;
import jp.co.gesc.base.web.action.ActionStatus;
import jp.co.gesc.second.service.A002Service;
import jp.co.gesc.second.service.A016Service;
import jp.co.gesc.second.service.C002Service;
import jp.co.gesc.second.valueobject.A016VO;
import jp.co.gesc.second.valueobject.A016WinFormVO;
import jp.co.gesc.second.valueobject.C002VO;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

/**
 * 
 * File Name: AccountSendMailAPIAction.java (AccountAPI)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		  2015/05/07		Ritouha   　     新規作成
* 2.0		  2018/05/25		ShanYi		案内メール統合
**/
public class AccountSendMailAPIAction extends APIBaseAction {
	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		
		logger.debug("**** SAMのメール送信　AccountSendMailAPIAction---->doExecute    Start!");
		
		//A016Serviceの宣言
		A016Service a016Service = (A016Service)getService("A016_SERVICE", request);
		C002Service c002Service = (C002Service) getService("C002_SERVICE",request);
		A002Service sedA002Service = (A002Service)getService("A002_SERVICE", request);
		SystemInfoService systemInfoService = (SystemInfoService)getService("SYS_INFO_SERVICE", request);
		
		Gson gson = new Gson();
		String mailUserData = request.getParameter("mailUserData");	
		boolean isResend = "1".equals(request.getParameter("resendFlg")) ? true : false;
		
		// 2018/05 案内メール統合 add start
		// セコプラ案内メール: mail、スマセコＤＬ案内メール: DLmail
		String mailType = request.getParameter("mailType");
		// 2018/05 案内メール統合 add end
		
		ArrayList<A016WinFormVO> failedUserList = new ArrayList<A016WinFormVO>();
		ArrayList<A016WinFormVO> mailUserDataList = gson.fromJson(mailUserData, new TypeToken<List<A016WinFormVO>>(){}.getType());
		
		String secondLoginPDFFile;
		String secondAndSmartLoginPDFFile;
		// add by ld 2019.02.13 Web Smart Second対応 Start
		String webSmartLoginPDFFile;
		String smartLoginPDFFile;
		String secondAndWebSmartLoginPDFFile;
		// add by ld 2018.02.13 Web Smart Second対応 End
		if (BasePropertyUtil.isWindows()) {
			secondLoginPDFFile = BasePropertyUtil.getConfigDir() +"doc\\"+ SystemConstantMessage.getPropertyString("FILE_SECOND_LOGIN");
			secondAndSmartLoginPDFFile = BasePropertyUtil.getConfigDir() +"doc\\"+ SystemConstantMessage.getPropertyString("FILE_SECOND_SMARTSECOND_LOGIN");
			// add by ld 2019.02.13 Web Smart Second対応 Start
			smartLoginPDFFile = BasePropertyUtil.getConfigDir() +"doc\\"+ SystemConstantMessage.getPropertyString("FILE_SMARTSECOND_LOGIN");
			webSmartLoginPDFFile = BasePropertyUtil.getConfigDir() +"doc\\"+ SystemConstantMessage.getPropertyString("FILE_WEBSMARTSECOND_LOGIN");
			secondAndWebSmartLoginPDFFile = BasePropertyUtil.getConfigDir() +"doc\\"+ SystemConstantMessage.getPropertyString("FILE_SECOND_WEBSMARTSECOND_LOGIN");
			// add by ld 2018.02.13 Web Smart Second対応 End
		}else {
			secondLoginPDFFile = SystemConstantMessage.getPropertyString("SECOND_DOC") + SystemConstantMessage.getPropertyString("FILE_SECOND_LOGIN");			
			secondAndSmartLoginPDFFile = SystemConstantMessage.getPropertyString("SECOND_DOC") + SystemConstantMessage.getPropertyString("FILE_SECOND_SMARTSECOND_LOGIN");
			// add by ld 2019.02.13 Web Smart Second対応 Start
			smartLoginPDFFile = SystemConstantMessage.getPropertyString("SECOND_DOC") + SystemConstantMessage.getPropertyString("FILE_SMARTSECOND_LOGIN");
			webSmartLoginPDFFile = SystemConstantMessage.getPropertyString("SECOND_DOC") + SystemConstantMessage.getPropertyString("FILE_WEBSMARTSECOND_LOGIN");
			secondAndWebSmartLoginPDFFile = SystemConstantMessage.getPropertyString("SECOND_DOC") + SystemConstantMessage.getPropertyString("FILE_SECOND_WEBSMARTSECOND_LOGIN");
			// add by ld 2018.02.13 Web Smart Second対応 End
		}
		
		String[] fileNames={secondLoginPDFFile};
		String[] fileNames2={secondAndSmartLoginPDFFile};
		// add by ld 2019.02.13 Web Smart Second対応 Start
		String[] fileNames3={smartLoginPDFFile};
		String[] fileNames4={webSmartLoginPDFFile};
		String[] fileNames5={secondAndWebSmartLoginPDFFile};
		// add by ld 2018.02.13 Web Smart Second対応 End
		
		Map<String,C002VO> storeList = new HashMap<String,C002VO>();
		
		if (mailUserDataList != null) {
			for (A016WinFormVO a016WinFormVO : mailUserDataList) {
				if (StringUtil.isEmpty(a016WinFormVO.getAnkEmail())) continue;

				// 入力した検索条件をC002VOに退避
				C002VO c002VO = new C002VO();
				String storeCode = a016WinFormVO.getAnkuserId().substring(0, 6);
			
				if (storeList.containsKey(storeCode)) {
					c002VO = storeList.get(storeCode);
				} else {
					c002VO.setAnkStrcd(storeCode);
					List<C002VO> storeTemp = c002Service.getC002VOList(c002VO);
					if (storeTemp != null && storeTemp.size() == 1) {
						c002VO = storeTemp.get(0);
						storeList.put(c002VO.getAnkStrcd(), c002VO);
					}
				}
				
				//メールの内容を設定
			    Map map = new HashMap();
			    map.put("storeName", c002VO.getKnjStrnamN());
			    if (StringUtil.isEmpty(c002VO.getKnjjiGyosyonamn())) {
			    	c002VO.setKnjjiGyosyonamn(" ");
				}
			    map.put("storeJName",  c002VO.getKnjjiGyosyonamn());
			    map.put("name", a016WinFormVO.getKnjuserName());
			    // 2018/05 案内メール統合 mod start
			    if("1".equals(c002VO.getAnkacars())){
			    	// S+の場合、メール記載のＩＤはメールアドレス
			    	map.put("mail", a016WinFormVO.getAnkEmail());
			    } else {
			    	// 従来SECONDの場合、メール記載のＩＤはankuserid
			    	map.put("mail", a016WinFormVO.getAnkuserId());
			    }
			    // 2018/05 案内メール統合 mod end
			    
			    String key = a016WinFormVO.getAnkInitPwdKey();
			    
			    if (key == null || key.length() == 0 ) 
		    	{
					failedUserList.add(a016WinFormVO);
					continue;
		    	}
//			    if (key.length() > 6) {
//			    	map.put("pwd_part1", storeCode);
//			    	map.put("pwd_part2", key.substring(key.length()-6,key.length()));
//			    } else {
//				    map.put("pwd_part1", storeCode);
//				    map.put("pwd_part2", key);
//			    }
			    map.put("pwd_part1", storeCode);
			    map.put("pwd_part2", key);
			    
			    
			    List<CommonMasterVO> secondUrlList = systemInfoService.getCommonInfoFromCommonMaster("SECOND_URL");
			    if (secondUrlList != null && secondUrlList.size() > 0) {
			    	map.put("second_url", secondUrlList.get(0).getParamenter1());
			    } else {
				    String path = request.getContextPath();
				    String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
			    	map.put("second_url", basePath);
			    }
			    // add by wangwm 2018.12.24 Web Smart Second対応 Start
			    // スマセコ
			    map.put("smart_second_url", SystemConstantMessage.getPropertyString("SMART_SECOND_URL"));
			    // web スマセコ
			    map.put("web_smart_second_url", SystemConstantMessage.getPropertyString("WEB_SMART_SECOND_URL"));
			    // add by wangwm 2018.12.24 Web Smart Second対応 End
			    this.logger.info("＞＞＞＞メールのTO user＞＞＞＞"+ a016WinFormVO.getAnkEmail() +"＞＞＞＞");
			    
			    // 2018/05 案内メール統合 mod start
			    Boolean sendMailResult = false;
			    String ankEmailType = "";
			    // mod by ld 2019.02.05 Web Smart Second対応 Start
//			    if("mail".equals(mailType)){
//			    	// スマセコ利用＝ON（AnkSmartSecondKbn＝1）の場合、メール②に送信します。
//			    	if("ON".equals(a016WinFormVO.getAnkSmartSecondKbn())){
//			    		logger.debug("＞＞＞＞メール2に送信します＞＞＞＞");
//			    		ankEmailType = "2";
//			    		sendMailResult = this.sendMailForHtml(a016WinFormVO.getAnkEmail(), MessageConstant.ML000009, map, "SecondPlusAndSmartSecond_init.ftl", fileNames2);
//			    	} else {
//		    		// スマセコ利用＝OFF（AnkSmartSecondKbn＝0）の場合、メール①に送信します。
//			    		logger.debug("＞＞＞＞メール1に送信します＞＞＞＞");
//			    		ankEmailType = "1";
//			    		sendMailResult = this.sendMailForHtml(a016WinFormVO.getAnkEmail(), MessageConstant.ML000001, map, "account_insert.ftl",fileNames);
//			    	}
//			    } else if ("DLmail".equals(mailType)){
//		    	// スマセコのＤＬメール送信（mailType＝DLmail）の場合、メール③に送信します。
//			    	logger.debug("＞＞＞＞メール3に送信します＞＞＞＞");
//			    	sendMailResult = this.sendMailForHtml(a016WinFormVO.getAnkEmail(), MessageConstant.ML000010, map, "SmartSecondDL.ftl", null);
//			    }
			    if("mail".equals(mailType)){
					if ("ON".equals(a016WinFormVO.getAnkSecondPlusKbn())
						&& "OFF".equals(a016WinFormVO.getAnkSmartSecondKbn())
						&& "OFF".equals(a016WinFormVO.getAnkWebSmartSecondKbn())) {
				    	// セコプラ:利用可、メール①に送信します。
			    		logger.debug("＞＞＞＞メール1に送信します＞＞＞＞");
			    		ankEmailType = "1";
			    		sendMailResult = this.sendMailForHtml(a016WinFormVO.getAnkEmail(), MessageConstant.ML000001, map, "account_insert.ftl",fileNames);
					} else if ("ON".equals(a016WinFormVO.getAnkSecondPlusKbn())
								&& "ON".equals(a016WinFormVO.getAnkSmartSecondKbn())
								&& "OFF".equals(a016WinFormVO.getAnkWebSmartSecondKbn())) {
						// セコプラとスマセコ:利用可、メール②に送信します。
			    		logger.debug("＞＞＞＞メール2-1に送信します＞＞＞＞");
			    		ankEmailType = "2";
			    		sendMailResult = this.sendMailForHtml(a016WinFormVO.getAnkEmail(), MessageConstant.ML000009, map, "SecondPlusAndSmartSecond_init.ftl",fileNames2);
					} else if ("ON".equals(a016WinFormVO.getAnkSecondPlusKbn())
								&& "OFF".equals(a016WinFormVO.getAnkSmartSecondKbn())
								&& "ON".equals(a016WinFormVO.getAnkWebSmartSecondKbn())) {
						// セコプラとWEBスマセコ:利用可、メール④に送信します。
						logger.debug("＞＞＞＞メール4-1に送信します＞＞＞＞");
						ankEmailType = "4";
						sendMailResult = this.sendMailForHtml(a016WinFormVO.getAnkEmail(), MessageConstant.ML000017, map, "secondPlusAndWebSmartSecond_init.ftl",fileNames5);
					} else if ("OFF".equals(a016WinFormVO.getAnkSecondPlusKbn())
							&& "ON".equals(a016WinFormVO.getAnkSmartSecondKbn())
							&& "OFF".equals(a016WinFormVO.getAnkWebSmartSecondKbn())) {
						//　スマセコ:利用可、セコプラ送信(パスワードを含む)、メール③に送信(パスワードを含む)
			    		logger.debug("＞＞＞＞メール3-1に送信します＞＞＞＞");
			    		ankEmailType = "3";
			    		sendMailResult = this.sendMailForHtml(a016WinFormVO.getAnkEmail(), MessageConstant.ML000011, map, "account_insert_Permission.ftl", fileNames3);
					} else if ("OFF".equals(a016WinFormVO.getAnkSecondPlusKbn())
							&& "OFF".equals(a016WinFormVO.getAnkSmartSecondKbn())
							&& "ON".equals(a016WinFormVO.getAnkWebSmartSecondKbn())) {
						//　Webスマセコ:利用可、セコプラ送信(パスワードを含む)、メール⑤に送信します。(パスワードを含む)
			    		logger.debug("＞＞＞＞メール5-1に送信します＞＞＞＞");
			    		ankEmailType = "5";
			    		sendMailResult = this.sendMailForHtml(a016WinFormVO.getAnkEmail(), MessageConstant.ML000018, map, "webSmartSecond_init.ftl", fileNames4);
					} 
			    } else if ("DLmail".equals(mailType)){
					if ("ON".equals(a016WinFormVO.getAnkSecondPlusKbn())
							&& "ON".equals(a016WinFormVO.getAnkSmartSecondKbn())
							&& "OFF".equals(a016WinFormVO.getAnkWebSmartSecondKbn())) {
				    	// 統合メール（セコプラ＋アプリスマセコの場合）送信後、スマセコ（アプリ）のメール②再送信(パスワードを含まない)
			    		logger.debug("＞＞＞＞メール2-2に送信します＞＞＞＞");
			    		ankEmailType = "2";
			    		sendMailResult = this.sendMailForHtml(a016WinFormVO.getAnkEmail(), MessageConstant.ML000010, map, "smartSecond.ftl", fileNames3);
					} else if ("OFF".equals(a016WinFormVO.getAnkSecondPlusKbn())
							&& "ON".equals(a016WinFormVO.getAnkSmartSecondKbn())
							&& "OFF".equals(a016WinFormVO.getAnkWebSmartSecondKbn())) {
						//　スマセコ:利用可、セコプラ送信(パスワードを含む)、メール③に送信(パスワードを含む)
			    		logger.debug("＞＞＞＞メール3-2に送信します＞＞＞＞");
			    		ankEmailType = "3";
			    		sendMailResult = this.sendMailForHtml(a016WinFormVO.getAnkEmail(), MessageConstant.ML000010, map, "smartSecond.ftl", fileNames3);
					} 
			    }
			    else if ("WEBmail".equals(mailType)){
					if ("ON".equals(a016WinFormVO.getAnkSecondPlusKbn())
							&& "OFF".equals(a016WinFormVO.getAnkSmartSecondKbn())
							&& "ON".equals(a016WinFormVO.getAnkWebSmartSecondKbn())) {
				    	// 統合メール（セコプラ＋Webスマセコの場合）送信後、Webスマセコのメール④再送信(パスワードを含まない)
			    		logger.debug("＞＞＞＞メール4-2に送信します＞＞＞＞");
			    		ankEmailType = "4";
			    		sendMailResult = this.sendMailForHtml(a016WinFormVO.getAnkEmail(), MessageConstant.ML000016, map, "webSmartSecond.ftl", fileNames4);
					} else if ("OFF".equals(a016WinFormVO.getAnkSecondPlusKbn())
							&& "OFF".equals(a016WinFormVO.getAnkSmartSecondKbn())
							&& "ON".equals(a016WinFormVO.getAnkWebSmartSecondKbn())) {
						//　Webスマセコ:利用可、セコプラ送信(パスワードを含む)、メール⑤に送信します。(パスワードを含まない)
			    		logger.debug("＞＞＞＞メール5-2に送信します＞＞＞＞");
			    		ankEmailType = "5";
			    		sendMailResult = this.sendMailForHtml(a016WinFormVO.getAnkEmail(), MessageConstant.ML000016, map, "webSmartSecond.ftl", fileNames4);
					} 
			    }
				// mod by wangwm 2019.02.05 Web Smart Second対応 End
				if (sendMailResult) {
					A016VO a016vo = (A016VO) a016WinFormVO;
					if("mail".equals(mailType)){
						SimpleDateFormat sdf=new SimpleDateFormat("yyyyMMddHHmmss");
						a016vo.setAnUsrMailSendFlg(sdf.format(new Date()));
						a016vo.setAnkEmailType(ankEmailType);
						//メール送信日時(ANKUSERMAILSENDFLG)とメール種類(ANKEMAILTYPE)を更新。
						a016Service.updateMailSendFlg(a016vo);
					} else if ("DLmail".equals(mailType)){
						// スマセコのDLメールを送信する場合、ＤＢにDLメール送信日時を更新
						// add by wangwm 2018.12.24 Web Smart Second対応 Start
						a016vo.setAnkEmailType(ankEmailType);
						// add by wangwm 2018.12.24 Web Smart Second対応 End
						a016Service.updateDLMailSendFlg(a016vo);
					}// add by wangwm 2018.12.24 Web Smart Second対応 Start
					else if ("WEBmail".equals(mailType)){
						//メール送信日時(ANKUSERMAILSENDFLG)とメール種類(ANKEMAILTYPE)を更新。
						SimpleDateFormat sdf=new SimpleDateFormat("yyyyMMddHHmmss");
						a016vo.setAnkWebMailSendFlg(sdf.format(new Date()));
						a016vo.setAnkEmailType(ankEmailType);
						a016Service.updateWEBMailSendFlg(a016vo);
					}
					// add by wangwm 2018.12.24 Web Smart Second対応 End
					//resend mail
					if (isResend){
						if("1".equals(c002VO.getAnkacars())){
							// S+の場合、同一アドレスの複数アカウントのパスワード失敗回数を0に設定。
							a016Service.updateClearFailCnt(a016vo);
						} else {
							// 従来SECONDの場合、該当ユーザIDのパスワード失敗回数を0に設定。
							a016Service.updateClearFailCntByAnkUserId(a016vo);
						}
						// 20160217 mod by shanyi for second+ メール再送信したときに、パスワード設定日を当日に設定 start
						a016Service.updateAnkPwdSetDate(a016vo);
						// 20160217 mod by shanyi for second+ メール再送信したときに、パスワード設定日を当日に設定 end
					}
				// 2018/05 案内メール統合 mod end
				} else {
					failedUserList.add(a016WinFormVO);
				}
			}
		}
		ActionStatus as;
		if (failedUserList.size()>0) {
			as = new ActionStatus(ActionStatus.ERROR_BUSINESS,failedUserList);
		}
		else {
			as = new ActionStatus(ActionStatus.NORMORL,failedUserList);
		}
		
		WriteJsonString(response,as);
		
		logger.debug("**** SAMのメール送信　AccountSendMailAPIAction---->doExecute    End!");

		return null;
	}
}