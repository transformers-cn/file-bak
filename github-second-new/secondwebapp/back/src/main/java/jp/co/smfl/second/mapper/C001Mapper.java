package jp.co.smfl.second.mapper;

import org.apache.ibatis.annotations.Mapper;

import jp.co.smfl.second.dto.C001ResponseDto;

/**
 * 概要： C001Mapper.java (SSO検索)
 * 作成者： wd807033
 * 作成日: 2026/09/24
 * 変更履歴： 
 *   2026/09/24 wd807033 新規作成
 * 
 */
@Mapper
public interface C001Mapper {

	/**
	 * SSOID、ユーザーIDの情報を取得する
	 */
	C001ResponseDto getSerachSsoidVO(C001ResponseDto sedC001SsoidDto);

}
