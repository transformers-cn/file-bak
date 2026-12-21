package jp.co.gesc.second.web.action;

import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.jqgrid.JqGridData;
import jp.co.gesc.base.util.AjaxTokenCheck;
import jp.co.gesc.base.util.CsvExecutorFactory;
import jp.co.gesc.base.util.UtlElementConverterForNayose;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.EOTGridListService;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.valueobject.CropListVO;
import jp.co.gesc.second.valueobject.EOTGridKeiyakuListVO;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;

/**
*
* File Name: EOTGridListAction.java (満了予定契約)
*
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/11/11		JiangHaoRan		新規作成
*	2.0		2014/04/21		SunJiaYang		GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする
*	3.0		2015/06/02		Jiangmq			GUP
**/
public class EOTGridListAction extends BaseAction {

	public ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		// 操作区分を取得する
		String actionFlg = request.getParameter("actionFlg");

		// gson化
		Gson gson = new Gson();
        // token チェック Start
		String tokenIdFromPage = (String) request.getParameter("token");
		
		String tokenIdFromSession = (String) request.getSession().getAttribute(SystemConstant.AJAX_TOKEN_ID);
		
		if (AjaxTokenCheck.checkTokenId(tokenIdFromPage, tokenIdFromSession)) {
			EOTGridKeiyakuListVO eotGridKeiyakuListVO = new EOTGridKeiyakuListVO();
			response.getWriter().println(gson.toJson(eotGridKeiyakuListVO));
			return null;
		}
		// token チェック end
		
		// 初期化処理
		if ("init".equals(actionFlg)) {
			// ストアIDを取得する
			String storeid = (String) request.getSession().getAttribute("StoreCode");

			// UN2M025から満了予定契約を取得する（「満了予定期間指定」により、該当店舗の契約を取得する）
			List<EOTGridKeiyakuListVO> list = getEOTGridKeiyakuList(storeid, request);

	        // Add By Sunjiayang for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする 2014/04/23 Start
			SecondService secondService = (SecondService) getService("SECOND_SERVICE", request);
			List<CropListVO> corpList= secondService.getCropList(storeid);
			if ((list != null) && (list.size() > 0)) {
				Iterator iterator = list.iterator();
				while(iterator.hasNext()){
					EOTGridKeiyakuListVO eotGridKeiyakuListVO = (EOTGridKeiyakuListVO)iterator.next();
			        if(!UtlElementConverterForNayose.checkCorpNm(corpList,eotGridKeiyakuListVO.getKnjkeinam())) {
			        	eotGridKeiyakuListVO.setCropFlg("0");
			        } else {
			        	eotGridKeiyakuListVO.setCropFlg("1");
			        }
				}
			}
	        // Add By Sunjiayang for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする 2014/04/23 End
	        
			// 一覧表示
			if (list == null || list.size() == 0) {
				response.getWriter().println(gson.toJson(""));
				return null;
			}
			response.setCharacterEncoding("UTF-8");
			response.getWriter().print(gson.toJson(new JqGridData(1, 1, list.size(), list)));

		}

		// 「CSV出力」ボタンを押下する場合
		else if ("csv".equals(actionFlg)) {
			// CSV出力
			outCsvFile(request, response);
		}
		return null;

	}

	/**
	 * 満了予定契約を取得する
	 * 
	 * @param storeid
	 *            ストアID
	 * @param request
	 *            リクエスト
	 * @return 契約一覧
	 */
	private List<EOTGridKeiyakuListVO> getEOTGridKeiyakuList(String storeid, HttpServletRequest request) {

		// 処理サービスを取得する
		EOTGridListService eotGridListService = (EOTGridListService) getService("EOTGRIDLIST_SERVICE", request);
		// UN2M025から満了予定契約を取得する
		//MOD 2014/11/03 Jiangmq For light second 満了予定契約API
		//mod 2015/06/02 Jiangmq for GUP
		return eotGridListService.getEotGridList(storeid, "");
	}

	/**
	 * CSV出力
	 * 
	 * @param request
	 * @param response
	 */
	private void outCsvFile(HttpServletRequest request, HttpServletResponse response) {

		// ストアIDを取得する
		String storeid = (String) request.getSession().getAttribute("StoreCode");
		// 処理サービスを取得する
		EOTGridListService eotGridListService = (EOTGridListService) getService("EOTGRIDLIST_SERVICE", request);

		// UN2M025から満了予定契約を取得する
		// 満了予定契約を取得する
		//MOD 2014/11/03 Jiangmq For light second 満了予定契約API
		//mod 2015/06/02 Jiangmq for GUP
		List<EOTGridKeiyakuListVO> eotGridKeiyakuList = eotGridListService.getEotGridList(storeid, "");

		if (eotGridKeiyakuList != null && eotGridKeiyakuList.size() > 0) {

			// ユーザー名称
			String storeName = (String) request.getSession().getAttribute("StoreName");

			// CSV出力
			CsvExecutorFactory.createCsvWriter(0).executeCSVManryou(SystemConstant.GRAPH_CACHE_EOTGRIDLIST,
					eotGridKeiyakuList, response, storeName);
		}
	}

}
