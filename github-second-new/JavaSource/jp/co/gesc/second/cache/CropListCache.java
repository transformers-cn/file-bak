package jp.co.gesc.second.cache;

import java.util.List;

import jp.co.gesc.base.cache.CacheCreation;
import jp.co.gesc.second.dao.GetCacheDataFromDBDao;
import jp.co.gesc.second.valueobject.CropListVO;

/**
 * 
 * File Name: CropListCache.java (法人格)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2014/4/22	Sunjiayang   　 新規作成
**/
public class CropListCache extends CacheCreation {

	//ストアID
	private String storeId;

	public String getStoreId() {
		return storeId;
	}

	public void setStoreId(String storeId) {
		this.storeId = storeId;
	}

	/** 
	 * 法人格を取得する
	 *
	 * @param getcachedatafromdbdao　法人格を取得用Dao
	 * @return List　法人格
	 */
	public List getFromDatabase(GetCacheDataFromDBDao getcachedatafromdbdao) {
		
		// 成約件数、金額データを取得する
		List<CropListVO> cropList = getcachedatafromdbdao.getCropList();
		
		return cropList;
	}
}
