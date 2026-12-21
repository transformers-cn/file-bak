//Classification: GE Confidential
package jp.co.gesc.second.dao.impl;

import jp.co.gesc.second.dao.APITokenDao;
import jp.co.gesc.second.valueobject.APIToken;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

public class APITokenDaoImpl  extends SqlMapClientDaoSupport implements APITokenDao {
	
	/** Log4j‚Ì’è‹` */
	private final Log logger = LogFactory.getLog(getClass());
	
	public int createAPIToken(APIToken token) {
		logger.debug("APITokenDaoImpl.createAPIToken()--begin");
		getSqlMapClientTemplate().insert("createAPIToken" , token);
		logger.debug("APITokenDaoImpl.createAPIToken()--finish");
		return 0;
	}

	public int update(APIToken token) {
		logger.debug("APITokenDaoImpl.update()--begin");
		getSqlMapClientTemplate().update("update", token);
		logger.debug("APITokenDaoImpl.update()--finish");
		return 0;
	}

	public APIToken findByToken(String accessToken) {
		logger.debug("APITokenDaoImpl.findByToken()--begin");
		APIToken apiToken = (APIToken) getSqlMapClientTemplate().queryForObject("findByToken", accessToken);
		logger.debug("APITokenDaoImpl.findByToken()--finish");
		return apiToken;
	}

	public APIToken findTokenByUserName(String userName) {
		logger.debug("APITokenDaoImpl.findTokenByUserName()--begin");
		APIToken apiToken = (APIToken) getSqlMapClientTemplate().queryForObject("findTokenByUserName", userName);
		logger.debug("APITokenDaoImpl.findTokenByUserName()--finish");
		return apiToken;
	}

}