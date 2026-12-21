package jp.co.gesc.second.web.action;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.constant.SystemConstantMessage;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.util.Hiduke;
import jp.co.gesc.base.util.PwdUtil;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.base.util.UrlUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.ITOTestService;
import jp.co.gesc.second.service.C003Service;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.valueobject.ITOTestVO;
import jp.co.gesc.second.web.form.ITOTestForm;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
*
* File Name: ITOTestAction.java
*　　　　 
* Created: 2013/04/12
* Original Author: SunJiayang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2013/04/12 07:47:12 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/4/11		SunJiaYang		新規作成
**/
public class ITOTestAction extends BaseAction {

	public ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {

		ITOTestForm acctForm = (ITOTestForm) form;

		ITOTestService itotestservice = (ITOTestService) getService(
				"ITOTestServiceImpl", request);

		ITOTestVO itotestvo = new ITOTestVO();
		
		itotestvo.setIraino(acctForm.getIraino());
		
		List itotestvoList = itotestservice.getIRAINO(itotestvo);
		
		acctForm.setItotestvoList(itotestvoList);
		
		return mapping.findForward("success");

	}

}
