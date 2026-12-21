package jp.co.gesc.second.dao.impl;

import java.util.List;

import jp.co.gesc.second.dao.ITOTestDao;
import jp.co.gesc.second.valueobject.ITOTestVO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

/**
*
* File Name: ITOTestDaoImpl.java (ログイン)
*　　　　 
* Created: 2013/4/12
* Original Author: SunJiaYang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2013/4/12 07:47:12 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/4/11		SunJiaYang		新規作成
**/

public class ITOTestDaoImpl extends SqlMapClientDaoSupport implements ITOTestDao {


	/**
	 * ユーザ情報
	 */
	public List getIRAINO(ITOTestVO itotestvo) {		
			
		List itotestvoList = getSqlMapClientTemplate().queryForList("getIRAINO", itotestvo);
	
		return itotestvoList;
		
	}
}
	

