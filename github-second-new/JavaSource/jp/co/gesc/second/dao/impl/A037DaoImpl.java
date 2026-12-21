package jp.co.gesc.second.dao.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.gesc.second.dao.A037Dao;
import jp.co.gesc.second.valueobject.A037VO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;


/**
*
* File Name: A037DaoImpl.java 
*　　　　 
* Created: 2016/09/06
* Original Author: YinDedong
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/09/06		YinDedong		FX注文書対応_IPチェツク新規作成
**/

public class A037DaoImpl extends SqlMapClientDaoSupport implements
		A037Dao {

	public void insertUn1m059(List<A037VO> list) {

		getSqlMapClientTemplate().insert("insertUn1m059", list);

	}

	public String getUn1m058(String ipStr) {
		Map<String, String> param = new HashMap<String,String>();
		param.put("kbn", "99");
		param.put("ipAddr", ipStr);
		
		String count = (String) getSqlMapClientTemplate().queryForObject(
				"getCountUn1m058", param);
		return count;
	}

	public String getIpCheckLogId() {
		return (String) getSqlMapClientTemplate().queryForObject(
				"getIpCheckLogId", new A037VO());
	}

}
