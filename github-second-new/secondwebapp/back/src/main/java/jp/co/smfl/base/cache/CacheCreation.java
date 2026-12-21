package jp.co.smfl.base.cache;

import java.util.List;

import jp.co.smfl.second.mapper.GetCacheDataFromDBMapper;

/**
 * 概要： DBからデータを抽出
 * 作成者： wd807033
 * 作成日: 2026/09/14
 * 変更履歴： 
 *   2026/09/14 wd807033 新規作成
 * 
 */
public abstract class CacheCreation<T> {
	/**
	 * データベースからデータを取得
	 * 
	 * @return データベースからの結果リスト
	 */
	public abstract List<T> getFromDatabase(GetCacheDataFromDBMapper getCacheDataFromDBMapper);

}