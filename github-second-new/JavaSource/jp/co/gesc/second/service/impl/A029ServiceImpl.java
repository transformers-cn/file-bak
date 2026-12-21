//Classification: GE Confidential
package jp.co.gesc.second.service.impl;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.HtmlUtility;
import jp.co.gesc.base.util.MailInfo;
import jp.co.gesc.base.util.MailPropertyUtil;
import jp.co.gesc.base.util.PcToAcosUtility;
import jp.co.gesc.base.util.SendMail;
import jp.co.gesc.base.util.StringCheck;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.StringUtility;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.base.util.ViewerFormat;
import jp.co.gesc.second.dao.A028Dao;
import jp.co.gesc.second.dao.A029Dao;
import jp.co.gesc.second.service.A029Service;
import jp.co.gesc.second.valueobject.A026VO01;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.A027VO03;
import jp.co.gesc.second.valueobject.A028VO01;
import jp.co.gesc.second.valueobject.A029VO01;
import jp.co.gesc.second.valueobject.GupContractVO;
//import jp.gecapital.www.schema.ei.ito.apl.AplRegInType;
//import jp.gecapital.www.schema.ei.ito.apl.AplRegOutType;
//import jp.gecapital.www.schema.ei.ito.apl.AplUpdPrptInType;
//import jp.gecapital.www.schema.ei.ito.apl.ItoBuKenInfoType;
//import jp.gecapital.www.wsdl.ei.ito.ESBAplPService.ESBAplPPortType;
//import jp.gecapital.www.wsdl.ei.ito.ESBAplPService.ESBAplPService;
//import jp.gecapital.www.wsdl.ei.ito.ESBAplPService.ESBAplPServiceLocator;
import jp.co.gesc.second.webservice.WebserviceManager;
import jp.gecapital.schema.ei.eiwsexception.EIWSExceptionType;
import jp.gecapital.schema.ei.ito.apl.AplRegInType;
import jp.gecapital.schema.ei.ito.apl.AplRegOutType;
import jp.gecapital.schema.ei.ito.apl.ItoBuKenInfoType;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.ibm.ws.webservices.engine.client.Stub;


/**
*
* File Name: A029ServiceImpl.java (ＷＥＢ申込(申込内容確認)サービス実装)
*　　　　 
* Created: 2008/7/25
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:45:49 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/25		TengXiaoJun		新規作成
*	2.0		2009/9/23		CHENXF		電話申込（申込内容確認）
*	3.0		2010/04/13		HUDONG		ITO対応（WEB申込－企業情報入力）
*	4.0		2010/4/27		JiangYun		電話申込（受付日時項目追加対応）
*	5.0		2010/05/25		HUDONG			ITO対応（WEB申込－20100525変更）
*	6.0		2010/06/18		HUDONG			ITO対応（WEBサービス－実装UNT003）
*	7.0		2010/08/25		HUDONG			ITO対応（ITO送信住所以下名変更）
*	8.0		2010/11/11		HUDONG			WEBサービス修正（WS申込情報送信バグ対応）
*	9.0		2011/06/14		HUDONG			SBK[0008200008](SECONDWeb申込み電話番号バリデーションチェック追加対応)
*	10.0	2012/03/07		HUDONG			MR2：[S0120003](【SECOND】-WEB申込受付メールの問合せ電話番号の削除)
*	11.0	2012/04/11		HUDONG			S0120006（WEB申込－取扱店担当者の追加）
*	12.0	2012/06/22		HUDONG			TDB引用
*	13.0	2012/09/11		DHC				GEA_SECOND改善
*	14.0    2012/09/25		YANGGUANG	    GEA_SECOND改善
*	15.0    2012/11/12		YANGGUANG	    GEA_SECOND改善
*	16.0	2013/01/21		SUNJIAYANG    	サーバのチェックメッセジー内容表示位置調整
*	17.0	2013/03/08		SUNJIAYANG    	審査申込-TDB引用の場合の住所以下名30桁制限
*	18.0	2013/03/01		WANGSHUAI		SECONDのQUEING化
*	19.0	2013/03/14		WANGSHUAI		SECONDのQUEING化
*   20.0    2013/11/16      LIQIANG         審査結果一覧（既存申込改修)
*   21.0    2014/04/01      SUNJIAYANG      GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します
*   22.0	2014/06/04		SUNJIAYANG		GEA3_SECOND No.27:申込コメント・納品予定日を追加します
*   23.0	2015/06/25		Jiangmq			GUP
*   24.0	2015/08/10		ShanYi			WebService
*   24.1	2017/01/05		DongZhengang	項目「法人番号」と項目「ダンズナンバー」を追加します
**/
public class A029ServiceImpl extends BaseBusinessServiceImpl implements A029Service {

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	private String className = getClass().getName();		
	
