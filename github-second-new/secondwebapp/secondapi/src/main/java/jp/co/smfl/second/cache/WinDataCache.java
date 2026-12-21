package jp.co.smfl.second.cache;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.smfl.base.cache.CacheCreation;
import jp.co.smfl.base.graph.WinDataData;
import jp.co.smfl.second.dto.WinDataDto;
import jp.co.smfl.second.mapper.GetCacheDataFromDBMapper;

/**
 * 概要： WinDataCache.java (成約件数、金額)
 * 作成者： wd807033
 * 作成日: 2026/09/16
 * 変更履歴： 
 *   2026/09/16 wd807033 新規作成
 * 
 */
public class WinDataCache extends CacheCreation {

	// サプライヤ本社コード
	private String anksplhonhancd;
	// サプライヤ営業所コード
	private String anksplbuegycd;

	/**
	 * サプライヤ本社コード を取得する
	 */
	public String getAnksplhonhancd() {
		return anksplhonhancd;
	}

	/**
	 * サプライヤ本社コード をセットする
	 */
	public void setAnksplhonhancd(String anksplhonhancd) {
		this.anksplhonhancd = anksplhonhancd;
	}

	/**
	 * サプライヤ営業所コード を取得する
	 */
	public String getAnksplbuegycd() {
		return anksplbuegycd;
	}

	/**
	 * サプライヤ営業所コード をセットする
	 */
	public void setAnksplbuegycd(String anksplbuegycd) {
		this.anksplbuegycd = anksplbuegycd;
	}

	/**
	 * 成約件数、金額を取得する
	 *
	 * @param getCacheDataFromDBMapper 成約件数、金額を取得用Mapper
	 * @return List 成約件数、金額
	 */
	public List<WinDataData> getFromDatabase(GetCacheDataFromDBMapper getCacheDataFromDBMapper) {
		// 成約件数、金額リスト
		List<WinDataData> winDataDataList = new ArrayList<WinDataData>();

		// 成約件数、金額グラフのデータを保有するオブジェクト
		WinDataData winDataData = new WinDataData();

		// 成約件数、金額データを取得する
		Map<String, String> mapParam = new HashMap<>();
		mapParam.put("anksplhonhancd", anksplhonhancd);
		mapParam.put("anksplbuegycd", anksplbuegycd);
		List<WinDataDto> dbList = getCacheDataFromDBMapper.getWinData(mapParam);

		// 月(X軸のデータのリスト)
		List<String> xData = new ArrayList<String>();

		// 成約件数(Y1軸のデータのリスト)
		List<Double> yData1 = new ArrayList<Double>();

		// 成約金額(Y2軸のデータのリスト)
		List<Double> yData2 = new ArrayList<Double>();

		// 成約件数、金額データが存在しない場合
		if (dbList == null || dbList.size() == 0) {
			// 月(X軸のデータはnull)
			winDataData.setXData(xData);

			// 成約件数(Y1軸のデータはnull)
			winDataData.setYData1(yData1);

			// 成約金額(Y2軸のデータはnull)
			winDataData.setYData2(yData2);
		} else {

			for (int index = 0; index < dbList.size(); index++) {

				// 「年月」を取得
				String yearMonth = dbList.get(index).getAnkmonth();
				// 「年月」の月を取得
				if (yearMonth.substring(4, 5).equals(String.valueOf('0'))) {
					// 月は1-９、最後の1位を取得する
					xData.add(yearMonth.substring(5, 6));
					// 年月」の月を設定する
					winDataData.setXData(xData);
				} else {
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
