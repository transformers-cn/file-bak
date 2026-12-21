package jp.co.gesc.second.web.action;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstantMessage;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A002Service;
import jp.co.gesc.second.service.A016Service;
import jp.co.gesc.second.service.A023Service;
import jp.co.gesc.second.service.C002Service;
import jp.co.gesc.second.valueobject.A002VO;
import jp.co.gesc.second.valueobject.A016VO;
import jp.co.gesc.second.valueobject.C002VO;
import jp.co.gesc.second.web.form.A016Form;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
* Classification: GE Confidential
* File Name: A016Action.java (担当者変更詳細アクション)
*　　　　 
* Created: 2008/7/14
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
*	1.0		2008/7/14		Sun Yao		新規作成
*	2.0		2010/08/23		HUDONG		ご担当者追加画面チェックボックス表示
*	3.0		2014/11/12		SunJiaYang	アカウント管理の簡素化
**/
public class A016Action extends BaseAction {
	
	/**フラグの変数
	 * 担当者追加:	11
	 * 担当者削除:	12
	 * 担当者変更:	13
	 * 担当者照会:	14
	 * パスワード初期化:	15
	 */
	public String flagCheckStr;
	
	//画面からユーザーＩＤ
	public String userID;
	
	//契約照会の権限変数
	public String kiyaku;
	
	//子取扱店照会の権限変数
	public String toriadukai;
	
	//Web申込の権限変数
	public String webMosi;
	
	//支払照会の権限変数
	public String siharai;
	
	//申込照会の権限変数
	public String mosikomi;
	
	//ユーザー権限変数
	public String specialUserPar;
	
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		A016Form acctForm = (A016Form) form;
		A016VO a016vo = new A016VO();	
		A016Service a016Service = (A016Service)getService("A016_SERVICE", request);
		C002Service c002Service = (C002Service) getService("C002_SERVICE",request);
		A023Service a023Service = (A023Service) getService("A023_SERVICE",request);
		A002Service sedA002Service = (A002Service)getService("A002_SERVICE", request);
		
