package jp.co.gesc.second.service;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.second.valueobject.SendPasswordResetVO;
import jp.co.gesc.second.web.form.SendPasswordResetForm;
/**
*
* File Name: SendPasswordResetService.java (パスワード再設定依頼作成)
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
public interface SendPasswordResetService {
	
	//　ストアユーザ照会
	public SendPasswordResetVO getSerachList(SendPasswordResetVO sendpasswordresetvo);
	
	//  エーラをチェック
	public boolean checkError(SendPasswordResetVO sendpasswordresetvo,SendPasswordResetForm sendpasswordresetform);
	
	//　パスワード再設定依頼メール送信日時を更新
	public int updateSendEmailTime(SendPasswordResetVO sendpasswordresetvo);
	
	// メール送信失敗
	public void FailedToSend();
	
	//ユーザーIDは存在しません
	public void FailedId();
	
	// メールは存在しません
	public void FailedMail();
}