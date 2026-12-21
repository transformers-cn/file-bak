package jp.co.gesc.second.dao;

import java.util.List;

import jp.co.gesc.second.valueobject.A036VO;

/**
*
* File Name: A036Dao.java (SC一覧画面)
*　　　　 
* Created: 2016/09/26
* Original Author: YinDedong
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/09/26		YinDedong	FX注文書対応新規作成
**/

public interface A036Dao {

	/**
	 *  状態の処理
	 */
	public List<A036VO> getFxStoreOrder(A036VO sedA036VO);

	public int updateOrderctrl(A036VO sedA036VO);

}
