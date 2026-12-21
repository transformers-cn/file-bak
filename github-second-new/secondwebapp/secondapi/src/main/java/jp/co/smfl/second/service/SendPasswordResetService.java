package jp.co.smfl.second.service;

import jp.co.smfl.second.dto.SendPasswordResetDto;
import jp.co.smfl.second.dto.SendPasswordResetRequestDto;
import jp.co.smfl.second.dto.SendPasswordResetResponseDto;

public interface SendPasswordResetService {
	
	//　ストアユーザ照会
	public SendPasswordResetDto getSerachList(SendPasswordResetDto sendPasswordResetDto);
	
	//  エーラをチェック
	public boolean checkError(SendPasswordResetResponseDto sendpasswordresetvo, SendPasswordResetRequestDto sendpasswordresetform);
	
	//　パスワード再設定依頼メール送信日時を更新
	public int updateSendEmailTime(SendPasswordResetDto sendPasswordResetDto);
	
	// メール送信失敗
	public void FailedToSend();
	
	//ユーザーIDは存在しません
	public void FailedId();
	
	// メールは存在しません
	public void FailedMail();

}
