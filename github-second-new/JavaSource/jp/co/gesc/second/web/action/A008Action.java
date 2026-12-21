package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.base.util.EnvPropertyUtil;
import jp.co.gesc.second.service.A008Service;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.service.UpdateDateService;
import jp.co.gesc.second.valueobject.A008VO;
import jp.co.gesc.second.web.form.A008Form;
import org.apache.jasper.util.FastDateFormat;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.springframework.beans.support.PagedListHolder;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.Hiduke;

/**
*
* File Name: A008Action.java (支払予定実績照会(支払日別)アクション)
*　　　　 
* Created: 2008/7/15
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
*	1.0		2008/7/15		HeHaiQuan		新規作成
*	2.0		2010/4/8		JiangYun		手形、支払券を外す
*	3.0		2013/6/18		SunJiaYang		S0130002 本店集計
**/
public class A008Action extends BaseAction {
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
		A008Form acctForm = (A008Form) form;
		A008Service a008Service = (A008Service) getService("A008_SERVICE",
				request);
		LogCommandService logService = (LogCommandService) getService(
				"LOGCOMMAND_SERVICE", request);
		SecondService secondService = (SecondService) getService(
				"SECOND_SERVICE", request);
		UpdateDateService updateDateservice = (UpdateDateService) getService(
				"UpdateDate_SERVICE", request);
		EnvPropertyUtil env = EnvPropertyUtil.getInstance();
		
