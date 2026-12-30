package jp.co.smfl.second.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.co.smfl.base.constant.MessageConstant;
import jp.co.smfl.base.service.SystemInfoService;
import jp.co.smfl.second.dto.A027Dto01;
import jp.co.smfl.second.service.A027Service;
import jp.co.smfl.base.util.DateUtil;
import jp.co.smfl.base.util.StringUtil;
import jp.co.smfl.base.util.StringUtility;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jp.co.smfl.second.webservice.WebserviceManager;
import jp.gecapital.schema.ei.cdb.customer.CustInqOutType;
import jp.gecapital.schema.ei.cdb.customer.CustSearchInType;
import jp.gecapital.schema.ei.cdb.customer.CustSearchOutType;

/**
 * 概要： A027ServiceImpl.java (ＷＥＢ申込(企業情報入力)サービス実装)
 * 作成者： wd807033
 * 作成日: 2026/12/14
 * 変更履歴： 
 *   2026/12/14 wd807033 新規作成
 * 
 */
@Service
public class A027ServiceImpl implements A027Service{
	
	/** Log4jの定義 */
	private final Logger logger = LoggerFactory.getLogger(getClass());
	private String className = getClass().getName();
	
	@Autowired
	private SystemInfoService systemInfoService;
	@Autowired
	private WebserviceManager webserviceManager;
	
