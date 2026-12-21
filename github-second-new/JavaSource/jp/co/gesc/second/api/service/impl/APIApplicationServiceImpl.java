package jp.co.gesc.second.api.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.BaseBusinessService;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.util.PcToAcosUtility;
import jp.co.gesc.base.util.StringCheck;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.UtlElementConverterForNayose;
import jp.co.gesc.second.api.base.APIConstant;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.dao.APIApplicationGetDao;
import jp.co.gesc.second.api.dao.APICommonDao;
import jp.co.gesc.second.api.model.Address;
import jp.co.gesc.second.api.model.Application;
import jp.co.gesc.second.api.model.ApplicationDetail;
import jp.co.gesc.second.api.model.Product;
import jp.co.gesc.second.api.model.RequestHeader;
import jp.co.gesc.second.api.model.Store;
import jp.co.gesc.second.api.service.APIApplicationService;
import jp.co.gesc.second.api.util.Common;
import jp.co.gesc.second.service.A029Service;
import jp.co.gesc.second.service.A031Service;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.valueobject.A026VO01;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.A027VO03;
import jp.co.gesc.second.valueobject.A029VO01;
import jp.co.gesc.second.valueobject.A031VO;
import jp.co.gesc.second.valueobject.A031VO01;
import jp.co.gesc.second.webservice.WebserviceManager;
import jp.gecapital.schema.ei.ito.apl.AplSearchInType;
import jp.gecapital.schema.ei.ito.apl.AplSearchOutDetail;
import jp.gecapital.schema.ei.ito.apl.AplSearchOutType;
import jp.gecapital.schema.ei.ito.apl.AplUpdInType;
import jp.gecapital.schema.ei.ito.apl.AplUpdOutType;

public class APIApplicationServiceImpl extends BaseBusinessServiceImpl implements APIApplicationService{


    private A031Service a031Service;
    private A029Service a029Service;

    private SecondService secondService;
    private WebserviceManager webserviceManager;
    private APIApplicationGetDao apiApplicationGetDao;
    private APICommonDao apiCommonDao;

    /**
     * @return a031Service
     */

    public APIApplicationServiceImpl(){
    }

    public A031Service getA031Service() {
        return a031Service;
    }

    public APICommonDao getApiCommonDao() {
        return apiCommonDao;
    }

    public void setApiCommonDao(APICommonDao apiCommonDao) {
        this.apiCommonDao = apiCommonDao;
    }

    /**
     * @param a031Service セットする a031Service
     */
    public void setA031Service(A031Service a031Service) {
        ((BaseBusinessService)a031Service).setBusinessMessageList(new ArrayList<String>());
        this.a031Service = a031Service;
    }

    /**
     * @return secondService
     */
    public SecondService getSecondService() {
        return secondService;
    }

    /**
     * @param secondService セットする secondService
     */
    public void setSecondService(SecondService secondService) {
        ((BaseBusinessService)secondService).setBusinessMessageList(new ArrayList<String>());
        this.secondService = secondService;
    }

    /**
     * @return a029Service
     */
    public A029Service getA029Service() {
        return a029Service;
    }

    /**
     * @param a029Service セットする a029Service
     */
    public void setA029Service(A029Service a029Service) {
        ((BaseBusinessService)a029Service).setBusinessMessageList(new ArrayList<String>());
        this.a029Service = a029Service;
    }

    /**
     * @return webserviceManager
     */
    public WebserviceManager getWebserviceManager() {
        return webserviceManager;
    }

    /**
     * @param webserviceManager セットする webserviceManager
     */
    public void setWebserviceManager(WebserviceManager webserviceManager) {
        this.webserviceManager = webserviceManager;
    }

    public APIApplicationGetDao getApiApplicationGetDao() {
        return apiApplicationGetDao;
    }

    public void setApiApplicationGetDao(APIApplicationGetDao apiApplicationGetDao) {
        this.apiApplicationGetDao = apiApplicationGetDao;
    }