		// メニューからのリンク
		if ("SEL".equals(acctForm.getMode())) {
			// テーブル名前のリスト
			List tableNameList = new ArrayList();
					
			tableNameList.add(SystemConstant.TB_GINKOMASTER);
			tableNameList.add(SystemConstant.TB_GINKOSHITENMASTER);
			tableNameList.add(SystemConstant.TB_SHIHARAI_SHIHARAISAKISHUKEI);
			tableFlag = secondService.IsDBEnale(tableNameList);
			// テーブル利用可能の場合
			if (tableFlag == 1) {
				A008VO a008vo = new A008VO();
				// ストアコードを取得
				String storeCode = (String) request.getSession().getAttribute(
						"StoreCode");
				a008vo.setAnkShihacd(storeCode);
				// 検索実行
				//mod by sunjiayang for S0130002 本店集計　start
				if("1".equals(request.getParameter("hontenFlag"))){
					a008vo.setHotenFlag(request.getParameter("hontenFlag"));
				}
				List items = a008Service.getShiharaiList(a008vo);
				//mod by sunjiayang for S0130002 本店集計　end

				// 検索条件と一致なデータがある場合
				if ((items != null) && (items.size() > 0)) {
					// 「現在」の日付を取得
					String ankTblKsnymd = ((A008VO)items.get(0)).getAnkSvKsnymd();

					String sDate = DateUtil.getDateString(ankTblKsnymd,
							FastDateFormat.LONG);
					request.getSession()
							.setAttribute("ankTblksnymdDateTime", sDate);
					acctForm.setAnkTblksnymd(sDate);

					// 画面一覧対象を作成
					//add by sunjiayang for S0130002 本店集計　2013/06/24 start
					if("1".equals(request.getParameter("hontenFlag"))){
						items = HontenKoukeyi(items);
					}
					//add by sunjiayang for S0130002 本店集計　2013/06/24 end
					Iterator iterator = items.iterator();
					A008VO[] ankShihaymdVo = new A008VO[items.size()];
					int i = 0;
					while (iterator.hasNext()) {
						a008vo = (A008VO) iterator.next();
						
						// 最新の日付を取得
						if (i == 0) {
							request.getSession().setAttribute("dateTimeNew", a008vo.getAnkShihaymd());
							request.getSession().setAttribute("dateTimeView", DateUtil.chgSeirekiToWareki(a008vo.getAnkShihaymd()).replace("/", "."));
						}
						
						// 支払日
						String wareki = DateUtil.chgSeirekiToWareki(a008vo
								.getAnkShihaymd());
						// 和暦変換
						a008vo.setAnkShihaymd(wareki.replace("/", "."));

						ankShihaymdVo[i++] = a008vo;

					}
					
					a008vo = new A008VO();
					// ストアコードを取得
					a008vo.setAnkShihacd(storeCode);
					
					String dateTime = (String)request.getSession().getAttribute("dateTimeNew");
					a008vo.setSelectAnkShihaymd(dateTime);
					
					// 最新のデータを取得
					//mod by sunjiayang for S0130002 本店集計　start
					if("1".equals(request.getParameter("hontenFlag"))){
						a008vo.setHotenFlag(request.getParameter("hontenFlag"));
					}
					List itemsNewDate = a008Service.getAnkShihaymdList(a008vo);
					//mod by sunjiayang for S0130002 本店集計　end
//					 検索条件と一致なデータがある場合
					if ((itemsNewDate != null) && (itemsNewDate.size() > 0)) {

						// 画面一覧対象を作成
						//add by sunjiayang for S0130002 本店集計　2013/06/24 start
						if("1".equals(request.getParameter("hontenFlag"))){
							itemsNewDate = HontenKoukeyi(itemsNewDate);
						}
						//add by sunjiayang for S0130002 本店集計　2013/06/24 end
						Iterator iteratorNew = itemsNewDate.iterator();
						while (iteratorNew.hasNext()) {
							a008vo = (A008VO) iteratorNew.next();
							// 支払日を取得
							String ankShihaymd = a008vo.getAnkShihaymd();
							Hiduke hdkShiHaymd = new Hiduke(ankShihaymd);

							// サーバ更新日付を取得
							String ankSvKsnymd = a008vo.getAnkSvKsnymd();
							Hiduke hdkSvKsnymd = new Hiduke(ankSvKsnymd);

							request.getSession().setAttribute("strAnkSvKsnymd", ankSvKsnymd);
							// 支払日＜サーバ更新日付の場合"確定"を表示、それ以外については非表示
							if (hdkSvKsnymd.isAfter(hdkShiHaymd)) {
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
							// EDIT BY JiangYun 手形、支払券は画面で表示しないことになるので、外す 20100408 START  
							//手 形を999,999に編集

							// EDIT BY JiangYun 手形、支払券は画面で表示しないことになるので、外す 20100408 END  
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
					}
					
					acctForm.setAnkShihaymdCollectionSelect(ankShihaymdVo);
					// 画面一覧対象の設定
					acctForm.setListItems(itemsNewDate);					
					
					PagedListHolder itemList = new PagedListHolder(itemsNewDate);
					
	    			acctForm.setPageList(itemList);
					
	    			// 表示件数
	    			acctForm.setPageSize("DEFAULT");
	    			
					acctForm.setMinPageNum("1");
					acctForm.setPageCountNum("1");
					if(itemsNewDate.size()%env.getPropertyInt("DEFAULT_PAGE_MAX_ROW")==0){
						acctForm.setMaxPageCount(String.valueOf(itemsNewDate.size()/env.getPropertyInt("DEFAULT_PAGE_MAX_ROW")));
					} else {
						acctForm.setMaxPageCount(String.valueOf(itemsNewDate.size()/env.getPropertyInt("DEFAULT_PAGE_MAX_ROW")+1));
					}
					if (Integer.valueOf(acctForm.getPagesCount()) <=5) {
						acctForm.setMaxPageNum(String.valueOf(Integer.valueOf(acctForm.getPagesCount()) + 1));
					} else {
						acctForm.setMaxPageNum("6");
					}
					// messageFlag = 1 	メセージ不可能
					acctForm.setMessageFlag("1");
				} else {					
					// messageFlag = 0 	メセージ可能
					acctForm.setMessageFlag("0");
				}
				logService.updateLog("A008", "支払予定実績照会(支払日別)", "支払日", request);
				request.setAttribute("acctFormBean", acctForm);
				request.setAttribute("shiharaiGakubetsuList", acctForm.getListItems());

			} else if("NUM".equals(acctForm.getMode())||"NEX".equals(acctForm.getMode())||"PRE".equals(acctForm.getMode())) {
				acctForm.setPageCountNum(request.getParameter("pageCountNum"));
			}
			// テーブル利用不可能能の場合
			else {
				return mapping.findForward("dbUnable");
			}

		} else 	if ("DATESEL".equals(acctForm.getMode())) {
			// テーブル名前のリスト
			List tableNameList = new ArrayList();

			tableNameList.add(SystemConstant.TB_GINKOMASTER);
			tableNameList.add(SystemConstant.TB_GINKOSHITENMASTER);
			tableNameList.add(SystemConstant.TB_SHIHARAI_SHIHARAISAKISHUKEI);
			tableFlag = secondService.IsDBEnale(tableNameList);
			// テーブル利用可能の場合
			if (tableFlag == 1) {
				A008VO a008vo = new A008VO();
				// ストアコードを取得
				String storeCode = (String) request.getSession().getAttribute(
						"StoreCode");
				String dateTime = DateUtil.chgWarekiToSeireki2(acctForm.getDateTime().replace(".", ""));
				a008vo.setAnkShihacd(storeCode);
				a008vo.setSelectAnkShihaymd(dateTime);
				// 検索実行
				//mod by sunjiayang for S0130002 本店集計　start
				if("1".equals(request.getParameter("hontenFlag"))){
					a008vo.setHotenFlag(request.getParameter("hontenFlag"));
				}
				List items = a008Service.getAnkShihaymdList(a008vo);
				//mod by sunjiayang for S0130002 本店集計　end
				// 検索条件と一致なデータがある場合
				if ((items != null) && (items.size() > 0)) {
					// 「現在」の日付を取得
					String ankTblKsnymd = ((A008VO)items.get(0)).getAnkSvKsnymd();

					String sDate = DateUtil.getDateString(ankTblKsnymd,
							FastDateFormat.LONG);
					request.getSession()
							.setAttribute("ankTblksnymdDateTime", sDate);
					acctForm.setAnkTblksnymd(sDate);

					// 画面一覧対象を作成
					//add by sunjiayang for S0130002 本店集計　2013/06/24 start
					if("1".equals(request.getParameter("hontenFlag"))){
						items = HontenKoukeyi(items);
					}
					//add by sunjiayang for S0130002 本店集計　2013/06/24 end
					Iterator iterator = items.iterator();
					while (iterator.hasNext()) {
						a008vo = (A008VO) iterator.next();
						// 支払日を取得
						String ankShihaymd = a008vo.getAnkShihaymd();
						Hiduke hdkShiHaymd = new Hiduke(ankShihaymd);

						// サーバ更新日付を取得
						String ankSvKsnymd = a008vo.getAnkSvKsnymd();
						Hiduke hdkSvKsnymd = new Hiduke(ankSvKsnymd);

						request.getSession().setAttribute("strAnkSvKsnymd", ankSvKsnymd);
						// 支払日＜サーバ更新日付の場合"確定"を表示、それ以外については非表示
						if (hdkSvKsnymd.isAfter(hdkShiHaymd)) {
							// 1時,"確定"を表示
							a008vo.setFlag("1");
						}
						// 支払日
						String wareki = DateUtil.chgSeirekiToWareki(a008vo
								.getAnkShihaymd());
						
						// 和暦変換
						a008vo.setAnkShihaymd(wareki.replace("/", "."));
						// 現金を999,999に編集
						a008vo.setNumFurikomi(NumberUtil.formatNumber(a008vo
								.getNumFurikomi(), "###,###"));
						// EDIT BY JiangYun 手形、支払券は画面で表示しないことになるので、外す 20100408 START  
						//手 形を999,999に編集

						// EDIT BY JiangYun 手形、支払券は画面で表示しないことになるので、外す 20100408 END  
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
					// 画面一覧対象の設定
					acctForm.setListItems(items);
					
					PagedListHolder itemList = new PagedListHolder(items);
					
	    			acctForm.setPageList(itemList);
					
	    			// 表示件数
	    			acctForm.setPageSize("DEFAULT");
	    			
					acctForm.setMinPageNum("1");
					acctForm.setPageCountNum("1");
					if(items.size()%env.getPropertyInt("DEFAULT_PAGE_MAX_ROW")==0){
						acctForm.setMaxPageCount(String.valueOf(items.size()/env.getPropertyInt("DEFAULT_PAGE_MAX_ROW")));
					} else {
						acctForm.setMaxPageCount(String.valueOf(items.size()/env.getPropertyInt("DEFAULT_PAGE_MAX_ROW")+1));
					}
					if (Integer.valueOf(acctForm.getPagesCount()) <=5) {
						acctForm.setMaxPageNum(String.valueOf(Integer.valueOf(acctForm.getPagesCount()) + 1));
					} else {
						acctForm.setMaxPageNum("6");
					}
					
				} else {		
					// messageFlag = 0 	メセージ可能
					acctForm.setMessageFlag("0");
				}
				logService.updateLog("A008", "支払予定実績照会(支払日別)", "支払日", request);
				request.setAttribute("acctFormBean", acctForm);
				request.setAttribute("shiharaiGakubetsuList", acctForm.getListItems());

			} else if("NUM".equals(acctForm.getMode())||"NEX".equals(acctForm.getMode())||"PRE".equals(acctForm.getMode())) {
				acctForm.setPageCountNum(request.getParameter("pageCountNum"));
			}
			// テーブル利用不可能能の場合
			else {
				return mapping.findForward("dbUnable");
			}
		}
		return mapping.findForward("success");

	}
// add by sunjiayang for S0130002 本店集計　2013/06/18 start 	
	/**
	 * 本店集計
	 * 
	 * @param items
	 *            
	 * @return items
	 */
	public static List HontenKoukeyi(List items) {
			ArrayList acountItems = new ArrayList();
			Iterator iterator = items.iterator();
			A008VO a008shitenvo = new A008VO();
			A008VO a008shitenvo2 = new A008VO();
			String VoFlag = "Y";
			while (iterator.hasNext()) {
				a008shitenvo = (A008VO) iterator.next();
				if(acountItems.size()==0){
					acountItems.add(a008shitenvo);
				} else {
					for(int k=0;k<acountItems.size();k++){
						a008shitenvo2 = (A008VO) acountItems.get(k);
						if(a008shitenvo.getAnkShihaymd().equals(a008shitenvo2.getAnkShihaymd())){
							// 振込 
							a008shitenvo2.setNumFurikomi(Integer.toString(Integer.parseInt(a008shitenvo.getNumFurikomi())+Integer.parseInt(a008shitenvo2.getNumFurikomi())));
							// 振込手数料
							a008shitenvo2.setNumFuteryo(Integer.toString(Integer.parseInt(a008shitenvo.getNumFuteryo())+Integer.parseInt(a008shitenvo2.getNumFuteryo())));
							// 合計金額
							a008shitenvo2.setNumTtlkin(Integer.toString(Integer.parseInt(a008shitenvo.getNumTtlkin())+Integer.parseInt(a008shitenvo2.getNumTtlkin())));
							//本店等別払
							a008shitenvo2.setNumHShihagak(Integer.toString(Integer.parseInt(a008shitenvo.getNumHShihagak())+Integer.parseInt(a008shitenvo2.getNumHShihagak())));
							acountItems.set(k, a008shitenvo2);
							VoFlag = "Y";
							break;
						} else {
							VoFlag = "N";
						}
					}
					if("N".equals(VoFlag)){
						acountItems.add(a008shitenvo);
					}
				}
			}
			items = acountItems;
			return items;
	}
//	 add by sunjiayang for S0130002 本店集計　2013/06/18 end 
}
