package jp.co.gesc.second.service;

import java.util.List;

/**
 * 
 * File Name: ApproveDataService.java (申込件数・承認率)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/21		liq   　     新規作成
**/
public interface ApproveDataService {

	/**
	 * 申込件数・承認率を取得する
	 *
	 * @param storeId　ストアコード
	 * @return List　申込件数・承認率
	 */
	public List getApproveData(String storeId);
}
