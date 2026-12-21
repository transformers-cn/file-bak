package jp.co.smfl.base.mapper;

import org.apache.ibatis.annotations.Mapper;

import jp.co.smfl.base.dto.LogCommandDto;

/**
 * 概要： LogCommandMapper.java (logのMapperインタフェーズ)
 * 作成者： wd807033
 * 作成日: 2026/09/18
 * 変更履歴： 
 *   2026/09/18 wd807033 新規作成
 * 
 */
@Mapper
public interface LogCommandMapper {

	/**
	 * 宣言を行う
	 */
	int insertLog(LogCommandDto logDto);

	/**
	 * 宣言を行う
	 */
	int updateLog(LogCommandDto logDto);

	int updateLogByLogId(LogCommandDto logDto);

	int updateLoginEndTimeByLogId(LogCommandDto logDto);

	Object getLogId(LogCommandDto logDto);

}
