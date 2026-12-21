package jp.co.gesc.second.dao.impl;

import java.util.List;

import jp.co.gesc.second.dao.MailValidationPatternDao;
import jp.co.gesc.second.dao.WinformSsoidDao;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

public class MailValidationPatternDaoImpl extends SqlMapClientDaoSupport implements MailValidationPatternDao {

	/**
	 * 制御メールアドレスパタン取得
	 */
	@Override
	public List<String> getMailValidationPattern() {
		List<String> mailValidationPatternList = getSqlMapClientTemplate().queryForList("getMailValidationPatternList", null);
		return mailValidationPatternList;
	}

}
