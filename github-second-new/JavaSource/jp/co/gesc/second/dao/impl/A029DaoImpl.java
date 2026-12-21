//Classification: GE Confidential
package jp.co.gesc.second.dao.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.gesc.second.dao.A029Dao;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.A028VO01;
import jp.co.gesc.second.valueobject.A029VO01;
import jp.co.gesc.second.valueobject.GupContractVO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;
/**
*
* File Name: A029DaoImpl.java (ＷＥＢ申込(申込内容確認)Dao実装)
*　　　　 
* Created: 2008/7/25
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:44:35 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/25		TengXiaoJun		新規作成
*	2.0		2010/06/18		HUDONG			ITO対応（WEBサービス－実装UNT003）
*	3.0		2013/03/06		WANGSHUAI		SECONDのQUEING化
*   4.0     2013/11/16      LIQIANG         審査結果一覧（既存申込改修)
*   5.0		2015/06/25		Jiangmq			GUP
**/
public class A029DaoImpl  extends SqlMapClientDaoSupport implements A029Dao {

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	
	/**
	 * Oracle登録
	 * @param a029vO01
	 */
	public void insertRegistinfoA029(A029VO01 a029vO01) {
		logger.debug("A029DaoImpl.insertRegistinfoA029()--begin");
		
		getSqlMapClientTemplate().insert("insertRegistinfoA029" , a029vO01);
		
		logger.debug("A029DaoImpl.insertRegistinfoA029()--end");		
	}
	
	/**
	 *  コードマスタテーブルをプライマリーキー検索して１件取得する.
	 * @param a028vo01
	 * @return A028VO01
	 */
	public A028VO01 selectListByPkA029 (A028VO01 a028vo01) {
		
		logger.debug("A029DaoImpl.selectListByPkA029()");	
				
		return (A028VO01)getSqlMapClientTemplate().queryForObject("selectListByPkA029",a028vo01);
		
		
	}
	/**
	 * <p>入力支店営業所情報を取得する</p>
	 * 
	 * @param Map paraMap
	 * INパラメーター:
	 * CHRSIMEICD			氏名コード
	 */
	public A029VO01 getUserInfo(String strChrsimeicd) {

		Map paraMap = new HashMap();
		paraMap.put("paraChrsimeicd", strChrsimeicd);
		
		A029VO01 a029VO = null;
				
		a029VO = (A029VO01) getSqlMapClientTemplate().queryForObject(
				"getUserInfoA029", paraMap);
		
		if (a029VO == null) {
			a029VO = new A029VO01();
		}				
		
		return a029VO;
	}
	/**
	 *  担当者コードを取得する.
	 * @param a027vo01
	 * @return A027VO01
	 */
	public A027VO01 selectWebA029 (A027VO01 a027vo01) {
		
		logger.debug("A029DaoImpl.selectWebA029()");	
				
		return (A027VO01)getSqlMapClientTemplate().queryForObject("selectWebA029",a027vo01);
		
		
	}
	//ADD BY WANGSHUAI 20130306 FOR WEB申込内容NUMSEQ START
	/**
	 * WEB申込内容NUMSEQ
	 * @param a029vO01
	 * @return A029VO01
	 * */
	public A029VO01 getNumseqA029(A029VO01 a029vO01) {
		
		return (A029VO01) getSqlMapClientTemplate().queryForObject("getNumseqA029", a029vO01);
	}
	//ADD BY WANGSHUAI 20130306 FOR WEB申込内容NUMSEQ END
	
	// ADD BY LIQIANG 20131116 FOR 審査結果一覧（既存申込改修) START
	/**
	 * Second申込履歴追加
	 * @param a029vO01
	 */
	public void insertApplyRecord(A029VO01 a029vO01){
		
		getSqlMapClientTemplate().insert("insertApplyRecord" , a029vO01);
	}
	/**
	 * 申込物件情報追加
	 * @param a029vO01
	 */
	public void insertApplyThings(A029VO01 a029vO01){
		
		getSqlMapClientTemplate().insert("insertApplyThings" , a029vO01);
	}
	// ADD BY LIQIANG 20131116 FOR 審査結果一覧（既存申込改修) END
	// ADD 2015/06/25 Jiangmq for GUP Start
	public List<GupContractVO> getGupContratStatusList(GupContractVO gupContractVO) {
		return (List<GupContractVO>) getSqlMapClientTemplate().queryForList("getGupContratStatusList", gupContractVO);
	}

	public void updateGupContractStatus(GupContractVO gupContractVO) {
		getSqlMapClientTemplate().update("updateGupContractStatus", gupContractVO);
	}

	public void insertGupContractStatus(GupContractVO gupContractVO) {
		getSqlMapClientTemplate().insert("insertGupContractStatus", gupContractVO);
	}
	// ADD 2015/06/25 Jiangmq for GUP End
}