//Classification: GE Confidential
package jp.co.gesc.second.service.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.dao.SystemInfoDao;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.StringCheck;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.valueobject.CommonMasterVO;
import jp.co.gesc.second.dao.GetDataFromOtsukaDao;
import jp.co.gesc.second.service.GetDataFromOtsukaService;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.valueobject.A027VO02;
import jp.co.gesc.second.valueobject.GetDataFromOtsukaVo;
import jp.co.gesc.second.valueobject.OtsukaToSecondHoujinVO;
import jp.co.gesc.second.valueobject.OtsukaToSecondHukkenVO;
import jp.co.gesc.second.valueobject.OtsukaToSecondMisekaVO;
import jp.co.gesc.second.web.form.GetDataFromOtsukaForm;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


/**
*
* File Name: GetDataFromOtsukaServiceImpl.java (大塚側からデータを取得)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/03/12		Pang DeYong		新規作成
*	2.0		2013/05/21		Jiangmq			SBK:0009900015 整合性チェックのメール送信修正
*	3.0		2013/05/22		Jiangmq			SBK:0009900016 物件名設定の修正
**/
public class GetDataFromOtsukaServiceImpl extends BaseBusinessServiceImpl implements GetDataFromOtsukaService {

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	private String className = getClass().getName();		
	
	private GetDataFromOtsukaDao getDataFromOtsukaDao;

	public GetDataFromOtsukaDao getGetDataFromOtsukaDao() {
		return getDataFromOtsukaDao;
	}

	public void setGetDataFromOtsukaDao(GetDataFromOtsukaDao getDataFromOtsukaDao) {
		this.getDataFromOtsukaDao = getDataFromOtsukaDao;
	}
	
	private SecondService secondService;
	
	public SecondService getSecondService() {
		return secondService;
	}

	public void setSecondService(SecondService secondService) {
		this.secondService = secondService;
	}
	
	private SystemInfoDao systemInfoDao;
	public SystemInfoDao getSystemInfoDao() {
		return systemInfoDao;
	}

	public void setSystemInfoDao(SystemInfoDao systemInfoDao) {
		this.systemInfoDao = systemInfoDao;
	}

