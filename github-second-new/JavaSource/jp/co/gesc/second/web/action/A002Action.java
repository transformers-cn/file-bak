package jp.co.gesc.second.web.action;

import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.constant.SystemConstantMessage;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.util.AjaxTokenCheck;
import jp.co.gesc.base.util.Hiduke;
import jp.co.gesc.base.util.PwdUtil;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.base.util.UrlUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A002Service;
import jp.co.gesc.second.service.C003Service;
import jp.co.gesc.second.service.EOTGridListService;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.valueobject.A002VO;
import jp.co.gesc.second.valueobject.GuideInfoVO;
import jp.co.gesc.second.valueobject.UN1M058VO;
import jp.co.gesc.second.web.form.A002Form;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;


/**
*
* File Name: A002Action.java (ログイン)
*　　　　 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/30 22:38:10 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.5 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15		WangJiaQiang		新規作成
*	2.0		2010/3/4		JiangYun			ITO対応(ユーザーIDの桁数判定)
*	3.0		2010/09/20		HUDONG				ITO対応(SECONDの利用停止理由区分)
*	4.0		2010/11/11		HUDONG				ITO対応(SECONDの利用停止理由区分第二弾)
*	5.0		2011/02/14		HUDONG				旧パスワード認証ロジックを外す
*	6.0		2011/07/29		HUDONG				SBK[0008200018]	SECOND 初期パスワード不具合対応
*	7.0		2012/07/12		HUDONG				WEB申込-名称入力のチェック強化対応
*	8.0		2013/04/18		SunJiaYang			ユーザＩＤ,PASSを忘れた場合にメール通知
*	9.0		2013/06/20		SunJiaYang			エラーメッセージ表示内容変更（有効期限等）
*	10.0	2013/11/14		Jiangmq				GEA2_SECOND-ログイン制御
*	12.0	2014/04/17		SunJiaYang			GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする
*	13.0	2014/07/29		SunJiaYang			GEA3-SECOND No.6:契約照会のCSV出力
*	14.0	2014/11/10		SunJiaYang			アカウント管理の簡素化
*   15.0	2015/05/07		Ritouha			    Second+
*   16.0	2015/06/02		Jiangmq				GUP
*   17.0	2016/08/29		YinDedong			FX注文書対応
**/
public class A002Action  extends BaseAction {
	
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		A002Form acctForm = (A002Form) form;
		
		A002Service sedA002Service = (A002Service)getService("A002_SERVICE", request);
		
		SecondService secondService = (SecondService)getService("SECOND_SERVICE", request);
		
		C003Service sedStoreService = (C003Service)getService("C003_SERVICE", request);
		
		// 20181011 add by WangYaoguo　for　大和冷機権限追加　start
		String ankSecondPlusKbn = "";
		// 20181011 add by WangYaoguo　for　大和冷機権限追加　end
		// logServiceの宣言
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);
		
		A002VO sedA002VO = new A002VO();
		
		String alert = "";
		
		String alert2 = "";
		
		boolean isDiff = false;
		
		boolean isDiff2 = false;
		
		String userid = acctForm.getUserid();
		
		String storecd = acctForm.getStorecd();
		
		String seirino = acctForm.getSeirino();
		
		String mosymd = acctForm.getMosymd();
		
		String moshms = acctForm.getMoshms();
		
		String mode2 = acctForm.getMode2();		
		
		if ("SPE".equals(mode2)) {
			
			userid = UrlUtil.decryptB64(userid);
			
			storecd = UrlUtil.decryptB64(storecd);
			
			seirino = UrlUtil.decryptB64(seirino);
			
			mosymd = UrlUtil.decryptB64(mosymd);
			
			moshms = UrlUtil.decryptB64(moshms);
			
		}
		
		boolean isEmail = false;
		// 20160829 Add by YinDedong for FX注文書対応 Start
		StringBuffer ipString = new StringBuffer();
		// IP Header
		String[] ipFrom = { "x-forwarded-for", "Proxy-Client-IP",
				"WL-Proxy-Client-IP", "Other" };
		String ipAddr = "";
		for (String ipkbn : ipFrom) {
			
			// IPアドレスの取得する。
			if (!ipkbn.equals("Other")) {
				ipAddr = request.getHeader(ipkbn);
			} else {
				ipAddr = request.getRemoteAddr();
			}
			// SQL用IPアドレス
			if (ipAddr != null && ipAddr.length() > 0
					&& !"unknown".equalsIgnoreCase(ipAddr)) {
				ipString.append("'" + ipAddr + "',");
			}
		}
		
		
		boolean ipChkFlg = false;
		logger.info("Request IP Address:" + ipString.toString().substring(0,
				ipString.toString().length() - 1));
		// 20160829 Add by YinDedong for FX注文書対応 End
		// second+ added by ritouha 2015/05/07 Start
		if ("1".equals(request.getParameter("accSelect"))) {
			acctForm.setUserPwd((String)request.getSession().getAttribute("login_pwd"));
			isEmail = true;
		}
		
		//20160204 Mod by ShanYi for second+ pwdResetの修正 start
		if(!StringUtil.isBlank(request.getAttribute("pwdReset_login_email"))){
			acctForm.setUserId((String)request.getAttribute("pwdReset_login_email"));
		}
		//20160204 Mod by ShanYi for second+ pwdResetの修正 end

//		メールを入力の場合
		// 20160715 second plusのuserid チェック修正 start
