package jp.co.gesc.second.service.impl;

import java.util.List;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.MSDetailsDao;
import jp.co.gesc.second.service.MSDetailsService;
import jp.co.gesc.second.valueobject.MSReferenceVO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
* Classification: GE Confidential
* File Name: MSDetailsServiceImpl.java (詳細画面サービス実装)
*　　　　 
* Created: 2008/8/8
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
*	1.0		2008/8/8		Zhang Nianwen		新規作成
**/

public class MSDetailsServiceImpl extends BaseBusinessServiceImpl implements MSDetailsService{
	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());

	/** 詳細情報DAO */
	private MSDetailsDao detailsDao ;

	/**
	 * 詳細情報DAOの取得
	 * @return MSDetailsDao
	 */
	public MSDetailsDao getDetailsDao() {
		return detailsDao;
	}

	/**
	 * 詳細情報DAOの設定
	 * @param detailsDao	詳細情報DAO
	 */
	public void setDetailsDao(MSDetailsDao detailsDao) {
		this.detailsDao = detailsDao;
	}

	/**
	 * 詳細情報の取得
	 * @param referenceVO		携帯照会マスタVO
	 * @return List				詳細情報
	 */
	public List getMSDetailsInfo(MSReferenceVO referenceVO) {
		return detailsDao.getMSDetailsInfo(referenceVO);
	}
}