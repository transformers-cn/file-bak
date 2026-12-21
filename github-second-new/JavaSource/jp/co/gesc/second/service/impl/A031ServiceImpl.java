package jp.co.gesc.second.service.impl;


import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.exception.ITODataNotExistException;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.base.util.UnicodeConverter;
import jp.co.gesc.second.dao.A028Dao;
import jp.co.gesc.second.dao.A031Dao;
import jp.co.gesc.second.service.A031Service;
import jp.co.gesc.second.valueobject.A028VO01;
import jp.co.gesc.second.valueobject.A031VO;
import jp.co.gesc.second.valueobject.A031VO01;
import jp.co.gesc.second.valueobject.ChangeApplyThingsVO;
//import jp.gecapital.www.schema.ei.ito.apl.AplInqOutType;
//import jp.gecapital.www.schema.ei.ito.apl.AplUpdInType;
//import jp.gecapital.www.schema.ei.ito.apl.AplUpdOutType;
//import jp.gecapital.www.schema.ei.ito.apl.AplUpdPrptInType;
//import jp.gecapital.www.schema.ei.ito.apl.ApplicantInfoType;
//import jp.gecapital.www.schema.ei.ito.apl.BukkenInfoType;
//import jp.gecapital.www.wsdl.ei.ito.ESBAplService.ESBAplPortType;
//import jp.gecapital.www.wsdl.ei.ito.ESBAplService.ESBAplService;
//import jp.gecapital.www.wsdl.ei.ito.ESBAplService.ESBAplServiceLocator;
//import jp.gecapital.www.wsdl.ei.ito.ESBAplUpdPService.ESBAplUpdPPortType;
//import jp.gecapital.www.wsdl.ei.ito.ESBAplUpdPService.ESBAplUpdPService;
//import jp.gecapital.www.wsdl.ei.ito.ESBAplUpdPService.ESBAplUpdPServiceLocator;
import jp.co.gesc.second.webservice.WebserviceManager;
import jp.gecapital.schema.ei.ito.apl.AplInqOutType;
import jp.gecapital.schema.ei.ito.apl.AplRegOutType;
import jp.gecapital.schema.ei.ito.apl.AplUpdInType;
import jp.gecapital.schema.ei.ito.apl.AplUpdOutType;
import jp.gecapital.schema.ei.ito.apl.AplUpdPrptInType;
import jp.gecapital.schema.ei.ito.apl.ApplicantInfoType;
import jp.gecapital.schema.ei.ito.apl.BukkenInfoType;

import com.ibm.ws.webservices.engine.client.Stub;


/**
*
* File Name: A031ServiceImpl.java (ＷＥＢ申込(申込情報変更)サービス)
*　　　　 
* Created: 2012/9/15
* Original Author: CuiShunlin(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:45:59 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/9/15		CuiShunlin		新規作成
*   2.0     2013/11/18      LIQIANG         審査結果一覧（既存申込改修)
*   3.0		2013/12/22		SUNJIAYANG		簡単契約に申込情報を追加
*   4.0		2014/02/14		Jiangmq			S0130038 受付日、承認番号、ステータス、取組条件追加表示
*   5.0		2014/06/04		SUNJIAYANG		GEA3_SECOND No.27:申込コメント・納品予定日を追加します
*   6.0		2014/07/24		SUNJIAYANG		GEA3_SECOND No.26:ローンDC＆個人事業主DC
*	7.0		2015/01/19		SunJiaYang		ITO案件管理画面→SECONDの契約書出力画面遷移
*	8.0		2015/08/10		ShanYi			WebService 
**/

public class A031ServiceImpl extends BaseBusinessServiceImpl implements A031Service {
	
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
	
	private A031Dao a031dao;

	public A031Dao getA031dao() {
		return a031dao;
	}

	public void setA031dao(A031Dao a031dao) {
		this.a031dao = a031dao;
	}
	
