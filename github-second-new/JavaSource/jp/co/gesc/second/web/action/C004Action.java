package jp.co.gesc.second.web.action;


import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.springframework.beans.support.PagedListHolder;


import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.C002Service;
import jp.co.gesc.second.web.form.C004Form;
import jp.co.gesc.second.valueobject.C002VO;

/**
*
* File Name: C004Action.java (ストアコード検索画面用アクション)
*　　　　 
* Created: 2009/10/09
* Original Author: CHENXF(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 
* Last Modify $Modtime: 
* $Workfile:
* $Revision:
* $Author:
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*
* 1.0        2009/10/08  	   CHENXF(DHC)　   新規作成
*
************************************************************/
public class C004Action extends BaseAction{
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {

		// フォームを取得する		
		C004Form c004Form = (C004Form)form;
		//　遷移先
		String forward = "";
		//　アクションモード
		String strMode = c004Form.getMode();
		// サッビスのオブジェックトを取得する
		C002Service c002Service = (C002Service) getService("C002_SERVICE",request);		
		
		// 画面初期化表示
		if ("INI".equals(strMode)) {
			// フォーム初期化
			c004Form.init();
			// 個別変更・照会―初期画面に遷移する。
			forward = "ini";
			
		// 検索
		} else if ("SEL".equals(strMode)) {
			// 入力した検索条件をC002VOに退避
			C002VO c002VO = c004Form.getC002VO(); 
			
			// 入力した検索条件の妥当性チェック
			String checkflg = c002Service.checkInput(c002VO);
			
			// 入力した検索条件は有効
			if (checkflg == "0") {
				// 指定された検索条件で、携帯情報ﾏｽﾀを検索する。
				List item = c002Service.getSearchList(c002VO);
				// 照会結果はFormに格納する
				c004Form.setRsList(item);
				
				PagedListHolder itemList = new PagedListHolder(item);
				//画面一覧対象の設定			
				c004Form.setPageList(itemList);			
				//画面一覧対象の毎でページ設定			
				c004Form.setMaxRows(SystemConstant.STORESEARCH_MAX_PAGE);			
				//100件毎でページ切替で検索結果を表示する
				c004Form.setPageSize(SystemConstant.STORESEARCH_MAX_PAGE);
				
				//MOD BY WangAi FOR GEA_SECOND改善 START
				c004Form.setMaxRows(SystemConstant.STORESEARCH_MAX_PAGE);
				c004Form.setPageSize(SystemConstant.STORESEARCH_MAX_PAGE);
				c004Form.setMinPageNum("1");
				c004Form.setPageCountNum("1");
				if(item.size()%Integer.parseInt(SystemConstant.STORESEARCH_MAX_PAGE)==0){
					c004Form.setMaxPageCount(String.valueOf(item.size()/Integer.parseInt(SystemConstant.STORESEARCH_MAX_PAGE)));
				}else{
					c004Form.setMaxPageCount(String.valueOf(item.size()/Integer.parseInt(SystemConstant.STORESEARCH_MAX_PAGE)+1));
				}
				if (Integer.valueOf(c004Form.getPagesCount()) <=5) {
					c004Form.setMaxPageNum(String.valueOf(Integer.valueOf(c004Form.getPagesCount()) + 1));
				} else {
					c004Form.setMaxPageNum("6");
				}
				if("NUM".equals(c004Form.getMode())||"NEX".equals(c004Form.getMode())||"PRE".equals(c004Form.getMode())) {
					c004Form.setPageCountNum(request.getParameter("pageCountNum"));
				}
				// MOD BY WangAi FOR GEA_SECOND改善 END
			
			// 検索結果リストをクリア 
			} else {
				c004Form.setPageList(null);
			}
			
			// ストアマスタ検索結果を自画面に表示する。
			forward = "sel";
			// 検索
		} else if ("REF".equals(strMode)) {
			// ストアコード
			request.getSession().setAttribute("SELStoreCode", c004Form.getAnkStrcd());
			c004Form.setMode("");
			// ストアコード入力表示画面に遷移する。
			forward = "success";
			
			// 「前へ」、「次へ」
		} else if ("NEX".equals(c004Form.getMode()) || "PRE".equals(c004Form.getMode()) || "NUM".equals(c004Form.getMode())) {
			forward = "sel";
		}

		// 画面遷移
		return mapping.findForward(forward);
	}
}