	private A029Dao a029dao;
	private A028Dao a028dao;
	//Add 20150810 start.
	private WebserviceManager webserviceManager;
	//Add 20150810 end.
	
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
	public A027VO01 init(A027VO01 a027vo01, String ukehou) {		
		logger.debug("going into " + className + ".init");
		
		a027vo01 = this.convertInputValues(a027vo01);
	
//		DEL BY CHENXF FOR 電話申込対応  START 2009/09/23
		//商品区分を検索する。
//		A028VO01 a028vo01 = new A028VO01();
//		a028vo01.setAnkCode1(SystemConstant.CODE1_HINKBN);
//		a027vo01.setHinKbn(a028dao.selectListByCode1A028(a028vo01));
//		//商品名を検索する。
//		A028VO01 a028vo01_1 = new A028VO01();
//		a028vo01_1.setAnkCode1(SystemConstant.CODE1_HINKBN);
//		a028vo01_1.setAnkCode12(SystemConstant.CODE1_HINKBN_1);
//		a027vo01.setHinNam(a028dao.selectListByCode2A028(a028vo01_1));		
//		DEL BY CHENXF FOR 電話申込対応 END 2009/09/23
				
		//法人名（会社）（表示用）
		try {
			a027vo01.setKeiNamDisp(this.getHoKbnKeiNamN(a027vo01.getHiKoKbn(), a027vo01.getHoKoZgKbn(), a027vo01.getKeiNam_N()));
			// 20170424 Add By ShanYi for AMLプロセス 法人格と前後表記区分がブランクの対応 Start
			// 入力方法=opera法人検索  & 法人格=0　⇒　法人格前後区分=ブランク
			if("6".equals(a027vo01.getAnkwebmouniu()) && "0".equals(a027vo01.getHiKoKbn())){
				a027vo01.setKeiNamDisp(a027vo01.getKeiNam_N());
			}
			// 20170424 Add By ShanYi for AMLプロセス 法人格と前後表記区分がブランクの対応 End
		} catch (Exception e) {
			logger.error("A028ServiceImpl.init()--getHoKbnKeiNamN() err:" + e.getMessage());
			e.printStackTrace();
		}
		
//		DEL BY CHENXF FOR 電話申込（物件情報入力） START 2009/09/23
		//商品名1選択optionの初期表示を返す.
//		this.getFormatHinNemOption(a027vo01, 1);
//		//商品名2選択optionの初期表示を返す.
//		this.getFormatHinNemOption(a027vo01, 2);
//		//商品名3選択optionの初期表示を返す.
//		this.getFormatHinNemOption(a027vo01, 3);
//		DEL BY CHENXF FOR 電話申込（物件情報入力） END 2009/09/23

		//画面入力値からデータベース登録値へ変換する
		a027vo01 = this.convertDataSet(a027vo01);
		
		//data転換		
		//ＷＥＢ取引種類（表示用）
		a027vo01.setTypeSelectName(this.getTypeSelectName(a027vo01));
		//ＷＥＢ申込形態（表示用）
		a027vo01.setStateSelectName(this.getStateSelectName(a027vo01));
		//ADD BY HUDONG 20120703 FOR TDB引用 START
		//入力方法（表示用）
		a027vo01.setAnkwebmouniuName(this.getAnkwebmouniuName(a027vo01));
		//ADD BY HUDONG 20120703 FOR TDB引用 END
		//本社代表ＴＥＬ（表示用）
		a027vo01.setKeiTelNo(this.getKeiTelNo(a027vo01));
		//郵便番号（表示用）
		a027vo01.setZipNo(this.getZipNo(a027vo01));
		//住所（表示用）
		a027vo01.setKeiJuSho_N(this.getKeiJuSho_N(a027vo01));
		//住所(フリカナ)（表示用）
		a027vo01.setKeiJuSho(this.getKeiJuSho(a027vo01));
		//代表者（フリガナ）（表示用）
		a027vo01.setDaiNam(this.getDaiNam(a027vo01));
		//代表者（漢字）（表示用）	
		a027vo01.setDaiNam_N(this.getDaiNam_N(a027vo01));
		
		//設立年月（表示用）
		a027vo01.setSetSuDateDisp(this.getSetsuYmd(a027vo01));		
		//年商（表示用）
		a027vo01.setNenShoDisp(this.getNenShoDisp(a027vo01));
		//ご担当者部署名
		//ご担当者名
// Mod by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/04 Start
		//物件情報
		List bukkenList= a027vo01.getBukkenList();
		if(bukkenList.size()>0){
			for(int i=0;i<bukkenList.size();i++){
				A027VO03 a027vo03 = (A027VO03)bukkenList.get(i);
				//商品区分
				if (a027vo01.getHinKbn1()!=null && "" != a027vo01.getHinKbn1()) {
					a027vo03.setKbnNam(this.getKbnNamN(a027vo03.getHinKbn(), ukehou));
				}
			
				//数量（表示用）
				a027vo03.setSechiKbnDisp(this.getSu1Disp(a027vo03));
				
				//設置先区分(設置場所)（表示用）
				a027vo03.setSechiKbnDisp(this.getSechiKbnDisp(a027vo03));
			}
		}
		
//		//商品区分１
//		if ("" != a027vo01.getHinKbn1() && null != a027vo01.getHinKbn1()) {
//			a027vo01.setKbnNam1(this.getKbnNamN(a027vo01.getHinKbn1(), ukehou));
//		}
//		//商品区分２
//		if ("" != a027vo01.getHinKbn2() && null != a027vo01.getHinKbn2()) {
//			a027vo01.setKbnNam2(this.getKbnNamN(a027vo01.getHinKbn2(), ukehou));
//		}
//		//商品区分３
//		if ("" != a027vo01.getHinKbn3() && null != a027vo01.getHinKbn3()) {
//			a027vo01.setKbnNam3(this.getKbnNamN(a027vo01.getHinKbn3(), ukehou));
//		}
//		//数量1（表示用）
//		a027vo01.setSu1Disp(this.getSu1Disp(a027vo01));
//		//数量2（表示用）
//		a027vo01.setSu2Disp(this.getSu2Disp(a027vo01));
//		//数量3（表示用）
//		a027vo01.setSu3Disp(this.getSu3Disp(a027vo01));
//		//設置先区分(設置場所)（表示用）
//		a027vo01.setSechiKbnDisp(this.getSechiKbnDisp(a027vo01));
// Mod by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/04 End
		//リース期間（表示用）
		a027vo01.setLeaseKikanDisp(this.getLeaseKikanDisp(a027vo01));
		//リース期間 月額リース料（税抜）（表示用）
		a027vo01.setKetTakDisp(this.getKetTakDisp(a027vo01));
		//リース期間 リース料総額（税抜）（表示用）
		a027vo01.setSoGakDisp(this.getSoGakDisp(a027vo01));
		// リース期間 物件価格合計（税抜）（表示用）
		a027vo01.setKnTakDisp(this.getKnTakDisp(a027vo01));
		//ビジネスローン 支払回数（表示用)
		a027vo01.setLoanKikanDisp(this.getLoanKikanDisp(a027vo01));
		//ビジネスローン 物件価格合計（税込）（表示用）
		a027vo01.setKnTakDisp(this.getKnTakDisp(a027vo01));
						
		logger.debug("going out " + className + ".init");
		
		return a027vo01;
	}
	// ADD BY CHENXF FOR 電話申込対応  START 2009/9/24
	/**
	 * <p>申込コメントのチェック関数</p>
	 * 
	 * @param A026VO01
	 * @return String
	 */
	public String checkInput(A026VO01 a026vo01) {
		logger.debug("going into " + className + ".checkInput");
		
		String flag = "0";
		
		/*申込コメントの空白チェック */
		if (StringUtil.isEmpty(a026vo01.getKnjMouCmt())) {
			return flag;
		}

		/*申込コメントの桁数チェック */
		if (a026vo01.getKnjMouCmt().getBytes().length > SystemConstant.MAX_MOUCMT) {
			addBusinessMessage(MessageConstant.ERR077, new String[]{String.valueOf(SystemConstant.MAX_MOUCMT / 2)},SystemConstant.Error_MOUCMT);
			flag = "1";								
		} 
		
		if ("0".equals(flag)) {					
			/* 全角文字チェック */
			if(!StringCheck.isANKCheck2(a026vo01.getKnjMouCmt())){			
				addBusinessMessage(MessageConstant.ERR090,SystemConstant.Error_MOUCMT);
				flag = "1";	
			}
		}
		
		logger.debug("going out " + className + ".checkInput");
		return flag;
	}
	// ADD BY CHENXF FOR 電話申込対応 END  2009/9/24
	//MOD BY WANGSHUAI 2013/03/14 FOR SECONDのQUEING化 START
	public A027VO01 getDataFromWebService(A027VO01 a027vo01, A026VO01 a026vo01, A029VO01 a029vo01) {
	//MOD BY WANGSHUAI 2013/03/14 FOR SECONDのQUEING化 END
		logger.debug("going into " + className + ".public getDataFromWebService");
		try {
			//Webサービスの実例を作成する
//			ESBAplPService service = new ESBAplPServiceLocator();
//			ESBAplPPortType port = service.getESBAplPService();
			
			//送信データの作成
			AplRegInType aplReqIn = new AplRegInType();
	        this.logger.debug("パラメータ作成開始　＞＞＞＞＞＞　");
	        
			//ストアコード Store_CD
	        aplReqIn.setStoreCD(PcToAcosUtility.pcToAcos(a026vo01.getStoreCode()));
	        this.logger.debug("ストアコード　＞＞　"+aplReqIn.getStoreCD());

			//ストア名称 Store_Name
	        aplReqIn.setStoreName(a026vo01.getStoreName());
	        this.logger.debug("ストア名称　＞＞　"+aplReqIn.getStoreName());
	        
	        aplReqIn.setAutoFaxFlg(a027vo01.getAnkAutoFaxFlg());
	        this.logger.debug("AutoFax有無フラグ　＞＞　"+aplReqIn.getAutoFaxFlg());
        
	        //ADD BY YANGGUANG  2012/09/25 FOR GEA_SECOND改善--START
	        //取引先コードがある場合
	        if(a027vo01.getAcc_cd() != null && !"".equals(a027vo01.getAcc_cd())){
	        	aplReqIn.setParrtNersCD(PcToAcosUtility.pcToAcos(a027vo01.getAcc_cd()));
	        	this.logger.debug("取引先コード　＞＞　"+ a027vo01.getAcc_cd());
	        
	        } else if (a027vo01.getApplicantNo() != null && !"".equals(a027vo01.getApplicantNo())) {
	        	//ITO取引先CD（APPLICANT_NO）がある場合、且つ取引先コードがない場合
	        	aplReqIn.setApplicantNo(PcToAcosUtility.pcToAcos(a027vo01.getApplicantNo()));
		        this.logger.debug("ITO取引先CD　＞＞　"+ a027vo01.getApplicantNo());
	        }
	        //本社CD SUM_CD
	        aplReqIn.setSumCd(PcToAcosUtility.pcToAcos(a027vo01.getSumCd()));
	        this.logger.debug("本社CD　＞＞　"+aplReqIn.getSumCd());

	        /** 社内電話申込のみ */
			// 2017/08/31 add by pactera for smart Second Api start
			//if(!SystemConstant.ANKUKEHOU_WEB.equals(a026vo01.getAnkUkehou())){
		    //    a027vo01.setGaibutantouCd(a029dao.selectWebA029(a027vo01).getGaibutantouCd());
		        //外部申込担当者コード
		    //    aplReqIn.setGaibutantouCd(PcToAcosUtility.pcToAcos(a027vo01.getGaibutantouCd()));
		    //    this.logger.debug("外部申込担当者コード　＞＞　"+aplReqIn.getGaibutantouCd());
			//}
			//ADD BY YANGGUANG  2012/09/25 FOR GEA_SECOND改善--END
            if(!SystemConstant.ANKUKEHOU_WEB.equals(a026vo01.getAnkUkehou()) &&
                    !"P".equals(a026vo01.getAnkUkehou())){
                //社内
                if ("Q".equals(a026vo01.getAnkUkehou())) {
                    a027vo01.setGaibutantouCd(a027vo01.getGaibutantouCd());
                    //外部申込担当者コード
                    aplReqIn.setGaibutantouCd(PcToAcosUtility.pcToAcos(a027vo01.getGaibutantouCd()));
                    this.logger.debug("外部申込担当者コード　＞＞　"+aplReqIn.getGaibutantouCd());
                }else{
                    a027vo01.setGaibutantouCd(a029dao.selectWebA029(a027vo01).getGaibutantouCd());
                    //外部申込担当者コード
                    aplReqIn.setGaibutantouCd(PcToAcosUtility.pcToAcos(a027vo01.getGaibutantouCd()));
                    this.logger.debug("外部申込担当者コード　＞＞　"+aplReqIn.getGaibutantouCd());
                }
            }
			// 2017/08/31 add by pactera for smart Second Api end
			
			if("ZZ".equals(a027vo01.getHiKoKbn())){
				// 法人呼称区分 CorporateDesignation_CLS
				aplReqIn.setCorporateDesignationCLS(PcToAcosUtility.pcToAcos(" "));
				// 法人呼称前後区分 CorporateDesignationBA_CLS
				aplReqIn.setCorporateDesignationBACLS(PcToAcosUtility.pcToAcos(" "));
			}else{
				// 法人呼称区分 CorporateDesignation_CLS
				aplReqIn.setCorporateDesignationCLS(PcToAcosUtility.pcToAcos(a027vo01.getHiKoKbn()));
				// 法人呼称前後区分 CorporateDesignationBA_CLS
				aplReqIn.setCorporateDesignationBACLS(PcToAcosUtility.pcToAcos(a027vo01.getHoKoZgKbn()));				
			}
			this.logger.debug("法人呼称区分　＞＞　"+aplReqIn.getCorporateDesignationCLS());
			this.logger.debug("法人呼称前後区分　＞＞　"+aplReqIn.getCorporateDesignationBACLS());
	        
	        //契約者名（カナ） ApplicantKana_NM
			aplReqIn.setApplicantKanaNM(PcToAcosUtility.pcToAcos(a027vo01.getKeiNam()));
			this.logger.debug("契約者名（カナ）　＞＞　"+aplReqIn.getApplicantKanaNM());
	        
	        //契約者名（漢字）	 ApplicantKanji_NM  
			aplReqIn.setApplicantKanjiNM(a027vo01.getKeiNam_N());
			this.logger.debug("契約者名（漢字）　＞＞　"+aplReqIn.getApplicantKanjiNM());
	        
	        //担当部署名 WorkDeptKanji_NM
			aplReqIn.setWorkDeptKanjiNM(a027vo01.getStrTanCd());
			this.logger.debug("担当部署名　＞＞　"+aplReqIn.getWorkDeptKanjiNM());
			
	        //担当者名 WorkContactKanji_NM
			aplReqIn.setWorkContactKanjiNM(a027vo01.getSteTanNm());
			this.logger.debug("担当者名　＞＞　"+aplReqIn.getWorkContactKanjiNM());
			
	        //郵便番号 Postal_CD
			aplReqIn.setPostalCD(PcToAcosUtility.pcToAcos(a027vo01.getZipNo().replaceAll("-", "")));
			this.logger.debug("郵便番号　＞＞　"+aplReqIn.getPostalCD());
			
	        //市区コード Municipality_CD
			aplReqIn.setMunicipalityCD(PcToAcosUtility.pcToAcos(a027vo01.getShikucd()));
			this.logger.debug("市区コード　＞＞　"+aplReqIn.getMunicipalityCD());
			
			//契約者住所 AddressKanjiDetail_NM
			// MOD BY HUDONG 20100825 FOR ITO対応（ITO送信住所以下名変更）START
			// MOD BY HUDONG 20120713 FOR TDB引用 START
			if ("2".equals(a027vo01.getAnkwebmouniu())) {
				aplReqIn.setAddressKanjiDetailNM(a027vo01.getSyoZaiTiiSitaNa());
			} else {
				// 住所漢字以下名３は入力せず場合、以下名２のみ送信
				if (StringUtil.isBlank(a027vo01.getKeiJuSho_N3())) {
					aplReqIn.setAddressKanjiDetailNM(a027vo01.getKeiJuSho_N2());
				// 住所漢字以下名３は入力済みの場合、以下名２＋"　"+以下名３で送信			
				} else {
					aplReqIn.setAddressKanjiDetailNM(a027vo01.getKeiJuSho_N2() + "　"
							+ a027vo01.getKeiJuSho_N3());				
				}
			}
			
			//住所以下名30桁制限
			aplReqIn.setAddressKanjiDetailNM(KanjiTrim(aplReqIn.getAddressKanjiDetailNM()));
			
			// MOD BY HUDONG 20120713 FOR TDB引用 END
			// MOD BY HUDONG 20100825 FOR ITO対応（ITO送信住所以下名変更）END
			this.logger.debug("契約者住所　＞＞　"+aplReqIn.getAddressKanjiDetailNM());
			
			//契約者住所（ｶﾅ）	AddressKanaDetail_NM
			// MOD BY HUDONG 20100825 FOR ITO対応（ITO送信住所以下名変更）START
			
			// 住所ｶﾅ以下名３は入力せず場合、以下名２のみ送信
			if (StringUtil.isBlank(a027vo01.getKeiJuSho3())) {
				aplReqIn.setAddressKanaDetailNM(PcToAcosUtility.pcToAcos(a027vo01
						.getKeiJuSho2()));
			// 住所ｶﾅ以下名３は入力済みの場合、以下名２＋" "+以下名３で送信
			} else {
				aplReqIn.setAddressKanaDetailNM(PcToAcosUtility.pcToAcos(a027vo01
						.getKeiJuSho2()
						+ " " + a027vo01.getKeiJuSho3()));				
			}
			
			//フリガナ25桁制限
			aplReqIn.setAddressKanaDetailNM(KanaTrim(aplReqIn.getAddressKanaDetailNM()));
			
			// MOD BY HUDONG 20100825 FOR ITO対応（ITO送信住所以下名変更）END
			this.logger.debug("契約者住所（ｶﾅ）　＞＞　"+aplReqIn.getAddressKanaDetailNM());
			
			//代表者名（カナ）	RepKana_NM
			aplReqIn.setRepKanaNM(PcToAcosUtility.pcToAcos(a027vo01.getDaiNam()));
			this.logger.debug("代表者名（カナ）　＞＞　"+aplReqIn.getRepKanaNM());
			
			//代表者名（漢字）	Rep_NM
			aplReqIn.setRepNM(a027vo01.getDaiNam_N());
			this.logger.debug("代表者名（漢字）　＞＞　"+aplReqIn.getRepNM());
			
			//契約者電話番号	Phone_NO
			//MOD BY HUDONG 20120703 FOR TDB引用 START
			if ("2".equals(a027vo01.getAnkwebmouniu())) {
				if ("".equals(this.getDbHonTelNo(a027vo01))) {
					aplReqIn.setPhoneNO(PcToAcosUtility.pcToAcos(a027vo01.getAnkKeiTelNoForTDB()));
				} else {
					aplReqIn.setPhoneNO(PcToAcosUtility.pcToAcos(this.getDbHonTelNo(a027vo01)));
				}
			} else {
				aplReqIn.setPhoneNO(PcToAcosUtility.pcToAcos(this.getDbHonTelNo(a027vo01)));
			}
			//MOD BY HUDONG 20120703 FOR TDB引用 END
			this.logger.debug("契約者電話番号　＞＞　"+aplReqIn.getPhoneNO());
			
			//本社代表電話番号	WorkRepPhone_NO
			aplReqIn.setWorkRepPhoneNO(PcToAcosUtility.pcToAcos(""));
			this.logger.debug("本社代表電話番号　＞＞　"+aplReqIn.getWorkRepPhoneNO());
	        
			//設立年月 Est_YM			
			if (StringUtil.isEmpty(a027vo01.getSetSuDate())) {
				// MOD BY HUDONG FOR WEBサービス修正（WS申込情報送信バグ対応）2010/11/11 START
				aplReqIn.setEstYM("Null");
				// MOD BY HUDONG FOR WEBサービス修正（WS申込情報送信バグ対応）2010/11/11 END
			} else {
				// MOD BY HUDONG FOR WEBサービス修正（WS申込情報送信バグ対応）2010/11/11 START
				aplReqIn.setEstYM(PcToAcosUtility.pcToAcos(DateUtil.chgWarekiToSeireki2(a027vo01.getSetSuDate())).substring(0, 6));
				// MOD BY HUDONG FOR WEBサービス修正（WS申込情報送信バグ対応）2010/11/11 END
			}
			this.logger.debug("設立年月　＞＞　"+aplReqIn.getEstYM());
			
			//資本金	Capital
			aplReqIn.setCapital(StringUtil.StringToLong(a027vo01.getShiHonKin()));
			this.logger.debug("資本金　＞＞　"+aplReqIn.getCapital());
			
			//年商	AnnualSales
			aplReqIn.setAnnualSales(StringUtil.StringToLong(a027vo01.getNenSho()));
			this.logger.debug("年商　＞＞　"+aplReqIn.getAnnualSales());
			
			//ＷＥＢ取引種類	StyleNO
			aplReqIn.setStyleNO(PcToAcosUtility.pcToAcos(a027vo01.getTypeSelect()));
			this.logger.debug("ＷＥＢ取引種類　＞＞　"+aplReqIn.getStyleNO());
			
			//ＷＥＢ申込形態	StyleType
			aplReqIn.setStyleType(PcToAcosUtility.pcToAcos(a027vo01.getStateSelect()));
			this.logger.debug("ＷＥＢ申込形態　＞＞　"+aplReqIn.getStyleType());
		
            // 2017/08/31 add by pactera for smart Second Api start
            //商談状態を追加する
            aplReqIn.setNegoState(a027vo01.getNegoState());//商談状態
			this.logger.debug("商談状態　＞＞　"+aplReqIn.getNegoState());
            aplReqIn.setSecondNegoState(a027vo01.getSecondNegoState());//S商談状態
			this.logger.debug("S商談状態　＞＞　"+aplReqIn.getSecondNegoState());
            // 2017/08/31 add by pactera for smart Second Api end
			
// Del By sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/01 Start	
//			//品番
//			String hinBan1 = "";
//			String hinBan2 = "";
//			String hinBan3 = "";
//			
//			//商品名
//			String hinNam1 = "";
//			String hinNam2 = "";
//			String hinNam3 = "";
//			
//			//型式
//			String kata1 = "";
//			String kata2 = "";
//			String kata3 = "";
//			
//			//数量
//			String su1 = "";
//			String su2 = "";
//			String su3 = "";
//			
//			//MOD BY LIYUN 2012/09/18 GEA_SECOND改善 START
//			if(!a027vo01.getHinNam1().equals("")){
//				//品番1
//				hinBan1 = a027vo01.getHinBan1();
//				//商品名1
//				hinNam1 = StringUtility.getSubstring(a027vo01.getHinNam1(), SystemConstant.MAX_HINNAM);
//				//型式1
//				kata1 = PcToAcosUtility.pcToAcosHan(a027vo01.getKata1());
//				//数量1
//				su1 = a027vo01.getSu1();
//			} else {
//				if(!a027vo01.getHinNam2().equals("")){
//					a027vo01.setHinBan1(a027vo01.getHinBan2());												// 品番2→品番1
//					a027vo01.setHinNam1(a027vo01.getHinNam2());												// 商品名2→商品名1
//					a027vo01.setKata1(a027vo01.getKata2());													// 型式2→型式1
//					a027vo01.setSu1(a027vo01.getSu2());														// 数量2→数量1
//					
//					hinBan1 = a027vo01.getHinBan1();														// 品番1
//					hinNam1 = StringUtility.getSubstring(a027vo01.getHinNam1(), SystemConstant.MAX_HINNAM);	// 商品名1
//					kata1 = PcToAcosUtility.pcToAcosHan(a027vo01.getKata1());								// 型式1
//					su1 = a027vo01.getSu1();																// 数量1
//					a027vo01.setHinBan2("");
//					a027vo01.setHinNam2("");
//					a027vo01.setKata2("");
//					a027vo01.setSu2("");
//				} else if (!a027vo01.getHinNam3().equals("")) {
//					a027vo01.setHinBan1(a027vo01.getHinBan3());												// 品番3→品番1
//					a027vo01.setHinNam1(a027vo01.getHinNam3());												// 商品名3→商品名1
//					a027vo01.setKata1(a027vo01.getKata3());													// 型式3→型式1
//					a027vo01.setSu1(a027vo01.getSu3());														// 数量3→数量1
//					
//					hinBan1 = a027vo01.getHinBan1();														// 品番1
//					hinNam1 = StringUtility.getSubstring(a027vo01.getHinNam1(), SystemConstant.MAX_HINNAM);	// 商品名1
//					kata1 = PcToAcosUtility.pcToAcosHan(a027vo01.getKata1());								// 型式1
//					su1 = a027vo01.getSu1();																// 数量1
//					a027vo01.setHinBan3("");
//					a027vo01.setHinNam3("");
//					a027vo01.setKata3("");
//					a027vo01.setSu3("");
//				} else {
//					hinBan1 = "";																			// 品番1
//					hinNam1 = "";																			// 商品名1
//					kata1 = "";																				// 型式1
//					su1 = "0";																				// 数量1
//				}
//			}
//			
//			if(!a027vo01.getHinNam2().equals("")){
//				hinBan2 = a027vo01.getHinBan2();															// 品番2
//				hinNam2 = StringUtility.getSubstring(a027vo01.getHinNam2(), SystemConstant.MAX_HINNAM);		// 商品名2
//				kata2 = PcToAcosUtility.pcToAcosHan(a027vo01.getKata2());									// 型式2
//				su2 = a027vo01.getSu2();																	// 数量2
//			}else{
//				if(!a027vo01.getHinNam3().equals("")){
//					a027vo01.setHinBan2(a027vo01.getHinBan3());												// 品番3→品番2
//					a027vo01.setHinNam2(a027vo01.getHinNam3());												// 商品名3→商品名2
//					a027vo01.setKata2(a027vo01.getKata3());													// 型式3→型式2
//					a027vo01.setSu2(a027vo01.getSu3());														// 数量3→数量2
//					
//					hinBan2 = a027vo01.getHinBan2();														// 品番2
//					hinNam2 = StringUtility.getSubstring(a027vo01.getHinNam2(), SystemConstant.MAX_HINNAM);	// 商品名2
//					kata2 = PcToAcosUtility.pcToAcosHan(a027vo01.getKata2());								// 型式2
//					su2 = a027vo01.getSu2();																// 数量2
//					a027vo01.setHinBan3("");
//					a027vo01.setHinNam3("");
//					a027vo01.setKata3("");
//					a027vo01.setSu3("");
//				}else{
//					hinBan2 = "";																			// 品番2
//					hinNam2 = "";																			// 商品名2
//					kata2 = "";																				// 型式2
//					su2 = "0";																				// 数量2
//				}
//			}
//			//MOD BY LIYUN 2012/09/18 GEA_SECOND改善 END
//			
//			if(!a027vo01.getHinNam3().equals("")){
//				hinBan3 = a027vo01.getHinBan3();															// 品番3
//				hinNam3 = StringUtility.getSubstring(a027vo01.getHinNam3(), SystemConstant.MAX_HINNAM);		// 商品名3
//				kata3 = PcToAcosUtility.pcToAcosHan(a027vo01.getKata3());									// 型式3
//				su3 = a027vo01.getSu3();																	// 数量3
//			}else{
//				hinBan3 = "";																				// 品番3
//				hinNam3 = "";																				// 商品名3
//				kata3 = "";																					// 型式3
//				su3 = "0";																					// 数量3
//			}
// Del By sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/01 End	
			
// Mod By sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/01 Start			
			//(1-999)物件
			List bukkenList= a027vo01.getBukkenList();
			
			//ItoBuKenInfoType[] arrBuKenInfoType = new ItoBuKenInfoType[bukkenList.size()];
	        List<ItoBuKenInfoType> arrBuKenInfoTypeList=new ArrayList<ItoBuKenInfoType>();
			if(bukkenList.size()>0){
				for(int i=0;i<bukkenList.size();i++){
					A027VO03 a027vo03 = (A027VO03)bukkenList.get(i);
					//物件情報
					ItoBuKenInfoType bukken = new ItoBuKenInfoType();
					//品番	ITOMODEL_CD			
					bukken.setITOMODELCD(PcToAcosUtility.pcToAcos(a027vo03.getHinCd()));
					//商品名	Property_NM
					if(a027vo03.getFreeInput()!=null && a027vo03.getFreeInput().length()>0){
						bukken.setPropertyNM(a027vo03.getFreeInput());
					} else {
						bukken.setPropertyNM(a027vo03.getHinNm());
					}
					//型式	PROPERTYMODEL
					bukken.setPROPERTYMODEL(PcToAcosUtility.pcToAcos(a027vo03.getKata()));
					//数量	Property_NUM
					bukken.setPropertyNUM(StringUtil.StringToLong(PcToAcosUtility.pcToAcos(a027vo03.getHinNum())));
					//メーカー	MAKER_NM
					bukken.setMAKERNM(a027vo03.getMakerNm());
					//製造番号	MANUFACTURING_NO
					bukken.setMANUFACTURINGNO(a027vo03.getManufacturingNo());
					
		        	//設置先区分　INSTALATIONPLACE_CLS
		        	bukken.setINSTALATIONPLACECLS(a027vo03.getSechiKbn());
		        	
		        	//設置場所区分 他（下記項目に入力ください）
					if (SystemConstant.STRMSG_SECHIJUSHO_DIFF.equals(a027vo03.getSechiKbn())) {
						//設置先郵便番号	InstalationPostal_CD
						bukken.setINSTALATIONPOSTALCD(PcToAcosUtility.pcToAcos(a027vo03.getSechizipNo1()+a027vo03.getSechizipNo2()));
						
						//設置先市区コード	InstalationMunicipality_CD
						bukken.setINSTALATIONMUNICIPALITYCD(PcToAcosUtility.pcToAcos(a027vo03.getSechishikucd()));
						
						//設置先住所	InstalationLocationDetail_NM
						// 設置先住所漢字以下名３は入力せず場合、以下名２のみ送信
						bukken.setINSTALATIONLOCATIONDETAILNM(a027vo03.getSechiJuShoDetail());
						
					// 設置場所区分 お客様住所と同じ	
					} else {
			        	//設置先郵便番号　INSTALATIONPOSTAL_CD
			        	bukken.setINSTALATIONPOSTALCD("");
			        	//設置先市区コード　INSTALATIONMUNICIPALITY_CD
			        	bukken.setINSTALATIONMUNICIPALITYCD("");
			        	//設置先所在地以下名　INSTALATIONLOCATIONDETAIL_NM
			        	bukken.setINSTALATIONLOCATIONDETAILNM("");
					}
					
				//	arrBuKenInfoType[i] = bukken;
					arrBuKenInfoTypeList.add(bukken);
					int j = i+1;
//					this.logger.debug("品番"+j+"　＞＞　"+arrBuKenInfoType[i].getITOMODELCD());
//					this.logger.debug("商品名"+j+"　＞＞　"+arrBuKenInfoType[i].getPropertyNM());
//					this.logger.debug("型式"+j+"　＞＞　"+arrBuKenInfoType[i].getPROPERTYMODEL());
//					this.logger.debug("数量"+j+"　＞＞　"+arrBuKenInfoType[i].getPropertyNUM());
//					this.logger.debug("メーカー"+j+"　＞＞　"+arrBuKenInfoType[i].getMAKERNM());
//					this.logger.debug("製造番号"+j+"　＞＞　"+arrBuKenInfoType[i].getMANUFACTURINGNO());
//					this.logger.debug("設置先区分"+j+"　＞＞　"+arrBuKenInfoType[i].getINSTALATIONPLACECLS());					
//					this.logger.debug("設置先郵便番号"+j+"　＞＞　"+arrBuKenInfoType[i].getINSTALATIONPOSTALCD());
//					this.logger.debug("設置先市区コード"+j+"　＞＞　"+arrBuKenInfoType[i].getINSTALATIONMUNICIPALITYCD());
//					this.logger.debug("設置先住所"+j+"　＞＞　"+arrBuKenInfoType[i].getINSTALATIONLOCATIONDETAILNM());
					
					this.logger.debug("品番"+j+"　＞＞　"+bukken.getITOMODELCD());
					this.logger.debug("商品名"+j+"　＞＞　"+bukken.getPropertyNM());
					this.logger.debug("型式"+j+"　＞＞　"+bukken.getPROPERTYMODEL());
					this.logger.debug("数量"+j+"　＞＞　"+bukken.getPropertyNUM());
					this.logger.debug("メーカー"+j+"　＞＞　"+bukken.getMAKERNM());
					this.logger.debug("製造番号"+j+"　＞＞　"+bukken.getMANUFACTURINGNO());
					this.logger.debug("設置先区分"+j+"　＞＞　"+bukken.getINSTALATIONPLACECLS());					
					this.logger.debug("設置先郵便番号"+j+"　＞＞　"+bukken.getINSTALATIONPOSTALCD());
					this.logger.debug("設置先市区コード"+j+"　＞＞　"+bukken.getINSTALATIONMUNICIPALITYCD());
					this.logger.debug("設置先住所"+j+"　＞＞　"+bukken.getINSTALATIONLOCATIONDETAILNM());
				}
			}		
			//物件情報
			//aplReqIn.setItoBuKenInfo(arrBuKenInfoType);
			aplReqIn.getItoBuKenInfo().addAll(arrBuKenInfoTypeList);
			
// Mod By sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/01 End				
			//期間	collectTimes
			aplReqIn.setCollectTimes(StringUtil.StringToLong(a027vo01.getKiKan()));
			this.logger.debug("期間　＞＞　"+aplReqIn.getCollectTimes());
						
			//月額	Month_AMTLease_AMT
			aplReqIn.setMonthAMTLeaseAMT(StringUtil.StringToLong(a027vo01.getKetTak()));
			this.logger.debug("月額　＞＞　"+aplReqIn.getMonthAMTLeaseAMT());
			
			//物件価額	PROPERTYPRICE
			aplReqIn.setPROPERTYPRICE(StringUtil.StringToLong(a027vo01.getKnTak()));
			this.logger.debug("物件価額　＞＞　"+aplReqIn.getPROPERTYPRICE());
// Add By sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/18 Start				
			//画面入力値からデータベース登録値へ変換する
			a027vo01 = this.convertDataSet(a027vo01);
// Add By sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/18 End			
			//総額	CNT_AMT
			aplReqIn.setCNTAMT(StringUtil.StringToLong(a027vo01.getSoGak()));
			this.logger.debug("総額　＞＞　"+aplReqIn.getCNTAMT());
			
			//ADD BY SUNJIAYANG 2014/06/13 FOR GEA3_SECOND No.27:申込コメント・納品予定日を追加します START
			//納品予定日	Deliveryschedule_dt
			aplReqIn.setDeliveryscheduleDt(a027vo01.getNouDt().replaceAll("/", ""));
			this.logger.debug("納品予定日　＞＞　"+aplReqIn.getDeliveryscheduleDt());
			
			//コメント	Secondcomment			
			aplReqIn.setSecondcomment(a027vo01.getBusCmt());
			this.logger.debug("コメント　＞＞　"+aplReqIn.getSecondcomment());
			//ADD BY SUNJIAYANG 2014/06/13 FOR GEA3_SECOND No.27:申込コメント・納品予定日を追加します END
			
// Del By sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/04 Start					
//			
//			//設置先区分	InstalationPlace_CLS
//			aplReqIn.setInstalationPlace_CLS(PcToAcosUtility.pcToAcos(a027vo01.getSechiKbn()));
//			this.logger.debug("設置先区分　＞＞　"+aplReqIn.getInstalationPlace_CLS());
//		
//			// 設置場所区分 他（下記項目に入力ください）
//			if (SystemConstant.STRMSG_SECHIJUSHO_DIFF.equals(a027vo01.getSechiKbn())) {
//				//設置先郵便番号	InstalationPostal_CD
//				aplReqIn.setInstalationPostal_CD(PcToAcosUtility.pcToAcos(a027vo01.getSechizipNo1()+a027vo01.getSechizipNo2()));
//				
//				//設置先市区コード	InstalationMunicipality_CD
//				aplReqIn.setInstalationMunicipality_CD(PcToAcosUtility.pcToAcos(a027vo01.getSechishikucd()));
//				
//				//設置先住所	InstalationLocationDetail_NM
//				// MOD BY HUDONG 20100825 FOR ITO対応（ITO送信住所以下名変更）START
//				// 設置先住所漢字以下名３は入力せず場合、以下名２のみ送信
//				if (StringUtil.isBlank(a027vo01.getSechiJuSho_N3())) {
//					aplReqIn.setInstalationLocationDetail_NM(a027vo01.getSechiJuSho_N2());
//				// 設置先住所漢字以下名３は入力済みの場合、以下名２+"　"+以下名３で送信
//				} else {
//					aplReqIn.setInstalationLocationDetail_NM(a027vo01.getSechiJuSho_N2() + "　"
//							+ a027vo01.getSechiJuSho_N3());					
//				}
//				
//				//設置先住所（ｶﾅ）	InstalationLocationDetailKana_NM
//				// 設置先住所ｶﾅ以下名３は入力せず場合、以下名２のみ送信
//				if (StringUtil.isBlank(a027vo01.getSechiJuSho3())) {
//					aplReqIn.setInstalationLocationDetailKana_NM(PcToAcosUtility.pcToAcos(a027vo01
//							.getSechiJuSho2()));
//				// 設置先住所ｶﾅ以下名３は入力済みの場合、以下名２+" "+以下名￥３で送信
//				} else {
//					aplReqIn.setInstalationLocationDetailKana_NM(PcToAcosUtility.pcToAcos(a027vo01
//							.getSechiJuSho2()
//							+ " " + a027vo01.getSechiJuSho3()));					
//				}
//				// MOD BY HUDONG 20100825 FOR ITO対応（ITO送信住所以下名変更）END
//				
//			// 設置場所区分 お客様住所と同じ	
//			} else {
//				//設置先郵便番号	InstalationPostal_CD
//				aplReqIn.setInstalationPostal_CD("");
//				
//				//設置先市区コード	InstalationMunicipality_CD
//				aplReqIn.setInstalationMunicipality_CD("");
//				
//				//設置先住所	InstalationLocationDetail_NM
//				aplReqIn.setInstalationLocationDetail_NM("");
//				
//				//設置先住所（ｶﾅ）	InstalationLocationDetailKana_NM
//				aplReqIn.setInstalationLocationDetailKana_NM("");
//				
//			}
// Del By sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/04 End				
			// 2017/08/31 add by pactera for smart Second Api start			
			//ストア担当者コード	GEContact_CD
			//if (SystemConstant.ANKUKEHOU_WEB.equals(a026vo01.getAnkUkehou())) {
			if (SystemConstant.ANKUKEHOU_WEB.equals(a026vo01.getAnkUkehou()) ||
				"P".equals(a026vo01.getAnkUkehou())) {
			// 2017/08/31 add by pactera for smart Second Api end
			//ストア担当者コード	GEContact_CD				
				aplReqIn.setGEContactCD(PcToAcosUtility.pcToAcos(a026vo01.getUserId()));
				
				// MOD BY HUDONG 20120411 FOR S0120006 START
				//// 代表者の場合、担当者名にNULLをセット
				//if (a026vo01.getUserId().length() >= 3 && "000".equals(a026vo01.getUserId().substring(a026vo01.getUserId().length()-3))) {					
				//	aplReqIn.setGEContact_NM("");
				//} else {
				//	aplReqIn.setGEContact_NM(a026vo01.getUserName());
				//}
				
				//ストア担当者名に、画面の取扱店担当者をセットする
				aplReqIn.setGEContactNM(a026vo01.getStoreUserName());
				// MOD BY HUDONG 20120411 FOR S0120006 END
				
				//申込コメント	APLComment
				aplReqIn.setAPLComment("");				
			} else {
				//ストア担当者コード	GEContact_CD				
				aplReqIn.setGEContactCD("");
				
				//ストア担当者名	GEContact_NM
				aplReqIn.setGEContactNM(a026vo01.getStoreUserName());
				
				//申込コメント	APLComment
				aplReqIn.setAPLComment(a026vo01.getKnjMouCmt());
				
			}
			this.logger.debug("ストア担当者コード　＞＞　"+aplReqIn.getGEContactCD());
			this.logger.debug("ストア担当者名　＞＞　"+aplReqIn.getGEContactNM());
			this.logger.debug("申込コメント　＞＞　"+aplReqIn.getAPLComment());
			
			
			//受付方法	RCPTMean
			aplReqIn.setRCPTMean(PcToAcosUtility.pcToAcos(a026vo01.getAnkUkehou()));
			this.logger.debug("受付方法　＞＞　"+aplReqIn.getRCPTMean());
			
			String strUKEYMDHM ="";
			if (!StringUtil.isEmpty(a026vo01.getUkeMonth().trim())
					&& !StringUtil.isEmpty(a026vo01.getUkeDay().trim())
					&& !StringUtil.isEmpty(a026vo01.getUkeHour().trim())
					&& !StringUtil.isEmpty(a026vo01.getUkeMinute().trim())) {
				strUKEYMDHM = a026vo01.getUkeYear().trim()
						+ StringUtil.zeroPadding(a026vo01.getUkeMonth().trim(), 2)
						+ StringUtil.zeroPadding(a026vo01.getUkeDay().trim(), 2)
						+ StringUtil.zeroPadding(a026vo01.getUkeHour().trim(), 2)
						+ StringUtil.zeroPadding(a026vo01.getUkeMinute().trim(), 2);
			}
			
			//申込媒体受付日時	FAXAPLRCPT_DTTM
			// MOD BY HUDONG FOR WEBサービス修正（WS申込情報送信バグ対応）2010/11/11 START
			aplReqIn.setFAXAPLRCPTDTTM(strUKEYMDHM);
			this.logger.debug("申込媒体受付日時　＞＞　"+aplReqIn.getFAXAPLRCPTDTTM());
			//MOD BY HUDONG FOR WEBサービス修正（WS申込情報送信バグ対応）2010/11/11 END
			//ADD BY HUDONG 20120703 FOR TDB引用 START
	        //帝国企業コード tdbcd
			aplReqIn.setTDBCD(PcToAcosUtility.pcToAcos(a027vo01.getTdbcd()));
			this.logger.debug("帝国企業コード　＞＞　"+aplReqIn.getTDBCD());
			// ADD BY ShanYi FOR AMLプロセス 20161223 start
			aplReqIn.setCORPORATENUMBER(a027vo01.getCorporateNumber());
			this.logger.debug("法人番号　＞＞　"+aplReqIn.getCORPORATENUMBER());
			aplReqIn.setDUNSNUMBER(a027vo01.getDunsNo());
			this.logger.debug("ダンズナンバー　＞＞　"+aplReqIn.getDUNSNUMBER());
			// ADD BY ShanYi FOR AMLプロセス 20161223 end
			//ADD BY WANGSHUAI 2013/03/14 FOR SECONDのQUEING化 START
			//調査依頼管理№
			aplReqIn.setIraiNo("");
			this.logger.debug("調査依頼管理№　＞＞　"+aplReqIn.getIraiNo());
			//店課コード
			aplReqIn.setTenkacd("");
			this.logger.debug("店課コード　＞＞　"+aplReqIn.getTenkacd());
			//担当者名（カナ
			aplReqIn.setVendtantonmkn("");
			this.logger.debug("担当者名（カナ　＞＞　"+aplReqIn.getVendtantonmkn());
			//計算指定区分
			aplReqIn.setCalcKbn("");
			this.logger.debug("計算指定区分　＞＞　"+aplReqIn.getCalcKbn());
			//備考欄
			aplReqIn.setInfovendor("");
			this.logger.debug("備考欄　＞＞　"+aplReqIn.getInfovendor());
			//申込元区分
			aplReqIn.setMOUKBN(SystemConstant.MOUKBN_02);
			this.logger.debug("申込元区分　＞＞　"+aplReqIn.getMOUKBN());
			//シーケンスNo
			aplReqIn.setNUMSEQ(String.valueOf(a029vo01.getNumSeq()));
			this.logger.debug("シーケンスNo　＞＞　"+aplReqIn.getNUMSEQ());
			//解約レベルアップサイン
			aplReqIn.setCancelContSn("");
			this.logger.debug("解約レベルアップサイン　＞＞　"+aplReqIn.getCancelContSn());
			//解約区分
			aplReqIn.setCancelContKbn("");
			this.logger.debug("解約区分　＞＞　"+aplReqIn.getCancelContKbn());
			//解約予定日
			aplReqIn.setCancelContDt("");
			this.logger.debug("解約予定日　＞＞　"+aplReqIn.getCancelContDt());
			//解約情報１
			aplReqIn.setCancelInfo1("");
			this.logger.debug("解約情報１　＞＞　"+aplReqIn.getCancelInfo1());
			//解約情報２
			aplReqIn.setCancelInfo2("");
			this.logger.debug("解約情報２　＞＞　"+aplReqIn.getCancelInfo2());
			//解約情報３
			aplReqIn.setCancelInfo3("");
			this.logger.debug("解約情報３　＞＞　"+aplReqIn.getCancelInfo3());
			//解約情報４
			aplReqIn.setCancelInfo4("");
			this.logger.debug("解約情報４　＞＞　"+aplReqIn.getCancelInfo4());
			//解約情報５
			aplReqIn.setCancelInfo5("");
			this.logger.debug("解約情報５　＞＞　"+aplReqIn.getCancelInfo5());
			//解約情報６
			aplReqIn.setCancelInfo6("");
			this.logger.debug("解約情報６　＞＞　"+aplReqIn.getCancelInfo6());
			//解約情報７
			aplReqIn.setCancelInfo7("");
			this.logger.debug("解約情報７　＞＞　"+aplReqIn.getCancelInfo7());
			//ADD BY WANGSHUAI 2013/03/14 FOR SECONDのQUEING化 END
	        //ADD BY HUDONG 20120703 FOR TDB引用 END
			this.logger.debug("パラメータ作成終了　＞＞＞＞＞＞　");
			
			
			this.logger.debug("Webサービス処理開始＞＞＞＞＞＞＞　");
			
			// ESB接続情報をセットする。
	        /*Stub stub = (Stub)service.getESBAplPService();
	        // ユーザ
	        stub.setUsername(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ESB_WEBSERVICE_USER));
	        // パスワード
	        stub.setPassword(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ESB_WEBSERVICE_PWD));
	        port = (ESBAplPPortType)stub;
			
			//処理
			AplRegOutType result = port.aplReg(aplReqIn);*/
			boolean flag = webserviceManager.aplReg(aplReqIn);//TODO
			AplRegOutType result=null;
			if (flag) {
				result=(AplRegOutType) webserviceManager.getResult();
			}
			this.logger.debug("Webサービス処理終了＞＞＞＞＞＞＞　");
			
			this.logger.debug("受信結果の処理開始＞＞＞＞＞＞＞　");
			this.logger.debug("result >＞　"+result);
			// 実行結果はヌル以外
			if (result != null) {
				this.logger.debug("ステータス　＞＞　"+result.getStatus());
				// 正常に処理しました
				if ("0".equals(result.getStatus())) {
					//DEL BY WANGSHUAI 2013/03/08 FOR Webserice戻り値がない START
//					//ＷＥＢ申込番号	WEBRCPT_NO
//					a027vo01.setWebMouNo(nvlTrimBlank(result.getWEBRCPT_NO()));
//					this.logger.debug("ＷＥＢ申込番号　＞＞　"+a027vo01.getWebMouNo());
//					
					//MOD BY WANGSHUAI 2013/03/08 FOR システムの時間を START
					SimpleDateFormat df = new SimpleDateFormat("yyyyMMdd HHmmss");	    
					//ＷＥＢ申込日付	System time YMD
					a027vo01.setWebMouYmd(String.valueOf(df.format(new Date())).substring(0, 8));
					this.logger.debug("ＷＥＢ申込日付　＞＞　"+a027vo01.getWebMouYmd());
					
					//ＷＥＢ申込時刻	System time HMS
					a027vo01.setWebMouHms(String.valueOf(df.format(new Date())).substring(9, 15));
					this.logger.debug("ＷＥＢ申込時刻　＞＞　"+a027vo01.getWebMouHms());
					//MOD BY WANGSHUAI 2013/03/08 FOR システムの時間を START
//					
//					//会社名	GE_NM
//					a027vo01.setKaishaNamN(nvlTrimBlank(result.getGE_NM()));
//					this.logger.debug("会社名　＞＞　"+a027vo01.getKaishaNamN());
//					
//					//営業部名（漢字）	CNTBusinessDPT_NM
//					a027vo01.setEigyobNamN(nvlTrimBlank(result.getCNTBusinessDPT_NM()));
//					this.logger.debug("営業部名（漢字）　＞＞　"+a027vo01.getEigyobNamN());
//					
//					//営業部電話番号	CNTBusinessDPTPhone_NO
//					a027vo01.setEigyobTel(nvlTrimBlank(result.getCNTBusinessDPTPhone_NO()));
//					this.logger.debug("営業部電話番号　＞＞　"+a027vo01.getEigyobTel());
//					
//					//営業部ＦＡＸ番号	CNTBusinessDPTFAX_NO
//					a027vo01.setEigyobFax(nvlTrimBlank(result.getCNTBusinessDPTFAX_NO()));
//					this.logger.debug("営業部ＦＡＸ番号　＞＞　"+a027vo01.getEigyobFax());
//					
//					//ＦＡＸ連絡区分	StroeFAX_Type
//					a027vo01.setFaxRenKbn(nvlTrimBlank(result.getStroeFAX_Type()));
//					this.logger.debug("ＦＡＸ連絡区分　＞＞　"+a027vo01.getFaxRenKbn());
//					
//					//ＳＥＣＯＮＤ利用区分	UseSECOND_Type
//									
//					//営業担当者名	Contact_NM
//					a027vo01.setEigyoTanNamN(nvlTrimBlank(result.getContact_NM()));
//					this.logger.debug("営業担当者名　＞＞　"+a027vo01.getEigyoTanNamN());
//					
//					//営業担当者メールアドレス	Contact_PCMail
//					a027vo01.setEigyoTanMailA(nvlTrimBlank(result.getContact_PCMail()));
//					this.logger.debug("営業担当者メールアドレス　＞＞　"+a027vo01.getEigyoTanMailA());
//					DEL BY WANGSHUAI 2013/03/08 FOR Webserice戻り値がない END
					
				// 受信処理に異常は発生した	
				} else {
					a027vo01.setErrFlag("1");
				}
			} else {
				a027vo01.setErrFlag("1");
			}

			this.logger.debug("受信結果の処理終了＞＞＞＞＞＞＞　");
			
		} catch (Exception e) {
			a027vo01.setErrFlag("1");
			e.printStackTrace();
			logger.debug("Webサービス異常 >> "+e);
			//addBusinessMessage(MessageConstant.ERR020, new String[]{SystemConstant.WEB_SERVICE_UNT003});
		}
		
		
		logger.debug("going out " + className + ".public getDataFromWebService");
		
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
	 * 本社代表ＴＥＬをDB保存用にフォーマットする
	 */
	public String getDbHonTelNo(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".getDbHonTelNo");
		// MOD BY HUDONG 20110614 FOR SBK[0008200008](SECONDWeb申込み電話番号バリデーションチェック追加対応) START
		return this.getHonTelNo(a027vo01);
		// MOD BY HUDONG 20110614 FOR SBK[0008200008](SECONDWeb申込み電話番号バリデーションチェック追加対応) END
	}
	
