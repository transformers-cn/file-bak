package jp.co.gesc.second.dao.impl;

import java.util.List;

import jp.co.gesc.base.util.EnvPropertyUtil;
import jp.co.gesc.second.dao.UWListDao;
import jp.co.gesc.second.valueobject.UWListVO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

/**
 * 
 * File Name: UWListDaoImpl.java (R¸Œ‹‰Êˆê——)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*@1.0		2013/11/14		liq   @     V‹Kì¬
**/
public class UWListDaoImpl extends SqlMapClientDaoSupport implements UWListDao {

	/**
	 * R¸Œ‹‰Êˆê——‚ğæ“¾‚·‚é
	 *
	 * @param uwListVO R¸Œ‹‰ÊVO
	 * @return List R¸Œ‹‰Ê
	 */
	public List getUWList(UWListVO uwListVO) {
		EnvPropertyUtil env = EnvPropertyUtil.getInstance();
		// ÅV5Œ‚Ìƒf[ƒ^‚ğæ“¾‚·‚é
		List uwList = getSqlMapClientTemplate().queryForList("getUWList", uwListVO, 0, env.getPropertyInt("5_REVIEW_RESULT_MAX_ROWS"));
		return uwList;
	}

	/**
	 * ®—”Ô†‚ğæ“¾‚·‚é
	 *
	 * @param uwListVO R¸Œ‹‰ÊVO
	 * @return List ®—”Ô†
	 */
	public List getSeinoList(UWListVO uwListVO) {
		List uwList = getSqlMapClientTemplate().queryForList("getSeinoList", uwListVO);
		return uwList;
	}
	
	/**
	 * ITOR¸Œ‹‰Êˆê——‚ğæ“¾‚·‚é
	 *
	 * @param uwListVO R¸Œ‹‰ÊVO
	 * @return List ITOR¸Œ‹‰Ê
	 */
	public List getAllDataList(UWListVO uwListVO) {
		List uwList = getSqlMapClientTemplate().queryForList("getAllDataList", uwListVO);
		return uwList;
	}
}
