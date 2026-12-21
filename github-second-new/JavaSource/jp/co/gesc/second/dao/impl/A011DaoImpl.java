package jp.co.gesc.second.dao.impl;

import java.util.List;
import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;
import jp.co.gesc.second.dao.A011Dao;
import jp.co.gesc.second.valueobject.A011VO;
/**
*
* File Name: A011DaoImpl.java (支払予定実績照会(決済口座変更)Dao実装)
*　　　　 
* Created: 2008/7/31
* Original Author: HeHaiQuan(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:47:12 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/31		HeHaiQuan		新規作成
**/
public class A011DaoImpl extends SqlMapClientDaoSupport implements A011Dao{
	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param a011vo
	 * @return List
	 */
	public List getShiharaiHenkouList(A011VO a011vo) {
		List list = getSqlMapClientTemplate().queryForList("getShiharaiHenkouListA011", a011vo);
		return list;
	}
	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param a011vo
	 * @return List
	 */
	public List getShiharaiHenkouList2(A011VO a011vo) {
		List list = getSqlMapClientTemplate().queryForList("getShiharaiHenkouList2A011", a011vo);
		return list;
	}

}
