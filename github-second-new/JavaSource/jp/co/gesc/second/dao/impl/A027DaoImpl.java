//Classification: GE Confidential
package jp.co.gesc.second.dao.impl;

import java.util.List;

import jp.co.gesc.second.dao.A027Dao;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.A027VO02;
import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

/**
*
* File Name: A027DaoImpl.java (ＷＥＢ申込(企業情報入力)Dao実装)
*　　　　 
* Created: 2010/04/08
* Original Author: HUDONG(DHC)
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
*	1.0		2010/04/08			HUDONG			新規作成
*	2.0		2012/06/22			HUDONG			TDB引用（WEBサービス－実装）
**/
public class A027DaoImpl  extends SqlMapClientDaoSupport implements A027Dao {

	
	/**
	 * <p>郵便番号によって住所を探します</p>
	 * @param a027_02vo03
	 * @return List
	 */
	public List getAddrList(A027VO02 a027vo02) {
		List list = getSqlMapClientTemplate().queryForList("getZipListA027", a027vo02);
		return list;
	}
	
	//ADD BY HUDONG 20120622 FOR TDB引用 START
	/**
	 * <p>法人呼称によって法人呼称を探します</p>
	 * @param a027vo01
	 * @return List
	 */
	public List getKnjCodeName(A027VO01 a027vo01) {
		List list = getSqlMapClientTemplate().queryForList("getKnjCodeNameA027", a027vo01);
		return list;
	}
	//ADD BY HUDONG 20120622 FOR TDB引用 END
}