package jp.co.smfl.second.mapper;

import org.apache.ibatis.annotations.Mapper;

import jp.co.smfl.second.dto.SendPasswordResetDto;

@Mapper
public interface SendPasswordResetMapper {

	// ストアユーザ照会
	public SendPasswordResetDto getSendPasswordResetVO(SendPasswordResetDto sendPasswordResetDto);

	// パスワード再設定依頼メール送信日時を更新
	public int updateSendEmailTime(SendPasswordResetDto sendPasswordResetDto);
	
}
