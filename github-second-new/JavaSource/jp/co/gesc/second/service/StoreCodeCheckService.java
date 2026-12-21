package jp.co.gesc.second.service;

import java.util.List;
import jp.co.gesc.second.valueobject.StoreCodeVO;

/**
*
* File Name: StoreCodeCheckService.java (ストアコードチェック)
*　　　　 
* Created: 2012/11/15
* Original Author: WangYuanShen(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2012/11/15 22:45:59 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/11/15		WangYuanShen	新規作成
**/
public interface StoreCodeCheckService {
	/**
	 * <p>検索条件により、ストアコードを検索</p>
	 * 
	 * @param a008vo
	 * @return List
	 */
	public  StoreCodeVO getStoreCodeCount(StoreCodeVO storeCodeVO);
	
}
