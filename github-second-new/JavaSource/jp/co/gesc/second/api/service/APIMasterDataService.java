package jp.co.gesc.second.api.service;

import jp.co.gesc.second.api.base.APIResponse;

public interface APIMasterDataService {

    public APIResponse getIndustries();

    public APIResponse getStates();

    public APIResponse getSettings();

    public APIResponse getCities();

    public APIResponse getProducts(String userId,String storeCode);

    public APIResponse searchStores(String userId,String storeCode, String storeName, String branchName);

    public APIResponse searchAddressesByZip(String zip1, String zip2, String address, String cityCode, String cityCodeIto);

    public APIResponse getCorporateTypes();
    
    // add by ld 2018.05.15 ĞŠOŒ_–ñÆ‰ï‘Î‰  Start
    public APIResponse getPayFinish();
    
    public APIResponse getAllCompanyStoresByStoreCode(String storeCode);
    // add by ld 2018.05.15 ĞŠOŒ_–ñÆ‰ï‘Î‰   End

}
