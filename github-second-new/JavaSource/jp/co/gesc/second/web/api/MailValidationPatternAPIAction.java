package jp.co.gesc.second.web.api;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.web.action.APIBaseAction;
import jp.co.gesc.second.service.MailValidationPatternService;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 * 
 * File Name: MailValidationPatternAPIAction.java (Email validation pattern API)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*Å@1.0		  2015/05/14	Tomy           êVãKçÏê¨
**/
public class MailValidationPatternAPIAction extends APIBaseAction {
	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {

		MailValidationPatternService mailValidationPatternService = (MailValidationPatternService) getService("MAIL_VALIDATION_PATTERN_SERVICE", request);

		List<String> mailValidationPatternList = mailValidationPatternService.getMailValidationPattern();
		WriteJsonString(response,mailValidationPatternList);
		return null;
	}
}
