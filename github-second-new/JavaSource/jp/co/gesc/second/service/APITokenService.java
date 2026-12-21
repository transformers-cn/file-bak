package jp.co.gesc.second.service;

import jp.co.gesc.second.valueobject.APIToken;

public interface APITokenService {

	APIToken apiLogin(String userName);
	
	APIToken checkToken(String token);

}
