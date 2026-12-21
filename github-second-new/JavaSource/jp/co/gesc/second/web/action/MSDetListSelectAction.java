package jp.co.gesc.second.web.action;

import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.MSDetListSelectService;
import jp.co.gesc.second.valueobject.MSReferenceVO;
import jp.co.gesc.second.web.form.MSDetListSelectForm;

/**
*
* File Name: MSDetListSelectAction.java (明細選択アクション)
*　　　　 
* Created: 2008/8/5
* Original Author: Zhang Nianwen(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/07/29 03:25:54 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/8/5		Zhang Nianwen	新規作成
**/

public class MSDetListSelectAction extends BaseAction {

	/**
	 * doExecuteメソッド
	 */
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		//フォームを取得する
		MSDetListSelectForm detListSelectForm = (MSDetListSelectForm) form;
		//サービス取得する
		MSDetListSelectService detListSelectService = (MSDetListSelectService)getService("DETLISTSELECT_SERVICE", request);
		//検索条件の設定
		MSReferenceVO referenceVO = new MSReferenceVO();
//		referenceVO.setAnkSosinymd(detListSelectForm.getSosinymd());		
//		referenceVO.setAnkShimeicd(detListSelectForm.getShimeicd());
		
		referenceVO.setAnkSosinymd(request.getParameter("sosinymd"));		
		referenceVO.setAnkShimeicd(request.getParameter("shimeicd"));
		
		List timeList=detListSelectService.getMSDetListSeleInfo(referenceVO);
		request.setAttribute("Shimeicd", detListSelectForm.getShimeicd());
		
		//検索条件と一致なデータがある場合
		if ((timeList != null) && (timeList.size() > 0)) {
			request.setAttribute("timeList", timeList);
			return mapping.findForward("success");
		} else {
			// 「整理番号は存在しません。」
			addBusinessMessage(request, MessageConstant.M000009E);
			// 「照会日選択画面より選択してください。」
			addBusinessMessage(request, MessageConstant.M000010E);
			return mapping.findForward("failure");
		}
	}
	
}
