package jp.co.gesc.second.dao.impl;

import java.util.List;

import jp.co.gesc.second.dao.MSDetListSelectDao;
import jp.co.gesc.second.valueobject.MSReferenceVO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

/**
*Classification: GE Confidential
* File Name: MSDetListSelectDaoImpl.java (明細選択Dao実装)
*　　　　 
* Created: 2008/8/6
* Original Author: Zhang Nianwen(DHC)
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
*	1.0		2008/8/6		Zhang Nianwen	新規作成
**/

public class MSDetListSelectDaoImpl  extends SqlMapClientDaoSupport implements MSDetListSelectDao {
	/**
	 * 明細選択情報の取得
	 * @param referenceVO		携帯照会マスタVO
	 * @return List				明細選択情報
	 */
	public List getMSDetListSeleInfo(MSReferenceVO referenceVO) {
		
		List list = getSqlMapClientTemplate().queryForList("getMSDetListSeleInfo", referenceVO);
		return list;
	}
}