	/**
	 *  申込整理番号により、申込照会Webサービスを利用して、申込情報を取得する。
	 *  
	 *  @param aplNo 申込整理番号
	 *  @return 申込情報
	 * @throws ITODataNotExistException 
	 */
	//Mod By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/19
	public A031VO getMousikomiInfo(String aplNo,String mode) throws ITODataNotExistException {
		
		logger.debug("申込整理番号 >>>>>> " + aplNo);
		
		A031VO mousikomiInfo = null;
		try {
			boolean flag =webserviceManager.aplInq(aplNo);//TODO
			//申込照会WS
//			ESBAplService service = new ESBAplServiceLocator();
//			
//			// ESB接続情報をセットする。
//	        Stub stub = (Stub)service.getESBAplService();
//	        // ユーザ
//	        stub.setUsername(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ESB_WEBSERVICE_USER));
//	        // パスワード
//	        stub.setPassword(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ESB_WEBSERVICE_PWD));
//	        ESBAplPortType port = (ESBAplPortType)stub;
			
			
			/** 申込情報取得 */
//			AplInqOutType inqOut = port.aplInq(aplNo);
			AplInqOutType inqOut=null;
			if (flag) {
				inqOut=(AplInqOutType) webserviceManager.getResult();
			}
			
			mousikomiInfo = new A031VO();
			//変更可否フラグ
			mousikomiInfo.setEnableUpdate(inqOut.getAplUpdateStatus());
			//契約書可否フラグ
			mousikomiInfo.setEnableOutput(inqOut.getKeiyakuFileFlag());
			//取引種類
			mousikomiInfo.setStyleno(inqOut.getStyleno());
			
			String styleNm = "";
			//様式NO=701の場合 取引種類=リース
			if (SystemConstant.STYLENO_LEASE.equals(inqOut.getStyleno())) {
				styleNm = SystemConstant.STYLENM_LEASE;
			//様式NO=504の場合 取引種類=ビジネスローン
			} else if (SystemConstant.STYLENO_lOAN.equals(inqOut.getStyleno())) {
				styleNm = SystemConstant.STYLENM_lOAN;
			}
			// 申込整理番号
			mousikomiInfo.setAplNo(inqOut.getAplNo());
			
			//ADD 2014/02/14 Jiangmq For S0130038 受付日、承認番号、ステータス、取組条件追加表示 Start
			//取組条件
			String torikumicondition = StringUtil.nullToBlank(inqOut.getConditioncomment());
			if (torikumicondition.indexOf(":") > 0) {
				mousikomiInfo.setTorikumicondition(torikumicondition.substring(torikumicondition.indexOf(":") + 1, torikumicondition.length()));
			} else {
				mousikomiInfo.setTorikumicondition(torikumicondition);
			}
			//ADD 2014/02/14 Jiangmq For S0130038 受付日、承認番号、ステータス、取組条件追加表示 End
			//取引種類
			mousikomiInfo.setStyleNm(styleNm);
			// リース期間（リース）
			mousikomiInfo.setLeaseKikan(inqOut.getCollecttimes());
			
			//ADD BY LIQIANG 20131118 FOR 審査結果一覧（既存申込改修)
			// ＷＥＢ申込番号
			mousikomiInfo.setWebMouNo(inqOut.getWebrcptNo());
			
			// 支払回数（ビジネスローン）
			mousikomiInfo.setCollecttimes(inqOut.getCollecttimes());
			// 月額リース料
			mousikomiInfo.setKetTak(String.valueOf(inqOut.getMonthAmtleaseAmt()));
			// 物件価額合計（契約額総額）
			mousikomiInfo.setKnTak(String.valueOf(inqOut.getCntAmt()));
			// 申込金額
			mousikomiInfo.setAplAmt(String.valueOf(inqOut.getAplAmt()));
			
			//月額リース料があり場合、画面に月額リース料を表示する。
			if (inqOut.getMonthAmtleaseAmt() != 0) {
				//画面表示金額に月額リース料をセットする。
				mousikomiInfo.setInputMoney(mousikomiInfo.getKetTak());
				//金額のラジオボタンの表示。
				mousikomiInfo.setPriceRadio("1");
			} else {
				//画面表示金額に物件価額合計をセットする。
				mousikomiInfo.setInputMoney(mousikomiInfo.getKnTak());
				//金額のラジオボタンの表示。
				mousikomiInfo.setPriceRadio("2");
			}
			
			// 物件価額合計（差引残高）
			mousikomiInfo.setDeductBalance(String.valueOf(inqOut.getDeductbalance()));
			// 申込record_version
			mousikomiInfo.setRecordVersion(String.valueOf(inqOut.getRecordversion()));
			// ADD BY SUNJIAYANG 2014/06/13 FOR GEA3_SECOND No.27:申込コメント・納品予定日を追加します START
			// 納品予定日
			if(inqOut.getDeliveryscheduleDt() != null && !"".equals(inqOut.getDeliveryscheduleDt())){
				mousikomiInfo.setNouDt(String.valueOf(inqOut.getDeliveryscheduleDt()));
			} else {
				mousikomiInfo.setNouDt("");
			}
			// コメント
			if(inqOut.getSecondcomment() != null && !"".equals(inqOut.getSecondcomment())){
				mousikomiInfo.setBusCmt(String.valueOf(inqOut.getSecondcomment()));
			} else {
				mousikomiInfo.setBusCmt("");
			}
			// 予定管理レコードバージョン
			mousikomiInfo.setItoSalesVersion(String.valueOf(inqOut.getSalesRecordversion()));
			// ADD BY SUNJIAYANG 2014/06/13 FOR GEA3_SECOND No.27:申込コメント・納品予定日を追加します END	
			/** 法人情報取得 */
			//ApplicantInfoType applicantInfo = inqOut.getApplicant_info(0);
			ApplicantInfoType applicantInfo = inqOut.getApplicantInfo().get(0);//TODO
			//法人呼称前後区分によって、契約法人名を編集する
			//契約法人名（申込者氏名漢字）
			StringBuffer applicantKanjiNm = new StringBuffer("");
			//契約法人名（申込者氏名カナ）
			StringBuffer applicantKanaNm = new StringBuffer("");
			if (SystemConstant.HOKOZGKBN_BEF.equals(applicantInfo.getCorporatedesignationbaCls())) {
				//契約法人名=法人呼称漢字 + 申込者氏名漢字
				if (!StringUtil.isEmpty(applicantInfo.getHoujinkanjiNm())) {
					applicantKanjiNm.append(applicantInfo.getHoujinkanjiNm());
				}
				if (!StringUtil.isEmpty(applicantInfo.getApplicantkanjiNm())) {
					applicantKanjiNm.append("　");
					applicantKanjiNm.append(applicantInfo.getApplicantkanjiNm());
				}
				//契約法人名フリガナ=法人呼称ガナ + 申込者氏名ガナ
				if (!StringUtil.isEmpty(applicantInfo.getHoujinkanaNm())) {
					applicantKanaNm.append(applicantInfo.getHoujinkanaNm());
				}
				if (!StringUtil.isEmpty(applicantInfo.getApplicantkanaNm())) {
					applicantKanaNm.append("　");
					applicantKanaNm.append(applicantInfo.getApplicantkanaNm());
				}
			} else if (SystemConstant.HOKOZGKBN_AFT.equals(applicantInfo.getCorporatedesignationbaCls())) {
				//契約法人名=申込者氏名漢字 + 法人呼称漢字
				if (!StringUtil.isEmpty(applicantInfo.getApplicantkanjiNm())) {
					applicantKanjiNm.append(applicantInfo.getApplicantkanjiNm());
				}
				if (!StringUtil.isEmpty(applicantInfo.getHoujinkanjiNm())) {
					applicantKanjiNm.append("　");
					applicantKanjiNm.append(applicantInfo.getHoujinkanjiNm());
				}
				
				//契約法人名フリガナ=申込者氏名ガナ + 法人呼称ガナ
				if (!StringUtil.isEmpty(applicantInfo.getApplicantkanaNm())) {
					applicantKanaNm.append(applicantInfo.getApplicantkanaNm());
				}
				if (!StringUtil.isEmpty(applicantInfo.getHoujinkanaNm())) {
					applicantKanaNm.append("　");
					applicantKanaNm.append(applicantInfo.getHoujinkanaNm());
				}
				
			} else {
				//契約法人名=申込者氏名漢字
				applicantKanjiNm.append(applicantInfo.getApplicantkanjiNm());
				applicantKanaNm.append(applicantInfo.getApplicantkanaNm());
			}
			// 契約法人名（申込者氏名漢字）
			mousikomiInfo.setApplicantKanjiNm(StringUtil.nullToBlank(UnicodeConverter.toEncodedString(applicantKanjiNm.toString(),"MS932")));
			// 契約法人名（申込者氏名カナ）
			mousikomiInfo.setApplicantKanaNm(applicantKanaNm.toString());
			// Add by sunjiayang for GUの解約書項目用条件を追加 2013/12/28
			// 契約法人名（申込者氏名カナ）の法人呼称
			mousikomiInfo.setGu_moushikananam(applicantInfo.getApplicantkanaNm());
			// 代表電話番号
			mousikomiInfo.setPhoneNo(applicantInfo.getPhoneNo());
			String[] postalCd = this.separateInstalationpostalCd(applicantInfo.getPostalCd());
			// 郵便番号
			mousikomiInfo.setPostalCd(postalCd[0] + "-" + postalCd[1] );
			
			StringBuffer municipalityKanjiNm = new StringBuffer("");
			// 住所 = 市町村名称漢字＋住所漢字以下名
			if (!StringUtil.isEmpty(applicantInfo.getMunicipalityKanjiNm())) {
				municipalityKanjiNm.append(applicantInfo.getMunicipalityKanjiNm());
			}
			if (!StringUtil.isEmpty(applicantInfo.getAddresskanjidetailNm())) {
				municipalityKanjiNm.append("　");
				municipalityKanjiNm.append(applicantInfo.getAddresskanjidetailNm());
			}
			mousikomiInfo.setMunicipalityKanjiNm(StringUtil.nullToBlank(UnicodeConverter.toEncodedString(municipalityKanjiNm.toString(),"MS932")));
			
			// 住所カナ = 市町村名称カナ＋住所カナ以下名
			StringBuffer municipalityKanaNm = new StringBuffer("");
			if (!StringUtil.isEmpty(applicantInfo.getMunicipalityKanaNm())) {
				municipalityKanaNm.append(applicantInfo.getMunicipalityKanaNm());
			}
			if (!StringUtil.isEmpty(applicantInfo.getAddresskanadetailNm())) {
				municipalityKanaNm.append("　");
				municipalityKanaNm.append(applicantInfo.getAddresskanadetailNm());
			}
			mousikomiInfo.setMunicipalityKanaNm(municipalityKanaNm.toString());

			/** 物件情報取得 */
			//BukkenInfoType[] bukkenInfoList = inqOut.getBukken_info();
			List<BukkenInfoType> bukkenInfoList=inqOut.getBukkenInfo();
			List bukkenList = mousikomiInfo.getBukkenList();
			// ADD BY SUNJIAYANG FOR グレードアップを含めての物件を表示しない 2014/01/20
			List bukkenList_gureto = mousikomiInfo.getBukkenList_gureto();
			/** グレードアップを含まないの物件 **/
			List keyiyakubukkenInfoList = new ArrayList();
			
			for (int i=0;i<bukkenInfoList.size();i++){
				// ADD BY SUNJIAYANG FOR グレードアップを含めての物件を表示しない 2014/01/20 START
				// グレードアップを含めての物件を削除する
				if(!SystemConstant.ITO_MODELCD.equals(bukkenInfoList.get(i).getItomodelCd())){
					keyiyakubukkenInfoList.add(bukkenInfoList.get(i));
				}
				// ADD BY SUNJIAYANG FOR グレードアップを含めての物件を表示しない 2014/01/20 END
				A031VO01 bukken = new A031VO01();
				//商品区分=08
				bukken.setHinKbn(SystemConstant.STRMSG_HINKBN_08);
				//商品区分名称=申込済商品
				bukken.setHinKbnNm(SystemConstant.STRMSG_HINKBN_NM);
				//商品名コード
				bukken.setHinCd(bukkenInfoList.get(i).getItomodelCd());
				//商品名
				bukken.setHinNm(bukkenInfoList.get(i).getPropertyNm());
				//数量
				bukken.setHinNum(String.valueOf(bukkenInfoList.get(i).getPropertyNum()));
				//型式[任意]
				bukken.setKata(bukkenInfoList.get(i).getPropertymodel());
				//メーカー[任意]
				bukken.setMakerNm(bukkenInfoList.get(i).getMakerNm());
				//物件単価[任意]
				bukken.setPrice(String.valueOf(bukkenInfoList.get(i).getPropertyprice()));
				//製造番号[任意]
				bukken.setManufacturingNo(bukkenInfoList.get(i).getManufacturingNo());
				//設置先区分
				bukken.setSechiKbn(bukkenInfoList.get(i).getInstalationplaceCls());
				//設置先区分名称
				//Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/08/26 Start
				if (SystemConstant.STRMSG_SECHIJUSHO_SAME.equals(bukkenInfoList.get(i).getInstalationplaceCls())) {
					bukken.setSechiKbnNm(SystemConstant.STRMSG_SECHIJUSHO_NM_SAME);
				} else if (SystemConstant.STRMSG_SECHIJUSHO_JIEYI.equals(bukkenInfoList.get(i).getInstalationplaceCls())) {
					bukken.setSechiKbnNm(SystemConstant.STRMSG_SECHIJUSHO_NM_JIEYI);
				} else if (SystemConstant.STRMSG_SECHIJUSHO_DIFF.equals(bukkenInfoList.get(i).getInstalationplaceCls())) {
					bukken.setSechiKbnNm(SystemConstant.STRMSG_SECHIJUSHO_NM_DIFF);
				} else {
					bukken.setSechiKbnNm("");
				}
				// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/08/26 End
				bukken.setSechiKbn(bukkenInfoList.get(i).getInstalationplaceCls());
				//設置先郵便番号
				bukken.setSechizipNo(bukkenInfoList.get(i).getInstalationpostalCd());
				
				String[] codes = this.separateInstalationpostalCd(bukkenInfoList.get(i).getInstalationpostalCd());
				//設置先郵便番号1
				bukken.setSechizipNo1(codes[0]);
				//設置先郵便番号2
				bukken.setSechizipNo2(codes[1]);
				
				//設置先市区コード
				bukken.setSechishikucd(bukkenInfoList.get(i).getInstalationmunicipalityCd());
				//設置先住所市区以下（漢字）
				bukken.setSechiJuShoKanji(bukkenInfoList.get(i).getInstalationmunicipalityKanjiNm());
				//設置先住所市区以下（詳細）
				bukken.setSechiJuShoDetail(StringUtil.nullToBlank(UnicodeConverter.toEncodedString(bukkenInfoList.get(i).getInstalationlocationdetailNm(),"MS932")));
				//申込済の商品区分=申込済商品
				bukken.setMousikomiSumiHinKbn(SystemConstant.STRMSG_HINKBN_08);
				//申込済の商品名コード
				bukken.setMousikomiSumiHinCd(bukkenInfoList.get(i).getItomodelCd());
				//申込済の商品名
				bukken.setMousikomiSumiHinNm(bukkenInfoList.get(i).getPropertyNm());
				//耐用年数
				bukken.setDurableyears(String.valueOf(bukkenInfoList.get(i).getDurableyears()));
				// MOD BY SUNJIAYANG FOR ITO機種コ－ドを追加 2014/01/17 START
				//ITO機種コ－ド
				if(!SystemConstant.ITO_MODELCD.equals(bukkenInfoList.get(i).getItomodelCd())){
					bukkenList.add(bukken);
				} else {
					bukkenList_gureto.add(bukken);
				}
				// MOD BY SUNJIAYANG FOR ITO機種コ－ドを追加 2014/01/17 END
			}
			// MOD BY SUNJIAYANG FOR グレードアップを含めての物件を表示しない 2014/01/20 START
			for(int j=0;j<keyiyakubukkenInfoList.size();j++){
				BukkenInfoType keyiyakubukkenList = (BukkenInfoType)keyiyakubukkenInfoList.get(j);
				//契約書出力用項目 Start
				//物件情報list  1-5
				switch (j) {
					//物件情報1
					case 0 :
						//物件情報1 物件名
						mousikomiInfo.setBuken1Nm(StringUtil.trimAll(keyiyakubukkenList.getPropertyNm()));
						//物件情報1 メーカー名
						mousikomiInfo.setBuken1MakerNm(StringUtil.trimAll(keyiyakubukkenList.getMakerNm()));
						//物件情報1 型式
						mousikomiInfo.setBuken1Katasiki(StringUtil.trimAll(keyiyakubukkenList.getPropertymodel()));
						//物件情報1 製造番号
						mousikomiInfo.setBuken1MakeBango(StringUtil.trimAll(keyiyakubukkenList.getManufacturingNo()));
						//物件情報1 台数
						mousikomiInfo.setBuken1Daisu(String.valueOf(keyiyakubukkenList.getPropertyNum()));
						//物件情報1 設置先区分
						mousikomiInfo.setBuken1Kubun(StringUtil.trimAll(keyiyakubukkenList.getInstalationplaceCls()));
						//物件情報1 設置先郵便番号
						mousikomiInfo.setBuken1PostNo(StringUtil.trimAll(keyiyakubukkenList.getInstalationpostalCd()));
						//市町村漢字1
						mousikomiInfo.setBuken1instalationmunicipalityKanjiNm(StringUtil.trimAll(keyiyakubukkenList.getInstalationmunicipalityKanjiNm()));
						//物件情報1 設置先住所 設置先所在地以下名
						mousikomiInfo.setBuken1AddressIka(StringUtil.trimAll(StringUtil.nullToBlank(UnicodeConverter.toEncodedString(keyiyakubukkenList.getInstalationlocationdetailNm(),"MS932"))));
						//ADD BY SUNJIAYANG FOR ITO機種コ－ドを追加 2014/01/17
						//物件情報1 ITO機種コ－ド
						mousikomiInfo.setBuken1ItomodelCd(StringUtil.trimAll(keyiyakubukkenList.getItomodelCd()));
					break;
					//物件情報2
					case 1 :
						//物件情報2 物件名
						mousikomiInfo.setBuken2Nm(StringUtil.trimAll(keyiyakubukkenList.getPropertyNm()));
						//物件情報2 メーカー名
						mousikomiInfo.setBuken2MakerNm(StringUtil.trimAll(keyiyakubukkenList.getMakerNm()));
						//物件情報2 型式
						mousikomiInfo.setBuken2Katasiki(StringUtil.trimAll(keyiyakubukkenList.getPropertymodel()));
						//物件情報2 製造番号
						mousikomiInfo.setBuken2MakeBango(StringUtil.trimAll(keyiyakubukkenList.getManufacturingNo()));
						//物件情報2 台数
						mousikomiInfo.setBuken2Daisu(String.valueOf(keyiyakubukkenList.getPropertyNum()));
						//物件情報2 設置先区分
						mousikomiInfo.setBuken2Kubun(StringUtil.trimAll(keyiyakubukkenList.getInstalationplaceCls()));
						//物件情報2 設置先郵便番号
						mousikomiInfo.setBuken2PostNo(StringUtil.trimAll(keyiyakubukkenList.getInstalationpostalCd()));
						//市町村漢字2
						mousikomiInfo.setBuken2instalationmunicipalityKanjiNm(StringUtil.trimAll(keyiyakubukkenList.getInstalationmunicipalityKanjiNm()));
						//物件情報2 設置先住所 設置先所在地以下名
						mousikomiInfo.setBuken2AddressIka(StringUtil.trimAll(StringUtil.nullToBlank(UnicodeConverter.toEncodedString(keyiyakubukkenList.getInstalationlocationdetailNm(),"MS932"))));
						//ADD BY SUNJIAYANG FOR ITO機種コ－ドを追加 2014/01/17
						//物件情報2 ITO機種コ－ド
						mousikomiInfo.setBuken2ItomodelCd(StringUtil.trimAll(keyiyakubukkenList.getItomodelCd()));
					break;
					//物件情報3
					case 2 :
						//物件情報3 物件名
						mousikomiInfo.setBuken3Nm(StringUtil.trimAll(keyiyakubukkenList.getPropertyNm()));
						//物件情報3 メーカー名
						mousikomiInfo.setBuken3MakerNm(StringUtil.trimAll(keyiyakubukkenList.getMakerNm()));
						//物件情報3 型式
						mousikomiInfo.setBuken3Katasiki(StringUtil.trimAll(keyiyakubukkenList.getPropertymodel()));
						//物件情報3 製造番号
						mousikomiInfo.setBuken3MakeBango(StringUtil.trimAll(keyiyakubukkenList.getManufacturingNo()));
						//物件情報3 台数
						mousikomiInfo.setBuken3Daisu(String.valueOf(keyiyakubukkenList.getPropertyNum()));
						//物件情報3 設置先区分
						mousikomiInfo.setBuken3Kubun(StringUtil.trimAll(keyiyakubukkenList.getInstalationplaceCls()));
						//物件情報3 設置先郵便番号
						mousikomiInfo.setBuken3PostNo(StringUtil.trimAll(keyiyakubukkenList.getInstalationpostalCd()));
						//市町村漢字3
						mousikomiInfo.setBuken3instalationmunicipalityKanjiNm(StringUtil.trimAll(keyiyakubukkenList.getInstalationmunicipalityKanjiNm()));
						//物件情報3 設置先住所 設置先所在地以下名
						mousikomiInfo.setBuken3AddressIka(StringUtil.trimAll(StringUtil.nullToBlank(UnicodeConverter.toEncodedString(keyiyakubukkenList.getInstalationlocationdetailNm(),"MS932"))));
						//ADD BY SUNJIAYANG FOR ITO機種コ－ドを追加 2014/01/17
						//物件情報3 ITO機種コ－ド
						mousikomiInfo.setBuken3ItomodelCd(StringUtil.trimAll(keyiyakubukkenList.getItomodelCd()));
					break;
					//物件情報4
					case 3 :
						//物件情報4 物件名
						mousikomiInfo.setBuken4Nm(StringUtil.trimAll(keyiyakubukkenList.getPropertyNm()));
						//物件情報4 メーカー名
						mousikomiInfo.setBuken4MakerNm(StringUtil.trimAll(keyiyakubukkenList.getMakerNm()));
						//物件情報4 型式
						mousikomiInfo.setBuken4Katasiki(StringUtil.trimAll(keyiyakubukkenList.getPropertymodel()));
						//物件情報4 製造番号
						mousikomiInfo.setBuken4MakeBango(StringUtil.trimAll(keyiyakubukkenList.getManufacturingNo()));
						//物件情報4 台数
						mousikomiInfo.setBuken4Daisu(String.valueOf(keyiyakubukkenList.getPropertyNum()));
						//物件情報4 設置先区分
						mousikomiInfo.setBuken4Kubun(StringUtil.trimAll(keyiyakubukkenList.getInstalationplaceCls()));
						//物件情報4 設置先郵便番号
						mousikomiInfo.setBuken4PostNo(StringUtil.trimAll(keyiyakubukkenList.getInstalationpostalCd()));
						//市町村漢字4
						mousikomiInfo.setBuken4instalationmunicipalityKanjiNm(StringUtil.trimAll(keyiyakubukkenList.getInstalationmunicipalityKanjiNm()));
						//物件情報4 設置先住所 設置先所在地以下名
						mousikomiInfo.setBuken4AddressIka(StringUtil.trimAll(StringUtil.nullToBlank(UnicodeConverter.toEncodedString(keyiyakubukkenList.getInstalationlocationdetailNm(),"MS932"))));
						//ADD BY SUNJIAYANG FOR ITO機種コ－ドを追加 2014/01/17
						//物件情報4 ITO機種コ－ド
						mousikomiInfo.setBuken4ItomodelCd(StringUtil.trimAll(keyiyakubukkenList.getItomodelCd()));
					break;
					//物件情報5
					case 4 :
						//物件情報5 物件名
						mousikomiInfo.setBuken5Nm(StringUtil.trimAll(keyiyakubukkenList.getPropertyNm()));
						//物件情報5 メーカー名
						mousikomiInfo.setBuken5MakerNm(StringUtil.trimAll(keyiyakubukkenList.getMakerNm()));
						//物件情報5 型式
						mousikomiInfo.setBuken5Katasiki(StringUtil.trimAll(keyiyakubukkenList.getPropertymodel()));
						//物件情報5 製造番号
						mousikomiInfo.setBuken5MakeBango(StringUtil.trimAll(keyiyakubukkenList.getManufacturingNo()));
						//物件情報5 台数
						mousikomiInfo.setBuken5Daisu(String.valueOf(keyiyakubukkenList.getPropertyNum()));
						//物件情報5 設置先区分
						mousikomiInfo.setBuken5Kubun(StringUtil.trimAll(keyiyakubukkenList.getInstalationplaceCls()));
						//物件情報5 設置先郵便番号
						mousikomiInfo.setBuken5PostNo(StringUtil.trimAll(keyiyakubukkenList.getInstalationpostalCd()));
						//市町村漢字5
						mousikomiInfo.setBuken5instalationmunicipalityKanjiNm(StringUtil.trimAll(keyiyakubukkenList.getInstalationmunicipalityKanjiNm()));
						//物件情報5 設置先住所 設置先所在地以下名
						mousikomiInfo.setBuken5AddressIka(StringUtil.trimAll(StringUtil.nullToBlank(UnicodeConverter.toEncodedString(keyiyakubukkenList.getInstalationlocationdetailNm(),"MS932"))));
						//ADD BY SUNJIAYANG FOR ITO機種コ－ドを追加 2014/01/17
						//物件情報5 ITO機種コ－ド
						mousikomiInfo.setBuken5ItomodelCd(StringUtil.trimAll(keyiyakubukkenList.getItomodelCd()));
					break;
				}
				//契約書出力用項目 End
			}
			// MOD BY SUNJIAYANG FOR グレードアップを含めての物件を表示しない 2014/01/20 END
			//契約書出力用項目 Start
			//営業部Ｃ
			mousikomiInfo.setSaledeptCd(StringUtil.trimAll(inqOut.getSaledeptCd()));
			//営業部名
			mousikomiInfo.setSaledeptNm(StringUtil.trimAll(inqOut.getSaledeptNm()));
			//承認番号
			mousikomiInfo.setSyoninBango(StringUtil.trimAll(inqOut.getAplNo()));
			//バージョン
			mousikomiInfo.setVersion(StringUtil.trimAll(inqOut.getKeiyakuFileSeq()));
			//申込者情報
			//ApplicantInfoType[] types = inqOut.getApplicant_info();
			List<ApplicantInfoType>  types=new ArrayList<ApplicantInfoType>();
			types=inqOut.getApplicantInfo();
			for (int index = 0; index < types.size(); index ++) {
				ApplicantInfoType type = types.get(index);
				//賃借人（甲）
				if ("0".equals(StringUtil.trimAll(type.getGuarantorCls()))) {
					//ADD BY SUNJIAYANG FOR 簡単契約に申込情報を追加 2013/12/22
					// 取引先コード
					mousikomiInfo.setPartners_cd(type.getPartnersCd());
					//賃借人（甲）　郵便番号
					mousikomiInfo.setTinsyakuPostNo(StringUtil.trimAll(type.getPostalCd()));
					//賃借人（甲）　住所（所在地）カナ 市町村名称カナ
					mousikomiInfo.setTinsyakuAddressKana(StringUtil.trimAll(type.getMunicipalityKanaNm()));
					//賃借人（甲）　住所（所在地）カナ 住所カナ以下名
					mousikomiInfo.setTinsyakuAddressKanaIka(StringUtil.trimAll(type.getAddresskanadetailNm()));
					//賃借人（甲）　住所（所在地）漢字 市町村名称漢字
					mousikomiInfo.setTinsyakuAddressKanzi(StringUtil.trimAll(type.getMunicipalityKanjiNm()));
					//賃借人（甲）　住所（所在地）漢字 住所漢字以下名
					mousikomiInfo.setTinsyakuAddressKanziIka(StringUtil.trimAll(StringUtil.nullToBlank(UnicodeConverter.toEncodedString(type.getAddresskanjidetailNm(),"MS932"))));
					//賃借人（甲）　商号カナ 法人呼称カナ
					mousikomiInfo.setTinsyakuZyogoKana(StringUtil.trimAll(type.getHoujinkanaNm()));
					//賃借人（甲）　商号カナ 申込者氏名カナ
					mousikomiInfo.setTinsyakuMosikomiKana(StringUtil.trimAll(type.getApplicantkanaNm()));
					//賃借人（甲）　商号漢字 法人呼称漢字
					mousikomiInfo.setTinsyakuZyogoKanzi(StringUtil.trimAll(type.getHoujinkanjiNm()));
					//賃借人（甲）　商号漢字 申込者氏名漢字
					mousikomiInfo.setTinsyakuMosikomiKanzi(StringUtil.trimAll(StringUtil.nullToBlank(UnicodeConverter.toEncodedString(type.getApplicantkanjiNm(),"MS932"))));
					//法人呼称前後区分
					mousikomiInfo.setCorporatedesignationbacls(StringUtil.trimAll(type.getCorporatedesignationbaCls()));
					//賃借人（甲）　TEL
					mousikomiInfo.setTinsyakuTel(StringUtil.trimAll(type.getPhoneNo()));
					//Add by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/07/24 Start
					
					//賃借人（甲）　住所（所在地）漢字 市町村コード
					mousikomiInfo.setTinsyakuAddressCD(StringUtil.trimAll(type.getMunicipalityCd()));
					List syakukinmuAddressKanzi_shiku = a031dao.getShiTyouSonNMList(mousikomiInfo.getTinsyakuAddressCD());
					HashMap SyakukinmuAddressList_shiku = (HashMap)syakukinmuAddressKanzi_shiku.get(0);
					//賃借人（甲）　勤務先市町村名称の市区漢字
					mousikomiInfo.setTinsyakuAddressKanzi_shiku(StringUtil.trimAll(SyakukinmuAddressList_shiku.get("SHITYOUSONKANJINM_SHIKU").toString()));
					//賃借人（甲）　勤務先市町村名称の市区カナ
					mousikomiInfo.setTinsyakuAddressKana_shiku(StringUtil.trimAll(SyakukinmuAddressList_shiku.get("SHITYOUSONKANANM_SHIKU").toString()));
					
					//個人法人区分 1 個人 2 事業者 3 法人
					mousikomiInfo.setApplicantcls(StringUtil.trimAll(type.getApplicantCls()));
					if("1".equals(mousikomiInfo.getApplicantcls()) || "2".equals(mousikomiInfo.getApplicantcls())){
						//賃借人（甲）　勤務先部署名漢字
						mousikomiInfo.setSyakukinmuKanzi(StringUtil.trimAll(type.getWorkdeptkanjiNm()));
						//賃借人（甲）　勤務先部署名カナ
						mousikomiInfo.setSyakukinmuKana(StringUtil.trimAll(type.getWorkdeptkanaNm()));
						String[] sorkmail_No = this.separateInstalationpostalCd(type.getWorkmailNo());
						//賃借人（甲）　勤務先郵便番号
						mousikomiInfo.setSyakukinmuPostNo(sorkmail_No[0] + "-" + sorkmail_No[1] );
						//賃借人（甲）　勤務先住所以下名
						mousikomiInfo.setSyakukinmuAddressKanziIka(StringUtil.trimAll(StringUtil.nullToBlank(UnicodeConverter.toEncodedString(type.getWorkaddressdetailNm(),"MS932"))));
						//賃借人（甲）　勤務先住所カナ以下名
						mousikomiInfo.setSyakukinmuAddressKanaIka(StringUtil.trimAll(type.getWorkaddresskanadetailNm()));
						//賃借人（甲）　勤務先市町村コード
						String syakukinmuAddressCD = type.getWorkMunicipalityCd();
						mousikomiInfo.setSyakukinmuAddressCD(StringUtil.trimAll(syakukinmuAddressCD));
						
						List syakukinmuAddressKanzi = a031dao.getShiTyouSonNMList(syakukinmuAddressCD);
						HashMap SyakukinmuAddressList = (HashMap)syakukinmuAddressKanzi.get(0);
						//賃借人（甲）　勤務先市町村名称漢字
						mousikomiInfo.setSyakukinmuAddressKanzi(StringUtil.trimAll(SyakukinmuAddressList.get("SHITYOUSONKANJINM").toString()));
						//賃借人（甲）　勤務先市町村名称カナ
						mousikomiInfo.setSyakukinmuAddressKana(StringUtil.trimAll(SyakukinmuAddressList.get("SHITYOUSONKANANM").toString()));
						//賃借人（甲）　勤務先本代電話番号
						mousikomiInfo.setSyakukinmuTel(StringUtil.trimAll(type.getWorkrepphoneNo()));
					}
				//Add by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/07/24 End
				}
				//連帯保証人Ⅰ
				else if ("1".equals(StringUtil.trimAll(type.getGuarantorCls()))) {
					//連帯保証人Ⅰ 郵便番号
					mousikomiInfo.setHosyo1PostNo(StringUtil.trimAll(type.getPostalCd()));
					//連帯保証人Ⅰ 住所漢字 市町村名称漢字
					mousikomiInfo.setHosyo1AddressKanzi(StringUtil.trimAll(type.getMunicipalityKanjiNm()));
					//連帯保証人Ⅰ 住所漢字 住所漢字以下名
					mousikomiInfo.setHosyo1AddressKanziIka(StringUtil.trimAll(StringUtil.nullToBlank(UnicodeConverter.toEncodedString(type.getAddresskanjidetailNm(),"MS932"))));
					//連帯保証人Ⅰ 住所カナ 市町村名称カナ
					mousikomiInfo.setHosyo1AddressKana(StringUtil.trimAll(type.getMunicipalityKanaNm()));
					//連帯保証人Ⅰ 住所カナ 住所カナ以下名
					mousikomiInfo.setHosyo1AddressKanaIka(StringUtil.trimAll(type.getAddresskanadetailNm()));
					//連帯保証人Ⅰ 自宅電話番号
					mousikomiInfo.setHosyo1Tel(StringUtil.trimAll(type.getPhoneNo()));
				}
				//連帯保証人Ⅱ
				else if ("2".equals(StringUtil.trimAll(type.getGuarantorCls()))) {
					//連帯保証人Ⅱ 郵便番号
					mousikomiInfo.setHosyo2PostNo(StringUtil.trimAll(type.getPostalCd()));
					//連帯保証人Ⅱ 住所漢字 市町村名称漢字
					mousikomiInfo.setHosyo2AddressKanzi(StringUtil.trimAll(type.getMunicipalityKanjiNm()));
					//連帯保証人Ⅱ 住所漢字 住所漢字以下名
					mousikomiInfo.setHosyo2AddressKanziIka(StringUtil.trimAll(StringUtil.nullToBlank(UnicodeConverter.toEncodedString(type.getAddresskanjidetailNm(),"MS932"))));
					//連帯保証人Ⅱ 住所カナ 市町村名称カナ
					mousikomiInfo.setHosyo2AddressKana(StringUtil.trimAll(type.getMunicipalityKanaNm()));
					//連帯保証人Ⅱ 住所カナ 住所カナ以下名
					mousikomiInfo.setHosyo2AddressKanaIka(StringUtil.trimAll(type.getAddresskanadetailNm()));
					//連帯保証人Ⅱ 自宅電話番号
					mousikomiInfo.setHosyo2Tel(StringUtil.trimAll(type.getPhoneNo()));
				}
			}
			
			//契約条件　月額リース料（税抜）
			mousikomiInfo.setKeiyakuZyoukenLeaseMonth(String.valueOf(inqOut.getMonthAmtleaseAmt()));
			//契約条件　リース期間
			mousikomiInfo.setKeiyakuZyoukenLeaseTime(StringUtil.trimAll(inqOut.getCollecttimes()));
			//契約条件　リース料総額（税抜）
			mousikomiInfo.setKeiyakuZyoukenLeaseTotal(String.valueOf(inqOut.getCntAmt()));
			//契約条件　再リース料（税抜）
			mousikomiInfo.setKeiyakuZyoukenReLeaseTotal(String.valueOf(inqOut.getReleaseyearAmt()));
			//取扱店　ストア担当者
			mousikomiInfo.setStoreTantouNm(StringUtil.trimAll(inqOut.getStorecontact1Nm()));
			//取扱店　ストアコード
			mousikomiInfo.setStoreCd(StringUtil.trimAll(inqOut.getStoreCd()));
			
			if (inqOut.getStoreCd() != null && !"".equals(inqOut.getStoreCd())) {
				List list= a031dao.getKeiyakisyoSyuturyokuInfoA031(StringUtil.trimAll(inqOut.getStoreCd()));
				if (list != null && list.size() > 0) {
					A031VO storeInfo = (A031VO)list.get(0);
					//取扱店　郵便番号
					mousikomiInfo.setPostCd(StringUtil.trimAll(storeInfo.getPostCd()));
					//取扱店　住所（漢字）
					mousikomiInfo.setAddress(StringUtil.trimAll(storeInfo.getAddress()));
					//取扱店　住所以下（漢字）
					mousikomiInfo.setAddressIka(StringUtil.trimAll(storeInfo.getAddressIka()));
					//取扱店　電話番号
					mousikomiInfo.setTelphone(StringUtil.trimAll(storeInfo.getTelphone()));
					//取扱店　ストア名称
					mousikomiInfo.setStoreNm(StringUtil.trimAll(storeInfo.getStoreNm()));
				}
			}
			//契約書出力用項目 End
			
		} catch (Exception e) {		
			if("ITOclick".equals(mode)){
				throw new ITODataNotExistException("");
			} else {
				e.printStackTrace();
				logger.debug("Webサービス異常 >> "+e);
				return null;
			}

		}	
		return mousikomiInfo;
	}
	
