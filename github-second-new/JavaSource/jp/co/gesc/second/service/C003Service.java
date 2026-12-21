package jp.co.gesc.second.service;

import java.util.List;

import jp.co.gesc.second.valueobject.A002VO;

/**
*
* File Name: C003Service.java (ストア選択)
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
public interface C003Service {
	
	/**
	 * ストアの情報を取得する
	 */
	public List getSerachList(A002VO sedA002VO);
	
	/**
	 * ストアの情報を取得する
	 */
	public A002VO getSerachStoreVO(A002VO sedA002VO);
	
	
	// 20180326 add by ShanYi for SECOND階層管理の件 Start
	/**
	 * 管轄中ストア数を取得する。
	 */
	public String getCountKankatuStore(A002VO sedA002VO);
	
	
	/**
	 * 管轄中ストアのリストを取得する
	 */
	public List getSerachListFromUn1m062(A002VO sedA002VO);
	// 20180326 add by ShanYi for SECOND階層管理の件 End
}
