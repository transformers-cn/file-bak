package jp.co.gesc.second.dao.impl;

import java.util.List;

import jp.co.gesc.second.dao.C001Dao;
import jp.co.gesc.second.valueobject.C001VO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

/**
*
* File Name: StoreDaoImpl.java (SSO検索)
*　　　　 
* Created: 2010/06/01
* Original Author: JiangYun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2010/06/01 07:47:12 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2010/06/01		JiangYun		新規作成
**/

public class C001DaoImpl extends SqlMapClientDaoSupport implements C001Dao {

	
	/**
	 * SSOID、ユーザーIDの情報を取得する
	 */
	public C001VO getSerachSsoidVO(C001VO sedC001VO) {
		
		sedC001VO = (C001VO)getSqlMapClientTemplate().queryForObject("getSerachSsoidVO", sedC001VO);
		
		return sedC001VO;
	}
	

}
