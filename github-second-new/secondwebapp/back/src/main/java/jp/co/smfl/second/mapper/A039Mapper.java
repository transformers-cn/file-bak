package jp.co.smfl.second.mapper;

import org.apache.ibatis.annotations.Mapper;

import jp.co.smfl.second.dto.UN1M058Dto;

@Mapper
public interface A039Mapper {

	/**
	 * IPチェック要否判断。
	 * @param un1m058vo
	 * @return count>1 true 
	 * 		   count=0 false
	 */
	public String getIPCneckKbn(UN1M058Dto un1m058vo);
}
