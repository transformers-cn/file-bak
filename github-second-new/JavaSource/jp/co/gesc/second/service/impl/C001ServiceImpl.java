package jp.co.gesc.second.service.impl;

import java.util.List;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.C001Dao;
import jp.co.gesc.second.service.C001Service;
import jp.co.gesc.second.valueobject.C001VO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 *
 * File Name: C001ServiceImpl.java (SSO検索)
 *　　　　 
 * Created: 2010/06/01
 * Original Author: JiangYun(DHC)
 *
 * Classification: GE Confidential
 * 
 *-----------------------------------------------------------
 * [VSS HISTORY]
 * Last Check In $Date: 2010/06/01 07:46:18 $
 * Last Modify $Modtime: $
 * $Workfile: $
 * $Revision: 1.1 $
 * $Author: dhconadmin $
 *-----------------------------------------------------------
 *　Version      When            Who            Why
 *-----------------------------------------------------------
 *	1.0		2010/06/01		JiangYun		新規作成
 **/
public class C001ServiceImpl extends BaseBusinessServiceImpl implements
		C001Service {

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());

	private C001Dao sedC001dao;

	/**
	 * SSOID、ユーザーIDの情報を取得する
	 */
	public C001VO getSerachSsoidVO(C001VO sedC001VO) {

		sedC001VO = sedC001dao.getSerachSsoidVO(sedC001VO);

		return sedC001VO;

	}

	public C001Dao getSedC001dao() {
		return sedC001dao;
	}

	public void setSedC001dao(C001Dao sedC001dao) {
		this.sedC001dao = sedC001dao;
	}

}
