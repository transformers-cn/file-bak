package jp.co.gesc.second.service.impl;

import java.util.List;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.MSLoginDao;
import jp.co.gesc.second.service.MSLoginService;
import jp.co.gesc.second.valueobject.C001VO;
import jp.co.gesc.second.valueobject.MSLoginVO;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
* Classification: GE Confidential
* File Name: MSLoginServiceImpl.java (ログインサービス実装)
*　　　　 
* Created: 2008/7/31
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
*	1.0		2008/7/31		Zhang Nianwen 	新規作成
*	2.0		2010/6/07		JIANGYUN		DBLINK対応(ITO)
**/

public class MSLoginServiceImpl extends BaseBusinessServiceImpl implements MSLoginService{
	
	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());

	/** 社員携帯識別番号マスタDAO */
	private MSLoginDao loginDao;

	/**
	 * 社員携帯識別番号マスタDAOの構造メソッド
	 */
	public MSLoginDao getLoginDao() {
		return loginDao;
	}

	public void setLoginDao(MSLoginDao loginDao) {
		this.loginDao = loginDao;
	}

	/**
	 * ログイン情報の取得
	 * @param MSLoginVO		社員携帯識別番号マスタVO
	 * @return List			ログイン情報
	 */
	public List getMSLoginInfo(MSLoginVO loginVO) {
		return loginDao.getMSLoginInfo(loginVO);
	}

	/**
	 * ログイン情報の更新
	 * @param MSLoginVO		社員携帯識別番号マスタVO
	 * @return int			ログイン情報の更新結果
	 */
	public int insertMSLoginInfo(MSLoginVO loginVO) {
		return loginDao.insertMSLoginInfo(loginVO);
	}

	
	/**
	 * パスワードの情報を取得する
	 */
	public MSLoginVO getSerachLogin(MSLoginVO loginVO) {
		
		loginVO = loginDao.getSerachLogin(loginVO);
		
		return loginVO;
		
	}
}