	/**
	 * 画面入力値からデータベース登録値へ変換する.<br>
	 * ・商品区分１～３　有効桁数計算<br>
	 * ・商品名１～３　　入力値orコンボ表示<br>
	 * ・総額　　　　　　リース期間 x 月額リース料（リースの場合の月額リース料の値が入力されている場合のみ）<br>
	 * @return データセットしたデータ保持Bean
	 */
	public A027VO01 convertDataSet(A027VO01 a027vo01) {
//		 Del By sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/04 Start
//		logger.debug("going into " + className + ".convertDataSet");
//		A028VO01 a028vo02 = new A028VO01();
//		a028vo02 =(A028VO01) a027vo01.getHinKbn().get(0);
//		// 商品区分１
//		if (a027vo01.getHinKbn1() != null && a027vo01.getHinKbn1().length() > 0
//				&& a027vo01.getHinNam1Cmb() != null && a027vo01.getHinNam1Cmb().length() > 0) {
//			
//			if(a027vo01.getHinKbn1().equals(a028vo02.getAnkCode2())){
//				A028VO01 a028vo01 = (A028VO01) a027vo01.getHinNam().get(Integer.parseInt(a027vo01.getHinNam1Cmb()));
//				a027vo01.setHinBan1(a028vo01.getAnkCode2());
//			}else{
//			A028VO01 a028vo01 = (A028VO01) a027vo01.getHinNam().get(Integer.parseInt(a027vo01.getHinNam1Cmb()));
//			a027vo01.setHinBan1(a028vo01.getAnkCode2().substring(0, a028vo01.getNumCode2Keta()));
//			}
//		}else{
//			a027vo01.setHinBan1("");
//		}
//		// 商品区分２
//		if (a027vo01.getHinKbn2() != null && a027vo01.getHinKbn2().length() > 0
//				&& a027vo01.getHinNam2Cmb() != null && a027vo01.getHinNam2Cmb().length() > 0) {
//			if(a027vo01.getHinKbn2().equals(a028vo02.getAnkCode2())){
//				A028VO01 a028vo01 = (A028VO01) a027vo01.getHinNam().get(Integer.parseInt(a027vo01.getHinNam2Cmb()));
//				a027vo01.setHinBan2(a028vo01.getAnkCode2());
//			}else{
//			A028VO01 a028vo01 = (A028VO01) a027vo01.getHinNam().get(Integer.parseInt(a027vo01.getHinNam2Cmb()));
//			a027vo01.setHinBan2(a028vo01.getAnkCode2().substring(0, a028vo01.getNumCode2Keta()));
//			}
//		}else{
//			a027vo01.setHinBan2("");
//		}
//		// 商品区分３
//		if (a027vo01.getHinKbn3() != null && a027vo01.getHinKbn3().length() > 0
//				&& a027vo01.getHinNam3Cmb() != null && a027vo01.getHinNam3Cmb().length() > 0) {
//			if(a027vo01.getHinKbn3().equals(a028vo02.getAnkCode2())){
//				A028VO01 a028vo01 = (A028VO01) a027vo01.getHinNam().get(Integer.parseInt(a027vo01.getHinNam3Cmb()));
//				a027vo01.setHinBan3(a028vo01.getAnkCode2());
//			}else{
//			A028VO01 a028vo01 = (A028VO01) a027vo01.getHinNam().get(Integer.parseInt(a027vo01.getHinNam3Cmb()));
//			a027vo01.setHinBan3(a028vo01.getAnkCode2().substring(0, a028vo01.getNumCode2Keta()));
//			}
//		}else{
//			a027vo01.setHinBan3("");
//		}
//		// 商品名１
//		if (a027vo01.getHinNam1Inp() != null && a027vo01.getHinNam1Inp().length() > 0) {
//			a027vo01.setHinNam1(a027vo01.getHinNam1Inp());
//		} else if (a027vo01.getHinNam1Cmb() != null && a027vo01.getHinNam1Cmb().length() > 0) {
//			A028VO01 a028vo01 = (A028VO01) a027vo01.getHinNam().get(Integer.parseInt(a027vo01.getHinNam1Cmb()));
//			a027vo01.setHinNam1(a028vo01.getKnjCodeName());
//		}else{
//			a027vo01.setHinNam1("");
//		}
//		// 商品名２
//		if (a027vo01.getHinNam2Inp() != null && a027vo01.getHinNam2Inp().length() > 0) {
//			a027vo01.setHinNam2(a027vo01.getHinNam2Inp());
//		} else if (a027vo01.getHinNam2Cmb() != null && a027vo01.getHinNam2Cmb().length() > 0) {
//			A028VO01 a028vo01 = (A028VO01) a027vo01.getHinNam().get(Integer.parseInt(a027vo01.getHinNam2Cmb()));
//			a027vo01.setHinNam2(a028vo01.getKnjCodeName());
//		}else{
//			a027vo01.setHinNam2("");
//		}
//		// 商品名３
//		if (a027vo01.getHinNam3Inp() != null && a027vo01.getHinNam3Inp().length() > 0) {
//			a027vo01.setHinNam3(a027vo01.getHinNam3Inp());
//		} else if (a027vo01.getHinNam3Cmb() != null && a027vo01.getHinNam3Cmb().length() > 0) {
//			A028VO01 a028vo01 = (A028VO01) a027vo01.getHinNam().get(Integer.parseInt(a027vo01.getHinNam3Cmb()));
//			a027vo01.setHinNam3(a028vo01.getKnjCodeName());
//		}else{
//			a027vo01.setHinNam3("");
//		}
// Del By sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/04 End
		// 総額
		if (SystemConstant.WEBTORSYU_LEASE.equals(a027vo01.getTypeSelect())
				&& (a027vo01.getKetTak() != null && a027vo01.getKetTak().length() > 0)) {
			long getGak = StringUtil.StringToLong(a027vo01.getKetTak());
			a027vo01.setSoGak(getGak * Integer.parseInt(a027vo01.getKiKan()));
		}

		logger.debug("going out " + className + ".convertDataSet");
		
		return a027vo01;
	}
	
//	/**
//	 * 商品名選択optionの初期表示を返す.
//	 * @param  opt オプション
//	 */
// DEL BY HUDONG FOR 電話申込対応 START 2009/10/02	
//	public void getFormatHinNemOption(A027VO01 a027vo01, int opt) {
//		logger.debug("going into " + className + ".getFormatHinNemOption");
//		
//		String ret = "";	// 戻り値
//		String kbn = "";	// 商品区分
//		String value = "";	// 商品名値
//		List hinNam = a027vo01.getHinNam();
//
//		if (opt == 1) {
//			kbn = a027vo01.getHinKbn1();
//			value = a027vo01.getHinNam1Cmb();
//		} else if (opt == 2) {
//			kbn = a027vo01.getHinKbn2();
//			value = a027vo01.getHinNam2Cmb();
//		} else if (opt == 3) {
//			kbn = a027vo01.getHinKbn3();
//			value = a027vo01.getHinNam3Cmb();
//		}
//
//		if (hinNam != null) {
//			for (int index = 0; index < hinNam.size(); index++) {
//				A028VO01 a028vo01 = (A028VO01) hinNam.get(index);
//	
//				if (kbn.equals(a028vo01.getAnkCode3())) {
//					ret += "<option value=\"" + index + "\"";
//					//FindBug 対応　chenxf 2009/09/15
//					//if ( !"".equals(index) && index == Integer.parseInt(value)) {
//					if ( value != null && !"".equals(value) && index == Integer.parseInt(value)) {
//						ret += " selected";
//					}
//					ret += ">";
//					ret += HtmlUtility.encode(a028vo01.getKnjCodeName()) + " ";
//				}
//			}
//		}
//						
//		if (opt == 1) {
//			a027vo01.setHinNemOption1(ret);
//		} else if (opt == 2) {
//			a027vo01.setHinNemOption2(ret);
//		} else if (opt == 3) {
//			a027vo01.setHinNemOption3(ret);
//		}
//		
//		logger.debug("going out " + className + ".getFormatHinNemOption");
//	}
// DEL BY HUDONG FOR 電話申込対応 END 2009/10/02
	
