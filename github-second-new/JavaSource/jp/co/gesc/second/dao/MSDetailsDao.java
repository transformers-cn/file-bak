package jp.co.gesc.second.dao;

import java.util.List;

import jp.co.gesc.second.valueobject.MSReferenceVO;

/**
* Classification: GE Confidential
* File Name: MSDetailsDao.java (詳細画面Daoインタフェース)
*　　　　 
* Created: 2008/8/8
* Original Author: Zhang Nianwen(DHC)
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
*	1.0		2008/8/8		Zhang Nianwen	新規作成
**/

public interface MSDetailsDao {
	/**
	 * 詳細情報の取得
	 * @param referenceVO		携帯照会マスタVO
	 * @return List				詳細情報
	 */
	public List getMSDetailsInfo(MSReferenceVO referenceVO);
}