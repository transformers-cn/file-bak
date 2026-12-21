package jp.co.gesc.second.api.dao;

import java.util.List;
import java.util.Map;

import jp.co.gesc.second.api.model.Address;
import jp.co.gesc.second.api.model.City;
import jp.co.gesc.second.api.model.CorporateType;
import jp.co.gesc.second.api.model.ElementInfo;
import jp.co.gesc.second.api.model.Setting;
import jp.co.gesc.second.api.model.Store;

public interface APIMasterDataDao {

    //s‹æî•ñ
    public List<City> getCities();

    public List<City> getCitiesByState(String stateCode);

    public List<Setting> getSettings();

    public List<Store> searchStores(Map<String, String> param);

    public List<Address> searchAddresses(Map<String,String> param);

    public Setting getSettings(String key);
    
    public List<CorporateType> getCorporateTypes();
    
    // add by ld 2018.03.12 SMART SECONDˆø—p‘Î‰  Start
    public boolean getCorporateTypesForCodeName(String knjCodeName);
    // add by ld 2018.03.12 SMART SECONDˆø—p‘Î‰  End
    // add by ld 2018.05.15 ĞŠOŒ_–ñÆ‰ï‘Î‰  Start
    public List<ElementInfo> getPayFinish(String code);
    // add by ld 2018.05.15 ĞŠOŒ_–ñÆ‰ï‘Î‰   End
}
