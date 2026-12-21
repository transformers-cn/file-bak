package jp.co.smfl.second.service;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.second.dto.LoginResponseInfo;

public interface LoginService {
	
	public LoginResponseInfo login(HttpServletRequest request, HttpServletResponse response) throws Exception;

}
