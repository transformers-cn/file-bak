//Classification: GE Confidential
package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A028Service;
import jp.co.gesc.second.service.A029Service;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.valueobject.A026VO01;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.A027VO03;
import jp.co.gesc.second.valueobject.A029VO01;
import jp.co.gesc.second.web.form.A026Form;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
*
* File Name: A029Action.java (ＷＥＢ申込(申込内容確認)アクション)
*　　　　 
* Created: 2008/7/25
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:43:26 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/25		TengXiaoJun		新規作成
*	2.0		2009/9/23		CHENXF		電話申込（申込内容確認）
*	2.1		2009/9/24		WANGZHEN		電話申込（申込内容確認）
*	3.0		2010/06/18		HUDONG			ITO対応（WEBサービス－実装UNT003）
*	4.0		2010/11/11		HUDONG			ITO対応（WEB申込ログ出力変更対応（UN1M005））
*   5.0		2013/03/01		WANGSHUAI		SECONDのQUEING化
*   6.0		2013/03/14		WANGSHUAI		SECONDのQUEING化
*   7.0     2013/11/16      LIQIANG         審査結果一覧（既存申込改修)
*   7.0     2014/04/07      SUNJIAYANG      GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します
**/
public class A029Action extends BaseAction {
	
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
		/*A028Serviceを得ます*/
		A028Service a028Service = (A028Service)getService("A028_SERVICE", request);
		/*A029Serviceを得ます*/
		A029Service a029Service = (A029Service)getService("A029_SERVICE", request);
		
		//ページを初期化します		
		request.setAttribute("ALERT", "");
		
