package jp.co.gesc.second.service.impl;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.StringCheck;
import jp.co.gesc.second.dao.SendPasswordResetDao;
import jp.co.gesc.second.service.SendPasswordResetService;
import jp.co.gesc.second.valueobject.SendPasswordResetVO;
import jp.co.gesc.second.web.form.SendPasswordResetForm;

/**
*
* File Name: SendPasswordResetServiceImpl.java (パスワード再設定依頼作成)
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
*	2.0		2014/6/27		Jiangmq			GEA3 No.36 security対応でタスク  Midium:パスワード変更画面でメッセージを合併します
**/

public class SendPasswordResetServiceImpl  extends BaseBusinessServiceImpl implements SendPasswordResetService{
	
	private SendPasswordResetDao sendPasswordResetDao;
	
	//　ストアユーザ照会
	public SendPasswordResetVO getSerachList(SendPasswordResetVO sendpasswordresetvo) {
		
		return sendPasswordResetDao.getSendPasswordResetVO(sendpasswordresetvo);
	}
	//　パスワード再設定依頼メール送信日時を更新	
	public int updateSendEmailTime(SendPasswordResetVO sendpasswordresetvo) {
		return sendPasswordResetDao.updateSendEmailTime(sendpasswordresetvo);
	}
	public SendPasswordResetDao getSendPasswordResetDao() {
		return sendPasswordResetDao;
	}

	public void setSendPasswordResetDao(SendPasswordResetDao sendPasswordResetDao) {
		this.sendPasswordResetDao = sendPasswordResetDao;
	}

	//  エーラをチェック
	public boolean checkError(SendPasswordResetVO sendpasswordresetvo,SendPasswordResetForm sendpasswordresetform) {
		boolean result = true;
		if(sendpasswordresetvo!=null){
			if(sendpasswordresetvo.getAnkeMail() != null && !"".equals(sendpasswordresetvo.getAnkeMail())){
				if(sendpasswordresetvo.getAnkeMail().equalsIgnoreCase(sendpasswordresetform.getReseMail())){
					result = true;
				} else {
					//該当ユーザーIDのメールアドレスと入力のメールアドレスが一致しません
					//Mod 2014/06/27 Jiangmq For GEA3 No.36 Start
					//addBusinessMessage(MessageConstant.ERR097, SystemConstant.Error_RESEMAIL);
					addBusinessMessage(MessageConstant.ERR100, SystemConstant.Error_RESEMAIL);
					//Mod 2014/06/27 Jiangmq For GEA3 No.36 End
					result = false;
				}
			} else {
				//Mod 2014/06/27 Jiangmq For GEA3 No.36 Start
				//addBusinessMessage(MessageConstant.ERR099, SystemConstant.Error_RESEMAIL);
				addBusinessMessage(MessageConstant.ERR100, SystemConstant.Error_RESEMAIL);
				//Mod 2014/06/27 Jiangmq For GEA3 No.36 End
				result = false;
			}
		} else {
			//ユーザーIDは存在しません
			//Mod 2014/06/27 Jiangmq For GEA3 No.36 Start
			//addBusinessMessage(MessageConstant.ERR096, SystemConstant.Error_RESEUSER);
			addBusinessMessage(MessageConstant.ERR100, SystemConstant.Error_RESEMAIL);
			//Mod 2014/06/27 Jiangmq For GEA3 No.36 End
			result = false;
		}
		return result;
	}

	//ユーザーIDは存在しません
	public void FailedId(){
		//ユーザーIDは存在しません
		addBusinessMessage(MessageConstant.ERR096, SystemConstant.Error_RESEUSER);
	}
	// メールは存在しません
	public void FailedMail(){
		//メールは存在しません
		addBusinessMessage(MessageConstant.ERR116, SystemConstant.Error_RESEMAIL);
	}
	
	// メール送信失敗
	public void FailedToSend(){
		//パスワード再設定のメールを送信して、エラーを発生しました
		addBusinessMessage(MessageConstant.ERR098, SystemConstant.Error_RESEMAIL);
	}
}
