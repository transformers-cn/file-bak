package jp.co.smfl.second.service;

import jp.co.smfl.second.dto.UpdateDateDto;

/**
 * 概要： UpdateDateService.java (更新日付サービスインタフェース)
 * 作成者： wd807033
 * 作成日: 2026/10/15
 * 変更履歴： 
 *   2026/10/15 wd807033 新規作成
 * 
 */
public interface UpdateDateService {
	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param ankTblKsnymd
	 * @return String
	 */
	public UpdateDateDto getAnkTblKsnymdList(String ankTblKsnymd);
	
}
