package jp.co.gesc.second.dao.impl;
import java.util.List;

import jp.co.gesc.second.dao.EigyoshoDao;
import jp.co.gesc.second.valueobject.EigyoshoVO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;
/**
*Classification: GE Confidential
* File Name: A014DaoImpl.java (営業所情報Dao実装)
*　　　　 
* Created: 2008/7/8
* Original Author: Sun Yao(DHC)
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
*	1.0		2008/7/8		Sun Yao		新規作成
**/
public class EigyoshoDaoImpl  extends SqlMapClientDaoSupport implements EigyoshoDao {

	/**
	 * 営業所情報
	 * 
	 * @param		eigyoshoVO		営業所情報
	 * 
	 * @retrun 		list			営業所情報リスト
	 */
	public List getEigyoshoList(EigyoshoVO eigyoshoVO) {
		List list = getSqlMapClientTemplate().queryForList("getEigyoshoInfoList", eigyoshoVO);
		return list;
	}
}