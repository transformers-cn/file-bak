package jp.co.gesc.second.service;

import java.util.List;
import jp.co.gesc.second.valueobject.A008VO;

/**
*
* File Name: A008Service.java (支払予定実績照会(支払日別)サービスインタフェース)
*　　　　 
* Created: 2008/7/15
* Original Author: HeHaiQuan(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:45:59 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15		HeHaiQuan		新規作成
**/
public interface A008Service {
	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param a008vo
	 * @return List
	 */
	public List getShiharaiList(A008VO a008vo);
	
	/**
	 * <p>入金日により、一覧検索</p>
	 * 
	 * @param a008vo
	 * @return List
	 */
	public List getAnkShihaymdList(A008VO a008vo);
}
