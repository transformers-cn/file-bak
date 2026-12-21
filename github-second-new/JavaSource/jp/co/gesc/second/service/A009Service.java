package jp.co.gesc.second.service;

import java.util.List;
import jp.co.gesc.second.valueobject.A009VO;


/**
*
* File Name: A009Service.java (支払予定実績照会(取扱店別)サービスインタフェース)
*　　　　 
* Created: 2008/7/22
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
*	1.0		2008/7/22		HeHaiQuan		新規作成
*	2.0		2013/6/26		SunJiaYang		S0130002 本店集計
**/
public interface A009Service {
	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param a009vo
	 * @return List
	 */
	public List getShiharaiSakibetsuList(A009VO a009vo);
	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param a009vo
	 * @return List
	 */
	public List getShiharaiSakibetsuList2(A009VO a009vo);
// add by sunjiayang for S0130002 本店集計　start
	/**
	 * <p>CSV検索条件により、一覧検索</p>
	 * 
	 * @param a009vo
	 * @return List
	 */
	public List getCSVListA009(A009VO a009vo);
// add by sunjiayang for S0130002 本店集計　end
}
