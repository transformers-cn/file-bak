package jp.co.gesc.second.web.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.graph.WinDataData;
import jp.co.gesc.base.util.AjaxTokenCheck;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.WinDataService;
import jp.co.gesc.second.valueobject.WinDataVO;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;

/**
* 
* File Name: WinDataAction.java (成約件数、金額)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/22		liq   　     新規作成
**/
public class WinDataAction extends BaseAction {

	@Override
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		
		// ストアコードを取得
		String storeCode = (String) request.getSession().getAttribute("StoreCode");
		
		// gson化
		Gson gson = new Gson();
        // token チェック Start
		String tokenIdFromPage = (String) request.getParameter("token");
		
		String tokenIdFromSession = (String) request.getSession().getAttribute(SystemConstant.AJAX_TOKEN_ID);
		
		if (AjaxTokenCheck.checkTokenId(tokenIdFromPage, tokenIdFromSession)) {
			WinDataVO winDataVO = new WinDataVO();
			response.getWriter().println(gson.toJson(winDataVO));
			return null;
		}
		// token チェック end
		
		// WinDataServiceの宣言
		WinDataService winDataService = (WinDataService)getService("WinData_SERVICE", request);
		
		// 成約件数、金額を取得
		//検索DB: 「成約件数・金額」集計情報（UN2M030）
		//検索項目：「年月」、「成約件数」、「成約金額」
		//検索条件:「成約件数・金額」集計情報(UN2M030).ストアコード = storeCode(パラメタ)
		
		List<WinDataData> winDataList = winDataService.getWinData(storeCode);

		// 成約件数、金額はNullである場合
		if(winDataList.get(0).getXData().size() == 0 || winDataList.get(0).getXData() == null){
			response.getWriter().println(gson.toJson(""));
			return null;
		}
		// 成約件数、金額リストより、画面に表示する
		response.getWriter().println(gson.toJson(winDataList.get(0)));
		return null;
	}

}