    @Override
    public APIResponse postApplication(RequestHeader reqHeader, Application apl) {

        APIResponse res = new APIResponse();

        List<String> tableNameList = new ArrayList<String>();
        tableNameList.add(SystemConstant.TB_WEBMAOWUSHIKOMITAIYAOU);
        // テーブル（un1m009）利用可能性チェック（利用不可能場合、サービスご利用可能時間帯 平日・土 8：00 ～ 24：00）
        int tableFlag = secondService.IsDBEnale(tableNameList);
        // テーブル利用不可能能の場合
        if (tableFlag == 0)
            return res.setBizError( MessageConstant.ERR005);

        //ストアコード
        if (StringUtil.isEmpty(apl.getStoreCd()))
            return res.setBizError( MessageConstant.ERR012,"ストアコード");

        if (!apiCommonDao.isExistStore(apl.getStoreCd()))
            return res.setBizError(MessageConstant.ERR026);

        Store store = apiCommonDao.getStoreStyles(apl.getStoreCd());
        if (store != null) {
            store = Common.setStoreLeaseLoan(store);       
            switch (apl.getStyleNo()) {
            	case APIConstant.API_APP_STYLE_LOAN: //504
            		if (!"1".equals(store.getLoanFlag()))
            			res.setBizError( MessageConstant.ERR138,"ビジネスローン");
            		break;
            	case APIConstant.API_APP_STYLE_LEASE://701
            		if (!"1".equals(store.getLeaseFlag()))
            			res.setBizError( MessageConstant.ERR138,"リース");
            		break;
            }
        }else {
        	return res.setBizError(MessageConstant.ERR026);
        }
        
        
        //ストア名
        if (StringUtil.isEmpty(apl.getStoreNm()))
            return res.setBizError(MessageConstant.ERR012,"ストア名称");
        if (apl.getStoreNm().length()>50)
            return res.setBizError(MessageConstant.ERR013,"ストア名称","50");

        //申込形態（新規、増設、GU、GUP）
        if (StringUtil.isBlank(apl.getAppType()))
            return res.setBizError( MessageConstant.ERR012,"申込形態");

        //取引種類（リース OR ビジネスローン）
        if (StringUtil.isEmpty(apl.getStyleNo()))
            return res.setBizError(MessageConstant.ERR012,"取引種類");

        ////////////////////////////////////////////////////////////
        //法人呼称

        if (StringUtil.isEmpty(apl.getCorporateCase()))
            return res.setBizError(MessageConstant.ERR012,"法人呼称");

        if (!StringUtil.isBlank(apl.getCorporateCase())) {
            String corporateCaseCode = apiApplicationGetDao.getCorporateCaseCode(apl.getCorporateCase());
            if (corporateCaseCode != null) {
                apl.setCorporateCase(corporateCaseCode);
            } else {
                apl.setCorporateCase("");
                apl.setCorporateCaseBorA("");
            }
        }

        //法人呼称前後区分
        if (!StringUtil.isEmpty(apl.getCorporateCase()) && StringUtil.isEmpty(apl.getCorporateCaseBorA()))
            return res.setBizError( MessageConstant.ERR012,"法人呼称前後区分");

        //社外
        if (APIConstant.API_USER_TYPE_EXTERNAL.equals(reqHeader.getUserDiv())) {
           //ビジネスローン.
            if (APIConstant.API_APP_STYLE_LOAN.equals(apl.getStyleNo())) {
                switch (apl.getCorporateCase()) {
                    case "07":return res.setBizError( MessageConstant.ERR069);
                    case "45":return res.setBizError( MessageConstant.ERR070);
                    case "53":return res.setBizError( MessageConstant.ERR071);
                }
            }

        }

        //申込者カナ名
        if (StringUtil.isEmpty(apl.getApplicantkana()))
            return res.setBizError(MessageConstant.ERR012,"申込者カナ名");
        if (apl.getApplicantkana().getBytes().length > 30)
            return res.setBizError(MessageConstant.ERR043,"申込者カナ名","30");
        String strCvt = PcToAcosUtility.pcToAcos(apl.getApplicantkana());
        if (strCvt.getBytes().length > 30)
            return res.setBizError(MessageConstant.ERR043,"申込者カナ名","30");
        if (!Common.isRightKeiNam(apl.getApplicantkana()))
            return res.setBizError( MessageConstant.ERR019,"申込者カナ名");
        if(!UtlElementConverterForNayose.checkCorpKana(apl.getCorporateCase(),apl.getApplicantkana()))
            return res.setBizError( MessageConstant.ERR061,"申込者カナ名");

        //申込者漢字名
        if (StringUtil.isEmpty(apl.getApplicantkanji()))
            return res.setBizError( MessageConstant.ERR012,"申込者漢字名");
        if (apl.getApplicantkanji().getBytes().length > 60)
            return res.setBizError(MessageConstant.ERR014,"申込者漢字名","30");
        if (!StringCheck.isANKCheck2(apl.getApplicantkanji()))
            return res.setBizError( MessageConstant.ERR019,"申込者漢字名");
        if(!UtlElementConverterForNayose.checkCorpKanji(apl.getCorporateCase(),apl.getApplicantkanji()))
            return res.setBizError(MessageConstant.ERR061,"申込者漢字名");

        //電話番号
        if (StringUtil.isEmpty(apl.getTel1()) || StringUtil.isEmpty(apl.getTel2()) || StringUtil.isEmpty(apl.getTel3()))
            return res.setBizError( MessageConstant.ERR012,"電話番号");
        //市外局番
        if (apl.getTel1().length() < 2)
            return res.setBizError(MessageConstant.ERR049,"市外局番","２桁以上");
        // 市内局番が5桁以上の場合 【市内局番には１～４桁の数字をインプットして下さい】
        if (apl.getTel2().length() > 4)
            return res.setBizError(MessageConstant.ERR049,"市内局番","１～４桁");
        // 加入者番号が4桁以外の場合 【加入者番号には４桁の数字をインプットして下さい】
        if (apl.getTel3().length()!= 4)
            return res.setBizError( MessageConstant.ERR049,"加入者番号","４桁");
        // 市外局番が0120の場合 【フリーダイヤルの番号を入力することはできません】
        if (SystemConstant.STRMSG_HONTELNO1_FREE.equals(apl.getTel1()))
            return res.setBizError( MessageConstant.ERR050,"フリーダイヤルの番号");
        if (apl.getTel1().getBytes().length > 2
                && "0".equals(apl.getTel1().substring(0, 1))
                && "0".equals(apl.getTel1().substring(2, 3))) {
            // 携帯番号は11桁とする
            if ((apl.getTel1()+apl.getTel2()+apl.getTel3()).getBytes().length != 11)
                return res.setBizError(MessageConstant.ERR028);
        // 0X0以外の場合（固定電話）
        } else {
            // 電話番号は10桁とする
            if ((apl.getTel1()+apl.getTel2()+apl.getTel3()).getBytes().length  != 10)
                return res.setBizError(MessageConstant.ERR028);
        }
        if (!StringCheck.isNumberCheck(apl.getTel1()) || !StringCheck.isNumberCheck(apl.getTel2()) || !StringCheck.isNumberCheck(apl.getTel3()))
            return res.setBizError(MessageConstant.ERR044,"電話番号");

        //郵便番号
        if (StringUtil.isEmpty(apl.getPostCode()))
            return res.setBizError(MessageConstant.ERR012,"郵便番号");
        if (apl.getPostCode().getBytes().length>7)
            return res.setBizError(MessageConstant.ERR013,"郵便番号","7");
        if (!StringCheck.isNumberCheck(apl.getPostCode()))
            return res.setBizError(MessageConstant.ERR044,"郵便番号");

        //市区町村JIS
        if (StringUtil.isEmpty(apl.getCityCode()))
            return res.setBizError(MessageConstant.ERR012,"都道府県市区");


        //カナ以下名
        //if (StringUtil.isEmpty(apl.getAddresskana()))
        //    return res.setBizError( MessageConstant.ERR012,"カナ住所");
        //if (apl.getAddresskana().getBytes().length > SystemConstant.MAX_KEIJUSHO)
        //    return res.setBizError( MessageConstant.ERR076,"カナ住所",String.valueOf(SystemConstant.MAX_KEIJUSHON));
        //if (!StringCheck.isHanKanaCheck(apl.getAddresskana() ))
        //    return res.setBizError( MessageConstant.ERR019,"カナ住所");

        //漢字以下名
        if (StringUtil.isEmpty(apl.getAddresskanji()))
            return res.setBizError(MessageConstant.ERR012,"漢字住所");
        if (apl.getAddresskanji().getBytes().length > 60 )
            return res.setBizError(MessageConstant.ERR014,"漢字住所","30");
        if (!StringCheck.isANKCheck2(apl.getAddresskanji()))
            return res.setBizError(MessageConstant.ERR019,"漢字住所");

        switch (apl.getStyleNo()) {
        //ビジネスローン
        case APIConstant.API_APP_STYLE_LOAN:
            //支払回数
            if (StringUtil.isBlank(apl.getCollectionTimes()))
                return res.setBizError(MessageConstant.ERR012,"回数");
            if (!StringCheck.isNumberCheck(apl.getCollectionTimes()))
                return res.setBizError(MessageConstant.ERR044,"回数");
            if (apl.getCollectionTimes().getBytes().length > 3)
                return res.setBizError(MessageConstant.ERR013,"回数","3");

            //物件価格合計
            if (StringUtil.isBlank(apl.getMoneyAmount()))
                return res.setBizError(MessageConstant.ERR012,"物件価格合計");
            if (!StringCheck.isNumberCheck(apl.getMoneyAmount()))
                return res.setBizError(MessageConstant.ERR044,"物件価格合計");
            if (apl.getMoneyAmount().getBytes().length > 10)
                return res.setBizError(MessageConstant.ERR013,"物件価格合計","10");
            break;
        //リース
        case APIConstant.API_APP_STYLE_LEASE:
            //リース期間
            if (StringUtil.isBlank(apl.getCollectionTimes()) || "0".equals(StringUtil.isBlank(apl.getCollectionTimes())))
                return res.setBizError(MessageConstant.ERR012,"リース期間");
            if (!StringCheck.isNumberCheck(apl.getCollectionTimes()))
                return res.setBizError(MessageConstant.ERR044,"リース期間");
            if (apl.getCollectionTimes().getBytes().length> 3)
                return res.setBizError(MessageConstant.ERR013,"リース期間","3");

            //物件価格
            if (StringUtil.isBlank(apl.getMoneyAmount()))
                return res.setBizError(MessageConstant.ERR012,"リース料・物件価格");
            if (!StringCheck.isNumberCheck(apl.getMoneyAmount()))
                return res.setBizError( MessageConstant.ERR044,"リース料・物件価格");
            if (apl.getMoneyAmount().getBytes().length > 10)
                return res.setBizError( MessageConstant.ERR013,"リース料・物件価格","10");
            break;
        }

        if (StringUtil.isEmpty(apl.getAutoFaxNon()))
            return res.setBizError(MessageConstant.ERR012,"AUTOFAX");
        //回数
        if (Integer.parseInt(apl.getCollectionTimes()) < 1 || Integer.parseInt(apl.getCollectionTimes()) > 108)
            return res.setBizError( MessageConstant.ERR085);

        //案件担当者名（Operatorと別、指定可）
        if (StringUtil.isEmpty(apl.getOperator()))
            return res.setBizError(MessageConstant.ERR012,"案件担当者");

        if (apl.getOperator().getBytes().length > 24)
            return res.setBizError(MessageConstant.ERR014,"案件担当者","12");
        if (!StringCheck.isANKCheck2(apl.getOperator()))
            return res.setBizError( MessageConstant.ERR019,"案件担当者");

        switch (reqHeader.getUserDiv()) {
        	//スマセコ（社内）⇒Q
        	case APIConstant.API_USER_TYPE_INTERNAL:
        		//申込コメント
        		if (!StringUtil.isEmpty(apl.getSecondComment())) {
        			if (apl.getSecondComment().getBytes().length>40)
        				return res.setBizError(MessageConstant.ERR013,"コメント","40");
        		}
        		break;
	        //スマセコ（社外）⇒P
	        case APIConstant.API_USER_TYPE_EXTERNAL:
	        	//Sコメント
		        if (!StringUtil.isEmpty(apl.getSecondComment())) {
		            if (apl.getSecondComment().getBytes().length>100)
		                return res.setBizError(MessageConstant.ERR013,"コメント","50");
		        }
		        break;
        }
        //受付方法（社外は「WEB」固定）
        //データ入力方法（SECOND内部のみ持つ、TDB引用、新規入力、既契約引用、申込履歴引用等）
        A026VO01 a026vo01 = new A026VO01();
        a026vo01.setStoreCode(apl.getStoreCd()); // ストアコード
        a026vo01.setStoreName(apl.getStoreNm()); // ストア名称

        switch (reqHeader.getUserDiv()) {
        // スマセコ（社内）⇒Q
        case APIConstant.API_USER_TYPE_INTERNAL:
            a026vo01.setAnkUkehou(APIConstant.API_APP_METHOD_INTERNAL_Q);// 受付方法
            // modify 2018.03.07 by ld 引用対応 start
            //a026vo01.setUserId("null");// 担当者ID 社内＝null
            a026vo01.setUserId(reqHeader.getUserId());
            // modify 2018.03.07 by ld 引用対応 end
            a026vo01.setStoreUserName(apl.getOperator());// 取扱担当者 社内：画面入力
            String curTime = DateUtil.getNowTime();
            a026vo01.setUkeYear(curTime.substring(0, 4)); //  申込受付年月日時分
            a026vo01.setUkeMonth(curTime.substring(4, 6));
            a026vo01.setUkeDay(curTime.substring(6, 8));
            a026vo01.setUkeHour(curTime.substring(8, 10));
            a026vo01.setUkeMinute(curTime.substring(10, 12));
            a026vo01.setKnjMouCmt(apl.getSecondComment()==null?"":apl.getSecondComment()); // 申込コメント
            break;
        // スマセコ（社外）⇒P
        case APIConstant.API_USER_TYPE_EXTERNAL:
            a026vo01.setAnkUkehou(APIConstant.API_APP_METHOD_EXTERNAL_P);// 受付方法
            a026vo01.setUserId(reqHeader.getUserId()); // 社外：ログインユーザーID
            a026vo01.setStoreUserName(reqHeader.getUsername());// 社外：ログインユーザー
            a026vo01.setStoreUserId(reqHeader.getUserId());
            a026vo01.setUkeYear(""); //  申込受付年月日時分
            a026vo01.setUkeMonth("");
            a026vo01.setUkeDay("");
            a026vo01.setUkeHour("");
            a026vo01.setUkeMinute("");
            a026vo01.setKnjMouCmt(""); // 申込コメント
            break;
        }

        A027VO01 a027vo01 = new A027VO01();
        switch (reqHeader.getUserDiv()) {
        // スマセコ（社内）⇒Q
        case APIConstant.API_USER_TYPE_INTERNAL:
            a027vo01.setAnkCreatorCd(reqHeader.getUserId());
            //入力方法
            a027vo01.setAnkwebmouniu("1");//新規
            //外部申込担当者コード
            a027vo01.setGaibutantouCd(reqHeader.getUserId());
            //商談状態
            a027vo01.setNegoState(apl.getDiscussStatusCode());
            //S商談状態
            a027vo01.setSecondNegoState("");
            //Sコメント
            a027vo01.setBusCmt("");
            break;
        // スマセコ（社外）⇒P
        case APIConstant.API_USER_TYPE_EXTERNAL:
            a027vo01.setAnkCreatorCd(reqHeader.getUserId());
            //入力方法
            a027vo01.setAnkwebmouniu("1");//新規
            //外部申込担当者コード
            a027vo01.setGaibutantouCd("");
            //商談状態
            a027vo01.setNegoState("");
            //S商談状態
            a027vo01.setSecondNegoState(apl.getDiscussStatusCode());            
            //Sコメント
            a027vo01.setBusCmt(apl.getSecondComment()==null?"":apl.getSecondComment());
            break;
        }

        //取引先コード
        // modify by ld 2018.03.12 SMART SECOND引用対応  Start
        //a027vo01.setAcc_cd("");
        if(StringUtil.isBlank(apl.getPartnersCd())) {
        	a027vo01.setAcc_cd("");
        } else {
        	a027vo01.setAcc_cd(apl.getPartnersCd());
        }
        // modify by ld 2018.03.12 SMART SECOND引用対応  End
        //法人呼称区分
        a027vo01.setHiKoKbn(apl.getCorporateCase());

        switch (apl.getCorporateCaseBorA()) {
        case "A":
            //法人呼称前後区分
            a027vo01.setHoKoZgKbn("2");
            break;
        case "B":
            //法人呼称前後区分
            a027vo01.setHoKoZgKbn("1");
            break;
        case "":
            //法人呼称なし
            a027vo01.setHoKoZgKbn("");
            break;
        default :
            a027vo01.setHoKoZgKbn("3");
        }

        //契約者名（カナ）
        a027vo01.setKeiNam(apl.getApplicantkana());
        //契約者名（漢字）
        a027vo01.setKeiNam_N(apl.getApplicantkanji());
        //担当部署名
        a027vo01.setStrTanCd("");
        //担当者名
        a027vo01.setSteTanNm("");
        //郵便番号
        a027vo01.setZipNo(apl.getPostCode());
        //市区コード


        Address address = apiApplicationGetDao.getApplicantAddress(apl.getPostCode(), apl.getCityCode());
        if (address!=null) {
            //市区コード
            a027vo01.setShikucd(address.getAnkShikucd());

            if(StringUtil.isBlank(address.getKnjTDkanji())) {
                if (StringUtil.isBlank(address.getKnjSKkanji())) {
                    a027vo01.setKeiJuSho_N("");
                }else {
                    a027vo01.setKeiJuSho_N(address.getKnjSKkanji());
                }
            }else {
                if (StringUtil.isBlank(address.getKnjSKkanji())) {
                    a027vo01.setKeiJuSho_N(address.getKnjTDkanji());
                }else {
                    a027vo01.setKeiJuSho_N(address.getKnjTDkanji()+address.getKnjSKkanji());
                }
            }

            if(StringUtil.isBlank(address.getAnkTDkana())) {
                if (StringUtil.isBlank(address.getAnkSKkana())) {
                    a027vo01.setKeiJuSho("");
                }else {
                    a027vo01.setKeiJuSho(address.getAnkSKkana());
                }
            }else {
                if (StringUtil.isBlank(address.getAnkSKkana())) {
                    a027vo01.setKeiJuSho(address.getAnkTDkana());
                }else {
                    a027vo01.setKeiJuSho(address.getAnkTDkana()+address.getAnkSKkana());
                }
            }

            //住所(フリカナ)２
            a027vo01.setKeiJuSho2(address.getAnkMckana());
            a027vo01.setKeiJuSho(Common.concatString(a027vo01.getKeiJuSho(), " ", address.getAnkMckana()));
            a027vo01.setKeiJuSho_N(Common.concatString(a027vo01.getKeiJuSho_N(),"　",apl.getAddresskanji()));

        }
        
    	// add by ld 2018.03.12 SMART SECOND引用対応  Start
        //住所(フリカナ)２
        if (StringUtil.isBlank(a027vo01.getKeiJuSho2())) {
        	if (!StringUtil.isBlank(apl.getAddresskanadetailNm())) {
        		a027vo01.setKeiJuSho2(apl.getAddresskanadetailNm());
        	} else {
        		a027vo01.setKeiJuSho2("");
        	}
        }
        //住所(カナ)
        if (StringUtil.isBlank(a027vo01.getKeiJuSho())) {
        	if (!StringUtil.isBlank(apl.getMunicipalityKanaNm()) &&
        			!StringUtil.isBlank(apl.getAddresskanadetailNm())) {
        		a027vo01.setKeiJuSho(Common.concatString(apl.getMunicipalityKanaNm(),"　",apl.getAddresskanadetailNm()));
        	} else if (StringUtil.isBlank(apl.getAddresskanadetailNm()) &&
        			!StringUtil.isBlank(apl.getMunicipalityKanaNm())) {
        		a027vo01.setKeiJuSho(apl.getMunicipalityKanaNm());
        	} else if (StringUtil.isBlank(apl.getMunicipalityKanaNm()) &&
        			!StringUtil.isBlank(apl.getAddresskanadetailNm())) {
        		a027vo01.setKeiJuSho(apl.getAddresskanadetailNm());
        	} else if (StringUtil.isBlank(apl.getMunicipalityKanaNm()) &&
        			StringUtil.isBlank(apl.getAddresskanadetailNm())) {
        		a027vo01.setKeiJuSho("");
        	}
        }
        //住所(漢字)
        if (StringUtil.isBlank(a027vo01.getKeiJuSho_N())) {
        	if (!StringUtil.isBlank(apl.getFullAddress())) {
        		a027vo01.setKeiJuSho_N(apl.getFullAddress());
        	} else {
        		a027vo01.setKeiJuSho_N("");
        	}
        }
        //市区コード
        if (StringUtil.isBlank(a027vo01.getShikucd())) {
	        if(StringUtil.isBlank(apl.getCityCode())) {
	        	a027vo01.setShikucd("");
	        } else {
	        	a027vo01.setShikucd(apl.getCityCode());
	        }
        }
        //ITO顧客番号
        if(StringUtil.isBlank(apl.getApplicantNo())) {
        	a027vo01.setApplicantNo("");
        } else {
        	a027vo01.setApplicantNo(apl.getApplicantNo());
        }
        // add by ld 2018.03.12 SMART SECOND引用対応   End
       
        //住所２
        a027vo01.setKeiJuSho_N2(apl.getAddresskanji());


        //TDB引用の所在地（以下名漢字
        a027vo01.setSyoZaiTiiSitaNa("");
        //住所３
        a027vo01.setKeiJuSho_N3("");
        //住所(フリカナ)３
        a027vo01.setKeiJuSho3("");
        //代表者名（カナ）
        a027vo01.setDaiNam("");
        //代表者名（漢字）
        a027vo01.setDaiNam_N("");
        //TDB引用_代表電話番号
        a027vo01.setAnkKeiTelNoForTDB("");
        //代表電話番号
        a027vo01.setKeiTelNo1(apl.getTel1());
        //代表電話番号
        a027vo01.setKeiTelNo2(apl.getTel2());
        //代表電話番号
        a027vo01.setKeiTelNo3(apl.getTel3());
        //設立年月
        a027vo01.setSetSuDate("");
        //資本金
        a027vo01.setShiHonKin("");
        //年商
        a027vo01.setNenSho("");
        //ＷＥＢ取引種類
        switch (apl.getStyleNo()) {
        //ビジネスローン
        case APIConstant.API_APP_STYLE_LOAN:
            a027vo01.setTypeSelect(APIConstant.API_APP_STYLE_TYPE_LOAN);//取引種類
            //物件価額
            a027vo01.setKnTak(apl.getMoneyAmount());
            break;
        //リース
        case APIConstant.API_APP_STYLE_LEASE:
            a027vo01.setTypeSelect(APIConstant.API_APP_STYLE_TYPE_LEASE);//取引種類
            switch (apl.getMonthlyCode()) {
            //1：月額、
            case APIConstant.API_APP_AMMOUNT_MONTHLY:
                //a027vo01.setPriceRadio("1");
                a027vo01.setKetTak(apl.getMoneyAmount());  //月額リース料
                break;
            //2：物件価格
            case APIConstant.API_APP_AMMOUNT_PRODUCT:
                //a027vo01.setPriceRadio("2");
                a027vo01.setKnTak(apl.getMoneyAmount());   //物件価額
                break;
            }
            break;
        }

        //ＷＥＢ申込形態
        //社入替案件チェック(0：OFF、1：ON)
        //オンの場合,GU区分をセット
        //オフの場合は新規（区分＝1）
        switch (apl.getAppType()) {
        case APIConstant.API_APP_TYPE_CHECK_NEW:
            a027vo01.setStateSelect(APIConstant.API_APP_TYPE_NEW);//新規
            break;
        case APIConstant.API_APP_TYPE_CHECK_GU:
            a027vo01.setStateSelect(APIConstant.API_APP_TYPE_GU);//GU
            break;
        }

        //期間
        a027vo01.setKiKan(apl.getCollectionTimes());
        //総額
        //a027vo01.setSoGak()
        //納品予定日
        a027vo01.setNouDt("");
        // delete by ld 2018.03.12 SMART SECOND引用対応  Start
        //ダンズナンバー
        //a027vo01.setDunsNo(apl.getDunsNumber());
        // delete by ld 2018.03.12 SMART SECOND引用対応  End
        //帝国企業コード
        a027vo01.setTdbcd(apl.getTdbcd());
    	// modify by ld 2018.03.12 SMART SECOND引用対応  Start
        //本社CD
        //a027vo01.setSumCd("");
        if(StringUtil.isBlank(apl.getSumCd())) {
        	a027vo01.setSumCd("");
        } else {
        	a027vo01.setSumCd(apl.getSumCd());
        }
    	// modify by ld 2018.03.12 SMART SECOND引用対応  End

        // AutoFax有無フラグ
        switch (apl.getAutoFaxNon()) {
            case "0":a027vo01.setAnkAutoFaxFlg("");
            break;
            case "1":a027vo01.setAnkAutoFaxFlg("0");
            break;
        }

        a027vo01.setTdbcd(apl.getTdbcd()==null?"":apl.getTdbcd());
        //法人番号
        a027vo01.setCorporateNumber(apl.getNumber()==null?"":apl.getNumber());
        a027vo01.setDunsNo(apl.getDunsNumber()==null?"":apl.getDunsNumber());

        List<Product> products =apl.getProducts();
        List<A027VO03> bukkenList = new ArrayList<A027VO03>();

        if (products==null || products.size()==0)
            return res.setBizError(MessageConstant.ERR012,"物件情報");

        for (Product product:products) {
            A027VO03 a027VO03 = new A027VO03();

            if (StringUtil.isEmpty(product.getItomodelCd()))
                return res.setBizError( MessageConstant.ERR012,"機種コ－ド");

            if (product.getItomodelCd().getBytes().length > 6)
                return res.setBizError(MessageConstant.ERR043,"機種コ－ド","6");

            if (StringUtil.isEmpty(product.getPropertyNm()))
                return res.setBizError( MessageConstant.ERR012,"物件名");
            if (product.getPropertyNm().getBytes().length > 50)
                return res.setBizError( MessageConstant.ERR014,"物件名","25");
            if(!StringCheck.isANKCheck2(product.getPropertyNm()))
                return res.setBizError( MessageConstant.ERR019,"物件名");

            if (StringUtil.isEmpty(product.getPropertyNum()))
                return res.setBizError( MessageConstant.ERR012,"台数");
            if (!StringCheck.isNumberCheck(product.getPropertyNum()))
                return res.setBizError( MessageConstant.ERR044,"台数");
            if (product.getPropertyNum().getBytes().length > 4)
                return res.setBizError( MessageConstant.ERR013,"台数","4");

            a027VO03.setHinCd(product.getItomodelCd());           //ITO機種コ－ド
            a027VO03.setFreeInput(product.getPropertyNm());  //物件名
            a027VO03.setHinNm(product.getPropertyNm());      //物件名
            a027VO03.setHinNum(product.getPropertyNum());           //台数
            a027VO03.setSechiKbn(SystemConstant.STRMSG_SECHIJUSHO_SAME);    //設置先区分
            //a027VO03.setSechizipNo1();                    //設置先郵便番号1
            //a027VO03.setSechizipNo2();                    //設置先郵便番号2
            //a027VO03.setSechishikucd();                   //設置先市町村コード
            //a027VO03.setSechiJuShoDetail();               //設置先所在地以下名漢字

            a027VO03.setManufacturingNo("");
            a027VO03.setKata("");                //型式
            a027VO03.setMakerNm("");             //メーカー
            a027VO03.setSechizipNo1("");
            a027VO03.setSechizipNo2("");
            bukkenList.add(a027VO03);
        }
        a027vo01.setBukkenList(bukkenList);

        if (SystemConstant.WEBTORSYU_LEASE.equals(a027vo01.getTypeSelect())
                && (a027vo01.getKetTak() != null && a027vo01.getKetTak().length() > 0)) {
            long getGak = StringUtil.StringToLong(a027vo01.getKetTak());
            a027vo01.setSoGak(getGak * Integer.parseInt(a027vo01.getKiKan()));
            if  (a027vo01.getSoGak().getBytes().length >10) {
                return res.setBizError(MessageConstant.ERR043,"期間*物件価格","10");
            }
        }

        A029VO01 a029vo01 = a029Service.insertRegistinfoA029(a027vo01, a026vo01);

        A027VO01 wsResult = a029Service.getDataFromWebService(a027vo01, a026vo01, a029vo01);

        if ("0".equals(wsResult.getErrFlag())) {
            return res.setBizSuccess(null);
        } else {
            return res.setBizError( MessageConstant.ERR004, "申込情報送信");
        }

    }