	/**
	 *  商品区分リストを検索する。
	 *  
	 *  @param なし
	 *  @return 商品区分リスト
	 */
	public List<A028VO01> getHinKbnList() {
		A028VO01 a028vo01 = new A028VO01();
		a028vo01.setAnkCode1(SystemConstant.CODE1_HINKBN);
		//商品区分を検索する。
		List<A028VO01> hinKbnList = a028dao.selectListByCode1A028(a028vo01);
		
		//TODO delete
		A028VO01 mousikomiSumi = new A028VO01();
		mousikomiSumi.setAnkCode2(SystemConstant.STRMSG_HINKBN_08);
		// MOD BY JIMINGLU FOR S0130016 START
		//mousikomiSumi.setNumCode2Seq(-2);
		mousikomiSumi.setNumCode2Seq(-1);
		// MOD BY JIMINGLU FOR S0130016 END
		mousikomiSumi.setKnjCodeName("申込済商品");
		hinKbnList.add(0, mousikomiSumi);
		
		return hinKbnList;
	}
	
	/**
	 *  商品名リストを検索する。
	 *  
	 *  @param ankStrcd ストアコード
	 *  @return 商品名リスト
	 */
	public List<A028VO01> getHinNameList(String ankStrcd) {
		A028VO01 a028vo01 = new A028VO01();
		a028vo01.setAnkCode1(SystemConstant.CODE1_HINKBN);
		a028vo01.setAnkCode12(SystemConstant.CODE1_HINKBN_1);
		a028vo01.setAnkStrcd(ankStrcd);
		//商品名を検索する。
		List<A028VO01> hinNameList = a028dao.selectListByCode2A028(a028vo01);
		
		//物件履歴の商品名を検索する
		List<A028VO01> bukkenRirekiList = a028dao.getBukkenRireki(a028vo01);
		if(bukkenRirekiList != null && bukkenRirekiList.size()>0){
			//その他オプション追加
			// ADD BY JIMINGLU 20130208 FOR S0130016 START
			//A028VO01 otherHin = new A028VO01();
			//otherHin.setAnkCode2(SystemConstant.STRMSG_HINNAM1CMB_OTHER);
			//otherHin.setKnjCodeName(SystemConstant.STRMSG_HINNAM1CMB_OTHER_NM);
			//bukkenRirekiList.add(otherHin);
			// ADD BY JIMINGLU 20130208 FOR S0130016 END
		} else {
			A028VO01 a028vo01_0 = new A028VO01();
			a028vo01_0.setAnkCode3(a028vo01.getAnkCode2());
			a028vo01_0.setKnjCodeName("なし");
			bukkenRirekiList.add(a028vo01_0);
			// ADD BY JIMINGLU 20130208 FOR S0130016 START
			//A028VO01 otherHin = new A028VO01();
			//otherHin.setAnkCode2(SystemConstant.STRMSG_HINNAM1CMB_OTHER);
			//otherHin.setKnjCodeName(SystemConstant.STRMSG_HINNAM1CMB_OTHER_NM);
			//bukkenRirekiList.add(otherHin);
			// ADD BY JIMINGLU 20130208 FOR S0130016 START
		}
		
		for (int i = 0; i < bukkenRirekiList.size(); i++) {
			bukkenRirekiList.get(i).setAnkCode3(SystemConstant.STRMSG_HINKBN_07);
		}
		hinNameList.addAll(bukkenRirekiList);
		return hinNameList;
	}
	
