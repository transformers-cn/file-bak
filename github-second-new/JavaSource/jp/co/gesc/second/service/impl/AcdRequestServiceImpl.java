package jp.co.gesc.second.service.impl;


import java.util.List;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.AcdRequestDao;
import jp.co.gesc.second.service.AcdRequestService;
import jp.co.gesc.second.valueobject.AcdRequestVO;

public class AcdRequestServiceImpl extends BaseBusinessServiceImpl implements AcdRequestService {
	
	private AcdRequestDao acdRequestDao;
	
	public AcdRequestDao getAcdRequestDao() {
		return acdRequestDao;
	}

	public void setAcdRequestDao(AcdRequestDao acdRequestDao) {
		this.acdRequestDao = acdRequestDao;
	}

	@Override
	public List<AcdRequestVO> getTargetDataFromSecondRequestTable(AcdRequestVO acdRequestVO) {
		return acdRequestDao.getTargetDataFromSecondRequestTable(acdRequestVO);
	}

	@Override
	public void insertIntoSecondRequestTable(AcdRequestVO acdRequestVO) {
		
		acdRequestDao.insertIntoSecondRequestTable(acdRequestVO);
	}

	@Override
	public void setRequestStatus(AcdRequestVO acdRequestVO) {
		acdRequestDao.setRequestStatus(acdRequestVO);
	}
	
	@Override
	public void insertIntoAcdRequestTable(AcdRequestVO acdRequestVO) {
		acdRequestVO.setRequestStatus("COPY");
		setRequestStatus(acdRequestVO);
		acdRequestDao.insertIntoAcdRequestTable(acdRequestVO);
	}

}
