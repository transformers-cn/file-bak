package jp.co.gesc.second.web.api;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.web.action.APIBaseAction;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A027Service;
import jp.co.gesc.second.valueobject.A027VO01;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;

/**
 * 
 * File Name: ItemAPIAction.java (TDB引用API)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		  2014/10/21		Tomy   　     新規作成
**/
public class TDBDataAPIAction extends APIBaseAction {

	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		// gson化
		Gson gson = new Gson();
		
		// TDB引用DataServiceの宣言
		A027Service a027Service = (A027Service)getService("A027_SERVICE", request);
		A027VO01 a027vo01 = new A027VO01();
		a027vo01.setTdbcd("985490731");
		A027VO01 a027VO01 = a027Service.getDataFromESBTDBService(a027vo01);
		
		// TDB引用
		System.out.println(gson.toJson(a027VO01));
		WriteJsonString(response,a027VO01);
		return null;
	}

}
