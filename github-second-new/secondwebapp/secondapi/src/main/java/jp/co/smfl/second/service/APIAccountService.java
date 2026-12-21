package jp.co.smfl.second.service;

import jakarta.servlet.ServletContext;
import jp.co.smfl.second.dto.APIResponseDto;

public interface APIAccountService {

	public APIResponseDto postAccountPassword(String mail_to, ServletContext path) throws Exception;
	
	public APIResponseDto getAccountSettings(String userId,String ip);
	
	// TODO　他のメソッドは対応APIの開発者を実装します。
}
