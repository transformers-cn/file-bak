package jp.co.gesc.second.dao;

import java.util.List;

import jp.co.gesc.second.valueobject.SendPasswordResetVO;

/**
*
* File Name: SendPasswordResetDao.java (パスワード再設定依頼作成)
*　　　　 
* Created: 2013/4/23
* Original Author: SunJiaYang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:46:57 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/4/23		SunJiaYang		新規作成
**/

public interface SendPasswordResetDao {
	
	// ストアユーザ照会
	public SendPasswordResetVO getSendPasswordResetVO(SendPasswordResetVO sendpasswordresetvo);
	
	//　パスワード再設定依頼メール送信日時を更新
	public int updateSendEmailTime(SendPasswordResetVO sendpasswordresetvo);
}
