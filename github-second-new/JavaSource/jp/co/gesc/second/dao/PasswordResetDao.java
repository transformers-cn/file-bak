package jp.co.gesc.second.dao;

import java.util.List;

import jp.co.gesc.second.valueobject.PasswordResetVO;


/**
*
* File Name: PasswordResetDao.java (パスワード再設定)
*　　　　 
* Created: 2013/4/23
* Original Author: SunJiaYang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2013/04/23 07:46:57 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/4/23		SunJiaYang		新規作成
**/

public interface PasswordResetDao {
	// ストアユーザ照会 
	public List getPasswordResetList(PasswordResetVO passwordresetvo);
	// パスワードを更新
	public int updatePassword(PasswordResetVO passwordresetvo);
	// ストア照会 
	public PasswordResetVO getSearchStore(PasswordResetVO passwordresetvo);
}
