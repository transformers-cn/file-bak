package jp.co.gesc.second.web.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.web.form.MDetailsForm;

/**
*
* File Name: MDetailsAction.java (メール送信URLより詳細画面アクション)
*　　　　 
* Created: 2008/8/14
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
*	1.0		2008/8/14		Zhang Nianwen	新規作成
**/

public class MDetailsAction extends BaseAction {

	/**
	 * doExecuteメソッド
	 */
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		//フォームを取得する
		MDetailsForm detailsForm = (MDetailsForm) form;
		request.setAttribute("detailsList", detailsForm);
		//login画面へ遷移
		return mapping.findForward("success");
	}

}
