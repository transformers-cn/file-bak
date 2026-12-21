package jp.co.gesc.second.dao.impl;

import jp.co.gesc.second.dao.A025Dao;
import jp.co.gesc.second.valueobject.A025VO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

/**
*
* File Name: A025DaoImpl.java (お問い合わせ窓口)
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

public class A025DaoImpl extends SqlMapClientDaoSupport implements A025Dao {
	
	/**
	 * 問い合せ窓口テーブルに挿入処理
	 */
	public void insertA025(A025VO sedA025VO) {
		
		getSqlMapClientTemplate().insert("insertA025VO", sedA025VO);
		
	}
	
}