	/**
	 * 画面の各入力値をモデルにセットする.
	 * @param input 入力値 <code>HashMap</code>
	 */
	private A027VO01 convertInputValues(A027VO01 a027vo01) {		
		logger.debug("going into " + className + ".convertInputValues");
		
		if((StringUtility.trimAll((String)a027vo01.getSu1())).equals("")){
			a027vo01.setSu1("0");											// 数量1
		}

		if((StringUtility.trimAll((String)a027vo01.getSu2())).equals("")){
			a027vo01.setSu2("0");											// 数量2
		}
		
		if((StringUtility.trimAll((String)a027vo01.getSu3())).equals("")){
			a027vo01.setSu3("0");											// 数量3
		}		
		if ("".equals(a027vo01.getKetTak())) {
			a027vo01.setKetTak("0");
		}
		
		logger.debug("going out " + className + ".convertInputValues");
		
		return a027vo01;		
	}
	
	//MOD BY WANGSHUAI 20130308 FOR WEB申込内容NUMSEQ START
	/**
	 * Oracle登録
	 * @param a027vo01
	 * @param a026vo01
	 */
	public A029VO01 insertRegistinfoA029(A027VO01 a027vo01, A026VO01 a026vo01) {

		logger.debug("going into " + className + ".insertRegistinfoA029");

		// 登録用テーブルをセッションビーンより作成する.
		A029VO01 a029vO01 = this.getRegistTable(a027vo01, a026vo01);
		// MOD BY LIQIANG 20131116 FOR 審査結果一覧（既存申込改修) START
		// SEQ番号
		a029vO01.setNumSeq(a029dao.getNumseqA029(a029vO01).getNumSeq());
		// MOD BY LIQIANG 20131116 FOR 審査結果一覧（既存申込改修) END
		// Oracle登録
		a029dao.insertRegistinfoA029(a029vO01);

		// ADD BY LIQIANG 20131116 FOR 審査結果一覧（既存申込改修) START
		// 作成者IDを設定する
		a029vO01.setAnkCreatorCd(a027vo01.getAnkCreatorCd());
		// Second申込履歴追加
		a029dao.insertApplyRecord(a029vO01);
		// 申込物件情報追加
		this.insertApplyThings(a029vO01);
		// ADD BY LIQIANG 20131116 FOR 審査結果一覧（既存申込改修) END
		logger.debug("going out " + className + ".insertRegistinfoA029");
		return a029vO01;

	}
	// MOD BY WANGSHUAI 20130308 FOR WEB申込内容NUMSEQ END
	
