package jp.co.smfl.second.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import jp.co.smfl.second.dto.A026Dto01;

/**
 * 概要： A026Mapper.java (ＷＥＢ申込(ご担当者情報確認)Mapper実装)
 * 作成者： wd807033
 * 作成日: 2026/10/15
 * 変更履歴： 
 *   2026/10/15 wd807033 新規作成
 * 
 */
@Mapper
public interface A026Mapper {

	A026Dto01 getUserInfoA026(A026Dto01 a026Dto01);

	List<A026Dto01> getAnkyoshionA026(A026Dto01 a026Dto01);

	List<A026Dto01> getAutoComListA026(A026Dto01 a026Dto01);

	List<A026Dto01> getAutoComListSalesA026(A026Dto01 a026Dto01);

}