	/**
	 * 受信結果の処理
	 * @param a027vo01
	 * @return ConcurrentHashMap
	 */
	public A027Dto01 getDataFromWebService(A027Dto01 a027vo01) {

		logger.debug("going into " + className + ".getDataFromWebService");
		
		// 既契約引用ボタンを押下、SCRUM閉局の場合
		boolean timeflg = false;
		a027vo01.setTimeFlg("0");
		try {
			timeflg = DateUtil.isBelongRunTime(systemInfoService);
			if(!timeflg){
				a027vo01.setTimeFlg("1");
//				addBusinessMessage(MessageConstant.ERR504);
				return a027vo01;
			}
		} catch (Exception e1) {
			e1.printStackTrace();
		}

		try {
			// パラメータ（取引先ｺｰﾄﾞ）
			String accCd = "";
			// パラメータ（取引先部署コード）
			String department_code = "";
			// 申込者区分
			String mowuSikomiKb ="";
			boolean flag = false;
			// 満了予定契約の場合
			if(!StringUtils.isEmpty(a027vo01.getCusFlg()) 
					&& "1".equals(a027vo01.getCusFlg())){
				accCd = a027vo01.getCuspayno();
				department_code = a027vo01.getCuspaydepno();
			// その他場合	
			} else {
				// 取引先コード
				accCd = a027vo01.getAcc_cd();
				// 取引先部署コード
				department_code = a027vo01.getDepartmentCode();
				// 申込者区分
				mowuSikomiKb = a027vo01.getMowuSikomiKbSelect();
			}
			
			// 申込者区分_法人場合 または 満了予定契約の場合
			if("1".equals(mowuSikomiKb) || !StringUtil.isEmpty(a027vo01.getCusFlg())){
				// WebServiceを呼び出す
				flag = webserviceManager.custInq(accCd, department_code);
			// 申込者区分_個人場合
			} else if ("2".equals(mowuSikomiKb)){
				flag = webserviceManager.custInq(accCd, "");
			}
			// ウェブサービス異常メソッド
			webServiceException(flag, webserviceManager, a027vo01);
			CustInqOutType outResult=null;
			if (flag) {
				outResult = (CustInqOutType) webserviceManager.getResult();
				this.logger.debug("outResult >＞　"+outResult);
					if (null != outResult) {
						if (logger.isDebugEnabled()) {
							logger.debug("取引先コード >> " + outResult.getAccCd());
							logger.debug("取引先_部署コード >> " + outResult.getAccSectionCd());
							logger.debug("法人呼称区分 >> " + outResult.getCorporationCd());
							logger.debug("法人呼称前後区分 >> " + outResult.getCaType());
							logger.debug("契約者名（カナ） >> " + outResult.getAccNameKana());
							logger.debug("契約者名（漢字） >> " + outResult.getAccName());
							logger.debug("契約者郵便番号 >> " + outResult.getZip());
							logger.debug("都道府県コード >> " + outResult.getPftsCd());
							logger.debug("市区町村コード >> " + outResult.getCityCd());
							logger.debug("字通称コード >> " + outResult.getTownCd());
							logger.debug("字丁目コード >> " + outResult.getChomeCd());
							logger.debug("住所 >> " + StringUtil.nullToBlank(outResult.getPftsName()+outResult.getCityName()
									+outResult.getTownName()+outResult.getChomeName()));
							logger.debug("住所_カナ >> " + StringUtil.nullToBlank(outResult.getPftsNameKana()+outResult.getCityNameKana() 
									+ outResult.getTownNameKana() + outResult.getChomeNameKana()));
							logger.debug("番地以降 >> " + StringUtil.nullToBlank(outResult.getStreetAddress()));
							logger.debug("番地以降_カナ >> " + "");
							logger.debug("契約者電話番号 >> " + outResult.getMainTel());
							logger.debug("取引先電話番号 >> " + outResult.getAccTel());
							logger.debug("設立年月日 >> " + outResult.getFoundedYm());
							logger.debug("資本金 >> " + outResult.getCapital());
							logger.debug("年商 >> " + outResult.getAnnualSales());
							logger.debug("申込者名（漢字） >> " + outResult.getAccName());
							logger.debug("申込者名（カナ） >> " + outResult.getAccNameKana());
							logger.debug("自宅電話 >> " + outResult.getMainTel());
							logger.debug("生年月日 >> " + outResult.getBirthDate());
							logger.debug("自宅住所_郵便番号 >> " + outResult.getZip());
							logger.debug("自宅住所_住所 >> " + outResult.getPftsName() 
									+ outResult.getCityName() + outResult.getTownName() + outResult.getChomeName());
						    logger.debug("自宅住所_フリガナ >> " + outResult.getPftsNameKana() 
						    		+ outResult.getCityNameKana() + outResult.getTownNameKana() + outResult.getChomeNameKana());
							logger.debug("自宅住所_番地以降 >> " + outResult.getStreetAddress());
							logger.debug("自宅住所_番地以降_フリガナ >> " + "");
							logger.debug("請求先部課名　漢字 >> " + outResult.getBillingDeptName());
							logger.debug("自宅住所_隠.都道府県コード >> " + outResult.getPftsCd());
							logger.debug("自宅住所_隠.市区町村コード >> " + outResult.getCityCd());
							logger.debug("自宅住所_隠.字通称コード >> " + outResult.getTownCd());
							logger.debug("自宅住所_隠.字丁目コード >> " + outResult.getChomeCd());
							logger.debug("隠.取引先コード >> " + outResult.getAccCd());
							logger.debug("隠.取引先_部署コード >> " + outResult.getAccSectionCd());
							logger.debug("隠.自営店コード >> " + outResult.getAccCd());
							logger.debug("隠.自営店_部署コード>> " + outResult.getAccSectionCd()); 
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
					 
						// 住所_「都道府県漢字＋市区町村漢字＋大字通称名＋字丁目名」
						a027vo01.setKeiJuSho_N1(StringUtil.nullToBlank(outResult.getPftsName())+StringUtil.nullToBlank(outResult.getCityName())
								+StringUtil.nullToBlank(outResult.getTownName())+StringUtil.nullToBlank(outResult.getChomeName()));
						// 住所_カナ (都道府県カナ＋市区町村カナ＋大字通称カナ名＋字丁目カナ名)
						 a027vo01.setKeiJuSho1(StringUtil.nullToBlank(outResult.getPftsNameKana())+StringUtil.nullToBlank(outResult.getCityNameKana()) 
								 +StringUtil.nullToBlank( outResult.getTownNameKana()) + StringUtil.nullToBlank(outResult.getChomeNameKana()));
						// 番地以降
						a027vo01.setKeiJuSho_N2(StringUtil.nullToBlank(outResult.getStreetAddress()));
						
						// 番地以降_フリガナ
						 a027vo01.setKeiJuSho2("");
					 
						 a027vo01.setKeiJuSho_N3("");
						 //取引先電話番号
						 a027vo01.setTorihikisakiTelNo(outResult.getAccTel());

						 a027vo01.setKeiJuSho3("");
					 
						//契約者電話番号
						 a027vo01.setKeiTelNo(StringUtil.nullToBlank(outResult.getAccTel()));
					 
						//設立年月日
						 a027vo01.setSetSuDate(StringUtil.nullToBlank(outResult.getFoundedYm()));
					 
						 //業種
						 a027vo01.setIndustry(StringUtil.nullToBlank(outResult.getMainIndustryType()));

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
				    
					    //担当部署名（漢字）
					    a027vo01.setStrTanCd(outResult.getBillingDeptName());
					    
						// 隠.都道府県コード
						a027vo01.setToDoFuKenCd(outResult.getPftsCd());
						// 隠.市区町村コード
						a027vo01.setShikucd(outResult.getCityCd());
						// 隠.字通称コード
						a027vo01.setTuusyoCd(outResult.getTownCd());
						// 隠.字丁目コード
						a027vo01.setCyomeCd(outResult.getChomeCd());
						
						// =================start 個人基本情報 start=================
						// 創業年月
						if(!StringUtils.isEmpty(outResult.getFoundedYm())){
							// 創業年月（和暦・年号名)
							String nengowuName = DateUtil.chgSeirekiToWareki(outResult.getFoundedYm() + "01");
							a027vo01.setNenngowu(nengowuName.trim().substring(0, 1));
							// 創業年月（年）
							a027vo01.setFounded_yyyy(nengowuName.trim().substring(1, 3));
							// 創業年月（月）
							a027vo01.setFounded_mm(nengowuName.trim().substring(4, 6));
						}
						// 申込者名（漢字）
						a027vo01.setAcc_name(outResult.getAccName());
						// 申込者名（カナ）
						a027vo01.setAcc_name_kana(outResult.getAccNameKana());
						// 自宅電話
						if(!StringUtils.isEmpty(outResult.getMainTel())){
							String[] telSplit = outResult.getMainTel().split("-");
							if (telSplit != null) {
								if (telSplit.length > 0) {
									a027vo01.setIndividual_phone01(telSplit[0]);
								}
								if (telSplit.length > 1) {
									a027vo01.setIndividual_phone02(telSplit[1]);
								}
								if (telSplit.length > 2) {
									a027vo01.setIndividual_phone03(telSplit[2]);
								}
							}
						}
						
						// 生年月日
						if(!StringUtils.isEmpty(outResult.getBirthDate())){
							// 生年月日（和暦・年号名)
							String nengowuName = DateUtil.chgSeirekiToWareki(Integer.parseInt(StringUtil.trimAll(outResult.getBirthDate())));
							logger.debug("生年月日和暦=" + nengowuName);
							a027vo01.setBirth_date_nengou(nengowuName.substring(0, 1));
							// 生年月日
							a027vo01.setBirth_date(nengowuName.substring(1).trim());
						}
						// 性別漢字
						a027vo01.setSexKbn(outResult.getSex());
						a027vo01.setSex_name(outResult.getSexName());
						// 郵便番号
						if(!StringUtils.isEmpty(outResult.getZip())){
							a027vo01.setIndividual_zip01(outResult.getZip().trim().substring(0, 3));
							a027vo01.setIndividual_zip02(outResult.getZip().trim().substring(3, 7));
						}
						// 自宅_住所番地漢字_(都道府県名＋市区町村名＋大字通称名＋字丁目名)
						a027vo01.setAddress_name(StringUtil.nullToBlank(outResult.getPftsName()) + StringUtil.nullToBlank(outResult.getCityName()) 
								+ StringUtil.nullToBlank(outResult.getTownName()) + StringUtil.nullToBlank(outResult.getChomeName()));
						// 自宅_住所番地カナ
						a027vo01.setAddress_name_kana(StringUtil.nullToBlank(outResult.getPftsNameKana()) + StringUtil.nullToBlank(outResult.getCityNameKana() )
								+ StringUtil.nullToBlank(outResult.getTownNameKana()) + StringUtil.nullToBlank(outResult.getChomeNameKana()));
						// 自宅_住所番地以降漢字
						a027vo01.setStreet_address_name(outResult.getStreetAddress());
						// 自宅_住所番地以降カナ
						a027vo01.setStreet_address_name_kana("");
						// 隠.都道府県コード（個人）
						a027vo01.setIndividualAddressPrefectureCd(outResult.getPftsCd());
						// 隠.市区町村コード（個人）
						a027vo01.setIndividualAddressMunicipalityCd(outResult.getCityCd());
						// 隠.字通称コード（個人）
						a027vo01.setIndividualAddressPopularNameCd(outResult.getTownCd());
						// 隠.字丁目コード（個人）
						a027vo01.setIndividualAddressChomeCd(outResult.getChomeCd());
						// 隠.取引先コード
						a027vo01.setAcc_cd(outResult.getAccCd());
						// 隠.取引先部署コード
						a027vo01.setDepartmentCode(outResult.getAccSectionCd());
						// 隠.自営店コード
						a027vo01.setEmploymentPartnersCd(outResult.getAccCd());
						// 隠.自営店_部署コード
						a027vo01.setEmploymentDepartmentCode(outResult.getAccSectionCd());
						// =================end 個人基本情報 end=================
						
					    // 郵便番号
					    this.cvtZipno(a027vo01);																									
						// 電話番号
						this.cvtHonTelNo(a027vo01);											
						// 設立年月
						this.cvtSetsuYmd(a027vo01);	
					}
			    }
				// 申込者区分＝2：個人事業者かつ、取引先部署コード≠空白の場合
				if("2".equals(mowuSikomiKb) && !"".equals(department_code)){
					CustSearchInType accSectionCd = new CustSearchInType();
					// 取引先コード→Webサービス２.取引先番号
					accSectionCd.setAccCd(accCd);
					// 取引先部署コード→Webサービス２.取引先部署番号
					accSectionCd.setAccSectionCd(department_code);
					flag = webserviceManager.custSearch("THS003", accSectionCd);
					// ウェブサービス異常メソッド
					webService2Exception(flag, webserviceManager, a027vo01);
					CustSearchOutType custResult=null;
					if (flag) {
						custResult = (CustSearchOutType) webserviceManager.getResult();
						if (null != custResult) {
							if (logger.isDebugEnabled()) {
								logger.debug("屋号名（漢字） >> " + custResult.getBillingDeptName());
								logger.debug("屋号名（カナ） >> " + custResult.getBillingDeptNameKana());
								logger.debug("事業所電話 >> " + custResult.getAccTel());
								logger.debug("郵便番号 >> " + custResult.getZip());
								logger.debug("住所 >> " + custResult.getPftsName() + custResult.getCityName() 
										+ custResult.getTownName() + custResult.getChomeName()) ;
								logger.debug("住所_フリガナ >> " + custResult.getPftsNameKana() + custResult.getCityNameKana() 
										+ custResult.getTownNameKana() + custResult.getChomeNameKana());
								logger.debug("番地以降 >> " + custResult.getStreetAddress()) ;
								logger.debug("番地以降_フリガナ >> " + "");
								logger.debug("隠.都道府県コード（自営店） >> " + custResult.getPftsCd());
								logger.debug("隠.市区町村コード（自営店） >> " + custResult.getCityCd());
								logger.debug("隠.字通称コード（自営店） >> " + custResult.getTownCd());
								logger.debug("隠.字丁目コード（自営店） >> " + custResult.getChomeCd()); 
							}
						    // =================start 自営店情報 start=================
							// 屋号名、屋号名　カナ、事業所電話空以外の場合、自営店ある
							if(!StringUtils.isEmpty(custResult.getBillingDeptName())
									&& !StringUtils.isEmpty(custResult.getBillingDeptNameKana()) && !StringUtils.isEmpty(custResult.getAccTel())){
							    // 屋号名（漢字）
							    a027vo01.setEmployment_name(custResult.getBillingDeptName());
							    // 屋号名（カナ）
							    a027vo01.setEmployment_name_kana(custResult.getBillingDeptNameKana());
								// 事業所電話
								if(!StringUtils.isEmpty(custResult.getAccTel())){
									String[] telSplit = custResult.getAccTel().split("-");
									if (telSplit != null) {
										if (telSplit.length > 0) {
											a027vo01.setEmployment_tel01(telSplit[0]);
										}
										if (telSplit.length > 1) {
											a027vo01.setEmployment_tel02(telSplit[1]);
										}
										if (telSplit.length > 2) {
											a027vo01.setEmployment_tel03(telSplit[2]);
										}
									}
								}
								// 郵便番号
								if(!StringUtils.isEmpty(custResult.getZip())){
									a027vo01.setEmployment_zip01(custResult.getZip().trim().substring(0, 3));
									a027vo01.setEmployment_zip02(custResult.getZip().trim().substring(3, 7));
								}
								
								// 住所
								a027vo01.setEmployment_address_name(custResult.getPftsName() + custResult.getCityName() 
										+ custResult.getTownName() + custResult.getChomeName());
								// 住所_フリガナ
								a027vo01.setEmployment_address_name_kana(custResult.getPftsNameKana() + custResult.getCityNameKana() 
										+ custResult.getTownNameKana() + custResult.getChomeNameKana());
							    // 番地以降
								a027vo01.setEmployment_street_address_name(custResult.getStreetAddress());
								// 番地以降_フリガナ*/
								a027vo01.setEmployment_street_address_name_kana("");
								// 隠.都道府県コード（自営店）
								a027vo01.setEmploymentPrefectureCd(custResult.getPftsCd());
								// 隠.市区町村コード（自営店）
								a027vo01.setEmploymentMunicipalityCd(custResult.getCityCd());
								// 隠.字通称コード（自営店）
								a027vo01.setEmploymentPopularNameCd(custResult.getTownCd());
								// 隠.字丁目コード（自営店）
								a027vo01.setEmploymentChomeCd(custResult.getChomeCd());
								// 自営店情報フラグ
								a027vo01.setJieyiExsitsFlg("1");
							// 自営店引用しない場合、項目をクリアする
							} else {
								// 屋号名（漢字）
							    a027vo01.setEmployment_name("");
							    // 屋号名（カナ）
							    a027vo01.setEmployment_name_kana("");
								// 事業所電話
								a027vo01.setEmployment_tel01("");
								a027vo01.setEmployment_tel02("");
								a027vo01.setEmployment_tel03("");
								// 郵便番号
								a027vo01.setEmployment_zip01("");
								a027vo01.setEmployment_zip02("");
								// 住所
								a027vo01.setEmployment_address_name("");
								// 住所_フリガナ
								a027vo01.setEmployment_address_name_kana("");
							    // 番地以降
								a027vo01.setEmployment_street_address_name("");
								// 番地以降_フリガナ*/
								a027vo01.setEmployment_street_address_name_kana("");
								// 隠.都道府県コード（自営店）
								a027vo01.setEmploymentPrefectureCd("");
								// 隠.市区町村コード（自営店）
								a027vo01.setEmploymentMunicipalityCd("");
								// 隠.字通称コード（自営店）
								a027vo01.setEmploymentPopularNameCd("");
								// 隠.字丁目コード（自営店）
								a027vo01.setEmploymentChomeCd("");
								// 創業年月（和暦・年号名)
								a027vo01.setNenngowu("");
								// 創業年月（年）
								a027vo01.setFounded_yyyy("");
								// 創業年月（月）
								a027vo01.setFounded_mm("");
								// 自営店情報フラグ
								a027vo01.setJieyiExsitsFlg("0");
							}
							// =================end 自営店情報 end=================
						}
					}
				}
		} catch (Exception e) {
				e.printStackTrace();
				logger.debug("Webサービス異常 >> "+e);
				this.clearDataWhenErr(a027vo01);
				a027vo01.setErrFlag("1");				
		}
		logger.debug("going out " + className + ".getDataFromWebService");
		return a027vo01;	
	}
	
	/**
	 * 郵便番号より郵便番号１、郵便番号２を設定する.
	 * @param a027vo01
	 */
	private void cvtZipno(A027Dto01 a027vo01) {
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
	public void cvtHonTelNo(A027Dto01 a027vo01) {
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
	public void cvtSetsuYmd(A027Dto01 a027vo01) {
		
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
	
	/**
	 * ウェブサービス異常メソッド
	 * @param flag
	 * @param a027vo01
	 */
	private void webServiceException(boolean flag, WebserviceManager webserviceManager ,A027Dto01 a027vo01) {
		if (!flag) {
			// CDBから取引先情報は取得できない
			if (webserviceManager.getException() != null) {
					jp.gecapital.schema.ei.cdb.customer.EIWSExceptionType objException = webserviceManager.getException();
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
					}
			}
		}
	}
	
	/**
	 * ウェブサービス異常メソッド
	 * @param flag
	 * @param a027vo01
	 */
	private void webService2Exception(boolean flag, WebserviceManager webserviceManager ,A027Dto01 a027vo01) {
		if (!flag) {
			// CDBから取引先情報は取得できない
			if (webserviceManager.getException() != null) {
					jp.gecapital.schema.ei.cdb.customer.EIWSExceptionType objException = webserviceManager.getException();
					// WebServiceから異常IDを取得する。
					String wsExceptionID = objException.getID();
					// 業務異常が発生する場合 ⇒ CDB-090-0010(該当データがありません)
					if (!"CDB-090-0010".equals(wsExceptionID)) {
						logger.debug("Webサービス異常 >>" + wsExceptionID + " >> "+objException.getMessage());
						// 企業情報入力画面に戻る。						
						a027vo01.setErrFlag("9");
					} 
			}
		}
	}
	
	/**
	 * 
	 * @param a027vo01
	 * @return
	 */
	private A027Dto01 clearDataWhenErr(A027Dto01 a027vo01) {
		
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

}
