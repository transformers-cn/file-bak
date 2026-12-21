package jp.co.gesc.second.service.impl;

import java.util.List;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.AccountCheckDao;
import jp.co.gesc.second.service.AccountCheckService;
import jp.co.gesc.second.valueobject.A016WinFormVO;

public class AccountCheckServiceImpl extends BaseBusinessServiceImpl implements AccountCheckService {
	private AccountCheckDao accountCheckDao;
	
	public AccountCheckDao getAccountCheckDao() {
		return accountCheckDao;
	}

	public void setAccountCheckDao(AccountCheckDao accountCheckDao) {
		this.accountCheckDao = accountCheckDao;
	}

	public List getSerachList(A016WinFormVO a016WinFormVO){
		return accountCheckDao.getSerachList(a016WinFormVO);
	}
	
	
}
