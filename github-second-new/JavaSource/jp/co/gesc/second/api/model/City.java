package jp.co.gesc.second.api.model;
import java.io.Serializable;

public class City implements Serializable {
	
	//s‹æ‚b
	private String cityCode;
	//“sŒ§‚bis‹æŠİj
	private String stateCode;
	//s‹æŠ¿–¼i‚Pj
	private String cityName;
	//s‹æŠ¿–¼i‚Qj
	private String cityName2;

	/**
	 * @return the cityCode
	 */
	public String getCityCode() {
		return cityCode;
	}
	public void setCityCode(String cityCode) {
		this.cityCode = cityCode;
	}

	/**
	 * @return the stateCode
	 */
	public String getStateCode() {
		return stateCode;
	}
	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}

	/**
	 * @return the cityName
	 */
	public String getCityName() {
		return cityName;
	}
	public void setCityName(String cityName) {
		this.cityName = cityName;
	}

	/**
	 * @return the cityName2
	 */
	public String getCityName2() {
		return cityName2;
	}
	public void setCityName2(String cityName2) {
		this.cityName2 = cityName2;
	}
	

}