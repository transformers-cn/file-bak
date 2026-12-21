package jp.co.smfl.second.mapper;

import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

import jp.co.smfl.second.dto.StoreDto;

@Mapper
public interface APICommonMapper {

	public StoreDto getStoreStyles(String storeCode);
	
	public Integer getIpCntSmart(Map param);
	
	// TODO　他のメソッドは対応APIの開発者を実装します。
}