	public GetDataFromOtsukaVo getOtsukaVoFromDataForm(GetDataFromOtsukaForm form) throws Exception {
		logger.info("going into " + className + ".getOtsukaVoFromDataForm");
		
		logger.info("大塚から取得したデータ：");
		if (!SystemConstant.HOJIN_KOJIN_KUBUN_KOJIN.equals(form.getHOJIN_ID())) {
			logger.info("店課コード（VEND_DEPT_CD）：[" + form.getVEND_DEP_CD() + "]");
			logger.info("店課名（VEND_DEPT_NM）：[" + form.getVEND_DEP_NM() + "]");
			logger.info("担当者名（漢字（VEND_TANTO_NM）：[" + form.getVEND_TANTO_NM() + "]");
			logger.info("担当者名（カナ（VEND_TANTO_NM_KN）：[" + form.getVEND_TANTO_NM_KN() + "]");
			logger.info("担当者TEL（VEND_TEL_NO）：[" + form.getVEND_TEL_NO() + "]");
			logger.info("担当者FAX（VEND_FAX_NO）：[" + form.getVEND_FAX_NO() + "]");
			logger.info("契約区分（KEIYAKU_KBN）：[" + form.getKEIYAKU_KBN() + "]");
			logger.info("購入額（物件価格）（VEND_AMT）：[" + form.getVEND_AMT() + "]");
			logger.info("リース料（MON_LAMT）：[" + form.getMON_LAMT() + "]");
			logger.info("計算指定区分（CALC_KBN）：[" + form.getCALC_KBN() + "]");
			logger.info("リース期間（CONT_MONS）：[" + form.getCONT_MONS() + "]");
			logger.info("物件種類（BUKKEN_TYPE）：[" + form.getBUKKEN_TYPE() + "]");
			logger.info("物件名（BUKKEN_NM）：[" + form.getBUKKEN_NM() + "]");
			logger.info("解約レベルアップサイン（CANCEL_CONT_SN）：[" + form.getCANCEL_CONT_SN() + "]");
			logger.info("解約区分（CANCEL_CONT_KBN）：[" + form.getCANCEL_CONT_KBN() + "]");
			logger.info("解約予定日（CANCEL_CONT_DT）：[" + form.getCANCEL_CONT_DT() + "]");
			logger.info("解約情報１（CANCEL_INFO_1）：[" + form.getCANCEL_INFO_1() + "]");
			logger.info("解約情報２（CANCEL_INFO_2）：[" + form.getCANCEL_INFO_2() + "]");
			logger.info("解約情報３（CANCEL_INFO_3）：[" + form.getCANCEL_INFO_3() + "]");
			logger.info("解約情報４（CANCEL_INFO_4）：[" + form.getCANCEL_INFO_4() + "]");
			logger.info("解約情報５（CANCEL_INFO_5）：[" + form.getCANCEL_INFO_5() + "]");
			logger.info("解約情報６（CANCEL_INFO_6）：[" + form.getCANCEL_INFO_6() + "]");
			logger.info("解約情報７（CANCEL_INFO_7）：[" + form.getCANCEL_INFO_7() + "]");
			logger.info("連絡事項(貴社よりの連絡欄）（INFO_VENDOR）：[" + form.getINFO_VENDOR() + "]");
			logger.info("法人個人区分（HOJIN_ID）：[" + form.getHOJIN_ID() + "]");
			logger.info("法人格前後区分（MAE_ATO_KBN）：[" + form.getMAE_ATO_KBN() + "]");
			logger.info("契約先法人格（HOUJINKAKU）：[" + form.getHOJINKAKU() + "]");
			logger.info("契約先名（法人格除く）（CHOSA_NM）：[" + form.getCHOSA_NM() + "]");
			logger.info("契約先名（法人格除くカナ）（CHOSA_NM_KN）：[" + form.getCHOSA_NM_KN() + "]");
			logger.info("TDB企業番号（KIGYO_NO）：[" + form.getKIGYO_NO() + "]");
			logger.info("郵便番号（ZIP_CD）：[" + form.getZIP_CD() + "]");
			logger.info("市区町村以下名（ADDR_IKA_NM）：[" + form.getADDR_IKA_NM() + "]");
			logger.info("電話番号（TEL_NO）：[" + form.getTEL_NO() + "]");
			logger.info("業種名（GYOSHU_NM）：[" + form.getGYOSHU_NM() + "]");
			logger.info("業歴（GYOREKI_YEARS）：[" + form.getGYOREKI_YEARS() + "]");
			logger.info("設立年月（SETSURITSU_DT）：[" + form.getSETSURITSU_DT() + "]");
			logger.info("従業員数（EMPLOYEE）：[" + form.getEMPLOYEE() + "]");
			logger.info("OK時実行JavaScript（OK_JAVA_SCRIPT）：[" + form.getOK_JAVA_SCRIPT() + "]");
			logger.info("NG時実行JavaScript（NG_JAVA_SCRIPT）：[" + form.getNG_JAVA_SCRIPT() + "]");
			logger.info("変更区分（HENKOU_SN）：[" + form.getHENKOU_SN() + "]");
			logger.info("初回依頼管理№（LAST_IRAI_NO）：[" + form.getLAST_IRAI_NO() + "]");
		}
		logger.info("調査依頼管理№（VEND_IRAI_NO）：[" + form.getVEND_IRAI_NO() + "]");

		
		GetDataFromOtsukaVo vo = new GetDataFromOtsukaVo();
		
		// 店課コード
		vo.setVenddeptcd(StringUtil.nullToBlank(form.getVEND_DEP_CD()));
		// 店課名
		vo.setVenddeptnm(StringUtil.nullToBlank(form.getVEND_DEP_NM()));
		// 担当者名（漢字
		vo.setVendtantonm(StringUtil.nullToBlank(form.getVEND_TANTO_NM()));
		// 担当者名（カナ
		vo.setVendtantonmkn(StringUtil.nullToBlank(form.getVEND_TANTO_NM_KN()));
		// 担当者TEL
		vo.setVendtelno(StringUtil.nullToBlank(form.getVEND_TEL_NO()));
		// 担当者FAX
		vo.setVendfaxno(StringUtil.nullToBlank(form.getVEND_FAX_NO()));
		// 調査依頼管理№
		vo.setIraino(StringUtil.nullToBlank(form.getVEND_IRAI_NO()));
		// 契約区分(1リース　２割賦)
		vo.setKeiyakukbn(StringUtil.nullToBlank(form.getKEIYAKU_KBN()));
		// 購入額（物件価格）
		vo.setVendamt(StringUtil.nullToBlank(form.getVEND_AMT()));
		// リース料（月額）
		vo.setMonlamt(StringUtil.nullToBlank(form.getMON_LAMT()));
		// 計算指定区分（1:リース料を提示/2:購入代金を提示）
		vo.setCalckbn(StringUtil.nullToBlank(form.getCALC_KBN()));
		// リース期間
		vo.setContmons(StringUtil.nullToBlank(form.getCONT_MONS()));
		// 物件種類
		vo.setBukkentype(StringUtil.nullToBlank(form.getBUKKEN_TYPE()));
		// 物件名
		vo.setBukkennm(StringUtil.nullToBlank(form.getBUKKEN_NM()));
		// 解約レベルアップサイン
		vo.setCancelcontsn(StringUtil.nullToBlank(form.getCANCEL_CONT_SN()));
		// 解約区分
		vo.setCancelcontkbn(StringUtil.nullToBlank(form.getCANCEL_CONT_KBN()));
		// 解約予定日
		vo.setCancelcontdt(StringUtil.nullToBlank(form.getCANCEL_CONT_DT()));
		// 解約情報１
		vo.setCancelinfo1(StringUtil.nullToBlank(form.getCANCEL_INFO_1()));
		// 解約情報２
		vo.setCancelinfo2(StringUtil.nullToBlank(form.getCANCEL_INFO_2()));
		// 解約情報３
		vo.setCancelinfo3(StringUtil.nullToBlank(form.getCANCEL_INFO_3()));
		// 解約情報４
		vo.setCancelinfo4(StringUtil.nullToBlank(form.getCANCEL_INFO_4()));
		// 解約情報５
		vo.setCancelinfo5(StringUtil.nullToBlank(form.getCANCEL_INFO_5()));
		// 解約情報６
		vo.setCancelinfo6(StringUtil.nullToBlank(form.getCANCEL_INFO_6()));
		// 解約情報７
		vo.setCancelinfo7(StringUtil.nullToBlank(form.getCANCEL_INFO_7()));
		// 連絡事項(貴社よりの連絡欄）
		vo.setInfovendor(StringUtil.nullToBlank(form.getINFO_VENDOR()));
		// 法人個人区分
		vo.setHojinid(StringUtil.nullToBlank(form.getHOJIN_ID()));
		// 法人格前後区分
		vo.setMaeatokbn(StringUtil.nullToBlank(form.getMAE_ATO_KBN()));
		// 契約先法人格
		vo.setHoujinkaku(StringUtil.nullToBlank(form.getHOJINKAKU()));
		// 契約先名（法人格除く）
		vo.setChosanm(StringUtil.nullToBlank(form.getCHOSA_NM()));
		// 契約先名（法人格除くカナ）
		vo.setChosanmkn(StringUtil.nullToBlank(form.getCHOSA_NM_KN()));
		// TDB企業番号
		vo.setKigyono(StringUtil.nullToBlank(form.getKIGYO_NO()));
		// 郵便番号
		vo.setZipcd(StringUtil.nullToBlank(form.getZIP_CD()));
		// 市区町村以下名
		vo.setAddrikanm(StringUtil.nullToBlank(form.getADDR_IKA_NM()));
		// 電話番号
		vo.setTelno(StringUtil.nullToBlank(form.getTEL_NO()));
		// 業種名
		vo.setGyoshunm(StringUtil.nullToBlank(form.getGYOSHU_NM()));
		// 業歴
		vo.setGyorekiyears(StringUtil.nullToBlank(form.getGYOREKI_YEARS()));
		// 設立年月
		vo.setSetsuritsudt(StringUtil.nullToBlank(form.getSETSURITSU_DT()));
		// 従業員数
		vo.setEmployee(StringUtil.nullToBlank(form.getEMPLOYEE()));
		// OK時実行JavaScript
		vo.setOkjavascript(StringUtil.nullToBlank(form.getOK_JAVA_SCRIPT()));
		// NG時実行JavaScript
		vo.setNgjavascript(StringUtil.nullToBlank(form.getNG_JAVA_SCRIPT()));
		// 変更区分
		vo.setHenkousn(StringUtil.nullToBlank(form.getHENKOU_SN()));
		// 初回依頼管理№
		vo.setLastiraino(StringUtil.nullToBlank(form.getLAST_IRAI_NO()));
		
		/*
		 * 新しい変更区分をセットする
		 * ①変更区分 　NULL 　初回依頼№　入力有り　　→　変更　
		 * ②変更区分　 NULL 　初回依頼№ 入力無　→　新規
		 * ③変更区分　新規　初回依頼№　入力無　→　新規
		 * ④変更区分　新規　初回依頼№　入力有り　→　新規
		 * ⑤変更区分　変更　初回依頼№　入力無　→　新規
		 * ⑥変更区分　変更　初回依頼№　入力有り　→　変更
		 */
		// 変更区分=NULL
		if (StringUtil.isEmpty(vo.getHenkousn())) {
			// 初回依頼№　入力有り
			if(!StringUtil.isEmpty(vo.getLastiraino())) {
				// 変更
				vo.setIraiShinki(SystemConstant.HENKOUSN_MODIFY);
			}
			// 初回依頼№ 入力無
			else {
				// 新規
				vo.setIraiShinki(SystemConstant.HENKOUSN_CREATE);
			}
		}
		// 変更区分=新規
		else if (SystemConstant.HENKOUSN_CREATE.equals(vo.getHenkousn())) {
			// 新規
			vo.setIraiShinki(SystemConstant.HENKOUSN_CREATE);
		}
		// 変更区分=変更
		else if (SystemConstant.HENKOUSN_MODIFY.equals(vo.getHenkousn())) {
			// 初回依頼№　入力無
			if (StringUtil.isEmpty(vo.getLastiraino())) {
				// 新規
				vo.setIraiShinki(SystemConstant.HENKOUSN_CREATE);
			} 
			// 初回依頼№　入力有り
			else {
				// 変更
				vo.setIraiShinki(SystemConstant.HENKOUSN_MODIFY);
			}
		}
		if (!SystemConstant.HOJIN_KOJIN_KUBUN_KOJIN.equals(form.getHOJIN_ID())) {
				logger.info("大塚商会申込情報」へ登録前データ編集 変更区分(新しい)：[" + vo.getIraiShinki() + "](1:新規/2:変更)");
			// マッピング処理を実行
			// ストアコード、ストア名（漢字を店課コードより店課マスタから取得
			// SECOND側店課マスタのレコードを取ります
			OtsukaToSecondMisekaVO misekaVo = new OtsukaToSecondMisekaVO();
			// 有効
			misekaVo.setDeleteflg(SystemConstant.FLAG_UNDELETE);
			misekaVo.setOtsukamisekacd(vo.getVenddeptcd());
			OtsukaToSecondMisekaVO misekaMapper = getDataFromOtsukaDao.getToSecondMisekaVO(misekaVo);
			if(misekaMapper != null) {
				// SECONDストアコード
				vo.setAnkstrcd(misekaMapper.getSecondankstrcd());
				// SECONDストア名
				vo.setKnjstrnamn(misekaMapper.getSecondknjstrnamn());
			}
			if (!SystemConstant.HOJIN_KOJIN_KUBUN_KOJIN.equals(form.getHOJIN_ID())) {
				logger.info("大塚商会申込情報」へ登録前データ編集 SECONDストアコード：[" + vo.getAnkstrcd() + "]");
				logger.info("大塚商会申込情報」へ登録前データ編集 SECONDストア名：[" + vo.getKnjstrnamn() + "]");
			}
			
			// SECOND品番、SECOND商品名を物件マスタから取得
			// SECOND側物件マスタのレコードを取ります
			OtsukaToSecondHukkenVO hukkenVo = new OtsukaToSecondHukkenVO();
			hukkenVo.setDeleteflg(SystemConstant.FLAG_UNDELETE);
			hukkenVo.setOtsukabushukjnm(vo.getBukkentype());
			List hukkenMapper = getDataFromOtsukaDao.getToSecondHukkenVO(hukkenVo);
			if(hukkenMapper != null && !hukkenMapper.isEmpty()) {
				OtsukaToSecondHukkenVO result1 = (OtsukaToSecondHukkenVO) hukkenMapper.get(0);
				if(result1 != null) {
					// SECOND品番1（ITO機種コード）
					vo.setAnkhinban1(result1.getSecondankcode2());
					// SECOND商品名1
					vo.setKnjhinnam1(result1.getSecondknjcodename());
				}
				if(hukkenMapper.size() > 1) {
					OtsukaToSecondHukkenVO result2 = (OtsukaToSecondHukkenVO) hukkenMapper.get(1);
					if(result2 != null) {
						// SECOND品番2（ITO機種コード）
						vo.setAnkhinban2(result2.getSecondankcode2());
						// SECOND商品名2
						vo.setKnjhinnam2(result2.getSecondknjcodename());
					}
				}
			}
			
			//ADD 2013/05/22 Jiangmq SBK:0009900016 物件名設定の修正 Start
			try {
				//大塚からの物件名称未設定時
				if (StringUtil.isEmpty(vo.getBukkennm())) {
					//商品1
					//SECOND側マスタで名称取得できない場合
					if (!StringUtil.isEmpty(vo.getAnkhinban1()) && StringUtil.isEmpty(vo.getKnjhinnam1())) {
						List itemNmList = getDataFromOtsukaDao.getItemKanjiNmFromITO(vo.getAnkhinban1());
						//データありの場合
						if (itemNmList.size() > 0) {
							// SECOND商品名1
							vo.setKnjhinnam1(String.valueOf(itemNmList.get(0)));
						}
					}
					
					//商品1
					//SECOND側マスタで名称取得できない場合
					if (!StringUtil.isEmpty(vo.getAnkhinban2()) && StringUtil.isEmpty(vo.getKnjhinnam2())) {
						List itemNmList = getDataFromOtsukaDao.getItemKanjiNmFromITO(vo.getAnkhinban2());
						//データありの場合
						if (itemNmList.size() > 0) {
							// SECOND商品名2
							vo.setKnjhinnam2(String.valueOf(itemNmList.get(0)));
						}
					}
				}
			} catch (Exception e) {
				logger.error("大塚からの物件名称未設定時、SECOND側マスタで名称取得できない場合、ITO機種マスタから機種名を取得して、エラー発生！" + e);
			}
			//ADD 2013/05/22 Jiangmq SBK:0009900016 物件名設定の修正 End
			
			logger.info("大塚商会申込情報」へ登録前データ編集 SECOND品番1（ITO機種コード）：[" + vo.getAnkhinban1() + "]");
			logger.info("大塚商会申込情報」へ登録前データ編集 SECOND商品名1：[" + vo.getKnjhinnam1() + "]");
			logger.info("大塚商会申込情報」へ登録前データ編集 SECOND品番2（ITO機種コード）：[" + vo.getAnkhinban2() + "]");
			logger.info("大塚商会申込情報」へ登録前データ編集 SECOND商品名2：[" + vo.getKnjhinnam2() + "]");
			// SECOND法人格を法人格マスタから取得
			// SECOND側法人格マスタのレコードを取ります
			OtsukaToSecondHoujinVO houjinVo = new OtsukaToSecondHoujinVO();
			houjinVo.setDeleteflg(SystemConstant.FLAG_UNDELETE);
			houjinVo.setOtsukahojinkjnm(vo.getHoujinkaku());
			// 条件を必要だ
			OtsukaToSecondHoujinVO houjinMapper = getDataFromOtsukaDao.getToSecondHoujinVO(houjinVo);
			if(houjinMapper != null) {
				// SECOND法人格
				vo.setSecondhoujin(houjinMapper.getSecondankcode2());
			}
			logger.info("大塚商会申込情報」へ登録前データ編集 SECOND法人格：[" + vo.getSecondhoujin() + "]");
	
			// 市区コード、市区町村以下名（ｶﾅ）を郵便番号マスタと市区マスタより取得
			// SECOND側住所マスタのレコードを取ります
			A027VO02 jyuusyoVo = new A027VO02();
			jyuusyoVo.setAnkZip(vo.getZipcd());
			List jyuusyoList = getDataFromOtsukaDao.getToSecondJyuusyoVO(jyuusyoVo);
			if(jyuusyoList.size() == 1) {
				jyuusyoVo = (A027VO02)jyuusyoList.get(0);
				
				// 大塚側取得した市区町村以下名(漢字)はSECOND側取得した都道府県を削除する
				ArrayList regexs = new ArrayList();
				regexs.add(jyuusyoVo.getKnjTdkanji());
				String[] ret = StringUtil.replaceFirstStringOnlyOnce(vo.getAddrikanm(), regexs, SystemConstant.STRING_BLANK);
				
				// 大塚側取得した市区町村以下名(漢字)はSECOND側取得した市区郡町村を削除する
				regexs = new ArrayList();
				regexs.add(jyuusyoVo.getKnjSkkanji());
				ret = StringUtil.replaceFirstStringOnlyOnce(ret[0], regexs, SystemConstant.STRING_BLANK);
				
				// 市区町村以下名(都道府県と市区郡町村を含んでいません) ESBへ送信用
				vo.setAddrikanmForESB(ret[0]);
				
				// 市区町村以下名（カナ）はSECOND側取得した都道府県を削除する
				regexs = new ArrayList();
				regexs.add(jyuusyoVo.getAnkTdkana());
				ret =  StringUtil.replaceFirstStringOnlyOnce(jyuusyoVo.getAnkMckana(), regexs, SystemConstant.STRING_BLANK);
				
				// 市区町村以下名（カナ）はSECOND側取得した市区郡町村を削除する
				regexs = new ArrayList();
				regexs.add(jyuusyoVo.getAnkSkkana());
				ret = StringUtil.replaceFirstStringOnlyOnce(ret[0], regexs, SystemConstant.STRING_BLANK);
				
				// 市区町村以下名（カナ）(都道府県と市区郡町村を含んでいません) ESBへ送信用
				vo.setAddrikanmknForESB(ret[0]);
				
				// 市区コード
				vo.setShikucd(jyuusyoVo.getAnkShikucd());
				// 市区町村以下名（カナ）(都道府県と市区郡町村を含んでいます) DBに保存用
				vo.setAddrikanmkn(jyuusyoVo.getAnkMckana());
				//DEL 2013/05/21 Jiangmq SBK:0009900015 整合性チェックのメール送信修正 郵便番号と関係ない、常に「市区町村以下名」で住所を表示する Start
				// メール送信用住所=大塚側取得した市区町村以下名
				//vo.setSetchiaddrikanm(vo.getAddrikanm());
				//DEL 2013/05/21 Jiangmq SBK:0009900015 整合性チェックのメール送信修正 郵便番号と関係ない、常に「市区町村以下名」で住所を表示する End
			} else if (jyuusyoList.size() > 1) {
				// 大塚側取得した市区町村以下名(漢字)はSECOND側取得した都道府県を削除する
				ArrayList regexs = new ArrayList();
				for (int index = 0; index < jyuusyoList.size(); index ++) {
					jyuusyoVo = (A027VO02)jyuusyoList.get(index);
					regexs.add(jyuusyoVo.getKnjTdkanji());
				}
				String[] ret = StringUtil.replaceFirstStringOnlyOnce(vo.getAddrikanm(), regexs, SystemConstant.STRING_BLANK);
				
				// 大塚側取得した市区町村以下名(漢字)はSECOND側取得した市区郡町村を削除する
				regexs = new ArrayList();
				for (int index = 0; index < jyuusyoList.size(); index ++) {
					jyuusyoVo = (A027VO02)jyuusyoList.get(index);
					regexs.add(jyuusyoVo.getKnjSkkanji());
				}
				ret = StringUtil.replaceFirstStringOnlyOnce(ret[0], regexs, SystemConstant.STRING_BLANK);
				
				// 市区町村以下名(都道府県と市区郡町村を含んでいません) ESBへ送信用
				vo.setAddrikanmForESB(ret[0]);
				
				if (!StringUtil.isEmpty(ret[1])) {
					jyuusyoVo = (A027VO02) jyuusyoList.get(Integer.parseInt(ret[1]));
					// 市区コード
					vo.setShikucd(jyuusyoVo.getAnkShikucd());
					// 市区町村以下名（カナ）(都道府県と市区郡町村を含んでいます) DBに保存用
					vo.setAddrikanmkn(jyuusyoVo.getAnkMckana());
				}
				//DEL 2013/05/21 Jiangmq SBK:0009900015 整合性チェックのメール送信修正 郵便番号と関係ない、常に「市区町村以下名」で住所を表示する Start
				// メール送信用住所=大塚側取得した市区町村以下名
				//vo.setSetchiaddrikanm(vo.getAddrikanm());
				//DEL 2013/05/21 Jiangmq SBK:0009900015 整合性チェックのメール送信修正 郵便番号と関係ない、常に「市区町村以下名」で住所を表示する End
				
				// 市区町村以下名（カナ）はSECOND側取得した都道府県を削除する
				regexs = new ArrayList();
				for (int index = 0; index < jyuusyoList.size(); index ++) {
					jyuusyoVo = (A027VO02)jyuusyoList.get(index);
					regexs.add(jyuusyoVo.getAnkTdkana());
				}
				ret = StringUtil.replaceFirstStringOnlyOnce(jyuusyoVo.getAnkMckana(), regexs, SystemConstant.STRING_BLANK);
				
				// 市区町村以下名（カナ）はSECOND側取得した市区郡町村を削除する
				regexs = new ArrayList();
				for (int index = 0; index < jyuusyoList.size(); index ++) {
					jyuusyoVo = (A027VO02)jyuusyoList.get(index);
					regexs.add(jyuusyoVo.getAnkSkkana());
				}
				ret = StringUtil.replaceFirstStringOnlyOnce(ret[0], regexs, SystemConstant.STRING_BLANK);
				
				// 市区町村以下名（カナ）(都道府県と市区郡町村を含んでいません) ESBへ送信用
				vo.setAddrikanmknForESB(ret[0]);
			}
			//ADD 2013/05/21 Jiangmq SBK:0009900015 整合性チェックのメール送信修正 郵便番号と関係ない、常に「市区町村以下名」で住所を表示する Start
			// メール送信用住所=大塚側取得した市区町村以下名
			vo.setSetchiaddrikanm(vo.getAddrikanm());
			//ADD 2013/05/21 Jiangmq SBK:0009900015 整合性チェックのメール送信修正 郵便番号と関係ない、常に「市区町村以下名」で住所を表示する End
			logger.info("大塚商会申込情報」へ登録前データ編集 市区コード：[" + vo.getShikucd() + "]");
			logger.info("大塚商会申込情報」へ登録前データ編集 市区町村以下名（カナ）：[" + vo.getAddrikanmkn() + "]");
	
			logger.info("大塚データのVO：");
			logger.info("店課コード：[" + vo.getVenddeptcd() + "]");
			logger.info("店課名：[" + vo.getVenddeptnm() + "]");
			logger.info("担当者名：[" + vo.getVendtantonm() + "]");
			logger.info("担当者名（カナ：[" + vo.getVendtantonmkn() + "]");
			logger.info("担当者TEL：[" + vo.getVendtelno() + "]");
			logger.info("担当者FAX：[" + vo.getVendfaxno() + "]");
			logger.info("調査依頼管理№：[" + vo.getIraino() + "]");
			logger.info("契約区分：[" + vo.getKeiyakukbn() + "]");
			logger.info("購入額（物件価格）：[" + vo.getVendamt() + "]");
			logger.info("リース料：[" + vo.getMonlamt() + "]");
			logger.info("計算指定区分：[" + vo.getCalckbn() + "]");
			logger.info("リース期間：[" + vo.getContmons() + "]");
			logger.info("物件種類：[" + vo.getBukkentype() + "]");
			logger.info("物件名：[" + vo.getBukkennm() + "]");
			logger.info("解約レベルアップサイン：[" + vo.getCancelcontsn() + "]");
			logger.info("解約区分：[" + vo.getCancelcontkbn() + "]");
			logger.info("解約予定日：[" + vo.getCancelcontdt() + "]");
			logger.info("解約情報１：[" + vo.getCancelinfo1() + "]");
			logger.info("解約情報２：[" + vo.getCancelinfo2() + "]");
			logger.info("解約情報３：[" + vo.getCancelinfo3() + "]");
			logger.info("解約情報４：[" + vo.getCancelinfo4() + "]");
			logger.info("解約情報５：[" + vo.getCancelinfo5() + "]");
			logger.info("解約情報６：[" + vo.getCancelinfo6() + "]");
			logger.info("解約情報７：[" + vo.getCancelinfo7() + "]");
			logger.info("連絡事項(貴社よりの連絡欄）：[" + vo.getInfovendor() + "]");
			logger.info("法人個人区分：[" + vo.getHojinid() + "]");
			logger.info("法人格前後区分：[" + vo.getMaeatokbn() + "]");
			logger.info("契約先法人格：[" + vo.getHoujinkaku() + "]");
			logger.info("契約先名（法人格除く）：[" + vo.getChosanm() + "]");
			logger.info("契約先名（法人格除くカナ）：[" + vo.getChosanmkn() + "]");
			logger.info("TDB企業番号：[" + vo.getKigyono() + "]");
			logger.info("郵便番号：[" + vo.getZipcd() + "]");
			logger.info("市区町村以下名：[" + vo.getAddrikanm() + "]");
			logger.info("電話番号：[" + vo.getTelno() + "]");
			logger.info("業種名：[" + vo.getGyoshunm() + "]");
			logger.info("業歴：[" + vo.getGyorekiyears() + "]");
			logger.info("設立年月：[" + vo.getSetsuritsudt() + "]");
			logger.info("従業員数：[" + vo.getEmployee() + "]");
			logger.info("OK時実行JavaScript：[" + vo.getOkjavascript() + "]");
			logger.info("NG時実行JavaScript：[" + vo.getNgjavascript() + "]");
			logger.info("変更区分：[" + vo.getHenkousn() + "]");
			logger.info("初回依頼管理№：[" + vo.getLastiraino() + "]");
		}

		logger.info("going out " + className + ".getOtsukaVoFromDataForm");
		return vo;
	}
	
