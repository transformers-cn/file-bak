package jp.co.gesc.second.dao.impl;

import java.util.List;

import jp.co.gesc.second.dao.C003Dao;
import jp.co.gesc.second.valueobject.A002VO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

/**
*
* File Name: StoreDaoImpl.java (ストア選択)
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

public class C003DaoImpl extends SqlMapClientDaoSupport implements C003Dao {

	/**
	 * ストアの情報を取得する
	 */
	public List getSerachList(A002VO sedA002VO) {
		
		List list = getSqlMapClientTemplate().queryForList("getSerachListStore", sedA002VO);
		
		return list;
		
	}
	
	/**
	 * ストアの情報を取得する
	 */
	public A002VO getSerachStoreVO(A002VO sedA002VO) {
		
		sedA002VO = (A002VO)getSqlMapClientTemplate().queryForObject("getSerachStoreVO", sedA002VO);
		
		return sedA002VO;
	}
	

	// 20180326 add by ShanYi for SECOND階層管理の件 Start
	/**
	 * 管轄中ストア数を取得する。
	 */
	@Override
	public String getCountKankatuStore(A002VO sedA002VO) {
		
		String count = (String)getSqlMapClientTemplate().queryForObject("getCountKankatuStore", sedA002VO);
		return count;
	}

	/**
	 * 管轄中ストアのリストを取得する
	 */
	@Override
	public List getSerachListFromUn1m062(A002VO sedA002VO) {
		List list = getSqlMapClientTemplate().queryForList("getSerachListFromUn1m062", sedA002VO);
		return list;
	}
	// 20180326 add by ShanYi for SECOND階層管理の件 End
}
