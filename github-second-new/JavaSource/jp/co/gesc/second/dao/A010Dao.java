package jp.co.gesc.second.dao;

import java.util.List;
import jp.co.gesc.second.valueobject.A010VO;
/**
*
* File Name: A010Dao.java (支払予定実績照会(明細)Daoインタフェース)
*　　　　 
* Created: 2008/7/28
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
*	1.0		2008/7/28		HeHaiQuan		新規作成
**/
public interface A010Dao {
	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param a010vo
	 * @return List
	 */
	public List getShiharaiMeisaiList(A010VO a010vo);
	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param a010vo
	 * @return List
	 */
	public List getShiharaiMeisaiList2(A010VO a010vo);
}
