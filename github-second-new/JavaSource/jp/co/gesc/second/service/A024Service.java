package jp.co.gesc.second.service;
import java.util.List;

import jp.co.gesc.second.valueobject.A014VO;
import jp.co.gesc.second.valueobject.A024VO;

/**
*Classification: GE Confidential
* File Name: A024Service.java (メールアドレス変更サービスインタフェース)
*　　　　 
* Created: 2008/7/18
* Original Author: Sun Yao(DHC)
*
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
*	1.0		2008/7/18		Sun Yao		新規作成
**/
public interface A024Service {

	//担当者情報照会 
	public List getSerachList(A024VO a024vo);
	
	//メールアドレス変更
	public int update(A024VO a024vo);
	
	/**
	 * セットメセッジ
	 */ 
	public void setMessage(String err);
	
	/**
	 * セットメセッジ
	 */ 	
	public void setMessage(String messageID, String replaceValue[]);
}