	/**
	 *  再判定チェックを行う。
	 *  
	 *  @param mousikomiInfo 申込情報
	 *  @return String 再判定フラグ 1：要、2：不要
	 */
	public String judgeAgain(A031VO mousikomiInfo) {
		
		String status = "";
		//期間 リース期間
		String styleno = mousikomiInfo.getStyleno();
		//月額リース料
		if (StringUtil.isEmpty(mousikomiInfo.getKetTak())) {
			mousikomiInfo.setKetTak("0");
		}
		//物件価額合計（契約額総額）
		if (StringUtil.isEmpty(mousikomiInfo.getKnTak())) {
			mousikomiInfo.setKnTak("0");
		}
		//物件価額合計（差引残高）
		if (StringUtil.isEmpty(mousikomiInfo.getDeductBalance())) {
			mousikomiInfo.setDeductBalance("0");
		}
		//耐用年数チェックを行う
		//耐用年数チェックの削除 by songzhao 20121113 start
//		if (SystemConstant.STYLENO_LEASE.equals(styleno) && !this.checkRireki(mousikomiInfo)) {
//			logger.debug("耐用年数チェック失敗");
//			return "0";
//		}
		//耐用年数チェックの削除 by songzhao 20121113 end
		try{
			//再判定チェックのWS
//			ESBAplUpdPService service = new ESBAplUpdPServiceLocator();
//			
//			// ESB接続情報をセットする。
//	        Stub stub = (Stub)service.getESBAplUpdPService();
//	        // ユーザ
//	        stub.setUsername(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ESB_WEBSERVICE_USER));
//	        // パスワード
//	        stub.setPassword(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ESB_WEBSERVICE_PWD));
//	        
//	        ESBAplUpdPPortType port = (ESBAplUpdPPortType)stub;
	        
	        
	        AplUpdInType aplUpdInType = new AplUpdInType();
			
			//申込整理番号
			aplUpdInType.setAplNo(mousikomiInfo.getAplNo());
			
			//支払回数
			String collentTimes = "";
			String cnt_amt="";
			//リースの場合
			if (SystemConstant.STYLENO_LEASE.equals(styleno)) {
				//リース期間
				collentTimes = mousikomiInfo.getLeaseKikan();
				if ("1".equals(mousikomiInfo.getPriceRadio())) {
					//月額リース料を選択された。
					//物件価額合計（契約額総額）
					cnt_amt = String.valueOf(Long.parseLong(mousikomiInfo.getKetTak()) * Long.parseLong(collentTimes));
				} else if ("2".equals(mousikomiInfo.getPriceRadio())) {
					//申込金額を選択された。
					//物件価額合計（契約額総額）
					cnt_amt = mousikomiInfo.getKnTak();
				}
			} else if (SystemConstant.STYLENO_lOAN.equals(styleno)) {
				//支払回数
				collentTimes = mousikomiInfo.getCollecttimes();
				//物件価額合計（差引残高）
				cnt_amt = mousikomiInfo.getDeductBalance();
			}
			aplUpdInType.setCollecttimes(collentTimes);
			//月額 = 月額リース料
			aplUpdInType.setMonthAmtleaseAmt(NumberUtil.toLong(mousikomiInfo.getKetTak()));
			
			//総額 = 物件価額合計
			aplUpdInType.setCntAmt(NumberUtil.toLong(cnt_amt));
			//申込record_version
			aplUpdInType.setRecordversion(mousikomiInfo.getRecordVersion());
			
			//再判定要否フラグ
			aplUpdInType.setJudgeFlag("");

	        Date currentTime = new Date();
	        //変更日
	        aplUpdInType.setUpdatedate(new SimpleDateFormat("yyyyMMdd").format(currentTime));
	        //変更時間
	        aplUpdInType.setUpdatetime(new SimpleDateFormat("HHmmss").format(currentTime));
	        //変更担当者コード
	        aplUpdInType.setUpdateuserid(mousikomiInfo.getUpdateUserId());
	        //変更担当者名
	        aplUpdInType.setUpdateusername(mousikomiInfo.getUpdateUserName());
	        //変更ストアコード
	        aplUpdInType.setUpdatestorecd(mousikomiInfo.getUpdateStoreCd());
			//ADD BY SUNJIAYANG 2014/10/04 FOR GEA3_SECOND No.27:申込コメント・納品予定日を追加します Start
			//予定管理レコードバージョン
	        aplUpdInType.setSalesRecordversion(NumberUtil.toLong(mousikomiInfo.getItoSalesVersion()));
			//ADD BY SUNJIAYANG 2014/10/04 FOR GEA3_SECOND No.27:申込コメント・納品予定日を追加します End
	        //(1-999)物件
	        List bukkenList = mousikomiInfo.getBukkenList();
	        
	        //AplUpdPrptInType[] aplUpdPrptInType = new AplUpdPrptInType[bukkenList.size()];
	        List<AplUpdPrptInType> aplUpdPrptInType=new ArrayList<AplUpdPrptInType>();
	        for (int i = 0;i < bukkenList.size();i++) {
	        	A031VO01 a031VO01 = (A031VO01)bukkenList.get(i);
	        	
	        	AplUpdPrptInType bukken = new AplUpdPrptInType();
	        	
	        	//物件番号
	        	String property_no  = "000".substring(0, (3 - String.valueOf(i + 1).length())) + String.valueOf(i + 1);
	        	bukken.setPropertyNo(property_no);
	        	//品番 = 商品名コード
	        	bukken.setItomodelCd(a031VO01.getHinCd());
	        	//商品区分=物件履歴 AND 商品名=その他 の場合,商品名=自由入力欄の内容
	        	if (SystemConstant.STRMSG_HINKBN_07.equals(a031VO01.getHinKbn())
	        			&& SystemConstant.STRMSG_HINNAM1CMB_OTHER.equals(a031VO01.getHinCd())) {
	        		bukken.setPropertyNm(a031VO01.getFreeInput());
	        	//その以外、商品名=選択された商品名
	        	} else {
	        		bukken.setPropertyNm(a031VO01.getHinNm());
	        	}
	        	//メ－カ－名[任意]
	        	bukken.setMakerNm(a031VO01.getMakerNm());
	        	//物件単価[任意]
	        	bukken.setPropertyprice(NumberUtil.toLong(a031VO01.getPrice()));
	        	//製造番号[任意]
	        	bukken.setManufacturingNo(a031VO01.getManufacturingNo());
	        	//型式[任意]
	        	bukken.setPropertymodel(a031VO01.getKata());
	        	//数量
	        	bukken.setPropertyNum(NumberUtil.toLong(a031VO01.getHinNum()));
	        	//設置先区分
	        	bukken.setInstalationplaceCls(a031VO01.getSechiKbn());
	        	//設置先郵便番号
	        	bukken.setInstalationpostalCd(a031VO01.getSechizipNo());
	        	//設置先市町村コード
	        	bukken.setInstalationmunicipalityCd(a031VO01.getSechishikucd());
	        	//設置先所在地以下名
	        	bukken.setInstalationlocationdetailNm(a031VO01.getSechiJuShoDetail());

	        	//aplUpdPrptInType[i] = bukken;
	        	aplUpdPrptInType.add(bukken);
	        }
	        
	      //  aplUpdInType.setApl_prpt(aplUpdPrptInType);
	        aplUpdInType.getAplPrpt().addAll(aplUpdPrptInType);
			/** 再判定チェックのWSを呼び出す */
			//AplUpdOutType inqOut = port.aplUpdChk(aplUpdInType);
			boolean flag = webserviceManager.aplUpdChk(aplUpdInType);//TODO
			AplUpdOutType inqOut=null;
			if (flag) {
				inqOut=(AplUpdOutType) webserviceManager.getResult();
				//ステータス 0：失敗、1：再判定要、2：再判定不要
				status = inqOut.getStatus();
			}else{
				status="0";
			}
			
			//失敗の場合
			if ("0".equals(status)){
				//エラーメッセージ出す。
				logger.debug("再判定チェック失敗 >> " + inqOut.getMessage());
				getBusinessMessageList().add(inqOut.getMessage());
			}
	        
		} catch (Exception e) {
			e.printStackTrace();
			logger.debug("Webサービス異常 >> "+e);
		}
		return status;
	}
	
