package jp.co.smfl.second.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import jp.co.smfl.second.dto.UN1M058Dto;

@Mapper
public interface Un1m058Mapper {
	
	public String getIpDetail(List<String> tableNameList);

	public String getIpCnt(UN1M058Dto un1m058Dto);

}
