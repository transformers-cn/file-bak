package jp.co.smfl.second.service;

import java.util.List;

import jp.co.smfl.base.graph.WinDataData;

/**
 * 概要： WinDataService.java (成約件数、金額インタフェース)
 * 作成者： wd807033
 * 作成日: 2026/09/16
 * 変更履歴： 
 *   2026/09/16 wd807033 新規作成
 * 
 */
public interface WinDataService {

	/**
	 * 成約件数、金額を取得する
	 *
	 * @param anksplhonhancd サプライヤ本社コード
	 * @param anksplbuegycd  サプライヤ営業所コード
	 * @return List 成約件数、金額
	 */
	public List<WinDataData> getWinData(String anksplhonhancd, String anksplbuegycd);

}
