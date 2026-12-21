package jp.co.gesc.second.web.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstantMessage;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.second.service.C001Service;
import jp.co.gesc.second.valueobject.C001VO;
import jp.co.gesc.second.web.form.C001Form;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
/**
*
* File Name: C001Action.java (社員ログイン)
*　　　　 
* Created: 2008/07/16
* Original Author: Will(DHC)
*
* Classification: GE Confidential
*
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date:
* Last Modify $Modtime:
* $Workfile:
* $Revision:
* $Author:
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2007/07/16		Will(DHC)    　新規作成
* 	2.0		2009/9/16		HUDONG			電話申込（共通改修）
* 	3.0		2010/06/02		JIANGYUN		ITO（SSOID対応）
*  	4.0		2010/08/26		HUDONG			ITO（SSOID実装と社員IDの先頭”0”を外す）
*  	5.0		2011/02/12		HUDONG			特権ユーザDB化対応
*  	6.0     2012/09/25		YANGGUANG	    GEA_SECOND改善
*	7.0		2015/01/06		SunJiaYang		ITO案件管理画面→SECONDの契約書出力画面遷移
**/
public class C001Action extends BaseAction {
	
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		//フォームを取得する
		C001Form c001Form = (C001Form) form;
		
		//logServiceの宣言
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);
			
		//ADD BY JiangYun For SSOID対応 2010/06/02    START
		C001Service c001Service = (C001Service)getService("C001_SERVICE",request);
		// 社員コードを取得する
		C001VO sedC001SsoidVO = new C001VO();
		sedC001SsoidVO.setSsO(StringUtil.nullToBlank(c001Form.getSsoId()));
		sedC001SsoidVO = c001Service.getSerachSsoidVO(sedC001SsoidVO);
		//ADD BY JiangYun For SSOID対応 2010/06/02    END
		
		//EDIT BY JiangYun For SSOID対応 2010/06/02    START
		
		request.getSession().setAttribute("isUser", "1");
		
		if (sedC001SsoidVO != null) {
			if (!"".equals(StringUtil
					.nullToBlank(sedC001SsoidVO.getContact_CD()))) {
				// 認証成功の場合,

				// request.getSession().setAttribute("userId",
				// c001Form.getUserId());
				request.getSession().setAttribute("userId",
						// MOD BY HUDONG 20100826 FOR SSOID実装と社員IDの先頭”0”を外す START
						sedC001SsoidVO.getContact_CD());
						// MOD BY HUDONG 20100826 FOR SSOID実装と社員IDの先頭”0”を外す END

				// ユーザ名
				// request.getSession().setAttribute("UserName",sOCertify.getUserName());
				request.getSession().setAttribute(
						"UserName",
						StringUtil.nullToBlank(sedC001SsoidVO.getContact()));

				// ADD BY HUDONG FOR 電話申込（共通改修） START
				// ストアコード入力
				request.getSession().setAttribute("CanUseStoreInput", "1");
				// ADD BY HUDONG FOR 電話申込（共通改修） END

				// 支払予定実績照会
				request.getSession().setAttribute("CanUsePay", "1");

				// 担当者一括メンテナンス
				request.getSession().setAttribute("CanUseMdfy", "1");

				// 契約内容照会
				request.getSession().setAttribute("CanUseShiharai", "1");

				// 申込内容一覧照会
				request.getSession().setAttribute("CanUseMousikomi", "1");

				// ＷＥＢ申込利用
				request.getSession().setAttribute("CanUseWebMousikomi", "0");
				
				// ADD BY YANGGUANG  2012/09/25 FOR GEA_SECOND改善--START
				// ログイン者のSSOID
				request.getSession().setAttribute("CanUseWebSsoId", c001Form.getSsoId());
				// ADD BY YANGGUANG  2012/09/25 FOR GEA_SECOND改善--END
				
				// 起動メニュー制御（SanyoAgent)
				request.getSession().setAttribute("SanyoAgent", "1");

				// 特殊なユーザIDの判断		
				// MOD BY HUDONG 2011/02/12 FOR 特権ユーザDB化対応 START
				boolean isSpecial = this.isSpecialUser(sedC001SsoidVO, request);
				// MOD BY HUDONG 2011/02/12 FOR 特権ユーザDB化対応 END
				
				//Mod by SunJiaYang for アカウント管理の簡素化 2014/11/21 Start 
				this.isPrivilegeUser(sedC001SsoidVO, request);
				//Mod by SunJiaYang for アカウント管理の簡素化 2014/11/21 End
				
				// 本店区分
				if (isSpecial) {

					request.getSession().setAttribute("isHontenAgent", "1");

				} else {

					request.getSession().setAttribute("isHontenAgent", "0");

				}

				// ストアレコード区分
				request.getSession().setAttribute("ankStoreFlag", "1");
				// ストア選択
				request.getSession().setAttribute("storeFlg", "0");

				// ストア区分
				request.getSession().setAttribute("canUseToriaduKkai", "1");

				// // ストア利用区分 「Web申込」ボタンを非表示
				request.getSession().setAttribute("SecondRKbn", "1");

				logService.insertLog("C001", "社員ログイン", "ログイン", request);

				// 社員ID 存在する場合
				request.getSession().setAttribute("CanUseStaffMaintain", "1");
				//Add By SunJiaYang for ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 Start
				String mode = c001Form.getMode();
				
				if("ITOclick".equals(mode)){
					return mapping.findForward("itoclick");
				} else {
					return mapping.findForward("success");
				}
				//Add By SunJiaYang for ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 End
			} else {
				// 認証失敗の場合,メッセージに戻ります
				//request.setAttribute("ErrInfo", "getMessageByID('MSG018')");

				// 社員ID 存在しない場合
				request.getSession().setAttribute("CanUseStaffMaintain", "0");
				// c001Form.setUserId("");
				c001Form.setSsoId("");
				// c001Form.setUserPwd("");
				// EDIT BY JiangYun For SSOID対応 2010/06/02 END
			}

		} 
		request.setAttribute("ErrInfo", "getMessageByID('MSG018')");
		//login画面を戻る
		return mapping.findForward("success");
	}

	/**
	 * 特殊なユーザIDの判断
	 */
	private boolean isSpecialUser(C001VO c001VO, HttpServletRequest request) {
		// MOD BY HUDONG 2011/02/12 FOR 特権ユーザDB化対応 START
		if ("1".equals(c001VO.getAnkkk01())) {
		// MOD BY HUDONG 2011/02/12 FOR 特権ユーザDB化対応 END
			request.getSession().setAttribute("isSpecialUser", "1");
			return true;
 		} else {
			request.getSession().setAttribute("isSpecialUser", "0");
			return false;
		}
	}
	
	// Mod by SunJiaYang for アカウント管理の簡素化 2014/11/21 Start
	/**
	 * 特権ユーザの判断
	 */
	private boolean isPrivilegeUser(C001VO c001VO, HttpServletRequest request) {
		// MOD BY HUDONG 2011/02/12 FOR 特権ユーザDB化対応 START
		if ("1".equals(c001VO.getAnkkk06())) {
			// MOD BY HUDONG 2011/02/12 FOR 特権ユーザDB化対応 END
			request.getSession().setAttribute("isPrivilegeUser", "1");
			return true;
		} else {
			request.getSession().setAttribute("isPrivilegeUser", "0");
			return false;
		}
	}
	// Mod by SunJiaYang for アカウント管理の簡素化 2014/11/21 End
}
