package jp.co.gesc.second.web.api;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.web.action.APIBaseAction;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A014Service;
import jp.co.gesc.second.valueobject.A014VO;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;

/**
 * 
 * File Name: GetAccountsAPIAction.java (AccountAPI)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		  2015/02/17		Tomy   　     新規作成
**/
public class GetAccountsAPIAction extends APIBaseAction {

	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		// gson化
		Gson gson = new Gson();
		List tanTouSyaitems = new ArrayList();
		A014Service a014Service = (A014Service)getService("A014A_SERVICE", request);
		A014VO a014vo = new A014VO();
		//ストアコードを取得
		String storeCD = (String)request.getParameter("storeCode");
		a014vo.setAnkuserId("");
		
		//検索条件の設定
		a014vo.setUserId(storeCD);
		
		//担当者情報の照会を行なう
    	tanTouSyaitems = a014Service.getSerachListA(a014vo);
		
    	//検索条件と一致なデータがある場合
		if ((tanTouSyaitems == null) || (tanTouSyaitems.size() == 0)) {
			
		}

		WriteJsonString(response,tanTouSyaitems);
		return null;
	}

}
