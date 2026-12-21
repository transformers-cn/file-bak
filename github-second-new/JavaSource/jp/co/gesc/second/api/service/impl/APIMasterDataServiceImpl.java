package jp.co.gesc.second.api.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.SystemInfoService;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.valueobject.CTSVO;
import jp.co.gesc.second.api.base.APIConstant;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.dao.APICommonDao;
import jp.co.gesc.second.api.dao.APIMasterDataDao;
import jp.co.gesc.second.api.model.Address;
import jp.co.gesc.second.api.model.City;
import jp.co.gesc.second.api.model.CorporateType;
import jp.co.gesc.second.api.model.ElementInfo;
import jp.co.gesc.second.api.model.IndustryType;
import jp.co.gesc.second.api.model.Product;
import jp.co.gesc.second.api.model.ProductCatalog;
import jp.co.gesc.second.api.model.Setting;
import jp.co.gesc.second.api.model.State;
import jp.co.gesc.second.api.model.Store;
import jp.co.gesc.second.api.service.APIMasterDataService;
import jp.co.gesc.second.api.util.Common;
import jp.co.gesc.second.dao.A02702Dao;
import jp.co.gesc.second.dao.A028Dao;
import jp.co.gesc.second.valueobject.A028VO01;

public class APIMasterDataServiceImpl extends BaseBusinessServiceImpl implements APIMasterDataService{

    private SystemInfoService systemInfoService;

    private APIMasterDataDao apiMasterDataDao;

    private A02702Dao a02702dao;

    private A028Dao a028dao;

    private APICommonDao apiCommonDao;



    public SystemInfoService getSystemInfoService() {
        return systemInfoService;
    }

    public void setSystemInfoService(SystemInfoService systemInfoService) {
        this.systemInfoService = systemInfoService;
    }




    /**
     * @return apiMasterDataDao
     */
    public APIMasterDataDao getApiMasterDataDao() {
        return apiMasterDataDao;
    }

    /**
     * @param apiMasterDataDao セットする apiMasterDataDao
     */
    public void setApiMasterDataDao(APIMasterDataDao apiMasterDataDao) {
        this.apiMasterDataDao = apiMasterDataDao;
    }

    /**
     * @return a02702dao
     */
    public A02702Dao getA02702dao() {
        return a02702dao;
    }

    /**
     * @param a02702dao セットする a02702dao
     */
    public void setA02702dao(A02702Dao a02702dao) {
        this.a02702dao = a02702dao;
    }

    /**
     * @return a028dao
     */
    public A028Dao getA028dao() {
        return a028dao;
    }

    /**
     * @param a028dao セットする a028dao
     */
    public void setA028dao(A028Dao a028dao) {
        this.a028dao = a028dao;
    }


    /**
     * @return apiCommonDao
     */
    public APICommonDao getApiCommonDao() {
        return apiCommonDao;
    }

    /**
     * @param apiCommonDao セットする apiCommonDao
     */
    public void setApiCommonDao(APICommonDao apiCommonDao) {
        this.apiCommonDao = apiCommonDao;
    }

    private List<A028VO01> getProductCatalogs (String catalogCode) {
        A028VO01 a028vo01 = new A028VO01();
        a028vo01.setAnkCode1(catalogCode);
        return a028dao.selectListByCode1A028(a028vo01);
    }

    private List<A028VO01> getProductHistory (String storeCode) {

        A028VO01 a028vo01 = new A028VO01();
        a028vo01.setAnkStrcd(storeCode);
        return a028dao.getBukkenRireki(a028vo01);
    }

    private List<A028VO01> searchProducts(String catalogCode,String productCode) {
        A028VO01 a028vo01 = new A028VO01();
        a028vo01.setAnkCode1(catalogCode);
        a028vo01.setAnkCode12(productCode);
        return a028dao.selectListByCode2A028(a028vo01);
    }

    @Override
    public APIResponse getIndustries() {


        APIResponse res = new APIResponse();
        List<IndustryType> industryTypes= new ArrayList<IndustryType>();

        CTSVO[] ctsvos = systemInfoService.getALLElements("00020");
        if (ctsvos!=null && ctsvos.length>0) {

            for (CTSVO ctsvo:ctsvos) {
                if (StringUtil.isBlank(ctsvo.getElementName()))
                    continue;
                IndustryType industryType = new IndustryType();
                //業種コード
                industryType.setIndustryCode(ctsvo.getElementID());
                //業種名
                industryType.setIndustryName(ctsvo.getElementName());
                industryTypes.add(industryType);
            }
        }

        return res.setBizSuccess(industryTypes);
    }

