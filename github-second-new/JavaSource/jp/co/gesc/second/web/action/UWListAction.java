package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;
import com.ibm.ws.webservices.engine.client.Stub;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.jqgrid.JqGridData;
import jp.co.gesc.base.util.AjaxTokenCheck;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.UWListService;
import jp.co.gesc.second.valueobject.UWListVO;
//import jp.gecapital.www.schema.ei.ito.apl.AplSearchInType;
//import jp.gecapital.www.schema.ei.ito.apl.AplSearchOutDetail;
//import jp.gecapital.www.wsdl.ei.ito.ESBAplService.ESBAplPortType;
//import jp.gecapital.www.wsdl.ei.ito.ESBAplService.ESBAplService;
//import jp.gecapital.www.wsdl.ei.ito.ESBAplService.ESBAplServiceLocator;

/**
 * 
 * File Name: UWListAction.java (審査結果一覧)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/14		liq   　     新規作成
**/
public class UWListAction extends BaseAction {

	@SuppressWarnings("unchecked")
	@Override
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// uwListServiceの宣言
		UWListService uwListService = (UWListService)getService("UWList_Service", request);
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
		// 検索条件を取得
		String storeCode = (String) request.getSession().getAttribute("StoreCode");
		// ログインユーザID
		String ankcreatorcd = null;
		// ログインフラグ変数を取得する
		String SanyoAgent = (String)request.getSession().getAttribute("SanyoAgent");
		// 社外の場合
		if("0".equals(SanyoAgent)){
		    // ログインユーザID
			ankcreatorcd = (String) request.getSession().getAttribute("userId");
		}
		// 社内の場合
		if("1".equals(SanyoAgent)){
		    // ログインユーザID
			ankcreatorcd= (String)request.getSession().getAttribute("CanUseWebSsoId");
		}
		
		// UWListVO
		UWListVO uwListVO = new UWListVO();
		// ストアコード
		uwListVO.setStoreId(storeCode);
		// ログインユーザID
		uwListVO.setAnkcreatorcd(ankcreatorcd);

		// 審査結果一覧を取得
		// 検索DB: Second申込履歴（UN1M020）、ITO側のT_WMFAPLINF_HONBAN、V_APLJDGSTATE_APL_HONBAN
		// 検索項目：「契約書出力の制御フラグ」、「審査ステータス」、「申込者名」、「整理番号」
		// 検索条件:①Second申込履歴（UN1M020).ストアコード = storeCode(パラメタ)
		//          ②Second申込履歴（UN1M020).案件登録者CD = ankcreatorcd(パラメタ)
		//          ③T_WMFAPLINF_HONBAN.WEB申込番号 = Second申込履歴（UN1M020).WEB申込番号
		//          ④V_APLJDGSTATE_APL_HONBAN.整理番号 = Second申込履歴（UN1M020).整理番号
		
	    List<UWListVO> uwList = uwListService.getUWList(uwListVO);
		
	    //審査結果VOリストを取得できない場合、下記処理を実行する。
		if((uwList == null) || uwList.size() == 0 ){
			
		// 審査結果VOリストを取得できる場合、下記処理を実行する。
		}else{
			// コード形式を設定する
			response.setCharacterEncoding("UTF-8");
			// 審査結果VOリストより、画面に表示する
			response.getWriter().println(gson.toJson(new JqGridData(1,1,uwList.size(), uwList)));
		}
		return null;
	}

}
