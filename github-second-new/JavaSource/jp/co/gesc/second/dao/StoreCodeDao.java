package jp.co.gesc.second.dao;

import jp.co.gesc.second.valueobject.StoreCodeVO;

/**
*
* File Name: StoreCodeDao.java (ストアコードチェック)
*　　　　 
* Created: 2012/11/15
* Original Author: WangYuanShen(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:46:57 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/11/15		WangYuanShen		新規作成
**/
public interface StoreCodeDao {
	
	/**
	 * ストアコード件数
	 */
	public StoreCodeVO selectStoreCodeVO(StoreCodeVO storeCodeVO);
	
}
