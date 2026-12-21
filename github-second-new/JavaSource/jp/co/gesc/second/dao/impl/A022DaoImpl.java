package jp.co.gesc.second.dao.impl;

import java.util.List;

import jp.co.gesc.second.dao.A022Dao;
import jp.co.gesc.second.valueobject.A022VO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;
/**
* File Name: A022DaoImpl.java (ïîèêïœçXDaoé¿ëï)
*-----------------------------------------------------------
*Å@Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2017/01/17		 ShanYi		      êVãKçÏê¨
**/
public class A022DaoImpl  extends SqlMapClientDaoSupport implements A022Dao {

	@Override
	public String getKnjjiGyosyonamnByStoreCd(A022VO a022vo) {
		return (String)getSqlMapClientTemplate().queryForObject("getKnjjiGyosyonamnByStoreCd", a022vo);
	}
	
	@Override
	public List getBusyoCollectionSelect(A022VO a022vo) {
		return getSqlMapClientTemplate().queryForList("getBusyoNmList", a022vo);	
	}

	@Override
	public String getAnkUserAESPwdByUserId(A022VO a022vo) {
		return (String)getSqlMapClientTemplate().queryForObject("getAnkUserAESPwdByUserId", a022vo);
	}

	@Override
	public void insertCopyUserid(A022VO a022vo) {
		getSqlMapClientTemplate().insert("insertCopyUserid", a022vo);
	}

	@Override
	public List getUserIdByNewStoreCd(A022VO a022vo) {
		return getSqlMapClientTemplate().queryForList("getUserIdByNewStoreCd", a022vo);	
	}

	@Override
	public void insertBusyoChangeLog(A022VO a022vo) {
		getSqlMapClientTemplate().insert("insertBusyoChangeLog", a022vo);
	}
}