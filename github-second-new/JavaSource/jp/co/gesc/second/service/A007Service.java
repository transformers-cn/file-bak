package jp.co.gesc.second.service;

import java.util.List;

import jp.co.gesc.second.valueobject.A007VO;


/**
*
* File Name: A007Service.java (申込内容一覧照会)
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
*	2.0		2010/06/22		HUDONG				ITO対応（WEBサービス－実装UNT003）
**/

public interface A007Service {
	
	/**
	 *  状態の処理
	 */
	public String getKnjStatusName(A007VO sedA007VO);
	
	/**
	 * セットメセッジ
	 */ 
	public void setMessage(String err);
	
	/**
	 * セットメセッジ
	 */ 	
	public void setMessage(String messageID, String replaceValue[]);

}
