package jp.co.gesc.second.dao;

import java.util.List;

import jp.co.gesc.second.valueobject.ITOTestVO;

/**
*
* File Name: ITOTestDao.java
*　　　　 
* Created: 2013/4/12
* Original Author: SunJiaYang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2013/4/12 07:46:57 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/4/11		SunJiaYang		新規作成
**/

public interface ITOTestDao {

	public List getIRAINO(ITOTestVO itotestvo);
}
