package jp.co.gesc.second.dao.impl;

import java.util.Date;
import java.util.List;

import jp.co.gesc.second.dao.PasswordResetDao;
import jp.co.gesc.second.valueobject.PasswordResetVO;
import jp.co.gesc.second.valueobject.SendPasswordResetVO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

/**
*
* File Name: PasswordResetDaoImpl.java (パスワード再設定)
*　　　　 
* Created: 2013/4/23
* Original Author: SunJiaYang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2013/04/23 07:47:12 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/4/23		SunJiaYang		新規作成
**/

public class PasswordResetDaoImpl extends SqlMapClientDaoSupport implements PasswordResetDao {
	
	//　ストアユーザ照会 
	public List getPasswordResetList(PasswordResetVO passwordresetvo) {
		List list = getSqlMapClientTemplate().queryForList("getSendEmailTime",passwordresetvo);
		return list;
	}
	//　パスワードを更新
	public int updatePassword(PasswordResetVO passwordresetvo) {
		int upCount = getSqlMapClientTemplate().update("updatePassword",passwordresetvo);
		return upCount;
	}
	// ストア照会
	public PasswordResetVO getSearchStore(PasswordResetVO passwordresetvo) {
		passwordresetvo = (PasswordResetVO)getSqlMapClientTemplate().queryForObject("getSearchStore",passwordresetvo);
		return passwordresetvo;
	}
}
