package jp.co.smfl.second.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.co.smfl.base.cache.CacheBase;
import jp.co.smfl.base.graph.WinDataData;
import jp.co.smfl.base.service.impl.BaseBusinessServiceImpl;
import jp.co.smfl.second.cache.WinDataCache;
import jp.co.smfl.second.mapper.GetCacheDataFromDBMapper;
import jp.co.smfl.second.service.WinDataService;

/**
 * 概要： WinDataServiceImpl.java (成約件数、金額サービス実装)
 * 作成者： wd807033
 * 作成日: 2026/09/16
 * 変更履歴： 
 *   2026/09/16 wd807033 新規作成
 * 
 */
@Service
public class WinDataServiceImpl extends BaseBusinessServiceImpl implements WinDataService {

	@Autowired
	GetCacheDataFromDBMapper getCacheDataFromDBMapper;

	/**
	 * 成約件数、金額を取得する
	 *
	 * @param anksplhonhancd サプライヤ本社コード
	 * @param anksplbuegycd  サプライヤ営業所コード
	 * @return List 成約件数、金額
	 */
	@SuppressWarnings("unchecked")
	public List<WinDataData> getWinData(String anksplhonhancd, String anksplbuegycd) {
		// 成約件数、金額のCacheを作る為のクラス
		WinDataCache winDataCache = new WinDataCache();

		// 検索条件の設定
		winDataCache.setAnksplhonhancd(anksplhonhancd);
		winDataCache.setAnksplbuegycd(anksplbuegycd);

		// CacheのKey値を設定(サプライヤ本社コード+サプライヤ営業所コード+EOTList)
		String winDataCacheKey = anksplhonhancd + anksplbuegycd + "WinData";

		// Cacheから成約件数、金額データを抽出する
		return CacheBase.getListFromCache(winDataCacheKey, winDataCache, getCacheDataFromDBMapper);
	}

}
