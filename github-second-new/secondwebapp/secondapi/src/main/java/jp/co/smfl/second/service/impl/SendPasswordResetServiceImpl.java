package jp.co.smfl.second.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.co.smfl.base.constant.MessageConstant;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.service.impl.BaseBusinessServiceImpl;
import jp.co.smfl.second.dto.SendPasswordResetDto;
import jp.co.smfl.second.dto.SendPasswordResetRequestDto;
import jp.co.smfl.second.dto.SendPasswordResetResponseDto;
import jp.co.smfl.second.mapper.SendPasswordResetMapper;
import jp.co.smfl.second.service.SendPasswordResetService;

@Service
public class SendPasswordResetServiceImpl extends BaseBusinessServiceImpl implements SendPasswordResetService {

	@Autowired
	private SendPasswordResetMapper mapper;

	// ストアユーザ照会
	public SendPasswordResetDto getSerachList(SendPasswordResetDto sendPasswordResetDto) {

		return mapper.getSendPasswordResetVO(sendPasswordResetDto);
	}

	// パスワード再設定依頼メール送信日時を更新
	public int updateSendEmailTime(SendPasswordResetDto sendPasswordResetDto) {
		return mapper.updateSendEmailTime(sendPasswordResetDto);
	}

	public SendPasswordResetMapper getSendPasswordResetDao() {
		return mapper;
	}

	public void setSendPasswordResetDao(SendPasswordResetMapper mapper) {
		this.mapper = mapper;
	}

	// エーラをチェック
	public boolean checkError(SendPasswordResetResponseDto sendpasswordresetvo,
			SendPasswordResetRequestDto sendpasswordresetform) {
		boolean result = true;
		if (sendpasswordresetvo != null) {
			// 20180119 Add by ShanYi for パスワード再設定の時、ユーザーIDのチェック強化 Start
			// S+アカウントは従来Second ID利用できない。
			if ("1".equals(sendpasswordresetvo.getAnkAcars())) {
				addBusinessMessage(MessageConstant.ERR100, SystemConstant.Error_RESEUSER);
				result = false;
				// 20180119 Add by ShanYi for パスワード再設定の時、ユーザーIDのチェック強化 End
			} else if (sendpasswordresetvo.getAnkeMail() != null && !"".equals(sendpasswordresetvo.getAnkeMail())) {
				if (sendpasswordresetvo.getAnkeMail().equalsIgnoreCase(sendpasswordresetform.getReseMail())) {
					result = true;
				} else {
					// 該当ユーザーIDのメールアドレスと入力のメールアドレスが一致しません
					// Mod 2014/06/27 Jiangmq For GEA3 No.36 Start
					// addBusinessMessage(MessageConstant.ERR097, SystemConstant.Error_RESEMAIL);
					addBusinessMessage(MessageConstant.ERR100, SystemConstant.Error_RESEMAIL);
					// Mod 2014/06/27 Jiangmq For GEA3 No.36 End
					result = false;
				}
			} else {
				// Mod 2014/06/27 Jiangmq For GEA3 No.36 Start
				// addBusinessMessage(MessageConstant.ERR099, SystemConstant.Error_RESEMAIL);
				addBusinessMessage(MessageConstant.ERR100, SystemConstant.Error_RESEMAIL);
				// Mod 2014/06/27 Jiangmq For GEA3 No.36 End
				result = false;
			}
		} else {
			// ユーザーIDは存在しません
			// Mod 2014/06/27 Jiangmq For GEA3 No.36 Start
			// addBusinessMessage(MessageConstant.ERR096, SystemConstant.Error_RESEUSER);
			addBusinessMessage(MessageConstant.ERR100, SystemConstant.Error_RESEMAIL);
			// Mod 2014/06/27 Jiangmq For GEA3 No.36 End
			result = false;
		}
		return result;
	}

	// ユーザーIDは存在しません
	public void FailedId() {
		// ユーザーIDは存在しません
		addBusinessMessage(MessageConstant.ERR096, SystemConstant.Error_RESEUSER);
	}

	// メールは存在しません
	public void FailedMail() {
		// メールは存在しません
		addBusinessMessage(MessageConstant.ERR116, SystemConstant.Error_RESEMAIL);
	}

	// メール送信失敗
	public void FailedToSend() {
		// パスワード再設定のメールを送信して、エラーを発生しました
		addBusinessMessage(MessageConstant.ERR098, SystemConstant.Error_RESEMAIL);
	}

}
