//Classification: GE Confidential
package jp.co.gesc.second.dao.impl;

import java.util.List;
import jp.co.gesc.second.dao.A028Dao;
import jp.co.gesc.second.valueobject.A026VO01;
import jp.co.gesc.second.valueobject.A028VO01;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;
/**
*
* File Name: A028DaoImpl.java (ＷＥＢ申込(物件情報・条件入力)Dao実装)
*　　　　 
* Created: 2008/7/18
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
*	1.0		2008/7/18		TengXiaoJun		新規作成
**/
public class A028DaoImpl  extends SqlMapClientDaoSupport implements A028Dao {

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());	
	
	/**
	 * コードマスタテーブルよりコード１で検索する.
	 * @param  a028vo01 <code>A028VO01</code>
	 * @return 検索結果リスト <code>List</code>
	 */
	public List selectListByCode1A028(A028VO01 a028vo01){
		return getSqlMapClientTemplate().queryForList("selectListByCodeA028", a028vo01);		
	}
	
	/**
	 * コードマスタテーブルよりコード2で検索する.
	 * @param  a028vo01 <code>A028VO01</code>
	 * @return 検索結果リスト <code>List</code>
	 */
	public List selectListByCode2A028(A028VO01 a028vo01) {
		return getSqlMapClientTemplate().queryForList("selectListByCode2A028",a028vo01);		
	}
	public List selectListNumDurableYears(A028VO01 a028vo01) {
		return getSqlMapClientTemplate().queryForList("selectListNumDurableYears",a028vo01);
		
	}

	public List getBukkenRireki(A028VO01 a028vo01) {
		return getSqlMapClientTemplate().queryForList("selectBukkenRirekiList", a028vo01);
	}

	public int insertListNumDurableYears(A028VO01 a028vo01) {
		return getSqlMapClientTemplate().update("insertListNumDurableYears", a028vo01);
		
	}

	public int updateListNumDurableYears(A028VO01 a028vo01) {
		return getSqlMapClientTemplate().update("updateListNumDurableYears", a028vo01);
		
	}

	public A028VO01 getAnkFaxRenkbn(A028VO01 a028vo01) {
		return (A028VO01)getSqlMapClientTemplate().queryForObject("getAnkFaxRenkbn", a028vo01);
	}
}