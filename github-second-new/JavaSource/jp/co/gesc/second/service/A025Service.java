package jp.co.gesc.second.service;

import jp.co.gesc.second.valueobject.A025VO;


/**
*
* File Name: A025Service.java (お問い合わせ窓口)
*　　　　 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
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
*	1.0		2008/7/15		WangJiaQiang		新規作成
**/
public interface A025Service {
	
	/**
	 * 問い合せ窓口テーブルに挿入処理
	 */
	public void insertA025(A025VO sedA025VO);

	/**
	 * セットメセッジ
	 */ 
	public void setMessage(String err);
	
	
}