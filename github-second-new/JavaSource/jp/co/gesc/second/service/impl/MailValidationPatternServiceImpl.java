package jp.co.gesc.second.service.impl;

import java.util.List;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.MailValidationPatternDao;
import jp.co.gesc.second.service.MailValidationPatternService;

public class MailValidationPatternServiceImpl extends BaseBusinessServiceImpl implements MailValidationPatternService {

	private MailValidationPatternDao mailValidationPatternDao;

	public MailValidationPatternDao getMailValidationPatternDao() {
		return mailValidationPatternDao;
	}

	public void setMailValidationPatternDao(
			MailValidationPatternDao mailValidationPatternDao) {
		this.mailValidationPatternDao = mailValidationPatternDao;
	}

	@Override
	public List<String> getMailValidationPattern() {
		List<String> mailValidationPattern = mailValidationPatternDao.getMailValidationPattern();
		return mailValidationPattern;
	}
	
}
