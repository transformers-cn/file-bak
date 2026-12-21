package jp.co.gesc.second.service;

import java.util.List;

import jp.co.gesc.second.valueobject.C001VO;

/**
*
* File Name: C001Service.java (SSO検索)
*　　　　 
* Created: 2010/06/01
* Original Author: JiangYun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2010/06/01 07:45:59 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2010/06/01		JiangYun		新規作成
**/
public interface C001Service {
	
	
	/**
	 * SSOID、ユーザーIDの情報を取得する
	 */
	public C001VO getSerachSsoidVO(C001VO sedC001VO);
	
	

}
