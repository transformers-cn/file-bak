package jp.co.gesc.second.cache;

import java.util.ArrayList;
import java.util.List;

import jp.co.gesc.base.cache.CacheCreation;
import jp.co.gesc.base.graph.WinDataData;
import jp.co.gesc.second.dao.GetCacheDataFromDBDao;
import jp.co.gesc.second.valueobject.WinDataVO;


/**
* 
* File Name: WinDataCache.java (成約件数、金額)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/22		liq   　     新規作成
**/
public class WinDataCache extends CacheCreation {

    //ストアID
	private String storeId;
	
	public String getStoreId() {
		return storeId;
	}
	public void setStoreId(String storeId) {
		this.storeId = storeId;
	}

	/**
	 * 成約件数、金額を取得する
	 *
	 * @param getcachedatafromdbdao 成約件数、金額を取得用Dao
	 * @return List　成約件数、金額
	 */
	public List getFromDatabase(GetCacheDataFromDBDao getcachedatafromdbdao) {
		// 成約件数、金額リスト
		List<WinDataData> winDataDataList = new ArrayList<WinDataData>();
		
		// 成約件数、金額グラフのデータを保有するオブジェクト
		WinDataData winDataData = new WinDataData();
		
		// 成約件数、金額データを取得する
		List<WinDataVO> dbList = getcachedatafromdbdao.getWinData(storeId);
		
		// 月(X軸のデータのリスト)
		List<String> xData = new ArrayList<String>();
		
		// 成約件数(Y1軸のデータのリスト)
		List<Double> yData1 = new ArrayList<Double>();
		
		// 成約金額(Y2軸のデータのリスト)
		List<Double> yData2 = new ArrayList<Double>();
		
		// 成約件数、金額データが存在しない場合
		if (dbList == null || dbList.size() == 0){
			// 月(X軸のデータはnull)
			winDataData.setXData(xData);
			
			// 成約件数(Y1軸のデータはnull)
			winDataData.setYData1(yData1);
			
			// 成約金額(Y2軸のデータはnull)
			winDataData.setYData2(yData2);
		}else{

			for(int index = 0;index < dbList.size();index++){

				// 「年月」を取得
				String yearMonth = dbList.get(index).getAnkmonth();
				//「年月」の月を取得
				if(yearMonth.substring(4, 5).equals(String.valueOf('0'))){
					// 月は1-９、最後の1位を取得する
					xData.add(yearMonth.substring(5, 6));
					// 年月」の月を設定する
					winDataData.setXData(xData);
				}else{
					// 月は10-12、2位を取得する
					xData.add(yearMonth.substring(4, 6));
					// 年月」の月を設定する
					winDataData.setXData(xData);
				}
				// 成約件数を設定する
				yData1.add(Double.parseDouble(dbList.get(index).getAnkseiyakucnt()));
				winDataData.setYData1(yData1);

				// 成約金額を設定する
				yData2.add(Double.parseDouble(dbList.get(index).getAnkseiyakukin()));
				winDataData.setYData2(yData2);
			}
	    }
		// 成約件数、金額グラフを設定する
		winDataDataList.add(winDataData);
		return winDataDataList;
	}

}
