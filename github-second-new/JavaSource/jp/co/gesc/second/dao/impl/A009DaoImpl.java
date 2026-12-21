package jp.co.gesc.second.dao.impl;

import java.util.List;
import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;
import jp.co.gesc.second.dao.A009Dao;
import jp.co.gesc.second.valueobject.A009VO;
/**
*
* File Name: A009DaoImpl.java (支払予定実績照会(取扱店別)Dao実装)
*　　　　 
* Created: 2008/7/22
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
*	1.0		2008/7/22		HeHaiQuan		新規作成
*	2.0		2013/6/25		SunJiaYang		S0130002 本店集計	
**/
public class A009DaoImpl extends SqlMapClientDaoSupport implements A009Dao{
	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param a009vo
	 * @return List
	 */
	public List getShiharaiSakibetsuList(A009VO a009vo) {
		// mod by sunjiayang for S013002 本店集計　2013/06/25 start
		List list = null;
		if("1".equals(a009vo.getHotenFlag())){
			list = getSqlMapClientTemplate().queryForList("getShiharaiShitenListA009", a009vo);
		} else {
			list = getSqlMapClientTemplate().queryForList("getShiharaiSakibetsuListA009", a009vo);
		}
		// mod by sunjiayang for S013002 本店集計　2013/06/25 end
		return list;
	}

	public List getShiharaiSakibetsuList2(A009VO a009vo) {
		List list = getSqlMapClientTemplate().queryForList("getShiharaiSakibetsuList2A009", a009vo);
		return list;
	}
	
	// add by sunjiayang for S0130002 本店集計　2013/06/26 start
	/**
	 * <p>CSV検索条件により、一覧検索</p>
	 * 
	 * @param a009vo
	 * @return List
	 */
	public List getCSVListA009(A009VO a009vo) {
		List list = getSqlMapClientTemplate().queryForList("getCSVListA009", a009vo);
		return list;
	}
	// add by sunjiayang for S0130002 本店集計　2013/06/26 end
}
