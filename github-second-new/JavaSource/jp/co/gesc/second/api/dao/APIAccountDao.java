package jp.co.gesc.second.api.dao;

import java.util.List;

import jp.co.gesc.second.api.model.DeviceToken;
import jp.co.gesc.second.api.model.OnedayPassword;
import jp.co.gesc.second.api.model.SSOUser;
import jp.co.gesc.second.api.model.StoreInfo;
import jp.co.gesc.second.api.model.UserInfo;
import jp.co.gesc.second.valueobject.A002VO;

public interface APIAccountDao {

    public SSOUser getUserInfoBySSO(String ssoId);

    public UserInfo getUserInfoById(String userId);

    public StoreInfo getStoreInfoById(String storeCode);

    public DeviceToken selectDeviceTokenInfo(DeviceToken apiDeviceTokenvo);
    public void insertDeviceTokenInfo(DeviceToken apiDeviceTokenvo);
    public int updateDeviceTokenInfo(DeviceToken apiDeviceTokenvo);
    
    public List<String> getHonTenByMail(String mail);
    
    public List<String> getUserIdByMail(String mail);
	//ユーザーID検索
	public List<String> getUserIdListByMail(String mail);
	
	public List<A002VO> getSmartSecondAccountListByEmail(String ankEmail);

	public List<String> getUserIdByMailforInit(String loginUserId);
	// ADD 2018/10/17 WangYaoguo 大和向けカスタマイズ  Start
	public OnedayPassword selectOneDayPasswordInfo(String loginUserId); 
	
	public void insertOnedayPasswordInfo(OnedayPassword onedayPassword);
	
	public int updateOnedayPasswordCount(OnedayPassword onedayPassword);
	
	public int updateOnedayPasswordInfo(OnedayPassword onedayPassword);
	
	public int lockAccount(String userId);
	
	public int resetPwdFailCnt(String userId);
	
	public int resetErrCount(String userId);
	
	public String getAccountAuthByStoreCd(String storeCode);
	
	public String getUserPhoneNumByUserId(String userId);
	// ADD 2018/10/17 WangYaoguo 大和向けカスタマイズ  End
}
