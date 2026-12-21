package jp.co.gesc.second.service;

import java.util.List;

import jp.co.gesc.second.valueobject.PasswordResetVO;
/**
*
* File Name: PasswordResetService.java (パスワード再設定)
*　　　　 
* Created: 2013/04/23
* Original Author: SunJiaYang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 
* Last Modify $Modtime: 
* $Workfile:
* $Revision: 
* $Author: 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*　1.0      2013/04/23  	 	SunJiaYang    　	新規作成
*-----------------------------------------------------------
**/
public interface PasswordResetService {
	// ストアユーザ照会
	public List getPasswordResetList(PasswordResetVO passwordresetvo);
	// パスワードを更新
	public int updatePassword(PasswordResetVO passwordresetvo);
	// ストア照会
	public PasswordResetVO getSearchStore(PasswordResetVO passwordresetvo);
}