package jp.co.gesc.second.dao;
import java.util.List;

import jp.co.gesc.second.valueobject.GuideInfoVO;
import jp.co.gesc.second.valueobject.SecondVO;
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
*	2.0		2013/11/14		Jiangmq		GEA2_SECOND-ログイン制御-ストア権限の取得
**/
public interface SecondDao {

	//担当者情報照会 
	public List getSerachList(SecondVO secondvo);
	
	//ADD 2013/11/14 Jiangmq For GEA2_SECOND-ログイン制御-ストア権限の取得 Start
	/**
	 * 日本GEからの案内情報を取得する
	 * 
	 * @param storeCd ストアコード
	 * @return guideInfoVO 案内情報
	 */
	public GuideInfoVO getGuideInfo(String storeCd);
	//ADD 2013/11/14 Jiangmq For GEA2_SECOND-ログイン制御-ストア権限の取得 End
}