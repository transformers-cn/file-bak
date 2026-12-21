package jp.co.gesc.second.web.api;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.web.action.APIBaseAction;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A028Service;
import jp.co.gesc.second.valueobject.A028VO01;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;

/**
 * 
 * File Name: ItemAPIAction.java (ï®åèAPI)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*Å@1.0		  2014/10/21		Tomy   Å@     êVãKçÏê¨
**/
public class ItemAPIAction extends APIBaseAction {

	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		// gsonâª
		Gson gson = new Gson();
		
		// ï®åèDataServiceÇÃêÈåæ
		A028Service a028Service = (A028Service)getService("A028_SERVICE", request);
		List<A028VO01> itemTypeList = a028Service.getItemType("6");
		
		List<A028VO01> itemNameList = a028Service.getItemName("6", "SSGXXG");
		
		WriteJsonString(response,itemNameList);
		return null;
	}

}
