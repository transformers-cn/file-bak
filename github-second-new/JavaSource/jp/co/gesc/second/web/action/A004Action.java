package jp.co.gesc.second.web.action;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.util.Hiduke;
import jp.co.gesc.base.util.MailInfo;
import jp.co.gesc.base.util.MailPropertyUtil;
import jp.co.gesc.base.util.MessagePropertyUtil;
import jp.co.gesc.base.util.PwdUtil;
import jp.co.gesc.base.util.SendMail;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A004Service;
import jp.co.gesc.second.service.A016Service;
import jp.co.gesc.second.service.A023Service;
import jp.co.gesc.second.valueobject.A004VO;
import jp.co.gesc.second.valueobject.A016VO;
import jp.co.gesc.second.valueobject.A023VO;
import jp.co.gesc.second.web.form.A004Form;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
*
* File Name: A004Action.java (初期情報入力)
*　　　　 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/09/01 23:26:07 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.3 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15		WangJiaQiang		新規作成
*	2.0		2011/02/14		HUDONG				旧パスワード認証ロジックを外す
*	3.0		2011/08/02		HUDONG		SBK[0008200016]SECOND 　パスワードセキュリティー指摘事項対応
*	4.0		2012/06/28		HUDONG		A004問題の調査用
*	5.0		2012/08/28		WangAi		GEA_SECOND改善
*	6.0		2013/04/18		SunJiaYang	ユーザＩＤ,PASSを忘れた場合にメール通知
*	7.0		2014/11/12		SunJiaYang	アカウント管理の簡素化
**/
public class A004Action extends BaseAction {
	
	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		logger.info("**** A004Action---->doExecute    Start!");
		
		A004Form acctForm = (A004Form) form;
		
		logger.info("**** acctForm ====> " + acctForm );
		
		String mode = acctForm.getMode();
		
		logger.info("**** mode ====> " + mode );
		
		A004Service sedA004Service = (A004Service)getService("A004_SERVICE", request);
		
