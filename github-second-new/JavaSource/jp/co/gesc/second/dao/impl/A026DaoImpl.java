//Classification: GE Confidential
package jp.co.gesc.second.dao.impl;

import java.util.List;

import jp.co.gesc.second.dao.A026Dao;
import jp.co.gesc.second.valueobject.A026VO01;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

/**
*
* File Name: A026DaoImpl.java (ＷＥＢ申込(ご担当者情報確認)Dao実装)
*　　　　 
* Created: 2008/7/9
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:47:12 $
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
public class A026DaoImpl  extends SqlMapClientDaoSupport implements A026Dao {

	
	public A026VO01 getUserInfo(A026VO01 a026vo01) {
		return (A026VO01)getSqlMapClientTemplate().queryForObject("getUserInfoA026", a026vo01);		
	}
	
	public A026VO01 getAnkyoshion(A026VO01 a026vo01){
		return(A026VO01)getSqlMapClientTemplate().queryForObject("getAnkyoshionA026", a026vo01);
	}

	//　2016/08/05 add by LiuChong for AutoComplete Start
	public List getAutoComList(A026VO01 a026vo01) {
		List list = getSqlMapClientTemplate().queryForList("getAutoComListA026", a026vo01);
		return list;
	}

	public List getAutoComListSales(A026VO01 a026vo01) {
		List list = getSqlMapClientTemplate().queryForList("getAutoComListSalesA026", a026vo01);
		return list;
	}
	//　2016/08/05 add by LiuChong for AutoComplete End
}