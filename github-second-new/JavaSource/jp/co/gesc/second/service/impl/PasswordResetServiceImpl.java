package jp.co.gesc.second.service.impl;

import java.util.List;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.PasswordResetDao;
import jp.co.gesc.second.service.PasswordResetService;
import jp.co.gesc.second.valueobject.PasswordResetVO;

/**
*
* File Name: PasswordResetServiceImpl.java (パスワード再設定)
*　　　　 
* Created: 2013/4/23
* Original Author: SunJiaYang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2013/04/23 07:46:18 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/4/23		SunJiaYang		新規作成
**/

public class PasswordResetServiceImpl  extends BaseBusinessServiceImpl implements PasswordResetService{
	
	private PasswordResetDao passwordResetDao;
	// ストアユーザ照会	
	public List getPasswordResetList(PasswordResetVO passwordresetvo){
		return passwordResetDao.getPasswordResetList(passwordresetvo);
	}
	// パスワードを更新
	public int updatePassword(PasswordResetVO passwordresetvo){
		return passwordResetDao.updatePassword(passwordresetvo);
	}
	// ストア照会
	public PasswordResetVO getSearchStore(PasswordResetVO passwordresetvo){
		return passwordResetDao.getSearchStore(passwordresetvo);
	}
	
	public PasswordResetDao getPasswordResetDao() {
		return passwordResetDao;
	}

	public void setPasswordResetDao(PasswordResetDao passwordResetDao) {
		this.passwordResetDao = passwordResetDao;
	}
}
