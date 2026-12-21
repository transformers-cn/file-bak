package jp.co.gesc.second.web.api;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.exception.APIException;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.util.StringEdit;
import jp.co.gesc.base.web.action.APIBaseAction;
import jp.co.gesc.base.web.action.ActionStatus;
import jp.co.gesc.second.service.A016Service;
import jp.co.gesc.second.service.A017Service;
import jp.co.gesc.second.service.AccountCheckService;
import jp.co.gesc.second.service.GetSearchUserInfoService;
import jp.co.gesc.second.valueobject.A016WinFormVO;
import jp.co.gesc.second.valueobject.A017VO;

import org.apache.commons.lang.StringUtils;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

/**
 * 
 * File Name: AccountAPIAction.java (AccountAPI)
 * ----------------------------------------------------------- When CHG.NUM Who
 * Why ----------------------------------------------------------- 　1.0
 * 2015/02/17 ri 　 新規作成
 **/
public class AccountCheckAPIAction extends APIBaseAction {
	

	public Boolean isError = false;
	
	public Boolean isOutPut = true;
	public Boolean getIsError() {
		return isError;
	}

	public void setIsError(Boolean isError) {
		this.isError = isError;
	}
	public Boolean getIsOutPut() {
		return isOutPut;
	}

	public void setIsOutPut(Boolean isOutPut) {
		this.isOutPut = isOutPut;
	}
	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		// gson化
		Gson gson = new Gson();
		
		List tanTouSyaitems = new ArrayList();
		AccountCheckService  accountCheckService = (AccountCheckService)getService("AccountCheck_SERVICE", request);
		
		
		String toBeAddedUserData = request.getParameter("toBeAddedUserData");		
		String toBeUpdatedUserData = request.getParameter("toBeUpdatedUserData");
		String toBeDeletedUserData = request.getParameter("toBeDeletedUserData");
//		String toBeAddedUserData = "[{'ankuserId':'SSGXXG401','ankCanUsePaymentPlan':'0','ankCanUseShiharaisyo':'0','ankCanUseMousikomisy':'0','ankCanUseToriadukai':'0','ankCanUseWebmousikom':'0','ankJudgeresultNotice':'','ankPrivilegeUserFlg':''},{'ankuserId':'SSGXXG402','ankCanUsePaymentPlan':'0','ankCanUseShiharaisyo':'0','ankCanUseMousikomisy':'0','ankCanUseToriadukai':'0','ankCanUseWebmousikom':'0','ankJudgeresultNotice':'','ankPrivilegeUserFlg':''}]";
//		String toBeUpdatedUserData = "[{'ankuserId':'SSGXXG401','ankCanUsePaymentPlan':'1','ankCanUseShiharaisyo':'1','ankCanUseMousikomisy':'1','ankCanUseToriadukai':'1','ankCanUseWebmousikom':'1','ankJudgeresultNotice':'','ankPrivilegeUserFlg':''},{'ankuserId':'SSGXXG402','ankCanUsePaymentPlan':'1','ankCanUseShiharaisyo':'1','ankCanUseMousikomisy':'1','ankCanUseToriadukai':'1','ankCanUseWebmousikom':'1','ankJudgeresultNotice':'','ankPrivilegeUserFlg':''}]";
//		String toBeDeletedUserData = "[{'ankuserId':'SSGXXG002'},{'ankuserId':'SSGXXG003'}]";
		
		ArrayList<A016WinFormVO>	toBeAddedUserList = gson.fromJson(toBeAddedUserData, new TypeToken<List<A016WinFormVO>>(){}.getType());
		ArrayList<A016WinFormVO> toBeUpdatedUserList = gson.fromJson(toBeUpdatedUserData, new TypeToken<List<A016WinFormVO>>(){}.getType());		
		ArrayList<A016WinFormVO> toBeDeletedUserList = gson.fromJson(toBeDeletedUserData, new TypeToken<List<A016WinFormVO>>(){}.getType());
		
		
		
		ArrayList<A016WinFormVO> failedUserList = new ArrayList<A016WinFormVO>();
		
		ArrayList<A016WinFormVO> allUserList = new ArrayList<A016WinFormVO>();
		
		if (toBeAddedUserList != null) {
			//allUserList.addAll(toBeAddedUserList);
			for (A016WinFormVO a016WinFormVO : toBeAddedUserList) {
				tanTouSyaitems = accountCheckService.getSerachList(a016WinFormVO);
				
				if (tanTouSyaitems.size() > 0) {
					a016WinFormVO.setExceptionMessage(a016WinFormVO.getAnkEmail() + "が重複しています。");
					failedUserList.add(a016WinFormVO);
				}
			}
		}
		
		if (toBeUpdatedUserList != null) {
			//allUserList.addAll(toBeUpdatedUserList);
			for (A016WinFormVO a016WinFormVO : toBeUpdatedUserList) {
				tanTouSyaitems = accountCheckService.getSerachList(a016WinFormVO);
				
				if (tanTouSyaitems.size() > 0) {
					a016WinFormVO.setExceptionMessage(a016WinFormVO.getAnkEmail() + "が重複しています。");
					failedUserList.add(a016WinFormVO);
				}
			}
		}
		
		if (toBeDeletedUserList != null) {
			allUserList.addAll(toBeDeletedUserList);
		}
		
		
		ActionStatus as;
		if (failedUserList.size()>0) {
			isError = true;
			as = new ActionStatus(ActionStatus.ERROR_BUSINESS,failedUserList);
		}
		else {
			as = new ActionStatus(ActionStatus.NORMORL,failedUserList);
		}
		
		if (isOutPut || isError){
			WriteJsonString(response,as);
		}
		
		return null;
	}
}