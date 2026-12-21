package jp.co.gesc.second.dao.impl;

import java.util.List;

import jp.co.gesc.second.dao.A004Dao;
import jp.co.gesc.second.valueobject.A004VO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

import com.ibatis.sqlmap.engine.impl.ExtendedSqlMapClient;
import com.ibatis.sqlmap.engine.impl.SqlMapExecutorDelegate;
import com.ibatis.sqlmap.engine.mapping.sql.Sql;
import com.ibatis.sqlmap.engine.mapping.statement.MappedStatement;

/**
*
* File Name: A004DaoImpl.java (初期情報入力)
*　　　　 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
*
* Classification: GE Confidential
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
*	1.0		2008/7/15		WangJiaQiang		新規作成
*	2.0		2011/08/02		HUDONG		SBK[0008200016]SECOND 　パスワードセキュリティー指摘事項対応
*	3.0		2012/06/28		HUDONG		A004問題の調査用
*	4.0		2014/11/12		SunJiaYang	アカウント管理の簡素化
**/
public class A004DaoImpl extends SqlMapClientDaoSupport implements A004Dao {
	
	/**
	 * ユーザ情報の更新
	 */
	public int updateA004VO(A004VO sedA004VO) {
		logger.info("**** A004DaoImpl---->updateA004VO");
		logger.info("**** updateA004VO---->sql ====> " + getSql("updateA004VO") );
		logger.info("**** updateA004VO---->para(knjUserName) ====> " + sedA004VO.getKnjUserName() );
		logger.info("**** updateA004VO---->para(ankEmail) ====> " + sedA004VO.getAnkEmail() );
		logger.info("**** updateA004VO---->para(ankEmailExtrA) ====> " + sedA004VO.getAnkEmailExtrA() );
		logger.info("**** updateA004VO---->para(ankUserPwd) ====> " + sedA004VO.getAnkUserPwd() );
		logger.info("**** updateA004VO---->para(ankPwdSetDate) ====> " + sedA004VO.getAnkPwdSetDate() );
		logger.info("**** updateA004VO---->para(ankUserId) ====> " + sedA004VO.getAnkUserId() );
		return getSqlMapClientTemplate().update("updateA004VO", sedA004VO);
		
	}
	
	/**
	 * 同意期日の更新
	 * @param sedA004VO
	 */
	public void updateAgreeDate(A004VO sedA004VO) {
		
		getSqlMapClientTemplate().update("updateAgreeDateA004", sedA004VO);
	}
	
	// ADD BY HUDONG FOR SBK[0008200016] START
	//パスワード履歴を取得
	public A004VO getPWDHistories(A004VO sedA004VO) {				
		logger.info("**** A004DaoImpl---->getPWDHistories");
		logger.info("**** getPWDHistories---->sql ====> " + getSql("getPWDHistoriesA004") );
		logger.info("**** getPWDHistories---->para ====> " + sedA004VO.getAnkUserId() );
		return (A004VO)getSqlMapClientTemplate().queryForObject("getPWDHistoriesA004", sedA004VO);	
	}
	// ADD BY HUDONG FOR SBK[0008200016] END

	// Add by SunJiaYang for アカウント管理の簡素化 2014/11/12 Start
	public List getANKEmail(A004VO sedA004VO){
		logger.info("**** A004DaoImpl---->getANKEmail");
		logger.info("**** getPWDHistories---->sql ====> " + getSql("getANKEmailA004") );
		logger.info("**** getPWDHistories---->para ====> " + sedA004VO.getAnkEmail() );
		List list = null;
		list = getSqlMapClientTemplate().queryForList("getANKEmailA004", sedA004VO);
		return list;
	}
	
	/**
	 * ログインフラグの更新
	 */	
	public int updateAnkUserPwdInitFlg(A004VO sedA004VO) {
		logger.info("**** A004DaoImpl---->getAnkUserId");
		logger.info("**** getPWDHistories---->sql ====> " + getSql("updateAnkUserPwdInitFlgA004") );
		logger.info("**** getPWDHistories---->para ====> " + sedA004VO.getAnkUserId() );
		int upCount = getSqlMapClientTemplate().update("updateAnkUserPwdInitFlgA004", sedA004VO);
		return upCount;	
	}
	// Add by SunJiaYang for アカウント管理の簡素化 2014/11/12 End
	
	public String getSql(String sqlId){   
	      
		SqlMapExecutorDelegate delegate=((ExtendedSqlMapClient)(getSqlMapClientTemplate().getSqlMapClient())).getDelegate(); 

		MappedStatement ms = delegate.getMappedStatement(sqlId);
		
		Sql sql=ms.getSql();
		
		return sql.getSql(null,null);   
	}
}
