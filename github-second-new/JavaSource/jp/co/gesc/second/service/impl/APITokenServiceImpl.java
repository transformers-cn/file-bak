package jp.co.gesc.second.service.impl;

import java.util.Calendar;
import java.util.UUID;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.APITokenDao;
import jp.co.gesc.second.service.APITokenService;
import jp.co.gesc.second.valueobject.APIToken;
import org.springframework.transaction.annotation.Transactional;

//@Service
@Transactional(readOnly = true)
public class APITokenServiceImpl extends BaseBusinessServiceImpl implements APITokenService {

	private APITokenDao apiTokenDao;

	public APITokenDao getApiTokenDao() {
		return apiTokenDao;
	}

	public void setApiTokenDao(APITokenDao apiTokenDao) {
		this.apiTokenDao = apiTokenDao;
	}

	public APIToken getTokenByUsername(String userName) {
		APIToken token = this.apiTokenDao.findTokenByUserName(userName);
		return token;
	}
	
	public APIToken apiLogin(String userName) {
		// to find if the token exist
		APIToken apiToken = (APIToken) apiTokenDao.findTokenByUserName(userName);
		if (apiToken == null) {
			// create a new token
			final String accessToken = UUID.randomUUID().toString();
			final String refreshToken = UUID.randomUUID().toString();
			apiToken = createAPIToken(userName, accessToken, refreshToken);
			this.apiTokenDao.createAPIToken(apiToken);
		} else {
			// if exist, check if it is expired
			//1800000 milliseconds = 30 minutes
			checkAndUpdateExpiredToken(apiToken);
		}
		apiToken = (APIToken) apiTokenDao.findTokenByUserName(userName);
		return apiToken;
	}

	private APIToken createAPIToken(String userName, final String accessToken, final String refreshToken) {
		APIToken apiToken = new APIToken();
		apiToken.setUserName(userName);
		apiToken.setAccessToken(accessToken);
		apiToken.setRefreshToken(refreshToken);
		return apiToken;
	}

	private APIToken checkAndUpdateExpiredToken(APIToken apiToken) {
		boolean isExpired = Calendar.getInstance().getTimeInMillis()-apiToken.getExpireTime().getTime()>1800000;
		if (isExpired) {
			String newToken = UUID.randomUUID().toString();
			apiToken.setRefreshToken(apiToken.getAccessToken());
			apiToken.setAccessToken(newToken);
			// if expired, swift and update refresh token to authToken
			apiTokenDao.update(apiToken);
			return apiToken;
		}
		return apiToken;
	}

	public APIToken checkToken(String token) {
		// to find if the token exist
		APIToken apiToken = (APIToken) apiTokenDao.findByToken(token);
		if (apiToken!=null) {
			return checkAndUpdateExpiredToken(apiToken);
		} 
		return null;
	}
}
