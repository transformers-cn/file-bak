//Classification: GE Confidential
package jp.co.gesc.second.web.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A030Service;
import jp.co.gesc.second.valueobject.A026VO01;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.web.form.A026Form;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
*
* File Name: A030Action.java (ＷＥＢ申込の完了アクション)
*　　　　 
* Created: 2008/7/28
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:47:07 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/28		TengXiaoJun		新規作成
*	2.0		2009/9/24		CHENXF		電話申込（申込完了）
**/
public class A030Action extends BaseAction {
	
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		String className = getClass().getName();
		
		/*タイプの転換を強制します*/
		A026Form actForm = (A026Form)form;
		
		/*実体beanを得ます*/
		A027VO01 a027vo01 = actForm.getA027vo01();
		A026VO01 a026vo01 = actForm.getA026vo01();
		
		/*定義ActionForward*/
		ActionForward forward = new ActionForward();
		
		/*A030Serviceを得ます*/
		A030Service a030Service = (A030Service)getService("A030_SERVICE", request);
		
		//logServiceの宣言
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);

		//メニューからのリンク
		if ("INI".equals(actForm.getMode())) {
			logger.debug(className + " going into " + actForm.getMode());
			
			//処理を初期化します			
			a027vo01 = a030Service.init(a026vo01, a027vo01);
			actForm.setA027vo01(a027vo01);
			
			String alert = "onKeyDown=\"warningToBack()\"";
			
			request.setAttribute("ALERT",alert);
			
			forward = mapping.findForward("ini");
			
			logger.debug(className + " going out " + actForm.getMode());
		} else if ("NEX".equals(actForm.getMode())) {
			logger.debug(className + " going into " + actForm.getMode());

			// セッションBeanの新規作成
			actForm.setA027vo01(new A027VO01());
			// MOD BY CHENXF FOR 電話申込（申込完了） START 2009/9/24
			if (SystemConstant.ANKUKEHOU_WEB.equals(a026vo01.getAnkUkehou())) {
				// MOD BY HUDONG 2012/04/23 BGEIN
				//// 入力されたお取扱店担当者の名前をセッションに格納する
				//request.getSession().setAttribute("TELstoreUserName", actForm.getA026vo01().getStoreUserName());
				// MOD BY HUDONG 2012/04/23 BGEIN
				//ＷＥＢ・電話申込(企業情報入力)画面に遷移
				forward = mapping.findForward("success1");
			}
			else {
				// DEL BY HUDONG 2012/04/23 BGEIN
				//// 入力されたお取扱店担当者の名前をセッションに格納する
				//request.getSession().setAttribute("TELstoreUserName", actForm.getA026vo01().getStoreUserName());
				// DEL BY HUDONG 2012/04/23 BGEIN
				//ＷＥＢ・電話申込(担当者情報確認)画面に遷移
				forward = mapping.findForward("success2");
				
			}
			// MOD BY CHENXF FOR 電話申込（申込完了） END 2009/9/24
			logger.debug(className + " going out " + actForm.getMode());
			logService.updateLog("A030", "WEB申込(申込完了)", "次のお申込", request);
		} 									
		 		
		return forward;
	}
}