	/**
	 * 受信データの整合チェック
	 * @param otsukaVo
	 * @param errorMessages
	 * @return checkFlg
	 */
	public boolean checkOtsukaVo(GetDataFromOtsukaVo otsukaVo, List<String> errorMessages) throws Exception {
		logger.info("going into " + className + ".checkOtsukaVo");
		boolean checkFlg = true;
		boolean checkStep = true;	
		/*
		 * 調査依頼管理№ VEND_IRAI_NO CHAR 8 
		 * ・調査依頼管理№がnullの場合、エラーを出す。
		 * <br>
		 * 調査依頼管理№ VEND_IRAI_NO CHAR 8 
		 * ・桁数は左側の長さを超える場合、エラーを出す。
		 */
		checkStep = this.checkStringAsNull("調査依頼管理№", otsukaVo.getIraino());
		if (!checkStep) {
			errorMessages.add("調査依頼管理№がnull。調査依頼管理№=[" + otsukaVo.getIraino() + "]");
		}
		if (checkFlg) {
			checkFlg = checkStep;
		}
			
		checkStep = this.checkStringLength("調査依頼管理№", otsukaVo.getIraino(), 8);
		if (!checkStep) {
			errorMessages.add("調査依頼管理№の桁数は8を超える。調査依頼管理№=[" + otsukaVo.getIraino() + "]");
		}
		if (checkFlg) {
			checkFlg = checkStep;
		}
			
		/*
		 * 初回依頼管理№ LAST_IRAI_NO CHAR 8 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("初回依頼管理№", otsukaVo.getLastiraino(), 8);
		if (!checkStep) {
			errorMessages.add("初回依頼管理№の桁数は8を超える。初回依頼管理№=[" + otsukaVo.getLastiraino() + "]");
		}
		if (checkFlg) {
			checkFlg = checkStep;
		}
			
		/*
		 * 変更区分 HENKOU_SN CHAR 1 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("変更区分", otsukaVo.getHenkousn(), 1);
		if (!checkStep) {
			errorMessages.add("変更区分の桁数は1を超える。変更区分=[" + otsukaVo.getHenkousn() + "]");
		}
		if (checkFlg) {
			checkFlg = checkStep;
		}
			
		/*
		 * 店課コード VEND_DEPT_CD CHAR 10 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("店課コード", otsukaVo.getVenddeptcd(), 10);
		if (!checkStep) {
			errorMessages.add("店課コードの桁数は10を超える。店課コード=[" + otsukaVo.getVenddeptcd() + "]");
		}
		if (checkFlg) {
			checkFlg = checkStep;
		}
			
		/*
		 * 担当者名（漢字 VEND_TANTO_NM VARCHAR2 16 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("担当者名（漢字", otsukaVo.getVendtantonm(), 16);
		if (!checkStep) {
			errorMessages.add("担当者名（漢字の桁数は8を超える。担当者名（漢字=[" + otsukaVo.getVendtantonm() + "]");
		}
		if (checkFlg) {
			checkFlg = checkStep;
		}
			
		/*
		 * 担当者名（カナ VEND_TANTO_NM_KN VARCHAR2 16 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("担当者名（カナ", otsukaVo.getVendtantonmkn(), 16);
		if (!checkStep) {
			errorMessages.add("担当者名（カナの桁数は8を超える。担当者名（カナ=[" + otsukaVo.getVendtantonmkn() + "]");
		}
		if (checkFlg) {
			checkFlg = checkStep;
		}
			
		/*
		 * 担当者TEL VEND_TEL_NO VARCHAR2 20 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("担当者TEL", otsukaVo.getVendtelno(), 20);
		if (!checkStep) {
			errorMessages.add("担当者TELの桁数は20を超える。担当者TEL=[" + otsukaVo.getVendtelno() + "]");
		}
		if (checkFlg) {
			checkFlg = checkStep;
		}
			
		/*
		 * 契約区分(1リース ２割賦) KEIYAKU_KBN CHAR 1 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("契約区分(1リース ２割賦)", otsukaVo.getKeiyakukbn(), 1);
		if (!checkStep) {
			errorMessages.add("契約区分(1リース ２割賦)の桁数は1を超える。契約区分(1リース ２割賦)=[" + otsukaVo.getKeiyakukbn() + "]");
		}
		if (checkFlg) {
			checkFlg = checkStep;
		}
			
		/*
		 * 担当者FAX VEND_FAX_NO VARCHAR2 20 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("担当者FAX", otsukaVo.getVendfaxno(), 20);
		if (!checkStep) {
			errorMessages.add("担当者FAXの桁数は20を超える。担当者FAX=[" + otsukaVo.getVendfaxno() + "]");
		}
		if (checkFlg) {
			checkFlg = checkStep;
		}
			
		/*
		 * 購入額（物件価格） VEND_AMT NUMBER 11 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 * ・数字以外の文字がある場合、エラーを出す
		 */
		checkStep = this.checkStringAsNumber("購入額（物件価格）", otsukaVo.getVendamt(), 11);
		if (!checkStep) {
			errorMessages.add("購入額（物件価格）の桁数は11を超える又は数字以外の文字がある。購入額（物件価格）=[" + otsukaVo.getVendamt() + "]");
		}
		if (checkFlg) {
			checkFlg = checkStep;
		}
			
		/*
		 * リース料（月額） MON_LAMT NUMBER 11 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 * ・数字以外の文字がある場合、エラーを出す
		 */
		checkStep = this.checkStringAsNumber("リース料（月額）", otsukaVo.getMonlamt(), 11);
		if (!checkStep) {
			errorMessages.add("リース料（月額）の桁数は11を超える又は数字以外の文字がある。リース料（月額）=[" + otsukaVo.getMonlamt() + "]");
		}
		if (checkFlg) {
			checkFlg = checkStep;
		}
			
		/*
		 * 計算指定区分 CALC_KBN CHAR 1 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("計算指定区分", otsukaVo.getCalckbn(), 1);
		if (!checkStep) {
			errorMessages.add("計算指定区分の桁数は1を超える。計算指定区分=[" + otsukaVo.getCalckbn() + "]");
		}
		if (checkFlg) {
			checkFlg = checkStep;
		}
			
		/*
		 * リース期間*12 CONT_MONS NUMBER 3 
		 * ・桁数は左側の長さを超える場合、エラーを出す 
		 * ・数字以外の文字がある場合、エラーを出す
		 */
		checkStep = this.checkStringAsNumber("リース期間", otsukaVo.getContmons(), 3);
		if (!checkStep) {
			errorMessages.add("リース期間の桁数は3を超える又は数字以外の文字がある。リース期間=[" + otsukaVo.getContmons() + "]");
		}
		if (checkFlg) {
			checkFlg = checkStep;
		}
			
		/*
		 * 物件種類 BUKKEN_TYPE VARCHAR2 30 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("物件種類", otsukaVo.getBukkentype(), 30);
		if (!checkStep) {
			errorMessages.add("物件種類の桁数は15を超える。物件種類=[" + otsukaVo.getBukkentype() + "]");
		}
		if (checkFlg) {
			checkFlg = checkStep;
		}
			
		/*
		 * 物件名 BUKKEN_NM VARCHAR2 50 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("物件名", otsukaVo.getBukkennm(), 50);
		if (!checkStep) {
			errorMessages.add("物件名の桁数は25を超える。物件名=[" + otsukaVo.getBukkennm() + "]");
		}
		if (checkFlg) {
			checkFlg = checkStep;
		}
			
		/*
		 * 解約レベルアップサイン CANCEL_CONT_SN CHAR 1 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("解約レベルアップサイン", otsukaVo.getCancelcontsn(), 1);
		if (!checkStep) {
			errorMessages.add("解約レベルアップサインの桁数は1を超える。解約レベルアップサイン=[" + otsukaVo.getCancelcontsn() + "]");
		}
		if (checkFlg){
			checkFlg = checkStep;
		}	
			
		/*
		 * 解約区分 CANCEL_CONT_KBN CHAR 1 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("解約区分", otsukaVo.getCancelcontkbn(), 1);
		if (!checkStep) {
			errorMessages.add("解約区分の桁数は1を超える。解約区分=[" + otsukaVo.getCancelcontkbn() + "]");
		}
		if (checkFlg){
			checkFlg = checkStep;
		}	
		/*
		 * 解約予定日 CANCEL_CONT_DT CHAR 8
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("解約予定日", otsukaVo.getCancelcontdt(), 8);
		if (!checkStep) {
			errorMessages.add("解約予定日の桁数は8を超える。解約予定日=[" + otsukaVo.getCancelcontdt() + "]");
		}
		if (checkFlg){
			checkFlg = checkStep;
		}
		/*
		 * 解約情報１ CANCEL_INFO_1 CHAR 20
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("解約情報１", otsukaVo.getCancelinfo1(), 20);
		if (!checkStep) {
			errorMessages.add("解約情報１の桁数は20を超える。解約情報１=[" + otsukaVo.getCancelinfo1() + "]");
		}
		if (checkFlg){
			checkFlg = checkStep;
		}
		/*
		 * 解約情報２ CANCEL_INFO_2 CHAR 20
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("解約情報２", otsukaVo.getCancelinfo2(), 20);
		if (!checkStep) {
			errorMessages.add("解約情報２の桁数は20を超える。解約情報２=[" + otsukaVo.getCancelinfo2() + "]");
		}
		if (checkFlg){
			checkFlg = checkStep;
		}
		/*
		 * 解約情報３ CANCEL_INFO_3 CHAR 20
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("解約情報３", otsukaVo.getCancelinfo3(), 20);
		if (!checkStep) {
			errorMessages.add("解約情報３の桁数は20を超える。解約情報３=[" + otsukaVo.getCancelinfo3() + "]");
		}
		if (checkFlg){
			checkFlg = checkStep;
		}
		/*
		 * 解約情報４ CANCEL_INFO_4 CHAR 20
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("解約情報４", otsukaVo.getCancelinfo4(), 20);
		if (!checkStep) {
			errorMessages.add("解約情報４の桁数は20を超える。解約情報４=[" + otsukaVo.getCancelinfo4() + "]");
		}
		if (checkFlg){
			checkFlg = checkStep;
		}
		/*
		 * 解約情報５ CANCEL_INFO_5 CHAR 20
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("解約情報５", otsukaVo.getCancelinfo5(), 20);
		if (!checkStep) {
			errorMessages.add("解約情報５の桁数は20を超える。解約情報５=[" + otsukaVo.getCancelinfo5() + "]");
		}
		if (checkFlg){
			checkFlg = checkStep;
		}
		/*
		 * 解約情報６ CANCEL_INFO_6 CHAR 20
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("解約情報６", otsukaVo.getCancelinfo6(), 20);
		if (!checkStep) {
			errorMessages.add("解約情報６の桁数は20を超える。解約情報６=[" + otsukaVo.getCancelinfo6() + "]");
		}
		if (checkFlg){
			checkFlg = checkStep;
		}
		/*
		 * 解約情報７ CANCEL_INFO_7 CHAR 20
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("解約情報７", otsukaVo.getCancelinfo7(), 20);
		if (!checkStep) {
			errorMessages.add("解約情報７の桁数は20を超える。解約情報７=[" + otsukaVo.getCancelinfo7() + "]");
		}
		if (checkFlg){
			checkFlg = checkStep;
		}
		/*
		 * 連絡事項(貴社よりの連絡欄） INFO_VENDOR VARCHAR2 200 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("連絡事項(貴社よりの連絡欄）", otsukaVo.getInfovendor(), 200);
		if (!checkStep) {
			errorMessages.add("連絡事項(貴社よりの連絡欄）の桁数は100を超える。連絡事項(貴社よりの連絡欄）=[" + otsukaVo.getInfovendor() + "]");
		}
		if (checkFlg){
			checkFlg = checkStep;
		}
		/*
		 * 法人個人区分 HOJIN_ID CHAR 1 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("法人個人区分", otsukaVo.getHojinid(), 1);
		if (!checkStep) {
			errorMessages.add("法人個人区分の桁数は1を超える。法人個人区分=[" + otsukaVo.getHojinid() + "]");
		}
		if (checkFlg){
			checkFlg = checkStep;
		}
		/*
		 * 法人格前後区分 MAE_ATO_KBN CHAR 1 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("法人格前後区分", otsukaVo.getMaeatokbn(), 1);
		if (!checkStep) {
			errorMessages.add("法人格前後区分の桁数は1を超える。法人格前後区分=[" + otsukaVo.getMaeatokbn() + "]");
		}
		if (checkFlg){
			checkFlg = checkStep;
		}
		/*
		 * 契約先法人格 HOUJINKAKU VARCHAR2 14 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("契約先法人格", otsukaVo.getHoujinkaku(), 14);
		if (!checkStep) {
			errorMessages.add("契約先法人格の桁数は7を超える。契約先法人格=[" + otsukaVo.getHoujinkaku() + "]");
		}
		if (checkFlg){
			checkFlg = checkStep;
		}
		/*
		 * 契約先名（法人格除く） CHOSA_NM VARCHAR2 60 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("契約先名（法人格除く）", otsukaVo.getChosanm(), 60);
		if (!checkStep) {
			errorMessages.add("契約先名（法人格除く）の桁数は30を超える。契約先名（法人格除く）=[" + otsukaVo.getChosanm() + "]");
		}
		if (checkFlg){
			checkFlg = checkStep;
		}
		/*
		 * 契約先名（法人格除く・カナ） CHOSA_NM_KN VARCHAR2 60 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("契約先名（法人格除く・カナ）", otsukaVo.getChosanmkn(), 60);
		if (!checkStep) {
			errorMessages.add("契約先名（法人格除く・カナ）の桁数は30を超える。契約先名（法人格除く・カナ）=[" + otsukaVo.getChosanmkn() + "]");
		}
		if (checkFlg){
			checkFlg = checkStep;
		}
		/*
		 * TDB企業番号 KIGYO_NO CHAR 9 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("TDB企業番号", otsukaVo.getKigyono(), 9);
		if (!checkStep) {
			errorMessages.add("TDB企業番号の桁数は9を超える。TDB企業番号=[" + otsukaVo.getKigyono() + "]");
		}
		if (checkFlg){
			checkFlg = checkStep;
		}
		/*
		 * 郵便番号 ZIP_CD CHAR 7 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("郵便番号", otsukaVo.getZipcd(), 7);
		if (!checkStep) {
			errorMessages.add("郵便番号の桁数は7を超える。郵便番号=[" + otsukaVo.getZipcd() + "]");
		}
		if (checkFlg){
			checkFlg = checkStep;
		}
		/*
		 * 市区町村以下名（漢字） ADDR_IKA_NM VARCHAR2 200 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("市区町村以下名（漢字）", otsukaVo.getAddrikanm(), 200);
		if (!checkStep) {
			errorMessages.add("市区町村以下名（漢字）の桁数は100を超える。市区町村以下名（漢字）=[" + otsukaVo.getAddrikanm() + "]");
		}
		if (checkFlg){
			checkFlg = checkStep;
		}
		/*
		 * 電話番号 TEL_NO VARCHAR2 20 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("電話番号", otsukaVo.getTelno(), 20);
		if (!checkStep) {
			errorMessages.add("電話番号の桁数は20を超える。電話番号=[" + otsukaVo.getTelno() + "]");
		}
		if (checkFlg){
			checkFlg = checkStep;
		}
		/*
		 * 業種名 GYOSHU_NM VARCHAR2 30 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("業種名", otsukaVo.getGyoshunm(), 30);
		if (!checkStep) {
			errorMessages.add("業種名の桁数は15を超える。業種名=[" + otsukaVo.getGyoshunm() + "]");
		}
		if (checkFlg){
			checkFlg = checkStep;
		}
		/*
		 * 業歴 GYOREKI_YEARS NUMBER 4 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 * ・数字以外の文字がある場合、エラーを出す
		 */
		checkStep = this.checkStringAsNumber("業歴", otsukaVo.getGyorekiyears(), 4);
		if (!checkStep) {
			errorMessages.add("業歴の桁数は4を超える又は数字以外の文字がある。業歴=[" + otsukaVo.getGyorekiyears() + "]");
		}
		if (checkFlg){
			checkFlg = checkStep;
		}
		/*
		 * 設立年月 SETSURITSU_DT CHAR 8 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("設立年月", otsukaVo.getSetsuritsudt(), 8);
		if (!checkStep) {
			errorMessages.add("設立年月の桁数は8を超える。設立年月=[" + otsukaVo.getSetsuritsudt() + "]");
		}
		if (checkFlg){
			checkFlg = checkStep;
		}
		/*
		 * 従業員数 EMPLOYEE NUMBER 7 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 * ・数字以外の文字がある場合、エラーを出す
		 */
		checkStep = this.checkStringAsNumber("従業員数", otsukaVo.getEmployee(), 7);
		if (!checkStep) {
			errorMessages.add("従業員数の桁数は7を超える又は数字以外の文字がある。従業員数=[" + otsukaVo.getEmployee() + "]");
		}
		if (checkFlg){
			checkFlg = checkStep;
		}
		/*
		 * NG時実行JavaScript NG_JAVA_SCRIPT VARCHAR2 256 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("NG時実行JavaScript", otsukaVo.getNgjavascript(), 256);
		if (!checkStep) {
			errorMessages.add("NG時実行JavaScriptの桁数は256を超える。NG時実行JavaScript=[" + otsukaVo.getNgjavascript() + "]");
		}
		if (checkFlg){
			checkFlg = checkStep;
		}
		/*
		 * OK時実行JavaScript OK_JAVA_SCRIPT VARCHAR2 256 
		 * ・桁数は左側の長さを超える場合、エラーを出す
		 */
		checkStep = this.checkStringLength("OK時実行JavaScript", otsukaVo.getOkjavascript(), 256);
		if (!checkStep) {
			errorMessages.add("OK時実行JavaScriptの桁数は256を超える。OK時実行JavaScript=[" + otsukaVo.getOkjavascript() + "]");
		}
		if (checkFlg){
			checkFlg = checkStep;
		}
		
		logger.info("going out " + className + ".checkOtsukaVo");
		return checkFlg;
	}
	
