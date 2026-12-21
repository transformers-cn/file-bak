package jp.co.gesc.second.web.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.graph.EOTListData;
import jp.co.gesc.base.util.AjaxTokenCheck;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.EOTListService;
import jp.co.gesc.second.valueobject.EOTListVO;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;

/**
 * 
 * File Name: EOTListAction.java (満了予定契約件数)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/12		liq   　     新規作成
**/
public class EOTListAction extends BaseAction {

	@Override
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		
		// ストアコードを取得
		String storeCode = (String) request.getSession().getAttribute("StoreCode");
		// gson化用
		Gson gson = new Gson();
		// token チェック Start
		String tokenIdFromPage = (String) request.getParameter("token");
		
		String tokenIdFromSession = (String) request.getSession().getAttribute(SystemConstant.AJAX_TOKEN_ID);
		
		if (AjaxTokenCheck.checkTokenId(tokenIdFromPage, tokenIdFromSession)) {
			EOTListVO eotListVO = new EOTListVO();
			response.getWriter().println(gson.toJson(eotListVO));
			return null;
		}
		// token チェック end
		
		// eotListServiceの宣言
		EOTListService eotListService = (EOTListService)getService("EOTList_SERVICE", request);
		
		// 満了予定契約件数グラフのデータを取得
		//検索DB: 「満了予定契約」集計情報（UN2M027）
		//検索項目：「年」、「満了予定件数」、「再リースフラグ」
		//検索条件:「満了予定契約」集計情報(UN2M027).ストアコード = storeCode(パラメタ)
		
		List<EOTListData> eotList = eotListService.getEOTList(storeCode);
		
		// 満了予定契約件数はNullである場合
		if(eotList.get(0).getXData().size() == 0 || eotList.get(0).getXData() == null){
			response.getWriter().println(gson.toJson(""));
			return null;
		}
		// 満了予定契約件数リストより、画面に表示する
		response.setCharacterEncoding("UTF-8");
		response.getWriter().println(gson.toJson(eotList.get(0)));


		return null;
	}

}
