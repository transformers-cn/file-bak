package jp.co.smfl.second.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import jp.co.smfl.second.dto.A027Dto01;

/**
 * 概要： HowuJinKakuUtilMapper.java(法人格チェック用Mapperインタフェース)
 * 作成者： wd807033
 * 作成日: 2026/09/22
 * 変更履歴： 
 *   2026/09/22 wd807033 新規作成
 * 
 */
@Mapper
public interface HowuJinKakuUtilMapper {

	/**
	 * <p>
	 * 法人呼称によって法人呼称を探します
	 * </p>
	 * 
	 * @param a027vo01
	 * @return List
	 */
	List<A027Dto01> getKnjCodeName();

	/**
	 * <p>
	 * 法人名カナを探します
	 * </p>
	 * 
	 * @param a027vo01
	 * @return List
	 */
	List<A027Dto01> getKanaNameA027();

}