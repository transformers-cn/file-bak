package jp.co.smfl.second.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.co.smfl.base.cache.CacheBase;
import jp.co.smfl.base.graph.ApproveDataData;
import jp.co.smfl.base.service.impl.BaseBusinessServiceImpl;
import jp.co.smfl.second.cache.ApproveDataCache;
import jp.co.smfl.second.mapper.GetCacheDataFromDBMapper;
import jp.co.smfl.second.service.ApproveDataService;

/**
 * 概要： ApproveDataServiceImpl.java (申込件数・承認率サービス実装)
 * 作成者： wd807033
 * 作成日: 2026/09/16
 * 変更履歴： 
 *   2026/09/16 wd807033 新規作成
 * 
 */
@Service
public class ApproveDataServiceImpl extends BaseBusinessServiceImpl implements ApproveDataService {

	@Autowired
	GetCacheDataFromDBMapper getCacheDataFromDBMapper;

	/**
	 * 申込件数・承認率を取得する
	 *
	 * @param anksplhonhancd サプライヤ本社コード
	 * @param anksplbuegycd  サプライヤ営業所コード
	 * @return List 申込件数・承認率
	 */
	@SuppressWarnings("unchecked")
	public List<ApproveDataData> getApproveData(String anksplhonhancd, String anksplbuegycd) {

		// 申込件数・承認率のCacheを作る為のクラス
		ApproveDataCache approveDataCache = new ApproveDataCache();

		// 検索条件の設定
		approveDataCache.setAnksplhonhancd(anksplhonhancd);
		approveDataCache.setAnksplbuegycd(anksplbuegycd);

		// CacheのKey値を設定
		String approveDataCacheKey = anksplhonhancd + anksplbuegycd + "ApproveData";

		// Cacheから申込件数・承認率データを抽出する
		return CacheBase.getListFromCache(approveDataCacheKey, approveDataCache, getCacheDataFromDBMapper);
	}

}
