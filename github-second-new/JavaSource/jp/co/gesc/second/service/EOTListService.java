package jp.co.gesc.second.service;

import java.util.List;

/**
 * 
 * File Name: EOTListService.java (満了予定契約件数)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/12		liq   　     新規作成
**/
public interface EOTListService {

	/**
	 * 満了予定契約集計情報を取得する
	 *
	 * @param storeId ストアコード
	 * @return List 満了予定契約集計情報
	 */
	public  List getEOTList(String storeId);
}
