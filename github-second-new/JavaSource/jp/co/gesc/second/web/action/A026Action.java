//Classification: GE Confidential
package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A026Service;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.valueobject.A026VO01;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.web.form.A026Form;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
/**
*
* File Name: A026Action.java (【WEB申込】（申込担当）アクション)
*　　　　 
* Created: 2008/7/9
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:35:03 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/9		TengXiaoJun		新規作成
*	2.0		2009/9/18		WANGZHEN		電話申込（担当者情報確認）
*	3.0		2012/4/11		HUDONG			S0120006（WEB申込－取扱店担当者の追加）
*   4.0     2016/08/05      LiuChong        AutoComplete
**/
public class A026Action extends BaseAction {
	
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
			
		//タイプの転換を強制します
		A026Form actForm = (A026Form)form;
		A026Service a026Service = (A026Service)getService("A026_SERVICE", request);
		A026VO01 a026vo01 = actForm.getA026vo01();
		ActionForward forward = new ActionForward();
		String className = getClass().getName();
		
		//契約内容一覧照会
		a026vo01.setCanUseShiharai((String)request.getSession().getAttribute("CanUseShiharai"));
		
		//logServiceの宣言
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);
		
		//メニューからのリンク
		if ("INI".equals(actForm.getMode())) {
			logger.debug(className + " going into " + actForm.getMode());	
			
			if ("1".equals((String)request.getParameter("viewFlag"))) {
				return mapping.findForward("success1");
			}

			//担当者情報確認A026Form（actForm）を初期化する。
			HttpSession session = request.getSession();
			//　2016/08/05 add by LiuChong for AutoComplete Start
			List autoComList = null;
			StringBuffer sBufName = new StringBuffer();
			StringBuffer sBufNameMail = new StringBuffer();
			String storeCode = (String)request.getSession().getAttribute("StoreCode");
			String ankacars = (String) request.getSession().getAttribute("ankAcars");
			//　2016/08/05 add by LiuChong for AutoComplete End
			
			// MOD BY WANGZHEN FOR 電話申込（担当者情報確認） START
			// WEB申込の場合
			if (SystemConstant.ANKUKEHOU_WEB.equals(a026vo01.getAnkUkehou())) {
				a026vo01.setUserId((String)session.getAttribute("userId"));
				a026vo01 = a026Service.getUserInfo(a026vo01);
				//　2016/08/05 add by LiuChong for AutoComplete Start
				autoComList = a026Service.getAutoComList(storeCode);
				
				for (int i=0; i < autoComList.size(); i++) {
					if (autoComList.size() == 1) {
						A026VO01 a026VO01_st = (A026VO01)autoComList.get(i);
						sBufName.append(a026VO01_st.getUserName());
						sBufNameMail.append(a026VO01_st.getUserName());
						sBufNameMail.append(":");
						sBufNameMail.append(a026VO01_st.getUserMail());
						sBufNameMail.append(":");
						sBufNameMail.append(a026VO01_st.getUserId());
						sBufNameMail.append(":");
						sBufNameMail.append(a026VO01_st.getUserMail2());
						sBufNameMail.append(":");
						sBufNameMail.append(a026VO01_st.getAnkJudgeResultNotice());
					} else {
						A026VO01 a026VO01_st = (A026VO01)autoComList.get(i);
						sBufName.append(a026VO01_st.getUserName());
						sBufNameMail.append(a026VO01_st.getUserName());
						sBufNameMail.append(":");
						sBufNameMail.append(a026VO01_st.getUserMail());
						sBufNameMail.append(":");
						sBufNameMail.append(a026VO01_st.getUserId());
						sBufNameMail.append(":");
						sBufNameMail.append(a026VO01_st.getUserMail2());
						sBufNameMail.append(":");
						sBufNameMail.append(a026VO01_st.getAnkJudgeResultNotice());
						sBufNameMail.append(";");
						sBufName.append(";");
					}
				}
				//　2016/08/05 add by LiuChong for AutoComplete End
				
				// メールアドレスが取得できなかった場合
				if (a026vo01.getUserMail() == null || a026vo01.getUserMail().trim().length() < 1) {
					addBusinessMessage(request, MessageConstant.ERR042);
					a026vo01.setCanPress("0");				
				} else {
					a026vo01.setCanPress("1");
				}
				a026vo01.setUserMailInit(a026vo01.getUserMail());
				a026vo01.setUserMail2Init(a026vo01.getUserMail2());
				a026vo01.setAnkUkehou(SystemConstant.ANKUKEHOU_WEB);			
				//Second利用を判断して、契約書出力可能フラグを設定する。
				String secondRKbn = (String)request.getSession().getAttribute("SecondRKbn");
				if ("2".equals(secondRKbn)) {
					a026vo01.setAnkContractOutputFlg("0");
				} else if ("3".equals(secondRKbn) || SystemConstant.ANKSECONDRKBN_4.equals(secondRKbn)
						|| SystemConstant.ANKSECONDRKBN_5.equals(secondRKbn)
						|| SystemConstant.ANKSECONDRKBN_6.equals(secondRKbn)) {
					a026vo01.setAnkContractOutputFlg("1");
				}

			//　電話申込の場合
			} else {
				//　2016/08/05 add by LiuChong for AutoComplete Start
				autoComList = a026Service.getAutoComListSales(storeCode, (String)request.getSession().getAttribute("ankHontenCd"));
				
				for (int i=0; i < autoComList.size(); i++) {
					if (autoComList.size() == 1) {
						A026VO01 a026VO01_st = (A026VO01)autoComList.get(i);
						sBufName.append(a026VO01_st.getUserName());
						sBufNameMail.append(a026VO01_st.getUserName());
						sBufNameMail.append(":");
						sBufNameMail.append(a026VO01_st.getUserMail());
						sBufNameMail.append(":");
						sBufNameMail.append(a026VO01_st.getUserId());
					} else {
						A026VO01 a026VO01_st = (A026VO01)autoComList.get(i);
						sBufName.append(a026VO01_st.getUserName());
						sBufNameMail.append(a026VO01_st.getUserName());
						sBufNameMail.append(":");
						sBufNameMail.append(a026VO01_st.getUserMail());
						sBufNameMail.append(":");
						sBufNameMail.append(a026VO01_st.getUserId());
						sBufName.append(";");
					}
				}
				//　2016/08/05 add by LiuChong for AutoComplete End
				
				// セッションから社員ｺｰﾄﾞと社員名称を取得して、VOにセットする
				a026vo01.setUserId((String)session.getAttribute("userId"));
				a026vo01.setUserName((String)session.getAttribute("UserName"));
				// 「次へ」ボタンは押す可能になる。
				a026vo01.setCanPress("1");
				// 受付方法のﾃﾞﾌｫﾙﾄ値を設定する。
				actForm.setAnkUkehou(a026vo01.getAnkUkehou());	
				// 契約書出力可能フラグ
				a026vo01.setAnkContractOutputFlg("1");
			}
			// MOD BY WANGZHEN FOR 電話申込（担当者情報確認） END
			
			a026vo01.setStoreCode((String)request.getSession().getAttribute("StoreCode"));
			a026vo01.setStoreName((String)request.getSession().getAttribute("StoreName"));
			a026vo01.setCanUseMdfy((String)request.getSession().getAttribute("CanUseMdfy"));
			a026vo01.setCanUseMousikomi((String)request.getSession().getAttribute("CanUseMousikomi"));
			a026vo01.setCanUseShiharai((String)request.getSession().getAttribute("CanUseShiharai"));
			a026vo01.setCanUseWebMousikomi((String)request.getSession().getAttribute("CanUseWebMousikomi"));
	    	// ADD BY HUDONG 2012/04/23 START
			// お取扱店担当者の初期化
			//　2016/08/05 add by LiuChong for AutoComplete Start
			if (SystemConstant.ANKUKEHOU_MAIL.equals(ankacars) && SystemConstant.ANKUKEHOU_WEB.equals(a026vo01.getAnkUkehou())) {
				a026vo01.setStoreUserName((String)session.getAttribute("UserName"));
			} else {
			//　2016/08/05 add by LiuChong for AutoComplete End
				a026vo01.setStoreUserName("");
			//　2016/08/05 add by LiuChong for AutoComplete Start
			}
			//　2016/08/05 add by LiuChong for AutoComplete End
			a026vo01.setUkeYear("");
			a026vo01.setUkeMonth("");
			a026vo01.setUkeMinute("");
			a026vo01.setUkeHour("");
			a026vo01.setUkeDay("");
			// ADD BY HUDONG 2012/04/23 END
			request.getSession().removeAttribute("A028Data");
			
			//　2016/08/05 add by LiuChong for AutoComplete Start
			actForm.setAnkacars(ankacars);
			actForm.setAutoComName(sBufName.toString());
			actForm.setAutoComNameMail(sBufNameMail.toString());
			request.getSession().setAttribute("autoComName", sBufName.toString());
			request.getSession().setAttribute("autoComNameMail", sBufNameMail.toString());
			//　2016/08/05 add by LiuChong for AutoComplete End
			actForm.setA026vo01(a026vo01);
			logger.debug(className + " going out " + actForm.getMode());
			forward = mapping.findForward("success1");
		}
		else if("NEX".equals(actForm.getMode())){
			logger.debug(className + " going into " + actForm.getMode());					
			//userAgentをセッションにセットする。
			request.getSession().setAttribute("userAgent", a026vo01.getUserAgent());
			logger.debug("userAgent:" + a026vo01.getUserAgent());
			//SecondVO secondvo = new SecondVO();	//FindBug 対応　chenxf 2009/09/15
			SecondService secondService = (SecondService)getService("SECOND_SERVICE", request);
			
			/**テーブルフラグ変数
			 * tableFlag = 1	テーブル利用可能
			 * tableFlag = 0	テーブル利用不可能
			 */
			int tableFlag;							
			
			//テーブル名前のリスト
			List tableNameList = new ArrayList();
			tableNameList.add(SystemConstant.TB_WEBMAOWUSHIKOMITAIYAOU);
			
			tableFlag = secondService.IsDBEnale(tableNameList);
			
			a026vo01.setTableFlag(tableFlag);
			
			// ADD BY WANGZHEN FOR 電話申込（担当者情報確認） START
			//　電話申込の場合
			// DEL BY HUDONG 20120411 FOR S0120006 START
			// WEB申込と電話申込の場合、取扱店担当者をチェックする必要がある
			// if (!SystemConstant.ANKUKEHOU_WEB.equals(a026vo01.getAnkUkehou())) {
			// DEL BY HUDONG 20120411 FOR S0120006 END
				// 入力チェックを行う
				A026VO01 a026vo01_CHK = actForm.getA026vo01();
				a026vo01_CHK = a026Service.checkInput(a026vo01);
				if ("1".equals(a026vo01_CHK.getErrFlag())) {
					// 担当者情報確認に戻る
					return mapping.findForward("success1");
				}
			// DEL BY HUDONG 20120411 FOR S0120006 START
			// }
			// DEL BY HUDONG 20120411 FOR S0120006 END
			// ADD BY WANGZHEN FOR 電話申込（担当者情報確認） END
			
			//テーブル利用不可能能の場合
			if (tableFlag == 0){
				return mapping.findForward("dbUnable");
			}
			
			forward = mapping.findForward("success2");	
			logger.debug(className + " going out " + actForm.getMode());
			logService.updateLog("A026", "WEB申込(申込担当)", "次へ", request);
		}
		else if("MENUINI".equals(actForm.getMode())) {
			logger.debug(className + " going into " + actForm.getMode());

			actForm.setA027vo01(new A027VO01());
		
			if ("1".equals((String)request.getParameter("viewFlag"))) {
				return mapping.findForward("success1");
			}

			//担当者情報確認A026Form（actForm）を初期化する。
			HttpSession session = request.getSession();
			//　2016/08/05 add by LiuChong for AutoComplete Start
			List autoComList = null;
			StringBuffer sBufName = new StringBuffer();
			StringBuffer sBufNameMail = new StringBuffer();
			String storeCode = (String)request.getSession().getAttribute("StoreCode");
			String ankacars = (String) request.getSession().getAttribute("ankAcars");
			//　2016/08/05 add by LiuChong for AutoComplete End
			
			// MOD BY WANGZHEN FOR 電話申込（担当者情報確認） START
			// WEB申込の場合
			if (SystemConstant.ANKUKEHOU_WEB.equals(a026vo01.getAnkUkehou())) {
				a026vo01.setUserId((String)session.getAttribute("userId"));
				a026vo01 = a026Service.getUserInfo(a026vo01);
				//　2016/08/05 add by LiuChong for AutoComplete Start
				autoComList = a026Service.getAutoComList(storeCode);
				
				for (int i=0; i < autoComList.size(); i++) {
					if (autoComList.size() == 1) {
						A026VO01 a026VO01_st = (A026VO01)autoComList.get(i);
						sBufName.append(a026VO01_st.getUserName());
						sBufNameMail.append(a026VO01_st.getUserName());
						sBufNameMail.append(":");
						sBufNameMail.append(a026VO01_st.getUserMail());
						sBufNameMail.append(":");
						sBufNameMail.append(a026VO01_st.getUserId());
						sBufNameMail.append(":");
						sBufNameMail.append(a026VO01_st.getUserMail2());
						sBufNameMail.append(":");
						sBufNameMail.append(a026VO01_st.getAnkJudgeResultNotice());
					} else {
						A026VO01 a026VO01_st = (A026VO01)autoComList.get(i);
						sBufName.append(a026VO01_st.getUserName());
						sBufNameMail.append(a026VO01_st.getUserName());
						sBufNameMail.append(":");
						sBufNameMail.append(a026VO01_st.getUserMail());
						sBufNameMail.append(":");
						sBufNameMail.append(a026VO01_st.getUserId());
						sBufNameMail.append(":");
						sBufNameMail.append(a026VO01_st.getUserMail2());
						sBufNameMail.append(":");
						sBufNameMail.append(a026VO01_st.getAnkJudgeResultNotice());
						sBufNameMail.append(";");
						sBufName.append(";");
					}
				}
				//　2016/08/05 add by LiuChong for AutoComplete End
				
				// メールアドレスが取得できなかった場合
				if (a026vo01.getUserMail() == null || a026vo01.getUserMail().trim().length() < 1) {
					addBusinessMessage(request, MessageConstant.ERR042);
					a026vo01.setCanPress("0");				
				} else {
					a026vo01.setCanPress("1");
				}
				a026vo01.setUserMailInit(a026vo01.getUserMail());
				a026vo01.setUserMail2Init(a026vo01.getUserMail2());
				a026vo01.setAnkUkehou(SystemConstant.ANKUKEHOU_WEB);			
				//Second利用を判断して、契約書出力可能フラグを設定する。
				String secondRKbn = (String)request.getSession().getAttribute("SecondRKbn");
				if ("2".equals(secondRKbn)) {
					a026vo01.setAnkContractOutputFlg("0");
				} else if ("3".equals(secondRKbn) || SystemConstant.ANKSECONDRKBN_4.equals(secondRKbn)
						|| SystemConstant.ANKSECONDRKBN_5.equals(secondRKbn)
						|| SystemConstant.ANKSECONDRKBN_6.equals(secondRKbn)) {
					a026vo01.setAnkContractOutputFlg("1");
				}
			//　電話申込の場合
			} else {
				//　2016/08/05 add by LiuChong for AutoComplete Start
				autoComList = a026Service.getAutoComListSales(storeCode, (String)request.getSession().getAttribute("ankHontenCd"));
				
				for (int i=0; i < autoComList.size(); i++) {
					if (autoComList.size() == 1) {
						A026VO01 a026VO01_st = (A026VO01)autoComList.get(i);
						sBufName.append(a026VO01_st.getUserName());
						sBufNameMail.append(a026VO01_st.getUserName());
						sBufNameMail.append(":");
						sBufNameMail.append(a026VO01_st.getUserMail());
						sBufNameMail.append(":");
						sBufNameMail.append(a026VO01_st.getUserId());
					} else {
						A026VO01 a026VO01_st = (A026VO01)autoComList.get(i);
						sBufName.append(a026VO01_st.getUserName());
						sBufNameMail.append(a026VO01_st.getUserName());
						sBufNameMail.append(":");
						sBufNameMail.append(a026VO01_st.getUserMail());
						sBufNameMail.append(":");
						sBufNameMail.append(a026VO01_st.getUserId());
						sBufName.append(";");
					}
				}
				//　2016/08/05 add by LiuChong for AutoComplete End
				// セッションから社員ｺｰﾄﾞと社員名称を取得して、VOにセットする
				a026vo01.setUserId((String)session.getAttribute("userId"));
				a026vo01.setUserName((String)session.getAttribute("UserName"));
				// 「次へ」ボタンは押す可能になる。
				a026vo01.setCanPress("1");
				// 受付方法のﾃﾞﾌｫﾙﾄ値を設定する。
				actForm.setAnkUkehou(a026vo01.getAnkUkehou());	
				// 契約書出力可能フラグ
				a026vo01.setAnkContractOutputFlg("1");
			}
			// MOD BY WANGZHEN FOR 電話申込（担当者情報確認） END
			
			a026vo01.setStoreCode((String)request.getSession().getAttribute("StoreCode"));
			a026vo01.setStoreName((String)request.getSession().getAttribute("StoreName"));
			a026vo01.setCanUseMdfy((String)request.getSession().getAttribute("CanUseMdfy"));
			a026vo01.setCanUseMousikomi((String)request.getSession().getAttribute("CanUseMousikomi"));
			a026vo01.setCanUseShiharai((String)request.getSession().getAttribute("CanUseShiharai"));
			a026vo01.setCanUseWebMousikomi((String)request.getSession().getAttribute("CanUseWebMousikomi"));
	    	// ADD BY HUDONG 2012/04/23 START
			// お取扱店担当者の初期化
			//　2016/08/05 add by LiuChong for AutoComplete Start
			if (SystemConstant.ANKUKEHOU_MAIL.equals(ankacars) && SystemConstant.ANKUKEHOU_WEB.equals(a026vo01.getAnkUkehou())) {
				a026vo01.setStoreUserName((String)session.getAttribute("UserName"));
			} else {
			//　2016/08/05 add by LiuChong for AutoComplete End
				a026vo01.setStoreUserName("");
			//　2016/08/05 add by LiuChong for AutoComplete Start
			}
			//　2016/08/05 add by LiuChong for AutoComplete End
			a026vo01.setUkeYear("");
			a026vo01.setUkeMonth("");
			a026vo01.setUkeMinute("");
			a026vo01.setUkeHour("");
			a026vo01.setUkeDay("");
			// ADD BY HUDONG 2012/04/23 END
			request.getSession().removeAttribute("A028Data");
			
			//　2016/08/05 add by LiuChong for AutoComplete Start
			actForm.setAnkacars(ankacars);
			actForm.setAutoComName(sBufName.toString());
			actForm.setAutoComNameMail(sBufNameMail.toString());
			request.getSession().setAttribute("autoComName", sBufName.toString());
			request.getSession().setAttribute("autoComNameMail", sBufNameMail.toString());
			//　2016/08/05 add by LiuChong for AutoComplete End
			actForm.setA026vo01(a026vo01);	
			logger.debug(className + " going out " + actForm.getMode());
			forward = mapping.findForward("success1");
		}
		return forward;
	}
}