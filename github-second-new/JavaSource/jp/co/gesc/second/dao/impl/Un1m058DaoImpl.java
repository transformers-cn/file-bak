package jp.co.gesc.second.dao.impl;

import jp.co.gesc.second.dao.Un1m058Dao;
import jp.co.gesc.second.valueobject.UN1M058VO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;
/**
*
* File Name: Un1m058DaoImpl.java (IPチェック情報Dao実装)
*　　　　 
* Created: 2016/08/29
* Original Author: YinDedong
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/08/29		YinDedong		FX注文書対応新規作成
**/
public class Un1m058DaoImpl extends SqlMapClientDaoSupport implements
		Un1m058Dao {

	public String getIpDetail(String ipAddr) {
		
		String count = (String) getSqlMapClientTemplate()
				.queryForObject("getUn1m058", ipAddr);
		return count;
	}
	
	// 20171012 Add by ShanYi for IPチェック対応 Start
	public String getIpCnt(UN1M058VO un1m058vo) {
		return (String) getSqlMapClientTemplate().queryForObject("getIpCnt", un1m058vo);
	}
	// 20171012 Add by ShanYi for IPチェック対応 End

}
