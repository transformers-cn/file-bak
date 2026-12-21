package jp.co.gesc.second.dao.impl;
import java.util.List;
import jp.co.gesc.second.dao.A017Dao;
import jp.co.gesc.second.valueobject.A017VO;
import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;
/**
*Classification: GE Confidential
* File Name: A017DaoImpl.java (担当者追加Dao実装)
*　　　　 
* Created: 2008/7/16
* Original Author: Sun Yao(DHC)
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
*	1.0		2008/7/16		Sun Yao		新規作成
**/
public class A017DaoImpl  extends SqlMapClientDaoSupport implements A017Dao {
	
	//検索条件により、一覧検索
	public List getSerachList(A017VO a017vo) {
		List list = getSqlMapClientTemplate().queryForList("getSerachListA017", a017vo);
		return list;
	}
}