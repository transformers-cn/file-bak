package jp.co.gesc.second.dao.impl;
import java.util.List;
import jp.co.gesc.second.dao.A023Dao;
import jp.co.gesc.second.valueobject.A023VO;
import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;
/**
*Classification: GE Confidential
* File Name: A023DaoImpl.java (パスワード変更Dao実装)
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
*	2.0		2015/05/22		Jiangmq		Second+ ユーザーIDより、パスワード取得
**/
public class A023DaoImpl  extends SqlMapClientDaoSupport implements A023Dao {

	//担当者照会
	public List getSerachList(A023VO a023vo) {
		List list = getSqlMapClientTemplate().queryForList("getSerachListA023", a023vo);
		return list;	
	}
	
	//パスワード変更
	public int update(A023VO a023vo) {
		int upCount = getSqlMapClientTemplate().update("updateA023", a023vo);
		return upCount;	
	}
	
	public List getSerachListA(A023VO a023vo) {
		List list = getSqlMapClientTemplate().queryForList("getSerachListA023A", a023vo);
		return list;	
	}
	
	// Add 2015/05/22 by Jiangmq for Second+ ユーザーIDより、パスワード取得 Start
	public String getInitPwdKeyByUserId(String userId) {
		return (String) getSqlMapClientTemplate().queryForObject("getInitPwdKeyByUserId", userId);
	}
	
	public int updateInitPwdKeyByUserId(A023VO a023vo) {
		int upCount = getSqlMapClientTemplate().update("updateInitPwdKeyByUserId", a023vo);
		return upCount;	
	}
	// Add 2015/05/22 by Jiangmq for Second+ ユーザーIDより、パスワード取得 End
}