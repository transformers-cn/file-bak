package jp.co.smfl.second.mapper;

import org.apache.ibatis.annotations.Mapper;

import jp.co.smfl.second.dto.StoreCodeDto;

@Mapper
public interface StoreCodeMapper {
	public StoreCodeDto getSerachStoreCountOld(StoreCodeDto storeCodeDto);
	public StoreCodeDto getSerachStoreCount(String ankSplHonhanCd1, String ankSplBuegyCd1, String ankSplHonhanCd2, String ankSplBuegyCd2);

}
