package jp.co.gesc.second.dao;


import java.util.List;
import java.util.Map;

import jp.co.gesc.second.valueobject.ApplyStatusGridListVO;


/**
*
* File Name: ApplyStatusGridListDao.java (申込案件ステータス)
*
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/11/20		CuiHao		新規作成
**/
public interface ApplyStatusGridListDao {

	/**
	 *
	 * <P>申込案件ステータス件数取得 </P>
	 * 
	 * @param ApplyStatusGridListVO applyStatusGridListVO
	 * 
	 * @return List<ApplyStatusGridListVO>
	 * 
	 * @throws なし
	 * 
	 */

	public List<ApplyStatusGridListVO> getApplyStatusGridList(
			ApplyStatusGridListVO applyStatusGridListVO);

}
