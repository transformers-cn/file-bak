package jp.co.gesc.second.service.impl;

import java.util.List;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.MSRefListSelectDao;
import jp.co.gesc.second.service.MSRefListSelectService;
import jp.co.gesc.second.valueobject.MSReferenceVO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
* Classification: GE Confidential
* File Name: MSRefListSelectServiceImpl.java (照会日選択サービス実装)
*　　　　 
* Created: 2008/8/4
* Original Author: Zhang Nianwen(DHC)
*
* Classification: GE Confidential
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
*	1.0		2008/8/4		Zhang Nianwen	新規作成
**/

public class MSRefListSelectServiceImpl extends BaseBusinessServiceImpl implements MSRefListSelectService{
	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());

	/** 照会日選択DAO */
	private MSRefListSelectDao refListSelectDao;

	/**
	 * 照会日選択DAOの取得
	 * @return MSRefListSelectDao
	 */
	public MSRefListSelectDao getRefListSelectDao() {
		return refListSelectDao;
	}

	/**
	 * 照会日選択DAOの設定
	 * @param refListSelectDao
	 */
	public void setRefListSelectDao(MSRefListSelectDao refListSelectDao) {
		this.refListSelectDao = refListSelectDao;
	}

	/**
	 * 照会日選択情報の取得
	 * @param MSReferenceVO		携帯照会マスタVO
	 * @return referenceVO				照会日選択情報
	 */
	public List getMSRefListSeleInfo(MSReferenceVO referenceVO) {
		return refListSelectDao.getMSRefListSeleInfo(referenceVO);
	}
}