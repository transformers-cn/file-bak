package jp.co.gesc.second.dao;
import java.util.List;
import jp.co.gesc.second.valueobject.A017VO;
/**
* Classification: GE Confidential
* File Name: A017Dao.java (担当者追加Daoインタフェース)
*　　　　 
* Created: 2008/7/16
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
*	1.0		2008/7/16		Sun Yao		新規作成
**/
public interface A017Dao {

	 //担当者の空きユーザIDを一覧	
	public List getSerachList(A017VO a017vo);
	
}