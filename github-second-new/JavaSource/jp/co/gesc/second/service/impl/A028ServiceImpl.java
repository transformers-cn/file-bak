//Classification: GE Confidential
package jp.co.gesc.second.service.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.CheckUtils;
import jp.co.gesc.base.util.HtmlUtility;
import jp.co.gesc.base.util.PcToAcosUtility;
import jp.co.gesc.base.util.StringCheck;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.StringUtility;
import jp.co.gesc.base.valueobject.BaseCTSVO;
import jp.co.gesc.second.dao.A028Dao;
import jp.co.gesc.second.dao.A029Dao;
import jp.co.gesc.second.service.A027Service;
import jp.co.gesc.second.service.A028Service;
import jp.co.gesc.second.valueobject.A026VO01;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.A027VO02;
import jp.co.gesc.second.valueobject.A028VO01;
import jp.co.gesc.second.valueobject.A028VO02;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
*
* File Name: A028ServiceImpl.java (ＷＥＢ申込(物件情報・条件入力)サービス実装)
*　　　　 
* Created: 2008/7/18
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:43:00 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.3 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/18		TengXiaoJun		新規作成
*	2.0		2009/9/21		CHENXF		電話申込（物件情報・条件入力）
*	3.0		2010/04/27		HUDONG		ITO対応（WEB申込－物件情報入力）
*	4.0		2012/04/19		HUDONG		「漢字・カナ」住所入力の対応
*	5.0		2012/05/28		HUDONG		SECOND改善 商品名修正
*	6.0		2012/08/31		LIYUN		GEA_SECOND改善
*	7.0		2013/01/29		SUNJY		サーバのチェックメッセジー内容表示位置調整
*   8.0     2014/03/14      SUNJY		GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します
*   9.0		2014/10/20		Jiangmq		light_second 物件API
**/
public class A028ServiceImpl extends BaseBusinessServiceImpl implements A028Service {

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	private String className = getClass().getName();	
	
	/** 半角カナチェック用文字. */
//	private static final String CHARACTER_HANKANA_STRING
//			= " !\"#$%&'()*+,-./0123456789:;<=>?"
//			+ "@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`"
//			+ "abcdefghijklmnopqrstuvwxyz{|}~｡｢｣､･"
//			+ "ｦｧｨｩｪｫｬｭｮｯｰｱｲｳｴｵｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾅﾆﾇﾈﾉ"
//			+ "ﾊﾋﾌﾍﾎﾏﾐﾑﾒﾓﾔﾕﾖﾗﾘﾙﾚﾛﾜﾝﾞﾟ";
//	
	private A028Dao a028dao;
	
	private A029Dao a029dao;
	
	// ADD BY HUDONG FOR 「漢字・カナ」住所入力の対応 START
	private A027Service a027service;
	// ADD BY HUDONG FOR 「漢字・カナ」住所入力の対応 END
	
	/** 商品名表示切り替えScript用. 名称リスト */
	private String menuItem = "";
	/** 商品名表示切り替えScript用. 値リスト */
	private String menuValue = "";
	/** 商品名表示切り替えScript用. 数リスト */
	private String menuCount = "";
	/** 商品名入力切り替えScript用. 区分リスト */
	private String menuKbn = "";
	
	public A028Dao getA028dao() {
		return a028dao;
	}


	public void setA028dao(A028Dao a028dao) {
		this.a028dao = a028dao;
	}
	
	/**
	 * 処理を初期化します
	 * @param a027vo01
	 * @return A027VO01
	 */
	public A027VO01 init(A027VO01 a027vo01,String ukehou,A026VO01 a026vo01) {
		logger.debug("going into " + className + ".init");
		
		a027vo01 = this.setInputValues(a027vo01);
		
		//DEL 2014/10/21 Jiangmq For light_second 物件API Start
//		//リストの中の内容を得ます
//		A028VO01 a028vo01 = new A028VO01();
//		A028VO01 a028vo01_1 = new A028VO01();
//		A028VO01 a028vo01_2 = new A028VO01();
//		A028VO01 a028vo01_3 = new A028VO01();
//		A028VO01 a028vo01_4 = new A028VO01();
//		A028VO01 a028vo01_5 = new A028VO01();
//
//		// MOD BY CHENXF FOR 電話申込（物件情報入力） START 2009/09/21
//		if (SystemConstant.ANKUKEHOU_WEB.equals(ukehou)) {
//			a028vo01.setAnkCode1(SystemConstant.CODE1_HINKBN);
//			a028vo01_1.setAnkCode1(SystemConstant.CODE1_HINKBN);
//			a028vo01_1.setAnkCode12(SystemConstant.CODE1_HINKBN_1);
//		}
//		else {
//			a028vo01.setAnkCode1(SystemConstant.CODE1_HINKBN_TEL);
//			a028vo01_1.setAnkCode1(SystemConstant.CODE1_HINKBN_TEL);
//			a028vo01_1.setAnkCode12(SystemConstant.CODE1_HINKBN_1_TEL);
//		}
//		// MOD BY CHENXF FOR 電話申込（物件情報入力） END  2009/09/21
//		//商品区分を検索する。
//		a027vo01.setHinKbn(a028dao.selectListByCode1A028(a028vo01));
//		List hinKbn = a027vo01.getHinKbn();
//		a028vo01_3 = (A028VO01) hinKbn.get(0);
//		a028vo01_3.setKnjCodeName("過去6か月の契約物件から選択・その他");
//		
//		//商品名を検索する。
//		a028vo01.setAnkStrcd(a026vo01.getStoreCode());
//		List bukkenRirekiListNew = a028dao.selectListByCode2A028(a028vo01_1);
//		List bukkenRirekiList = a028dao.getBukkenRireki(a028vo01);
//		if(bukkenRirekiList.size()>0){
//			for (int i = 0; i < bukkenRirekiList.size(); i++) {
//				a028vo01_2 = (A028VO01)bukkenRirekiList.get(i);
//				a028vo01_2.setAnkCode3(a028vo01_3.getAnkCode2());
//			}
//			a028vo01_4.setAnkCode3(a028vo01_3.getAnkCode2());
//			a028vo01_4.setAnkFlg0("1");
//			a028vo01_4.setAnkCode2(SystemConstant.STRMSG_HINNAM1CMB_OTHER);
//			a028vo01_4.setKnjCodeName(SystemConstant.STRMSG_HINNAM1CMB_OTHER_NM);
//			bukkenRirekiList.add(a028vo01_4);
//		}else{
//			a028vo01_5.setAnkCode3(a028vo01_3.getAnkCode2());
//			a028vo01_5.setKnjCodeName("なし");
//			bukkenRirekiList.add(a028vo01_5);
//			a028vo01_4.setAnkCode3(a028vo01_3.getAnkCode2());
//			a028vo01_4.setAnkFlg0("1");
//			a028vo01_4.setAnkCode2(SystemConstant.STRMSG_HINNAM1CMB_OTHER);
//			a028vo01_4.setKnjCodeName(SystemConstant.STRMSG_HINNAM1CMB_OTHER_NM);
//			bukkenRirekiList.add(a028vo01_4);
//		}
//		for (int i = 0; i < bukkenRirekiListNew.size(); i++) {
//			bukkenRirekiList.add(bukkenRirekiListNew.get(i));
//		}
		//DEL 2014/10/21 Jiangmq For light_second 物件API End
		//ADD 2014/10/21 Jiangmq For light_second 物件API Start
		//商品区分を検索する。
		a027vo01.setHinKbn(getItemType(ukehou));
		//商品名を検索する。
		a027vo01.setHinNam(getItemName(ukehou, a026vo01.getStoreCode()));
		//ADD 2014/10/21 Jiangmq For light_second 物件API End
		//a027vo01.setHinNam(a028dao.selectListByCode2A028(a028vo01_1));
		//商品名表示切り替えScript用の各種リストを作成する.
		this.createMenu(a027vo01);
//Del by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 Start
		//商品名1選択optionの初期表示を返す.
		//this.getFormatHinNemOption(a027vo01, 1);
		//商品名2選択optionの初期表示を返す.
		//this.getFormatHinNemOption(a027vo01, 2);
		//商品名3選択optionの初期表示を返す.
		//this.getFormatHinNemOption(a027vo01, 3);
//Del by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 End
		//ＷＥＢ取引種類（表示用）
		a027vo01.setTypeSelectName(this.getTypeSelectName(a027vo01));
		
		logger.debug("going out " + className + ".init");
		
		return a027vo01;
	}
	

	/**
	 * ＷＥＢ取引種類.
	 * @param a027vo01
	 * @return ＷＥＢ取引種類
	 */
	private String getTypeSelectName(A027VO01 a027vo01) {	
		logger.debug("going into " + className + ".getTypeSelectName");
		
		String index = a027vo01.getTypeSelect();
		
	    if ("1".equals(index)) {
	    	logger.debug("going out " + className + ".getTypeSelectName_1");
	    	return "リース";
	    } else if ("2".equals(index)) {
	    	logger.debug("going out " + className + ".getTypeSelectName_2");
	    	return "ビジネスローン";
	    } else {
	    	logger.debug("going out " + className + ".getTypeSelectName_3");
	    	return "";
	    }	    
	}
	
	/**
	 * 画面の各入力値をモデルにセットする.
	 * @param input 入力値 <code>HashMap</code>
	 */
	private A027VO01 setInputValues(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".setInputValues");
		
		if("".equals(a027vo01.getStateSelect())){
			a027vo01.setStateSelect("0");		// ＷＥＢ申込形態
		}		
		// 20170424 Mod By ShanYi for AMLプロセス 法人格と前後表記区分がブランクの対応 Start
		//if ("".equals(a027vo01.getHoKoZgKbn())) {
		if (!"6".equals(a027vo01.getAnkwebmouniu()) && "".equals(a027vo01.getHoKoZgKbn())) {
			a027vo01.setHoKoZgKbn("1");
		}
		// 20170424 Mod By ShanYi for AMLプロセス 法人格と前後表記区分がブランクの対応 End
		
		logger.debug("going out " + className + ".setInputValues");
		
