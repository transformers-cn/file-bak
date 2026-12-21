package jp.co.gesc.second.web.action;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A017Service;
import jp.co.gesc.second.valueobject.A017VO;
import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.util.EnvPropertyUtil;
import jp.co.gesc.base.util.StringEdit;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.valueobject.LogCommandVO;
import jp.co.gesc.second.web.form.A017Form;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.springframework.beans.support.PagedListHolder;


/**
* Classification: GE Confidential
* File Name: A017LAction.java (担当者追加アクション)
*　　　　 
* Created: 2008/7/16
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
*	1.0		2008/7/16		Sun Yao		新規作成
**/
public class A017Action extends BaseAction {

	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		A017Form acctForm = (A017Form) form;
		A017Service a017Service = (A017Service)getService("A017_SERVICE", request);
		List tanTouSyaitems = new ArrayList();
		A017VO sedA017vo = new A017VO();
		sedA017vo = acctForm.getA017vo();
		//logServiceの宣言
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);
		
		//担当者の空きユーザIDリスト
		List userIDList = new ArrayList();

		if("FRI".equals(acctForm.getMode())){
			
			sedA017vo.setUserIdText(SystemConstant.THREE_ZERO);
			
			sedA017vo.setUserIdPing((String)request.getSession().getAttribute("StoreCode"));
		}
		if ("SEL".equals(acctForm.getMode()) || "FRI".equals(acctForm.getMode())) {		
			//担当者の空きユーザIDリストを取得
        	tanTouSyaitems = a017Service.getSerachList(sedA017vo);

			long userDisplayLong = Integer.parseInt(sedA017vo.getUserIdText());

			//ユーザIDフラグ
			boolean isExist = true;
			
			int k = 0; 
			
			//担当者の空きユーザIDリストにユーザIDを取得
			for(int numCount = 0;numCount<10 && userDisplayLong < 1000;){
				isExist = true;
				for(int j = k; j < tanTouSyaitems.size(); j++){
					A017VO a017vo01 = (A017VO)tanTouSyaitems.get(j);
					if(userDisplayLong == Integer.parseInt(a017vo01.getAnkuserId().substring(6,9))){
						isExist = false;
						k = j + 1;
						break;
					}
				}
				if (isExist) {
					
					//担当者の空きユーザIDリストにユーザIDを追加
					userIDList.add(sedA017vo.getUserIdPing() + StringEdit.padLeft(String.valueOf(userDisplayLong),'0',3));
					numCount++;
				}
				userDisplayLong = userDisplayLong +1;
			}
			
			if(userIDList == null || userIDList.size() == 0){
				
				a017Service.setMessage(MessageConstant.ERR063);// 該当するアカウントが見っかりまさん。 
				
			}
			
			PagedListHolder itemList = new PagedListHolder(userIDList);
			// 画面一覧対象の設定
			acctForm.setPageList(itemList);
			
			
			acctForm.setPageSize("2");
			acctForm.setMinPageNum("1");
			acctForm.setPageCountNum("1");
			if(userIDList.size()%2==0){
				acctForm.setMaxPageCount(String.valueOf(userIDList.size()/2));
			}else{
				acctForm.setMaxPageCount(String.valueOf(userIDList.size()/2+1));
			}
			if (Integer.valueOf(acctForm.getPagesCount()) <=5) {
				acctForm.setMaxPageNum(String.valueOf(Integer.valueOf(acctForm.getPagesCount()) + 1));
			} else {
				acctForm.setMaxPageNum("6");
			}
			
			
		}else if("NUM".equals(acctForm.getMode())||"NEX".equals(acctForm.getMode())||"PRE".equals(acctForm.getMode())) {
			acctForm.setPageCountNum(request.getParameter("pageCountNum"));

		}
		
		//request.setAttribute("userIDList",userIDList);
		
		
		//ログを登録
		logService.updateLog("A017", "担当者追加", "検索", request);
		return mapping.findForward("success");
	}
}