package jp.co.gesc.second.dao;
import java.util.List;
import jp.co.gesc.second.valueobject.A014VO;
/**
* Classification: GE Confidential
* File Name: A014Dao.java (担当者照会Daoインタフェース)
*　　　　 
* Created: 2008/7/8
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
*	1.0		2008/7/8		Sun Yao		新規作成
**/
public interface A014Dao {

	//担当者情報照会 
	public List getSerachList(A014VO a014vo);
	public List getSerachListA(A014VO a014vo);
}