	/**
	 *  耐用年数チェックを行う。
	 *  
	 *  @param mousikomiInfo 申込情報
	 *  @return boolean true：正確、fals：エラー
	 */
//	private boolean checkRireki(A031VO mousikomiInfo) {
//		A028VO01 a028vo01 = new A028VO01();
//		//ストアコード
//		a028vo01.setAnkStrcd(mousikomiInfo.getUpdateStoreCd());
//		
//		//物件履歴の商品と耐用年数を検索する
//		List<A028VO01> bukkenRirekiList = a028dao.getBukkenRireki(a028vo01);
//		
//		Map historyBukken = new HashMap<String, Integer>();
//		
//		for (int i = 0; i < bukkenRirekiList.size(); i++) {
//			historyBukken.put(bukkenRirekiList.get(i).getAnkCode2(), new Integer(bukkenRirekiList.get(i).getNumDurableYears()));
//		}
//		//最短のリース期間
//		int minYearNum = 0;
//		//最長のリース期間
//		int maxYearNum = 0;
//		//耐用年数配列
//		int [] yearArray = new int[mousikomiInfo.getBukkenList().size()];
//		//入力する物件をループする
//		for (int i = 0; i < mousikomiInfo.getBukkenList().size(); i++) {
//			
//			//一つの物件情報
//			A031VO01 bukkenInfo = (A031VO01) mousikomiInfo.getBukkenList().get(i);
//			//その他の場合チェックを行わない
//			if (SystemConstant.STRMSG_HINNAM1CMB_OTHER.equals(bukkenInfo.getHinCd())){
//				continue;
//			}
//			
//			//耐用年数
//			int yearNum;
//			
//			A028VO01 hinCd = new A028VO01();
//			//物件コードをセットする
//			hinCd.setAnkCode2(bukkenInfo.getHinCd());
//			
//			//ITO機種ｺｰﾄﾞマスタから物件コードにより耐用年数を検索する
//			List<A028VO01> itoInfo = a028dao.selectListNumDurableYears(hinCd);
//			
//			//検索結果がない、且つ物件履歴の商品の中に該当物件がある場合
//			if(itoInfo.size() == 0 && historyBukken.containsKey(bukkenInfo.getHinCd())){
//				//耐用年数 = 履歴情報の耐用年数
//				yearNum = ((Integer)historyBukken.get(bukkenInfo.getHinCd())).intValue();
//				
//				A028VO01 numDurableYears = new A028VO01();
//				//物件コード
//				numDurableYears.setAnkCode2(bukkenInfo.getHinCd());
//				//耐用年数
//				numDurableYears.setNumDurableYears(yearNum);
//				//商品名
//				numDurableYears.setKnjhinnam1(bukkenInfo.getMousikomiSumiHinNm());
//				
//				//履歴情報の耐用年数をITO機種ｺｰﾄﾞマスタに登録する
//				a028dao.insertListNumDurableYears(numDurableYears);
//				
//			//検索結果がある場合
//			} else if(itoInfo.size() != 0){
//				//耐用年数 = ITO機種ｺｰﾄﾞマスタの耐用年数
//				yearNum = itoInfo.get(0).getNumDurableYears();
//				
//			//検索結果がない、且つ物件履歴の商品の中に該当物件がない場合
//			} else {
//				//申込済商品の耐用年数を耐用年数マスタに登録する。
//				if (bukkenInfo.getDurableyears() != null && !"".equals(bukkenInfo.getDurableyears())) {
//					yearNum = Integer.parseInt(bukkenInfo.getDurableyears());
//					
//					A028VO01 a028vo = new A028VO01();
//					//物件コード
//					a028vo.setAnkCode2(bukkenInfo.getHinCd());
//					//耐用年数
//					a028vo.setNumDurableYears(yearNum);
//					//商品名
//					a028vo.setKnjhinnam1(bukkenInfo.getMousikomiSumiHinNm());
//					
//					//履歴情報の耐用年数をITO機種ｺｰﾄﾞマスタに登録する
//					a028dao.insertListNumDurableYears(a028vo);
//				} else {
//					yearNum = 0;
//				}
//			}
//			yearArray[i] = yearNum;
//		}
//		//耐用年数のチェック
//		if (!CheckUtils.checkTaiyouNensu(0, yearArray ,mousikomiInfo.getLeaseKikan(), 2)) {
//			addBusinessMessage(MessageConstant.ERR064);
//			return false;
//		}
//		return true;
//	}
	
