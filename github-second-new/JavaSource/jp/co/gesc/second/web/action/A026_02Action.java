//Classification: GE Confidential
package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.service.SystemInfoService;
import jp.co.gesc.base.util.EnvPropertyUtil;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.valueobject.CTSVO;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A02602Service;
import jp.co.gesc.second.valueobject.A026VO01;
import jp.co.gesc.second.web.form.A026_02Form;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.springframework.beans.support.PagedListHolder;

/**
 * 
 * File Name: A026_02Action.java (ＷＥＢ申込(登録済担当者検索)フォーム)
 * 
 * Original Author: CuiShunlin(DHC)
 *
 * Classification: GE Confidential
 * 
 *-----------------------------------------------------------
 * [VSS HISTORY]
 * Last Check In $Date: 2009/02/24 07:45:19 $
 * Last Modify $Modtime: $
 * $Workfile: $
 * $Revision: 1.1 $
 * $Author: dhconadmin $
 *-----------------------------------------------------------
 *　Version      When            Who            Why
 *-----------------------------------------------------------
 *	1.0		2012/9/7		CuiShunlin		新規作成
 *	2.0		2015/06/30		Jiangmq			second+000アカウント無視
 */
public class A026_02Action extends BaseAction {

	public ActionForward doExecute(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws Exception {

		A026_02Form actForm = (A026_02Form) form;

		String mode = (String) request.getParameter("mode");

		ActionForward forward = new ActionForward();

		A02602Service a02602Service = (A02602Service) getService("A02602_SERVICE", request);

		// メニューからのリンク
		if ("SEL".equals(mode)) {

			List items = null;
			
			//セッションから取得されたストアコード
			String storeCode =(String)request.getSession().getAttribute("StoreCode");
			
			//案件担当者名
			String userName = java.net.URLDecoder.decode(request.getParameter("storeUserName"), "utf-8");
			
			// ADD 2015/06/30 Jiagnmq for second+000アカウント無視 Start
			//second+
			String ankacars = (String) request.getSession().getAttribute("ankAcars");
			// ADD 2015/06/30 Jiagnmq for second+000アカウント無視 End
			if (userName == null) {
				userName = actForm.getStoreUserName();
			} else {
				actForm.setStoreUserName(userName);
				request.removeAttribute("storeUserName");
			}
			//最大表示件数を設定
			if (actForm.getMaxRows() == 0) {
				actForm.setMaxRows(10);
			}

			//案件担当者名によって登録済担当者情報を検索する
			// mod 2015/06/30 Jiagnmq for second+000アカウント無視
			items = a02602Service.getStoreUserMailsList(storeCode, userName, ankacars);

			if (items != null && items.size() > 0) {

				PagedListHolder itemList = new PagedListHolder(items);
				// 画面一覧対象の設定
				actForm.setPageList(itemList);
				
				actForm.setPageSize(String.valueOf(actForm.getMaxRows()));
				actForm.setMinPageNum("1");
				actForm.setPageCountNum("1");
				if(items.size() % actForm.getMaxRows() == 0){
					actForm.setMaxPageCount(String.valueOf(items.size()/actForm.getMaxRows()));
				}else{
					actForm.setMaxPageCount(String.valueOf(items.size()/actForm.getMaxRows() + 1));
				}
				
				if (Integer.valueOf(actForm.getPagesCount()) <=5) {
					actForm.setMaxPageNum(String.valueOf(Integer.valueOf(actForm.getPagesCount()) + 1));
				} else {
					actForm.setMaxPageNum("6");
				}
				
			} else {
				actForm.setPageList(null);
			}
			
			forward = mapping.findForward("success");

		}else if("NUM".equals(actForm.getMode())||"NEX".equals(actForm.getMode())||"PRE".equals(actForm.getMode())) {
			
			actForm.setPageCountNum(request.getParameter("pageCountNum"));
			
			// 処理を初期化します
			actForm.setPageSize(String.valueOf(actForm.getMaxRows()));
			request.setAttribute("maxRows", actForm.getMaxRows());
		}
		forward = mapping.findForward("success");
		return forward;
	}
}