package jp.co.gesc.second.service.impl;

import java.util.List;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.WinformSsoidDao;
import jp.co.gesc.second.service.WinformSsoidService;

public class WinformSsoidServiceImpl extends BaseBusinessServiceImpl implements WinformSsoidService {


	private WinformSsoidDao winformSsoidDao;

	public WinformSsoidDao getWinformSsoidDao() {
		return winformSsoidDao;
	}


	public void setWinformSsoidDao(WinformSsoidDao winformSsoidDao) {
		this.winformSsoidDao = winformSsoidDao;
	}

	public List getWinformSsoidList() {
		return winformSsoidDao.getWinformSsoidList();
	}
	
}
