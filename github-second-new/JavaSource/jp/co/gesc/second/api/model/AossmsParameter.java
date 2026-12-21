package jp.co.gesc.second.api.model;

/**
*
* File Name: AossmsParameter.java (AOSSMS送信モーデル)
*
* Created: 2018/11/01
* Original Author: WangYaoguo
*
*-----------------------------------------------------------
*　Version    When            Who            Why
*-----------------------------------------------------------
*    1.0     2018/11/01     WangYaoguo      新規作成
**/
public class AossmsParameter {
    private String phoneNumber;   // ユーザ携帯
    private String smsCode;   	  // 送信ID
    private String result;
    
	/**
     * @return smsCode
     */
	public String getPhoneNumber() {
		return phoneNumber;
	}
	
    /**
     * @param phoneNumber セットする phoneNumber
     */
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	
	/**
     * @return smsCode
     */
	public String getSmsCode() {
		return smsCode;
	}

    /**
     * @param smsCode セットする smsCode
     */
	public void setSmsCode(String smsCode) {
		this.smsCode = smsCode;
	}
	
	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

}
