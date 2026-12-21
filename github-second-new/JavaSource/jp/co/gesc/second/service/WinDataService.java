package jp.co.gesc.second.service;

import java.util.List;

/**
* 
* File Name: WinDataService.java (成約件数、金額)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/22		liq   　     新規作成
**/
public interface WinDataService {

	/**
	 * 成約件数、金額を取得する
	 *
	 * @param storeId　ストアコード
	 * @return List 成約件数、金額
	 */
	public List getWinData(String storeId);

}
