package jp.co.smfl.second.service;

import jakarta.servlet.http.HttpServletRequest;
import jp.co.smfl.second.dto.LoginResponseInfo;

public interface A001Service {

//	public LoginResponseInfo createLoginResponseDto(
//			String username) throws Exception;
	
	public LoginResponseInfo createLoginResponseDto(
			String username, 
			String encryptedPwd,
			HttpServletRequest request) throws Exception;
}
