package jp.co.gesc.second.dao;

import jp.co.gesc.second.valueobject.APIToken;

public interface APITokenDao {

	public int createAPIToken(APIToken token);

	public int update(APIToken token);

	public APIToken findTokenByUserName(String userName);

	public APIToken findByToken(String token);

}
