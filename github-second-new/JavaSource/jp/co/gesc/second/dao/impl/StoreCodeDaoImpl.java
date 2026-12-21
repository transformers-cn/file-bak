package jp.co.gesc.second.dao.impl;

import jp.co.gesc.second.dao.StoreCodeDao;
import jp.co.gesc.second.valueobject.A002VO;
import jp.co.gesc.second.valueobject.StoreCodeVO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

import com.ibatis.sqlmap.engine.impl.ExtendedSqlMapClient;
import com.ibatis.sqlmap.engine.impl.SqlMapExecutorDelegate;
import com.ibatis.sqlmap.engine.mapping.sql.Sql;
import com.ibatis.sqlmap.engine.mapping.statement.MappedStatement;

/**
*
* File Name: A004DaoImpl.java (初期情報入力)
*　　　　 
* Created: 2008/7/15
* Original Author: WangYuanShen(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2012/11/16 07:47:12 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/11/16		WangYuanShen		新規作成
**/
public class StoreCodeDaoImpl extends SqlMapClientDaoSupport implements StoreCodeDao {
	
	/**
	 * ストアコード件数
	 */
	public StoreCodeVO selectStoreCodeVO(StoreCodeVO storeCodeVO) {
		storeCodeVO = (StoreCodeVO)getSqlMapClientTemplate().queryForObject("getSerachStoreCount", storeCodeVO);
		
		return storeCodeVO;
	}
}
