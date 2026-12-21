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
import jp.co.gesc.base.util.UtlElementConverterForNayose;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A006Service;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.service.UpdateDateService;
import jp.co.gesc.second.valueobject.A006VO;
import jp.co.gesc.second.valueobject.CropListVO;
import jp.co.gesc.second.valueobject.SecondVO;
import jp.co.gesc.second.valueobject.UpdateDateVO;
import jp.co.gesc.second.web.form.A006Form;

import org.apache.jasper.util.FastDateFormat;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.springframework.beans.support.PagedListHolder;

/**
*
* File Name: A006Action.java (契約内容照会アクション)
*　　　　 
* Created: 2008/7/8
* Original Author: AiHui(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/09/01 23:26:07 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.6 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/7		AiHui		新規作成
*	2.0		2010/3/19		JiangYun	ITO対応(契約検索一覧)
*	3.0		2010/7/15		SunPeng		GE社員ログイン時CSV出力可能対応
*	4.0		2010/7/15		SunPeng		「満了予定時期」に条件追加対応
*	5.0		2010/7/26		SunPeng		想定残高計算方法変更対応
*	6.0		2010/08/18		HUDONG		SECOND契約内容照会、契約番号表示の件
*	7.0		2011/01/13		SunPeng		契約照会画面の承認番号対応
*	8.0		2011/01/14		HUDONG		契約照会画面の契約者名変更
*	9.0		2011/03/01		HUDONG		契約照会画面の新データの契約番号表示変更
*	10.0	2012/07/04		HUDONG		TDB引用
*	11.0	2013/11/25		JiangHaoRan	 GU_OPTION
*	12.0	2014/03/26		Jiangmq		GEA3-SECOND No.8:契約照会画面で、検索条件「ステータス」を追加します
*	13.0	2014/04/16		Jiangmq		GEA3-SECOND No.30:最終引落日の選択が既契約の最終支払日を超えても選択できてしまう。最終支払日を超えた引落日の選択はできないようにした方が良いと思われます
*	14.0	2014/04/17		SunJiaYang	GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする
*	15.0	2014/08/15		Jiangmq		GEA3-SECOND No.6:契約照会のCSV出力
*   16.0	2014/10/06		SunJiaYang	GEA3_SECOND No.26:ローンDC＆個人事業主DC
*   17.0	2014/10/23		Jiangmq		light second 既契約API
*   18.0	2015/06/12		Jiangmq		検索条件「ストア検索」を追加
**/
public class A006Action extends BaseAction{
	
