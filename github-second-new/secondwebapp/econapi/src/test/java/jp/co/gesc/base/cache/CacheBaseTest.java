package jp.co.gesc.base.cache;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;

import jp.co.smfl.base.cache.CacheBase;
import jp.co.smfl.base.cache.CacheCreation;
import jp.co.smfl.base.cache.GraphCacheFactory;
import jp.co.smfl.base.cache.LfuCache;
import jp.co.smfl.base.cache.GraphCacheFactory.GraphCacheHolder;
import jp.co.smfl.second.mapper.GetCacheDataFromDBMapper;

/**
 * 概要： CacheBaseのJunitテストクラス
 * 作成者： wd807033
 * 作成日: 2026/09/14
 * 変更履歴：
 *    2026/09/14 wd807033 新規作成
 *
 */
@SpringBootTest
public class CacheBaseTest {

	@SuppressWarnings("unchecked")
	@Test
	void CacheNullDBFrom() {
		// mock data
		LfuCache<String, Object> mockLfuCache = mock(LfuCache.class);
		CacheCreation<String> mockCacheCreation = mock(CacheCreation.class);
		GetCacheDataFromDBMapper mockMapper = mock(GetCacheDataFromDBMapper.class);
		String testKey = "testKey01";
		List<String> dbReturnList = List.of("data1", "data2", "data2");

		// mock GraphCacheHolder
		try (MockedStatic<GraphCacheFactory> mockGraphCacheFactory = Mockito.mockStatic(GraphCacheFactory.class)) {
			GraphCacheHolder mockGraphCacheHolder = mock(GraphCacheHolder.class);
			mockGraphCacheFactory.when(GraphCacheFactory::create).thenReturn(mockGraphCacheHolder);
			when(mockGraphCacheHolder.getCache()).thenReturn(mockLfuCache);
			// mock cache return null
			when(mockLfuCache.get(eq(testKey))).thenReturn(null);
			// mock DB return data
			when(mockCacheCreation.getFromDatabase(mockMapper)).thenReturn(dbReturnList);

			// CacheBase Test
			List<String> result = CacheBase.getListFromCache(testKey, mockCacheCreation, mockMapper);

			// 結果を検証
			assertEquals(dbReturnList, result);
			// DB検証
			verify(mockCacheCreation, times(1)).getFromDatabase(mockMapper);
			// cache put 検証
			verify(mockLfuCache, times(1)).put(eq(testKey), eq(dbReturnList));
		}
	}

	@SuppressWarnings("unchecked")
	@Test
	void CacheNullDBEmpty() {
		// mock data
		LfuCache<String, Object> mockLfuCache = mock(LfuCache.class);
		CacheCreation<String> mockCacheCreation = mock(CacheCreation.class);
		GetCacheDataFromDBMapper mockMapper = mock(GetCacheDataFromDBMapper.class);
		String testKey = "testKey02";
		List<String> dbEmptyList = List.of();

		// mock GraphCacheHolder
		try (MockedStatic<GraphCacheFactory> mockGraphCacheFactory = Mockito.mockStatic(GraphCacheFactory.class)) {
			GraphCacheHolder mockGraphCacheHolder = mock(GraphCacheHolder.class);
			mockGraphCacheFactory.when(GraphCacheFactory::create).thenReturn(mockGraphCacheHolder);
			when(mockGraphCacheHolder.getCache()).thenReturn(mockLfuCache);
			// mock cache return null
			when(mockLfuCache.get(eq(testKey))).thenReturn(null);
			// mock DB return empty
			when(mockCacheCreation.getFromDatabase(mockMapper)).thenReturn(dbEmptyList);

			// CacheBase Test
			List<String> result = CacheBase.getListFromCache(testKey, mockCacheCreation, mockMapper);

			// 結果を検証
			assertTrue(result.isEmpty());
			// DB検証
			verify(mockCacheCreation, times(1)).getFromDatabase(mockMapper);
			// cache put 検証
			verify(mockLfuCache, never()).put(anyString(), anyList());
		}
	}

	@SuppressWarnings("unchecked")
	@Test
	void CacheFrom() {
		// mock data
		LfuCache<String, Object> mockLfuCache = mock(LfuCache.class);
		CacheCreation<String> mockCacheCreation = mock(CacheCreation.class);
		GetCacheDataFromDBMapper mockMapper = mock(GetCacheDataFromDBMapper.class);
		String testKey = "testKey03";
		List<String> cacheDataList = List.of("cacheData1", "cacheData2");

		// mock GraphCacheHolder
		try (MockedStatic<GraphCacheFactory> mockGraphCacheFactory = Mockito.mockStatic(GraphCacheFactory.class)) {
			GraphCacheHolder mockGraphCacheHolder = mock(GraphCacheHolder.class);
			mockGraphCacheFactory.when(GraphCacheFactory::create).thenReturn(mockGraphCacheHolder);
			when(mockGraphCacheHolder.getCache()).thenReturn(mockLfuCache);
			// mock cache return data
			when(mockLfuCache.get(eq(testKey))).thenReturn(cacheDataList);

			// CacheBase Test
			List<String> result = CacheBase.getListFromCache(testKey, mockCacheCreation, mockMapper);

			// 結果を検証
			assertEquals(cacheDataList, result);
			// DB検証
			verify(mockCacheCreation, never()).getFromDatabase(any());
			// cache put 検証
			verify(mockLfuCache, never()).put(anyString(), anyList());
		}
	}

}
