package jp.co.gesc.second.dao.impl;


import java.util.List;

import jp.co.gesc.second.dao.A008Dao;
import jp.co.gesc.second.valueobject.A008VO;


import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;
/**
*
* File Name: A008DaoImpl.java (支払予定実績照会(支払日別)Dao実装)
*　　　　 
* Created: 2008/7/15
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
*	1.0		2008/7/15		HeHaiQuan		新規作成
*	2.0		2013/6/19		SunJiaYang		S0130002 本店集計
**/
public class A008DaoImpl extends SqlMapClientDaoSupport implements A008Dao{
	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param a008vo
	 * @return List
	 */
	public List getShiharaiList(A008VO a008vo) {
		//mod by sunjiayang for S0130002 本店集計 2013/06/19 start
		List list = null;
		if("1".equals(a008vo.getHotenFlag())){
			list = getSqlMapClientTemplate().queryForList("getShiharaiListShiten", a008vo);
		} else {
		    list = getSqlMapClientTemplate().queryForList("getShiharaiListA008", a008vo);
		}
		//mod by sunjiayang for S0130002 本店集計 2013/06/19 end
		return list;
	}
	
	/**
	 * <p>入金日により、一覧検索</p>
	 * 
	 * @param a008vo
	 * @return List
	 */
	public List getAnkShihaymdList(A008VO a008vo) {
		//mod by sunjiayang for S0130002 本店集計 2013/06/19 start
		List list = null;
		if("1".equals(a008vo.getHotenFlag())){
			list = getSqlMapClientTemplate().queryForList("getAnkShihaymdListShiten", a008vo);
		} else {
			list = getSqlMapClientTemplate().queryForList("getAnkShihaymdListA008", a008vo);
		}
		//mod by sunjiayang for S0130002 本店集計 2013/06/19 end
		return list;
	}
}
