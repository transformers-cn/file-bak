package jp.co.smfl.second.service;

import jp.co.smfl.second.dto.StoreCodeDto;

public interface StoreCodeCheckService {
	public  StoreCodeDto getStoreCodeCount(StoreCodeDto storeCodeVO);
	public StoreCodeDto getStoreCodeCount(
			String ankSplHonhanCd1, 
			String ankSplBuegyCd1, 
			String ankSplHonhanCd2, 
			String ankSplBuegyCd2);
	
}
