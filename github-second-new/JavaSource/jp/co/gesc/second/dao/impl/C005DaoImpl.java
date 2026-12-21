package jp.co.gesc.second.dao.impl;

import java.util.List;

import jp.co.gesc.second.dao.C005Dao;
import jp.co.gesc.second.valueobject.C005VO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;
/**
*
* File Name: C005Dao.java (アカウント情報確認画面用)
* 
* -----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2018/05/25		  ShanYi		新規作成（社内SECONDへSAMの項目表示の件）
*
************************************************************/
public class C005DaoImpl  extends SqlMapClientDaoSupport implements C005Dao {

	@Override
	public List getSerachAccountInfoList(C005VO c005vo) {
		List list = getSqlMapClientTemplate().queryForList("getSerachAccountInfoList", c005vo);
		return list;
	}

}