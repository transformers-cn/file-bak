package jp.co.smfl.second.service;

import java.util.List;

import jp.co.smfl.second.dto.EOTGridKeiyakuListDto;

/**
 * 概要： EOTGridListService.java (満了予定契約インタフェース)
 * 作成者： wd807033
 * 作成日: 2026/09/14
 * 変更履歴： 
 *   2026/09/14 wd807033 新規作成
 * 
 */
public interface EOTGridListService {

	/**
	 * 満了予定契約を取得する
	 *
	 * @param anksplhonhancd サプライヤ本社コード
	 * @param anksplbuegycd  サプライヤ営業所コード
	 * @return List 満了予定契約
	 */
	public List<EOTGridKeiyakuListDto> getEotGridList(String anksplhonhancd, String anksplbuegycd, String searchFlg);

}
