package jp.co.gesc.second.dao;

import jp.co.gesc.second.valueobject.UpdateDateVO;

/**
*
* File Name: UpdateDateDao.java (更新日付Daoインタフェース)
*　　　　 
* Created: 2008/7/15
* Original Author: HeHaiQuan(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:46:58 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15		HeHaiQuan		新規作成
**/
public interface UpdateDateDao {
	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param ankTblKsnymd
	 * @return String
	 */
	public UpdateDateVO getAnkTblKsnymdList(String ankTblKsnymd);
}
