package jp.co.smfl.second.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import jp.co.smfl.second.dto.SSOUserDto;
import jp.co.smfl.second.dto.SendPasswordResetDto;
import jp.co.smfl.second.dto.StoreInfoDto;
import jp.co.smfl.second.dto.UserInfoDto;

/**
 * 現行ソース：　APIAccountDao.java
 * 新ソース：　APIAccountMapper.java
 */
@Mapper
public interface APIAccountMapper {

	public SSOUserDto getUserInfoBySSO(String ssoId);
	
	public UserInfoDto getUserInfoById(String userId);
	
	public StoreInfoDto getStoreInfoById(String storeCode);
	
	// ユーザーID検索
	public List<String> getUserIdListByMail(String mail);
	
	//　ストアユーザ照会
	public SendPasswordResetDto getSendPasswordResetsm(SendPasswordResetDto sendPasswordResetDto);
	
	// TODO　他のメソッドは対応APIの開発者を実装します。
}