    @Override
    public APIResponse patchApplication(RequestHeader reqHeader, Application apl) {
    	
        APIResponse  res = new APIResponse();
        AplUpdInType aplUpdIn = new AplUpdInType();

        //整理番号
        if (StringUtil.isEmpty(apl.getAplNo()))
            return res.setBizError( MessageConstant.ERR012,"整理番号");

        //ストアコード
        if (StringUtil.isEmpty(apl.getStoreCd()))
            return res.setBizError( MessageConstant.ERR012,"ストアコード");

        if (!apiCommonDao.isExistStore(apl.getStoreCd()))
            return res.setBizError( MessageConstant.ERR026);


        if (!StringUtil.isEmpty(apl.getRate())) {
            if (!StringCheck.isDecimalCheck(apl.getRate())) {
                if (!"A".equals(apl.getRate()) &&
                    !"B".equals(apl.getRate()) &&
                    !"C".equals(apl.getRate()) &&
                    !"D".equals(apl.getRate()) &&
                    !"E".equals(apl.getRate()))
                return res.setBizError( MessageConstant.ERR130);
            }else {
                if (NumberUtil.toFloat(apl.getRate())<0 || NumberUtil.toFloat(apl.getRate())>100)
                    return res.setBizError( MessageConstant.ERR130);
                if (apl.getRate().getBytes().length>6)
                    return res.setBizError(MessageConstant.ERR013,"料率","6");
            }
        }

        if (!StringUtil.isEmpty(apl.getSalseComment()))
            if (apl.getSalseComment().getBytes().length>300)
                return res.setBizError(MessageConstant.ERR013,"連絡コメント","300");

        if (StringUtil.isEmpty(apl.getRecordVersion()))
            return res.setBizError( MessageConstant.ERR012,"申込レコードバージョン");

        if (StringUtil.isEmpty(apl.getSalesRecordversion()))
            return res.setBizError( MessageConstant.ERR012,"予定管理レコードバージョン");

        if (StringUtil.isEmpty(reqHeader.getUserId()))
            return res.setBizError( MessageConstant.ERR012,"変更担当者コード");

        if (StringUtil.isEmpty(reqHeader.getUsername()))
            return res.setBizError( MessageConstant.ERR012,"変更担当者名");

        boolean flag = false;


        aplUpdIn.setAplNo(apl.getAplNo());                 //整理番号
        aplUpdIn.setUpdatestorecd(apl.getStoreCd());       //ストアコード
        aplUpdIn.setAmtRt(apl.getRate());                  //料率
        aplUpdIn.setSalescomment(apl.getSalseComment()==null?"":apl.getSalseComment());   //コメント
        aplUpdIn.setRecordversion(apl.getRecordVersion() );//申込レコードバージョン
        aplUpdIn.setSalesRecordversion(NumberUtil.toLong(apl.getSalesRecordversion()));//予定管理レコードバージョン
        aplUpdIn.setAutofaxButtonStatus(apl.getAutofaxButtonStatus());

        aplUpdIn.setChangeCls(APIConstant.API_APP_UPDATE_TYPE_NOTICE); //変更区分(1:変更再通知)
        aplUpdIn.setJudgeFlag(APIConstant.API_APP_JUDGE_NO);                        //再判定要否フラグ(1：要、2：不要)

        Date currentTime = new Date();
        aplUpdIn.setUpdatedate(DateUtil.format(currentTime, "yyyyMMdd")); //変更日
        aplUpdIn.setUpdatetime(DateUtil.format(currentTime, "HHmmss"));   //変更時間
        switch (reqHeader.getUserDiv()) {
            // スマセコ（社内）⇒Q
        case APIConstant.API_USER_TYPE_INTERNAL:
            //変更担当者コード
            aplUpdIn.setUpdateuserid(apiApplicationGetDao.getSSOByUserId(reqHeader.getUserId()));
            break;
        // スマセコ（社外）⇒P
        case APIConstant.API_USER_TYPE_EXTERNAL:
            aplUpdIn.setUpdateuserid(reqHeader.getUserId());                   //変更担当者コード
            break;
        }

        aplUpdIn.setUpdateusername(reqHeader.getUsername());               //変更担当者名

        try {
            flag = webserviceManager.aplUpd(aplUpdIn);
        } catch (Exception e) {
            return res.setBizError( MessageConstant.ERR004, "申込通知再更新");
        }

        AplUpdOutType aplUpdOut = null;
        if (flag) {
            aplUpdOut = (AplUpdOutType) webserviceManager.getResult();
        } else {
            return res.setBizError( MessageConstant.ERR004, "申込通知再更新");
        }

        if  ("1".equals(aplUpdOut.getStatus())) {
        //成功
            return res.setBizSuccess(null);
        }else {
        //失敗
            res.setStatus("1");
            res.setMessageCode(aplUpdOut.getMessageId());
            res.setMessage(aplUpdOut.getMessage());
            return res;
        }

    }

