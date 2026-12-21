package jp.co.smfl.second.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import jp.co.smfl.second.dto.C002Dto;

/**
 * 概要： C002Mapper.java (社員ログイン)
 * 作成者： wd807033
 * 作成日: 2026/10/15
 * 変更履歴： 
 *   2026/10/15 wd807033 新規作成
 * 
 */
@Mapper
public interface C002Mapper {
	
	/**
	 * ストアマスタの情報を取得する
	 */
	List<C002Dto> getQueryListC002(C002Dto c002Dto);
	
	/**
	 * ストアマスタの情報を検索する
	 */
	List<C002Dto> getSearchListC002(C002Dto c002Dto, int i, int intMaxItems);
	
	/**
	 * SAM用ストアマスタの情報を検索する
	 */
	List<C002Dto> getSearchListStoreForSAM(C002Dto c002Dto, int i, int intMaxItems);
	
	
}