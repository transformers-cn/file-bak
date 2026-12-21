package jp.co.gesc.second.service.impl;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.List;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.util.StringCheck;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.UtlElementConverterForNayose;
import jp.co.gesc.base.valueobject.BaseCTSVO;
import jp.co.gesc.second.dao.A006Dao;
import jp.co.gesc.second.service.A006Service;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.service.UpdateDateService;
import jp.co.gesc.second.valueobject.A006SubVO;
import jp.co.gesc.second.valueobject.A006SumVO;
import jp.co.gesc.second.valueobject.A006VO;
import jp.co.gesc.second.valueobject.CropListVO;
import jp.co.gesc.second.valueobject.EOTGridBukkennListVO;
import jp.co.gesc.second.valueobject.EOTGridKeiyakuListVO;
import jp.co.gesc.second.valueobject.EOTGridListVO;
import jp.co.gesc.second.valueobject.UpdateDateVO;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
*
* File Name: A006ServiceImpl.java (契約内容照会サービス実装)
*　　　　 
* Created: 2008/7/8
* Original Author: AiHui(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/04/15 01:18:32 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/8		AiHui		新規作成
*	1.1		2010/7/15		SunPeng		「満了予定時期」に条件追加対応
*	1.2		2011/01/13		SunPeng		契約照会画面の承認番号対応
*	1.3		2013/01/21		SunJiaYang	サーバのチェックメッセジー内容表示位置調整
*	1.4		2013/06/21		SunJiaYang	S0130002 本店集計
*	1.5		2013/11/25		JiangHaoRan	 GU_OPTION
*	1.6		2014/10/23		Jiangmq		light second 既契約API
**/
public class A006ServiceImpl  extends BaseBusinessServiceImpl implements A006Service {
	
	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	
	private A006Dao a006Dao;
	
	
	private SimpleDateFormat sdfNengetsu = new SimpleDateFormat("yyyyMM");
	
	// 月数
	int month;
	
	//ADD 2014/10/23 Jiangmq For light second 既契約API Start
	private UpdateDateService updateDateservice;
	
	private SecondService secondService;
	
	public UpdateDateService getUpdateDateservice() {
		return updateDateservice;
	}
	
	public void setUpdateDateservice(UpdateDateService updateDateservice) {
		this.updateDateservice = updateDateservice;
	}
	
	public SecondService getSecondService() {
		return secondService;
	}

	public void setSecondService(SecondService secondService) {
		this.secondService = secondService;
	}
	//ADD 2014/10/23 Jiangmq For light second 既契約API End

	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param a006VO
	 * @param mode
	 * @return List
	 */
	//MOD 2014/10/23 Jiangmq For light second 既契約API
	public List getSerachList(A006VO a006VO, String mode) throws Exception {
		
		//ADD 2014/10/23 Jiangmq For light second 既契約API Start
		if (!"DWN".equals(mode)) {
			if(a006VO.getAnkTyumonNo()!=null&&!"".equals(a006VO.getAnkTyumonNo())&&a006VO.getAnkTyumonNo().getBytes().length == 10){	
				a006VO.setAnkMouym(a006VO.getAnkTyumonNo().substring(0, 4));
				a006VO.setAnkSeino(a006VO.getAnkTyumonNo().substring(4));
			}else{
				a006VO.setAnkMouym("");
				a006VO.setAnkSeino("");
			}
			a006VO.setAnkKentelno(a006VO.getAnkTelno1() + a006VO.getAnkTelno2() + a006VO.getAnkTelno3());
		}
		//ADD 2014/10/23 Jiangmq For light second 既契約API End
		// 指定された値により
		if (a006VO.getKanryoNengetsu() != null && !"".equals(a006VO.getKanryoNengetsu().trim())) {
			switch(Integer.parseInt(a006VO.getKanryoNengetsu())){
			
			case 3:						// ２ヶ月以内分
				// 指定月数を決定
				month = 2;
				break;
			case 4:						// ３ヶ月以内分
				// 指定月数を決定
				month = 3;
				break;
			case 5:						// 半年以内分
				// 指定月数を決定
				month = 6;
				break;
			case 6:						// １年以内分
				// 指定月数を決定
				month = 12;
				break;
	//Add by SunPeng For 「満了予定時期」に条件追加対応 --2010/7/15-Start
			case 7:						// ２年以内分
				// 指定月数を決定
				month = 24;
				break;
	//Add by SunPeng For 「満了予定時期」に条件追加対応 --2010/7/15-End
			default:	// その他
				// 何にもしない
			}
		}
		// 現在日付を取得
		Calendar cal = Calendar.getInstance();
		// 日付を年月文字列に
		a006VO.setNengetsu(sdfNengetsu.format(cal.getTime()));
		// 現在日付のクローンを作成
		Calendar calClone = (Calendar)cal.clone();
		calClone.add(Calendar.MONTH, month-1);
		
		a006VO.setZennengetsu(sdfNengetsu.format(calClone.getTime()));
		// 検索用の契約名称
		a006VO.setKensakuKeiyakusyaName(a006VO.getKensakuKeiyakusyaName());
		//検索用注文番号作成
//		if(!"".equals(a006VO.getAnkMouym()) && a006VO.getAnkMouym()!=null && !"".equals(a006VO.getAnkSeino()) && a006VO.getAnkSeino()!=null&&
//				chkHankakuSuuji(a006VO.getAnkMouym())){
		if(!StringUtil.isEmpty(a006VO.getAnkMouym()) && !StringUtil.isEmpty(a006VO.getAnkSeino())) {
			if (StringCheck.isNumberCheck(a006VO.getAnkMouym())) {//共通化対応　Mod chenxf 2009/11/10

				if(a006VO.getAnkMouym().getBytes().length == 4&&
						Integer.parseInt(a006VO.getAnkMouym().substring(2,4)) <= 12 &&
						Integer.parseInt(a006VO.getAnkMouym().substring(0,2)) > 0){
		
					 String strAnkMosym = String.valueOf(DateUtil.chgWarekiToSeireki(Integer.parseInt(a006VO.getAnkMouym())+"01","H"));
				    //EDIT BY SunPeng 契約照会画面の承認番号対応　20110113---Start
				    //a006VO.setAnkMouym(strAnkMosym.substring(0,6));
				    a006VO.setAnkMouymWa(strAnkMosym.substring(0,6));
				    //EDIT BY SunPeng 契約照会画面の承認番号対応　20110113---End
				}
			}
			//EDIT BY SunPeng 契約照会画面の承認番号対応　20110113
			a006VO.setAnkMouymSei("20" + a006VO.getAnkMouym());
		} else if("".equals(a006VO.getAnkMouym()) && !"".equals(a006VO.getAnkSeino())&&a006VO.getAnkMouym().getBytes().length == 6){

			a006VO.setAnkSeino(a006VO.getAnkSeino() + "1");
		}
		
		List<A006SumVO> a006SumVOList = a006Dao.getSerachList(a006VO);
		
		//ADD 2014/10/23 Jiangmq For light second 既契約API Start
		List<A006VO> a006voList = editKeiyakuAndBukkenList(a006SumVOList);
		
		String kanryoYM;
		String zipno;
		String keino;
		String storeCode = a006VO.getStoreCode();
		
		if ((a006voList != null) && (a006voList.size() > 0)) {
			Iterator iterator = a006voList.iterator();
			
			String ankTblName = StringUtil.charRightPadding(SystemConstant.TB_KEIYAKUNAIYO, 8, " ");
			
			UpdateDateVO updateDateVO = updateDateservice.getAnkTblKsnymdList(ankTblName);
	        while(iterator.hasNext()){

	        	a006VO = (A006VO)iterator.next();
	        	if (!"DWN".equals(mode)) {
		        	// 金額を999,999に編集
		        	if ("0".equals(a006VO.getNumGetgak())) {
		        		
		        		a006VO.setNumGetgak("");			// 月額
		        		
		        	} else {
		        		
		        		a006VO.setNumGetgak(NumberUtil.formatNumber(a006VO.getNumGetgak(),"###,###"));			// 月額
		        		
		        	}
		        	
		        	if ("0".equals(a006VO.getNumKeikin())) {
		        		
		        		a006VO.setNumKeikin("");	// 契約金額
		        		
		        	} else {
		        		
		        		a006VO.setNumKeikin(NumberUtil.formatNumber(a006VO.getNumKeikin(),"###,###"));	// 契約金額
		        		
		        	}
	        	} else {
		        	// SBK案件「0006100049」対応　BY　HUDONG　START
		        	a006VO.setNumGetgak(NumberUtil.formatNumber(a006VO.getNumGetgak(),"###,###"));	// 月額にコマンを追加
		        	a006VO.setNumKeikin(NumberUtil.formatNumber(a006VO.getNumKeikin(),"###,###"));	// 契約金額にコマンを追加
		        	// SBK案件「0006100049」対応　BY　HUDONG　END
		        	//月額/支払総額
		        	if("リース".equals(a006VO.getKnjSeido())){
		        		a006VO.setMoneyAmt(a006VO.getNumGetgak());	
		        	}else{
		        		a006VO.setMoneyAmt(a006VO.getNumKeikin());
		        	}
	        	}
	        	
	        	a006VO.setNumSotzango(this.getSouteiZandaka(a006VO, updateDateVO));            // 想定残高
	        	
	        	a006VO.setNumSotzango(NumberUtil.formatNumber(a006VO.getNumSotzango(),"###,###"));		// 想定残高
	        	// 日付をH99.99に編集
	        	String ankKanym = a006VO.getAnkKanym();

	        	kanryoYM = DateUtil.chgSeirekiToWareki(this.getDate(ankKanym));	// 支払完了年月
	        	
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
	        	//EDIT BY SunPeng 契約照会画面の承認番号対応　20110113---Start
	        	//注文番号を9999-999999に編集
	        	/*
				if(a006VO.getKnjSeido().equals("クレ")||a006VO.getKnjSeido().equals("リース")){
                            
		        	if(!"".equals(a006VO.getAnkMouym()) && a006VO.getAnkMouym() !=null){
                            
		        		kanryoYM = DateUtil.chgSeirekiToWareki(this.getDate(a006VO.getAnkMouym()));	
			        	a006VO.setAnkTyumonNo(kanryoYM.substring(1,5) + "-" + a006VO.getAnkSeino());// 申込年月
                            
		        	}else{
		        		a006VO.setAnkTyumonNo("");// 申込年月
		        	}	
	        	}else{
	        		a006VO.setAnkTyumonNo("");// 申込年月
	        	}
	        	 */
	        	//申込日≠ブランク　かつ　整理番号≠ブランクの場合
	        	if(!"".equals(a006VO.getAnkMouym()) && a006VO.getAnkMouym() !=null && !"".equals(a006VO.getAnkSeino()) 
	        	   && a006VO.getAnkSeino() !=null){
	        		//旧契約の場合:承認番号＝申込日の和暦のYYMM－整理番号
	        		if(!"".equals(a006VO.getAnkAkeieigcd()) && a006VO.getAnkAkeieigcd() !=null && !"".equals(a006VO.getAnkAkeino()) 
	 		        	   && a006VO.getAnkAkeino() !=null){
				        kanryoYM = DateUtil.chgSeirekiToWareki(Integer.parseInt(a006VO.getAnkMouym()));
				        a006VO.setAnkTyumonNo(kanryoYM.substring(1,5) + "-" + a006VO.getAnkSeino());// 承認番号
	        		//新契約の場合:承認番号＝申込日の西暦の下二桁YYMM整理番号
	        		}else{
	        			a006VO.setAnkTyumonNo(a006VO.getAnkMouym().substring(2,6) + a006VO.getAnkSeino());// 承認番号
	        		}
	        	}else{
	        		a006VO.setAnkTyumonNo("");//承認番号
	        	}
	        	//EDIT BY SunPeng 契約照会画面の承認番号対応　20110113---End

	        	// MOD BY HUDONG FOR 『SECOND契約内容照会、契約番号表示の件』20100818 START
	        	// 契約番号表示処理
	        	
	        	// 相手先契約番号 ”ankAKeino”の値はNULLの場合、新データと認識する
	        	if (StringUtil.isBlank(a006VO.getAnkAkeino())) {
	        		// MOD BY HUDONG FOR 契約番号表示変更 20110301 START
	        		// 新データの契約番号は　契約番号で表示する
	        		keino = a006VO.getAnkKeino();
	        		// MOD BY HUDONG FOR 契約番号表示変更 20110301 END
		        // 相手先契約番号 ”ankAKeino”の値はNULL以外の場合、旧データと認識する
	        	} else {
	        		
	        		// 旧データの契約番号は　相手先契約営業部コード △相手先契約番号（ANKAKEIEIGCD△ANKAKEINO）で表示する
	        		keino = StringUtil.nullToBlank(a006VO.getAnkAkeieigcd()) + "　" +a006VO.getAnkAkeino();
	        	}
	        	a006VO.setAnkKeino(keino);
	        	// MOD BY HUDONG FOR 『SECOND契約内容照会、契約番号表示の件』20100818 END

	        	
	        	// MOD BY WANGSHUAI FOR 『契約照会画面の契約者名変更』20130221 START
	        	String org_kiyakuName = a006VO.getKnjKeinam();
	        	String chg_kiyakuName = convertName(a006VO.getKnjKeinam());
	        			        	
	        	// 法人個人区分（ankkohokbn）　　０，１ の場合　契約者名（knjkeinam）を表示 (社内と社外、契約者名編集なし)
	        	if ("0".equals(a006VO.getAnkKohokbn()) || "1".equals(a006VO.getAnkKohokbn())) {
	        		a006VO.setKnjKeinam(org_kiyakuName);		        		
	        	// 法人個人区分（ankkohokbn）　　２ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が ２ の場合　屋号（knjyago）を表示 (社内と社外)	
	        	} else if ("2".equals(a006VO.getAnkKohokbn()) && "2".equals(a006VO.getAnkKeinamkbn())) {
	        		a006VO.setKnjKeinam(StringUtil.nullToBlank(a006VO.getKnjYago()));		        		
	        	// 法人個人区分（ankkohokbn）　　２ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が １ の場合	
	        	} else if ("2".equals(a006VO.getAnkKohokbn()) && "1".equals(a006VO.getAnkKeinamkbn())) {
	        		a006VO.setKnjKeinam(chg_kiyakuName);		        	
	        	// 法人個人区分（ankkohokbn）　　３ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が ２ の場合　屋号（knjyago）を表示 (社内と社外)
	        	} else if ("3".equals(a006VO.getAnkKohokbn()) && "2".equals(a006VO.getAnkKeinamkbn())) {
	        		a006VO.setKnjKeinam(StringUtil.nullToBlank(a006VO.getKnjYago()));		        		
	        	// 法人個人区分（ankkohokbn）　　３ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が １ の場合		        		
	        	} else if ("3".equals(a006VO.getAnkKohokbn()) && "1".equals(a006VO.getAnkKeinamkbn())) {
	        		a006VO.setKnjKeinam(chg_kiyakuName);
	        	}
	        	// MOD BY WANGSHUAI FOR 『契約照会画面の契約者名変更』20130221 END
	        }
			
		}
		
		return a006voList;
		//ADD 2014/10/23 Jiangmq For light second 既契約API End
	}
	/**
	 * @param dataBean
	 * @return 0/1 正常/エァー 
	 * @throws Exception
	 */
	public String checkErrorInput(A006VO dataBean) throws Exception {
		String flag = "0";
		// SBK案件「0006100057」対応　BY　HUDONG　START
		// 引用契約照会モードのバリデーションチェック
		if ("1".equals(dataBean.getFlag())) {
			//検索用法人名 桁数チェック （0桁以上60桁以下入力チェック）
//			if (dataBean.getKnjKenkeinam() != null && dataBean.getKnjKenkeinam().getBytes().length > SystemConstant.MAX_KENSAKUKEIYAKUSYANAME) {
			if (StringUtil.isNotEmpty(dataBean.getKnjKenkeinam())) { //共通化対応　Mod chenxf 2009/11/10
//				if (!checkZenKanaCharacter(dataBean.getKnjKenkeinam(), SystemConstant.STRMSG_KENSAKUKEIYAKUSYANAME)) {
				// EDIT BY JiangYun FOR　ITO段階でUN2M025のKNJKENKEINAMは半角データとなるので、下記全角判断を外す 2010/05/19 START
				//if (!StringCheck.isZenKanaCheck(dataBean.getKnjKenkeinam())){ //共通化対応　Mod chenxf 2009/11/10
				//	addBusinessMessage(MessageConstant.ERR019, new String[]{SystemConstant.STRMSG_KENSAKUKEIYAKUSYANAME});
				//	flag = "1";
				//}
				// EDIT BY JiangYun FOR　ITO段階でUN2M025のKNJKENKEINAMは半角データとなるので、下記全角判断を外す 2010/05/19 END
				if (dataBean.getKnjKenkeinam().getBytes().length > SystemConstant.MAX_KENSAKUKEIYAKUSYANAME) {
					addBusinessMessage(MessageConstant.ERR014, new String[]{SystemConstant.STRMSG_KENSAKUKEIYAKUSYANAME, String.valueOf(SystemConstant.MAX_KENSAKUKEIYAKUSYANAME / 2)});
					flag = "1";
				}
			}
			
			//検索用電話番号 書式チェック
//			if (dataBean.getAnkKentelno()!=null && dataBean.getAnkKentelno().length() >0 && !chkHankakuSuuji(dataBean.getAnkKentelno())) {
			if(!StringUtil.isEmpty(dataBean.getAnkKentelno())) {
				if (!StringCheck.isNumberCheck(dataBean.getAnkKentelno())) { //共通化対応　Mod chenxf 2009/11/10
				
					addBusinessMessage(MessageConstant.ERR079, SystemConstant.Error_ANKKENTELNO);
					flag = "1";
				}
			
				//検索用電話番号 桁数チェック （0桁以上14桁以下入力チェック
//				if (dataBean.getAnkKentelno()!=null && dataBean.getAnkKentelno().getBytes().length > SystemConstant.MAX_ANKKENTELNO) {
				if (dataBean.getAnkKentelno().getBytes().length > SystemConstant.MAX_ANKKENTELNO) {
					addBusinessMessage(MessageConstant.ERR082, new String[]{String.valueOf(SystemConstant.MAX_ANKKENTELNO)},SystemConstant.Error_ANKKENTELNO);
					flag = "1";
				}
			}
			
		// 契約一覧照会モードのバリデーションチェック	
		} else {
			if(!"".equals(dataBean.getAnkTelno1()) && !"".equals(dataBean.getAnkTelno2()) && !"".equals(dataBean.getAnkTelno3())) {			
				//検索用電話番号 桁数チェック （0桁以上14桁以下入力チェック
//				if (dataBean.getAnkKentelno()!=null && dataBean.getAnkKentelno().getBytes().length > SystemConstant.MAX_ANKKENTELNO) {
				if (dataBean.getAnkTelno1().getBytes().length + dataBean.getAnkTelno2().getBytes().length + dataBean.getAnkTelno3().getBytes().length > SystemConstant.MAX_ANKKENTELNO) {
					addBusinessMessage(MessageConstant.ERR082, new String[]{String.valueOf(SystemConstant.MAX_ANKKENTELNO)},SystemConstant.Error_ANKKENTELNO);
					flag = "1";
				}
			}
			// 承認番号の親番は入力不正（半角数字以外又はサイズ≠４桁）
		    if(!"".equals(dataBean.getAnkMouym())&& dataBean.getAnkMouym()!=null){
				if (!StringCheck.isNumberCheck(dataBean.getAnkMouym())
						|| dataBean.getAnkMouym().getBytes().length != 4) {
					addBusinessMessage(MessageConstant.ERR111);
					flag = "1";
				}
		    }
		    
			// 承認番号の枝番は入力せず
			if(!"".equals(dataBean.getAnkMouym()) && "".equals(dataBean.getAnkSeino())){
				addBusinessMessage(MessageConstant.ERR112);
				flag = "1";
			}
			
			// 承認番号の枝番は入力不正（半角数字以外又はサイズ≠６桁）
			if(!"".equals(dataBean.getAnkSeino()) && dataBean.getAnkSeino()!=null){
				if (!StringCheck.isNumberCheck(dataBean.getAnkSeino())
						|| dataBean.getAnkSeino().getBytes().length != 6) {
					addBusinessMessage(MessageConstant.ERR112);
					flag = "1";
				}
		    }			

			// 承認番号の親番は入力せず			
			if("".equals(dataBean.getAnkMouym()) && !"".equals(dataBean.getAnkSeino())){				
				addBusinessMessage(MessageConstant.ERR111);
				flag = "1";
			}		
		    
		}
		// SBK案件「0006100057」対応　BY　HUDONG　END
		return flag;
	}

	/**
	 * 変えてグループを数えます
	 * @param selectCollection
	 * @return BaseCTSVO[]
	 */
	public BaseCTSVO[] convertSelectCollection(BaseCTSVO[] selectCollection) {
			
		BaseCTSVO[] newSelectCollection = new  BaseCTSVO[selectCollection.length - 1];
		
		for (int i=0; i<newSelectCollection.length;i++) {
			newSelectCollection[i] = selectCollection[i + 1];
		}
						
		return newSelectCollection;
	}
	
	/**
	 * @return a006Dao
	 */
	public A006Dao getA006Dao() {
		return a006Dao;
	}

	/**
	 * @param dao 設定する a006Dao
	 */
	public void setA006Dao(A006Dao a006Dao) {
		this.a006Dao = a006Dao;
	}
	
	/**
	 * エラーメッセージを出力
	 * 
	 * @param errMsg　エラーメッセージ
	 */
	public void setMessage(String errMsg){
		addBusinessMessage(errMsg);
	}
// ADD BY SUNJIAYANG FOR S0130002 本店集計　2013/06/21	START
	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param a006VO
	 * @return List
	 */
	public List getSearchShiten(A006VO a006VO) {
		
		//Mod By SunJiaYang For 本店集計の修正 2014/12/12 Start
		if(a006VO.getAnkStrcd()!=null &&!"".equals(a006VO.getAnkStrcd())){
			a006VO.setSearchShiten("");
		}
		
		List list = a006Dao.getSearchShiten(a006VO);
		
		//Mod By SunJiaYang For 本店集計の修正 2014/12/12 End
		//郵便番号はXXX－XXXXで表示
		for (int index = 0;index < list.size(); index ++) {
			A006VO itemA006VO = (A006VO) list.get(index);
			String zipNo = StringUtil.nullToBlank(itemA006VO.getAnkZipno());
			if (zipNo.length() > 3) {
				itemA006VO.setAnkZipno(zipNo.substring(0, 3) + "-" + zipNo.substring(3));
			}
		}
		return list;
	}
// ADD BY SUNJIAYANG FOR S0130002 本店集計　2013/06/21	END

	// ADD BY JIANGHAORAN FOR S013002 GU_OPTION 2013/11/25 start
	/**
	 * 解約したい契約を取得する
	 * 
	 * @param a006VO
	 * @return List
	 */
	public List getKaiyaku(A006VO a006VO) throws Exception {

		List<A006SumVO> a006SumVOList = a006Dao.getKaiyaku(a006VO);

		return editKeiyakuAndBukkenList(a006SumVOList);
	}
	
	/**
	 * 判断用Keyを編集する
	 * 
	 * @param ankkeieigcd
	 * @param ankkeino
	 * @param ankgkbn
	 * @param ankkenno
	 * @return 編集後Key
	 */
	private String editKey(String ankkeieigcd, String ankkeino, String ankgkbn) {

		StringBuffer key = new StringBuffer();
		
		key.append(ankkeieigcd);
		key.append("_");
		key.append(ankkeino);
		key.append("_");
		key.append(ankgkbn);
		
		return key.toString();
	}
	
	/**
	 * 契約/物件を編集する
	 * 
	 * @param a006SumVOList
	 * @return 契約/物件
	 * @throws Exception
	 */
	private List<A006VO> editKeiyakuAndBukkenList(List<A006SumVO> a006SumVOList) throws Exception {

		// 物件情報リストを初期化する
		List<A006SubVO> a006SubVOList = null;
		// 契約リストを初期化する
		List<A006VO> a006VOList = null;

		if (a006SumVOList != null && a006SumVOList.size() > 0) {

			// 契約リストを新規する
			a006VOList = new ArrayList<A006VO>();

			// 判断用契約営業部コード
			String ankkeieigcd = null;

			// 判断用契約番号
			String ankkeino = null;

			// 判断用業務区分
			String ankgkbn = null;

			// 契約リストVO
			A006VO a006VO_Tem = null;
			// 物件情報リストVO
			A006SubVO a006SubVO_tem = null;

			for (int index = 0; index < a006SumVOList.size(); index++) {
				A006SumVO a006SumVO = a006SumVOList.get(index);
				if (ankkeieigcd == null) {
					// 判断用契約番号
					ankkeino = a006SumVO.getAnkKeino();
					// 判断用契約営業部コード
					ankkeieigcd = a006SumVO.getAnkKeieigcd();
					// 判断用業務区分
					ankgkbn = a006SumVO.getAnkGkbn();

					// 契約リストVOを初期化する
					a006VO_Tem = new A006VO();

					// 契約情報編集する
					BeanUtils.copyProperties(a006VO_Tem, a006SumVO);

					if (StringUtil.isNotEmpty(a006SumVO.getAnkbushucd())) {
						// 物件情報リストを初期化する
						a006SubVOList = new ArrayList<A006SubVO>();
						// 物件情報リストVOを初期化する
						a006SubVO_tem = new A006SubVO();
						// 物件情報編集
						a006SumVO.setNumtaisuu(NumberUtil.formatNumber(a006SumVO.getNumtaisuu(), "###,###"));
						BeanUtils.copyProperties(a006SubVO_tem, a006SumVO);
						a006SubVOList.add(a006SubVO_tem);
					}

				} else {

					if (editKey(ankkeieigcd, ankkeino, ankgkbn).equals(
							editKey(a006SumVO.getAnkKeieigcd(), a006SumVO.getAnkKeino(), a006SumVO.getAnkGkbn()))) {

						// 物件情報リストVOを新規する
						a006SubVO_tem = new A006SubVO();
						// 物件情報編集
						a006SumVO.setNumtaisuu(NumberUtil.formatNumber(a006SumVO.getNumtaisuu(), "###,###"));
						BeanUtils.copyProperties(a006SubVO_tem, a006SumVO);
						a006SubVOList.add(a006SubVO_tem);

					} else {
						// 契約リストVOに物件情報リストを設定する
						a006VO_Tem.setItemSub(a006SubVOList);
						// 契約リストに契約リストVOを設定する
						a006VOList.add(a006VO_Tem);

						// 判断用契約番号
						ankkeino = a006SumVO.getAnkKeino();
						// 判断用契約営業部コード
						ankkeieigcd = a006SumVO.getAnkKeieigcd();
						// 判断用業務区分
						ankgkbn = a006SumVO.getAnkGkbn();
						// 契約リストVOを新規する
						a006VO_Tem = new A006VO();

						// 契約情報編集する
						BeanUtils.copyProperties(a006VO_Tem, a006SumVO);

						// 物件情報リストを初期化する
						a006SubVOList = null;
						if (StringUtil.isNotEmpty(a006SumVO.getAnkbushucd())) {
							// 物件情報リストを新規する
							a006SubVOList = new ArrayList<A006SubVO>();
							// 物件情報リストVOを新規する
							a006SubVO_tem = new A006SubVO();
							// 物件情報編集
							a006SumVO.setNumtaisuu(NumberUtil.formatNumber(a006SumVO.getNumtaisuu(), "###,###"));
							BeanUtils.copyProperties(a006SubVO_tem, a006SumVO);
							a006SubVOList.add(a006SubVO_tem);
						}
					}
				}
				// 最終件処理
				if (index == a006SumVOList.size() - 1) {
					// 契約リストVOに物件情報リストを設定する
					if (a006SubVOList == null) {
						a006SubVOList = new ArrayList<A006SubVO>();
					}
					a006VO_Tem.setItemSub(a006SubVOList);
					// 契約リストに契約リストVOを設定する
					a006VOList.add(a006VO_Tem);
				}
			}
		}
		return a006VOList;
	}
	// ADD BY JIANGHAORAN FOR S013002 GU_OPTION 2013/11/25 end
	
	//ADD 2014/10/23 Jiangmq For 既契約API Start
	/*
	 * 日付を文字列を元に設定する
	 */
	public int getDate(String ankKanym) {
		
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
//	ADD BY SunPeng For 想定残高計算方法変更対応 -2010/7/23--Start
	 /** 
     * 日付により、適切な想定残高を取得する
     * ①：ダミー日付
     * ②：ダミー日付+1日の年月＋支払日
     * ①＜②の場合：想定残高（前）を移送する。
     * ①≧②の場合：想定残高（後）を移送する。       
     *  @return 想定残高
     */
//	ADD BY SunPeng For 想定残高計算方法変更対応 -2010/7/23--End
	public String getSouteiZandaka(A006VO a006VO, UpdateDateVO updateDateVO) {
		
		//int numSotzanzen = Integer.valueOf(a006VO.getNumSotzanzen());
		Long numSotzanzen = Long.valueOf(a006VO.getNumSotzanzen());
        if (a006VO.getNumSotzanzen() == null || "".equals(a006VO.getNumSotzanzen())) {
        	
        	numSotzanzen = 0L;
        	
        }
        
        long souteiZan = numSotzanzen;
        if (updateDateVO.getAnkTblKsnymd() != null && updateDateVO.getAnkTblKsnymd().length() == 8) {
//        	ADD BY SunPeng For 想定残高計算方法変更対応 -2010/7/23--Start
/*        	
        	int updatebi = Integer.parseInt(updateDateVO.getAnkTblKsnymd().substring(6,8));

//        	GregorianCalendar today = new GregorianCalendar();		//      DHC    chenxf  del    2009.06.10
        	
//          today.setTime(new Date());								//      DHC    chenxf  del    2009.06.10
            
            //APPサーバ日付とバッチの処理日とずれる場合があるため
    		// 当月最大日 ->DB更新日より算出（UN2DBA.UN2M203.ANKTBLKSNYMD）                DHC    chenxf  mod    2009.06.10
//          int lastDate = today.getActualMaximum(Calendar.DAY_OF_MONTH);
            int lastDate = DateUtil.createCalender(updateDateVO.getAnkTblKsnymd()).getActualMaximum(Calendar.DATE);
            
            int ankShihabi ;
            
            if ("".equals(a006VO.getAnkShihabi())||a006VO.getAnkShihabi()==null){
            	ankShihabi =1;
            }else{
            	ankShihabi = Integer.valueOf(a006VO.getAnkShihabi());
            }
	        
	        int shiharaibi = (ankShihabi <= lastDate) ? ankShihabi : lastDate;

	        if (updateDateVO.getAnkksnJob().equals("USDB0612")) {
	        	//updatebiが１日の場合は、shiharaibiが大きい場合の以外とは、shiharaibi＝1日のみがあり得る
	           if (updatebi >= shiharaibi && updatebi == 1) {
	        	   
	                //souteiZan = Integer.valueOf(a006VO.getNumSotzango());
	                souteiZan = Long.valueOf(a006VO.getNumSotzango());	              
	           }
	           
	        } else {
	        	
	           if (updatebi >= shiharaibi ) {
	        	   
	        	   //souteiZan = Integer.valueOf(a006VO.getNumSotzango());
	        	   souteiZan = Long.valueOf(a006VO.getNumSotzango());	        	  
	           }
	           
	        }
*/        	
        	int updatebi = Integer.parseInt(updateDateVO.getAnkTblKsnymd());
        	int hikakubi = Integer.parseInt(DateUtil.addDay(updateDateVO.getAnkTblKsnymd(),1).substring(0,6) + a006VO.getAnkShihabi());
        	//OTRにより、更新したダミー日付≧ダミー日付＋１日の年月＋支払日の場合、想定残高は（後）でセットする。
        	if(updatebi >= hikakubi){
        		//souteiZan = Integer.valueOf(a006VO.getNumSotzango());
        		souteiZan = Long.valueOf(a006VO.getNumSotzango());
        	}
//    		ADD BY SunPeng For 想定残高計算方法変更対応 -2010/7/23--End
        }
        
        return "" + souteiZan;
        
	}
    /**
     *  契約内容一覧照会の 検索条件 を扱うクラス
     * 
     */
	public  String convertName(String strName){
			
			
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
	//ADD 2014/10/23 Jiangmq For 既契約API End	
}
