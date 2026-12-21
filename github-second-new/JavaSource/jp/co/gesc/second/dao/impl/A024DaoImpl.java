package jp.co.gesc.second.dao.impl;
import java.util.List;
import jp.co.gesc.second.dao.A024Dao;
import jp.co.gesc.second.valueobject.A014VO;
import jp.co.gesc.second.valueobject.A024VO;
import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;
/**
*Classification: GE Confidential
* File Name: A024DaoImpl.java (メールアドレス変更Dao実装)
*　　　　 
* Created: 2008/7/18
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
*	1.0		2008/7/18		Sun Yao		新規作成
**/
public class A024DaoImpl  extends SqlMapClientDaoSupport implements A024Dao {

	//担当者情報照会 
	public List getSerachList(A024VO a024vo) {
		List list = getSqlMapClientTemplate().queryForList("getSerachListA024", a024vo);
		return list;
	}
	
	//メールアドレス変更
	public int update(A024VO a024vo) {
		int upCount = getSqlMapClientTemplate().update("updateA024", a024vo);
		return upCount;	
	}
}