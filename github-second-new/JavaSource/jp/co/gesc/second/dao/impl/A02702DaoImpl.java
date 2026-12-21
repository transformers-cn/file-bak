//Classification: GE Confidential
package jp.co.gesc.second.dao.impl;

import java.util.List;

import jp.co.gesc.second.dao.A02702Dao;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.A027VO02;
import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;


public class A02702DaoImpl  extends SqlMapClientDaoSupport implements A02702Dao {

	
	/**
	 * <p>郵便番号によって住所を探します</p>
	 * @param a027_02vo03
	 * @return List
	 */
	public List getAddrList(A027VO02 a027vo02) {
		List list = getSqlMapClientTemplate().queryForList("getZipListA02702", a027vo02);
		return list;
	}

	
	public List getKnjSkkanjiList01() {
		List list = getSqlMapClientTemplate().queryForList("getKnjSkkanjiList01",null);
		return list;
	}
	
	
	
	public List getKnjSkkanjiList02() {
		List list = getSqlMapClientTemplate().queryForList("getKnjSkkanjiList02",null);
		return list;
	}

	// ADD BY ShanYi FOR AMLプロセス 20161223 start
	@Override
	public List getAddressByShikucdAndZipno(A027VO02 a027vo02) {
		return getSqlMapClientTemplate().queryForList("getAddressByShikucdAndZipno", a027vo02);
	}
	// ADD BY ShanYi FOR AMLプロセス 20161223 end
}