package jp.co.gesc.second.web.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.MSRefListSelectService;
import jp.co.gesc.second.valueobject.MSReferenceVO;
import jp.co.gesc.second.web.form.MSRefListSelectForm;

/**
*
* File Name: MSRefListSelectAction.java (照会日選択アクション)
*　　　　 
* Created: 2008/8/1
* Original Author: Zhang Nianwen(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:45:06 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/8/1		Zhang Nianwen	新規作成
**/

public class MSRefListSelectAction extends BaseAction  {

	/**
	 * doExecuteメソッド
	 */
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		//フォームを取得する
		MSRefListSelectForm refListSelectForm = (MSRefListSelectForm) form;
		//サービス取得する
		MSRefListSelectService refListService = (MSRefListSelectService)getService("REFLISTSELECT_SERVICE", request);
		//検索条件の設定
		MSReferenceVO referenceVO = new MSReferenceVO();
		referenceVO.setTopNum(SystemConstantPropertyUtil.getInstance()
				.getPropertyString(SystemConstant.TOP_NUM));
		String shimeicd = (String) request.getAttribute("Shimeicd");
		if (shimeicd == null || "".equals(shimeicd)) {
			 shimeicd = refListSelectForm.getShimeicd();
		}
		
		referenceVO.setAnkShimeicd(shimeicd);
		//検索を行う
		List dateList = refListService.getMSRefListSeleInfo(referenceVO);
		request.setAttribute("Shimeicd", shimeicd);
		request.setAttribute("dateList", dateList);
		//明細選択画面へ遷移
		return mapping.findForward("success");
	}

}