//		if("0".equals(loginTypeChk(acctForm.getUserId()))){
		if(acctForm.getUserId().contains("@")){
		// 20160715 second plusのuserid チェック修正 end
			isEmail = true;
			//20160204 Mod by ShanYi for second+ pwdResetの修正 start
			if(!StringUtil.isBlank(request.getAttribute("newUserPwdNormal"))){
				acctForm.setUserPwd(request.getAttribute("newUserPwdNormal").toString());
			}
			//20160204 Mod by ShanYi for second+ pwdResetの修正 end
			request.getSession().setAttribute("login_is_email", "1");
			request.getSession().setAttribute("login_email", acctForm.getUserId());
			request.getSession().setAttribute("login_pwd", acctForm.getUserPwd());
			logger.info("login email:" + acctForm.getUserId());
			sedA002VO.setAnkEmail(acctForm.getUserId());
			// 別ストア（本）にあるかチェック
			String count = sedA002Service.getStoreCountByMail(sedA002VO);
			if(Integer.parseInt(count) > 1){
				sedA002Service.setMessage(MessageConstant.ERR115);
				acctForm.setUserId("");
				acctForm.setUserPwd("");
				return mapping.findForward("ng");
			}
			
			// 重複のメールアドレスのチェック
			count = "0";
			count = sedA002Service.getAccountCountByMail(sedA002VO);
			List accountList = sedA002Service.getAccountListByEmail(sedA002VO);
			
			A002VO a002VO = null;
			Boolean isSecondPlus = false;
			for (Object  ojb : accountList) {
				a002VO = (A002VO) ojb;
				if ("1".equals(a002VO.getAnkAcars())) {
					isSecondPlus = true;
					break;
				}
			}
			
			if (!isSecondPlus) {
				sedA002Service.setMessage(MessageConstant.ERR006);
				acctForm.setUserId("");
				acctForm.setUserPwd("");
				return mapping.findForward("ng");
			}
			
			if(Integer.parseInt(count) == 1){
				A002VO userA002VO = (A002VO) accountList.get(0);
				
				sedA002VO.setAnkUserId(userA002VO.getAnkUserId());
				acctForm.setUserId(userA002VO.getAnkUserId());
				
				// 20181011 add by WangYaoguo　for　大和冷機権限追加　start
				ankSecondPlusKbn = "";
				if (acctForm.getUserId().length() >= 6){
					ankSecondPlusKbn = sedA002Service.getSecondPlusKbn(acctForm.getUserId().substring(0, 6));
				}
				
				if ("0".equals(ankSecondPlusKbn)) {
					sedA002Service.setMessage(MessageConstant.ERR141);
					acctForm.setUserId("");
					acctForm.setUserPwd("");
					return mapping.findForward("ng");
				}
				// 20181011 add by WangYaoguo　for　大和冷機権限追加　end
				
				
				logger.info("login ID from email:" + acctForm.getUserId());
				request.getSession().setAttribute("login_id_from_email", acctForm.getUserId());
				
				// 20171012 MOD by ShanYi for IPチェック対応 Start
				logger.debug("ankFxStoreFlag: " + userA002VO.getAnkFxStoreFlag());
				logger.debug("ankIpAppKbn: " + userA002VO.getAnkIpAppKbn());
				// 20160829 Add by YinDedong for FX注文書対応 Start
				if (!"0".equals(userA002VO.getAnkFxStoreFlag()) 
						//IPアプリ区分　1：両方（SECOND、スマセコ）、2：SECONDのみ、3：スマセコのみ
						&& ("1".equals(userA002VO.getAnkIpAppKbn()) || "2".equals(userA002VO.getAnkIpAppKbn()))) {
					UN1M058VO un1m058vo = new UN1M058VO();
					un1m058vo.setAnkIpAddress(ipString.toString().substring(0,
							ipString.toString().length() - 1));
					un1m058vo.setAnkStoreKbn(userA002VO.getAnkFxStoreFlag());
					if (!sedA002Service.isIPCheckByStoreKbn(un1m058vo)) {
						sedA002Service.setMessage(MessageConstant.ERR118);
						acctForm.setUserId("");
						acctForm.setUserPwd("");
						return mapping.findForward("ng");
					}
				}
				// 20160829 Add by YinDedong for FX注文書対応 End
				// 20171012 MOD by ShanYi for IPチェック対応 End
				
			//重複のメールアドレスの場合
			} else if(Integer.parseInt(count) > 1){
				//PWD check
				String uiPwd = "";
				List<A002VO> accountListEmail = new ArrayList<A002VO>();
				int loginMaxFailCount = 0;
				UN1M058VO un1m058vo = new UN1M058VO();
				
				for (Object  ojb : accountList) {
					a002VO = (A002VO) ojb;
					
					// 20171012 MOD by ShanYi for IPチェック対応 Start
					logger.debug("ankFxStoreFlag: " + a002VO.getAnkFxStoreFlag());
					logger.debug("ankIpAppKbn: " + a002VO.getAnkIpAppKbn());
					// 20160829 Add by YinDedong for FX注文書対応 Start
					if(!"0".equals(a002VO.getAnkFxStoreFlag())
							//IPアプリ区分　1：両方（SECOND、スマセコ）、2：SECONDのみ、3：スマセコのみ
							&& ("1".equals(a002VO.getAnkIpAppKbn()) || "2".equals(a002VO.getAnkIpAppKbn()))){
						ipChkFlg = true;
						un1m058vo.setAnkIpAddress(ipString.toString().substring(0, ipString.toString().length() - 1));
						un1m058vo.setAnkStoreKbn(a002VO.getAnkFxStoreFlag());
					}
					// 20160829 Add by YinDedong for FX注文書対応 End
					// 20171012 MOD by ShanYi for IPチェック対応 End
					
					if (a002VO.getAnkUserPwd() == null)
						continue;
					uiPwd = "";
					// 画面入力したパスワードを新アルゴリズムでエンコードする
					uiPwd = PwdUtil.ConvertToHash(a002VO.getAnkUserId(),acctForm.getUserPwd(),SystemConstant.ALG_SHA256).trim();
					if (uiPwd.compareTo(a002VO.getAnkUserPwd()) == 0) {
						sedA002VO.setAnkUserId(a002VO.getAnkUserId());
						acctForm.setUserId(a002VO.getAnkUserId());
						accountListEmail.add(a002VO);
						
						// 20181011 add by WangYaoguo　for　大和冷機権限追加　start
						ankSecondPlusKbn ="";
						if (acctForm.getUserId().length() >= 6){
							ankSecondPlusKbn = sedA002Service.getSecondPlusKbn(acctForm.getUserId().substring(0, 6));
						}
						
						if ("0".equals(ankSecondPlusKbn)) {
							sedA002Service.setMessage(MessageConstant.ERR141);
							acctForm.setUserId("");
							acctForm.setUserPwd("");
							return mapping.findForward("ng");
						}
						// 20181011 add by WangYaoguo　for　大和冷機権限追加　end
					} 
					
					//get max fail count
					if ("1".equals(a002VO.getAnkUserPwdInitFlg())) {
						int tempCnt = StringUtil.isBlank(a002VO.getAnkpwdfailedcnt()) ? 0 :  Integer.parseInt(a002VO.getAnkpwdfailedcnt());
						loginMaxFailCount = tempCnt > loginMaxFailCount ? tempCnt : loginMaxFailCount;
					}
				}
				
				// プロパーティファイルからパスワードの最大失敗入力回数を取得
				String maxPwdFailedCNT =  SystemConstantMessage.getPropertyString(SystemConstant.MAX_PWD_FAILED_CNT);
				// 最大失敗入力回数はヌル、ゼロ以外の場合、チェックを行う
				if (!StringUtil.isBlank(maxPwdFailedCNT) && !"0".equals(maxPwdFailedCNT)) {
					// パスワード入力失敗回数 >= 最大失敗回数　⇒　ログイン不可
					if (loginMaxFailCount >= Integer.parseInt(maxPwdFailedCNT)) {
						//set fail count = maxPwdFailedCNT
						for (Object  ojb : accountList) {
							a002VO = (A002VO) ojb;
							// 正しいパスワードを入力したら、入力失敗回数はクリアし、DBに書き込む。
							a002VO.setAnkpwdfailedcnt(maxPwdFailedCNT);
							sedA002Service.updatePwdFailedCNT(a002VO);	
						}
						
						sedA002Service.setMessage(MessageConstant.ERR030);			
						acctForm.setUserId("");
						acctForm.setUserPwd("");
						return mapping.findForward("ng");
					}
				}
				
				// 20171012 MOD by ShanYi for IPチェック対応 Start
				// 20160829 Add by YinDedong for FX注文書対応 Start
				if (ipChkFlg) {
					if (!sedA002Service.isIPCheckByStoreKbn(un1m058vo)) {
						sedA002Service.setMessage(MessageConstant.ERR118);
						acctForm.setUserId("");
						acctForm.setUserPwd("");
						return mapping.findForward("ng");
					}
				}
				// 20160829 Add by YinDedong for FX注文書対応 End
				// 20171012 MOD by ShanYi for IPチェック対応 End
				
				//PWD unmatched
				if (accountListEmail.size() == 0) {
					//update fail count
					// パスワードは間違ったら、且つ　入力失敗回数は99より小さいの場合、入力失敗回数＋１、DBに書き込む。
					if (99 > loginMaxFailCount) {
						//set fail count+1
						for (Object  ojb : accountList) {
							a002VO = (A002VO) ojb;
							// 正しいパスワードを入力したら、入力失敗回数はクリアし、DBに書き込む。
							a002VO.setAnkpwdfailedcnt(String.valueOf(loginMaxFailCount + 1));
							sedA002Service.updatePwdFailedCNT(a002VO);	
						}
					}
					sedA002Service.setMessage(MessageConstant.ERR006);
					acctForm.setUserId("");
					acctForm.setUserPwd("");
					return mapping.findForward("ng");
				//single email
				} else if (accountListEmail.size() == 1){
					A002VO userA002VO = (A002VO) accountListEmail.get(0);
					
					sedA002VO.setAnkUserId(userA002VO.getAnkUserId());
					acctForm.setUserId(userA002VO.getAnkUserId());
					
					
					// 20181011 add by WangYaoguo　for　大和冷機権限追加　start
					ankSecondPlusKbn ="";
					if (acctForm.getUserId().length() >= 6){
						ankSecondPlusKbn = sedA002Service.getSecondPlusKbn(acctForm.getUserId().substring(0, 6));
					}
					
					if ("0".equals(ankSecondPlusKbn)) {
						sedA002Service.setMessage(MessageConstant.ERR141);
						acctForm.setUserId("");
						acctForm.setUserPwd("");
						return mapping.findForward("ng");
					}
					// 20181011 add by WangYaoguo　for　大和冷機権限追加　end
					
					logger.info("login ID from email:" + acctForm.getUserId());
					request.getSession().setAttribute("login_id_from_email", acctForm.getUserId());
					
					if ("0".equals(userA002VO.getAnkUserPwdInitFlg())) {
						// 初期ログインの場合、正しいパスワードを入力したら、入力失敗回数はクリアし、DBに書き込む。
						sedA002VO.setAnkpwdfailedcnt("0");
						sedA002Service.updatePwdFailedCNT(sedA002VO);
					}
					// 20170117 add by ShanYi for SECOND PLUSユーザ異動対応 start
					//パスワードAESCODEを更新する。
					userA002VO.setAnkUserAESPwd(PwdUtil.encryptB64(acctForm.getUserPwd()).trim());
					sedA002Service.updateAnkUserAESPwd(userA002VO);
					//支店count取得
					String cnt = sedA002Service.getStoreCntByHontenCd(userA002VO);
					if(Integer.parseInt(cnt)>0){
						request.getSession().setAttribute("canBusyoUpdate", "1");
					} else {
						request.getSession().setAttribute("canBusyoUpdate", "0");
					}
					// 20170117 add by ShanYi for SECOND PLUSユーザ異動対応 end
				//more then one
				} else {
					//clear fail count
					for (Object  ojb : accountList) {
						a002VO = (A002VO) ojb;
						// 正しいパスワードを入力したら、入力失敗回数はクリアし、DBに書き込む。
						a002VO.setAnkpwdfailedcnt("0");
						sedA002Service.updatePwdFailedCNT(a002VO);
					}

					//アカント選択画面へ
					request.getSession().setAttribute("is_account_sel", "1");
					logger.info("have to select one for login:");
					request.setAttribute("accList", accountListEmail);
					// 20170117 mod by ShanYi for SECOND PLUSユーザ異動対応 start
					//return mapping.findForward("acc_sel");
					if("1".equals(request.getSession().getAttribute("loginFromA022"))){
						acctForm.setUserId((String)request.getAttribute("newLoginUserId"));
						sedA002VO.setAnkUserId(acctForm.getUserId());
						// 20181011 add by WangYaoguo　for　大和冷機権限追加　start
						ankSecondPlusKbn ="";
						if (acctForm.getUserId().length() >= 6){
							ankSecondPlusKbn = sedA002Service.getSecondPlusKbn(acctForm.getUserId().substring(0, 6));
						}
						
						if ("0".equals(ankSecondPlusKbn)) {
							sedA002Service.setMessage(MessageConstant.ERR141);
							acctForm.setUserId("");
							acctForm.setUserPwd("");
							return mapping.findForward("ng");
						}
						// 20181011 add by WangYaoguo　for　大和冷機権限追加　end
					} else {
						return mapping.findForward("acc_sel");
					}
					// 20170117 mod by ShanYi for SECOND PLUSユーザ異動対応 end
				}
			}
		//ユーザーIDを入力の場合
		} else {
			// 20181011 add by WangYaoguo　for　大和冷機権限追加　start
			ankSecondPlusKbn = "";
			if (acctForm.getUserId().length() >= 6){
				ankSecondPlusKbn = sedA002Service.getSecondPlusKbn(acctForm.getUserId().substring(0, 6));
			}
			if ("0".equals(ankSecondPlusKbn)) {
				sedA002Service.setMessage(MessageConstant.ERR141);
				acctForm.setUserId("");
				acctForm.setUserPwd("");
				return mapping.findForward("ng");
			}
			// 20181011 add by WangYaoguo　for　大和冷機権限追加　end
			if (!isEmail) {
				request.getSession().setAttribute("login_is_email", "0");
				request.getSession().setAttribute("login_email", "");
				sedA002VO.setAnkUserId(acctForm.getUserId());
				
				A002VO a002VO = new A002VO();
				a002VO.setAnkUserId(acctForm.getUserId());
				a002VO = sedA002Service.getSearchA002VO(a002VO);
				
				if (a002VO != null) {
					if ("1".equals(a002VO.getAnkAcars()) && !"1".equals(request.getParameter("accSelect"))) {
						sedA002Service.setMessage(MessageConstant.ERR006);
						acctForm.setUserId("");
						acctForm.setUserPwd("");
						return mapping.findForward("ng");
					}
				} else {
					sedA002Service.setMessage(MessageConstant.ERR006);
					acctForm.setUserId("");
					acctForm.setUserPwd("");
					return mapping.findForward("ng");
				}
			} else {
				sedA002VO.setAnkUserId(acctForm.getUserId());
			}
		}
		// second+ added by ritouha 2015/05/07 end
		
		
		// ユーザ情報
		String userId = acctForm.getUserId() == null ? "" : acctForm.getUserId();
		//20151228 Mod by shanyi for pwdReset start
		if(null != request.getAttribute("newUserPwdNormal")){
			acctForm.setUserPwd(request.getAttribute("newUserPwdNormal").toString());
		}
		//20151228 Mod by shanyi for pwdReset end
		String uiPwd = acctForm.getUserPwd();
		
		//Mod by SunJiaYang for アカウント管理の簡素化 2014/11/10 End
		
		sedA002VO.setAnkUserPwd(uiPwd);
		
		// MOD BY JIANGYUN FOR ユーザーIDの桁数を判断する 20100302 START
		boolean  bUserIdL;  //true:userIdの桁数は11です。 false:userIdの桁数は8です。
		bUserIdL = true;
		
		if (userId.length() > 9 ) {
			bUserIdL = true;
		}
		
		if(userId.length() <= 9){
			bUserIdL = false;
		}		
		// MOD BY JIANGYUN FOR ユーザーIDの桁数を判断する 20100302 END
		
		// MOD BY JIANGYUN FOR ユーザーID存在判定 20100302 START		
		//boolean isHave = sedA002Service.isHaveUser(sedA002VO);
		boolean isHave;
		isHave = false;
		if (bUserIdL == true) {     //userIdの桁数:11
			isHave = sedA002Service.isHaveUser(sedA002VO,1);
		}
		if (bUserIdL == false) {     //userIdの桁数:9
			isHave = sedA002Service.isHaveUser(sedA002VO,2);			
		}
		// MOD BY JIANGYUN FOR ユーザーID存在判定 20100302 END
		
		if (isHave == false){
			// ユーザIDが存在しないの場合 
			acctForm.setUserId("");
			acctForm.setUserPwd("");
			return mapping.findForward("ng");
			
		}
		
		// ADD BY JIANGYUN FOR ユーザーID存在判定 20100302 START	
		if (bUserIdL == true) {     //userIdの桁数:11
			A002VO sedA002StoreVO1 = new A002VO();
			
			sedA002StoreVO1.setAnkKyuStrCd(userId.substring(0,8));
			sedA002StoreVO1 = sedA002Service.getSearchStore2A002VO(sedA002StoreVO1);
			
			request.getSession().setAttribute("oldUserID", acctForm.getUserId());
					
			acctForm.setUserId( sedA002StoreVO1.getAnkStrCd() + userId.substring(8) );
			
			sedA002VO.setAnkStrCd(sedA002StoreVO1.getAnkStrCd());
			userId = acctForm.getUserId();
			sedA002VO.setAnkUserId(userId);
		} else {
			request.getSession().removeAttribute("oldUserID");
		}
		// ADD BY JIANGYUN FOR ユーザーID存在判定 20100302 END	
		
		if ("SPE".equals(mode2)) {

			if (acctForm.getUserId() != null && !acctForm.getUserId().equals(userid)) {

				isDiff2 = true;

			}

			// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 START
			// if (!acctForm.getUserId().substring(0, 8).equals(storecd) &&
			// isDiff2 == false) {
			// isDiff2 = true;
			// }
		
			if (acctForm.getUserId() != null && !acctForm.getUserId().substring(0, 6).equals(storecd)
					&& isDiff2 == false) {

				isDiff2 = true;

			}			
			// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 END
		}
		
		// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 START
		//if (!SystemConstant.THREE_ZERO.equals(userId.substring(8))) {// chenxf 2009.7.9 mod 定数置換え
		
		if (acctForm.getUserId() != null && !SystemConstant.THREE_ZERO.equals(acctForm.getUserId().substring(6))) {	
		// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 END
			
			// このユーザがストア代表ではありませんの場合は
			
			// 入力されたユーザIDの前8桁＋000で生成した値を親ユーザIDとする
			
			// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 START
		
			String	userId000 = acctForm.getUserId().substring(0,6) + SystemConstant.THREE_ZERO; 
			
			// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 END
			
			sedA002VO.setAnkUserId(userId000);
			
			// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 START
			
			isHave = sedA002Service.isHaveUser(sedA002VO,2);
			
			//sedA002VO.setAnkUserId(userId);
			sedA002VO.setAnkUserId(acctForm.getUserId());
			// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 END
			
			if (isHave == false){
				// ユーザIDが存在しないの場合 
				acctForm.setUserId("");
				acctForm.setUserPwd("");
				return mapping.findForward("ng");
				
			}
			
			request.getSession().setAttribute("isStoreAgent", "0");
			
		} else {
			//　このユーザがストア代表の場合は
			
			request.getSession().setAttribute("isStoreAgent", "1");
			
		}
		
		
		
		// ユーザIDの前8桁をストアコードとし生成する
		
		// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 START
		//String storeCode = sedA002VO.getAnkUserId().substring(0,8);		
		String storeCode = sedA002VO.getAnkUserId().substring(0,6);
		// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 END
		
		if ("SPE".equals(mode2) && isDiff2 == false) {
			
			sedA002VO.setAnkStrCd(storecd);
			
		} else {
			
			sedA002VO.setAnkStrCd(storeCode);
			
		}
		
		// テーブル名前のリスト
		List<String> tableNameList = new ArrayList<String>();
		
		tableNameList.add(SystemConstant.TB_STOREMASTER);
		
		int tableFlag = secondService.IsDBEnale(tableNameList);		
		
		if (tableFlag == 0){
			// テーブル利用不可能能の場合
			
			return mapping.findForward("dbUnable");
			
		}
		
		// ストアコードが存在するか確認を行う
		isHave = sedA002Service.isHaveStore(sedA002VO);
		
		if (isHave == false){
			// ストアコードが存在しないの場合 
			acctForm.setUserId("");
			acctForm.setUserPwd("");
			return mapping.findForward("ng");
			
		}
		// 入力されたユーザＩＤがＳＥＣＯＮＤサービス使用可能かを判定する処理
		
		A002VO sedA002StoreVO = new A002VO();

		// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 START
		//sedA002StoreVO.setAnkStrCd(sedA002VO.getAnkUserId().substring(0,8));	
		sedA002StoreVO.setAnkStrCd(sedA002VO.getAnkUserId().substring(0,6));
		
		// ストアマスタより、SECOND利用区分、引受書有無、取消日、を取得する	
		sedA002StoreVO = sedA002Service.getSearchStoreA002VO(sedA002StoreVO);
			
		// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 END
		
		// 20171012 MOD by ShanYi for IPチェック対応 Start
		logger.debug("ankFxStoreFlag: " + sedA002StoreVO.getAnkFxStoreFlag());
		logger.debug("ankIpAppKbn: " + sedA002StoreVO.getAnkIpAppKbn());
		// 20160829 Add by YinDedong for FX注文書対応 Start
		if(!"0".equals(sedA002StoreVO.getAnkFxStoreFlag())
				//IPアプリ区分　1：両方（SECOND、スマセコ）、2：SECONDのみ、3：スマセコのみ
				&& ("1".equals(sedA002StoreVO.getAnkIpAppKbn()) || "2".equals(sedA002StoreVO.getAnkIpAppKbn()))){
			UN1M058VO un1m058vo = new UN1M058VO();
			un1m058vo.setAnkIpAddress(ipString.toString().substring(0, ipString.toString().length() - 1));
			un1m058vo.setAnkStoreKbn(sedA002StoreVO.getAnkFxStoreFlag());
			if (!sedA002Service.isIPCheckByStoreKbn(un1m058vo)) {
				sedA002Service.setMessage(MessageConstant.ERR118);
				acctForm.setUserId("");
				acctForm.setUserPwd("");
				return mapping.findForward("ng");
			}
		}
		// 20160829 Add by YinDedong for FX注文書対応 End
		// 20171012 MOD by ShanYi for IPチェック対応 End

		
		if (sedA002StoreVO.getAnkSecondRkbn() == null) {
			
			sedA002StoreVO.setAnkSecondRkbn("");
			
		}
		
		// 取得した値の確認ストアユーザマスタ、ストアマスタより取得した各値が、一つでも以下の条件に該当するかを確認する
		if (sedA002VO.getAnkStatusSecondStarted() == null) {
			
			sedA002VO.setAnkStatusSecondStarted("");
			
		}
		
		if (sedA002StoreVO.getAnkSecondRkbn() == null) {
			
			sedA002StoreVO.setAnkSecondRkbn("");
			
		}
		
		if (sedA002StoreVO.getAnkHikiuke() == null) {
			
			sedA002StoreVO.setAnkHikiuke("");
			
		}
		
		// システム日付を取得
		String simpleDateFormat = new SimpleDateFormat("yyyyMMdd").format( new java.util.Date());

		Hiduke todayHiduke = new Hiduke(simpleDateFormat);

		// 初期化ユーザーが期限切れになる日付を取得
		sedA002VO = sedA002Service.getSearchA002VO(sedA002VO);
		
		String userPwd = sedA002VO.getAnkUserPwd();
		
		// ADD BY HUDONG FOR SBK[0008200016] START
		// プロパーティファイルからパスワードの最大失敗入力回数を取得
		String maxPwdFailedCNT =  SystemConstantMessage.getPropertyString(SystemConstant.MAX_PWD_FAILED_CNT);
		// 最大失敗入力回数はヌル、ゼロ以外の場合、チェックを行う
		if (!StringUtil.isBlank(maxPwdFailedCNT) && !"0".equals(maxPwdFailedCNT)) {
			// パスワード入力失敗回数 >= 最大失敗回数　⇒　ログイン不可
			if (Integer.parseInt(sedA002VO.getAnkpwdfailedcnt()) >= Integer.parseInt(maxPwdFailedCNT)) {
				// ADD BY HUDONG 20120712 FOR S0120012 START
				// 親ユーザID
				// MOD BY SUNJIAYANG FOR S0120009 ユーザＩＤ,PASSを忘れた場合にメール通知（機能追加）2013/06/20 START
				//if((sedA002VO.getAnkUserId().length()>8) && (sedA002VO.getAnkUserId().substring(6).compareTo(SystemConstant.THREE_ZERO) == 0)) {
					sedA002Service.setMessage(MessageConstant.ERR030);
				/*} else {
					// ユーザID
					sedA002Service.setMessage(MessageConstant.ERR031);
				}*/
				// MOD BY SUNJIAYANG FOR S0120009 ユーザＩＤ,PASSを忘れた場合にメール通知（機能追加）2013/06/20 END
				// ADD BY HUDONG 20120712 FOR S0120012 END
				alert = "";				
				request.setAttribute("ALERT",alert);
				acctForm.setUserId("");
				acctForm.setUserPwd("");
				return mapping.findForward("ng");
			}
		}
		// ADD BY HUDONG FOR SBK[0008200016] END
		
		
		if (userPwd == null) {
			
			userPwd = "";
			
			// DEL BY HUDONG FOR SBK[0008200018] START
			// DEL BY HUDONG FOR SBK[0008200018] END
		}
		
		// MOD BY HUDONG FOR SBK[0006100056] START
		
		// MOD BY HUDONG FOR 旧パスワード認証ロジックを外す START
		// 入力されたパスワードをハッシュ値に変換し
		String uiPwd2 = "";
		
		// 画面入力したパスワードを新アルゴリズムでエンコードする
		// MOD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合 20130418 START
		uiPwd2 = PwdUtil.ConvertToHash(userId,uiPwd,SystemConstant.ALG_SHA256).trim();
		// MOD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合 20130418 END
		// MOD BY HUDONG FOR 旧パスワード認証ロジックを外す END
		
		// 20170411 mod by ShanYi for 従来SECOND初期パスワード送信対応 Start
		//　000アカウント & DBのパスワード=ブランク & 初期化パスワードキー≠ブランクの場合：入力パスワード＝ストアコード+初期化パスワードキー
		if(SystemConstant.THREE_ZERO.equals(userId.substring(6)) && "".equals(userPwd) && !StringUtil.isBlank(sedA002VO.getAnkInitPwdKey())){
			if(!uiPwd.equals(userId.substring(0,6)+sedA002VO.getAnkInitPwdKey())){
				// パスワードは間違ったら、且つ　入力失敗回数は99より小さいの場合、入力失敗回数＋１、DBに書き込む。
				if (99 > Integer.parseInt(sedA002VO.getAnkpwdfailedcnt())) {
					sedA002VO.setAnkpwdfailedcnt(String.valueOf(Integer.parseInt(sedA002VO.getAnkpwdfailedcnt())+1));
					sedA002Service.updatePwdFailedCNT(sedA002VO);
				}
				
				sedA002Service.setMessage(MessageConstant.ERR006);
				
				alert = "";
				
				request.setAttribute("ALERT",alert);
				acctForm.setUserId("");
				acctForm.setUserPwd("");
				return mapping.findForward("ng");
				
			} else {
				// 初期ログインの場合、正しいパスワードを入力したら、入力失敗回数はクリアし、DBに書き込む。
				sedA002VO.setAnkpwdfailedcnt("0");
				sedA002Service.updatePwdFailedCNT(sedA002VO);			
			}
			
		} else {
			// パスワードは設定済み　又は　入力されたユーザIDとパスワードが不一致
			if (!"".equals(userPwd) || userId.compareTo(uiPwd) != 0) {
				// 　入力されたパスワードとストアユーザマスタのパスワードが同じかを判定
				if (uiPwd2.compareTo(userPwd) != 0) {
					// 入力されたパスワードとストアユーザマスタのパスワードが異なるの場合									
					
					// ADD BY HUDONG FOR SBK[0008200016] START
					// パスワードは間違ったら、且つ　入力失敗回数は99より小さいの場合、入力失敗回数＋１、DBに書き込む。
					if (99 > Integer.parseInt(sedA002VO.getAnkpwdfailedcnt())) {
						sedA002VO.setAnkpwdfailedcnt(String.valueOf(Integer.parseInt(sedA002VO.getAnkpwdfailedcnt())+1));
						sedA002Service.updatePwdFailedCNT(sedA002VO);
					}
					// ADD BY HUDONG FOR SBK[0008200016] END
					
					sedA002Service.setMessage(MessageConstant.ERR006);
					
					alert = "";
					
					request.setAttribute("ALERT",alert);
					acctForm.setUserId("");
					acctForm.setUserPwd("");
					return mapping.findForward("ng");
				
			// ADD BY HUDONG FOR SBK[0008200016] START
				} else {
					// 正しいパスワードを入力したら、入力失敗回数はクリアし、DBに書き込む。
					sedA002VO.setAnkpwdfailedcnt("0");
					sedA002Service.updatePwdFailedCNT(sedA002VO);
				}
	
			} else {
				// 初期ログインの場合、正しいパスワードを入力したら、入力失敗回数はクリアし、DBに書き込む。
				sedA002VO.setAnkpwdfailedcnt("0");
				sedA002Service.updatePwdFailedCNT(sedA002VO);			
			}	
			// ADD BY HUDONG FOR SBK[0008200016] END
		}
		// 20170411 mod by ShanYi for 従来SECOND初期パスワード送信対応 End

		// MOD BY HUDONG FOR SBK[0006100056] END
		
		// MOD BY HUDONG 20090819 FOR SBK-0006100043 START
		// パスワードの初期化有効期チェックは稼動状態チェックの後で実行するように修正
		A002VO a002Vo = new A002VO();
		
		// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 START
		//String userId000 = sedA002VO.getAnkUserId().substring(0,8) + SystemConstant.THREE_ZERO;// chenxf 2009.7.9 mod 定数置換え		
		String userId000 = sedA002VO.getAnkUserId().substring(0,6) + SystemConstant.THREE_ZERO;
		// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 END
		
		a002Vo.setAnkUserId(userId000);
		
		a002Vo = sedA002Service.getSearchA002VO(a002Vo);		
		
		// MOD BY HUDONG 20090819 FOR SBK-0006100043 END		
		
		// ADD BY HUDONG FOR ITO対応(SECONDの利用停止理由区分第二弾) 20101111 START
			// ・SECONDサービス開始フラグが”１”の場合
		//MOD 2013/12/26 BY Jiangmq GEA2_SECOND SECOND権限制御の修正 Start
			if ("1".equals(a002Vo.getAnkStatusSecondStarted())) {
				// ・取引区分”９”の場合
				if ("9".equals(sedA002StoreVO.getAnkHikiuke())) {
					
					// 取消理由判断を行う
					a002Vo = sedA002Service.getHikiukeA002VO(a002Vo,sedA002StoreVO);					
					
					// ・取引理由コードにSECODN項目が”○”の場合、照会のみ可能
					if ("1".equals(a002Vo.getAnkFlg0())) {
					
						// SECOND利用区分　”　”　・・・・　SECONDの利用は不可　　停止のメッセージ
						if (sedA002StoreVO.getAnkSecondRkbn() == null || "".equals(sedA002StoreVO.getAnkSecondRkbn().trim())) {
							// *** Second利用不可 ********************
							sedA002Service.setMessage(MessageConstant.ERR005);			
							alert = "";			
							request.setAttribute("ALERT",alert);
							acctForm.setUserId("");
							acctForm.setUserPwd("");
							return mapping.findForward("ng");
							// *** Second利用不可 ********************
							
						// SECOND利用区分　”０”　・・・・　SECONDの利用は不可　　停止のメッセージ	
						} else if ("0".equals(sedA002StoreVO.getAnkSecondRkbn())) {
							// *** Second利用不可 ********************
							sedA002Service.setMessage(MessageConstant.ERR005);			
							alert = "";			
							request.setAttribute("ALERT",alert);
							acctForm.setUserId("");
							acctForm.setUserPwd("");
							return mapping.findForward("ng");
							// *** Second利用不可 ********************
							
						// SECOND利用区分　”１”　・・・・　SECONDの利用は可　（WEB申込み、申込内容一覧照会のリンクなし　利用不可）
						} else if ("1".equals(sedA002StoreVO.getAnkSecondRkbn())) {
							sedA002VO.setAnkCanUseWebmousikom("0");
							//2013/12/26 GEA2_SECOND SECOND権限制御 追加
							sedA002VO.setAnkCanUseMousikomisy("0");
						// SECOND利用区分　”２”又は”３”、４、５、６　・・・・　SECONDの利用は可　（WEB申込みのリンク、申込内容一覧照会なし　利用不可）
						} else if ("2".equals(sedA002StoreVO.getAnkSecondRkbn()) || "3".equals(sedA002StoreVO.getAnkSecondRkbn())
								|| SystemConstant.ANKSECONDRKBN_4.equals(sedA002StoreVO.getAnkSecondRkbn())
								|| SystemConstant.ANKSECONDRKBN_5.equals(sedA002StoreVO.getAnkSecondRkbn())
								|| SystemConstant.ANKSECONDRKBN_6.equals(sedA002StoreVO.getAnkSecondRkbn())) {
							sedA002VO.setAnkCanUseWebmousikom("0");
							//2013/12/26 GEA2_SECOND SECOND権限制御 追加
							sedA002VO.setAnkCanUseMousikomisy("0");
						// SECOND利用区分　”９”　・・・・　SECONDの利用は不可　　停止のメッセージ
						} else if ("9".equals(sedA002StoreVO.getAnkSecondRkbn())) {
							// *** Second利用不可 ********************
							sedA002Service.setMessage(MessageConstant.ERR005);			
							alert = "";			
							request.setAttribute("ALERT",alert);
							acctForm.setUserId("");
							acctForm.setUserPwd("");
							return mapping.findForward("ng");
							// *** Second利用不可 ********************
						}						
						
						
					// ・取引理由コードに上記のSECODN項目が”　”の場合、SECONDの利用は不可　　停止のメッセージ
					} else {
						// *** Second利用不可 ********************
						sedA002Service.setMessage(MessageConstant.ERR005);			
						alert = "";			
						request.setAttribute("ALERT",alert);			
						acctForm.setUserId("");
						acctForm.setUserPwd("");
						return mapping.findForward("ng");
						// *** Second利用不可 ********************						
					}					
					
				// ・取引区分”９”以外の場合	
				} else {
					// ・取消日がブランクではない場合
					if (!StringUtil.isEmpty(sedA002StoreVO.getAnkTksymd())) {
						
						// SECONDの利用は不可　　停止のメッセージ
						// *** Second利用不可 ********************
						sedA002Service.setMessage(MessageConstant.ERR005);			
						alert = "";			
						request.setAttribute("ALERT",alert);			
						acctForm.setUserId("");
						acctForm.setUserPwd("");
						return mapping.findForward("ng");
						// *** Second利用不可 ********************
						
					// ・取消日がブランクの場合
					} else {
						// SECOND利用区分　”　”　・・・・　SECONDの利用は不可　　停止のメッセージ
						if (sedA002StoreVO.getAnkSecondRkbn() == null || "".equals(sedA002StoreVO.getAnkSecondRkbn().trim())) {
							// *** Second利用不可 ********************
							sedA002Service.setMessage(MessageConstant.ERR005);			
							alert = "";			
							request.setAttribute("ALERT",alert);			
							acctForm.setUserId("");
							acctForm.setUserPwd("");
							return mapping.findForward("ng");
							// *** Second利用不可 ********************
							
						// SECOND利用区分　”０”　・・・・　SECONDの利用は不可　　停止のメッセージ	
						} else if ("0".equals(sedA002StoreVO.getAnkSecondRkbn())) {
							// *** Second利用不可 ********************
							sedA002Service.setMessage(MessageConstant.ERR005);			
							alert = "";			
							request.setAttribute("ALERT",alert);			
							acctForm.setUserId("");
							acctForm.setUserPwd("");
							return mapping.findForward("ng");
							// *** Second利用不可 ********************
							
						// SECOND利用区分　”１”　・・・・　SECONDの利用は可　（WEB申込みのリンクなし）	
						} else if ("1".equals(sedA002StoreVO.getAnkSecondRkbn())) {
							sedA002VO.setAnkCanUseWebmousikom("0");
						
						// SECOND利用区分　”２”又は”３”、４、５、６　・・・・　SECONDの利用は可　（WEB申込みのリンクあり）　WEB申込み可
						} else if ("2".equals(sedA002StoreVO.getAnkSecondRkbn()) || "3".equals(sedA002StoreVO.getAnkSecondRkbn())
								|| SystemConstant.ANKSECONDRKBN_4.equals(sedA002StoreVO.getAnkSecondRkbn())
								|| SystemConstant.ANKSECONDRKBN_5.equals(sedA002StoreVO.getAnkSecondRkbn())
								|| SystemConstant.ANKSECONDRKBN_6.equals(sedA002StoreVO.getAnkSecondRkbn())) {
							if ("0".equals(sedA002VO.getAnkCanUseWebmousikom())) {
								sedA002VO.setAnkCanUseWebmousikom("2");
							} else {
								sedA002VO.setAnkCanUseWebmousikom(sedA002VO.getAnkCanUseWebmousikom());
							}
							
							//営業支援のDashBoard表示用設定
							if ("3".equals(sedA002StoreVO.getAnkSecondRkbn()) || SystemConstant.ANKSECONDRKBN_5.equals(sedA002StoreVO.getAnkSecondRkbn())) {
								//満了のみ
								sedA002VO.setDashboardOutputFlag("1");
							} else if (SystemConstant.ANKSECONDRKBN_4.equals(sedA002StoreVO.getAnkSecondRkbn()) || SystemConstant.ANKSECONDRKBN_6.equals(sedA002StoreVO.getAnkSecondRkbn())) {
								//すべて
								sedA002VO.setDashboardOutputFlag("2");
							}
						
						// SECOND利用区分　”９”　・・・・　SECONDの利用は不可　　停止のメッセージ
						} else if ("9".equals(sedA002StoreVO.getAnkSecondRkbn())) {
							// *** Second利用不可 ********************
							sedA002Service.setMessage(MessageConstant.ERR005);			
							alert = "";			
							request.setAttribute("ALERT",alert);
							acctForm.setUserId("");
							acctForm.setUserPwd("");
							return mapping.findForward("ng");
							// *** Second利用不可 ********************
						}
						
					}
				}
			// ・SECONDサービス開始フラグが ”1”以外の場合
			} else {
				// SECONDの利用は不可　　停止のメッセージ
				// *** Second利用不可 ********************
				sedA002Service.setMessage(MessageConstant.ERR005);			
				alert = "";			
				request.setAttribute("ALERT",alert);			
				acctForm.setUserId("");
				acctForm.setUserPwd("");
				return mapping.findForward("ng");
				// *** Second利用不可 ********************
			}
			//MOD 2013/12/26 BY Jiangmq GEA2_SECOND SECOND権限制御の修正 End
		// ADD BY HUDONG FOR ITO対応(SECONDの利用停止理由区分第二弾) 20101111 END
				
		String pwdSetDate = sedA002VO.getAnkPwdSetDate();
		
		Hiduke expireSyokiHiduke = new Hiduke(pwdSetDate);

		// MOD BY HUDONG 20090818 FOR SBK-0006100047 START
		//expireSyokiHiduke.addDay(SystemConstant.TERM_SYOKI_PWD);		 // chenxf 2009.7.9 mod 定数置換え
		expireSyokiHiduke.addDay(Integer
				.parseInt(SystemConstantPropertyUtil.getInstance()
						.getPropertyString(SystemConstant.TERM_SYOKI_PWD)));
		// MOD BY HUDONG 20090818 FOR SBK-0006100047 END
		expireSyokiHiduke.addDay(-1);
		// Mod by SunJiaYang for アカウント管理の簡素化 2014/11/19	
		
		String mailPwd = PwdUtil.ConvertToHash(userId,sedA002VO.getAnkEmail(),SystemConstant.ALG_SHA256).trim();
		
		//second+
		//if (userPwd == null || "".equals(userPwd) || ("1".equals(sedA002VO.getAnkPrivilegeUserFlg()) && mailPwd.equals(sedA002VO.getAnkUserPwd()))) {
		if (userPwd == null || "".equals(userPwd) || mailPwd.equals(sedA002VO.getAnkUserPwd()) || "0".equals(sedA002VO.getAnkUserPwdInitFlg())) {
		//second+
			
		// DBのパスワードが１文字未満の場合
			//20170411 Add by ShanYi for 従来SECOND初期パスワード送信対応 Start
			if( (StringUtil.isBlank(sedA002VO.getAnkInitPwdKey()) && userId.compareTo(uiPwd) == 0)	//初期化パスワードキー＝ブランクの場合：入力されたユーザIDとパスワードが同じかを判定
					|| (!StringUtil.isBlank(sedA002VO.getAnkInitPwdKey()) && uiPwd.equals(userId.substring(0,6)+sedA002VO.getAnkInitPwdKey()))	//初期化パスワードキー≠ブランクの場合：入力されたパスワード＝ストアコード + 初期化パスワードキー
					|| mailPwd.equals(sedA002VO.getAnkUserPwd())  
					|| "0".equals(sedA002VO.getAnkUserPwdInitFlg())) { 
			//20170411 Add by ShanYi for 従来SECOND初期パスワード送信対応 End
				// 同じ
// MOD BY SUNJIAYANG FOR S0130037　エラーメッセージ表示内容変更（有効期限等）2013/06/20 start				
				// 当日日付がパスワード有効期間の判定
				if (todayHiduke.isAfter(expireSyokiHiduke)) {
					// 有効期間外					
								
					//if ((sedA002VO.getAnkUserId().length()>8) && (sedA002VO.getAnkUserId().substring(6).compareTo(SystemConstant.THREE_ZERO) == 0)) {  // chenxf 2009.7.9 mod 定数置換え					
						// 親ユーザID

						// パスワード有効期限を超えたため、現在ご利用を停止させて頂いております。SECONDお問い合わせ窓口までご連絡ください。
						
						sedA002Service.setMessage(MessageConstant.ERR001);	// chenxf 2009.7.9 mod 定数置換え
						sedA002Service.setMessage(MessageConstant.ERR002);
						alert = "";
						
						request.setAttribute("ALERT",alert);
						acctForm.setUserId("");
						acctForm.setUserPwd("");
						return mapping.findForward("ng");
						
					/*} else {
						// ユーザID
						
						// パスワード有効期限を超えたため、現在ご利用を停止させて頂いております。御社ご利用責任者様に初期化を依頼ください。

						sedA002Service.setMessage(MessageConstant.ERR002);
						
						alert = "";
						
						request.setAttribute("ALERT",alert);
						acctForm.setUserId("");
						acctForm.setUserPwd("");
						return mapping.findForward("ng");
						
					}*/
// MOD BY SUNJIAYANG FOR S0130037　エラーメッセージ表示内容変更（有効期限等）2013/06/20 end 	
				} else {
					// 有効期間内
					
					this.setSession(userId, sedA002VO, sedA002StoreVO, request,acctForm,response);
					
					if (!"".equals(alert)) {
						
						logService.insertLog("A002", "ログイン", "ログイン", request);
						acctForm.setUserId("");
						acctForm.setUserPwd("");
						return mapping.findForward("ng");
						
					}
					// 20170117 add by ShanYi for SECOND PLUSユーザ異動対応 start
					if(isEmail){
						sedA002VO.setAnkUserId(acctForm.getUserId());
						//支店count取得
						String cnt = sedA002Service.getStoreCntByHontenCd(sedA002VO);
						if(Integer.parseInt(cnt)>0){
							request.getSession().setAttribute("canBusyoUpdate", "1");
						} else {
							request.getSession().setAttribute("canBusyoUpdate", "0");
						}
					} else {
						request.getSession().setAttribute("canBusyoUpdate", "0");
					}
					// 20170117 add by ShanYi for SECOND PLUSユーザ異動対応 end
					logService.insertLog("A002", "ログイン", "ログイン", request);
					
					return mapping.findForward("A003");
					
				}
				
			}
			
		}
		
		// 通常ユーザーが期限切れになる日付を取得
		
		Hiduke expireTujyoHiduke = new Hiduke(pwdSetDate);
		
		// MOD BY HUDONG 20090818 FOR SBK-0006100047 START
		//expireTujyoHiduke.addMonth(SystemConstant.TERM_TUJYO_PWD);  // chenxf 2009.7.9 mod 定数置換え
		expireTujyoHiduke.addMonth(Integer.parseInt(SystemConstantPropertyUtil
				.getInstance().getPropertyString(SystemConstant.TERM_TUJYO_PWD)));
		// MOD BY HUDONG 20090818 FOR SBK-0006100047 END
		