	/**
	 * 文字列を空きかどうかチェックする
	 * と
	 * 文字列の長さをチェックする
	 * <br>
	 * @param describe
	 * @param src
	 * @param maxLength
	 * @return
	 */
	private boolean checkStringAsNull(String describe, String src) throws Exception {
		if (StringUtil.isEmpty(src) || "".equals(src.trim())) {
			logger.error(describe + "がnull。" + describe + "：" + src);
			return false;
		}
		return true;
	}
	
	/**
	 * 文字列の長さをチェックする
	 * と
	 * 文字列は数字に変わります
	 * <br>
	 * @param describe
	 * @param src
	 * @param maxLength
	 * @return
	 */
	private boolean checkStringAsNumber(String describe, String src, int maxLength) throws Exception {
		if(StringUtil.isEmpty(src)) {
			return true;
		}
		if(this.checkStringLength(describe, src, maxLength)) {
			try {
				new BigDecimal(src).intValue();
				return true;
			} catch (Exception e) {
				logger.error(describe + "項目が数字以外の値です。" + describe + "：" + src);
				return false;
			}
		}
		return false;
	}
	
	/**
	 * 文字列の長さをチェックする
	 * <br>
	 * @param describe
	 * @param src
	 * @param maxLength
	 * @return 		false: 指定の長さを超える
	 */
	private boolean checkStringLength(String describe, String src, int maxLength) throws Exception {
		byte[] strs = src.getBytes();
		if (!StringUtil.isEmpty(src) && strs.length > maxLength) {
			logger.error(describe + " ・" + maxLength + "桁数は左側の長さを超える。" + describe + "：" + src);
			return false;
		}
		return true;
	}
	
