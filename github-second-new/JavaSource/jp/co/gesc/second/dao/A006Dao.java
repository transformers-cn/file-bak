package jp.co.gesc.second.dao;

import java.util.List;
import jp.co.gesc.second.valueobject.A006VO;

/**
*
* File Name: A006Dao.java (契約内容照会Daoインタフェース)
*　　　　 
* Created: 2008/7/8
* Original Author: AiHui(DHC)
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
*	1.0		2008/7/8		AiHui		新規作成
*	2.0		2013/6/21		SunJiaYang	S0130002 本店集計
*	3.0		2013/11/25		JiangHaoRan	 GU_OPTION
**/
public interface A006Dao {
	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param sed001vo01
	 * @return List
	 */
	public List getSerachList(A006VO a006VO);
//add by sunjiayang for S0130002 本店集計　2013/06/21 start	
	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param sed001vo01
	 * @return List
	 */	
	public List getSearchShiten (A006VO a006VO);
//add by sunjiayang for S0130002 本店集計　2013/06/21 end
	
// add by jianghaoran for GU_OPTION 2013/11/25 start
	/**
	 * 解約したい契約を取得する
	 * 
	 * @param a006VO
	 * @return List
	 */
	public List getKaiyaku(A006VO a006vo);
//	 add by jianghaoran for GU_OPTION 2013/11/25 end
}
