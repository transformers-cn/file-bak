package jp.co.gesc.second.dao.impl;

import java.util.List;

import jp.co.gesc.second.dao.C002Dao;
import jp.co.gesc.second.valueobject.C002VO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;
/**
*
* File Name: C002DaoImpl.java (社員ログイン)
*　　　　 
* Created: 2008/07/17
* Original Author: Will(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 
* Last Modify $Modtime: 
* $Workfile:
* $Revision: 
* $Author: 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*　    1.0        2008/07/17   Will    　新規作成
*-----------------------------------------------------------
**/
public class C002DaoImpl  extends SqlMapClientDaoSupport implements C002Dao {

	/**
	 * <p>ストアマスタの情報を取得する</p>
	 * 
	 * @param C002VO c002vo
	 * INパラメーター:
	 * ANKSTRCD				ストアコード
	 * OUT:
	 * KNJSTRNAM			ストア名(カナ)
	 * KNJSTRNAMN			ストア名(漢字)
	 * ANKHIKIUKE			引受書有無
	 * ANKTKSYMD			取消日
	 * ANKHOKOKBN			法人呼称区分
	 * ANKHOKOZGKBN			法人呼称前後区分
	 */
	public List getC002VOList(C002VO c002vo) {
		List list = getSqlMapClientTemplate().queryForList("getQueryListC002", c002vo);
		return list;
	}
	/**
	 * <p>ストアマスタの情報を検索する</p>
	 * 
	 * @param C002VO c002vo
	 * INパラメーター:
	 * ANKHONTENCD			本店コード
	 * KNJKENSTRNAM			ストア名（カナ）
	 * ANKKENTELNO			電話番号
	 * OUT:
	 * ANKSTRCD				ストアコード
	 * KNJSTRNAMN			ストア名(漢字)
	 */
	public List getSearchList(C002VO c002vo) {
		int intMaxItems = Integer.valueOf(c002vo.getMaxItems());
		List list = getSqlMapClientTemplate().queryForList("getSearchListC002", c002vo,0,intMaxItems);
		return list;
	}

}