    //更新
    @Override
    public APIResponse putApplication(RequestHeader reqHeader, Application apl) {

        APIResponse  res = new APIResponse();

        if (StringUtil.isEmpty(apl.getAplNo()))
            return res.setBizError( MessageConstant.ERR012,"整理番号");

        if (StringUtil.isEmpty(apl.getStoreCd()))
            return res.setBizError( MessageConstant.ERR012,"ストアコード");

        if (!apiCommonDao.isExistStore(apl.getStoreCd()))
            return res.setBizError( MessageConstant.ERR026);

        if (StringUtil.isEmpty(apl.getStyleNo()))
            return res.setBizError( MessageConstant.ERR012,"様式番号");

        if (!APIConstant.API_APP_STYLE_LEASE.equals(apl.getStyleNo()) &&
             !APIConstant.API_APP_STYLE_LOAN.equals(apl.getStyleNo()))
            return res.setBizError( MessageConstant.ERR012,"様式番号");

        if (APIConstant.API_APP_STYLE_LOAN.equals(apl.getStyleNo()))
                return res.setBizError( MessageConstant.ERR012,"様式番号リース");

        if (!StringUtil.isEmpty(apl.getSecondComment()))
            if (apl.getSecondComment().getBytes().length>40)
                return res.setBizError(MessageConstant.ERR013,"Secondコメント","40");

        if (!StringUtil.isEmpty(apl.getDeliveryscheduleDt()))
            if (!StringCheck.isDateCheck(apl.getDeliveryscheduleDt()))
                return res.setBizError( MessageConstant.ERR015,"納品予定日");

        if (StringUtil.isEmpty(apl.getRecordVersion()))
            return res.setBizError( MessageConstant.ERR012,"申込レコードバージョン");

        if (StringUtil.isEmpty(apl.getSalesRecordversion()))
            return res.setBizError( MessageConstant.ERR012,"予定管理レコードバージョン");


        if (StringUtil.isEmpty(reqHeader.getUserId()))
            return res.setBizError( MessageConstant.ERR012,"変更担当者コード");

        if (StringUtil.isEmpty(reqHeader.getUsername()))
            return res.setBizError( MessageConstant.ERR012,"変更担当者名");

        A031VO a031vo=  new  A031VO();

        a031vo.setAplNo(apl.getAplNo());                        //申込整理番号
        a031vo.setStyleno(apl.getStyleNo());                    //様式番号
        a031vo.setBusCmt(apl.getSecondComment()==null?"":apl.getSecondComment());               //コメント
        a031vo.setNouDt(apl.getDeliveryscheduleDt()==null?"":apl.getDeliveryscheduleDt());           //納品予定日
        a031vo.setRecordVersion(apl.getRecordVersion());        //申込レコードバージョン
        a031vo.setItoSalesVersion(apl.getSalesRecordversion()); //予定管理レコードバージョン

        a031vo.setUpdateStoreCd(apl.getStoreCd());              //変更ストアコード

        switch (reqHeader.getUserDiv()) {
            // スマセコ（社内）⇒Q
            case APIConstant.API_USER_TYPE_INTERNAL:
                //変更担当者コード
                a031vo.setUpdateUserId(apiApplicationGetDao.getSSOByUserId(reqHeader.getUserId()));
                break;
            // スマセコ（社外）⇒P
            case APIConstant.API_USER_TYPE_EXTERNAL:
                a031vo.setUpdateUserId(reqHeader.getUserId());                   //変更担当者コード
                break;
           default:
               return res.setBizError( MessageConstant.ERR012,"社内・社外区分");

        }

        a031vo.setUpdateUserName(reqHeader.getUsername());      //変更担当者名


        switch (apl.getStyleNo()) {
            //ローン
            case APIConstant.API_APP_STYLE_LOAN:

                //支払回数
                if (StringUtil.isBlank(apl.getCollectionTimes()))
                    return res.setBizError(MessageConstant.ERR012,"回数");
                if (!StringCheck.isNumberCheck(apl.getCollectionTimes()))
                    return res.setBizError(MessageConstant.ERR044,"回数");
                if (apl.getCollectionTimes().getBytes().length > 3)
                    return res.setBizError(MessageConstant.ERR013,"回数","3");

                if (Integer.parseInt(apl.getCollectionTimes()) < 1 || Integer.parseInt(apl.getCollectionTimes()) > 108)
                    return res.setBizError( MessageConstant.ERR085);

                //物件価格合計
                if (StringUtil.isBlank(apl.getMoneyAmount()))
                    return res.setBizError(MessageConstant.ERR012,"物件価格合計");
                if (!StringCheck.isNumberCheck(apl.getMoneyAmount()))
                    return res.setBizError(MessageConstant.ERR044,"物件価格合計");
                if (apl.getMoneyAmount().getBytes().length > 10)
                    return res.setBizError(MessageConstant.ERR013,"物件価格合計","10");

                a031vo.setCollecttimes(apl.getCollectionTimes());//支払回数
                a031vo.setDeductBalance(apl.getMoneyAmount());   //物件価額合計
                break;
            //リース
            case APIConstant.API_APP_STYLE_LEASE:
                //リース期間
                if (StringUtil.isBlank(apl.getCollectionTimes()) || "0".equals(StringUtil.isBlank(apl.getCollectionTimes())))
                    return res.setBizError(MessageConstant.ERR012,"リース期間");
                if (!StringCheck.isNumberCheck(apl.getCollectionTimes()))
                    return res.setBizError(MessageConstant.ERR044,"リース期間");
                if (apl.getCollectionTimes().getBytes().length> 3)
                    return res.setBizError(MessageConstant.ERR013,"リース期間","3");

                if (Integer.parseInt(apl.getCollectionTimes()) < 1 || Integer.parseInt(apl.getCollectionTimes()) > 108)
                    return res.setBizError( MessageConstant.ERR085);


                //物件価格
                if (StringUtil.isBlank(apl.getMoneyAmount()))
                    return res.setBizError(MessageConstant.ERR012,"リース料・物件価格");
                if (!StringCheck.isNumberCheck(apl.getMoneyAmount()))
                    return res.setBizError( MessageConstant.ERR079,"リース料・物件価格");
                if (apl.getMoneyAmount().getBytes().length > 10)
                    return res.setBizError( MessageConstant.ERR013,"リース料・物件価格","10");

                a031vo.setLeaseKikan(apl.getCollectionTimes());  //リース期間
                switch (apl.getMonthlyCode()) {
                    //1：月額、
                    case APIConstant.API_APP_AMMOUNT_MONTHLY:
                        a031vo.setPriceRadio("1");
                        a031vo.setKetTak(apl.getMoneyAmount());  //月額リース料
                        //apl.getCollectionTimes()
                        //Long.parseLong(collentTimes) * Long.parseLong(mousikomiInfo.getKetTak()

                        if (a031vo.getKetTak() != null && a031vo.getKetTak().length() > 0) {
                            long getGak = StringUtil.StringToLong(a031vo.getKetTak());
                            if  (getGak * Integer.parseInt(a031vo.getLeaseKikan()) >999999999L)
                                return res.setBizError(MessageConstant.ERR043,"期間*物件価格","10");
                        }

                        break;
                    //2：物件価格
                    case APIConstant.API_APP_AMMOUNT_PRODUCT:
                        a031vo.setPriceRadio("2");
                        a031vo.setKnTak(apl.getMoneyAmount());   //物件価額
                        break;
                }
                break;
        }

        List<A031VO01> bukkenList = a031vo.getBukkenList();
        //GU物件
        List<A031VO01> bukkenList_gureto = a031vo.getBukkenList_gureto();
        if  (apl.getProducts()!=null &&  apl.getProducts().size()>0) {
            for (Product product:apl.getProducts()) {
                A031VO01 bukken = new A031VO01();

                if (StringUtil.isEmpty(product.getItomodelCd()))
                    return res.setBizError( MessageConstant.ERR012,"機種コ－ド");

                if (product.getItomodelCd().getBytes().length > 6)
                    return res.setBizError(MessageConstant.ERR043,"機種コ－ド","6");

                if (StringUtil.isEmpty(product.getPropertyNm()))
                    return res.setBizError( MessageConstant.ERR012,"物件名");
                if (product.getPropertyNm().getBytes().length > 50)
                    return res.setBizError( MessageConstant.ERR014,"物件名","25");
                if(!StringCheck.isANKCheck2(product.getPropertyNm()))
                    return res.setBizError( MessageConstant.ERR019,"物件名");

                if (StringUtil.isEmpty(product.getPropertyNum()))
                    return res.setBizError( MessageConstant.ERR012,"台数");
                if (!StringCheck.isNumberCheck(product.getPropertyNum()))
                    return res.setBizError( MessageConstant.ERR044,"台数");
                if (product.getPropertyNum().getBytes().length > 4)
                    return res.setBizError( MessageConstant.ERR013,"台数","4");


                if (!StringUtil.isEmpty(product.getPropertymodel())) {
                    if (!StringCheck.isHanKanaCheck(product.getPropertymodel()))
                        return res.setBizError( MessageConstant.ERR019,"型式");
                    if (product.getPropertymodel().getBytes().length >15)
                        return res.setBizError( MessageConstant.ERR013,"型式","15");
                }

                //TODO メーカー
                //TODO 物件単価
                //TODO 製造番号

                //設置先区分
                if (StringUtil.isEmpty(product.getInstalationplaceCls()))
                    return res.setBizError( MessageConstant.ERR012,"設置先区分");

                if (SystemConstant.STRMSG_SECHIJUSHO_DIFF.equals(product.getInstalationplaceCls())) {

                    if (StringUtil.isEmpty(product.getInstalationpostalCd()))
                        return res.setBizError( MessageConstant.ERR012,"設置先郵便番号");

                    if (product.getInstalationpostalCd().getBytes().length>7)
                        return res.setBizError( MessageConstant.ERR013,"設置先郵便番号","7");

                    if (!StringCheck.isNumberCheck(product.getInstalationpostalCd()))
                        return res.setBizError(MessageConstant.ERR044,"郵便番号");



                    if (StringUtil.isEmpty(product.getInstalationmunicipalityCd()))
                        return res.setBizError( MessageConstant.ERR012,"設置先市区コード");

                 // 住所
                    if (StringUtil.isEmpty(product.getInstalationlocationdetailNm()))
                        return res.setBizError( MessageConstant.ERR012,"設置先漢字住所");

                    if (product.getInstalationlocationdetailNm().getBytes().length > 60)
                        return res.setBizError( MessageConstant.ERR014,"設置先漢字住所","30");

                    if (!StringCheck.isANKCheck2(product.getInstalationlocationdetailNm()))
                        return res.setBizError(MessageConstant.ERR019,"設置先漢字住所");


                }

                //商品名コード
                bukken.setHinCd(product.getItomodelCd());
                //商品名
                bukken.setHinNm(product.getPropertyNm());
                bukken.setFreeInput(product.getPropertyNm());
                //数量
                bukken.setHinNum(product.getPropertyNum());
                //型式[任意]
                bukken.setKata(product.getPropertymodel());
                //メーカー[任意]
                bukken.setMakerNm(product.getMakerNm());
                //物件単価[任意]
                bukken.setPrice(product.getPropertyprice());
                //製造番号[任意]
                bukken.setManufacturingNo(product.getManufacturingNo());
                //設置先区分
                bukken.setSechiKbn(product.getInstalationplaceCls());

                //設置先郵便番号
                bukken.setSechizipNo(product.getInstalationpostalCd());
                //設置先市区コード
                bukken.setSechishikucd(product.getInstalationmunicipalityCd());
                //設置先住所市区以下（漢字）
                bukken.setSechiJuShoDetail(product.getInstalationlocationdetailNm());

                //ITO機種コ－ド
                if(!SystemConstant.ITO_MODELCD.equals(product.getItomodelCd())){
                    bukkenList.add(bukken);
                } else {
                    bukkenList_gureto.add(bukken);
                }
            }
        }

        //再判定フラグ ステータス 0：失敗、1：再判定要、2：再判定不要
        String cJudge = a031Service.judgeAgain(a031vo);

        if ("0".equals(cJudge)) {
            List<String> errs= ((BaseBusinessService)a031Service).getBusinessMessageList();
            if (errs!=null && errs.size()>0) {
                res.setStatus("1");
                res.setMessage(errs.get(0));
                return res;
            }else {
                return res.setBizError( MessageConstant.ERR004, "申込情報更新");
            }
        }

        a031vo.setJudgeFlag(cJudge);

        String updateResult = a031Service.updateMousikomiInfo(a031vo);

      //更新結果 0：失敗、1：成功
        if ("1".equals(updateResult)) {
            res.setBizSuccess(null);
        }else {

            List<String> errs= ((BaseBusinessService)a031Service).getBusinessMessageList();
            if (errs!=null && errs.size()>0) {
                res.setStatus("1");
                res.setMessage(errs.get(0));
                return res;
            }else {
                return res.setBizError( MessageConstant.ERR004, "申込情報更新");
            }

        }

        return res;
    }