		return a027vo01;
	}
	
	/**
	 * 処理を初期化します
	 * @param a027vo01
	 * @return A027VO01
	 */
	public A027VO01 initAfter(A027VO01 a027vo01,String ukehou,A026VO01 a026vo01) {	
		logger.debug("going into " + className + ".initAfter");
		
		a027vo01 = this.trimApartmentData(a027vo01);
		
		
		//DEL 2014/10/21 Jiangmq For light_second 物件API Start
		// MOD BY HUDONG FOR 電話申込（物件情報入力） START 2009/09/28
//		//商品区分を検索する。
//		A028VO01 a028vo01 = new A028VO01();
//		//商品名を検索する。
//		A028VO01 a028vo01_1 = new A028VO01();
//		A028VO01 a028vo01_2 = new A028VO01();
//		A028VO01 a028vo01_3 = new A028VO01();
//		A028VO01 a028vo01_4 = new A028VO01();
//		A028VO01 a028vo01_5 = new A028VO01();
//		if (SystemConstant.ANKUKEHOU_WEB.equals(ukehou)) {
//			a028vo01.setAnkCode1(SystemConstant.CODE1_HINKBN);
//			a028vo01_1.setAnkCode1(SystemConstant.CODE1_HINKBN);
//			a028vo01_1.setAnkCode12(SystemConstant.CODE1_HINKBN_1);
//		}
//		else {
//			a028vo01.setAnkCode1(SystemConstant.CODE1_HINKBN_TEL);
//			a028vo01_1.setAnkCode1(SystemConstant.CODE1_HINKBN_TEL);
//			a028vo01_1.setAnkCode12(SystemConstant.CODE1_HINKBN_1_TEL);
//		}
//		//商品区分を検索する。
//		a027vo01.setHinKbn(a028dao.selectListByCode1A028(a028vo01));
		
//		List hinKbn = a027vo01.getHinKbn();
//		a028vo01_3 = (A028VO01) hinKbn.get(0);
//		
//		//商品名を検索する。
//		a028vo01.setAnkStrcd(a026vo01.getStoreCode()); 
//		List bukkenRirekiListNew = a028dao.selectListByCode2A028(a028vo01_1);
//		List bukkenRirekiList = a028dao.getBukkenRireki(a028vo01);
//		if(bukkenRirekiList.size()>0){
//			for (int i = 0; i < bukkenRirekiList.size(); i++) {
//				a028vo01_2 = (A028VO01)bukkenRirekiList.get(i);
//				a028vo01_2.setAnkCode3(a028vo01_3.getAnkCode2());
//			}
//			a028vo01_4.setAnkCode3(a028vo01_3.getAnkCode2());
//			a028vo01_4.setAnkFlg0("1");
//			a028vo01_4.setAnkCode2(SystemConstant.STRMSG_HINNAM1CMB_OTHER);
//			a028vo01_4.setKnjCodeName(SystemConstant.STRMSG_HINNAM1CMB_OTHER_NM);
//			bukkenRirekiList.add(a028vo01_4);
//		}else{
//			a028vo01_5.setAnkCode3(a028vo01_3.getAnkCode2());
//			a028vo01_5.setKnjCodeName("なし");
//			bukkenRirekiList.add(a028vo01_5);
//			a028vo01_4.setAnkCode3(a028vo01_3.getAnkCode2());
//			a028vo01_4.setAnkFlg0("1");
//			a028vo01_4.setAnkCode2(SystemConstant.STRMSG_HINNAM1CMB_OTHER);
//			a028vo01_4.setKnjCodeName(SystemConstant.STRMSG_HINNAM1CMB_OTHER_NM);
//			bukkenRirekiList.add(a028vo01_4);
//		}
//		for (int i = 0; i < bukkenRirekiListNew.size(); i++) {
//			bukkenRirekiList.add(bukkenRirekiListNew.get(i));
//		}
		//DEL 2014/10/21 Jiangmq For light_second 物件API End
		//ADD 2014/10/21 Jiangmq For light_second 物件API Start
		A028VO01 a028vo01 = new A028VO01();
		a028vo01.setAnkStrcd(a026vo01.getStoreCode());
		//商品区分を検索する。
		a027vo01.setHinKbn(getItemType(ukehou));
		//商品名を検索する。
		a027vo01.setHinNam(getItemName(ukehou, a026vo01.getStoreCode()));
		//ADD 2014/10/21 Jiangmq For light_second 物件API End
		//a027vo01.setHinNam(a028dao.selectListByCode2A028(a028vo01_1));
		// MOD BY HUDONG FOR 電話申込（物件情報入力） END 2009/09/28
		//商品名表示切り替えScript用の各種リストを作成する.
		this.createMenu(a027vo01);
//Del by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 Start		
		//商品名1選択optionの初期表示を返す.
		//this.getFormatHinNemOption(a027vo01, 1);
//Del by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 End
		//耐用年数チェックの削除 by songzhao 20121113 start
//		a028vo01.setAnkCode2(a027vo01.getAnkCode01());
//		a028vo01.setNumDurableYears(a027vo01.getNumDurableYears1());
//		List NumDurableYears1 = a028dao.selectListNumDurableYears(a028vo01);
//		if(!"".equals(a028vo01.getAnkCode2()) && !SystemConstant.STRMSG_HINNAM1CMB_OTHER.equals(a028vo01.getAnkCode2())){
//			if(NumDurableYears1.size()==0){
//				a028dao.insertListNumDurableYears(a028vo01);
//			}
//		}
//		List NumDurableYears01 = a028dao.selectListNumDurableYears(a028vo01);
//		for(int i=0;i<NumDurableYears01.size();i++){
//			A028VO01 a028VO01 = (A028VO01)NumDurableYears01.get(i);
//			a027vo01.setNumDurableYears1(a028VO01.getNumDurableYears());
//		}
		//耐用年数チェックの削除 by songzhao 20121113 end
//Del by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 Start		
		//商品名2選択optionの初期表示を返す.		
		//耐用年数チェックの削除 by songzhao 20121113 start
		//this.getFormatHinNemOption(a027vo01, 2);
//Del by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 End		
//		a028vo01.setAnkCode2(a027vo01.getAnkCode02());
//		a028vo01.setNumDurableYears(a027vo01.getNumDurableYears2());
//		List NumDurableYears2 = a028dao.selectListNumDurableYears(a028vo01);
//		if(!"".equals(a028vo01.getAnkCode2()) && !SystemConstant.STRMSG_HINNAM1CMB_OTHER.equals(a028vo01.getAnkCode2())){
//			if(NumDurableYears2.size()==0){
//				a028dao.insertListNumDurableYears(a028vo01);
//			}
//		}
//		List NumDurableYears02 = a028dao.selectListNumDurableYears(a028vo01);
//		for(int i=0;i<NumDurableYears02.size();i++){
//			A028VO01 a028VO01 = (A028VO01)NumDurableYears02.get(i);
//			a027vo01.setNumDurableYears2(a028VO01.getNumDurableYears());
//		}
		//耐用年数チェックの削除 by songzhao 20121113 end
//Del by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 Start		
		//商品名3選択optionの初期表示を返す.
		//this.getFormatHinNemOption(a027vo01, 3);
//Del by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 End		
		//耐用年数チェックの削除 by songzhao 20121113 start
//		a028vo01.setAnkCode2(a027vo01.getAnkCode03());
//		a028vo01.setNumDurableYears(a027vo01.getNumDurableYears3());
//		List NumDurableYears3 = a028dao.selectListNumDurableYears(a028vo01);
//		if(!"".equals(a028vo01.getAnkCode2()) && !SystemConstant.STRMSG_HINNAM1CMB_OTHER.equals(a028vo01.getAnkCode2())){
//			if(NumDurableYears3.size()==0){
//				a028dao.insertListNumDurableYears(a028vo01);
//			}
//		}
//		List NumDurableYears03 = a028dao.selectListNumDurableYears(a028vo01);
//		for(int i=0;i<NumDurableYears03.size();i++){
//			A028VO01 a028VO01 = (A028VO01)NumDurableYears03.get(i);
//			a027vo01.setNumDurableYears3(a028VO01.getNumDurableYears());
//		}
		//耐用年数チェックの削除 by songzhao 20121113 end
		//「AutoFax有無区分」checkboxの表示制御
// MOD BY SUNJIAYANG FOR GEA2_SECOND 社内の場合、ＦＡＸ連絡区分flgの追加 2014/01/16 START
//		A028VO01 getAnkFaxRenkbn = a028dao.getAnkFaxRenkbn(a028vo01);
//		if("5".equals(getAnkFaxRenkbn.getFaxRenKbn()) || "6".equals(getAnkFaxRenkbn.getFaxRenKbn()) || "7".equals(getAnkFaxRenkbn.getFaxRenKbn()) || "A".equals(getAnkFaxRenkbn.getFaxRenKbn())){
//			a027vo01.setAnkFaxRenkbnflg("1");
//		}else{
//			a027vo01.setAnkFaxRenkbnflg("0");
//		}
		a027vo01 = getAnkFaxRenkbn(a027vo01,a028vo01);
// MOD BY SUNJIAYANG FOR GEA2_SECOND 社内の場合、ＦＡＸ連絡区分flgの追加 2014/01/16 END
		if("1".equals(a027vo01.getTypeSelect())){
			if ("1".equals(a027vo01.getPriceRadioValue())) {
				//月額リース料
				a027vo01.setKetTak(a027vo01.getInputMoney());
			} else {
				//物件価格合計
				a027vo01.setKnTak(a027vo01.getInputMoney());
			}
		}
		
		// 入力値チェックを行う。
		a027vo01 = this.checkErrorInput(a027vo01);
		
		if ("0".equals(a027vo01.getErrFlag())) {
			a027vo01 = this.checkError(a027vo01);
		}	
			
		logger.debug("going out " + className + ".initAfter");
		
		return a027vo01;
	}			
	
	/**
	 * 
	 * @param a027vo01
	 * @return
	 */
	public A027VO01 trimApartmentData(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".trimApartmentData");
		
		//物件１の商品名
		a027vo01.setHinNam1Inp(nvlTrimBlank(a027vo01.getHinNam1Inp()));
		//物件１の型式
		a027vo01.setKata1(PcToAcosUtility.pcToAcosHan2(nvlTrimBlank(a027vo01.getKata1())));
		//物件１の数量
		a027vo01.setSu1(nvlTrimBlank(a027vo01.getSu1()));
		//物件 2 の商品名
		a027vo01.setHinNam2Inp(nvlTrimBlank(a027vo01.getHinNam2Inp()));
		//物件 2 の型式
		a027vo01.setKata2(PcToAcosUtility.pcToAcosHan2(nvlTrimBlank(a027vo01.getKata2())));
		//物件 2 の数量
		a027vo01.setSu2(nvlTrimBlank(a027vo01.getSu2()));
		//物件 3 の商品名
		a027vo01.setHinNam3Inp(nvlTrimBlank(a027vo01.getHinNam3Inp()));
		//物件 3 の型式
		a027vo01.setKata3(PcToAcosUtility.pcToAcosHan2(nvlTrimBlank(a027vo01.getKata3())));
		//物件 3 の数量
		a027vo01.setSu3(nvlTrimBlank(a027vo01.getSu3()));
		// MOD BY HUDONG 20100427 FOR ITO START
		// 郵便番号１
		a027vo01.setSechizipNo1(nvlTrimBlank(a027vo01.getSechizipNo1()));
		// 郵便番号２
		a027vo01.setSechizipNo2(nvlTrimBlank(a027vo01.getSechizipNo2()));		
		// 住所漢字２
		a027vo01.setSechiJuSho_N2(nvlTrimBlank(a027vo01.getSechiJuSho_N2()));			
		// 住所漢字３
		a027vo01.setSechiJuSho_N3(nvlTrimBlank(a027vo01.getSechiJuSho_N3()));
		// 住所ｶﾅ１
		a027vo01.setSechiJuSho1(PcToAcosUtility.pcToAcosHan2(nvlTrimBlank(a027vo01.getSechiJuSho1())));
		// 住所ｶﾅ２
		a027vo01.setSechiJuSho2(PcToAcosUtility.pcToAcosHan2(nvlTrimBlank(a027vo01.getSechiJuSho2())));
		// 住所ｶﾅ３
		a027vo01.setSechiJuSho3(PcToAcosUtility.pcToAcosHan2(nvlTrimBlank(a027vo01.getSechiJuSho3())));	
		// MOD BY HUDONG 20100427 FOR ITO END
		//リース期間 か 支払回数
		a027vo01.setKiKan(nvlTrimBlank(a027vo01.getKiKan()));
		//月額リース料（税抜）
		a027vo01.setKetTak(nvlTrimBlank(a027vo01.getKetTak()));
		//物件価格合計（税抜）
		a027vo01.setKnTak(nvlTrimBlank(a027vo01.getKnTak()));
		//ADD BY LIYUN  2012/08/31 FOR GEA_SECOND改善--START
		//金額選択
		a027vo01.setPriceRadio(nvlTrimBlank(a027vo01.getPriceRadio()));
		//金額選択radio
		a027vo01.setPriceRadioValue(nvlTrimBlank(a027vo01.getPriceRadioValue()));
		//ADD BY LIYUN  2012/08/31 FOR GEA_SECOND改善--END
		
		logger.debug("going into " + className + ".trimApartmentData");
		return a027vo01;		
	}
	
	/**
	 * blankの処理
	 * @param obj
	 * @return
	 */
	private String nvlTrimBlank(Object obj) {
		
		if (obj != null) {
			return StringUtil.trimAll(obj.toString());
		} else {
			return "";
		}
	}
	
	/**
	 * BAKUP DATA
	 * @param a027vo01
	 * @return
	 */
	public A028VO02 bakUpData(A027VO01 a027vo01) {	
		logger.debug("going into " + className + ".bakUpData");
		
		A028VO02 a028vo02 = new A028VO02();
		//商品区分1
		a028vo02.setHinKbn1(a027vo01.getHinKbn1());
		//商品名1（選択）
		a028vo02.setHinNam1Cmb(a027vo01.getHinNam1Cmb());
		//商品名1
		a028vo02.setHinNam1Inp(a027vo01.getHinNam1Inp());
		//型式1
		a028vo02.setKata1(a027vo01.getKata1());
		//数量1
		a028vo02.setSu1(a027vo01.getSu1());
		//商品区分2
		a028vo02.setHinKbn2(a027vo01.getHinKbn2());
		//商品名2（選択）		
		a028vo02.setHinNam2Cmb(a027vo01.getHinNam2Cmb());
		//商品名2		
		a028vo02.setHinNam2Inp(a027vo01.getHinNam2Inp());
		//型式2
		a028vo02.setKata2(a027vo01.getKata2());
		//数量2		
		a028vo02.setSu2(a027vo01.getSu2());
		//商品区分3		
		a028vo02.setHinKbn3(a027vo01.getHinKbn3());
		//商品名3（選択）	
		a028vo02.setHinNam3Cmb(a027vo01.getHinNam3Cmb());
		//商品名3
		a028vo02.setHinNam3Inp(a027vo01.getHinNam3Inp());
		//型式3		
		a028vo02.setKata3(a027vo01.getKata3());
		//数量3
		a028vo02.setSu3(a027vo01.getSu3());
		
		//設置先区分 (設置場所)
		a028vo02.setSechiKbn(a027vo01.getSechiKbn());
		// MOD BY HUDONG 20100427 FOR ITO START
		//設置先郵便番号
		a028vo02.setSechizipNo(a027vo01.getSechizipNo());
		a028vo02.setSechizipNo1(a027vo01.getSechizipNo1());
		a028vo02.setSechizipNo2(a027vo01.getSechizipNo2());

		//設置先市区コード
		a028vo02.setSechishikucd(a027vo01.getSechishikucd());
		
		//設置先住所
		a028vo02.setSechiJuSho_N(a027vo01.getSechiJuSho_N());
		a028vo02.setSechiJuSho_N1(a027vo01.getSechiJuSho_N1());
		a028vo02.setSechiJuSho_N2(a027vo01.getSechiJuSho_N2());
		a028vo02.setSechiJuSho_N3(a027vo01.getSechiJuSho_N3());
		
		//設置先住所(フリカナ)
		a028vo02.setSechiJuSho(a027vo01.getSechiJuSho());
		a028vo02.setSechiJuSho1(a027vo01.getSechiJuSho1());
		a028vo02.setSechiJuSho2(a027vo01.getSechiJuSho2());
		a028vo02.setSechiJuSho3(a027vo01.getSechiJuSho3());
		// MOD BY HUDONG 20100427 FOR ITO END		
		//リース期間 か 支払回数
		a028vo02.setKiKan(a027vo01.getKiKan());
		//月額リース料（税抜）
		a028vo02.setKetTak(a027vo01.getKetTak());
		//物件価格合計（税抜）
		a028vo02.setKnTak(a027vo01.getKnTak());
		//ADD BY LIYUN  2012/08/31 FOR GEA_SECOND改善--START
		//金額選択
		a028vo02.setPriceRadio(a027vo01.getPriceRadio());
		//金額選択radio
		a028vo02.setPriceRadioValue(a027vo01.getPriceRadioValue());
		//ADD BY LIYUN  2012/08/31 FOR GEA_SECOND改善--END
		
		logger.debug("going out " + className + ".bakUpData");
		
		return a028vo02;
		
	}
	
	/**
	 * reset data
	 * @param a027vo01
	 * @param a028vo02
	 * @return
	 */
	public A027VO01 resetData(A027VO01 a027vo01, A028VO02 a028vo02) {
		logger.debug("going into " + className + ".resetData");
		
//		//商品区分1
//		a027vo01.setHinKbn1(a028vo02.getHinKbn1());
//		//商品名1（選択）
//		a027vo01.setHinNam1Cmb(a028vo02.getHinNam1Cmb());
//		//商品名1
//		a027vo01.setHinNam1Inp(a028vo02.getHinNam1Inp());
//		//型式1
//		a027vo01.setKata1(a028vo02.getKata1());
//		//数量1
//		a027vo01.setSu1(a028vo02.getSu1());
//		//商品区分2
//		a027vo01.setHinKbn2(a028vo02.getHinKbn2());
//		//商品名2（選択）		
//		a027vo01.setHinNam2Cmb(a028vo02.getHinNam2Cmb());
//		//商品名2		
//		a027vo01.setHinNam2Inp(a028vo02.getHinNam2Inp());
//		//型式2
//		a027vo01.setKata2(a028vo02.getKata2());
//		//数量2		
//		a027vo01.setSu2(a028vo02.getSu2());
//		//商品区分3		
//		a027vo01.setHinKbn3(a028vo02.getHinKbn3());
//		//商品名3（選択）	
//		a027vo01.setHinNam3Cmb(a028vo02.getHinNam3Cmb());
//		//商品名3
//		a027vo01.setHinNam3Inp(a028vo02.getHinNam3Inp());
//		//型式3		
//		a027vo01.setKata3(a028vo02.getKata3());
//		//数量3
//		a027vo01.setSu3(a028vo02.getSu3());
//		
//		//設置先区分 (設置場所)
//		a027vo01.setSechiKbn(a028vo02.getSechiKbn());		
//		// MOD BY HUDONG 20100427 FOR ITO START
//		//設置先郵便番号
//		a027vo01.setSechizipNo(a028vo02.getSechizipNo());
//		a027vo01.setSechizipNo1(a028vo02.getSechizipNo1());
//		a027vo01.setSechizipNo2(a028vo02.getSechizipNo2());
//
//		//設置先市区コード
//		a027vo01.setSechishikucd(a028vo02.getSechishikucd());
//		
//		//設置先住所
//		a027vo01.setSechiJuSho_N(a028vo02.getSechiJuSho_N());
//		a027vo01.setSechiJuSho_N1(a028vo02.getSechiJuSho_N1());
//		a027vo01.setSechiJuSho_N2(a028vo02.getSechiJuSho_N2());
//		a027vo01.setSechiJuSho_N3(a028vo02.getSechiJuSho_N3());
//		
//		//設置先住所(フリカナ)
//		a027vo01.setSechiJuSho(a028vo02.getSechiJuSho());
//		a027vo01.setSechiJuSho1(a028vo02.getSechiJuSho1());
//		a027vo01.setSechiJuSho2(a028vo02.getSechiJuSho2());
//		a027vo01.setSechiJuSho3(a028vo02.getSechiJuSho3());
		// MOD BY HUDONG 20100427 FOR ITO END		
		//リース期間 か 支払回数
		a027vo01.setKiKan(a028vo02.getKiKan());
		//月額リース料（税抜）
		a027vo01.setKetTak(a028vo02.getKetTak());
		//物件価格合計（税抜）
		a027vo01.setKnTak(a028vo02.getKnTak());
		//ADD BY LIYUN  2012/08/31 FOR GEA_SECOND改善--START
		//金額選択
		a027vo01.setPriceRadio(a028vo02.getPriceRadio());
		//金額選択radio
		a027vo01.setPriceRadioValue(a028vo02.getPriceRadioValue());
		//ADD BY LIYUN  2012/08/31 FOR GEA_SECOND改善--END
		
		logger.debug("going out " + className + ".resetData");
		
		return a027vo01;
	}
	
	/**
	 * 商品名表示切り替えScript用の各種リストを作成する.
	 */
	private void createMenu(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".createMenu");
		
		String befCode3 = "";
		String buf1 = "";
		String buf2 = "";
		String buf3 = "";
		int count = 0;
		List hinNam = a027vo01.getHinNam();
		if (hinNam != null) {
			befCode3 = ((A028VO01) hinNam.get(0)).getAnkCode3();

			menuItem  += "[\"\"],";
			menuValue += "[\"\"],";
			menuCount += "1,";
			menuKbn   += "[\"\"],";

			count = 0;
			buf1 = "[";
			buf2 = "[";
			buf3 = "[";

			for (int index = 0; index < hinNam.size(); index++) {
				A028VO01 table = (A028VO01) hinNam.get(index);

				if (!befCode3.equals(table.getAnkCode3())) {
					menuItem  += buf1 + "],";
					menuValue += buf2 + "],";
					menuCount += String.valueOf(count) + ", ";
					menuKbn   += buf3 + "],";

					befCode3 = table.getAnkCode3();
					count = 0;
					buf1 = "[";
					buf2 = "[";
					buf3 = "[";
				}
				if (!"なし".equals(table.getKnjCodeName())) {
					if (buf1.length() == 1) {
						buf1 += "\"\"";
						buf2 += "\"\"";
						buf3 += "\"\"";
						count++;
					}
				}
				if (buf1.length() > 1) {
					buf1 += ",";
					buf2 += ",";
					buf3 += ",";
				}
				buf1 += "\"" + HtmlUtility.encode(table.getKnjCodeName()) + "\"";
				if (!"なし".equals(table.getKnjCodeName())) {
					buf2 += "\"" + index + "\"";
				} else {
					buf2 += "\"\"";
				}
				buf3 += "\"" + HtmlUtility.encode(table.getAnkFlg0()) + "\"";
				count++;

			}

			menuItem  += buf1 + "]";
			menuValue += buf2 + "]";
			menuCount += String.valueOf(count);
			menuKbn   += buf3 + "]";
		}
		
		//to a027vo01
		a027vo01.setMenuItem(menuItem);
		a027vo01.setMenuValue(menuValue);
		a027vo01.setMenuCount(menuCount);
		a027vo01.setMenuKbn(menuKbn);
		
		logger.debug("going out " + className + ".createMenu");
	}
	
	/**
	 * 商品名選択optionの初期表示を返す.
	 * @param  opt オプション
	 */
	public void getFormatHinNemOption(A027VO01 a027vo01, int opt) {
		logger.debug("going into " + className + ".getFormatHinNemOption");
		
		String ret = "";	// 戻り値
		String kbn = "";	// 商品区分
		String value = "";	// 商品名値
		List hinNam = a027vo01.getHinNam();

		if (opt == 1) {
			kbn = a027vo01.getHinKbn1();
			value = a027vo01.getHinNam1Cmb();
		} else if (opt == 2) {
			kbn = a027vo01.getHinKbn2();
			value = a027vo01.getHinNam2Cmb();
		} else if (opt == 3) {
			kbn = a027vo01.getHinKbn3();
			value = a027vo01.getHinNam3Cmb();
		}

		if (hinNam != null) {
			for (int index = 0; index < hinNam.size(); index++) {
				A028VO01 a028vo01 = (A028VO01) hinNam.get(index);

				if (kbn.equals(a028vo01.getAnkCode3())) {
					if (!"なし".equals(a028vo01.getKnjCodeName())) {
						if("".equals(ret)){
							ret += "<option value=\"" + "\" style=\"color:#000000;\"" + ">" + " ";
						}
					}
					//2012/05/28 MOD BY HUDONG FOR SECOND改善 商品名修正
					ret += "<option value=\"" + index + "\" style=\"color:#000000;\"";
					//FindBug 対応　chenxf 2009/09/15
					//if ( !"".equals(index) && index == Integer.parseInt(value)) {
					if ( value != null && !"".equals(value) && index == Integer.parseInt(value)) {
						ret += " selected";
						if (opt == 1) {
							a027vo01.setAnkCode01(a028vo01.getAnkCode2());
							a027vo01.setNumDurableYears1(a028vo01.getNumDurableYears());
						} else if (opt == 2) {
							a027vo01.setAnkCode02(a028vo01.getAnkCode2());
							a027vo01.setNumDurableYears2(a028vo01.getNumDurableYears());
						} else if (opt == 3) {
							a027vo01.setAnkCode03(a028vo01.getAnkCode2());
							a027vo01.setNumDurableYears3(a028vo01.getNumDurableYears());
						}
					}
					ret += ">";
					ret += HtmlUtility.encode(a028vo01.getKnjCodeName()) + " ";
					
				}
			}
		}
						
		if (opt == 1) {
			a027vo01.setHinNemOption1(ret);
		} else if (opt == 2) {
			a027vo01.setHinNemOption2(ret);
		} else if (opt == 3) {
			a027vo01.setHinNemOption3(ret);
		}
		
		logger.debug("going out " + className + ".getFormatHinNemOption");
	}
	
	/**
	 * @param dataBean
	 * @return 0/1 正常/エァー 
	 * @throws Exception
	 */
	private A027VO01 checkErrorInput(A027VO01 dataBean) {
		logger.debug("going into " + className + ".checkErrorInput");
		
		String flag = "0";
		dataBean.setErrFlag(flag);
		String strCheckedStr = "";
		
		// ADD BY HUDONG FOR 電話申込（物件情報入力） START 2009/10/05
		// 商品区分１必須入力チェック
		//MOD	LIYUN	GEA_SECOND改善	START	2012/08/31
		/*if (dataBean.getHinKbn1() != null && dataBean.getHinKbn1().trim().equals("")) {
			addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_HINKBN1});
			flag = "1";
		}
		
		// 商品名１必須入力チェック
		if (dataBean.getHinNam1Cmb() != null && dataBean.getHinNam1Cmb().trim().equals("")) {
			addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_HINNAM1CMB});
			flag = "1";
		}*/
		//MOD	LIYUN	GEA_SECOND改善	END	2012/08/31
		// ADD BY HUDONG FOR 電話申込（物件情報入力） END 2009/10/05
		
		// ADD BY HUDONG 20100427 FOR ITO START
		// 「設置場所」に”他”を選択したら、下記住所情報は必須入力チェックを行う
//		yaoguibo 20120913
		//耐用年数チェックの削除 by songzhao 20121113 start
//		if("1".equals(dataBean.getTypeSelect())){
//			if(dataBean.getNumDurableYears1()!=0||dataBean.getNumDurableYears2()!=0||dataBean.getNumDurableYears3()!=0){
//				boolean result = true;
//				//耐用年数のチェック
//				if(dataBean.getNumDurableYears1()!=0&&dataBean.getNumDurableYears2()==0&&dataBean.getNumDurableYears3()==0){
//					//物件1の耐用年数がある。
//					result = CheckUtils.checkTaiyouNensu(dataBean.getNumDurableYears1(), null ,dataBean.getKiKan(), 1);
//				}else if(dataBean.getNumDurableYears1()==0&&dataBean.getNumDurableYears2()!=0&&dataBean.getNumDurableYears3()==0){
//					//物件2の耐用年数がある。
//					result = CheckUtils.checkTaiyouNensu(dataBean.getNumDurableYears2(), null ,dataBean.getKiKan(), 1);
//				}else if(dataBean.getNumDurableYears1()==0&&dataBean.getNumDurableYears2()==0&&dataBean.getNumDurableYears3()!=0){
//					//物件3の耐用年数がある。
//					result = CheckUtils.checkTaiyouNensu(dataBean.getNumDurableYears3(), null ,dataBean.getKiKan(), 1);
//				}else{
//					//複数件の耐用年数
//					if(dataBean.getNumDurableYears1()==0){
//						//物件2と物件3がある。
//						int[] yearArray = new int[2];
//						yearArray[0] = dataBean.getNumDurableYears2();
//						yearArray[1] = dataBean.getNumDurableYears3();
//						result = CheckUtils.checkTaiyouNensu(0, yearArray ,dataBean.getKiKan(), 2);
//					}else if(dataBean.getNumDurableYears2()==0){
//						//物件1と物件3がある。
//						int[] yearArray = new int[2];
//						yearArray[0] = dataBean.getNumDurableYears1();
//						yearArray[1] = dataBean.getNumDurableYears3();
//						result = CheckUtils.checkTaiyouNensu(0, yearArray ,dataBean.getKiKan(), 2);
//					}else if(dataBean.getNumDurableYears3()==0){
//						//物件1と物件2がある。
//						int[] yearArray = new int[2];
//						yearArray[0] = dataBean.getNumDurableYears1();
//						yearArray[1] = dataBean.getNumDurableYears2();
//						result = CheckUtils.checkTaiyouNensu(0, yearArray ,dataBean.getKiKan(), 2);
//					}else{
//						//物件1、物件2と物件3がある。
//						int[] yearArray = new int[3];
//						yearArray[0] = dataBean.getNumDurableYears1();
//						yearArray[1] = dataBean.getNumDurableYears2();
//						yearArray[2] = dataBean.getNumDurableYears3();
//						result = CheckUtils.checkTaiyouNensu(0, yearArray ,dataBean.getKiKan(), 2);
//					}
//				}
//				//エラーがある場合、メッセージを出す。
//				if (!result) {
//					addBusinessMessage(MessageConstant.ERR064, new String[]{SystemConstant.STRMSG_KIKAN});
//					flag = "1";
//				}
//			}
//		}
		//耐用年数チェックの削除 by songzhao 20121113 end
//		yaoguibo 20120913
		if (SystemConstant.STRMSG_SECHIJUSHO_DIFF.equals(dataBean.getSechiKbn())) {
			// 郵便番号必須入力チェック
			if (dataBean.getSechizipNo1().equals("")
					|| dataBean.getSechizipNo2().equals("")) {
				if (dataBean.getSechizipNo1().equals("")) {
					addBusinessMessage(MessageConstant.ERR089,
							new String[] { SystemConstant.STRMSG_ZIPNO1 },SystemConstant.Error_ZIPNO);
					flag = "1";
				}
				if (dataBean.getSechizipNo2().equals("")) {
					addBusinessMessage(MessageConstant.ERR089,
							new String[] { SystemConstant.STRMSG_ZIPNO2 },SystemConstant.Error_ZIPNO);
					flag = "1";
				}
			}
			
			// 市区コードJISはNULL又はスペースの場合（住所検索は行わない）
			if (dataBean.getSechishikucd()!=null) {
				if ("".equals(dataBean.getSechishikucd().trim())) {
					addBusinessMessage(MessageConstant.ERR094, SystemConstant.Error_KEIJUSHO_N);
					flag = "1";	
				}
			} else {
				addBusinessMessage(MessageConstant.ERR094, SystemConstant.Error_KEIJUSHO_N);
				flag = "1";
			}
			
			// 住所必須入力チェック
			strCheckedStr = getSechiJuShoN(dataBean);
			if(strCheckedStr!=null) {
				if("".equals(strCheckedStr.trim())) {
					addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_KJD_N},SystemConstant.Error_KJD_N);
					flag = "1";
				}			
			} else {
				addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_KJD_N},SystemConstant.Error_KJD_N);
				flag = "1";
			}
			
			// 住所ｶﾅ必須入力チェック
			strCheckedStr = getSechiJuSho(dataBean);
			/*if(strCheckedStr!=null) {
				if("".equals(strCheckedStr.trim())) {
					addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_KEIJUSHO});
					flag = "1";
				}			
			} else {
				addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_KEIJUSHO});
				flag = "1";
			}		*/	

		}
		// ADD BY HUDONG 20100427 FOR ITO END		
		
		//商品名1 桁数チェック （0桁以上50桁以下入力チェック）
		if (dataBean.getHinNam1Inp().getBytes().length > SystemConstant.MAX_HINNAM1INP) {
			addBusinessMessage(MessageConstant.ERR014, new String[]{SystemConstant.STRMSG_HINNAMINP, String.valueOf(SystemConstant.MAX_HINNAM1INP / 2)});
			flag = "1";
		}
		//型式1 桁数チェック （0桁以上15桁以下入力チェック）
		if (dataBean.getKata1().getBytes().length > SystemConstant.MAX_KATA1) {
			addBusinessMessage(MessageConstant.ERR080, new String[]{String.valueOf(SystemConstant.MAX_KATA1)}, SystemConstant.Error_STRMSG_KATA1);
			flag = "1";
		}
		//MOD	LIYUN	GEA_SECOND改善	START	2012/08/31		
		//数量1 必須チェック
		/*if (dataBean.getSu1()!= null && dataBean.getSu1().trim().equals("")) {
			addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_SU});
			flag = "1";
		} */
		if (!"".equals(dataBean.getSu1())) {		
		//MOD	LIYUN	GEA_SECOND改善	END	2012/08/31
			//数量1 書式チェック
//			if (!chkHankakuSuuji(dataBean.getSu1())) {
			if (!StringCheck.isNumberCheck(dataBean.getSu1())) {//共通化対応　Mod chenxf 2009/10/15
				addBusinessMessage(MessageConstant.ERR079, SystemConstant.Error_STRMSG_SU1);
				flag = "1";
			}
			//数量1 桁数チェック （0桁以上4桁以下入力チェック）
			if (dataBean.getSu1().getBytes().length > SystemConstant.MAX_SU1) {
				addBusinessMessage(MessageConstant.ERR082, new String[]{String.valueOf(SystemConstant.MAX_SU1)}, SystemConstant.Error_STRMSG_SU1);
				flag = "1";
			}
		}
		
		//商品名2 桁数チェック （0桁以上50桁以下入力チェック）
		if (dataBean.getHinNam2Inp().getBytes().length > SystemConstant.MAX_HINNAM2INP) {
			addBusinessMessage(MessageConstant.ERR014, new String[]{SystemConstant.STRMSG_HINNAMINP, String.valueOf(SystemConstant.MAX_HINNAM2INP / 2)});
			flag = "1";
		}
		
		//型式2 桁数チェック （0桁以上15桁以下入力チェック）
		if (dataBean.getKata2().getBytes().length > SystemConstant.MAX_KATA2) {
			addBusinessMessage(MessageConstant.ERR080, new String[]{String.valueOf(SystemConstant.MAX_KATA2)}, SystemConstant.Error_STRMSG_KATA2);
			flag = "1";
		}
		//数量2
		if (!"".equals(dataBean.getSu2())) {
			//数量2  書式チェック
//			if (!chkHankakuSuuji(dataBean.getSu2())) {
			if (!StringCheck.isNumberCheck(dataBean.getSu2())) {//共通化対応　Mod chenxf 2009/10/15
				addBusinessMessage(MessageConstant.ERR079, SystemConstant.Error_STRMSG_SU2);
				flag = "1";
			}
			
			//数量2 桁数チェック （0桁以上4桁以下入力チェック）
			if (dataBean.getSu2().getBytes().length > SystemConstant.MAX_SU2) {
				addBusinessMessage(MessageConstant.ERR082, new String[]{String.valueOf(SystemConstant.MAX_SU2)}, SystemConstant.Error_STRMSG_SU2);
				flag = "1";
			}
		}
		
		//商品名3 桁数チェック （0桁以上50桁以下入力チェック）
		if (dataBean.getHinNam3Inp().getBytes().length > SystemConstant.MAX_HINNAM3INP) {
			addBusinessMessage(MessageConstant.ERR014, new String[]{SystemConstant.STRMSG_HINNAMINP, String.valueOf(SystemConstant.MAX_HINNAM3INP / 2)});
			flag = "1";
		}
		
		//型式3 桁数チェック （0桁以上15桁以下入力チェック）
		if (dataBean.getKata3().getBytes().length > SystemConstant.MAX_KATA3) {
			addBusinessMessage(MessageConstant.ERR080, new String[]{String.valueOf(SystemConstant.MAX_KATA3)}, SystemConstant.Error_STRMSG_KATA3);
			flag = "1";
		}
		
		//数量3  
		if(!"".equals(dataBean.getSu3())) {
			//数量3  書式チェック
//			if (!chkHankakuSuuji(dataBean.getSu3())) {
			if (!StringCheck.isNumberCheck(dataBean.getSu3())) {//共通化対応　Mod chenxf 2009/10/15
				addBusinessMessage(MessageConstant.ERR079, SystemConstant.Error_STRMSG_SU3);
				flag = "1";
			}
			
			//数量3 桁数チェック （0桁以上4桁以下入力チェック）
			if (dataBean.getSu3().getBytes().length > SystemConstant.MAX_SU3) {
				addBusinessMessage(MessageConstant.ERR082, new String[]{String.valueOf(SystemConstant.MAX_SU3)}, SystemConstant.Error_STRMSG_SU3);
				flag = "1";
			}
		}
		
		// ADD BY HUDONG 20100427 FOR ITO START
		// 「設置場所」に”他”を選択したら、下記住所情報の桁数チェックを行う
		if (SystemConstant.STRMSG_SECHIJUSHO_DIFF.equals(dataBean.getSechiKbn())) {
			//郵便番号前
			if (dataBean.getSechizipNo1().getBytes().length > SystemConstant.MAX_ZIPNO1) {
				addBusinessMessage(MessageConstant.ERR093, new String[]{SystemConstant.STRMSG_ZIPNO_FT},SystemConstant.Error_ZIPNO);
				flag = "1";					
			}
			
			//郵便番号後
			if (dataBean.getSechizipNo2().getBytes().length > SystemConstant.MAX_ZIPNO2) {
				addBusinessMessage(MessageConstant.ERR093, new String[]{SystemConstant.STRMSG_ZIPNO_LF},SystemConstant.Error_ZIPNO);
				flag = "1";					
			}
			
			// 住所
			if (getSechiJuShoN(dataBean).getBytes().length > SystemConstant.MAX_KEIJUSHON) {
				addBusinessMessage(MessageConstant.ERR076, new String[]{String.valueOf(SystemConstant.MAX_KEIJUSHON / 2)},SystemConstant.Error_KJD_N);
				flag = "1";								
			}
			
			//住所(ﾌﾘｶﾅ)
			/*if (getSechiJuSho(dataBean).getBytes().length > SystemConstant.MAX_KEIJUSHO - 4) {
				addBusinessMessage(MessageConstant.ERR013, new String[]{SystemConstant.STRMSG_KEIJUSHO, String.valueOf(SystemConstant.MAX_KEIJUSHO / 2 - 2)});
				flag = "1";								
			}	*/		
		}	
		// ADD BY HUDONG 20100427 FOR ITO END
		
		//月額リース料（税抜）
		if ("1".equals(dataBean.getTypeSelect())) {
			//リース期間  必須チェック
			if (dataBean.getKiKan()!= null && (dataBean.getKiKan().trim().equals("") || dataBean.getKiKan().trim().equals("0"))) {
				addBusinessMessage(MessageConstant.ERR092,SystemConstant.Error_STRMSG_KAISU);
				flag = "1";
			} else {
				
				//リース期間  書式チェック
//				if (!chkHankakuSuuji(dataBean.getKiKan())) {
				if (!StringCheck.isNumberCheck(dataBean.getKiKan())) {//共通化対応　Mod chenxf 2009/10/15
					addBusinessMessage(MessageConstant.ERR044, new String[]{SystemConstant.STRMSG_KIKAN});
					flag = "1";
				}
				
				//リース期間  桁数チェック （0桁以上3桁以下入力チェック）
				if (dataBean.getKiKan().getBytes().length > SystemConstant.MAX_KIKAN_L) {
					addBusinessMessage(MessageConstant.ERR013, new String[]{SystemConstant.STRMSG_KIKAN, String.valueOf(SystemConstant.MAX_KIKAN_L)});
					flag = "1";
				}
			}
			
			if (!"".equals(dataBean.getKetTak()) ) {
				//月額リース料（税抜）  書式チェック
//				if (!chkHankakuSuuji(dataBean.getKetTak())) {
				if (!StringCheck.isNumberCheck(dataBean.getKetTak())) {//共通化対応　Mod chenxf 2009/10/15
					addBusinessMessage(MessageConstant.ERR079,SystemConstant.Error_Amount);
					flag = "1";
				}
				
				//月額リース料（税抜） 桁数チェック （0桁以上10桁以下入力チェック）
				if (dataBean.getKetTak().getBytes().length > SystemConstant.MAX_KETTAK) {
					addBusinessMessage(MessageConstant.ERR084, new String[]{String.valueOf(SystemConstant.MAX_KETTAK)},SystemConstant.Error_Amount);
					flag = "1";
				}
			}
			
			//物件価額
			if (!"".equals(dataBean.getKnTak())) {
				//物件価額  書式チェック
//				if (!chkHankakuSuuji(dataBean.getKnTak())) {
				if (!StringCheck.isNumberCheck(dataBean.getKnTak())) {//共通化対応　Mod chenxf 2009/10/15
					addBusinessMessage(MessageConstant.ERR079, SystemConstant.Error_Amount);
					flag = "1";
				}
				
				//物件価額  桁数チェック （0桁以上10桁以下入力チェック）
				if (dataBean.getKnTak().getBytes().length > SystemConstant.MAX_KNTAK) {
					addBusinessMessage(MessageConstant.ERR084, new String[]{String.valueOf(SystemConstant.MAX_KNTAK)}, SystemConstant.Error_Amount);
					flag = "1";
				}
			}
			
		} else {
			
			//支払回数  必須チェック
			if (dataBean.getKiKan()!= null && dataBean.getKiKan().trim().equals("")) {
				addBusinessMessage(MessageConstant.ERR079, SystemConstant.Error_STRMSG_KAISU1);
				flag = "1";
			} else {
				
				//支払回数 書式チェック
//				if (!chkHankakuSuuji(dataBean.getKiKan())) {
				if (!StringCheck.isNumberCheck(dataBean.getKiKan())) {//共通化対応　Mod chenxf 2009/10/15
					addBusinessMessage(MessageConstant.ERR079, SystemConstant.Error_STRMSG_KAISU1);
					flag = "1";
				}
				
				//支払回数  桁数チェック （0桁以上3桁以下入力チェック
				if (dataBean.getKiKan().getBytes().length > SystemConstant.MAX_KAISU1) {
					addBusinessMessage(MessageConstant.ERR084, new String[]{String.valueOf(SystemConstant.MAX_KAISU1)}, SystemConstant.Error_STRMSG_KAISU1);
					flag = "1";
				}
			}
			
			//物件価格合計（税込） 必須チェック 
			if (dataBean.getKnTak()!= null && dataBean.getKnTak().trim().equals("")) {
				addBusinessMessage(MessageConstant.ERR079,SystemConstant.Error_Amount);
				flag = "1";
			} else {
				
				//物件価格合計（税込） 書式チェック
//				if (!chkHankakuSuuji(dataBean.getKnTak())) {
				if (!StringCheck.isNumberCheck(dataBean.getKnTak())) {//共通化対応　Mod chenxf 2009/10/15
					addBusinessMessage(MessageConstant.ERR079, SystemConstant.Error_Amount);
					flag = "1";
				}
				
				//物件価格合計（税込）  桁数チェック （0桁以上10桁以下入力チェック）
				if (dataBean.getKnTak().getBytes().length > SystemConstant.MAX_KNTAK1) {
					addBusinessMessage(MessageConstant.ERR084, new String[]{String.valueOf(SystemConstant.MAX_KNTAK1)}, SystemConstant.Error_Amount);
					flag = "1";
				}
			}
		}
		
		// ADD BY HUDONG FOR 「漢字・カナ」住所入力の対応 START
		// 業務ロジックチェック		
		if ("0".equals(flag)) {
			// 「設置場所」に”他”を選択したら、下記住所情報は必須入力チェックを行う
			if (SystemConstant.STRMSG_SECHIJUSHO_DIFF.equals(dataBean.getSechiKbn())) {
				// 住所入力と住所検索戻り値の一致性チェックを行う。
				// 郵便番号で郵便番号M（UN2M035）から住所情報を取得する
				A027VO01 addressA027VO = new A027VO01();
				addressA027VO.setSelJuShoFlg("A028");
				addressA027VO.setSechizipNo1(dataBean.getSechizipNo1());
				addressA027VO.setSechizipNo2(dataBean.getSechizipNo2());
				addressA027VO = a027service.getAddrList(addressA027VO);
				
				// 画面入力住所（漢字）
				String page_AddressN="";
				// 画面入力住所（カナ）
				String page_Address="";
				// DB取得住所（漢字）
				String db_AddressN="";
				// DB取得住所（カナ）
				String db_address="";
				
				// 郵便番号で郵便番号M（UN2M035）から住所が取得できる。
				if ("0".equals(addressA027VO.getIsAlertNoFind())) {
					
					// 画面				
					page_AddressN = StringUtil.nullToBlank(dataBean
							.getSechiJuSho_N1()).trim()
							+ "　"
							+ StringUtil
									.nullToBlank(dataBean.getSechiJuSho_N2()).trim()
							+ "　"
							+ StringUtil
									.nullToBlank(dataBean.getSechiJuSho_N3()).trim();
					
					// 画面
					page_Address = StringUtil.nullToBlank(dataBean
							.getSechiJuSho1()).trim()
							+ " "
							+ StringUtil
									.nullToBlank(dataBean.getSechiJuSho2()).trim()
							+ " "
							+ StringUtil
									.nullToBlank(dataBean.getSechiJuSho3()).trim();
					
					// 1件だけ取得した。				
					if ("0".equals(addressA027VO.getIsPopWIn())) {
						// DB
						db_AddressN = StringUtil.nullToBlank(addressA027VO
								.getSechiJuSho_N1()).trim()
								+ "　"
								+ StringUtil
										.nullToBlank(addressA027VO.getSechiJuSho_N2()).trim()
								+ "　"
								+ StringUtil
										.nullToBlank(addressA027VO.getSechiJuSho_N3()).trim();
						
						// DB
						db_address = StringUtil.nullToBlank(addressA027VO
								.getSechiJuSho1()).trim()
								+ " "
								+ StringUtil
										.nullToBlank(addressA027VO.getSechiJuSho2()).trim()
								+ " "
								+ StringUtil
										.nullToBlank(addressA027VO.getSechiJuSho3()).trim();
						
						// 画面＝DB　漢字
						if (page_AddressN.equals(db_AddressN)) {
							addBusinessMessage(MessageConstant.ERR010, SystemConstant.Error_KJD_N);
							flag = "1";
						}
						// 画面＝DB　カナ
						if (page_Address.equals(db_address)) {
							addBusinessMessage(MessageConstant.ERR011);
							flag = "1";
						}
						
					// 複数件を取得した						
					} else {
						List addrList = addressA027VO.getAddrList();
						Iterator ito = addrList.iterator();
						
						while (ito.hasNext()) {
							A027VO01 addr = new A027VO01();
							// 住所転換を行う
							addr.setSelJuShoFlg("A028");
							addr.convertAddr((A027VO02)ito.next());							
							
							// DB
							db_AddressN = StringUtil.nullToBlank(addr
									.getSechiJuSho_N1()).trim()
									+ "　"
									+ StringUtil
											.nullToBlank(addr.getSechiJuSho_N2()).trim()
									+ "　"
									+ StringUtil
											.nullToBlank(addr.getSechiJuSho_N3()).trim();
							
							// DB
							db_address = StringUtil.nullToBlank(addr
									.getSechiJuSho1()).trim()
									+ " "
									+ StringUtil
											.nullToBlank(addr.getSechiJuSho2()).trim()
									+ " "
									+ StringUtil
											.nullToBlank(addr.getSechiJuSho3()).trim();
							
							// 画面＝DB　漢字
							if (page_AddressN.equals(db_AddressN)) {
								addBusinessMessage(MessageConstant.ERR010, SystemConstant.Error_KJD_N);
								flag = "1";
							}
							// 画面＝DB　カナ
							if (page_Address.equals(db_address)) {
								addBusinessMessage(MessageConstant.ERR011);
								flag = "1";
							}
							
							if ("1".equals(flag)) {
								break;
							}
							
						}
					}
				}				
				
			}
		}
		// ADD BY HUDONG FOR 「漢字・カナ」住所入力の対応 END
		
		dataBean.setErrFlag(flag);
		
		logger.debug("going out " + className + ".checkErrorInput");
		
		return dataBean;
	}
	
	/**
	 * ・商品チェック<br>
	 * 　選択した商品がその他（ANKFLG0="1"）の場合、商品名を必須入力とする<br>
	 * ・期間は1以上240以下とする<br>
	 * ・リースの場合、月額リース料か物件価格合計のどちらか一方を必須入力とする
	 * @param dataBean
	 * @return 0/1 正常/エァー 
	 * @throws Exception
	 */
	private A027VO01 checkError(A027VO01 dataBean) {
		logger.debug("going into " + className + ".checkError");
		
		//0/1 正常/エァー 
		String flag = "0";
		dataBean.setErrFlag(flag);
		
		int tmp;
		A028VO01 a028vo01 = new A028VO01();
		String strCheckedStr = "";
// Del by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 Start				
//		// 商品１
//		if (dataBean.getHinNam1Cmb() != null && dataBean.getHinNam1Cmb().length() > 0) {
//			tmp = Integer.parseInt(dataBean.getHinNam1Cmb());
//			a028vo01 = (A028VO01) dataBean.getHinNam().get(tmp);
//			if (a028vo01.getAnkFlg0().equals("1")) {
//				if (dataBean.getHinNam1Inp() == null || dataBean.getHinNam1Inp().length() < 1) {
//					addBusinessMessage(MessageConstant.ERR075, SystemConstant.Error_STRMSG_HINNAM1_W);
//					flag = "1";						
//				}
//			}
//			// 数量１			
//			if((StringUtility.trimAll(dataBean.getSu1())).equals("") || StringUtility.trimAll(dataBean.getSu1()).equals("0")){
//				addBusinessMessage(MessageConstant.ERR079, SystemConstant.Error_STRMSG_SU1);
//				flag = "1";	
//			}
//		}
//		// 商品２
//		if (dataBean.getHinNam2Cmb() != null && dataBean.getHinNam2Cmb().length() > 0) {
//			tmp = Integer.parseInt(dataBean.getHinNam2Cmb());
//			a028vo01 = (A028VO01) dataBean.getHinNam().get(tmp);
//			if (a028vo01.getAnkFlg0().equals("1")) {
//				if (dataBean.getHinNam2Inp() == null || dataBean.getHinNam2Inp().length() < 1) {
//					addBusinessMessage(MessageConstant.ERR075, SystemConstant.Error_STRMSG_HINNAM2_W);
//					flag = "1";						
//				}
//			}
//			// 数量２
//			if((StringUtility.trimAll(dataBean.getSu2())).equals("") || StringUtility.trimAll(dataBean.getSu2()).equals("0")){
//				addBusinessMessage(MessageConstant.ERR079, SystemConstant.Error_STRMSG_SU2);
//				flag = "1";	
//			}
//		}else{
//			// 未選択状態で、型式・数量は入力不可
//			if (dataBean.getKata2() != null && dataBean.getKata2().length() >= 1) {
//				addBusinessMessage(MessageConstant.ERR037, new String[]{SystemConstant.STRMSG_KATA}, SystemConstant.Error_STRMSG_KATA2);
//				flag = "1";	
//			}
//			if (dataBean.getSu2() != null && dataBean.getSu2().length() >= 1 && Long.parseLong(dataBean.getSu2()) >= 1) {
//				addBusinessMessage(MessageConstant.ERR037, new String[]{SystemConstant.STRMSG_SU}, SystemConstant.Error_STRMSG_SU2);
//				flag = "1";	
//			}
//		}
//		// 商品３
//		if (dataBean.getHinNam3Cmb() != null && dataBean.getHinNam3Cmb().length() > 0) {
//			tmp = Integer.parseInt(dataBean.getHinNam3Cmb());
//			a028vo01 = (A028VO01) dataBean.getHinNam().get(tmp);
//			if (a028vo01.getAnkFlg0().equals("1")) {
//				if (dataBean.getHinNam3Inp() == null || dataBean.getHinNam3Inp().length() < 1) {
//					addBusinessMessage(MessageConstant.ERR075, SystemConstant.Error_STRMSG_HINNAM3_W);
//					flag = "1";					
//				}
//			}
//			// 数量３
//			if((StringUtility.trimAll(dataBean.getSu3())).equals("") || StringUtility.trimAll(dataBean.getSu3()).equals("0")){
//				addBusinessMessage(MessageConstant.ERR079, SystemConstant.Error_STRMSG_SU3);
//				flag = "1";
//			}
//		}else{
//			// 未選択状態で、型式・数量は入力不可
//			// 未選択状態で、型式・数量は入力不可
//			if (dataBean.getKata3() != null && dataBean.getKata3().length() >= 1) {
//				addBusinessMessage(MessageConstant.ERR037, new String[]{SystemConstant.STRMSG_KATA}, SystemConstant.Error_STRMSG_KATA3);
//				flag = "1";
//			}
//			if (dataBean.getSu3() != null && dataBean.getSu3().length() >= 1 && Long.parseLong(dataBean.getSu3()) >= 1) {
//				addBusinessMessage(MessageConstant.ERR037, new String[]{SystemConstant.STRMSG_SU}, SystemConstant.Error_STRMSG_SU3);
//				flag = "1";
//			}
//		}
// Del by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 Start		
		// 期間
		if (Integer.parseInt(dataBean.getKiKan()) < 1 || Integer.parseInt(dataBean.getKiKan()) > SystemConstant.MAX_KIKAN) {
			if (SystemConstant.WEBTORSYU_LEASE.equals(dataBean.getTypeSelect())) {
				addBusinessMessage(MessageConstant.ERR085, SystemConstant.Error_STRMSG_KAISU1);
				flag = "1";
			} else {
				addBusinessMessage(MessageConstant.ERR085, SystemConstant.Error_STRMSG_KAISU1);
				flag = "1";				
			}
		}
		// 金額
		if (dataBean.getTypeSelect().equals(SystemConstant.WEBTORSYU_LEASE)) {
			// 両方未入力は駄目
			if ((dataBean.getKetTak() == null || dataBean.getKetTak().length() < 1 || Long.parseLong(dataBean.getKetTak()) == 0)
					&& (dataBean.getKnTak() == null || dataBean.getKnTak().length() < 1 || Long.parseLong(dataBean.getKnTak()) == 0)) {
				addBusinessMessage(MessageConstant.ERR039, new String[]{SystemConstant.STRMSG_GETGAK, SystemConstant.STRMSG_BKNGAKN});
				flag = "1";	
			}
			// 両方入力は駄目
			if ((dataBean.getKetTak() != null && dataBean.getKetTak().length() >= 1 ) && (dataBean.getKnTak() != null && dataBean.getKnTak().length() >= 1)) {
				if ((Long.parseLong(dataBean.getKetTak()) > 0) && (Long.parseLong(dataBean.getKnTak()) > 0)) {
					addBusinessMessage(MessageConstant.ERR040, SystemConstant.Error_Amount);
					flag = "1";	
				}
			}
		}
		// 総額
		if (SystemConstant.WEBTORSYU_LEASE.equals(dataBean.getTypeSelect())
				&& (dataBean.getKetTak() != null && dataBean.getKetTak().length() > 0)) {
			long getGak = Long.parseLong(dataBean.getKetTak());
			if (String.valueOf(getGak * Integer.parseInt(dataBean.getKiKan())).length() > SystemConstant.MAX_SOGAKK) {
				addBusinessMessage(MessageConstant.ERR041, SystemConstant.Error_Amount);
				flag = "1";	
			}
		}
		/* 半角文字チェック */
	
//		if(!checkHanKanaCharacter(dataBean.getKata1(), SystemConstant.STRMSG_KATA1)) {
		if (!StringCheck.isHanKanaCheck(dataBean.getKata1())){ //共通化対応　Mod chenxf 2009/10/15
			addBusinessMessage(MessageConstant.ERR017, new String[]{SystemConstant.STRMSG_KATA, dataBean.getKata1()},SystemConstant.Error_STRMSG_KATA1);
			flag = "1";
		}

//		if(!checkHanKanaCharacter(dataBean.getKata2(), SystemConstant.STRMSG_KATA2)) {
		if (!StringCheck.isHanKanaCheck(dataBean.getKata2())){ //共通化対応　Mod chenxf 2009/10/15
			addBusinessMessage(MessageConstant.ERR017, new String[]{SystemConstant.STRMSG_KATA, dataBean.getKata2()},SystemConstant.Error_STRMSG_KATA2);
			flag = "1";
		}
				
//		if (!checkHanKanaCharacter(dataBean.getKata3(), SystemConstant.STRMSG_KATA3)) {
		if (!StringCheck.isHanKanaCheck(dataBean.getKata3())){ //共通化対応　Mod chenxf 2009/10/15
			addBusinessMessage(MessageConstant.ERR017, new String[]{SystemConstant.STRMSG_KATA, dataBean.getKata3()},SystemConstant.Error_STRMSG_KATA3);
			flag = "1";
		}
		int ret = -1;	//FindBug 対応　Add chenxf 2009/09/15
		/* 全角文字チェック */
//		if(!CheckUtility.chk2ByteStr(dataBean.getHinNam1Inp())){
		if(!StringCheck.isANKCheck2(dataBean.getHinNam1Inp())){			//　chenxf 2009/7/9 mod　メソッド実装位置変更
			addBusinessMessage(MessageConstant.ERR019, new String[]{SystemConstant.STRMSG_HINNAM1INP});
			flag = "1";	
		}
		/*else{
			
//			if (!isUseable(dataBean.getHinNam1Inp(), SystemConstant.STRMSG_HINNAM1INP)) {//FindBug 対応　chenxf 2009/09/15
			ret = PcToAcosUtility.isUseable(dataBean.getHinNam1Inp(), SystemConstant.STRMSG_HINNAM1INP);
			if (ret >= 0 ) {
				addBusinessMessage(MessageConstant.ERR017, new String[]{SystemConstant.STRMSG_HINNAM1INP, dataBean.getHinNam1Inp().substring(ret, ret + 1)});
				flag = "1";
			}			
		}*/
//		if(!CheckUtility.chk2ByteStr(dataBean.getHinNam2Inp())){
		if(!StringCheck.isANKCheck2(dataBean.getHinNam2Inp())){			//　chenxf 2009/7/9 mod　メソッド実装位置変更
			addBusinessMessage(MessageConstant.ERR019, new String[]{SystemConstant.STRMSG_HINNAM2INP});
			flag = "1";				
		}
		/*else{
			
//			if (!isUseable(dataBean.getHinNam2Inp(), SystemConstant.STRMSG_HINNAM2INP)) {//FindBug 対応　chenxf 2009/09/15
			ret = PcToAcosUtility.isUseable(dataBean.getHinNam2Inp(), SystemConstant.STRMSG_HINNAM2INP);
			if (ret >= 0 ) {
				addBusinessMessage(MessageConstant.ERR017, new String[]{SystemConstant.STRMSG_HINNAM2INP, dataBean.getHinNam2Inp().substring(ret, ret + 1)});
				flag = "1";	
			}							
		}*/
//		if(!CheckUtility.chk2ByteStr(dataBean.getHinNam3Inp())){
		if(!StringCheck.isANKCheck2(dataBean.getHinNam3Inp())){			//　chenxf 2009/7/9 mod　メソッド実装位置変更
			addBusinessMessage(MessageConstant.ERR019, new String[]{SystemConstant.STRMSG_HINNAM3INP});
			flag = "1";	
		}
		/*else{
			
//			if (!isUseable(dataBean.getHinNam3Inp(), SystemConstant.STRMSG_HINNAM3INP)) {//FindBug 対応　chenxf 2009/09/15
			ret = PcToAcosUtility.isUseable(dataBean.getHinNam3Inp(), SystemConstant.STRMSG_HINNAM3INP);
			if (ret >= 0 ) {
				addBusinessMessage(MessageConstant.ERR017, new String[]{SystemConstant.STRMSG_HINNAM3INP, dataBean.getHinNam3Inp().substring(ret, ret + 1)});
				flag = "1";
			}	
			
		}*/
// Del by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 Start		
//		// MOD BY HUDONG 20100427 FOR ITO START
//		// 「設置場所」に”他”を選択したら、下記住所情報の型式チェックを行う
//		if (SystemConstant.STRMSG_SECHIJUSHO_DIFF.equals(dataBean.getSechiKbn())) {
//			//郵便番号1
//			strCheckedStr = dataBean.getSechizipNo1();
//			if (!"".equals(strCheckedStr) && !StringCheck.isNumberCheck(strCheckedStr.replaceAll(" ", ""))) {
//				addBusinessMessage(MessageConstant.ERR093, new String[]{SystemConstant.STRMSG_ZIPNO_FT}, SystemConstant.Error_ZIPNO);
//				flag = "1";	
//			}
//			
//			//郵便番号2 
//			strCheckedStr = dataBean.getSechizipNo2();
//			if (!"".equals(strCheckedStr) && !StringCheck.isNumberCheck(strCheckedStr.replaceAll(" ", ""))) {
//				addBusinessMessage(MessageConstant.ERR093, new String[]{SystemConstant.STRMSG_ZIPNO_LF}, SystemConstant.Error_ZIPNO);
//				flag = "1";	
//			}
//			
//			//住所
//			if (!StringCheck.isANKCheck2(getSechiJuShoN(dataBean))) {
//				addBusinessMessage(MessageConstant.ERR090, SystemConstant.Error_KEIJUSHON);
//				flag = "1";	
//			}
//			/*else{
//				ret = PcToAcosUtility.isUseable(dataBean.getSechiJuSho_N(), SystemConstant.STRMSG_KEIJUSHON);
//				if (ret >= 0 ) {
//					addBusinessMessage(MessageConstant.ERR017, new String[]{SystemConstant.STRMSG_KEIJUSHON, dataBean.getSechiJuSho_N().substring(ret, ret + 1)});
//					flag = "1";
//				}			
//			}*/
//			
//			//住所(ﾌﾘｶﾅ)
//			/*if (!StringCheck.isHanKanaCheck(dataBean.getSechiJuSho())){
//				addBusinessMessage(MessageConstant.ERR019, new String[]{SystemConstant.STRMSG_KEIJUSHO});
//				flag ="1";
//			}
//			
//		}
//			 */	
//		// MOD BY HUDONG 20100427 FOR ITO END		
// Del by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 End				
		dataBean.setErrFlag(flag);
		
		logger.debug("going out " + className + ".checkError");
		
		return dataBean;
	}
	
	// ADD BY HUDONG 20100427 FOR ITO START
	/**
	 * /設置先住所漢字を返却する.
	 * @return 設置先住所漢字 <code>String</code>
	 */
	private String getSechiJuShoN(A027VO01 _dataBean) {
		logger.debug("going into " + className + ".getKeiJushoN");
		
		String ret = "";
		if (_dataBean.getSechiJuSho_N2() != null && _dataBean.getSechiJuSho_N2().length() > 0) {
			if (ret.length() > 0) {
				ret += "　";
			}
			ret += _dataBean.getSechiJuSho_N2();
		}
		if (_dataBean.getSechiJuSho_N3() != null && _dataBean.getSechiJuSho_N3().length() > 0) {
			if (ret.length() > 0) {
				ret += "　";
			}
			ret += _dataBean.getSechiJuSho_N3();
		}

		_dataBean.setSechiJuSho_N(ret);
		
		logger.debug("going out " + className + ".getKeiJushoN");
		return ret;		
	}
	
	/**
	 * /設置先住所ｶﾅを返却する.
	 * @return 設置先住所ｶﾅ <code>String</code>
	 */	
	private String getSechiJuSho(A027VO01 _dataBean) {
		logger.debug("going into " + className + ".getKeiJuSho");
		
		String ret = "";
		if (_dataBean.getSechiJuSho2() != null && _dataBean.getSechiJuSho2().length() > 0) {
			if (ret.length() > 0) {
				ret += " ";
			}
			ret += _dataBean.getSechiJuSho2();
		}
		if (_dataBean.getSechiJuSho3() != null && _dataBean.getSechiJuSho3().length() > 0) {
			if (ret.length() > 0) {
				ret += " ";
			}
			ret += _dataBean.getSechiJuSho3();
		}

		_dataBean.setSechiJuSho(ret);
		
		logger.debug("going out " + className + ".getKeiJuSho");
		return ret;
	}
	// ADD BY HUDONG 20100427 FOR ITO END	
	
	/**
	 * 変えてグループを数えます
	 * @param selectCollection
	 * @return BaseCTSVO[]
	 */
	public BaseCTSVO[] convertSelectCollection(BaseCTSVO[] selectCollection) {
		logger.debug("going into " + className + ".convertSelectCollection");
	
		BaseCTSVO[] newSelectCollection = new  BaseCTSVO[selectCollection.length - 1];
		
		for (int i=0; i<newSelectCollection.length;i++) {
			newSelectCollection[i] = selectCollection[i + 1];
		}
		
		logger.debug("going out " + className + ".convertSelectCollection");
		
		return newSelectCollection;
	}
	
	// ADD BY SUNJIAYANG FOR GEA2_SECOND 社内の場合、ＦＡＸ連絡区分flgの追加 2014/01/16 START
	public A027VO01 getAnkFaxRenkbn(A027VO01 a027vo01,A028VO01 a028vo01){
		//「AutoFax有無区分」checkboxの表示制御
		A028VO01 getAnkFaxRenkbn = a028dao.getAnkFaxRenkbn(a028vo01);
		if("5".equals(getAnkFaxRenkbn.getFaxRenKbn()) || "6".equals(getAnkFaxRenkbn.getFaxRenKbn()) || "7".equals(getAnkFaxRenkbn.getFaxRenKbn()) || "A".equals(getAnkFaxRenkbn.getFaxRenKbn())){
			a027vo01.setAnkFaxRenkbnflg("1");
		}else{
			a027vo01.setAnkFaxRenkbnflg("0");
		}
		return a027vo01;
	}
	// ADD BY SUNJIAYANG FOR GEA2_SECOND 社内の場合、ＦＡＸ連絡区分flgの追加 2014/01/16 END
	
	// ADD BY HUDONG FOR 「漢字・カナ」住所入力の対応 START
	public A027Service getA027service() {
		return a027service;
	}


	public void setA027service(A027Service a027service) {
		this.a027service = a027service;
	}
	// ADD BY HUDONG FOR 「漢字・カナ」住所入力の対応 END

	public A029Dao getA029dao() {
		return a029dao;
	}


	public void setA029dao(A029Dao a029dao) {
		this.a029dao = a029dao;
	}


	public void setMessage(String err008) {
		// TODO 自動生成されたメソッド・スタブ
		
	}
	
	//ADD 2014/10/20 Jiangmq For light_second 物件API Start
	public List<A028VO01> getItemType (String ukehou) {
		A028VO01 a028vo01 = new A028VO01();
		if (SystemConstant.ANKUKEHOU_WEB.equals(ukehou)) {
			a028vo01.setAnkCode1(SystemConstant.CODE1_HINKBN);
		}
		else {
			a028vo01.setAnkCode1(SystemConstant.CODE1_HINKBN_TEL);
		}
		//商品区分を検索する。
		List<A028VO01> itemTypeList = a028dao.selectListByCode1A028(a028vo01);
		if (null != itemTypeList && itemTypeList.size()>0) {
			itemTypeList.get(0).setKnjCodeName("過去6か月の契約物件から選択・その他");
		}
		return itemTypeList;
	}
	
	public List<A028VO01> getItemName (String ukehou, String storeCode) {
		A028VO01 a028vo01 = new A028VO01();
		A028VO01 a028vo01_1 = new A028VO01();
		A028VO01 a028vo01_2 = new A028VO01();
		A028VO01 a028vo01_3 = new A028VO01();
		A028VO01 a028vo01_4 = new A028VO01();
		A028VO01 a028vo01_5 = new A028VO01();
		
		if (SystemConstant.ANKUKEHOU_WEB.equals(ukehou)) {
			a028vo01_1.setAnkCode1(SystemConstant.CODE1_HINKBN);
			a028vo01_1.setAnkCode12(SystemConstant.CODE1_HINKBN_1);
		}
		else {
			a028vo01_1.setAnkCode1(SystemConstant.CODE1_HINKBN_TEL);
			a028vo01_1.setAnkCode12(SystemConstant.CODE1_HINKBN_1_TEL);
		}
		List hinKbn = getItemType(ukehou);
		a028vo01_3 = (A028VO01) hinKbn.get(0);
		a028vo01_3.setKnjCodeName("過去6か月の契約物件から選択・その他");
		
		//商品名を検索する。
		a028vo01.setAnkStrcd(storeCode);
		List bukkenRirekiListNew = a028dao.selectListByCode2A028(a028vo01_1);
		List bukkenRirekiList = a028dao.getBukkenRireki(a028vo01);
		if(bukkenRirekiList.size()>0){
			for (int i = 0; i < bukkenRirekiList.size(); i++) {
				a028vo01_2 = (A028VO01)bukkenRirekiList.get(i);
				a028vo01_2.setAnkCode3(a028vo01_3.getAnkCode2());
			}
			a028vo01_4.setAnkCode3(a028vo01_3.getAnkCode2());
			a028vo01_4.setAnkFlg0("1");
			a028vo01_4.setAnkCode2(SystemConstant.STRMSG_HINNAM1CMB_OTHER);
			a028vo01_4.setKnjCodeName(SystemConstant.STRMSG_HINNAM1CMB_OTHER_NM);
			bukkenRirekiList.add(a028vo01_4);
		}else{
			a028vo01_5.setAnkCode3(a028vo01_3.getAnkCode2());
			a028vo01_5.setKnjCodeName("なし");
			bukkenRirekiList.add(a028vo01_5);
			a028vo01_4.setAnkCode3(a028vo01_3.getAnkCode2());
			a028vo01_4.setAnkFlg0("1");
			a028vo01_4.setAnkCode2(SystemConstant.STRMSG_HINNAM1CMB_OTHER);
			a028vo01_4.setKnjCodeName(SystemConstant.STRMSG_HINNAM1CMB_OTHER_NM);
			bukkenRirekiList.add(a028vo01_4);
		}
		for (int i = 0; i < bukkenRirekiListNew.size(); i++) {
			bukkenRirekiList.add(bukkenRirekiListNew.get(i));
		}
		
		return bukkenRirekiList;
		
	}
	//ADD 2014/10/20 Jiangmq For light_second 物件API End
}