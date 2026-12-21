package jp.co.gesc.second.dao.impl;

import java.util.List;
import jp.co.gesc.second.dao.A010Dao;
import jp.co.gesc.second.valueobject.A010VO;
import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;
/**
*
* File Name: A010DaoImpl.java (支払予定実績照会(明細)Dao実装)
*　　　　 
* Created: 2008/7/28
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
*	1.0		2008/7/28		HeHaiQuan		新規作成
**/
public class A010DaoImpl extends SqlMapClientDaoSupport implements A010Dao{
	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param a010vo
	 * @return List
	 */
	public List getShiharaiMeisaiList(A010VO a010vo) {
		List list = getSqlMapClientTemplate().queryForList("getShiharaiMeisaiListA010", a010vo);
		return list;
	}

	public List getShiharaiMeisaiList2(A010VO a010vo) {
		List list = getSqlMapClientTemplate().queryForList("getShiharaiMeisaiList2A010", a010vo);
		return list;
	}

}