	// ADD BY LIQIANG 20131116 FOR 審査結果一覧（既存申込改修) START
	/**
	 * 申込物件情報データを作成する
	 * @param a029vO01
	 */
	public void insertApplyThings(A029VO01 a029vO01) {
// Mod By sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/01 Start
//		int count = 0;
//		// 「品番１」は存在する場合
//		if (StringUtil.isNotEmpty(a029vO01.getAnkHinban1())) {
//			count++;
//			// 番号
//			a029vO01.setAnkNum(count);
//			// 品番
//			a029vO01.setAnkHinban(a029vO01.getAnkHinban1());
//			// メ－カ－名
//			a029vO01.setKnjMekaNm("");
//			// 製造番号
//			a029vO01.setAnkSeiZaoNum("");
//			// 商品名
//			a029vO01.setKnjHinNam(a029vO01.getKnjHinNam1());
//			// 型式
//			a029vO01.setAnkKata(a029vO01.getAnkKata1());
//			// 数量
//			a029vO01.setNumSu(a029vO01.getNumSu1());
//			// 申込物件情報追加
//			a029dao.insertApplyThings(a029vO01);
//		}
//		// 「品番２」は存在する場合
//		if (StringUtil.isNotEmpty(a029vO01.getAnkHinban2())) {
//			count++;
//			// 番号
//			a029vO01.setAnkNum(count);
//			// 品番
//			a029vO01.setAnkHinban(a029vO01.getAnkHinban2());
//			// メ－カ－名
//			a029vO01.setKnjMekaNm("");
//			// 製造番号
//			a029vO01.setAnkSeiZaoNum("");
//			// 商品名
//			a029vO01.setKnjHinNam(a029vO01.getKnjHinNam2());
//			// 型式
//			a029vO01.setAnkKata(a029vO01.getAnkKata2());
//			// 数量
//			a029vO01.setNumSu(a029vO01.getNumSu2());
//			// 申込物件情報追加
//			a029dao.insertApplyThings(a029vO01);
//		}
//		// 「品番３」は存在する場合
//		if (StringUtil.isNotEmpty(a029vO01.getAnkHinban3())) {
//			count++;
//			// 番号
//			a029vO01.setAnkNum(count);
//			// 品番
//			a029vO01.setAnkHinban(a029vO01.getAnkHinban3());
//			// メ－カ－名
//			a029vO01.setKnjMekaNm("");
//			// 製造番号
//			a029vO01.setAnkSeiZaoNum("");
//			// 商品名
//			a029vO01.setKnjHinNam(a029vO01.getKnjHinNam3());
//			// 型式
//			a029vO01.setAnkKata(a029vO01.getAnkKata3());
//			// 数量
//			a029vO01.setNumSu(a029vO01.getNumSu3());
//			// 申込物件情報追加
//			a029dao.insertApplyThings(a029vO01);
//		}
		
		// 物件情報
		List bukkenList= a029vO01.getBukkenList();
		
		if(bukkenList.size()>0){
			for(int i=0;i<bukkenList.size();i++){
				A027VO03 a027vO03= (A027VO03)bukkenList.get(i);
				
				a029vO01.setAnkNum(i+1);
				// 品番
				a029vO01.setAnkHinban(a027vO03.getHinCd());
				// メ－カ－名
				a029vO01.setKnjMekaNm(a027vO03.getMakerNm());
				// 製造番号
				a029vO01.setAnkSeiZaoNum(a027vO03.getManufacturingNo());
				// 商品名
				if(!(SystemConstant.STRMSG_HINNAM1CMB_OTHER_NM).equals(a027vO03.getHinNm())){
					a029vO01.setKnjHinNam(a027vO03.getHinNm());
				} else {
					a029vO01.setKnjHinNam(a027vO03.getFreeInput());
				}
				// 型式
				a029vO01.setAnkKata(a027vO03.getKata());
				// 数量
				a029vO01.setNumSu(Integer.parseInt(a027vO03.getHinNum()));
				// 設置先区分
				a029vO01.setAnkSechiKbn(a027vO03.getSechiKbn());
				// 設置先郵便番号
				a029vO01.setAnkSechiZipno(a027vO03.getSechizipNo1()+a027vO03.getSechizipNo2());
				// 設置先市区コード
				a029vO01.setAnkSechiShikucd(a027vO03.getSechishikucd());
				// 設置先住所市区以下
				a029vO01.setKnjSechiJusho(a027vO03.getSechiJuShoDetail());
				// 設置先住所市区以下（カナ）
				a029vO01.setKnjSechiJushoKana("");
				
				// 申込物件情報追加
				a029dao.insertApplyThings(a029vO01);
			}
		}
		
// Mod By sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/01 End
	}
	// ADD BY LIQIANG 20131116 FOR 審査結果一覧（既存申込改修) END

