package jp.co.smfl.second.mapper;

import org.apache.ibatis.annotations.Mapper;

import jp.co.smfl.second.dto.UpdateDateDto;

/**
 * 概要： UpdateDateMapper.java (更新日付Mapperインタフェース)
 * 作成者： wd807033
 * 作成日: 2026/10/15
 * 変更履歴： 
 *   2026/10/15 wd807033 新規作成
 * 
 */
@Mapper
public interface UpdateDateMapper {
	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param ankTblKsnymd
	 * @return String
	 */
	UpdateDateDto getAnkTblKsnymdList(String ankTblKsnymd);

}
