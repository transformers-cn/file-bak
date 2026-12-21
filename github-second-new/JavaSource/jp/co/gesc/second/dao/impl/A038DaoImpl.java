package jp.co.gesc.second.dao.impl;

import java.util.List;

import jp.co.gesc.second.dao.A038Dao;
import jp.co.gesc.second.valueobject.A038VO;
import jp.co.gesc.second.valueobject.A038VO01;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

/**
*
* File Name: A038DaoImpl.java (FX注文書発行Dao実装)
*　　　　 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/9/18		 shanyi		         新規作成
**/
public class A038DaoImpl  extends SqlMapClientDaoSupport implements A038Dao {

	@Override
	public A038VO getFxInfo(String aplNo) {
		return (A038VO) getSqlMapClientTemplate().queryForObject("getFxInfo", aplNo);
	}


	@Override
	public List getFxBukkenList(A038VO01 a038VO01) {
		return getSqlMapClientTemplate().queryForList("getFxBukkenList", a038VO01);
	}


	@Override
	public int updateFxOrderFileStatus(A038VO a038vo) {
		return getSqlMapClientTemplate().update("updateFxOrderFileStatus", a038vo);
	}

}