	/**
	 * 登録用テーブルをセッションビーンより作成する.
	 * @param a027vo01
	 * @param a026vo01
	 * @return A029VO01
	 */
	private A029VO01 getRegistTable(A027VO01 a027vo01, A026VO01 a026vo01) {
		
		logger.debug("going into " + className + ".getRegistTable");
		
		A029VO01 a029vO01 = new A029VO01();
		
		// 2017/08/31 add by pactera for smart Second Api start
		// MOD BY CHENXF FOR 電話申込（物件情報入力） START 2009/09/23
		// 	WEB申込の場合は、営業所情報が存在しないため、スペースをセッション値にセットする。
		//if (SystemConstant.ANKUKEHOU_WEB.equals(a026vo01.getAnkUkehou())) {
		if (SystemConstant.ANKUKEHOU_WEB.equals(a026vo01.getAnkUkehou()) ||
			"P".equals(a026vo01.getAnkUkehou())) {
		// 2017/08/31 add by pactera for smart Second Api end
			// 入力支店営業所コード
			a029vO01.setAnkNyuSieiCd("");
			// 入力支店営業所名
			a029vO01.setKnjNyuSieiName("");
			// 入力担当者社員コード
			a029vO01.setAnkNyuSiMeiCd("");
			// 入力担当者社員氏名（漢字）
			a029vO01.setKnjNyuSiMeiName("");
			//ユーザID
			a029vO01.setAnkUserId(a026vo01.getUserId());
			
			// MOD BY HUDONG 20120411 FOR S0120006 START
			//// MOD BY HUDONG 20100525 FOR WEB申込－20100525変更 START
			
			//// 代表者の場合に、担当者名にNULLをセット
			//if (a026vo01.getUserId().length() >= 3 && "000".equals(a026vo01.getUserId().substring(a026vo01.getUserId().length()-3))) {
			//	//ユーザ名
			// ユーザ名に""をセットする
				a029vO01.setAnkUserName("");
			//} else {
			//	//ユーザ名
			//	a029vO01.setAnkUserName(a026vo01.getUserName());
			//}
			//// MOD BY HUDONG 20100525 FOR WEB申込－20100525変更 END
			
			// 取扱店担当者に担当者名をセットする
			a029vO01.setKnjEigyoUserName(a026vo01.getStoreUserName());
			// MOD BY HUDONG 20120411 FOR S0120006 END
			// ADD BY CuiShunlin 20120911 FOR WEB申込＋メール送信 START
			// 案件担当者CDをセットする
			a029vO01.setKnjeigyouserCd(a026vo01.getStoreUserId());
			// ADD BY CuiShunlin 20120911 FOR WEB申込＋メール送信 END
			//申込コメント
			a029vO01.setKnjMoucmt("");
			
		} else {
			// 営業所情報をセットする。
			
			//ログインユーザID
			String strUserId = a026vo01.getUserId();
			//　氏名コードは5桁以下
			if (StringUtil.isEmpty(strUserId)) {
				strUserId = "";
			} else {
				if (!StringUtil.isUnderLength(strUserId, 5)) {
					//　氏名コードは5桁以上、下５桁を取得する。
					strUserId = strUserId.substring(1);
				}
				
			}
			// ログインユーザより所属営業所情報を取得する。
			a029vO01 = a029dao.getUserInfo(strUserId);
			//ユーザID
			a029vO01.setAnkUserId("");
			//ユーザ名
			// MOD BY HUDONG 20120411 FOR S0120006 START
			// ユーザ名に""をセットする
			//a029vO01.setAnkUserName(a026vo01.getStoreUserName());
			a029vO01.setAnkUserName("");
			// MOD BY HUDONG 20120411 FOR S0120006 END
			
			// ADD BY HUDONG 20120411 FOR S0120006 START
			// 取扱店担当者に担当者名をセットする
			a029vO01.setKnjEigyoUserName(a026vo01.getStoreUserName());
			// ADD BY HUDONG 20120411 FOR S0120006 END
			
			//申込コメント
			a029vO01.setKnjMoucmt(a026vo01.getKnjMouCmt());
		}
		//受付方法
		a029vO01.setAnkUkehou(a026vo01.getAnkUkehou());
		// MOD BY CHENXF FOR 電話申込（物件情報入力） END 2009/09/23
		
		a029vO01.setAnkStrCd(a026vo01.getStoreCode());			// ストアコード
		a029vO01.setKnjStrNamN(a026vo01.getStoreName());		// ストア名称

		// 20170424 Add By ShanYi for AMLプロセス 法人格と前後表記区分がブランクの対応 Start
		// 入力方法=opera法人検索  & 法人格=0　⇒　法人格=ブランク
		if ("6".equals(a027vo01.getAnkwebmouniu()) && "0".equals(a027vo01.getHiKoKbn())){
			a027vo01.setHiKoKbn("");
		}
		// 20170424 Add By ShanYi for AMLプロセス 法人格と前後表記区分がブランクの対応 End
		if(a027vo01.getHiKoKbn().equals("ZZ")){
			a029vO01.setAnkHokoKbn("  ");			// 法人呼称区分
			a029vO01.setAnkHokoZgKbn(" ");			// 法人呼称前後区分
		}else{
			a029vO01.setAnkHokoKbn(a027vo01.getHiKoKbn());			// 法人呼称区分
			a029vO01.setAnkHokoZgKbn(a027vo01.getHoKoZgKbn());		// 法人呼称前後区分
		}
		a029vO01.setAnkKeiNam(PcToAcosUtility.pcToAcos(a027vo01.getKeiNam()));			// 契約者名（カナ）
		a029vO01.setKnjKeiNamN(a027vo01.getKeiNam_N());			// 契約者名（漢字）
		a029vO01.setKnjTabuNamN(a027vo01.getStrTanCd());			// 部署名
		a029vO01.setKnjTanNamN(a027vo01.getSteTanNm());			// 担当者名
		a029vO01.setAnkZipNo(a027vo01.getZipNo().replaceAll("-", "").replaceAll(" ", ""));			// 郵便番号
		// ADD BY HUDONG 20100427 FOR ITO START
		a029vO01.setAnkShikucd(a027vo01.getShikucd());		// 市区ｺｰﾄﾞ
		// ADD BY HUDONG 20100427 FOR ITO END		
		// MOD BY HUDONG 20120718 FOR TDB START
		if ("2".equals(a027vo01.getAnkwebmouniu())) {
			a029vO01.setKnjKeiJushoN(a027vo01.getKeiJuSho_N1() +"　"+ a027vo01.getSyoZaiTiiSitaNa());		// 契約者住所
		} else {
			a029vO01.setKnjKeiJushoN(a027vo01.getKeiJuSho_N());		// 契約者住所
		}
		// MOD BY HUDONG 20120718 FOR TDB END

		//ADD BY DongZhengang FOR AMLプロセス 20170105 START
		a029vO01.setCorporateNumber(a027vo01.getCorporateNumber());		// 法人番号
		a029vO01.setDunsNumber(a027vo01.getDunsNo());		// ダンズナンバー
		//ADD BY DongZhengang FOR AMLプロセス 20170105 END

		a029vO01.setKnjKeiJushoNKaNa(PcToAcosUtility.pcToAcos(a027vo01.getKeiJuSho()));		// 契約者住所（カナ）
		a029vO01.setAnkDaiNam(PcToAcosUtility.pcToAcos(a027vo01.getDaiNam()));			// 代表者名（カナ）
		a029vO01.setKnjDaiNamN(a027vo01.getDaiNam_N());			// 代表者名（漢字）
		a029vO01.setAnkKeiTelNo(this.getDbHonTelNo(a027vo01));							// 契約者電話番号
		a029vO01.setAnkHonTelNo("");			// 本社代表ＴＥＬ
		a029vO01.setAnkSetsuYmd(a027vo01.getSetSuDate());			// 設立年月
		if (StringUtility.trimAll(a027vo01.getShiHonKin()).equals("")) {
			a029vO01.setNumShihonKin("0");
		} else {
			a029vO01.setNumShihonKin(a027vo01.getShiHonKin());		// 資本金
		}
		if (StringUtility.trimAll(a027vo01.getNenSho()).equals("")) {
			a029vO01.setNumNensho("0");
		} else {					
			a029vO01.setNumNensho(a027vo01.getNenSho());			// 年商
		}
		a029vO01.setAnkWebTorSyu(a027vo01.getTypeSelect());		// ＷＥＢ取引種類
		a029vO01.setAnkWebMouKei(a027vo01.getStateSelect());		// ＷＥＢ申込形態
// Del By sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/01 Start
//		a029vO01.setAnkHinban1(a027vo01.getHinBan1());			// 品番1
//		a029vO01.setKnjHinNam1(StringUtility.getSubstring(a027vo01.getHinNam1(), SystemConstant.MAX_HINNAM));			// 商品名1
//		a029vO01.setAnkKata1(PcToAcosUtility.pcToAcosHan(a027vo01.getKata1()));			// 型式1
//		if(a027vo01.getSu1().equals("")){
//			a029vO01.setNumSu1("0");				// 数量1
//		} else {
//			a029vO01.setNumSu1(a027vo01.getSu1());				// 数量1
//		}
//		a029vO01.setAnkHinban2(a027vo01.getHinBan2());			// 品番2
//		a029vO01.setKnjHinNam2(StringUtility.getSubstring(a027vo01.getHinNam2(), SystemConstant.MAX_HINNAM));			// 商品名2
//		a029vO01.setAnkKata2(PcToAcosUtility.pcToAcosHan(a027vo01.getKata2()));			// 型式2
//		if(a027vo01.getSu2().equals("")){
//			a029vO01.setNumSu2("0");				// 数量2
//		} else {
//			a029vO01.setNumSu2(a027vo01.getSu2());				// 数量2
//		}
//		a029vO01.setAnkHinban3(a027vo01.getHinBan3());			// 品番3
//		a029vO01.setKnjHinNam3(StringUtility.getSubstring(a027vo01.getHinNam3(), SystemConstant.MAX_HINNAM));			// 商品名3
//		a029vO01.setAnkKata3(PcToAcosUtility.pcToAcosHan(a027vo01.getKata3()));			// 型式3
//		if(a027vo01.getSu3().equals("")){
//			a029vO01.setNumSu3("0");			// 数量3
//		} else {
//			a029vO01.setNumSu3(a027vo01.getSu3());				// 数量3
//		}
		a029vO01.setBukkenList(a027vo01.getBukkenList());     //物件情報
// Del By sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/01 End		
		if(a027vo01.getKiKan().equals("")){
			a029vO01.setNumKikan("0");			// 期間
		} else {
			a029vO01.setNumKikan(a027vo01.getKiKan());			// 期間
		}
		if(a027vo01.getKetTak().equals("")){			
			a029vO01.setNumGetGak("0");			// 月額
		} else {
			a029vO01.setNumGetGak(a027vo01.getKetTak());			// 月額
		}
		if(a027vo01.getKnTak().equals("")){			
			a029vO01.setNumBknGak ("0");			// 物件価額
		} else {
			a029vO01.setNumBknGak (a027vo01.getKnTak());			// 物件価額
		}
		if(a027vo01.getSoGak().equals("")){
			a029vO01.setNumSoGak(0);			// 総額
		} else {
			a029vO01.setNumSoGak(a027vo01.getSoGak());			// 総額
		}
//ADD BY SUNJIAYANG 2014/06/04 FOR GEA3_SECOND No.27:申込コメント・納品予定日を追加します START
		a029vO01.setNumNouDt(a027vo01.getNouDt().replaceAll("/", ""));   //納品予定日
		a029vO01.setNumBusCmt(a027vo01.getBusCmt()); //コメント
//ADD BY SUNJIAYANG 2014/06/04 FOR GEA3_SECOND No.27:申込コメント・納品予定日を追加します END
		
// DEL By sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/01 Start
//		a029vO01.setAnkSechiKbn(a027vo01.getSechiKbn());			// 設置先区分
//		
//		// ADD BY HUDONG 20100427 FOR ITO START
//		a029vO01.setAnkSechiZipno(a027vo01.getSechizipNo());			// 設置先郵便番号
//		a029vO01.setAnkSechiShikucd(a027vo01.getSechishikucd());		// 設置先市区ｺｰﾄﾞ
//		a029vO01.setKnjSechiJusho(a027vo01.getSechiJuSho_N());			// 設置先住所漢字
//		a029vO01.setKnjSechiJushoKana(a027vo01.getSechiJuSho());		// 設置先住所ｶﾅ
//		// ADD BY HUDONG 20100427 FOR ITO END
// DEL By sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/01 End
		
		a029vO01.setAnkWebMouNo(a027vo01.getWebMouNo());			// ＷＥＢ申込番号
		a029vO01.setAnkWebMouYmd(a027vo01.getWebMouYmd());		// ＷＥＢ申込日付
		a029vO01.setAnkWebMouHms(a027vo01.getWebMouHms());		// ＷＥＢ申込時刻
		a029vO01.setKnjKaishaNamN(a027vo01.getKaishaNamN());		// 会社名
		a029vO01.setKnjEigyobNamN(a027vo01.getEigyobNamN());		// 営業部名（漢字）
		a029vO01.setAnkEigyobTel(a027vo01.getEigyobTel());		// 営業部電話番号
		a029vO01.setAnkEigyobFax(a027vo01.getEigyobFax());		// 営業部ＦＡＸ番号
		a029vO01.setAnkFaxRenKbn(a027vo01.getFaxRenKbn());		// ＦＡＸ連絡区分
		a029vO01.setKnjEigyoTanNamN(a027vo01.getEigyoTanNamN());		// 営業担当者名
		a029vO01.setAnkEigyoTanMailA(a027vo01.getEigyoTanMailA());	// 営業担当者メールアドレス
		//ADD BY HUDONG 20120704 FOR TDB引用 START
		a029vO01.setAnkwebmouniu(a027vo01.getAnkwebmouniu());	//ＷＥＢ入力方法
		a029vO01.setAnkKeiTelNoForTDB(a027vo01.getAnkKeiTelNoForTDB());	//TDB引用_代表電話番号
		a029vO01.setTdbcd(a027vo01.getTdbcd());	//帝国企業コード
		a029vO01.setAnkAutoFaxFlg(a027vo01.getAnkAutoFaxFlg());//AutoFax有無フラグ
		//ADD BY HUDONG 20120704 FOR TDB引用 END
		
		// DEL BY CHENXF FOR 電話申込（物件情報入力） START 2009/09/23
//		a029vO01.setAnkUserId(a026vo01.getUserId());			// ユーザーID
//		a029vO01.setAnkUserName(a026vo01.getUserName());			// ユーザー名
		// DEL BY CHENXF FOR 電話申込（物件情報入力） END 2009/09/23
		//ADD BY JIANGYUN FOR 申込受付時間対応 START 2010/4/16-->
		String strUKEYMDHM ="";
		if (!StringUtil.isEmpty(a026vo01.getUkeMonth().trim())
				&& !StringUtil.isEmpty(a026vo01.getUkeDay().trim())
				&& !StringUtil.isEmpty(a026vo01.getUkeHour().trim())
				&& !StringUtil.isEmpty(a026vo01.getUkeMinute().trim())) {
			strUKEYMDHM = a026vo01.getUkeYear().trim()
					+ StringUtil.zeroPadding(a026vo01.getUkeMonth().trim(), 2)
					+ StringUtil.zeroPadding(a026vo01.getUkeDay().trim(), 2)
					+ StringUtil.zeroPadding(a026vo01.getUkeHour().trim(), 2)
					+ StringUtil.zeroPadding(a026vo01.getUkeMinute().trim(), 2);
		}		
		a029vO01.setAnkUkeymdhm(strUKEYMDHM);
		//ADD BY JIANGYUN FOR 申込受付時間対応 END 2010/4/16-->
		logger.debug("going out " + className + ".getRegistTable");
		
		return a029vO01;
	}