		//logServiceの宣言
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);
		
		String strAnkUkehou = actForm.getA026vo01().getAnkUkehou();//電話申込 対応
		
		//メニューからのリンク
		if ("INI".equals(actForm.getMode())) {
			logger.debug(className + " going into " + actForm.getMode());
			
			// Add by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 Start			
			List bukkenList= actForm.getA027vo01().getBukkenList();
			//画面で削除された物件をクリアする
			for (int i = bukkenList.size() - 1; i >= 0; i--) {
				A027VO03 bukken = (A027VO03)bukkenList.get(i);
				if (bukken.getHinCd() == null) {
					bukkenList.remove(i);
				}
			
			}
			// Add by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 End
			
			a028Service.trimApartmentData(a027vo01);
			
			//処理を初期化します			
			a027vo01 = a029Service.init(a027vo01,strAnkUkehou);
			actForm.setA027vo01(a027vo01);
			
			forward = mapping.findForward("ini");
			logger.debug(className + " going out " + actForm.getMode());
		} else if ("UPD".equals(actForm.getMode())) {
			logger.debug(className + " going into " + actForm.getMode());
		
			//SecondVO secondvo = new SecondVO();	//FindBug 対応　chenxf 2009/09/15
			SecondService secondService = (SecondService)getService("SECOND_SERVICE", request);
			
			//ADD BY WANGZHEN FOR 電話申込対応 START 2009/9/24-->
			String ret = a029Service.checkInput(a026vo01);
			if (!"0".equals(ret)) {
				return mapping.findForward("success");
			}
			a027vo01.setAnkAutoFaxFlg(actForm.getAnkFaxRenkbnflgHidden());
			// ADD BY WANGZHEN FOR 電話申込対応 END 2009/9/24-->
			/**テーブルフラグ変数
			 * tableFlag = 1	テーブル利用可能
			 * tableFlag = 0	テーブル利用不可能
			 */
			int tableFlag;							
			
			//テーブル名前のリスト
			List tableNameList = new ArrayList();
			tableNameList.add(SystemConstant.TB_WEBMAOWUSHIKOMITAIYAOU);
			//テーブル（un1m009）利用可能性チェック（利用不可能場合、サービスご利用可能時間帯　平日・土　8：00 ～ 24：00）
			tableFlag = secondService.IsDBEnale(tableNameList);
			
			//テーブル利用不可能能の場合
			if (tableFlag == 0){
				return mapping.findForward("dbUnable");
			}
			// ADD BY WANGSHUAI 20130308 FOR UN1M009テーブル新規 START
			// UN1M009テーブル新規
			actForm.setA027vo01(a027vo01);

			// ADD BY LIQIANG 20131116 FOR 審査結果一覧（既存申込改修) START
			// ログインフラグ変数を取得する
			String SanyoAgent = (String)request.getSession().getAttribute("SanyoAgent");
			// 社外の場合
			if("0".equals(SanyoAgent)){
			    // ログインユーザID
				String userID = (String) request.getSession().getAttribute("userId");
				// 作成者IDを設定する
				a027vo01.setAnkCreatorCd(userID);
			}
			// 社内の場合
			if("1".equals(SanyoAgent)){
			    // ログインユーザID
				String ssoId= (String)request.getSession().getAttribute("CanUseWebSsoId");
				// 作成者IDを設定する
				a027vo01.setAnkCreatorCd(ssoId);
			}
			//  ADD BY LIQIANG 20131116 FOR 審査結果一覧（既存申込改修) END
			// Oracle登録
			A029VO01 a029vo01 = a029Service.insertRegistinfoA029(a027vo01, a026vo01);
			a026vo01.setWebRequest(true);

			actForm.setA027vo01(a027vo01);
			// ADD BY WANGSHUAI 20130308 FOR UN1M009テーブル新規 END
			// MOD BY HUDONG 20100618 FOR WEBサービス－実装UNT003 START
			//WEBService－「申込情報送信」を呼び出し、申込登録処理を行う
			a027vo01.setSsoID((String)request.getSession().getAttribute("CanUseWebSsoId"));
			//ADD BY WANGSHUAI 2013/03/14 FOR SECONDのQUEING化 START
			a027vo01 = a029Service.getDataFromWebService(a027vo01, a026vo01, a029vo01);
			//ADD BY WANGSHUAI 2013/03/14 FOR SECONDのQUEING化 END
			// MOD BY HUDONG 20100618 FOR WEBサービス－実装UNT003 END
			
			// MOD BY HUDONG 20101111 FOR ITO対応（WEB申込ログ出力変更対応（UN1M005）） START
			// MOD BY WANGSHUAI 20130308 FOR UN1M009の採番のNUMSEQはセッションに格納する START
			// UN1M005へログ出力のために、UN1M009の採番のNUMSEQはセッションに格納する。
			request.getSession().setAttribute(SystemConstant.NUMSEQ, String.valueOf(a029vo01.getNumSeq()));
			// MOD BY WANGSHUAI 20130308 FOR UN1M009の採番のNUMSEQはセッションに格納する END
			// MOD BY HUDONG 20101111 FOR ITO対応（WEB申込ログ出力変更対応（UN1M005）） END
			
			// MOD BY CHENXF FOR 電話申込（申込内容確認） START 2009/09/23
			String errFlag = a027vo01.getErrFlag();
				if ("0".equals(errFlag)) {
				if (SystemConstant.ANKUKEHOU_WEB.equals(a026vo01.getAnkUkehou())) {
					// DEL BY WANGSHUAI 20130308 FOR Web申込 受付のご連絡を送付 START
					// メールを送信する。
//					if ("1".equals(a029Service.sendMail(a026vo01, a027vo01))) {
						request.getSession().removeAttribute("A028Data");
						forward = mapping.findForward("success3");
//					} else {
//						//remove backup data
//						request.getSession().removeAttribute("A028Data");
//						forward = mapping.findForward("success1");		
//					}
					// DEL BY WANGSHUAI 20130308 FOR Web申込 受付のご連絡を送付 END
				} else {
					request.getSession().removeAttribute("A028Data");
					forward = mapping.findForward("success1");		
				}
				// MOD BY CHENXF FOR 電話申込（申込内容確認） END 2009/09/23
			} else {
				//MOD BY HUDONG 20100618 FOR WEBサービス－実装UNT003 START
				forward = mapping.findForward("dbUnable");//dbUnable2");
				//MOD BY HUDONG 20100618 FOR WEBサービス－実装UNT003 END
			}			
			
			logger.debug(className + " going out " + actForm.getMode());
			logService.updateLog("A029", "WEB申込(申込内容確認)", "次へ", request);
		} else if ("BAK".equals(actForm.getMode())) {
			logger.debug(className + " going into " + actForm.getMode());
			
			forward =  mapping.findForward("success2");	
			logger.debug(className + " going out " + actForm.getMode());
			logService.updateLog("A029", "WEB申込(申込内容確認)", "戻る", request);
		}
		saveToken(request);	
		return forward;
	}
}