		logger.info("**** sedA004Service ====> " + sedA004Service );
		
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);
		
		logger.info("**** logService ====> " + logService );
		
		String userId = (String) request.getSession().getAttribute("userId");
		
		logger.info("**** userId ====> " + userId );
		
		String dateAlert = "";
		
		Boolean isMailLogin = "1".equals(request.getSession().getAttribute("login_is_email")) ? true : false;
		
		if ("INI".equals(mode)) {
			//画面の「同意する」ボタン押下時
			
			A004VO updateA004VO = new A004VO();
			
			updateA004VO = acctForm.getSedA004VO();
			
			//ユーザＩＤ
			updateA004VO.setAnkUserId(userId);
			
			//同意期日の更新
			sedA004Service.updateAgreeDate(updateA004VO);
			
			if (isMailLogin){
				A023VO a023vo = new A023VO();
				A023Service a023Service = (A023Service)getService("A023_SERVICE", request);
				a023vo.setAnkEmail((String)request.getSession().getAttribute("UserEmail"));
				a023vo.setUserId((String)request.getSession().getAttribute("userId"));
				
				List sameMailList = a023Service.getSerachListA(a023vo);
				request.getSession().setAttribute("sameMailList", sameMailList);
			}
			
		} else if ("UPD".equals(mode)) {
			// 画面の登録ボタン押下時
			
			A004VO updateA004VO = new A004VO();
			
			logger.info("**** updateA004VO ====> " + updateA004VO );
			
			updateA004VO = acctForm.getSedA004VO();
			
			logger.info("**** 画面に項目 Start");
			logger.info("**** ユーザＩＤ(ankUserId) ====> " + updateA004VO.getAnkUserId() );
			logger.info("**** ご担当者名(knjUserName) ====> " + updateA004VO.getKnjUserName() );
			logger.info("**** メールアドレス(ankEmail) ====> " + updateA004VO.getAnkEmail() );
			logger.info("**** （再入力）(ankEmail2) ====> " + updateA004VO.getAnkEmail2() );
			logger.info("**** メールアドレス2(ankEmailExtrA) ====> " + updateA004VO.getAnkEmailExtrA() );
			logger.info("**** （再入力）2(ankEmailExtrA2) ====> " + updateA004VO.getAnkEmailExtrA2() );
			// MOD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 STRAT
			logger.info("**** 初期パスワード(ankUserPwd) ====> " + PwdUtil.ConvertToHash(userId,updateA004VO.getAnkUserPwd(),SystemConstant.ALG_SHA256).trim());
			logger.info("**** 新パスワード(ankUserPwd2) ====> " + PwdUtil.ConvertToHash(userId,updateA004VO.getAnkUserPwd2(),SystemConstant.ALG_SHA256).trim());
			logger.info("**** （再入力）(ankUserPwd3) ====> " + PwdUtil.ConvertToHash(userId,updateA004VO.getAnkUserPwd3(),SystemConstant.ALG_SHA256).trim());
			// MOD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 END
			logger.info("**** 画面に項目 End");
			
			// MOD BY HUDONG FOR 旧パスワード認証ロジックを外す START
			// 新パスワード(再入力)の同一内容チェック			
			// 入力されたパスワードをハッシュ値に変換し
			String uiPwd = "";
			// 画面入力したパスワードを新アルゴリズムでエンコードする
			// MOD BY SUNJIAYANG FOR S0120009 2013/05/14 　（encryptB64→ConvertToHash）
			uiPwd = PwdUtil.ConvertToHash(userId,updateA004VO.getAnkUserPwd2(),SystemConstant.ALG_SHA256).trim();
			// MOD BY HUDONG FOR 旧パスワード認証ロジックを外す END
			
			// ユーザＩＤ
			logger.info("**** ユーザＩＤ(設定前) ====> " + userId );
			updateA004VO.setAnkUserId(userId);
			logger.info("**** ユーザＩＤ(設定後) ====> " + updateA004VO.getAnkUserId() );
			
			// ADD BY HUDONG FOR SBK[0008200016] START
			// パスワード履歴配列
			String[] arr_pwdHistories = new String[10];
			
			// ユーザIDでパスワード履歴を取得する。
			logger.info("**** A004Action(doExecute)---->A004ServiceImpl(getPWDHistories) Start!");
			A004VO pwdHisVO = sedA004Service.getPWDHistories(updateA004VO);
			logger.info("**** A004Action(doExecute)---->A004ServiceImpl(getPWDHistories) End!");
			
			if (pwdHisVO == null) {
				logger.info("**** pwdHisVO ====> null");
			}
			
			logger.info("**** パスワード履歴:");
			
			// パスワード履歴を文字配列に格納
			arr_pwdHistories[0] = pwdHisVO.getAnkpwdhistory1();
			logger.info("**** 1回 ====> " + arr_pwdHistories[0] );
			arr_pwdHistories[1] = pwdHisVO.getAnkpwdhistory2();
			logger.info("**** 2回 ====> " + arr_pwdHistories[1] );
			arr_pwdHistories[2] = pwdHisVO.getAnkpwdhistory3();
			logger.info("**** 3回 ====> " + arr_pwdHistories[2] );
			arr_pwdHistories[3] = pwdHisVO.getAnkpwdhistory4();
			logger.info("**** 4回 ====> " + arr_pwdHistories[3] );
			arr_pwdHistories[4] = pwdHisVO.getAnkpwdhistory5();
			logger.info("**** 5回 ====> " + arr_pwdHistories[4] );
			arr_pwdHistories[5] = pwdHisVO.getAnkpwdhistory6();
			logger.info("**** 6回 ====> " + arr_pwdHistories[5] );
			arr_pwdHistories[6] = pwdHisVO.getAnkpwdhistory7();
			logger.info("**** 7回 ====> " + arr_pwdHistories[6] );
			arr_pwdHistories[7] = pwdHisVO.getAnkpwdhistory8();
			logger.info("**** 8回 ====> " + arr_pwdHistories[7] );
			arr_pwdHistories[8] = pwdHisVO.getAnkpwdhistory9();
			logger.info("**** 9回 ====> " + arr_pwdHistories[8] );
			arr_pwdHistories[9] = pwdHisVO.getAnkpwdhistory10();
			logger.info("**** 10回 ====> " + arr_pwdHistories[9] );
			
			//check pwd
			String initPwd = "";
			initPwd = PwdUtil.ConvertToHash(userId,updateA004VO.getAnkUserPwd(),SystemConstant.ALG_SHA256).trim();
			if (!isMailLogin){
				// 20170411 mod by ShanYi for 従来SECOND初期パスワード送信対応 Start
				//if (!userId.equals(updateA004VO.getAnkUserPwd())){
				if ((StringUtil.isBlank(pwdHisVO.getAnkInitPwdKey()) && !userId.equals(updateA004VO.getAnkUserPwd())) 
						|| (!StringUtil.isBlank(pwdHisVO.getAnkInitPwdKey()) && !updateA004VO.getAnkUserPwd().equals(userId.substring(0, 6) + pwdHisVO.getAnkInitPwdKey()))){
				// 20170411 mod by ShanYi for 従来SECOND初期パスワード送信対応 End
					dateAlert = MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR117);
					request.setAttribute("PwdErrInfo", dateAlert);	
					saveToken(request);
					return mapping.findForward("success");
				}
			} 
			
			//新パスワードは以前設定したパスワードと同じ場合
			for (int i = 0; i < arr_pwdHistories.length; i++) {
				if (uiPwd.equals(arr_pwdHistories[i])) {
					logger.info("**** パスワードは以前設定したパスワードと同じ場合");
					dateAlert = MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR003);
					
					logger.info("**** エラーメッセージ ====> " + dateAlert );
					request.setAttribute("PwdErrInfo", dateAlert);
					logger.info("**** エラーメッセージ(requestから取得) ====> " + request.getAttribute("PwdErrInfo") );
					
					saveToken(request);
					
					logger.info("**** A004Action---->doExecute    End!");
					
					return mapping.findForward("success");
				}
			}
			
			//second+ check other account
			//新パスワードは以前設定したパスワードと同じ場合
			List UpPwdSameListHIS = (List) request.getSession().getAttribute("sameMailList");;
			if (UpPwdSameListHIS != null) {
				A023VO[] arr_pwdHisInfo= new A023VO[10];
				
				for(int j = 0; j < UpPwdSameListHIS.size(); j++){
					A023VO a023voA = (A023VO)UpPwdSameListHIS.get(j);
					String newUserPwd = PwdUtil.ConvertToHash(a023voA.getAnkuserId() ,updateA004VO.getAnkUserPwd2() ,SystemConstant.ALG_SHA256).trim();
					//if set previous one
					if ("1".endsWith(updateA004VO.getUseInitPwd())){
						//check if password is the same with previous one
						if (!newUserPwd.equals(a023voA.getAnkuserPwd()) && !updateA004VO.getAnkUserId().equals(a023voA.getAnkuserId())) {
							dateAlert = MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR117);
							request.setAttribute("PwdErrInfo", dateAlert);	
							saveToken(request);
							return mapping.findForward("success");
						}
					}
					arr_pwdHisInfo[0] = new A023VO(a023voA.getAnkpwdhistory1(),a023voA.getAnkpwdhissetdate1());
					arr_pwdHisInfo[1] = new A023VO(a023voA.getAnkpwdhistory2(),a023voA.getAnkpwdhissetdate2());
					arr_pwdHisInfo[2] = new A023VO(a023voA.getAnkpwdhistory3(),a023voA.getAnkpwdhissetdate3());
					arr_pwdHisInfo[3] = new A023VO(a023voA.getAnkpwdhistory4(),a023voA.getAnkpwdhissetdate4());
					arr_pwdHisInfo[4] = new A023VO(a023voA.getAnkpwdhistory5(),a023voA.getAnkpwdhissetdate5());
					arr_pwdHisInfo[5] = new A023VO(a023voA.getAnkpwdhistory6(),a023voA.getAnkpwdhissetdate6());
					arr_pwdHisInfo[6] = new A023VO(a023voA.getAnkpwdhistory7(),a023voA.getAnkpwdhissetdate7());
					arr_pwdHisInfo[7] = new A023VO(a023voA.getAnkpwdhistory8(),a023voA.getAnkpwdhissetdate8());
					arr_pwdHisInfo[8] = new A023VO(a023voA.getAnkpwdhistory9(),a023voA.getAnkpwdhissetdate9());
					arr_pwdHisInfo[9] = new A023VO(a023voA.getAnkpwdhistory10(),a023voA.getAnkpwdhissetdate10());
					
					for (int i = 0; i < arr_pwdHisInfo.length; i++) {
						if (newUserPwd.equals(arr_pwdHisInfo[i].getAnkpwdhis()) && !a023voA.getAnkuserPwd().equals(arr_pwdHisInfo[i].getAnkpwdhis())) {
							logger.info("**** パスワードは以前設定したパスワードと同じ場合");
							dateAlert = MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR003);
							
							logger.info("**** エラーメッセージ ====> " + dateAlert );
							request.setAttribute("PwdErrInfo", dateAlert);
							logger.info("**** エラーメッセージ(requestから取得) ====> " + request.getAttribute("PwdErrInfo") );
							
							saveToken(request);
							
							logger.info("**** A004Action---->doExecute    End!");
							
							return mapping.findForward("success");
						}
					}
				}
			}
			// ADD BY HUDONG FOR SBK[0008200016] END
			// SECOND+の場合
			if("1".equals(pwdHisVO.getAnkAcars())){
				// 他の取りまとめメールアドレス重複してない
				List mailList = sedA004Service.getANKEmail(updateA004VO);
				if(mailList.size()>0){
					logger.info("**** 既に登録されたメールアドレスの場合");
					dateAlert = MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR103);
					
					logger.info("**** エラーメッセージ ====> " + dateAlert );
					request.setAttribute("PwdErrInfo", dateAlert);
					logger.info("**** エラーメッセージ(requestから取得) ====> " + request.getAttribute("PwdErrInfo") );
					
					saveToken(request);
					
					logger.info("**** A004Action---->doExecute    End!");
					
					return mapping.findForward("success");
				}
			}
			
			String simpleDateFormat = new SimpleDateFormat("yyyyMMdd").format( new java.util.Date());

			// MOD BY HUDONG FOR ｺｰﾄﾞﾚﾋﾞｭｰ(暗号化) START
			// 新パスワード
			// MOD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 STRAT
			logger.info("**** 新パスワード(設定前) ====> " + PwdUtil.ConvertToHash(userId,updateA004VO.getAnkUserPwd2(),SystemConstant.ALG_SHA256).trim());
			updateA004VO.setAnkUserPwd(PwdUtil.ConvertToHash(userId,updateA004VO.getAnkUserPwd2(),SystemConstant.ALG_SHA256).trim());
			logger.info("**** 新パスワード(設定後) ====> " + updateA004VO.getAnkUserPwd() );
			// MOD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 END
			// MOD BY HUDONG FOR ｺｰﾄﾞﾚﾋﾞｭｰ(暗号化) END
			
			// パスワード設定日付
			logger.info("**** パスワード設定日付(設定前) ====> " + simpleDateFormat );
			updateA004VO.setAnkPwdSetDate(simpleDateFormat);
			logger.info("**** パスワード設定日付(設定後) ====> " + updateA004VO.getAnkPwdSetDate() );
			
			// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 Start
			// パスワードAESCODE
			logger.info("**** パスワードAESCODE設定(設定前) ====> " + PwdUtil.encryptB64(updateA004VO.getAnkUserPwd2()).trim() );
			updateA004VO.setAnkUserAESPwd(PwdUtil.encryptB64(updateA004VO.getAnkUserPwd2()).trim());
			logger.info("**** パスワードAESCODE設定(設定後) ====> " + updateA004VO.getAnkUserAESPwd() );
			// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 End
			
			// 初期情報入力
			logger.info("**** A004Action(doExecute)---->A004ServiceImpl(updateA004VO) Start!");
			sedA004Service.updateA004VO(updateA004VO);
			logger.info("**** A004Action(doExecute)---->A004ServiceImpl(updateA004VO) End!");
			
			
			A023VO[] arr_pwdHisInfo= new A023VO[10];
			A023Service a023Service = (A023Service)getService("A023_SERVICE", request);
			String newUserPwd= "";
			
			List UpPwdSameList = (List) request.getSession().getAttribute("sameMailList");;
			
			if (UpPwdSameList != null) {
				//clear fail count
				A016Service a016Service = (A016Service)getService("A016_SERVICE", request);
				A016VO a016vo = new A016VO();
				a016vo.setAnkuserId(updateA004VO.getAnkUserId());
				a016vo.setAnkEmail(updateA004VO.getAnkEmail());
				a016Service.updateClearFailCnt(a016vo); 
				
				for(int j = 0; j < UpPwdSameList.size(); j++){
					
					A023VO a023voA = (A023VO)UpPwdSameList.get(j);
						newUserPwd = PwdUtil.ConvertToHash(a023voA.getAnkuserId() ,updateA004VO.getAnkUserPwd2() ,SystemConstant.ALG_SHA256).trim();
						boolean haveNull = false;
						
						arr_pwdHisInfo[0] = new A023VO(a023voA.getAnkpwdhistory1(),a023voA.getAnkpwdhissetdate1());
						arr_pwdHisInfo[1] = new A023VO(a023voA.getAnkpwdhistory2(),a023voA.getAnkpwdhissetdate2());
						arr_pwdHisInfo[2] = new A023VO(a023voA.getAnkpwdhistory3(),a023voA.getAnkpwdhissetdate3());
						arr_pwdHisInfo[3] = new A023VO(a023voA.getAnkpwdhistory4(),a023voA.getAnkpwdhissetdate4());
						arr_pwdHisInfo[4] = new A023VO(a023voA.getAnkpwdhistory5(),a023voA.getAnkpwdhissetdate5());
						arr_pwdHisInfo[5] = new A023VO(a023voA.getAnkpwdhistory6(),a023voA.getAnkpwdhissetdate6());
						arr_pwdHisInfo[6] = new A023VO(a023voA.getAnkpwdhistory7(),a023voA.getAnkpwdhissetdate7());
						arr_pwdHisInfo[7] = new A023VO(a023voA.getAnkpwdhistory8(),a023voA.getAnkpwdhissetdate8());
						arr_pwdHisInfo[8] = new A023VO(a023voA.getAnkpwdhistory9(),a023voA.getAnkpwdhissetdate9());
						arr_pwdHisInfo[9] = new A023VO(a023voA.getAnkpwdhistory10(),a023voA.getAnkpwdhissetdate10());
						
						// パスワード履歴にヌルが存在したら、パスワードを該当履歴に格納
						for (int i = 0; i < arr_pwdHisInfo.length; i++) {
							if (StringUtil.isBlank(arr_pwdHisInfo[i].getAnkpwdhis())) {
								arr_pwdHisInfo[i].setAnkpwdhis(a023voA.getAnkuserPwd());
								arr_pwdHisInfo[i].setAnkpwdhissetdate(simpleDateFormat);
								haveNull = true;
								break;
							}
						}
						
						// パスワード履歴にヌルが存在しなかったら、履歴を配列の頭に移動し、旧パスワードを履歴10に格納する。
						if (!haveNull) {			
							arr_pwdHisInfo[0] = new A023VO(arr_pwdHisInfo[1]);
							arr_pwdHisInfo[1] = new A023VO(arr_pwdHisInfo[2]);
							arr_pwdHisInfo[2] = new A023VO(arr_pwdHisInfo[3]);
							arr_pwdHisInfo[3] = new A023VO(arr_pwdHisInfo[4]);
							arr_pwdHisInfo[4] = new A023VO(arr_pwdHisInfo[5]);
							arr_pwdHisInfo[5] = new A023VO(arr_pwdHisInfo[6]);
							arr_pwdHisInfo[6] = new A023VO(arr_pwdHisInfo[7]);
							arr_pwdHisInfo[7] = new A023VO(arr_pwdHisInfo[8]);
							arr_pwdHisInfo[8] = new A023VO(arr_pwdHisInfo[9]);
							arr_pwdHisInfo[9] = new A023VO(a023voA.getAnkuserPwd(),simpleDateFormat);
						}
						
						// 配列の値で、パスワード履歴を更新
						a023voA.setAnkpwdhistory1(arr_pwdHisInfo[0].getAnkpwdhis());
						a023voA.setAnkpwdhistory1(newUserPwd);
						a023voA.setAnkpwdhissetdate1(arr_pwdHisInfo[0].getAnkpwdhissetdate());
						
						a023voA.setAnkpwdhistory2(arr_pwdHisInfo[1].getAnkpwdhis());
						a023voA.setAnkpwdhissetdate2(arr_pwdHisInfo[1].getAnkpwdhissetdate());
						
						a023voA.setAnkpwdhistory3(arr_pwdHisInfo[2].getAnkpwdhis());
						a023voA.setAnkpwdhissetdate3(arr_pwdHisInfo[2].getAnkpwdhissetdate());
						
						a023voA.setAnkpwdhistory4(arr_pwdHisInfo[3].getAnkpwdhis());
						a023voA.setAnkpwdhissetdate4(arr_pwdHisInfo[3].getAnkpwdhissetdate());
						
						a023voA.setAnkpwdhistory5(arr_pwdHisInfo[4].getAnkpwdhis());
						a023voA.setAnkpwdhissetdate5(arr_pwdHisInfo[4].getAnkpwdhissetdate());
						
						a023voA.setAnkpwdhistory6(arr_pwdHisInfo[5].getAnkpwdhis());
						a023voA.setAnkpwdhissetdate6(arr_pwdHisInfo[5].getAnkpwdhissetdate());
						
						a023voA.setAnkpwdhistory7(arr_pwdHisInfo[6].getAnkpwdhis());
						a023voA.setAnkpwdhissetdate7(arr_pwdHisInfo[6].getAnkpwdhissetdate());
						
						a023voA.setAnkpwdhistory8(arr_pwdHisInfo[7].getAnkpwdhis());
						a023voA.setAnkpwdhissetdate8(arr_pwdHisInfo[7].getAnkpwdhissetdate());
						
						a023voA.setAnkpwdhistory9(arr_pwdHisInfo[8].getAnkpwdhis());
						a023voA.setAnkpwdhissetdate9(arr_pwdHisInfo[8].getAnkpwdhissetdate());
						
						a023voA.setAnkpwdhistory10(arr_pwdHisInfo[9].getAnkpwdhis());
						a023voA.setAnkpwdhissetdate10(arr_pwdHisInfo[9].getAnkpwdhissetdate());
						
						a023voA.setNewPwd(newUserPwd);
						                  
						a023voA.setAnkPwdSetDate(simpleDateFormat);
						
						a023voA.setUserId(a023voA.getAnkuserId());
						
						// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 Start
						// パスワードAESCODE
						a023voA.setAnkUserAESPwd(PwdUtil.encryptB64(updateA004VO.getAnkUserPwd2()).trim());
						// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 End
						
						a023Service.update(a023voA);
				}
			}
			
			// SECOND+の場合
			if("1".equals(pwdHisVO.getAnkAcars())){
				if(!"1".equals(pwdHisVO.getAnkUserPwdInitFlg())){
					String picPwd = PwdUtil.ConvertToHash(userId,updateA004VO.getAnkUserPwd(),SystemConstant.ALG_SHA256).trim();
					if(picPwd.equals(pwdHisVO.getAnkUserPwd())){
						request.setAttribute("PwdDbChk", "failure");
						saveToken(request);
						return mapping.findForward("success");
					} else {
						mailToPrivilegeUser(pwdHisVO.getAnkEmail());
					}
				}
			}
			
			// ユーザ名
			logger.info("**** ユーザ名(設定前) ====> " + updateA004VO.getKnjUserName() );
			request.getSession().setAttribute("UserName", updateA004VO.getKnjUserName());
			logger.info("**** ユーザ名(設定後) ====> " + request.getSession().getAttribute("UserName") );
			
			// メールアドレス
			logger.info("**** メールアドレス(設定前) ====> " + updateA004VO.getAnkEmail() );
			request.getSession().setAttribute("UserEmail", updateA004VO.getAnkEmail());
			logger.info("**** メールアドレス(設定後) ====> " + request.getSession().getAttribute("UserEmail") );

			// ADD BY WangAi FOR GEA_SECOND改善 START
			//メールアドレス2
			logger.info("**** メールアドレス(設定前) ====> " + updateA004VO.getAnkEmailExtrA() );
			request.getSession().setAttribute("UserEmail2", updateA004VO.getAnkEmailExtrA());
			logger.info("**** メールアドレス(設定後) ====> " + request.getSession().getAttribute("UserEmail2") );
			// ADD BY WangAi FOR GEA_SECOND改善 END
			
			String date = this.addMonths(simpleDateFormat);
			
