package jp.co.gesc.base.dao;

import jp.co.gesc.base.valueobject.LogCommandVO;

/**
*
* File Name: LogCommandDao.java (log)
*　　　　 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:51:54 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15		WangJiaQiang		新規作成
**/

public interface LogCommandDao {

	/**
	 * 宣言を行う
	 */ 
	public void insertLog(LogCommandVO logVO);
	
	/**
	 * 宣言を行う
	 */ 
	public void updateLog(LogCommandVO logVO);
	
	public void updateLogByLogId(LogCommandVO logVO);
	
	public void updateLoginEndTimeByLogId(LogCommandVO logVO);
	
	public Object getLogId(LogCommandVO logVO);
	
}
