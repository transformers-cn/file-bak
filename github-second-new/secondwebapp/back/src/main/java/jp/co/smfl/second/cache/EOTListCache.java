package jp.co.smfl.second.cache;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.smfl.base.cache.CacheCreation;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.graph.EOTListData;
import jp.co.smfl.base.util.NumberUtil;
import jp.co.smfl.second.dto.EOTListDto;
import jp.co.smfl.second.mapper.GetCacheDataFromDBMapper;

/**
 * 概要： EOTListCache.java (満了予定契約件数)
 * 作成者： wd807033
 * 作成日: 2026/09/16
 * 変更履歴： 
 *   2026/09/16 wd807033 新規作成
 * 
 */
public class EOTListCache extends CacheCreation {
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
	 * 満了予定契約件数を取得する
	 *
	 * @param getCacheDataFromDBMapper 満了予定契約件数を取得用Mapper
	 * @return List 満了予定契約件数
	 */
	public List<EOTListData> getFromDatabase(GetCacheDataFromDBMapper getCacheDataFromDBMapper) {

		// 満了予定契約件数リスト
		List<EOTListData> eotList = new ArrayList<EOTListData>();

		// グラフのデータを保有するオブジェクト
		EOTListData eotListData = new EOTListData();

		// 「満了予定契約集計情報」を取得する
		Map<String, String> mapParam = new HashMap<>();
		mapParam.put("anksplhonhancd", anksplhonhancd);
		mapParam.put("anksplbuegycd", anksplbuegycd);
		List<EOTListDto> dblist = getCacheDataFromDBMapper.getEOTList(mapParam);

		if (dblist != null && dblist.size() > 0) {

			dblist = resetDblist(dblist);

			for (int index = 0; index < dblist.size(); index++) {
				EOTListDto tempEOTListDto = dblist.get(index);
				if ("0".equals(tempEOTListDto.getAnkyear())) {
					tempEOTListDto.setAnkyear(SystemConstant.SEP_HALFYEAR);
				} else if ("1".equals(tempEOTListDto.getAnkyear())) {
					tempEOTListDto.setAnkyear(SystemConstant.SEP_HALF2ONEYEAR);
				} else if ("2".equals(tempEOTListDto.getAnkyear())) {
					tempEOTListDto.setAnkyear(SystemConstant.SEP_ONE2TWOYEAR);
				} else if ("3".equals(tempEOTListDto.getAnkyear())) {
					tempEOTListDto.setAnkyear(SystemConstant.SEP_TWO2THREEYEAR);
				} else {
					tempEOTListDto.setAnkyear("");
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
		if (dblist == null || dblist.size() == 0) {
			// 年(X軸のデータはnull)
			eotListData.setXData(xData);

			// 一次リース件数(Y1軸のデータはnull)
			eotListData.setYData1(yData1);

			// 再リース件数(Y2軸のデータはnull)
			eotListData.setYData2(yData2);
		} else {

			for (int index = 0; index < dblist.size(); index++) {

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

	// 満了グラフ：時間帯に０件すうもう表示
	private List<EOTListDto> resetDblist(List<EOTListDto> dblist) {

		boolean half = false;
		boolean oneyear = false;
		boolean twoyear = false;
		boolean threeyear = false;
		List<EOTListDto> dblist_re = new ArrayList<EOTListDto>();

		EOTListDto tempEOTListDto_0 = null;
		EOTListDto tempEOTListDto_1 = null;
		EOTListDto tempEOTListDto_2 = null;
		EOTListDto tempEOTListDto_3 = null;

		if (dblist != null && dblist.size() > 0) {
			for (int index = 0; index < dblist.size(); index++) {
				EOTListDto tempEOTListDto = dblist.get(index);

				if ("0".equals(tempEOTListDto.getAnkyear())) {
					half = true;
				}
				if ("1".equals(tempEOTListDto.getAnkyear())) {
					oneyear = true;
				}
				if ("2".equals(tempEOTListDto.getAnkyear())) {
					twoyear = true;
				}
				if ("3".equals(tempEOTListDto.getAnkyear())) {
					threeyear = true;
				}
			}
		}

		if (!half) {
			EOTListDto ELDto_h = new EOTListDto();
			ELDto_h.setAnkyear("0");
			ELDto_h.setOneankmanriocount("0");
			ELDto_h.setTwoankmanriocount("0");
			dblist.add(ELDto_h);
		}
		if (!oneyear) {
			EOTListDto ELDto_h = new EOTListDto();
			ELDto_h.setAnkyear("1");
			ELDto_h.setOneankmanriocount("0");
			ELDto_h.setTwoankmanriocount("0");
			dblist.add(ELDto_h);
		}
		if (!twoyear) {
			EOTListDto ELDto_h = new EOTListDto();
			ELDto_h.setAnkyear("2");
			ELDto_h.setOneankmanriocount("0");
			ELDto_h.setTwoankmanriocount("0");
			dblist.add(ELDto_h);
		}
		if (!threeyear) {
			EOTListDto ELDto_h = new EOTListDto();
			ELDto_h.setAnkyear("3");
			ELDto_h.setOneankmanriocount("0");
			ELDto_h.setTwoankmanriocount("0");
			dblist.add(ELDto_h);
		}

		for (int index = 0; index < dblist.size(); index++) {
			EOTListDto tempEOTListDto = dblist.get(index);

			if ("0".equals(tempEOTListDto.getAnkyear())) {
				tempEOTListDto_0 = tempEOTListDto;
			}
			if ("1".equals(tempEOTListDto.getAnkyear())) {
				tempEOTListDto_1 = tempEOTListDto;
			}
			if ("2".equals(tempEOTListDto.getAnkyear())) {
				tempEOTListDto_2 = tempEOTListDto;
			}
			if ("3".equals(tempEOTListDto.getAnkyear())) {
				tempEOTListDto_3 = tempEOTListDto;
			}
		}

		dblist_re.add(0, tempEOTListDto_0);
		dblist_re.add(1, tempEOTListDto_1);
		dblist_re.add(2, tempEOTListDto_2);
		dblist_re.add(3, tempEOTListDto_3);

		return dblist_re;

	}

}
