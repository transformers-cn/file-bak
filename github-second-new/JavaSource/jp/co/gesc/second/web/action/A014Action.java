package jp.co.gesc.second.web.action;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A014Service;
import jp.co.gesc.second.valueobject.A014VO;
import jp.co.gesc.second.web.form.A014Form;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.springframework.beans.support.PagedListHolder;

/**
* Classification: GE Confidential
* File Name: A014Action.java (担当者照会アクション)
*　　　　 
* Created: 2008/7/8
* Original Author: Sun Yao(DHC)
*
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:45:06 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/8		Sun Yao		新規作成
**/
public class A014Action extends BaseAction {
	
	//ストアコードの変数
	public String storeCD;
	
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		A014Form acctForm = (A014Form) form;
		A014Service a014Service = (A014Service)getService("A014_SERVICE", request);
		
		List tanTouSyaitems = new ArrayList();
		
		//メニューからの処理モード
		if ("INI".equals(acctForm.getMode())) {
			acctForm.setPageList(null);
			request.setAttribute("err", "");
		} else if ("SEL".equals(acctForm.getMode())) {
			A014VO a014vo = acctForm.getA014vo();
			
			//ストアコードを取得
			storeCD = (String)request.getSession().getAttribute("StoreCode");
			String userDisplayLong = a014vo.getUserIdText();
			
			if(userDisplayLong == null || userDisplayLong.equals("") || userDisplayLong.equals("3桁の半角英数字で入力してください")){
				a014vo.setAnkuserId("");
				acctForm.setUserIdText("000");
			} else {
				a014vo.setAnkuserId(storeCD + userDisplayLong);
				acctForm.setUserIdText(userDisplayLong);
			}
			//検索条件の設定
			a014vo.setUserId(storeCD);
			//担当者情報の照会を行なう
        	tanTouSyaitems = a014Service.getSerachList(a014vo);
        	
    		//検索条件と一致なデータがある場合
			if ((tanTouSyaitems == null) || (tanTouSyaitems.size() == 0)) {
				tanTouSyaitems = new ArrayList();
				acctForm.setPageList(null);
				// mod 20181210 メッセージ変更 start
				String err063 = "該当するアカウントが見つかりません。";
				// mod 20181210 メッセージ変更 end
				request.setAttribute("err", err063);
				return mapping.findForward("sel");
			}
			
			PagedListHolder itemList = new PagedListHolder(tanTouSyaitems);
			// 画面一覧対象の設定
			acctForm.setPageList(itemList);

			acctForm.setPageSize("10");
			acctForm.setMinPageNum("1");
			acctForm.setPageCountNum("1");
			if(tanTouSyaitems.size()%2==0){
				acctForm.setMaxPageCount(String.valueOf(tanTouSyaitems.size()/2));
			}else{
				acctForm.setMaxPageCount(String.valueOf(tanTouSyaitems.size()/2+1));
			}
			if (Integer.valueOf(acctForm.getPagesCount()) <=5) {
				acctForm.setMaxPageNum(String.valueOf(Integer.valueOf(acctForm.getPagesCount()) + 1));
			} else {
				acctForm.setMaxPageNum("6");
			}
			
			return mapping.findForward("sel");
		} else if ("SEL2".equals(acctForm.getMode())) {
			A014VO a014vo = acctForm.getA014vo();
			
			//ストアコードを取得
			storeCD = (String)request.getSession().getAttribute("StoreCode");
			
			a014vo.setAnkuserId("");
			acctForm.setUserIdText("000");
			acctForm.getA014vo().setUserIdText("");
			
			//検索条件の設定
			a014vo.setUserId(storeCD);
			//担当者情報の照会を行なう
        	tanTouSyaitems = a014Service.getSerachList(a014vo);
        	
    		//検索条件と一致なデータがある場合
			if ((tanTouSyaitems == null) || (tanTouSyaitems.size() == 0)) {
				tanTouSyaitems = new ArrayList();
				acctForm.setPageList(null);
				// mod 20181210 メッセージ変更 start
				String err063 = "該当するアカウントが見つかりません。";
				// mod 20181210 メッセージ変更 end
				request.setAttribute("err", err063);
				return mapping.findForward("sel");
			}
			
			PagedListHolder itemList = new PagedListHolder(tanTouSyaitems);
			// 画面一覧対象の設定
			acctForm.setPageList(itemList);

			acctForm.setPageSize("10");
			acctForm.setMinPageNum("1");
			acctForm.setPageCountNum("1");
			if(tanTouSyaitems.size()%2==0){
				acctForm.setMaxPageCount(String.valueOf(tanTouSyaitems.size()/2));
			}else{
				acctForm.setMaxPageCount(String.valueOf(tanTouSyaitems.size()/2+1));
			}
			if (Integer.valueOf(acctForm.getPagesCount()) <=5) {
				acctForm.setMaxPageNum(String.valueOf(Integer.valueOf(acctForm.getPagesCount()) + 1));
			} else {
				acctForm.setMaxPageNum("6");
			}
			
			return mapping.findForward("sel");
		} else if("NUM".equals(acctForm.getMode())||"NEX".equals(acctForm.getMode())||"PRE".equals(acctForm.getMode())) {
			acctForm.setPageCountNum(request.getParameter("pageCountNum"));
			return mapping.findForward("sel");

		}
		return mapping.findForward("sel");
	}
}