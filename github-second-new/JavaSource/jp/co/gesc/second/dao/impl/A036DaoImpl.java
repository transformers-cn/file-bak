package jp.co.gesc.second.dao.impl;

import java.util.List;

import jp.co.gesc.second.dao.A036Dao;
import jp.co.gesc.second.valueobject.A036VO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

/**
*
* File Name: A036DaoImpl.java (SC一覧画面)
*　　　　 
* Created: 2016/09/26
* Original Author: YinDedong
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/09/26		YinDedong	FX注文書対応新規作成
**/

public class A036DaoImpl extends SqlMapClientDaoSupport implements A036Dao {
	

	public List<A036VO> getFxStoreOrder(A036VO sedA036VO) {
		List<A036VO> rst = (List<A036VO>) getSqlMapClientTemplate()
				.queryForList("getDateFromVFxstoreorder", sedA036VO);
		return rst;
	}

	public int updateOrderctrl(A036VO sedA036VO) {
		return getSqlMapClientTemplate().update("updateOrderctrl", sedA036VO);
	}

}


