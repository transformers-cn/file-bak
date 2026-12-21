package jp.co.smfl.base.cache;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicLong;
import org.ehcache.Cache;

/**
 * 概要： LfuCache
 * 作成者： wd806998
 * 作成日: 2026/09/10
 * 変更履歴： 
 *   2026/09/10 wd806998 新規作成
 * 
 */
public final class LfuCache<K, V> {
	private static final int MAX_ENTRIES = 10000;
	private static final long TTI_NANOS = 300L * 1_000_000_000L;
	private static final long TTL_NANOS = 600L * 1_000_000_000L;
	private final Cache<K, CacheEntry<K, V>> delegate;
	private final Map<K, CacheEntry<K, V>> entries = new HashMap<>();

	private final TreeSet<CacheEntry<K, V>> lfuIndex = new TreeSet<>(
			Comparator.comparingLong(CacheEntry<K, V>::getHitCount).thenComparingLong(CacheEntry<K, V>::getSequence));
	private final AtomicLong sequenceGenerator = new AtomicLong();

	public LfuCache(Cache<K, CacheEntry<K, V>> delegate) {
		if (delegate == null) {
			throw new IllegalArgumentException("delegate must not bu null");
		}
		this.delegate = delegate;
	}

	public synchronized V get(K key) {
		CacheEntry<K, V> entry = delegate.get(key);
		if (entry == null) {
			return null;
		}
		long now = System.nanoTime();
		if (isExpired(entry, now)) {
			removeInternal(key, entry);
			return null;
		}
		lfuIndex.remove(entry);
		entry.recordAccess(now);
		lfuIndex.add(entry);

		return entry.getValue();
	}

	public synchronized void put(K key, V value) {
		if (key == null) {
			throw new IllegalArgumentException("key must not be null");
		}
		long now = System.nanoTime();
		CacheEntry<K, V> existing = entries.get(key);
		if (existing != null) {
			if (isExpired(existing, now)) {
				removeInternal(key, existing);
				existing = null;
			}
		}
		if (existing != null) {
			lfuIndex.remove(existing);
			CacheEntry<K, V> updated = new CacheEntry<>(key, value, now, existing.getSequence());
			entries.put(key, updated);
			lfuIndex.add(updated);
			delegate.put(key, updated);
			return;
		}
		purgeExpired();
		if (entries.size() >= MAX_ENTRIES) {
			evictOneLfu();
		}
		CacheEntry<K, V> entry = new CacheEntry<>(key, value, now, sequenceGenerator.incrementAndGet());
		entries.put(key, entry);
		lfuIndex.add(entry);
		delegate.put(key, entry);
	}

	public synchronized boolean remove(K key) {
		CacheEntry<K, V> entry = entries.get(key);
		if (entry == null) {
			return false;
		}
		removeInternal(key, entry);
		return true;
	}

	public synchronized boolean containsKey(K key) {
		CacheEntry<K, V> entry = entries.get(key);
		if (entry == null) {
			return false;
		}
		long now = System.nanoTime();
		if (isExpired(entry, now)) {
			removeInternal(key, entry);
			return false;
		}
		return true;
	}

	public synchronized long size() {
		purgeExpired();
		return entries.size();
	}

	public synchronized void clear() {
		entries.clear();
		lfuIndex.clear();
		delegate.clear();
	}

	private void evictOneLfu() {
		purgeExpired();
		if (entries.size() < MAX_ENTRIES) {
			return;
		}
		CacheEntry<K, V> victim = lfuIndex.first();
		removeInternal(victim.getKey(), victim);
	}

	private boolean isExpired(CacheEntry<K, V> entry, long nowNanos) {
		boolean ttlExpired = nowNanos - entry.getCreatedAtNanos() >= TTL_NANOS;
		boolean ttiExpired = nowNanos - entry.getLastAccessAtNanos() >= TTI_NANOS;
		return ttlExpired || ttiExpired;

	}

	private void purgeExpired() {
		long now = System.nanoTime();
		var iterator = entries.entrySet().iterator();
		while (iterator.hasNext()) {
			Map.Entry<K, CacheEntry<K, V>> item = iterator.next();
			CacheEntry<K, V> entry = item.getValue();
			if (isExpired(entry, now)) {
				lfuIndex.remove(entry);
				delegate.remove(item.getKey());
				iterator.remove();
			}
		}
	}

	private void removeInternal(K key, CacheEntry<K, V> entry) {
		entries.remove(key, entry);
		lfuIndex.remove(entry);
		delegate.remove(key);
	}

}
