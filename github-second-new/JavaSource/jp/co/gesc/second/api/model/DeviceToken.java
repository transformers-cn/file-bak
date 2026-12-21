package jp.co.gesc.second.api.model;
import java.io.Serializable;

/**
*
* File Name: APIDeviceTokenVO.java
*
* Created: 2017/05/03
* Original Author: LD
* 
*-----------------------------------------------------------
* 	Version		When			Who			Why
*-----------------------------------------------------------
*	1.0			2017/05/03		LD			V‹Kì¬
**/
public class DeviceToken implements Serializable {
	
	//İ’èID
	private String deviceToken;
	//ƒ†[ƒUID
	private String userId;
	//“o˜^“ú
	private String createDate;
	//XV“ú
	private String updateDate;
	
	/**
	 * @return the deviceToken
	 */
	public String getDeviceToken() {
		return deviceToken;
	}
	/**
	 * @param deviceToken the deviceToken to set
	 */
	public void setDeviceToken(String deviceToken) {
		this.deviceToken = deviceToken;
	}
	/**
	 * @return the userId
	 */
	public String getUserId() {
		return userId;
	}
	/**
	 * @param userId the userId to set
	 */
	public void setUserId(String userId) {
		this.userId = userId;
	}
	/**
	 * @return the createDate
	 */
	public String getCreateDate() {
		return createDate;
	}
	/**
	 * @param createDate the createDate to set
	 */
	public void setCreateDate(String createDate) {
		this.createDate = createDate;
	}
	/**
	 * @return the updateDate
	 */
	public String getUpdateDate() {
		return updateDate;
	}
	/**
	 * @param updateDate the updateDate to set
	 */
	public void setUpdateDate(String updateDate) {
		this.updateDate = updateDate;
	}
}