package jp.co.smfl.base.cache;

/**
 * 概要： CacheEntry
 * 作成者： wd806998
 * 作成日: 2026/09/10
 * 変更履歴： 
 *   2026/09/10 wd806998 新規作成
 * 
 */
public class CacheEntry<K, V> {
	private final K key;
	private final V value;
	/** Entry作成時間 TTL */
	private volatile long createdAtNanos;
	/** 最後get()を呼び出す時間 TTI */
	private volatile long lastAccessAtNanos;
	/** get()が成功だったら+1 */
	private long hitCount;
	/** 作成順 */
	private final long sequence;

	public CacheEntry(K key, V value, long createdAtNanos, long sequence) {
		this.key = key;
		this.value = value;
		this.createdAtNanos = createdAtNanos;
		this.lastAccessAtNanos = createdAtNanos;
		this.hitCount = 0L;
		this.sequence = sequence;
	}

	public K getKey() {
		return key;
	}

	public V getValue() {
		return value;
	}

	public long getCreatedAtNanos() {
		return createdAtNanos;
	}

	public long getLastAccessAtNanos() {
		return lastAccessAtNanos;
	}

	public long getHitCount() {
		return hitCount;
	}

	public long getSequence() {
		return sequence;
	}

	public void recordAccess(long nowNanos) {
		this.lastAccessAtNanos = nowNanos;
		this.hitCount++;
	}

}