	/**
	 *  申込内容変更Webserviceを呼び出す。
	 *  
	 *  @param mousikomiInfo 申込情報
	 *  @return String 更新結果 0：失敗、1：成功
	 */
	public String updateMousikomiInfo(A031VO mousikomiInfo) {
		
		String status = "";
		try{
			//申込内容変更のWS
//			ESBAplUpdPService service = new ESBAplUpdPServiceLocator();
//			
//			// ESB接続情報をセットする。
//	        Stub stub = (Stub)service.getESBAplUpdPService();
//	        // ユーザ
//	        stub.setUsername(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ESB_WEBSERVICE_USER));
//	        // パスワード
//	        stub.setPassword(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ESB_WEBSERVICE_PWD));
//	        
//	        ESBAplUpdPPortType port = (ESBAplUpdPPortType)stub;
	        
	        
	        AplUpdInType aplUpdInType = new AplUpdInType();
			
			//申込整理番号
			aplUpdInType.setAplNo(mousikomiInfo.getAplNo());
			
			//期間 リース期間/支払回数
			String styleno = mousikomiInfo.getStyleno();
			String collentTimes = "";
			String cnt_amt="";
			//リースの場合
			if (SystemConstant.STYLENO_LEASE.equals(styleno)) {
				//リース期間
				collentTimes = mousikomiInfo.getLeaseKikan();
				if ("1".equals(mousikomiInfo.getPriceRadio())) {
					//物件価額合計（契約額総額）
					cnt_amt = String.valueOf(Long.parseLong(collentTimes) * Long.parseLong(mousikomiInfo.getKetTak()));
				} else if ("2".equals(mousikomiInfo.getPriceRadio())) {
					//物件価額合計（契約額総額）
					cnt_amt = mousikomiInfo.getKnTak();
				}
			} else if (SystemConstant.STYLENO_lOAN.equals(styleno)) {
				//支払回数
				collentTimes = mousikomiInfo.getCollecttimes();
				//物件価額合計（差引残高）
				cnt_amt = mousikomiInfo.getDeductBalance();
			}
			aplUpdInType.setCollecttimes(collentTimes);
			//月額 = 月額リース料
			aplUpdInType.setMonthAmtleaseAmt(NumberUtil.toLong(mousikomiInfo.getKetTak()));
			
			//総額 = 物件価額合計
			aplUpdInType.setCntAmt(NumberUtil.toLong(cnt_amt));
			//申込record_version
			aplUpdInType.setRecordversion(mousikomiInfo.getRecordVersion());
			
			//ADD BY SUNJIAYANG 2014/06/13 FOR GEA3_SECOND No.27:申込コメント・納品予定日を追加します START
			//納品予定日
			aplUpdInType.setDeliveryscheduleDt(mousikomiInfo.getNouDt().replaceAll("/", ""));
			//コメント
			aplUpdInType.setSecondcomment(mousikomiInfo.getBusCmt());
			//予定管理レコードバージョン
			aplUpdInType.setSalesRecordversion(NumberUtil.toLong(mousikomiInfo.getItoSalesVersion()));
			//ADD BY SUNJIAYANG 2014/06/13 FOR GEA3_SECOND No.27:申込コメント・納品予定日を追加します END
			
			//再判定要否フラグ
			aplUpdInType.setJudgeFlag(mousikomiInfo.getJudgeFlag());

	        Date currentTime = new Date();
	        //変更日
	        aplUpdInType.setUpdatedate(new SimpleDateFormat("yyyyMMdd").format(currentTime));
	        
	        //変更時間
	        aplUpdInType.setUpdatetime(new SimpleDateFormat("HHmmss").format(currentTime));
	        //変更担当者コード
	        aplUpdInType.setUpdateuserid(mousikomiInfo.getUpdateUserId());
	        //変更担当者名
	        aplUpdInType.setUpdateusername(mousikomiInfo.getUpdateUserName());
	        //変更ストアコード
	        aplUpdInType.setUpdatestorecd(mousikomiInfo.getUpdateStoreCd());
	        
	        //(1-999)物件
	        List bukkenList = mousikomiInfo.getBukkenList();
	        // ADD BY SUNJIAYANG FOR グレードアップを含めての物件を表示しない 2014/01/20 START
	        List bukkenList_gureto = mousikomiInfo.getBukkenList_gureto();
	        if(bukkenList_gureto.size()>0){
	        	bukkenList.add(bukkenList_gureto.get(0));
	        }
	        // ADD BY SUNJIAYANG FOR グレードアップを含めての物件を表示しない 2014/01/20 END
	        //AplUpdPrptInType[] aplUpdPrptInType = new AplUpdPrptInType[bukkenList.size()];
	        List<AplUpdPrptInType> aplUpdPrptInType=new ArrayList<AplUpdPrptInType>();
	        for (int i = 0;i < bukkenList.size();i++) {
	        	A031VO01 a031VO01 = (A031VO01)bukkenList.get(i);
	        	
	        	AplUpdPrptInType bukken = new AplUpdPrptInType();
	        	
	        	//物件番号
	        	String property_no  = "000".substring(0, (3 - String.valueOf(i + 1).length())) + String.valueOf(i + 1);
	        	bukken.setPropertyNo(property_no);
	        	//品番 = 商品名コード
	        	bukken.setItomodelCd(a031VO01.getHinCd());
	        	//商品区分=物件履歴 AND 商品名=その他 の場合,商品名=自由入力欄の内容
	        	if (SystemConstant.STRMSG_HINKBN_07.equals(a031VO01.getHinKbn())
	        			&& SystemConstant.STRMSG_HINNAM1CMB_OTHER.equals(a031VO01.getHinCd())) {
	        		bukken.setPropertyNm(a031VO01.getFreeInput());
	        	//その以外、商品名=選択された商品名
	        	} else {
	        		bukken.setPropertyNm(a031VO01.getHinNm());
	        	}
	        	//メ－カ－名[任意]
	        	bukken.setMakerNm(a031VO01.getMakerNm());
	        	//物件単価[任意]
	        	bukken.setPropertyprice(NumberUtil.toLong(a031VO01.getPrice()));
	        	//製造番号[任意]
	        	bukken.setManufacturingNo(a031VO01.getManufacturingNo());
	        	//型式[任意]
	        	bukken.setPropertymodel(a031VO01.getKata());
	        	//数量
	        	bukken.setPropertyNum(NumberUtil.toLong(a031VO01.getHinNum()));
	        	//設置先区分
	        	bukken.setInstalationplaceCls(a031VO01.getSechiKbn());
	        	//設置先郵便番号
	        	bukken.setInstalationpostalCd(a031VO01.getSechizipNo());
	        	//設置先市町村コード
	        	bukken.setInstalationmunicipalityCd(a031VO01.getSechishikucd());
	        	//設置先所在地以下名
	        	bukken.setInstalationlocationdetailNm(a031VO01.getSechiJuShoDetail());

	        	//aplUpdPrptInType[i] = bukken;
				aplUpdPrptInType.add(bukken);
	        }
	        
	        //aplUpdInType.setApl_prpt(aplUpdPrptInType);
			aplUpdInType.getAplPrpt().addAll(aplUpdPrptInType);
	        
			/** 申込内容変更のWSを呼び出す */
//			AplUpdOutType inqOut = port.aplUpd(aplUpdInType);
			boolean flag = webserviceManager.aplUpd(aplUpdInType);//TODO
	        AplUpdOutType inqOut=null;
			if (flag) {
				inqOut=(AplUpdOutType) webserviceManager.getResult();
				//ステータス 0：失敗、1：成功
				status = inqOut.getStatus();
			}else{
				status ="0";
			}
			
			//失敗の場合
			if ("0".equals(status)){
				//エラーメッセージ出す。
				logger.debug("申込内容変更失敗 >> " + inqOut.getMessage());
				getBusinessMessageList().add(inqOut.getMessage());
			}
			
			mousikomiInfo.setUpdateTime(new SimpleDateFormat("yyyy年MM月dd日　HH：mm").format(currentTime));
			// ADD BY LIQIANG 20131118 FOR 審査結果一覧（既存申込改修) START
			// SEQ番号
			mousikomiInfo.setNumSeq(a031dao.getNumseqA031().getNumSeq());
			// 申込変更履歴追加
			this.insertChangeApplyChangeRecord(mousikomiInfo);
			// Second申込履歴追加
			this.insertChangeApplyRecord(mousikomiInfo);
			// 申込物件情報追加
			this.insertChangeApplyThings(mousikomiInfo);
			// ADD BY LIQIANG 20131118 FOR 審査結果一覧（既存申込改修) END
	        
		} catch (Exception e) {
			e.printStackTrace();
			logger.debug("Webサービス異常 >> "+e);
		}
		return status;
	}
	
