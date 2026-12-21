package jp.co.gesc.second.dao.impl;

import java.util.List;

import jp.co.gesc.second.dao.SendPasswordResetDao;
import jp.co.gesc.second.valueobject.SendPasswordResetVO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

/**
*
* File Name: SendPasswordResetDaoImpl.java (パスワード再設定依頼)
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

public class SendPasswordResetDaoImpl extends SqlMapClientDaoSupport implements SendPasswordResetDao {

	// ストアユーザ照会
	public SendPasswordResetVO getSendPasswordResetVO(SendPasswordResetVO sendpasswordresetvo) {
		sendpasswordresetvo = (SendPasswordResetVO)getSqlMapClientTemplate().queryForObject("getSendPasswordResetVO", sendpasswordresetvo);
		return sendpasswordresetvo;
	}
	
	//パスワード再設定依頼メール送信日時を更新
	public int updateSendEmailTime(SendPasswordResetVO sendpasswordresetvo) {
		int upCount = getSqlMapClientTemplate().update("updateSendEmailTime", sendpasswordresetvo);
		return upCount;	
	}
}
