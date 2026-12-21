package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.util.AjaxTokenCheck;
import jp.co.gesc.base.util.PwdUtil;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A002Service;
import jp.co.gesc.second.service.C003Service;
import jp.co.gesc.second.service.EOTGridListService;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.service.StoreCodeCheckService;
import jp.co.gesc.second.valueobject.A002VO;
import jp.co.gesc.second.valueobject.GuideInfoVO;
import jp.co.gesc.second.valueobject.StoreCodeVO;
import jp.co.gesc.second.web.form.C003Form;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.springframework.beans.support.PagedListHolder;

/**
*
* File Name: C003Action.java (ストア選択)
*　　　　 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/30 22:56:09 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.3 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15		WangJiaQiang		新規作成
*	2.0		2010/3/4		JiangYun			ITO対応(ユーザーIDの桁数判定)
*	3.0		2010/04/08		WangAi				GEA_SECOND改善
*	4.0		2013/06/05		SunJiayang			S0130002 本店集計
*	5.0		2013/11/19		Jiangmq				GEA2_SECOND-ログイン制御
*	6.0		2014/04/17		SunJiaYang			GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする
*	7.0		2014/8/13		SunJiaYang			GEA3-SECOND No.39:本店集計仕様変更
*	8.0		2016/08/29		YinDedong			FX注文書対応
**/
public class C003Action  extends BaseAction {
	
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		C003Form acctForm = (C003Form) form;
		
		request.getSession().setAttribute("page", "");
		
		C003Service sedStoreService = (C003Service)getService("C003_SERVICE", request);
		
		A002Service sedA002Service = (A002Service)getService("A002_SERVICE", request);
		
