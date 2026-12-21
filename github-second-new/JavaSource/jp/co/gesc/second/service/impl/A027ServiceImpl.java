//Classification: GE Confidential
package jp.co.gesc.second.service.impl;

import java.util.Iterator;
import java.util.List;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.DateControl;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.PcToAcosUtility;
import jp.co.gesc.base.util.StringCheck;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.StringUtility;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.base.util.UtlElementConverterForNayose;
import jp.co.gesc.base.util.ViewerFormat;
import jp.co.gesc.base.valueobject.BaseCTSVO;
import jp.co.gesc.second.dao.A027Dao;
import jp.co.gesc.second.service.A027Service;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.A027VO02;
import jp.co.gesc.second.valueobject.EOTGridKeiyakuListVO;
//import jp.gecapital.www.schema.ei.EIWSException.EIWSExceptionType;
//import jp.gecapital.www.schema.ei.EIWSException.EIWSExceptionsType;
//import jp.gecapital.www.schema.ei.cdb.customer.CustInqOutType;
//import jp.gecapital.www.schema.ei.cdb.tdb.TdbInquiryOutType;
//import jp.gecapital.www.wsdl.ei.cdb.ESBCustomerService.ESBCustomerPortType;
//import jp.gecapital.www.wsdl.ei.cdb.ESBCustomerService.ESBCustomerService;
//import jp.gecapital.www.wsdl.ei.cdb.ESBCustomerService.ESBCustomerServiceLocator;
//import jp.gecapital.www.wsdl.ei.cdb.ESBTDBService.ESBTDBPortType;
//import jp.gecapital.www.wsdl.ei.cdb.ESBTDBService.ESBTDBService;
//import jp.gecapital.www.wsdl.ei.cdb.ESBTDBService.ESBTDBServiceLocator;
import jp.co.gesc.second.webservice.WebserviceManager;
import jp.gecapital.schema.ei.cdb.customer.CustInqOutType;
import jp.gecapital.schema.ei.cdb.tdb.TdbInquiryOutType;
import jp.gecapital.schema.ei.eiwsexception.EIWSExceptionType;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.ibm.ws.webservices.engine.client.Stub;



/**
*
* File Name: A027ServiceImpl.java (ＷＥＢ申込(企業情報入力)サービス実装)
*　　　　 
* Created: 2008/7/16
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:40:48 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.3 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/16		TengXiaoJun		新規作成
*	2.0		2010/04/08		HUDONG			ITO対応（WEB申込－企業情報入力）
*	3.0		2010/04/27		HUDONG			ITO対応（WEB申込－物件情報入力）
*	4.0		2010/05/25		HUDONG			ITO対応（WEB申込－20100525変更）
*	5.0		2010/06/15		HUDONG			ITO対応（WEBサービス－実装UNT002）
*	6.0		2011/06/14		HUDONG			SBK[0008200008](SECONDWeb申込み電話番号バリデーションチェック追加対応)
*	7.0		2012/04/18		HUDONG			「漢字・カナ」住所入力の対応
*	8.0		2012/06/22		HUDONG			TDB引用（WEBサービス－実装）
*	9.0		2012/07/12		HUDONG			WEB申込-名称入力のチェック強化対応
*	10.0	2013/01/21		SUNJIAYANG		サーバのチェックメッセジー内容表示位置調整
*	11.0	2013/11/21		SUNJIAYANG		S0130039 TDB引用時名称にスペースがある場合の不具合対応
*	12.0	2015/08/10		ShanYi			WebService
*	12.1	2017/01/16		DONGZHENGANG	SECOND_法人情報検索機能追加
**/
public class A027ServiceImpl extends BaseBusinessServiceImpl implements A027Service {

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	private String className = getClass().getName();
	
	private static final String CHARACTER_ZENKANA_STRING
	= "　！”＃＄％＆’（）＊＋，－．／：；＜＝＞？＠［￥］＾＿｀｛｜｝～。「」、・"
	+ "ヲァィゥェォャュョッーアイウエオカキクケコサシスセソタチツテトナニヌネノ"
	+"ハヒフヘホマミムメモヤユヨラリルレロワン゛゜ガギグゲゴザジズゼゾダヂヅデドバビブベボパピプペポ";
	
	// ADD BY HUDONG 20120712 FOR S0120012 START
	/** 半角カナチェック用文字. */
	private static final String KEINAME_HANKANA
			= " !\"#$%&'()*+,-./0123456789:;<=>?"
			+ "@[\\]^_`"
			+ "{|}~｡｢｣､"
			+ "ｦｧｨｩｪｫｬｭｮｯｰｱｲｳｴｵｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾅﾆﾇﾈﾉ"
			+ "ﾊﾋﾌﾍﾎﾏﾐﾑﾒﾓﾔﾕﾖﾗﾘﾙﾚﾛﾜﾝﾞﾟ";
	// ADD BY HUDONG 20120712 FOR S0120012 END
	
	// MOD BY HUDONG 20100408 FOR ITO START
	private A027Dao a027dao;
	// MOD BY HUDONG 20100408 FOR ITO END
	
	A027VO01 _dataBean = null;
	//Add 20150810 start.
	private WebserviceManager webserviceManager;
	//Add 20150810 end.
	/**
	 * 処理を初期化します
	 * @param a027vo01
	 * @return A027VO01
	 */
	public A027VO01 initAfter(A027VO01 a027vo01) {	
		logger.debug("going into " + className + ".initAfter");
				
		a027vo01 = this.trimCompanyData(a027vo01);
		
		a027vo01 = this.checkError(a027vo01);
		
		a027vo01 = this.convertDataSet(a027vo01);
		
		logger.debug("going out " + className + ".initAfter");
		return a027vo01;
	}
	
	/**
	 * 
	 * @param a027vo01
	 * @return
	 */
	public  A027VO01 trimCompanyData(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".trimCompanyData");
		
		//法人名（会社名）
		a027vo01.setKeiNam_N(StringUtil.nullToBlank(a027vo01.getKeiNam_N()));
		//法人名（ﾌﾘｶﾞﾅ）
		a027vo01.setKeiNam(PcToAcosUtility.pcToAcosHan2(StringUtil.nullToBlank(a027vo01.getKeiNam())));
		//代表電話番号1
		a027vo01.setKeiTelNo1(StringUtil.nullToBlank(a027vo01.getKeiTelNo1()));
		//代表電話番号2
		a027vo01.setKeiTelNo2(StringUtil.nullToBlank(a027vo01.getKeiTelNo2()));
		//代表電話番号3
		a027vo01.setKeiTelNo3(StringUtil.nullToBlank(a027vo01.getKeiTelNo3()));
		//郵便番号1
		a027vo01.setZipNo1(StringUtil.nullToBlank(a027vo01.getZipNo1()));
		//郵便番号2
		a027vo01.setZipNo2(StringUtil.nullToBlank(a027vo01.getZipNo2()));
		// MOD BY HUDONG FOR 「漢字・カナ」住所入力の対応 START
		//住所1
		a027vo01.setKeiJuSho_N1(nvlTrimBlank(a027vo01.getKeiJuSho_N1()));
		//住所2
		a027vo01.setKeiJuSho_N2(nvlTrimBlank(a027vo01.getKeiJuSho_N2()));
		//住所3
		a027vo01.setKeiJuSho_N3(nvlTrimBlank(a027vo01.getKeiJuSho_N3()));
		//住所(ﾌﾘｶﾅ)1
		a027vo01.setKeiJuSho1(PcToAcosUtility.pcToAcosHan2(nvlTrimBlank(a027vo01.getKeiJuSho1())));
		//住所(ﾌﾘｶﾅ)2
		a027vo01.setKeiJuSho2(PcToAcosUtility.pcToAcosHan2(nvlTrimBlank(a027vo01.getKeiJuSho2())));
		//住所(ﾌﾘｶﾅ)3
		a027vo01.setKeiJuSho3(PcToAcosUtility.pcToAcosHan2(nvlTrimBlank(a027vo01.getKeiJuSho3())));
		// MOD BY HUDONG FOR 「漢字・カナ」住所入力の対応 END
		//設立年月1
		a027vo01.setSetSuYmd_Year(StringUtil.nullToBlank(a027vo01.getSetSuYmd_Year()));
		//設立年月2
		a027vo01.setSetSuYmd_Month(StringUtil.nullToBlank(a027vo01.getSetSuYmd_Month()));
		//資本金
		a027vo01.setShiHonKin(StringUtil.nullToBlank(a027vo01.getShiHonKin()));
		//年商
		a027vo01.setNenSho(StringUtil.nullToBlank(a027vo01.getNenSho()));
		//代表者（漢字）1
		a027vo01.setDaiNam_N1(StringUtil.nullToBlank(a027vo01.getDaiNam_N1()));
		//代表者（漢字）2
		a027vo01.setDaiNam_N2(StringUtil.nullToBlank(a027vo01.getDaiNam_N2()));
		//代表者（ﾌﾘｶﾞﾅ）1
		a027vo01.setDaiNam1(PcToAcosUtility.pcToAcosHan2(StringUtil.nullToBlank(a027vo01.getDaiNam1())));
		//代表者（ﾌﾘｶﾞﾅ）2
		a027vo01.setDaiNam2(PcToAcosUtility.pcToAcosHan2(StringUtil.nullToBlank(a027vo01.getDaiNam2())));
		//ご担当者部署名
		a027vo01.setStrTanCd(StringUtil.nullToBlank(a027vo01.getStrTanCd()));
		//ご担当者名
		a027vo01.setSteTanNm(StringUtil.nullToBlank(a027vo01.getSteTanNm()));
		