    @Override
    public APIResponse getStates() {

        APIResponse res = new APIResponse();
        List<State>  states = new ArrayList<State>();
        List<CTSVO> ctsvos= a02702dao.getKnjSkkanjiList01();

        if (ctsvos!=null && ctsvos.size()>0) {
            for (CTSVO ctsvo:ctsvos) {
                State state= new State();
                state.setStateCode(ctsvo.getElementID());
                state.setStateName(ctsvo.getElementName());
                states.add(state);
            }
        }

        return res.setBizSuccess(states);
    }

    @Override
    public APIResponse getSettings() {

        APIResponse res = new APIResponse();
        List<Setting> settingsList = apiMasterDataDao.getSettings();
        return res.setBizSuccess(settingsList);
    }

    @Override
    public APIResponse getCities() {

        APIResponse res = new APIResponse();

        List<City> cities = apiMasterDataDao.getCities();
        return res.setBizSuccess(cities);

    }


    @Override
    public APIResponse getProducts(String userId,String storeCode) {

        APIResponse res = new APIResponse();

        List<A028VO01> productCatalogVos = null;
        List<A028VO01> productVos = null;

        if (StringUtil.isEmpty(userId))
            return res.setBizError(MessageConstant.ERR012,"ユーザーID");

        switch (Common.userType(userId)) {
            case APIConstant.API_USER_TYPE_INTERNAL://社内ユーザー
                if (!apiCommonDao.isExistInternalUser(userId))
                    return res.setBizError(MessageConstant.ERR096);

                productCatalogVos = getProductCatalogs(SystemConstant.CODE1_HINKBN_TEL);
                if (productCatalogVos.size()>0 && StringUtil.isEmpty(storeCode)) {
                    productCatalogVos.remove(0);
                }

                productVos = searchProducts(SystemConstant.CODE1_HINKBN_TEL,SystemConstant.CODE1_HINKBN_1_TEL);

                break;
            case APIConstant.API_USER_TYPE_EXTERNAL://社外ユーザー
                if (!apiCommonDao.isExistExternalUser(userId))
                    return res.setBizError(MessageConstant.ERR096);

                if (StringUtil.isEmpty(storeCode))
                    return res.setBizError( MessageConstant.ERR012,"ストアコード");

                if (!apiCommonDao.isExistStore(storeCode))
                     return res.setBizError(MessageConstant.ERR026);

                productCatalogVos = getProductCatalogs(SystemConstant.CODE1_HINKBN);
                if (null != productCatalogVos && productCatalogVos.size()>0) {
                    productCatalogVos.get(0).setKnjCodeName("過去6か月の契約物件から選択・その他");
                }
                productVos = searchProducts(SystemConstant.CODE1_HINKBN,SystemConstant.CODE1_HINKBN_1);

                break;
            default:
                return res.setBizError(MessageConstant.ERR096);
        }


        //00:list 01 list
        Hashtable<String, List<Product>> catalogProducts = new Hashtable<String, List<Product>>();
        for (A028VO01 item:productVos) {
            Product product = new Product();
            product.setItomodelCd(item.getAnkCode2());
            product.setPropertyNm(item.getKnjCodeName());
            if (catalogProducts.containsKey(item.getAnkCode3())) {
                catalogProducts.get(item.getAnkCode3()).add(product);
            }else {
                List<Product> products= new ArrayList<Product>();
                products.add(product);
                catalogProducts.put(item.getAnkCode3(), products);
            }

        }

        //申込物件履歴
        if (!StringUtil.isEmpty(storeCode)) {
            if (productCatalogVos!=null && productCatalogVos.size()>0) {

                A028VO01 a028VOCatalogs00 = productCatalogVos.get(0);
                List<A028VO01> productHisVos = getProductHistory(storeCode);

                if (productHisVos!=null && productHisVos.size()>0) {
                    //物件履歴がある場合、過去6か月の契約物件から選択・その他
                    for (A028VO01 item:productHisVos) {
                        Product product = new Product();
                        product.setItomodelCd(item.getAnkCode2());
                        product.setPropertyNm(item.getKnjCodeName());

                        if (catalogProducts.containsKey(a028VOCatalogs00.getAnkCode2())) {
                            catalogProducts.get(a028VOCatalogs00.getAnkCode2()).add(product);
                        }else {
                            List<Product> products= new ArrayList<Product>();
                            products.add(product);
                            catalogProducts.put(a028VOCatalogs00.getAnkCode2(), products);
                        }
                    }

                    Product product = new Product();
                    product.setItomodelCd(SystemConstant.STRMSG_HINNAM1CMB_OTHER);
                    product.setPropertyNm(SystemConstant.STRMSG_HINNAM1CMB_OTHER_NM);

                    if (catalogProducts.containsKey(a028VOCatalogs00.getAnkCode2())) {
                        catalogProducts.get(a028VOCatalogs00.getAnkCode2()).add(product);
                    }else {
                        List<Product> products= new ArrayList<Product>();
                        products.add(product);
                        catalogProducts.put(a028VOCatalogs00.getAnkCode2(), products);
                    }

                }else {
                    //物件履歴がない場合、
                    Product product = new Product();
                    product.setItomodelCd(SystemConstant.STRMSG_HINNAM1CMB_OTHER);
                    product.setPropertyNm("なし");

                    if (catalogProducts.containsKey(a028VOCatalogs00.getAnkCode2())) {
                        catalogProducts.get(a028VOCatalogs00.getAnkCode2()).add(product);
                    }else {
                        List<Product> products= new ArrayList<Product>();
                        products.add(product);
                        catalogProducts.put(a028VOCatalogs00.getAnkCode2(), products);
                    }

                    Product productZZZ999 = new Product();
                    productZZZ999.setItomodelCd(SystemConstant.STRMSG_HINNAM1CMB_OTHER);
                    productZZZ999.setPropertyNm(SystemConstant.STRMSG_HINNAM1CMB_OTHER_NM);

                    if (catalogProducts.containsKey(a028VOCatalogs00.getAnkCode2())) {
                        catalogProducts.get(a028VOCatalogs00.getAnkCode2()).add(productZZZ999);
                    }else {
                        List<Product> products= new ArrayList<Product>();
                        products.add(productZZZ999);
                        catalogProducts.put(a028VOCatalogs00.getAnkCode2(), products);
                    }

                }
            }

        }


        List<ProductCatalog> productCatalogs = new ArrayList<ProductCatalog>();
        for (A028VO01 item: productCatalogVos) {
            ProductCatalog productCatalog = new ProductCatalog();
            productCatalog.setCatalogCode(item.getAnkCode2());
            productCatalog.setCatalogName(item.getKnjCodeName());
            if (catalogProducts.containsKey(item.getAnkCode2()))
                productCatalog.setProducts(catalogProducts.get(item.getAnkCode2()));
            productCatalogs.add(productCatalog);
        }

        return res.setBizSuccess(productCatalogs);

    }

