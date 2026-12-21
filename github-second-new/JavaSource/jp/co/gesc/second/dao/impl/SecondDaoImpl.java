package jp.co.gesc.second.dao.impl;
import java.util.List;

import jp.co.gesc.second.dao.SecondDao;
import jp.co.gesc.second.valueobject.GuideInfoVO;
import jp.co.gesc.second.valueobject.SecondVO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;
/**
*Classification: GE Confidential
* File Name: A014DaoImpl.java (担当者照会Dao実装)
*　　　　 
* Created: 2008/7/8
* Original Author: Sun Yao(DHC)
*
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:47:12 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/8		Sun Yao		新規作成
*	2.0		2013/11/14		Jiangmq		GEA2_SECOND-ログイン制御-ストア権限の取得
**/
public class SecondDaoImpl  extends SqlMapClientDaoSupport implements SecondDao {

	//テーブル情報照会 
	public List getSerachList(SecondVO secondvo) {
		List list = getSqlMapClientTemplate().queryForList("getSerachListIsDBEnable", secondvo);
		return list;
	}
	
	//ADD 2013/11/14 Jiangmq For GEA2_SECOND-ログイン制御-ストア権限の取得 Start
	/**
	 * 日本GEからの案内情報を取得する
	 * 
	 * @param storeCd ストアコード
	 * @return guideInfoVO 案内情報
	 */
	public GuideInfoVO getGuideInfo(String storeCd) {
		GuideInfoVO guideInfoVO = (GuideInfoVO) getSqlMapClientTemplate().queryForObject("getGuideInfo", storeCd);
		return guideInfoVO;
	}
	//ADD 2013/11/14 Jiangmq For GEA2_SECOND-ログイン制御-ストア権限の取得 End
}