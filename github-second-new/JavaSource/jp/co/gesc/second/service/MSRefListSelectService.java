package jp.co.gesc.second.service;

import java.util.List;
import jp.co.gesc.second.valueobject.MSReferenceVO;

/**
*Classification: GE Confidential
* File Name: MSRefListSelectService.java (照会日選択サービスインタフェース)
*　　　　 
* Created: 2008/8/4
* Original Author: Zhang Nianwen(DHC)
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
*	1.0		2008/8/4		Zhang Nianwen		新規作成
**/

public interface MSRefListSelectService {
	/**
	 * 照会日選択情報の取得
	 * @param MSReferenceVO		携帯照会マスタVO
	 * @return referenceVO				照会日選択情報
	 */
	public List getMSRefListSeleInfo(MSReferenceVO referenceVO);
}