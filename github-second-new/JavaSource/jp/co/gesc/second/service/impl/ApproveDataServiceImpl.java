package jp.co.gesc.second.service.impl;

import java.util.List;

import jp.co.gesc.base.cache.CacheBase;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.cache.ApproveDataCache;
import jp.co.gesc.second.dao.GetCacheDataFromDBDao;
import jp.co.gesc.second.service.ApproveDataService;

/**
 * 
 * File Name: ApproveDataServiceImpl.java (申込件数・承認率)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/21		liq   　     新規作成
**/
public class ApproveDataServiceImpl extends BaseBusinessServiceImpl implements
		ApproveDataService {
	
	/** GetCacheDataFromDBDao */
	private GetCacheDataFromDBDao getCacheDataFromDB;


	public GetCacheDataFromDBDao getGetCacheDataFromDB() {
		return getCacheDataFromDB;
	}

	public void setGetCacheDataFromDB(GetCacheDataFromDBDao getCacheDataFromDB) {
		this.getCacheDataFromDB = getCacheDataFromDB;
	}
	
	/**
	 * 申込件数・承認率を取得する
	 *
	 * @param storeId　ストアコード
	 * @return List　申込件数・承認率
	 */
	@SuppressWarnings("unchecked")
	public List getApproveData(String storeId) {
		
		// 申込件数・承認率のCacheを作る為のクラス
		ApproveDataCache approveDataCache = new ApproveDataCache();

		// 検索条件の設定
		approveDataCache.setStoreId(storeId);

		// CacheのKey値を設定
		String approveDataCacheKey = storeId + "ApproveData";

	    // Cacheから申込件数・承認率データを抽出する
		return CacheBase.getListFromCache(SystemConstant.GRAPH_CACHE, approveDataCacheKey,approveDataCache, getCacheDataFromDB);
	}

}
