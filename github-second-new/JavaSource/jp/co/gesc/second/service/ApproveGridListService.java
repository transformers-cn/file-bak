package jp.co.gesc.second.service;

import java.util.List;

import jp.co.gesc.second.valueobject.ApproveGridListVO;


/**
*
* File Name: ApproveGridListService.java (グリッド_可決申込一覧)
*
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/11/20		CuiHao		新規作成
**/
public interface ApproveGridListService {

	/**
	 * <P>グリッド_可決申込一覧取得</P>
	 * 
	 * @param ApproveGridListVO approveGridListVO  入力パラメタ
	 * 
	 * @return List<ApproveGridListVO> approveGridList 画面表示結果リスト
	 * 
	 * @throws なし
	 * 
	 */
	public List<ApproveGridListVO> getApproveGridList(
			ApproveGridListVO approveGridListVO);


}
