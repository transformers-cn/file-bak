package jp.co.gesc.second.web.action;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.constant.SystemConstantMessage;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.util.DateControl;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.Hiduke;
import jp.co.gesc.base.util.MessagePropertyUtil;
import jp.co.gesc.base.util.PwdUtil;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A016Service;
import jp.co.gesc.second.service.A023Service;
import jp.co.gesc.second.service.PasswordResetService;
import jp.co.gesc.second.valueobject.A016VO;
import jp.co.gesc.second.valueobject.A023VO;
import jp.co.gesc.second.valueobject.PasswordResetVO;
import jp.co.gesc.second.web.form.A002Form;
import jp.co.gesc.second.web.form.PasswordResetForm;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/** 
*
* File Name: PasswordResetAction.java (パスワード再設定)
*　　　　 
* Created: 2013/4/23
* Original Author: SunJiaYang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2013/04/23 03:26:01 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/4/23		SunJiaYang		新規作成
*	2.0		2013/07/17		Jiangmq			バッグ修正
**/

public class PasswordResetAction extends BaseAction {

	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		//画面からパスワード
		String newUserPwdNormal = "";
		String newUserPwd = "";
		
		// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 Start
		String ankUserAESPwd = "";
		// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 End
		
		//DBからパスワード
		String DBUserPwd = "";
		
		//DBからパスワード履歴配列
		PasswordResetVO[] arr_pwdHisInfo= new PasswordResetVO[10];
		
		// DBからパスワード設定日付
		String DBPwdSetDate = "";
		
		PasswordResetForm acctForm = (PasswordResetForm) form;
		PasswordResetService passwordresetservice = (PasswordResetService) getService("PASSWORDRESET_SERVICE",
				request);
		A023Service a023Service = (A023Service)getService("A023_SERVICE", request);
		
