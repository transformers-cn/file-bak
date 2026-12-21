package jp.co.gesc.second.web.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.web.action.BaseAction;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
*
* File Name: AccountSelectionAction.java (ログイン)
*　　　　 
* Created: 2015/4/27
* Original Author: Tomy Chen
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2015/4/27		Tomy Chen		新規作成
**/
public class AccountSelectionAction  extends BaseAction {
	
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
//		A002Form acctForm = (A002Form) form;
//		
//		A002Service sedA002Service = (A002Service)getService("A002_SERVICE", request);
//		
//		SecondService secondService = (SecondService)getService("SECOND_SERVICE", request);
//		
//		C003Service sedStoreService = (C003Service)getService("C003_SERVICE", request);
//		
//		// logServiceの宣言
//		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);
//		
//		A002VO sedA002VO = new A002VO();
		
		return mapping.findForward("success");
		
	}

}