		//logServiceの宣言
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);
		
		//担当者照会のリスト
		List tanTouSyaitems = new ArrayList();
		flagCheckStr = acctForm.getFlagCheckStr();
		
		//ユーザー権限を取得
		specialUserPar = (String)request.getSession().getAttribute("isUser");
		userID = acctForm.getUserID();
		//このユーザのストアIDを取る
		if (userID != null && userID.length() > 7) {
			acctForm.setUserStoreID(userID.substring(0,6));
		}else{
			acctForm.setUserStoreID(userID);
		}
		a016vo = acctForm.getA016vO();
		if ("SEL".equals(acctForm.getMode())){
			a016vo = acctForm.getA016vO();
			a016vo.setAnkuserId(userID);
			tanTouSyaitems = a016Service.getSerachList(a016vo);
			
    		//検索条件と一致なデータがある場合
			if ((tanTouSyaitems == null) && (tanTouSyaitems.size() == 0)) {
				tanTouSyaitems = new ArrayList();
			}
		}
		
		if("UPD".equals(acctForm.getMode()) || "INS".equals(acctForm.getMode())){
			
			//担当者変更処理
			//A016Formから契約照会の権限を取得
			kiyaku = acctForm.getKiyakuHidden();
			
			//A016Formから子取扱店照会の権限を取得
			toriadukai = acctForm.getToriadukaiHidden();
			
			//A016FormからWeb申込の権限を取得
			webMosi = acctForm.getWebMosiHidden();
			
			//A016Formから支払照会の権限を取得
			siharai = acctForm.getSiharaiHidden();
			
			//A016Formから申込照会の権限を取得
			mosikomi = acctForm.getMosikomiHidden();
			
			//契約照会の権限を設置
			a016vo.setAnkCanUseShiharaisyo(kiyaku);
			
			//子取扱店照会の権限を設置
			a016vo.setAnkCanUseToriadukai(toriadukai);
			
			//Web申込の権限を設置
			a016vo.setAnkCanUseWebmousikom(webMosi);
			
			//支払照会の権限を設置
			a016vo.setAnkCanUsePaymentPlan(siharai);
			
			//申込照会の権限を設置
			a016vo.setAnkCanUseMousikomisy(mosikomi);
			
			//ユーザＩＤを設置
			a016vo.setAnkuserId(userID);
			
			a016vo.setKnjuserName(" ");
			
			if ("13".equals(flagCheckStr)){
				//DBを変更
				a016Service.update(a016vo);
				
				//ログを登録
				logService.updateLog("A016", "担当者変更詳細", "更新", request);
				
				
				//2012/09/05 孫立震追加
				//画面「アカウント情報管理」へ遷移する、「ユーザーＩＤ＋"の利用権限が変更を保存しました。"」のメッセジー出した。
				a016Service.setMessage(MessageConstant.MSG012, new String[]{a016vo.getAnkuserId()}); 
				
				
				//担当者変更画面に遷移
				return mapping.findForward("success");
				
			}else if ("11".equals(flagCheckStr)){
				//DBを登録
				//DELETE BY JIMINGLU FOR S0130007 2013/01/29 
//				A016VO a016vo1 = new A016VO();
//				a016vo1.setAnkuserId(a016vo.getAnkuserId());
//				List list = a016Service.getuserIdA016(a016vo1);
//				a016vo1 =(A016VO)list.get(0);
//				a016vo.setAnkJudgeresultNotice(a016vo1.getAnkJudgeresultNotice());
				
				a016Service.insert(a016vo);
				
				//ログを登録
				logService.updateLog("A016", "担当者追加詳細", "追加", request);
				
				//2012/08/30 孫立震追加
				//画面「アカウント情報管理」へ遷移する、「ユーザーＩＤ＋"を追加しました。"」のメッセジー出した。
				a016Service.setMessage(MessageConstant.MSG011, new String[]{a016vo.getAnkuserId()}); 
				
				
				
				//担当者追加画面に遷移
				return mapping.findForward("success");
			}
		}else if("UPDINI".equals(acctForm.getMode())){
			//パスワード初期化処理
			//ユーザＩＤを設置
			a016vo.setAnkuserId(userID);

			String SanyoAgent = (String)request.getSession().getAttribute("SanyoAgent");

			//DBを変更
			a016Service.initialPwd(a016vo);
	
			
			//ログを登録
			logService.updateLog("A016", "パスワード初期化", "パスワード初期化", request);
			
			//2012/09/05 孫立震追加
			//画面「アカウント情報管理」へ遷移する、「ユーザーＩＤ＋"のパスワードを初期化しました。"」のメッセジー出した。
			a016Service.setMessage(MessageConstant.MSG013, new String[]{a016vo.getAnkuserId()}); 
			
			//パスワード初期化画面に遷移
			return mapping.findForward("success");
		}else if("DEL".equals(acctForm.getMode())){
			//担当者削除処理
			//ユーザＩＤを設置
			a016vo.setAnkuserId(userID);
			
			//DBを変更
			a016Service.delete(a016vo);
			
			//ログを登録
			logService.updateLog("A016", "担当者削除詳細", "削除", request);
			
			//2012/09/05 孫立震追加
			//画面「アカウント情報管理」へ遷移する、「ユーザーＩＤ＋"を削除しました。"」のメッセジー出した。
			a016Service.setMessage(MessageConstant.MSG014, new String[]{a016vo.getAnkuserId()}); 
			
			//担当者削除画面に遷移
			return mapping.findForward("success");
		}
		request.setAttribute("tanTouSyaitems", tanTouSyaitems);
		request.setAttribute("userID", userID);
		request.setAttribute("flagCheckStr", flagCheckStr);
		request.setAttribute("specialUserPar", specialUserPar);
		saveToken(request); 
		
		// 更新
		if ("13".equals(flagCheckStr)) {
			return mapping.findForward("success_upd");			
		// 追加	
		} else if ("11".equals(flagCheckStr)) {
			return mapping.findForward("success_ins");
		} 
		return mapping.findForward("success_upd");
	}
}