package jp.co.gesc.base.cache;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import jp.co.gesc.second.dao.GetCacheDataFromDBDao;
import net.sf.ehcache.CacheManager;
import net.sf.ehcache.Ehcache;
import net.sf.ehcache.Element;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
//import org.apache.poi.hssf.record.formula.functions.T;
import org.apache.poi.ss.formula.functions.T;

/**
 * 
 * File Name: CacheBase.java (Cacheからデータを抽出)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/12		liq   　     新規作成
**/
public class CacheBase {
	
	public static CacheManager cacheMgr = null;
	private static final Log logger = LogFactory.getLog(CacheBase.class);
	
	/**
	 * Cacheされている場合は、Cacheからデータを抽出.
	 * Cacheされていない場合は、DBからデータを抽出.
	 */
	@SuppressWarnings({ "unchecked", "hiding" })
	public static <T> List<T> getListFromCache(String cacheName, String key, CacheCreation<T> cacheCreation, GetCacheDataFromDBDao dao){
		
		List<T> dataList = new ArrayList<T>();
		Ehcache cache = getCache(cacheName);
		Element element = null;
		
		if(cache!=null){
			element = cache.get(key);
		}
		if(element==null){

			// Cacheされていない場合は、DBへアクセスしてデータをキャッシュさせる
			logger.debug("cacheされていない!");
			// DBデータを取得
			dataList = cacheCreation.getFromDatabase(dao);
			
			// データが存在しない場合
			if((dataList == null) || (dataList.size() == 0)){
				return dataList;
			}
			// Cacheのデータを保有する
			cache.put(new Element(key, dataList));
		}else{
			// Cacheされている場合は、メモリーからデータを取得 (パフォーマンス向上の為)
			logger.debug("cacheされている!");
			dataList = (List<T>) element.getObjectValue();
		}
		return dataList;
	}
	
	/**
	 * ehcacheの実例を取得.
	 * @param cacheName
	 * @return
	 */
	private static Ehcache getCache(String cacheName){
		if(cacheMgr == null){
			// classpathから配置ファイルを取得と作成
			URL url = CacheBase.class.getResource("/ehcache.xml");
			cacheMgr = CacheManager.create(url);
		}
		Ehcache cache = null;
		if(cacheMgr!=null){
			// ehcache配置ファイルから一つcacheを取得
			cache = cacheMgr.getEhcache(cacheName);
		}		
		return cache;
	}
	
}
