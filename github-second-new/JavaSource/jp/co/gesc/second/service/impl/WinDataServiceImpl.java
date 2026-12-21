package jp.co.gesc.second.service.impl;

import java.util.List;

import jp.co.gesc.base.cache.CacheBase;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.cache.WinDataCache;
import jp.co.gesc.second.dao.GetCacheDataFromDBDao;
import jp.co.gesc.second.service.WinDataService;

/**
* 
* File Name: WinDataServiceImpl.java (成約件数、金額)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/22		liq   　     新規作成
**/
public class WinDataServiceImpl extends BaseBusinessServiceImpl implements
		WinDataService {
	
	/** GetCacheDataFromDBDao */
	private GetCacheDataFromDBDao getCacheDataFromDB;


	public GetCacheDataFromDBDao getGetCacheDataFromDB() {
		return getCacheDataFromDB;
	}

	public void setGetCacheDataFromDB(GetCacheDataFromDBDao getCacheDataFromDB) {
		this.getCacheDataFromDB = getCacheDataFromDB;
	}
	
	/**
	 * 成約件数、金額を取得する
	 *
	 * @param storeId　ストアコード
	 * @return List 成約件数、金額
	 */
	@SuppressWarnings("unchecked")
	public List getWinData(String storeId) {
		// 成約件数、金額のCacheを作る為のクラス
		WinDataCache winDataCache = new WinDataCache();
		
		// 検索条件の設定
		winDataCache.setStoreId(storeId);
		
		// CacheのKey値を設定
		String winDataCacheKey = storeId+"WinData";
		 
	    // Cacheから成約件数、金額データを抽出する
		return CacheBase.getListFromCache(SystemConstant.GRAPH_CACHE, winDataCacheKey,winDataCache, getCacheDataFromDB);
	}

}
