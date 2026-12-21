package jp.co.gesc.second.service.impl;

import java.util.List;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.MSDetListSelectDao;
import jp.co.gesc.second.service.MSDetListSelectService;
import jp.co.gesc.second.valueobject.MSReferenceVO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
* Classification: GE Confidential
* File Name: MSDetListSelectServiceImpl.java (明細選択サービス実装)
*　　　　 
* Created: 2008/8/6
* Original Author: Zhang Nianwen(DHC)
*
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:46:18 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/8/6		Zhang Nianwen	新規作成
**/

public class MSDetListSelectServiceImpl extends BaseBusinessServiceImpl implements MSDetListSelectService{
	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());

	/** 明細選択DAO */
	private MSDetListSelectDao detListSelectDao;

	/**
	 * 明細選択DAOの取得
	 * @return MSDetListSelectDao
	 */
	public MSDetListSelectDao getDetListSelectDao() {
		return detListSelectDao;
	}

	/**
	 * 明細選択DAOの設定
	 * @param detListSelectDao
	 */
	public void setDetListSelectDao(MSDetListSelectDao detListSelectDao) {
		this.detListSelectDao = detListSelectDao;
	}

	/**
	 * 明細選択情報の取得
	 * @param referenceVO		携帯照会マスタVO
	 * @return List				明細選択情報
	 */
	public List getMSDetListSeleInfo(MSReferenceVO referenceVO) {
		return detListSelectDao.getMSDetListSeleInfo(referenceVO);
	}
}