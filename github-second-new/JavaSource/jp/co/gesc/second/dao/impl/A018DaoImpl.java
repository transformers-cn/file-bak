package jp.co.gesc.second.dao.impl;
import java.util.List;

import jp.co.gesc.second.dao.A018Dao;
import jp.co.gesc.second.valueobject.A018VO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

/**
* Classification: GE Confidential
* File Name: A018Action.java (SECOND PLUSユーザ アカウント削除Dao実装)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2017/02/13		  ShanYi		新規作成
**/
public class A018DaoImpl  extends SqlMapClientDaoSupport implements A018Dao {

	@Override
	public List getAccountByEmailOrNameList(A018VO a018vo) {
		List list = getSqlMapClientTemplate().queryForList("getAccountByEmailOrNameList", a018vo);
		return list;
	}
}