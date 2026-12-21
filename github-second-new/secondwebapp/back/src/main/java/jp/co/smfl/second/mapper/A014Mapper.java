package jp.co.smfl.second.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import jp.co.smfl.second.dto.A014Dto;


@Mapper
public interface A014Mapper {
	// 担当者情報照会
	List<A014Dto> getSerachListA(A014Dto a014Dto);
}
