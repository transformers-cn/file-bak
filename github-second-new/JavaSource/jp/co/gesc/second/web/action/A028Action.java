//Classification: GE Confidential
package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A027Service;
import jp.co.gesc.second.service.A028Service;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.valueobject.A026VO01;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.A027VO03;
import jp.co.gesc.second.valueobject.A028VO01;
import jp.co.gesc.second.valueobject.A028VO02;
import jp.co.gesc.second.web.form.A026Form;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
*
* File Name: A028Action.java (ＷＥＢ申込(物件情報・条件入力)アクション)
*　　　　 
* Created: 2008/7/18
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:41:48 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/18		TengXiaoJun		新規作成
*	2.0		2009/9/21		CHENXF		電話申込（物件情報・条件入力）
*	3.0		2010/04/27		HUDONG		ITO対応（WEB申込－物件情報入力）
*	4.0		2012/06/22		HUDONG		TDB引用
*	5.0		2014/04/02		SunJiaYang  GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します
**/
public class A028Action extends BaseAction {
	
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
		
		/*A028Serviceを得ます*/
		A027Service a027Service = (A027Service)getService("A027_SERVICE", request);
		
		//ページを初期化します
		request.setAttribute("ALERT", "onload='allEnabled();'");
		
		//logServiceの宣言
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);
		
		String strAnkUkehou = actForm.getA026vo01().getAnkUkehou();	//電話申込 対応 ADD　chenxf 2009/09/21

		//画面制御フラグ、2：住所検索の子画面表示
		String refresh_1 = "1";
		String refresh_2 = "2";
		
		//メニューからのリンク
		if ("INI".equals(actForm.getMode())) {
			logger.debug(className + " going into " + actForm.getMode());
			
			//reset data
			if (request.getSession().getAttribute("A028Data") != null) {
				a027vo01 = a028Service.resetData(a027vo01, (A028VO02)request.getSession().getAttribute("A028Data"));
			}
			
			a027vo01 = a027Service.trimCompanyData(a027vo01);
			
			//処理を初期化します			
			a027vo01 = a028Service.init(a027vo01,strAnkUkehou,a026vo01); 	//電話申込対応 　 引数追加　chenxf 2009/09/21
			
			// ADD BY SUNJIAYANG 2014/03/26 FOR GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します START
			//物件情報の初期化
			List bukkenList = a027vo01.getBukkenList();
			if(bukkenList!=null && bukkenList.size()>0){
				
			} else {
				//物件情報をセットする
				A027VO03 bukken = new A027VO03();
				
				//設置先区分
				bukken.setSechiKbn(SystemConstant.STRMSG_SECHIJUSHO_SAME);
				//設置先区分名称
				bukken.setSechiKbnNm(SystemConstant.STRMSG_SECHIJUSHO_NM_SAME);
				//商品区分
				bukken.setHinKbn(SystemConstant.STRMSG_HINKBN);
				//商品区分名称
				bukken.setHinKbnNm(SystemConstant.STRMSG_HINKBNNM);
				
				bukkenList.add(bukken);
				
				a027vo01.setBukkenList(bukkenList);
			}
			// ADD BY SUNJIAYANG 2014/03/26 FOR GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します END
			
			actForm.setA027vo01(a027vo01);					
			
			forward = mapping.findForward("ini");
			logger.debug(className + " going out " + actForm.getMode());
		} else if ("NEX".equals(actForm.getMode())) {
			logger.debug(className + " going into " + actForm.getMode());
			
			//SecondVO secondvo = new SecondVO();	//FindBug 対応　chenxf 2009/09/15
			SecondService secondService = (SecondService)getService("SECOND_SERVICE", request);
			
			/**テーブルフラグ変数
			 * tableFlag = 1	テーブル利用可能
			 * tableFlag = 0	テーブル利用不可能
			 */
			int tableFlag;							
			
			//テーブル名前のリスト
			List tableNameList = new ArrayList();
			tableNameList.add(SystemConstant.TB_WEBMAOWUSHIKOMITAIYAOU);
			
			tableFlag = secondService.IsDBEnale(tableNameList);
			
			//テーブル利用不可能能の場合
			if (tableFlag == 0){
				return mapping.findForward("dbUnable");
			}
			// MOD BY HUDONG FOR 電話申込（物件情報入力） START 2009/09/28
			a027vo01 = a028Service.initAfter(a027vo01,strAnkUkehou,a026vo01);
			// MOD BY HUDONG FOR 電話申込（物件情報入力） END 2009/09/28
			// Add by SunJiaYang for 商品区分は「過去6か月の契約物件から選択」へ「過去6か月の契約物件から選択・その他」変更します 2014/06/01 Start
			if(a027vo01.getHinKbn().size()>0){
				List hinKbnList = a027vo01.getHinKbn();
				for(int i=0;i<hinKbnList.size();i++){
					A028VO01 a028vo01 = (A028VO01)hinKbnList.get(i);
					if (a028vo01 != null) {
						if (a028vo01.getKnjCodeName() !=null && "過去6か月の契約物件から選択".equals(a028vo01.getKnjCodeName())){
							a028vo01.setKnjCodeName("過去6か月の契約物件から選択・その他");
						} 
					}
				}
			}
			// Add by SunJiaYang for 商品区分は「過去6か月の契約物件から選択」へ「過去6か月の契約物件から選択・その他」変更します 2014/06/01 end
			actForm.setA027vo01(a027vo01);
			
			String errFlag = a027vo01.getErrFlag();	
			
			if ("1".equals(errFlag)) {
				forward =  mapping.findForward("success");			
			} else {				
				//bakup data
				request.getSession().setAttribute("A028Data", a028Service.bakUpData(a027vo01));
				forward =  mapping.findForward("success1");				
			}	
			logger.debug(className + " going out " + actForm.getMode());
			logService.updateLog("A028", "WEB申込(物件・条件入力)", "次へ", request);
		} else if ("BAK".equals(actForm.getMode())) {
			logger.debug(className + " going into " + actForm.getMode());
			
			forward =  mapping.findForward("success2");	
			logger.debug(className + " going out " + actForm.getMode());
			logService.updateLog("A028", "WEB申込(物件・条件入力)", "戻る", request);
			//ADD BY HUDONG 20120703 FOR TDB引用 START
			//企業情報入力画面を再表示するフラグ、"6"は画面の状態を保持する。
			request.setAttribute("refresh", "6");
			//ADD BY HUDONG 20120703 FOR TDB引用 END
		
		// ADD BY HUDONG 20100427 FOR ITO START
		} else if ("SEL".equals(actForm.getMode())) {
			logger.debug(className + " going into " + actForm.getMode());
			
			SecondService secondService = (SecondService)getService("SECOND_SERVICE", request);
			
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
			if (tableFlag == 1) {
				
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
				
				// 物件情報入力画面で住所検索を呼び出す
				a027vo01.setSelJuShoFlg("A028");
				// Mod by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 Start
				a027vo01.setSechizipNo1(actForm.getPostCd1());
				a027vo01.setSechizipNo2(actForm.getPostCd2());
				a027vo01 = a027Service.getAddrList(a027vo01);
				// 住所選択は必要となる
				if ("1".equals(a027vo01.getIsPopWIn())) {
					request.setAttribute("refresh", refresh_2);
				} else {
					request.setAttribute("refresh", refresh_1);
					a027vo01.operateAddr();
					request.setAttribute("addsechizipNo1", a027vo01.getSechizipNo1());
					request.setAttribute("addsechizipNo2", a027vo01.getSechizipNo2());
					request.setAttribute("addrValue1", a027vo01.getKnjAddr1());
					request.setAttribute("addrValue2", a027vo01.getKnjAddr2());
					request.setAttribute("addrValue4", a027vo01.getAnkAddr1());
					request.setAttribute("addrValue5", a027vo01.getAnkAddr2());
					request.setAttribute("shikucd", a027vo01.getAnkShikucd());
				}		

				a027vo01.setSelJuShoFlg("");
			} else {
				return mapping.findForward("dbUnable");
			}
			
			//処理を初期化します			
			a027vo01 = a028Service.init(a027vo01,strAnkUkehou,a026vo01);
			// Mod by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 End
			
			actForm.setA027vo01(a027vo01);
			
			// 住所情報は見つけられない
			//if ("1".equals(a027vo01.getIsAlertNoFind())) {
				//request.setAttribute("ALERT", "onload='allEnabled();alertNoFind();'");
			//}
			//else
			//{
				//request.setAttribute("ALERT", "onload='allEnabled();'");
			//}
			
			forward =  mapping.findForward("success");
			logger.debug(className + " going out " + actForm.getMode());
			logService.updateLog("A028", "WEB申込(物件・条件入力)", "住所検索", request);
		}
		// ADD BY HUDONG 20100427 FOR ITO END		
		 		
		return forward;
	}
}