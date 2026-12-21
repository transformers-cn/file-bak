package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.exception.ITODataNotExistException;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.C002Service;
import jp.co.gesc.second.service.EOTGridListService;
import jp.co.gesc.second.valueobject.C002VO;
import jp.co.gesc.second.web.form.C002Form;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
*
* File Name: C002Action.java (ストアコード入力)
*　　　　 
* Created: 2008/7/15
* Original Author: Will(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:47:57 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15			Will		新規作成
*	2.0		2009/9/17			WANGZHEN	電話申込（ストアコード入力）
*	3.0		2010/09/20			HUDONG		ITO対応(SECONDの利用停止理由区分)
*	4.0		2013/12/26			Jiangmq 	GEA2_SECOND SECOND権限制御
*	5.0		2015/01/06			SunJiaYang	ITO案件管理画面→SECONDの契約書出力画面遷移
*	6.0		2016/08/30			YinDedong	FX注文書対応
**/
public class C002Action  extends BaseAction {
	
	/* (non-Javadoc)
	 * @see jp.co.gesc.base.web.action.BaseAction#doExecute(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		// フォームを取得する
		C002Form c002Form = (C002Form) form;

		// サッビスを取得する
		C002Service c002Service = (C002Service) getService("C002_SERVICE",
				request);
		
		//logServiceの宣言
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);
	
		// C002VO c002vo = new C002VO();	//FindBug 対応　chenxf 2009/09/15
		C002VO c002vo = c002Form.getC002vo();
		
		// MOD BY WANGZHEN FOR 電話申込（ストアコード入力） START
		// アクションモード
		String strMode = c002Form.getMode();
		//　遷移先
		String forward = "";		
		
		// ｽﾄｱ検索画面に遷移する	
		if ("SEL".equals(strMode)) {
			// セッションに遷移先(ストア検索画面)を保存する
			request.getSession().setAttribute("C002ForwardTo", "C004");
			forward="sel";
		}
		// サービス開始
		// Mod By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 Start
		else if ("BEGIN".equals(strMode) || "ITOclick".equals(strMode)) {
			if(request.getSession().getAttribute("ITOStoreCode") != null && !"".equals(request.getSession().getAttribute("ITOStoreCode"))){
				c002vo.setAnkStrcd(request.getSession().getAttribute("ITOStoreCode").toString());
			}
		// Mod By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 End
			//マスタに登録されている担当者情報を取得する
			List c002VOList = c002Service.getC002VOList(c002vo);

			// 検索条件と一致なデータがある場合
			if ((c002VOList != null) && (c002VOList.size() > 0)) {
				c002vo = (C002VO) c002VOList.get(0);
				
				//ストアコード
				if (c002vo.getAnkStrcd() == null) {
					c002vo.setAnkStrcd("");
				}
				// Mod By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 Start
				if(request.getSession().getAttribute("ITOStoreCode") != null && !"".equals(request.getSession().getAttribute("ITOStoreCode"))){
					request.getSession().setAttribute("StoreCode", request.getSession().getAttribute("ITOStoreCode"));
				} else {
					request.getSession().setAttribute("StoreCode", c002vo.getAnkStrcd());
				}
				// Mod By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 End
				// ユーザストアコード
				request.getSession().setAttribute("userStoreCode", c002vo.getAnkStrcd());
				
				//ストア名
				if (c002vo.getKnjStrnamN() == null) {
					c002vo.setKnjStrnamN("");
				}
				
				// ストア名
				request.getSession().setAttribute("StoreName", c002vo.getKnjStrnamN());

				//本店コード
				request.getSession().setAttribute("ankHontenCd", c002vo.getAnkHontencd());
				
				// Second 利用区分
				if (c002vo.getAnkSecondRkbn() == null) {
					c002vo.setAnkSecondRkbn("");
				}			
				request.getSession().setAttribute("SecondRKbn", c002vo.getAnkSecondRkbn());
				// Add by SunJiaYang  for アカウント管理の簡素化の修正 2014/12/15 Start
				//SECOND+フラグ
				request.getSession().setAttribute("ankAcars", c002vo.getAnkacars());
				// Add by SunJiaYang  for アカウント管理の簡素化の修正 2014/12/15 End
//				// 電話申込利用区分=1　且つ　ヤクルト区分≠0　且つ　ヤクルト区分≠9　且つ　取消日＝NULLの場合
//				if ("1".equals(c002vo.getAnkTelRkbn())
//						//　SBK[0006100061]対応 by HUDONG START
//						//**********臨時対応---Start
//						&& !"9".equals(c002vo.getAnkHikiuke())
//						//&& !"0".equals(c002vo.getAnkyakkbn())
//						//&& !"9".equals(c002vo.getAnkyakkbn())
//						//**********臨時対応---End
//						//　SBK[0006100061]対応 by HUDONG END
//						&& c002vo.getAnkTksymd() == null) {
//					// 電話申込利用可能
//					request.getSession().setAttribute("CanUseTELMousikomi","1");
//
//				// 他の場合
//				} else {
//					// 電話申込利用不可					
//					request.getSession().setAttribute("CanUseTELMousikomi","0");
//				}
				
				// ADD BY HUDONG FOR ITO対応(SECONDの利用停止理由区分) 20100920 START
				// 取引区分”９”の場合
				if ("9".equals(c002vo.getAnkHikiuke())) {
					// 電話申込利用不可					
					request.getSession().setAttribute("CanUseTELMousikomi","0");
					// ADD 2013/12/26 Jiangmq GEA2_SECOND SECOND権限制御
					// 申込照会利用不可
					request.getSession().setAttribute("CanUseMousikomi","0");
					
				// 取引区分が上記以外の場合
				} else {
					// 電話申込利用区分=1
					if ("1".equals(c002vo.getAnkTelRkbn())) {
						// 電話申込利用可能
						request.getSession().setAttribute("CanUseTELMousikomi","1");
						//営業支援のDashBoard表示
						request.getSession().setAttribute("dashboardOutputFlag", "2");
					} else {
						// 電話申込利用不可					
						request.getSession().setAttribute("CanUseTELMousikomi","0");						
					}
					
					// ADD 2014/03/06 Jiangmq 申込照会利用フラグのバッグ対応
					// 申込照会利用可
					request.getSession().setAttribute("CanUseMousikomi","1");
				}
				// ADD BY HUDONG FOR ITO対応(SECONDの利用停止理由区分) 20100920 END
				
				// GUP form display flag
				String rkbn = c002vo.getAnkSecondRkbn() == null ? ""
						: c002vo.getAnkSecondRkbn().trim();
				// 満了予定契約Serviceの宣言
				EOTGridListService eotGridListService = (EOTGridListService) getService(
						"EOTGRIDLIST_SERVICE", request);
				logger.info("------GUP dispplay-------");
				logger.info("store code: " + c002vo.getAnkStrcd());
			
				logger.info("store GUP FLAG: " + c002vo.getGupStoreFlg());
				
				logger.info("second KBN IN 3-6: " + rkbn);
				
				if ("1".equals(c002vo.getGupStoreFlg())) {
					List eotGridList = eotGridListService.getEotGridList(c002vo.getAnkStrcd(), "GUP");
					logger.info("data count: " +( eotGridList == null ? 0 : eotGridList.size()));
					if ((SystemConstant.ANKSECONDRKBN_3.equals(rkbn)
									|| SystemConstant.ANKSECONDRKBN_4.equals(rkbn)
									|| SystemConstant.ANKSECONDRKBN_5.equals(rkbn) || SystemConstant.ANKSECONDRKBN_6
										.equals(rkbn))
							&& (eotGridList != null && eotGridList.size() > 0)) {
						request.getSession().setAttribute("GUPData", eotGridList);
						request.getSession().setAttribute("gupDisplayFlg", "1");
						request.getSession().setAttribute("ManryoLinkDisplayFlg", "1");
						
					} else {
						request.getSession().removeAttribute("GUPData");
						request.getSession().setAttribute("gupDisplayFlg", "0");
						request.getSession().setAttribute("ManryoLinkDisplayFlg", "0");
					}
				} else {
					request.getSession().removeAttribute("GUPData");
					request.getSession().setAttribute("gupDisplayFlg", "0");
					request.getSession().setAttribute("ManryoLinkDisplayFlg", "0");
				}
				
				
				logService.insertLog("C002", "ストアコード入力", "サービス開始", request);
				
				try {
					ArrayList logMap = (ArrayList)request.getSession().getAttribute("LogMap");
					String[] _appInfo = null;
					if(logMap!=null && logMap.size()>0) {
						for(int i=0;i<logMap.size();i++) {
							_appInfo = (String[])logMap.get(i);
							if(_appInfo!=null && _appInfo.length == 5 && "Login".equalsIgnoreCase(_appInfo[0])){
								break;
							}
						}	
					}
					
					if (_appInfo!=null) {
						logService.insertLogToDB(_appInfo, request);
						request.getSession().setAttribute(SystemConstant.LOGINTYPE, "1");
					}
									
				} catch (Exception e) {
					logger.error("C002Action log login info occur exception:" + e.getMessage());				
					e.printStackTrace();
				}
				
				// 20160829 Add by YinDedong for FX注文書対応 Start
				request.getSession().setAttribute("AnkOrderFlag", c002vo.getAnkOrderFlag());
				if (SystemConstantPropertyUtil.getInstance()
						.getPropertyString(SystemConstant.FXSC_STORE_CODE)
						.equals(c002vo.getAnkStrcd())) {
					return mapping.findForward("fxScMenu");
				}
				// 20160829 Add by YinDedong for FX注文書対応 End
				
				
				//return mapping.findForward("success");
				// Mod By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 Start
				if("ITOclick".equals(strMode)){
					forward="itoclick";
				} else {
					forward="success";
				}
			} else {
				if ("ITOclick".equals(strMode)){
					throw new ITODataNotExistException("");
				} else {
					// 結果リストをnullに設定する
					addBusinessMessage(request,"ERR026");
					//return mapping.findForward("failure");
					forward="failure";
				}
			}
				// Mod By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 End
		// 初期画面に戻る
		} else if ("BACK".equals(strMode)) {
			
			c002vo.setAnkStrcd((String)request.getSession().getAttribute("SELStoreCode"));			
			
			// セッションから下記値をクリアする。
			// ストアコード
			request.getSession().removeAttribute("StoreCode");
			request.getSession().removeAttribute("userStoreCode");
			// ストア名
			request.getSession().removeAttribute("StoreName");
			// 本店ｺｰﾄﾞ
			request.getSession().removeAttribute("ankHontenCd");
			// Second利用区分
			request.getSession().removeAttribute("SecondRKbn");
			// 電話申込利用可能フラグ
			request.getSession().removeAttribute("CanUseTELMousikomi");
			
			// セッションから「SELStoreCode」の値を取得する
			if (request.getSession().getAttribute("SELStoreCode")!= null) {
				c002vo.setAnkStrcd((String)request.getSession().getAttribute("SELStoreCode"));	
			} else {
				// 画面項目ストアｺｰﾄﾞをクリア
				c002vo.setAnkStrcd("");
			}
			
			// 選択されたストアコード
			request.getSession().removeAttribute("SELStoreCode");
			// 遷移先(ストア検索画面)
			request.getSession().removeAttribute("C002ForwardTo");
			forward="back";
			
		}
		// 画面遷移
		return mapping.findForward(forward);
		// MOD BY WANGZHEN FOR 電話申込（ストアコード入力） END
	}
}
