package jp.co.gesc.second.dao;
import java.util.List;
import jp.co.gesc.second.valueobject.A023VO;

/**
* Classification: GE Confidential
* File Name: A023Dao.java (パスワード変更Daoインタフェース)
*　　　　 
* Created: 2008/7/18
* Original Author: Sun Yao(DHC)
*
*----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:46:57 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/18		Sun Yao		新規作成
*	2.0		2015/05/22		Jiangmq		Second+ ユーザーIDより、パスワード取得
**/
public interface A023Dao {
	
	//担当者照会
	public List getSerachList(A023VO a023vo);
	
	//パスワード変更
	public int update(A023VO a023vo);
	
	public List getSerachListA(A023VO a023vo);
	
	// Add 2015/05/22 by Jiangmq for Second+ ユーザーIDより、パスワード取得 Start
	public String getInitPwdKeyByUserId(String userId);
	
	public int updateInitPwdKeyByUserId(A023VO a023vo);
	// Add 2015/05/22 by Jiangmq for Second+ ユーザーIDより、パスワード取得 End
}