	/**テーブルフラグ変数
	 * tableFlag = 1	テーブル利用可能
	 * tableFlag = 0	テーブル利用不可能
	 */
	int tableFlag;	

	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);
		A006Form acctForm = (A006Form)form;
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
		
		// ADD BY JIANGHAORAN 20131125 FOR GU_OPTION START
		// 検索用契約者名
		String applicantKanaNM = request.getParameter("applicantKanaNM");
		//Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/10/06 Start
		// 検索用勤務先部署名カナ
		String syakukinmuKana = request.getParameter("syakukinmuKana");
		if (StringUtil.isNotEmpty(applicantKanaNM) || StringUtil.isNotEmpty(syakukinmuKana)) {
			acctForm.setMode("KAIYAKU");
		}
		//Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/10/06 End
		// ADD BY JIANGHAORAN 20131125 FOR GU_OPTION END

		//メニューからのリンク
		if ("INI".equals(acctForm.getMode())) {
			setCts(acctForm, request);
			request.getSession().setAttribute("storeListCollectionSelect", acctForm.getStoreListCollectionSelect());
		//「既契約引用」ボタンを押す
		} else if ("SELINI".equals(acctForm.getMode())) {
			// 検索条件の設定
			A006VO a006VO = acctForm.getA006VO();
			EnvPropertyUtil env = EnvPropertyUtil.getInstance();
			
			request.getSession().setAttribute("flag", "1");	
			
			setCts(acctForm, request);				
			
			//完了予定月			
			a006VO.setKanryoNengetsu(SystemConstant.KANRYONENGETSU);
			//ADD BY HUDONG 20120704 FOR TDB引用 START
			String search_hojin = request.getAttribute("search_hojin")!=null?
					(String)request.getAttribute("search_hojin"):request.getParameter("search_hojin");
			
			search_hojin = java.net.URLDecoder.decode(search_hojin, "utf-8");
					
			String search_denwa1 = request.getAttribute("search_denwa1")!=null?
					(String)request.getAttribute("search_denwa1"):request.getParameter("search_denwa1");
			String search_denwa2 = request.getAttribute("search_denwa2")!=null?
					(String)request.getAttribute("search_denwa2"):request.getParameter("search_denwa2");
			String search_denwa3 = request.getAttribute("search_denwa2")!=null?
					(String)request.getAttribute("search_denwa3"):request.getParameter("search_denwa3");
			//法人名　　<br>(全角カナ)
			
			search_hojin = PcToAcosUtility.pcToAcos(search_hojin);
			acctForm.setKnjKenkeinam(search_hojin);
			a006VO.setKnjKenkeinam(PcToAcosUtility.pcToAcos(search_hojin));
			
			//電話番号
			if (search_denwa1 != null) {
				search_denwa1 = search_denwa1.replaceAll(" ", "");
			}
			if (search_denwa2 != null) {
				search_denwa2 = search_denwa2.replaceAll(" ", "");
			}
			if (search_denwa3 != null) {
				search_denwa3 = search_denwa3.replaceAll(" ", "");
			}
			a006VO.setAnkTelno1(search_denwa1);
			a006VO.setAnkTelno2(search_denwa2);
			a006VO.setAnkTelno3(search_denwa3);
			//acctForm.setAnkKentelno1(search_denwa1);
			//ADD BY HUDONG 20120704 FOR TDB引用 END
			//表示件数
			acctForm.setMaxRows(SystemConstant.MAXROWS);
			
			request.setAttribute("flag", "1");
		

			// ストアコードを取得
			String storeCode = (String) request.getSession().getAttribute("StoreCode");	
			
			// 引用ボタン表示
			acctForm.setFlag((String)request.getSession().getAttribute("flag"));
			request.getSession().removeAttribute("flag");
			// ストアコード
			a006VO.setStoreCode(storeCode);
			a006VO.setFlag(acctForm.getFlag());
			a006VO.setSearchStoreCD(storeCode);
			
			//テーブル名前のリスト
			List tableNameList = new ArrayList();
			tableNameList.add(SystemConstant.TB_KEIYAKUNAIYO);
			
			tableFlag = secondService.IsDBEnale(tableNameList);	
			
			//テーブル利用可能の場合
			List items = null;
			if (tableFlag == 1){				
				// 検索実行
				//DEL 2014/10/23 Jiangmq For light second 既契約API Start
//				if(a006VO.getAnkTyumonNo()!=null&&!"".equals(a006VO.getAnkTyumonNo())&&a006VO.getAnkTyumonNo().getBytes().length == 10){	
//					a006VO.setAnkMouym(a006VO.getAnkTyumonNo().substring(0, 4));
//					a006VO.setAnkSeino(a006VO.getAnkTyumonNo().substring(4));
//				}else{
//					a006VO.setAnkMouym("");
//					a006VO.setAnkSeino("");
//				}
//				a006VO.setAnkKentelno(a006VO.getAnkTelno1() + a006VO.getAnkTelno2() + a006VO.getAnkTelno3());
				//DEL 2014/10/23 Jiangmq For light second 既契約API Start
				//MOD 2014/10/23 Jiangmq For light second 既契約API
				items = a006Service.getSerachList(a006VO, acctForm.getMode());
			}//テーブル利用不可能能の場合
			else if (tableFlag == 0){
				return mapping.findForward("dbUnable");
			}
			
			// 検索条件保持
			request.getSession().setAttribute("kanryoNengetsu", a006VO.getKanryoNengetsu());
			request.getSession().setAttribute("kensakuKeiyakusyaName", a006VO.getKensakuKeiyakusyaName());
			request.getSession().setAttribute("knjTdkanji", a006VO.getKnjTdkanji());
			request.getSession().setAttribute("knjSkkanji", a006VO.getKnjSkkanji());
			//Add by sunjiayang for GEA3-SECOND No.8:契約照会画面で、検索条件「ステータス」を追加します 2014/07/29 Start
			request.getSession().setAttribute("contractState", a006VO.getContractState());
			request.getSession().setAttribute("storeListCollectionSelect", acctForm.getStoreListCollectionSelect());
			//Add by sunjiayang for GEA3-SECOND No.8:契約照会画面で、検索条件「ステータス」を追加します 2014/07/29 End
			//ADD BY HUDONG 20120622 FOR TDB引用 START
			if(request.getParameter("searchData") != null) {
				//searchDataは、画面からのフラグです、null以外の場合、検索結果を判断する。
				//searchDataResultは、1の場合、検索結果が存在する。
				if (items != null && items.size() > 0) {
					//検索結果が存在する。
					request.setAttribute("searchDataResult", "1");
				} else {
					//検索結果が存在しない。
					request.setAttribute("searchDataResult", "0");
				}
				return mapping.findForward("success2");
			}
			//ADD BY HUDONG 20120622 FOR TDB引用 END
			

    		//検索条件と一致なデータがある場合
			if ((items != null) && (items.size() > 0)) {
				//DEL 2014/10/23 Jiangmq For light second 既契約API Start
				Iterator iterator = items.iterator();
//				
				String ankTblName = StringUtil.charRightPadding(SystemConstant.TB_KEIYAKUNAIYO, 8, " ");
//				
				UpdateDateVO updateDateVO = updateDateservice.getAnkTblKsnymdList(ankTblName);
		        while(iterator.hasNext()){
		        	a006VO = (A006VO)iterator.next();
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
//		        	a006VO.setNumSotzango(a006Service.getSouteiZandaka(a006VO, updateDateVO));            // 想定残高
//
//		        	a006VO.setNumSotzango(NumberUtil.formatNumber(a006VO.getNumSotzango(),"###,###"));		// 想定残高
//		        	
//		        	// 日付をH99.99に編集
//		        	String ankKanym = a006VO.getAnkKanym();
//
//		        	kanryoYM = DateUtil.chgSeirekiToWareki(a006Service.getDate(ankKanym));	// 支払完了年月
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
//		        	//EDIT BY SunPeng 契約照会画面の承認番号対応　20110113---Start
//		        	//注文番号を9999-999999に編集
//		        	/*
//					if(a006VO.getKnjSeido().equals("クレ")||a006VO.getKnjSeido().equals("リース")){
//                                
//			        	if(!"".equals(a006VO.getAnkMouym()) && a006VO.getAnkMouym() !=null){
//                                
//			        		kanryoYM = DateUtil.chgSeirekiToWareki(a006Service.getDate(a006VO.getAnkMouym()));	
//				        	a006VO.setAnkTyumonNo(kanryoYM.substring(1,5) + "-" + a006VO.getAnkSeino());// 申込年月
//                                
//			        	}else{
//			        		a006VO.setAnkTyumonNo("");// 申込年月
//			        	}	
//		        	}else{
//		        		a006VO.setAnkTyumonNo("");// 申込年月
//		        	}
//		        	 */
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
//		        		}
//		        	}else{
//		        		a006VO.setAnkTyumonNo("");//承認番号
//		        	}
//		        	//EDIT BY SunPeng 契約照会画面の承認番号対応　20110113---End
//
//		        	// MOD BY HUDONG FOR 『SECOND契約内容照会、契約番号表示の件』20100818 START
//		        	// 契約番号表示処理
//		        	
//		        	// 相手先契約番号 ”ankAKeino”の値はNULLの場合、新データと認識する
//		        	if (StringUtil.isBlank(a006VO.getAnkAkeino())) {
//		        		// MOD BY HUDONG FOR 契約番号表示変更 20110301 START
//		        		// 新データの契約番号は　契約番号で表示する
//		        		keino = a006VO.getAnkKeino();
//		        		// MOD BY HUDONG FOR 契約番号表示変更 20110301 END
//			        // 相手先契約番号 ”ankAKeino”の値はNULL以外の場合、旧データと認識する
//		        	} else {
//		        		
//		        		// 旧データの契約番号は　相手先契約営業部コード △相手先契約番号（ANKAKEIEIGCD△ANKAKEINO）で表示する
//		        		keino = StringUtil.nullToBlank(a006VO.getAnkAkeieigcd()) + "　" +a006VO.getAnkAkeino();
//		        	}
//		        	a006VO.setAnkKeino(keino);
//		        	// MOD BY HUDONG FOR 『SECOND契約内容照会、契約番号表示の件』20100818 END
//
//		        	
//		        	// MOD BY WANGSHUAI FOR 『契約照会画面の契約者名変更』20130221 START
//		        	String org_kiyakuName = a006VO.getKnjKeinam();
//		        	String chg_kiyakuName = a006Service.convertName(a006VO.getKnjKeinam());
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
//		        	// 法人個人区分（ankkohokbn）　　３ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が ２ の場合　屋号（knjyago）を表示 (社内と社外)
//		        	} else if ("3".equals(a006VO.getAnkKohokbn()) && "2".equals(a006VO.getAnkKeinamkbn())) {
//		        		a006VO.setKnjKeinam(StringUtil.nullToBlank(a006VO.getKnjYago()));		        		
//		        	// 法人個人区分（ankkohokbn）　　３ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が １ の場合		        		
//		        	} else if ("3".equals(a006VO.getAnkKohokbn()) && "1".equals(a006VO.getAnkKeinamkbn())) {
//		        		a006VO.setKnjKeinam(chg_kiyakuName);
//		        	}
//		        	// MOD BY WANGSHUAI FOR 『契約照会画面の契約者名変更』20130221 END
//		        	
			        // Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする Start
		        	List<CropListVO> corpList= secondService.getCropList(storeCode);
			        if(!UtlElementConverterForNayose.checkCorpNm(corpList,a006VO.getKnjKeinam())) {
			        	iterator.remove();
			        }
			        // Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする End
		        }
				//DEL 2014/10/23 Jiangmq For light second 既契約API End
	        	// テーブル更新日付を取得
		        acctForm.setAnkTblksnymd(DateUtil.getDateString(updateDateVO.getAnkTblKsnymd(),FastDateFormat.LONG));
		        
		             
		        // ユーザーを取得
				String userID = (String) request.getSession().getAttribute("userId");
				
		        // CSVファイル出力権限チェック
				if("1".equals((String) request.getSession().getAttribute("isSpecialUser"))){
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
			} else {
				//結果リストをnullに設定する
				acctForm.setPageList(null);//
				a006Service.setMessage(MessageConstant.ERR065);
				
			}
			logService.updateLog("A006", "契約内容一覧照会", "検索", request);				
			return mapping.findForward("success1");
			
		//「検索」ボタンを押す
		} else if ("SEL".equals(acctForm.getMode())) {
			
			// 検索条件の設定
			A006VO a006VO = acctForm.getA006VO();
			// ストアコードを取得
			String storeCode = (String) request.getSession().getAttribute("StoreCode");
			
			// ストアコード
			a006VO.setStoreCode(storeCode);
			a006VO.setFlag(acctForm.getFlag());
			EnvPropertyUtil env = EnvPropertyUtil.getInstance();

			//ストア検索
			acctForm.setStoreListCollectionSelect(((SystemInfoService)getService("SYS_INFO_SERVICE", request)).getAllCompanyStoresByStoreCode((String) request.getSession().getAttribute("StoreCode")));
			request.getSession().setAttribute("storeListCollectionSelect", acctForm.getStoreListCollectionSelect());
			
			//ADD BY JiangYun For 法人格処理   2010/05/19  START
			if ("1".equals(a006VO.getFlag())) {
				// 契約者名 <br>(半角カナに変換)
				a006VO.setKnjKenkeinam(PcToAcosUtility.pcToAcos(a006VO.getKnjKenkeinam()));

			} else {
				// 法人名 <br>(半角カナに変換)
				a006VO.setKensakuKeiyakusyaName(PcToAcosUtility.pcToAcos(a006VO.getKensakuKeiyakusyaName()));

			}
			//ADD BY JiangYun For 法人格処理   2010/05/19  END

			
			a006VO.setAnkKentelno(a006VO.getAnkTelno1() + a006VO.getAnkTelno2() + a006VO.getAnkTelno3());
			if (a006VO.getAnkKentelno() != null) {
				a006VO.setAnkKentelno(a006VO.getAnkKentelno().replaceAll(" ", ""));
			}
			
			//チェック
			// SBK案件「0006100057」対応　BY　HUDONG　START
			//if ("1".equals(acctForm.getFlag())) {
				String errFlag = "";				
				errFlag = a006Service.checkErrorInput(a006VO);
				// エラーになったら
				if ("1".equals(errFlag)) {
					// 結果をクリア
					acctForm.setPageList(null);
					// 引用契約照会モード
					if ("1".equals(acctForm.getFlag())) {
						return mapping.findForward("success1");
						
					// 契約照会モード
					} else {
						return mapping.findForward("success");
					}
				}
			//}
			// SBK案件「0006100057」対応　BY　HUDONG　END
			
			//テーブル名前のリスト
			List tableNameList = new ArrayList();
			
			//既契約引用
			if ("1".equals(acctForm.getFlag())) {
				tableNameList.add(SystemConstant.TB_KEIYAKUNAIYO);
			} else {				
				tableNameList.add(SystemConstant.TB_KEIYAKUNAIYO);				
				//tableNameList.add(SystemConstant.TB_HYOJITAISHOGAIKOKYAKU);	テーブルがなくなったため、削除する。SUNP 20100702			
				tableNameList.add(SystemConstant.TB_YUBINNOMASTER);
			}
			
			tableFlag = secondService.IsDBEnale(tableNameList);	
			
			//テーブル利用可能の場合
			List items = null;
			if (tableFlag == 1){			
				// 検索実行
				//DEL 2014/10/23 Jiangmq For light second 既契約API Start
//				if(a006VO.getAnkTyumonNo()!=null&&!"".equals(a006VO.getAnkTyumonNo())&&a006VO.getAnkTyumonNo().getBytes().length == 10){	
//					a006VO.setAnkMouym(a006VO.getAnkTyumonNo().substring(0, 4));
//					a006VO.setAnkSeino(a006VO.getAnkTyumonNo().substring(4));
//				}else{
//					a006VO.setAnkMouym("");
//					a006VO.setAnkSeino("");
//				}
				a006VO.setAnkTelno(a006VO.getAnkTelno1() + a006VO.getAnkTelno2() + a006VO.getAnkTelno3());
				//DEL 2014/10/23 Jiangmq For light second 既契約API Start
				//MOD 2014/10/23 Jiangmq For light second 既契約API
				items = a006Service.getSerachList(a006VO, acctForm.getMode());
			}//テーブル利用不可能能の場合
			else if (tableFlag == 0){
				return mapping.findForward("dbUnable");
			}
			// 検索条件保持
			if(!"".equals(a006VO.getAnkMouym()) && a006VO.getAnkMouym()!=null && a006VO.getAnkMouym().getBytes().length == 6){
				a006VO.setAnkMouym(DateUtil.chgSeirekiToWareki(a006Service.getDate(a006VO.getAnkMouym())).substring(1,5));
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
			
			//Add by sunjiayang for GEA3-SECOND No.8:契約照会画面で、検索条件「ステータス」を追加します 2014/07/29 Start
			request.getSession().setAttribute("contractState", a006VO.getContractState());
			request.getSession().setAttribute("storeListCollectionSelect", acctForm.getStoreListCollectionSelect());
			//Add by sunjiayang for GEA3-SECOND No.8:契約照会画面で、検索条件「ステータス」を追加します 2014/07/29 End
			//Add by Jiangmq for 検索条件「ストア検索」を追加
			request.getSession().setAttribute("searchStoreCD", a006VO.getSearchStoreCD());
    		//検索条件と一致なデータがある場合
			if ((items != null) && (items.size() > 0)) {
				//DEL 2014/10/23 Jiangmq For light second 既契約API Start
				Iterator iterator = items.iterator();

				String ankTblName = StringUtil.charRightPadding(SystemConstant.TB_KEIYAKUNAIYO, 8, " ");
				
				UpdateDateVO updateDateVO = updateDateservice.getAnkTblKsnymdList(ankTblName);
				
		        while(iterator.hasNext()){
		        	a006VO = (A006VO)iterator.next();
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
//		        	a006VO.setNumSotzango(a006Service.getSouteiZandaka(a006VO, updateDateVO));            		// 想定残高
//
//		        	a006VO.setNumSotzango(NumberUtil.formatNumber(a006VO.getNumSotzango(),"###,###"));	// 想定残高
//		        	// 日付をH99.99に編集
//		        	String ankKanym = a006VO.getAnkKanym();
//
//		        	kanryoYM = DateUtil.chgSeirekiToWareki(a006Service.getDate(ankKanym));	// 支払完了年月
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
//		        	//EDIT BY SunPeng 契約照会画面の承認番号対応　20110113---Start
//		        	//注文番号を9999-999999に編集
//		        	/*
//					if(a006VO.getKnjSeido().equals("クレ")||a006VO.getKnjSeido().equals("リース")){
//			        	if(!" ".equals(a006VO.getAnkMouym()) && a006VO.getAnkMouym() !=null){
//			        		kanryoYM = DateUtil.chgSeirekiToWareki(a006Service.getDate(a006VO.getAnkMouym()));	
//				        	a006VO.setAnkTyumonNo(kanryoYM.substring(1,5) + "-" + a006VO.getAnkSeino());// 申込年月
//
//			        	}else{
//			        		a006VO.setAnkTyumonNo("");// 申込年月
//			        	}	
//		        	}else{
//		        		a006VO.setAnkTyumonNo("");// 申込年月
//		        	}
//		        	*/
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
//		        		if (!"1".equals(acctForm.getFlag())) {
//		        			if(!"".equals(StringUtil.nullToBlank((String)request.getSession().getAttribute("ankMouym"))) &&
//		        					!((String)request.getSession().getAttribute("ankMouym")).equals(a006VO.getAnkTyumonNo().substring(0,4))
//		        				){
//		        				iterator.remove();
//		        				continue;
//		        			}
//		        		}
//		        	}else{
//		        		a006VO.setAnkTyumonNo("");//承認番号
//		        	}
//		        	//EDIT BY SunPeng 契約照会画面の承認番号対応　20110113---End
//		        	// MOD BY HUDONG FOR 『SECOND契約内容照会、契約番号表示の件』20100818 START
//		        	// 契約番号表示処理
//		        	
//		        	// 相手先契約番号 ”ankAKeino”の値はNULLの場合、新データと認識する
//		        	if (StringUtil.isBlank(a006VO.getAnkAkeino())) {
//		        		// MOD BY HUDONG FOR 契約番号表示変更 20110301 START
//		        		// 新データの契約番号は　契約番号で表示する
//		        		keino = a006VO.getAnkKeino();
//		        		// MOD BY HUDONG FOR 契約番号表示変更 20110301 END
//			        // 相手先契約番号 ”ankAKeino”の値はNULL以外の場合、旧データと認識する
//		        	} else {
//		        		
//		        		// 旧データの契約番号は　相手先契約営業部コード △相手先契約番号（ANKAKEIEIGCD△ANKAKEINO）で表示する
//		        		keino = StringUtil.nullToBlank(a006VO.getAnkAkeieigcd()) + "　" +a006VO.getAnkAkeino();
//		        	}
//		        	a006VO.setAnkKeino(keino);
//		        	// MOD BY HUDONG FOR 『SECOND契約内容照会、契約番号表示の件』20100818 END
//
//		        	// MOD BY WANGSHUAI FOR 『契約照会画面の契約者名変更』20130221 START
//		        	String org_kiyakuName = a006VO.getKnjKeinam();
//		        	String chg_kiyakuName = a006Service.convertName(a006VO.getKnjKeinam());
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
//		        	// MOD BY WANGSHUAI FOR 『契約照会画面の契約者名変更』20130221 END
		        	
			        // Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする Start
		        	List<CropListVO> corpList= secondService.getCropList(storeCode);
			        if(!UtlElementConverterForNayose.checkCorpNm(corpList,a006VO.getKnjKeinam())) {
			        	a006VO.setCropFlg("0");
			        } else {
			        	a006VO.setCropFlg("1");
			        }
			        
					//既契約引用
					if ("1".equals(acctForm.getFlag()) && "0".equals(a006VO.getCropFlg())) {
						iterator.remove();
						//0件の時エラーを表示しない
						if(items.size() <= 0){
							a006Service.setMessage(MessageConstant.ERR065);
						}
					}
			        // Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする End

		        }
				//DEL 2014/10/23 Jiangmq For light second 既契約API End
		        
		        //ADD BY SunPeng For 契約照会画面の承認番号対応 ---20100113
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
				//ADD BY SunPeng For 契約照会画面の承認番号対応 ---20100113----Start
				}else{
					acctForm.setPageList(null);
					if (!"1".equals(acctForm.getFlag())) {
						a006Service.setMessage(MessageConstant.ERR065);//条件に該当するデータはありません。
					}
				}
				//ADD BY SunPeng For 契約照会画面の承認番号対応 ---20100113----End
			} else {
				//結果リストをnullに設定する
				acctForm.setPageList(null);//				
				//isError
				//if (!"1".equals(acctForm.getFlag())&&!"2".equals(acctForm.getFlag())) {
				// SBK案件「0006100057」対応　BY　HUDONG　START
				// 引用契約照会モードの場合に、0件の時エラーを表示しない
				a006Service.setMessage(MessageConstant.ERR065);			
				
				// SBK案件「0006100057」対応　BY　HUDONG　END
			}
			
			if ("1".equals(acctForm.getFlag())) {
				
				return mapping.findForward("success1");
			}
			logService.updateLog("A006", "契約内容一覧照会", "検索", request);	
		}else if ("DWN".equals(acctForm.getMode())) {
			A006VO a006VO = new A006VO();
			
			// ストアコードを取得
			String storeCode = (String) request.getSession().getAttribute("StoreCode");	
			// 検索条件を取得
			//Add 2014/08/15 Jiangmq For GEA3-SECOND No.6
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
			}else{
				
			}
			
			//Add by sunjiayang for GEA3-SECOND No.8:契約照会画面で、検索条件「ステータス」を追加します 2014/07/29 Start
			a006VO.setContractState((String)request.getSession().getAttribute("contractState"));
			request.getSession().setAttribute("storeListCollectionSelect", acctForm.getStoreListCollectionSelect());
			//Add by sunjiayang for GEA3-SECOND No.8:契約照会画面で、検索条件「ステータス」を追加します 2014/07/29 End
			//Add by Jiangmq for 検索条件「ストア検索」を追加
			a006VO.setSearchStoreCD((String)request.getSession().getAttribute("searchStoreCD"));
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
			
			//既契約引用
			if ("1".equals(acctForm.getFlag())) {
				tableNameList.add(SystemConstant.TB_KEIYAKUNAIYO);
			} else {				
				tableNameList.add(SystemConstant.TB_KEIYAKUNAIYO);				
				//tableNameList.add(SystemConstant.TB_HYOJITAISHOGAIKOKYAKU); テーブルがなくなったため、削除する。SUNP 20100702		
				tableNameList.add(SystemConstant.TB_YUBINNOMASTER);
			}
			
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
			
			if ((items != null) && (items.size() > 0)) {
				//DEL 2014/10/23 Jiangmq For light second 既契約API Start
				Iterator iterator = items.iterator();
				String ankTblName = StringUtil.charRightPadding(SystemConstant.TB_KEIYAKUNAIYO, 8, " ");
				UpdateDateVO updateDateVO = updateDateservice.getAnkTblKsnymdList(ankTblName);
		        while(iterator.hasNext()){
		        	a006VO = (A006VO)iterator.next();
//		        	// 日付をH99.99に編集
//		        	String ankKanym = a006VO.getAnkKanym();
//
//		        	kanryoYM = DateUtil.chgSeirekiToWareki(a006Service.getDate(ankKanym));	// 支払完了年月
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
//		        	//EDIT BY SunPeng 契約照会画面の承認番号対応　20110113---Start
//		        	//注文番号を9999-999999に編集
//		        	/*
//		        	if(a006VO.getKnjSeido().equals("クレ")||a006VO.getKnjSeido().equals("リース")){
//			        	if(!" ".equals(a006VO.getAnkMouym()) && a006VO.getAnkMouym() !=null){
//			        		kanryoYM = DateUtil.chgSeirekiToWareki(a006Service.getDate(a006VO.getAnkMouym()));	
//				        	a006VO.setAnkTyumonNo(kanryoYM.substring(1,5) + "-" + a006VO.getAnkSeino());// 申込年月
//			        	}else{
//			        		a006VO.setAnkTyumonNo("");// 申込年月
//			        	}	
//		        	}else{
//		        		a006VO.setAnkTyumonNo("");// 申込年月
//		        	}
//		        	 */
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
//		        	//EDIT BY SunPeng 契約照会画面の承認番号対応　20110113---End
//
//		        	a006VO.setNumSotzango(a006Service.getSouteiZandaka(a006VO, updateDateVO));            		// 想定残高
//
//		        	a006VO.setNumSotzango(NumberUtil.formatNumber(a006VO.getNumSotzango(),"###,###"));	// 想定残高
//		        	
//		        	// SBK案件「0006100049」対応　BY　HUDONG　START
//		        	a006VO.setNumGetgak(NumberUtil.formatNumber(a006VO.getNumGetgak(),"###,###"));	// 月額にコマンを追加
//		        	a006VO.setNumKeikin(NumberUtil.formatNumber(a006VO.getNumKeikin(),"###,###"));	// 契約金額にコマンを追加
//		        	// SBK案件「0006100049」対応　BY　HUDONG　END
//		        	//月額/支払総額
//		        	if("リース".equals(a006VO.getKnjSeido())){
//		        		a006VO.setMoneyAmt(a006VO.getNumGetgak());	
//		        	}else{
//		        		a006VO.setMoneyAmt(a006VO.getNumKeikin());
//		        	}
//		        	// MOD BY HUDONG FOR 『SECOND契約内容照会、契約番号表示の件』20100818 START
//		        	// 契約番号表示処理
//		        	
//		        	// 相手先契約番号 ”ankAKeino”の値はNULLの場合、新データと認識する
//		        	if (StringUtil.isBlank(a006VO.getAnkAkeino())) {
//		        		// MOD BY HUDONG FOR 契約番号表示変更 20110301 START
//		        		// 新データの契約番号は　契約番号で表示する
//		        		keino = a006VO.getAnkKeino();
//		        		// MOD BY HUDONG FOR 契約番号表示変更 20110301 END
//			        // 相手先契約番号 ”ankAKeino”の値はNULL以外の場合、旧データと認識する
//		        	} else {
//
//		        		// 旧データの契約番号は　相手先契約営業部コード △相手先契約番号（ANKAKEIEIGCD△ANKAKEINO）で表示する
//		        		keino = StringUtil.nullToBlank(a006VO.getAnkAkeieigcd()) + "　" +a006VO.getAnkAkeino();
//		        	}
//		        	a006VO.setAnkKeino(keino);
//		        	// MOD BY HUDONG FOR 『SECOND契約内容照会、契約番号表示の件』20100818 END
//		        	
//		        	// 備考編集
//		        	a006VO.setBiko(a006VO.getAnkKeino());
//	        	
//		        	// MOD BY WANGSHUAI FOR 『契約照会画面の契約者名変更』20130221 START
//		        	String org_kiyakuName = a006VO.getKnjKeinam();
//		        	String chg_kiyakuName = a006Service.convertName(a006VO.getKnjKeinam());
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
//		        	// MOD BY WANGSHUAI FOR 『契約照会画面の契約者名変更』20130221 END
					//DEL 2014/10/23 Jiangmq For light second 既契約API End
		        	
			        // Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする Start
		        	List<CropListVO> corpList= secondService.getCropList(storeCode);
			        if(!UtlElementConverterForNayose.checkCorpNm(corpList,a006VO.getKnjKeinam())) {
			        	a006VO.setCropFlg("0");
			        } else {
			        	a006VO.setCropFlg("1");
			        }
			        
					//既契約引用
					if ("1".equals(acctForm.getFlag()) && "0".equals(a006VO.getCropFlg())) {
						iterator.remove();
					}
			        // Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする
		        }
			}
			// ユーザー名称
			String StoreName = (String) request.getSession().getAttribute("StoreName");
			
			// ユーザー名称 + "様"				
			//StoreName = StoreName + MessagePropertyUtil.getInstance().getPropertyString(MessageConstant.ERR011);
			StoreName = StoreName + "様";				//	      DHC    chenxf  mod    2009.06.16
			StoreName = " "+"("+StoreName+")";
			// 契約内容一覧照会
			//StoreName = MessagePropertyUtil.getInstance().getPropertyString(MessageConstant.ERR009) + StoreName;
			StoreName = SystemConstant.APPNAME_A006 + StoreName;    	//	      DHC    chenxf  mod    2009.06.16
			
			//　明細見出し(※想定残高については約定通り返済された場合としての残高です。)
//			String meisaiTitle = MessagePropertyUtil.getInstance().getPropertyString(MessageConstant.ERR010);
			String meisaiTitle = MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.MSG006);  // chenxf 2009.7.9 mod 定数置換え
			
			CsvExecutorFactory.createCsvWriter(0).executeKeiyaku("A006", items, response,StoreName,para,meisaiTitle);
			
			logService.updateLog("A006", "契約内容一覧照会", "CSVファイル出力", request);
			
			return mapping.findForward("");
		} else if("NUM".equals(acctForm.getMode())||"NEX".equals(acctForm.getMode())||"PRE".equals(acctForm.getMode())) {
			acctForm.setPageCountNum(request.getParameter("pageCountNum"));
			

		}
		// ADD BY JIANGHAORAN 20131125 FOR GU_OPTION START
		else if ("KAIYAKU".equals(acctForm.getMode())) {

			// 検索条件の設定
			A006VO a006VO = acctForm.getA006VO();
			// 環境変量を取得する
			EnvPropertyUtil env = EnvPropertyUtil.getInstance();

			// 表示件数
			acctForm.setMaxRows(SystemConstant.MAXROWS);
			// 選択ボタン表示する
			acctForm.setFlag("1");
			// 解約フラグに"1"を設定する
			acctForm.setKaiFlg("1");

			// テーブル名前のリスト
			List tableNameList = new ArrayList();
			tableNameList.add(SystemConstant.TB_KEIYAKUNAIYO);

			tableFlag = secondService.IsDBEnale(tableNameList);

			// テーブル利用可能の場合
			List items = null;
			if (tableFlag == 1) {
				// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/10/06 Start
				if(StringUtil.isNotEmpty(applicantKanaNM)){
					applicantKanaNM = java.net.URLDecoder.decode(applicantKanaNM, "utf-8");
					a006VO.setKnjKenkeinam(applicantKanaNM);
				} else {
					a006VO.setKnjKenkeinam("");
				}
				if(StringUtil.isNotEmpty(syakukinmuKana)){
					syakukinmuKana = java.net.URLDecoder.decode(syakukinmuKana, "utf-8");
					a006VO.setSyakukinmuKana(syakukinmuKana);
				} else {
					a006VO.setSyakukinmuKana("");
				}
				// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/10/06 End
				a006VO.setStoreCode((String) request.getSession().getAttribute("StoreCode"));
				//ADD 20140416 Jiangmq For GEA3-SECOND No.15,16,30の仕様変更
				a006VO.setAnkKanym(DateUtil.getWithdrawalDateYYYYMM().getHikiOtoshimonth01YYYYMM());
				// UN2M025から解約情報を取得する
				items = a006Service.getKaiyaku(a006VO);
			}// テーブル利用不可能能の場合
			else if (tableFlag == 0) {
				return mapping.findForward("dbUnable");
			}

			// 検索条件と一致なデータがある場合
			if ((items != null) && (items.size() > 0)) {
				Iterator iterator = items.iterator();

				String ankTblName = StringUtil.charRightPadding(SystemConstant.TB_KEIYAKUNAIYO, 8, " ");

				UpdateDateVO updateDateVO = updateDateservice.getAnkTblKsnymdList(ankTblName);
				while (iterator.hasNext()) {
					a006VO = (A006VO) iterator.next();
					// 金額を999,999に編集
					if ("0".equals(a006VO.getNumGetgak())) {
						// 月額を設定する
						a006VO.setNumGetgak(""); 
					} else {
						// 月額を設定する
						a006VO.setNumGetgak(NumberUtil.formatNumber(a006VO.getNumGetgak(), "###,###"));
					}
					// 想定残高を設定する
					a006VO.setNumSotzango(a006Service.getSouteiZandaka(a006VO, updateDateVO));

					// 申込金額
					String aplAmt = request.getParameter("aplAmt");
					// 「選択」ボタンの制御
					setSelBtnFlg(a006VO, aplAmt);

					if ("0".equals(a006VO.getNumKeikin())) {
						// 契約金額に""を設定する
						a006VO.setNumKeikin(""); 
					} else {
						// 契約金額を設定する
						a006VO.setNumKeikin(NumberUtil.formatNumber(a006VO.getNumKeikin(), "###,###"));
					}

					// 想定残高を設定する
					a006VO.setNumSotzango(NumberUtil.formatNumber(a006VO.getNumSotzango(), "###,###")); 

					// 日付をH99.99に編集
					String ankKanym = a006VO.getAnkKanym();

					// 支払完了年月を取得する
					kanryoYM = DateUtil.chgSeirekiToWareki(a006Service.getDate(ankKanym)); 

					if (kanryoYM == null) {
						a006VO.setAnkKanym("");
					} else if (kanryoYM.length() < 5) {
						a006VO.setAnkKanym(kanryoYM);
					} else {
						a006VO.setAnkKanym(kanryoYM.substring(0, 3) + "." + kanryoYM.substring(3, 5));
					}

					// 郵便番号を999-9999に編集
					zipno = a006VO.getAnkZipno();

					if (zipno == null) {
						a006VO.setAnkZipno("");
					} else if (zipno.length() < 3) {
						a006VO.setAnkZipno(zipno);
					} else {
						a006VO.setAnkZipno(zipno.substring(0, 3) + "-" + zipno.substring(3));
					}
					// 申込日≠ブランク かつ 整理番号≠ブランクの場合
					if (StringUtil.isNotEmpty(a006VO.getAnkMouym()) && StringUtil.isNotEmpty(a006VO.getAnkSeino())) {
						// 旧契約の場合:承認番号＝申込日の和暦のYYMM－整理番号
						if (StringUtil.isNotEmpty(a006VO.getAnkAkeieigcd())
								&& StringUtil.isNotEmpty(a006VO.getAnkAkeino())) {
							kanryoYM = DateUtil.chgSeirekiToWareki(Integer.parseInt(a006VO.getAnkMouym()));
							// 承認番号を設定する
							a006VO.setAnkTyumonNo(kanryoYM.substring(1, 5) + "-" + a006VO.getAnkSeino());
							// 新契約の場合:承認番号＝申込日の西暦の下二桁YYMM整理番号
						} else {
							// 承認番号を設定する
							a006VO.setAnkTyumonNo(a006VO.getAnkMouym().substring(2, 6) + a006VO.getAnkSeino());
						}
					} else {
						// 承認番号に""を設定する
						a006VO.setAnkTyumonNo("");
					}
					
					// 契約番号（引数）処理
					a006VO.setAnkKeino_p(a006VO.getAnkKeino());
					
					// 契約番号表示処理
					// 相手先契約番号 ”ankAKeino”の値はNULLの場合、新データと認識する
					if (StringUtil.isBlank(a006VO.getAnkAkeino())) {
						// 新データの契約番号は 契約番号で表示する
						keino = a006VO.getAnkKeino();
						// 相手先契約番号 ”ankAKeino”の値はNULL以外の場合、旧データと認識する
					} else {

						// 旧データの契約番号は 相手先契約営業部コード
						// △相手先契約番号（ANKAKEIEIGCD△ANKAKEINO）で表示する
						keino = StringUtil.nullToBlank(a006VO.getAnkAkeieigcd()) + "　" + a006VO.getAnkAkeino();
					}
					a006VO.setAnkKeino(keino);
					String org_kiyakuName = a006VO.getKnjKeinam();
					String chg_kiyakuName = a006Service.convertName(a006VO.getKnjKeinam());

					// 法人個人区分（ankkohokbn） ０，１ の場合 契約者名（knjkeinam）を表示
					// (社内と社外、契約者名編集なし)
					if ("0".equals(a006VO.getAnkKohokbn()) || "1".equals(a006VO.getAnkKohokbn())) {
						a006VO.setKnjKeinam(org_kiyakuName);
						// 法人個人区分（ankkohokbn） ２ の場合で、かつ 契約者名表示区分(ankkeinamkbn) が
						// ２ の場合 屋号（knjyago）を表示 (社内と社外)
					} else if ("2".equals(a006VO.getAnkKohokbn()) && "2".equals(a006VO.getAnkKeinamkbn())) {
						a006VO.setKnjKeinam(StringUtil.nullToBlank(a006VO.getKnjYago()));
						// 法人個人区分（ankkohokbn） ２ の場合で、かつ 契約者名表示区分(ankkeinamkbn) が
						// １ の場合
					} else if ("2".equals(a006VO.getAnkKohokbn()) && "1".equals(a006VO.getAnkKeinamkbn())) {
						a006VO.setKnjKeinam(chg_kiyakuName);
						// 法人個人区分（ankkohokbn） ３ の場合で、かつ 契約者名表示区分(ankkeinamkbn) が
						// ２ の場合 屋号（knjyago）を表示 (社内と社外)
					} else if ("3".equals(a006VO.getAnkKohokbn()) && "2".equals(a006VO.getAnkKeinamkbn())) {
						a006VO.setKnjKeinam(StringUtil.nullToBlank(a006VO.getKnjYago()));
						// 法人個人区分（ankkohokbn） ３ の場合で、かつ 契約者名表示区分(ankkeinamkbn) が
						// １ の場合
					} else if ("3".equals(a006VO.getAnkKohokbn()) && "1".equals(a006VO.getAnkKeinamkbn())) {
						a006VO.setKnjKeinam(chg_kiyakuName);
					}

				}

				// テーブル更新日付を取得
				acctForm.setAnkTblksnymd(DateUtil.getDateString(updateDateVO.getAnkTblKsnymd(), FastDateFormat.LONG));

				PagedListHolder itemList = new PagedListHolder(items);
				// 画面一覧対象の設定
				acctForm.setPageList(itemList);
				acctForm.setPageSize(String.valueOf(acctForm.getMaxRows()));
				acctForm.setMinPageNum("1");
				acctForm.setPageCountNum("1");
				// 最大検索件数は0である場合
				if (acctForm.getMaxRows() == 0) {
					// 「検索件数 < 10」の場合
					if (items.size() % env.getPropertyInt("DEFAULT_PAGE_MAX_ROW") == 0) {
						acctForm.setMaxPageCount(String.valueOf(items.size()
								/ env.getPropertyInt("DEFAULT_PAGE_MAX_ROW")));
						// 「検索件数 >= 10」の場合
					} else {
						acctForm.setMaxPageCount(String.valueOf(items.size()
								/ env.getPropertyInt("DEFAULT_PAGE_MAX_ROW") + 1));
					}
					// 最大検索件数は０以外場合
				} else {
					// 検索件数 < 最大検索件数の場合
					if (items.size() % acctForm.getMaxRows() == 0) {
						acctForm.setMaxPageCount(String.valueOf(items.size() / acctForm.getMaxRows()));
						// 検索件数 >= 最大検索件数の場合
					} else {
						acctForm.setMaxPageCount(String.valueOf(items.size() / acctForm.getMaxRows() + 1));
					}
				}
				// 「総ページ数 <= 5」の場合
				if (Integer.valueOf(acctForm.getPagesCount()) <= 5) {
					acctForm.setMaxPageNum(String.valueOf(Integer.valueOf(acctForm.getPagesCount()) + 1));
					// 「総ページ数 > 5」の場合
				} else {
					acctForm.setMaxPageNum("6");
				}
				acctForm.setKnjKenkeinamFlg(applicantKanaNM);
			} else {
				// 結果リストをnullに設定する
				acctForm.setPageList(null);//
				a006Service.setMessage(MessageConstant.ERR114);
			}
		}
		// ADD BY JIANGHAORAN 20131125 FOR GU_OPTION END
		
		if ("1".equals(acctForm.getFlag())) {
			return mapping.findForward("success1");
		}
		
		return mapping.findForward("success");
	}
	
	private String kanryoNengetsuHenkan (String kanryoNengetsu){
		String kanryoNengetsuValue = null;
		if (kanryoNengetsu != null && !"".equals(kanryoNengetsu.trim())) {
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
// ADD BY SunPeng For 「満了予定時期」に条件追加対応 ---2010/7/15--Start
			case 7:
				kanryoNengetsuValue = "２年以内";
				break;
			case 8:
// ADD BY SunPeng For 「満了予定時期」に条件追加対応 ---2010/7/15--End
				kanryoNengetsuValue = "完了分(過去３年分)";
				break;
			}
		}
		
		return kanryoNengetsuValue;
	}
	
	private void setCts(A006Form acctForm, HttpServletRequest request) {
		A006Service a006Service = (A006Service)getService("A006_SERVICE", request);
		
		// 画面のプルダウン項目はCTSにより設定され
		// 完了予定月
		acctForm.setKanryoNengetsuCollectionSelect(a006Service.convertSelectCollection(((SystemInfoService)getService("SYS_INFO_SERVICE", request)).getALLElements(SystemConstant.LIST_KANRYONENGETSU)));
		
		//都道府県
		//acctForm.setKnjTdkanjiCollectionSelect(((SystemInfoService)getService("SYS_INFO_SERVICE", request)).getALLElements(SystemConstant.LIST_KNJTDKANJI));
		acctForm.setKnjTdkanjiCollectionSelect(((SystemInfoService)getService("SYS_INFO_SERVICE", request)).getKnjtdkanjiList());
		
		//ADD 2014/03/26 Jiangmq For 契約照会画面で、検索条件「ステータス」を追加します Start
		//ステータス
		acctForm.setStateListCollectionSelect(((SystemInfoService)getService("SYS_INFO_SERVICE", request)).getStateListForContractSearch());
		//ADD 2014/03/26 Jiangmq For 契約照会画面で、検索条件「ステータス」を追加します End
		
		//ストア検索
		acctForm.setStoreListCollectionSelect(((SystemInfoService)getService("SYS_INFO_SERVICE", request)).getAllCompanyStoresByStoreCode((String) request.getSession().getAttribute("StoreCode")));
	}
	
	//DEL 2014/10/23 Jiangmq For light second 既契約API Start
