package jp.co.gesc.second.service;

import java.util.List;

import jp.co.gesc.second.valueobject.A036VO;


/**
*
* File Name: A036Service.java (SC一覧画面)
*　　　　 
* Created: 2016/09/26
* Original Author: 
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/09/26		YinDedong	FX注文書対応新規作成
**/

public interface A036Service {
	
	/**
	 *  状態の処理
	 */
	public List<A036VO> getFxStoreOrder(A036VO sedA036VO);
	
	public int updateOrderctrl(A036VO sedA036VO);
	
	/**
	 * セットメセッジ
	 */ 
	public void setMessage(String err);
	

}
