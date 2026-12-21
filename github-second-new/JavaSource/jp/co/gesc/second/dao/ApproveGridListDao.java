package jp.co.gesc.second.dao;

import java.util.List;

import jp.co.gesc.second.valueobject.ApproveGridListVO;


/**
*
* File Name: ApproveGridListDao.java (グリッド_可決申込一覧)
*
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/11/20		CuiHao		新規作成
**/
public interface ApproveGridListDao {

	/**
	 * <P>グリッド_可決申込一覧取得</P>
	 * 
	 * @param ApproveGridListVO approveGridListVO  
	 * 
	 * @return List<ApproveGridListVO> 
	 * 
	 * @throws なし
	 * 
	 */
	public List<ApproveGridListVO> getApproveGridList(
			ApproveGridListVO approveGridListVO);

}