    @Override
    public APIResponse getApplicationOperators(String storeCode) {
        APIResponse res = new APIResponse();


        if (StringUtil.isEmpty(storeCode))
            return res.setBizError( MessageConstant.ERR012,"ストアコード");

        AplSearchInType aplSearchIn = new AplSearchInType();

        aplSearchIn.setActionType("SMS001");// 動作区分(SMS001:申込照会用検索
                                            // SMS002:申込履歴引用検索)
        aplSearchIn.setStoreCD(storeCode);  // ｽﾄｱｺｰﾄﾞ
        aplSearchIn.setAPLMothType("0");    // 申込月区分(0: すべて,(直近6か月))
        aplSearchIn.setAPLState("0");       // 申込状態(0: すべて)
        // aplSearchIn.setAPLNO();//申込整理番号
        // aplSearchIn.setApplicantkanaNm(value); //申込者カナ
        // aplSearchIn.setAplContactNm(value); //案件担当者名
        // aplSearchIn.setPhoneNo(value); //電話番号
        // aplSearchIn.setFxOrderFileStatus(value);//FAX注文書

        boolean flag = false;
        try {
            flag = webserviceManager.aplSearch(aplSearchIn);
        } catch (Exception e) {
            return res.setBizError( MessageConstant.ERR004, "申込情報検索");
        }

        AplSearchOutDetail aplSearchOutDetail = null;
        if (flag) {
            aplSearchOutDetail = (AplSearchOutDetail) webserviceManager.getResult();
        } else {
            return res.setBizError( MessageConstant.ERR004, "申込情報検索");
        }

        List<String> operators = new ArrayList<String>();
        if (aplSearchOutDetail != null && aplSearchOutDetail.getDetailsNumber() > 0) {
            Set<String> set = new HashSet<String>();
            for (AplSearchOutType apl : aplSearchOutDetail.getAplSearchOutList()) {
                if (StringUtil.isEmpty(apl.getSTOREContactNM()))
                    continue;

                if (!set.contains(apl.getSTOREContactNM())) {
                    set.add(apl.getSTOREContactNM());
                    operators.add(apl.getSTOREContactNM());
                }
            }
        }

        return res.setBizSuccess(operators);
    }

