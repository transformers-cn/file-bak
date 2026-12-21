package jp.co.gesc.second.service.impl;

import java.util.List;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.A014Dao;
import jp.co.gesc.second.dao.GetSearchUserInfoDao;
import jp.co.gesc.second.service.GetSearchUserInfoService;
import jp.co.gesc.second.valueobject.GetSearchUserInfoVO;

public class GetSearchUserInfoServiceImpl extends BaseBusinessServiceImpl implements GetSearchUserInfoService {

	private GetSearchUserInfoDao getSearchUserInfoDao;
	
	public List getSerachList(GetSearchUserInfoVO getSearchUserInfoVO) {
		
		return getSearchUserInfoDao.getSerachList(getSearchUserInfoVO);
	}
	
	public GetSearchUserInfoDao getGetSearchUserInfoDao() {
		return getSearchUserInfoDao;
	}
	public void setGetSearchUserInfoDao(GetSearchUserInfoDao getSearchUserInfoDao) {
		this.getSearchUserInfoDao = getSearchUserInfoDao;
	}
}
