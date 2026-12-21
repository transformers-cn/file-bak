package jp.co.gesc.second.dao.impl;

import java.util.List;

import jp.co.gesc.second.dao.A007Dao;
import jp.co.gesc.second.valueobject.A002VO;
import jp.co.gesc.second.valueobject.A007VO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

/**
*
* File Name: A007DaoImpl.java (申込内容一覧照会)
*　　　　 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:47:12 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15		WangJiaQiang		新規作成
**/

public class A007DaoImpl extends SqlMapClientDaoSupport implements A007Dao {
	
	/**
	 *  状態の処理
	 */
	public String getKnjStatusName(A007VO sedA007VO) {
		
		String knjStatusName = (String)getSqlMapClientTemplate().queryForObject("getKnjStatusName", sedA007VO);
		
		return knjStatusName;
		
	}

}
