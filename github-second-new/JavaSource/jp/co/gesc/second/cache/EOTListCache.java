package jp.co.gesc.second.cache;

import java.util.ArrayList;
import java.util.List;

import jp.co.gesc.base.cache.CacheCreation;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.graph.EOTListData;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.second.dao.GetCacheDataFromDBDao;
import jp.co.gesc.second.valueobject.EOTListVO;

/**
 * 
 * File Name: EOTListCache.java (満了予定契約件数)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/12		liq   　     新規作成
**/
public class EOTListCache extends CacheCreation {

	// ストアID
	private String storeId;

	/**
	 * 満了予定契約件数を取得する
	 *
	 * @param getcachedatafromdbdao　満了予定契約件数を取得用Dao
	 * @return List　満了予定契約件数
	 */
	public List getFromDatabase(GetCacheDataFromDBDao getcachedatafromdbdao) {
		
		// 満了予定契約件数リスト
		List<EOTListData> eotList = new ArrayList<EOTListData>();
		
		// グラフのデータを保有するオブジェクト
		EOTListData eotListData = new EOTListData();
		
		//「満了予定契約集計情報」を取得する
		List<EOTListVO> dblist = getcachedatafromdbdao.getEOTList(storeId);
		
		
		if (dblist != null && dblist.size() > 0) {
			
			dblist = resetDblist(dblist);
			
			for (int index = 0; index < dblist.size(); index++) {
				EOTListVO tempEOTListVO = dblist.get(index);
				if ("0".equals(tempEOTListVO.getAnkyear())) {
					tempEOTListVO.setAnkyear(SystemConstant.SEP_HALFYEAR);
				} else if ("1".equals(tempEOTListVO.getAnkyear())) {
					tempEOTListVO.setAnkyear(SystemConstant.SEP_HALF2ONEYEAR);
				} else if ("2".equals(tempEOTListVO.getAnkyear())) {
					tempEOTListVO.setAnkyear(SystemConstant.SEP_ONE2TWOYEAR);
				} else if ("3".equals(tempEOTListVO.getAnkyear())) {
					tempEOTListVO.setAnkyear(SystemConstant.SEP_TWO2THREEYEAR);
				} else {
					tempEOTListVO.setAnkyear("");
				}
			}
		}
		
		// 年(X軸のデータのリスト)
		List<String> xData = new ArrayList<String>();
		
		// 一次リース件数(Y1軸のデータのリスト)
		List<Double> yData1 = new ArrayList<Double>();
		
		// 再リース件数(Y2軸のデータのリスト)
		List<Double> yData2 = new ArrayList<Double>();
		
		// データが存在しない場合
		if (dblist == null || dblist.size() == 0){
			// 年(X軸のデータはnull)
			eotListData.setXData(xData);
			
			// 一次リース件数(Y1軸のデータはnull)
			eotListData.setYData1(yData1);
			
			// 再リース件数(Y2軸のデータはnull)
			eotListData.setYData2(yData2);
		}else{

			for(int index = 0;index < dblist.size();index++){
				
				 // 年を設定する
				xData.add(dblist.get(index).getAnkyear());
				eotListData.setXData(xData);
				
				// 一次リース件数を設定する
				yData1.add(NumberUtil.toDouble(dblist.get(index).getOneankmanriocount()));
				eotListData.setYData1(yData1);
				
				// 再リース件数を設定する
				yData2.add(NumberUtil.toDouble(dblist.get(index).getTwoankmanriocount()));
				eotListData.setYData2(yData2);
			}
		}
		// 満了予定契約件数グラフを設定する
		eotList.add(eotListData);
		return eotList;
	}
	
	//満了グラフ：時間帯に０件すうもう表示
	private List resetDblist(List<EOTListVO> dblist){
		
		boolean half = false;
		boolean oneyear = false;
		boolean twoyear = false;
		boolean threeyear = false;
		List<EOTListVO> dblist_re = new ArrayList<EOTListVO>();
		
		EOTListVO tempEOTListVO_0 = null;
		EOTListVO tempEOTListVO_1 = null;
		EOTListVO tempEOTListVO_2 = null;
		EOTListVO tempEOTListVO_3 = null;
		
		if (dblist != null && dblist.size() > 0) {
			for (int index = 0; index < dblist.size(); index++) {
				EOTListVO tempEOTListVO = dblist.get(index);
				
				if ("0".equals(tempEOTListVO.getAnkyear())) {
					half = true;
				}
				if ("1".equals(tempEOTListVO.getAnkyear())) {
					oneyear = true;
				}
				if ("2".equals(tempEOTListVO.getAnkyear())) {
					twoyear = true;
				}
				if ("3".equals(tempEOTListVO.getAnkyear())) {
					threeyear = true;
				}
			}
		}
		
		if (!half) {
			EOTListVO ELVO_h = new EOTListVO();
			ELVO_h.setAnkyear("0");
			ELVO_h.setOneankmanriocount("0");
			ELVO_h.setTwoankmanriocount("0");
			dblist.add(ELVO_h);
		}
		if (!oneyear) {
			EOTListVO ELVO_h = new EOTListVO();
			ELVO_h.setAnkyear("1");
			ELVO_h.setOneankmanriocount("0");
			ELVO_h.setTwoankmanriocount("0");
			dblist.add(ELVO_h);
		}
		if (!twoyear) {
			EOTListVO ELVO_h = new EOTListVO();
			ELVO_h.setAnkyear("2");
			ELVO_h.setOneankmanriocount("0");
			ELVO_h.setTwoankmanriocount("0");
			dblist.add(ELVO_h);
		}
		if (!threeyear) {
			EOTListVO ELVO_h = new EOTListVO();
			ELVO_h.setAnkyear("3");
			ELVO_h.setOneankmanriocount("0");
			ELVO_h.setTwoankmanriocount("0");
			dblist.add(ELVO_h);
		}
		
		for (int index = 0; index < dblist.size(); index++) {
			EOTListVO tempEOTListVO = dblist.get(index);
			
			if ("0".equals(tempEOTListVO.getAnkyear())) {
				tempEOTListVO_0 = tempEOTListVO;
			}
			if ("1".equals(tempEOTListVO.getAnkyear())) {
				tempEOTListVO_1 = tempEOTListVO;
			}
			if ("2".equals(tempEOTListVO.getAnkyear())) {
				tempEOTListVO_2 = tempEOTListVO;
			}
			if ("3".equals(tempEOTListVO.getAnkyear())) {
				tempEOTListVO_3 = tempEOTListVO;
			}
		}
		
		dblist_re.add(0,tempEOTListVO_0);
		dblist_re.add(1,tempEOTListVO_1);
		dblist_re.add(2,tempEOTListVO_2);
		dblist_re.add(3,tempEOTListVO_3);
		
		return dblist_re;
		
	}
	
	
	public String getStoreId() {
		return storeId;
	}
	public void setStoreId(String storeId) {
		this.storeId = storeId;
	}

}
