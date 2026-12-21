package jp.co.smfl.second.cache;

import java.util.List;

import jp.co.smfl.base.cache.CacheCreation;
import jp.co.smfl.second.dto.CropListDto;
import jp.co.smfl.second.mapper.GetCacheDataFromDBMapper;

/**
 * 概要： CropListCache.java (法人格)
 * 作成者： wd807033
 * 作成日: 2026/09/16
 * 変更履歴： 
 *   2026/09/16 wd807033 新規作成
 * 
 */
public class CropListCache extends CacheCreation {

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
	 * 法人格を取得する
	 *
	 * @param getCacheDataFromDBMapper 法人格を取得用Mapper
	 * @return List 法人格
	 */
	public List<CropListDto> getFromDatabase(GetCacheDataFromDBMapper getCacheDataFromDBMapper) {

		// 成約件数、金額データを取得する
		List<CropListDto> cropList = getCacheDataFromDBMapper.getCropList();

		return cropList;
	}
}
