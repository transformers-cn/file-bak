package jp.co.gesc.second.web.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.web.action.BaseAction;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

public class CampaignB01Action extends BaseAction {

	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		ActionForward forward = new ActionForward();
		String page = request.getParameter("page");
		if("B01".equals(page)) {
			forward = mapping.findForward("B01");
		}else if("B01_02".equals(page)) {
			forward = mapping.findForward("B01_02");
		} else if ("B01_03".equals(page)) {
			forward = mapping.findForward("B01_03");
		} else if ("B01_04".equals(page)) {
			forward = mapping.findForward("B01_04");
		}
		return forward;
	}
}
