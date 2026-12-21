package jp.co.gesc.second.web.api;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.web.action.APIBaseAction;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A02602Service;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;

/**
 * 
 * File Name: TantouPersonAPIAction.java (担当者API)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		  2014/10/23		Tomy   　     新規作成
**/
public class TantouPersonAPIAction extends APIBaseAction {

	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		// gson化
		Gson gson = new Gson();
		
		// ApproveDataServiceの宣言
		A02602Service a02602Service = (A02602Service)getService("A02602_SERVICE", request);
		String ankacars = (String) request.getSession().getAttribute("ankAcars");
		List storeUserMailsList = a02602Service.getStoreUserMailsList("SSGXXG", "曽成１", ankacars);
		  
		// 申込件数・承認率リストより、画面に表示する
		WriteJsonString(response,storeUserMailsList);
		return null;
	}

}
