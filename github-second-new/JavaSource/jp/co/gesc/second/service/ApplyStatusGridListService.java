package jp.co.gesc.second.service;

import java.util.List;
import java.util.Map;

import jp.co.gesc.second.valueobject.ApplyStatusGridListVO;


/**
*
* File Name: ApplyStatusGridListService.java (申込案件ステータス)
*
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/11/20		CuiHao		新規作成
**/
public interface ApplyStatusGridListService {

	/**
	 * <P>申込案件ステータス件数取得 </P>
	 * 
	 * @param ApplyStatusGridListVO applyStatusGridListVO  入力パラメタ
	 * 
	 * @return List<ApplyStatusGridListVO> applystatusgridlist 画面表示結果リスト
	 * 
	 * @throws なし
	 * 
	 */
	public List<ApplyStatusGridListVO> getApplyStatusGridList(
			ApplyStatusGridListVO applyStatusGridListVO);


}