//		expireTujyoHiduke.addDay(-1);
		
		// パスワード期限切れ警告の表示を開始する日を取得
		
		Hiduke alertStartHiduke = new Hiduke(expireTujyoHiduke);
		
		alertStartHiduke.addDay(10 * -1);
// MOD BY SUNJIAYANG FOR S0130037　エラーメッセージ表示内容変更（有効期限等）2013/06/20 start			
		// 通常ユーザーのパスワード切れチェック
		if (todayHiduke.isAfter(expireTujyoHiduke)) {
			// 有効期間外
			// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 START					
			//if ((sedA002VO.getAnkUserId().length()>8) && (sedA002VO.getAnkUserId().substring(6).compareTo(SystemConstant.THREE_ZERO) == 0)) { // chenxf 2009.7.9 mod 定数置換え
			// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 END	
				// 親ユーザID
				
				// パスワード有効期限を超えたため、現在ご利用を停止させて頂いております。SECONDお問い合わせ窓口までご連絡ください。

				sedA002Service.setMessage(MessageConstant.ERR001);
				sedA002Service.setMessage(MessageConstant.ERR002);
				acctForm.setUserId("");
				acctForm.setUserPwd("");
				return mapping.findForward("ng");
				
			/*} else {
				// ユーザID
				
				// パスワード有効期限を超えたため、現在ご利用を停止させて頂いております。御社ご利用責任者様に初期化を依頼ください。

				sedA002Service.setMessage(MessageConstant.ERR002);
				acctForm.setUserId("");
				acctForm.setUserPwd("");
				return mapping.findForward("ng");
				
			}*/
			
		}
