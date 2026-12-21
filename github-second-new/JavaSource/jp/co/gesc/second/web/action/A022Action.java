package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.util.IDCodeGenerator;
import jp.co.gesc.base.util.PwdUtil;
import jp.co.gesc.base.util.StringEdit;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A016Service;
import jp.co.gesc.second.service.A017Service;
import jp.co.gesc.second.service.A022Service;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.valueobject.A016VO;
import jp.co.gesc.second.valueobject.A017VO;
import jp.co.gesc.second.valueobject.A022VO;
import jp.co.gesc.second.web.form.A022Form;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
* File Name: A022Action.java (部署変更アクション)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2017/01/17		 ShanYi 		新規作成
**/
public class A022Action extends BaseAction {
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		A022Form a022Form = (A022Form)form;
		logger.debug(getClass().getName() + " going into " + a022Form.getMode());	
		//Serviceの宣言
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);
		SecondService secondService = (SecondService)getService("SECOND_SERVICE", request);
		A022Service a022Service = (A022Service)getService("A022_SERVICE", request);
		A016Service a016Service = (A016Service)getService("A016_SERVICE", request);
		//遷移先
		String forward = "";	
		/**テーブルフラグ変数
		 * tableFlag = 1	テーブル利用可能
		 * tableFlag = 0	テーブル利用不可能
		 */
		int tableFlag;							
		//テーブル名前のリスト
		List tableNameList = new ArrayList();
		tableNameList.add(SystemConstant.TB_YUBINNOMASTER);
		tableFlag = secondService.IsDBEnale(tableNameList);	
			
		//テーブル利用可能の場合
		if (tableFlag == 1){
			A022VO a022vo = a022Form.getA022vo();
			String userId = request.getSession().getAttribute("userId").toString();
			if("SELINI".equals(a022Form.getMode())){
				a022vo.setAnkStrcd(userId.substring(0,6));
				a022vo.setAnkUserId(userId);
				String knjjiGyosyonamn = a022Service.getKnjjiGyosyonamnByStoreCd(a022vo);
				request.getSession().setAttribute("knjjiGyosyonamn", knjjiGyosyonamn);
				a022Form.setBusyoNmCollectionSelect(a022Service.getBusyoCollectionSelect(a022vo));
				forward = "A022";
			} else if("upd".equals(a022Form.getMode())){
				logger.debug("選択のストアコード：" + a022vo.getAnkStrcd());
				String loginEmail = request.getSession().getAttribute("login_email").toString();
				a022vo.setAnkEmail(loginEmail);
				List uidList = a022Service.getUserIdByNewStoreCd(a022vo);
				//選択されたストアに同一メールアドレスが存在、作成できない。部署変更画面を戻る。
				if(!StringUtil.isBlank(uidList) && uidList.size()>0){
					request.setAttribute("existFlg", "1");
					return mapping.findForward("A022");
				}
				request.setAttribute("existFlg", "0");
				
				A017Service a017Service = (A017Service)getService("A017_SERVICE", request);
				A017VO sedA017vo = new A017VO();
				sedA017vo.setUserIdText(SystemConstant.THREE_ZERO);				
				sedA017vo.setUserIdPing(a022Form.getA022vo().getAnkStrcd());
				//担当者の空きユーザIDリストを取得
				List existingUsers = a017Service.getSerachList(sedA017vo);
				IDCodeGenerator de = new IDCodeGenerator();
				int currentUserIdIndex = 0;
				int existingUserIndex=0;
				boolean hasFindedTheID = false;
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
							a022vo.setNewUserId(sedA017vo.getUserIdPing() + StringEdit.padLeft(String.valueOf(de.numericToString(currentUserIdIndex, 36)),'0',3));
							hasFindedTheID=true;
							currentUserIdIndex++;
							break;
						}
					}
					if (hasFindedTheID) {
						break;
					}
					a022vo.setNewUserId(sedA017vo.getUserIdPing() + StringEdit.padLeft(String.valueOf(de.numericToString(currentUserIdIndex, 36)),'0',3));
					currentUserIdIndex++;
					break;
				}
				//un1m001にankUserAESPwdを取得する。
				a022vo.setAnkUserId(userId);
				String ankUserAESPwd = a022Service.getAnkUserAESPwdByUserId(a022vo);
				String userPwdNormal = PwdUtil.decryptB64(ankUserAESPwd);
				//password暗号化
				a022vo.setAnkUserPwd(PwdUtil.ConvertToHash(a022vo.getNewUserId(),userPwdNormal,SystemConstant.ALG_SHA256).trim());
				//Account copy作成
				a022Service.insertCopyUserid(a022vo);
				//変更前のアカウントを論理削除
				A016VO a016vo = new A016VO();
				a016vo.setAnkuserId(userId);
				a016Service.delete(a016vo);
				//部署変更log insert
				a022Service.insertBusyoChangeLog(a022vo);
				request.getSession().setAttribute("loginFromA022", "1");
				request.setAttribute("pwdReset_login_email", loginEmail);
				request.setAttribute("newUserPwdNormal", userPwdNormal);
				request.setAttribute("newLoginUserId", a022vo.getNewUserId());
				logService.updateLog("A022", "部署変更", "変更を保存する", request);
				forward = "returnLogin";
			}
		} //テーブル利用不可能能の場合
		else if (tableFlag == 0){
			return mapping.findForward("dbUnable");
		}
		return mapping.findForward(forward);
	}
}