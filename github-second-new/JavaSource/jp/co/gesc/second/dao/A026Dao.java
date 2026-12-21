//Classification: GE Confidential
package jp.co.gesc.second.dao;

//　2016/08/05 add by LiuChong for AutoComplete Start
import java.util.List;

//2016/08/05 add by LiuChong for AutoComplete End
import jp.co.gesc.second.valueobject.A026VO01;

/**
*
* File Name: A026Dao.java (ＷＥＢ申込(ご担当者情報確認)Daoインタフェース)
*　　　　 
* Created: 2008/7/9
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:46:58 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/9		TengXiaoJun		新規作成
*   2.0     2016/08/05      LiuChong        AutoComplete
**/
public interface A026Dao {
	
	public A026VO01 getUserInfo(A026VO01 a026vo01);
	
	public A026VO01 getAnkyoshion(A026VO01 a026vo01);
		
	//　2016/08/05 add by LiuChong for AutoComplete Start
	public List getAutoComList(A026VO01 a026vo01);

	public List getAutoComListSales(A026VO01 a026vo01);
	//　2016/08/05 add by LiuChong for AutoComplete End
}