package jp.co.smfl.second.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import jp.co.smfl.second.dto.ApproveDataDto;
import jp.co.smfl.second.dto.CropListDto;
import jp.co.smfl.second.dto.EOTGridListDto;
import jp.co.smfl.second.dto.EOTListDto;
import jp.co.smfl.second.dto.WinDataDto;

/**
 * 概要： GetCacheDataFromDBMapper.java (DBからデータを抽出)
 * 作成者： wd807033
 * 作成日: 2026/09/16
 * 変更履歴： 
 *   2026/09/16 wd807033 新規作成
 * 
 */
@Mapper
public interface GetCacheDataFromDBMapper {

	/**
	 * 満了予定契約集計情報を取得する
	 *
	 * @param anksplhonhancd サプライヤ本社コード
	 * @param anksplbuegycd  サプライヤ営業所コード
	 * @return List 満了予定契約集計情報
	 */
	List<EOTListDto> getEOTList(Map<String, String> mapParam);

	/**
	 * 申込件数・承認率を取得する
	 *
	 * @param anksplhonhancd サプライヤ本社コード
	 * @param anksplbuegycd  サプライヤ営業所コード
	 * @return List 申込件数・承認率
	 */
	List<ApproveDataDto> getApproveData(Map<String, String> mapParam);

	/**
	 * 成約件数、金額を取得する
	 *
	 * @param anksplhonhancd サプライヤ本社コード
	 * @param anksplbuegycd  サプライヤ営業所コード
	 * @return List 成約件数、金額
	 */
	List<WinDataDto> getWinData(Map<String, String> mapParam);

	/**
	 * 契約/物件情報リストを取得する
	 * 
	 * @param anksplhonhancd サプライヤ本社コード
	 * @param anksplbuegycd  サプライヤ営業所コード
	 * @return List 契約/物件情報リスト
	 */
	List<EOTGridListDto> getEOTGridKeiyakuList(Map<String, String> mapParam);

	List<EOTGridListDto> getEOTGridKeiyakuListGE(Map<String, String> mapParam);

	/**
	 * 法人格リストを取得する
	 * 
	 * @return List 法人格リスト
	 */
	List<CropListDto> getCropList();

	// ITOから、契約番号でITO機種コ－ドを取得します
	EOTGridListDto getitoModelCdByContractCd(@Param("contractCd") String contractCd);

}
