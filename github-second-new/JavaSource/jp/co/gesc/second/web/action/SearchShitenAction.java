package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.service.SystemInfoService;
import jp.co.gesc.base.util.CsvExecutorFactory;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.EnvPropertyUtil;
import jp.co.gesc.base.util.MessagePropertyUtil;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.util.PcToAcosUtility;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A006Service;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.service.UpdateDateService;
import jp.co.gesc.second.valueobject.A006VO;
import jp.co.gesc.second.valueobject.SecondVO;
import jp.co.gesc.second.valueobject.UpdateDateVO;
import jp.co.gesc.second.web.form.A006Form;
import jp.co.gesc.second.web.form.SearchShitenForm;

import org.apache.jasper.util.FastDateFormat;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.springframework.beans.support.PagedListHolder;
/**
*
* File Name: SearchShitenAction.java (契約内容照会アクション(本店集計))
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0	2013/06/06		SunJiaYang			新規作成：S0130002 本店集計
*	2.0	2014/03/26		Jiangmq				GEA3-SECOND No.8:契約照会画面で、検索条件「ステータス」を追加します
*	3.0	2014/10/24		Jiangmq				light second 既契約API
**/
public class SearchShitenAction extends BaseAction{
	
	/**テーブルフラグ変数
	 * tableFlag = 1	テーブル利用可能
	 * tableFlag = 0	テーブル利用不可能
	 */
	int tableFlag;	

	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);
		SearchShitenForm acctForm = (SearchShitenForm)form;
		A006Service a006Service = (A006Service)getService("A006_SERVICE", request);
		UpdateDateService updateDateservice = (UpdateDateService) getService("UpdateDate_SERVICE", request);
		String kanryoYM;
		String zipno;
		String keino;
		String tyumobango;
		
		//社員区分
		String kiyakuName;
		//
		SecondVO secondvo = new SecondVO();	
		SecondService secondService = (SecondService)getService("SECOND_SERVICE", request);
		//メニューからのリンク
		if ("INI".equals(acctForm.getMode())) {
			setCts(acctForm, request);
			
		//「検索」ボタンを押す
		} else if ("SEL".equals(acctForm.getMode())) {
			
			// 検索条件の設定
			A006VO a006VO = acctForm.getA006VO();
			// ストアコードを取得
			String storeCode = (String) request.getSession().getAttribute("StoreCode");
			
			// ストアコード
			a006VO.setStoreCode(storeCode);
			EnvPropertyUtil env = EnvPropertyUtil.getInstance();
			
			// 法人名 <br>(半角カナに変換)
			a006VO.setKensakuKeiyakusyaName(PcToAcosUtility.pcToAcos(a006VO.getKensakuKeiyakusyaName()));
			
			a006VO.setAnkKentelno(a006VO.getAnkTelno1() + a006VO.getAnkTelno2() + a006VO.getAnkTelno3());
			if (a006VO.getAnkKentelno() != null) {
				a006VO.setAnkKentelno(a006VO.getAnkKentelno().replaceAll(" ", ""));
			}
			
			//チェック
			String errFlag = "";				
			errFlag = a006Service.checkErrorInput(a006VO);
			// エラーになったら
			if ("1".equals(errFlag)) {
				// 結果をクリア
				acctForm.setPageList(null);
				return mapping.findForward("success");
			}
			
			//テーブル名前のリスト
			List tableNameList = new ArrayList();
			
			tableNameList.add(SystemConstant.TB_KEIYAKUNAIYO);				
			tableNameList.add(SystemConstant.TB_YUBINNOMASTER);
			
			tableFlag = secondService.IsDBEnale(tableNameList);	
			
			//テーブル利用可能の場合
			List items = null;
			if (tableFlag == 1){			
				// 検索実行
				//DEL 2014/10/24 Jiangmq For light second 既契約API Start
//				if(a006VO.getAnkTyumonNo()!=null&&!"".equals(a006VO.getAnkTyumonNo())&&a006VO.getAnkTyumonNo().getBytes().length == 10){	
//					a006VO.setAnkMouym(a006VO.getAnkTyumonNo().substring(0, 4));
//					a006VO.setAnkSeino(a006VO.getAnkTyumonNo().substring(4));
//				}else{
//					a006VO.setAnkMouym("");
//					a006VO.setAnkSeino("");
//				}
//				a006VO.setAnkTelno(a006VO.getAnkTelno1() + a006VO.getAnkTelno2() + a006VO.getAnkTelno3());
				//DEL 2014/10/24 Jiangmq For light second 既契約API End
				a006VO.setHotenFlag("1");
				//MOD 2014/10/23 Jiangmq For light second 既契約API
				items = a006Service.getSerachList(a006VO, acctForm.getMode());
			}//テーブル利用不可能能の場合
			else if (tableFlag == 0){
				return mapping.findForward("dbUnable");
			}
			// 検索条件保持
			if(!"".equals(a006VO.getAnkMouym()) && a006VO.getAnkMouym()!=null && a006VO.getAnkMouym().getBytes().length == 6){
				a006VO.setAnkMouym(DateUtil.chgSeirekiToWareki(this.getDate(a006VO.getAnkMouym())).substring(1,5));
			}
			if(!"".equals(a006VO.getAnkSeino())&&a006VO.getAnkSeino()!=null&& a006VO.getAnkMouym().getBytes().length == 6){
				a006VO.setAnkSeino(a006VO.getAnkSeino().substring(0,6));
			}
			
			request.getSession().setAttribute("kanryoNengetsu", a006VO.getKanryoNengetsu());
			request.getSession().setAttribute("kensakuKeiyakusyaName", a006VO.getKensakuKeiyakusyaName());
			request.getSession().setAttribute("knjTdkanji", a006VO.getKnjTdkanji());
			request.getSession().setAttribute("knjSkkanji", a006VO.getKnjSkkanji());
			
			request.getSession().setAttribute("ankMouym", a006VO.getAnkMouym());	
			request.getSession().setAttribute("ankSeino", a006VO.getAnkSeino());
			
			request.getSession().setAttribute("ankTelno1", a006VO.getAnkTelno1());
			request.getSession().setAttribute("ankTelno2", a006VO.getAnkTelno2());
			request.getSession().setAttribute("ankTelno3", a006VO.getAnkTelno3());
			
			request.getSession().setAttribute("ankTyumonNo", a006VO.getAnkTyumonNo());
			
			//Add By SunJiaYang for 本店集計の修正 2014/12/10
			request.getSession().setAttribute("contractState", a006VO.getContractState());
			
			request.getSession().setAttribute("ankStrcd", a006VO.getAnkStrcd());
    		//検索条件と一致なデータがある場合
			if ((items != null) && (items.size() > 0)) {
				Iterator iterator = items.iterator();

				String ankTblName = StringUtil.charRightPadding(SystemConstant.TB_KEIYAKUNAIYO, 8, " ");
				
				UpdateDateVO updateDateVO = updateDateservice.getAnkTblKsnymdList(ankTblName);
				
	        	//DEL 2014/10/24 Jiangmq For light second 既契約API Start
//		        while(iterator.hasNext()){
//		        	a006VO = (A006VO)iterator.next();
//
//		        	// 金額を999,999に編集
//		        	if ("0".equals(a006VO.getNumGetgak())) {
//		        		
//		        		a006VO.setNumGetgak("");			// 月額
//		        		
//		        	} else {
//		        		
//		        		a006VO.setNumGetgak(NumberUtil.formatNumber(a006VO.getNumGetgak(),"###,###"));			// 月額
//		        		
//		        	}
//		        	
//		        	if ("0".equals(a006VO.getNumKeikin())) {
//		        		
//		        		a006VO.setNumKeikin("");	// 契約金額
//		        		
//		        	} else {
//		    
//		        		a006VO.setNumKeikin(NumberUtil.formatNumber(a006VO.getNumKeikin(),"###,###"));	// 契約金額
//		        		
//		        	}
//		        	
//		        	a006VO.setNumSotzango(this.getSouteiZandaka(a006VO, updateDateVO));            		// 想定残高
//
//		        	a006VO.setNumSotzango(NumberUtil.formatNumber(a006VO.getNumSotzango(),"###,###"));	// 想定残高
//		        	// 日付をH99.99に編集
//		        	String ankKanym = a006VO.getAnkKanym();
//
//		        	kanryoYM = DateUtil.chgSeirekiToWareki(this.getDate(ankKanym));	// 支払完了年月
//		        	
//		        	if (kanryoYM == null) {
//		        		
//		        		a006VO.setAnkKanym("");
//		        	
//		        	} else if (kanryoYM.length() < 5) {
//		        		
//		        		a006VO.setAnkKanym(kanryoYM);
//		        		
//		        	} else {
//		        		
//		        		a006VO.setAnkKanym(kanryoYM.substring(0, 3) + "." + kanryoYM.substring(3, 5));
//		        		
//		        	}
//		        	
//		        	// 郵便番号を999-9999に編集
//		        	zipno = a006VO.getAnkZipno();
//		        	
//		        	if (zipno == null) {
//		        		
//		        		a006VO.setAnkZipno("");
//		        		
//		        	} else if (zipno.length() < 3) {
//		        		
//		        		a006VO.setAnkZipno(zipno);
//		        			
//		        	} else {
//		        		
//		        		a006VO.setAnkZipno(zipno.substring(0, 3) + "-" + zipno.substring(3));
//		        		
//		        	}
//		        	if(!"".equals(a006VO.getAnkMouym()) && a006VO.getAnkMouym() !=null && !"".equals(a006VO.getAnkSeino()) 
//		        	   && a006VO.getAnkSeino() !=null){
//		        		//旧契約の場合:承認番号＝申込日の和暦のYYMM－整理番号
//		        		if(!"".equals(a006VO.getAnkAkeieigcd()) && a006VO.getAnkAkeieigcd() !=null && !"".equals(a006VO.getAnkAkeino()) 
//		 		        	   && a006VO.getAnkAkeino() !=null){
//					        kanryoYM = DateUtil.chgSeirekiToWareki(Integer.parseInt(a006VO.getAnkMouym()));
//					        a006VO.setAnkTyumonNo(kanryoYM.substring(1,5) + "-" + a006VO.getAnkSeino());// 承認番号
//		        		//新契約の場合:承認番号＝申込日の西暦の下二桁YYMM整理番号
//		        		}else{
//		        			a006VO.setAnkTyumonNo(a006VO.getAnkMouym().substring(2,6) + a006VO.getAnkSeino());// 承認番号
//		        		}
//		        		//契約画面の検索条件「承認番号」と同じではないレコードを削除する。
//	        			if(!"".equals(StringUtil.nullToBlank((String)request.getSession().getAttribute("ankMouym"))) &&
//	        					!((String)request.getSession().getAttribute("ankMouym")).equals(a006VO.getAnkTyumonNo().substring(0,4))
//	        				){
//	        				iterator.remove();
//	        				continue;
//	        			}
//		        	}else{
//		        		a006VO.setAnkTyumonNo("");//承認番号
//		        	}
//		        	
//		        	// 相手先契約番号 ”ankAKeino”の値はNULLの場合、新データと認識する
//		        	if (StringUtil.isBlank(a006VO.getAnkAkeino())) {
//		        		// 新データの契約番号は　契約番号で表示する
//		        		keino = a006VO.getAnkKeino();
//			        // 相手先契約番号 ”ankAKeino”の値はNULL以外の場合、旧データと認識する
//		        	} else {
//		        		
//		        		// 旧データの契約番号は　相手先契約営業部コード △相手先契約番号（ANKAKEIEIGCD△ANKAKEINO）で表示する
//		        		keino = StringUtil.nullToBlank(a006VO.getAnkAkeieigcd()) + "　" +a006VO.getAnkAkeino();
//		        	}
//		        	a006VO.setAnkKeino(keino);
//
//		        	String org_kiyakuName = a006VO.getKnjKeinam();
//		        	String chg_kiyakuName = convertName(a006VO.getKnjKeinam());
//		        			        	
//		        	// 法人個人区分（ankkohokbn）　　０，１ の場合　契約者名（knjkeinam）を表示 (社内と社外、契約者名編集なし)
//		        	if ("0".equals(a006VO.getAnkKohokbn()) || "1".equals(a006VO.getAnkKohokbn())) {
//		        		a006VO.setKnjKeinam(org_kiyakuName);		        		
//		        	// 法人個人区分（ankkohokbn）　　２ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が ２ の場合　屋号（knjyago）を表示 (社内と社外)	
//		        	} else if ("2".equals(a006VO.getAnkKohokbn()) && "2".equals(a006VO.getAnkKeinamkbn())) {
//		        		a006VO.setKnjKeinam(StringUtil.nullToBlank(a006VO.getKnjYago()));		        		
//		        	// 法人個人区分（ankkohokbn）　　２ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が １ の場合	
//		        	} else if ("2".equals(a006VO.getAnkKohokbn()) && "1".equals(a006VO.getAnkKeinamkbn())) {
//		        		a006VO.setKnjKeinam(chg_kiyakuName);		        	
//			        // 法人個人区分（ankkohokbn）　　３ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が ２ の場合　屋号（knjyago）を表示 (社内と社外)
//		        	} else if ("3".equals(a006VO.getAnkKohokbn()) && "2".equals(a006VO.getAnkKeinamkbn())) {
//		        		a006VO.setKnjKeinam(StringUtil.nullToBlank(a006VO.getKnjYago()));		        		
//			        // 法人個人区分（ankkohokbn）　　３ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が １ の場合		        		
//		        	} else if ("3".equals(a006VO.getAnkKohokbn()) && "1".equals(a006VO.getAnkKeinamkbn())) {
//		        		a006VO.setKnjKeinam(chg_kiyakuName);
//		        	}
//		        	
//		        }
	        	//DEL 2014/10/24 Jiangmq For light second 既契約API End
				if(items.size() > 0){
        			// テーブル更新日付を取得
	        		acctForm.setAnkTblksnymd(DateUtil.getDateString(updateDateVO.getAnkTblKsnymd(),FastDateFormat.LONG));

		        	// ユーザーを取得
					String userID = (String) request.getSession().getAttribute("userId");
				
		        	// CSVファイル出力権限チェック
					if("1".equals(request.getSession().getAttribute("isSpecialUser"))){
		        		acctForm.setCsvFlag("1");
					}
					PagedListHolder itemList = new PagedListHolder(items);
					//画面一覧対象の設定
					acctForm.setPageList(itemList);
					acctForm.setPageSize(String.valueOf(acctForm.getMaxRows()));
					acctForm.setMinPageNum("1");
					acctForm.setPageCountNum("1");
					if(acctForm.getMaxRows()==0){
						if(items.size()%env.getPropertyInt("DEFAULT_PAGE_MAX_ROW")==0){
							acctForm.setMaxPageCount(String.valueOf(items.size()/env.getPropertyInt("DEFAULT_PAGE_MAX_ROW")));
						}else{
							acctForm.setMaxPageCount(String.valueOf(items.size()/env.getPropertyInt("DEFAULT_PAGE_MAX_ROW")+1));
						}
					}else{
						if(items.size()%acctForm.getMaxRows()==0){
							acctForm.setMaxPageCount(String.valueOf(items.size()/acctForm.getMaxRows()));
						}else{
							acctForm.setMaxPageCount(String.valueOf(items.size()/acctForm.getMaxRows()+1));
						}
					}
					if (Integer.valueOf(acctForm.getPagesCount()) <=5) {
						acctForm.setMaxPageNum(String.valueOf(Integer.valueOf(acctForm.getPagesCount()) + 1));
					} else {
						acctForm.setMaxPageNum("6");
					}
				}else{
					acctForm.setPageList(null);
				}
			} else {
				//結果リストをnullに設定する
				acctForm.setPageList(null);//				
				// 引用契約照会モードの場合に、0件の時エラーを表示しない
				a006Service.setMessage(MessageConstant.ERR065);			
			}
			
			logService.updateLog("SearchShiten", "契約内容一覧照会", "検索", request);	
		}else if ("DWN".equals(acctForm.getMode())) {
			A006VO a006VO = new A006VO();
			
			// ストアコードを取得
			String storeCode = (String) request.getSession().getAttribute("StoreCode");	
			// 検索条件を取得
			// Add By SunJiaYang For 本店集計の修正 2014/12/10
			a006VO.setCSVFlg(acctForm.getMode());
			a006VO.setStoreCode(storeCode);
			a006VO.setKanryoNengetsu((String)request.getSession().getAttribute("kanryoNengetsu"));
			a006VO.setKensakuKeiyakusyaName((String)request.getSession().getAttribute("kensakuKeiyakusyaName"));
			a006VO.setKnjTdkanji((String)request.getSession().getAttribute("knjTdkanji"));
			a006VO.setKnjSkkanji((String)request.getSession().getAttribute("knjSkkanji"));
			a006VO.setAnkMouym((String)request.getSession().getAttribute("ankMouym"));
			a006VO.setAnkSeino((String)request.getSession().getAttribute("ankSeino"));
			
			a006VO.setAnkTelno1((String)request.getSession().getAttribute("ankTelno1"));
			a006VO.setAnkTelno2((String)request.getSession().getAttribute("ankTelno2"));
			a006VO.setAnkTelno3((String)request.getSession().getAttribute("ankTelno3"));
			a006VO.setAnkTyumonNo((String)request.getSession().getAttribute("ankTyumonNo"));
			
			a006VO.setAnkStrcd("");
			a006VO.setAnkHontencd(request.getSession().getAttribute("userId").toString().substring(0,6));
			
			a006VO.setHotenFlag("1");
			if(!"".equals(a006VO.getAnkTelno1()) || !"".equals(a006VO.getAnkTelno2()) || !"".equals(a006VO.getAnkTelno3())){
				if("".equals(a006VO.getAnkTelno1()) && "".equals(a006VO.getAnkTelno2()) && !"".equals(a006VO.getAnkTelno3())){
					a006VO.setAnkTelno(a006VO.getAnkTelno3());
				}else if("".equals(a006VO.getAnkTelno1()) && !"".equals(a006VO.getAnkTelno2()) && "".equals(a006VO.getAnkTelno3())){
					a006VO.setAnkTelno(a006VO.getAnkTelno2());
				}else if(!"".equals(a006VO.getAnkTelno1()) && "".equals(a006VO.getAnkTelno2()) && "".equals(a006VO.getAnkTelno3())){
					a006VO.setAnkTelno(a006VO.getAnkTelno1());
				}else if("".equals(a006VO.getAnkTelno1()) && !"".equals(a006VO.getAnkTelno2()) && !"".equals(a006VO.getAnkTelno3())){
					a006VO.setAnkTelno(a006VO.getAnkTelno2() + "-" + a006VO.getAnkTelno3());
				}else if(!"".equals(a006VO.getAnkTelno1()) && "".equals(a006VO.getAnkTelno2()) && !"".equals(a006VO.getAnkTelno3())){
					a006VO.setAnkTelno(a006VO.getAnkTelno1() + "-" + a006VO.getAnkTelno3());
				}else if(!"".equals(a006VO.getAnkTelno1()) && !"".equals(a006VO.getAnkTelno2()) && "".equals(a006VO.getAnkTelno3())){
					a006VO.setAnkTelno(a006VO.getAnkTelno1() + "-" + a006VO.getAnkTelno2());
				}else{
					a006VO.setAnkTelno(a006VO.getAnkTelno1() + "-" + a006VO.getAnkTelno2() + "-" + a006VO.getAnkTelno3());
				}
			}			
			
			// Add By SunJiaYang For 本店集計の修正 2014/12/10
			a006VO.setContractState((String)request.getSession().getAttribute("contractState"));
			
			Map<Integer, String> para = new HashMap<Integer, String>();
			// 現在時間編集
			String nowDate = DateUtil.getDateString(String.valueOf(DateUtil.getNowDate()), "yyyy/MM/dd HH:mm:ss");
			nowDate = nowDate.replace("/", ".");
			nowDate = DateUtil.chgSeirekiToWareki2(nowDate.substring(0, 4)+"0101").substring(0,3) + nowDate.substring(4);
			// パラメータセット
			para.put(0, nowDate);
			para.put(1, a006VO.getKensakuKeiyakusyaName());
			para.put(2, kanryoNengetsuHenkan(a006VO.getKanryoNengetsu()));
			para.put(3, a006VO.getAnkTelno());
			para.put(4, a006VO.getAnkTyumonNo());
			//テーブル名前のリスト
			List tableNameList = new ArrayList();
			
			tableNameList.add(SystemConstant.TB_KEIYAKUNAIYO);				
			tableNameList.add(SystemConstant.TB_YUBINNOMASTER);
			
			tableFlag = secondService.IsDBEnale(tableNameList);	
			
			//テーブル利用可能の場合
			List items = null;
			if (tableFlag == 1){			
				// 検索実行
				//MOD 2014/10/23 Jiangmq For light second 既契約API
				items = a006Service.getSerachList(a006VO, acctForm.getMode());
			}//テーブル利用不可能能の場合
			else if (tableFlag == 0){
				return mapping.findForward("dbUnable");
			}
			//DEL 2014/10/24 Jiangmq For light second 既契約API Start
//			if ((items != null) && (items.size() > 0)) {
//				Iterator iterator = items.iterator();
//				String ankTblName = StringUtil.charRightPadding(SystemConstant.TB_KEIYAKUNAIYO, 8, " ");
//				UpdateDateVO updateDateVO = updateDateservice.getAnkTblKsnymdList(ankTblName);
//		        while(iterator.hasNext()){
//		        	a006VO = (A006VO)iterator.next();
//		        	// 日付をH99.99に編集
//		        	String ankKanym = a006VO.getAnkKanym();
//
//		        	kanryoYM = DateUtil.chgSeirekiToWareki(this.getDate(ankKanym));	// 支払完了年月
//		        	
//		        	if (kanryoYM == null) {
//		        		
//		        		a006VO.setAnkKanym("");
//		        	
//		        	} else if (kanryoYM.length() < 5) {
//		        		
//		        		a006VO.setAnkKanym(kanryoYM);
//		        		
//		        	} else {
//		        		
//		        		a006VO.setAnkKanym(kanryoYM.substring(0, 3) + "." + kanryoYM.substring(3, 5));
//		        		
//		        	}
//		        	
//		        	// 郵便番号を999-9999に編集
//		        	zipno = a006VO.getAnkZipno();
//		        	
//		        	if (zipno == null) {
//		        		
//		        		a006VO.setAnkZipno("");
//		        	
//		        	} else if (zipno.length() < 3) {
//		        		
//		        		a006VO.setAnkZipno(zipno);
//		        		
//		        	} else {
//		        		
//		        		a006VO.setAnkZipno(zipno.substring(0, 3) + "-" + zipno.substring(3));
//		        		
//		        	}
//		        	//申込日≠ブランク　かつ　整理番号≠ブランクの場合
//		        	if(!"".equals(a006VO.getAnkMouym()) && a006VO.getAnkMouym() !=null && !"".equals(a006VO.getAnkSeino()) 
//		        	   && a006VO.getAnkSeino() !=null){
//		        		//旧契約の場合:承認番号＝申込日の和暦のYYMM－整理番号
//		        		if(!"".equals(a006VO.getAnkAkeieigcd()) && a006VO.getAnkAkeieigcd() !=null && !"".equals(a006VO.getAnkAkeino()) 
//		 		        	   && a006VO.getAnkAkeino() !=null){
//					        kanryoYM = DateUtil.chgSeirekiToWareki(Integer.parseInt(a006VO.getAnkMouym()));
//					        a006VO.setAnkTyumonNo(kanryoYM.substring(1,5) + "-" + a006VO.getAnkSeino());// 承認番号
//		        		//新契約の場合:承認番号＝申込日の西暦の下二桁YYMM整理番号
//		        		}else{
//		        			a006VO.setAnkTyumonNo(a006VO.getAnkMouym().substring(2,6) + a006VO.getAnkSeino());// 承認番号
//		        			
//		        		}
//		        		//契約画面の検索条件「承認番号」と同じではないレコードを削除する。
//		        		if( !"".equals(StringUtil.nullToBlank((String)request.getSession().getAttribute("ankMouym"))) &&
//		        				StringUtil.nullToBlank(a006VO.getAnkTyumonNo()).length() >= 4 &&
//		        				!((String)request.getSession().getAttribute("ankMouym")).equals(a006VO.getAnkTyumonNo().substring(0,4))
//		        				){
//		        			iterator.remove();
//		        			continue;
//		        		}
//		        	}else{
//		        		a006VO.setAnkTyumonNo("");//承認番号
//		        	}
//
//		        	a006VO.setNumSotzango(this.getSouteiZandaka(a006VO, updateDateVO));            		// 想定残高
//
//		        	a006VO.setNumSotzango(NumberUtil.formatNumber(a006VO.getNumSotzango(),"###,###"));	// 想定残高
//		        	
//		        	a006VO.setNumGetgak(NumberUtil.formatNumber(a006VO.getNumGetgak(),"###,###"));	// 月額にコマンを追加
//		        	a006VO.setNumKeikin(NumberUtil.formatNumber(a006VO.getNumKeikin(),"###,###"));	// 契約金額にコマンを追加
//		        	//月額/支払総額
//		        	if("リース".equals(a006VO.getKnjSeido())){
//		        		a006VO.setMoneyAmt(a006VO.getNumGetgak());	
//		        	}else{
//		        		a006VO.setMoneyAmt(a006VO.getNumKeikin());
//		        	}
//		        	// 契約番号表示処理
//		        	// 相手先契約番号 ”ankAKeino”の値はNULLの場合、新データと認識する
//		        	if (StringUtil.isBlank(a006VO.getAnkAkeino())) {
//		        		// 新データの契約番号は　契約番号で表示する
//		        		keino = a006VO.getAnkKeino();
//			        // 相手先契約番号 ”ankAKeino”の値はNULL以外の場合、旧データと認識する
//		        	} else {
//
//		        		// 旧データの契約番号は　相手先契約営業部コード △相手先契約番号（ANKAKEIEIGCD△ANKAKEINO）で表示する
//		        		keino = StringUtil.nullToBlank(a006VO.getAnkAkeieigcd()) + "　" +a006VO.getAnkAkeino();
//		        	}
//		        	a006VO.setAnkKeino(keino);
//		        	
//		        	// 備考編集
//		        	a006VO.setBiko(a006VO.getAnkKeino());
//	        	
//		        	String org_kiyakuName = a006VO.getKnjKeinam();
//		        	String chg_kiyakuName = convertName(a006VO.getKnjKeinam());
//		        			        	
//		        	// 法人個人区分（ankkohokbn）　　０，１ の場合　契約者名（knjkeinam）を表示 (社内と社外、契約者名編集なし)
//		        	if ("0".equals(a006VO.getAnkKohokbn()) || "1".equals(a006VO.getAnkKohokbn())) {
//		        		a006VO.setKnjKeinam(org_kiyakuName);		        		
//		        	// 法人個人区分（ankkohokbn）　　２ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が ２ の場合　屋号（knjyago）を表示 (社内と社外)	
//		        	} else if ("2".equals(a006VO.getAnkKohokbn()) && "2".equals(a006VO.getAnkKeinamkbn())) {
//		        		a006VO.setKnjKeinam(StringUtil.nullToBlank(a006VO.getKnjYago()));		        		
//		        	// 法人個人区分（ankkohokbn）　　２ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が １ の場合	
//		        	} else if ("2".equals(a006VO.getAnkKohokbn()) && "1".equals(a006VO.getAnkKeinamkbn())) {
//		        		a006VO.setKnjKeinam(chg_kiyakuName);		        	
//			        // 法人個人区分（ankkohokbn）　　３ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が ２ の場合　屋号（knjyago）を表示 (社内と社外)
//		        	} else if ("3".equals(a006VO.getAnkKohokbn()) && "2".equals(a006VO.getAnkKeinamkbn())) {
//		        		a006VO.setKnjKeinam(StringUtil.nullToBlank(a006VO.getKnjYago()));		        		
//			        // 法人個人区分（ankkohokbn）　　３ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が １ の場合		        				        		
//		        	} else if ("3".equals(a006VO.getAnkKohokbn()) && "1".equals(a006VO.getAnkKeinamkbn())) {
//		        		a006VO.setKnjKeinam(chg_kiyakuName);
//		        	}
//		        }
//			}
			//DEL 2014/10/24 Jiangmq For light second 既契約API End
			// ユーザー名称
			String StoreName = (String) request.getSession().getAttribute("StoreName");
			
			// ユーザー名称 + "様"				
			StoreName = StoreName + "様";
			StoreName = " "+"("+StoreName+")";
			// 契約内容一覧照会
			StoreName = SystemConstant.APPNAME_A006 + StoreName;
			
			//　明細見出し(※想定残高については約定通り返済された場合としての残高です。)
			String meisaiTitle = MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.MSG006);
			CsvExecutorFactory.createCsvWriter(0).executeKeiyaku("SHITEN", items, response,StoreName,para,meisaiTitle);
			logService.updateLog("SEARCHSHITEN", "本店集計の契約内容一覧照会", "CSVファイル出力", request);
			
			return mapping.findForward("");
		} else if("NUM".equals(acctForm.getMode())||"NEX".equals(acctForm.getMode())||"PRE".equals(acctForm.getMode())) {
			acctForm.setPageCountNum(request.getParameter("pageCountNum"));
			
		//mod by sunjiayang for S0130002 本店集計　start
		} else if("SELINI".equals(acctForm.getMode())){
			
//			request.getSession().setAttribute("PopWIn", 0);
			List shitenItem = null;
			
			A006VO a006VO = acctForm.getA006VO();
			A006VO a006VO2 = new A006VO();
			//Mod by SunJiaYang For 本店集計の修正 2014/12/11 Start
			//a006VO.setAnkStrcd(request.getSession().getAttribute("userId").toString().substring(0,6));
			a006VO.setAnkHontencd(request.getSession().getAttribute("userId").toString().substring(0,6));
			//Mod by SunJiaYang For 本店集計の修正 2014/12/11 End
			shitenItem = a006Service.getSearchShiten(a006VO);
//			if(shitenItem.size()==1) {
//				a006VO2 = (A006VO)shitenItem.get(0);
//				acctForm.setA006VO(a006VO);
//				acctForm.setMinPageNum("1");
//				acctForm.setPageCountNum("1");
//				acctForm.setMaxPageNum("1");
//				acctForm.setPageList(null);
//				request.setAttribute("ONLOAD","javascript:setSearchShitenAddr('" + a006VO2.getKnjjiGyosyonamn() + "','"  + a006VO2.getAnkStrcd() + "');");
//			} else {
				//a006VO.setAnkStrcd("");
				acctForm.setMinPageNum("1");
				acctForm.setPageCountNum("1");
				acctForm.setMaxPageNum("1");
				acctForm.setPageList(null);
				request.getSession().setAttribute("PopWIn", 1);
//			}
		}
		
		return mapping.findForward("success");
	}
	private String kanryoNengetsuHenkan (String kanryoNengetsu){
		String kanryoNengetsuValue = null;
		switch(Integer.parseInt(kanryoNengetsu)){
			case 1:
				kanryoNengetsuValue = "契約中";
				break;
			case 2:
				kanryoNengetsuValue = "当月完了予定";
				break;
			case 3:
				kanryoNengetsuValue = "２ヶ月以内";
				break;
			case 4:
				kanryoNengetsuValue = "３ヶ月以内";
				break;
			case 5:
				kanryoNengetsuValue = "半年以内";
				break;
			case 6:
				kanryoNengetsuValue = "１年以内";
				break;
			case 7:
				kanryoNengetsuValue = "２年以内";
				break;
			case 8:
				kanryoNengetsuValue = "完了分(過去３年分)";
				break;
		}
		return kanryoNengetsuValue;
	}
	
	private void setCts(SearchShitenForm acctForm, HttpServletRequest request) {
		A006Service a006Service = (A006Service)getService("A006_SERVICE", request);
		
		//画面のプルダウン項目はCTSにより設定され
		//完了予定月
		acctForm.setKanryoNengetsuCollectionSelect(a006Service.convertSelectCollection(((SystemInfoService)getService("SYS_INFO_SERVICE", request)).getALLElements(SystemConstant.LIST_KANRYONENGETSU)));
		
		//都道府県
		acctForm.setKnjTdkanjiCollectionSelect(((SystemInfoService)getService("SYS_INFO_SERVICE", request)).getKnjtdkanjiList());
		//ADD 2014/03/26 Jiangmq For 契約照会画面で、検索条件「ステータス」を追加します Start
		//ステータス
		acctForm.setStateListCollectionSelect(((SystemInfoService)getService("SYS_INFO_SERVICE", request)).getStateListForContractSearch());
		//ADD 2014/03/26 Jiangmq For 契約照会画面で、検索条件「ステータス」を追加します End
	}
	
	/*
	 * 日付を文字列を元に設定する
	 */
	private int getDate(String ankKanym) {
		
		// 日付を保持します
        GregorianCalendar calendar = new GregorianCalendar();
        
    	if (ankKanym == null || "".equals(ankKanym)) {
    		
    		// 年を設定します。
            calendar.set(Calendar.YEAR, 0);

    		// 月を設定します。
            calendar.set(Calendar.MONTH, 0 - 1);
            
            // 日を設定します。
            calendar.set(Calendar.DAY_OF_MONTH, 10);
    	
    	} else if (ankKanym.length() <= 2) {
    		
    		int year = Integer.parseInt(ankKanym);

    		// 年を設定します。
            calendar.set(Calendar.YEAR, year);

    		// 月を設定します。
            calendar.set(Calendar.MONTH, 0 - 1);
            
            // 日を設定します。
            calendar.set(Calendar.DAY_OF_MONTH, 10);
    		
    	} else {
    		
    		int length = ankKanym.length( );
    		
    		int year = Integer.parseInt(ankKanym.substring(0, length-2));
    		
    		int month = Integer.parseInt(ankKanym.substring(length-2));

    		// 既に２桁年の範囲外ならそのままとする
            if (year >= 0 && year < 100) {
            	
            	// ３桁以下ならしきい値で区切って４桁に変換
            	if (year < 50) {
            		
            		year = year + 2000;
            		
            	} else {
            		
            		year = year + 1900;
            		
            	}
            	
            }
            
            // 年を設定します。
            calendar.set(Calendar.YEAR, year);

    		// 月を設定します。
            calendar.set(Calendar.MONTH, month - 1);
            
            // 日を設定します。
            calendar.set(Calendar.DAY_OF_MONTH, 10);
            	
    	}
        
        int month = calendar.get(Calendar.MONTH) + 1;
        
        return Integer.parseInt("" + calendar.get(Calendar.YEAR) + StringUtil.zeroPadding(""+month,2) + calendar.get(Calendar.DATE));
			
	}	
	 /** 
     * 日付により、適切な想定残高を取得する
     * ①：ダミー日付
     * ②：ダミー日付+1日の年月＋支払日
     * ①＜②の場合：想定残高（前）を移送する。
     * ①≧②の場合：想定残高（後）を移送する。       
     *  @return 想定残高
     */
	private String getSouteiZandaka(A006VO a006VO, UpdateDateVO updateDateVO) {
		
		Long numSotzanzen = Long.valueOf(a006VO.getNumSotzanzen());
        if (a006VO.getNumSotzanzen() == null || "".equals(a006VO.getNumSotzanzen())) {
        	
        	numSotzanzen = 0L;
        	
        }
        
        long souteiZan = numSotzanzen;
        if (updateDateVO.getAnkTblKsnymd() != null && updateDateVO.getAnkTblKsnymd().length() == 8) {
        	int updatebi = Integer.parseInt(updateDateVO.getAnkTblKsnymd());
        	int hikakubi = Integer.parseInt(DateUtil.addDay(updateDateVO.getAnkTblKsnymd(),1).substring(0,6) + a006VO.getAnkShihabi());
        	//OTRにより、更新したダミー日付≧ダミー日付＋１日の年月＋支払日の場合、想定残高は（後）でセットする。
        	if(updatebi >= hikakubi){
        		souteiZan = Long.valueOf(a006VO.getNumSotzango());
        	}
        }
        
        return "" + souteiZan;
        
	}
    /**
     *  契約内容一覧照会の 検索条件 を扱うクラス
     * 
     */
	private  String convertName(String strName){
			
			
		char[] chars = strName.toCharArray();
		for(int i = 0;i<chars.length;i++)
		{
			if(chars[i]=='　'){
				String[] fruit = strName.split("　");
				strName = fruit[0] + "　様";
				return strName;
			}
		}	
		
		float intLength=0;
		float fltLength =0;
		 
		intLength = strName.length();	
		intLength = intLength/2;
		fltLength =   (float)(Math.round(intLength*1))/1;
		
		strName = (String) strName.subSequence(0,(int)fltLength);
		strName = strName + "　様";
		return strName;
			
	}
}
