package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.jqgrid.JqGridData;
import jp.co.gesc.base.util.AjaxTokenCheck;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.ApplyStatusGridListService;
import jp.co.gesc.second.valueobject.ApplyStatusGridListVO;
import jp.co.gesc.second.valueobject.ApproveGridListVO;


import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;

/**
*
* File Name: ApplyStatusGridListAction.java (申込案件ステータス)
*
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/11/20		CuiHao		新規作成
**/
public class ApplyStatusGridListAction extends BaseAction {

	/***
	 * doExecute()
	 */
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {


		// 操作区分を取得する
		String actionFlg = request.getParameter("actionFlg");
		// gson化
		Gson gson = new Gson();
        // token チェック Start
		String tokenIdFromPage = (String) request.getParameter("token");
		
		String tokenIdFromSession = (String) request.getSession().getAttribute(SystemConstant.AJAX_TOKEN_ID);
		
		if (AjaxTokenCheck.checkTokenId(tokenIdFromPage, tokenIdFromSession)) {
			List errorReturnList = new ArrayList();
			response.getWriter().println(gson.toJson(new JqGridData(1,1,errorReturnList.size(), errorReturnList)));
			return null;
		}
        // token チェック End

		// 初期化処理/collapseクリック処理
		if ("init".equals(actionFlg) || "update".equals(actionFlg) ) {

			// ストアIDを取得する
			String storeid = (String) request.getSession().getAttribute("StoreCode");
			
			// 申込案件ステータス件数を取得して、画面へ表示する。
			//検索DB:ITO側の V_APLSTATUSCNT 申込情報
			//検索項目:「可決件数」、 「審査中件数 」、 「再申込依頼件数 」、 「契約確認中件数」、 「 契約確認済件数」
			//検索条件：V_APLSTATUSCNT.ストアコード=storeid(パラメタ)
			
			//戻るリストのレイアウト 
			//例：
			//1   可決件数   200
			//2   審査中件数 300
			
			List<ApplyStatusGridListVO> list = getApplyStatusGridList(storeid, request);
			response.setCharacterEncoding("UTF-8");
			// 一覧表示
			response.getWriter().println(gson.toJson(new JqGridData(1,1,list.size(), list)));

		} 

		return null;

	}

	/**
	 * 申込案件ステータスを取得する
	 * 
	 * @param storeid
	 *            ストアID
	 * @param request
	 *            リクエスト
	 * @return 申込案件ステータス
	 * 
	 * @throws なし
	 */
	private List<ApplyStatusGridListVO> getApplyStatusGridList(String storeid,
			HttpServletRequest request) {

		// 処理サービスを取得する
		ApplyStatusGridListService ApplyStatusGridListService = (ApplyStatusGridListService) getService(
				"APPLYSTATUSGRIDLIST_SERVICE", request);
		
		// 可決申込一覧VOを新規する
		ApplyStatusGridListVO ApplyStatusGridListVO = new ApplyStatusGridListVO();
		
		// 可決申込一覧VOに、ストアIDをセットする
		ApplyStatusGridListVO.setStoreid(storeid);
		
		// 一覧取得
		return ApplyStatusGridListService.getApplyStatusGridList(ApplyStatusGridListVO);
	}


}
