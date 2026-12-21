package jp.co.gesc.second.dao;

import java.util.List;

import jp.co.gesc.second.valueobject.A002VO;

public interface MailValidationPatternDao {
	
	/**
	 * 制御メールアドレスパタン取得
	 */
	public List<String> getMailValidationPattern();
	
}