// MOD BY SUNJIAYANG FOR S0130037　エラーメッセージ表示内容変更（有効期限等）2013/06/20 end			
		// 有効期間内
		// パスワードの期限切れまでの日数を算出
		
		long diff = (expireTujyoHiduke.getTime().getTime() - todayHiduke.getTime().getTime()) / 1000 / 60 / 60 / 24 ;
		
		// MOD BY HUDONG 20090818 FOR SBK-0006100047 START
		//if (diff <= SystemConstant.TERM_ALERT_PWD) {	  // chenxf 2009.7.9 mod 定数置換え
		if (diff <= Integer.parseInt(SystemConstantPropertyUtil.getInstance()
				.getPropertyString("TERM_ALERT_PWD"))) {
		// MOD BY HUDONG 20090818 FOR SBK-0006100047 END
			
			// 算出した日数が10日以下

			// パスワードの期限切れまでの警告を表示する
//			alert = SystemConstantMessage.getPropertyString("ONLOADA0021") + expireTujyoHiduke.getHidukeString("/") + SystemConstantMessage.getPropertyString("ONLOADA0022");
			alert = addAppMessage(MessageConstant.MSG005,new String[] { expireTujyoHiduke.getHidukeString("/") }); // chenxf 2009.7.9 mod 定数置換え
			
			//request.setAttribute("ALERT",alert);
			request.getSession().setAttribute("ALERT",alert);
			isDiff = true;
					
		}
		
		// ADD BY JIANGYUN FOR ユーザーID存在判定 20100302 START	
		if (bUserIdL == true) { // userIdの桁数:11
			alert = addAppMessage(MessageConstant.MSG007,new String[] { acctForm.getUserId() });
			request.getSession().setAttribute("RELOGIN", "1");
			request.setAttribute("ALERT", alert);
		} else {
			request.getSession().removeAttribute("RELOGIN");
		}
		// ADD BY JIANGYUN FOR ユーザーID存在判定 20100302 END
			
		if (!"".equals(alert)) {
			if (isDiff) {
				this.setSession(userId, sedA002VO, sedA002StoreVO, request,acctForm,response);
				logService.insertLog("A002", "ログイン", "ログイン", request);
			}
			
			//mode2==spe then not execute
			if (!"SPE".equals(mode2)) {
				
				// ADD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 START
				if (bUserIdL == true) { // userIdの桁数:11
					this.setSession(userId, sedA002VO, sedA002StoreVO, request,acctForm,response);
					acctForm.setUserId("");
					acctForm.setUserPwd("");
					return mapping.findForward("ng");
				}
				// ADD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 START				
			}			
		}
		
		this.setSession(userId, sedA002VO, sedA002StoreVO, request,acctForm,response);
		
		// 20170117 add by ShanYi for SECOND PLUSユーザ異動対応 start
		//パスワードAESCODEを更新する。
		sedA002VO.setAnkUserAESPwd(PwdUtil.encryptB64(acctForm.getUserPwd()).trim());
		sedA002Service.updateAnkUserAESPwd(sedA002VO);
		if(isEmail){
			sedA002VO.setAnkUserId(acctForm.getUserId());
			//支店count取得
			String cnt = sedA002Service.getStoreCntByHontenCd(sedA002VO);
			if(Integer.parseInt(cnt)>0){
				request.getSession().setAttribute("canBusyoUpdate", "1");
			} else {
				request.getSession().setAttribute("canBusyoUpdate", "0");
			}
		} else {
			request.getSession().setAttribute("canBusyoUpdate", "0");
		}
		// 20170117 add by ShanYi for SECOND PLUSユーザ異動対応 end
		

		logService.insertLog("A002", "ログイン", "ログイン", request);
		String canUseToriaduKkai = (String) request.getSession().getAttribute("canUseToriaduKkai");
		if ("SPE".equals(mode2) && isDiff2 == false) {
			
			request.getSession().setAttribute("storeFlg", "1");
			
			//set alert into to session
			request.getSession().removeAttribute("A007_Alert");
			request.getSession().setAttribute("A007_Alert", alert);
			
			// ユーザ情報を取得する
			
			// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 START
			//String storeCd = userId;
			
			// ストアコードにユーザIDをなる。
			//sedA002StoreVO.setAnkStrCd(storeCd.substring(0,8));

			String storeCd = sedA002VO.getAnkUserId();
			sedA002StoreVO.setAnkStrCd(storeCd.substring(0,6));
			// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 END
			
			
			// ストアコードを取得する
			sedA002StoreVO = sedStoreService.getSerachStoreVO(sedA002StoreVO);
			
			List sedA002StoreVOList = sedStoreService.getSerachList(sedA002StoreVO);
			if (sedA002StoreVO.getAnkHontenCd() == null) {
				sedA002StoreVO.setAnkHontenCd(storeCd.substring(0, 8));
				if (sedA002StoreVOList == null || sedA002StoreVOList.size() == 0 || sedA002StoreVOList.size() == 1) {
					request.getSession().setAttribute("storeFlg", "0");
				}
			}else{
				if (sedA002StoreVO.getAnkHontenCd() != null && !"".equals(sedA002StoreVO.getAnkHontenCd()) && !sedA002StoreVO.getAnkHontenCd().equals(storeCd.substring(0, 8))) {
					request.getSession().setAttribute("storeFlg", "0");
				} else if (!SystemConstant.THREE_ZERO.equals(storeCd.substring(8)) 	// chenxf 2009.7.9 mod 定数置換え
						&& sedA002StoreVO.getAnkHontenCd().equals(storeCd.substring(0, 8)) 
						&& !"1".equals(canUseToriaduKkai)) {
					request.getSession().setAttribute("storeFlg", "0");
				}else{
					if (sedA002StoreVOList == null || sedA002StoreVOList.size() == 0 || sedA002StoreVOList.size() == 1) {
						request.getSession().setAttribute("storeFlg", "0");
					}
				}
				
			}			

			
			request.getSession().setAttribute("seirino", seirino);
			
			request.getSession().setAttribute("mosymd", mosymd);
			
			request.getSession().setAttribute("moshms", moshms);
			
			return mapping.findForward("A007");
			
		}

	
		
		if ("SPE".equals(mode2)) {
			
			request.getSession().setAttribute("storeFlg", "1");
			
			// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 START
			// ユーザ情報を取得する
			//String storeCd = userId;
			String storeCd = sedA002VO.getAnkUserId();
			
			// ストアコードにユーザIDをなる。
			//sedA002StoreVO.setAnkStrCd(storeCd.substring(0,8));
			sedA002StoreVO.setAnkStrCd(storeCd.substring(0,6));
			
			// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 END
			

			
			// ストアコードを取得する
			sedA002StoreVO = sedStoreService.getSerachStoreVO(sedA002StoreVO);

			List sedA002StoreVOList = sedStoreService.getSerachList(sedA002StoreVO);
			if (sedA002StoreVO.getAnkHontenCd() == null) {
				sedA002StoreVO.setAnkHontenCd(storeCd.substring(0, 8));
				if (sedA002StoreVOList == null || sedA002StoreVOList.size() == 0 || sedA002StoreVOList.size() == 1) {
					request.getSession().setAttribute("storeFlg", "0");
				}
			}else{
				if (sedA002StoreVO.getAnkHontenCd() != null && !"".equals(sedA002StoreVO.getAnkHontenCd()) && !sedA002StoreVO.getAnkHontenCd().equals(storeCd.substring(0, 8))) {
					request.getSession().setAttribute("storeFlg", "0");
				} else if (!SystemConstant.THREE_ZERO.equals(storeCd.substring(8)) 	// chenxf 2009.7.9 mod 定数置換え
						&& sedA002StoreVO.getAnkHontenCd().equals(storeCd.substring(0, 8)) 
						&& !"1".equals(canUseToriaduKkai)) {
					request.getSession().setAttribute("storeFlg", "0");
				}else{
					if (sedA002StoreVOList == null || sedA002StoreVOList.size() == 0 || sedA002StoreVOList.size() == 1) {
						request.getSession().setAttribute("storeFlg", "0");
					}
				}
				
			}
			
			// テーブル名前のリスト
			List<String> tableNameList2 = new ArrayList<String>();
			
			tableNameList2.add(SystemConstant.TB_WEBMAOWUSHIKOMITAIYAOU);
			
			tableFlag = secondService.IsDBEnale(tableNameList2);		
			
			if (tableFlag == 0){
				// テーブル利用不可能能の場合
				
				alert2 = "onload=\"javascript:popUpWindow(\'store.do?mode=NG\',\'900\',\'650\',1,0,0,1,0,1,10,10)\"";
				
				request.setAttribute("ALERT",alert2);
				
			}
			
			return mapping.findForward("menu");
			
		}


		
		return mapping.findForward("success");
		
	}
	
	/**
	 * メニュー　サービス
	 */
	private void setSession(String userId, A002VO sedA002VO, A002VO sedA002StoreVO, HttpServletRequest request,A002Form acctForm,HttpServletResponse response) {
		
		// ストアユーザーIDをCookiesに保存するロジック
		String cookie_userid = "";
		if ("1".equals(acctForm.getSaveUserIDFlg())) {
			if ("1".equals(request.getSession().getAttribute("login_is_email"))) {
				cookie_userid = (String) request.getSession().getAttribute("login_email");
			} else {
				cookie_userid = userId;
			}
		} else {
			cookie_userid = "";
		}		
		Cookie cookie = new Cookie("storeUserId",cookie_userid);
		cookie.setPath("/");
		cookie.setMaxAge(365*24*60*60);
		response.addCookie(cookie);		
		
		request.getSession().setAttribute("userId", userId);
		
		// ユーザ名
		if (sedA002VO.getKnjUserName() == null) {
			sedA002VO.setKnjUserName("");
		}
		request.getSession().setAttribute("UserName", StringUtil.trimAll(sedA002VO.getKnjUserName()));
		// ストアコード
		if (sedA002VO.getAnkStrCd() == null) {
			sedA002VO.setAnkStrCd("");
		}
		request.getSession().setAttribute("StoreCode", sedA002StoreVO.getAnkStrCd());
		
		//ユーザ ストアコード
		request.getSession().setAttribute("userStoreCode", sedA002StoreVO.getAnkStrCd());
		
		// ストア名称
		request.getSession().setAttribute("StoreName", sedA002StoreVO.getKnjStrNamN());
		
		// メールアドレス
		if (sedA002VO.getAnkEmail() == null) {
			sedA002VO.setAnkEmail("");
		}		
		request.getSession().setAttribute("UserEmail", sedA002VO.getAnkEmail());

		// ADD BY WangAi FOR GEA_SECOND改善 START
		// メールアドレス２
		if (sedA002VO.getAnkEmailExtrA() == null) {
			sedA002VO.setAnkEmailExtrA("");
		}
		request.getSession().setAttribute("UserEmail2", sedA002VO.getAnkEmailExtrA());
		// ADD BY WangAi FOR GEA_SECOND改善 END
		
		// ストア利用区分
		if (sedA002StoreVO.getAnkSecondRkbn() == null) {
			sedA002StoreVO.setAnkSecondRkbn("");
		}
		request.getSession().setAttribute("SecondRKbn", sedA002StoreVO.getAnkSecondRkbn());
		// 支払予定実績照会
		if (sedA002VO.getAnkCanUsePaymentPlan() == null) {
			sedA002VO.setAnkCanUsePaymentPlan("");
		}
		request.getSession().setAttribute("CanUsePay", sedA002VO.getAnkCanUsePaymentPlan());
		// 担当者一括メンテナンス
		if (sedA002VO.getAnkCanUseInchargeModify() == null) {
			sedA002VO.setAnkCanUseInchargeModify("");
		}
		request.getSession().setAttribute("CanUseMdfy", sedA002VO.getAnkCanUseInchargeModify());
		// 契約内容照会
		if (sedA002VO.getAnkCanUseShiharaisyo() == null) {
			sedA002VO.setAnkCanUseShiharaisyo("");
		}
		request.getSession().setAttribute("CanUseShiharai", sedA002VO.getAnkCanUseShiharaisyo());
		// 申込内容一覧照会
		if (sedA002VO.getAnkCanUseMousikomisy() == null) {
			sedA002VO.setAnkCanUseMousikomisy("");
		}
		request.getSession().setAttribute("CanUseMousikomi", sedA002VO.getAnkCanUseMousikomisy());
		// ＷＥＢ申込利用
		if (sedA002VO.getAnkCanUseWebmousikom() == null) {
			sedA002VO.setAnkCanUseWebmousikom("");
		}
		request.getSession().setAttribute("CanUseWebMousikomi", sedA002VO.getAnkCanUseWebmousikom());
		// 起動メニュー制御（SanyoAgent)
		request.getSession().setAttribute("SanyoAgent", "0");
		// ストアレコード区分 初期情報画面で000ユーザは担当者名編集不可です。
		if (sedA002VO.getAnkStoreFlag() == null) {
			sedA002VO.setAnkStoreFlag("");
		}
		request.getSession().setAttribute("ankStoreFlag", sedA002VO.getAnkStoreFlag());
		// ストア区分
		if ("1".equals(sedA002VO.getAnkCanUseToriadukai())){
			request.getSession().setAttribute("canUseToriaduKkai", "1");
		}else{
			request.getSession().setAttribute("canUseToriaduKkai", "0");
		}
		// Mod by sunjiayang 2014/07/29 for GEA3-SECOND No.6:契約照会のCSV出力 Start
		// 特殊なユーザIDの判断
		request.getSession().setAttribute("isSpecialUser", "0");
		// Mod by sunjiayang 2014/07/29 for GEA3-SECOND No.6:契約照会のCSV出力 End
		// 社員判断		
		request.getSession().setAttribute("isUser", "0");
		
		// 本店区分
		
		if (sedA002StoreVO.getAnkHontenCd() == null) {
			
			sedA002StoreVO.setAnkHontenCd("");
			
		}
		
		//本店コード
		if (sedA002StoreVO.getAnkHontenCd() == null || "".equals(sedA002StoreVO.getAnkHontenCd())) {
			
			request.getSession().setAttribute("ankHontenCd", sedA002StoreVO.getAnkStrCd());
			
		} else {
			
			request.getSession().setAttribute("ankHontenCd", sedA002StoreVO.getAnkHontenCd());
			
		}
		
		// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 START
		//if (SystemConstant.THREE_ZERO.equals(userId.substring(8)) 			// chenxf 2009.7.9 mod 定数置換え
		//		&& userId.substring(0, 8).equals((String)request.getSession().getAttribute("ankHontenCd"))) {
		if (SystemConstant.THREE_ZERO.equals(sedA002VO.getAnkUserId().substring(6)) 			// chenxf 2009.7.9 mod 定数置換え
				&& sedA002VO.getAnkUserId().substring(0, 6).equals((String)request.getSession().getAttribute("ankHontenCd"))) {
	   //  MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 END	
			request.getSession().setAttribute("isHontenAgent", "1");
			
		} else {
			
			request.getSession().setAttribute("isHontenAgent", "0");
			
		}
		
		//ADD 2013/11/14 Jiangmq For GEA2_SECOND-ログイン制御 Start
		//ログインの場合、データを取得した、CACHEへ保存する
		SecondService secondService = (SecondService)getService("SECOND_SERVICE", request);
		
		secondService.getCacheDataFromDB(sedA002StoreVO.getAnkStrCd(), String.valueOf(request.getSession().getAttribute("userId")));
		
		// Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする Start
		// 法人格情報を取得した、CACHEへ保存する
		secondService.getCropCacheDataFromDB(sedA002StoreVO.getAnkStrCd(), String.valueOf(request.getSession().getAttribute("userId")));
		// Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする End
		
		//ログインの場合、AJAXチェック用のtokenを取得する
		String tokenId = AjaxTokenCheck.getTokenId(userId);
		
		//取得したtokenをsessionにセットする
		request.getSession().setAttribute(SystemConstant.AJAX_TOKEN_ID, tokenId);
		
		//日本GEからの案内情報を取得する
		GuideInfoVO guideInfoVO = secondService.getGuideInfo(sedA002StoreVO.getAnkStrCd());
		
		//画面の案内情報をセットする
		request.getSession().setAttribute(SystemConstant.GUIDE_INFO_MESSAGE, guideInfoVO.getFormatMessage());
		request.getSession().setAttribute(SystemConstant.GUIDE_INFO_PHOTO, guideInfoVO.getPhotoFilePath());
		request.getSession().setAttribute(SystemConstant.GUIDE_INFO_HYOUJIFLG, guideInfoVO.getHyujiFlg());
		
		//取引区分
		request.getSession().setAttribute("ankHikiuke", sedA002StoreVO.getAnkHikiuke());
		//SECONDサービスが稼働状態
		request.getSession().setAttribute("ankStatusSecondStarted", sedA002StoreVO.getAnkStatusSecondStarted());
		//営業支援のDashBoard表示
		request.getSession().setAttribute("dashboardOutputFlag", sedA002VO.getDashboardOutputFlag());
		//ADD 2013/11/14 Jiangmq For GEA2_SECOND-ログイン制御 End
		//Add by SunJiaYang for アカウント管理の簡素化 2014/11/19 Start
		//SECOND+フラグ
		request.getSession().setAttribute("ankAcars", sedA002VO.getAnkAcars());
		//ログインフラグ
		String mailPwd = "";
		try {
			mailPwd = PwdUtil.ConvertToHash(userId,sedA002VO.getAnkEmail(),SystemConstant.ALG_SHA256).trim();
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		if("1".equals(sedA002VO.getAnkAcars()) && mailPwd.equals(sedA002VO.getAnkUserPwd())){
			request.getSession().setAttribute("ankUserPwdInitFlg", "1");
		} else {
			request.getSession().setAttribute("ankUserPwdInitFlg", "0");
		}
		
		//Add by SunJiaYang for アカウント管理の簡素化 2014/11/19 End
		
		//Add by Mengdehe for 管理者権限 2015/06/02 Start
		request.getSession().setAttribute("ankAdminFlg", sedA002VO.getAnkAdminFlg());

		request.getSession().setAttribute("UseridNum", userId.substring(userId.length()-3));
		//Add by Mengdehe for 管理者権限 2015/06/02 End
		// second+
		// GUP form display flag
		String rkbn = sedA002StoreVO.getAnkSecondRkbn() == null ? ""
				: sedA002StoreVO.getAnkSecondRkbn().trim();
		// 満了予定契約Serviceの宣言
		EOTGridListService eotGridListService = (EOTGridListService) getService(
				"EOTGRIDLIST_SERVICE", request);
		// mod 2015/06/02 Jiangmq for GUP
		logger.info("------GUP dispplay-------");
		logger.info("store code: " + sedA002StoreVO.getAnkStrCd());
		logger.info("user id: " + sedA002VO.getAnkUserId());
		logger.info("store GUP FLAG: " + sedA002StoreVO.getGupStoreFlg());
		logger.info("user GUP FLAG: " + sedA002VO.getAnkUserGupFlg());
		logger.info("second KBN IN 3-6: " + rkbn);
		logger.info("user AnkCanUseShiharaisyo FLAG: " + sedA002VO.getAnkCanUseShiharaisyo());
		if ("1".equals(sedA002StoreVO.getGupStoreFlg())) {
			List eotGridList = eotGridListService.getEotGridList(sedA002StoreVO.getAnkStrCd(), "GUP");
			
			logger.info("data count: " +( eotGridList == null ? 0 : eotGridList.size()));
			
			if ((SystemConstant.ANKSECONDRKBN_3.equals(rkbn)
							|| SystemConstant.ANKSECONDRKBN_4.equals(rkbn)
							|| SystemConstant.ANKSECONDRKBN_5.equals(rkbn) || SystemConstant.ANKSECONDRKBN_6
								.equals(rkbn))
					&& "1".equals(sedA002VO.getAnkCanUseShiharaisyo())
					&& (eotGridList != null && eotGridList.size() > 0)) {
				
				request.getSession().setAttribute("ManryoLinkDisplayFlg", "1");
				
				if ("1".equals(sedA002VO.getAnkUserGupFlg())) {
					request.getSession().setAttribute("GUPData", eotGridList);
					request.getSession().setAttribute("gupDisplayFlg", "1");
				} else {
					request.getSession().setAttribute("GUPData", eotGridList);
					request.getSession().setAttribute("gupDisplayFlg", "0");
				}
			} else {
				request.getSession().removeAttribute("GUPData");
				request.getSession().setAttribute("gupDisplayFlg", "0");
			}
		} else {
			request.getSession().removeAttribute("GUPData");
			request.getSession().setAttribute("gupDisplayFlg", "0");
		}
		//子取扱店選択する時使用
		request.getSession().setAttribute("CanUseMousikomi_Login", request.getSession().getAttribute("CanUseMousikomi"));
		request.getSession().setAttribute("CanUseWebMousikomi_Login", request.getSession().getAttribute("CanUseWebMousikomi"));
	}
	
	//Add by SunJiaYang for アカウント管理の簡素化 2014/11/10 Start
	/**
	 * ログインタイプのチェック
	 * 0：メール
	 * 1：ユーザID
	 */
	private String loginTypeChk(String userInput){
		String type = "";
		Pattern p = Pattern.compile("^([a-z0-9A-Z]+[-|_|\\.]?)+[a-z0-9A-Z]@([a-z0-9A-Z-]+(-[a-z0-9A-Z]+)?\\.)+[a-zA-Z]{2,}$");
		if(userInput!=null && !"".equals(userInput)){
			if(p.matcher(userInput).matches()){
				type = "0";
			} else {
				type = "1";
			}
		}
		return type;
	}
	//Add by SunJiaYang for アカウント管理の簡素化 2014/11/10 End

}