	 //ADD BY LIQIANG 20131118 FOR 審査結果一覧（既存申込改修) START
	/**
	 * 申込変更履歴追加
	 * @param mousikomiInfo 申込情報
	 */
	public void insertChangeApplyChangeRecord(A031VO mousikomiInfo){
		
		//期間 リース期間/支払回数
		String styleno = mousikomiInfo.getStyleno();
		// 期間
		String collentTimes = "";
		// 総額 
		String cnt_amt="";
		//リースの場合
		if (SystemConstant.STYLENO_LEASE.equals(styleno)) {
			//リース期間
			collentTimes = mousikomiInfo.getLeaseKikan();
			// 物件価格合計金額選択は"1"の場合
			if ("1".equals(mousikomiInfo.getPriceRadio())) {
				//物件価額合計（契約額総額）
				cnt_amt = String.valueOf(Long.parseLong(collentTimes) * Long.parseLong(mousikomiInfo.getKetTak()));
			// 物件価格合計金額選択は"2"の場合
			} else if ("2".equals(mousikomiInfo.getPriceRadio())) {
				//物件価額合計（契約額総額）
				cnt_amt = mousikomiInfo.getKnTak();
			}
		} else if (SystemConstant.STYLENO_lOAN.equals(styleno)) {
			//支払回数
			collentTimes = mousikomiInfo.getCollecttimes();
			//物件価額合計（差引残高）
			cnt_amt = mousikomiInfo.getDeductBalance();
		}
		// 期間
		mousikomiInfo.setLeaseKikan(collentTimes);
		//総額 = 物件価額合計
		mousikomiInfo.setKnTak(cnt_amt);
		// 申込変更履歴追加
		a031dao.insertChangeApplyChangeRecord(mousikomiInfo);
	}
	
