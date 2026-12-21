package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.EOTGridListService;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;

/**
 * 
 * File Name: EotContractAPIAction.java (ñûóπó\íËå_ñÒAPI)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*Å@1.0		  2014/10/21		Tomy   Å@     êVãKçÏê¨
**/
public class EotContractAction extends BaseAction {

	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		// gsonâª
		Gson gson = new Gson();
		String storeCode = (String) request.getParameter("storeCode");

		// ñûóπó\íËå_ñÒServiceÇÃêÈåæ
		EOTGridListService eotGridListService = (EOTGridListService) getService(
				"EOTGRIDLIST_SERVICE", request);
		@SuppressWarnings("rawtypes")
		// mod 2015/06/02 jiangmq for GUP
		List eotGridList = eotGridListService.getEotGridList(storeCode, "GUP");
		request.getSession().setAttribute("GUPData", eotGridList);
		@SuppressWarnings("rawtypes")
		List tmpList = new ArrayList();
		if (eotGridList == null) {
			// NOP
		} else if (eotGridList.size() <= 10) {
			tmpList = eotGridList;
		} else {
			tmpList = eotGridList.subList(0, 10);
		}

		WriteJsonString(response,tmpList);
		return null;
	}

}