//			dateAlert= SystemConstantMessage.getPropertyString("ONLOADA0041") + date + SystemConstantMessage.getPropertyString("ONLOADA0042");
			dateAlert = addAppMessage(MessageConstant.MSG016,new String[] { date }); // chenxf 2009.7.9 mod 定数置換え
			
			logger.info("**** ALERT(設定前) ====> " + dateAlert );
			request.getSession().setAttribute("ALERT", dateAlert);
			logger.info("**** ALERT(設定後) ====> " + request.getSession().getAttribute("ALERT") );
			
			logger.info("**** A004Action(doExecute)---->LogCommandService(updateLog) Start!");
			logService.updateLog("A004", "初期情報入力", "ログイン", request);
			logger.info("**** A004Action(doExecute)---->LogCommandService(updateLog) End!");
			
			logger.info("**** A004Action---->doExecute    End!");
			
			return mapping.findForward("Index");
			
		}
		
		// パスワードの各項目をクリアし画面を再表示
		acctForm.setSedA004VO(new A004VO());
		
		saveToken(request);
		
		logger.info("**** A004Action---->doExecute    End!");
		
		return mapping.findForward("success");
		
	}
	
	//　パスワード有効期限
	private String addMonths(String ymd) {

		Hiduke expireTujyoHiduke = new Hiduke(ymd);
		
		// MOD BY HUDONG 20090818 FOR SBK-0006100047 START
		//expireTujyoHiduke.addMonth(SystemConstant.TERM_TUJYO_PWD); // 3->TERM_TUJYO_PWD   chenxf 2009.7.9 mod 定数置換え
		expireTujyoHiduke.addMonth(Integer.parseInt(SystemConstantPropertyUtil
				.getInstance().getPropertyString(SystemConstant.TERM_TUJYO_PWD)));
		// MOD BY HUDONG 20090818 FOR SBK-0006100047 END
		
		Date date = expireTujyoHiduke.getTime();
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");

		return sdf.format(date.getTime()); 
		
    }
	
	//Add by SunJiaYang for アカウント管理の簡素化 2014/11/10 Start
	private void mailToPrivilegeUser(String mailTo){
		//メール情報
		MailInfo mailInfo = new MailInfo();
		
		//メールのHOSTを設定
		mailInfo.setHost(MailPropertyUtil.getInstance().getPropertyString(SystemConstant.MAIL_HOST));
		
		//メールのFROMを設定
		mailInfo.setFrom(MailPropertyUtil.getInstance().getPropertyString(SystemConstant.MAIL_FROM));
		
		//メールのSubjectを設定
		// 2018/10/16 mod by gaoyangyang for 社名変更 Start
//		mailInfo.setSubject("【SMFLキャピタル】パスワードが設定されました - Web申込サイト「SECOND PLUS」");
		mailInfo.setSubject("【三井住友ファイナンス＆リース】パスワードが設定されました - Web申込サイト「SECOND PLUS」");
		// 2018/10/16 mod by gaoyangyang for 社名変更 End
		
		//メールのContenを設定	
		Map map = new HashMap();
		String templateName = "initializesPasswordNotificationMail.ftl";
		mailInfo.setContent(getMailContent(map, templateName));
		
		//メールのToを設定
		mailInfo.setTo(mailTo);
		
		this.logger.info("＞＞＞＞メールのTO＞＞＞＞ "+mailInfo.getTo());
		
		try {
			SendMail.sendMail(mailInfo);
		} catch (Exception e) {
			this.logger.info(e);
		}
		//Add by SunJiaYang for アカウント管理の簡素化 2014/11/10 End
		
	}
}