    public APIResponse getAplOperatorsFromItoDB(String storeCode) {

    	APIResponse res = new APIResponse();
    	
    	if (StringUtil.isEmpty(storeCode))
            return res.setBizError( MessageConstant.ERR012,"ストアコード");

    	List<String> operators = apiApplicationGetDao.getAplOperatorsFromItoDB(storeCode);
    	
    	return res.setBizSuccess(operators);
    }
    
    @Override
    public APIResponse getApplication(String ankWebMouNo) {
        APIResponse res = new APIResponse();

        if (StringUtil.isEmpty(ankWebMouNo)) {
            return res.setBizError( MessageConstant.ERR012,"WEB申込番号");
        }

        ApplicationDetail applicationDetail = apiApplicationGetDao.getApplication(ankWebMouNo);

        if (applicationDetail == null) {
            return res.setBizError(MessageConstant.ERR131);
        }

        if (applicationDetail.getNumSeq()!=null) {
            apiApplicationGetDao.getWebApplicationProduct(applicationDetail.getNumSeq());
            List<Product> products = apiApplicationGetDao.getWebApplicationProduct(applicationDetail.getNumSeq());
            applicationDetail.setProduct(products);
        }
        
        //お客様名
        String applicantkanjiNm = applicationDetail.getApplicantkanjiNm();
        //名称
		String houjinkanjiNm = applicationDetail.getKnjcodename();
		String applicantkanjiNmNew = "";
        if (APIConstant.API_APP_STYLE_TYPE_LEASE.equals(applicationDetail.getAnkhokozgkbn())) {
        	applicantkanjiNmNew = (houjinkanjiNm == null ? "": houjinkanjiNm) + "　" + applicantkanjiNm;
            applicationDetail.setApplicantkanjiNm(applicantkanjiNmNew);
        } else if (APIConstant.API_APP_STYLE_TYPE_LOAN.equals(applicationDetail.getAnkhokozgkbn())){
        	applicantkanjiNmNew = applicantkanjiNm + "　" + (houjinkanjiNm == null ? "": houjinkanjiNm);
            applicationDetail.setApplicantkanjiNm(applicantkanjiNmNew);
        }

        if (APIConstant.API_APP_STYLE_TYPE_LEASE.equals(applicationDetail.getStyleNo())) {
            if (!StringUtil.isEmpty(applicationDetail.getNumGetGak()) && 
            		!APIConstant.API_APP_TYPE_CHECK_NEW.equals(applicationDetail.getNumGetGak())) {
                applicationDetail.setAplAmt(applicationDetail.getNumGetGak());
                applicationDetail.setMonthlyFlag(APIConstant.API_APP_AMMOUNT_MONTHLY);//1
            } else if (!StringUtil.isEmpty(applicationDetail.getNumBknGak()) &&
            		!APIConstant.API_APP_TYPE_CHECK_NEW.equals(applicationDetail.getNumBknGak())) {
                applicationDetail.setAplAmt(applicationDetail.getNumBknGak());
                applicationDetail.setMonthlyFlag(APIConstant.API_APP_AMMOUNT_PRODUCT);//2
            }
        }
        if (APIConstant.API_APP_STYLE_TYPE_LOAN.equals(applicationDetail.getStyleNo())) {
            applicationDetail.setAplAmt(applicationDetail.getNumBknGak());
        }

        switch (applicationDetail.getStyleNo()) {
        case APIConstant.API_APP_STYLE_TYPE_LEASE:
            applicationDetail.setStyleNo(APIConstant.API_APP_STYLE_LEASE);
            break;
        case APIConstant.API_APP_STYLE_TYPE_LOAN:
            applicationDetail.setStyleNo(APIConstant.API_APP_STYLE_LOAN);
            break;
        }

        return res.setBizSuccess(applicationDetail);
    }
}
