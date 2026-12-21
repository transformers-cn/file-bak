package jp.co.gesc.base.cache;

import java.util.List;
import jp.co.gesc.second.dao.GetCacheDataFromDBDao;

/**
 * 
 * File Name: CacheCreation.java (DBからデータを抽出)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/12		liq   　     新規作成
**/
public abstract class CacheCreation<T> 
{
	/**
	 * データベースからデータを取得
	 * @return　データベースからの結果リスト
	 */
	public abstract List<T> getFromDatabase(GetCacheDataFromDBDao dao);
	
}