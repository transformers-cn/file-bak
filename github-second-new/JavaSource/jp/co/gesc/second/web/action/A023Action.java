package jp.co.gesc.second.web.action;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A016Service;
import jp.co.gesc.second.service.A023Service;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.second.valueobject.A016VO;
import jp.co.gesc.second.valueobject.A016WinFormVO;
import jp.co.gesc.second.valueobject.A017VO;
import jp.co.gesc.second.valueobject.A023VO;
import jp.co.gesc.base.valueobject.LogCommandVO;
import jp.co.gesc.second.web.form.A023Form;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.springframework.beans.support.PagedListHolder;

import jp.co.gesc.base.util.DateControl;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.Hiduke;
import jp.co.gesc.base.util.PwdUtil;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.constant.SystemConstantMessage;

import java.text.SimpleDateFormat;

/**
* Classification: GE Confidential
* File Name: A023Action.java (パスワード変更アクション)
*　　　　 
* Created: 2008/7/18
* Original Author: Sun Yao(DHC)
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
*	1.0		2008/7/18		Sun Yao		新規作成
*	2.0		2011/02/14		HUDONG		旧パスワード認証ロジックを外す
*	3.0		2011/08/01		HUDONG		SBK[0008200016]SECOND 　パスワードセキュリティー指摘事項対応
*	4.0		2013/04/18		SunJiaYang	ユーザＩＤ,PASSを忘れた場合にメール通知
**/
public class A023Action extends BaseAction {

	//画面からパスワード
	public String newUserPwdNormal;
	public String newUserPwd;
	
	// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 Start
	public String ankUserAESPwd;
	// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 End
	
	//画面から旧パスワード
	public String oldUserPwdNormal;
	public String oldUserPwd;
	
	//DBからパスワード
	public String DBUserPwd;
	
	//Add by SunJiaYang for アカウント管理の簡素化の修正 2014/12/19
	//DBからメール
	public String Email;
	
	//DBからパスワード履歴配列
	public A023VO[] arr_pwdHisInfo= new A023VO[10];
	
	// ADD BY HUDONG FOR SBK[0008200016] START
	// DBからパスワード設定日付
	public String DBPwdSetDate;
	// ADD BY HUDONG FOR SBK[0008200016] END
	
	//ユーザー権限変数
	public String specialUserPar;
	
	/**チェックフラグ
	 * checkFlag = true : チェックを通う
	 * checkFlag = false : チェックを通うなりません
	 */
	public Boolean checkFlag = true;
	
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		A023Form acctForm = (A023Form) form;
		//A023VO a023vo = new A023VO();  chenxf  2009/08/25
		A023Service a023Service = (A023Service)getService("A023_SERVICE", request);
		//List tanTouSyaitems = new ArrayList();   chenxf  2009/08/25
		
		Boolean isMailLogin = "1".equals(request.getSession().getAttribute("login_is_email")) ? true : false;
		
