package jp.co.gesc.second.service.impl;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.StoreCodeDao;
import jp.co.gesc.second.service.StoreCodeCheckService;
import jp.co.gesc.second.valueobject.StoreCodeVO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
*
* File Name: StoreCodeCheckServiceImpl.java (ストアコードチェック)
*　　　　 
* Created: 2012/11/15
* Original Author: WangYuanShen(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2012/11/15 22:40:18 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/11/15		WangYuanShen	新規作成
**/
public class StoreCodeCheckServiceImpl extends BaseBusinessServiceImpl implements StoreCodeCheckService {
	
	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	
	private StoreCodeDao storeCodeDao;


	public StoreCodeVO getStoreCodeCount(StoreCodeVO storeCodeVO) {
		storeCodeVO = storeCodeDao.selectStoreCodeVO(storeCodeVO);

		return storeCodeVO;
	}


	public StoreCodeDao getStoreCodeDao() {
		return storeCodeDao;
	}


	public void setStoreCodeDao(StoreCodeDao storeCodeDao) {
		this.storeCodeDao = storeCodeDao;
	}

}
