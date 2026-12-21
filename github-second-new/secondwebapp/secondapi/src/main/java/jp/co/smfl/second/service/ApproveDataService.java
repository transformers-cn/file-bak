package jp.co.smfl.second.service;

import java.util.List;

import jp.co.smfl.base.graph.ApproveDataData;

/**
 * 概要： ApproveDataService.java (申込件数・承認率インタフェース)
 * 作成者： wd807033
 * 作成日: 2026/09/16
 * 変更履歴： 
 *   2026/09/16 wd807033 新規作成
 * 
 */
public interface ApproveDataService {

	/**
	 * 申込件数・承認率を取得する
	 *
	 * @param anksplhonhancd サプライヤ本社コード
	 * @param anksplbuegycd  サプライヤ営業所コード
	 * @return List 申込件数・承認率
	 */
	public List<ApproveDataData> getApproveData(String anksplhonhancd, String anksplbuegycd);

}