		//logServiceの宣言
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);
		
		//ユーザー権限を取得
		specialUserPar = (String)request.getSession().getAttribute("isUser");
		
		//検索条件と一致なパスワードを取得
		A023VO a023vo = acctForm.getA023vo();
		a023vo.setUserId((String)request.getSession().getAttribute("userId"));
		List tanTouSyaitems = a023Service.getSerachList(a023vo);
		//ADD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知
		request.getSession().setAttribute("displayFlag","0");
		
		//検索条件と一致なデータがある場合
		if ((tanTouSyaitems == null) || (tanTouSyaitems.size() == 0)) {
			// tanTouSyaitems = new ArrayList();    chenxf  2009/08/25 無駄代入
		}else{
			// ADD BY HUDONG FOR SBK[0008200016] START
			A023VO tanTouSyaVO = (A023VO)tanTouSyaitems.get(0);
			arr_pwdHisInfo[0] = new A023VO(tanTouSyaVO.getAnkpwdhistory1(),tanTouSyaVO.getAnkpwdhissetdate1());
			arr_pwdHisInfo[1] = new A023VO(tanTouSyaVO.getAnkpwdhistory2(),tanTouSyaVO.getAnkpwdhissetdate2());
			arr_pwdHisInfo[2] = new A023VO(tanTouSyaVO.getAnkpwdhistory3(),tanTouSyaVO.getAnkpwdhissetdate3());
			arr_pwdHisInfo[3] = new A023VO(tanTouSyaVO.getAnkpwdhistory4(),tanTouSyaVO.getAnkpwdhissetdate4());
			arr_pwdHisInfo[4] = new A023VO(tanTouSyaVO.getAnkpwdhistory5(),tanTouSyaVO.getAnkpwdhissetdate5());
			arr_pwdHisInfo[5] = new A023VO(tanTouSyaVO.getAnkpwdhistory6(),tanTouSyaVO.getAnkpwdhissetdate6());
			arr_pwdHisInfo[6] = new A023VO(tanTouSyaVO.getAnkpwdhistory7(),tanTouSyaVO.getAnkpwdhissetdate7());
			arr_pwdHisInfo[7] = new A023VO(tanTouSyaVO.getAnkpwdhistory8(),tanTouSyaVO.getAnkpwdhissetdate8());
			arr_pwdHisInfo[8] = new A023VO(tanTouSyaVO.getAnkpwdhistory9(),tanTouSyaVO.getAnkpwdhissetdate9());
			arr_pwdHisInfo[9] = new A023VO(tanTouSyaVO.getAnkpwdhistory10(),tanTouSyaVO.getAnkpwdhissetdate10());
			// ADD BY HUDONG FOR SBK[0008200016] END
			
			DBUserPwd = tanTouSyaVO.getAnkuserPwd();
			DBUserPwd = DBUserPwd!=null?DBUserPwd.trim():"";
			
			// ADD BY HUDONG FOR SBK[0008200016] START
			// パスワード設定日付
			DBPwdSetDate = tanTouSyaVO.getAnkPwdSetDate();
			DBPwdSetDate = DBPwdSetDate!=null?DBPwdSetDate.trim():"19900101";
			// ADD BY HUDONG FOR SBK[0008200016] END	
			
			a023vo.setAnkEmail(tanTouSyaVO.getAnkEmail());
		}
		
		String simpleDateFormat = new SimpleDateFormat("yyyyMMdd").format( new java.util.Date());
		//パスワード変更	
		if("UPD".equals(acctForm.getMode())){
			a023vo = acctForm.getA023vo();
			
			A023VO a023vo2  = new A023VO();	
			a023vo2.setUiPwd(a023vo.getUiPwd());
			
			//入力されたパスワード(旧)
			oldUserPwdNormal = acctForm.getA023vo().getOldPwd();
			//入力されたパスワード(新)			
			newUserPwdNormal = acctForm.getA023vo().getNewPwd();
			
			// MOD BY HUDONG FOR 旧パスワード認証ロジックを外す START
			// 画面入力したパスワード（旧、新）を新アルゴリズムでエンコードする
			// MOD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 STRAT
			oldUserPwd = PwdUtil.ConvertToHash(a023vo.getUserId(),oldUserPwdNormal,SystemConstant.ALG_SHA256).trim();
			newUserPwd = PwdUtil.ConvertToHash(a023vo.getUserId(),newUserPwdNormal,SystemConstant.ALG_SHA256).trim();
			// MOD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 END
			// MOD BY HUDONG FOR 旧パスワード認証ロジックを外す END		
			
			// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 Start
			ankUserAESPwd = PwdUtil.encryptB64(newUserPwdNormal).trim();
			// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 End
			//パスワードチェック
			//初期パスワードの内容が正しくありません。		
			if(!oldUserPwd.equals(DBUserPwd)){
				//MOD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 STRAT
				//addBusinessMessage(request,"ERR047");
				a023Service.setErrorMessage(MessageConstant.ERR047);
				request.getSession().setAttribute("displayFlag","1");
				//MOD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 END
				acctForm.setA023vo(a023vo2);
				saveToken(request);
				return mapping.findForward("success");
			}
			//新パスワードは旧パスワードと同じ場合
			if(newUserPwd.equals(DBUserPwd) || a023vo.getAnkEmail().equals(newUserPwdNormal)){
			//  Mod by SunJiaYang for アカウント管理の簡素化の修正 2014/12/19 End
				//MOD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 STRAT
				//addBusinessMessage(request,"ERR035");
				a023Service.setErrorMessage(MessageConstant.ERR035);
				request.getSession().setAttribute("displayFlag","1");
				//MOD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 END
				acctForm.setA023vo(a023vo2);
				saveToken(request);
				return mapping.findForward("success");
			}
			
			//新パスワードは以前設定したパスワードと同じ場合
			// ADD BY HUDONG FOR SBK[0008200016] START			
			for (int i = 0; i < arr_pwdHisInfo.length; i++) {
				if (newUserPwd.equals(arr_pwdHisInfo[i].getAnkpwdhis())) {
					//MOD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 STRAT
					//addBusinessMessage(request,MessageConstant.ERR003);
					a023Service.setErrorMessage(MessageConstant.ERR003);
					request.getSession().setAttribute("displayFlag","1");
					//MOD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 END
					acctForm.setA023vo(a023vo2);
					saveToken(request);
					return mapping.findForward("success");
				}
			}
			
			// ADD BY HUDONG FOR SBK[0008200016] START
			// パスワード最短変更期間
			String strMinPwdChangeDays = SystemConstantMessage.getPropertyString(SystemConstant.MIN_PWD_CHANGE_DAYS);
			
			//最短変更期間はNULL以外且つゼロ以外の場合に、変更期間チェックを行う
			if (!StringUtil.isBlank(strMinPwdChangeDays) && !"0".equals(strMinPwdChangeDays)) {
				// パスワード変更日 - 前回変更日　＜＝　最短変更期間の場合、変更不可
				if (!canChangePWD(DBPwdSetDate,simpleDateFormat,strMinPwdChangeDays)) {
					addBusinessMessage(request, MessageConstant.ERR029,new String[]{strMinPwdChangeDays});
					acctForm.setA023vo(a023vo2);
					saveToken(request);
					return mapping.findForward("success");
				}
			}
			
			//mail
			if (isMailLogin) {
				
				// ADD BY HUDONG FOR SBK[0008200016] END
				List UpPwdSameList = a023Service.getSerachListA(a023vo);
				
				for(int j = 0; j < UpPwdSameList.size(); j++){
					A023VO a023voA = (A023VO)UpPwdSameList.get(j);
					if (j==0) {
						//clear fail count
						A016Service a016Service = (A016Service)getService("A016_SERVICE", request);
						A016VO a016vo = new A016VO();
						a016vo.setAnkuserId(a023voA.getAnkuserId());
						a016vo.setAnkEmail(a023voA.getAnkEmail());
						a016Service.updateClearFailCnt(a016vo); 
					}
					newUserPwd = PwdUtil.ConvertToHash(a023voA.getAnkuserId() ,newUserPwdNormal,SystemConstant.ALG_SHA256).trim();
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
					
					//新パスワードは以前設定したパスワードと同じ場合
					for (int i = 0; i < arr_pwdHisInfo.length; i++) {
						if (newUserPwd.equals(arr_pwdHisInfo[i].getAnkpwdhis())) {
							//MOD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 STRAT
							//addBusinessMessage(request,MessageConstant.ERR003);
							a023Service.setErrorMessage(MessageConstant.ERR003);
							request.getSession().setAttribute("displayFlag","1");
							//MOD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 END
							acctForm.setA023vo(a023vo2);
							saveToken(request);
							return mapping.findForward("success");
						}
					}
					
					// パスワード履歴にヌルが存在したら、パスワードを該当履歴に格納
					for (int i = 0; i < arr_pwdHisInfo.length; i++) {
						if (StringUtil.isBlank(arr_pwdHisInfo[i].getAnkpwdhis())) {
							arr_pwdHisInfo[i].setAnkpwdhis(a023voA.getAnkuserPwd());
							arr_pwdHisInfo[i].setAnkpwdhissetdate(a023voA.getAnkPwdSetDate());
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
						arr_pwdHisInfo[9] = new A023VO(a023voA.getAnkuserPwd(),a023voA.getAnkPwdSetDate());
					}
					
					// 配列の値で、パスワード履歴を更新
					a023voA.setAnkpwdhistory1(arr_pwdHisInfo[0].getAnkpwdhis());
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
					a023voA.setAnkUserAESPwd(ankUserAESPwd);
					// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 End
					
					a023Service.update(a023voA);
				}
			//ID
			} else {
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
					arr_pwdHisInfo[0] = new A023VO(arr_pwdHisInfo[1]);
					arr_pwdHisInfo[1] = new A023VO(arr_pwdHisInfo[2]);
					arr_pwdHisInfo[2] = new A023VO(arr_pwdHisInfo[3]);
					arr_pwdHisInfo[3] = new A023VO(arr_pwdHisInfo[4]);
					arr_pwdHisInfo[4] = new A023VO(arr_pwdHisInfo[5]);
					arr_pwdHisInfo[5] = new A023VO(arr_pwdHisInfo[6]);
					arr_pwdHisInfo[6] = new A023VO(arr_pwdHisInfo[7]);
					arr_pwdHisInfo[7] = new A023VO(arr_pwdHisInfo[8]);
					arr_pwdHisInfo[8] = new A023VO(arr_pwdHisInfo[9]);
					arr_pwdHisInfo[9] = new A023VO(DBUserPwd,DBPwdSetDate);
				}
				
				// 配列の値で、パスワード履歴を更新
				a023vo.setAnkpwdhistory1(arr_pwdHisInfo[0].getAnkpwdhis());
				a023vo.setAnkpwdhissetdate1(arr_pwdHisInfo[0].getAnkpwdhissetdate());
				
				a023vo.setAnkpwdhistory2(arr_pwdHisInfo[1].getAnkpwdhis());
				a023vo.setAnkpwdhissetdate2(arr_pwdHisInfo[1].getAnkpwdhissetdate());
				
				a023vo.setAnkpwdhistory3(arr_pwdHisInfo[2].getAnkpwdhis());
				a023vo.setAnkpwdhissetdate3(arr_pwdHisInfo[2].getAnkpwdhissetdate());
				
				a023vo.setAnkpwdhistory4(arr_pwdHisInfo[3].getAnkpwdhis());
				a023vo.setAnkpwdhissetdate4(arr_pwdHisInfo[3].getAnkpwdhissetdate());
				
				a023vo.setAnkpwdhistory5(arr_pwdHisInfo[4].getAnkpwdhis());
				a023vo.setAnkpwdhissetdate5(arr_pwdHisInfo[4].getAnkpwdhissetdate());
				
				a023vo.setAnkpwdhistory6(arr_pwdHisInfo[5].getAnkpwdhis());
				a023vo.setAnkpwdhissetdate6(arr_pwdHisInfo[5].getAnkpwdhissetdate());
				
				a023vo.setAnkpwdhistory7(arr_pwdHisInfo[6].getAnkpwdhis());
				a023vo.setAnkpwdhissetdate7(arr_pwdHisInfo[6].getAnkpwdhissetdate());
				
				a023vo.setAnkpwdhistory8(arr_pwdHisInfo[7].getAnkpwdhis());
				a023vo.setAnkpwdhissetdate8(arr_pwdHisInfo[7].getAnkpwdhissetdate());
				
				a023vo.setAnkpwdhistory9(arr_pwdHisInfo[8].getAnkpwdhis());
				a023vo.setAnkpwdhissetdate9(arr_pwdHisInfo[8].getAnkpwdhissetdate());
				
				a023vo.setAnkpwdhistory10(arr_pwdHisInfo[9].getAnkpwdhis());
				a023vo.setAnkpwdhissetdate10(arr_pwdHisInfo[9].getAnkpwdhissetdate());
				
				// ADD BY HUDONG FOR SBK[0008200016] END
	
				
				// MOD BY HUDONG FOR ｺｰﾄﾞﾚﾋﾞｭｰ（暗号化） START
				// パスワード（新）を新アルゴリズムでエンコードしDB登録する。
				a023vo.setNewPwd(newUserPwd);
				// MOD BY HUDONG FOR ｺｰﾄﾞﾚﾋﾞｭｰ（暗号化） END
				
				// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 Start
				// パスワードAESCODE
				a023vo.setAnkUserAESPwd(ankUserAESPwd);
				// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 End
				
				a023vo.setAnkPwdSetDate(simpleDateFormat);
				
				a023vo.setUserId((String)request.getSession().getAttribute("userId"));
				a023Service.update(a023vo);
			}

			
			// ADD BY HUDONG FOR SBK[0008200016] END	
			String date = this.addMonths(simpleDateFormat);
			
			String msg016 = "パスワードを変更しました。新しいパスワードの有効期限は、" + date + "までです。";
			List<String> msgList = new ArrayList<String>(); 
			msgList.add(msg016);
			request.setAttribute("msgList", msgList);
			request.setAttribute("msgFlag", "1");
			
			//ログを登録
			logService.updateLog("A023", "パスワード変更", "変更", request);
			saveToken(request);
			request.setAttribute("specialUserPar", specialUserPar);
			// MOD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 STRAT
			a023vo2.setUiPwd(a023vo.getNewPwd());
			// MOD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 END
			acctForm.setA023vo(a023vo2);
			return mapping.findForward("success");
		//SEL MODE
		} else {
			if (isMailLogin){
				List UpPwdSameList = a023Service.getSerachListA(a023vo);
				request.getSession().setAttribute("sameMailList", UpPwdSameList);
			}
		}
		saveToken(request);
		request.setAttribute("specialUserPar", specialUserPar);
		request.setAttribute("msgFlag", "0");
		if(DBUserPwd == null){
			DBUserPwd = "";
		}
		
		//Add by SunJiaYang for アカウント管理の簡素化の修正 2014/12/19
		a023vo.setAnkEmail(Email);
		
		// MOD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 STRAT
		a023vo.setUiPwd(DBUserPwd);
		// MOD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 END
		acctForm.setA023vo(a023vo);
		return mapping.findForward("success");
	}
	//パスワード有効期限
	private String addMonths(String ymd) {

		Hiduke expireTujyoHiduke = new Hiduke(ymd);
		
		// MOD BY HUDONG 20090818 FOR SBK-0006100047 START
		//expireTujyoHiduke.addMonth(SystemConstant.TERM_TUJYO_PWD);	// 3->TERM_TUJYO_PWD
		expireTujyoHiduke.addMonth(Integer.parseInt(SystemConstantPropertyUtil
				.getInstance().getPropertyString(SystemConstant.TERM_TUJYO_PWD)));
		// MOD BY HUDONG 20090818 FOR SBK-0006100047 END
		
		Date date = expireTujyoHiduke.getTime();
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");

		return sdf.format(date.getTime()); 
    }
	
	// ADD BY HUDONG FOR SBK[0008200016] START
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
	// ADD BY HUDONG FOR SBK[0008200016] END
}