    @Override
    public APIResponse searchStores(String userId,String storeCode, String storeName, String branchName) {

        APIResponse res = new APIResponse();

        if (StringUtil.isEmpty(storeCode)) {
        	if (StringUtil.isEmpty(userId))
        		return res.setBizError( MessageConstant.ERR012,"ユーザーID");
        }

        switch (Common.userType(userId)) {
        case APIConstant.API_USER_TYPE_INTERNAL://社内ユーザー
            if (StringUtil.isEmpty(storeCode) && StringUtil.isEmpty(storeName)) {
                return res.setBizError(MessageConstant.ERR012,"ストア漢字名");
            }

            if (!apiCommonDao.isExistInternalUser(userId))
                return res.setBizError(MessageConstant.ERR096);

            Map<String,String> param = new HashMap<String,String>();
            param.put("userId", userId);
            param.put("storeCode", storeCode);
            param.put("storeName", storeName);
            param.put("branchName", branchName);
            List<Store> storeInfos = apiMasterDataDao.searchStores(param);

            //StringBuffer styles = new StringBuffer();
            for (Store store:storeInfos) {
            	//ＦＡＸ連絡区分名称
            	String ankFaxRenKbnName = this.getAnkFaxRenKbnName(store.getAnkFaxRenKbn());
            	store.setAnkFaxRenKbnName(ankFaxRenKbnName);
                Common.setStoreLeaseLoan(store);
            }

            return res.setBizSuccess(storeInfos,500);

        case APIConstant.API_USER_TYPE_EXTERNAL://社外ユーザー
            if (StringUtil.isEmpty(storeCode) && StringUtil.isEmpty(storeName)) {
                return res.setBizError(MessageConstant.ERR012,"ストア漢字名");
            }

            Map<String,String> param2 = new HashMap<String,String>();
            param2.put("userId", userId);
            param2.put("storeCode", storeCode);
            param2.put("storeName", storeName);
            param2.put("branchName", branchName);
            List<Store> storeInfos2 = apiMasterDataDao.searchStores(param2);

            //StringBuffer styles = new StringBuffer();
            for (Store store:storeInfos2) {
            	//ＦＡＸ連絡区分名称
            	String ankFaxRenKbnName = this.getAnkFaxRenKbnName(store.getAnkFaxRenKbn());
            	store.setAnkFaxRenKbnName(ankFaxRenKbnName);
                Common.setStoreLeaseLoan(store);
            }

            return res.setBizSuccess(storeInfos2,500);
        default:
            return res.setBizError(MessageConstant.ERR096);
        }

    }

