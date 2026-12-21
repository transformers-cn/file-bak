//Classification: GE Confidential
package jp.co.gesc.second.dao.impl;

import java.util.List;

import jp.co.gesc.second.dao.A02602Dao;
import jp.co.gesc.second.valueobject.A026VO01;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;


public class A02602DaoImpl  extends SqlMapClientDaoSupport implements A02602Dao {

	/**
	 * <p>ˆÄŒ’S“–Ò–¼‚É‚æ‚Á‚Ä“o˜^Ï’S“–Òî•ñ‚ğŒŸõ‚·‚é</p>
	 * @param a026VO01(storeCode ƒXƒgƒACD userName ˆÄŒ’S“–Ò–¼)
	 * @return List
	 */
	public List getStoreUserMailsList(A026VO01 a026VO01) {
		List list = getSqlMapClientTemplate().queryForList("getStoreUserMailsList", a026VO01);
		return list;
	}
}