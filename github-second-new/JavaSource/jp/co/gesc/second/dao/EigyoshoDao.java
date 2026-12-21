package jp.co.gesc.second.dao;
import java.util.List;

import jp.co.gesc.second.valueobject.EigyoshoVO;
/**
* Classification: GE Confidential
* File Name: IsDBEnableDao.java (担当者照会Daoインタフェース)
*　　　　 
* Created: 2008/7/30
* Original Author: Sun Yao(DHC)
*
*----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:46:58 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/30		Sun Yao		新規作成
**/
public interface EigyoshoDao {

	/**
	 * 営業所情報
	 * 
	 * @param		eigyoshoVO		営業所情報
	 * 
	 * @retrun 		list			営業所情報リスト
	 */
	public List getEigyoshoList(EigyoshoVO eigyoshoVO);
}