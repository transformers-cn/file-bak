package jp.co.gesc.second.dao.impl;

import java.util.List;

import jp.co.gesc.second.dao.EOTGridListDao;
import jp.co.gesc.second.valueobject.EOTGridBukkennListVO;
import jp.co.gesc.second.valueobject.EOTGridKeiyakuListVO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

/**
*
* File Name: EOTGridListDaoImpl.java (–—¹—\’èŒ_–ñ)
*
*-----------------------------------------------------------
*@Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/11/11		JiangHaoRan		V‹Kì¬
**/
public class EOTGridListDaoImpl extends SqlMapClientDaoSupport implements EOTGridListDao {

	/**
	 * –—¹—\’èŒ_–ñ‚ğæ“¾‚·‚é
	 * 
	 * @param eotGridKeiyakuListVO
	 *            –—¹—\’èŒ_–ñVO
	 * @return –—¹—\’èŒ_–ñ
	 */
	public List<EOTGridKeiyakuListVO> getEOTGridKeiyakuList(EOTGridKeiyakuListVO eotGridKeiyakuListVO) {
		// –—¹—\’èŒ_–ñ‚ğæ“¾‚·‚é
		List<EOTGridKeiyakuListVO> list = getSqlMapClientTemplate().queryForList("getEOTGridKeiyakuList",
				eotGridKeiyakuListVO);
		return list;
	}

	/**
	 * •¨Œî•ñ‚ğæ“¾‚·‚é
	 * 
	 * @param eotGridBukkennListVO
	 *            •¨Œî•ñVO
	 * @return •¨Œî•ñ
	 */
	public List<EOTGridBukkennListVO> getEOTGridBukkennList(EOTGridBukkennListVO eotGridBukkennListVO) {
		List<EOTGridBukkennListVO> list = getSqlMapClientTemplate().queryForList("getEOTGridBukkennList",
				eotGridBukkennListVO);
		return list;
	}
}