	/**
	 * メールを送信する。
	 * @param a027vo01
	 * @param a026vo01
	 * @return String
	 */
	public String sendMail(A026VO01 a026vo01, A027VO01 a027vo01) {
		
		logger.debug("going into " + className + ".sendMail");
		
		String flag = "0";
		try {
			MailInfo mailInfo = new MailInfo();
			
			mailInfo.setFrom(MailPropertyUtil.getInstance().getPropertyString("MAIL_FROM"));
			
			mailInfo.setTo(a026vo01.getUserMail());
			
			mailInfo.setSubject(SystemConstant.STRMSG_SUBJECT);
			
			mailInfo.setContent(getMailBody(a026vo01, a027vo01));
			
			SendMail.sendMail(mailInfo);
			// ADD BY CuiShunlin 20120911 FOR WEB申込＋メール送信 START
			if (!StringUtil.isEmpty(a026vo01.getUserMail2()) && a026vo01.getUserMail2().trim().length() > 0) {
				mailInfo.setTo(a026vo01.getUserMail2());
				SendMail.sendMail(mailInfo);
			}
			// ADD BY CuiShunlin 20120911 FOR WEB申込＋メール送信 END
		} catch (Exception e) {
			addBusinessMessage(MessageConstant.ERR048);
			e.printStackTrace();
			flag = "1";
			logger.debug("going out " + className + ".sendMail_err");
		}
		
		logger.debug("going out " + className + ".sendMail");
		
		return flag;
	}
	
	/**
	 * メール本文を返却.
	 * @return メール本文
	 */
	private String getMailBody(A026VO01 a026vo01, A027VO01 a027vo01) {
		
		logger.debug("going into " + className + ".getMailBody");
		
		StringBuffer ret = new StringBuffer("");

		// 固定
		ret.append("********************************************************************\r\n");
		ret.append("このメールは送信専用メールアドレスからお送りしています。\r\n");
		ret.append("返信されても弊社担当者へ届きませんのでご了承ください。\r\n");
		ret.append("お問い合わせ先は文末をご覧ください。\r\n");
		ret.append("********************************************************************\r\n\r\n");
		// ストア名称
		ret.append(a026vo01.getStoreName());
		// MOD BY CuiShunlin 20120911 FOR WEB申込＋メール送信 START
		if (!StringUtil.isEmpty(a026vo01.getStoreUserId()) && a026vo01.getStoreUserId().substring(6).compareTo("000")!=0){
			ret.append("　").append(a026vo01.getStoreUserName()).append(" 様\r\n");
			ret.append("\r\n");
		} else if (a026vo01.getUserId().substring(6).compareTo("000")!=0){
		// MOD BY CuiShunlin 20120911 FOR WEB申込＋メール送信 END
			ret.append("　").append(a026vo01.getUserName()).append(" 様\r\n");
			ret.append("\r\n");
		}else{
			ret.append(" 御中\r\n");
			ret.append("\r\n");
		}
		//MOD BY HUDONG FOR 社名変更 START
		ret.append("この度は、弊社SECOND「ＷＥＢ申込」をご利用頂きありがとうございます。\r\n");
		//MOD BY HUDONG FOR 社名変更 END
		ret.append("以下の企業につきまして、審査申込みの受付を完了いたしました。\r\n");
		ret.append("審査の結果及び条件につきましては");
		if(a027vo01.getFaxRenKbn().equals("5")){
		//ADD 2012/11/12 YangGuang GEA_SECOND改善 Start
			ret.append("別途回答させて");
		//ADD 2012/11/12 YangGuang GEA_SECOND改善 End
		} else {
			ret.append("当社営業担当よりご連絡させて");
		}
		ret.append("頂きます。\r\nしばらくお待ちください。またのご利用をお待ちしております。\r\n");
		// 受付日時
		ret.append("受付日時：").append(ViewerFormat.dateFormat(a027vo01.getWebMouYmd())).append("　")
				.append(a027vo01.getWebMouHms().substring(0, 2)).append(":" + a027vo01.getWebMouHms().substring(2, 4)).append(":").append(a027vo01.getWebMouHms().substring(4, 6)).append("\r\n");
		ret.append("\r\n");
		ret.append("【審査対象企業】\r\n");
		// 法人名		
		ret.append("法人名：").append(this.getHoKbnKeiNamN(a027vo01.getHiKoKbn(), a027vo01.getHoKoZgKbn(), a027vo01.getKeiNam_N())).append("\r\n");		
		// 所在地
		ret.append("所在地：").append(a027vo01.getKeiJuSho_N()).append("\r\n");
		ret.append("\r\n");
		ret.append("【お申込概要】\r\n");
		// 契約制度
		ret.append("契約制度：").append(a027vo01.getTypeSelectName()).append("\r\n");
		if (SystemConstant.WEBTORSYU_LEASE.equals(a027vo01.getTypeSelect())) {
			// リースの場合
			if(a027vo01.getKetTak().equals("") || a027vo01.getKetTak().equals("0")){
				// 物件価格
				ret.append("物件価格合計（税抜）：　").append(a027vo01.getKnTakDisp()).append("\r\n");
				// 期間
				ret.append("リース期間：　").append(a027vo01.getKiKan()).append("ヵ月\r\n");
			}else{
				// 月額
				ret.append("月額リース料（税抜）：　").append(a027vo01.getKetTakDisp()).append("\r\n");
				// 期間
				ret.append("リース期間：　").append(a027vo01.getKiKan()).append("ヵ月\r\n");
				// リース総額
				ret.append("リース料総額（税抜）：　").append(a027vo01.getSoGakDisp()).append("\r\n");
			}
		} else {
			// ローンの場合
			// 物件価格
			ret.append("物件価格（税込）：　").append(a027vo01.getKnTakDisp()).append("\r\n");
			// 支払回数
			ret.append("支払回数：　").append(a027vo01.getKiKan()).append("回\r\n");
		}
		// 物件名
		ret.append("代表物件名：　").append(a027vo01.getHinNam1()).append("\r\n");
		ret.append("\r\n");
		ret.append("\r\n");
		// 会社名
		//MOD BY HUDONG FOR 社名変更 START
		ret.append(SystemConstant.COMPANY_NAME_HONSIA).append("\r\n");
		//MOD BY HUDONG FOR 社名変更 END
		// 営業部名（漢字）
		ret.append(a027vo01.getEigyobNamN()).append("\r\n");
		// 営業担当者名
		ret.append(a027vo01.getEigyoTanNamN()).append("\r\n");
		// DEL BY HUDONG 20120307 FOR MR2：[S0120003](【SECOND】-WEB申込受付メールの問合せ電話番号の削除)		
		// 営業部電話番号
		//ret.append("Tel　").append(StringUtility.replace(a027vo01.getEigyobTel(), " ", "-")).append("\r\n");
		// 営業部ＦＡＸ番号
		//ret.append("Fax　").append(StringUtility.replace(a027vo01.getEigyobFax(), " ", "-")).append("\r\n\n");
		logger.debug("going out " + className + ".getMailBody");
		
		return ret.toString();
	}
	
	/**
	 * 法人名（法人呼称付き）を返却する.
	 * @return 法人名（法人区分付き）
	 * @param  hokoKbn   法人呼称区分
	 * @param  hokoZgKbn 法人呼称前後区分
	 * @param  keiNamN   法人名（法人呼称無し）
	 * @throws Exception 全てのエラー
	 */
	public String getHoKbnKeiNamN(String hokoKbn, String hokoZgKbn, String keiNamN) {
		logger.debug("going into " + className + ".getHoKbnKeiNamN");
		
		String ret = "";
		String name = "";
		
		A028VO01 a028vo01 = new A028VO01();
		a028vo01.setAnkCode1(SystemConstant.CODE1_HOKOKBN);
		a028vo01.setAnkCode2(hokoKbn);
		a028vo01.setAnkCode3(SystemConstant.STR_DEFAULT);
		
		a028vo01 = a029dao.selectListByPkA029(a028vo01);

		if(hokoKbn.equals("ZZ")){
			ret = keiNamN;
		}else{
			if (a028vo01 != null) {
				name = StringUtility.nvl(a028vo01.getKnjCodeName(), "");
				if (SystemConstant.HOKOZGKBN_BEF.equals(hokoZgKbn)) {
					ret = name + " " +keiNamN;
				} else if (SystemConstant.HOKOZGKBN_AFT.equals(hokoZgKbn)) {
					ret = keiNamN + " " + name;
				}
			}
		}
		
		logger.debug("going out " + className + ".getHoKbnKeiNamN");
		
		return ret;
	}
    
	public A029Dao getA029dao() {
		return a029dao;
	}

	public void setA029dao(A029Dao a029dao) {
		this.a029dao = a029dao;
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
	 * ＷＥＢ申込形態.
	 * @param a027vo01
	 * @return ＷＥＢ申込形態
	 */
	private String getStateSelectName(A027VO01 a027vo01) {	
		logger.debug("going into " + className + ".getStateSelectName");
		
		String index = a027vo01.getStateSelect();
		
		if ("1".equals(index)) {
			logger.debug("going out " + className + ".getStateSelectName_1");
			return "新規";
		} else if ("2".equals(index)) {
			logger.debug("going out " + className + ".getStateSelectName_2");
			return "当社契約先増設";
		} else if ("3".equals(index)) {
			logger.debug("going out " + className + ".getStateSelectName_3");
			return "当社契約先入替";
		} else {
			logger.debug("going out " + className + ".getStateSelectName_4");
			return "";
		}							
	}
	
	/**
	 * 本社代表ＴＥＬを返却する.
	 * @param a027vo01
	 * @return keiTelNo <code>String</code>
	 */
	private String getKeiTelNo(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".getKeiTelNo");
		
		String ret = "";

		if(!a027vo01.getKeiTelNo1().equals("")){
			ret = a027vo01.getKeiTelNo1();
		}
		if(!a027vo01.getKeiTelNo2().equals("")){
			if(ret.equals("")){
				ret = a027vo01.getKeiTelNo2();
			}else{
				ret = ret + "-" + a027vo01.getKeiTelNo2();
			}
		}
		if(!a027vo01.getKeiTelNo3().equals("")){
			if(ret.equals("")){
				ret = a027vo01.getKeiTelNo3();
			}else{
				ret = ret + "-" + a027vo01.getKeiTelNo3();
			}
		}
		
		logger.debug("going out " + className + ".getKeiTelNo");
		
		return ret;
	}
	
	/**
	 * 登録用本社代表ＴＥＬを返却する.
	 * @return 登録用本社代表ＴＥＬ
	 */
	private String getHonTelNo(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".getHonTelNo");
		
		String ret = "";
		if (a027vo01.getKeiTelNo1() != null) {
			ret = a027vo01.getKeiTelNo1();
		}
		if (a027vo01.getKeiTelNo2() != null && a027vo01.getKeiTelNo2().length() > 0) {
			if (ret.length() > 0) {
				ret += "-";
			}
			ret += a027vo01.getKeiTelNo2();
		}
		if (a027vo01.getKeiTelNo3() != null && a027vo01.getKeiTelNo3().length() > 0) {
			if (ret.length() > 0) {
				ret += "-";
			}
			ret += a027vo01.getKeiTelNo3();
		}

		a027vo01.setKeiTelNo(ret);
		
		logger.debug("going out " + className + ".getHonTelNo");
		return ret;
	}
	
	/**
	 * 郵便番号を返却する.
	 * @return zipNo <code>String</code>
	 */
	private String getZipNo(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".getZipNo");
		
		String ret = "";
		String zipNo1 = a027vo01.getZipNo1();
		String zipNo2 = a027vo01.getZipNo2();

		if(zipNo1.equals("")){
			if(zipNo2.equals("")){
				ret = "";
			}else{
				ret = zipNo2;
			}
		}else{
			if(zipNo2.equals("")){
				ret = zipNo1;
			}else{
				ret = zipNo1 + "-" + zipNo2;
			}
		}
		
		logger.debug("going out " + className + ".getZipNo");
		
		return ret;
	}
	
	/**
	 * 住所を返却する.
	 * @param a027vo01
	 * @return ret <code>String</code>
	 */
	private String getKeiJuSho_N(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".getKeiJuSho_N");
		
		String ret = "";

		if (a027vo01.getKeiJuSho_N1() != null) {
			ret = a027vo01.getKeiJuSho_N1();
		}
		if (a027vo01.getKeiJuSho_N2() != null && a027vo01.getKeiJuSho_N2().length() > 0) {
			if (ret.length() > 0) {
				ret += "　";
			}
			ret += a027vo01.getKeiJuSho_N2();
		}
		if (a027vo01.getKeiJuSho_N3() != null && a027vo01.getKeiJuSho_N3().length() > 0) {
			if (ret.length() > 0) {
				ret += "　";
			}
			ret += a027vo01.getKeiJuSho_N3();
		}
		
		logger.debug("going out " + className + ".getKeiJuSho_N");
		
		return ret;
	}
	
	/**
	 * 住所(フリカナ)を返却する.
	 * @param a027vo01
	 * @return ret <code>String</code>
	 */
	private String getKeiJuSho(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".getKeiJuSho");
		
		String ret = "";

		if (a027vo01.getKeiJuSho1() != null) {
			ret = a027vo01.getKeiJuSho1();
		}
		if (a027vo01.getKeiJuSho2() != null && a027vo01.getKeiJuSho2().length() > 0) {
			if (ret.length() > 0) {
				ret += " ";		// MOD BY HUDONG 20100412 FOR ITO
			}
			ret += a027vo01.getKeiJuSho2();
		}
		if (a027vo01.getKeiJuSho3() != null && a027vo01.getKeiJuSho3().length() > 0) {
			if (ret.length() > 0) {
				ret += " ";		// MOD BY HUDONG 20100412 FOR ITO
			}
			ret += a027vo01.getKeiJuSho3();
		}
		
		logger.debug("going out " + className + ".getKeiJuSho");
		
		return ret;
	}				
	
	/**
	 * 代表者（フリガナ）を返却する.
	 * @param a027vo01
	 * @return 代表者（フリガナ） <code>String</code>
	 */
	public String getDaiNam(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".getDaiNam");
		
		String ret = "";
		if (a027vo01.getDaiNam1() != null) {
			ret = a027vo01.getDaiNam1();
		}
		if (a027vo01.getDaiNam2() != null && a027vo01.getDaiNam2().length() > 0) {
			if (ret.length() > 0) {
				ret += " ";
			}
			ret += a027vo01.getDaiNam2();
		}

		logger.debug("going out " + className + ".getDaiNam");
		
		return ret;
	}

	/**
	 * 代表者（漢字）を返却する.
	 * @param a027vo01
	 * @return 代表者（漢字） <code>String</code>
	 */
	public String getDaiNam_N(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".getDaiNam_N");
		
		String ret = "";
		if (a027vo01.getDaiNam_N1() != null) {
			ret = a027vo01.getDaiNam_N1();
		}
		if (a027vo01.getDaiNam_N2() != null && a027vo01.getDaiNam_N2().length() > 0) {
			if (ret.length() > 0) {
				ret += "　";
			}
			ret += a027vo01.getDaiNam_N2();
		}
		
		logger.debug("going out " + className + ".getDaiNam_N");
		
		return ret;
	}
	
	/**
	 * 設立年月を返却する.
	 * @param a027vo01
	 * @return setSuDate <code>String</code>
	 */
	public String getSetsuYmd(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".getSetsuYmd");
		
		String ret = "";
		
		String setSuDate = a027vo01.getSetSuDate();
		String setSuYmd = a027vo01.getSetSuYmd();
		String setsuYmdYear = a027vo01.getSetSuYmd_Year();
		String setsuYmdMonth = a027vo01.getSetSuYmd_Month();		 
		
		if (setSuDate != null && setSuDate.length() > 0) {
			// 2019/03 add by ShanYi for 年号変更 Start
			if (SystemConstant.REIWA.equals(setSuYmd)) {
				ret = "令和";
			// 2019/03 add by ShanYi for 年号変更 End
			} else if (SystemConstant.HEISEI.equals(setSuYmd)) {
				ret = "平成";
			} else if (SystemConstant.SHOWA.equals(setSuYmd)) {
				ret = "昭和";
			} else if (SystemConstant.TAISHO.equals(setSuYmd)) {
				ret = "大正";
			} else if (SystemConstant.MEIJI.equals(setSuYmd)) {
				ret = "明治";
			}
			ret += setsuYmdYear + "年" + setsuYmdMonth + "月";
		}
		
		logger.debug("going out " + className + ".getSetsuYmd");
		
		return ret;
	}
		
	/**
	 * 年商（表示用）を返却する.
	 * @param a027vo01
	 * @return NenShoDisp <code>String</code>
	 */
	public String getNenShoDisp(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".getNenShoDisp");
		
		String ret = "";

		if (a027vo01.getNenSho().equals("")){
			ret = "";
		}else if(a027vo01.getNenSho().equals("0")){
			ret = "";
		}else{
			ret = ViewerFormat.cammaFormat(a027vo01.getNenSho()) + " 万円" ;
		}

		logger.debug("going out " + className + ".getNenShoDisp");
		
		return ret;
	}
	
