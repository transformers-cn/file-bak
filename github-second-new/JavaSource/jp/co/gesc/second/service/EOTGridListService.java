package jp.co.gesc.second.service;

import java.util.List;

import jp.co.gesc.second.valueobject.EOTGridBukkennListVO;
import jp.co.gesc.second.valueobject.EOTGridKeiyakuListVO;

/**
*
* File Name: EOTGridListService.java
*　　　　 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/11/11		JiangHaoRan		新規作成
*	2.0		2015/06/02		Jiangmq			GUP
**/
public interface EOTGridListService {

	/**
	 * 満了予定契約を取得する
	 *
	 * @param storeId　ストアコード
	 * @return List 満了予定契約
	 */
	// mod 2015/06/02 Jiangmq for GUP
	public List getEotGridList(String storeId, String searchFlg);
	
}
