package jp.co.gesc.second.service;
import java.util.List;
import jp.co.gesc.second.valueobject.A016VO;

/**
*Classification: GE Confidential
* File Name: A016Service.java (担当者変更詳細サービスインタフェース)
*　　　　 
* Created: 2008/7/14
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
*	1.0		2008/7/14		Sun Yao		新規作成
* 	4.0	    2015/05/07		Ritouha			    Second+
**/
public interface A016Service {

	//担当者照会
	public List getSerachList(A016VO a016vo);
	
	//担当者変更
	public int update(A016VO a016vo);
	
	//パスワード初期化
	public int initialPwd(A016VO a016vo);
	
	//担当者削除
	public int delete(A016VO a016vo);

	//担当者削除
	public int deletePhysical(A016VO a016vo);
	
	//担当者追加
	public Object insert(A016VO a016vo);
	
	public void setMessage(String err, String str[]);
	//DELETE BY JIMINGLU FOR S0130007 2013/01/29
	//public List getuserIdA016(A016VO a016vo1);

	// second+ added by ritouha 2015/05/07 Start
	//メール送信フラグ更新
	public int updateMailSendFlg(A016VO a016vo);
	//clear fail count when send mail
	public int updateClearFailCnt(A016VO a016vo);
	// second+ added by ritouha 2015/05/07 end
	
	// 20160217 mod by shanyi for second+ メール再送信したときに、パスワード設定日を当日に設定 start
	public int updateAnkPwdSetDate(A016VO a016vo);
	// 20160217 mod by shanyi for second+ メール再送信したときに、パスワード設定日を当日に設定 end
	// add by wangwm 2018.12.24 Web Smart Second対応 Start
	//WEBスマセコメール送信フラグ更新
	public int updateWEBMailSendFlg(A016VO a016vo);
	// add by wangwm 2018.12.24 Web Smart Second対応 End
	// 2018/05 案内メール統合 add start
	/**
	 * スマセコのＤＬメール送信日時を更新
	 * @param a016vo
	 * @return
	 */
	public int updateDLMailSendFlg(A016VO a016vo);
	
	/**
	 * 該当ユーザIDのパスワード失敗回数を0に設定する。
	 * @param a016vo
	 * @return
	 */
	public int updateClearFailCntByAnkUserId(A016VO a016vo);
	// 2018/05 案内メール統合 add end
}