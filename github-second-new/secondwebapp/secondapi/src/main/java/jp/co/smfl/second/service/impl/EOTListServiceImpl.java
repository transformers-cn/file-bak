package jp.co.smfl.second.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.co.smfl.base.cache.CacheBase;
import jp.co.smfl.base.graph.EOTListData;
import jp.co.smfl.base.service.impl.BaseBusinessServiceImpl;
import jp.co.smfl.second.cache.EOTListCache;
import jp.co.smfl.second.mapper.GetCacheDataFromDBMapper;
import jp.co.smfl.second.service.EOTListService;

/**
 * 概要： EOTListServiceImpl.java (満了予定契約件数サービス実装)
 * 作成者： wd807033
 * 作成日: 2026/09/16
 * 変更履歴： 
 *   2026/09/16 wd807033 新規作成
 * 
 */
@Service
public class EOTListServiceImpl extends BaseBusinessServiceImpl implements EOTListService {

	@Autowired
	GetCacheDataFromDBMapper getCacheDataFromDBMapper;

	/**
	 * 満了予定契約集計情報を取得する
	 *
	 * @param anksplhonhancd サプライヤ本社コード
	 * @param anksplbuegycd  サプライヤ営業所コード
	 * @return List 満了予定契約集計情報
	 */
	@SuppressWarnings("unchecked")
	public List<EOTListData> getEOTList(String anksplhonhancd, String anksplbuegycd) {

		// 満了予定契約集計情報のCacheを作る為のクラス
		EOTListCache eotListCache = new EOTListCache();

		// 検索条件の設定
		eotListCache.setAnksplhonhancd(anksplhonhancd);
		eotListCache.setAnksplbuegycd(anksplbuegycd);

		// CacheのKey値を設定(サプライヤ本社コード+サプライヤ営業所コード+EOTList)
		String eotListCacheKey = anksplhonhancd + anksplbuegycd + "EOTList";

		// Cacheから満了予定契約集計情報データを抽出する
		return CacheBase.getListFromCache(eotListCacheKey, eotListCache, getCacheDataFromDBMapper);
	}
}
