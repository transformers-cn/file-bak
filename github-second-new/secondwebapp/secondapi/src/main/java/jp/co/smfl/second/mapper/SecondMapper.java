package jp.co.smfl.second.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import jp.co.smfl.second.dto.GuideInfoDto;
import jp.co.smfl.second.dto.SecondDto;

/**
 * 概要： SecondMapper.java (担当者照会Mapperインタフェース)
 * 作成者： wd807033
 * 作成日: 2026/09/16
 * 変更履歴： 
 *   2026/09/16 wd807033 新規作成
 * 
 */
@Mapper
public interface SecondMapper {

	// 担当者情報照会
	List<SecondDto> getSerachListIsDBEnable(List<String> tableNameList);

	/**
	 * 日本GEからの案内情報を取得する
	 * 
	 * @param anksplhonhancd サプライヤ本社コード
	 * @param anksplbuegycd  サプライヤ営業所コード
	 * @return guideInfoDto 案内情報
	 */
	GuideInfoDto getGuideInfo(String anksplhonhancd, String anksplbuegycd);

}
