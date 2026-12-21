package jp.co.gesc.second.dao;

import jp.co.gesc.second.valueobject.UN1M058VO;


/**
*
* File Name: Un1m058Dao.java (IPチェック情報Daoインタフェース)
*　　　　 
* Created: 2016/08/29
* Original Author: YinDedong
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/08/29		YinDedong		FX注文書対応新規作成
**/
public interface Un1m058Dao {
	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param IpAddr
	 * @return String
	 */
	public String getIpDetail(String ipAddr);
	
	// 20171012 Add by ShanYi for IPチェック対応 Start
	public String getIpCnt(UN1M058VO un1m058vo);
	// 20171012 Add by ShanYi for IPチェック対応 End
}
