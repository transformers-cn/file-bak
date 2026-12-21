//Classification: GE Confidential
package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.service.SystemInfoService;
import jp.co.gesc.base.valueobject.CTSVO;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A02702Service;
import jp.co.gesc.second.service.A027Service;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.web.form.A026Form;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
*
* File Name: A027Action.java (ＷＥＢ申込(企業情報入力)アクション)
*　　　　 
* Created: 2008/7/11
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:39:54 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/11		TengXiaoJun		新規作成
*	2.0		2010/04/08		HUDONG			ITO対応（WEB申込－企業情報入力）
*	3.0		2010/05/25		HUDONG			ITO対応（WEB申込－20100525変更）
*	4.0		2010/06/15		HUDONG			ITO対応（WEBサービス－実装UNT002）
*	5.0		2010/07/07		HUDONG			ITO対応（WEBサービス異常処理(UNT002)）
*	6.0		2012/06/22		HUDONG			TDB引用
*	7.0		2012/08/15		Jiangmq			GEA_SECOND改善
*	8.0		2013/11/21		SUNJIAYANG		S0130039 TDB引用時名称にスペースがある場合の不具合対応
*	8.1		2016/12/23		DONGZHENGANG	SECOND_法人情報検索機能追加
**/
public class A027Action extends BaseAction {
	
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		String className = getClass().getName();
		
		/*タイプの転換を強制します*/
		A026Form actForm = (A026Form)form;
		
		/*実体beanを得ます*/ 
		A027VO01 a027vo01 = actForm.getA027vo01();	
		
		/*A028Serviceを得ます*/
		A027Service a027Service = (A027Service)getService("A027_SERVICE", request);

		//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
		/*A02702Serviceを得ます*/
		A02702Service a02702Service = (A02702Service) getService(
				"A02702_SERVICE", request);
		//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END

		/*定義ActionForward*/
		ActionForward forward = new ActionForward();				
		
