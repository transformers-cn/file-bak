package jp.co.gesc.second.dao.impl;
import java.util.List;
import jp.co.gesc.second.dao.A014Dao;
import jp.co.gesc.second.valueobject.A014VO;
import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;
/**
*Classification: GE Confidential
* File Name: A014DaoImpl.java (担当者照会Dao実装)
*　　　　 
* Created: 2008/7/8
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
*	1.0		2008/7/8		Sun Yao		新規作成
**/
public class A014DaoImpl  extends SqlMapClientDaoSupport implements A014Dao {

	//担当者情報照会 
	public List getSerachList(A014VO a014vo) {
		List list = getSqlMapClientTemplate().queryForList("getSerachListA014", a014vo);
		return list;
	}
	
	public List getSerachListA(A014VO a014vo) {
		List list = getSqlMapClientTemplate().queryForList("getSerachListA014A", a014vo);
		return list;
	}
}