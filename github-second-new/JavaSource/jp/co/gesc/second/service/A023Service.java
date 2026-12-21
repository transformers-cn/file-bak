package jp.co.gesc.second.service;
import java.util.List;
import jp.co.gesc.second.valueobject.A023VO;

/**
*Classification: GE Confidential
* File Name: A023Service.java (パスワード変更サービスインタフェース)
*　　　　 
* Created: 2008/7/18
* Original Author: Sun Yao(DHC)
*
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:45:59 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/18		Sun Yao		新規作成
*	2.0		2013/05/15		SunJiaYang	ユーザＩＤ,PASSを忘れた場合にメール通知
*	3.0		2015/05/22		Jiangmq		Second+ ユーザーIDより、パスワード取得
**/
public interface A023Service {

	//担当者照会
	public List getSerachList(A023VO a023vo);
	
	//パスワード変更
	public int update(A023VO a023vo);
	public List getSerachListA(A023VO a023vo);
	/**
	 * セットメセッジ
	 */ 
	public void setMessage(String err);
	
	/**
	 * セットメセッジ
	 */ 	
	public void setMessage(String messageID, String replaceValue[]);
	
	//ADD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 START
	/**
	 * エラーメッセージ
	 */ 
	public void setErrorMessage(String ErrorFlag);
	//ADD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 END
	
	// Add 2015/05/22 by Jiangmq for Second+ ユーザーIDより、パスワード取得 Start
	public String getInitPwdByUserId(String userId) throws Exception ;
	// Add 2015/05/22 by Jiangmq for Second+ ユーザーIDより、パスワード取得 End
}