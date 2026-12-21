package jp.co.gesc.second.api.service;

import javax.servlet.ServletContext;

import jp.co.gesc.second.api.base.APIResponse;

public interface APIAccountService {

    public APIResponse getAccountSettings(String userid,String ip);

    public APIResponse putAccountPassword (String loginUserId, String oldUserPwdNormal, String newUserPwdNormal) throws Exception ;

    public APIResponse postAccountPassword(String mail_to, ServletContext path) throws Exception;

    public APIResponse getAccountStoresByMail(String mail);

    public APIResponse postDeviceTokenInfo( String userId,String deviceToken);
    
    public APIResponse putAccountInitPassword (String loginUserId,String newPassword) throws Exception;
    // ADD 2018/10/17 WangYaoguo 大和向けカスタマイズ  Start
    public APIResponse getValidationCd(String userId,String validationCd);
    // ADD 2018/12/12 Wangwm 大和向けカスタマイズ  Start
    public APIResponse getAccountAuthByStoreCd(String userId, String storeCode, ServletContext context);
    // ADD 2018/12/12 Wangwm 大和向けカスタマイズ  End
    // ADD 2018/10/17 WangYaoguo 大和向けカスタマイズ  End

}
