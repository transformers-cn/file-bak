package jp.co.gesc.second.service.impl;

import java.util.List;

import jp.co.gesc.base.cache.CacheBase;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;

import jp.co.gesc.second.cache.EOTListCache;
import jp.co.gesc.second.dao.GetCacheDataFromDBDao;
import jp.co.gesc.second.service.EOTListService;
import jp.co.gesc.second.valueobject.EOTListVO;

/**
 * 
 * File Name: EOTListServiceImpl.java (満了予定契約件数)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/12		liq   　     新規作成
**/
public class EOTListServiceImpl extends BaseBusinessServiceImpl implements
		EOTListService {
	
	/** GetCacheDataFromDBDao */
	private GetCacheDataFromDBDao getCacheDataFromDB;


	public GetCacheDataFromDBDao getGetCacheDataFromDB() {
		return getCacheDataFromDB;
	}

	public void setGetCacheDataFromDB(GetCacheDataFromDBDao getCacheDataFromDB) {
		this.getCacheDataFromDB = getCacheDataFromDB;
	}
	
	
	/**
	 * 満了予定契約集計情報を取得する
	 *
	 * @param storeId ストアコード
	 * @return List 満了予定契約集計情報
	 */
	@SuppressWarnings("unchecked")
	public List getEOTList(String storeId) {
		
		// 満了予定契約集計情報のCacheを作る為のクラス
		EOTListCache eotListCache = new EOTListCache();
		
		// 検索条件の設定
		eotListCache.setStoreId(storeId);
		
		// CacheのKey値を設定
		String eotListCacheKey = storeId+"EOTList";
		
		// Cacheから満了予定契約集計情報データを抽出する
		return CacheBase.getListFromCache(SystemConstant.GRAPH_CACHE, eotListCacheKey,eotListCache, getCacheDataFromDB);
	}

}
