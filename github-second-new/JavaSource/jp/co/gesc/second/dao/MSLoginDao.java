package jp.co.gesc.second.dao;

import java.util.List;

import jp.co.gesc.second.valueobject.C001VO;
import jp.co.gesc.second.valueobject.MSLoginVO;

/**
* Classification: GE Confidential
* File Name: MSLoginDao.java (ログインDaoインタフェース)
*　　　　 
* Created: 2008/7/31
* Original Author: Zhang Nianwen(DHC)
*
*----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:46:58 $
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

public interface MSLoginDao {
	/**
	 * ログイン情報の取得
	 * @param MSLoginVO		社員携帯識別番号マスタVO
	 * @return List		ログイン情報
	 */
	public List getMSLoginInfo(MSLoginVO loginVO);

	/**
	 * ログイン情報の更新
	 * @param MSLoginVO		社員携帯識別番号マスタVO
	 * @return int			ログイン情報の更新結果
	 */
	public int insertMSLoginInfo(MSLoginVO loginVO);


	
	/**
	 * パスワードの情報を取得する
	 */
	public MSLoginVO getSerachLogin(MSLoginVO loginVO);
}