// Mod by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/04 Start	
	/**
	 * 数量1（表示用）を返却する.
	 * @param a027vo01
	 * @return
	 */
	public String getSu1Disp(A027VO03 a027vo03) {
		logger.debug("going into " + className + ".getSu1Disp");
		
		String ret = "";

		if (a027vo03.getHinNum().equals("")){
			ret = "";
		}else if(a027vo03.getHinNum().equals("0")){
			ret = "";
		}else{
			ret = ViewerFormat.cammaFormat(a027vo03.getHinNum());
		}

		logger.debug("going out " + className + ".getSu1Disp");
		
		return ret;
	}
	
// Mod by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/04 End
// Del By sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/01 Start
//	/**
//	 * 数量2（表示用）を返却する.
//	 * @param a027vo01
//	 * @return
//	 */
//	public String getSu2Disp(A027VO01 a027vo01) {
//		logger.debug("going into " + className + ".getSu2Disp");
//		
//		String ret = "";
//
//		if (a027vo01.getSu2().equals("")){
//			ret = "";
//		}else if(a027vo01.getSu2().equals("0")){
//			ret = "";
//		}else{
//			ret = ViewerFormat.cammaFormat(a027vo01.getSu2());
//		}
//
//		logger.debug("going out " + className + ".getSu2Disp");
//		
//		return ret;
//	}
//	
//	/**
//	 * 数量3（表示用）を返却する.
//	 * @param a027vo01
//	 * @return
//	 */
//	public String getSu3Disp(A027VO01 a027vo01) {
//		logger.debug("going into " + className + ".getSu3Disp");
//		
//		String ret = "";
//
//		if (a027vo01.getSu3().equals("")){
//			ret = "";
//		}else if(a027vo01.getSu3().equals("0")){
//			ret = "";
//		}else{
//			ret = ViewerFormat.cammaFormat(a027vo01.getSu3());
//		}
//
//		logger.debug("going out " + className + ".getSu3Disp");
//		
//		return ret;
//	}
//	
// Del By sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/01 Start
// Mod by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/04 Start		
	/**
	 * 設置先区分(設置場所)（表示用）を返却する.
	 * @param a027vo03
	 * @return
	 */
	public String getSechiKbnDisp(A027VO03 a027vo03) {
		logger.debug("going into " + className + ".getSechiKbnDisp");
		
		String ret = "";

		if (SystemConstant.STRMSG_SECHIJUSHO_SAME.equals(a027vo03.getSechiKbn())) {
			ret = "お客様住所と同じ";
		} else {
			ret = "その他";
			// 設置場所（住所漢字）表示用
			a027vo03.setSechiJuShoDetailHidden(this.getSechiJusho_N(a027vo03));
			// 設置場所（住所ｶﾅ）表示用
			//a027vo03.setSechiJuShoDisp(this.getSechiJusho(a027vo01));
		}
		logger.debug("going out " + className + ".getSechiKbnDisp");
		
		return HtmlUtility.encode(ret);
	}
		
	// ADD BY HUDONG 20100427 FOR ITO START
	/**
	 * 設置先住所漢字を返却する.
	 * @param a027vo03
	 * @return ret <code>String</code>
	 */
	private String getSechiJusho_N(A027VO03 a027vo03) {
		logger.debug("going into " + className + ".getSechiJusho_N");
		
		String ret = "";

		if (a027vo03.getSechiJuShoKanji() != null) {
			ret = a027vo03.getSechiJuShoKanji();
		}
		if (a027vo03.getSechiJuShoDetail() != null && a027vo03.getSechiJuShoDetail().length() > 0) {
			if (ret.length() > 0) {
				ret += "　";
			}
			ret += a027vo03.getSechiJuShoDetail();
		}
//		if (a027vo01.getSechiJuSho_N3() != null && a027vo01.getSechiJuSho_N3().length() > 0) {
//			if (ret.length() > 0) {
//				ret += "　";
//			}
//			ret += a027vo01.getSechiJuSho_N3();
//		}
		
		logger.debug("going out " + className + ".getSechiJusho_N");
		
		return ret;
	}
//	 Mod by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/04 End	
	/**
	 * 設置先住所ｶﾅを返却する.
	 * @param a027vo01
	 * @return ret <code>String</code>
	 */
	private String getSechiJusho(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".getSechiJusho");
		
		String ret = "";

		if (a027vo01.getSechiJuSho1() != null) {
			ret = a027vo01.getSechiJuSho1();
		}
		if (a027vo01.getSechiJuSho2() != null && a027vo01.getSechiJuSho2().length() > 0) {
			if (ret.length() > 0) {
				ret += " ";
			}
			ret += a027vo01.getSechiJuSho2();
		}
		if (a027vo01.getSechiJuSho3() != null && a027vo01.getSechiJuSho3().length() > 0) {
			if (ret.length() > 0) {
				ret += " ";
			}
			ret += a027vo01.getSechiJuSho3();
		}
		
		logger.debug("going out " + className + ".getSechiJusho");
		
		return ret;
	}	
	// ADD BY HUDONG 20100427 FOR ITO END
	
	/**
	 * リース期間 （表示用）を返却する.
	 * @param a027vo01
	 * @return
	 */
	public String getLeaseKikanDisp(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".getLeaseKikanDisp");
		
		String ret = "";

		if (a027vo01.getKiKan().equals("")){
			ret = "";
		}else if(a027vo01.getKiKan().equals("0")){
			ret = "";
		}else{
			ret = ViewerFormat.cammaFormat(a027vo01.getKiKan()) + " ヶ月" ;
		}

		logger.debug("going out " + className + ".getLeaseKikanDisp");
		
		return ret;
	}
	
	/**
	 * リース期間 月額リース料（税抜）（表示用）を返却する.
	 * @param a027vo01
	 * @return
	 */
	public String getKetTakDisp(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".getKetTakDisp");
		
		String ret = "";

		if (a027vo01.getKetTak().equals("")){
			ret = "";
		}else if(a027vo01.getKetTak().equals("0")){
			ret = "";
		}else{
			ret = ViewerFormat.cammaFormat(StringUtil.StringToLong(a027vo01.getKetTak())) + " 円" ;
		}

		logger.debug("going out " + className + ".getKetTakDisp");
		
		return ret;
	}
	
	/**
	 * リース期間 月額リース料（税抜）（表示用）を返却する.
	 * @param a027vo01
	 * @return
	 */
	public String getSoGakDisp(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".getSoGakDisp");
		
		String ret = "";

		if (a027vo01.getSoGak().equals("")){
			ret = "";
		}else if(a027vo01.getSoGak().equals("0")){
			ret = "";
		}else{
			ret = ViewerFormat.cammaFormat(StringUtil.StringToLong(a027vo01.getSoGak())) + " 円" ;
		}

		logger.debug("going out " + className + ".getSoGakDisp");
		
		return ret;
	}
	
	/**
	 * リース期間 物件価格合計（税抜）（表示用）を返却する.
	 * @param a027vo01
	 * @return
	 */
	public String getKnTakDisp(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".getKnTakDisp");
		
		String ret = "";

		if (a027vo01.getKnTak().equals("")){
			ret = "";
		}else if(a027vo01.getKnTak().equals("0")){
			ret = "";
		}else{
			ret = ViewerFormat.cammaFormat(StringUtil.StringToLong(a027vo01.getKnTak())) + " 円" ;
		}

		logger.debug("going out " + className + ".getKnTakDisp");
		
		return ret;
	}
	
	
	/**
	 * ビジネスローン 支払回数（表示用)を返却する.
	 * @param a027vo01
	 * @return
	 */
	public String getLoanKikanDisp(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".getLoanKikanDisp");
		
		String ret = "";

		if (a027vo01.getKiKan().equals("")){
			ret = "";
		}else if(a027vo01.getKiKan().equals("0")){
			ret = "";
		}else{
			ret = ViewerFormat.cammaFormat(a027vo01.getKiKan()) + " 回" ;
		}

		logger.debug("going out " + className + ".getLoanKikanDisp");
		
		return ret;
	}			

	//ADD BY HUDONG 20120703 FOR TDB引用 START
	/**
	 * 入力方法.
	 * @param a027vo01
	 * @return 入力方法
	 */
	private String getAnkwebmouniuName(A027VO01 a027vo01) {	
		logger.debug("going into " + className + ".getAnkwebmouniuName");
		
		String index = a027vo01.getAnkwebmouniu();
		
		if ("1".equals(index)) {
			logger.debug("going out " + className + ".getAnkwebmouniuName_1");
			return "全項目を新規入力";
		} else if ("2".equals(index)) {
			logger.debug("going out " + className + ".getAnkwebmouniuName_2");
			return "帝国データバンク引用";
		} else if ("3".equals(index)) {
			logger.debug("going out " + className + ".getAnkwebmouniuName_3");
			return "既契約引用";
		} else if ("4".equals(index)) {
			logger.debug("going out " + className + ".getAnkwebmouniuName_3");
			return "申込履歴引用";
		//ADD BY DongZhengang FOR AMLプロセス 20170116 START
		} else if ("6".equals(index)) {
			logger.debug("going out " + className + ".getAnkwebmouniuName_6");
			return "法人引用";
		//ADD BY DongZhengang FOR AMLプロセス 20170116 START
		} else {
			logger.debug("going out " + className + ".getAnkwebmouniuName_4");
			return "";
		}							
	}
	//ADD BY HUDONG 20120703 FOR TDB引用 END
	
	/**
	 * 法人名（法人呼称付き）を返却する.
	 * @return 法人名（法人区分付き）
	 * @param  hokoKbn   法人呼称区分
	 * @param  hokoZgKbn 法人呼称前後区分
	 * @param  keiNamN   法人名（法人呼称無し）
	 * @throws Exception 全てのエラー
	 */
	public String getKbnNamN(String hokoKbn, String ukehou) {
		logger.debug("going into " + className + ".getKbnNamN");
		
		String ret = "";
		
		A028VO01 a028vo01 = new A028VO01();
		
		if (SystemConstant.ANKUKEHOU_WEB.equals(ukehou)) {
			a028vo01.setAnkCode1(SystemConstant.CODE1_HINKBN);
		}
		else {
			a028vo01.setAnkCode1(SystemConstant.CODE1_HINKBN_TEL);
		}
		a028vo01.setAnkCode2(hokoKbn);
		a028vo01.setAnkCode3(SystemConstant.STR_DEFAULT);
		
		a028vo01 = a029dao.selectListByPkA029(a028vo01);
		
		if (a028vo01 != null) {
			if (a028vo01.getKnjCodeName() !=null && "過去6か月の契約物件から選択".equals(a028vo01.getKnjCodeName())){
				a028vo01.setKnjCodeName("過去6か月の契約物件から選択・その他");
			} 
			
			ret = StringUtility.nvl(a028vo01.getKnjCodeName(), "");
		}
		
		logger.debug("going out " + className + ".getKbnNamN");
		
		return ret;
	}
	
	//ADD BY SUNJIAYANG 20130207 FOR 審査申込-TDB引用の場合の住所以下名30桁制限 START
	/**
	 * 場合の住所以下名30桁制限する.
	 * @return 住所以下名
	 * @param  keiJuSho   住所以下名
	 * @throws Exception 全てのエラー
	 */
	public String KanjiTrim(String keiJuSho_NM) {
		
		if(keiJuSho_NM == null){
			keiJuSho_NM = "";
		} else {
			if(keiJuSho_NM.length()>=30){
				keiJuSho_NM = keiJuSho_NM.substring(0,30);
			}
		}
		return keiJuSho_NM;
	}
	
	/**
	 * 場合のフリガナ25桁制限する.
	 * @return フリガナ
	 * @param  keiJuSho   フリガナ
	 * @throws Exception 全てのエラー
	 */
	public String KanaTrim(String keiJuSho) {
		
		if(keiJuSho == null){
			keiJuSho = "";
		} else {
			if(keiJuSho.length()>=25){
				keiJuSho = keiJuSho.substring(0,25);
			}
		}
		return keiJuSho;
	}
	//ADD BY SUNJIAYANG 20130207 FOR 審査申込-TDB引用の場合の住所以下名30桁制限 END
	// ADD 2015/06/25 Jiangmq for GUP Start
	public List<GupContractVO> getGupContratStatusList(GupContractVO gupContractVO) {
		return a029dao.getGupContratStatusList(gupContractVO);
	}

	public void updateGupContractStatus(GupContractVO gupContractVO) {
		a029dao.updateGupContractStatus(gupContractVO);
	}

	public void insertGupContractStatus(GupContractVO gupContractVO) {
		a029dao.insertGupContractStatus(gupContractVO);
	}
	// ADD 2015/06/25 Jiangmq for GUP End
	
	public WebserviceManager getWebserviceManager() {
		return webserviceManager;
	}

	public void setWebserviceManager(WebserviceManager webserviceManager) {
		this.webserviceManager = webserviceManager;
	}
}