package jp.co.gesc.second.service;

import java.util.List;

import jp.co.gesc.second.valueobject.A004VO;

/**
*
* File Name: A004Service.java (初期情報入力)
*　　　　 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
*
* Classification: GE Confidential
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
*	1.0		2008/7/15		WangJiaQiang		新規作成
*	2.0		2011/08/02		HUDONG		SBK[0008200016]SECOND 　パスワードセキュリティー指摘事項対応
*	3.0		2014/11/12		SunJiaYang	アカウント管理の簡素化
**/
public interface A004Service {
	
	/**
	 * ユーザ情報の更新
	 */ 
	public void updateA004VO(A004VO sedA004VO);
	
	/**
	 * 同意期日の更新
	 * @param sedA004VO
	 */
	public void updateAgreeDate(A004VO sedA004VO);
	
	// ADD BY HUDONG FOR SBK[0008200016] START
	//パスワード履歴を取得
	public A004VO getPWDHistories(A004VO sedA004VO);
	// ADD BY HUDONG FOR SBK[0008200016] END
	
	// Add by SunJiaYang for アカウント管理の簡素化 2014/11/12 Start
	//パスワード履歴を取得
	public List getANKEmail(A004VO sedA004VO);
	
	public int updateAnkUserPwdInitFlg(A004VO sedA004VO);
	// Add by SunJiaYang for アカウント管理の簡素化 2014/11/12 End
}
