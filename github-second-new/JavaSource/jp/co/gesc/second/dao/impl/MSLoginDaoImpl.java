package jp.co.gesc.second.dao.impl;

import java.util.List;
import jp.co.gesc.second.dao.MSLoginDao;
import jp.co.gesc.second.valueobject.C001VO;
import jp.co.gesc.second.valueobject.MSLoginVO;
import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

/**
*Classification: GE Confidential
* File Name: MSLoginDaoImpl.java (ログインDao実装)
*　　　　 
* Created: 2008/7/31
* Original Author: Zhang Nianwen(DHC)
*
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:47:12 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/31		Zhang Nianwen	新規作成
*	2.0		2010/6/07		JIANGYUN		DBLINK対応(ITO)
**/

public class MSLoginDaoImpl  extends SqlMapClientDaoSupport implements MSLoginDao {
	
	/**
	 * ログイン情報の取得
	 * @param MSLoginVO		社員携帯識別番号マスタVO
	 * @return List		ログイン情報
	 */
	public List getMSLoginInfo(MSLoginVO loginVO) {

		List list = getSqlMapClientTemplate().queryForList("getMSLoginInfo", loginVO);
		return list;	
	}

	/**
	 * ログイン情報の更新
	 * @param MSLoginVO		社員携帯識別番号マスタVO
	 * @return int			ログイン情報の更新結果
	 */
	public int insertMSLoginInfo(MSLoginVO loginVO) {

		int upCount = getSqlMapClientTemplate().update("insertMSLoginInfo", loginVO);
		
		return upCount;	
	}
	
	
	/**
	 * パスワード情報を取得する
	 */
	public MSLoginVO getSerachLogin(MSLoginVO loginVO) {
		
		loginVO = (MSLoginVO)getSqlMapClientTemplate().queryForObject("getSerachLoginVO", loginVO);
		
		return loginVO;
	}
}