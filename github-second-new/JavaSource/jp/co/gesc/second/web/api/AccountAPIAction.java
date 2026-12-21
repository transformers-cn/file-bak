package jp.co.gesc.second.web.api;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.util.IDCodeGenerator;
import jp.co.gesc.base.util.PwdUtil;
import jp.co.gesc.base.util.StringEdit;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.web.action.ActionStatus;
import jp.co.gesc.second.service.A016Service;
import jp.co.gesc.second.service.A017Service;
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
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		  2015/02/17	Tomy   　     新規作成
* 2.0		  2015/05/21	Jiangmq	Second+ パスワード初期化設定
**/
public class AccountAPIAction extends AccountCheckAPIAction {

	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		//check error
		isOutPut  = false;
		super.doExecute(mapping, form, request, response);
		
		if (isError) return null;
		
		// gson化
		Gson gson = new Gson();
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
		//A016Serviceの宣言
		A016Service a016Service = (A016Service)getService("A016_SERVICE", request);
		//logServiceの宣言
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);
		
		// パスワード初期化処理???
		// insert
		if (toBeAddedUserList != null) {
			IDCodeGenerator de = new IDCodeGenerator();
			A017VO sedA017vo = new A017VO();
			List existingUsers = new ArrayList();
			int currentUserIdIndex = 0;
			int existingUserIndex=0;
			for (int i = 0; i < toBeAddedUserList.size(); i++) {
				boolean canUseOldList = true;
				A016WinFormVO a016vo = toBeAddedUserList.get(i);
				
				//担当者の空きユーザIDリスト
				sedA017vo.setUserIdText(SystemConstant.THREE_ZERO);				
				sedA017vo.setUserIdPing(a016vo.getStoreCode());
				
				A017Service a017Service = (A017Service)getService("A017_SERVICE", request);
				// need to load new user list
				if (i == 0 || i >= 1 && !a016vo.getStoreCode().equals(toBeAddedUserList.get(i - 1).getStoreCode())) {
					//担当者の空きユーザIDリストを取得
					existingUsers = a017Service.getSerachList(sedA017vo);
					canUseOldList = false;
					currentUserIdIndex = 0;
					existingUserIndex=0;
				}
				boolean hasFindedTheID = false;
				
				//担当者の空きユーザIDリストにユーザIDを取得
				while(currentUserIdIndex < 46656){
					//0 1
					while(existingUserIndex < existingUsers.size()){
						A017VO a017vo01 = (A017VO)existingUsers.get(existingUserIndex);
						// if cursor equals id, do nothing
						if(currentUserIdIndex == de.stringToNumeric(a017vo01.getAnkuserId().substring(6,9),36)){
							existingUserIndex++;
							currentUserIdIndex++;
						}else {
							//担当者の空きユーザIDリストにユーザIDを追加
							a016vo.setAnkuserId(sedA017vo.getUserIdPing() + StringEdit.padLeft(String.valueOf(de.numericToString(currentUserIdIndex, 36)),'0',3));
							hasFindedTheID=true;
							currentUserIdIndex++;
							break;
						}
					}
					if (hasFindedTheID) {
						break;
					}
					a016vo.setAnkuserId(sedA017vo.getUserIdPing() + StringEdit.padLeft(String.valueOf(de.numericToString(currentUserIdIndex, 36)),'0',3));
					currentUserIdIndex++;
					break;
				}
				insertUser(request, a016Service, logService, a016vo);
			}
		}
		// update
		if (toBeUpdatedUserList != null) {
			for (A016WinFormVO a016vo : toBeUpdatedUserList) {
				//DBを変更
				a016Service.update(a016vo);
				
				//ログを登録
				logService.updateLog("A016", "担当者変更詳細", "更新", request);
			}
		}
		// delete
		if (toBeDeletedUserList != null) {
			for (A016WinFormVO a016vo : toBeDeletedUserList) {
				if (StringUtils.isEmpty(a016vo.getAnkuserId())) {
					failedUserList.add(a016vo);
					continue;
				}
				// 20170116 MOD by shanyi start 
				//logic delete
//				if ("1".equals(a016vo.getAnkUserPwdInitFlg())){
					//DBを変更
					a016Service.delete(a016vo);
				//physical delete
//				} else {
//					a016Service.deletePhysical(a016vo);
//				}
				// 20170116 MOD by shanyi end 

				//ログを登録
				logService.updateLog("A016", "担当者削除詳細", "削除", request);
				
			}
		}
		
		ActionStatus as;
		if (failedUserList.size()>0) {
			as = new ActionStatus(ActionStatus.ERROR_BUSINESS,failedUserList);
		}
		else {
			as = new ActionStatus(ActionStatus.NORMORL,failedUserList);
		}
		
		WriteJsonString(response,as);
		
		return null;
	}

	private void insertUser(HttpServletRequest request, A016Service a016Service, LogCommandService logService, A016WinFormVO a016vo) throws UnsupportedEncodingException {
		// mod 2015/05/21 Jiangmq for Second+ パスワード初期化設定 Start
		// 20170411 Add by ShanYi for S+初期パスワード桁数変更 Start
		//6桁ランダム数字⇒3桁ランダム英数字
		//int randomNum = (int) ((Math.random()*9+1)*100000);
		String randomStr = StringUtil.getRandomCharAndNum(3);
		String initPwdKey = a016vo.getAnkInitPwdKey() + randomStr;
		// 20170411 Add by ShanYi for S+初期パスワード桁数変更 End
		String initPwd = a016vo.getStoreCode() + initPwdKey;
		a016vo.setAnkuserPwd(PwdUtil.ConvertToHash(a016vo.getAnkuserId(),initPwd ,SystemConstant.ALG_SHA256).trim()); 
		a016vo.setAnkInitPwdKey(initPwdKey);
		
		// mod 2015/05/21 Jiangmq for Second+ パスワード初期化設定 End
		
		a016Service.insert(a016vo);
		//ログを登録
		logService.updateLog("A016", "担当者追加詳細", "追加", request);
	}
}