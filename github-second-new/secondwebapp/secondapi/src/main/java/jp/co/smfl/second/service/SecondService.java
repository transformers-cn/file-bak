package jp.co.smfl.second.service;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jp.co.smfl.second.dto.CropListDto;
import jp.co.smfl.second.dto.GuideInfoDto;
import jp.co.smfl.second.dto.SecondDto;

/**
 * 概要： SecondService.java (閉塞処理インタフェース)
 * 作成者： wd807033
 * 作成日: 2026/09/16
 * 変更履歴： 
 *   2026/09/16 wd807033 新規作成
 * 
 */
public interface SecondService {

	// テーブル情報照会
	public List<SecondDto> getSerachList(List<String> tableNameList);

	//
	public int IsDBEnale(List<String> tableNameString);

	/**
	 * ログインの場合、データを取得した、CACHEへ保存する
	 * 
	 * @param anksplhonhancd サプライヤ本社コード
	 * @param anksplbuegycd  サプライヤ営業所コード
	 * @param userId         ユーザーID
	 */
	public void getCacheDataFromDB(String anksplhonhancd, String anksplbuegycd, String searchFlg);

	/**
	 * 日本GEからの案内情報を取得する
	 * 
	 * @param anksplhonhancd サプライヤ本社コード
	 * @param anksplbuegycd  サプライヤ営業所コード
	 * @return guideInfoDto 案内情報
	 */
	public GuideInfoDto getGuideInfo(String anksplhonhancd, String anksplbuegycd);

	/**
	 * ログインの場合、法人格のデータを取得した、CACHEへ保存する
	 * 
	 * @param anksplhonhancd サプライヤ本社コード
	 * @param anksplbuegycd  サプライヤ営業所コード
	 * @param userId         ユーザーID
	 */
	public void getCropCacheDataFromDB(String anksplhonhancd, String anksplbuegycd, String userId);

	/**
	 * 満了予定契約を取得する
	 *
	 * @param anksplhonhancd サプライヤ本社コード
	 * @param anksplbuegycd  サプライヤ営業所コード
	 * @return List 満了予定契約
	 */
	public List<CropListDto> getCropList(String anksplhonhancd, String anksplbuegycd);

	public String getAlertMailTo();

	/**
	 * IPアドレスを取得する。
	 * 
	 * @param request
	 * @return IPアドレス
	 */
	public String getIpAddr(HttpServletRequest request);

}