	/**
	 * 「大塚商会申込情報」テーブルへインサート（登録）する
	 * @param vo
	 * @return insertCount
	 */
	public int insertIntoUN1M013Table(GetDataFromOtsukaVo vo) throws Exception {
		
		// 編集処理
		// ESB送信フラグに0：未送信で初期セット
		vo.setSendesbflg(SystemConstant.SEND_ESBFLG_0);
		
		// 整理番号の編集
		// 変更区分が新規の場合
		if (SystemConstant.HENKOUSN_CREATE.equals(vo.getIraiShinki())) {
			// SECOND与信メール送信ＷＳを実行する時設定
		}
		// 変更区分が変更の場合
		else if (SystemConstant.HENKOUSN_MODIFY.equals(vo.getIraiShinki())) {
			// データ登録時点で、「初回依頼管理No」で、大塚商会申込情報テーブルを検索して、整理番号を取得してセット。
			// 申込．「調査依頼管理№」　＝　受信．「初回依頼管理No」
			List seirinoList = getDataFromOtsukaDao.getSEIRINOFromUN1M013ByLASTIRAINO(vo.getLastiraino());
			if (seirinoList.size() > 0) {
				vo.setSeirino(StringUtil.nullToBlank((String)seirinoList.get(0)));
			} else {
				vo.setSeirino("");
			}
		}
		
		logger.info("大塚商会申込情報」へ登録前データ編集 整理番号：[" + vo.getSeirino() + "]");
		
		// エラーフラグに0　エラー無で初期セット
		vo.setErrorflg(SystemConstant.ERRORFLG_OTSUKA_0);
		
		// UN1M013（大塚商会申込情報）へデータを追加する
		return getDataFromOtsukaDao.insertRequestInfoUN1M013(vo);
	}
	
