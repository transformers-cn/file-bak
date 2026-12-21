//Classification: GE Confidential
package jp.co.gesc.second.dao;

import java.util.List;
import jp.co.gesc.second.valueobject.A028VO01;

/**
*
* File Name: A028Dao.java (ＷＥＢ申込(物件情報・条件入力)Daoインタフェース)
*　　　　 
* Created: 2008/7/18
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
*	1.0		2008/7/18		TengXiaoJun		新規作成
**/
public interface A028Dao {
	
	/**
	 * コードマスタテーブルよりコード１で検索する.
	 * @param  a028vo01 <code>A028VO01</code>
	 * @return 検索結果リスト <code>List</code>
	 */
	public List selectListByCode1A028(A028VO01 a028vo01);
	
	/**
	 * コードマスタテーブルよりコード2で検索する.
	 * @param  a028vo01 <code>A028VO01</code>
	 * @return 検索結果リスト <code>List</code>
	 */
	public List selectListByCode2A028(A028VO01 a028vo01);
	
	public List selectListNumDurableYears(A028VO01 a028vo01);

	public List getBukkenRireki(A028VO01 a028vo01);

	public int insertListNumDurableYears(A028VO01 a028vo01);

	public int updateListNumDurableYears(A028VO01 a028vo01);

	public A028VO01 getAnkFaxRenkbn(A028VO01 a028vo01);
	
		
}