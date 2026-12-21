package jp.co.gesc.second.cache;

import java.util.ArrayList;
import java.util.List;

import jp.co.gesc.base.cache.CacheCreation;
import jp.co.gesc.base.graph.ApproveDataData;
import jp.co.gesc.second.dao.GetCacheDataFromDBDao;
import jp.co.gesc.second.valueobject.ApproveDataVO;

/**
 * 
 * File Name: ApproveDataCache.java (申込件数・承認率)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/21		liq   　     新規作成
**/
public class ApproveDataCache extends CacheCreation {

	//ストアID
	private String storeId;
	
	public String getStoreId() {
		return storeId;
	}
	public void setStoreId(String storeId) {
		this.storeId = storeId;
	}

	/**
	 * 申込件数・承認率を取得する
	 *
	 * @param getcachedatafromdbdao　申込件数・承認率を取得用Dao
	 * @return List　申込件数・承認率
	 */
	public List getFromDatabase(GetCacheDataFromDBDao getcachedatafromdbdao) {
		
		// 申込件数・承認率リスト
		List<ApproveDataData> approveDataList = new ArrayList<ApproveDataData>();
		
		// グラフのデータを保有するオブジェクト
		ApproveDataData approveDataData = new ApproveDataData();
		
		//「申込件数・金額・承認率」集計情報を取得する
		List<ApproveDataVO> dbList = getcachedatafromdbdao.getApproveData(storeId);
		
		// 年月(X軸のデータリスト)
		List<String> xData = new ArrayList<String>();
		
		// 申込件数(Y1軸のデータリスト)
		List<Double> yData1 = new ArrayList<Double>();
		
		// 承認率(Y2軸のデータリスト)
		List<Double> yData2 = new ArrayList<Double>();
		
		// 申込件数・承認率データが存在しない場合
		if (dbList == null || dbList.size() == 0){
			// X軸のデータはnull(年月)
			approveDataData.setXData(xData);
			
			// Y1軸のデータはnull(申込件数)
			approveDataData.setYData1(yData1);
			
			// Y2軸のデータはnull(承認率)
			approveDataData.setYData2(yData2);
		}else{

			for(int index = 0;index < dbList.size();index++){

				 // 年月を取得する
				String yearMonth = dbList.get(index).getAnkmonth();
				//「年月」の月を取得する
				if(yearMonth.substring(4, 5).equals(String.valueOf('0'))){
					// 月は1-９、最後の1位を取得する
					xData.add(yearMonth.substring(5, 6));
					// 「年月」の月を設定する
					approveDataData.setXData(xData);
				}else{
					// 月は10-12、2位を取得する
					xData.add(yearMonth.substring(4, 6));
					//「年月」の月を設定する
					approveDataData.setXData(xData);				
				}
				// 申込件数を設定する
				yData1.add(Double.parseDouble(dbList.get(index).getAnkmousikomicnt()));
				approveDataData.setYData1(yData1);

				// 承認率を設定する
				yData2.add(Double.parseDouble(dbList.get(index).getAnksionincnt()));
				approveDataData.setYData2(yData2);
			}
	    }
		// 取得されたデータを申込件数・承認率グラフで設定する
		approveDataList.add(approveDataData);
		return approveDataList;
	}	
}