	/**
	 * 与信データ取込処理にロック
	 * @param tableNameList
	 * @return lockFlg true:lock/false:unlock
	 */
	public boolean checkOtsukaLock() throws Exception {
		logger.debug("going into " + className + ".checkOtsukaLock");

		//与信データ取込処理のロック true:lock/false:unlock
		//利用不可
		boolean lockFlg = true;
		
		//テーブル名前のリスト
		List tableNameList = new ArrayList();
		
		tableNameList.add(SystemConstant.TB_OTSUKAMOSIKOMIZYOHO);
		
		//テーブル（un1m013）利用可能性チェック 0:利用不可/1:利用可
		int intLockFlg = secondService.IsDBEnale(tableNameList);
		
		logger.info("un1m013(大塚商会申込情報)のロックNUM=[" + intLockFlg + "](0:利用不可/1:利用可)");
		
		if (intLockFlg == 1) {
			//利用可
			lockFlg = false;
		}
		
		logger.info("un1m013(大塚商会申込情報)の利用可能性チェック=[" + lockFlg + "](true:lock/false:unlock)");
		
		logger.debug("going out " + className + ".checkOtsukaLock");
		
		return lockFlg;
	}
	
	/**
	 * 大塚受信IP FIREWALL
	 * @param ip
	 * @return true:IPが合わない/false:IPが合わる
	 */
	public boolean otsukaIPFireWall(String ip) throws Exception {
		logger.debug("going into " + className + ".otsukaIPFireWall");

		//FIREWALL true:IPが合わない/false:IPが合わる
		boolean fireWallFlg = true;
		
		if (StringUtil.isEmpty(ip)) {
			logger.error("大塚側から受信IPを取得できない！");
			return fireWallFlg;
		}
		
		List commonMasterInfoList = systemInfoDao.getCommonInfoFromCommonMaster(SystemConstant.INFOTYPE_IP_FIREWALL);
		
		//データがない場合、IPが合わる
		if (commonMasterInfoList == null || commonMasterInfoList.size() == 0) {
			logger.info("データがない場合、IPが合わる");
			fireWallFlg = false;
		}
		//データがある場合、取得のIPがIP FIREWALLにある、IPが合わる
		else {
			for (int index = 0; index < commonMasterInfoList.size(); index ++) {
				String fireWallIp = StringUtil.nullToBlank(((CommonMasterVO) commonMasterInfoList.get(index)).getParamenter1());
				logger.debug("DBから取得IP=[" + fireWallIp + "]");
				if (StringUtil.nullToBlank(ip).equals(fireWallIp)) {
					logger.info("データがある場合、取得のIPがIP FIREWALLにある、IPが合わる");
					fireWallFlg = false;
					break;
				} else {
					continue;
				}
			}
		}
		
		logger.info("大塚のIP FIREWALLチェック=[" + fireWallFlg + "](true:IPが合わない/false:IPが合わる)");
		
		logger.debug("going out " + className + ".otsukaIPFireWall");
		
		return fireWallFlg;
	}
}