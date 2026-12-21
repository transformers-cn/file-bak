package jp.co.smfl.second.service;

import java.util.List;

import jp.co.smfl.base.graph.EOTListData;

/**
 * 概要： EOTListService.java (満了予定契約件数インタフェース)
 * 作成者： wd807033
 * 作成日: 2026/09/16
 * 変更履歴： 
 *   2026/09/16 wd807033 新規作成
 * 
 */
public interface EOTListService {

	/**
	 * 満了予定契約集計情報を取得する
	 *
	 * @param anksplhonhancd サプライヤ本社コード
	 * @param anksplbuegycd  サプライヤ営業所コード
	 * @return List 満了予定契約集計情報
	 */
	public List<EOTListData> getEOTList(String anksplhonhancd, String anksplbuegycd);

}