		logger.debug("going into " + className + ".trimCompanyData");
		return a027vo01;		
	}	
	
	/**
	 * 受信結果の処理
	 * @param a027vo01
	 * @return ConcurrentHashMap
	 */
	public A027VO01 getDataFromWebService (A027VO01 a027vo01) {
		logger.debug("going into " + className + ".getDataFromWebService");
		try {
			// Call Web Service Operation
			//ESBCustomerService service = new ESBCustomerServiceLocator();
			//ESBCustomerPortType port = service.getESBCustomerPortType();
			// パラメータ（取引先ｺｰﾄﾞ）
			String accCd = "";
			accCd = a027vo01.getAcc_cd();
			
//			// ESB接続情報をセットする。
//	        Stub stub = (Stub)service.getESBCustomerPortType();
//	        // ユーザ
//	        stub.setUsername(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ESB_WEBSERVICE_USER));
//	        // パスワード
//	        stub.setPassword(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ESB_WEBSERVICE_PWD));
//	        port = (ESBCustomerPortType)stub;			
			// WebServiceを呼び出す
			boolean flag = webserviceManager.custInq(accCd);//TODO
			if (!flag) {
				// CDBから取引先情報は取得できない
				if (webserviceManager.getExceptionList() != null && webserviceManager.getExceptionList().size() > 0) {
					List<EIWSExceptionType>  arrEIWSExceptionType=webserviceManager.getExceptionList();
					for (int i = 0; i < arrEIWSExceptionType.size(); i++) {
						EIWSExceptionType objException = arrEIWSExceptionType.get(i);
						// WebServiceから異常IDを取得する。
						String wsExceptionID = objException.getID();
						// 業務異常が発生する場合
						if ("CDB-050-0010".equals(wsExceptionID) || "CDB-050-0020".equals(wsExceptionID) || "CDB-050-0030".equals(wsExceptionID) || "CDB-050-0040".equals(wsExceptionID)) {
							logger.debug("Webサービス異常 >>" + wsExceptionID + " >> "+objException.getMessage());
							// 企業情報入力画面に戻る。						
							a027vo01.setErrFlag("9");
							
						// システムエラー発生する場合						
						} else {
							logger.debug("Webサービス異常 >>" + wsExceptionID + " >> "+objException.getMessage());
							// WEBサービス異常画面に遷移する。
							a027vo01.setErrFlag("1");
							break;						
						}
					}		
				}

			}
			//CustInqOutType outResult = port.custInq(accCd);
			CustInqOutType outResult=null;
			if (flag) {
				outResult = (CustInqOutType) webserviceManager.getResult();
				this.logger.debug("outResult >＞　"+outResult);
				if (null != outResult) {
					if (logger.isDebugEnabled()) {
						logger.debug("取引先コード >> " + outResult.getAccCd());
						logger.debug("法人呼称区分 >> " + outResult.getCorporationCd());
						logger.debug("法人呼称前後区分 >> " + outResult.getCaType());
						logger.debug("契約者名（カナ） >> " + outResult.getAccNameKana());
						logger.debug("契約者名（漢字） >> " + outResult.getAccName());
						logger.debug("契約者郵便番号 >> " + outResult.getZip());
						logger.debug("市区コード >> " + outResult.getMunicipalityCd());
						// ADD BY HUDONG FOR 「漢字・カナ」住所入力の対応 START
						logger.debug("契約者住所(都県漢字) >> " + outResult.getPftsName()) ;
						// ADD BY HUDONG FOR 「漢字・カナ」住所入力の対応 END
						logger.debug("契約者住所 >> " + outResult.getCityName()) ;
						logger.debug("契約者住所 >> " + outResult.getStreetAddress());
						// ADD BY HUDONG FOR 「漢字・カナ」住所入力の対応 START
						logger.debug("契約者住所(都県カナ) >> " + outResult.getPftsNameKana()) ;
						// ADD BY HUDONG FOR 「漢字・カナ」住所入力の対応 END
						logger.debug("契約者住所カナ >> " + outResult.getCityNameKana());
						logger.debug("契約者住所カナ >> " + outResult.getStreetAddressKana());
						logger.debug("契約者電話番号 >> " + outResult.getMainTel());
						logger.debug("取引先電話番号 >> " + outResult.getAccTel());
						logger.debug("設立年月日 >> " + outResult.getFoundedYm());
						logger.debug("資本金 >> " + outResult.getCapital());
						logger.debug("年商 >> " + outResult.getAnnualSales());
						logger.debug("旧顧客番号 >> " + outResult.getOldCustomerCd());
						logger.debug("担当部署名（漢字） >> " + outResult.getRegistrationDeptName());
						logger.debug("請求先部課名　漢字 >> " + outResult.getBillingDeptName());
					}
				
					//取引先コード
					a027vo01.setAcc_cd(StringUtil.nullToBlank(outResult.getAccCd()));
					
					//法人呼称区分
					a027vo01.setHiKoKbn(StringUtil.nullToBlank(outResult.getCorporationCd()));			
					
					//法人呼称前後区分
					a027vo01.setHoKoZgKbn(StringUtil.nullToBlank(outResult.getCaType()));
					
					//契約者名（カナ）
					a027vo01.setKeiNam(StringUtil.nullToBlank(outResult.getAccNameKana()));
					
					//契約者名（漢字）
					a027vo01.setKeiNam_N(StringUtil.nullToBlank(outResult.getAccName()));
				
					//契約者郵便番号
					 a027vo01.setZipNo(StringUtil.nullToBlank(outResult.getZip()));
				
					//市区コード
					 a027vo01.setShikucd(StringUtil.nullToBlank(outResult.getMunicipalityCd()));
				 
					// MOD BY HUDONG FOR 「漢字・カナ」住所入力の対応 START
					//契約者住所 (都県漢字＋市区漢字)
					 a027vo01.setKeiJuSho_N1(StringUtil.nullToBlank(outResult.getPftsName()+outResult.getCityName()));
					// MOD BY HUDONG FOR 「漢字・カナ」住所入力の対応 END

					//契約者住所 (以下名漢字)
					 a027vo01.setKeiJuSho_N2(StringUtil.nullToBlank(outResult.getStreetAddress()));
				 
					 a027vo01.setKeiJuSho_N3("");
					 //取引先電話番号
					 a027vo01.setTorihikisakiTelNo(outResult.getAccTel());
				 
					// MOD BY HUDONG FOR 「漢字・カナ」住所入力の対応 START
					//契約者住所カナ (都県カナ＋市区カナ)
					 a027vo01.setKeiJuSho1(StringUtil.nullToBlank(outResult.getPftsNameKana()+" "+outResult.getCityNameKana()));
					 // MOD BY HUDONG FOR 「漢字・カナ」住所入力の対応 END
				 
					//契約者住所カナ (以下名カナ)
					 a027vo01.setKeiJuSho2(StringUtil.nullToBlank(outResult.getStreetAddressKana()));
				 
					 a027vo01.setKeiJuSho3("");
				 
					//契約者電話番号
					 //Modify By Yangyi 20150704 start.
					 //a027vo01.setKeiTelNo(StringUtil.nullToBlank(outResult.getMain_tel()));
					 a027vo01.setKeiTelNo(StringUtil.nullToBlank(outResult.getAccTel()));
					//Modify By Yangyi 20150704 end.
				 
					//設立年月日
					 a027vo01.setSetSuDate(StringUtil.nullToBlank(outResult.getFoundedYm()));
				 
					 //業種
					 a027vo01.setIndustry(StringUtil.nullToBlank(outResult.getMainIndustryType()));

					 //TDB Code
					 a027vo01.setEmploymentTdbCd(StringUtil.nullToBlank(outResult.getEmploymentTdbCd()));
				 
					 //請求先部課名　漢字
					 a027vo01.setBillingDeptName(StringUtil.nullToBlank(outResult.getBillingDeptName()));
				 
					//資本金
				    String shiHonKin = StringUtil.nullToBlank(String.valueOf(outResult.getCapital()));
				    if (shiHonKin.length() > 0) {
				    	if (shiHonKin.indexOf("+") >= 0 || shiHonKin.indexOf("-") >= 0) {
				    		shiHonKin = shiHonKin.substring(1, shiHonKin.length());
				    	}
				    }
				    shiHonKin = shiHonKin.trim();
				    // 「0」の場合はブランクに変更
				    if ("0".equals(shiHonKin)) {
				    	shiHonKin = "";
				    }
				    a027vo01.setShiHonKin(shiHonKin);
				 
					//年商
				    String nenSho = StringUtil.nullToBlank(String.valueOf(outResult.getAnnualSales()));
				    if (nenSho.length() > 0) {
				    	if (nenSho.indexOf("+") >= 0 || nenSho.indexOf("-") >= 0) {
				    		nenSho = nenSho.substring(1, nenSho.length());
				    	}
				    }
				    nenSho = nenSho.trim();
				    // 「0」の場合はブランクに変更
				    if ("0".equals(nenSho)) {
				    	nenSho = "";
				    }
				    a027vo01.setNenSho(nenSho);
			    
					//旧顧客番号
				    a027vo01.setKokno(StringUtil.nullToBlank(outResult.getOldCustomerCd()));
				    
				    //Zhang jingnan 2016.07.06 Start 営業支援経由で、満了予定契約⇒審査申込登録時、契約者の部署名が当社部署名でセットされている.
				    //担当部署名（漢字）
				    //a027vo01.setStrTanCd(outResult.getRegistrationDeptName());
				    a027vo01.setStrTanCd(outResult.getBillingDeptName());
				    //Zhang jingnan 2016.07.06 End 営業支援経由で、満了予定契約⇒審査申込登録時、契約者の部署名が当社部署名でセットされている.				    	
				    
				    // 郵便番号
				    this.cvtZipno(a027vo01);																									
					// 電話番号
					this.cvtHonTelNo(a027vo01);											
					// 設立年月
					this.cvtSetsuYmd(a027vo01);	
				}		
			}
		} catch (Exception e) {
			/*// CDBから取引先情報は取得できない
			if (e instanceof EIWSExceptionsType) {
				EIWSExceptionType[] arrEIWSExceptionType = ((EIWSExceptionsType)e).getEIWSException();
				for (int i = 0; i < arrEIWSExceptionType.length; i++) {
					EIWSExceptionType objException = arrEIWSExceptionType[i];
					// WebServiceから異常IDを取得する。
					String wsExceptionID = objException.getID();
					
					// 業務異常が発生する場合
					if ("CDB-050-0010".equals(wsExceptionID) || "CDB-050-0020".equals(wsExceptionID) || "CDB-050-0030".equals(wsExceptionID) || "CDB-050-0040".equals(wsExceptionID)) {
						logger.debug("Webサービス異常 >>" + wsExceptionID + " >> "+objException.getMessage());
						// 企業情報入力画面に戻る。						
						a027vo01.setErrFlag("9");
						
					// システムエラー発生する場合						
					} else {
						logger.debug("Webサービス異常 >>" + wsExceptionID + " >> "+objException.getMessage());
						// WEBサービス異常画面に遷移する。
						a027vo01.setErrFlag("1");
						break;						
					}
				}				
			} else {*/
				// 既契約の取引先情報をクリアする
				e.printStackTrace();
				logger.debug("Webサービス異常 >> "+e);
				this.clearDataWhenErr(a027vo01);
				a027vo01.setErrFlag("1");				
			//}

			//addBusinessMessage(MessageConstant.ERR020, new String[]{SystemConstant.WEB_SERVICE_UNT002});
		}
		logger.debug("going out " + className + ".getDataFromWebService");
		return a027vo01;	
	}
	
	/**
	 * 
	 * @param a027vo01
	 * @return
	 */
	private A027VO01 clearDataWhenErr(A027VO01 a027vo01) {
		
		//拡張領域
		//取引先コード
		a027vo01.setAcc_cd("");
	    //法人呼称区分
	    a027vo01.setHiKoKbn("");
	    //法人呼称前後区分
	    a027vo01.setHoKoZgKbn("");
	    //契約者名（カナ）
	    a027vo01.setKeiNam("");
	    //契約者名（漢字）
	    a027vo01.setKeiNam_N("");
	    //担当部署名（漢字）
	    a027vo01.setStrTanCd("");
	    //契約者郵便番号
	    a027vo01.setZipNo1("");
		a027vo01.setZipNo2("");	    
		//市区コード
		a027vo01.setShikucd("");
		
	    //契約者住所
		a027vo01.setKeiJuSho_N1("");
		a027vo01.setKeiJuSho_N2("");
		a027vo01.setKeiJuSho_N3("");
		a027vo01.setKeiJuSho_N("");	
		
		//契約者住所
		a027vo01.setKeiJuSho1("");
		a027vo01.setKeiJuSho2("");
		a027vo01.setKeiJuSho3("");
		a027vo01.setKeiJuSho("");
	    
	    //契約者電話番号
	    a027vo01.setKeiTelNo("");
	    a027vo01.setKeiTelNo1("");
		a027vo01.setKeiTelNo2("");
		a027vo01.setKeiTelNo3("");
	    //設立年月
	    a027vo01.setSetSuDate("");
	    a027vo01.setSetSuYmd("");
		a027vo01.setSetSuYmd_Year("");
		a027vo01.setSetSuYmd_Month("");
	    //資本金
	    a027vo01.setShiHonKin("0");
	    //年商
	    a027vo01.setNenSho("0");
	    //旧顧客番号
	    a027vo01.setKokno("");
	    
	    return a027vo01;
	}
	
	/**
	 * 郵便番号より郵便番号１、郵便番号２を設定する.
	 * @param a027vo01
	 */
	private void cvtZipno(A027VO01 a027vo01) {
		String zipNo = a027vo01.getZipNo();
		if (zipNo != null && zipNo.length() == 7) {
			a027vo01.setZipNo1(zipNo.substring(0, 3));
			a027vo01.setZipNo2(zipNo.substring(3, 7));
		}
	}
	
	/**
	 * 本社代表ＴＥＬより本社代表ＴＥＬ１～３を設定する.
	 * @param a027vo01
	 */
	public void cvtHonTelNo(A027VO01 a027vo01) {
		String keiTelNo = a027vo01.getKeiTelNo();
		keiTelNo = StringUtility.replace(keiTelNo, "-", " ");
		String keiTelNo1 = "";	 
		String keiTelNo2 = "";	
		String keiTelNo3 = "";	
		
		int n1 = keiTelNo.indexOf(' ');
		int n2 = keiTelNo.indexOf(' ', n1 + 1);
		if (n1 >= 0) {
			keiTelNo1 = keiTelNo.substring(0, n1);

			if (n2 >= 0) {
				keiTelNo2 = keiTelNo.substring(n1 + 1, n2);
				keiTelNo3 = keiTelNo.substring(n2 + 1, keiTelNo.length());
			} else {
				keiTelNo2 = keiTelNo.substring(n1 + 1, keiTelNo.length());
			}
		} else {
			keiTelNo1 = keiTelNo;
		}
		
		a027vo01.setKeiTelNo1(keiTelNo1);
		a027vo01.setKeiTelNo2(keiTelNo2);
		a027vo01.setKeiTelNo3(keiTelNo3);
	}
	
	/**
	 * 設立年月より
	 * 設立年月　年号、設立年月　年、設立年月　月を設定する.
	 * @param a027vo01
	 */
	public void cvtSetsuYmd(A027VO01 a027vo01) {
		
		// 設立年月はヌルまたは不整合の場合、フォーマットを避ける
		if (a027vo01.getSetSuDate() == null || (a027vo01.getSetSuDate().trim()).length() != 6) {
			return;
		}
		
		//設立年月の和暦変換
		String setSuDate = DateUtil.chgSeirekiToWareki(a027vo01.getSetSuDate()+"01").replace("/", "");	
		if (setSuDate != null && setSuDate.length() >= 5) {
			a027vo01.setSetSuYmd(setSuDate.substring(0, 1));
			a027vo01.setSetSuYmd_Year(setSuDate.substring(1, 3));
			a027vo01.setSetSuYmd_Month(setSuDate.substring(3, 5));
		}
	}

	// MOD BY HUDONG 20100408 FOR ITO START
	/**
	 * <p>郵便番号によって住所を探します</p>
	 * 
	 * @param a027vo01
	 * @return A027VO01
	 */
	public A027VO01 getAddrList(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".getAddrList");
		A027VO02 addrBean = new A027VO02();
		// MOD BY HUDONG 20100427 FOR ITO START
		// 物件情報登録画面で住所検索を呼び出す
		if ("A028".equals(a027vo01.getSelJuShoFlg())) {
			// 設置先郵便番号は検索条件に格納する。
			addrBean.setAnkZip(a027vo01.getSechizipNo1() + a027vo01.getSechizipNo2());
		// 企業情報登録画面で住所検索を呼び出す
		} else {
			// 郵便番号は検索条件に格納する。
			addrBean.setAnkZip(a027vo01.getZipNo1() + a027vo01.getZipNo2());
		}
		// MOD BY HUDONG 20100427 FOR ITO END
		
		// 住所情報を検索しだす。
		List addrList = a027dao.getAddrList(addrBean);
		
		// 住所情報は存在する
		if (addrList != null && addrList.size() > 0) {
			
			// 町域漢字地名の文字化け対処
			Iterator it = addrList.iterator();
			while (it.hasNext()) {
				A027VO02 obj = (A027VO02)it.next();
				obj.setKnjMckanji(StringUtility.formatKnjMckanji(obj.getKnjMckanji()));								
			}			
			
			// 単一住所を探し当たる
			if (addrList.size() == 1) {
				// 住所情報を取得
				addrBean = (A027VO02)addrList.get(0);
				// 住所情報を企業情報に反映
				a027vo01.convertAddr(addrBean);
				// 住所子検索は不要
				a027vo01.setIsPopWIn("0");
			// 複数の住所を探し当たる
			} else {
				// 住所子検索は必要
				a027vo01.setIsPopWIn("1");
				//　検索結果はVO01に格納
				a027vo01.setAddrList(addrList);
			}
			//　検索結果はVO01に格納
			a027vo01.setAddrList(addrList);
			a027vo01.setIsAlertNoFind("0");
		// 住所情報は存在しない			
		} else {
			a027vo01.setIsPopWIn("1");
			a027vo01.setIsAlertNoFind("1");
		}
		
		logger.debug("going out " + className + ".getAddrList");
		return a027vo01;
	}	
	// MOD BY HUDONG 20100408 FOR ITO END
	
	/**
	 * 入力チェック.<br>
	 * 複数入力項目の桁数チェック<br>
	 * 　・代表電話番号<br>
	 * 　・住所<br>
	 * 　・代表者（ﾌﾘｶﾞﾅ）<br>
	 * 　・代表者（漢字）<br>
	 * 日付整合性チェック<br>
	 * 　・設立年月<br>
	 * ｶﾅチェック<br>
	 * 　・法人名フリガナ<br>
	 * 　・代表者（ﾌﾘｶﾞﾅ）
	 */
	public A027VO01 checkError(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".checkError");
		
		String flag = "0";
		a027vo01.setErrFlag(flag);
		_dataBean = a027vo01;
		boolean step = true;
		boolean isDate = true;
		String strCvt = "";
		String strCheckedStr = "";
		String strCheckedStr1 = "";
		String strCheckedStr2 = "";
		
		
		//必須入力項目
		if ("0".equals(flag)) {
			//申込形態は必須入力項目です。
			if(_dataBean.getStateSelect().equals("") || _dataBean.getStateSelect().equals("0")){
				addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_WEBMOUKEI});
				flag = "1";
			}
			
			//法人呼称 は必須入力項目です。
			//MOD BY HUDONG 20120622 FOR TDB引用 START
			//帝国データバンク引用」を選択した場合」
			//MOD BY CUIHAO FOR TDB引用機能追加 START
			//MOD BY DONGZHENGANG FOR AMLプロセス 20170116 START
			//if ("2".equals(_dataBean.getAnkwebmouniu())) {
			if ("2".equals(_dataBean.getAnkwebmouniu()) || ("6".equals(_dataBean.getAnkwebmouniu()))) {
			//MOD BY DONGZHENGANG FOR AMLプロセス 20170116 END

				strCheckedStr1 = _dataBean.getHiKoKbnHidden(); // 法人呼称Hidden
				strCheckedStr2 = _dataBean.getHoKoZgKbn(); // 呼称（前・後）Hidden
				_dataBean.setHiKoKbn(_dataBean.getHiKoKbnHidden());

				// 法人呼称と呼称（前・後）は必須入力項目です。
				/*if (strCheckedStr1 != null && strCheckedStr2 != null) {
					if ("0".equals(strCheckedStr1)
							|| "".equals(strCheckedStr2.trim())) {
						addBusinessMessage(MessageConstant.ERR067);
						addBusinessMessage(MessageConstant.ERR068);
						flag = "1";
					}
				} else {
					addBusinessMessage(MessageConstant.ERR067);
					addBusinessMessage(MessageConstant.ERR068);
					flag = "1";
				}*/

				//ADD BY DONGZHENGANG FOR AMLプロセス 20170116 START
				if ("6".equals(_dataBean.getAnkwebmouniu())){
					// 法人呼称
					_dataBean.setHiKoKbn(a027vo01.getHiKoKbnHiddenS());
					_dataBean.setIsInputTelFromTSRSearch(a027vo01.getIsInputTelFromTSRSearch());
				}
				//ADD BY DONGZHENGANG FOR AMLプロセス 20170116 END
				// 帝国データバンク引用をチェックされた以外の場合
			} else {
				// MOD BY CUIHAO FOR TDB引用機能追加 END

				// 法人呼称 は必須入力項目です。
				strCheckedStr = _dataBean.getHiKoKbn();
				// MOD BY HUDONG 20120622 FOR TDB引用 END
				if (strCheckedStr != null) {
					if ("0".equals(strCheckedStr)) {
						addBusinessMessage(MessageConstant.ERR088,
								new String[] { SystemConstant.STRMSG_HiKOKBN },SystemConstant.Error_HiKOKBN);
						flag = "1";
					}
				}
			}
			//ADD BY HUDONG 20120622 FOR TDB引用 END
			
			//法人名（会社名） は必須入力項目です。
			strCheckedStr = _dataBean.getKeiNam_N();
			if(strCheckedStr!=null) {
				if("".equals(strCheckedStr.trim())) {
					addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_KYKKEINAM_N},SystemConstant.Error_KYKKEINAM_N);
					flag = "1";
				}			
			} else {
				addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_KYKKEINAM_N},SystemConstant.Error_KYKKEINAM_N);
				flag = "1";
			}
			
			//法人名(ﾌﾘｶﾞﾅ) は必須入力項目です。
			//MOD BY HUDONG 20120622 FOR TDB引用 START
			//帝国データバンク引用の場合、チェックしない。
			if (!"2".equals(_dataBean.getAnkwebmouniu())) {
				strCheckedStr = _dataBean.getKeiNam();
				if(strCheckedStr!=null) {
					if("".equals(strCheckedStr.trim())) {
						addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_KYKKEINAM},SystemConstant.Error_KYKKEINAM);
						flag = "1";
					}			
				} else {
					addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_KYKKEINAM},SystemConstant.Error_KYKKEINAM);
					flag = "1";
				}
			}
			
			//代表電話番号
			if (!"2".equals(_dataBean.getAnkwebmouniu())) {
				//ADD BY HUDONG 20120514 FOR 「漢字・カナ」住所入力の対応 START
				// 市外局番
				strCheckedStr = _dataBean.getKeiTelNo1();
				if (strCheckedStr != null) {
					if("".equals(strCheckedStr.trim())) {
						addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_HONTELNO1},SystemConstant.Error_HONTELNO);
						flag = "1";
					}
				} else {
					addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_HONTELNO1},SystemConstant.Error_HONTELNO);
					flag = "1";
				}
				
				// 市内局番
				strCheckedStr = _dataBean.getKeiTelNo2();
				if (strCheckedStr != null) {
					if("".equals(strCheckedStr.trim())) {
						addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_HONTELNO2},SystemConstant.Error_HONTELNO);
						flag = "1";
					}
				} else {
					addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_HONTELNO2},SystemConstant.Error_HONTELNO);
					flag = "1";
				}
				
				// 加入者番号
				strCheckedStr = _dataBean.getKeiTelNo3();
				if (strCheckedStr != null) {
					if("".equals(strCheckedStr.trim())) {
						addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_HONTELNO3},SystemConstant.Error_HONTELNO);
						flag = "1";
					}
				} else {
					addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_HONTELNO3},SystemConstant.Error_HONTELNO);
					flag = "1";
				}						
				// ADD BY HUDONG 20120514 FOR 「漢字・カナ」住所入力の対応 END
			}
			//MOD BY HUDONG 20120622 FOR TDB引用 END
			
			//郵便番号
			//MOD BY HUDONG 20120622 FOR TDB引用 START
			// MOD BY HUDONG 20100408 FOR ITO START
			if (!"2".equals(_dataBean.getAnkwebmouniu())) {
				if(_dataBean.getZipNo1().equals("") || _dataBean.getZipNo2().equals("")){
					// MOD BY HUDONG 20100408 FOR ITO END
						if(_dataBean.getZipNo1().equals("")){
							addBusinessMessage(MessageConstant.ERR089, new String[]{SystemConstant.STRMSG_ZIPNO1},SystemConstant.Error_ZIPNO);
							flag = "1";				
						}
						if(_dataBean.getZipNo2().equals("")){
							addBusinessMessage(MessageConstant.ERR089, new String[]{SystemConstant.STRMSG_ZIPNO2},SystemConstant.Error_ZIPNO);
							flag = "1";				
						}
					}
			}
			
			// ADD BY HUDONG 20100408 FOR ITO START
			// 市区コードJISはNULL又はスペースの場合（住所検索は行わない）
			if (!"2".equals(_dataBean.getAnkwebmouniu())) {
				if (_dataBean.getShikucd()!=null) {
					if ("".equals(_dataBean.getShikucd().trim())) {
						addBusinessMessage(MessageConstant.ERR094, SystemConstant.Error_KEIJUSHO_N);
						addBusinessMessage(MessageConstant.ERR094, SystemConstant.Error_KEIJUSHO_N2);
						flag = "1";	
					}
				} else {
					addBusinessMessage(MessageConstant.ERR094, SystemConstant.Error_KEIJUSHO_N);
					addBusinessMessage(MessageConstant.ERR094, SystemConstant.Error_KEIJUSHO_N2);
					flag = "1";	
				}
			}
			// ADD BY HUDONG 20100408 FOR ITO END
			//MOD BY HUDONG 20120622 FOR TDB引用 END
			
			// 住所は必須入力項目です。
			if (!"2".equals(_dataBean.getAnkwebmouniu())) {
				strCheckedStr = getKeiJushoN();
				if(strCheckedStr!=null) {
					if("".equals(strCheckedStr.trim())) {
						addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_KJD_N},SystemConstant.Error_KJD_N);
						flag = "1";
					}			
				} else {
					addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_KJD_N},SystemConstant.Error_KJD_N);
					flag = "1";
				}
			}
			//住所(ﾌﾘｶﾅ)は必須入力項目です。
			//MOD BY HUDONG 20120622 FOR TDB引用 START
			// MOD BY ShanYi FOR AMLプロセス 20170204 start
			//if (!"2".equals(_dataBean.getAnkwebmouniu())) {
			if (!"2".equals(_dataBean.getAnkwebmouniu()) && !"6".equals(_dataBean.getAnkwebmouniu())) {
			// MOD BY ShanYi FOR AMLプロセス 20170204 end
				strCheckedStr = getKeiJuSho();
				if(strCheckedStr!=null) {
					if("".equals(strCheckedStr.trim())) {
						addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_KJD},SystemConstant.Error_KJD);
						flag = "1";
					}			
				} else {
					addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_KJD},SystemConstant.Error_KJD);
					flag = "1";
				}
			}
			//MOD BY HUDONG 20120622 FOR TDB引用 END
			
			/* 連結必須チェック */
			//代表者（漢字）
			if(!_dataBean.getDaiNam_N1().equals("") || !_dataBean.getDaiNam_N2().equals("")){
				if(_dataBean.getDaiNam_N1().equals("")){
					addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_DAINAMN_N1});
					flag = "1";
				}
				if(_dataBean.getDaiNam_N2().equals("")){
					addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_DAINAMN_N2});
					flag = "1";
				}
			}
			//代表者（ﾌﾘｶﾞﾅ）
			if(!_dataBean.getDaiNam1().equals("") || !_dataBean.getDaiNam2().equals("")){
				if(_dataBean.getDaiNam1().equals("")){				
					addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_DAINAM1});
					flag = "1";
				}
				if(_dataBean.getDaiNam2().equals("")){
					addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_DAINAM2});
					flag = "1";
				}
			}
			//設立年月
			if(!_dataBean.getSetSuYmd().equals("") || !_dataBean.getSetSuYmd_Year().equals("") || !_dataBean.getSetSuYmd_Month().equals("")){
				if(_dataBean.getSetSuYmd().equals("")){
					addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_SETSUYMD_REK});
					flag = "1";
					isDate = false;
				}
				if(_dataBean.getSetSuYmd_Year().equals("")){
					addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_SETSUYMD_YEAR});
					flag = "1";
					isDate = false;
				}
				if(_dataBean.getSetSuYmd_Month().equals("")){
					addBusinessMessage(MessageConstant.ERR012, new String[]{SystemConstant.STRMSG_SETSUYMD_MONTH});
					flag = "1";	
					isDate = false;
				}
			}
						
		} 
		
		//桁数チェック
		if ("0".equals(flag)) {					
			//法人名(会社名)の桁数チェック
			if (_dataBean.getKeiNam_N().getBytes().length > SystemConstant.MAX_KEINAM_N) {
				addBusinessMessage(MessageConstant.ERR076, new String[]{String.valueOf(SystemConstant.MAX_KEINAM_N / 2)},SystemConstant.Error_KYKKEINAM_N);
				flag = "1";								
			} 
			
			step = true;
			//法人名（ﾌﾘｶﾞﾅ）の桁数チェック
			if (_dataBean.getKeiNam().getBytes().length > SystemConstant.MAX_DAINAM2) {
				addBusinessMessage(MessageConstant.ERR076, new String[]{String.valueOf(SystemConstant.MAX_DAINAM2 / 2)},SystemConstant.Error_KYKKEINAM);
				flag = "1";
				step = false;
			} 
			if (step) {
				//法人名（ﾌﾘｶﾞﾅ）の桁数チェック
				strCvt = PcToAcosUtility.pcToAcos(_dataBean.getKeiNam());
				if (strCvt.getBytes().length > SystemConstant.MAX_DAINAM) {
					addBusinessMessage(MessageConstant.ERR076, new String[]{String.valueOf(SystemConstant.MAX_DAINAM)},SystemConstant.Error_KYKKEINAM);
					flag = "1";				
				}
			}
			step = false;						
			
			//MOD BY HUDONG 20120622 FOR TDB引用 START
			if ("2".equals(_dataBean.getAnkwebmouniu())) {
				//帝国データバンク引用の場合、電話番号をチェックしない。
				step = false;
			} else {
				step = true;
			}
			//MOD BY HUDONG 20120622 FOR TDB引用 END
			// MOD BY HUDONG 20110614 FOR SBK[0008200008](SECONDWeb申込み電話番号バリデーションチェック追加対応) START
			if (step) {

				// ADD BY HUDONG 20120514 FOR (「漢字・カナ」住所入力の対応) START
				String tel = _dataBean.getKeiTelNo1() + "-"
						+ _dataBean.getKeiTelNo2() + "-"
						+ _dataBean.getKeiTelNo3();
				
				// 市外局番が1桁の場合 【市外局番には２桁以上の数字をインプットして下さい】 
				if (!isRightShiGai(tel)) {
					addBusinessMessage(MessageConstant.ERR049,new String[]{SystemConstant.STRMSG_HONTELNO1,SystemConstant.STRMSG_HONTELNO1_MSG},SystemConstant.Error_HONTELNO);
					flag = "1";
				}
				
				// 市内局番が5桁以上の場合 【市内局番には１～４桁の数字をインプットして下さい】
				if (!isRightShiNai(tel)) {
					addBusinessMessage(MessageConstant.ERR049,new String[]{SystemConstant.STRMSG_HONTELNO2,SystemConstant.STRMSG_HONTELNO2_MSG},SystemConstant.Error_HONTELNO);
					flag = "1";
				}
				
				// 加入者番号が4桁以外の場合 【加入者番号には４桁の数字をインプットして下さい】
				if (!isJoinner(tel)) {
					addBusinessMessage(MessageConstant.ERR049,new String[]{SystemConstant.STRMSG_HONTELNO3,SystemConstant.STRMSG_HONTELNO3_MSG},SystemConstant.Error_HONTELNO);
					flag = "1";
				}
				
				// 市外局番が0120の場合 【フリーダイヤルの番号を入力することはできません】
				if (SystemConstant.STRMSG_HONTELNO1_FREE.equals(_dataBean.getKeiTelNo1())) {
					addBusinessMessage(MessageConstant.ERR050,new String[]{SystemConstant.STRMSG_HONTELNO_FREE},SystemConstant.Error_HONTELNO);
					flag = "1";
				}
				// ADD BY HUDONG 20120514 FOR (「漢字・カナ」住所入力の対応) END
				
				//代表電話番号
				// 0X0の場合（携帯）
				if (_dataBean.getKeiTelNo1().getBytes().length > 2
						&& "0".equals(_dataBean.getKeiTelNo1().substring(0, 1))
						&& "0".equals(_dataBean.getKeiTelNo1().substring(2, 3))) {

					// 携帯番号は11桁とする
					if (getHonTelNo().replaceAll(" ", "").getBytes().length != 11) {
						addBusinessMessage(MessageConstant.ERR028,SystemConstant.Error_HONTELNO);
						flag = "1";
					}
					
				// 0X0以外の場合（固定電話）
				} else {
					
					// 電話番号は10桁とする
					if (getHonTelNo().replaceAll(" ", "").getBytes().length != 10) {
						addBusinessMessage(MessageConstant.ERR028,SystemConstant.Error_HONTELNO);
						flag = "1";
					}
				}
			}
			// MOD BY HUDONG 20110614 FOR SBK[0008200008](SECONDWeb申込み電話番号バリデーションチェック追加対応) END
			step = false;
			
			
			
			//郵便番号前
			if (_dataBean.getZipNo1().getBytes().length > SystemConstant.MAX_ZIPNO1) {
				addBusinessMessage(MessageConstant.ERR093, new String[]{SystemConstant.STRMSG_ZIPNO_FT},SystemConstant.Error_ZIPNO);
				flag = "1";					
			}
			
			//郵便番号後
			if (_dataBean.getZipNo2().getBytes().length > SystemConstant.MAX_ZIPNO2) {
				addBusinessMessage(MessageConstant.ERR093, new String[]{SystemConstant.STRMSG_ZIPNO_LF},SystemConstant.Error_ZIPNO);
				flag = "1";					
			}
			
			// 住所
			if (getKeiJushoN().getBytes().length > SystemConstant.MAX_KEIJUSHON ) {
				if (!"2".equals(_dataBean.getAnkwebmouniu())) {
					addBusinessMessage(MessageConstant.ERR076, new String[]{String.valueOf(SystemConstant.MAX_KEIJUSHON / 2)},SystemConstant.Error_KJD_N);
					flag = "1";
				}
			}
			
			//住所(ﾌﾘｶﾅ)
			if (getKeiJuSho().getBytes().length > SystemConstant.MAX_KEIJUSHO) {
				if (!"2".equals(_dataBean.getAnkwebmouniu())) {
					addBusinessMessage(MessageConstant.ERR084, new String[]{ String.valueOf(SystemConstant.MAX_KEIJUSHO / 2)},SystemConstant.Error_KJD);
					flag = "1";
				}
			}
			
			//設立年月_年
			if (_dataBean.getSetSuYmd_Year().getBytes().length > SystemConstant.MAX_SETSUYMD) {
				addBusinessMessage(MessageConstant.ERR045, new String[]{SystemConstant.STRMSG_SETSUYMD, String.valueOf(SystemConstant.MAX_SETSUYMD)});
				flag = "1";	
				isDate = false;
			}
			//設立年月_月
			if (_dataBean.getSetSuYmd_Month().getBytes().length > SystemConstant.MAX_SETSUYMD) {
				addBusinessMessage(MessageConstant.ERR045, new String[]{SystemConstant.STRMSG_SETSUYMD, String.valueOf(SystemConstant.MAX_SETSUYMD)});
				flag = "1";
				isDate = false;
			}
			//資本金
			if (_dataBean.getShiHonKin().getBytes().length > SystemConstant.MAX_SHIHONKIN) {
				addBusinessMessage(MessageConstant.ERR013, new String[]{SystemConstant.STRMSG_SHIHONKIN, String.valueOf(SystemConstant.MAX_SHIHONKIN)});
				flag = "1";					
			}
			//年商
			if (_dataBean.getNenSho().getBytes().length > SystemConstant.MAX_NENSHO) {
				addBusinessMessage(MessageConstant.ERR013, new String[]{SystemConstant.STRMSG_NENSHO, String.valueOf(SystemConstant.MAX_NENSHO)});
				flag = "1";					
			}
			
			step = true;
			// 代表者（ﾌﾘｶﾞﾅ）1
			if (_dataBean.getDaiNam1().getBytes().length > SystemConstant.MAX_DAINAM) {
				addBusinessMessage(MessageConstant.ERR043, new String[]{SystemConstant.STRMSG_DAINAM, String.valueOf(SystemConstant.MAX_DAINAM)});
				flag = "1";	
				step = false;
			}
			//代表者（ﾌﾘｶﾞﾅ）2
			if (_dataBean.getDaiNam2().getBytes().length > SystemConstant.MAX_DAINAM) {
				addBusinessMessage(MessageConstant.ERR043, new String[]{SystemConstant.STRMSG_DAINAM, String.valueOf(SystemConstant.MAX_DAINAM)});
				flag = "1";	
				step = false;
			}
			if (step) {
				//代表者（ﾌﾘｶﾞﾅ）
				if (getDaiNam().getBytes().length > SystemConstant.MAX_DAINAMN) {
					addBusinessMessage(MessageConstant.ERR014, new String[]{SystemConstant.STRMSG_DAINAM, String.valueOf(SystemConstant.MAX_DAINAMN / 2 - 1)});
					flag = "1";
				}
				//代表者（ﾌﾘｶﾞﾅ）
				strCvt = PcToAcosUtility.pcToAcos(getDaiNam());
				if (strCvt.getBytes().length > SystemConstant.MAX_DAINAM) {
					addBusinessMessage(MessageConstant.ERR018, new String[]{SystemConstant.STRMSG_DAINAM, String.valueOf(SystemConstant.MAX_DAINAM - 1)});
					flag = "1";	
				}
			}
			step = false;
			
			// 代表者（漢字）1
			if (_dataBean.getDaiNam_N1().getBytes().length > SystemConstant.MAX_DAINAMN) {
				addBusinessMessage(MessageConstant.ERR014, new String[]{SystemConstant.STRMSG_DAINAMN, String.valueOf(SystemConstant.MAX_DAINAMN / 2 - 1)});
				flag = "1";	
			}
			//代表者（漢字）2
			if (_dataBean.getDaiNam_N2().getBytes().length > SystemConstant.MAX_DAINAMN) {
				addBusinessMessage(MessageConstant.ERR014, new String[]{SystemConstant.STRMSG_DAINAMN, String.valueOf(SystemConstant.MAX_DAINAMN / 2 - 1)});
				flag = "1";	
			}
			//代表者（漢字）
			if (getDainamN().getBytes().length > SystemConstant.MAX_DAINAMN) {
				addBusinessMessage(MessageConstant.ERR014, new String[]{SystemConstant.STRMSG_DAINAMN, String.valueOf(SystemConstant.MAX_DAINAMN / 2 - 1)});
				flag = "1";				
			}
			//ご担当者部署名
			if (_dataBean.getStrTanCd().getBytes().length > SystemConstant.MAX_STRTANCD) {
				addBusinessMessage(MessageConstant.ERR014, new String[]{SystemConstant.STRMSG_STRTANCD, String.valueOf(SystemConstant.MAX_STRTANCD/2)});
				flag = "1";	
			}
			//ご担当者部署名
			if (_dataBean.getSteTanNm().getBytes().length > SystemConstant.MAX_STETANNM) {
				addBusinessMessage(MessageConstant.ERR014, new String[]{SystemConstant.STRMSG_STETANNM, String.valueOf(SystemConstant.MAX_STETANNM/2)});
				flag = "1";	
			}
		}
		int  ret = -1;	//FindBug 対応　chenxf 2009/09/15
		//全角文字チェック
		if ("0".equals(flag)) {
			
			//法人名(会社名)の全角文字チェック
//			if (!CheckUtility.chk2ByteStr(_dataBean.getKeiNam_N())) {
			if (!StringCheck.isANKCheck2(_dataBean.getKeiNam_N())) {			//　chenxf 2009/7/9 mod　メソッド実装位置変更
				addBusinessMessage(MessageConstant.ERR090, SystemConstant.Error_KYKKEINAM_N);
				flag = "1";	
			}
			/*else{
//				if (!isUseable(_dataBean.getKeiNam_N(), SystemConstant.STRMSG_KEINAM_N)) {	//FindBug 対応　chenxf 2009/09/15
				ret = PcToAcosUtility.isUseable(_dataBean.getKeiNam_N(), SystemConstant.STRMSG_KEINAM_N);
				if (ret >= 0 ) {
					addBusinessMessage(MessageConstant.ERR017, new String[]{SystemConstant.STRMSG_KEINAM_N, _dataBean.getKeiNam_N().substring(ret, ret + 1)});
					flag = "1";
				}			
			}*/
			
			// ADD BY HUDONG 20120712 FOR S0120012 START
			//法人名フリガナのｶﾅチェック
//			if (!checkZenKanaCharacter(_dataBean.getKeiNam(), SystemConstant.STRMSG_KEINAM)) {
			strCheckedStr = _dataBean.getKeiNam();
			// 法人名カナは半角ナガグロ「･」はエラーとする。
			// 法人名カナに英字が1文字でも存在する場合はエラーとする。
			if (!isRightKeiNam(strCheckedStr,KEINAME_HANKANA)){ // MOD BY HUDONG 20100413 FOR ITO
				addBusinessMessage(MessageConstant.ERR090, SystemConstant.Error_KYKKEINAM);
				flag ="1";
			}
			// ADD BY HUDONG 20120712 FOR S0120012 END
			
			step = true;
			//代表電話番号1
			strCheckedStr = _dataBean.getKeiTelNo1();
//			if (!"".equals(strCheckedStr) && !chkHankakuSuuji(strCheckedStr.replaceAll(" ", ""))) {
			if (!"".equals(strCheckedStr) && !StringCheck.isNumberCheck(strCheckedStr.replaceAll(" ", ""))) {//共通化対応　Mod chenxf 2009/10/15
				addBusinessMessage(MessageConstant.ERR044, new String[]{SystemConstant.STRMSG_HONTELNO1},SystemConstant.Error_HONTELNO);
				flag = "1";	
				step = false;
			}
			//代表電話番号2
			strCheckedStr = _dataBean.getKeiTelNo2();
//			if (!"".equals(strCheckedStr) && !chkHankakuSuuji(strCheckedStr.replaceAll(" ", ""))) {
			if (!"".equals(strCheckedStr) && !StringCheck.isNumberCheck(strCheckedStr.replaceAll(" ", ""))) {//共通化対応　Mod chenxf 2009/10/15
				addBusinessMessage(MessageConstant.ERR044, new String[]{SystemConstant.STRMSG_HONTELNO2},SystemConstant.Error_HONTELNO);
				flag = "1";	
				step = false;
			}
			//代表電話番号3
			strCheckedStr = _dataBean.getKeiTelNo3();
//			if (!"".equals(strCheckedStr) && !chkHankakuSuuji(strCheckedStr.replaceAll(" ", ""))) {
			if (!"".equals(strCheckedStr) && !StringCheck.isNumberCheck(strCheckedStr.replaceAll(" ", ""))) {//共通化対応　Mod chenxf 2009/10/15
				addBusinessMessage(MessageConstant.ERR044, new String[]{SystemConstant.STRMSG_HONTELNO3},SystemConstant.Error_HONTELNO);
				flag = "1";	
				step = false;
			}
			//代表電話番号
			if (step) {
				strCheckedStr = getHonTelNo();
//				if (!"".equals(strCheckedStr) && !chkHankakuSuuji(strCheckedStr.replaceAll(" ", ""))) {
				if (!"".equals(strCheckedStr) && !StringCheck.isNumberCheck(strCheckedStr.replaceAll(" ", ""))) {//共通化対応　Mod chenxf 2009/10/15
					addBusinessMessage(MessageConstant.ERR044, new String[]{SystemConstant.STRMSG_HONTELNO},SystemConstant.Error_HONTELNO);
					flag = "1";	
				}
			}
			step = false;
			
			//郵便番号1 
			strCheckedStr = _dataBean.getZipNo1();
//			if (!"".equals(strCheckedStr) && !chkHankakuSuuji(strCheckedStr.replaceAll(" ", ""))) {
			if (!"".equals(strCheckedStr) && !StringCheck.isNumberCheck(strCheckedStr.replaceAll(" ", ""))) {//共通化対応　Mod chenxf 2009/10/15
				addBusinessMessage(MessageConstant.ERR044, new String[]{SystemConstant.STRMSG_ZIPNO1},SystemConstant.Error_ZIPNO);
				flag = "1";	
			}
			//郵便番号2 
			strCheckedStr = _dataBean.getZipNo2();
//			if (!"".equals(strCheckedStr) && !chkHankakuSuuji(strCheckedStr.replaceAll(" ", ""))) {
			if (!"".equals(strCheckedStr) && !StringCheck.isNumberCheck(strCheckedStr.replaceAll(" ", ""))) {//共通化対応　Mod chenxf 2009/10/15
				addBusinessMessage(MessageConstant.ERR044, new String[]{SystemConstant.STRMSG_ZIPNO2},SystemConstant.Error_ZIPNO);
				flag = "1";	
			}
			
			//住所
//			if (!CheckUtility.chk2ByteStr(getKeiJushoN())) {
			if (!StringCheck.isANKCheck2(getKeiJushoN())) {			//　chenxf 2009/7/9 mod　メソッド実装位置変更
				addBusinessMessage(MessageConstant.ERR090, SystemConstant.Error_KJD_N);
				flag = "1";	
			}
			/*else{
//				if (!isUseable(_dataBean.getKeiJuSho_N(), SystemConstant.STRMSG_KEIJUSHON)) {	//FindBug 対応　chenxf 2009/09/15
				ret = PcToAcosUtility.isUseable(_dataBean.getKeiJuSho_N(), SystemConstant.STRMSG_KEIJUSHON);
				if (ret >= 0 ) {
					addBusinessMessage(MessageConstant.ERR017, new String[]{SystemConstant.STRMSG_KEIJUSHON, _dataBean.getKeiJuSho_N().substring(ret, ret + 1)});
					flag = "1";
				}			
			}*/
			
			//住所(ﾌﾘｶﾅ)
			if (!StringCheck.isHanKanaCheck(_dataBean.getKeiJuSho())){ // MOD BY HUDONG 20100413 FOR ITO
				if (!"2".equals(_dataBean.getAnkwebmouniu())) {
					addBusinessMessage(MessageConstant.ERR090, SystemConstant.Error_KJD);
					flag ="1";
				} else {
					addBusinessMessage(MessageConstant.ERR019, new String[]{SystemConstant.STRMSG_KEIJUSHO});
					flag ="1";
				}
			}			
			
			//設立年月_年
			strCheckedStr = _dataBean.getSetSuYmd_Year();
//			if (!"".equals(strCheckedStr) && !chkHankakuSuuji(strCheckedStr.replaceAll(" ", ""))) {
			if (!"".equals(strCheckedStr) && !StringCheck.isNumberCheck(strCheckedStr.replaceAll(" ", ""))) {//共通化対応　Mod chenxf 2009/10/15
				addBusinessMessage(MessageConstant.ERR044, new String[]{SystemConstant.STRMSG_SETSUYMD});
				flag = "1";
				isDate = false;
			}
			//設立年月_月
			strCheckedStr = _dataBean.getSetSuYmd_Month();
//			if (!"".equals(strCheckedStr) && !chkHankakuSuuji(strCheckedStr.replaceAll(" ", ""))) {
			if (!"".equals(strCheckedStr) && !StringCheck.isNumberCheck(strCheckedStr.replaceAll(" ", ""))) {//共通化対応　Mod chenxf 2009/10/15
				addBusinessMessage(MessageConstant.ERR044, new String[]{SystemConstant.STRMSG_SETSUYMD});
				flag = "1";
				isDate = false;
			}
			
			/* 日付整合性チェック */
			// 設立年月
			if (getSetsuYmd().getBytes().length > 0 && !DateControl.isJapaneseDate(getSetsuYmd())) {
				addBusinessMessage(MessageConstant.ERR015, new String[]{SystemConstant.STRMSG_SETSUYMD});
				flag = "1";	
				isDate = false;
			}else{
//				if(!CheckUtility.chekWarekiRange(getSetsuYmd())){
				if(!DateControl.chkWarekiRange(getSetsuYmd())){			//　chenxf 2009/7/9 mod　メソッド実装位置変更
					addBusinessMessage(MessageConstant.ERR015, new String[]{SystemConstant.STRMSG_SETSUYMD});
					flag = "1";	
					isDate = false;
				}
			}
			
			//資本金 
			strCheckedStr = _dataBean.getShiHonKin();
//			if (!"".equals(strCheckedStr) && !chkHankakuSuuji(strCheckedStr.trim().replaceAll(" ", ""))) {
			if (!"".equals(strCheckedStr) && !StringCheck.isNumberCheck(strCheckedStr.trim().replaceAll(" ", ""))) {//共通化対応　Mod chenxf 2009/10/15
				addBusinessMessage(MessageConstant.ERR044, new String[]{SystemConstant.STRMSG_SHIHONKIN});
				flag = "1";	
			}
			
			//年商
			strCheckedStr = _dataBean.getNenSho();
//			if (!"".equals(strCheckedStr) && !chkHankakuSuuji(strCheckedStr.trim().replaceAll(" ", ""))) {
			if (!"".equals(strCheckedStr) && !StringCheck.isNumberCheck(strCheckedStr.trim().replaceAll(" ", ""))) {//共通化対応　Mod chenxf 2009/10/15
				addBusinessMessage(MessageConstant.ERR044, new String[]{SystemConstant.STRMSG_NENSHO});
				flag = "1";	
			}
			
			//代表者名(漢字)
//			if (!CheckUtility.chk2ByteStr(getDainamN())) {
			if (!StringCheck.isANKCheck2(getDainamN())) {			//　chenxf 2009/7/9 mod　メソッド実装位置変更
				addBusinessMessage(MessageConstant.ERR019, new String[]{SystemConstant.STRMSG_DAINAMN});
				flag = "1";			
			}
			/*else{
//				if (!isUseable(_dataBean.getDaiNam_N(), SystemConstant.STRMSG_DAINAMN)) {	//FindBug 対応　chenxf 2009/09/15
				ret = PcToAcosUtility.isUseable(_dataBean.getDaiNam_N(), SystemConstant.STRMSG_DAINAMN);
				if (ret >= 0 ) {
					addBusinessMessage(MessageConstant.ERR017, new String[]{SystemConstant.STRMSG_DAINAMN, _dataBean.getDaiNam_N().substring(ret, ret + 1)});
					flag = "1";		
				}			
			}*/
			
			// 代表者（ﾌﾘｶﾞﾅ）
//			if (!checkZenKanaCharacter(_dataBean.getDaiNam1(), SystemConstant.STRMSG_DAINAM)) {
			if (!StringCheck.isHanKanaCheck(_dataBean.getDaiNam1())){ // MOD BY HUDONG 20100413 FOR ITO
				addBusinessMessage(MessageConstant.ERR019, new String[]{SystemConstant.STRMSG_DAINAM});
				flag = "1";
			}
//			if (!checkZenKanaCharacter(_dataBean.getDaiNam2(), SystemConstant.STRMSG_DAINAM)) {
			if (!StringCheck.isHanKanaCheck(_dataBean.getDaiNam2())){ // MOD BY HUDONG 20100413 FOR ITO
				addBusinessMessage(MessageConstant.ERR019, new String[]{SystemConstant.STRMSG_DAINAM});
				flag = "1";
			}
			
			
			//ご担当者部署名
//			if (!CheckUtility.chk2ByteStr(_dataBean.getStrTanCd())) {
			if (!StringCheck.isANKCheck2(_dataBean.getStrTanCd())) {			//　chenxf 2009/7/9 mod　メソッド実装位置変更
				addBusinessMessage(MessageConstant.ERR019, new String[]{SystemConstant.STRMSG_STRTANCD});
				flag = "1";	
			}
			/*else{
//				if (!isUseable(_dataBean.getStrTanCd(), SystemConstant.STRMSG_STRTANCD)) { 	//FindBug 対応　chenxf 2009/09/15
				ret = PcToAcosUtility.isUseable(_dataBean.getStrTanCd(), SystemConstant.STRMSG_STRTANCD);
				if (ret >= 0 ) {
					addBusinessMessage(MessageConstant.ERR017, new String[]{SystemConstant.STRMSG_STRTANCD, _dataBean.getStrTanCd().substring(ret, ret + 1)});
					flag = "1";	
				}			
			}*/
			
			//ご担当者名
//			if (!CheckUtility.chk2ByteStr(_dataBean.getSteTanNm())) {
			if (!StringCheck.isANKCheck2(_dataBean.getSteTanNm())) {			//　chenxf 2009/7/9 mod　メソッド実装位置変更
				addBusinessMessage(MessageConstant.ERR019, new String[]{SystemConstant.STRMSG_STETANNM});
				flag = "1";	
			}
			/*else{
//				if (!isUseable(_dataBean.getSteTanNm(), SystemConstant.STRMSG_STETANNM)) {	//FindBug 対応　chenxf 2009/09/15
				ret = PcToAcosUtility.isUseable(_dataBean.getSteTanNm(), SystemConstant.STRMSG_STETANNM);
				if (ret >= 0 ) {
					addBusinessMessage(MessageConstant.ERR017, new String[]{SystemConstant.STRMSG_STETANNM, _dataBean.getSteTanNm().substring(ret, ret + 1)});
					flag = "1";	
				}			
			}*/
			
			//設立年月
			if(!_dataBean.getSetSuYmd().equals("") || !_dataBean.getSetSuYmd_Year().equals("") || !_dataBean.getSetSuYmd_Month().equals("")){
				if (isDate && DateControl.compareDate(DateControl.getADDate(getSetsuYmd()), DateControl.getCurrentDate()) > 0) {
					addBusinessMessage(MessageConstant.ERR054);
					flag = "1";				
				}
			}
		}
		
		// MOD BY CUIHAO 20120917 FOR 法人呼称チェック START
		// 業務ロジックチェック
		//社外WEB申し込みで「ビジネスローン」を選択時
		//新規/TDB引用/既契約引用 いずれの場合も法人呼称が添付「宗教法人」「特定非営利活動法人」「労働組合」のときはエラー。
		if ("0".equals(flag)) {
			if (SystemConstant.ANKUKEHOU_WEB.equals(_dataBean.getAnkUkehou())) {
				if (SystemConstant.WEBTORSYU_lOAN.equals(_dataBean.getTypeSelect())){
					if("07".equals(_dataBean.getHiKoKbn())){
						addBusinessMessage(MessageConstant.ERR069);
						flag = "1";
					}else if("45".equals(_dataBean.getHiKoKbn())){
						addBusinessMessage(MessageConstant.ERR070);
						flag = "1";
					}else if("53".equals(_dataBean.getHiKoKbn())){
						addBusinessMessage(MessageConstant.ERR071);
						flag = "1";
					}
				}
			}
		}
		// MOD BY CUIHAO 20120917 FOR 法人呼称チェック END
		
		// MOD BY HUDONG 20120705 FOR TDB引用 START
		// 帝国データバンク引用以外の場合、チェックする。
		if (!"2".equals(_dataBean.getAnkwebmouniu())) {
			//ADD BY HUDONG FOR 「漢字・カナ」住所入力の対応 START
			// 業務ロジックチェック
			if ("0".equals(flag)) {
				// 住所入力と住所検索戻り値の一致性チェックを行う。
				// 郵便番号で郵便番号M（UN2M035）から住所情報を取得する
				A027VO01 addressA027VO = new A027VO01();
				addressA027VO.setSelJuShoFlg("A027");
				addressA027VO.setZipNo1(_dataBean.getZipNo1());
				addressA027VO.setZipNo2(_dataBean.getZipNo2());
				addressA027VO = this.getAddrList(addressA027VO);
				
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
					page_AddressN = StringUtil.nullToBlank(_dataBean
							.getKeiJuSho_N1()).trim()
							+ "　"
							+ StringUtil
									.nullToBlank(_dataBean.getKeiJuSho_N2()).trim()
							+ "　"
							+ StringUtil
									.nullToBlank(_dataBean.getKeiJuSho_N3()).trim();
					// 画面
					page_Address = StringUtil.nullToBlank(_dataBean
							.getKeiJuSho1()).trim()
							+ " "
							+ StringUtil
									.nullToBlank(_dataBean.getKeiJuSho2()).trim()
							+ " "
							+ StringUtil
									.nullToBlank(_dataBean.getKeiJuSho3()).trim();				
					// 1件だけ取得した。				
					if ("0".equals(addressA027VO.getIsPopWIn())) {
						// DB
						db_AddressN = StringUtil.nullToBlank(addressA027VO
								.getKeiJuSho_N1()).trim()
								+ "　"
								+ StringUtil
										.nullToBlank(addressA027VO.getKeiJuSho_N2()).trim()
								+ "　"
								+ StringUtil
										.nullToBlank(addressA027VO.getKeiJuSho_N3()).trim();
						
						// DB
						db_address = StringUtil.nullToBlank(addressA027VO
								.getKeiJuSho1()).trim()
								+ " "
								+ StringUtil
										.nullToBlank(addressA027VO.getKeiJuSho2()).trim()
								+ " "
								+ StringUtil
										.nullToBlank(addressA027VO.getKeiJuSho3()).trim();
						
						// 画面＝DB　漢字
						if (page_AddressN.equals(db_AddressN)) {
							addBusinessMessage(MessageConstant.ERR010,SystemConstant.Error_KJD_N);
							flag = "1";
						}
						// 画面＝DB　カナ
						if (page_Address.equals(db_address)) {
							addBusinessMessage(MessageConstant.ERR011,SystemConstant.Error_KJD);
							flag = "1";
						}
						
					// 複数件を取得した	
					} else {
						List addrList = addressA027VO.getAddrList();
						Iterator ito = addrList.iterator();
						while (ito.hasNext()) {
							A027VO01 addr = new A027VO01();
							// 住所転換を行う
							addr.setSelJuShoFlg("A027");
							addr.convertAddr((A027VO02)ito.next());
							
							// DB
							db_AddressN = StringUtil.nullToBlank(addr
									.getKeiJuSho_N1()).trim()
									+ "　"
									+ StringUtil
											.nullToBlank(addr.getKeiJuSho_N2()).trim()
									+ "　"
									+ StringUtil
											.nullToBlank(addr.getKeiJuSho_N3()).trim();
							
							// DB
							db_address = StringUtil.nullToBlank(addr
									.getKeiJuSho1()).trim()
									+ " "
									+ StringUtil
											.nullToBlank(addr.getKeiJuSho2()).trim()
									+ " "
									+ StringUtil
											.nullToBlank(addr.getKeiJuSho3()).trim();
							
							// 画面＝DB　漢字
							if (page_AddressN.equals(db_AddressN)) {
								addBusinessMessage(MessageConstant.ERR010,SystemConstant.Error_KJD_N);
								flag = "1";
							}
							// 画面＝DB　カナ
							if (page_Address.equals(db_address)) {
								addBusinessMessage(MessageConstant.ERR011,SystemConstant.Error_KJD);
								flag = "1";
							}
							
							if ("1".equals(flag)) {
								break;
							}
							
						}
					}
				}
				// ADD BY HUDONG 20120712 FOR S0120012 START
				//法人名（会社名）
				strCheckedStr = _dataBean.getKeiNam_N();
				if(strCheckedStr!=null){
					// 法人名漢字及びカナに呼称入力がある場合はエラーとする。
					if(!UtlElementConverterForNayose.checkCorpKanji(_dataBean.getHiKoKbn(),strCheckedStr)) {
						addBusinessMessage(MessageConstant.ERR061, new String[]{SystemConstant.STRMSG_KYKKEINAM_N},SystemConstant.Error_KYKKEINAM_N);
						flag = "1";
					}
				}
				
				//法人名フリガナ
				strCheckedStr = _dataBean.getKeiNam();
				if(strCheckedStr!=null){
					//法人名漢字及びカナに呼称入力がある場合はエラーとする。
					if(!UtlElementConverterForNayose.checkCorpKana(_dataBean.getHiKoKbn(),strCheckedStr)) {
						addBusinessMessage(MessageConstant.ERR061, new String[]{SystemConstant.STRMSG_KYKKEINAM},SystemConstant.Error_KYKKEINAM);
						flag = "1";
					}
				}
				// ADD BY HUDONG 20120712 FOR S0120012 END		
			}
			// ADD BY HUDONG FOR 「漢字・カナ」住所入力の対応 END
		}
		
		// MOD BY HUDONG 20120705 FOR TDB引用 END
		
		a027vo01.setErrFlag(flag);
		
		logger.debug("going out " + className + ".checkError");
		return _dataBean;
	}
	
	// ADD BY HUDONG 20120712 FOR S0120012 START
	/**
	 * 半角カナ文字チェック.<br>
	 * 半角で、カタカナ、アルファベット（大小文字）、数字、空文字列は合格。
	 * それ以外はエラーとする。
	 * @param s      チェックする文字列
	 * @return 　　　　　   チェック結果
	 */
	private boolean isRightKeiNam(String s,String kana) {

		StringBuffer stringbuffer = new StringBuffer(s);
		boolean flag = true;
		
		int charPosition = 0;
		for (int i = 0; i < stringbuffer.length(); i++) {
			charPosition = kana.indexOf(stringbuffer.charAt(i));
			if ( charPosition < 0 ) {
				flag = false;
				break;
			}
		}
		
		return flag;
	}
	// ADD BY HUDONG 20120712 FOR S0120012 END

	// ADD BY HUDONG FOR 「漢字・カナ」住所入力の対応 START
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
	// ADD BY HUDONG FOR 「漢字・カナ」住所入力の対応 END
	
	/**
	 * 登録用本社代表ＴＥＬを返却する.
	 * @return 登録用本社代表ＴＥＬ
	 */
	private String getHonTelNo() {
		logger.debug("going into " + className + ".getHonTelNo");
		
		String ret = "";
		if (_dataBean.getKeiTelNo1() != null) {
			ret = _dataBean.getKeiTelNo1();
		}
		if (_dataBean.getKeiTelNo2() != null && _dataBean.getKeiTelNo2().length() > 0) {
			if (ret.length() > 0) {
				ret += " ";
			}
			ret += _dataBean.getKeiTelNo2();
		}
		if (_dataBean.getKeiTelNo3() != null && _dataBean.getKeiTelNo3().length() > 0) {
			if (ret.length() > 0) {
				ret += " ";
			}
			ret += _dataBean.getKeiTelNo3();
		}

		_dataBean.setKeiTelNo(ret);
		
		logger.debug("going out " + className + ".getHonTelNo");
		return ret;
	}
	
	/**
	 * 登録用契約者住所を返却する.
	 * @return 登録用契約者住所 <code>String</code>
	 */
	private String getKeiJushoN() {
		logger.debug("going into " + className + ".getKeiJushoN");
		
		String ret = "";
// DEL BY HUDONG 20010412 FOR ITO START
//		if (_dataBean.getKeiJuSho_N1() != null) {
//			ret = _dataBean.getKeiJuSho_N1();
//		}
// DEL BY HUDONG 20010412 FOR ITO END
		if (_dataBean.getKeiJuSho_N2() != null && _dataBean.getKeiJuSho_N2().length() > 0) {
			if (ret.length() > 0) {
				ret += "　";			 //FindBug 対応　chenxf 2009/09/15
			}
			ret += _dataBean.getKeiJuSho_N2();
		}
		if (_dataBean.getKeiJuSho_N3() != null && _dataBean.getKeiJuSho_N3().length() > 0) {
			if (ret.length() > 0) {
				ret += "　";			 //FindBug 対応　chenxf 2009/09/15
			}
			ret += _dataBean.getKeiJuSho_N3();
		}

		_dataBean.setKeiJuSho_N(ret);
		
		logger.debug("going out " + className + ".getKeiJushoN");
		return ret;
	}
	
	/**
	 * 登録用契約者住所(ﾌﾘｶﾅ)を返却する.
	 * @return 登録用契約者住所(ﾌﾘｶﾅ) <code>String</code>
	 */
	private String getKeiJuSho() {
		logger.debug("going into " + className + ".getKeiJuSho");
		
		String ret = "";
// DEL BY HUDONG 20010412 FOR ITO START
//		if (_dataBean.getKeiJuSho1() != null) {
//			ret = _dataBean.getKeiJuSho1();
//		}
// DEL BY HUDONG 20010412 FOR ITO END		
		if (_dataBean.getKeiJuSho2() != null && _dataBean.getKeiJuSho2().length() > 0) {
			if (ret.length() > 0) {
				ret += " ";			 //FindBug 対応　chenxf 2009/09/15
			}
			ret += _dataBean.getKeiJuSho2();
		}
		if (_dataBean.getKeiJuSho3() != null && _dataBean.getKeiJuSho3().length() > 0) {
			if (ret.length() > 0) {
				ret += " ";			 //FindBug 対応　chenxf 2009/09/15
			}
			ret += _dataBean.getKeiJuSho3();
		}

		_dataBean.setKeiJuSho(ret);
		
		logger.debug("going out " + className + ".getKeiJuSho");
		return ret;
	}
	
	/**
	 * 登録用契約者住所(ﾌﾘｶﾅ)を返却する.
	 * @return 登録用契約者住所(ﾌﾘｶﾅ) <code>String</code>
	 */
	public String getKeiJuShoByObject(EOTGridKeiyakuListVO eot) {
		logger.debug("going into " + className + ".getKeiJuSho");
		
		StringBuilder ret = new StringBuilder();
		
		if (eot.getKeiJuSho1() != null && eot.getKeiJuSho1().length() > 0) {
			ret.append(eot.getKeiJuSho1());
		}
		if (eot.getKeiJuSho2() != null && eot.getKeiJuSho2().length() > 0) {
			if (ret.length() > 0) {
				ret.append(" ");
			}
			ret.append(eot.getKeiJuSho2());
		}
		if (eot.getKeiJuSho3() != null && eot.getKeiJuSho3().length() > 0) {
			if (ret.length() > 0) {
				ret.append(" ");
			}
			ret.append(eot.getKeiJuSho3());
		}
		
		eot.setKeiJuSho(ret.toString());
		return ret.toString();
	}
	
	/**
	 * 登録用代表者名（カナ）を返却する.
	 * @return登録用代表者名（カナ） <code>String</code>
	 */
	public String getDaiNam() {
		logger.debug("going into " + className + ".getDaiNam");
		
		String ret = "";
		if (_dataBean.getDaiNam1() != null) {
			ret = _dataBean.getDaiNam1();
		}
		if (_dataBean.getDaiNam2() != null && _dataBean.getDaiNam2().length() > 0) {
			if (ret.length() > 0) {
				ret += " ";
			}
			ret += _dataBean.getDaiNam2();
		}

		_dataBean.setDaiNam(ret);
		
		logger.debug("going out " + className + ".getDaiNam");
		return ret;
	}
	
	/**
	 * 登録用代表者名（漢字）を返却する.
	 * @return 登録用代表者名（漢字） <code>String</code>
	 */
	public String getDainamN() {
		logger.debug("going into " + className + ".getDainamN");
		
		String ret = "";
		if (_dataBean.getDaiNam_N1() != null) {
			ret = _dataBean.getDaiNam_N1();
		}
		if (_dataBean.getDaiNam_N2() != null && _dataBean.getDaiNam_N2().length() > 0) {
			if (ret.length() > 0) {
				ret += "　";
			}
			ret += _dataBean.getDaiNam_N2();
		}

		_dataBean.setDaiNam_N(ret);
		
		logger.debug("going out " + className + ".getDainamN");
		return ret;
	}
	
	/**
	 * 編集後 設立年月を返却する.
	 * @return 編集後 設立年月 <code>String</code>
	 */
	public String getSetsuYmd() {
		logger.debug("going into " + className + ".getSetsuYmd");
		
		String ret = "";
		if (
			   (_dataBean.getSetSuYmd()   != null && _dataBean.getSetSuYmd().length()  > 0)
			|| (_dataBean.getSetSuYmd_Year()  != null && _dataBean.getSetSuYmd_Year().length()  > 0)
			|| (_dataBean.getSetSuYmd_Month() != null && _dataBean.getSetSuYmd_Month().length() > 0)) {
			ret = _dataBean.getSetSuYmd()
					+ ViewerFormat.padZero(2, _dataBean.getSetSuYmd_Year())
					+ ViewerFormat.padZero(2, _dataBean.getSetSuYmd_Month())
					+ ViewerFormat.padZero(2, "01");
		}	
		_dataBean.setSetSuDate(ret);
		
		logger.debug("going out " + className + ".getSetsuYmd");
		return ret;
	}
	
	// ADD BY HUDONG 20120514 FOR (「漢字・カナ」住所入力の対応) START
	/**
     * 電話番号の市外局番桁数チェック
     *
     * @param strTelNum　電話番号
     * @return  true    市外局番
     *          false   市外局番には２桁以上の数字をインプットして下さい。
     */
    public static boolean isRightShiGai(String strTelNum) {

        String strTelNumArray[] = strTelNum.split("-");
        if(strTelNumArray[0].length() < Integer.parseInt( SystemConstant.STRMSG_HONTELNO1_MIN_LEN)) {
            return false;
        }
        return true;
    }
	
    
    /**
     * 電話番号の市内局番桁数チェック
     *
     * @param strTelNum　電話番号
     * @return  true    市内局番
     *          false   市内局番には１～４桁の数字をインプットして下さい。
     */
    public static boolean isRightShiNai(String strTelNum) {

        String strTelNumArray[] = strTelNum.split("-");
        if(strTelNumArray.length == 3 && strTelNumArray[1].length() > Integer.parseInt( SystemConstant.STRMSG_HONTELNO2_MAX_LEN)) {
            return false;
        }
        return true;
    }

    /**
     * 電話番号の加入者番号桁数チェック
     *
     * @param strTelNum　電話番号
     * @return  true    加入者番号
     *          false   加入者番号には４桁の数字をインプットして下さい。
     */
    public static boolean isJoinner(String strTelNum) {

        String strTelNumArray[] = strTelNum.split("-");
        if(strTelNumArray.length == 3 && strTelNumArray[2].length() != Integer.parseInt( SystemConstant.STRMSG_HONTELNO3_LEN)) {
            return false;
        }
        return true;
    }
    
	// ADD BY HUDONG 20120514 FOR (「漢字・カナ」住所入力の対応) END
	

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
	
	/**
	 * 画面入力値からデータベース登録値へ変換する.<br>
	 * ・郵便番号
	 * @return データセットしたデータ保持Bean
	 */
	public A027VO01 convertDataSet(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".convertDataSet");
		
		a027vo01.setZipNo(a027vo01.getZipNo1() + a027vo01.getZipNo2());

		logger.debug("going out " + className + ".convertDataSet");
		return a027vo01;
	}
	
	// MOD BY HUDONG 20100408 FOR ITO START
	/**
	 * @return a027dao
	 */
	public A027Dao getA027dao() {
		return a027dao;
	}

	/**
	 * @param a027dao 設定する a027dao
	 */
	public void setA027dao(A027Dao a027dao) {
		this.a027dao = a027dao;
	}	
	// MOD BY HUDONG 20100408 FOR ITO END
	
	//ADD BY HUDONG 20120622 FOR TDB引用 START
	/**
	 * WebServiceへデータ送信し、WebServiceから値を取得する。
	 * @param a027vo01
	 * @return A027VO01
	 */
	public A027VO01 getDataFromESBTDBService(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".getDataFromESBTDBService");
		try {
		/*
			ESBTDBService service = new ESBTDBServiceLocator();
			ESBTDBPortType port = service.getESBTDBPortType();
			Stub stub = (Stub)service.getESBTDBPortType();
			
			stub.setUsername(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ESB_WEBSERVICE_USER));
			stub.setPassword(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ESB_WEBSERVICE_PWD));
			port = (ESBTDBPortType)stub;
		*/
			boolean flag = webserviceManager.tdbInquiry(a027vo01.getTdbcd());//TODO
			if (!flag) {
				// CDBから取引先情報は取得できない
				if (webserviceManager.getExceptionList() != null && webserviceManager.getExceptionList().size() > 0) {
					List<EIWSExceptionType>  arrEIWSExceptionType=webserviceManager.getExceptionList();
					for (int i = 0; i < arrEIWSExceptionType.size(); i++) {
						EIWSExceptionType objException = arrEIWSExceptionType.get(i);
						//WebServiceから異常IDを取得する。
						String wsExceptionID = objException.getID();
						logger.debug("Webサービス異常 >>" + wsExceptionID + " >> "+objException.getMessage());
						//システムエラー発生する場合
						if (!("CDB-010-0010".equals(wsExceptionID) || "CDB-010-0020".equals(wsExceptionID) || "CDB-010-0030".equals(wsExceptionID) || "CDB-010-0040".equals(wsExceptionID))) {
							// WEBサービス異常画面に遷移する。
							a027vo01.setErrFlag("1");
							break;						
						}
					}
				}
			}
//			TdbInquiryOutType outResult = port.tdbInquiry(a027vo01.getTdbcd());
			TdbInquiryOutType outResult = null;
			if (flag) {
				outResult = (TdbInquiryOutType) webserviceManager.getResult();
			}

			logger.debug("outResult >>　"+outResult);
			//ESBAplPService.aplReg();
			if (outResult != null) {
				logger.debug("企業コード >> " + outResult.getTdbCd());
				if (outResult.getBankruptcyI() == null || outResult.getBankruptcyI().trim().length() == 0) {
					//帝国削除済の以外のデータ、引用できる。
					//WebServiceから取得した商号(漢字)
					String trade_name = outResult.getTradeName();
					//商号(漢字)から法人呼称・呼称前後区分を取得できない場合、データ不具合として、
					//商号(漢字)で画面の法人名漢字を設定する(法人呼称・呼称前後区分=ブランク)
					if (trade_name != null && !"".equals(trade_name)) {
						//商号(漢字)を「全角スペース」で二つ文字列（文字列１、文字列２）に分割する
						String[] trade_names = trade_name.split("　");
						if (trade_names != null) {
							if (trade_names.length >= 2) {
								//文字列１
								A027VO01 a027vo01_1 = new A027VO01();
								a027vo01_1.setHojinName(trade_names[0]);
								List list1 = a027dao.getKnjCodeName(a027vo01_1);
								//文字列２
								A027VO01 a027vo01_2 = new A027VO01();
								// Mod by sunjiayang for S0130039 TDB引用時名称にスペースがある場合の不具合対応  2013/11/21
								a027vo01_2.setHojinName(trade_name.substring(trade_name.lastIndexOf("　")+1));
								List list2 = a027dao.getKnjCodeName(a027vo01_2);
								
								if (list1 != null && list1.size() > 0) {
									//文字列１が法人呼称なら、呼称前後区分＝前
									//法人呼称
									A027VO01 a027VO01 = (A027VO01)list1.get(0);
									a027vo01.setHiKoKbn(a027VO01.getHiKoKbn());
									//法人呼称hidden
									a027vo01.setHiKoKbnHidden(a027VO01.getHiKoKbn());
									//前後区分＝前
									a027vo01.setHoKoZgKbn("1");
									// Mod by sunjiayang for S0130039 TDB引用時名称にスペースがある場合の不具合対応  2013/11/21
									//法人名漢字
									a027vo01.setKeiNam_N(trade_name.substring(trade_name.indexOf("　")+1));
								} else if (list2 != null && list2.size() > 0) {
									//文字列２が法人呼称なら、呼称前後区分＝後
									//法人呼称
									A027VO01 a027VO01 = (A027VO01)list2.get(0);
									a027vo01.setHiKoKbn(a027VO01.getHiKoKbn());
									//法人呼称hidden
									a027vo01.setHiKoKbnHidden(a027VO01.getHiKoKbn());
									//前後区分＝後
									a027vo01.setHoKoZgKbn("2");
									//法人名漢字
									a027vo01.setKeiNam_N(trade_name.substring(0,trade_name.lastIndexOf("　")));
								} else {
									//法人呼称・呼称前後区分を取得できない場合
									//法人呼称
									a027vo01.setHiKoKbn("0");
									//法人呼称hidden
									a027vo01.setHiKoKbnHidden("0");
									//前後区分＝ブランク
									a027vo01.setHoKoZgKbn("");
									//商号(漢字)で画面の法人名漢字を設定する
									a027vo01.setKeiNam_N(trade_name);
								}
							} else if (trade_names.length == 1) {
								//商号(漢字)は１文字列の場合。
								String name = trade_names[0];
								A027VO01 a027vo01_param = new A027VO01();
								//法人名にnullの設定する場合、DBの全件を取得する。
								a027vo01_param.setHojinName(null);
								List list = a027dao.getKnjCodeName(a027vo01_param);
								boolean isDataExsit = false;
								for (int i = 0; i < list.size(); i++) {
									A027VO01 result = (A027VO01)list.get(i);
									if (result != null) {
										String hojinkaku = result.getKeiNamDisp();
										if (hojinkaku != null && !"".equals(hojinkaku)) {
											int index = name.indexOf(hojinkaku);
											if (index != -1) {
												//データが具合の場合。
												if (index == 0) {
													//呼称前後区分＝前
													//法人呼称
													a027vo01.setHiKoKbn(result.getHiKoKbn());
													//法人呼称hidden
													a027vo01.setHiKoKbnHidden(result.getHiKoKbn());
													//前後区分＝前
													a027vo01.setHoKoZgKbn("1");
													//法人名漢字
													String hojinNameKanji = name.substring(hojinkaku.length());
													a027vo01.setKeiNam_N(hojinNameKanji);
													isDataExsit = true;
													break;
												} else if (index > 0){
													//呼称前後区分＝後
													//法人呼称
													a027vo01.setHiKoKbn(result.getHiKoKbn());
													//法人呼称hidden
													a027vo01.setHiKoKbnHidden(result.getHiKoKbn());
													//前後区分＝前
													a027vo01.setHoKoZgKbn("2");
													//法人名漢字
													String hojinNameKanji = name.substring(0, index);
													a027vo01.setKeiNam_N(hojinNameKanji);
													isDataExsit = true;
													break;
												}
											}
										}
									}
								}
								if (!isDataExsit) {
									//データが不具合の場合。
									//法人呼称
									a027vo01.setHiKoKbn("0");
									//法人呼称hidden
									a027vo01.setHiKoKbnHidden("0");
									//前後区分＝ブランク
									a027vo01.setHoKoZgKbn("");
									//商号(漢字)で画面の法人名漢字を設定する
									a027vo01.setKeiNam_N(name);
								}
							} else {
								//法人呼称・呼称前後区分を取得できない場合
								//法人呼称
								a027vo01.setHiKoKbn("0");
								//法人呼称hidden
								a027vo01.setHiKoKbnHidden("0");
								//前後区分＝ブランク
								a027vo01.setHoKoZgKbn("");
								//商号(漢字)で画面の法人名漢字を設定する
								a027vo01.setKeiNam_N(trade_name);
							}
						}
					}
					String trade_kana = outResult.getTradeKana()==null?"":outResult.getTradeKana();
					String location_zip = outResult.getLocationZip()==null?"":outResult.getLocationZip();
					String tel = outResult.getTel()==null?"":outResult.getTel();
					String location_pfts_name = outResult.getLocationPftsName()==null?"":outResult.getLocationPftsName();
					String location_city_name = outResult.getLocationCityName()==null?"":outResult.getLocationCityName();
					String location_street_address_name = outResult.getLocationStreetAddressName()==null?"":outResult.getLocationStreetAddressName();
					String municipality_cd = outResult.getMunicipalityCd()==null?"":outResult.getMunicipalityCd();
					
					//法人名カナ
					a027vo01.setKeiNam(trade_kana);
					//郵便番号
					a027vo01.setZipNo(location_zip);
					this.cvtZipno(a027vo01);
					//代表電話番号
					a027vo01.setAnkKeiTelNoForTDB(tel);
					
					//住所(漢字)1
					a027vo01.setKeiJuSho_N1(location_pfts_name+location_city_name);
					//住所(漢字)2
					if (outResult.getLocationStreetAddressName() != null) {
						String[] address_nameArray = outResult.getLocationStreetAddressName().split("　");
						String address_name = address_nameArray[0];
						
						int endIndex = address_name.indexOf("―");
						String address;
						if (endIndex != -1) {
							address = address_name.substring(0, endIndex);
						} else {
							address = address_name;
						}
						
						char[] c = address.toCharArray();
						int numCount = 0;
						for (int i = c.length-1; i >= 0; i--) {
							try {
								Integer.parseInt(String.valueOf(c[i]));
							}catch(Exception e){
								numCount = i;
								break;
							}
						}
						String addr =  address.substring(0,numCount+1);
						int index_addr = addr.indexOf("字");
						if (index_addr != -1) {
							addr = addr.substring(0, index_addr);
						}
						a027vo01.setKeiJuSho_N2(addr);
					}
					//住所(漢字)
					a027vo01.setKeiJuSho_N(location_pfts_name+
							"　"+location_city_name+
							"　"+location_street_address_name);
					//mod by wcy for 2012/08/30 ＴＤＢ引用の際の住所カナを郵便番号よりセット strart
 					A027VO02 addrBean = new A027VO02();
 					//設置先郵便番号は検索条件に格納する。
					addrBean.setAnkZip(a027vo01.getZipNo());
					//住所情報を検索しだす。
					List addrList = a027dao.getAddrList(addrBean);
					//住所情報は存在する
					if (addrList != null && addrList.size() > 0) {
						//単一住所を探し当たる
						if (addrList.size() == 1) {
							//住所情報を取得
							addrBean = (A027VO02)addrList.get(0);
							//所在地（以下名カナ
							a027vo01.setKeiJuSho1(StringUtil.trimAll(addrBean.getAnkTdkana()) + " "
									+ StringUtil.trimAll(addrBean.getAnkSkkana()));
							a027vo01.setKeiJuSho2(StringUtil.trimAll(addrBean.getAnkMckana()));
						}
					}
					//mod by wcy for 2012/08/30 ＴＤＢ引用の際の住所カナを郵便番号よりセット end	
					//市区コード
					a027vo01.setShikucd(municipality_cd);
					//所在地（以下名漢字
					a027vo01.setSyoZaiTiiSitaNa(location_street_address_name);
					//TDBから、検索結果が存在する。
					a027vo01.setTdbAvailable(true);
					
					//TDB引用の際で法人格分離不可の場合、エラーメッセージを表示する。
					/*if (a027vo01.getHiKoKbnHidden() != null && a027vo01.getHoKoZgKbn() != null) {
						if ("0".equals(a027vo01.getHiKoKbnHidden())
								|| "".equals(a027vo01.getHoKoZgKbn().trim())) {
							addBusinessMessage(MessageConstant.ERR067);
							addBusinessMessage(MessageConstant.ERR068);
						}
					} else {
						addBusinessMessage(MessageConstant.ERR067);
						addBusinessMessage(MessageConstant.ERR068);
					}*/
				}
			}
			
		} catch (Exception e) {
			//EIの異常処理
			/*
			if (e instanceof EIWSExceptionsType) {
				EIWSExceptionType[] arrEIWSExcepitonType = ((EIWSExceptionsType)e).getEIWSException();
				for (int i = 0; i < arrEIWSExcepitonType.length; i++) {
					EIWSExceptionType objException = arrEIWSExcepitonType[i];
					//WebServiceから異常IDを取得する。
					String wsExceptionID = objException.getID();
					logger.debug("Webサービス異常 >>" + wsExceptionID + " >> "+objException.getMessage());
					//システムエラー発生する場合
					if (!("CDB-010-0010".equals(wsExceptionID) || "CDB-010-0020".equals(wsExceptionID) || "CDB-010-0030".equals(wsExceptionID) || "CDB-010-0040".equals(wsExceptionID))) {
						// WEBサービス異常画面に遷移する。
						a027vo01.setErrFlag("1");
						break;						
					}
				}
			}
			*/
		}
		return a027vo01;
	}
	
	/**
	 * 既契約引用の電話番号をチェックする。
	 * @param a027vo01
	 * @return boolean
	 */
	public boolean checkKiKeiyakuDenwaBangou(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".checkKiKeiyakuDenwaBangou");
		boolean result = true;
		//既契約引用の電話番号
		if ("3".equals(a027vo01.getAnkwebmouniu())) {
			if (!"".equals(a027vo01.getDenwa1()) && !StringCheck.isNumberCheck(a027vo01.getDenwa1().replaceAll(" ", ""))
					&& !"".equals(a027vo01.getDenwa2()) && !StringCheck.isNumberCheck(a027vo01.getDenwa2().replaceAll(" ", ""))
					&& !"".equals(a027vo01.getDenwa3()) && !StringCheck.isNumberCheck(a027vo01.getDenwa3().replaceAll(" ", ""))) {
				addBusinessMessage(MessageConstant.ERR078, SystemConstant.Error_ANKKENTELNO);
				result = false;
			}
		}
		logger.debug("going out " + className + ".checkKiKeiyakuDenwaBangou");
		return result;
	}
	
	/**
	 * 既契約引用の法人名（カナ）をチェックする。
	 * @param a027vo01
	 * @return boolean
	 */
	public boolean checkKiKeiyakuHojin(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".checkKiKeiyakuHojin");
		boolean result = true;
		//既契約引用の法人名（カナ）
		if ("3".equals(a027vo01.getAnkwebmouniu())) {
			if (!"".equals(a027vo01.getHojin()) && !StringCheck.isKanaCheck(a027vo01.getHojin().replaceAll(" ", "").replaceAll("　", ""))) {
				addBusinessMessage(MessageConstant.ERR090, SystemConstant.Error_KYKKEINAM_N);
				result = false;
			}
		}
		logger.debug("going out " + className + ".checkKiKeiyakuHojin");
		return result;
	}
	//ADD BY HUDONG 20120622 FOR TDB引用 END
	public WebserviceManager getWebserviceManager() {
		return webserviceManager;
	}

	public void setWebserviceManager(WebserviceManager webserviceManager) {
		this.webserviceManager = webserviceManager;
	}
}