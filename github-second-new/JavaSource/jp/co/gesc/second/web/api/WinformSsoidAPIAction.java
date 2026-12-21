package jp.co.gesc.second.web.api;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.web.action.APIBaseAction;
import jp.co.gesc.base.web.action.ActionStatus;
import jp.co.gesc.second.service.APITokenService;
import jp.co.gesc.second.service.WinformSsoidService;
import jp.co.gesc.second.valueobject.APIToken;

import org.apache.commons.lang.StringUtils;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 * 
 * File Name: WinformSsoidAPIAction.java (Winform Login SSOID API)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*Å@1.0		  2015/05/14	Tomy           êVãKçÏê¨
**/
public class WinformSsoidAPIAction extends APIBaseAction {
	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		APIToken token = null;
		String accessID = request.getParameter("sso");
		Boolean isError = true;
		ActionStatus as = new ActionStatus();
		
		if (StringUtil.isEmpty(accessID)) {
			as.setStatus(ActionStatus.ERROR_BUSINESS);
			as.setMessage("sso is null");
			return null;
		}
		
		WinformSsoidService winformSsoidService = (WinformSsoidService) getService("WINFORM_SSOID_SERVICE", request);
		APITokenService apiTokenService = (APITokenService)getService("API_TOKEN_SERVICE", request);
		
		List<String> winformSsoidList = winformSsoidService.getWinformSsoidList();

		for (String ssoID : winformSsoidList) {
			if (ssoID.equalsIgnoreCase(accessID)) {
				isError = false;
				break;
			}
		}
			
		if (isError) {
			as = new ActionStatus(ActionStatus.ERROR_BUSINESS,"sso is not a valid one");
		} else {
			token = apiTokenService.apiLogin(accessID);
			as = new ActionStatus(ActionStatus.NORMORL, token.getAccessToken());
		}
		WriteJsonString(response,as);
		return null;
	}
}
