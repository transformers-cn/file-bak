package jp.co.gesc.second.web.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.graph.ApproveDataData;
import jp.co.gesc.base.util.AjaxTokenCheck;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.ApproveDataService;
import jp.co.gesc.second.valueobject.ApproveDataVO;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;

/**
 * 
 * File Name: ApproveDataAction.java (申込件数・承認率)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/21		liq   　     新規作成
**/
public class ApproveDataAction extends BaseAction {

	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		
		
		// 検索条件を取得
		String storeCode = (String) request.getSession().getAttribute("StoreCode");
		// gson化
		Gson gson = new Gson();
        // token チェック Start
		String tokenIdFromPage = (String) request.getParameter("token");
		
		String tokenIdFromSession = (String) request.getSession().getAttribute(SystemConstant.AJAX_TOKEN_ID);
		
		if (AjaxTokenCheck.checkTokenId(tokenIdFromPage, tokenIdFromSession)) {
			ApproveDataVO approveDataVO = new ApproveDataVO();
			response.getWriter().println(gson.toJson(approveDataVO));
			return null;
		}
		// token チェック end
		
		// ApproveDataServiceの宣言
		ApproveDataService approveDataService = (ApproveDataService)getService("ApproveData_SERVICE", request);
		
	   	// 申込件数・承認率を取得
		//検索DB: 「申込件数・金額・承認率」集計情報TBL（UN2M029）
		//検索項目：「ストアコード」、「年月」、「申込件数」、「承認率」、
		//  		「作成日」、「作成時刻」
		//検索条件:「申込件数・金額・承認率」集計情報TBL(UN2M029).ストアコード = storeCode(パラメタ)
		
		List<ApproveDataData> approveDataList = approveDataService.getApproveData(storeCode);
		
		// 申込件数・承認率はNullである場合
		if(approveDataList.get(0).getXData().size() == 0 || approveDataList.get(0).getXData() == null){
			response.getWriter().println(gson.toJson(""));
			return null;
		}
		// 申込件数・承認率リストより、画面に表示する
		response.getWriter().println(gson.toJson(approveDataList.get(0)));

		return null;
	}

}
