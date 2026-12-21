package jp.co.gesc.base.dao.impl;

import javax.servlet.http.HttpServletRequest;

import jp.co.gesc.base.dao.LogCommandDao;
import jp.co.gesc.base.valueobject.LogCommandVO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

public class LogCommandDaoImpl extends SqlMapClientDaoSupport implements LogCommandDao {
	
	/**
	 * êÈåæÇçsÇ§
	 */ 
	public void insertLog(LogCommandVO logVO) {
		
		getSqlMapClientTemplate().insert("insertLog", logVO);
		
	}
	
	/**
	 * êÈåæÇçsÇ§
	 */ 
	public void updateLog(LogCommandVO logVO) {
		
		getSqlMapClientTemplate().update("updateLog", logVO);
		
	}
	
	
	public Object getLogId(LogCommandVO logVO) {

		return getSqlMapClientTemplate().queryForObject("getLogId", logVO);
	}
	
	public void updateLogByLogId(LogCommandVO logVO) {
		
		getSqlMapClientTemplate().update("updateLogByLogId", logVO);
	}
	
	public void updateLoginEndTimeByLogId(LogCommandVO logVO) {
		
		getSqlMapClientTemplate().update("updateLoginEndTimeByLogId", logVO);
	}

}
