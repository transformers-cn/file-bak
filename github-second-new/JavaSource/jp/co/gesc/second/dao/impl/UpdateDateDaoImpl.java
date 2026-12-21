package jp.co.gesc.second.dao.impl;

import jp.co.gesc.second.dao.UpdateDateDao;
import jp.co.gesc.second.valueobject.UpdateDateVO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;
/**
*
* File Name: UpdateDateDaoImpl.java (更新日付Dao実装)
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
**/
public class UpdateDateDaoImpl extends SqlMapClientDaoSupport implements UpdateDateDao{

	public UpdateDateVO getAnkTblKsnymdList(String ankTblKsnymd) {
		
		UpdateDateVO updateDateVO = (UpdateDateVO)getSqlMapClientTemplate().queryForObject("getAnkTblKsnymdList",ankTblKsnymd);
		
		return updateDateVO;
		
	}

}
