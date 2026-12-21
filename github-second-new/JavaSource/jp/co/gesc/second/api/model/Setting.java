package jp.co.gesc.second.api.model;
import java.io.Serializable;

/**
*
* File Name: APISettingsVO.java
*
* Created: 2017/05/03
* Original Author: LD
* 
*-----------------------------------------------------------
* 	Version		When			Who			Why
*-----------------------------------------------------------
*	1.0			2017/05/03		LD			V‹Kì¬
**/
public class Setting implements Serializable {
	
	//İ’èID
	private String key;
	//İ’è“à—e
	private String value;
	
	/**
	 * @return the key
	 */
	public String getKey() {
		return key;
	}
	/**
	 * @param key the key to set
	 */
	public void setKey(String key) {
		this.key = key;
	}
	/**
	 * @return the value
	 */
	public String getValue() {
		return value;
	}
	/**
	 * @param value the value to set
	 */
	public void setValue(String value) {
		this.value = value;
	}
}