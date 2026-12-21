package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.jqgrid.JqGridData;
import jp.co.gesc.base.util.AjaxTokenCheck;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.ApproveGridListService;
import jp.co.gesc.second.valueobject.ApproveGridListVO;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;

/**
*
* File Name: ApproveGridListAction.java (グリッド_可決申込一覧)
*
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/11/20		CuiHao		新規作成
**/
public class ApproveGridListAction extends BaseAction {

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
		// 初期化処理
		if ("init".equals(actionFlg)) {

			// ストアIDを取得する
			String storeid = (String) request.getSession().getAttribute("StoreCode");
			
			// 申込状態（可決・条件付け可決）
			String knjhantei = request.getParameter("knjhantei");

			// グリッド_可決申込一覧を取得
			//検索DB: ITO側のV_APLAGREESEARCH
			//検索項目：「ストアコード」、「仮）承認番号」、「取引種類」、「申込者名」、
			//  		「案件担当者名」、「ステータス」、「代表物件」、「リース料」
			//  		「物件金額」、「回数」、「取組条件」、「申込受付日」
			//  		「契約出力ボタンFlag」
			//検索条件:①V_APLAGREESEARCH.ストアコード = storeid(パラメタ)
			//		   ② AND V_APLAGREESEARCH.ステータス = knjhantei(パラメタ) ＊入力場合のみ
			
			List<ApproveGridListVO> list = getApproveGridList(storeid,
					knjhantei, request);
			
			// 可決申込一覧はNullである場合
			if(list == null || list.size() == 0){
				response.getWriter().println(gson.toJson(""));
				return null;
			}
			
			response.setCharacterEncoding("UTF-8");
			// 一覧表示
			response.getWriter().println(gson.toJson(new JqGridData(1,1,list.size(), list)));

		} 
		return null;

	}

	/**
	 * グリッド_可決申込一覧を取得する
	 * 
	 * @param storeid
	 *            ストアID
	 * @param knjhantei
	 *            申込状態
	 * @param request
	 *            リクエスト
	 * @return 可決申込一覧
	 * 
	 * @throws なし
	 */
	private List<ApproveGridListVO> getApproveGridList(String storeid,
			String knjhantei, HttpServletRequest request) {

		// 処理サービスを取得する
		ApproveGridListService approveGridListService = (ApproveGridListService) getService(
				"APPROVERIDLIST_SERVICE", request);
		
		// 可決申込一覧VOを新規する
		ApproveGridListVO approveGridListVO = new ApproveGridListVO();
		
		// 可決申込一覧VOに、ストアIDをセットする
		approveGridListVO.setStoreid(storeid);
		
		// 可決申込一覧VOに、申込状態をセットする
		approveGridListVO.setKnjhantei(StringUtil.nullToBlank(knjhantei));
		
		// 一覧取得
		return approveGridListService.getApproveGridList(approveGridListVO);
	}


}
