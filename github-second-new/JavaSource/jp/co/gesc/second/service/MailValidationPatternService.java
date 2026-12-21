package jp.co.gesc.second.service;

import java.util.List;

import jp.co.gesc.second.valueobject.A002VO;

public interface MailValidationPatternService {
	
	/**
	 * 制御メールアドレスパタン取得
	 */
	public List<String> getMailValidationPattern();
	
}