	/**
	 * Second申込履歴追加
	 * @param mousikomiInfo 申込情報
	 */
	public void insertChangeApplyRecord(A031VO mousikomiInfo){
		
		// Second申込履歴追加
		a031dao.insertChangeApplyRecord(mousikomiInfo);
	}
	
	/**
	 * 申込物件情報追加
	 * @param mousikomiInfo 申込情報
	 */
	public void insertChangeApplyThings(A031VO mousikomiInfo) {

		// 申込物件情報のVO
		ChangeApplyThingsVO changeApplyThingsVO = new ChangeApplyThingsVO();
  
		// SEQ番号
		changeApplyThingsVO.setNumSeq(mousikomiInfo.getNumSeq());
		// 期間 リース期間/支払回数
		String styleno = mousikomiInfo.getStyleno();
		// 期間
		String collentTimes = "";
		// 総額
		String cnt_sogak = "";
		// 物件価額
		String cnt_bkngak = "";
		// リースの場合
		if (SystemConstant.STYLENO_LEASE.equals(styleno)) {
			// リース期間
			collentTimes = mousikomiInfo.getLeaseKikan();
			if ("1".equals(mousikomiInfo.getPriceRadio())) {
				// 総額
				cnt_sogak = String.valueOf(Long.parseLong(collentTimes)
						* Long.parseLong(mousikomiInfo.getKetTak()));
			} else if ("2".equals(mousikomiInfo.getPriceRadio())) {
				// 物件価額合計
				cnt_bkngak = mousikomiInfo.getKnTak();
			}
		} else if (SystemConstant.STYLENO_lOAN.equals(styleno)) {
			// 支払回数
			collentTimes = mousikomiInfo.getCollecttimes();
			// 物件価額合計（差引残高）
			cnt_bkngak = mousikomiInfo.getDeductBalance();
		}
		// 期間はnull
		if(collentTimes.equals("")) {
			changeApplyThingsVO.setNumKiKan(NumberUtil.toInt("0"));
		} else {
			// 期間
			changeApplyThingsVO.setNumKiKan(NumberUtil.toInt(collentTimes));
		}
		
		// 月額はnull
		if(mousikomiInfo.getKetTak().equals("")) {
			changeApplyThingsVO.setNumGetGak(NumberUtil.toInt("0"));
		} else {
			// 月額 = 月額リース料
			changeApplyThingsVO.setNumGetGak(NumberUtil.toInt(mousikomiInfo.getKetTak()));
		}
		// 総額はnull
		if(cnt_sogak.equals("")) {
			changeApplyThingsVO.setNumSoGak(NumberUtil.toInt("0"));
		} else {
			// 総額
			changeApplyThingsVO.setNumSoGak(NumberUtil.toInt(cnt_sogak));
		}
		// 物件価額はnull
		if(cnt_bkngak.equals("")){
			changeApplyThingsVO.setNumBknGak(NumberUtil.toInt("0"));	
		} else {
			// 物件価額
			changeApplyThingsVO.setNumBknGak(NumberUtil.toInt(cnt_bkngak));
		}
		
		// ADD BY SUNJIAYANG 2014/06/04 FOR GEA3_SECOND No.27:申込コメント・納品予定日を追加します START
		// 納品予定日
		changeApplyThingsVO.setNumNouDt(mousikomiInfo.getNouDt().replace("/", ""));
		// コメント
		changeApplyThingsVO.setNumBusCmt(mousikomiInfo.getBusCmt());
		// ADD BY SUNJIAYANG 2014/06/04 FOR GEA3_SECOND No.27:申込コメント・納品予定日を追加します END
		
		// (1-5)物件
		List ThingsList = mousikomiInfo.getBukkenList();

		// 物件番号
		int count = 0;
		for (int index = 0; index < ThingsList.size(); index++) {
			A031VO01 a031VO01 = (A031VO01) ThingsList.get(index);
			if (a031VO01.getHinCd() != null && !"".equals(a031VO01.getHinCd())) {
				// 物件番号
				count++;
				changeApplyThingsVO.setAnkNum(count);
				changeApplyThingsVO.setAnkHinban(a031VO01.getHinCd());
				// 商品区分=物件履歴 AND 商品名=その他 の場合,商品名=自由入力欄の内容
				if (SystemConstant.STRMSG_HINKBN_07
						.equals(a031VO01.getHinKbn())
						&& SystemConstant.STRMSG_HINNAM1CMB_OTHER
								.equals(a031VO01.getHinCd())) {
					changeApplyThingsVO.setKnjHinNam(a031VO01.getFreeInput());
					// その以外、商品名=選択された商品名
				} else {
					// 商品名
					changeApplyThingsVO.setKnjHinNam(a031VO01.getHinNm());
				}
				// メ－カ－名[任意]
				changeApplyThingsVO.setKnjMekaNm(a031VO01.getMakerNm());
				// 型式[任意]
				changeApplyThingsVO.setAnkKata(a031VO01.getKata());
				// 製造番号[任意]
				changeApplyThingsVO.setAnkSeiZaoNum(a031VO01
						.getManufacturingNo());
				// 数量はnull
				if(a031VO01.getHinNum().equals("")) {
					changeApplyThingsVO.setNumSu(NumberUtil.toInt("0"));
				} else {
					// 数量
					changeApplyThingsVO.setNumSu(NumberUtil.toInt(a031VO01.getHinNum()));
				}
				// 設置先区分
				changeApplyThingsVO.setAnkSechikBn(a031VO01.getSechiKbn());
				// 設置先郵便番号
				changeApplyThingsVO.setAnkSechiZiPno(a031VO01.getSechizipNo());
				// 設置先市町村コード
				changeApplyThingsVO.setAnkSechiShiKuCd(a031VO01
						.getSechishikucd());
				// 設置先住所市区以下
				changeApplyThingsVO.setKnjSechijuSho(a031VO01
						.getSechiJuShoDetail());
				// 作成者ID
				changeApplyThingsVO.setAnkCreatorCd(mousikomiInfo
						.getAnkCreatorCd());
				// 申込物件情報追加
				a031dao.insertChangeApplyThings(changeApplyThingsVO);
			}

		}

	}
	// ADD BY LIQIANG 20131118 FOR 審査結果一覧（既存申込改修) END

	private String [] separateInstalationpostalCd(String instalationpostalCd){
		String[] codes = new String[]{"", ""};
		
		if (StringUtil.isEmpty(instalationpostalCd)) {
			return codes;
		}
		
		if(instalationpostalCd.length() > 2) {
			codes[0] = instalationpostalCd.substring(0, 3);
		} else {
			codes[0] = instalationpostalCd;
		}
		
		if(instalationpostalCd.length() > 3) {
			codes[1] = instalationpostalCd.substring(3, instalationpostalCd.length());
		} else {
			codes[1] = "";
		}
		
		
		return codes;
	}
	
	public WebserviceManager getWebserviceManager() {
		return webserviceManager;
	}

	public void setWebserviceManager(WebserviceManager webserviceManager) {
		this.webserviceManager = webserviceManager;
	}
	
	// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 start
	public List getStoreCdbySecom(String storeCd){
		return a031dao.getStoreCdbySecom(storeCd);	
	}
	// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 end
}
