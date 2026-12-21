package jp.co.gesc.second.dao;

import java.util.List;

import jp.co.gesc.second.valueobject.EOTGridBukkennListVO;
import jp.co.gesc.second.valueobject.EOTGridKeiyakuListVO;

/**
*
* File Name: EOTGridListDao.java (–—¹—\’èŒ_–ñ)
*
*-----------------------------------------------------------
*@Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/11/11		JiangHaoRan		V‹Kì¬
**/
public interface EOTGridListDao {

	/**
	 * –—¹—\’èŒ_–ñ‚ğæ“¾‚·‚é
	 */
	public List<EOTGridKeiyakuListVO> getEOTGridKeiyakuList(EOTGridKeiyakuListVO eotGridKeiyakuListVO);

	/**
	 * •¨Œæ“¾
	 */
	public List<EOTGridBukkennListVO> getEOTGridBukkennList(EOTGridBukkennListVO eotGridBukkennListVO);
}
