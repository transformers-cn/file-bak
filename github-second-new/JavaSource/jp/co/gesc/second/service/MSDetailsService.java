package jp.co.gesc.second.service;

import java.util.List;

import jp.co.gesc.second.valueobject.MSReferenceVO;

/**
*Classification: GE Confidential
* File Name: MSDetailsService.java (詳細画面サービスインタフェース)
*　　　　 
* Created: 2008/8/8
* Original Author: Zhang Nianwen(DHC)
*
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
*	1.0		2008/8/8		Zhang Nianwen	新規作成
**/

public interface MSDetailsService {
	/**
	 * 詳細情報の取得
	 * @param referenceVO		携帯照会マスタVO
	 * @return List				詳細情報
	 */
	public List getMSDetailsInfo(MSReferenceVO referenceVO);
}