		//logServiceの宣言
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);			
		
		//画面制御フラグ、0：既契約引用について、検索結果が存在しない。
		String refresh_0 = "0";
		
		//画面制御フラグ、1：既契約引用について、検索結果が存在する。
		String refresh_1 = "1";
		
		//画面制御フラグ、2：画面そのままを表示する。
		String refresh_2 = "2";
		
		//画面制御フラグ、3：検索結果一覧画面から、「引用」ボタンを押して、「企業情報入力」画面を再表示し、引用された値を表示する。
		String refresh_3 = "3";
		
		//画面制御フラグ、4：TDBから、検索結果が存在しない、警告メッセージを表示する。
		String refresh_4 = "4";
		
		//画面制御フラグ、5：既契約引用をチェックした、エラーがある場合。
		String refresh_5 = "5";
		
		//画面制御フラグ、6：TDBから、検索結果が存在する、引用した後で、企業コードが入力不可になる。
		String refresh_6 = "6";
		
		String refresh_7 = "7";
		
		// 20170424 Add By ShanYi for AMLプロセス 法人格と前後表記区分がブランクの対応 Start
		// 入力方法=opera法人検索  & 法人格=0　⇒　法人格前後区分=ブランク
		if("6".equals(a027vo01.getAnkwebmouniu()) && "0".equals(a027vo01.getHiKoKbn())){
			a027vo01.setHoKoZgKbn("");
		}
		// 20170424 Add By ShanYi for AMLプロセス 法人格と前後表記区分がブランクの対応 End
		
		//メニューからのリンク
		if ("INI".equals(actForm.getMode())) {
			logger.debug(className + " going into " + actForm.getMode());
			
			actForm.setA027vo01(a027vo01);
			
			//法人呼称
			actForm.setHiKoKbnCollectionSelect(a027Service.convertSelectCollection(((SystemInfoService)getService("SYS_INFO_SERVICE", request)).getALLElements(SystemConstant.LIST_HIKOKBN)));			
			//設立年月
			actForm.setSetSuYmdCollectionSelect(convertSetSuYmdCollectionSelect(((SystemInfoService)getService("SYS_INFO_SERVICE", request)).getALLElements(SystemConstant.LIST_SETSUYMD)));
			
			if ("1".equals(actForm.getSinkiFlg())) {
				forward = mapping.findForward("sinkiMosikomi");
			} else {
				forward = mapping.findForward("ini");
			}
			
			
			logger.debug(className + " going out " + actForm.getMode());
		} else if ("SEL".equals(actForm.getMode())) {	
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
			tableNameList.add(SystemConstant.TB_YUBINNOMASTER);
			
			tableFlag = secondService.IsDBEnale(tableNameList);	
			
			//テーブル利用可能の場合
			if (tableFlag == 1){			
				a027vo01 = a027Service.getAddrList(a027vo01);
				// 住所選択は必要となる
				if ("1".equals(a027vo01.getIsPopWIn())) {
					request.setAttribute("refresh", refresh_2);
				}				
			} //テーブル利用不可能能の場合
			else if (tableFlag == 0){
				return mapping.findForward("dbUnable");
			}
			
			actForm.setA027vo01(a027vo01);
			
			forward =  mapping.findForward("success");	
			logger.debug(className + " going out " + actForm.getMode());
			logService.updateLog("A027", "WEB申込(企業情報入力)", "住所検索", request);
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
			
			//法人呼称
			actForm.setHiKoKbnCollectionSelect(a027Service.convertSelectCollection(((SystemInfoService)getService("SYS_INFO_SERVICE", request)).getALLElements(SystemConstant.LIST_HIKOKBN)));			
			//設立年月
			actForm.setSetSuYmdCollectionSelect(convertSetSuYmdCollectionSelect(((SystemInfoService)getService("SYS_INFO_SERVICE", request)).getALLElements(SystemConstant.LIST_SETSUYMD)));			
			//受付方法 セット　法人呼称チェック用
			a027vo01.setAnkUkehou(actForm.getA026vo01().getAnkUkehou());
			//ADD BY HUDONG 20120622 FOR TDB引用 START
			if ("2".equals(a027vo01.getAnkwebmouniu())) {
				//帝国データバンク引用の場合、呼称（前・後）は呼称（前・後）Hiddenから取得して、チェックする。
				a027vo01.setHoKoZgKbn(a027vo01.getHoKoZgKbnHidden());
				//帝国データバンク引用の場合、企業コードは企業コードHiddenから取得して、チェックする。
				a027vo01.setTdbcd(a027vo01.getTdbcdHidden());
			}
			//ADD BY HUDONG 20120622 FOR TDB引用 END
			a027vo01 = a027Service.initAfter(a027vo01);
			
			String errFlag  = a027vo01.getErrFlag();
								
			actForm.setA027vo01(a027vo01);
			
			//ADD BY HUDONG 20120622 FOR TDB引用 START
			//画面の状態を保持する。
			//request.setAttribute("refresh", refresh_2);
			//ADD BY HUDONG 20120622 FOR TDB引用 END
			if ("1".equals(errFlag)) {
				request.setAttribute("ALERT", "onload='screenEnabled();'");
				if (request.getSession().getAttribute("TDBINYOU_SESSION") != null) {
					//"1"は、引用した後でデータが存在する場合、セッションに、を設定する。
					request.getSession().removeAttribute("TDBINYOU_SESSION");
				}
				forward =  mapping.findForward("success");	
			} else {
				forward =  mapping.findForward("success1");	
			}	
			logger.debug(className + " going out " + actForm.getMode());
			logService.updateLog("A027", "WEB申込(企業情報入力)", "次へ", request);
		} else if ("CPY".equals(actForm.getMode())) {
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
			// MOD BY HUDONG 20100615 FOR WEBサービス－実装UNT002 START
			//WEBService－「取引先情報照会」を呼び出し、既契約の取引先情報を取得する
			a027vo01 = a027Service.getDataFromWebService(a027vo01);
			// MOD BY HUDONG 20100615 FOR WEBサービス－実装UNT002 END			
			
			if ("1".equals(actForm.getSinkiFlg())) {
				actForm.getA027vo01().setStateSelect("2");
				actForm.getA027vo01().setAnkwebmouniu("3");
			}
			
			if ("0".equals(a027vo01.getErrFlag()) || "9".equals(a027vo01.getErrFlag())) {
				a027vo01.setKeiNam(a027vo01.getKeiNam().replaceAll("[\\s]+", " "));
				a027vo01.setKeiJuSho1(a027vo01.getKeiJuSho1().replaceAll("[\\s]+", " "));
				a027vo01.setKeiJuSho2(a027vo01.getKeiJuSho2().replaceAll("[\\s]+", " "));
				a027vo01.setKeiNam_N(a027vo01.getKeiNam_N().replaceAll("[\\u3000]+", "　"));
				a027vo01.setKeiJuSho_N1(a027vo01.getKeiJuSho_N1().replaceAll("[\\u3000]+", "　"));
				a027vo01.setKeiJuSho_N2(a027vo01.getKeiJuSho_N2().replaceAll("[\\u3000]+", "　"));
				actForm.setA027vo01(a027vo01);
				
				// 取引先情報は正常に取得できた
				if ("0".equals(a027vo01.getErrFlag())) {
					request.setAttribute("refresh", refresh_3);
					
				// 取引先情報は存在していない	
				} else {
					request.setAttribute("refresh", refresh_7);
				}
										
				forward =  mapping.findForward("success");
			} else {
				
				forward =  mapping.findForward("dbUnable");//dbUnable2");
			}
			//ADD BY HUDONG 20120703 FOR TDB引用 START
			//画面の状態を保持する。"3"は、「既契約引用」表示用フラグ。
			
			//ADD BY HUDONG 20120703 FOR TDB引用 END
			logger.debug(className + " going out " + actForm.getMode());
		} else if ("SEARCH".equals(actForm.getMode())) {
			//法人名（カナ）をチェックする。
			//boolean result1 = a027Service.checkKiKeiyakuHojin(a027vo01);
			//電話番号をチェックする。
			boolean result2 = a027Service.checkKiKeiyakuDenwaBangou(a027vo01);
			if (!result2) {
				//エラーがある
				request.setAttribute("refresh", refresh_5);
				forward =  mapping.findForward("success");	
			} else {
				//エラーがない。
				request.setAttribute("search_hojin", a027vo01.getHojinHidden());
				request.setAttribute("search_denwa", a027vo01.getDenwa1() + a027vo01.getDenwa2() + a027vo01.getDenwa3());
				forward = mapping.findForward("success2");
			}	
		} else if ("BACK".equals(actForm.getMode())) {
			logger.debug(className + " going into " + actForm.getMode());
			
			if ("2".equals(actForm.getA027vo01().getAnkwebmouniu())) {
				actForm.getA027vo01().setHiKoKbn(actForm.getA027vo01().getHiKoKbnHidden());
			}		
			
			if (request.getAttribute("searchDataResult") != null
				&& Integer.parseInt((String)request.getAttribute("searchDataResult")) == 1) {
				//検索結果が存在する。
				request.setAttribute("refresh", refresh_1);
			} else {
				//検索結果が存在しない。
				request.setAttribute("refresh", refresh_0);
			}
			
			if ("6".equals(actForm.getA026vo01().getAnkUkehou())) {
				forward =  mapping.findForward("back1");
			} else {
				forward =  mapping.findForward("back2");
			}

			logger.debug(className + " going out " + actForm.getMode());
		} else if ("TDBINYOU".equals(actForm.getMode())) {
			try {
				a027vo01 = a027Service.getDataFromESBTDBService(a027vo01);

				
				//異常がない
				if (!"1".equals(a027vo01.getErrFlag())) {
					a027vo01.setHiKoKbn(a027vo01.getHiKoKbnHidden());
					a027vo01.setHoKoZgKbnHidden(a027vo01.getHoKoZgKbn());
					a027vo01.setTdbcdHidden(a027vo01.getTdbcd());
					a027vo01.setKeiNam(a027vo01.getKeiNam().replaceAll("[\\s]+", " "));
					//Mod by sunjiayang for S0130039 TDB引用時名称にスペースがある場合の不具合対応  2013/11/21
					a027vo01.setKeiNam_N(a027vo01.getKeiNam_N().replaceAll("[\\u3000]+", "　"));
					actForm.setA027vo01(a027vo01);
					if (a027vo01.isTdbAvailable()) {
						//TDB検索結果が存在する。
						//画面の状態を保持する。
						request.setAttribute("refresh", refresh_6);
						//"1"は、引用した後でデータが存在する場合、セッションに、を設定する。
						request.getSession().setAttribute("TDBINYOU_SESSION", "1");
						//alertTDBmsgを設定
						if ("0".equals(a027vo01.getHiKoKbn())) {
							a027vo01.setAlertTDBmsg("2");
						} else {
							a027vo01.setAlertTDBmsg("0");
						}
					} else {
						//表示項目をブランクする。
						a027vo01.setHiKoKbn("");
						a027vo01.setHiKoKbnHidden("0");
						a027vo01.setHoKoZgKbn("");
						a027vo01.setHoKoZgKbnHidden("");
						a027vo01.setKeiNam_N("");
						a027vo01.setKeiNam("");
						a027vo01.setZipNo("");
						a027vo01.setAnkKeiTelNoForTDB("");
						a027vo01.setKeiTelNo("");
						a027vo01.setKeiTelNo1("");
						a027vo01.setKeiTelNo2("");
						a027vo01.setKeiTelNo3("");
						a027vo01.setKeiJuSho_N1("");
						a027vo01.setKeiJuSho_N2("");
						a027vo01.setKeiJuSho_N("");
						a027vo01.setAlertTDBmsg("1");
						actForm.setA027vo01(a027vo01);
						//画面の状態を保持する。"4"はTDB検索結果が存在しない。
						request.setAttribute("refresh", refresh_4);
						//セッションに、引用の判断フラグを削除する。
						request.getSession().removeAttribute("TDBINYOU_SESSION");
					}
					forward =  mapping.findForward("success");
				} else {
					//異常がある。
					forward =  mapping.findForward("dbUnable");
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 START
		HttpSession session = request.getSession();
		//都道府県を取得する。
		List listKnjtkk = (List) session.getAttribute("a027Knjtkk");
		if (listKnjtkk != null) {
			a027vo01.setKnjtkk(listKnjtkk);
		}
		// 処理を初期化します
		a027vo01 = a02702Service.init(a027vo01);
		request.getSession().setAttribute("a027Knjtkk", a027vo01.getKnjtkk());
		
		actForm.setA027vo01(a027vo01);
		//ADD BY DONGZHENGANG FOR AMLプロセス 20161223 END
		
		return forward;
	}
	
	private CTSVO[] convertSetSuYmdCollectionSelect(CTSVO[] setSuYmdlist) {
		
		if (setSuYmdlist!=null && setSuYmdlist.length>4) {
			
			CTSVO setSuYmdSYOUWA = setSuYmdlist[2];
			
			setSuYmdlist[2] = setSuYmdlist[3];
			setSuYmdlist[3] = setSuYmdlist[4];
			setSuYmdlist[4] = setSuYmdSYOUWA;
		}
		
		return setSuYmdlist;
	}
}