		SecondService secondService = (SecondService)getService("SECOND_SERVICE", request);
		
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);
		
		/* StoreCodeCheckServiceを得ます*/
		StoreCodeCheckService storeCodeCheck = (StoreCodeCheckService)getService("STORECODE_SERVICE", request);
		
		// ユーザ情報を取得する
		String storeCd = (String) request.getSession().getAttribute("userId");
		
		String canUseToriaduKkai = (String) request.getSession().getAttribute("canUseToriaduKkai");
		
		A002VO sedA002StoreVO = new A002VO();
		
		boolean isRELOGIN = false;
		
		//ADD 2013/11/18 Jiangmq For GEA2_SECOND-ログイン制御 Start
		String storeCode = (String) request.getSession().getAttribute("StoreCode");
		//ログインの場合、データを取得した、CACHEへ保存する
		secondService.getCacheDataFromDB(sedA002StoreVO.getAnkStrCd(), String.valueOf(request.getSession().getAttribute("userId")));
		
		// Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする Start
		// 法人格情報を取得した、CACHEへ保存する
		secondService.getCropCacheDataFromDB(sedA002StoreVO.getAnkStrCd(), String.valueOf(request.getSession().getAttribute("userId")));
		// Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする End
		
		//ログインの場合、AJAXチェック用のtokenを取得する
		String tokenId = AjaxTokenCheck.getTokenId(storeCd);
		
		//取得したtokenをsessionにセットする
		request.getSession().setAttribute(SystemConstant.AJAX_TOKEN_ID, tokenId);
		
		//日本GEからの案内情報を取得する
		GuideInfoVO guideInfoVO = secondService.getGuideInfo(storeCode);
		
		//画面の案内情報をセットする
		request.getSession().setAttribute(SystemConstant.GUIDE_INFO_MESSAGE, guideInfoVO.getFormatMessage());
		request.getSession().setAttribute(SystemConstant.GUIDE_INFO_PHOTO, guideInfoVO.getPhotoFilePath());
		request.getSession().setAttribute(SystemConstant.GUIDE_INFO_HYOUJIFLG, guideInfoVO.getHyujiFlg());
		
		//ADD 2013/11/18 Jiangmq For GEA2_SECOND-ログイン制御 End
		
		String alert = "";
		if (request.getSession().getAttribute("ALERT") != null) {
		
			alert = (String)request.getSession().getAttribute("ALERT");
		
			request.getSession().setAttribute("ALERT", "");
		}
		if (!"REP".equals(acctForm.getMode()) && !"REP2".equals(acctForm.getMode())) {
			
			// ストアコードにユーザIDをなる。
			// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 START
			//sedA002StoreVO.setAnkStrCd(storeCd.substring(0,8));
			sedA002StoreVO.setAnkStrCd(storeCd.substring(0,6));
			// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 END
			if ("1".equals(request.getSession().getAttribute("RELOGIN"))) {
				isRELOGIN = true;
				request.getSession().removeAttribute("RELOGIN");
			}			
		}
		
		if ("NG".equals(acctForm.getMode())) {
			  
			return mapping.findForward("dbUnable2");
			
		}
		
		if ("REF".equals(acctForm.getMode())) {
			
			// STORE CODE CHECK
			StoreCodeVO storeCodeVO = new StoreCodeVO();
			
			storeCodeVO.setStoreCode1((String) request.getSession().getAttribute("StoreCode"));
			storeCodeVO.setStoreCode2(acctForm.getAnkStrCd());
			storeCodeVO = (StoreCodeVO)storeCodeCheck.getStoreCodeCount(storeCodeVO);
			if(storeCodeVO.getStoreCount() == 0) {
				return mapping.findForward("failure");
			}
			
			//Add by sunjiayang for GEA3-SECOND No.39:本店集計仕様変更 2014/08/13 Start
			A002VO sedA002VO = new A002VO();
			// ストア選択場合
			// 20170323 mod by shanyi for 子店参照権限制御の修正 start
			//sedA002VO.setAnkUserId(acctForm.getAnkStrCd()+SystemConstant.THREE_ZERO);
			//login userid
			sedA002VO.setAnkUserId(request.getSession().getAttribute("userId").toString());
			// 20170323 mod by shanyi for 子店参照権限制御の修正 end
			sedA002VO = sedA002Service.getSearchA002VO(sedA002VO);
			
			// Mod by shanyi for 取扱店選択画面menu権限制御sessionの修正 2016/12/30 Start
//			// 支払予定実績照会
//			if (sedA002VO.getAnkCanUsePaymentPlan() == null) {
//				sedA002VO.setAnkCanUsePaymentPlan("");
//			}
//			request.getSession().setAttribute("CanUsePay", sedA002VO.getAnkCanUsePaymentPlan());
//			// 契約内容照会
//			if (sedA002VO.getAnkCanUseShiharaisyo() == null) {
//				sedA002VO.setAnkCanUseShiharaisyo("");
//			}
//			request.getSession().setAttribute("CanUseShiharai", sedA002VO.getAnkCanUseShiharaisyo());
//			// 申込内容一覧照会
//			if (sedA002VO.getAnkCanUseMousikomisy() == null) {
//				sedA002VO.setAnkCanUseMousikomisy("");
//			}
//			request.getSession().setAttribute("CanUseMousikomi", sedA002VO.getAnkCanUseMousikomisy());
//			// ＷＥＢ申込利用
//			if (sedA002VO.getAnkCanUseWebmousikom() == null) {
//				sedA002VO.setAnkCanUseWebmousikom("");
//			}
//			request.getSession().setAttribute("CanUseWebMousikomi", sedA002VO.getAnkCanUseWebmousikom());
			// Mod by shanyi for 取扱店選択画面menu権限制御sessionの修正 2016/12/30 End
			
			//Add by sunjiayang for GEA3-SECOND No.39:本店集計仕様変更 2014/08/13 End
			
			// ストア選択場合
			sedA002StoreVO.setAnkStrCd(acctForm.getAnkStrCd());
			
			sedA002StoreVO = sedA002Service.getSearchStoreA002VO(sedA002StoreVO);
			
			// ストアコード
			request.getSession().setAttribute("StoreCode", sedA002StoreVO.getAnkStrCd());

			// 本店コード
			request.getSession().setAttribute("ankHontenCd", sedA002StoreVO.getAnkHontenCd());
			
			// ストア名
			request.getSession().setAttribute("StoreName", sedA002StoreVO.getKnjStrNamN());
			
			// Mod by shanyi for 取扱店選択画面menu権限制御sessionの修正 2016/12/30 Start
//			// ストア利用区分
//			if (sedA002StoreVO.getAnkSecondRkbn() == null) {
//				sedA002StoreVO.setAnkSecondRkbn("");
//			}
//			request.getSession().setAttribute("SecondRKbn", sedA002StoreVO.getAnkSecondRkbn());
			// Mod by shanyi for 取扱店選択画面menu権限制御sessionの修正 2016/12/30 End
			
			// ADD 2013/11/18 Jiangmq For GEA2_SECOND-ログイン制御 Start
			// 取引区分
			if (sedA002StoreVO.getAnkHikiuke() == null) {
				sedA002StoreVO.setAnkHikiuke("");
			}
			request.getSession().setAttribute("ankHikiuke", sedA002StoreVO.getAnkHikiuke());
			// ADD 2013/11/18 Jiangmq For GEA2_SECOND-ログイン制御 End
			
			//Add by sunjiayang for GEA3-SECOND No.39:本店集計仕様変更 2014/08/14 Start			
			// Mod by shanyi for 取扱店選択画面menu権限制御sessionの修正 2016/12/30 Start
//			//営業支援のDashBoard表示用設定
//			if ("3".equals(sedA002StoreVO.getAnkSecondRkbn()) || SystemConstant.ANKSECONDRKBN_5.equals(sedA002StoreVO.getAnkSecondRkbn())) {
//				//満了のみ
//				sedA002StoreVO.setDashboardOutputFlag("1");
//			} else if (SystemConstant.ANKSECONDRKBN_4.equals(sedA002StoreVO.getAnkSecondRkbn()) || SystemConstant.ANKSECONDRKBN_6.equals(sedA002StoreVO.getAnkSecondRkbn())) {
//				//すべて
//				sedA002StoreVO.setDashboardOutputFlag("2");
//			}
//			
//			// 営業支援のDashBoard表示
//			request.getSession().setAttribute("dashboardOutputFlag", sedA002StoreVO.getDashboardOutputFlag());
			// 20170323 mod by shanyi for 子店参照権限制御の修正 start
			if(!StringUtil.isBlank(sedA002StoreVO.getAnkHikiuke()) && "9".equals(sedA002StoreVO.getAnkHikiuke())){
				// ＷＥＢ申込利用
				sedA002VO.setAnkCanUseWebmousikom("0");
				//request.getSession().setAttribute("CanUseWebMousikomi", sedA002VO.getAnkCanUseWebmousikom());

				// 申込内容一覧照会
				sedA002VO.setAnkCanUseMousikomisy("0");
				//request.getSession().setAttribute("CanUseMousikomi", sedA002VO.getAnkCanUseMousikomisy());
			} else {
				/*
				// ＷＥＢ申込利用 
				sedA002VO.setAnkCanUseWebmousikom((String) request.getSession().getAttribute("CanUseWebMousikomi_Login"));
				request.getSession().setAttribute("CanUseWebMousikomi", (String) request.getSession().getAttribute("CanUseWebMousikomi_Login"));
				// 申込内容一覧照会
				sedA002VO.setAnkCanUseMousikomisy((String) request.getSession().getAttribute("CanUseMousikomi_Login"));
				request.getSession().setAttribute("CanUseMousikomi", (String) request.getSession().getAttribute("CanUseMousikomi_Login"));
				*/
				// login user所属ストアの利用区分
				String secondRkbnByLogin = request.getSession().getAttribute("SecondRKbn").toString();
				if ("1".equals(secondRkbnByLogin)) {
					sedA002VO.setAnkCanUseWebmousikom("0");
				// SECOND利用区分　”２”又は”３”、４、５、６　・・・・　SECONDの利用は可　（WEB申込みのリンクあり）　WEB申込み可
				} else if ("2".equals(secondRkbnByLogin) || "3".equals(secondRkbnByLogin)
						|| SystemConstant.ANKSECONDRKBN_4.equals(secondRkbnByLogin)
						|| SystemConstant.ANKSECONDRKBN_5.equals(secondRkbnByLogin)
						|| SystemConstant.ANKSECONDRKBN_6.equals(secondRkbnByLogin)) {
					if ("0".equals(sedA002VO.getAnkCanUseWebmousikom())) {
						sedA002VO.setAnkCanUseWebmousikom("2");
					} else {
						sedA002VO.setAnkCanUseWebmousikom(sedA002VO.getAnkCanUseWebmousikom());
					}
					//営業支援のDashBoard表示用設定
					if ("3".equals(secondRkbnByLogin) || SystemConstant.ANKSECONDRKBN_5.equals(secondRkbnByLogin)) {
						//満了のみ
						sedA002VO.setDashboardOutputFlag("1");
					} else if (SystemConstant.ANKSECONDRKBN_4.equals(secondRkbnByLogin) || SystemConstant.ANKSECONDRKBN_6.equals(secondRkbnByLogin)) {
						//すべて
						sedA002VO.setDashboardOutputFlag("2");
					}
				}
			}
			this.setSession(sedA002VO, request);
			// 20170323 mod by shanyi for 子店参照権限制御の修正 end
			// Mod by shanyi for 取扱店選択画面menu権限制御sessionの修正 2016/12/30 End
			//Add by sunjiayang for GEA3-SECOND No.39:本店集計仕様変更 2014/08/14 End
			
			acctForm.setMode("");
			
			String stoFlag = request.getParameter("stoFlg");
			
			if(stoFlag!=null && "RESET".equals(stoFlag)) {
				
//				alert="onload=\"window.close();window.opener.location.href= \'store.do?mode=REP\';window.opener.closeAllSubWin()\"";
//				
//				request.setAttribute("ALERT",alert);
				
			}
			
			//add by sunjiayang for S0130002 本店集計　2013/06/05  start
			//本店集計の権限フラグ
			String displayFlg = request.getParameter("displayFlg");
			request.getSession().setAttribute("displayFlg", displayFlg);
			//add by sunjiayang for S0130002 本店集計　2013/06/05  end
			
			logService.updateLog("C003", "ストア選択", "ストアコード", request);

			// second+
			// GUP form display flag
			// 20170323 mod by shanyi for 子店参照権限制御の修正 start
			//String rkbn = sedA002StoreVO.getAnkSecondRkbn() == null ? ""
					//: sedA002StoreVO.getAnkSecondRkbn().trim();
			// login user所属ストアの利用区分
			String rkbn = request.getSession().getAttribute("SecondRKbn").toString();
			// 20170323 mod by shanyi for 子店参照権限制御の修正 end
			// 満了予定契約Serviceの宣言
			EOTGridListService eotGridListService = (EOTGridListService) getService(
					"EOTGRIDLIST_SERVICE", request);
			// mod 2015/06/02 Jiangmq for GUP
			logger.info("------GUP dispplay-------");
			logger.info("store code: " + sedA002StoreVO.getAnkStrCd());
		
			logger.info("store GUP FLAG: " + sedA002StoreVO.getGupStoreFlg());
			
			logger.info("second KBN IN 3-6: " + rkbn);
			
			if ("1".equals(sedA002StoreVO.getGupStoreFlg())) {
				List eotGridList = eotGridListService.getEotGridList(sedA002StoreVO.getAnkStrCd(), "GUP");
				
				logger.info("data count: " +( eotGridList == null ? 0 : eotGridList.size()));
				
				if ((SystemConstant.ANKSECONDRKBN_3.equals(rkbn)
								|| SystemConstant.ANKSECONDRKBN_4.equals(rkbn)
								|| SystemConstant.ANKSECONDRKBN_5.equals(rkbn) || SystemConstant.ANKSECONDRKBN_6
									.equals(rkbn))
						&& (eotGridList != null && eotGridList.size() > 0)) {
					request.getSession().setAttribute("GUPData", eotGridList);
					request.getSession().setAttribute("ManryoLinkDisplayFlg", "1");
				} else {
					request.getSession().removeAttribute("GUPData");
					request.getSession().setAttribute("ManryoLinkDisplayFlg", "0");
				}
			} else {
				request.getSession().removeAttribute("GUPData");
				request.getSession().setAttribute("ManryoLinkDisplayFlg", "0");
			}
			
			//do not display GUP pop form if store select 
			request.getSession().setAttribute("gupDisplayFlg", "0");
			
			// 20160829 Add by YinDedong for FX注文書対応 Start
			request.getSession().setAttribute("AnkOrderFlag", sedA002VO.getAnkOrderFlag());
			if (SystemConstantPropertyUtil.getInstance()
					.getPropertyString(SystemConstant.FXSC_STORE_CODE)
					.equals(acctForm.getAnkStrCd())) {
				return mapping.findForward("fxScMenu");
			}
			// 20160829 Add by YinDedong for FX注文書対応 End
			
			// 20170117 add by ShanYi for SECOND PLUSユーザ異動対応 start
			if("1".equals(request.getSession().getAttribute("login_is_email"))){
				sedA002VO.setAnkUserId(request.getSession().getAttribute("userId").toString());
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
			
			return mapping.findForward("success");
			
		} else if ("REP".equals(acctForm.getMode())) {
			
			acctForm.setMode("");
			
			// 20160913 Add by YinDedong for FX注文書対応 Start
			if (SystemConstantPropertyUtil.getInstance()
					.getPropertyString(SystemConstant.FXSC_STORE_CODE)
					.equals(acctForm.getAnkStrCd())) {
				return mapping.findForward("fxScMenu");
			}
			// 20160913 Add by YinDedong for FX注文書対応 End
			
			return mapping.findForward("success");
			
		} else if ("REP2".equals(acctForm.getMode())) {
			
			acctForm.setMode("");
			
			request.getSession().setAttribute("page", "1");
			
			return mapping.findForward("success");
			
		} else if ("NEX".equals(acctForm.getMode()) || "PRE".equals(acctForm.getMode())) {
			
			return mapping.findForward("store");
			
		}
		
		request.setAttribute("ALERT",alert);
		
		// テーブル名前のリスト
		List<String> tableNameList = new ArrayList<String>();
		
		tableNameList.add(SystemConstant.TB_STOREMASTER);
		
		int tableFlag = secondService.IsDBEnale(tableNameList);		
		
		if (tableFlag == 0){
			// テーブル利用不可能能の場合
			
			return mapping.findForward("dbUnable");
			
		}
		
		// 20160829 Add by YinDedong for FX注文書対応 Start
		A002VO a002VONew = new A002VO();
		a002VONew.setAnkUserId(storeCd);
		a002VONew = sedA002Service.getSearchA002VO(a002VONew);
		String ankOrderFlag = a002VONew.getAnkOrderFlag();
		// 20160829 Add by YinDedong for FX注文書対応 End
		
		// ストアコードを取得する
		sedA002StoreVO = sedStoreService.getSerachStoreVO(sedA002StoreVO);
		List sedA002StoreVOList = null;
		
		// 20180530 add by ShanYi for SECOND階層管理の件 Start
		// 自店選択可能フラグを取得
		String selfChooseFlg = "0";
		if(!StringUtil.isBlank(request.getSession().getAttribute("selfChooseFlg"))){
			selfChooseFlg = (String) request.getSession().getAttribute("selfChooseFlg");
		}
		
		// アカウント異動フラグを取得
		String loginFromA022 = "0";
		if(!StringUtil.isBlank(request.getSession().getAttribute("loginFromA022"))){
			loginFromA022 = (String) request.getSession().getAttribute("loginFromA022");
		}
		// 20180530 add by ShanYi for SECOND階層管理の件 End
		
		// 20180326 add by ShanYi for SECOND階層管理の件 Start
		// S+ストアのフラグは取得する。
		String ankAcars = "0";
		if(!StringUtil.isBlank(request.getSession().getAttribute("ankAcars"))){
			ankAcars = (String) request.getSession().getAttribute("ankAcars");
		}
		// 自店以外の管轄中ストア合計数
		String kankatuStoreCnt= sedStoreService.getCountKankatuStore(sedA002StoreVO);
		//S+ストア & 子取扱店参照権限が有り & ログインユーザ所属ストア≠本店ストア & (ログイン可能の管轄中ストアは有り or (自店は選択可能 & 非アカウント異動) )　⇒　「取扱店選択」画面に遷移する。
		if ("1".equals(ankAcars)
				&& "1".equals(canUseToriaduKkai)
				&& !sedA002StoreVO.getAnkHontenCd().equals(storeCd.substring(0, 6))
				&& ( !"0".equals(kankatuStoreCnt) || ("1".equals(selfChooseFlg) && "0".equals(loginFromA022)) )) {
			sedA002StoreVOList = sedStoreService.getSerachListFromUn1m062(sedA002StoreVO);
			// 「本店集計へ」ボタンは表示しない。
			request.setAttribute("hontenBtnShow", "0");
			
			// 20180530 add by ShanYi for SECOND階層管理の件 Start
			//ログイン成功後、自店は選択可能（selfChooseFlg=1）に設定。
			request.getSession().setAttribute("selfChooseFlg", "1");
			// 20180530 add by ShanYi for SECOND階層管理の件 End
			
		} else {
		// 20180326 add by ShanYi for SECOND階層管理の件 End
			sedA002StoreVOList = sedStoreService.getSerachList(sedA002StoreVO);
			if (sedA002StoreVO.getAnkHontenCd() == null) {
				// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 START
				//sedA002StoreVO.setAnkHontenCd(storeCd.substring(0, 8));
				sedA002StoreVO.setAnkHontenCd(storeCd.substring(0, 6));
				// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 START
				if (sedA002StoreVOList == null || sedA002StoreVOList.size() == 0 || sedA002StoreVOList.size() == 1) {
					request.getSession().setAttribute("storeFlg", "0");
					
					if (isRELOGIN) {
						return mapping.findForward("relogintoindex");
					} else {
						// 20160923 Add by YinDedong for FX注文書対応 Start
						if(fxOrderChk(request, storeCd, ankOrderFlag)){
							return mapping.findForward("fxScMenu");
						}
						// 20160923 Add by YinDedong for FX注文書対応 End
						return mapping.findForward("success");
					}				
				}
			}else{
				if (sedA002StoreVO.getAnkHontenCd() != null && !"".equals(sedA002StoreVO.getAnkHontenCd()) 
						// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 START	
						//&& !sedA002StoreVO.getAnkHontenCd().equals(storeCd.substring(0, 8))) {
						&& !sedA002StoreVO.getAnkHontenCd().equals(storeCd.substring(0, 6))) {
					//  MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 START	
					
					request.getSession().setAttribute("storeFlg", "0");
					
					if (isRELOGIN) {
						return mapping.findForward("relogintoindex");
					} else {
						// 20160923 Add by YinDedong for FX注文書対応 Start
						if(fxOrderChk(request, storeCd, ankOrderFlag)){
							return mapping.findForward("fxScMenu");
						}
						// 20160923 Add by YinDedong for FX注文書対応 End
						return mapping.findForward("success");
					}
					
					// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 START	
				} else if (!SystemConstant.THREE_ZERO.equals(storeCd.substring(6))//(!SystemConstant.THREE_ZERO.equals(storeCd.substring(8)) 
						&& sedA002StoreVO.getAnkHontenCd().equals(storeCd.substring(0, 6))//sedA002StoreVO.getAnkHontenCd().equals(storeCd.substring(0, 8))
						// MOD BY JIANGYUN FOR 6桁ｽﾄｱCd 20100302 END	
						&& !"1".equals(canUseToriaduKkai)) {
					
					request.getSession().setAttribute("storeFlg", "0");
					
					if (isRELOGIN) {
						return mapping.findForward("relogintoindex");
					} else {
						// 20160923 Add by YinDedong for FX注文書対応 Start
						if(fxOrderChk(request, storeCd, ankOrderFlag)){
							return mapping.findForward("fxScMenu");
						}
						// 20160923 Add by YinDedong for FX注文書対応 End
						return mapping.findForward("success");
					}
					
				}else{
					if (sedA002StoreVOList == null || sedA002StoreVOList.size() == 0 || sedA002StoreVOList.size() == 1) {
						request.getSession().setAttribute("storeFlg", "0");
						
						if (isRELOGIN) {
							return mapping.findForward("relogintoindex");
						} else {
							// 20160923 Add by YinDedong for FX注文書対応 Start
							if(fxOrderChk(request, storeCd, ankOrderFlag)){
								return mapping.findForward("fxScMenu");
							}
							// 20160923 Add by YinDedong for FX注文書対応 End
							return mapping.findForward("success");
						}
						
					}
				}
			}
			
		}


		
		PagedListHolder itemList = new PagedListHolder(sedA002StoreVOList);

		acctForm.setPageList(itemList);
		// MOD BY WangAi FOR GEA_SECOND改善 START
		acctForm.setMaxRows("DEFAULT");
		acctForm.setPageSize("DEFAULT");
		acctForm.setMinPageNum("1");
		acctForm.setPageCountNum("1");
		if(sedA002StoreVOList.size()%10==0){
			acctForm.setMaxPageCount(String.valueOf(sedA002StoreVOList.size()/10));
		}else{
			acctForm.setMaxPageCount(String.valueOf(sedA002StoreVOList.size()/10+1));
		}
		if (Integer.valueOf(acctForm.getPagesCount()) <=5) {
			acctForm.setMaxPageNum(String.valueOf(Integer.valueOf(acctForm.getPagesCount()) + 1));
		} else {
			acctForm.setMaxPageNum("6");
		}
		if("NUM".equals(acctForm.getMode())||"NEX".equals(acctForm.getMode())||"PRE".equals(acctForm.getMode())) {
			acctForm.setPageCountNum(request.getParameter("pageCountNum"));
		}
		// MOD BY WangAi FOR GEA_SECOND改善 END
//		request.setAttribute("sotreList", sedA002StoreVOList);
		request.getSession().setAttribute("storeFlg", "1");
		
		// 20180530 add by ShanYi for SECOND階層管理の件 Start
		// 自店を選択される場合、画面右上の「取扱店選択」ボタンは不表示（storeFlg=0）に設定
		if("0".equals(kankatuStoreCnt) && "1".equals(selfChooseFlg)){
			request.getSession().setAttribute("storeFlg", "0");
			request.getSession().removeAttribute("selfChooseFlg");
		}
		// 20180530 add by ShanYi for SECOND階層管理の件 End
		
		if (isRELOGIN == true) {
			return mapping.findForward("relogin");
		}
		
		return mapping.findForward("store");
		
	}

	// 20160923 Add by YinDedong for FX注文書対応 Start
	private boolean fxOrderChk(HttpServletRequest request, String storeCd, String ankOrderFlag){
		request.getSession().setAttribute("AnkOrderFlag", ankOrderFlag);
		if (SystemConstantPropertyUtil.getInstance()
				.getPropertyString(SystemConstant.FXSC_STORE_CODE)
				.equals(storeCd.substring(0,6))) {
			return true;
		}
		return false;
	}
	// 20160923 Add by YinDedong for FX注文書対応 End

	// 20170323 add by shanyi for 子店参照権限制御の修正 start
	private void setSession(A002VO sedA002VO, HttpServletRequest request) {
		// 支払予定実績照会
		if (sedA002VO.getAnkCanUsePaymentPlan() == null) {
			sedA002VO.setAnkCanUsePaymentPlan("");
		}
		request.getSession().setAttribute("CanUsePay", sedA002VO.getAnkCanUsePaymentPlan());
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
		//営業支援のDashBoard表示
		request.getSession().setAttribute("dashboardOutputFlag", sedA002VO.getDashboardOutputFlag());
	}
	// 20170323 add by shanyi for 子店参照権限制御の修正 end
}
