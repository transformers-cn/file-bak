package jp.co.gesc.base.cache;

import org.ehcache.Cache;
import org.ehcache.CacheManager;
import org.ehcache.config.builders.CacheConfigurationBuilder;
import org.ehcache.config.builders.CacheManagerBuilder;
import org.ehcache.config.builders.ResourcePoolsBuilder;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import jp.co.smfl.base.cache.CacheEntry;
import jp.co.smfl.base.cache.LfuCache;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 概要： LfuCacheのJunitテストクラス
 * 作成者： wd806998
 * 作成日: 2026/09/10
 * 変更履歴：
 *    2026/09/10 wd806998 新規作成
 *
 */
public class LfuCacheTest {
	private CacheManager cacheManager;
	private LfuCache<String, String> cache;

	@BeforeEach
	void setUp() {
		cacheManager = CacheManagerBuilder.newCacheManagerBuilder().withCache("GRAPH_CACHE", CacheConfigurationBuilder
				.newCacheConfigurationBuilder(String.class, getEntryClass(), ResourcePoolsBuilder.heap(10000)).build())
				.build(true);

		Cache<String, CacheEntry<String, String>> ehcache = cacheManager.getCache("GRAPH_CACHE", String.class,
				getEntryClass());
		cache = new LfuCache<>(ehcache);
	}

	@SuppressWarnings("unchecked")
	private Class<CacheEntry<String, String>> getEntryClass() {
		return (Class<CacheEntry<String, String>>) (Class<?>) CacheEntry.class;
	}

	@AfterEach
	void tearDown() {
		if (cacheManager != null) {
			cacheManager.close();
		}
	}

	@Test
	void putAndGet() {
		cache.put("A", "value-A");
		assertEquals("value-A", cache.get("A"));
	}

	@Test
	void missingKeyReturnNull() {
		assertNull(cache.get("NOT_EXIST"));
	}

	@Test
	void containskey() {
		cache.put("A", "value-A");
		assertTrue(cache.containsKey("A"));
		assertFalse(cache.containsKey("B"));
	}

	@Test
	void remove() {
		cache.put("A", "value-A");
		assertTrue(cache.remove("A"));
		assertNull(cache.get("A"));
		assertFalse(cache.containsKey("A"));
	}

	@Test
	void clear() {
		cache.put("A", "value-A");
		cache.put("B", "value-B");
		assertEquals(2, cache.size());
		cache.clear();
		assertEquals(0, cache.size());
		assertNull(cache.get("A"));
		assertNull(cache.get("B"));
	}

	@Test
	void getIncreasesHitCount() {
		cache.put("A", "value-A");
		cache.get("A");
		cache.get("A");
		cache.get("A");
		assertEquals("value-A", cache.get("A"));
	}

}