    @Override
    public APIResponse searchAddressesByZip(String zip1, String zip2,String address, String cityCode, String cityCodeIto) {
        APIResponse res = new APIResponse();

        if (StringUtil.isEmpty(zip1)) {
            if (!StringUtil.isEmpty(zip2)) {
                return res.setBizError(MessageConstant.ERR012,"郵便番号");
            }
        }

        if (StringUtil.isEmpty(zip1) && StringUtil.isEmpty(zip2) ) {
            if (StringUtil.isEmpty(address)) {
                return res.setBizError(MessageConstant.ERR012,"都道府県");
            }
        }

        Map<String,String> param = new HashMap<String,String>();
        param.put("zip", (zip1==null?"":zip1)+(zip2==null?"":zip2));
        param.put("address", address);
        param.put("cityCode", cityCode);
        param.put("cityCodeIto", cityCodeIto);

        List<Address> addresses=apiMasterDataDao.searchAddresses(param);
        return res.setBizSuccess(addresses,500);
    }
    
    public String getAnkFaxRenKbnName(String ankFaxRenKbn) {
    	if(ankFaxRenKbn == null ) {
    		return "";
    	}
    	
    	switch (ankFaxRenKbn) {
	    	case "0":
	    		return "自動停止";
	    	case "5":
	    		return "オートＦ";
	    	case "6":
	    		return "可決のみ";
	    	case "7":
	    		return "否決以外";
	    	case "9":
	    		return "停止";
	    	case "A":
	    		return "可決以外";
	    	default:
	    		return "";
    	}
    }

    @Override
    public APIResponse getCorporateTypes() {
        APIResponse res = new APIResponse();
        List<CorporateType> corporateTypes = apiMasterDataDao.getCorporateTypes();
        return res.setBizSuccess(corporateTypes);
    }
    // add by ld 2018.05.15 社外契約照会対応  Start
    @Override
    public APIResponse getPayFinish() {
        APIResponse res = new APIResponse();
        List<ElementInfo> payFinish = apiMasterDataDao.getPayFinish(SystemConstant.LIST_KANRYONENGETSU);
        return res.setBizSuccess(payFinish);
    }
    
    //契約照会画面のストア選択プルダウン
    @Override
    public APIResponse getAllCompanyStoresByStoreCode(String storeCode) {
    	APIResponse res = new APIResponse();
        List<ElementInfo> StoresInfos= new ArrayList<ElementInfo>();
        CTSVO[] ctsvos = systemInfoService.getAllCompanyStoresByStoreCode(storeCode);
        if (ctsvos!=null && ctsvos.length>0) {
            for (CTSVO ctsvo:ctsvos) {
                if (StringUtil.isBlank(ctsvo.getElementName())) {
                    continue;
                }
                ElementInfo storesInfo = new ElementInfo();
                storesInfo.setElementID(ctsvo.getElementID());
                storesInfo.setElementName(ctsvo.getElementName());
                StoresInfos.add(storesInfo);
            }
        }
        return res.setBizSuccess(StoresInfos);
    }
    // add by ld 2018.05.15 社外契約照会対応   End
}
