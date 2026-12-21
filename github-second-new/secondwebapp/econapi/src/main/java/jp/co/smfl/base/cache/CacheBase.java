package jp.co.smfl.base.cache;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Component;

import jp.co.smfl.base.cache.GraphCacheFactory.GraphCacheHolder;
import jp.co.smfl.second.mapper.GetCacheDataFromDBMapper;

/**
 * 概要： Cacheからデータを抽出
 * 作成者： wd807033
 * 作成日: 2026/09/14
 * 変更履歴： 
 *   2026/09/14 wd807033 新規作成
 * 
 */
@Component
public class CacheBase {

	private static final Log logger = LogFactory.getLog(CacheBase.class);

	/**
	 * Cacheされている場合は、Cacheからデータを抽出. Cacheされていない場合は、DBからデータを抽出.
	 */
	@SuppressWarnings({ "unchecked" })
	public static <T> List<T> getListFromCache(String key, CacheCreation<T> cacheCreation,
			GetCacheDataFromDBMapper getCacheDataFromDBMapper) {

		List<T> dataList = new ArrayList<T>();
		// cacheの実例を取得
		GraphCacheHolder graphCacheHolder = GraphCacheFactory.create();
		LfuCache<String, Object> cache = graphCacheHolder.getCache();
		Object cacheValue = null;

		if (cache != null) {
			cacheValue = cache.get(key);
		}
		if (cacheValue == null) {
			// Cacheされていない場合は、DBへアクセスしてデータをキャッシュさせる
			logger.debug("cacheされていない!");
			// DBデータを取得
			dataList = cacheCreation.getFromDatabase(getCacheDataFromDBMapper);
			// データが存在しない場合
			if ((dataList == null) || (dataList.size() == 0)) {
				return dataList;
			}
			// Cacheのデータを保有する
			cache.put(key, dataList);
		} else {
			// Cacheされている場合は、メモリーからデータを取得 (パフォーマンス向上の為)
			logger.debug("cacheされている!");
			dataList = (List<T>) cacheValue;
		}
		return dataList;
	}

}
