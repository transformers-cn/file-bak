package jp.co.gesc.second.service;
import java.util.List;
import jp.co.gesc.second.valueobject.A017VO;
/**
*Classification: GE Confidential
* File Name: A017Service.java (担当者追加サービスインタフェース)
*　　　　 
* Created: 2008/7/16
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
*	1.0		2008/7/16		Sun Yao		新規作成
**/
public interface A017Service {

	//検索条件により、一覧検索
	public List getSerachList(A017VO a017vo);
	
	/**
	 * セットメセッジ
	 */ 
	public void setMessage(String err);
}