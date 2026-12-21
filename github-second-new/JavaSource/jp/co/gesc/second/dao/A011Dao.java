package jp.co.gesc.second.dao;

import java.util.List;
import jp.co.gesc.second.valueobject.A011VO;
/**
*
* File Name: A011Dao.java (支払予定実績照会(決済口座変更)Daoインタフェース)
*　　　　 
* Created: 2008/7/31
* Original Author: HeHaiQuan(DHC)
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
*	1.0		2008/7/31		HeHaiQuan		新規作成
**/
public interface A011Dao {
	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param a011vo
	 * @return List
	 */
	public List getShiharaiHenkouList(A011VO a011vo);
	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param a011vo
	 * @return List
	 */
	public List getShiharaiHenkouList2(A011VO a011vo);
}
