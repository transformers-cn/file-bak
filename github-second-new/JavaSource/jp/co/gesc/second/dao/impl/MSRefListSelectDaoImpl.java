package jp.co.gesc.second.dao.impl;

import java.util.List;
import jp.co.gesc.second.dao.MSRefListSelectDao;
import jp.co.gesc.second.valueobject.MSReferenceVO;
import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

/**
*Classification: GE Confidential
* File Name: MSRefListSelectDaoImpl.java (照会日選択Dao実装)
*　　　　 
* Created: 2008/8/4
* Original Author: Zhang Nianwen(DHC)
*
*Classification: GE Confidential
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
*	1.0		2008/8/4		Zhang Nianwen		新規作成
**/

public class MSRefListSelectDaoImpl  extends SqlMapClientDaoSupport implements MSRefListSelectDao {
	/**
	 * 照会日選択情報の取得
	 * @param MSReferenceVO		携帯照会マスタVO
	 * @return List				照会日選択情報
	 */
	public List getMSRefListSeleInfo(MSReferenceVO referenceVO) {

		List list = getSqlMapClientTemplate().queryForList("getMSRefListSeleInfo", referenceVO);
		return list;	
	}
}