		//logServiceの宣言
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);
		
		String UserId = "";
		String dateAlert = "";
		String Signal = "";
		//検索条件と一致なパスワードを取得
		PasswordResetVO passwordresetvo = new PasswordResetVO();
		if(request.getParameter("id")!=null && !"".equals(request.getParameter("id"))){
			UserId = request.getParameter("id").substring(44);
			Signal = request.getParameter("id").substring(0,44);
			passwordresetvo.setAnkUserid(UserId);
		} else {
			passwordresetvo.setAnkUserid(acctForm.getUserId());
			UserId = acctForm.getUserId();
		}
		this.logger.info("＞＞＞＞Signal＞＞＞＞"+ Signal +"＞＞＞＞");
		List tanTouSyaitems = passwordresetservice.getPasswordResetList(passwordresetvo);
		
		PasswordResetVO tanTouSyaVO = new PasswordResetVO();
		
		//検索条件と一致なデータがある場合
		if ((tanTouSyaitems != null) && (tanTouSyaitems.size() != 0)) {
			tanTouSyaVO = (PasswordResetVO)tanTouSyaitems.get(0);
			arr_pwdHisInfo[0] = new PasswordResetVO(tanTouSyaVO.getAnkpwdhistory1(),tanTouSyaVO.getAnkpwdhissetdate1());
			arr_pwdHisInfo[1] = new PasswordResetVO(tanTouSyaVO.getAnkpwdhistory2(),tanTouSyaVO.getAnkpwdhissetdate2());
			arr_pwdHisInfo[2] = new PasswordResetVO(tanTouSyaVO.getAnkpwdhistory3(),tanTouSyaVO.getAnkpwdhissetdate3());
			arr_pwdHisInfo[3] = new PasswordResetVO(tanTouSyaVO.getAnkpwdhistory4(),tanTouSyaVO.getAnkpwdhissetdate4());
			arr_pwdHisInfo[4] = new PasswordResetVO(tanTouSyaVO.getAnkpwdhistory5(),tanTouSyaVO.getAnkpwdhissetdate5());
			arr_pwdHisInfo[5] = new PasswordResetVO(tanTouSyaVO.getAnkpwdhistory6(),tanTouSyaVO.getAnkpwdhissetdate6());
			arr_pwdHisInfo[6] = new PasswordResetVO(tanTouSyaVO.getAnkpwdhistory7(),tanTouSyaVO.getAnkpwdhissetdate7());
			arr_pwdHisInfo[7] = new PasswordResetVO(tanTouSyaVO.getAnkpwdhistory8(),tanTouSyaVO.getAnkpwdhissetdate8());
			arr_pwdHisInfo[8] = new PasswordResetVO(tanTouSyaVO.getAnkpwdhistory9(),tanTouSyaVO.getAnkpwdhissetdate9());
			arr_pwdHisInfo[9] = new PasswordResetVO(tanTouSyaVO.getAnkpwdhistory10(),tanTouSyaVO.getAnkpwdhissetdate10());
			
			DBUserPwd = tanTouSyaVO.getAnkUserpwd();
			DBUserPwd = DBUserPwd!=null?DBUserPwd.trim():"";
			
			// パスワード設定日付
			DBPwdSetDate = tanTouSyaVO.getAnkPwdSetDate();
			DBPwdSetDate = DBPwdSetDate!=null?DBPwdSetDate.trim():"19900101";
			this.logger.info("＞＞＞＞パスワード設定日付＞＞＞＞"+ DBPwdSetDate +"＞＞＞＞");
		}
		
		String simpleDateFormat = new SimpleDateFormat("yyyyMMdd").format( new java.util.Date());
		

		tanTouSyaVO.setAnkStrCd(passwordresetvo.getAnkUserid().substring(0,6));
		request.getSession().setAttribute("UserId",passwordresetvo.getAnkUserid());
		request.getSession().setAttribute("userId",passwordresetvo.getAnkUserid());
		request.getSession().setAttribute("UserName",tanTouSyaVO.getUsername());
		
		this.logger.info("＞＞＞＞ユーザ名＞＞＞＞"+ tanTouSyaVO.getUsername() +"＞＞＞＞");
		tanTouSyaVO.setKnjStrNamn(passwordresetservice.getSearchStore(tanTouSyaVO).getKnjStrNamn());
		tanTouSyaVO.setAnkSecondRkbn(passwordresetservice.getSearchStore(tanTouSyaVO).getAnkSecondRkbn());
		this.logger.info("＞＞＞＞ストア名＞＞＞＞"+ passwordresetservice.getSearchStore(tanTouSyaVO).getKnjStrNamn() +"＞＞＞＞");
		this.logger.info("＞＞＞＞ストア利用区分＞＞＞＞"+ passwordresetservice.getSearchStore(tanTouSyaVO).getAnkSecondRkbn() +"＞＞＞＞");
		
		this.setSession(passwordresetvo.getAnkUserid(), tanTouSyaVO, passwordresetvo, request,acctForm,response);
		
		
		//パスワード変更	
		if("SPE".equals(acctForm.getMode())){
			// 入力されたパスワード(新)			
			newUserPwdNormal = acctForm.getAnkUserpwd();
			
			// 画面入力したパスワード（旧、新）を新アルゴリズムでエンコードする
			newUserPwd = PwdUtil.ConvertToHash(passwordresetvo.getAnkUserid(),newUserPwdNormal,SystemConstant.ALG_SHA256).trim();
			
			// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 Start
			ankUserAESPwd = PwdUtil.encryptB64(newUserPwdNormal).trim();
			// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 End
			
			//パスワードチェック
			//新パスワードは旧パスワードと同じ場合
			if(newUserPwd.equals(DBUserPwd)){
				addBusinessMessage(request,"ERR035");
				saveToken(request);
				return mapping.findForward("success");
			}
			
			//新パスワードは以前設定したパスワードと同じ場合
			for (int i = 0; i < arr_pwdHisInfo.length; i++) {
				if (newUserPwd.equals(arr_pwdHisInfo[i].getAnkpwdhis())) {
					addBusinessMessage(request,MessageConstant.ERR003);
					saveToken(request);
					return mapping.findForward("success");
				}
			}

			//second+ check other account
			//新パスワードは以前設定したパスワードと同じ場合
			List UpPwdSameListHIS = (List) request.getSession().getAttribute("session_samemail");;
			if (UpPwdSameListHIS != null) {
				A023VO[] arr_pwdHisInfoOther= new A023VO[10];
				
				for(int j = 0; j < UpPwdSameListHIS.size(); j++){
					A023VO a023voA = (A023VO)UpPwdSameListHIS.get(j);
					String newUserPwdOther = PwdUtil.ConvertToHash(a023voA.getAnkuserId(), newUserPwdNormal, SystemConstant.ALG_SHA256).trim();
					
					arr_pwdHisInfoOther[0] = new A023VO(a023voA.getAnkpwdhistory1(),a023voA.getAnkpwdhissetdate1());
					arr_pwdHisInfoOther[1] = new A023VO(a023voA.getAnkpwdhistory2(),a023voA.getAnkpwdhissetdate2());
					arr_pwdHisInfoOther[2] = new A023VO(a023voA.getAnkpwdhistory3(),a023voA.getAnkpwdhissetdate3());
					arr_pwdHisInfoOther[3] = new A023VO(a023voA.getAnkpwdhistory4(),a023voA.getAnkpwdhissetdate4());
					arr_pwdHisInfoOther[4] = new A023VO(a023voA.getAnkpwdhistory5(),a023voA.getAnkpwdhissetdate5());
					arr_pwdHisInfoOther[5] = new A023VO(a023voA.getAnkpwdhistory6(),a023voA.getAnkpwdhissetdate6());
					arr_pwdHisInfoOther[6] = new A023VO(a023voA.getAnkpwdhistory7(),a023voA.getAnkpwdhissetdate7());
					arr_pwdHisInfoOther[7] = new A023VO(a023voA.getAnkpwdhistory8(),a023voA.getAnkpwdhissetdate8());
					arr_pwdHisInfoOther[8] = new A023VO(a023voA.getAnkpwdhistory9(),a023voA.getAnkpwdhissetdate9());
					arr_pwdHisInfoOther[9] = new A023VO(a023voA.getAnkpwdhistory10(),a023voA.getAnkpwdhissetdate10());
					
					for (int i = 0; i < arr_pwdHisInfoOther.length; i++) {
						if (newUserPwdOther.equals(arr_pwdHisInfoOther[i].getAnkpwdhis())) {
							addBusinessMessage(request,MessageConstant.ERR003);
							saveToken(request);
							return mapping.findForward("success");
						}
					}
				}
			}
			// パスワード最短変更期間
			String strMinPwdChangeDays = SystemConstantMessage.getPropertyString(SystemConstant.MIN_PWD_CHANGE_DAYS);
			
			//最短変更期間はNULL以外且つゼロ以外の場合に、変更期間チェックを行う
			if (!StringUtil.isBlank(strMinPwdChangeDays) && !"0".equals(strMinPwdChangeDays)) {
				// パスワード変更日 - 前回変更日　＜＝　最短変更期間の場合、変更不可
				if (!canChangePWD(DBPwdSetDate,simpleDateFormat,strMinPwdChangeDays)) {
					addBusinessMessage(request, MessageConstant.ERR029,new String[]{strMinPwdChangeDays});
					saveToken(request);
					return mapping.findForward("success");
				}
			}
			
			boolean haveNull = false;
			
			// パスワード履歴にヌルが存在したら、パスワードを該当履歴に格納
			for (int i = 0; i < arr_pwdHisInfo.length; i++) {
				if (StringUtil.isBlank(arr_pwdHisInfo[i].getAnkpwdhis())) {
					arr_pwdHisInfo[i].setAnkpwdhis(DBUserPwd);
					arr_pwdHisInfo[i].setAnkpwdhissetdate(DBPwdSetDate);
					haveNull = true;
					break;
				}
			}
			
			// パスワード履歴にヌルが存在しなかったら、履歴を配列の頭に移動し、旧パスワードを履歴10に格納する。
			if (!haveNull) {			
				arr_pwdHisInfo[0] = new PasswordResetVO(arr_pwdHisInfo[1]);
				arr_pwdHisInfo[1] = new PasswordResetVO(arr_pwdHisInfo[2]);
				arr_pwdHisInfo[2] = new PasswordResetVO(arr_pwdHisInfo[3]);
				arr_pwdHisInfo[3] = new PasswordResetVO(arr_pwdHisInfo[4]);
				arr_pwdHisInfo[4] = new PasswordResetVO(arr_pwdHisInfo[5]);
				arr_pwdHisInfo[5] = new PasswordResetVO(arr_pwdHisInfo[6]);
				arr_pwdHisInfo[6] = new PasswordResetVO(arr_pwdHisInfo[7]);
				arr_pwdHisInfo[7] = new PasswordResetVO(arr_pwdHisInfo[8]);
				arr_pwdHisInfo[8] = new PasswordResetVO(arr_pwdHisInfo[9]);
				arr_pwdHisInfo[9] = new PasswordResetVO(DBUserPwd,DBPwdSetDate);
			}
			
			// 配列の値で、パスワード履歴を更新
			passwordresetvo.setAnkpwdhistory1(arr_pwdHisInfo[0].getAnkpwdhis());
			passwordresetvo.setAnkpwdhissetdate1(arr_pwdHisInfo[0].getAnkpwdhissetdate());
			
			passwordresetvo.setAnkpwdhistory2(arr_pwdHisInfo[1].getAnkpwdhis());
			passwordresetvo.setAnkpwdhissetdate2(arr_pwdHisInfo[1].getAnkpwdhissetdate());
			
			passwordresetvo.setAnkpwdhistory3(arr_pwdHisInfo[2].getAnkpwdhis());
			passwordresetvo.setAnkpwdhissetdate3(arr_pwdHisInfo[2].getAnkpwdhissetdate());
			
			passwordresetvo.setAnkpwdhistory4(arr_pwdHisInfo[3].getAnkpwdhis());
			passwordresetvo.setAnkpwdhissetdate4(arr_pwdHisInfo[3].getAnkpwdhissetdate());
			
			passwordresetvo.setAnkpwdhistory5(arr_pwdHisInfo[4].getAnkpwdhis());
			passwordresetvo.setAnkpwdhissetdate5(arr_pwdHisInfo[4].getAnkpwdhissetdate());
			
			passwordresetvo.setAnkpwdhistory6(arr_pwdHisInfo[5].getAnkpwdhis());
			passwordresetvo.setAnkpwdhissetdate6(arr_pwdHisInfo[5].getAnkpwdhissetdate());
			
			passwordresetvo.setAnkpwdhistory7(arr_pwdHisInfo[6].getAnkpwdhis());
			passwordresetvo.setAnkpwdhissetdate7(arr_pwdHisInfo[6].getAnkpwdhissetdate());
			
			passwordresetvo.setAnkpwdhistory8(arr_pwdHisInfo[7].getAnkpwdhis());
			passwordresetvo.setAnkpwdhissetdate8(arr_pwdHisInfo[7].getAnkpwdhissetdate());
			
			passwordresetvo.setAnkpwdhistory9(arr_pwdHisInfo[8].getAnkpwdhis());
			passwordresetvo.setAnkpwdhissetdate9(arr_pwdHisInfo[8].getAnkpwdhissetdate());
			
			passwordresetvo.setAnkpwdhistory10(arr_pwdHisInfo[9].getAnkpwdhis());
			passwordresetvo.setAnkpwdhissetdate10(arr_pwdHisInfo[9].getAnkpwdhissetdate());
			

			
			// パスワード（新）を新アルゴリズムでエンコードしDB登録する。
			passwordresetvo.setAnkUserpwd(newUserPwd);
			
			// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 Start
			// パスワードAESCODE
			passwordresetvo.setAnkUserAESPwd(ankUserAESPwd);
			// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 End
			
			passwordresetvo.setAnkPwdSetDate(simpleDateFormat);
			
			passwordresetservice.updatePassword(passwordresetvo);
			
			this.setSession(passwordresetvo.getAnkUserid(), tanTouSyaVO, passwordresetvo, request,acctForm,response);
			
			//ログを登録
			logService.updateLog("PasswordReset", "パスワード変更", "変更", request);
			saveToken(request);
			passwordresetvo.setAnkUserpwd(passwordresetvo.getAnkUserpwd());
			
			String date = this.addMonths(simpleDateFormat);
			dateAlert = addAppMessage(MessageConstant.MSG016,new String[] { date }); 
			logger.info("**** ALERT(設定前) ====> " + dateAlert );
			request.getSession().setAttribute("ALERT", dateAlert);
			logger.info("**** ALERT(設定後) ====> " + request.getSession().getAttribute("ALERT") );
			
			//second+ reset by mail 
			List<A023VO> sameMailList = (List<A023VO>) request.getSession().getAttribute("session_samemail");
			if (sameMailList != null && sameMailList.size() > 0) {
				//clear fail count
				A016Service a016Service = (A016Service)getService("A016_SERVICE", request);
				A016VO a016vo = new A016VO();
				a016vo.setAnkuserId(passwordresetvo.getAnkUserid());
				a016vo.setAnkEmail((String)request.getSession().getAttribute("login_email"));
				a016Service.updateClearFailCnt(a016vo); 
				
				passwordresetvo = new PasswordResetVO();
				for (A023VO a023VO : sameMailList) {
					
					if (a023VO.getAnkuserId().equals(UserId)) continue;
						
					passwordresetvo.setAnkUserid(a023VO.getAnkuserId());
					tanTouSyaitems = passwordresetservice.getPasswordResetList(passwordresetvo);
					newUserPwd = PwdUtil.ConvertToHash(a023VO.getAnkuserId(),newUserPwdNormal,SystemConstant.ALG_SHA256).trim();
					
					// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 Start
					ankUserAESPwd = PwdUtil.encryptB64(newUserPwdNormal).trim();
					// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 End

					tanTouSyaVO = new PasswordResetVO();
					
					//検索条件と一致なデータがある場合
					if ((tanTouSyaitems != null) && (tanTouSyaitems.size() != 0)) {
						tanTouSyaVO = (PasswordResetVO)tanTouSyaitems.get(0);
						arr_pwdHisInfo[0] = new PasswordResetVO(tanTouSyaVO.getAnkpwdhistory1(),tanTouSyaVO.getAnkpwdhissetdate1());
						arr_pwdHisInfo[1] = new PasswordResetVO(tanTouSyaVO.getAnkpwdhistory2(),tanTouSyaVO.getAnkpwdhissetdate2());
						arr_pwdHisInfo[2] = new PasswordResetVO(tanTouSyaVO.getAnkpwdhistory3(),tanTouSyaVO.getAnkpwdhissetdate3());
						arr_pwdHisInfo[3] = new PasswordResetVO(tanTouSyaVO.getAnkpwdhistory4(),tanTouSyaVO.getAnkpwdhissetdate4());
						arr_pwdHisInfo[4] = new PasswordResetVO(tanTouSyaVO.getAnkpwdhistory5(),tanTouSyaVO.getAnkpwdhissetdate5());
						arr_pwdHisInfo[5] = new PasswordResetVO(tanTouSyaVO.getAnkpwdhistory6(),tanTouSyaVO.getAnkpwdhissetdate6());
						arr_pwdHisInfo[6] = new PasswordResetVO(tanTouSyaVO.getAnkpwdhistory7(),tanTouSyaVO.getAnkpwdhissetdate7());
						arr_pwdHisInfo[7] = new PasswordResetVO(tanTouSyaVO.getAnkpwdhistory8(),tanTouSyaVO.getAnkpwdhissetdate8());
						arr_pwdHisInfo[8] = new PasswordResetVO(tanTouSyaVO.getAnkpwdhistory9(),tanTouSyaVO.getAnkpwdhissetdate9());
						arr_pwdHisInfo[9] = new PasswordResetVO(tanTouSyaVO.getAnkpwdhistory10(),tanTouSyaVO.getAnkpwdhissetdate10());
						
						DBUserPwd = tanTouSyaVO.getAnkUserpwd();
						DBUserPwd = DBUserPwd!=null?DBUserPwd.trim():"";
						
						// パスワード設定日付
						DBPwdSetDate = tanTouSyaVO.getAnkPwdSetDate();
						DBPwdSetDate = DBPwdSetDate!=null?DBPwdSetDate.trim():"19900101";
						this.logger.info("＞＞＞＞パスワード設定日付＞＞＞＞"+ DBPwdSetDate +"＞＞＞＞");
					}
					
					haveNull = false;
					
					// パスワード履歴にヌルが存在したら、パスワードを該当履歴に格納
					for (int i = 0; i < arr_pwdHisInfo.length; i++) {
						if (StringUtil.isBlank(arr_pwdHisInfo[i].getAnkpwdhis())) {
							arr_pwdHisInfo[i].setAnkpwdhis(DBUserPwd);
							arr_pwdHisInfo[i].setAnkpwdhissetdate(DBPwdSetDate);
							haveNull = true;
							break;
						}
					}
					
					// パスワード履歴にヌルが存在しなかったら、履歴を配列の頭に移動し、旧パスワードを履歴10に格納する。
					if (!haveNull) {			
						arr_pwdHisInfo[0] = new PasswordResetVO(arr_pwdHisInfo[1]);
						arr_pwdHisInfo[1] = new PasswordResetVO(arr_pwdHisInfo[2]);
						arr_pwdHisInfo[2] = new PasswordResetVO(arr_pwdHisInfo[3]);
						arr_pwdHisInfo[3] = new PasswordResetVO(arr_pwdHisInfo[4]);
						arr_pwdHisInfo[4] = new PasswordResetVO(arr_pwdHisInfo[5]);
						arr_pwdHisInfo[5] = new PasswordResetVO(arr_pwdHisInfo[6]);
						arr_pwdHisInfo[6] = new PasswordResetVO(arr_pwdHisInfo[7]);
						arr_pwdHisInfo[7] = new PasswordResetVO(arr_pwdHisInfo[8]);
						arr_pwdHisInfo[8] = new PasswordResetVO(arr_pwdHisInfo[9]);
						arr_pwdHisInfo[9] = new PasswordResetVO(DBUserPwd,DBPwdSetDate);
					}
					
					// 配列の値で、パスワード履歴を更新
					passwordresetvo.setAnkpwdhistory1(arr_pwdHisInfo[0].getAnkpwdhis());
					passwordresetvo.setAnkpwdhissetdate1(arr_pwdHisInfo[0].getAnkpwdhissetdate());
					
					passwordresetvo.setAnkpwdhistory2(arr_pwdHisInfo[1].getAnkpwdhis());
					passwordresetvo.setAnkpwdhissetdate2(arr_pwdHisInfo[1].getAnkpwdhissetdate());
					
					passwordresetvo.setAnkpwdhistory3(arr_pwdHisInfo[2].getAnkpwdhis());
					passwordresetvo.setAnkpwdhissetdate3(arr_pwdHisInfo[2].getAnkpwdhissetdate());
					
					passwordresetvo.setAnkpwdhistory4(arr_pwdHisInfo[3].getAnkpwdhis());
					passwordresetvo.setAnkpwdhissetdate4(arr_pwdHisInfo[3].getAnkpwdhissetdate());
					
					passwordresetvo.setAnkpwdhistory5(arr_pwdHisInfo[4].getAnkpwdhis());
					passwordresetvo.setAnkpwdhissetdate5(arr_pwdHisInfo[4].getAnkpwdhissetdate());
					
					passwordresetvo.setAnkpwdhistory6(arr_pwdHisInfo[5].getAnkpwdhis());
					passwordresetvo.setAnkpwdhissetdate6(arr_pwdHisInfo[5].getAnkpwdhissetdate());
					
					passwordresetvo.setAnkpwdhistory7(arr_pwdHisInfo[6].getAnkpwdhis());
					passwordresetvo.setAnkpwdhissetdate7(arr_pwdHisInfo[6].getAnkpwdhissetdate());
					
					passwordresetvo.setAnkpwdhistory8(arr_pwdHisInfo[7].getAnkpwdhis());
					passwordresetvo.setAnkpwdhissetdate8(arr_pwdHisInfo[7].getAnkpwdhissetdate());
					
					passwordresetvo.setAnkpwdhistory9(arr_pwdHisInfo[8].getAnkpwdhis());
					passwordresetvo.setAnkpwdhissetdate9(arr_pwdHisInfo[8].getAnkpwdhissetdate());
					
					passwordresetvo.setAnkpwdhistory10(arr_pwdHisInfo[9].getAnkpwdhis());
					passwordresetvo.setAnkpwdhissetdate10(arr_pwdHisInfo[9].getAnkpwdhissetdate());
					
					// パスワード（新）を新アルゴリズムでエンコードしDB登録する。
					passwordresetvo.setAnkUserpwd(newUserPwd);
					
					// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 Start
					// パスワードAESCODE
					passwordresetvo.setAnkUserAESPwd(ankUserAESPwd);
					// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 End
					
					passwordresetvo.setAnkPwdSetDate(simpleDateFormat);
					
					passwordresetservice.updatePassword(passwordresetvo);
				}
			}
			
			//20151228 Mod by shanyi for pwdReset start
			A002Form acctForm2 = new A002Form();
			//20160204 Mod by ShanYi for second+ pwdResetの修正 start
			if(!StringUtil.isBlank(request.getSession().getAttribute("login_is_email")) && "1".equals(request.getSession().getAttribute("login_is_email"))){
				if (!StringUtil.isBlank(request.getSession().getAttribute("session_reset_mail"))) {
					String session_reset_mail = (String)request.getSession().getAttribute("session_reset_mail");
					request.setAttribute("pwdReset_login_email", session_reset_mail);
				}
			} else {
				acctForm2.setUserId(acctForm.getUserId());
			}
			//20160204 Mod by ShanYi for second+ pwdResetの修正 end
			request.setAttribute("newUserPwdNormal", newUserPwdNormal);
			//20151228 Mod by shanyi for pwdReset end
			return mapping.findForward("Index");
		} else {
			//second+
			List<A023VO> sameMailList = null;
			
			if (!StringUtil.isEmpty(request.getParameter("m"))) {
				A023VO a023voCon = new A023VO();
				a023voCon.setAnkEmail(request.getParameter("m"));
				sameMailList = a023Service.getSerachListA(a023voCon);
				request.getSession().setAttribute("session_samemail", sameMailList);
				request.getSession().setAttribute("session_reset_mail", request.getParameter("m"));
				request.getSession().setAttribute("login_is_email", "1");
				request.getSession().setAttribute("login_email", request.getParameter("m"));
			}

			
			//MOD BY SUNJIAYANG FOR S0120009 ユーザＩＤ,PASSを忘れた場合にメール通知 kk:mm:ss →　HH:mm:ss
			SimpleDateFormat sysdate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			String SystemTime = sysdate.format(new Date());
			this.logger.info("＞＞＞＞ユーザーＩＤ＞＞＞＞"+ UserId +"＞＞＞＞");
			//MOD BY SUNJIAYANG FOR S0120009 ユーザＩＤ,PASSを忘れた場合にメール通知 hh:mm:ss →　HH:mm:ss
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			double millionSeconds = sdf.parse(tanTouSyaVO.getSendEmailtime()).getTime();
			String PasswordReseURL = "";
			PasswordReseURL += UserId;
			String str = tanTouSyaVO.getSendEmailtime();
			str = str.substring(0,19);
			if(str.indexOf("-") >=0){
				str = str.replaceAll("-", "");
			}
			if(str.indexOf(" ") >=0){
				str = str.replaceAll(" ", "");
			}
			if(str.indexOf(":") >=0){
				str = str.replaceAll(":", "");
			}
			PasswordReseURL += str;
			this.logger.info("＞＞＞＞PasswordReseURL＞＞＞＞"+ PasswordReseURL +"＞＞＞＞");
			String NowSignal = PwdUtil.ConvertToHash(UserId,PasswordReseURL,SystemConstant.ALG_SHA256).trim();
			if(NowSignal.indexOf("+")!=-1){
				NowSignal = NowSignal.replace("+", "1");
			}
			if(NowSignal.indexOf("/")!=-1){
				NowSignal = NowSignal.replace("/", "2");
			}
			if(NowSignal.indexOf("=")!=-1){
				NowSignal = NowSignal.replace("=", "3");
			}
			this.logger.info("＞＞＞＞NowSignal＞＞＞＞"+ NowSignal +"＞＞＞＞");
			if(NowSignal.equals(Signal)){
				this.logger.info("＞＞＞＞パスワード再設定依頼メール送信日時＞＞＞＞"+ millionSeconds +"＞＞＞＞");
				double millionSecondsNow = sdf.parse(SystemTime).getTime();
				this.logger.info("＞＞＞＞システム時間＞＞＞＞"+ millionSecondsNow +"＞＞＞＞");
				this.logger.info("＞＞＞＞変更時間は＞＞＞＞"+(millionSecondsNow-millionSeconds)/3600000+"時");
				/*20150921 ShanYi パスワード再設定メールの 時間延長（：一律3時間） とする  start*/
				//if((millionSecondsNow-millionSeconds)/3600000 <= 2){
				if((millionSecondsNow-millionSeconds)/3600000 <= 3){
				/*20150921 ShanYi パスワード再設定メールの 時間延長（：一律3時間） とする  end*/
					return mapping.findForward("success");
				} else {
					return mapping.findForward("failure");
				}
			} else {
				return mapping.findForward("failure");
			}
		}
	}
	
	private boolean canChangePWD(String strPwdSetDate,String StrPwdChangeDate, String strMinPwdChangeDays) throws Exception{
		boolean bolCanChangePWD = true;
		
		// パスワード設定日＋最短変更期間
		strPwdSetDate = DateUtil.addDay(strPwdSetDate, Integer.parseInt(strMinPwdChangeDays));
		
		java.util.Date dDate1 = (new SimpleDateFormat("yyyyMMdd")).parse(strPwdSetDate);
		java.util.Date dDate2 = (new SimpleDateFormat("yyyyMMdd")).parse(StrPwdChangeDate);
		
		// パスワード設定日＋最短変更期間 と　変更日の比較
		int i = DateControl.compareDate(new java.sql.Date(dDate1.getYear(), dDate1
				.getMonth(), dDate1.getDate()),new java.sql.Date(dDate2.getYear(), dDate2
						.getMonth(), dDate2.getDate()));		
		
		// パスワード設定日＋最短変更期間 < 設定日の場合、変更可能
		if (i<=0) {
			bolCanChangePWD = true;
		} else {
			bolCanChangePWD = false;
		}		
		
		return bolCanChangePWD;
	}
	
	//パスワード有効期限
	private String addMonths(String ymd) {

		Hiduke expireTujyoHiduke = new Hiduke(ymd);
		
		expireTujyoHiduke.addMonth(Integer.parseInt(SystemConstantPropertyUtil
				.getInstance().getPropertyString(SystemConstant.TERM_TUJYO_PWD)));
		
		Date date = expireTujyoHiduke.getTime();
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");

		return sdf.format(date.getTime()); 
		
    }
	
	
	//メニュー　サービス
	private void setSession(String userId, PasswordResetVO tanTouSyaVO,PasswordResetVO passwordresetvo, HttpServletRequest request,PasswordResetForm acctForm,HttpServletResponse response) {
		
		// ストアコード
		if (tanTouSyaVO.getAnkStrCd() == null) {
			tanTouSyaVO.setAnkStrCd("");
		}
		request.getSession().setAttribute("StoreCode", tanTouSyaVO.getAnkStrCd());
		this.logger.info("＞＞＞＞ストアコード＞＞＞＞"+ request.getSession().getAttribute("StoreCode") +"＞＞＞＞");
		
		// 本社コード
		if (tanTouSyaVO.getAnkHontenCd() == null) {
			tanTouSyaVO.setAnkHontenCd("");
		}
		request.getSession().setAttribute("ankHontenCd", tanTouSyaVO.getAnkHontenCd());
		this.logger.info("＞＞＞＞本店コード＞＞＞＞"+ request.getSession().getAttribute("ankHontenCd") +"＞＞＞＞");
		
		// ユーザ ストアコード
		request.getSession().setAttribute("userStoreCode", tanTouSyaVO.getAnkStrCd());
		this.logger.info("＞＞＞＞ユーザ ストアコード＞＞＞＞"+ request.getSession().getAttribute("userStoreCode") +"＞＞＞＞");
		
		// ストア名称
		if (tanTouSyaVO.getKnjStrNamn() == null) {
			tanTouSyaVO.setKnjStrNamn("");
		}
		request.getSession().setAttribute("StoreName", tanTouSyaVO.getKnjStrNamn());
		this.logger.info("＞＞＞＞ストア名称＞＞＞＞"+ request.getSession().getAttribute("StoreName") +"＞＞＞＞");
		
		// ストア利用区分
		if (tanTouSyaVO.getAnkSecondRkbn() == null) {
			tanTouSyaVO.setAnkSecondRkbn("");
		}
		request.getSession().setAttribute("SecondRKbn", tanTouSyaVO.getAnkSecondRkbn());
		this.logger.info("＞＞＞＞ストア利用区分＞＞＞＞"+ request.getSession().getAttribute("SecondRKbn") +"＞＞＞＞");
		
		// 支払予定実績照会
		if (tanTouSyaVO.getAnkCanUsePaymentplan() == null) {
			tanTouSyaVO.setAnkCanUsePaymentplan("");
		}
		request.getSession().setAttribute("CanUsePay", tanTouSyaVO.getAnkCanUsePaymentplan());
		this.logger.info("＞＞＞＞支払予定実績照会＞＞＞＞"+ request.getSession().getAttribute("CanUsePay") +"＞＞＞＞");
		
		// 担当者一括メンテナンス
		if (tanTouSyaVO.getAnkCanUseInchargeModify() == null) {
			tanTouSyaVO.setAnkCanUseInchargeModify("");
		}
		request.getSession().setAttribute("CanUseMdfy", tanTouSyaVO.getAnkCanUseInchargeModify());
		this.logger.info("＞＞＞＞担当者一括メンテナンス＞＞＞＞"+ request.getSession().getAttribute("CanUseMdfy") +"＞＞＞＞");
		
		// 契約内容照会
		if (tanTouSyaVO.getAnkCanUseShiharaisyo() == null) {
			tanTouSyaVO.setAnkCanUseShiharaisyo("");
		}
		request.getSession().setAttribute("CanUseShiharai", tanTouSyaVO.getAnkCanUseShiharaisyo());
		this.logger.info("＞＞＞＞契約内容照会＞＞＞＞"+ request.getSession().getAttribute("CanUseShiharai") +"＞＞＞＞");
		
		// 申込内容一覧照会
		if (tanTouSyaVO.getAnkCanUseMousikomisy() == null) {
			tanTouSyaVO.setAnkCanUseMousikomisy("");
		}
		request.getSession().setAttribute("CanUseMousikomi", tanTouSyaVO.getAnkCanUseMousikomisy());
		this.logger.info("＞＞＞＞申込内容一覧照会＞＞＞＞"+ request.getSession().getAttribute("CanUseMousikomi") +"＞＞＞＞");
		
		// ＷＥＢ申込利用
		if (tanTouSyaVO.getAnkCanUseWebmousikom() == null) {
			tanTouSyaVO.setAnkCanUseWebmousikom("");
		}
		request.getSession().setAttribute("CanUseWebMousikomi", tanTouSyaVO.getAnkCanUseWebmousikom());
		this.logger.info("＞＞＞＞ＷＥＢ申込利用＞＞＞＞"+ request.getSession().getAttribute("CanUseWebMousikomi") +"＞＞＞＞");
		
		// 起動メニュー制御（SanyoAgent)
		request.getSession().setAttribute("SanyoAgent", "0");
		this.logger.info("＞＞＞＞起動メニュー制御＞＞＞＞"+ request.getSession().getAttribute("SanyoAgent") +"＞＞＞＞");
		
		// ストアレコード区分 初期情報画面で000ユーザは担当者名編集不可です。
		if (tanTouSyaVO.getAnkStoreFlag() == null) {
			tanTouSyaVO.setAnkStoreFlag("");
		}
		request.getSession().setAttribute("ankStoreFlag", tanTouSyaVO.getAnkStoreFlag());
		this.logger.info("＞＞＞＞ストアレコード区分＞＞＞＞"+ request.getSession().getAttribute("ankStoreFlag") +"＞＞＞＞");
		
		// ストア区分
		if ("1".equals(tanTouSyaVO.getAnkCanUseToriadukai())){
			request.getSession().setAttribute("canUseToriaduKkai", "1");
		}else{
			request.getSession().setAttribute("canUseToriaduKkai", "0");
		}
		this.logger.info("＞＞＞＞ストア区分＞＞＞＞"+ request.getSession().getAttribute("canUseToriaduKkai") +"＞＞＞＞");
		
		// 特殊なユーザIDの判断
		request.getSession().setAttribute("isSpecialUser", "0");
		this.logger.info("＞＞＞＞特殊なユーザIDの判断＞＞＞＞"+ request.getSession().getAttribute("isSpecialUser") +"＞＞＞＞");
		
		// 社員判断		
		request.getSession().setAttribute("isUser", "0");
		this.logger.info("＞＞＞＞社員判断＞＞＞＞"+ request.getSession().getAttribute("isUser") +"＞＞＞＞");
		
		if (SystemConstant.THREE_ZERO.equals(passwordresetvo.getAnkUserid().substring(6))) {
			request.getSession().setAttribute("isHontenAgent", "1");
		} else {
			request.getSession().setAttribute("isHontenAgent", "0");
			
		}
		this.logger.info("＞＞＞＞isHontenAgent＞＞＞＞"+ request.getSession().getAttribute("isHontenAgent") +"＞＞＞＞");
		
		//Add by SunJiaYang for アカウント管理の簡素化 2014/11/19 Start
		//特権ユーザーフラグ
		request.getSession().setAttribute("ankAcars", tanTouSyaVO.getAnkAcars());
		this.logger.info("＞＞＞＞特権ユーザーフラグ＞＞＞＞"+ request.getSession().getAttribute("ankAcars") +"＞＞＞＞");
		request.getSession().setAttribute("ankAdminFlg", tanTouSyaVO.getAnkAdminFlg());

		request.getSession().setAttribute("UseridNum", userId.substring(userId.length()-3));
		//Add by SunJiaYang for アカウント管理の簡素化 2014/11/19 End
	}
}
