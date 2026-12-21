package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.util.CsvExecutorFactory;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.EnvPropertyUtil;
import jp.co.gesc.base.util.Hiduke;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A002Service;
import jp.co.gesc.second.service.A008Service;
import jp.co.gesc.second.service.A009Service;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.valueobject.A008VO;
import jp.co.gesc.second.valueobject.A009VO;
import jp.co.gesc.second.web.form.A009Form;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
/**
*
* File Name: A009Action.java (支払予定実績照会(取扱店別)アクション)
*　　　　 
* Created: 2008/7/22
* Original Author: HeHaiQuan(DHC)
*
* Classification: GE Confidential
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
*	1.0		2008/7/22		HeHaiQuan		新規作成
*	2.0     2008/10/07      Will            修正
*	3.0		2010/4/8		JiangYun		リベートを外す
*	4.0		2013/6/19		SunJiayang		S0130002 本店集計
**/
public class A009Action extends BaseAction {
    /** 預金種目が「1」であることを示します。*/
    public  static final  int   YOSHU_FUTSUU = 1;
    /** 預金種目が「2」であることを示します。*/
    public  static final  int   YOSHU_TOUZA  = 2;
    /** 預金種目が未定義または不正であることを示します*/
    public  static final  int   YOSHU_UNKNOWN = -1;

    /** 預金種目名が「普通」であることを示します。*/
    public  static final  String   FUTSUU = "普通";	// 普通預金
    /** 預金種目名が「当座」であることを示します。*/
    public  static final  String   TOUZA  = "当座";	// 当座預金
    /** 預金種目名が空白であることを示します。*/
    public  static final  String   UNKNOWN  = "";		// ""