//	/*
//	 * 日付を文字列を元に設定する
//	 */
//	private int getDate(String ankKanym) {
//		
//		// 日付を保持します
//        GregorianCalendar calendar = new GregorianCalendar();
//        
//    	if (ankKanym == null || "".equals(ankKanym)) {
//    		
//    		// 年を設定します。
//            calendar.set(Calendar.YEAR, 0);
//
//    		// 月を設定します。
//            calendar.set(Calendar.MONTH, 0 - 1);
//            
//            // 日を設定します。
//            calendar.set(Calendar.DAY_OF_MONTH, 10);
//    	
//    	} else if (ankKanym.length() <= 2) {
//    		
//    		int year = Integer.parseInt(ankKanym);
//
//    		// 年を設定します。
//            calendar.set(Calendar.YEAR, year);
//
//    		// 月を設定します。
//            calendar.set(Calendar.MONTH, 0 - 1);
//            
//            // 日を設定します。
//            calendar.set(Calendar.DAY_OF_MONTH, 10);
//    		
//    	} else {
//    		
//    		int length = ankKanym.length( );
//    		
//    		int year = Integer.parseInt(ankKanym.substring(0, length-2));
//    		
//    		int month = Integer.parseInt(ankKanym.substring(length-2));
//
//    		// 既に２桁年の範囲外ならそのままとする
//            if (year >= 0 && year < 100) {
//            	
//            	// ３桁以下ならしきい値で区切って４桁に変換
//            	if (year < 50) {
//            		
//            		year = year + 2000;
//            		
//            	} else {
//            		
//            		year = year + 1900;
//            		
//            	}
//            	
//            }
//            
//            // 年を設定します。
//            calendar.set(Calendar.YEAR, year);
//
//    		// 月を設定します。
//            calendar.set(Calendar.MONTH, month - 1);
//            
//            // 日を設定します。
//            calendar.set(Calendar.DAY_OF_MONTH, 10);
//            	
//    	}
//        
//        int month = calendar.get(Calendar.MONTH) + 1;
//        
//        return Integer.parseInt("" + calendar.get(Calendar.YEAR) + StringUtil.zeroPadding(""+month,2) + calendar.get(Calendar.DATE));
//			
//	}	
////	ADD BY SunPeng For 想定残高計算方法変更対応 -2010/7/23--Start
//	 /** 
//     * 日付により、適切な想定残高を取得する
//     * ①：ダミー日付
//     * ②：ダミー日付+1日の年月＋支払日
//     * ①＜②の場合：想定残高（前）を移送する。
//     * ①≧②の場合：想定残高（後）を移送する。       
//     *  @return 想定残高
//     */
////	ADD BY SunPeng For 想定残高計算方法変更対応 -2010/7/23--End
//	private String getSouteiZandaka(A006VO a006VO, UpdateDateVO updateDateVO) {
//		
//		//int numSotzanzen = Integer.valueOf(a006VO.getNumSotzanzen());
//		Long numSotzanzen = Long.valueOf(a006VO.getNumSotzanzen());
//        if (a006VO.getNumSotzanzen() == null || "".equals(a006VO.getNumSotzanzen())) {
//        	
//        	numSotzanzen = 0L;
//        	
//        }
//        
//        long souteiZan = numSotzanzen;
//        if (updateDateVO.getAnkTblKsnymd() != null && updateDateVO.getAnkTblKsnymd().length() == 8) {
////        	ADD BY SunPeng For 想定残高計算方法変更対応 -2010/7/23--Start
///*        	
//        	int updatebi = Integer.parseInt(updateDateVO.getAnkTblKsnymd().substring(6,8));
//
////        	GregorianCalendar today = new GregorianCalendar();		//      DHC    chenxf  del    2009.06.10
//        	
////          today.setTime(new Date());								//      DHC    chenxf  del    2009.06.10
//            
//            //APPサーバ日付とバッチの処理日とずれる場合があるため
//    		// 当月最大日 ->DB更新日より算出（UN2DBA.UN2M203.ANKTBLKSNYMD）                DHC    chenxf  mod    2009.06.10
////          int lastDate = today.getActualMaximum(Calendar.DAY_OF_MONTH);
//            int lastDate = DateUtil.createCalender(updateDateVO.getAnkTblKsnymd()).getActualMaximum(Calendar.DATE);
//            
//            int ankShihabi ;
//            
//            if ("".equals(a006VO.getAnkShihabi())||a006VO.getAnkShihabi()==null){
//            	ankShihabi =1;
//            }else{
//            	ankShihabi = Integer.valueOf(a006VO.getAnkShihabi());
//            }
//	        
//	        int shiharaibi = (ankShihabi <= lastDate) ? ankShihabi : lastDate;
//
//	        if (updateDateVO.getAnkksnJob().equals("USDB0612")) {
//	        	//updatebiが１日の場合は、shiharaibiが大きい場合の以外とは、shiharaibi＝1日のみがあり得る
//	           if (updatebi >= shiharaibi && updatebi == 1) {
//	        	   
//	                //souteiZan = Integer.valueOf(a006VO.getNumSotzango());
//	                souteiZan = Long.valueOf(a006VO.getNumSotzango());	              
//	           }
//	           
//	        } else {
//	        	
//	           if (updatebi >= shiharaibi ) {
//	        	   
//	        	   //souteiZan = Integer.valueOf(a006VO.getNumSotzango());
//	        	   souteiZan = Long.valueOf(a006VO.getNumSotzango());	        	  
//	           }
//	           
//	        }
//*/        	
//        	int updatebi = Integer.parseInt(updateDateVO.getAnkTblKsnymd());
//        	int hikakubi = Integer.parseInt(DateUtil.addDay(updateDateVO.getAnkTblKsnymd(),1).substring(0,6) + a006VO.getAnkShihabi());
//        	//OTRにより、更新したダミー日付≧ダミー日付＋１日の年月＋支払日の場合、想定残高は（後）でセットする。
//        	if(updatebi >= hikakubi){
//        		//souteiZan = Integer.valueOf(a006VO.getNumSotzango());
//        		souteiZan = Long.valueOf(a006VO.getNumSotzango());
//        	}
////    		ADD BY SunPeng For 想定残高計算方法変更対応 -2010/7/23--End
//        }
//        
//        return "" + souteiZan;
//        
//	}
//    /**
//     *  契約内容一覧照会の 検索条件 を扱うクラス
//     * 
//     */
//	private  String convertName(String strName){
//			
//			
//		char[] chars = strName.toCharArray();
//		for(int i = 0;i<chars.length;i++)
//		{
//			if(chars[i]=='　'){
//				String[] fruit = strName.split("　");
//				strName = fruit[0] + "　様";
//				return strName;
//			}
//		}	
//		
//		float intLength=0;
//		float fltLength =0;
//		 
//		intLength = strName.length();	
//		intLength = intLength/2;
//		fltLength =   (float)(Math.round(intLength*1))/1;
//		
//		strName = (String) strName.subSequence(0,(int)fltLength);
//		strName = strName + "　様";
//		return strName;
//			
//	}
	//DEL 2014/10/23 Jiangmq For light second 既契約API End
	
	// ADD BY JIANGHAORAN 20131125 FOR GU_OPTION START
	/**
	 * 「選択」ボタン制御処理
	 * 
	 * @param a006VO
	 * @param aplAmt
	 */
	private void setSelBtnFlg(A006VO a006VO, String aplAmt) {
		if (SystemConstant.STR_DEFAULT.equals(a006VO.getCloseFlg())) {
			// "01"を設定する
			a006VO.setSelBtnFlg(SystemConstant.GU_KAIYAKU_KB_01);
		} else {

			double aplAmt1 = 0;
			
			double numSotzango = 0;

			if (NumberUtil.isNumber(aplAmt) && NumberUtil.isNumber(a006VO.getNumSotzango())) {
				// 契約金額を取得する
				aplAmt1 = Double.parseDouble(aplAmt);
				// 想定残高を取得する
				numSotzango = Double.parseDouble(a006VO.getNumSotzango());
			}

			// 想定残高/契約金額 > 0.5 の場合
			if (Math.ceil(numSotzango / aplAmt1 * 10) > 5) {
				// "02"を設定する
				a006VO.setSelBtnFlg(SystemConstant.GU_KAIYAKU_KB_02);
				// 0:解約不可
				a006VO.setCloseFlg(SystemConstant.STR_DEFAULT);
			}
		}
	}
	// ADD BY JIANGHAORAN 20131125 FOR GU_OPTION END
}
