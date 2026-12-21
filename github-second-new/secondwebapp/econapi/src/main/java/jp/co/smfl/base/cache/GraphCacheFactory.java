package jp.co.smfl.base.cache;

import org.ehcache.Cache;
import org.ehcache.CacheManager;
import org.ehcache.config.builders.CacheConfigurationBuilder;
import org.ehcache.config.builders.CacheManagerBuilder;
import org.ehcache.config.builders.ResourcePoolsBuilder;

/**
 * 概要： GraphCacheFactory
 * 作成者： wd806998
 * 作成日: 2026/09/10
 * 変更履歴： 
 *   2026/09/10 wd806998 新規作成
 * 
 */
public class GraphCacheFactory {
	private GraphCacheFactory() {

	}

	private static GraphCacheHolder cacheHolder;

	public static GraphCacheHolder create() {
		// キャッシュインスタンスの存在を判定
		if (cacheHolder != null) {
			return cacheHolder;
		}
		synchronized (GraphCacheFactory.class) {
			// ロック取得後に再度キャッシュインスタンスの存在を判定、作成済みなれ返却
			if (cacheHolder != null) {
				return cacheHolder;
			}
			// キャッシュを作成
			CacheManager cacheManager;
			cacheManager = CacheManagerBuilder.newCacheManagerBuilder()
					.withCache("GRAPH_CACHE", CacheConfigurationBuilder.newCacheConfigurationBuilder(String.class,
							getCacheEntryClass(), ResourcePoolsBuilder.heap(10000)).build())
					.build(true);

			Cache<String, CacheEntry<String, Object>> ehcache = cacheManager.getCache("GRAPH_CACHE", String.class,
					getCacheEntryClass());
			if (ehcache == null) {
				cacheManager.close();
				throw new IllegalStateException("GRAPH_CACHE was not found");
			}
			LfuCache<String, Object> cache = new LfuCache<>(ehcache);
			cacheHolder = new GraphCacheHolder(cacheManager, cache);
			return cacheHolder;
		}

	}

	@SuppressWarnings("unchecked")
	private static Class<CacheEntry<String, Object>> getCacheEntryClass() {
		return (Class<CacheEntry<String, Object>>) (Class<?>) CacheEntry.class;
	}

	public static final class GraphCacheHolder implements AutoCloseable {
		private final CacheManager cacheManager;
		private final LfuCache<String, Object> cache;

		private GraphCacheHolder(CacheManager cacheManager, LfuCache<String, Object> cache) {
			this.cacheManager = cacheManager;
			this.cache = cache;
		}

		public LfuCache<String, Object> getCache() {
			return cache;
		}

		@Override
		public void close() {
			cacheManager.close();
		}
	}
}