    /**
	 * テーブルフラグ変数 
	 * tableFlag = 1 	テーブル利用可能 
	 * tableFlag = 0 	テーブル利用不可能
	 */
	private int tableFlag;

	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		A009Form acctForm = (A009Form) form;
		A009Service a009Service = (A009Service) getService("A009_SERVICE",
				request);
		LogCommandService logService = (LogCommandService) getService(
				"LOGCOMMAND_SERVICE", request);
		SecondService secondService = (SecondService) getService(
				"SECOND_SERVICE", request);
		// add by sunjiayang S0130002 本店集計　2013/06/26 start
		EnvPropertyUtil env = EnvPropertyUtil.getInstance();
		if ("DWN".equals(acctForm.getMode())){
			A009VO a009vo = new A009VO();
			String storeCode = (String) request.getSession().getAttribute(
					"StoreCode");
			String dateTime = acctForm.getDateTime();
			// 支払日を取得
			String ankShihaymd = DateUtil.chgWarekiToSeireki2(dateTime.replace(
					".", ""));
			a009vo.setAnkShihacd(storeCode);
			a009vo.setAnkShihaymd(ankShihaymd);
			List items = a009Service.getCSVListA009(a009vo);
			if ((items != null) && (items.size() > 0)) {
				Iterator iterator = items.iterator();
		        while(iterator.hasNext()){
		        	a009vo = (A009VO)iterator.next();
		        	if("リース".equals(a009vo.getKnjKeSdShu())){
		        		a009vo.setNumShihagakLast(a009vo.getNumShihagak()+a009vo.getNumHShihagak());
		        	} else {
		        		a009vo.setNumShihagakLast(a009vo.getNumStrFutan());
		        	}
	        		//支払額を999,999に編集
					a009vo.setNumShihagakLast(NumberUtil.formatNumber(a009vo.getNumShihagakLast(), "###,###"));
					// 預金種目名
					int intAnkYoshu = NumberUtil.toInt(a009vo.getAnkYoshu());
					switch (intAnkYoshu)
					{
					case YOSHU_FUTSUU:
						// 預金種目が「1」である場合、預金種目名を「普通」に設定する
						a009vo.setAnkYoshuname(FUTSUU);
						break;
					case YOSHU_TOUZA:
						// 預金種目が「2」である場合、預金種目名を「普通」に設定する
						a009vo.setAnkYoshuname(TOUZA);
						break;
					case YOSHU_UNKNOWN:		// no break
					default:
						// 預金種目が未定義または不正である場合、預金種目名を「普通」に設定する
						a009vo.setAnkYoshuname(UNKNOWN);
						break;
					}
		        }
			}
			CsvExecutorFactory.createCsvWriter(0).executeSyukeyi("TORIATUKAYI", items, response);
			return mapping.findForward("");
		} else {
		// add by sunjiayang S0130002 本店集計　2013/06/26 end
			A002Service sedA002Service = (A002Service)getService("A002_SERVICE", request);
			List tableNameList = new ArrayList();
			tableNameList.add(SystemConstant.TB_GINKOMASTER);
			tableNameList.add(SystemConstant.TB_GINKOSHITENMASTER);
			tableNameList.add(SystemConstant.TB_STOREMASTER);
			tableNameList.add(SystemConstant.TB_SHIHARAI_SHIHARAISAKISHUKEI);
			tableNameList.add(SystemConstant.TB_SHIHARAI_STORESHUKEI);
	
			tableFlag = secondService.IsDBEnale(tableNameList);
			if (tableFlag == 1) {
				// 支払予定実績照会(取扱店別)VO
				A009VO a009vo = new A009VO();
				// 支払予定実績照会(取扱店別)VO01
				A009VO a009vo01 = new A009VO();
				// ストアコードを取得
				String storeCode = (String) request.getSession().getAttribute(
						"StoreCode");
				String ankHontenCd = (String) request.getSession().getAttribute(
				"ankHontenCd");
				
				String dateTime = acctForm.getDateTime();
				// 支払日を取得
				String ankShihaymd = DateUtil.chgWarekiToSeireki2(dateTime.replace(
						".", ""));
				request.getSession().setAttribute("ankShihaymdTime", ankShihaymd);
	//			System.out.println("sdfsdfsd"+ankShihaymd);
				// 支払日(int)
				Hiduke hdkShiHaymd = new Hiduke(ankShihaymd);
				// サーバ更新日付
				String ankSvKsnymd = (String)request.getSession().getAttribute("strAnkSvKsnymd");
				
				// サーバ更新日付(int)
				Hiduke hdkSvKsnymd = new Hiduke(ankSvKsnymd);
				// 支払日＜サーバ更新日付の場合"確定"を表示、それ以外については非表示
				if (hdkSvKsnymd.isAfter(hdkShiHaymd)) {
					// 1時,"確定"を表示
					request.getSession().setAttribute("kaKuTeiFlag", 1);
				} else{
					// 0時,"確定"を表示しません
					request.getSession().setAttribute("kaKuTeiFlag", 0);
				}
	
				a009vo.setAnkShihacd(storeCode);
				a009vo.setAnkShihaymd(ankShihaymd);
				//add by sunjiayang for S0130002 本店集計　start
				if("1".equals(request.getParameter("hontenFlag"))){
					a009vo.setHotenFlag(request.getParameter("hontenFlag"));
				}
				//add by sunjiayang for S0130002 本店集計　end
				// データ表示（下段）
				List items = a009Service.getShiharaiSakibetsuList(a009vo);
	
				// データ表示（中段）
				List items2 = a009Service.getShiharaiSakibetsuList2(a009vo);
				//add by will 2008/10/07 start
				//画面中段に一行を表示
				if(items2.size()>1){
					items2 = items2.subList(0, 1);
				}
				//add by will 2008/10/07 end
				
				Iterator iterator = items.iterator();
				String strNumStrFutan = "0";
				while (iterator.hasNext()) {
					a009vo = (A009VO) iterator.next();
					// 差引残高(円)を999,999に編集
					a009vo.setNumSshkZandaka(NumberUtil.formatNumber(a009vo
							.getNumSshkZandaka(), "###,###"));
					// ストア負担(円)を999,999に編集
					a009vo.setNumStrFutan(NumberUtil.formatNumber(a009vo
							.getNumStrFutan(), "###,###"));
					// EDIT BY JiangYun リベートで表示しないことになるので、外す 20100408 START
					
					// EDIT BY JiangYun リベートで表示しないことになるので、外す 20100408 END
					// お支払額(円)を999,999に編集
					a009vo.setNumShihagak(NumberUtil.formatNumber(a009vo
							.getNumShihagak(), "###,###"));
					
					// 現金を999,999に編集
					a009vo.setNumFurikomi(NumberUtil.formatNumber(a009vo
							.getNumFurikomi(), "###,###"));
					
					// 振込手数料を999,999に編集
					a009vo.setNumFuteryo(NumberUtil.formatNumber(a009vo
							.getNumFuteryo(), "###,###"));
					//add by sunjiayang for S0130002 本店集計 start
					// 支払額を999,999に編集
					a009vo.setNumHShihagak(NumberUtil.formatNumber(a009vo
							.getNumHShihagak(), "###,###"));
					//add by sunjiayang for S0130002 本店集計 end
					if (!"0".equals(a009vo.getNumStrFutan())){
						strNumStrFutan = a009vo.getNumStrFutan();
					} else {
						continue;
					}
				}
				
				//add by sunjiayang for S0130002 本店集計　Start
				acctForm.setStrNumStrFutan(strNumStrFutan);
				//add by sunjiayang for S0130002 本店集計　End
				
				Iterator iterator2 = items2.iterator();
				while (iterator2.hasNext()) {
					a009vo01 = (A009VO) iterator2.next();
					
					// ストア負担
					a009vo01.setNumStrFutan(strNumStrFutan);
					// 現金を999,999に編集
					a009vo01.setNumFurikomi(NumberUtil.formatNumber(a009vo01
							.getNumFurikomi(), "###,###"));
					// EDIT BY JiangYun 手形、支払券は画面で表示しないことになるので、外す 20100408 START  
	
					// EDIT BY JiangYun 手形、支払券は画面で表示しないことになるので、外す 20100408 END  
					// 振込手数料を999,999に編集
	
					a009vo01.setNumFuteryo(NumberUtil.formatNumber(a009vo01
							.getNumFuteryo(), "###,###"));
	
					// 合計を999,999に編集
					a009vo01.setNumTtlkin(NumberUtil.formatNumber(a009vo01
							.getNumTtlkin(), "###,###"));
					// 支払日
					String wareki = DateUtil.chgSeirekiToWareki(a009vo01
							.getAnkShihaymd());
					// 和暦変換
					a009vo01.setAnkShihaymd(wareki.replace("/", "."));
	
					// 預金種目名
					int intAnkYoshu = NumberUtil.toInt(a009vo01.getAnkYoshu());
					switch (intAnkYoshu)
					{
					case YOSHU_FUTSUU:
						// 預金種目が「1」である場合、預金種目名を「普通」に設定する
						a009vo01.setAnkYoshuname(FUTSUU);
						break;
					case YOSHU_TOUZA:
						// 預金種目が「2」である場合、預金種目名を「普通」に設定する
						a009vo01.setAnkYoshuname(TOUZA);
						break;
					case YOSHU_UNKNOWN:		// no break
					default:
						// 預金種目が未定義または不正である場合、預金種目名を「普通」に設定する
						a009vo01.setAnkYoshuname(UNKNOWN);
						break;
					}
				}
				
				acctForm.setListItems2(items2);
				request.setAttribute("acctFormBean", acctForm);
				// 検索条件と一致なデータがある場合
				if ((items != null) && (items.size() > 0)) {
	
					// 画面一覧対象の設定
					acctForm.setListItems(items);
					acctForm.setFlag("1");
	
				} else {
	
					// 結果リストをnullに設定する
					acctForm.setFlag("0");
				}
				logService.updateLog("A009", "支払予定実績照会(取扱店別)", "お取扱店", request);
				
				// 一件の場合、照会の画面で直接明細を表示
				if (items.size() == 1) {
					
					A009VO a009vo1 = (A009VO) items.get(0);
					
					request.setAttribute("isTanyi", "1");
					
					request.setAttribute("uStoreCd", a009vo1.getAnkUStoreCd());
					
					return mapping.findForward("A010");
					
				}
				
				request.setAttribute("ALERT", "");
				if("1".equals(request.getParameter("pdfOutputFailureFlag"))){
					// request.setAttribute("ALERT", "onload=\"displayWarnMsg('MSG030')\"");
					request.setAttribute("ALERT", "A009_ERROR");
				}
				
				request.setAttribute("shiharaiSakibetsuList", acctForm.getListItems2());
	// mod by sunjiayang for S0130002 本店集計　2013/06/19 start
				if("1".equals(request.getParameter("hontenFlag"))){
					A008Service a008Service = (A008Service) getService("A008_SERVICE",
							request);
					request.getSession().setAttribute("dateTime", dateTime);
					A008VO a008vo = new A008VO();
					// ストアコードを取得
					a008vo.setAnkShihacd(storeCode);
					// 検索実行
					a008vo.setHotenFlag(request.getParameter("hontenFlag"));
					a008vo.setSelectAnkShihaymd(ankShihaymd);
					List itemsNewDate = a008Service.getAnkShihaymdList(a008vo);
					// 検索条件と一致なデータがある場合
					if ((itemsNewDate != null) && (itemsNewDate.size() > 0)) {
	
						// 画面一覧対象を作成
						itemsNewDate = A008Action.HontenKoukeyi(itemsNewDate);
						Iterator iteratorNew = itemsNewDate.iterator();
						while (iteratorNew.hasNext()) {
							a008vo = (A008VO) iteratorNew.next();
							// 支払日を取得
							Hiduke newHdkShiHaymd = new Hiduke(ankShihaymd);
	
							// サーバ更新日付を取得
							String newAnkSvKsnymd = a008vo.getAnkSvKsnymd();
							Hiduke newHdkSvKsnymd= new Hiduke(newAnkSvKsnymd);
	
							request.getSession().setAttribute("strAnkSvKsnymd", ankSvKsnymd);
							// 支払日＜サーバ更新日付の場合"確定"を表示、それ以外については非表示
							if (newHdkSvKsnymd.isAfter(newHdkShiHaymd)) {
								// 1時,"確定"を表示
								a008vo.setFlag("1");
							}
							// 支払日
							String warekiNew = DateUtil.chgSeirekiToWareki(a008vo
									.getAnkShihaymd());
							
							// 和暦変換
							a008vo.setAnkShihaymd(warekiNew.replace("/", "."));
							// 現金を999,999に編集
							a008vo.setNumFurikomi(NumberUtil.formatNumber(a008vo
									.getNumFurikomi(), "###,###"));
							//手 形を999,999に編集
	
							// 合計金額を999,999に編集
							a008vo.setNumTtlkin(NumberUtil.formatNumber(a008vo
									.getNumTtlkin(), "###,###"));
							// 振込手数料を999,999に編集
							a008vo.setNumFuteryo(NumberUtil.formatNumber(a008vo
									.getNumFuteryo(), "###,###"));
							// 他店等への支払を999,999に編集
							a008vo.setNumHShihagak(NumberUtil.formatNumber(a008vo
									.getNumHShihagak(), "###,###"));
						}
						
						acctForm.setHontenDatalistItems(itemsNewDate);
					}
					return mapping.findForward("honten");
				} else {
					return mapping.findForward("success");	
				}
	// mod by sunjiayang for S0130002 本店集計　2013/06/19 end
			}
			// テーブル利用不可能能の場合
			else {
				return mapping.findForward("dbUnable");
			}
	
		}
	}
}
