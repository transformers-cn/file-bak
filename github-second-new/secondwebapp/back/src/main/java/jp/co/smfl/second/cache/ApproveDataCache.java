package jp.co.smfl.second.cache;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.smfl.base.cache.CacheCreation;
import jp.co.smfl.base.graph.ApproveDataData;
import jp.co.smfl.second.dto.ApproveDataDto;
import jp.co.smfl.second.mapper.GetCacheDataFromDBMapper;

/**
 * 概要： ApproveDataCache.java (申込件数・承認率)
 * 作成者： wd807033
 * 作成日: 2026/09/16
 * 変更履歴： 
 *   2026/09/16 wd807033 新規作成
 * 
 */
public class ApproveDataCache extends CacheCreation {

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
	 * 申込件数・承認率を取得する
	 *
	 * @param getCacheDataFromDBMapper 申込件数・承認率を取得用Mapper
	 * @return List 申込件数・承認率
	 */
	public List<ApproveDataData> getFromDatabase(GetCacheDataFromDBMapper getCacheDataFromDBMapper) {

		// 申込件数・承認率リスト
		List<ApproveDataData> approveDataList = new ArrayList<ApproveDataData>();

		// グラフのデータを保有するオブジェクト
		ApproveDataData approveDataData = new ApproveDataData();

		// 「申込件数・金額・承認率」集計情報を取得する
		Map<String, String> mapParam = new HashMap<>();
		mapParam.put("anksplhonhancd", anksplhonhancd);
		mapParam.put("anksplbuegycd", anksplbuegycd);
		List<ApproveDataDto> dbList = getCacheDataFromDBMapper.getApproveData(mapParam);

		// 年月(X軸のデータリスト)
		List<String> xData = new ArrayList<String>();

		// 申込件数(Y1軸のデータリスト)
		List<Double> yData1 = new ArrayList<Double>();

		// 承認率(Y2軸のデータリスト)
		List<Double> yData2 = new ArrayList<Double>();

		// 申込件数・承認率データが存在しない場合
		if (dbList == null || dbList.size() == 0) {
			// X軸のデータはnull(年月)
			approveDataData.setXData(xData);

			// Y1軸のデータはnull(申込件数)
			approveDataData.setYData1(yData1);

			// Y2軸のデータはnull(承認率)
			approveDataData.setYData2(yData2);
		} else {

			for (int index = 0; index < dbList.size(); index++) {

				// 年月を取得する
				String yearMonth = dbList.get(index).getAnkmonth();
				// 「年月」の月を取得する
				if (yearMonth.substring(4, 5).equals(String.valueOf('0'))) {
					// 月は1-９、最後の1位を取得する
					xData.add(yearMonth.substring(5, 6));
					// 「年月」の月を設定する
					approveDataData.setXData(xData);
				} else {
					// 月は10-12、2位を取得する
					xData.add(yearMonth.substring(4, 6));
					// 「年月」の月を設定する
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
