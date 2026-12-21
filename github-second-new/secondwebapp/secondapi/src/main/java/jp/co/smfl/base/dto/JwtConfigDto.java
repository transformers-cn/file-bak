package jp.co.smfl.base.dto;

public class JwtConfigDto {
	private String jwtConfigKey;
	private String jwtConfigValue;
	public String getJwtConfigKey() {
		return jwtConfigKey;
	}
	public void setJwtConfigKey(String jwtConfigKey) {
		this.jwtConfigKey = jwtConfigKey;
	}
	public String getJwtConfigValue() {
		return jwtConfigValue;
	}
	public void setJwtConfigValue(String jwtConfigValue) {
		this.jwtConfigValue = jwtConfigValue;
	}
}
