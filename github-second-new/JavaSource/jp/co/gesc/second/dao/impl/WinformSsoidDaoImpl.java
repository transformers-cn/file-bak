package jp.co.gesc.second.dao.impl;

import java.util.List;

import jp.co.gesc.second.dao.WinformSsoidDao;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

public class WinformSsoidDaoImpl extends SqlMapClientDaoSupport implements WinformSsoidDao {

	/**
	 * WinformログインできるSSOIDのListを取得する
	 *
	 * @return List ログインできるSSOIDのList
	 */
	@Override
	public List getWinformSsoidList() {
		List winformSsoidList = getSqlMapClientTemplate().queryForList("getWinformSsoidList", null);
		return winformSsoidList;
	}

}
