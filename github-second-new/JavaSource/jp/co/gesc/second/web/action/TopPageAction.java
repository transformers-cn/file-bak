package jp.co.gesc.second.web.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A002Service;
import jp.co.gesc.second.service.EOTGridListService;
import jp.co.gesc.second.valueobject.A002VO;

import org.apache.commons.lang.StringUtils;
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
*	2.0		2016/09/13		YinDedong			FX注文書対応
**/
public class TopPageAction  extends BaseAction {
	
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		A002Service sedA002Service = (A002Service)getService("A002_SERVICE", request);
		A002VO sedA002StoreVO = new A002VO();
		String userId = (String) request.getSession().getAttribute("userId");
		String userStoreCode = (String) request.getSession().getAttribute("userStoreCode");
		String storeCode = userStoreCode;
		
		if (userId != null && userId.length() == 9) {
			storeCode = userId.substring(0,6);
		}

		sedA002StoreVO.setAnkStrCd(storeCode);
		// ストアマスタより、SECOND利用区分、引受書有無、取消日、を取得する	
		sedA002StoreVO = sedA002Service.getSearchStoreA002VO(sedA002StoreVO);
		
		A002VO sedA002VO = new A002VO();
		sedA002VO.setAnkUserId(userId);
		sedA002VO = sedA002Service.getSearchA002VO(sedA002VO);
		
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

		// 20160913 Add by YinDedong for FX注文書対応 Start
		if (SystemConstantPropertyUtil.getInstance()
				.getPropertyString(SystemConstant.FXSC_STORE_CODE)
				.equals(sedA002StoreVO.getAnkStrCd())) {
			return mapping.findForward("fxScMenu");
		}
		// 20160913 Add by YinDedong for FX注文書対応 End
		
		return mapping.findForward("success");
	}
}
